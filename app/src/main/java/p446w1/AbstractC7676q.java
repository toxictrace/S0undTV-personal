package p446w1;

import java.util.List;
import p046F0.AbstractC0460j;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: w1.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7676q extends AbstractC0460j implements InterfaceC7670k {

    /* JADX INFO: renamed from: r */
    private InterfaceC7670k f32961r;

    /* JADX INFO: renamed from: s */
    private long f32962s;

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: b */
    public int mo1059b(long j8) {
        return ((InterfaceC7670k) AbstractC1315o.m5662p(this.f32961r)).mo1059b(j8 - this.f32962s);
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: f */
    public long mo1060f(int i8) {
        return ((InterfaceC7670k) AbstractC1315o.m5662p(this.f32961r)).mo1060f(i8) + this.f32962s;
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: i */
    public List mo1061i(long j8) {
        return ((InterfaceC7670k) AbstractC1315o.m5662p(this.f32961r)).mo1061i(j8 - this.f32962s);
    }

    @Override // p446w1.InterfaceC7670k
    /* JADX INFO: renamed from: j */
    public int mo1062j() {
        return ((InterfaceC7670k) AbstractC1315o.m5662p(this.f32961r)).mo1062j();
    }

    @Override // p046F0.AbstractC0460j, p046F0.AbstractC0451a
    /* JADX INFO: renamed from: m */
    public void mo2111m() {
        super.mo2111m();
        this.f32961r = null;
    }

    /* JADX INFO: renamed from: w */
    public void m35354w(long j8, InterfaceC7670k interfaceC7670k, long j9) {
        this.f1849o = j8;
        this.f32961r = interfaceC7670k;
        if (j9 != Long.MAX_VALUE) {
            j8 = j9;
        }
        this.f32962s = j8;
    }
}
