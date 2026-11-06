package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p160R6.C2267A;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.activity.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3321n {

    /* JADX INFO: renamed from: a */
    private final Executor f13394a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC6112a f13395b;

    /* JADX INFO: renamed from: c */
    private final Object f13396c;

    /* JADX INFO: renamed from: d */
    private int f13397d;

    /* JADX INFO: renamed from: e */
    private boolean f13398e;

    /* JADX INFO: renamed from: f */
    private boolean f13399f;

    /* JADX INFO: renamed from: g */
    private final List f13400g;

    /* JADX INFO: renamed from: h */
    private final Runnable f13401h;

    public C3321n(Executor executor, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(executor, "executor");
        AbstractC6232n.m31003e(interfaceC6112a, "reportFullyDrawn");
        this.f13394a = executor;
        this.f13395b = interfaceC6112a;
        this.f13396c = new Object();
        this.f13400g = new ArrayList();
        this.f13401h = new Runnable() { // from class: androidx.activity.m
            @Override // java.lang.Runnable
            public final void run() {
                C3321n.m14820d(this.f13393n);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m14820d(C3321n c3321n) {
        AbstractC6232n.m31003e(c3321n, "this$0");
        synchronized (c3321n.f13396c) {
            try {
                c3321n.f13398e = false;
                if (c3321n.f13397d == 0 && !c3321n.f13399f) {
                    c3321n.f13395b.mo1354c();
                    c3321n.m14821b();
                }
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14821b() {
        synchronized (this.f13396c) {
            try {
                this.f13399f = true;
                Iterator it = this.f13400g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC6112a) it.next()).mo1354c();
                }
                this.f13400g.clear();
                C2267A c2267a = C2267A.f9604a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m14822c() {
        boolean z8;
        synchronized (this.f13396c) {
            z8 = this.f13399f;
        }
        return z8;
    }
}
