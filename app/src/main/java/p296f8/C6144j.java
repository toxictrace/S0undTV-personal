package p296f8;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f8.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6144j {

    /* JADX INFO: renamed from: d */
    private static final List f27343d = new ArrayList();

    /* JADX INFO: renamed from: a */
    Object f27344a;

    /* JADX INFO: renamed from: b */
    C6151q f27345b;

    /* JADX INFO: renamed from: c */
    C6144j f27346c;

    private C6144j(Object obj, C6151q c6151q) {
        this.f27344a = obj;
        this.f27345b = c6151q;
    }

    /* JADX INFO: renamed from: a */
    static C6144j m30743a(C6151q c6151q, Object obj) {
        List list = f27343d;
        synchronized (list) {
            try {
                int size = list.size();
                if (size <= 0) {
                    return new C6144j(obj, c6151q);
                }
                C6144j c6144j = (C6144j) list.remove(size - 1);
                c6144j.f27344a = obj;
                c6144j.f27345b = c6151q;
                c6144j.f27346c = null;
                return c6144j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    static void m30744b(C6144j c6144j) {
        c6144j.f27344a = null;
        c6144j.f27345b = null;
        c6144j.f27346c = null;
        List list = f27343d;
        synchronized (list) {
            try {
                if (list.size() < 10000) {
                    list.add(c6144j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
