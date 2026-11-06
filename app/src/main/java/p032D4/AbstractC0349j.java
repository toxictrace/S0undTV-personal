package p032D4;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import org.joda.time.DateTimeConstants;
import p081J.AbstractC1182a;

/* JADX INFO: renamed from: D4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0349j {
    /* JADX INFO: renamed from: a */
    public static Typeface m1432a(Context context, Typeface typeface) {
        return m1433b(context.getResources().getConfiguration(), typeface);
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m1433b(Configuration configuration, Typeface typeface) {
        if (Build.VERSION.SDK_INT < 31 || configuration.fontWeightAdjustment == Integer.MAX_VALUE || configuration.fontWeightAdjustment == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, AbstractC1182a.m5229b(typeface.getWeight() + configuration.fontWeightAdjustment, 1, DateTimeConstants.MILLIS_PER_SECOND), typeface.isItalic());
    }
}
