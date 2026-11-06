package p147Q2;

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
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import p156R2.C2255h;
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

/* JADX INFO: renamed from: Q2.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2123q {

    /* JADX INFO: renamed from: s */
    public static final C2255h f9133s = C2255h.m10635f("com.bumptech.glide.integration.webp.decoder.WebpFrameLoader.CacheStrategy", C2122p.f9122d);

    /* JADX INFO: renamed from: a */
    private final C2116j f9134a;

    /* JADX INFO: renamed from: b */
    private final Handler f9135b;

    /* JADX INFO: renamed from: c */
    private final List f9136c;

    /* JADX INFO: renamed from: d */
    final ComponentCallbacks2C4451o f9137d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2531d f9138e;

    /* JADX INFO: renamed from: f */
    private boolean f9139f;

    /* JADX INFO: renamed from: g */
    private boolean f9140g;

    /* JADX INFO: renamed from: h */
    private boolean f9141h;

    /* JADX INFO: renamed from: i */
    private C4450n f9142i;

    /* JADX INFO: renamed from: j */
    private a f9143j;

    /* JADX INFO: renamed from: k */
    private boolean f9144k;

    /* JADX INFO: renamed from: l */
    private a f9145l;

    /* JADX INFO: renamed from: m */
    private Bitmap f9146m;

    /* JADX INFO: renamed from: n */
    private InterfaceC2260m f9147n;

    /* JADX INFO: renamed from: o */
    private a f9148o;

    /* JADX INFO: renamed from: p */
    private int f9149p;

    /* JADX INFO: renamed from: q */
    private int f9150q;

    /* JADX INFO: renamed from: r */
    private int f9151r;

    /* JADX INFO: renamed from: Q2.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a extends AbstractC6524c {

        /* JADX INFO: renamed from: q */
        private final Handler f9152q;

        /* JADX INFO: renamed from: r */
        final int f9153r;

        /* JADX INFO: renamed from: s */
        private final long f9154s;

        /* JADX INFO: renamed from: t */
        private Bitmap f9155t;

        a(Handler handler, int i8, long j8) {
            this.f9152q = handler;
            this.f9153r = i8;
            this.f9154s = j8;
        }

        /* JADX INFO: renamed from: f */
        Bitmap m10171f() {
            return this.f9155t;
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo4256j(Bitmap bitmap, InterfaceC6572b interfaceC6572b) {
            this.f9155t = bitmap;
            this.f9152q.sendMessageAtTime(this.f9152q.obtainMessage(1, this), this.f9154s);
        }

        @Override // p339k3.InterfaceC6531j
        /* JADX INFO: renamed from: n */
        public void mo4257n(Drawable drawable) {
            this.f9155t = null;
        }
    }

    /* JADX INFO: renamed from: Q2.q$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo10126a();
    }

    /* JADX INFO: renamed from: Q2.q$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class c implements Handler.Callback {
        c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i8 = message.what;
            if (i8 == 1) {
                C2123q.this.m10167n((a) message.obj);
                return true;
            }
            if (i8 != 2) {
                return false;
            }
            C2123q.this.f9137d.m23332p((a) message.obj);
            return false;
        }
    }

    /* JADX INFO: renamed from: Q2.q$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d implements InterfaceC2253f {

        /* JADX INFO: renamed from: b */
        private final InterfaceC2253f f9157b;

        /* JADX INFO: renamed from: c */
        private final int f9158c;

        d(InterfaceC2253f interfaceC2253f, int i8) {
            this.f9157b = interfaceC2253f;
            this.f9158c = i8;
        }

        @Override // p156R2.InterfaceC2253f
        /* JADX INFO: renamed from: b */
        public void mo9456b(MessageDigest messageDigest) {
            messageDigest.update(ByteBuffer.allocate(12).putInt(this.f9158c).array());
            this.f9157b.mo9456b(messageDigest);
        }

        @Override // p156R2.InterfaceC2253f
        public boolean equals(Object obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f9157b.equals(dVar.f9157b) && this.f9158c == dVar.f9158c) {
                    return true;
                }
            }
            return false;
        }

        @Override // p156R2.InterfaceC2253f
        public int hashCode() {
            return (this.f9157b.hashCode() * 31) + this.f9158c;
        }
    }

    public C2123q(ComponentCallbacks2C4420d componentCallbacks2C4420d, C2116j c2116j, int i8, int i9, InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this(componentCallbacks2C4420d.m23177g(), ComponentCallbacks2C4420d.m23174z(componentCallbacks2C4420d.m23179i()), c2116j, null, m10152j(ComponentCallbacks2C4420d.m23174z(componentCallbacks2C4420d.m23179i()), i8, i9), interfaceC2260m, bitmap);
    }

    /* JADX INFO: renamed from: g */
    private InterfaceC2253f m10151g(int i8) {
        return new d(new C6626b(this.f9134a), i8);
    }

    /* JADX INFO: renamed from: j */
    private static C4450n m10152j(ComponentCallbacks2C4451o componentCallbacks2C4451o, int i8, int i9) {
        return componentCallbacks2C4451o.mo7841l().mo7785a(((C6471h) ((C6471h) C6471h.m31733s0(AbstractC2441l.f10266b).mo7802p0(true)).mo7800k0(true)).mo7784Z(i8, i9));
    }

    /* JADX INFO: renamed from: m */
    private void m10153m() {
        if (!this.f9139f || this.f9140g) {
            return;
        }
        if (this.f9141h) {
            AbstractC6725k.m32299b(this.f9148o == null, "Pending target must be null when starting from the first frame");
            this.f9134a.mo8471f();
            this.f9141h = false;
        }
        a aVar = this.f9148o;
        if (aVar != null) {
            this.f9148o = null;
            m10167n(aVar);
            return;
        }
        this.f9140g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f9134a.mo8469d());
        this.f9134a.mo8467b();
        int iMo8472g = this.f9134a.mo8472g();
        this.f9145l = new a(this.f9135b, iMo8472g, jUptimeMillis);
        this.f9142i.mo7785a((C6471h) C6471h.m31737w0(m10151g(iMo8472g)).mo7800k0(this.f9134a.m10090l().m10144c())).mo7807E0(this.f9134a).m23326y0(this.f9145l);
    }

    /* JADX INFO: renamed from: o */
    private void m10154o() {
        Bitmap bitmap = this.f9146m;
        if (bitmap != null) {
            this.f9138e.mo12062d(bitmap);
            this.f9146m = null;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m10155q() {
        if (this.f9139f) {
            return;
        }
        this.f9139f = true;
        this.f9144k = false;
        m10153m();
    }

    /* JADX INFO: renamed from: r */
    private void m10156r() {
        this.f9139f = false;
    }

    /* JADX INFO: renamed from: a */
    void m10157a() {
        this.f9136c.clear();
        m10154o();
        m10156r();
        a aVar = this.f9143j;
        if (aVar != null) {
            this.f9137d.m23332p(aVar);
            this.f9143j = null;
        }
        a aVar2 = this.f9145l;
        if (aVar2 != null) {
            this.f9137d.m23332p(aVar2);
            this.f9145l = null;
        }
        a aVar3 = this.f9148o;
        if (aVar3 != null) {
            this.f9137d.m23332p(aVar3);
            this.f9148o = null;
        }
        this.f9134a.clear();
        this.f9144k = true;
    }

    /* JADX INFO: renamed from: b */
    ByteBuffer m10158b() {
        return this.f9134a.getData().asReadOnlyBuffer();
    }

    /* JADX INFO: renamed from: c */
    Bitmap m10159c() {
        a aVar = this.f9143j;
        return aVar != null ? aVar.m10171f() : this.f9146m;
    }

    /* JADX INFO: renamed from: d */
    int m10160d() {
        a aVar = this.f9143j;
        if (aVar != null) {
            return aVar.f9153r;
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    Bitmap m10161e() {
        return this.f9146m;
    }

    /* JADX INFO: renamed from: f */
    int m10162f() {
        return this.f9134a.mo8468c();
    }

    /* JADX INFO: renamed from: h */
    int m10163h() {
        return this.f9151r;
    }

    /* JADX INFO: renamed from: i */
    int m10164i() {
        return this.f9134a.m10092n();
    }

    /* JADX INFO: renamed from: k */
    int m10165k() {
        return this.f9134a.mo8473h() + this.f9149p;
    }

    /* JADX INFO: renamed from: l */
    int m10166l() {
        return this.f9150q;
    }

    /* JADX INFO: renamed from: n */
    void m10167n(a aVar) {
        this.f9140g = false;
        if (this.f9144k) {
            this.f9135b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f9139f) {
            if (this.f9141h) {
                this.f9135b.obtainMessage(2, aVar).sendToTarget();
                return;
            } else {
                this.f9148o = aVar;
                return;
            }
        }
        if (aVar.m10171f() != null) {
            m10154o();
            a aVar2 = this.f9143j;
            this.f9143j = aVar;
            for (int size = this.f9136c.size() - 1; size >= 0; size--) {
                try {
                    b bVar = (b) this.f9136c.get(size);
                    if (bVar != null) {
                        bVar.mo10126a();
                    }
                } catch (IndexOutOfBoundsException e9) {
                    e9.printStackTrace();
                }
            }
            if (aVar2 != null) {
                this.f9135b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        m10153m();
    }

    /* JADX INFO: renamed from: p */
    void m10168p(InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this.f9147n = (InterfaceC2260m) AbstractC6725k.m32302e(interfaceC2260m);
        this.f9146m = (Bitmap) AbstractC6725k.m32302e(bitmap);
        this.f9142i = this.f9142i.mo7785a(new C6471h().mo7801l0(interfaceC2260m));
        this.f9149p = AbstractC6726l.m32312i(bitmap);
        this.f9150q = bitmap.getWidth();
        this.f9151r = bitmap.getHeight();
    }

    /* JADX INFO: renamed from: s */
    void m10169s(b bVar) {
        if (this.f9144k) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f9136c.contains(bVar)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f9136c.isEmpty();
        this.f9136c.add(bVar);
        if (zIsEmpty) {
            m10155q();
        }
    }

    /* JADX INFO: renamed from: t */
    void m10170t(b bVar) {
        this.f9136c.remove(bVar);
        if (this.f9136c.isEmpty()) {
            m10156r();
        }
    }

    C2123q(InterfaceC2531d interfaceC2531d, ComponentCallbacks2C4451o componentCallbacks2C4451o, C2116j c2116j, Handler handler, C4450n c4450n, InterfaceC2260m interfaceC2260m, Bitmap bitmap) {
        this.f9136c = new ArrayList();
        this.f9139f = false;
        this.f9140g = false;
        this.f9141h = false;
        this.f9137d = componentCallbacks2C4451o;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new c()) : handler;
        this.f9138e = interfaceC2531d;
        this.f9135b = handler;
        this.f9142i = c4450n;
        this.f9134a = c2116j;
        m10168p(interfaceC2260m, bitmap);
    }
}
