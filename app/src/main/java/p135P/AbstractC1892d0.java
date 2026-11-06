package p135P;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.Objects;
import p126O.InterfaceC1771i;

/* JADX INFO: renamed from: P.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1892d0 {

    /* JADX INFO: renamed from: a */
    private static Method f8203a;

    /* JADX INFO: renamed from: P.d0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static float m9130a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        /* JADX INFO: renamed from: b */
        static float m9131b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* JADX INFO: renamed from: P.d0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static int m9132a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHoverSlop();
        }

        /* JADX INFO: renamed from: b */
        static boolean m9133b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* JADX INFO: renamed from: P.d0$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        static int m9134a(ViewConfiguration viewConfiguration, int i8, int i9, int i10) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i8, i9, i10);
        }

        /* JADX INFO: renamed from: b */
        static int m9135b(ViewConfiguration viewConfiguration, int i8, int i9, int i10) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i8, i9, i10);
        }
    }

    static {
        if (Build.VERSION.SDK_INT == 25) {
            try {
                f8203a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", null);
            } catch (Exception unused) {
                Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m9118a(Resources resources, int i8, InterfaceC1771i interfaceC1771i, int i9) {
        int dimensionPixelSize;
        if (i8 != -1) {
            return (i8 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i8)) < 0) ? i9 : dimensionPixelSize;
        }
        return ((Integer) interfaceC1771i.get()).intValue();
    }

    /* JADX INFO: renamed from: b */
    private static float m9119b(ViewConfiguration viewConfiguration, Context context) {
        Method method;
        if (Build.VERSION.SDK_INT >= 25 && (method = f8203a) != null) {
            try {
                return ((Integer) method.invoke(viewConfiguration, null)).intValue();
            } catch (Exception unused) {
                Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
            }
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            return typedValue.getDimension(context.getResources().getDisplayMetrics());
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: c */
    private static int m9120c(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, "android");
    }

    /* JADX INFO: renamed from: d */
    private static int m9121d(Resources resources, int i8, int i9) {
        if (i8 == 4194304 && i9 == 26) {
            return m9120c(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    private static int m9122e(Resources resources, int i8, int i9) {
        if (i8 == 4194304 && i9 == 26) {
            return m9120c(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public static float m9123f(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? a.m9130a(viewConfiguration) : m9119b(viewConfiguration, context);
    }

    /* JADX INFO: renamed from: g */
    public static int m9124g(ViewConfiguration viewConfiguration) {
        return Build.VERSION.SDK_INT >= 28 ? b.m9132a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
    }

    /* JADX INFO: renamed from: h */
    public static int m9125h(Context context, final ViewConfiguration viewConfiguration, int i8, int i9, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m9134a(viewConfiguration, i8, i9, i10);
        }
        if (!m9128k(i8, i9, i10)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iM9121d = m9121d(resources, i10, i9);
        Objects.requireNonNull(viewConfiguration);
        return m9118a(resources, iM9121d, new InterfaceC1771i() { // from class: P.b0
            @Override // p126O.InterfaceC1771i
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: i */
    public static int m9126i(Context context, final ViewConfiguration viewConfiguration, int i8, int i9, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m9135b(viewConfiguration, i8, i9, i10);
        }
        if (!m9128k(i8, i9, i10)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iM9122e = m9122e(resources, i10, i9);
        Objects.requireNonNull(viewConfiguration);
        return m9118a(resources, iM9122e, new InterfaceC1771i() { // from class: P.c0
            @Override // p126O.InterfaceC1771i
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: j */
    public static float m9127j(ViewConfiguration viewConfiguration, Context context) {
        return Build.VERSION.SDK_INT >= 26 ? a.m9131b(viewConfiguration) : m9119b(viewConfiguration, context);
    }

    /* JADX INFO: renamed from: k */
    private static boolean m9128k(int i8, int i9, int i10) {
        InputDevice device = InputDevice.getDevice(i8);
        return (device == null || device.getMotionRange(i9, i10) == null) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m9129l(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m9133b(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iM9120c = m9120c(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iM9120c != 0 && resources.getBoolean(iM9120c);
    }
}
