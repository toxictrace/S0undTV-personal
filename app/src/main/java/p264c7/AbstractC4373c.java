package p264c7;

import java.io.Closeable;
import java.io.IOException;
import p160R6.AbstractC2269a;

/* JADX INFO: renamed from: c7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4373c {
    /* JADX INFO: renamed from: a */
    public static final void m22937a(Closeable closeable, Throwable th) throws IOException {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                AbstractC2269a.m10681a(th, th2);
            }
        }
    }
}
