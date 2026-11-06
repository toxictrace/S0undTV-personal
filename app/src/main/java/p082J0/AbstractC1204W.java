package p082J0;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: renamed from: J0.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1204W {
    /* JADX INFO: renamed from: a */
    private static long m5300a(Map map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = (String) map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Pair m5301b(InterfaceC1218n interfaceC1218n) {
        Map mapMo5253d = interfaceC1218n.mo5253d();
        if (mapMo5253d == null) {
            return null;
        }
        return new Pair(Long.valueOf(m5300a(mapMo5253d, "LicenseDurationRemaining")), Long.valueOf(m5300a(mapMo5253d, "PlaybackDurationRemaining")));
    }
}
