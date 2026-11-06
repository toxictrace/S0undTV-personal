package p010B0;

import android.os.Looper;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;

/* JADX INFO: renamed from: B0.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0143e {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0167q f463a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0167q f464b;

    /* JADX INFO: renamed from: c */
    private final a f465c;

    /* JADX INFO: renamed from: d */
    private Object f466d;

    /* JADX INFO: renamed from: e */
    private Object f467e;

    /* JADX INFO: renamed from: f */
    private int f468f;

    /* JADX INFO: renamed from: B0.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo317a(Object obj, Object obj2);
    }

    public C0143e(Object obj, Looper looper, Looper looper2, InterfaceC0149h interfaceC0149h, a aVar) {
        this.f463a = interfaceC0149h.mo247e(looper, null);
        this.f464b = interfaceC0149h.mo247e(looper2, null);
        this.f466d = obj;
        this.f467e = obj;
        this.f465c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m308a(final C0143e c0143e, InterfaceC1306f interfaceC1306f) {
        final Object objApply = interfaceC1306f.apply(c0143e.f467e);
        c0143e.f467e = objApply;
        c0143e.m311f(new Runnable() { // from class: B0.d
            @Override // java.lang.Runnable
            public final void run() {
                C0143e.m310c(this.f460n, objApply);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m309b(C0143e c0143e, Object obj) {
        if (c0143e.f468f == 0) {
            c0143e.m312i(obj);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m310c(C0143e c0143e, Object obj) {
        int i8 = c0143e.f468f - 1;
        c0143e.f468f = i8;
        if (i8 == 0) {
            c0143e.m312i(obj);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m311f(Runnable runnable) {
        if (this.f464b.mo265n().getThread().isAlive()) {
            this.f464b.mo252a(runnable);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m312i(Object obj) {
        Object obj2 = this.f466d;
        this.f466d = obj;
        if (obj2.equals(obj)) {
            return;
        }
        this.f465c.mo317a(obj2, obj);
    }

    /* JADX INFO: renamed from: d */
    public Object m313d() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == this.f464b.mo265n()) {
            return this.f466d;
        }
        AbstractC1315o.m5667u(looperMyLooper == this.f463a.mo265n());
        return this.f467e;
    }

    /* JADX INFO: renamed from: e */
    public void m314e(Runnable runnable) {
        if (this.f463a.mo265n().getThread().isAlive()) {
            this.f463a.mo252a(runnable);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m315g(final Object obj) {
        this.f467e = obj;
        m311f(new Runnable() { // from class: B0.b
            @Override // java.lang.Runnable
            public final void run() {
                C0143e.m309b(this.f455n, obj);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public void m316h(InterfaceC1306f interfaceC1306f, final InterfaceC1306f interfaceC1306f2) {
        AbstractC1315o.m5667u(Looper.myLooper() == this.f464b.mo265n());
        this.f468f++;
        m314e(new Runnable() { // from class: B0.c
            @Override // java.lang.Runnable
            public final void run() {
                C0143e.m308a(this.f457n, interfaceC1306f2);
            }
        });
        m312i(interfaceC1306f.apply(this.f466d));
    }
}
