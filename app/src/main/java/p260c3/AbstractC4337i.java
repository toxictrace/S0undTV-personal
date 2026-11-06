package p260c3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import p027D.AbstractC0274b;
import p045F.AbstractC0446k;
import p317i.AbstractC6285a;
import p353m.C6588b;

/* JADX INFO: renamed from: c3.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4337i {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f20231a = true;

    /* JADX INFO: renamed from: a */
    public static Drawable m22756a(Context context, int i8, Resources.Theme theme) {
        return m22758c(context, context, i8, theme);
    }

    /* JADX INFO: renamed from: b */
    public static Drawable m22757b(Context context, Context context2, int i8) {
        return m22758c(context, context2, i8, null);
    }

    /* JADX INFO: renamed from: c */
    private static Drawable m22758c(Context context, Context context2, int i8, Resources.Theme theme) {
        try {
            if (f20231a) {
                return m22760e(context2, i8, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e9) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e9;
            }
            return AbstractC0274b.m1182e(context2, i8);
        } catch (NoClassDefFoundError unused2) {
            f20231a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m22759d(context2, i8, theme);
    }

    /* JADX INFO: renamed from: d */
    private static Drawable m22759d(Context context, int i8, Resources.Theme theme) {
        return AbstractC0446k.m2065e(context.getResources(), i8, theme);
    }

    /* JADX INFO: renamed from: e */
    private static Drawable m22760e(Context context, int i8, Resources.Theme theme) {
        if (theme != null) {
            C6588b c6588b = new C6588b(context, theme);
            c6588b.m32105a(theme.getResources().getConfiguration());
            context = c6588b;
        }
        return AbstractC6285a.m31210b(context, i8);
    }
}
