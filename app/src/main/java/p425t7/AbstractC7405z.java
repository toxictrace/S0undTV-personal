package p425t7;

import p205W6.InterfaceC2721i;
import p416s7.EnumC7269a;
import p434u7.C7463h;
import p443v7.C7615E;

/* JADX INFO: renamed from: t7.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7405z {

    /* JADX INFO: renamed from: a */
    public static final C7615E f32059a = new C7615E("NO_VALUE");

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7400u m34828a(int i8, int i9, EnumC7269a enumC7269a) {
        if (i8 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i8).toString());
        }
        if (i9 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i9).toString());
        }
        if (i8 > 0 || i9 > 0 || enumC7269a == EnumC7269a.SUSPEND) {
            int i10 = i9 + i8;
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
            return new C7404y(i8, i10, enumC7269a);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC7269a).toString());
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC7384e m34831d(InterfaceC7403x interfaceC7403x, InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return ((i8 == 0 || i8 == -3) && enumC7269a == EnumC7269a.SUSPEND) ? interfaceC7403x : new C7463h(interfaceC7403x, interfaceC2721i, i8, enumC7269a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Object m34832e(Object[] objArr, long j8) {
        return objArr[((int) j8) & (objArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m34833f(Object[] objArr, long j8, Object obj) {
        objArr[((int) j8) & (objArr.length - 1)] = obj;
    }
}
