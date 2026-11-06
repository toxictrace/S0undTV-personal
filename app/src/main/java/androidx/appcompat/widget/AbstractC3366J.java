package androidx.appcompat.widget;

import android.R;
import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p063H.AbstractC0746a;

/* JADX INFO: renamed from: androidx.appcompat.widget.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3366J {

    /* JADX INFO: renamed from: a */
    private static final int[] f13740a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b */
    private static final int[] f13741b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final Rect f13742c = new Rect();

    /* JADX INFO: renamed from: androidx.appcompat.widget.J$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        private static final boolean f13743a;

        /* JADX INFO: renamed from: b */
        private static final Method f13744b;

        /* JADX INFO: renamed from: c */
        private static final Field f13745c;

        /* JADX INFO: renamed from: d */
        private static final Field f13746d;

        /* JADX INFO: renamed from: e */
        private static final Field f13747e;

        /* JADX INFO: renamed from: f */
        private static final Field f13748f;

        /* JADX WARN: Code duplicated, block: B:25:0x004a  */
        /* JADX WARN: Code duplicated, block: B:26:0x0057  */
        static {
            Method method;
            Field field;
            Field field2;
            Field field3;
            Field field4;
            boolean z8;
            try {
                Class<?> cls = Class.forName("android.graphics.Insets");
                method = Drawable.class.getMethod("getOpticalInsets", null);
                try {
                    field = cls.getField("left");
                    try {
                        field2 = cls.getField("top");
                        try {
                            field3 = cls.getField("right");
                            try {
                                field4 = cls.getField("bottom");
                                z8 = true;
                            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused) {
                                field4 = null;
                                z8 = false;
                            }
                        } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException unused2) {
                            field3 = null;
                        }
                    } catch (ClassNotFoundException unused3) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z8 = false;
                        if (z8) {
                            f13744b = method;
                            f13745c = field;
                            f13746d = field2;
                            f13747e = field3;
                            f13748f = field4;
                            f13743a = true;
                            return;
                        }
                        f13744b = null;
                        f13745c = null;
                        f13746d = null;
                        f13747e = null;
                        f13748f = null;
                        f13743a = false;
                    } catch (NoSuchFieldException unused4) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z8 = false;
                        if (z8) {
                            f13744b = method;
                            f13745c = field;
                            f13746d = field2;
                            f13747e = field3;
                            f13748f = field4;
                            f13743a = true;
                            return;
                        }
                        f13744b = null;
                        f13745c = null;
                        f13746d = null;
                        f13747e = null;
                        f13748f = null;
                        f13743a = false;
                    } catch (NoSuchMethodException unused5) {
                        field2 = null;
                        field3 = field2;
                        field4 = null;
                        z8 = false;
                        if (z8) {
                            f13744b = method;
                            f13745c = field;
                            f13746d = field2;
                            f13747e = field3;
                            f13748f = field4;
                            f13743a = true;
                            return;
                        }
                        f13744b = null;
                        f13745c = null;
                        f13746d = null;
                        f13747e = null;
                        f13748f = null;
                        f13743a = false;
                    }
                } catch (ClassNotFoundException unused6) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z8 = false;
                    if (z8) {
                        f13744b = method;
                        f13745c = field;
                        f13746d = field2;
                        f13747e = field3;
                        f13748f = field4;
                        f13743a = true;
                        return;
                    }
                    f13744b = null;
                    f13745c = null;
                    f13746d = null;
                    f13747e = null;
                    f13748f = null;
                    f13743a = false;
                } catch (NoSuchFieldException unused7) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z8 = false;
                    if (z8) {
                        f13744b = method;
                        f13745c = field;
                        f13746d = field2;
                        f13747e = field3;
                        f13748f = field4;
                        f13743a = true;
                        return;
                    }
                    f13744b = null;
                    f13745c = null;
                    f13746d = null;
                    f13747e = null;
                    f13748f = null;
                    f13743a = false;
                } catch (NoSuchMethodException unused8) {
                    field = null;
                    field2 = field;
                    field3 = field2;
                    field4 = null;
                    z8 = false;
                    if (z8) {
                        f13744b = method;
                        f13745c = field;
                        f13746d = field2;
                        f13747e = field3;
                        f13748f = field4;
                        f13743a = true;
                        return;
                    }
                    f13744b = null;
                    f13745c = null;
                    f13746d = null;
                    f13747e = null;
                    f13748f = null;
                    f13743a = false;
                }
            } catch (ClassNotFoundException unused9) {
                method = null;
                field = null;
            } catch (NoSuchFieldException unused10) {
                method = null;
                field = null;
            } catch (NoSuchMethodException unused11) {
                method = null;
                field = null;
            }
            if (z8) {
                f13744b = method;
                f13745c = field;
                f13746d = field2;
                f13747e = field3;
                f13748f = field4;
                f13743a = true;
                return;
            }
            f13744b = null;
            f13745c = null;
            f13746d = null;
            f13747e = null;
            f13748f = null;
            f13743a = false;
        }

        /* JADX INFO: renamed from: a */
        static Rect m15137a(Drawable drawable) {
            if (Build.VERSION.SDK_INT < 29 && f13743a) {
                try {
                    Object objInvoke = f13744b.invoke(drawable, null);
                    if (objInvoke != null) {
                        return new Rect(f13745c.getInt(objInvoke), f13746d.getInt(objInvoke), f13747e.getInt(objInvoke), f13748f.getInt(objInvoke));
                    }
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
            return AbstractC3366J.f13742c;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.J$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static Insets m15138a(Drawable drawable) {
            return drawable.getOpticalInsets();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m15132a(Drawable drawable) {
        return true;
    }

    /* JADX INFO: renamed from: b */
    static void m15133b(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 29 || i8 >= 31 || !"android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            return;
        }
        m15134c(drawable);
    }

    /* JADX INFO: renamed from: c */
    private static void m15134c(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(f13740a);
        } else {
            drawable.setState(f13741b);
        }
        drawable.setState(state);
    }

    /* JADX INFO: renamed from: d */
    public static Rect m15135d(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 29) {
            return a.m15137a(AbstractC0746a.m3525q(drawable));
        }
        Insets insetsM15138a = b.m15138a(drawable);
        return new Rect(insetsM15138a.left, insetsM15138a.top, insetsM15138a.right, insetsM15138a.bottom);
    }

    /* JADX INFO: renamed from: e */
    public static PorterDuff.Mode m15136e(int i8, PorterDuff.Mode mode) {
        if (i8 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i8 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i8 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i8) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
