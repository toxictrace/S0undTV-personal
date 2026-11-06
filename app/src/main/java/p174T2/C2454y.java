package p174T2;

import com.bumptech.glide.load.data.InterfaceC4438d;
import java.io.File;
import java.util.List;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2253f;
import p210X2.InterfaceC2807n;
import p375o3.AbstractC6775b;

/* JADX INFO: renamed from: T2.y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2454y implements InterfaceC2435f, InterfaceC4438d.a {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2435f.a f10365n;

    /* JADX INFO: renamed from: o */
    private final C2436g f10366o;

    /* JADX INFO: renamed from: p */
    private int f10367p;

    /* JADX INFO: renamed from: q */
    private int f10368q = -1;

    /* JADX INFO: renamed from: r */
    private InterfaceC2253f f10369r;

    /* JADX INFO: renamed from: s */
    private List f10370s;

    /* JADX INFO: renamed from: t */
    private int f10371t;

    /* JADX INFO: renamed from: u */
    private volatile InterfaceC2807n.a f10372u;

    /* JADX INFO: renamed from: v */
    private File f10373v;

    /* JADX INFO: renamed from: w */
    private C2455z f10374w;

    C2454y(C2436g c2436g, InterfaceC2435f.a aVar) {
        this.f10366o = c2436g;
        this.f10365n = aVar;
    }

    /* JADX INFO: renamed from: b */
    private boolean m11548b() {
        return this.f10371t < this.f10370s.size();
    }

    @Override // p174T2.InterfaceC2435f
    /* JADX INFO: renamed from: a */
    public boolean mo11385a() {
        AbstractC6775b.m32467a("ResourceCacheGenerator.startNext");
        try {
            List listM11405c = this.f10366o.m11405c();
            boolean z8 = false;
            if (listM11405c.isEmpty()) {
                AbstractC6775b.m32471e();
                return false;
            }
            List listM11415m = this.f10366o.m11415m();
            if (listM11415m.isEmpty()) {
                if (File.class.equals(this.f10366o.m11420r())) {
                    AbstractC6775b.m32471e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f10366o.m11411i() + " to " + this.f10366o.m11420r());
            }
            while (true) {
                if (this.f10370s != null && m11548b()) {
                    this.f10372u = null;
                    while (!z8 && m11548b()) {
                        List list = this.f10370s;
                        int i8 = this.f10371t;
                        this.f10371t = i8 + 1;
                        this.f10372u = ((InterfaceC2807n) list.get(i8)).mo13207b(this.f10373v, this.f10366o.m11422t(), this.f10366o.m11408f(), this.f10366o.m11413k());
                        if (this.f10372u != null && this.f10366o.m11423u(this.f10372u.f11790c.mo10855a())) {
                            this.f10372u.f11790c.mo10858e(this.f10366o.m11414l(), this);
                            z8 = true;
                        }
                    }
                    AbstractC6775b.m32471e();
                    return z8;
                }
                int i9 = this.f10368q + 1;
                this.f10368q = i9;
                if (i9 >= listM11415m.size()) {
                    int i10 = this.f10367p + 1;
                    this.f10367p = i10;
                    if (i10 >= listM11405c.size()) {
                        AbstractC6775b.m32471e();
                        return false;
                    }
                    this.f10368q = 0;
                }
                InterfaceC2253f interfaceC2253f = (InterfaceC2253f) listM11405c.get(this.f10367p);
                Class cls = (Class) listM11415m.get(this.f10368q);
                this.f10374w = new C2455z(this.f10366o.m11404b(), interfaceC2253f, this.f10366o.m11418p(), this.f10366o.m11422t(), this.f10366o.m11408f(), this.f10366o.m11421s(cls), cls, this.f10366o.m11413k());
                File fileMo12266b = this.f10366o.m11406d().mo12266b(this.f10374w);
                this.f10373v = fileMo12266b;
                if (fileMo12266b != null) {
                    this.f10369r = interfaceC2253f;
                    this.f10370s = this.f10366o.m11412j(fileMo12266b);
                    this.f10371t = 0;
                }
            }
        } catch (Throwable th) {
            AbstractC6775b.m32471e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
    /* JADX INFO: renamed from: c */
    public void mo11392c(Exception exc) {
        this.f10365n.mo11391i(this.f10374w, exc, this.f10372u.f11790c, EnumC2248a.RESOURCE_DISK_CACHE);
    }

    @Override // p174T2.InterfaceC2435f
    public void cancel() {
        InterfaceC2807n.a aVar = this.f10372u;
        if (aVar != null) {
            aVar.f11790c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
    /* JADX INFO: renamed from: f */
    public void mo11393f(Object obj) {
        this.f10365n.mo11388f(this.f10369r, obj, this.f10372u.f11790c, EnumC2248a.RESOURCE_DISK_CACHE, this.f10374w);
    }
}
