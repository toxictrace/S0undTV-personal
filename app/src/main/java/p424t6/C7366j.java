package p424t6;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import java.io.IOException;

/* JADX INFO: renamed from: t6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7366j {

    /* JADX INFO: renamed from: a */
    private SurfaceHolder f31890a;

    /* JADX INFO: renamed from: b */
    private SurfaceTexture f31891b;

    public C7366j(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalArgumentException("surfaceHolder may not be null");
        }
        this.f31890a = surfaceHolder;
    }

    /* JADX INFO: renamed from: a */
    public void m34688a(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.f31890a;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.f31891b);
        }
    }

    public C7366j(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            this.f31891b = surfaceTexture;
            return;
        }
        throw new IllegalArgumentException("surfaceTexture may not be null");
    }
}
