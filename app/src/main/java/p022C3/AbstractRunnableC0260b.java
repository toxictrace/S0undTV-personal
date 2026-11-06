package p022C3;

import android.view.View;
import p049F3.C0485d;
import p049F3.C0486e;
import p049F3.C0488g;

/* JADX INFO: renamed from: C3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractRunnableC0260b extends C0485d.b implements Runnable {

    /* JADX INFO: renamed from: p */
    private C0488g f1016p;

    /* JADX INFO: renamed from: q */
    private C0486e f1017q;

    /* JADX INFO: renamed from: r */
    private final float[] f1018r = new float[2];

    /* JADX INFO: renamed from: s */
    private float f1019s;

    /* JADX INFO: renamed from: t */
    private float f1020t;
    private View view;

    public AbstractRunnableC0260b(C0488g c0488g, float f9, float f10, C0486e c0486e, View view) {
        this.f1016p = c0488g;
        this.f1017q = c0486e;
        this.view = view;
        this.f1019s = f9;
        this.f1020t = f10;
    }

    /* JADX INFO: renamed from: d */
    protected final float[] m1099d() {
        return this.f1018r;
    }

    /* JADX INFO: renamed from: e */
    protected final C0486e m1100e() {
        return this.f1017q;
    }

    /* JADX INFO: renamed from: f */
    protected final View m1101f() {
        return this.view;
    }

    /* JADX INFO: renamed from: g */
    protected final C0488g m1102g() {
        return this.f1016p;
    }

    /* JADX INFO: renamed from: h */
    public final float m1103h() {
        return this.f1019s;
    }

    /* JADX INFO: renamed from: i */
    public final float m1104i() {
        return this.f1020t;
    }

    /* JADX INFO: renamed from: j */
    public final void m1105j() {
        this.f1016p = null;
        this.f1017q = null;
        this.view = null;
    }

    /* JADX INFO: renamed from: k */
    protected final void m1106k(C0486e c0486e) {
        this.f1017q = c0486e;
    }

    /* JADX INFO: renamed from: l */
    protected final void m1107l(View view) {
        this.view = view;
    }

    /* JADX INFO: renamed from: m */
    protected final void m1108m(C0488g c0488g) {
        this.f1016p = c0488g;
    }

    /* JADX INFO: renamed from: n */
    protected final void m1109n(float f9) {
        this.f1019s = f9;
    }

    /* JADX INFO: renamed from: o */
    protected final void m1110o(float f9) {
        this.f1020t = f9;
    }
}
