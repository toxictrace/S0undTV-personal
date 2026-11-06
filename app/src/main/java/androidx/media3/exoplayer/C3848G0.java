package androidx.media3.exoplayer;

import android.os.Looper;
import p010B0.InterfaceC0149h;
import p086J4.AbstractC1315o;
import p463y0.AbstractC7856N;

/* JADX INFO: renamed from: androidx.media3.exoplayer.G0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3848G0 {

    /* JADX INFO: renamed from: a */
    private final b f17471a;

    /* JADX INFO: renamed from: b */
    private final a f17472b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0149h f17473c;

    /* JADX INFO: renamed from: d */
    private final AbstractC7856N f17474d;

    /* JADX INFO: renamed from: e */
    private int f17475e;

    /* JADX INFO: renamed from: f */
    private Object f17476f;

    /* JADX INFO: renamed from: g */
    private Looper f17477g;

    /* JADX INFO: renamed from: h */
    private int f17478h;

    /* JADX INFO: renamed from: i */
    private long f17479i = -9223372036854775807L;

    /* JADX INFO: renamed from: j */
    private boolean f17480j = true;

    /* JADX INFO: renamed from: k */
    private boolean f17481k;

    /* JADX INFO: renamed from: l */
    private boolean f17482l;

    /* JADX INFO: renamed from: m */
    private boolean f17483m;

    /* JADX INFO: renamed from: n */
    private boolean f17484n;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.G0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: j */
        void mo19170j(C3848G0 c3848g0);
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.G0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: B */
        void mo4557B(int i8, Object obj);
    }

    public C3848G0(a aVar, b bVar, AbstractC7856N abstractC7856N, int i8, InterfaceC0149h interfaceC0149h, Looper looper) {
        this.f17472b = aVar;
        this.f17471a = bVar;
        this.f17474d = abstractC7856N;
        this.f17477g = looper;
        this.f17473c = interfaceC0149h;
        this.f17478h = i8;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19157a() {
        return this.f17480j;
    }

    /* JADX INFO: renamed from: b */
    public Looper m19158b() {
        return this.f17477g;
    }

    /* JADX INFO: renamed from: c */
    public int m19159c() {
        return this.f17478h;
    }

    /* JADX INFO: renamed from: d */
    public Object m19160d() {
        return this.f17476f;
    }

    /* JADX INFO: renamed from: e */
    public long m19161e() {
        return this.f17479i;
    }

    /* JADX INFO: renamed from: f */
    public b m19162f() {
        return this.f17471a;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC7856N m19163g() {
        return this.f17474d;
    }

    /* JADX INFO: renamed from: h */
    public int m19164h() {
        return this.f17475e;
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m19165i() {
        return this.f17484n;
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m19166j(boolean z8) {
        this.f17482l = z8 | this.f17482l;
        this.f17483m = true;
        notifyAll();
    }

    /* JADX INFO: renamed from: k */
    public C3848G0 m19167k() {
        AbstractC1315o.m5667u(!this.f17481k);
        if (this.f17479i == -9223372036854775807L) {
            AbstractC1315o.m5650d(this.f17480j);
        }
        this.f17481k = true;
        this.f17472b.mo19170j(this);
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C3848G0 m19168l(Object obj) {
        AbstractC1315o.m5667u(!this.f17481k);
        this.f17476f = obj;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public C3848G0 m19169m(int i8) {
        AbstractC1315o.m5667u(!this.f17481k);
        this.f17475e = i8;
        return this;
    }
}
