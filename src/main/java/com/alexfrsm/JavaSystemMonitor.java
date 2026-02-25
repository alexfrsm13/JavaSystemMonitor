package com.alexfrsm;

import com.alexfrsm.service.HardwareService;
import com.alexfrsm.service.ProcessService;
import com.alexfrsm.model.SystemMetrics;
import com.alexfrsm.view.DashboardView;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JavaSystemMonitor {

    private static final Logger logger = Logger.getLogger(JavaSystemMonitor.class.getName());

    public static void main(String[] args) {

        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

        HardwareService hardwareService = new HardwareService();
        ProcessService processService = new ProcessService();
        DashboardView dashboardView = new DashboardView();

        System.out.println("==========  Starting Monitoring  ==========");

        Runnable monitorTask = () -> {
            try {
                SystemMetrics currentMetrics = new SystemMetrics(
                        hardwareService.getCPULoadSystem(),
                        hardwareService.getCPULoadJVM(),
                        hardwareService.getTotalMemoryOS(),
                        hardwareService.getFreeMemoryTotal(),
                        processService.getTotalProcessOS(),
                        processService.getTotalThreadsJVM(),
                        processService.getNameHeavierProcess()
                );

                dashboardView.printReport(currentMetrics);
            } catch (Exception e) {
                logger.log(Level.SEVERE, "Error collecting metrics", e);
            }
        };

        scheduler.scheduleWithFixedDelay(monitorTask, 0, 5, TimeUnit.SECONDS);
    }
}
