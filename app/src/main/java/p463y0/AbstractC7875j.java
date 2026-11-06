package p463y0;

import java.util.List;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: y0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7875j implements InterfaceC7852J {

    /* JADX INFO: renamed from: a */
    protected final AbstractC7856N.c f34758a = new AbstractC7856N.c();

    protected AbstractC7875j() {
    }

    /* JADX INFO: renamed from: A0 */
    private void m36969A0(int i8) {
        int iM36979r0 = m36979r0();
        if (iM36979r0 == -1) {
            m36971t0(i8);
        } else if (iM36979r0 == mo19371W()) {
            m36972u0(i8);
        } else {
            m36974x0(iM36979r0, i8);
        }
    }

    /* JADX INFO: renamed from: s0 */
    private int m36970s0() {
        int iMo19378c0 = mo19378c0();
        if (iMo19378c0 == 1) {
            return 0;
        }
        return iMo19378c0;
    }

    /* JADX INFO: renamed from: t0 */
    private void m36971t0(int i8) {
        mo19401v0(-1, -9223372036854775807L, i8, false);
    }

    /* JADX INFO: renamed from: u0 */
    private void m36972u0(int i8) {
        mo19401v0(mo19371W(), -9223372036854775807L, i8, true);
    }

    /* JADX INFO: renamed from: w0 */
    private void m36973w0(long j8, int i8) {
        mo19401v0(mo19371W(), j8, i8, false);
    }

    /* JADX INFO: renamed from: x0 */
    private void m36974x0(int i8, int i9) {
        mo19401v0(i8, -9223372036854775807L, i9, false);
    }

    /* JADX INFO: renamed from: y0 */
    private void m36975y0(int i8) {
        int iM36978q0 = m36978q0();
        if (iM36978q0 == -1) {
            m36971t0(i8);
        } else if (iM36978q0 == mo19371W()) {
            m36972u0(i8);
        } else {
            m36974x0(iM36978q0, i8);
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m36976z0(long j8, int i8) {
        long currentPosition = getCurrentPosition() + j8;
        long duration = getDuration();
        if (duration != -9223372036854775807L) {
            currentPosition = Math.min(currentPosition, duration);
        }
        m36973w0(Math.max(currentPosition, 0L), i8);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: A */
    public final void mo36777A() {
        m36974x0(mo19371W(), 4);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m36977B0(List list) {
        mo19353B(list, true);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: C */
    public final boolean mo36778C() {
        return m36979r0() != -1;
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: F */
    public final void mo36779F(long j8) {
        m36973w0(j8, 5);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: H */
    public final void mo36780H() {
        if (mo19383e0().m36846q() || mo19377c()) {
            m36971t0(7);
            return;
        }
        boolean zMo36778C = mo36778C();
        if (mo36795p0() && !mo36781O()) {
            if (zMo36778C) {
                m36969A0(7);
                return;
            } else {
                m36971t0(7);
                return;
            }
        }
        if (!zMo36778C || getCurrentPosition() > mo19398s()) {
            m36973w0(0L, 7);
        } else {
            m36969A0(7);
        }
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: O */
    public final boolean mo36781O() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        return !abstractC7856NMo19383e0.m36846q() && abstractC7856NMo19383e0.m36845n(mo19371W(), this.f34758a).f34529h;
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: T */
    public final boolean mo36782T() {
        return m36978q0() != -1;
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: X */
    public final boolean mo36783X(int i8) {
        return mo19391l().m36798b(i8);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: a0 */
    public final boolean mo36784a0() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        return !abstractC7856NMo19383e0.m36846q() && abstractC7856NMo19383e0.m36845n(mo19371W(), this.f34758a).f34530i;
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: d0 */
    public final void mo36785d0(C7843A c7843a) {
        m36977B0(AbstractC1451w.m6716C(c7843a));
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: g */
    public final void mo36786g() {
        mo19359J(true);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: h */
    public final void mo36787h(float f9) {
        mo19380d(mo19382e().m36776b(f9));
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: i */
    public final long mo36788i() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        if (abstractC7856NMo19383e0.m36846q() || abstractC7856NMo19383e0.m36845n(mo19371W(), this.f34758a).f34527f == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (this.f34758a.m36868a() - this.f34758a.f34527f) - mo19361L();
    }

    @Override // p463y0.InterfaceC7852J
    public final boolean isPlaying() {
        return mo19366Q() == 3 && mo19393n() && mo19376b0() == 0;
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: j0 */
    public final void mo36789j0() {
        if (mo19383e0().m36846q() || mo19377c()) {
            m36971t0(9);
            return;
        }
        if (mo36782T()) {
            m36975y0(9);
        } else if (mo36795p0() && mo36784a0()) {
            m36974x0(mo19371W(), 9);
        } else {
            m36971t0(9);
        }
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: k */
    public final void mo36790k(int i8, long j8) {
        mo19401v0(i8, j8, 10, false);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: k0 */
    public final void mo36791k0() {
        m36976z0(mo19360K(), 12);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: m0 */
    public final void mo36792m0() {
        m36976z0(-mo19395o0(), 11);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: o */
    public final void mo36793o() {
        mo19357G(0, Integer.MAX_VALUE);
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: p */
    public final C7843A mo36794p() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        if (abstractC7856NMo19383e0.m36846q()) {
            return null;
        }
        return abstractC7856NMo19383e0.m36845n(mo19371W(), this.f34758a).f34524c;
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: p0 */
    public final boolean mo36795p0() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        return !abstractC7856NMo19383e0.m36846q() && abstractC7856NMo19383e0.m36845n(mo19371W(), this.f34758a).m36873f();
    }

    @Override // p463y0.InterfaceC7852J
    public final void pause() {
        mo19359J(false);
    }

    /* JADX INFO: renamed from: q0 */
    public final int m36978q0() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        if (abstractC7856NMo19383e0.m36846q()) {
            return -1;
        }
        return abstractC7856NMo19383e0.mo2858e(mo19371W(), m36970s0(), mo19386g0());
    }

    /* JADX INFO: renamed from: r0 */
    public final int m36979r0() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        if (abstractC7856NMo19383e0.m36846q()) {
            return -1;
        }
        return abstractC7856NMo19383e0.mo2861l(mo19371W(), m36970s0(), mo19386g0());
    }

    @Override // p463y0.InterfaceC7852J
    /* JADX INFO: renamed from: u */
    public final long mo36796u() {
        AbstractC7856N abstractC7856NMo19383e0 = mo19383e0();
        if (abstractC7856NMo19383e0.m36846q()) {
            return -9223372036854775807L;
        }
        return abstractC7856NMo19383e0.m36845n(mo19371W(), this.f34758a).m36871d();
    }

    /* JADX INFO: renamed from: v0 */
    protected abstract void mo19401v0(int i8, long j8, int i9, boolean z8);
}
