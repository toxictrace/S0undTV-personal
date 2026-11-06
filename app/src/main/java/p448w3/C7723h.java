package p448w3;

import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: w3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7723h extends AbstractC7716a {

    /* JADX INFO: renamed from: P */
    private float f33247P;

    /* JADX INFO: renamed from: Q */
    private boolean f33248Q;

    /* JADX INFO: renamed from: L */
    private int f33243L = 1;

    /* JADX INFO: renamed from: M */
    private int f33244M = 1;

    /* JADX INFO: renamed from: N */
    private int f33245N = 1;

    /* JADX INFO: renamed from: O */
    private int f33246O = 1;

    /* JADX INFO: renamed from: R */
    private a f33249R = a.TOP;

    /* JADX INFO: renamed from: w3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        TOP,
        BOTTOM,
        BOTH_SIDED,
        TOP_INSIDE,
        BOTTOM_INSIDE;


        /* JADX INFO: renamed from: t */
        private static final /* synthetic */ InterfaceC2980a f33256t = AbstractC2981b.m13799a(m35560b());
    }

    public C7723h() {
        m35502k(4.0f);
    }

    /* JADX INFO: renamed from: d0 */
    public final int m35549d0() {
        return this.f33246O;
    }

    /* JADX INFO: renamed from: e0 */
    public final int m35550e0() {
        return this.f33245N;
    }

    /* JADX INFO: renamed from: f0 */
    public final float m35551f0() {
        return this.f33247P;
    }

    /* JADX INFO: renamed from: g0 */
    public final a m35552g0() {
        return this.f33249R;
    }

    /* JADX INFO: renamed from: h0 */
    public final boolean m35553h0() {
        return this.f33248Q;
    }

    /* JADX INFO: renamed from: i0 */
    public final void m35554i0(boolean z8) {
        this.f33248Q = z8;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m35555j0(int i8) {
        this.f33244M = i8;
    }

    /* JADX INFO: renamed from: k0 */
    public final void m35556k0(int i8) {
        this.f33246O = i8;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m35557l0(int i8) {
        this.f33245N = i8;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m35558m0(int i8) {
        this.f33243L = i8;
    }

    /* JADX INFO: renamed from: n0 */
    public final void m35559n0(a aVar) {
        AbstractC6232n.m31003e(aVar, "<set-?>");
        this.f33249R = aVar;
    }
}
