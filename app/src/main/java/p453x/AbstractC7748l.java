package p453x;

import java.util.HashSet;
import p462y.C7828b;

/* JADX INFO: renamed from: x.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7748l extends AbstractC7746j {

    /* JADX INFO: renamed from: N0 */
    private int f33535N0 = 0;

    /* JADX INFO: renamed from: O0 */
    private int f33536O0 = 0;

    /* JADX INFO: renamed from: P0 */
    private int f33537P0 = 0;

    /* JADX INFO: renamed from: Q0 */
    private int f33538Q0 = 0;

    /* JADX INFO: renamed from: R0 */
    private int f33539R0 = 0;

    /* JADX INFO: renamed from: S0 */
    private int f33540S0 = 0;

    /* JADX INFO: renamed from: T0 */
    private int f33541T0 = 0;

    /* JADX INFO: renamed from: U0 */
    private int f33542U0 = 0;

    /* JADX INFO: renamed from: V0 */
    private boolean f33543V0 = false;

    /* JADX INFO: renamed from: W0 */
    private int f33544W0 = 0;

    /* JADX INFO: renamed from: X0 */
    private int f33545X0 = 0;

    /* JADX INFO: renamed from: Y0 */
    protected C7828b.a f33546Y0 = new C7828b.a();

    /* JADX INFO: renamed from: Z0 */
    C7828b.b f33547Z0 = null;

    /* JADX INFO: renamed from: A1 */
    public int m35894A1() {
        return this.f33541T0;
    }

    /* JADX INFO: renamed from: B1 */
    public int m35895B1() {
        return this.f33542U0;
    }

    /* JADX INFO: renamed from: C1 */
    public int m35896C1() {
        return this.f33535N0;
    }

    /* JADX INFO: renamed from: D1 */
    public abstract void mo35850D1(int i8, int i9, int i10, int i11);

    /* JADX INFO: renamed from: E1 */
    protected void m35897E1(C7741e c7741e, C7741e.b bVar, int i8, C7741e.b bVar2, int i9) {
        while (this.f33547Z0 == null && m35698K() != null) {
            this.f33547Z0 = ((C7742f) m35698K()).m35799K1();
        }
        C7828b.a aVar = this.f33546Y0;
        aVar.f34092a = bVar;
        aVar.f34093b = bVar2;
        aVar.f34094c = i8;
        aVar.f34095d = i9;
        this.f33547Z0.mo15656b(c7741e, aVar);
        c7741e.m35755l1(this.f33546Y0.f34096e);
        c7741e.m35703M0(this.f33546Y0.f34097f);
        c7741e.m35701L0(this.f33546Y0.f34099h);
        c7741e.m35681B0(this.f33546Y0.f34098g);
    }

    /* JADX INFO: renamed from: F1 */
    protected boolean m35898F1() {
        C7741e c7741e = this.f33393a0;
        C7828b.b bVarM35799K1 = c7741e != null ? ((C7742f) c7741e).m35799K1() : null;
        if (bVarM35799K1 == null) {
            return false;
        }
        for (int i8 = 0; i8 < this.f33533M0; i8++) {
            C7741e c7741e2 = this.f33532L0[i8];
            if (c7741e2 != null && !(c7741e2 instanceof C7744h)) {
                C7741e.b bVarM35776u = c7741e2.m35776u(0);
                C7741e.b bVarM35776u2 = c7741e2.m35776u(1);
                C7741e.b bVar = C7741e.b.MATCH_CONSTRAINT;
                if (bVarM35776u != bVar || c7741e2.f33436w == 1 || bVarM35776u2 != bVar || c7741e2.f33438x == 1) {
                    if (bVarM35776u == bVar) {
                        bVarM35776u = C7741e.b.WRAP_CONTENT;
                    }
                    if (bVarM35776u2 == bVar) {
                        bVarM35776u2 = C7741e.b.WRAP_CONTENT;
                    }
                    C7828b.a aVar = this.f33546Y0;
                    aVar.f34092a = bVarM35776u;
                    aVar.f34093b = bVarM35776u2;
                    aVar.f34094c = c7741e2.m35720W();
                    this.f33546Y0.f34095d = c7741e2.m35782x();
                    bVarM35799K1.mo15656b(c7741e2, this.f33546Y0);
                    c7741e2.m35755l1(this.f33546Y0.f34096e);
                    c7741e2.m35703M0(this.f33546Y0.f34097f);
                    c7741e2.m35681B0(this.f33546Y0.f34098g);
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: G1 */
    public boolean m35899G1() {
        return this.f33543V0;
    }

    /* JADX INFO: renamed from: H1 */
    protected void m35900H1(boolean z8) {
        this.f33543V0 = z8;
    }

    /* JADX INFO: renamed from: I1 */
    public void m35901I1(int i8, int i9) {
        this.f33544W0 = i8;
        this.f33545X0 = i9;
    }

    /* JADX INFO: renamed from: J1 */
    public void m35902J1(int i8) {
        this.f33537P0 = i8;
        this.f33535N0 = i8;
        this.f33538Q0 = i8;
        this.f33536O0 = i8;
        this.f33539R0 = i8;
        this.f33540S0 = i8;
    }

    /* JADX INFO: renamed from: K1 */
    public void m35903K1(int i8) {
        this.f33536O0 = i8;
    }

    /* JADX INFO: renamed from: L1 */
    public void m35904L1(int i8) {
        this.f33540S0 = i8;
    }

    /* JADX INFO: renamed from: M1 */
    public void m35905M1(int i8) {
        this.f33537P0 = i8;
        this.f33541T0 = i8;
    }

    /* JADX INFO: renamed from: N1 */
    public void m35906N1(int i8) {
        this.f33538Q0 = i8;
        this.f33542U0 = i8;
    }

    /* JADX INFO: renamed from: O1 */
    public void m35907O1(int i8) {
        this.f33539R0 = i8;
        this.f33541T0 = i8;
        this.f33542U0 = i8;
    }

    /* JADX INFO: renamed from: P1 */
    public void m35908P1(int i8) {
        this.f33535N0 = i8;
    }

    @Override // p453x.AbstractC7746j, p453x.InterfaceC7745i
    /* JADX INFO: renamed from: b */
    public void mo35888b(C7742f c7742f) {
        m35910v1();
    }

    /* JADX INFO: renamed from: u1 */
    public void m35909u1(boolean z8) {
        int i8 = this.f33539R0;
        if (i8 > 0 || this.f33540S0 > 0) {
            if (z8) {
                this.f33541T0 = this.f33540S0;
                this.f33542U0 = i8;
            } else {
                this.f33541T0 = i8;
                this.f33542U0 = this.f33540S0;
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    public void m35910v1() {
        for (int i8 = 0; i8 < this.f33533M0; i8++) {
            C7741e c7741e = this.f33532L0[i8];
            if (c7741e != null) {
                c7741e.m35719V0(true);
            }
        }
    }

    /* JADX INFO: renamed from: w1 */
    public boolean m35911w1(HashSet hashSet) {
        for (int i8 = 0; i8 < this.f33533M0; i8++) {
            if (hashSet.contains(this.f33532L0[i8])) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x1 */
    public int m35912x1() {
        return this.f33545X0;
    }

    /* JADX INFO: renamed from: y1 */
    public int m35913y1() {
        return this.f33544W0;
    }

    /* JADX INFO: renamed from: z1 */
    public int m35914z1() {
        return this.f33536O0;
    }
}
