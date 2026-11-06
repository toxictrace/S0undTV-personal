package p415s6;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: renamed from: s6.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7265p {

    /* JADX INFO: renamed from: a */
    private int f31434a;

    /* JADX INFO: renamed from: b */
    private WindowManager f31435b;

    /* JADX INFO: renamed from: c */
    private OrientationEventListener f31436c;

    /* JADX INFO: renamed from: d */
    private InterfaceC7264o f31437d;

    /* JADX INFO: renamed from: s6.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends OrientationEventListener {
        a(Context context, int i8) {
            super(context, i8);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i8) {
            int rotation;
            WindowManager windowManager = C7265p.this.f31435b;
            InterfaceC7264o interfaceC7264o = C7265p.this.f31437d;
            if (C7265p.this.f31435b == null || interfaceC7264o == null || (rotation = windowManager.getDefaultDisplay().getRotation()) == C7265p.this.f31434a) {
                return;
            }
            C7265p.this.f31434a = rotation;
            interfaceC7264o.mo28401a(rotation);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m34078e(Context context, InterfaceC7264o interfaceC7264o) {
        m34079f();
        Context applicationContext = context.getApplicationContext();
        this.f31437d = interfaceC7264o;
        this.f31435b = (WindowManager) applicationContext.getSystemService("window");
        a aVar = new a(applicationContext, 3);
        this.f31436c = aVar;
        aVar.enable();
        this.f31434a = this.f31435b.getDefaultDisplay().getRotation();
    }

    /* JADX INFO: renamed from: f */
    public void m34079f() {
        OrientationEventListener orientationEventListener = this.f31436c;
        if (orientationEventListener != null) {
            orientationEventListener.disable();
        }
        this.f31436c = null;
        this.f31435b = null;
        this.f31437d = null;
    }
}
