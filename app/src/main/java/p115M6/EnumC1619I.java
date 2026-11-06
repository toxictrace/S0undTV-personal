package p115M6;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: M6.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC1619I {
    NONE("", "l2wx7tow5m77hvmg883p3a985618os", false),
    WEBVIEW("webview", "l2wx7tow5m77hvmg883p3a985618os", false),
    MANUAL_TOKEN("manual_token", "l2wx7tow5m77hvmg883p3a985618os", false),
    LAN("lan", "l2wx7tow5m77hvmg883p3a985618os", false),
    DEVICE_CODE("device_code", "y52ub9ge2ve3okc5i3aefu5lrxgebu", true);


    /* JADX INFO: renamed from: n */
    private final String f6971n;

    /* JADX INFO: renamed from: o */
    private final String f6972o;

    /* JADX INFO: renamed from: p */
    private final boolean f6973p;

    /* JADX INFO: renamed from: x */
    private static final /* synthetic */ InterfaceC2980a f6970x = AbstractC2981b.m13799a(m7612b());

    /* JADX INFO: renamed from: q */
    public static final a f6963q = new a(null);

    /* JADX INFO: renamed from: M6.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m7620a(SharedPreferences.Editor editor) {
            AbstractC6232n.m31003e(editor, "editor");
            m7622c(editor, EnumC1619I.NONE);
        }

        /* JADX INFO: renamed from: b */
        public final EnumC1619I m7621b(Context context) {
            Object next;
            AbstractC6232n.m31003e(context, "context");
            String string = context.getApplicationContext().getSharedPreferences("User", 0).getString("LOGIN_METHOD", "");
            if (string == null || string.length() == 0) {
                return EnumC1619I.NONE;
            }
            Iterator<E> it = EnumC1619I.m7615m().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!AbstractC6232n.m30999a(((EnumC1619I) next).m7619n(), string));
            EnumC1619I enumC1619I = (EnumC1619I) next;
            return enumC1619I == null ? EnumC1619I.NONE : enumC1619I;
        }

        /* JADX INFO: renamed from: c */
        public final void m7622c(SharedPreferences.Editor editor, EnumC1619I enumC1619I) {
            AbstractC6232n.m31003e(editor, "editor");
            AbstractC6232n.m31003e(enumC1619I, "method");
            if (enumC1619I == EnumC1619I.NONE) {
                editor.remove("LOGIN_METHOD");
            } else {
                editor.putString("LOGIN_METHOD", enumC1619I.m7619n());
            }
            if (enumC1619I != EnumC1619I.DEVICE_CODE) {
                C1637a0.m7703e(editor);
            }
            AbstractC1640c.f7077a = enumC1619I.m7618k();
        }

        private a() {
        }
    }

    EnumC1619I(String str, String str2, boolean z8) {
        this.f6971n = str;
        this.f6972o = str2;
        this.f6973p = z8;
    }

    /* JADX INFO: renamed from: f */
    public static final void m7613f(SharedPreferences.Editor editor) {
        f6963q.m7620a(editor);
    }

    /* JADX INFO: renamed from: i */
    public static final EnumC1619I m7614i(Context context) {
        return f6963q.m7621b(context);
    }

    /* JADX INFO: renamed from: m */
    public static InterfaceC2980a m7615m() {
        return f6970x;
    }

    /* JADX INFO: renamed from: o */
    public static final void m7616o(SharedPreferences.Editor editor, EnumC1619I enumC1619I) {
        f6963q.m7622c(editor, enumC1619I);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7617j() {
        return this.f6973p;
    }

    /* JADX INFO: renamed from: k */
    public final String m7618k() {
        return this.f6972o;
    }

    /* JADX INFO: renamed from: n */
    public final String m7619n() {
        return this.f6971n;
    }
}
