package p472z0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: z0.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7948B implements InterfaceC7973x {

    /* JADX INFO: renamed from: b */
    private final boolean f35253b;

    /* JADX INFO: renamed from: c */
    private int f35254c;

    /* JADX INFO: renamed from: d */
    private float f35255d;

    /* JADX INFO: renamed from: e */
    private float f35256e;

    /* JADX INFO: renamed from: f */
    private InterfaceC7973x.b f35257f;

    /* JADX INFO: renamed from: g */
    private InterfaceC7973x.b f35258g;

    /* JADX INFO: renamed from: h */
    private InterfaceC7973x.b f35259h;

    /* JADX INFO: renamed from: i */
    private InterfaceC7973x.b f35260i;

    /* JADX INFO: renamed from: j */
    private boolean f35261j;

    /* JADX INFO: renamed from: k */
    private C7947A f35262k;

    /* JADX INFO: renamed from: l */
    private ByteBuffer f35263l;

    /* JADX INFO: renamed from: m */
    private ByteBuffer f35264m;

    /* JADX INFO: renamed from: n */
    private long f35265n;

    /* JADX INFO: renamed from: o */
    private long f35266o;

    /* JADX INFO: renamed from: p */
    private boolean f35267p;

    public C7948B() {
        this(false);
    }

    /* JADX INFO: renamed from: i */
    private boolean m37331i() {
        return Math.abs(this.f35255d - 1.0f) < 1.0E-4f && Math.abs(this.f35256e - 1.0f) < 1.0E-4f && this.f35258g.f35318a == this.f35257f.f35318a;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: a */
    public boolean mo4671a() {
        if (this.f35258g.f35318a != -1) {
            return this.f35253b || !m37331i();
        }
        return false;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo4716b() {
        int iM37296p;
        C7947A c7947a = this.f35262k;
        if (c7947a != null && (iM37296p = c7947a.m37296p()) > 0) {
            if (this.f35263l.capacity() < iM37296p) {
                this.f35263l = ByteBuffer.allocateDirect(iM37296p).order(ByteOrder.nativeOrder());
            } else {
                this.f35263l.clear();
            }
            c7947a.m37295o(this.f35263l);
            this.f35263l.flip();
            this.f35266o += (long) iM37296p;
            this.f35264m = this.f35263l;
        }
        ByteBuffer byteBuffer = this.f35264m;
        this.f35264m = InterfaceC7973x.f35316a;
        return byteBuffer;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: c */
    public boolean mo4717c() {
        if (!this.f35267p) {
            return false;
        }
        C7947A c7947a = this.f35262k;
        return c7947a == null || c7947a.m37296p() == 0;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: d */
    public InterfaceC7973x.b mo37332d(InterfaceC7973x.b bVar) throws InterfaceC7973x.d {
        int i8 = bVar.f35320c;
        if (i8 != 2 && i8 != 4) {
            throw new InterfaceC7973x.d(bVar);
        }
        int i9 = this.f35254c;
        if (i9 == -1) {
            i9 = bVar.f35318a;
        }
        this.f35257f = bVar;
        InterfaceC7973x.b bVar2 = new InterfaceC7973x.b(i9, bVar.f35319b, bVar.f35320c);
        this.f35258g = bVar2;
        this.f35261j = true;
        return bVar2;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: e */
    public void mo4672e(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            C7947A c7947a = (C7947A) AbstractC1315o.m5662p(this.f35262k);
            this.f35265n += (long) byteBuffer.remaining();
            c7947a.m37299v(byteBuffer);
        }
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: f */
    public void mo37333f(InterfaceC7973x.c cVar) {
        if (mo4671a()) {
            InterfaceC7973x.b bVar = this.f35257f;
            this.f35259h = bVar;
            InterfaceC7973x.b bVar2 = this.f35258g;
            this.f35260i = bVar2;
            if (this.f35261j) {
                this.f35262k = new C7947A(bVar.f35318a, bVar.f35319b, this.f35255d, this.f35256e, bVar2.f35318a, bVar.f35320c == 4);
            } else {
                C7947A c7947a = this.f35262k;
                if (c7947a != null) {
                    c7947a.m37294n();
                }
            }
        }
        this.f35264m = InterfaceC7973x.f35316a;
        this.f35265n = 0L;
        this.f35266o = 0L;
        this.f35267p = false;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: g */
    public void mo37334g() {
        C7947A c7947a = this.f35262k;
        if (c7947a != null) {
            c7947a.m37298u();
        }
        this.f35267p = true;
    }

    @Override // p472z0.InterfaceC7973x
    /* JADX INFO: renamed from: h */
    public long mo4718h(long j8) {
        return m37336k(j8);
    }

    /* JADX INFO: renamed from: j */
    public long m37335j(long j8) {
        if (this.f35266o < 1024) {
            return (long) (((double) this.f35255d) * j8);
        }
        long jM37297q = this.f35265n - ((long) ((C7947A) AbstractC1315o.m5662p(this.f35262k)).m37297q());
        int i8 = this.f35260i.f35318a;
        int i9 = this.f35259h.f35318a;
        return i8 == i9 ? AbstractC0144e0.m407l1(j8, jM37297q, this.f35266o) : AbstractC0144e0.m407l1(j8, jM37297q * ((long) i8), this.f35266o * ((long) i9));
    }

    /* JADX INFO: renamed from: k */
    public long m37336k(long j8) {
        if (this.f35266o < 1024) {
            return (long) (j8 / ((double) this.f35255d));
        }
        long jM37297q = this.f35265n - ((long) ((C7947A) AbstractC1315o.m5662p(this.f35262k)).m37297q());
        int i8 = this.f35260i.f35318a;
        int i9 = this.f35259h.f35318a;
        return i8 == i9 ? AbstractC0144e0.m407l1(j8, this.f35266o, jM37297q) : AbstractC0144e0.m407l1(j8, this.f35266o * ((long) i9), jM37297q * ((long) i8));
    }

    /* JADX INFO: renamed from: l */
    public void m37337l(float f9) {
        AbstractC1315o.m5650d(f9 > 0.0f);
        if (this.f35256e != f9) {
            this.f35256e = f9;
            this.f35261j = true;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m37338m(float f9) {
        AbstractC1315o.m5650d(f9 > 0.0f);
        if (this.f35255d != f9) {
            this.f35255d = f9;
            this.f35261j = true;
        }
    }

    @Override // p472z0.InterfaceC7973x
    public void reset() {
        this.f35255d = 1.0f;
        this.f35256e = 1.0f;
        InterfaceC7973x.b bVar = InterfaceC7973x.b.f35317e;
        this.f35257f = bVar;
        this.f35258g = bVar;
        this.f35259h = bVar;
        this.f35260i = bVar;
        ByteBuffer byteBuffer = InterfaceC7973x.f35316a;
        this.f35263l = byteBuffer;
        this.f35264m = byteBuffer;
        this.f35254c = -1;
        this.f35261j = false;
        this.f35262k = null;
        this.f35265n = 0L;
        this.f35266o = 0L;
        this.f35267p = false;
    }

    C7948B(boolean z8) {
        this.f35255d = 1.0f;
        this.f35256e = 1.0f;
        InterfaceC7973x.b bVar = InterfaceC7973x.b.f35317e;
        this.f35257f = bVar;
        this.f35258g = bVar;
        this.f35259h = bVar;
        this.f35260i = bVar;
        ByteBuffer byteBuffer = InterfaceC7973x.f35316a;
        this.f35263l = byteBuffer;
        this.f35264m = byteBuffer;
        this.f35254c = -1;
        this.f35253b = z8;
    }
}
