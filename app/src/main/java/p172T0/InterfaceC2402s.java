package p172T0;

import java.util.List;
import p010B0.AbstractC0172u;
import p145Q0.InterfaceC2039G;
import p154R0.AbstractC2198b;
import p154R0.InterfaceC2201e;
import p181U0.InterfaceC2509d;
import p463y0.AbstractC7856N;
import p463y0.C7857O;
import p463y0.C7889x;

/* JADX INFO: renamed from: T0.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2402s extends InterfaceC2406w {

    /* JADX INFO: renamed from: T0.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C7857O f9976a;

        /* JADX INFO: renamed from: b */
        public final int[] f9977b;

        /* JADX INFO: renamed from: c */
        public final int f9978c;

        public a(C7857O c7857o, int... iArr) {
            this(c7857o, iArr, 0);
        }

        public a(C7857O c7857o, int[] iArr, int i8) {
            if (iArr.length == 0) {
                AbstractC0172u.m609d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
            }
            this.f9976a = c7857o;
            this.f9977b = iArr;
            this.f9978c = i8;
        }
    }

    /* JADX INFO: renamed from: T0.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        InterfaceC2402s[] mo11142a(a[] aVarArr, InterfaceC2509d interfaceC2509d, InterfaceC2039G.b bVar, AbstractC7856N abstractC7856N);
    }

    /* JADX INFO: renamed from: g */
    void mo11133g();

    /* JADX INFO: renamed from: h */
    boolean mo11148h(int i8, long j8);

    /* JADX INFO: renamed from: i */
    int mo11134i();

    /* JADX INFO: renamed from: j */
    boolean mo11149j(long j8, AbstractC2198b abstractC2198b, List list);

    /* JADX INFO: renamed from: k */
    void mo11150k();

    /* JADX INFO: renamed from: l */
    void mo11135l(long j8, long j9, long j10, List list, InterfaceC2201e[] interfaceC2201eArr);

    /* JADX INFO: renamed from: m */
    void mo11151m(boolean z8);

    /* JADX INFO: renamed from: n */
    void mo11136n();

    /* JADX INFO: renamed from: o */
    int mo11137o(long j8, List list);

    /* JADX INFO: renamed from: p */
    int mo11152p();

    /* JADX INFO: renamed from: q */
    C7889x mo9722q();

    /* JADX INFO: renamed from: r */
    int mo11138r();

    /* JADX INFO: renamed from: s */
    boolean mo11153s(int i8, long j8);

    /* JADX INFO: renamed from: t */
    void mo11139t(float f9);

    /* JADX INFO: renamed from: u */
    Object mo11140u();

    /* JADX INFO: renamed from: v */
    void mo11154v();

    /* JADX INFO: renamed from: w */
    void mo11155w();
}
