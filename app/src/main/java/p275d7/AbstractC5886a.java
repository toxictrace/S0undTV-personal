package p275d7;

import p045F.AbstractC0440e;
import p160R6.AbstractC2269a;

/* JADX INFO: renamed from: d7.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5886a {
    /* JADX INFO: renamed from: a */
    public static final void m29544a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                AbstractC0440e.m2031a(autoCloseable);
                return;
            }
            try {
                AbstractC0440e.m2031a(autoCloseable);
            } catch (Throwable th2) {
                AbstractC2269a.m10681a(th, th2);
            }
        }
    }
}
