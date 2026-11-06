package p046F0;

import java.nio.ByteBuffer;
import p463y0.AbstractC7844B;
import p463y0.C7889x;

/* JADX INFO: renamed from: F0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0459i extends AbstractC0451a {

    /* JADX INFO: renamed from: o */
    public C7889x f1839o;

    /* JADX INFO: renamed from: p */
    public final C0453c f1840p;

    /* JADX INFO: renamed from: q */
    public ByteBuffer f1841q;

    /* JADX INFO: renamed from: r */
    public boolean f1842r;

    /* JADX INFO: renamed from: s */
    public long f1843s;

    /* JADX INFO: renamed from: t */
    public ByteBuffer f1844t;

    /* JADX INFO: renamed from: u */
    private final int f1845u;

    /* JADX INFO: renamed from: v */
    private final int f1846v;

    /* JADX INFO: renamed from: F0.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends IllegalStateException {

        /* JADX INFO: renamed from: n */
        public final int f1847n;

        /* JADX INFO: renamed from: o */
        public final int f1848o;

        public a(int i8, int i9) {
            super("Buffer too small (" + i8 + " < " + i9 + ")");
            this.f1847n = i8;
            this.f1848o = i9;
        }
    }

    static {
        AbstractC7844B.m36654b("media3.decoder");
    }

    public C0459i(int i8) {
        this(i8, 0);
    }

    /* JADX INFO: renamed from: v */
    private ByteBuffer m2133v(int i8) {
        int i9 = this.f1845u;
        if (i9 == 1) {
            return ByteBuffer.allocate(i8);
        }
        if (i9 == 2) {
            return ByteBuffer.allocateDirect(i8);
        }
        ByteBuffer byteBuffer = this.f1841q;
        throw new a(byteBuffer == null ? 0 : byteBuffer.capacity(), i8);
    }

    /* JADX INFO: renamed from: z */
    public static C0459i m2134z() {
        return new C0459i(0);
    }

    /* JADX INFO: renamed from: A */
    public void m2135A(int i8) {
        ByteBuffer byteBuffer = this.f1844t;
        if (byteBuffer == null || byteBuffer.capacity() < i8) {
            this.f1844t = ByteBuffer.allocate(i8);
        } else {
            this.f1844t.clear();
        }
    }

    @Override // p046F0.AbstractC0451a
    /* JADX INFO: renamed from: m */
    public void mo2111m() {
        super.mo2111m();
        ByteBuffer byteBuffer = this.f1841q;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f1844t;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f1842r = false;
    }

    /* JADX INFO: renamed from: w */
    public void m2136w(int i8) {
        int i9 = i8 + this.f1846v;
        ByteBuffer byteBuffer = this.f1841q;
        if (byteBuffer == null) {
            this.f1841q = m2133v(i9);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i10 = i9 + iPosition;
        if (iCapacity >= i10) {
            this.f1841q = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM2133v = m2133v(i10);
        byteBufferM2133v.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM2133v.put(byteBuffer);
        }
        this.f1841q = byteBufferM2133v;
    }

    /* JADX INFO: renamed from: x */
    public final void m2137x() {
        ByteBuffer byteBuffer = this.f1841q;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f1844t;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m2138y() {
        return m2112n(1073741824);
    }

    public C0459i(int i8, int i9) {
        this.f1840p = new C0453c();
        this.f1845u = i8;
        this.f1846v = i9;
    }
}
