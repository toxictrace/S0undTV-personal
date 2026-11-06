package p115M6;

import android.util.Log;
import androidx.activity.AbstractC3325r;
import java.util.ArrayList;
import java.util.List;
import org.joda.time.DateTimeConstants;
import p118N0.AbstractC1712Z;
import p118N0.C1690C;
import p160R6.AbstractC2276h;
import p160R6.InterfaceC2275g;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6112a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: M6.Y */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C1634Y {

    /* JADX INFO: renamed from: a */
    public static final C1634Y f7019a = new C1634Y();

    /* JADX INFO: renamed from: b */
    private static final InterfaceC2275g f7020b = AbstractC2276h.m10687b(new InterfaceC6112a() { // from class: M6.X
        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public final Object mo1354c() {
            return C1634Y.m7687e();
        }
    });

    private C1634Y() {
    }

    /* JADX INFO: renamed from: b */
    public static final String m7684b() {
        return (String) f7020b.getValue();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7685c() {
        return !AbstractC6232n.m30999a(m7684b(), "h264");
    }

    /* JADX INFO: renamed from: d */
    private final boolean m7686d(String str) {
        try {
            List<C1690C> listM8165k = AbstractC1712Z.m8165k(str, false, false);
            AbstractC6232n.m31002d(listM8165k, "getDecoderInfos(...)");
            if (AbstractC3325r.m14835a(listM8165k) && listM8165k.isEmpty()) {
                return false;
            }
            for (C1690C c1690c : listM8165k) {
                if (!c1690c.f7405i && c1690c.m8026y(2560, DateTimeConstants.MINUTES_PER_DAY, 60.0d)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e9) {
            AbstractC1642e.m7753b(e9);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final String m7687e() {
        ArrayList arrayList = new ArrayList();
        C1634Y c1634y = f7019a;
        if (c1634y.m7686d("video/av01")) {
            arrayList.add("av1");
        }
        if (c1634y.m7686d("video/hevc")) {
            arrayList.add("h265");
        }
        arrayList.add("h264");
        String strU = AbstractC2370p.m11073U(arrayList, ",", null, null, 0, null, null, 62, null);
        Log.d("SupportedCodecs", "supported_codecs=" + strU);
        return strU;
    }
}
