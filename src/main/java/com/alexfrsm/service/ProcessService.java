package com.alexfrsm.service;

import java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;
import java.util.Comparator;

public class ProcessService {

    private final ThreadMXBean threadMXBean;

    public ProcessService() {
        this.threadMXBean = ManagementFactory.getThreadMXBean();
    }

    public Integer getTotalThreadsJVM() {
        return this.threadMXBean.getThreadCount();
    }

    public Long getTotalProcessOS() {
        return ProcessHandle.allProcesses().count();
    }

    public String getNameHeavierProcess() {
        return ProcessHandle.allProcesses()
                .filter(p -> p.info().totalCpuDuration().isPresent())
                .max(Comparator.comparing(p -> p.info().totalCpuDuration().get()))
                .map(p -> {
                    long pid = p.pid();
                    String cmd = p.info().command().orElse("Unknown");

                    if (cmd.contains(File.separator)) {
                        cmd = cmd.substring(cmd.lastIndexOf(File.separator) + 1);
                    }

                    return cmd + " (PID: " + pid + ")";
                })
                .orElse("N/A");
    }
}
