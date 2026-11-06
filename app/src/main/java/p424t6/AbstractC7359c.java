package p424t6;

import android.graphics.Rect;
import android.hardware.Camera;
import android.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: t6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7359c {

    /* JADX INFO: renamed from: a */
    private static final Pattern f31834a = Pattern.compile(";");

    /* JADX INFO: renamed from: a */
    private static List m34614a(int i8) {
        int i9 = -i8;
        return Collections.singletonList(new Camera.Area(new Rect(i9, i9, i8, i8), 1));
    }

    /* JADX INFO: renamed from: b */
    private static String m34615b(String str, Collection collection, String... strArr) {
        Log.i("CameraConfiguration", "Requesting " + str + " value from among: " + Arrays.toString(strArr));
        Log.i("CameraConfiguration", "Supported " + str + " values: " + collection);
        if (collection != null) {
            for (String str2 : strArr) {
                if (collection.contains(str2)) {
                    Log.i("CameraConfiguration", "Can set " + str + " to: " + str2);
                    return str2;
                }
            }
        }
        Log.i("CameraConfiguration", "No supported values match");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m34616c(Camera.Parameters parameters) {
        if ("barcode".equals(parameters.getSceneMode())) {
            Log.i("CameraConfiguration", "Barcode scene mode already set");
            return;
        }
        String strM34615b = m34615b("scene mode", parameters.getSupportedSceneModes(), "barcode");
        if (strM34615b != null) {
            parameters.setSceneMode(strM34615b);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m34617d(Camera.Parameters parameters, boolean z8) {
        int minExposureCompensation = parameters.getMinExposureCompensation();
        int maxExposureCompensation = parameters.getMaxExposureCompensation();
        float exposureCompensationStep = parameters.getExposureCompensationStep();
        if (minExposureCompensation != 0 || maxExposureCompensation != 0) {
            if (exposureCompensationStep > 0.0f) {
                int iRound = Math.round((z8 ? 0.0f : 1.5f) / exposureCompensationStep);
                float f9 = exposureCompensationStep * iRound;
                int iMax = Math.max(Math.min(iRound, maxExposureCompensation), minExposureCompensation);
                if (parameters.getExposureCompensation() == iMax) {
                    Log.i("CameraConfiguration", "Exposure compensation already set to " + iMax + " / " + f9);
                    return;
                }
                Log.i("CameraConfiguration", "Setting exposure compensation to " + iMax + " / " + f9);
                parameters.setExposureCompensation(iMax);
                return;
            }
        }
        Log.i("CameraConfiguration", "Camera does not support exposure compensation");
    }

    /* JADX INFO: renamed from: e */
    public static void m34618e(Camera.Parameters parameters) {
        m34619f(parameters, 10, 20);
    }

    /* JADX INFO: renamed from: f */
    public static void m34619f(Camera.Parameters parameters, int i8, int i9) {
        int[] next;
        List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
        Log.i("CameraConfiguration", "Supported FPS ranges: " + m34627n(supportedPreviewFpsRange));
        if (supportedPreviewFpsRange == null || supportedPreviewFpsRange.isEmpty()) {
            return;
        }
        Iterator<int[]> it = supportedPreviewFpsRange.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i10 = next[0];
            int i11 = next[1];
            if (i10 >= i8 * DateTimeConstants.MILLIS_PER_SECOND && i11 <= i9 * DateTimeConstants.MILLIS_PER_SECOND) {
                break;
            }
        }
        if (next == null) {
            Log.i("CameraConfiguration", "No suitable FPS range?");
            return;
        }
        int[] iArr = new int[2];
        parameters.getPreviewFpsRange(iArr);
        if (Arrays.equals(iArr, next)) {
            Log.i("CameraConfiguration", "FPS range already set to " + Arrays.toString(next));
            return;
        }
        Log.i("CameraConfiguration", "Setting FPS range to " + Arrays.toString(next));
        parameters.setPreviewFpsRange(next[0], next[1]);
    }

    /* JADX INFO: renamed from: g */
    public static void m34620g(Camera.Parameters parameters, C7365i.a aVar, boolean z8) {
        String strM34615b;
        List<String> supportedFocusModes = parameters.getSupportedFocusModes();
        if (z8 || aVar == C7365i.a.AUTO) {
            strM34615b = m34615b("focus mode", supportedFocusModes, "auto");
        } else if (aVar == C7365i.a.CONTINUOUS) {
            strM34615b = m34615b("focus mode", supportedFocusModes, "continuous-picture", "continuous-video", "auto");
        } else if (aVar == C7365i.a.INFINITY) {
            strM34615b = m34615b("focus mode", supportedFocusModes, "infinity");
        } else {
            strM34615b = aVar == C7365i.a.MACRO ? m34615b("focus mode", supportedFocusModes, "macro") : null;
        }
        if (!z8 && strM34615b == null) {
            strM34615b = m34615b("focus mode", supportedFocusModes, "macro", "edof");
        }
        if (strM34615b != null) {
            if (!strM34615b.equals(parameters.getFocusMode())) {
                parameters.setFocusMode(strM34615b);
                return;
            }
            Log.i("CameraConfiguration", "Focus mode already set to " + strM34615b);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m34621h(Camera.Parameters parameters) {
        if (parameters.getMaxNumFocusAreas() <= 0) {
            Log.i("CameraConfiguration", "Device does not support focus areas");
            return;
        }
        Log.i("CameraConfiguration", "Old focus areas: " + m34626m(parameters.getFocusAreas()));
        List<Camera.Area> listM34614a = m34614a(400);
        Log.i("CameraConfiguration", "Setting focus area to : " + m34626m(listM34614a));
        parameters.setFocusAreas(listM34614a);
    }

    /* JADX INFO: renamed from: i */
    public static void m34622i(Camera.Parameters parameters) {
        if ("negative".equals(parameters.getColorEffect())) {
            Log.i("CameraConfiguration", "Negative effect already set");
            return;
        }
        String strM34615b = m34615b("color effect", parameters.getSupportedColorEffects(), "negative");
        if (strM34615b != null) {
            parameters.setColorEffect(strM34615b);
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m34623j(Camera.Parameters parameters) {
        if (parameters.getMaxNumMeteringAreas() <= 0) {
            Log.i("CameraConfiguration", "Device does not support metering areas");
            return;
        }
        Log.i("CameraConfiguration", "Old metering areas: " + parameters.getMeteringAreas());
        List<Camera.Area> listM34614a = m34614a(400);
        Log.i("CameraConfiguration", "Setting metering area to : " + m34626m(listM34614a));
        parameters.setMeteringAreas(listM34614a);
    }

    /* JADX INFO: renamed from: k */
    public static void m34624k(Camera.Parameters parameters, boolean z8) {
        List<String> supportedFlashModes = parameters.getSupportedFlashModes();
        String strM34615b = z8 ? m34615b("flash mode", supportedFlashModes, "torch", "on") : m34615b("flash mode", supportedFlashModes, "off");
        if (strM34615b != null) {
            if (strM34615b.equals(parameters.getFlashMode())) {
                Log.i("CameraConfiguration", "Flash mode already set to " + strM34615b);
                return;
            }
            Log.i("CameraConfiguration", "Setting flash mode to " + strM34615b);
            parameters.setFlashMode(strM34615b);
        }
    }

    /* JADX INFO: renamed from: l */
    public static void m34625l(Camera.Parameters parameters) {
        if (!parameters.isVideoStabilizationSupported()) {
            Log.i("CameraConfiguration", "This device does not support video stabilization");
        } else if (parameters.getVideoStabilization()) {
            Log.i("CameraConfiguration", "Video stabilization already enabled");
        } else {
            Log.i("CameraConfiguration", "Enabling video stabilization...");
            parameters.setVideoStabilization(true);
        }
    }

    /* JADX INFO: renamed from: m */
    private static String m34626m(Iterable iterable) {
        if (iterable == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Camera.Area area = (Camera.Area) it.next();
            sb.append(area.rect);
            sb.append(':');
            sb.append(area.weight);
            sb.append(' ');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: n */
    private static String m34627n(Collection collection) {
        if (collection == null || collection.isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            sb.append(Arrays.toString((int[]) it.next()));
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }
}
