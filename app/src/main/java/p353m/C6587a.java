package p353m;

import android.content.Context;
import android.content.res.Configuration;

/* JADX INFO: renamed from: m.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6587a {

    /* JADX INFO: renamed from: a */
    private Context f28907a;

    private C6587a(Context context) {
        this.f28907a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C6587a m32098a(Context context) {
        return new C6587a(context);
    }

    /* JADX INFO: renamed from: b */
    public int m32099b() {
        return this.f28907a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* JADX INFO: renamed from: c */
    public int m32100c() {
        Configuration configuration = this.f28907a.getResources().getConfiguration();
        int i8 = configuration.screenWidthDp;
        int i9 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i8 > 600) {
            return 5;
        }
        if (i8 > 960 && i9 > 720) {
            return 5;
        }
        if (i8 > 720 && i9 > 960) {
            return 5;
        }
        if (i8 >= 500) {
            return 4;
        }
        if (i8 > 640 && i9 > 480) {
            return 4;
        }
        if (i8 <= 480 || i9 <= 640) {
            return i8 >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* JADX INFO: renamed from: d */
    public boolean m32101d() {
        return true;
    }
}
