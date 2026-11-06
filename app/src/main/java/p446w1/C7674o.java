package p446w1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p010B0.AbstractC0144e0;
import p010B0.C0118I;
import p010B0.InterfaceC0157l;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1798h;
import p226Z0.AbstractC3031r;
import p226Z0.C2997L;
import p226Z0.C3000O;
import p226Z0.InterfaceC3010Z;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p463y0.C7849G;
import p463y0.C7889x;

/* JADX INFO: renamed from: w1.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7674o implements InterfaceC3032s {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7679t f32945a;

    /* JADX INFO: renamed from: c */
    private final C7889x f32947c;

    /* JADX INFO: renamed from: d */
    private final List f32948d;

    /* JADX INFO: renamed from: g */
    private InterfaceC3010Z f32951g;

    /* JADX INFO: renamed from: h */
    private InterfaceC3034u f32952h;

    /* JADX INFO: renamed from: i */
    private C2997L f32953i;

    /* JADX INFO: renamed from: j */
    private int f32954j;

    /* JADX INFO: renamed from: k */
    private int f32955k;

    /* JADX INFO: renamed from: l */
    private long[] f32956l;

    /* JADX INFO: renamed from: m */
    private long f32957m;

    /* JADX INFO: renamed from: b */
    private final C7663d f32946b = new C7663d();

    /* JADX INFO: renamed from: f */
    private byte[] f32950f = AbstractC0144e0.f474f;

    /* JADX INFO: renamed from: e */
    private final C0118I f32949e = new C0118I();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1.o$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b implements Comparable {

        /* JADX INFO: renamed from: n */
        private final long f32958n;

        /* JADX INFO: renamed from: o */
        private final byte[] f32959o;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            return Long.compare(this.f32958n, bVar.f32958n);
        }

        private b(long j8, byte[] bArr) {
            this.f32958n = j8;
            this.f32959o = bArr;
        }
    }

    public C7674o(InterfaceC7679t interfaceC7679t, C7889x c7889x) {
        this.f32945a = interfaceC7679t;
        this.f32947c = c7889x != null ? c7889x.m37038b().m37095G0("application/x-media3-cues").m37110a0(c7889x.f34893q).m37114e0(interfaceC7679t.mo53c()).m37104U() : null;
        this.f32948d = new ArrayList();
        this.f32955k = 0;
        this.f32956l = AbstractC0144e0.f475g;
        this.f32957m = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m35345h(C7674o c7674o, AtomicLong atomicLong, C7664e c7664e) {
        c7674o.getClass();
        b bVar = new b(c7664e.f32935b, c7674o.f32946b.m35329a(c7664e.f32934a, c7664e.f32936c));
        c7674o.f32948d.add(bVar);
        if (c7664e.f32937d != -9223372036854775807L) {
            atomicLong.set(atomicLong.get() == -9223372036854775807L ? c7664e.f32937d : Math.max(atomicLong.get(), c7664e.f32937d));
        }
        long j8 = c7674o.f32957m;
        if (j8 == -9223372036854775807L || c7664e.f32937d >= j8) {
            c7674o.m35350m(bVar);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m35346i() throws C7849G {
        try {
            long j8 = this.f32957m;
            InterfaceC7679t.b bVarM35359c = j8 != -9223372036854775807L ? InterfaceC7679t.b.m35359c(j8) : InterfaceC7679t.b.m35358b();
            final AtomicLong atomicLong = new AtomicLong(-9223372036854775807L);
            this.f32945a.mo52b(this.f32950f, 0, this.f32954j, bVarM35359c, new InterfaceC0157l() { // from class: w1.n
                @Override // p010B0.InterfaceC0157l
                public final void accept(Object obj) {
                    C7674o.m35345h(this.f32943a, atomicLong, (C7664e) obj);
                }
            });
            Collections.sort(this.f32948d);
            this.f32956l = new long[this.f32948d.size()];
            for (int i8 = 0; i8 < this.f32948d.size(); i8++) {
                this.f32956l[i8] = ((b) this.f32948d.get(i8)).f32958n;
            }
            if (atomicLong.get() != -9223372036854775807L) {
                ((InterfaceC3010Z) AbstractC1315o.m5662p(this.f32951g)).mo9915b(atomicLong.get());
                C2997L c2997l = this.f32953i;
                if (c2997l != null) {
                    c2997l.m13850k(atomicLong.get());
                    ((InterfaceC3034u) AbstractC1315o.m5662p(this.f32952h)).mo9797n(this.f32953i);
                }
            }
            this.f32950f = AbstractC0144e0.f474f;
        } catch (RuntimeException e9) {
            throw C7849G.m36770a("SubtitleParser failed.", e9);
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m35347j(InterfaceC3033t interfaceC3033t) {
        byte[] bArr = this.f32950f;
        if (bArr.length == this.f32954j) {
            this.f32950f = Arrays.copyOf(bArr, bArr.length + 1024);
        }
        byte[] bArr2 = this.f32950f;
        int i8 = this.f32954j;
        int i9 = interfaceC3033t.read(bArr2, i8, bArr2.length - i8);
        if (i9 != -1) {
            this.f32954j += i9;
        }
        long jMo13826b = interfaceC3033t.mo13826b();
        return (jMo13826b != -1 && ((long) this.f32954j) == jMo13826b) || i9 == -1;
    }

    /* JADX INFO: renamed from: k */
    private boolean m35348k(InterfaceC3033t interfaceC3033t) {
        return interfaceC3033t.mo13825a((interfaceC3033t.mo13826b() > (-1L) ? 1 : (interfaceC3033t.mo13826b() == (-1L) ? 0 : -1)) != 0 ? AbstractC1798h.m8562e(interfaceC3033t.mo13826b()) : 1024) == -1;
    }

    /* JADX INFO: renamed from: l */
    private void m35349l() {
        long j8 = this.f32957m;
        for (int iM393h = j8 == -9223372036854775807L ? 0 : AbstractC0144e0.m393h(this.f32956l, j8, true, true); iM393h < this.f32948d.size(); iM393h++) {
            m35350m((b) this.f32948d.get(iM393h));
        }
    }

    /* JADX INFO: renamed from: m */
    private void m35350m(b bVar) {
        AbstractC1315o.m5662p(this.f32951g);
        int length = bVar.f32959o.length;
        this.f32949e.m174f0(bVar.f32959o);
        this.f32951g.mo9803e(this.f32949e, length);
        this.f32951g.mo9804f(bVar.f32958n, 1, length, 0, null);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: a */
    public void mo2932a(long j8, long j9) {
        int i8 = this.f32955k;
        AbstractC1315o.m5667u((i8 == 0 || i8 == 5) ? false : true);
        this.f32957m = j9;
        if (this.f32955k == 2) {
            this.f32955k = 1;
        }
        if (this.f32955k == 4) {
            this.f32955k = 3;
        }
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: b */
    public void mo2933b() {
        if (this.f32955k == 5) {
            return;
        }
        this.f32945a.reset();
        this.f32955k = 5;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: c */
    public void mo2934c(InterfaceC3034u interfaceC3034u) {
        AbstractC1315o.m5667u(this.f32955k == 0);
        this.f32952h = interfaceC3034u;
        InterfaceC3010Z interfaceC3010ZMo9799v = interfaceC3034u.mo9799v(0, 3);
        this.f32951g = interfaceC3010ZMo9799v;
        C7889x c7889x = this.f32947c;
        if (c7889x != null) {
            interfaceC3010ZMo9799v.mo9917c(c7889x);
            interfaceC3034u.mo9798q();
            C2997L c2997l = new C2997L(new long[]{0}, new long[]{0}, -9223372036854775807L);
            this.f32953i = c2997l;
            interfaceC3034u.mo9797n(c2997l);
        }
        this.f32955k = 1;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: d */
    public /* synthetic */ InterfaceC3032s mo2935d() {
        return AbstractC3031r.m14004b(this);
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: e */
    public int mo2936e(InterfaceC3033t interfaceC3033t, C3000O c3000o) throws C7849G {
        int i8 = this.f32955k;
        AbstractC1315o.m5667u((i8 == 0 || i8 == 5) ? false : true);
        if (this.f32955k == 1) {
            int iM8562e = interfaceC3033t.mo13826b() != -1 ? AbstractC1798h.m8562e(interfaceC3033t.mo13826b()) : 1024;
            if (iM8562e > this.f32950f.length) {
                this.f32950f = new byte[iM8562e];
            }
            this.f32954j = 0;
            this.f32955k = 2;
        }
        if (this.f32955k == 2 && m35347j(interfaceC3033t)) {
            m35346i();
            this.f32955k = 4;
        }
        if (this.f32955k == 3 && m35348k(interfaceC3033t)) {
            m35349l();
            this.f32955k = 4;
        }
        return this.f32955k == 4 ? -1 : 0;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: f */
    public boolean mo2937f(InterfaceC3033t interfaceC3033t) {
        return true;
    }

    @Override // p226Z0.InterfaceC3032s
    /* JADX INFO: renamed from: g */
    public /* synthetic */ List mo2938g() {
        return AbstractC3031r.m14003a(this);
    }
}
