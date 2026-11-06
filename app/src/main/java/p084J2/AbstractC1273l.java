package p084J2;

import android.graphics.Path;
import android.graphics.PointF;
import java.util.List;
import p021C2.C0250a;
import p021C2.C0254e;
import p039E2.C0389o;
import p465y2.InterfaceC7903k;

/* JADX INFO: renamed from: J2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1273l {

    /* JADX INFO: renamed from: a */
    private static final PointF f5081a = new PointF();

    /* JADX INFO: renamed from: a */
    public static PointF m5491a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    /* JADX INFO: renamed from: b */
    public static float m5492b(float f9, float f10, float f11) {
        return Math.max(f10, Math.min(f11, f9));
    }

    /* JADX INFO: renamed from: c */
    public static int m5493c(int i8, int i9, int i10) {
        return Math.max(i9, Math.min(i10, i8));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5494d(float f9, float f10, float f11) {
        return f9 >= f10 && f9 <= f11;
    }

    /* JADX INFO: renamed from: e */
    private static int m5495e(int i8, int i9) {
        int i10 = i8 / i9;
        return (((i8 ^ i9) >= 0) || i8 % i9 == 0) ? i10 : i10 - 1;
    }

    /* JADX INFO: renamed from: f */
    static int m5496f(float f9, float f10) {
        return m5497g((int) f9, (int) f10);
    }

    /* JADX INFO: renamed from: g */
    private static int m5497g(int i8, int i9) {
        return i8 - (i9 * m5495e(i8, i9));
    }

    /* JADX INFO: renamed from: h */
    public static void m5498h(C0389o c0389o, Path path) {
        Path path2;
        path.reset();
        PointF pointFM1743b = c0389o.m1743b();
        path.moveTo(pointFM1743b.x, pointFM1743b.y);
        f5081a.set(pointFM1743b.x, pointFM1743b.y);
        int i8 = 0;
        while (i8 < c0389o.m1742a().size()) {
            C0250a c0250a = (C0250a) c0389o.m1742a().get(i8);
            PointF pointFM1063a = c0250a.m1063a();
            PointF pointFM1064b = c0250a.m1064b();
            PointF pointFM1065c = c0250a.m1065c();
            PointF pointF = f5081a;
            if (pointFM1063a.equals(pointF) && pointFM1064b.equals(pointFM1065c)) {
                path.lineTo(pointFM1065c.x, pointFM1065c.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointFM1063a.x, pointFM1063a.y, pointFM1064b.x, pointFM1064b.y, pointFM1065c.x, pointFM1065c.y);
            }
            pointF.set(pointFM1065c.x, pointFM1065c.y);
            i8++;
            path = path2;
        }
        Path path3 = path;
        if (c0389o.m1745d()) {
            path3.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m5499i(float f9, float f10, float f11) {
        return f9 + (f11 * (f10 - f9));
    }

    /* JADX INFO: renamed from: j */
    public static int m5500j(int i8, int i9, float f9) {
        return (int) (i8 + (f9 * (i9 - i8)));
    }

    /* JADX INFO: renamed from: k */
    public static void m5501k(C0254e c0254e, int i8, List list, C0254e c0254e2, InterfaceC7903k interfaceC7903k) {
        if (c0254e.m1082c(interfaceC7903k.getName(), i8)) {
            list.add(c0254e2.m1081a(interfaceC7903k.getName()).m1087i(interfaceC7903k));
        }
    }
}
