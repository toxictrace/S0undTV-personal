package p115M6;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: M6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1638b {
    /* JADX INFO: renamed from: a */
    public static void m7719a(Context context, String str) {
        if (context == null) {
            return;
        }
        FirebaseAnalytics.getInstance(context).m27784a(str, null);
    }
}
