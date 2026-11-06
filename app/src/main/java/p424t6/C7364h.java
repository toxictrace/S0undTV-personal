package p424t6;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p186U5.C2551b;
import p195V5.AbstractC2638a;
import p415s6.C7266q;
import p415s6.C7267r;

/* JADX INFO: renamed from: t6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7364h {

    /* JADX INFO: renamed from: n */
    private static final String f31859n = "h";

    /* JADX INFO: renamed from: a */
    private Camera f31860a;

    /* JADX INFO: renamed from: b */
    private Camera.CameraInfo f31861b;

    /* JADX INFO: renamed from: c */
    private C7357a f31862c;

    /* JADX INFO: renamed from: d */
    private C2551b f31863d;

    /* JADX INFO: renamed from: e */
    private boolean f31864e;

    /* JADX INFO: renamed from: f */
    private String f31865f;

    /* JADX INFO: renamed from: h */
    private C7369m f31867h;

    /* JADX INFO: renamed from: i */
    private C7266q f31868i;

    /* JADX INFO: renamed from: j */
    private C7266q f31869j;

    /* JADX INFO: renamed from: l */
    private Context f31871l;

    /* JADX INFO: renamed from: g */
    private C7365i f31866g = new C7365i();

    /* JADX INFO: renamed from: k */
    private int f31870k = -1;

    /* JADX INFO: renamed from: m */
    private final a f31872m = new a();

    /* JADX INFO: renamed from: t6.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class a implements Camera.PreviewCallback {

        /* JADX INFO: renamed from: a */
        private InterfaceC7372p f31873a;

        /* JADX INFO: renamed from: b */
        private C7266q f31874b;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m34676a(InterfaceC7372p interfaceC7372p) {
            this.f31873a = interfaceC7372p;
        }

        /* JADX INFO: renamed from: b */
        public void m34677b(C7266q c7266q) {
            this.f31874b = c7266q;
        }

        @Override // android.hardware.Camera.PreviewCallback
        public void onPreviewFrame(byte[] bArr, Camera camera) {
            C7266q c7266q = this.f31874b;
            InterfaceC7372p interfaceC7372p = this.f31873a;
            if (c7266q == null || interfaceC7372p == null) {
                Log.d(C7364h.f31859n, "Got preview callback, but no handler or resolution available");
                if (interfaceC7372p != null) {
                    interfaceC7372p.mo34064a(new Exception("No resolution available"));
                    return;
                }
                return;
            }
            try {
                if (bArr == null) {
                    throw new NullPointerException("No preview data received");
                }
                C7267r c7267r = new C7267r(bArr, c7266q.f31439n, c7266q.f31440o, camera.getParameters().getPreviewFormat(), C7364h.this.m34664f());
                if (C7364h.this.f31861b.facing == 1) {
                    c7267r.m34088e(true);
                }
                interfaceC7372p.mo34065b(c7267r);
            } catch (RuntimeException e9) {
                Log.e(C7364h.f31859n, "Camera preview failed", e9);
                interfaceC7372p.mo34064a(e9);
            }
        }
    }

    public C7364h(Context context) {
        this.f31871l = context;
    }

    /* JADX INFO: renamed from: c */
    private int m34656c() {
        int iM34699c = this.f31867h.m34699c();
        int i8 = 0;
        if (iM34699c != 0) {
            if (iM34699c == 1) {
                i8 = 90;
            } else if (iM34699c == 2) {
                i8 = 180;
            } else if (iM34699c == 3) {
                i8 = 270;
            }
        }
        Camera.CameraInfo cameraInfo = this.f31861b;
        int i9 = cameraInfo.facing == 1 ? (360 - ((cameraInfo.orientation + i8) % 360)) % 360 : ((cameraInfo.orientation - i8) + 360) % 360;
        Log.i(f31859n, "Camera Display Orientation: " + i9);
        return i9;
    }

    /* JADX INFO: renamed from: g */
    private Camera.Parameters m34657g() {
        Camera.Parameters parameters = this.f31860a.getParameters();
        String str = this.f31865f;
        if (str == null) {
            this.f31865f = parameters.flatten();
            return parameters;
        }
        parameters.unflatten(str);
        return parameters;
    }

    /* JADX INFO: renamed from: i */
    private static List m34658i(Camera.Parameters parameters) {
        List<Camera.Size> supportedPreviewSizes = parameters.getSupportedPreviewSizes();
        ArrayList arrayList = new ArrayList();
        if (supportedPreviewSizes == null) {
            Camera.Size previewSize = parameters.getPreviewSize();
            if (previewSize != null) {
                new C7266q(previewSize.width, previewSize.height);
                arrayList.add(new C7266q(previewSize.width, previewSize.height));
                return arrayList;
            }
        } else {
            for (Camera.Size size : supportedPreviewSizes) {
                arrayList.add(new C7266q(size.width, size.height));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    private void m34659n(int i8) {
        this.f31860a.setDisplayOrientation(i8);
    }

    /* JADX INFO: renamed from: p */
    private void m34660p(boolean z8) {
        Camera.Parameters parametersM34657g = m34657g();
        if (parametersM34657g == null) {
            Log.w(f31859n, "Device error: no camera parameters are available. Proceeding without configuration.");
            return;
        }
        String str = f31859n;
        Log.i(str, "Initial camera parameters: " + parametersM34657g.flatten());
        if (z8) {
            Log.w(str, "In camera config safe mode -- most settings will not be honored");
        }
        AbstractC7359c.m34620g(parametersM34657g, this.f31866g.m34678a(), z8);
        if (!z8) {
            AbstractC7359c.m34624k(parametersM34657g, false);
            if (this.f31866g.m34685h()) {
                AbstractC7359c.m34622i(parametersM34657g);
            }
            if (this.f31866g.m34682e()) {
                AbstractC7359c.m34616c(parametersM34657g);
            }
            if (this.f31866g.m34684g()) {
                AbstractC7359c.m34625l(parametersM34657g);
                AbstractC7359c.m34621h(parametersM34657g);
                AbstractC7359c.m34623j(parametersM34657g);
            }
        }
        List listM34658i = m34658i(parametersM34657g);
        if (listM34658i.size() == 0) {
            this.f31868i = null;
        } else {
            C7266q c7266qM34697a = this.f31867h.m34697a(listM34658i, m34666j());
            this.f31868i = c7266qM34697a;
            parametersM34657g.setPreviewSize(c7266qM34697a.f31439n, c7266qM34697a.f31440o);
        }
        if (Build.DEVICE.equals("glass-1")) {
            AbstractC7359c.m34618e(parametersM34657g);
        }
        Log.i(str, "Final camera parameters: " + parametersM34657g.flatten());
        this.f31860a.setParameters(parametersM34657g);
    }

    /* JADX INFO: renamed from: r */
    private void m34661r() {
        try {
            int iM34656c = m34656c();
            this.f31870k = iM34656c;
            m34659n(iM34656c);
        } catch (Exception unused) {
            Log.w(f31859n, "Failed to set rotation.");
        }
        try {
            m34660p(false);
        } catch (Exception unused2) {
            try {
                m34660p(true);
            } catch (Exception unused3) {
                Log.w(f31859n, "Camera rejected even safe-mode parameters! No configuration");
            }
        }
        Camera.Size previewSize = this.f31860a.getParameters().getPreviewSize();
        if (previewSize == null) {
            this.f31869j = this.f31868i;
        } else {
            this.f31869j = new C7266q(previewSize.width, previewSize.height);
        }
        this.f31872m.m34677b(this.f31869j);
    }

    /* JADX INFO: renamed from: d */
    public void m34662d() {
        Camera camera = this.f31860a;
        if (camera != null) {
            camera.release();
            this.f31860a = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m34663e() {
        if (this.f31860a == null) {
            throw new RuntimeException("Camera not open");
        }
        m34661r();
    }

    /* JADX INFO: renamed from: f */
    public int m34664f() {
        return this.f31870k;
    }

    /* JADX INFO: renamed from: h */
    public C7266q m34665h() {
        if (this.f31869j == null) {
            return null;
        }
        return m34666j() ? this.f31869j.m34081f() : this.f31869j;
    }

    /* JADX INFO: renamed from: j */
    public boolean m34666j() {
        int i8 = this.f31870k;
        if (i8 != -1) {
            return i8 % 180 != 0;
        }
        throw new IllegalStateException("Rotation not calculated yet. Call configure() first.");
    }

    /* JADX INFO: renamed from: k */
    public boolean m34667k() {
        String flashMode;
        Camera.Parameters parameters = this.f31860a.getParameters();
        return (parameters == null || (flashMode = parameters.getFlashMode()) == null || (!"on".equals(flashMode) && !"torch".equals(flashMode))) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public void m34668l() {
        Camera cameraM12415b = AbstractC2638a.m12415b(this.f31866g.m34679b());
        this.f31860a = cameraM12415b;
        if (cameraM12415b == null) {
            throw new RuntimeException("Failed to open camera");
        }
        int iM12414a = AbstractC2638a.m12414a(this.f31866g.m34679b());
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        this.f31861b = cameraInfo;
        Camera.getCameraInfo(iM12414a, cameraInfo);
    }

    /* JADX INFO: renamed from: m */
    public void m34669m(InterfaceC7372p interfaceC7372p) {
        Camera camera = this.f31860a;
        if (camera == null || !this.f31864e) {
            return;
        }
        this.f31872m.m34676a(interfaceC7372p);
        camera.setOneShotPreviewCallback(this.f31872m);
    }

    /* JADX INFO: renamed from: o */
    public void m34670o(C7365i c7365i) {
        this.f31866g = c7365i;
    }

    /* JADX INFO: renamed from: q */
    public void m34671q(C7369m c7369m) {
        this.f31867h = c7369m;
    }

    /* JADX INFO: renamed from: s */
    public void m34672s(C7366j c7366j) throws IOException {
        c7366j.m34688a(this.f31860a);
    }

    /* JADX INFO: renamed from: t */
    public void m34673t(boolean z8) {
        if (this.f31860a != null) {
            try {
                if (z8 != m34667k()) {
                    C7357a c7357a = this.f31862c;
                    if (c7357a != null) {
                        c7357a.m34612j();
                    }
                    Camera.Parameters parameters = this.f31860a.getParameters();
                    AbstractC7359c.m34624k(parameters, z8);
                    if (this.f31866g.m34683f()) {
                        AbstractC7359c.m34617d(parameters, z8);
                    }
                    this.f31860a.setParameters(parameters);
                    C7357a c7357a2 = this.f31862c;
                    if (c7357a2 != null) {
                        c7357a2.m34611i();
                    }
                }
            } catch (RuntimeException e9) {
                Log.e(f31859n, "Failed to set torch", e9);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m34674u() {
        Camera camera = this.f31860a;
        if (camera == null || this.f31864e) {
            return;
        }
        camera.startPreview();
        this.f31864e = true;
        this.f31862c = new C7357a(this.f31860a, this.f31866g);
        C2551b c2551b = new C2551b(this.f31871l, this, this.f31866g);
        this.f31863d = c2551b;
        c2551b.m12135c();
    }

    /* JADX INFO: renamed from: v */
    public void m34675v() {
        C7357a c7357a = this.f31862c;
        if (c7357a != null) {
            c7357a.m34612j();
            this.f31862c = null;
        }
        C2551b c2551b = this.f31863d;
        if (c2551b != null) {
            c2551b.m12136d();
            this.f31863d = null;
        }
        Camera camera = this.f31860a;
        if (camera == null || !this.f31864e) {
            return;
        }
        camera.stopPreview();
        this.f31872m.m34676a(null);
        this.f31864e = false;
    }
}
