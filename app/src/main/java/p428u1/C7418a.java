package p428u1;

import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;
import p226Z0.AbstractC3001P;
import p226Z0.AbstractC3035v;
import p226Z0.C3003S;
import p226Z0.InterfaceC3002Q;
import p226Z0.InterfaceC3033t;
import p463y0.C7849G;

/* JADX INFO: renamed from: u1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C7418a implements InterfaceC7424g {

    /* JADX INFO: renamed from: a */
    private final C7423f f32163a;

    /* JADX INFO: renamed from: b */
    private final long f32164b;

    /* JADX INFO: renamed from: c */
    private final long f32165c;

    /* JADX INFO: renamed from: d */
    private final AbstractC7426i f32166d;

    /* JADX INFO: renamed from: e */
    private int f32167e;

    /* JADX INFO: renamed from: f */
    private long f32168f;

    /* JADX INFO: renamed from: g */
    private long f32169g;

    /* JADX INFO: renamed from: h */
    private long f32170h;

    /* JADX INFO: renamed from: i */
    private long f32171i;

    /* JADX INFO: renamed from: j */
    private long f32172j;

    /* JADX INFO: renamed from: k */
    private long f32173k;

    /* JADX INFO: renamed from: l */
    private long f32174l;

    /* JADX INFO: renamed from: u1.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b implements InterfaceC3002Q {
        private b() {
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: c */
        public boolean mo3954c() {
            return true;
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: e */
        public /* synthetic */ boolean mo3955e() {
            return AbstractC3001P.m13865a(this);
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: f */
        public InterfaceC3002Q.a mo3956f(long j8) {
            return new InterfaceC3002Q.a(new C3003S(j8, AbstractC0144e0.m420q((C7418a.this.f32164b + BigInteger.valueOf(C7418a.this.f32166d.m34976c(j8)).multiply(BigInteger.valueOf(C7418a.this.f32165c - C7418a.this.f32164b)).divide(BigInteger.valueOf(C7418a.this.f32168f)).longValue()) - 30000, C7418a.this.f32164b, C7418a.this.f32165c - 1)));
        }

        @Override // p226Z0.InterfaceC3002Q
        /* JADX INFO: renamed from: h */
        public long mo3957h() {
            return C7418a.this.f32166d.m34975b(C7418a.this.f32168f);
        }
    }

    public C7418a(AbstractC7426i abstractC7426i, long j8, long j9, long j10, long j11, boolean z8) {
        AbstractC1315o.m5650d(j8 >= 0 && j9 > j8);
        this.f32166d = abstractC7426i;
        this.f32164b = j8;
        this.f32165c = j9;
        if (j10 == j9 - j8 || z8) {
            this.f32168f = j11;
            this.f32167e = 4;
        } else {
            this.f32167e = 0;
        }
        this.f32163a = new C7423f();
    }

    /* JADX INFO: renamed from: i */
    private long m34942i(InterfaceC3033t interfaceC3033t) throws IOException {
        if (this.f32171i == this.f32172j) {
            return -1L;
        }
        long position = interfaceC3033t.getPosition();
        if (!this.f32163a.m34968d(interfaceC3033t, this.f32172j)) {
            long j8 = this.f32171i;
            if (j8 != position) {
                return j8;
            }
            throw new IOException("No ogg page can be found.");
        }
        this.f32163a.m34965a(interfaceC3033t, false);
        interfaceC3033t.mo13833j();
        long j9 = this.f32170h;
        C7423f c7423f = this.f32163a;
        long j10 = c7423f.f32193c;
        long j11 = j9 - j10;
        int i8 = c7423f.f32198h + c7423f.f32199i;
        if (0 <= j11 && j11 < 72000) {
            return -1L;
        }
        if (j11 < 0) {
            this.f32172j = position;
            this.f32174l = j10;
        } else {
            this.f32171i = interfaceC3033t.getPosition() + ((long) i8);
            this.f32173k = this.f32163a.f32193c;
        }
        long j12 = this.f32172j;
        long j13 = this.f32171i;
        if (j12 - j13 < 100000) {
            this.f32172j = j13;
            return j13;
        }
        long position2 = interfaceC3033t.getPosition() - (((long) i8) * (j11 <= 0 ? 2L : 1L));
        long j14 = this.f32172j;
        long j15 = this.f32171i;
        return AbstractC0144e0.m420q(position2 + ((j11 * (j14 - j15)) / (this.f32174l - this.f32173k)), j15, j14 - 1);
    }

    /* JADX INFO: renamed from: k */
    private void m34943k(InterfaceC3033t interfaceC3033t) throws C7849G {
        while (true) {
            this.f32163a.m34967c(interfaceC3033t);
            this.f32163a.m34965a(interfaceC3033t, false);
            C7423f c7423f = this.f32163a;
            if (c7423f.f32193c > this.f32170h) {
                interfaceC3033t.mo13833j();
                return;
            } else {
                interfaceC3033t.mo13834k(c7423f.f32198h + c7423f.f32199i);
                this.f32171i = interfaceC3033t.getPosition();
                this.f32173k = this.f32163a.f32193c;
            }
        }
    }

    @Override // p428u1.InterfaceC7424g
    /* JADX INFO: renamed from: a */
    public long mo34944a(InterfaceC3033t interfaceC3033t) throws IOException {
        int i8 = this.f32167e;
        if (i8 == 0) {
            long position = interfaceC3033t.getPosition();
            this.f32169g = position;
            this.f32167e = 1;
            long j8 = this.f32165c - 65307;
            if (j8 > position) {
                return j8;
            }
        } else if (i8 != 1) {
            if (i8 == 2) {
                long jM34942i = m34942i(interfaceC3033t);
                if (jM34942i != -1) {
                    return jM34942i;
                }
                this.f32167e = 3;
            } else if (i8 != 3) {
                if (i8 == 4) {
                    return -1L;
                }
                throw new IllegalStateException();
            }
            m34943k(interfaceC3033t);
            this.f32167e = 4;
            return -(this.f32173k + 2);
        }
        this.f32168f = m34948j(interfaceC3033t);
        this.f32167e = 4;
        return this.f32169g;
    }

    @Override // p428u1.InterfaceC7424g
    /* JADX INFO: renamed from: c */
    public void mo34946c(long j8) {
        this.f32170h = AbstractC0144e0.m420q(j8, 0L, this.f32168f - 1);
        this.f32167e = 2;
        this.f32171i = this.f32164b;
        this.f32172j = this.f32165c;
        this.f32173k = 0L;
        this.f32174l = this.f32168f;
    }

    @Override // p428u1.InterfaceC7424g
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b mo34945b() {
        if (this.f32168f != 0) {
            return new b();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    long m34948j(InterfaceC3033t interfaceC3033t) throws C7849G, EOFException {
        this.f32163a.m34966b();
        if (!this.f32163a.m34967c(interfaceC3033t)) {
            throw new EOFException();
        }
        this.f32163a.m34965a(interfaceC3033t, false);
        C7423f c7423f = this.f32163a;
        interfaceC3033t.mo13834k(c7423f.f32198h + c7423f.f32199i);
        long j8 = this.f32163a.f32193c;
        while (true) {
            C7423f c7423f2 = this.f32163a;
            if ((c7423f2.f32192b & 4) == 4 || !c7423f2.m34967c(interfaceC3033t) || interfaceC3033t.getPosition() >= this.f32165c || !this.f32163a.m34965a(interfaceC3033t, true)) {
                break;
            }
            C7423f c7423f3 = this.f32163a;
            if (!AbstractC3035v.m14010f(interfaceC3033t, c7423f3.f32198h + c7423f3.f32199i)) {
                break;
            }
            j8 = this.f32163a.f32193c;
        }
        return j8;
    }
}
