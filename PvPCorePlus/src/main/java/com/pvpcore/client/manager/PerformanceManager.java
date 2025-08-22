package com.pvpcore.client.manager;

import net.minecraft.client.MinecraftClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class PerformanceManager {
    private static final Logger LOGGER = LoggerFactory.getLogger(PerformanceManager.class);
    
    private final AtomicInteger currentFPS = new AtomicInteger(0);
    private final AtomicLong currentPing = new AtomicLong(0);
    private final AtomicInteger currentTPS = new AtomicInteger(20);
    private final AtomicLong memoryUsage = new AtomicLong(0);
    private final AtomicLong maxMemory = new AtomicLong(0);
    
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    
    public PerformanceManager() {
        startMonitoring();
    }
    
    private void startMonitoring() {
        scheduler.scheduleAtFixedRate(() -> {
            try {
                updatePerformanceMetrics();
            } catch (Exception e) {
                LOGGER.error("Error updating performance metrics", e);
            }
        }, 0, 1, TimeUnit.SECONDS);
    }
    
    private void updatePerformanceMetrics() {
        // Check if performance monitoring is enabled before proceeding
        if (!isPerformanceMonitoringEnabled()) {
            return;
        }
        
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return;
        
        // Update FPS
        if (client.getCurrentFps() > 0) {
            currentFPS.set(client.getCurrentFps());
        }
        
        // Update memory usage
        Runtime runtime = Runtime.getRuntime();
        memoryUsage.set(runtime.totalMemory() - runtime.freeMemory());
        maxMemory.set(runtime.maxMemory());
        
        // Update ping (if connected to server)
        if (client.getNetworkHandler() != null && client.getNetworkHandler().getConnection() != null) {
            long ping = client.getNetworkHandler().getConnection().getAveragePacketTransmissionTime();
            if (ping > 0) {
                currentPing.set(ping);
            }
        }
        
        // TPS is typically server-side, but we can estimate based on tick timing
        // This is a simplified approach
        if (client.getTickDelta() > 0) {
            int estimatedTPS = (int) (20.0 / client.getTickDelta());
            currentTPS.set(Math.max(1, Math.min(20, estimatedTPS)));
        }
    }
    
    /**
     * Check if performance monitoring is enabled
     */
    private boolean isPerformanceMonitoringEnabled() {
        try {
            // Get the toggle manager from the main client class
            com.pvpcore.client.PvPCorePlusClient.getToggleManager();
            return com.pvpcore.client.PvPCorePlusClient.getToggleManager().isPerformanceMonitoringEnabled();
        } catch (Exception e) {
            // If toggle manager is not available, default to enabled
            LOGGER.warn("Toggle manager not available, defaulting to enabled: {}", e.getMessage());
            return true;
        }
    }
    
    public int getCurrentFPS() {
        return currentFPS.get();
    }
    
    public long getCurrentPing() {
        return currentPing.get();
    }
    
    public int getCurrentTPS() {
        return currentTPS.get();
    }
    
    public long getMemoryUsage() {
        return memoryUsage.get();
    }
    
    public long getMaxMemory() {
        return maxMemory.get();
    }
    
    public double getMemoryUsagePercentage() {
        long max = maxMemory.get();
        if (max == 0) return 0.0;
        return (double) memoryUsage.get() / max * 100.0;
    }
    
    public String getFormattedMemoryUsage() {
        long used = memoryUsage.get();
        long max = maxMemory.get();
        return String.format("%.1f MB / %.1f MB (%.1f%%)", 
            used / 1024.0 / 1024.0, 
            max / 1024.0 / 1024.0, 
            getMemoryUsagePercentage());
    }
    
    public String getPerformanceStatus() {
        int fps = getCurrentFPS();
        if (fps >= 60) return "Excellent";
        if (fps >= 30) return "Good";
        if (fps >= 20) return "Fair";
        return "Poor";
    }
    
    public void shutdown() {
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
