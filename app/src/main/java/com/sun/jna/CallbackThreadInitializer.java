package com.sun.jna;

/* JADX INFO: loaded from: classes.dex */
public class CallbackThreadInitializer {
    private boolean daemon;
    private boolean detach;
    private ThreadGroup group;
    private String name;

    public CallbackThreadInitializer() {
        this(true);
    }

    public CallbackThreadInitializer(boolean daemon) {
        this(daemon, false);
    }

    public CallbackThreadInitializer(boolean daemon, boolean detach) {
        this(daemon, detach, null);
    }

    public CallbackThreadInitializer(boolean daemon, boolean detach, String name) {
        this(daemon, detach, name, null);
    }

    public CallbackThreadInitializer(boolean daemon, boolean detach, String name, ThreadGroup group) {
        this.daemon = daemon;
        this.detach = detach;
        this.name = name;
        this.group = group;
    }

    public String getName(Callback cb) {
        return this.name;
    }

    public ThreadGroup getThreadGroup(Callback cb) {
        return this.group;
    }

    public boolean isDaemon(Callback cb) {
        return this.daemon;
    }

    public boolean detach(Callback cb) {
        return this.detach;
    }
}
