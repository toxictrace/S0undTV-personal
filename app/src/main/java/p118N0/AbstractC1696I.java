package p118N0;

import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.List;
import p463y0.C7889x;

/* JADX INFO: renamed from: N0.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1696I {

    /* JADX INFO: renamed from: a */
    private static Boolean f7412a;

    /* JADX INFO: renamed from: N0.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        public static int m8035a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9, double d9) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            AbstractC1692E.m8028a();
            int iM8037c = m8037c(supportedPerformancePoints, AbstractC1691D.m8027a(i8, i9, (int) d9));
            if (iM8037c == 1 && AbstractC1696I.f7412a == null) {
                Boolean unused = AbstractC1696I.f7412a = Boolean.valueOf(m8038d());
                if (AbstractC1696I.f7412a.booleanValue()) {
                    return 0;
                }
            }
            return iM8037c;
        }

        /* JADX INFO: renamed from: b */
        private static int m8036b(boolean z8) {
            MediaCodecInfo.VideoCapabilities videoCapabilities;
            List supportedPerformancePoints;
            try {
                C7889x c7889xM37104U = new C7889x.b().m37095G0("video/avc").m37104U();
                if (c7889xM37104U.f34893q != null) {
                    List listM8167m = AbstractC1712Z.m8167m(InterfaceC1703P.f7503a, c7889xM37104U, z8, false);
                    for (int i8 = 0; i8 < listM8167m.size(); i8++) {
                        if (((C1690C) listM8167m.get(i8)).f7400d != null && (videoCapabilities = ((C1690C) listM8167m.get(i8)).f7400d.getVideoCapabilities()) != null && (supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                            AbstractC1692E.m8028a();
                            return m8037c(supportedPerformancePoints, AbstractC1691D.m8027a(1280, 720, 60));
                        }
                    }
                }
            } catch (AbstractC1712Z.c unused) {
            }
            return 0;
        }

        /* JADX INFO: renamed from: c */
        private static int m8037c(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i8 = 0; i8 < list.size(); i8++) {
                if (AbstractC1694G.m8030a(list.get(i8)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m8038d() {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 37) {
                return false;
            }
            int iM8036b = m8036b(true);
            if (i8 >= 35) {
                return iM8036b == 1;
            }
            return m8036b(false) != 2 || iM8036b == 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m8034c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i8, int i9, double d9) {
        if (Build.VERSION.SDK_INT < 29) {
            return 0;
        }
        Boolean bool = f7412a;
        if (bool == null || !bool.booleanValue()) {
            return a.m8035a(videoCapabilities, i8, i9, d9);
        }
        return 0;
    }
}
