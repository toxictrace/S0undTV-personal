package p339k3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.ComponentCallbacks2C4451o;
import p330j3.InterfaceC6467d;
import p348l3.InterfaceC6572b;

/* JADX INFO: renamed from: k3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6529h extends AbstractC6524c {

    /* JADX INFO: renamed from: r */
    private static final Handler f28782r = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: renamed from: q */
    private final ComponentCallbacks2C4451o f28783q;

    /* JADX INFO: renamed from: k3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((C6529h) message.obj).m31904f();
            return true;
        }
    }

    private C6529h(ComponentCallbacks2C4451o componentCallbacks2C4451o, int i8, int i9) {
        super(i8, i9);
        this.f28783q = componentCallbacks2C4451o;
    }

    /* JADX INFO: renamed from: l */
    public static C6529h m31903l(ComponentCallbacks2C4451o componentCallbacks2C4451o, int i8, int i9) {
        return new C6529h(componentCallbacks2C4451o, i8, i9);
    }

    /* JADX INFO: renamed from: f */
    void m31904f() {
        this.f28783q.m23332p(this);
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: j */
    public void mo4256j(Object obj, InterfaceC6572b interfaceC6572b) {
        InterfaceC6467d interfaceC6467dMo23209a = mo23209a();
        if (interfaceC6467dMo23209a == null || !interfaceC6467dMo23209a.mo31723i()) {
            return;
        }
        f28782r.obtainMessage(1, this).sendToTarget();
    }

    @Override // p339k3.InterfaceC6531j
    /* JADX INFO: renamed from: n */
    public void mo4257n(Drawable drawable) {
    }
}
