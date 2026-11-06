package p398q7;

import p160R6.C2280l;
import p205W6.AbstractC2719g;
import p205W6.InterfaceC2717e;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p295f7.InterfaceC6127p;
import p452w7.AbstractC7735a;
import p452w7.AbstractC7736b;

/* JADX INFO: renamed from: q7.Q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC7005Q {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: s */
    private static final /* synthetic */ InterfaceC2980a f30702s = AbstractC2981b.m13799a(m33201b());

    /* JADX INFO: renamed from: q7.Q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f30703a;

        static {
            int[] iArr = new int[EnumC7005Q.values().length];
            try {
                iArr[EnumC7005Q.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7005Q.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7005Q.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7005Q.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f30703a = iArr;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m33202f(InterfaceC6127p interfaceC6127p, Object obj, InterfaceC2717e interfaceC2717e) {
        int i8 = a.f30703a[ordinal()];
        if (i8 == 1) {
            AbstractC7735a.m35623c(interfaceC6127p, obj, interfaceC2717e);
            return;
        }
        if (i8 == 2) {
            AbstractC2719g.m12799a(interfaceC6127p, obj, interfaceC2717e);
        } else if (i8 == 3) {
            AbstractC7736b.m35626c(interfaceC6127p, obj, interfaceC2717e);
        } else if (i8 != 4) {
            throw new C2280l();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m33203i() {
        return this == LAZY;
    }
}
