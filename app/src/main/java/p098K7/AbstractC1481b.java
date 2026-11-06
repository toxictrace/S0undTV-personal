package p098K7;

import java.nio.charset.Charset;
import p089J7.C1331C;
import p089J7.C1352j;
import p089J7.C1355m;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p305g7.AbstractC6232n;
import p379o7.C6807d;

/* JADX INFO: renamed from: K7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1481b {
    /* JADX INFO: renamed from: a */
    public static final Charset m6866a(C1331C c1331c) {
        Charset charsetM5772d;
        return (c1331c == null || (charsetM5772d = C1331C.m5772d(c1331c, null, 1, null)) == null) ? C6807d.f29674b : charsetM5772d;
    }

    /* JADX INFO: renamed from: b */
    public static final C2282n m6867b(C1331C c1331c) {
        Charset charset = C6807d.f29674b;
        if (c1331c != null) {
            Charset charsetM5772d = C1331C.m5772d(c1331c, null, 1, null);
            if (charsetM5772d == null) {
                c1331c = C1331C.f5239e.m5777b(c1331c + "; charset=utf-8");
            } else {
                charset = charsetM5772d;
            }
        }
        return AbstractC2287s.m10704a(charset, c1331c);
    }

    /* JADX INFO: renamed from: c */
    public static final String[] m6868c(C1355m c1355m, String[] strArr) {
        AbstractC6232n.m31003e(c1355m, "<this>");
        AbstractC6232n.m31003e(strArr, "socketEnabledCipherSuites");
        return c1355m.m6075d() != null ? AbstractC1489j.m6942w(c1355m.m6075d(), strArr, C1352j.f5536b.m6069c()) : strArr;
    }
}
