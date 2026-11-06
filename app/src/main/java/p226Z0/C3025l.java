package p226Z0;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import p010B0.AbstractC0144e0;
import p463y0.AbstractC7844B;
import p463y0.InterfaceC7880o;

/* JADX INFO: renamed from: Z0.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3025l implements InterfaceC3033t {

    /* JADX INFO: renamed from: b */
    private final InterfaceC7880o f12658b;

    /* JADX INFO: renamed from: c */
    private final long f12659c;

    /* JADX INFO: renamed from: d */
    private long f12660d;

    /* JADX INFO: renamed from: f */
    private int f12662f;

    /* JADX INFO: renamed from: g */
    private int f12663g;

    /* JADX INFO: renamed from: e */
    private byte[] f12661e = new byte[65536];

    /* JADX INFO: renamed from: a */
    private final byte[] f12657a = new byte[4096];

    static {
        AbstractC7844B.m36654b("media3.extractor");
    }

    public C3025l(InterfaceC7880o interfaceC7880o, long j8, long j9) {
        this.f12658b = interfaceC7880o;
        this.f12660d = j8;
        this.f12659c = j9;
    }

    /* JADX INFO: renamed from: q */
    private void m13966q(int i8) {
        if (i8 != -1) {
            this.f12660d += (long) i8;
        }
    }

    /* JADX INFO: renamed from: r */
    private void m13967r(int i8) {
        int i9 = this.f12662f + i8;
        byte[] bArr = this.f12661e;
        if (i9 > bArr.length) {
            this.f12661e = Arrays.copyOf(this.f12661e, AbstractC0144e0.m417p(bArr.length * 2, 65536 + i9, i9 + 524288));
        }
    }

    /* JADX INFO: renamed from: s */
    private int m13968s(byte[] bArr, int i8, int i9) {
        int i10 = this.f12663g;
        if (i10 == 0) {
            return 0;
        }
        int iMin = Math.min(i10, i9);
        System.arraycopy(this.f12661e, 0, bArr, i8, iMin);
        m13971v(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: t */
    private int m13969t(byte[] bArr, int i8, int i9, int i10, boolean z8) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i11 = this.f12658b.read(bArr, i8 + i10, i9 - i10);
        if (i11 != -1) {
            return i10 + i11;
        }
        if (i10 == 0 && z8) {
            return -1;
        }
        throw new EOFException();
    }

    /* JADX INFO: renamed from: u */
    private int m13970u(int i8) {
        int iMin = Math.min(this.f12663g, i8);
        m13971v(iMin);
        return iMin;
    }

    /* JADX INFO: renamed from: v */
    private void m13971v(int i8) {
        int i9 = this.f12663g - i8;
        this.f12663g = i9;
        this.f12662f = 0;
        byte[] bArr = this.f12661e;
        byte[] bArr2 = i9 < bArr.length - 524288 ? new byte[65536 + i9] : bArr;
        System.arraycopy(bArr, i8, bArr2, 0, i9);
        this.f12661e = bArr2;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: a */
    public int mo13825a(int i8) throws EOFException, InterruptedIOException {
        int iM13970u = m13970u(i8);
        if (iM13970u == 0) {
            byte[] bArr = this.f12657a;
            iM13970u = m13969t(bArr, 0, Math.min(i8, bArr.length), 0, true);
        }
        m13966q(iM13970u);
        return iM13970u;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: b */
    public long mo13826b() {
        return this.f12659c;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: c */
    public boolean mo13827c(byte[] bArr, int i8, int i9, boolean z8) throws EOFException, InterruptedIOException {
        int iM13968s = m13968s(bArr, i8, i9);
        while (iM13968s < i9 && iM13968s != -1) {
            iM13968s = m13969t(bArr, i8, i9, iM13968s, z8);
        }
        m13966q(iM13968s);
        return iM13968s != -1;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: d */
    public boolean mo13828d(int i8, boolean z8) throws EOFException, InterruptedIOException {
        int iM13970u = m13970u(i8);
        while (iM13970u < i8 && iM13970u != -1) {
            iM13970u = m13969t(this.f12657a, -iM13970u, Math.min(i8, this.f12657a.length + iM13970u), iM13970u, z8);
        }
        m13966q(iM13970u);
        return iM13970u != -1;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: e */
    public boolean mo13829e(byte[] bArr, int i8, int i9, boolean z8) {
        if (!mo13835l(i9, z8)) {
            return false;
        }
        System.arraycopy(this.f12661e, this.f12662f - i9, bArr, i8, i9);
        return true;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: f */
    public long mo13830f() {
        return this.f12660d + ((long) this.f12662f);
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: g */
    public void mo13831g(int i8) throws EOFException, InterruptedIOException {
        mo13835l(i8, false);
    }

    @Override // p226Z0.InterfaceC3033t
    public long getPosition() {
        return this.f12660d;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: h */
    public int mo13832h(byte[] bArr, int i8, int i9) throws EOFException, InterruptedIOException {
        C3025l c3025l;
        int iMin;
        m13967r(i9);
        int i10 = this.f12663g;
        int i11 = this.f12662f;
        int i12 = i10 - i11;
        if (i12 == 0) {
            c3025l = this;
            iMin = c3025l.m13969t(this.f12661e, i11, i9, 0, true);
            if (iMin == -1) {
                return -1;
            }
            c3025l.f12663g += iMin;
        } else {
            c3025l = this;
            iMin = Math.min(i9, i12);
        }
        System.arraycopy(c3025l.f12661e, c3025l.f12662f, bArr, i8, iMin);
        c3025l.f12662f += iMin;
        return iMin;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: j */
    public void mo13833j() {
        this.f12662f = 0;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: k */
    public void mo13834k(int i8) throws EOFException, InterruptedIOException {
        mo13828d(i8, false);
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: l */
    public boolean mo13835l(int i8, boolean z8) throws EOFException, InterruptedIOException {
        m13967r(i8);
        int iM13969t = this.f12663g - this.f12662f;
        while (iM13969t < i8) {
            int i9 = i8;
            boolean z9 = z8;
            iM13969t = m13969t(this.f12661e, this.f12662f, i9, iM13969t, z9);
            if (iM13969t == -1) {
                return false;
            }
            this.f12663g = this.f12662f + iM13969t;
            i8 = i9;
            z8 = z9;
        }
        this.f12662f += i8;
        return true;
    }

    @Override // p226Z0.InterfaceC3033t
    /* JADX INFO: renamed from: p */
    public void mo13836p(byte[] bArr, int i8, int i9) {
        mo13829e(bArr, i8, i9, false);
    }

    @Override // p226Z0.InterfaceC3033t, p463y0.InterfaceC7880o
    public int read(byte[] bArr, int i8, int i9) throws EOFException, InterruptedIOException {
        int iM13968s = m13968s(bArr, i8, i9);
        if (iM13968s == 0) {
            iM13968s = m13969t(bArr, i8, i9, 0, true);
        }
        m13966q(iM13968s);
        return iM13968s;
    }

    @Override // p226Z0.InterfaceC3033t
    public void readFully(byte[] bArr, int i8, int i9) throws EOFException, InterruptedIOException {
        mo13827c(bArr, i8, i9, false);
    }
}
