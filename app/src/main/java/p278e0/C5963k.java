package p278e0;

import android.util.AndroidRuntimeException;

/* JADX INFO: renamed from: e0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5963k extends AbstractC5960h {

    /* JADX INFO: renamed from: B */
    private C5964l f26571B;

    /* JADX INFO: renamed from: C */
    private float f26572C;

    /* JADX INFO: renamed from: D */
    private boolean f26573D;

    public C5963k(Object obj, AbstractC5961i abstractC5961i) {
        super(obj, abstractC5961i);
        this.f26571B = null;
        this.f26572C = Float.MAX_VALUE;
        this.f26573D = false;
    }

    /* JADX INFO: renamed from: o */
    private void m29953o() {
        C5964l c5964l = this.f26571B;
        if (c5964l == null) {
            throw new UnsupportedOperationException("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double dM29961b = c5964l.m29961b();
        if (dM29961b > this.f26561g) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (dM29961b < this.f26562h) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
    }

    @Override // p278e0.AbstractC5960h
    /* JADX INFO: renamed from: i */
    public void mo29923i() {
        m29953o();
        this.f26571B.m29967i(m29920e());
        super.mo29923i();
    }

    @Override // p278e0.AbstractC5960h
    /* JADX INFO: renamed from: k */
    boolean mo29924k(long j8) {
        if (this.f26573D) {
            float f9 = this.f26572C;
            if (f9 != Float.MAX_VALUE) {
                this.f26571B.m29965g(f9);
                this.f26572C = Float.MAX_VALUE;
            }
            this.f26556b = this.f26571B.m29961b();
            this.f26555a = 0.0f;
            this.f26573D = false;
            return true;
        }
        if (this.f26572C != Float.MAX_VALUE) {
            long j9 = j8 / 2;
            AbstractC5960h.o oVarM29968j = this.f26571B.m29968j(this.f26556b, this.f26555a, j9);
            this.f26571B.m29965g(this.f26572C);
            this.f26572C = Float.MAX_VALUE;
            AbstractC5960h.o oVarM29968j2 = this.f26571B.m29968j(oVarM29968j.f26568a, oVarM29968j.f26569b, j9);
            this.f26556b = oVarM29968j2.f26568a;
            this.f26555a = oVarM29968j2.f26569b;
        } else {
            AbstractC5960h.o oVarM29968j3 = this.f26571B.m29968j(this.f26556b, this.f26555a, j8);
            this.f26556b = oVarM29968j3.f26568a;
            this.f26555a = oVarM29968j3.f26569b;
        }
        float fMax = Math.max(this.f26556b, this.f26562h);
        this.f26556b = fMax;
        float fMin = Math.min(fMax, this.f26561g);
        this.f26556b = fMin;
        if (!m29956n(fMin, this.f26555a)) {
            return false;
        }
        this.f26556b = this.f26571B.m29961b();
        this.f26555a = 0.0f;
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void m29954l(float f9) {
        if (m29921f()) {
            this.f26572C = f9;
            return;
        }
        if (this.f26571B == null) {
            this.f26571B = new C5964l(f9);
        }
        this.f26571B.m29965g(f9);
        mo29923i();
    }

    /* JADX INFO: renamed from: m */
    public boolean m29955m() {
        return this.f26571B.f26575b > 0.0d;
    }

    /* JADX INFO: renamed from: n */
    boolean m29956n(float f9, float f10) {
        return this.f26571B.m29963e(f9, f10);
    }

    /* JADX INFO: renamed from: p */
    public C5963k m29957p(C5964l c5964l) {
        this.f26571B = c5964l;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public void m29958q() {
        if (!m29955m()) {
            throw new UnsupportedOperationException("Spring animations can only come to an end when there is damping");
        }
        if (!m29919c().m29903j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f26560f) {
            this.f26573D = true;
        }
    }
}
