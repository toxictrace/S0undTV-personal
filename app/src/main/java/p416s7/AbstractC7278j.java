package p416s7;

import p295f7.InterfaceC6123l;

/* JADX INFO: renamed from: s7.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7278j {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC7275g m34253a(int i8, EnumC7269a enumC7269a, InterfaceC6123l interfaceC6123l) {
        if (i8 == -2) {
            return enumC7269a == EnumC7269a.SUSPEND ? new C7273e(InterfaceC7275g.f31502m.m34250a(), interfaceC6123l) : new C7287s(1, enumC7269a, interfaceC6123l);
        }
        if (i8 == -1) {
            if (enumC7269a == EnumC7269a.SUSPEND) {
                return new C7287s(1, EnumC7269a.DROP_OLDEST, interfaceC6123l);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i8 == 0) {
            return enumC7269a == EnumC7269a.SUSPEND ? new C7273e(0, interfaceC6123l) : new C7287s(1, enumC7269a, interfaceC6123l);
        }
        if (i8 != Integer.MAX_VALUE) {
            return enumC7269a == EnumC7269a.SUSPEND ? new C7273e(i8, interfaceC6123l) : new C7287s(i8, enumC7269a, interfaceC6123l);
        }
        return new C7273e(Integer.MAX_VALUE, interfaceC6123l);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC7275g m34254b(int i8, EnumC7269a enumC7269a, InterfaceC6123l interfaceC6123l, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = 0;
        }
        if ((i9 & 2) != 0) {
            enumC7269a = EnumC7269a.SUSPEND;
        }
        if ((i9 & 4) != 0) {
            interfaceC6123l = null;
        }
        return m34253a(i8, enumC7269a, interfaceC6123l);
    }
}
