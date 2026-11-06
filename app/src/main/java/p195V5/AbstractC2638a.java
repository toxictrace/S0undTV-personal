package p195V5;

import android.hardware.Camera;
import android.util.Log;

/* JADX INFO: renamed from: V5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2638a {

    /* JADX INFO: renamed from: a */
    private static final String f11126a = "V5.a";

    /* JADX INFO: renamed from: a */
    public static int m12414a(int i8) {
        int numberOfCameras = Camera.getNumberOfCameras();
        if (numberOfCameras == 0) {
            Log.w(f11126a, "No cameras!");
            return -1;
        }
        boolean z8 = i8 >= 0;
        if (!z8) {
            i8 = 0;
            while (i8 < numberOfCameras) {
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i8, cameraInfo);
                if (cameraInfo.facing == 0) {
                    break;
                }
                i8++;
            }
        }
        if (i8 < numberOfCameras) {
            return i8;
        }
        return z8 ? -1 : 0;
    }

    /* JADX INFO: renamed from: b */
    public static Camera m12415b(int i8) {
        int iM12414a = m12414a(i8);
        if (iM12414a == -1) {
            return null;
        }
        return Camera.open(iM12414a);
    }
}
