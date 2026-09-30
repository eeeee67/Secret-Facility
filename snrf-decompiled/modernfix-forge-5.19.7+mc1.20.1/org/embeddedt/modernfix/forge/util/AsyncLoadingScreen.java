/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.loading.ImmediateWindowHandler
 *  org.lwjgl.glfw.GLFW
 *  org.lwjgl.opengl.GL
 *  org.lwjgl.opengl.GLCapabilities
 */
package org.embeddedt.modernfix.forge.util;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import net.minecraftforge.fml.loading.ImmediateWindowHandler;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLCapabilities;

public class AsyncLoadingScreen
extends Thread
implements AutoCloseable {
    private final long theWindow;
    private final AtomicBoolean keepRunning;
    private static int splashThreadNum = 1;
    private static GLCapabilities caps;

    public AsyncLoadingScreen() {
        this.setName("ModernFix splash thread " + splashThreadNum++);
        this.theWindow = GLFW.glfwGetCurrentContext();
        if (caps == null) {
            caps = GL.createCapabilities();
        }
        if (this.theWindow == 0L) {
            throw new IllegalStateException("No context found but async loading screen was requested");
        }
        this.keepRunning = new AtomicBoolean(true);
        this.start();
    }

    @Override
    public synchronized void start() {
        GLFW.glfwMakeContextCurrent((long)0L);
        super.start();
    }

    @Override
    public void run() {
        GLFW.glfwMakeContextCurrent((long)this.theWindow);
        GL.setCapabilities((GLCapabilities)caps);
        while (this.keepRunning.get()) {
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(50L));
            ImmediateWindowHandler.renderTick();
        }
        GLFW.glfwMakeContextCurrent((long)0L);
    }

    @Override
    public void close() {
        this.keepRunning.set(false);
        try {
            this.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        GLFW.glfwMakeContextCurrent((long)this.theWindow);
    }
}

