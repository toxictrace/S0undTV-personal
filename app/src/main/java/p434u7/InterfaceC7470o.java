package p434u7;

import p205W6.C2722j;
import p205W6.InterfaceC2721i;
import p416s7.EnumC7269a;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: u7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC7470o extends InterfaceC7384e {

    /* JADX INFO: renamed from: u7.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ InterfaceC7384e m35137a(InterfaceC7470o interfaceC7470o, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a, int i9, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i9 & 1) != 0) {
                interfaceC2721i = C2722j.f11421n;
            }
            if ((i9 & 2) != 0) {
                i8 = -3;
            }
            if ((i9 & 4) != 0) {
                enumC7269a = EnumC7269a.SUSPEND;
            }
            return interfaceC7470o.mo34712c(interfaceC2721i, i8, enumC7269a);
        }
    }

    /* JADX INFO: renamed from: c */
    InterfaceC7384e mo34712c(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a);
}
