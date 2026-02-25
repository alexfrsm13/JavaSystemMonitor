package com.alexfrsm.service;

import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;

public class HardwareService {

    private final OperatingSystemMXBean operatingSystemMXBean;

    public HardwareService() {
        this.operatingSystemMXBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
    }

    public String getArchitectureOS() {
        return this.operatingSystemMXBean.getArch();
    }

    public String getOSName() {
        return this.operatingSystemMXBean.getName();
    }

    public String getOSVersion() {
        return this.operatingSystemMXBean.getVersion();
    }

    public Double getCPULoadSystem() {
        double cpuOSLoad = this.operatingSystemMXBean.getCpuLoad() * 100.0;

        return Math.max(0, cpuOSLoad);
    }

    public Double getCPULoadJVM() {
        double cpuJVMLoad = this.operatingSystemMXBean.getProcessCpuLoad() * 100.0;

        return Math.max(0, cpuJVMLoad);
    }

    public Long getTotalMemoryOS() {
        return this.operatingSystemMXBean.getTotalMemorySize();
    }

    public Long getFreeMemoryTotal() {
        return this.operatingSystemMXBean.getFreeMemorySize();
    }
}
