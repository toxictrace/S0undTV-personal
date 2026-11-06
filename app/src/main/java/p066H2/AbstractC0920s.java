package p066H2;

import android.graphics.Color;
import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;
import p075I2.AbstractC1111c;

/* JADX INFO: renamed from: H2.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0920s {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1111c.a f3583a = AbstractC1111c.a.m4974a("x", "y");

    /* JADX INFO: renamed from: H2.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f3584a;

        static {
            int[] iArr = new int[AbstractC1111c.b.values().length];
            f3584a = iArr;
            try {
                iArr[AbstractC1111c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3584a[AbstractC1111c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3584a[AbstractC1111c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static PointF m4020a(AbstractC1111c abstractC1111c, float f9) {
        abstractC1111c.mo4962b();
        float fMo4972v = (float) abstractC1111c.mo4972v();
        float fMo4972v2 = (float) abstractC1111c.mo4972v();
        while (abstractC1111c.mo4960Y() != AbstractC1111c.b.END_ARRAY) {
            abstractC1111c.mo4968k0();
        }
        abstractC1111c.mo4967k();
        return new PointF(fMo4972v * f9, fMo4972v2 * f9);
    }

    /* JADX INFO: renamed from: b */
    private static PointF m4021b(AbstractC1111c abstractC1111c, float f9) {
        float fMo4972v = (float) abstractC1111c.mo4972v();
        float fMo4972v2 = (float) abstractC1111c.mo4972v();
        while (abstractC1111c.mo4970n()) {
            abstractC1111c.mo4968k0();
        }
        return new PointF(fMo4972v * f9, fMo4972v2 * f9);
    }

    /* JADX INFO: renamed from: c */
    private static PointF m4022c(AbstractC1111c abstractC1111c, float f9) {
        abstractC1111c.mo4963c();
        float fM4026g = 0.0f;
        float fM4026g2 = 0.0f;
        while (abstractC1111c.mo4970n()) {
            int iMo4964c0 = abstractC1111c.mo4964c0(f3583a);
            if (iMo4964c0 == 0) {
                fM4026g = m4026g(abstractC1111c);
            } else if (iMo4964c0 != 1) {
                abstractC1111c.mo4965d0();
                abstractC1111c.mo4968k0();
            } else {
                fM4026g2 = m4026g(abstractC1111c);
            }
        }
        abstractC1111c.mo4969m();
        return new PointF(fM4026g * f9, fM4026g2 * f9);
    }

    /* JADX INFO: renamed from: d */
    static int m4023d(AbstractC1111c abstractC1111c) {
        abstractC1111c.mo4962b();
        int iMo4972v = (int) (abstractC1111c.mo4972v() * 255.0d);
        int iMo4972v2 = (int) (abstractC1111c.mo4972v() * 255.0d);
        int iMo4972v3 = (int) (abstractC1111c.mo4972v() * 255.0d);
        while (abstractC1111c.mo4970n()) {
            abstractC1111c.mo4968k0();
        }
        abstractC1111c.mo4967k();
        return Color.argb(255, iMo4972v, iMo4972v2, iMo4972v3);
    }

    /* JADX INFO: renamed from: e */
    static PointF m4024e(AbstractC1111c abstractC1111c, float f9) {
        int i8 = a.f3584a[abstractC1111c.mo4960Y().ordinal()];
        if (i8 == 1) {
            return m4021b(abstractC1111c, f9);
        }
        if (i8 == 2) {
            return m4020a(abstractC1111c, f9);
        }
        if (i8 == 3) {
            return m4022c(abstractC1111c, f9);
        }
        throw new IllegalArgumentException("Unknown point starts with " + abstractC1111c.mo4960Y());
    }

    /* JADX INFO: renamed from: f */
    static List m4025f(AbstractC1111c abstractC1111c, float f9) {
        ArrayList arrayList = new ArrayList();
        abstractC1111c.mo4962b();
        while (abstractC1111c.mo4960Y() == AbstractC1111c.b.BEGIN_ARRAY) {
            abstractC1111c.mo4962b();
            arrayList.add(m4024e(abstractC1111c, f9));
            abstractC1111c.mo4967k();
        }
        abstractC1111c.mo4967k();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    static float m4026g(AbstractC1111c abstractC1111c) {
        AbstractC1111c.b bVarMo4960Y = abstractC1111c.mo4960Y();
        int i8 = a.f3584a[bVarMo4960Y.ordinal()];
        if (i8 == 1) {
            return (float) abstractC1111c.mo4972v();
        }
        if (i8 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarMo4960Y);
        }
        abstractC1111c.mo4962b();
        float fMo4972v = (float) abstractC1111c.mo4972v();
        while (abstractC1111c.mo4970n()) {
            abstractC1111c.mo4968k0();
        }
        abstractC1111c.mo4967k();
        return fMo4972v;
    }
}
