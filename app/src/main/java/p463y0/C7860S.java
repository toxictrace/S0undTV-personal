package p463y0;

import java.util.Arrays;
import java.util.List;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1451w;
import p131O4.AbstractC1791a;

/* JADX INFO: renamed from: y0.S */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7860S {

    /* JADX INFO: renamed from: b */
    public static final C7860S f34669b = new C7860S(AbstractC1451w.m6715B());

    /* JADX INFO: renamed from: c */
    private static final String f34670c = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: a */
    private final AbstractC1451w f34671a;

    /* JADX INFO: renamed from: y0.S$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: f */
        private static final String f34672f = AbstractC0144e0.m337I0(0);

        /* JADX INFO: renamed from: g */
        private static final String f34673g = AbstractC0144e0.m337I0(1);

        /* JADX INFO: renamed from: h */
        private static final String f34674h = AbstractC0144e0.m337I0(3);

        /* JADX INFO: renamed from: i */
        private static final String f34675i = AbstractC0144e0.m337I0(4);

        /* JADX INFO: renamed from: a */
        public final int f34676a;

        /* JADX INFO: renamed from: b */
        private final C7857O f34677b;

        /* JADX INFO: renamed from: c */
        private final boolean f34678c;

        /* JADX INFO: renamed from: d */
        private final int[] f34679d;

        /* JADX INFO: renamed from: e */
        private final boolean[] f34680e;

        public a(C7857O c7857o, boolean z8, int[] iArr, boolean[] zArr) {
            int i8 = c7857o.f34540a;
            this.f34676a = i8;
            boolean z9 = false;
            AbstractC1315o.m5650d(i8 == iArr.length && i8 == zArr.length);
            this.f34677b = c7857o;
            if (z8 && i8 > 1) {
                z9 = true;
            }
            this.f34678c = z9;
            this.f34679d = (int[]) iArr.clone();
            this.f34680e = (boolean[]) zArr.clone();
        }

        /* JADX INFO: renamed from: a */
        public C7857O m36929a() {
            return this.f34677b;
        }

        /* JADX INFO: renamed from: b */
        public C7889x m36930b(int i8) {
            return this.f34677b.m36879a(i8);
        }

        /* JADX INFO: renamed from: c */
        public int m36931c() {
            return this.f34677b.f34542c;
        }

        /* JADX INFO: renamed from: d */
        public boolean m36932d() {
            return this.f34678c;
        }

        /* JADX INFO: renamed from: e */
        public boolean m36933e() {
            return AbstractC1791a.m8527a(this.f34680e, true);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f34678c == aVar.f34678c && this.f34677b.equals(aVar.f34677b) && Arrays.equals(this.f34679d, aVar.f34679d) && Arrays.equals(this.f34680e, aVar.f34680e)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public boolean m36934f(boolean z8) {
            for (int i8 = 0; i8 < this.f34679d.length; i8++) {
                if (m36937i(i8, z8)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: g */
        public boolean m36935g(int i8) {
            return this.f34680e[i8];
        }

        /* JADX INFO: renamed from: h */
        public boolean m36936h(int i8) {
            return m36937i(i8, false);
        }

        public int hashCode() {
            return (((((this.f34677b.hashCode() * 31) + (this.f34678c ? 1 : 0)) * 31) + Arrays.hashCode(this.f34679d)) * 31) + Arrays.hashCode(this.f34680e);
        }

        /* JADX INFO: renamed from: i */
        public boolean m36937i(int i8, boolean z8) {
            int i9 = this.f34679d[i8];
            if (i9 != 4) {
                return z8 && i9 == 3;
            }
            return true;
        }
    }

    public C7860S(List list) {
        this.f34671a = AbstractC1451w.m6729x(list);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC1451w m36924a() {
        return this.f34671a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36925b() {
        return this.f34671a.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public boolean m36926c(int i8) {
        for (int i9 = 0; i9 < this.f34671a.size(); i9++) {
            a aVar = (a) this.f34671a.get(i9);
            if (aVar.m36933e() && aVar.m36931c() == i8) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public boolean m36927d(int i8) {
        return m36928e(i8, false);
    }

    /* JADX INFO: renamed from: e */
    public boolean m36928e(int i8, boolean z8) {
        for (int i9 = 0; i9 < this.f34671a.size(); i9++) {
            if (((a) this.f34671a.get(i9)).m36931c() == i8 && ((a) this.f34671a.get(i9)).m36934f(z8)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7860S.class != obj.getClass()) {
            return false;
        }
        return this.f34671a.equals(((C7860S) obj).f34671a);
    }

    public int hashCode() {
        return this.f34671a.hashCode();
    }
}
