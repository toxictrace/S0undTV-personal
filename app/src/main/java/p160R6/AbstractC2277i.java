package p160R6;

import p295f7.InterfaceC6112a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: R6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2277i {

    /* JADX INFO: renamed from: R6.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9614a;

        static {
            int[] iArr = new int[EnumC2279k.values().length];
            try {
                iArr[EnumC2279k.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2279k.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2279k.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9614a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC2275g m10686a(EnumC2279k enumC2279k, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(enumC2279k, "mode");
        AbstractC6232n.m31003e(interfaceC6112a, "initializer");
        int i8 = a.f9614a[enumC2279k.ordinal()];
        int i9 = 2;
        if (i8 == 1) {
            AbstractC6226h abstractC6226h = null;
            return new C2286r(interfaceC6112a, abstractC6226h, i9, abstractC6226h);
        }
        if (i8 == 2) {
            return new C2285q(interfaceC6112a);
        }
        if (i8 == 3) {
            return new C2268B(interfaceC6112a);
        }
        throw new C2280l();
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2275g m10687b(InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(interfaceC6112a, "initializer");
        AbstractC6226h abstractC6226h = null;
        return new C2286r(interfaceC6112a, abstractC6226h, 2, abstractC6226h);
    }
}
