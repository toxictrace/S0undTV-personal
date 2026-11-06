package p281e3;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.C4450n;
import com.bumptech.glide.ComponentCallbacks2C4420d;
import com.bumptech.glide.ComponentCallbacks2C4451o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p129O2.InterfaceC1777a;
import p156R2.InterfaceC2253f;
import p156R2.InterfaceC2260m;
import p174T2.AbstractC2441l;
import p183U2.InterfaceC2531d;
import p330j3.C6471h;
import p339k3.AbstractC6524c;
import p348l3.InterfaceC6572b;
import p357m3.C6626b;
import p366n3.AbstractC6725k;
import p366n3.AbstractC6726l;

/* JADX INFO: renamed from: e3.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5978g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1777a f26628a;

    /* JADX INFO: renamed from: b */
    private final Handler f26629b;

    /* JADX INFO: renamed from: c */
    private final List f26630c;

    /* JADX INFO: renamed from: d */
    final ComponentCallbacks2C4451o f26631d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2531d f26632e;

    /* JADX INFO: renamed from: f */
    private boolean f26633f;

    /* JADX INFO: renamed from: g */
    private boolean f26634g;

    /* JADX INFO: renamed from: h */
    private boolean f26635h;

    /* JADX INFO: renamed from: i */
    private C4450n f26636i;

    /* JADX INFO: renamed from: j */
    private a f26637j;

    /* JADX INFO: renamed from: k */
    private boolean f26638k;

    /* JADX INFO: renamed from: l */
    private a f26639l;

    /* JADX INFO: renamed from: m */
    private Bitmap f26640m;

    /* JADX INFO: renamed from: n */
    private InterfaceC2260m f26641n;

    /* JADX INFO: renamed from: o */
    private a f26642o;

    /* JADX INFO: renamed from: p */
    private int f26643p;

    /* JADX INFO: renamed from: q */
    private int f26644q;

    /* JADX INFO: renamed from: r */
    private int f26645r;

    /* JADX INFO: renamed from: e3.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC6524c {

        /* JADX INFO: renamed from: q */
        private final Handler f26646q;

        /* JADX INFO: renamed from: r */
        final int f26647r;

        /* JADX INFO: renamed from: s */
        private final long f26648s;

        /* JADX INFO: renamed from: t */
        private Bitmap f26649t;

        a(Handler handler, int i8, long j8) {
            this.f26646q = handler;
            this.f26647r = i8;
            this.f26648s = j8;
        }

        /* JADX INFO: renamed from: f */
        Bitmap m30022f() {
            return this.f26649t;
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo4256j(Bitmap bitmap, InterfaceC6572b interfaceC6572b) {
            this.f26649t = bitmap;
            this.f26646q.sendMessageAtTime(this.f26646q.obtainMessage(1, this), this.f26648s);
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: n */
        public void mo4257n(Drawable drawable) {
            this.f26649t = null;
        }
    }

    /* JADX INFO: renamed from: e3.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo29994a();
    }

    /* JADX INFO: renamed from: e3.g$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == 1) {
                C5978g.this.m30018m((a) message.obj);
                return true;
            }
            if (i8 != 2) {
                return false;
            }
            C5978g.this.f26631d.m23332p((a) message.obj);
            return false;
        }
    }

    C5978g(ComponentCallbacks2C4420d componentCallbacks2C4420d, InterfaceC1777a interfaceC1777a, int i8, int i9, InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this(componentCallbacks2C4420d.m23177g(), ComponentCallbacks2C4420d.m23174z(componentCallbacks2C4420d.m23179i()), interfaceC1777a, null, m30004i(ComponentCallbacks2C4420d.m23174z(componentCallbacks2C4420d.m23179i()), i8, i9), interfaceC2260m, bitmap);
    }

    /* JADX INFO: renamed from: g */
    private static InterfaceC2253f m30003g() {
        return new C6626b(Double.valueOf(Math.random()));
    }

    /* JADX INFO: renamed from: i */
    private static C4450n m30004i(ComponentCallbacks2C4451o componentCallbacks2C4451o, int i8, int i9) {
        return componentCallbacks2C4451o.mo7841l().mo7785a(((C6471h) ((C6471h) C6471h.m31733s0(AbstractC2441l.f10266b).mo7802p0(true)).mo7800k0(true)).mo7784Z(i8, i9));
    }

    /* JADX INFO: renamed from: l */
    private void m30005l() {
        if (!this.f26633f || this.f26634g) {
            return;
        }
        if (this.f26635h) {
            AbstractC6725k.m32299b(this.f26642o == null, "Pending target must be null when starting from the first frame");
            this.f26628a.mo8471f();
            this.f26635h = false;
        }
        a aVar = this.f26642o;
        if (aVar != null) {
            this.f26642o = null;
            m30018m(aVar);
            return;
        }
        this.f26634g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f26628a.mo8469d());
        this.f26628a.mo8467b();
        this.f26639l = new a(this.f26629b, this.f26628a.mo8472g(), jUptimeMillis);
        this.f26636i.mo7785a(C6471h.m31737w0(m30003g())).mo7807E0(this.f26628a).m23326y0(this.f26639l);
    }

    /* JADX INFO: renamed from: n */
    private void m30006n() {
        Bitmap bitmap = this.f26640m;
        if (bitmap != null) {
            this.f26632e.mo12062d(bitmap);
            this.f26640m = null;
        }
    }

    /* JADX INFO: renamed from: p */
    private void m30007p() {
        if (this.f26633f) {
            return;
        }
        this.f26633f = true;
        this.f26638k = false;
        m30005l();
    }

    /* JADX INFO: renamed from: q */
    private void m30008q() {
        this.f26633f = false;
    }

    /* JADX INFO: renamed from: a */
    void m30009a() {
        this.f26630c.clear();
        m30006n();
        m30008q();
        a aVar = this.f26637j;
        if (aVar != null) {
            this.f26631d.m23332p(aVar);
            this.f26637j = null;
        }
        a aVar2 = this.f26639l;
        if (aVar2 != null) {
            this.f26631d.m23332p(aVar2);
            this.f26639l = null;
        }
        a aVar3 = this.f26642o;
        if (aVar3 != null) {
            this.f26631d.m23332p(aVar3);
            this.f26642o = null;
        }
        this.f26628a.clear();
        this.f26638k = true;
    }

    /* JADX INFO: renamed from: b */
    ByteBuffer m30010b() {
        return this.f26628a.getData().asReadOnlyBuffer();
    }

    /* JADX INFO: renamed from: c */
    Bitmap m30011c() {
        a aVar = this.f26637j;
        return aVar != null ? aVar.m30022f() : this.f26640m;
    }

    /* JADX INFO: renamed from: d */
    int m30012d() {
        a aVar = this.f26637j;
        if (aVar != null) {
            return aVar.f26647r;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    Bitmap m30013e() {
        return this.f26640m;
    }

    /* JADX INFO: renamed from: f */
    int m30014f() {
        return this.f26628a.mo8468c();
    }

    /* JADX INFO: renamed from: h */
    int m30015h() {
        return this.f26645r;
    }

    /* JADX INFO: renamed from: j */
    int m30016j() {
        return this.f26628a.mo8473h() + this.f26643p;
    }

    /* JADX INFO: renamed from: k */
    int m30017k() {
        return this.f26644q;
    }

    /* JADX INFO: renamed from: m */
    void m30018m(a aVar) {
        this.f26634g = false;
        if (this.f26638k) {
            this.f26629b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f26633f) {
            if (this.f26635h) {
                this.f26629b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f26642o = aVar;
                return;
            }
        }
        if (aVar.m30022f() != null) {
            m30006n();
            a aVar2 = this.f26637j;
            this.f26637j = aVar;
            for (int size = this.f26630c.size() - 1; size >= 0; size--) {
                ((b) this.f26630c.get(size)).mo29994a();
            }
            if (aVar2 != null) {
                this.f26629b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m30005l();
    }

    /* JADX INFO: renamed from: o */
    void m30019o(InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this.f26641n = (InterfaceC2260m) AbstractC6725k.m32302e(interfaceC2260m);
        this.f26640m = (Bitmap) AbstractC6725k.m32302e(bitmap);
        this.f26636i = this.f26636i.mo7785a(new C6471h().mo7801l0(interfaceC2260m));
        this.f26643p = AbstractC6726l.m32312i(bitmap);
        this.f26644q = bitmap.getWidth();
        this.f26645r = bitmap.getHeight();
    }

    /* JADX INFO: renamed from: r */
    void m30020r(b bVar) {
        if (this.f26638k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f26630c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f26630c.isEmpty();
        this.f26630c.add(bVar);
        if (zIsEmpty) {
            m30007p();
        }
    }

    /* JADX INFO: renamed from: s */
    void m30021s(b bVar) {
        this.f26630c.remove(bVar);
        if (this.f26630c.isEmpty()) {
            m30008q();
        }
    }

    C5978g(InterfaceC2531d interfaceC2531d, ComponentCallbacks2C4451o componentCallbacks2C4451o, InterfaceC1777a interfaceC1777a, Handler handler, C4450n c4450n, InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this.f26630c = new ArrayList();
        this.f26631d = componentCallbacks2C4451o;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f26632e = interfaceC2531d;
        this.f26629b = handler;
        this.f26636i = c4450n;
        this.f26628a = interfaceC1777a;
        m30019o(interfaceC2260m, bitmap);
    }
}
