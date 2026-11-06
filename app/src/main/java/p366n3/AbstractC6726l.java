package p366n3;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import p330j3.AbstractC6464a;

/* JADX INFO: renamed from: n3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6726l {

    /* JADX INFO: renamed from: a */
    private static final char[] f29505a = "0123456789abcdef".toCharArray();

    /* JADX INFO: renamed from: b */
    private static final char[] f29506b = new char[64];

    /* JADX INFO: renamed from: c */
    private static volatile Handler f29507c;

    /* JADX INFO: renamed from: n3.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29508a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f29508a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29508a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29508a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29508a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29508a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m32304a() {
        if (!m32321r()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m32305b() {
        if (!m32322s()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m32306c(AbstractC6464a abstractC6464a, AbstractC6464a abstractC6464a2) {
        if (abstractC6464a == null) {
            return abstractC6464a2 == null;
        }
        return abstractC6464a.m31687J(abstractC6464a2);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m32307d(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m32308e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: f */
    private static String m32309f(byte[] bArr, char[] cArr) {
        for (int i8 = 0; i8 < bArr.length; i8++) {
            byte b9 = bArr[i8];
            int i9 = i8 * 2;
            char[] cArr2 = f29505a;
            cArr[i9] = cArr2[(b9 & 255) >>> 4];
            cArr[i9 + 1] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: g */
    public static Queue m32310g(int i8) {
        return new ArrayDeque(i8);
    }

    /* JADX INFO: renamed from: h */
    public static int m32311h(int i8, int i9, Bitmap.Config config) {
        return i8 * i9 * m32313j(config);
    }

    /* JADX INFO: renamed from: i */
    public static int m32312i(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* JADX INFO: renamed from: j */
    public static int m32313j(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i8 = a.f29508a[config.ordinal()];
        int i9 = 1;
        if (i8 != 1) {
            i9 = 2;
            if (i8 != 2 && i8 != 3) {
                return i8 != 4 ? 4 : 8;
            }
        }
        return i9;
    }

    /* JADX INFO: renamed from: k */
    public static List m32314k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    private static Handler m32315l() {
        if (f29507c == null) {
            synchronized (AbstractC6726l.class) {
                try {
                    if (f29507c == null) {
                        f29507c = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f29507c;
    }

    /* JADX INFO: renamed from: m */
    public static int m32316m(float f9) {
        return m32317n(f9, 17);
    }

    /* JADX INFO: renamed from: n */
    public static int m32317n(float f9, int i8) {
        return m32318o(Float.floatToIntBits(f9), i8);
    }

    /* JADX INFO: renamed from: o */
    public static int m32318o(int i8, int i9) {
        return (i9 * 31) + i8;
    }

    /* JADX INFO: renamed from: p */
    public static int m32319p(Object obj, int i8) {
        return m32318o(obj == null ? 0 : obj.hashCode(), i8);
    }

    /* JADX INFO: renamed from: q */
    public static int m32320q(boolean z8, int i8) {
        return m32318o(z8 ? 1 : 0, i8);
    }

    /* JADX INFO: renamed from: r */
    public static boolean m32321r() {
        return !m32322s();
    }

    /* JADX INFO: renamed from: s */
    public static boolean m32322s() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m32323t(int i8) {
        return i8 > 0 || i8 == Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: u */
    public static boolean m32324u(int i8, int i9) {
        return m32323t(i8) && m32323t(i9);
    }

    /* JADX INFO: renamed from: v */
    public static void m32325v(String str, String str2, String str3, Bitmap bitmap, int i8, int i9) {
        String str4;
        String str5;
        int iM32311h = m32311h(i8, i9, bitmap.getConfig());
        int iM32311h2 = m32311h(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        int i10 = iM32311h2 - iM32311h;
        int iM32312i = m32312i(bitmap) - iM32311h2;
        int iIdentityHashCode = System.identityHashCode(bitmap);
        int width = bitmap.getWidth() * bitmap.getHeight();
        int i11 = i8 * i9;
        if (width > i11) {
            str4 = "upscaled";
        } else {
            str4 = width < i11 ? "downscaled" : "no scaling";
        }
        String str6 = "";
        if (str3 == null) {
            str5 = "";
        } else {
            str5 = " (Strategy: " + str3 + ")";
        }
        if (iM32312i > 0) {
            str6 = " [Pooled: +" + iM32312i + " bytes buffer overhead]";
        }
        Log.d(str, str2 + " [Device: " + Build.DEVICE + "]: Decoded bitmap [ID: " + iIdentityHashCode + "] " + str4 + str5 + " from [" + i8 + "x" + i9 + "] (" + iM32311h + " bytes) to [" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] (" + iM32311h2 + " bytes). True cost: " + i10 + " bytes" + str6);
    }

    /* JADX INFO: renamed from: w */
    public static void m32326w(Runnable runnable) {
        m32315l().postAtFrontOfQueue(runnable);
    }

    /* JADX INFO: renamed from: x */
    public static void m32327x(Runnable runnable) {
        m32315l().post(runnable);
    }

    /* JADX INFO: renamed from: y */
    public static void m32328y(Runnable runnable) {
        m32315l().removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: z */
    public static String m32329z(byte[] bArr) {
        String strM32309f;
        char[] cArr = f29506b;
        synchronized (cArr) {
            strM32309f = m32309f(bArr, cArr);
        }
        return strM32309f;
    }
}
