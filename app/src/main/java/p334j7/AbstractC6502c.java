package p334j7;

import java.io.Serializable;
import p232Z6.AbstractC3122b;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: j7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6502c {

    /* JADX INFO: renamed from: n */
    public static final a f28681n = new a(null);

    /* JADX INFO: renamed from: o */
    private static final AbstractC6502c f28682o = AbstractC3122b.f12858a.mo14226b();

    /* JADX INFO: renamed from: j7.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6502c implements Serializable {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        @Override // p334j7.AbstractC6502c
        /* JADX INFO: renamed from: b */
        public int mo31839b(int i8) {
            return AbstractC6502c.f28682o.mo31839b(i8);
        }

        @Override // p334j7.AbstractC6502c
        /* JADX INFO: renamed from: c */
        public int mo31840c() {
            return AbstractC6502c.f28682o.mo31840c();
        }

        @Override // p334j7.AbstractC6502c
        /* JADX INFO: renamed from: d */
        public int mo31841d(int i8) {
            return AbstractC6502c.f28682o.mo31841d(i8);
        }

        @Override // p334j7.AbstractC6502c
        /* JADX INFO: renamed from: e */
        public int mo31845e(int i8, int i9) {
            return AbstractC6502c.f28682o.mo31845e(i8, i9);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo31839b(int i8);

    /* JADX INFO: renamed from: c */
    public abstract int mo31840c();

    /* JADX INFO: renamed from: d */
    public abstract int mo31841d(int i8);

    /* JADX INFO: renamed from: e */
    public int mo31845e(int i8, int i9) {
        int iMo31840c;
        int i10;
        int iMo31839b;
        AbstractC6503d.m31847b(i8, i9);
        int i11 = i9 - i8;
        if (i11 > 0 || i11 == Integer.MIN_VALUE) {
            if (((-i11) & i11) == i11) {
                iMo31839b = mo31839b(AbstractC6503d.m31848c(i11));
            } else {
                do {
                    iMo31840c = mo31840c() >>> 1;
                    i10 = iMo31840c % i11;
                } while ((iMo31840c - i10) + (i11 - 1) < 0);
                iMo31839b = i10;
            }
            return i8 + iMo31839b;
        }
        while (true) {
            int iMo31840c2 = mo31840c();
            if (i8 <= iMo31840c2 && iMo31840c2 < i9) {
                return iMo31840c2;
            }
        }
    }
}
