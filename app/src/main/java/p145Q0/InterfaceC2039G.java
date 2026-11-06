package p145Q0;

import android.os.Handler;
import p064H0.C0767G1;
import p082J0.InterfaceC1183A;
import p082J0.InterfaceC1226v;
import p086J4.InterfaceC1321u;
import p181U0.InterfaceC2507b;
import p181U0.InterfaceC2509d;
import p181U0.InterfaceC2518m;
import p446w1.InterfaceC7679t;
import p463y0.AbstractC7856N;
import p463y0.C7843A;

/* JADX INFO: renamed from: Q0.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2039G {

    /* JADX INFO: renamed from: Q0.G$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        a mo9678a(InterfaceC7679t.a aVar);

        /* JADX INFO: renamed from: b */
        a mo9679b(int i8);

        /* JADX INFO: renamed from: c */
        a mo9680c(boolean z8);

        /* JADX INFO: renamed from: d */
        InterfaceC2039G mo9681d(C7843A c7843a);

        /* JADX INFO: renamed from: e */
        a mo9682e(InterfaceC1183A interfaceC1183A);

        /* JADX INFO: renamed from: f */
        a mo9683f(InterfaceC1321u interfaceC1321u);

        /* JADX INFO: renamed from: g */
        a mo9684g(InterfaceC2518m interfaceC2518m);
    }

    /* JADX INFO: renamed from: Q0.G$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Object f8606a;

        /* JADX INFO: renamed from: b */
        public final int f8607b;

        /* JADX INFO: renamed from: c */
        public final int f8608c;

        /* JADX INFO: renamed from: d */
        public final long f8609d;

        /* JADX INFO: renamed from: e */
        public final int f8610e;

        public b(Object obj) {
            this(obj, -1L);
        }

        /* JADX INFO: renamed from: a */
        public b m9685a(Object obj) {
            return this.f8606a.equals(obj) ? this : new b(obj, this.f8607b, this.f8608c, this.f8609d, this.f8610e);
        }

        /* JADX INFO: renamed from: b */
        public boolean m9686b(b bVar) {
            if (bVar == null) {
                return false;
            }
            if (this == bVar) {
                return true;
            }
            return this.f8606a.equals(bVar.f8606a) && this.f8607b == bVar.f8607b && this.f8608c == bVar.f8608c && this.f8609d == bVar.f8609d;
        }

        /* JADX INFO: renamed from: c */
        public boolean m9687c() {
            return this.f8607b != -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return m9686b(bVar) && this.f8610e == bVar.f8610e;
        }

        public int hashCode() {
            return ((((((((527 + this.f8606a.hashCode()) * 31) + this.f8607b) * 31) + this.f8608c) * 31) + ((int) this.f8609d)) * 31) + this.f8610e;
        }

        public b(Object obj, long j8) {
            this(obj, -1, -1, j8, -1);
        }

        public b(Object obj, long j8, int i8) {
            this(obj, -1, -1, j8, i8);
        }

        public b(Object obj, int i8, int i9, long j8) {
            this(obj, i8, i9, j8, -1);
        }

        private b(Object obj, int i8, int i9, long j8, int i10) {
            this.f8606a = obj;
            this.f8607b = i8;
            this.f8608c = i9;
            this.f8609d = j8;
            this.f8610e = i10;
        }
    }

    /* JADX INFO: renamed from: Q0.G$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo9688a(InterfaceC2039G interfaceC2039G, AbstractC7856N abstractC7856N);
    }

    /* JADX INFO: renamed from: a */
    void mo9632a(InterfaceC2036D interfaceC2036D);

    /* JADX INFO: renamed from: b */
    void mo9666b(InterfaceC1226v interfaceC1226v);

    /* JADX INFO: renamed from: d */
    void mo9667d(Handler handler, InterfaceC2047O interfaceC2047O);

    /* JADX INFO: renamed from: e */
    void mo9668e(Handler handler, InterfaceC1226v interfaceC1226v);

    /* JADX INFO: renamed from: f */
    void mo9669f(c cVar);

    /* JADX INFO: renamed from: g */
    C7843A mo9670g();

    /* JADX INFO: renamed from: h */
    void mo9671h(c cVar);

    /* JADX INFO: renamed from: j */
    void mo9672j(InterfaceC2047O interfaceC2047O);

    /* JADX INFO: renamed from: k */
    void mo9673k();

    /* JADX INFO: renamed from: l */
    boolean mo9674l();

    /* JADX INFO: renamed from: m */
    AbstractC7856N mo9675m();

    /* JADX INFO: renamed from: n */
    InterfaceC2036D mo9633n(b bVar, InterfaceC2507b interfaceC2507b, long j8);

    /* JADX INFO: renamed from: o */
    void mo9634o(C7843A c7843a);

    /* JADX INFO: renamed from: p */
    void mo9676p(c cVar);

    /* JADX INFO: renamed from: q */
    void mo9677q(c cVar, C0767G1 c0767g1, InterfaceC2509d interfaceC2509d);
}
