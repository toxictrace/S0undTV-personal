package p145Q0;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;
import p086J4.AbstractC1315o;
import p086J4.C1308h;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1402H;
import p095K4.AbstractC1451w;
import p226Z0.C3000O;
import p226Z0.C3025l;
import p226Z0.InterfaceC3032s;
import p226Z0.InterfaceC3033t;
import p226Z0.InterfaceC3034u;
import p226Z0.InterfaceC3038y;
import p410s1.C7186g;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: Q0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2064d implements InterfaceC2052U {

    /* JADX INFO: renamed from: a */
    private final InterfaceC3038y f8806a;

    /* JADX INFO: renamed from: b */
    private InterfaceC3032s f8807b;

    /* JADX INFO: renamed from: c */
    private InterfaceC3033t f8808c;

    public C2064d(InterfaceC3038y interfaceC3038y) {
        this.f8806a = interfaceC3038y;
    }

    @Override // p145Q0.InterfaceC2052U
    /* JADX INFO: renamed from: a */
    public void mo9745a(long j8, long j9) {
        ((InterfaceC3032s) AbstractC1315o.m5662p(this.f8807b)).mo2932a(j8, j9);
    }

    @Override // p145Q0.InterfaceC2052U
    /* JADX INFO: renamed from: b */
    public void mo9746b() {
        InterfaceC3032s interfaceC3032s = this.f8807b;
        if (interfaceC3032s != null) {
            interfaceC3032s.mo2933b();
            this.f8807b = null;
        }
        this.f8808c = null;
    }

    @Override // p145Q0.InterfaceC2052U
    /* JADX INFO: renamed from: c */
    public long mo9747c() {
        InterfaceC3033t interfaceC3033t = this.f8808c;
        if (interfaceC3033t != null) {
            return interfaceC3033t.getPosition();
        }
        return -1L;
    }

    @Override // p145Q0.InterfaceC2052U
    /* JADX INFO: renamed from: d */
    public void mo9748d() {
        InterfaceC3032s interfaceC3032s = this.f8807b;
        if (interfaceC3032s == null) {
            return;
        }
        InterfaceC3032s interfaceC3032sMo2935d = interfaceC3032s.mo2935d();
        if (interfaceC3032sMo2935d instanceof C7186g) {
            ((C7186g) interfaceC3032sMo2935d).m33936o();
        }
    }

    @Override // p145Q0.InterfaceC2052U
    /* JADX INFO: renamed from: e */
    public int mo9749e(C3000O c3000o) {
        return ((InterfaceC3032s) AbstractC1315o.m5662p(this.f8807b)).mo2936e((InterfaceC3033t) AbstractC1315o.m5662p(this.f8808c), c3000o);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    @Override // p145Q0.InterfaceC2052U
    /* JADX INFO: renamed from: f */
    public void mo9750f(InterfaceC7880o interfaceC7880o, Uri uri, Map map, long j8, long j9, InterfaceC3034u interfaceC3034u) throws C2095s0 {
        C3025l c3025l = new C3025l(interfaceC7880o, j8, j9);
        this.f8808c = c3025l;
        if (this.f8807b != null) {
            return;
        }
        InterfaceC3032s[] interfaceC3032sArrMo2928e = this.f8806a.mo2928e(uri, map);
        AbstractC1451w.a aVarM6727v = AbstractC1451w.m6727v(interfaceC3032sArrMo2928e.length);
        if (interfaceC3032sArrMo2928e.length == 1) {
            this.f8807b = interfaceC3032sArrMo2928e[0];
        } else {
            for (InterfaceC3032s interfaceC3032s : interfaceC3032sArrMo2928e) {
                try {
                    if (interfaceC3032s.mo2937f(c3025l)) {
                        this.f8807b = interfaceC3032s;
                        AbstractC1315o.m5667u(true);
                        c3025l.mo13833j();
                        break;
                    } else {
                        aVarM6727v.m6737j(interfaceC3032s.mo2938g());
                        boolean z8 = this.f8807b != null || c3025l.getPosition() == j8;
                        AbstractC1315o.m5667u(z8);
                        c3025l.mo13833j();
                    }
                } catch (EOFException unused) {
                    if (this.f8807b != null || c3025l.getPosition() == j8) {
                    }
                } catch (Throwable th) {
                    AbstractC1315o.m5667u(this.f8807b != null || c3025l.getPosition() == j8);
                    c3025l.mo13833j();
                    throw th;
                }
                AbstractC1315o.m5667u(z8);
                c3025l.mo13833j();
            }
            if (this.f8807b == null) {
                throw new C2095s0("None of the available extractors (" + C1308h.m5619h(", ").m5623e(AbstractC1402H.m6425i(AbstractC1451w.m6730y(interfaceC3032sArrMo2928e), new InterfaceC1306f() { // from class: Q0.c
                    @Override // p086J4.InterfaceC1306f
                    public final Object apply(Object obj) {
                        return ((InterfaceC3032s) obj).mo2935d().getClass().getSimpleName();
                    }
                })) + ") could read the stream.", (Uri) AbstractC1315o.m5662p(uri), aVarM6727v.m6738k());
            }
        }
        this.f8807b.mo2934c(interfaceC3034u);
    }
}
