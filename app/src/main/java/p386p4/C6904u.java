package p386p4;

import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: p4.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6904u implements InterfaceC6903t {

    /* JADX INFO: renamed from: a */
    private final Object f29881a = new Object();

    /* JADX INFO: renamed from: b */
    private final int f29882b;

    /* JADX INFO: renamed from: c */
    private final C6882P f29883c;

    /* JADX INFO: renamed from: d */
    private int f29884d;

    /* JADX INFO: renamed from: e */
    private int f29885e;

    /* JADX INFO: renamed from: f */
    private int f29886f;

    /* JADX INFO: renamed from: g */
    private Exception f29887g;

    /* JADX INFO: renamed from: h */
    private boolean f29888h;

    public C6904u(int i8, C6882P c6882p) {
        this.f29882b = i8;
        this.f29883c = c6882p;
    }

    /* JADX INFO: renamed from: c */
    private final void m32801c() {
        if (this.f29884d + this.f29885e + this.f29886f == this.f29882b) {
            if (this.f29887g == null) {
                if (this.f29888h) {
                    this.f29883c.m32775r();
                    return;
                } else {
                    this.f29883c.m32774q(null);
                    return;
                }
            }
            this.f29883c.m32773p(new ExecutionException(this.f29885e + " out of " + this.f29882b + " underlying tasks failed", this.f29887g));
        }
    }

    @Override // p386p4.InterfaceC6891h
    /* JADX INFO: renamed from: a */
    public final void mo1123a(Object obj) {
        synchronized (this.f29881a) {
            this.f29884d++;
            m32801c();
        }
    }

    @Override // p386p4.InterfaceC6888e
    /* JADX INFO: renamed from: b */
    public final void mo27964b() {
        synchronized (this.f29881a) {
            this.f29886f++;
            this.f29888h = true;
            m32801c();
        }
    }

    @Override // p386p4.InterfaceC6890g
    /* JADX INFO: renamed from: d */
    public final void mo13408d(Exception exc) {
        synchronized (this.f29881a) {
            this.f29885e++;
            this.f29887g = exc;
            m32801c();
        }
    }
}
