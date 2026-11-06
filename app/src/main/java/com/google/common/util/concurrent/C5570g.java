package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.common.util.concurrent.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5570g {

    /* JADX INFO: renamed from: a */
    private final Object f24161a = new Object();

    /* JADX INFO: renamed from: b */
    private final String f24162b;

    /* JADX INFO: renamed from: c */
    private volatile Logger f24163c;

    C5570g(Class cls) {
        this.f24162b = cls.getName();
    }

    /* JADX INFO: renamed from: a */
    Logger m27766a() {
        Logger logger = this.f24163c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f24161a) {
            try {
                Logger logger2 = this.f24163c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f24162b);
                this.f24163c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
