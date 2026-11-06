package p397q6;

import p141P5.C1992s;

/* JADX INFO: renamed from: q6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6970d extends C1992s {

    /* JADX INFO: renamed from: c */
    private final float f30644c;

    /* JADX INFO: renamed from: d */
    private final int f30645d;

    C6970d(float f9, float f10, float f11) {
        this(f9, f10, f11, 1);
    }

    /* JADX INFO: renamed from: f */
    boolean m33016f(float f9, float f10, float f11) {
        if (Math.abs(f10 - m9451d()) > f9 || Math.abs(f11 - m9450c()) > f9) {
            return false;
        }
        float fAbs = Math.abs(f9 - this.f30644c);
        return fAbs <= 1.0f || fAbs <= this.f30644c;
    }

    /* JADX INFO: renamed from: g */
    C6970d m33017g(float f9, float f10, float f11) {
        int i8 = this.f30645d;
        int i9 = i8 + 1;
        float fM9450c = (i8 * m9450c()) + f10;
        float f12 = i9;
        return new C6970d(fM9450c / f12, ((this.f30645d * m9451d()) + f9) / f12, ((this.f30645d * this.f30644c) + f11) / f12, i9);
    }

    /* JADX INFO: renamed from: h */
    public int m33018h() {
        return this.f30645d;
    }

    /* JADX INFO: renamed from: i */
    public float m33019i() {
        return this.f30644c;
    }

    private C6970d(float f9, float f10, float f11, int i8) {
        super(f9, f10);
        this.f30644c = f11;
        this.f30645d = i8;
    }
}
