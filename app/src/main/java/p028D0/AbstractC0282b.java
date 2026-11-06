package p028D0;

import java.util.ArrayList;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: D0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0282b implements InterfaceC0287g {

    /* JADX INFO: renamed from: a */
    private final boolean f1070a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f1071b = new ArrayList(1);

    /* JADX INFO: renamed from: c */
    private int f1072c;

    /* JADX INFO: renamed from: d */
    private C0291k f1073d;

    protected AbstractC0282b(boolean z8) {
        this.f1070a = z8;
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: i */
    public /* synthetic */ Map mo1222i() {
        return AbstractC0286f.m1229a(this);
    }

    @Override // p028D0.InterfaceC0287g
    /* JADX INFO: renamed from: n */
    public final void mo1223n(InterfaceC0279A interfaceC0279A) {
        AbstractC1315o.m5662p(interfaceC0279A);
        if (this.f1071b.contains(interfaceC0279A)) {
            return;
        }
        this.f1071b.add(interfaceC0279A);
        this.f1072c++;
    }

    /* JADX INFO: renamed from: q */
    protected final void m1224q(int i8) {
        C0291k c0291k = (C0291k) AbstractC0144e0.m396i(this.f1073d);
        for (int i9 = 0; i9 < this.f1072c; i9++) {
            ((InterfaceC0279A) this.f1071b.get(i9)).mo1216b(this, c0291k, this.f1070a, i8);
        }
    }

    /* JADX INFO: renamed from: r */
    protected final void m1225r() {
        C0291k c0291k = (C0291k) AbstractC0144e0.m396i(this.f1073d);
        for (int i8 = 0; i8 < this.f1072c; i8++) {
            ((InterfaceC0279A) this.f1071b.get(i8)).mo1217d(this, c0291k, this.f1070a);
        }
        this.f1073d = null;
    }

    /* JADX INFO: renamed from: s */
    protected final void m1226s(C0291k c0291k) {
        for (int i8 = 0; i8 < this.f1072c; i8++) {
            ((InterfaceC0279A) this.f1071b.get(i8)).mo1218f(this, c0291k, this.f1070a);
        }
    }

    /* JADX INFO: renamed from: t */
    protected final void m1227t(C0291k c0291k) {
        this.f1073d = c0291k;
        for (int i8 = 0; i8 < this.f1072c; i8++) {
            ((InterfaceC0279A) this.f1071b.get(i8)).mo1219g(this, c0291k, this.f1070a);
        }
    }
}
