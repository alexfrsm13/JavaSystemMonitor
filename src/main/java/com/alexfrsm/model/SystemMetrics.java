package com.alexfrsm.model;

public record SystemMetrics(
        Double cpuLoadSystem,
        Double cpuLoadJVM,
        Long totalPhysicalMemory,
        Long freeTotalMemory,
        Long totalProcess,
        Integer totalThreadsJVM,
        String heavierProcess
) {
    public Double getPercentageRAMMemory() {
        return ((double) (totalPhysicalMemory - freeTotalMemory) / totalPhysicalMemory) * 100.00;
    }
}
