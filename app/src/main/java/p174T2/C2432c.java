package p174T2;

import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.File;
import java.util.List;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;
import p210X2.InterfaceC2807n;
import p375o3.AbstractC6775b;

/* JADX INFO: renamed from: T2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2432c implements InterfaceC2435f, InterfaceC4438d.a {

    /* JADX INFO: renamed from: n */
    private final List f10171n;

    /* JADX INFO: renamed from: o */
    private final C2436g f10172o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC2435f.a f10173p;

    /* JADX INFO: renamed from: q */
    private int f10174q;

    /* JADX INFO: renamed from: r */
    private InterfaceC2253f f10175r;

    /* JADX INFO: renamed from: s */
    private List f10176s;

    /* JADX INFO: renamed from: t */
    private int f10177t;

    /* JADX INFO: renamed from: u */
    private volatile InterfaceC2807n.a f10178u;

    /* JADX INFO: renamed from: v */
    private File f10179v;

    C2432c(C2436g c2436g, InterfaceC2435f.a aVar) {
        this(c2436g.m11405c(), c2436g, aVar);
    }

    /* JADX INFO: renamed from: b */
    private boolean m11401b() {
        return this.f10177t < this.f10176s.size();
    }

    @Override // p174T2.InterfaceC2435f
    /* JADX INFO: renamed from: a */
    public boolean mo11385a() {
        AbstractC6775b.m32467a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z8 = false;
                if (this.f10176s != null && m11401b()) {
                    this.f10178u = null;
                    while (!z8 && m11401b()) {
                        List list = this.f10176s;
                        int i8 = this.f10177t;
                        this.f10177t = i8 + 1;
                        this.f10178u = ((InterfaceC2807n) list.get(i8)).mo13207b(this.f10179v, this.f10172o.m11422t(), this.f10172o.m11408f(), this.f10172o.m11413k());
                        if (this.f10178u != null && this.f10172o.m11423u(this.f10178u.f11790c.mo10855a())) {
                            this.f10178u.f11790c.mo10858e(this.f10172o.m11414l(), this);
                            z8 = true;
                        }
                    }
                    AbstractC6775b.m32471e();
                    return z8;
                }
                int i9 = this.f10174q + 1;
                this.f10174q = i9;
                if (i9 >= this.f10171n.size()) {
                    AbstractC6775b.m32471e();
                    return false;
                }
                InterfaceC2253f interfaceC2253f = (InterfaceC2253f) this.f10171n.get(this.f10174q);
                File fileMo12266b = this.f10172o.m11406d().mo12266b(new C2433d(interfaceC2253f, this.f10172o.m11418p()));
                this.f10179v = fileMo12266b;
                if (fileMo12266b != null) {
                    this.f10175r = interfaceC2253f;
                    this.f10176s = this.f10172o.m11412j(fileMo12266b);
                    this.f10177t = 0;
                }
            } catch (Throwable th) {
                AbstractC6775b.m32471e();
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
    /* JADX INFO: renamed from: c */
    public void mo11392c(Exception exc) {
        this.f10173p.mo11391i(this.f10175r, exc, this.f10178u.f11790c, EnumC2248a.DATA_DISK_CACHE);
    }

    @Override // p174T2.InterfaceC2435f
    public void cancel() {
        InterfaceC2807n.a aVar = this.f10178u;
        if (aVar != null) {
            aVar.f11790c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
    /* JADX INFO: renamed from: f */
    public void mo11393f(Object obj) {
        this.f10173p.mo11388f(this.f10175r, obj, this.f10178u.f11790c, EnumC2248a.DATA_DISK_CACHE, this.f10175r);
    }

    C2432c(List list, C2436g c2436g, InterfaceC2435f.a aVar) {
        this.f10174q = -1;
        this.f10171n = list;
        this.f10172o = c2436g;
        this.f10173p = aVar;
    }
}
