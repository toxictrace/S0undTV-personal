package p425t7;

import p416s7.EnumC7269a;
import p434u7.C7463h;
import p434u7.InterfaceC7470o;

/* JADX INFO: renamed from: t7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7390k {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7384e m34765a(InterfaceC7384e interfaceC7384e, int i8, EnumC7269a enumC7269a) {
        if (i8 < 0 && i8 != -2 && i8 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i8).toString());
        }
        if (i8 == -1 && enumC7269a != EnumC7269a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i8 == -1) {
            enumC7269a = EnumC7269a.DROP_OLDEST;
            i8 = 0;
        }
        int i9 = i8;
        EnumC7269a enumC7269a2 = enumC7269a;
        return interfaceC7384e instanceof InterfaceC7470o ? InterfaceC7470o.a.m35137a((InterfaceC7470o) interfaceC7384e, null, i9, enumC7269a2, 1, null) : new C7463h(interfaceC7384e, null, i9, enumC7269a2, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC7384e m34766b(InterfaceC7384e interfaceC7384e, int i8, EnumC7269a enumC7269a, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = -2;
        }
        if ((i9 & 2) != 0) {
            enumC7269a = EnumC7269a.SUSPEND;
        }
        return AbstractC7386g.m34732a(interfaceC7384e, i8, enumC7269a);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC7384e m34767c(InterfaceC7384e interfaceC7384e) {
        return m34766b(interfaceC7384e, -1, null, 2, null);
    }
}
