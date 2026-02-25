package com.alexfrsm.view;

import com.alexfrsm.model.SystemMetrics;

public class DashboardView {
    public void printReport(SystemMetrics metrics) {
        this.clearConsole();

        System.out.println("===========================================");
        System.out.println("            JAVA-SYSTEM MONITOR            ");
        System.out.println("===========================================");


        System.out.println("\n[ CPU ]");
        System.out.printf("  > Carga Total do Sistema : %5.1f %%\n", metrics.cpuLoadSystem());
        System.out.printf("  > Carga desta JVM        : %5.1f %%\n", metrics.cpuLoadJVM());

        System.out.println("\n[ MEMÓRIA ]");
        System.out.printf("  > RAM Física Total       : %s\n", formatBytes(metrics.totalPhysicalMemory()));
        System.out.printf("  > RAM Física Livre       : %s\n", formatBytes(metrics.freeTotalMemory()));
        System.out.printf("  > Uso de RAM             : %5.1f %%\n", metrics.getPercentageRAMMemory());

        System.out.println("\n[ PROCESSOS & THREADS ]");
        System.out.printf("  > Processos Ativos (SO)  : %d\n", metrics.totalProcess());
        System.out.printf("  > Threads Java Ativas    : %d\n", metrics.totalThreadsJVM());
        System.out.printf("  > Vilão da CPU (Top 1)   : %s\n", metrics.heavierProcess());

        System.out.println("==========================================");
        System.out.println("Pressione CTRL+C para sair.");
    }

    private String formatBytes(long bytes) {
        double gb = bytes / (1024.0 * 1024 * 1024);
        return String.format("%.2f GB", gb);
    }

    private void clearConsole() {
        for(int i = 0; i < 2; i++) System.out.println();
    }
}
