package p252b5;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Debug;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;
import p221Y4.C2969g;

/* JADX INFO: renamed from: b5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4295j {

    /* JADX INFO: renamed from: a */
    private static final char[] f20050a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 b5.j$a, still in use, count: 1, list:
      (r0v0 b5.j$a) from 0x0084: INVOKE (r5v5 java.util.HashMap), ("x86"), (r0v0 b5.j$a) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:133)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: b5.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {
        X86_32,
        X86_64,
        ARM_UNKNOWN,
        PPC,
        PPC64,
        ARMV6,
        ARMV7,
        UNKNOWN,
        ARMV7S,
        ARM64;


        /* JADX INFO: renamed from: x */
        private static final Map f20061x;

        static {
            HashMap map = new HashMap(4);
            f20061x = map;
            map.put("armeabi-v7a", new a());
            map.put("armeabi", new a());
            map.put("arm64-v8a", new a());
            map.put("x86", new a());
        }

        private a() {
            super(str, i);
        }

        /* JADX INFO: renamed from: f */
        static a m22537f() {
            String str = Build.CPU_ABI;
            if (TextUtils.isEmpty(str)) {
                C2969g.m13753f().m13760i("Architecture#getValue()::Build.CPU_ABI returned null or empty");
                return UNKNOWN;
            }
            a aVar = (a) f20061x.get(str.toLowerCase(Locale.US));
            return aVar == null ? UNKNOWN : aVar;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f20062y.clone();
        }
    }

    /* JADX INFO: renamed from: A */
    public static String m22508A(String str) {
        return m22528s(str, "SHA-1");
    }

    /* JADX INFO: renamed from: B */
    public static String m22509B(InputStream inputStream) {
        Scanner scannerUseDelimiter = new Scanner(inputStream).useDelimiter("\\A");
        try {
            String next = scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            scannerUseDelimiter.close();
            return next;
        } catch (Throwable th) {
            if (scannerUseDelimiter != null) {
                try {
                    scannerUseDelimiter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m22510a(Context context) {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized long m22511b(Context context) {
        ActivityManager.MemoryInfo memoryInfo;
        memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    /* JADX INFO: renamed from: c */
    public static long m22512c(String str) {
        StatFs statFs = new StatFs(str);
        long blockSize = statFs.getBlockSize();
        return (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
    }

    /* JADX INFO: renamed from: d */
    public static boolean m22513d(Context context) {
        if (!m22514e(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m22514e(Context context, String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static void m22515f(Closeable closeable, String str) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e9) {
                C2969g.m13753f().m13757e(str, e9);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m22516g(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e9) {
                throw e9;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m22517h(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            ArrayList arrayList = new ArrayList();
            int i8 = 0;
            for (String str : strArr) {
                if (str != null) {
                    arrayList.add(str.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                sb.append((String) obj);
            }
            String string = sb.toString();
            if (string.length() > 0) {
                return m22508A(string);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m22518i(Context context, String str, boolean z8) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            int iM22525p = m22525p(context, str, "bool");
            if (iM22525p > 0) {
                return resources.getBoolean(iM22525p);
            }
            int iM22525p2 = m22525p(context, str, "string");
            if (iM22525p2 > 0) {
                return Boolean.parseBoolean(context.getString(iM22525p2));
            }
        }
        return z8;
    }

    /* JADX INFO: renamed from: j */
    public static List m22519j(Context context) {
        ArrayList arrayList = new ArrayList();
        int iM22525p = m22525p(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iM22525p2 = m22525p(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iM22525p3 = m22525p(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iM22525p == 0 || iM22525p2 == 0 || iM22525p3 == 0) {
            C2969g.m13753f().m13754b(String.format("Could not find resources: %d %d %d", Integer.valueOf(iM22525p), Integer.valueOf(iM22525p2), Integer.valueOf(iM22525p3)));
            return arrayList;
        }
        String[] stringArray = context.getResources().getStringArray(iM22525p);
        String[] stringArray2 = context.getResources().getStringArray(iM22525p2);
        String[] stringArray3 = context.getResources().getStringArray(iM22525p3);
        if (stringArray.length != stringArray3.length || stringArray2.length != stringArray3.length) {
            C2969g.m13753f().m13754b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)));
            return arrayList;
        }
        for (int i8 = 0; i8 < stringArray3.length; i8++) {
            arrayList.add(new C4292g(stringArray[i8], stringArray2[i8], stringArray3[i8]));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public static int m22520k() {
        return a.m22537f().ordinal();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: l */
    public static int m22521l() {
        boolean zM22533x = m22533x();
        ?? r8 = zM22533x;
        if (m22534y()) {
            r8 = (zM22533x ? 1 : 0) | 2;
        }
        return m22532w() ? r8 | 4 : r8;
    }

    /* JADX INFO: renamed from: m */
    public static String m22522m(Context context) {
        int iM22525p = m22525p(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iM22525p == 0) {
            iM22525p = m22525p(context, "com.crashlytics.android.build_id", "string");
        }
        if (iM22525p != 0) {
            return context.getResources().getString(iM22525p);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m22523n(Context context) {
        return (m22533x() || ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) == null) ? false : true;
    }

    /* JADX INFO: renamed from: o */
    public static String m22524o(Context context) {
        int i8 = context.getApplicationContext().getApplicationInfo().icon;
        if (i8 <= 0) {
            return context.getPackageName();
        }
        try {
            String resourcePackageName = context.getResources().getResourcePackageName(i8);
            return "android".equals(resourcePackageName) ? context.getPackageName() : resourcePackageName;
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* JADX INFO: renamed from: p */
    public static int m22525p(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m22524o(context));
    }

    /* JADX INFO: renamed from: q */
    public static SharedPreferences m22526q(Context context) {
        return context.getSharedPreferences("com.google.firebase.crashlytics", 0);
    }

    /* JADX INFO: renamed from: r */
    public static String m22527r(Context context) {
        int iM22525p = m22525p(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (iM22525p == 0) {
            return null;
        }
        return context.getResources().getString(iM22525p);
    }

    /* JADX INFO: renamed from: s */
    private static String m22528s(String str, String str2) {
        return m22529t(str.getBytes(), str2);
    }

    /* JADX INFO: renamed from: t */
    private static String m22529t(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return m22530u(messageDigest.digest());
        } catch (NoSuchAlgorithmException e9) {
            C2969g.m13753f().m13757e("Could not create hashing algorithm: " + str + ", returning empty string.", e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: u */
    public static String m22530u(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        for (int i8 = 0; i8 < bArr.length; i8++) {
            byte b9 = bArr[i8];
            int i9 = i8 * 2;
            char[] cArr2 = f20050a;
            cArr[i9] = cArr2[(b9 & 255) >>> 4];
            cArr[i9 + 1] = cArr2[b9 & 15];
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: v */
    public static boolean m22531v(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m22532w() {
        return Debug.isDebuggerConnected() || Debug.waitingForDebugger();
    }

    /* JADX INFO: renamed from: x */
    public static boolean m22533x() {
        if (Build.PRODUCT.contains("sdk")) {
            return true;
        }
        String str = Build.HARDWARE;
        return str.contains("goldfish") || str.contains("ranchu");
    }

    /* JADX INFO: renamed from: y */
    public static boolean m22534y() {
        boolean zM22533x = m22533x();
        String str = Build.TAGS;
        if ((zM22533x || str == null || !str.contains("test-keys")) && !new File("/system/app/Superuser.apk").exists()) {
            return !zM22533x && new File("/system/xbin/su").exists();
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m22535z(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }
}
