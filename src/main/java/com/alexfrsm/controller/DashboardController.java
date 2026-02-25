package com.alexfrsm.controller;

import com.alexfrsm.service.HardwareService;
import com.alexfrsm.service.ProcessService;
import eu.hansolo.medusa.Gauge; // IMPORTANTE: Import da biblioteca Medusa
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class DashboardController {

    // --- VÍNCULOS COM O FXML ---
    @FXML private Label lblOsInfo;

    // Substituímos o Label antigo pelo componente Gauge
    @FXML private Gauge gaugeCpu;

    @FXML private AreaChart<String, Number> chartCpu;

    @FXML private Label lblRamValue;
    @FXML private ProgressBar barRam;
    @FXML private Label lblRamPercent;

    @FXML private Label lblProcCount;
    @FXML private Label lblThreadCount;
    @FXML private Label lblHeaviest;

    // --- SERVIÇOS ---
    private final HardwareService hardwareService = new HardwareService();
    private final ProcessService processService = new ProcessService();
    private ScheduledExecutorService scheduler;

    // Série de dados do gráfico
    private XYChart.Series<String, Number> cpuSeries;

    @FXML
    public void initialize() {
        // Configuração inicial do texto do cabeçalho
        lblOsInfo.setText(hardwareService.getOSName() + " - " + hardwareService.getArchitectureOS());

        // Configura o gráfico (Inicializa a série)
        cpuSeries = new XYChart.Series<>();
        cpuSeries.setName("CPU Load");
        chartCpu.getData().add(cpuSeries);

        // O Gauge já vem configurado do FXML (cores, skin, etc),
        // mas você pode forçar configurações aqui se quiser:
        // gaugeCpu.setSkinType(Gauge.SkinType.MODERN);

        iniciarMonitoramento();
    }

    private void iniciarMonitoramento() {
        scheduler = Executors.newSingleThreadScheduledExecutor();

        scheduler.scheduleAtFixedRate(() -> {
            try {
                // 1. Coleta de Dados (Background Thread)
                double cpu = hardwareService.getCPULoadSystem();
                long ramTotal = hardwareService.getTotalMemoryOS();
                long ramFree = hardwareService.getFreeMemoryTotal();
                long ramUsed = ramTotal - ramFree;

                int processCount = processService.getTotalProcessOS().intValue();
                int threadCount = processService.getTotalThreadsJVM();
                String heavyProc = processService.getNameHeavierProcess();

                // Cálculos auxiliares
                double ramPercent = (double) ramUsed / ramTotal;
                String timeNow = new SimpleDateFormat("HH:mm:ss").format(new Date());

                // 2. Atualiza a Interface (JavaFX Application Thread)
                Platform.runLater(() -> {
                    // --- ATUALIZAÇÃO DO GAUGE (CPU) ---
                    // O Gauge aceita double diretamente e faz a animação da agulha
                    gaugeCpu.setValue(cpu);

                    // --- ATUALIZAÇÃO DO GRÁFICO ---
                    cpuSeries.getData().add(new XYChart.Data<>(timeNow, cpu));
                    // Mantém apenas os últimos 20 pontos para o gráfico não ficar pesado
                    if (cpuSeries.getData().size() > 20) {
                        cpuSeries.getData().remove(0);
                    }

                    // --- ATUALIZAÇÃO DA RAM ---
                    lblRamValue.setText(formatBytes(ramUsed) + " / " + formatBytes(ramTotal));
                    barRam.setProgress(ramPercent);
                    lblRamPercent.setText(String.format("%.1f%% Usado", ramPercent * 100));

                    // --- ATUALIZAÇÃO DE DETALHES ---
                    lblProcCount.setText(String.valueOf(processCount));
                    lblThreadCount.setText(String.valueOf(threadCount));
                    lblHeaviest.setText(heavyProc);
                });
            } catch (Exception e) {
                e.printStackTrace();
            }

        }, 0, 2, TimeUnit.SECONDS); // Atualiza a cada 2 segundos
    }

    // Método para encerrar as threads corretamente ao fechar a janela
    public void shutdown() {
        if (scheduler != null && !scheduler.isShutdown()) {
            scheduler.shutdownNow();
        }
    }

    private String formatBytes(long bytes) {
        return String.format("%.1f GB", bytes / (1024.0 * 1024 * 1024));
    }
}