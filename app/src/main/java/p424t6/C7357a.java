package p424t6;

import android.hardware.Camera;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: t6.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7357a {

    /* JADX INFO: renamed from: i */
    private static final String f31821i = "a";

    /* JADX INFO: renamed from: j */
    private static final Collection f31822j;

    /* JADX INFO: renamed from: a */
    private boolean f31823a;

    /* JADX INFO: renamed from: b */
    private boolean f31824b;

    /* JADX INFO: renamed from: c */
    private final boolean f31825c;

    /* JADX INFO: renamed from: d */
    private final Camera f31826d;

    /* JADX INFO: renamed from: e */
    private Handler f31827e;

    /* JADX INFO: renamed from: f */
    private int f31828f = 1;

    /* JADX INFO: renamed from: g */
    private final Handler.Callback f31829g;

    /* JADX INFO: renamed from: h */
    private final Camera.AutoFocusCallback f31830h;

    /* JADX INFO: renamed from: t6.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != C7357a.this.f31828f) {
                return false;
            }
            C7357a.this.m34610h();
            return true;
        }
    }

    /* JADX INFO: renamed from: t6.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Camera.AutoFocusCallback {
        b() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m34613a(b bVar) {
            C7357a.this.f31824b = false;
            C7357a.this.m34608f();
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean z8, Camera camera) {
            C7357a.this.f31827e.post(new Runnable() { // from class: t6.b
                @Override // java.lang.Runnable
                public final void run() {
                    C7357a.b.m34613a(this.f31833n);
                }
            });
        }
    }

    static {
        ArrayList arrayList = new ArrayList(2);
        f31822j = arrayList;
        arrayList.add("auto");
        arrayList.add("macro");
    }

    public C7357a(Camera camera, C7365i c7365i) {
        a aVar = new a();
        this.f31829g = aVar;
        this.f31830h = new b();
        this.f31827e = new Handler(aVar);
        this.f31826d = camera;
        String focusMode = camera.getParameters().getFocusMode();
        boolean z8 = c7365i.m34680c() && f31822j.contains(focusMode);
        this.f31825c = z8;
        Log.i(f31821i, "Current focus mode '" + focusMode + "'; use auto focus? " + z8);
        m34611i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public synchronized void m34608f() {
        if (!this.f31823a && !this.f31827e.hasMessages(this.f31828f)) {
            Handler handler = this.f31827e;
            handler.sendMessageDelayed(handler.obtainMessage(this.f31828f), 2000L);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m34609g() {
        this.f31827e.removeMessages(this.f31828f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m34610h() {
        if (!this.f31825c || this.f31823a || this.f31824b) {
            return;
        }
        try {
            this.f31826d.autoFocus(this.f31830h);
            this.f31824b = true;
        } catch (RuntimeException e9) {
            Log.w(f31821i, "Unexpected exception while focusing", e9);
            m34608f();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m34611i() {
        this.f31823a = false;
        m34610h();
    }

    /* JADX INFO: renamed from: j */
    public void m34612j() {
        this.f31823a = true;
        this.f31824b = false;
        m34609g();
        if (this.f31825c) {
            try {
                this.f31826d.cancelAutoFocus();
            } catch (RuntimeException e9) {
                Log.w(f31821i, "Unexpected exception while cancelling focusing", e9);
            }
        }
    }
}
