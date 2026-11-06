package p411s2;

import android.content.ComponentName;
import android.content.Context;
import p320i2.AbstractC6340v;

/* JADX INFO: renamed from: s2.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7230z {

    /* JADX INFO: renamed from: a */
    private static final String f31379a = AbstractC6340v.m31331i("PackageManagerHelper");

    /* JADX INFO: renamed from: a */
    private static int m34025a(Context context, String str) {
        return context.getPackageManager().getComponentEnabledSetting(new ComponentName(context, str));
    }

    /* JADX INFO: renamed from: b */
    private static boolean m34026b(int i8, boolean z8) {
        if (i8 == 0) {
            return z8;
        }
        return i8 == 1;
    }

    /* JADX INFO: renamed from: c */
    public static void m34027c(Context context, Class cls, boolean z8) {
        try {
            if (z8 == m34026b(m34025a(context, cls.getName()), false)) {
                AbstractC6340v.m31329e().mo31332a(f31379a, "Skipping component enablement for " + cls.getName());
                return;
            }
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z8 ? 1 : 2, 1);
            AbstractC6340v abstractC6340vM31329e = AbstractC6340v.m31329e();
            String str = f31379a;
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" ");
            sb.append(z8 ? "enabled" : "disabled");
            abstractC6340vM31329e.mo31332a(str, sb.toString());
        } catch (Exception e9) {
            AbstractC6340v abstractC6340vM31329e2 = AbstractC6340v.m31329e();
            String str2 = f31379a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append("could not be ");
            sb2.append(z8 ? "enabled" : "disabled");
            abstractC6340vM31329e2.mo31333b(str2, sb2.toString(), e9);
        }
    }
}
