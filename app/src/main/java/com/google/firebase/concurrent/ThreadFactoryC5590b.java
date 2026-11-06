package com.google.firebase.concurrent;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.google.firebase.concurrent.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class ThreadFactoryC5590b implements ThreadFactory {

    /* JADX INFO: renamed from: e */
    private static final ThreadFactory f24197e = Executors.defaultThreadFactory();

    /* JADX INFO: renamed from: a */
    private final AtomicLong f24198a = new AtomicLong();

    /* JADX INFO: renamed from: b */
    private final String f24199b;

    /* JADX INFO: renamed from: c */
    private final int f24200c;

    /* JADX INFO: renamed from: d */
    private final StrictMode.ThreadPolicy f24201d;

    ThreadFactoryC5590b(String str, int i8, StrictMode.ThreadPolicy threadPolicy) {
        this.f24199b = str;
        this.f24200c = i8;
        this.f24201d = threadPolicy;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m27806a(ThreadFactoryC5590b threadFactoryC5590b, Runnable runnable) {
        Process.setThreadPriority(threadFactoryC5590b.f24200c);
        StrictMode.ThreadPolicy threadPolicy = threadFactoryC5590b.f24201d;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = f24197e.newThread(new Runnable() { // from class: com.google.firebase.concurrent.a
            @Override // java.lang.Runnable
            public final void run() {
                ThreadFactoryC5590b.m27806a(this.f24195n, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.f24199b, Long.valueOf(this.f24198a.getAndIncrement())));
        return threadNewThread;
    }
}
