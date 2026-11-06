package p135P;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: P.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1930w {

    /* JADX INFO: renamed from: a */
    private static boolean f8272a = false;

    /* JADX INFO: renamed from: b */
    private static Method f8273b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f8274c = false;

    /* JADX INFO: renamed from: d */
    private static Field f8275d;

    /* JADX INFO: renamed from: P.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: n */
        boolean mo778n(KeyEvent keyEvent);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m9244a(ActionBar actionBar, KeyEvent keyEvent) {
        if (!f8272a) {
            try {
                f8273b = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            f8272a = true;
        }
        Method method = f8273b;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m9245b(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && m9244a(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (AbstractC1883a0.m8996g(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m9246c(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListenerM9249f = m9249f(dialog);
        if (onKeyListenerM9249f != null && onKeyListenerM9249f.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (AbstractC1883a0.m8996g(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m9247d(View view, KeyEvent keyEvent) {
        return AbstractC1883a0.m8998h(view, keyEvent);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m9248e(a aVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        if (aVar == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return aVar.mo778n(keyEvent);
        }
        if (callback instanceof Activity) {
            return m9245b((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return m9246c((Dialog) callback, keyEvent);
        }
        return (view != null && AbstractC1883a0.m8996g(view, keyEvent)) || aVar.mo778n(keyEvent);
    }

    /* JADX INFO: renamed from: f */
    private static DialogInterface.OnKeyListener m9249f(Dialog dialog) {
        if (!f8274c) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                f8275d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f8274c = true;
        }
        Field field = f8275d;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }
}
