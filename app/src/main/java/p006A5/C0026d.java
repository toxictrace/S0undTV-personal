package p006A5;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: A5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0026d {

    /* JADX INFO: renamed from: b */
    private static volatile C0026d f145b;

    /* JADX INFO: renamed from: a */
    private final Set f146a = new HashSet();

    C0026d() {
    }

    /* JADX INFO: renamed from: a */
    public static C0026d m79a() {
        C0026d c0026d;
        C0026d c0026d2 = f145b;
        if (c0026d2 != null) {
            return c0026d2;
        }
        synchronized (C0026d.class) {
            try {
                c0026d = f145b;
                if (c0026d == null) {
                    c0026d = new C0026d();
                    f145b = c0026d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0026d;
    }

    /* JADX INFO: renamed from: b */
    Set m80b() {
        Set setUnmodifiableSet;
        synchronized (this.f146a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f146a);
        }
        return setUnmodifiableSet;
    }
}
