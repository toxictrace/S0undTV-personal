package p478z6;

import android.os.SystemClock;
import java.util.List;
import p145Q0.InterfaceC2039G;
import p154R0.InterfaceC2201e;
import p172T0.AbstractC2386c;
import p172T0.InterfaceC2402s;
import p181U0.InterfaceC2509d;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p463y0.AbstractC7856N;
import p463y0.C7857O;

/* JADX INFO: renamed from: z6.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8008f extends AbstractC2386c {

    /* JADX INFO: renamed from: j */
    private final a f35477j;

    /* JADX INFO: renamed from: k */
    private int f35478k;

    /* JADX INFO: renamed from: l */
    private int f35479l;

    /* JADX INFO: renamed from: z6.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC2402s.b {

        /* JADX INFO: renamed from: a */
        private volatile int f35480a = Integer.MAX_VALUE;

        @Override // p172T0.InterfaceC2402s.b
        /* JADX INFO: renamed from: a */
        public InterfaceC2402s[] mo11142a(InterfaceC2402s.a[] aVarArr, InterfaceC2509d interfaceC2509d, InterfaceC2039G.b bVar, AbstractC7856N abstractC7856N) {
            C8008f c8008f;
            AbstractC6232n.m31003e(aVarArr, "definitions");
            AbstractC6232n.m31003e(interfaceC2509d, "bandwidthMeter");
            AbstractC6232n.m31003e(bVar, "mediaPeriodId");
            AbstractC6232n.m31003e(abstractC7856N, "timeline");
            int length = aVarArr.length;
            InterfaceC2402s[] interfaceC2402sArr = new InterfaceC2402s[length];
            for (int i8 = 0; i8 < length; i8++) {
                InterfaceC2402s.a aVar = aVarArr[i8];
                if (aVar != null) {
                    C7857O c7857o = aVar.f9976a;
                    AbstractC6232n.m31002d(c7857o, "group");
                    int[] iArr = aVar.f9977b;
                    AbstractC6232n.m31002d(iArr, "tracks");
                    c8008f = new C8008f(c7857o, iArr, aVar.f9978c, this, null);
                } else {
                    c8008f = null;
                }
                interfaceC2402sArr[i8] = c8008f;
            }
            return interfaceC2402sArr;
        }

        /* JADX INFO: renamed from: b */
        public final int m37545b() {
            return this.f35480a;
        }

        /* JADX INFO: renamed from: c */
        public final void m37546c(int i8) {
            this.f35480a = i8;
        }
    }

    public /* synthetic */ C8008f(C7857O c7857o, int[] iArr, int i8, a aVar, AbstractC6226h abstractC6226h) {
        this(c7857o, iArr, i8, aVar);
    }

    /* JADX INFO: renamed from: x */
    private final int m37544x() {
        int iM37545b = this.f9828a.f34542c == 2 ? this.f35477j.m37545b() : Integer.MAX_VALUE;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i8 = this.f9829b;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            if (!mo11148h(i10, jElapsedRealtime)) {
                if (mo9721b(i10).f34887k <= iM37545b) {
                    return i10;
                }
                i9 = i10;
            }
        }
        return i9;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: i */
    public int mo11134i() {
        return this.f35478k;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: l */
    public void mo11135l(long j8, long j9, long j10, List list, InterfaceC2201e[] interfaceC2201eArr) {
        AbstractC6232n.m31003e(list, "queue");
        AbstractC6232n.m31003e(interfaceC2201eArr, "mediaChunkIterators");
        int iM37544x = m37544x();
        if (iM37544x != this.f35478k) {
            this.f35478k = iM37544x;
            this.f35479l = 3;
        }
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: r */
    public int mo11138r() {
        return this.f35479l;
    }

    @Override // p172T0.InterfaceC2402s
    /* JADX INFO: renamed from: u */
    public Object mo11140u() {
        return null;
    }

    private C8008f(C7857O c7857o, int[] iArr, int i8, a aVar) {
        super(c7857o, iArr, i8);
        this.f35477j = aVar;
        this.f35478k = m37544x();
        this.f35479l = 1;
    }
}
