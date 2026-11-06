package p174T2;

import android.util.Log;
import com.bumptech.glide.load.data.InterfaceC4438d;
import com.bumptech.glide.load.data.InterfaceC4439e;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import p156R2.EnumC2248a;
import p156R2.InterfaceC2251d;
import p156R2.InterfaceC2253f;
import p192V2.InterfaceC2594a;
import p210X2.InterfaceC2807n;
import p366n3.AbstractC6721g;

/* JADX INFO: renamed from: T2.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2429B implements InterfaceC2435f, InterfaceC2435f.a {

    /* JADX INFO: renamed from: n */
    private final C2436g f10150n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2435f.a f10151o;

    /* JADX INFO: renamed from: p */
    private volatile int f10152p;

    /* JADX INFO: renamed from: q */
    private volatile C2432c f10153q;

    /* JADX INFO: renamed from: r */
    private volatile Object f10154r;

    /* JADX INFO: renamed from: s */
    private volatile InterfaceC2807n.a f10155s;

    /* JADX INFO: renamed from: t */
    private volatile C2433d f10156t;

    /* JADX INFO: renamed from: T2.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC4438d.a {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC2807n.a f10157n;

        a(InterfaceC2807n.a aVar) {
            this.f10157n = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
        /* JADX INFO: renamed from: c */
        public void mo11392c(Exception exc) {
            if (C2429B.this.m11387e(this.f10157n)) {
                C2429B.this.m11390h(this.f10157n, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4438d.a
        /* JADX INFO: renamed from: f */
        public void mo11393f(Object obj) {
            if (C2429B.this.m11387e(this.f10157n)) {
                C2429B.this.m11389g(this.f10157n, obj);
            }
        }
    }

    C2429B(C2436g c2436g, InterfaceC2435f.a aVar) {
        this.f10150n = c2436g;
        this.f10151o = aVar;
    }

    /* JADX INFO: renamed from: c */
    private boolean m11382c(Object obj) throws Throwable {
        Throwable th;
        long jM32286b = AbstractC6721g.m32286b();
        boolean z8 = false;
        try {
            InterfaceC4439e interfaceC4439eM11417o = this.f10150n.m11417o(obj);
            Object objMo22287a = interfaceC4439eM11417o.mo22287a();
            InterfaceC2251d interfaceC2251dM11419q = this.f10150n.m11419q(objMo22287a);
            C2434e c2434e = new C2434e(interfaceC2251dM11419q, objMo22287a, this.f10150n.m11413k());
            C2433d c2433d = new C2433d(this.f10155s.f11788a, this.f10150n.m11418p());
            InterfaceC2594a interfaceC2594aM11406d = this.f10150n.m11406d();
            interfaceC2594aM11406d.mo12265a(c2433d, c2434e);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + c2433d + ", data: " + obj + ", encoder: " + interfaceC2251dM11419q + ", duration: " + AbstractC6721g.m32285a(jM32286b));
            }
            if (interfaceC2594aM11406d.mo12266b(c2433d) != null) {
                this.f10156t = c2433d;
                this.f10153q = new C2432c(Collections.singletonList(this.f10155s.f11788a), this.f10150n, this);
                this.f10155s.f11790c.mo10856b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f10156t + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f10151o.mo11388f(this.f10155s.f11788a, interfaceC4439eM11417o.mo22287a(), this.f10155s.f11790c, this.f10155s.f11790c.mo10857d(), this.f10155s.f11788a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z8 = true;
                if (z8) {
                    throw th;
                }
                this.f10155s.f11790c.mo10856b();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m11383d() {
        return this.f10152p < this.f10150n.m11409g().size();
    }

    /* JADX INFO: renamed from: j */
    private void m11384j(InterfaceC2807n.a aVar) {
        this.f10155s.f11790c.mo10858e(this.f10150n.m11414l(), new a(aVar));
    }

    @Override // p174T2.InterfaceC2435f
    /* JADX INFO: renamed from: a */
    public boolean mo11385a() {
        if (this.f10154r != null) {
            Object obj = this.f10154r;
            this.f10154r = null;
            try {
                if (!m11382c(obj)) {
                    return true;
                }
            } catch (IOException e9) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e9);
                }
            }
        }
        if (this.f10153q != null && this.f10153q.mo11385a()) {
            return true;
        }
        this.f10153q = null;
        this.f10155s = null;
        boolean z8 = false;
        while (!z8 && m11383d()) {
            List listM11409g = this.f10150n.m11409g();
            int i8 = this.f10152p;
            this.f10152p = i8 + 1;
            this.f10155s = (InterfaceC2807n.a) listM11409g.get(i8);
            if (this.f10155s != null && (this.f10150n.m11407e().mo11478c(this.f10155s.f11790c.mo10857d()) || this.f10150n.m11423u(this.f10155s.f11790c.mo10855a()))) {
                m11384j(this.f10155s);
                z8 = true;
            }
        }
        return z8;
    }

    @Override // p174T2.InterfaceC2435f.a
    /* JADX INFO: renamed from: b */
    public void mo11386b() {
        throw new UnsupportedOperationException();
    }

    @Override // p174T2.InterfaceC2435f
    public void cancel() {
        InterfaceC2807n.a aVar = this.f10155s;
        if (aVar != null) {
            aVar.f11790c.cancel();
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m11387e(InterfaceC2807n.a aVar) {
        InterfaceC2807n.a aVar2 = this.f10155s;
        return aVar2 != null && aVar2 == aVar;
    }

    @Override // p174T2.InterfaceC2435f.a
    /* JADX INFO: renamed from: f */
    public void mo11388f(InterfaceC2253f interfaceC2253f, Object obj, InterfaceC4438d interfaceC4438d, EnumC2248a enumC2248a, InterfaceC2253f interfaceC2253f2) {
        this.f10151o.mo11388f(interfaceC2253f, obj, interfaceC4438d, this.f10155s.f11790c.mo10857d(), interfaceC2253f);
    }

    /* JADX INFO: renamed from: g */
    void m11389g(InterfaceC2807n.a aVar, Object obj) {
        AbstractC2441l abstractC2441lM11407e = this.f10150n.m11407e();
        if (obj != null && abstractC2441lM11407e.mo11478c(aVar.f11790c.mo10857d())) {
            this.f10154r = obj;
            this.f10151o.mo11386b();
        } else {
            InterfaceC2435f.a aVar2 = this.f10151o;
            InterfaceC2253f interfaceC2253f = aVar.f11788a;
            InterfaceC4438d interfaceC4438d = aVar.f11790c;
            aVar2.mo11388f(interfaceC2253f, obj, interfaceC4438d, interfaceC4438d.mo10857d(), this.f10156t);
        }
    }

    /* JADX INFO: renamed from: h */
    void m11390h(InterfaceC2807n.a aVar, Exception exc) {
        InterfaceC2435f.a aVar2 = this.f10151o;
        C2433d c2433d = this.f10156t;
        InterfaceC4438d interfaceC4438d = aVar.f11790c;
        aVar2.mo11391i(c2433d, exc, interfaceC4438d, interfaceC4438d.mo10857d());
    }

    @Override // p174T2.InterfaceC2435f.a
    /* JADX INFO: renamed from: i */
    public void mo11391i(InterfaceC2253f interfaceC2253f, Exception exc, InterfaceC4438d interfaceC4438d, EnumC2248a enumC2248a) {
        this.f10151o.mo11391i(interfaceC2253f, exc, interfaceC4438d, this.f10155s.f11790c.mo10857d());
    }
}
