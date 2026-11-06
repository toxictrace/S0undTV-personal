package p443v7;

import java.util.Collection;
import java.util.ServiceLoader;
import p370n7.AbstractC6746g;
import p398q7.InterfaceC6995L;

/* JADX INFO: renamed from: v7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7635f {

    /* JADX INFO: renamed from: a */
    private static final Collection f32872a = AbstractC6746g.m32388k(AbstractC6746g.m32380c(ServiceLoader.load(InterfaceC6995L.class, InterfaceC6995L.class.getClassLoader()).iterator()));

    /* JADX INFO: renamed from: a */
    public static final Collection m35244a() {
        return f32872a;
    }

    /* JADX INFO: renamed from: b */
    public static final void m35245b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
