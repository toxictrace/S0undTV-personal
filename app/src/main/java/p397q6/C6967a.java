package p397q6;

import p141P5.C1992s;

/* JADX INFO: renamed from: q6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6967a extends C1992s {

    /* JADX INFO: renamed from: c */
    private final float f30632c;

    C6967a(float f9, float f10, float f11) {
        super(f9, f10);
        this.f30632c = f11;
    }

    /* JADX INFO: renamed from: f */
    boolean m32999f(float f9, float f10, float f11) {
        if (Math.abs(f10 - m9451d()) > f9 || Math.abs(f11 - m9450c()) > f9) {
            return false;
        }
        float fAbs = Math.abs(f9 - this.f30632c);
        return fAbs <= 1.0f || fAbs <= this.f30632c;
    }

    /* JADX INFO: renamed from: g */
    C6967a m33000g(float f9, float f10, float f11) {
        return new C6967a((m9450c() + f10) / 2.0f, (m9451d() + f9) / 2.0f, (this.f30632c + f11) / 2.0f);
    }
}
