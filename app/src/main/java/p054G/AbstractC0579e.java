package p054G;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;

/* JADX INFO: renamed from: G.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0579e {

    /* JADX INFO: renamed from: G.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static void m2727a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m2725a(Paint paint, String str) {
        return paint.hasGlyph(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2726b(Paint paint, EnumC0575a enumC0575a) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.m2727a(paint, enumC0575a != null ? AbstractC0576b.b.m2701a(enumC0575a) : null);
            return true;
        }
        if (enumC0575a == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeM2700a = AbstractC0576b.m2700a(enumC0575a);
        paint.setXfermode(modeM2700a != null ? new PorterDuffXfermode(modeM2700a) : null);
        return modeM2700a != null;
    }
}
