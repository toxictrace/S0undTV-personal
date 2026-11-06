package p314h6;

import java.util.List;
import p204W5.C2697a;

/* JADX INFO: renamed from: h6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC6277a {
    /* JADX INFO: renamed from: a */
    static C2697a m31180a(List list) {
        int size = list.size() * 2;
        int i8 = size - 1;
        if (((C6278b) list.get(list.size() - 1)).m31183c() == null) {
            i8 = size - 2;
        }
        C2697a c2697a = new C2697a(i8 * 12);
        int i9 = 0;
        int iM30935b = ((C6278b) list.get(0)).m31183c().m30935b();
        for (int i10 = 11; i10 >= 0; i10--) {
            if (((1 << i10) & iM30935b) != 0) {
                c2697a.m12691u(i9);
            }
            i9++;
        }
        for (int i11 = 1; i11 < list.size(); i11++) {
            C6278b c6278b = (C6278b) list.get(i11);
            int iM30935b2 = c6278b.m31182b().m30935b();
            for (int i12 = 11; i12 >= 0; i12--) {
                if (((1 << i12) & iM30935b2) != 0) {
                    c2697a.m12691u(i9);
                }
                i9++;
            }
            if (c6278b.m31183c() != null) {
                int iM30935b3 = c6278b.m31183c().m30935b();
                for (int i13 = 11; i13 >= 0; i13--) {
                    if (((1 << i13) & iM30935b3) != 0) {
                        c2697a.m12691u(i9);
                    }
                    i9++;
                }
            }
        }
        return c2697a;
    }
}
