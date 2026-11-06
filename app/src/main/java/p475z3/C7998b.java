package p475z3;

import p448w3.C7724i;

/* JADX INFO: renamed from: z3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7998b {

    /* JADX INFO: renamed from: a */
    private final float f35432a;

    /* JADX INFO: renamed from: b */
    private final float f35433b;

    /* JADX INFO: renamed from: c */
    private float f35434c;

    /* JADX INFO: renamed from: d */
    private float f35435d;

    /* JADX INFO: renamed from: f */
    private final int f35437f;

    /* JADX INFO: renamed from: h */
    private C7724i.a f35439h;

    /* JADX INFO: renamed from: i */
    private float f35440i;

    /* JADX INFO: renamed from: j */
    private float f35441j;

    /* JADX INFO: renamed from: e */
    private int f35436e = -1;

    /* JADX INFO: renamed from: g */
    private int f35438g = -1;

    public C7998b(float f9, float f10, float f11, float f12, int i8, C7724i.a aVar) {
        this.f35432a = f9;
        this.f35433b = f10;
        this.f35434c = f11;
        this.f35435d = f12;
        this.f35437f = i8;
        this.f35439h = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m37502a(C7998b c7998b) {
        return c7998b != null && this.f35437f == c7998b.f35437f && this.f35432a == c7998b.f35432a && this.f35438g == c7998b.f35438g && this.f35436e == c7998b.f35436e;
    }

    /* JADX INFO: renamed from: b */
    public final C7724i.a m37503b() {
        return this.f35439h;
    }

    /* JADX INFO: renamed from: c */
    public final int m37504c() {
        return this.f35437f;
    }

    /* JADX INFO: renamed from: d */
    public final float m37505d() {
        return this.f35432a;
    }

    /* JADX INFO: renamed from: e */
    public final float m37506e() {
        return this.f35434c;
    }

    /* JADX INFO: renamed from: f */
    public final float m37507f() {
        return this.f35433b;
    }

    /* JADX INFO: renamed from: g */
    public final float m37508g() {
        return this.f35435d;
    }

    /* JADX INFO: renamed from: h */
    public final void m37509h(float f9, float f10) {
        this.f35440i = f9;
        this.f35441j = f10;
    }

    public String toString() {
        return "Highlight, x: " + this.f35432a + ", y: " + this.f35433b + ", dataSetIndex: " + this.f35437f + ", stackIndex (only stacked barentry): " + this.f35438g;
    }
}
