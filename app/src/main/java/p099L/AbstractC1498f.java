package p099L;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: renamed from: L.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1498f {

    /* JADX INFO: renamed from: L.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static LocaleList m6981a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1501i m6980a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? C1501i.m6986d(a.m6981a(configuration)) : C1501i.m6984a(configuration.locale);
    }
}
