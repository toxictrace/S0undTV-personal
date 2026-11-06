package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4472g;
import com.google.android.gms.common.util.AbstractC4477l;
import com.google.android.gms.common.util.DynamiteApi;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import p211X3.C2844k;
import p239a4.AbstractC3259m;
import p239a4.AbstractC3261n;
import p292f4.BinderC6072b;
import p292f4.InterfaceC6071a;
import p302g4.AbstractC6199a;
import p302g4.AbstractC6200b;
import p302g4.AbstractC6202d;
import p302g4.AbstractC6203e;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {

    /* JADX INFO: renamed from: h */
    private static Boolean f20897h = null;

    /* JADX INFO: renamed from: i */
    private static String f20898i = null;

    /* JADX INFO: renamed from: j */
    private static boolean f20899j = false;

    /* JADX INFO: renamed from: k */
    private static int f20900k = -1;

    /* JADX INFO: renamed from: l */
    private static Boolean f20901l;

    /* JADX INFO: renamed from: q */
    private static C4502m f20906q;

    /* JADX INFO: renamed from: r */
    private static C4503n f20907r;

    /* JADX INFO: renamed from: a */
    private final Context f20908a;

    /* JADX INFO: renamed from: m */
    private static final ThreadLocal f20902m = new ThreadLocal();

    /* JADX INFO: renamed from: n */
    private static final ThreadLocal f20903n = new C4491b();

    /* JADX INFO: renamed from: o */
    private static final InterfaceC4489b.a f20904o = new C4492c();

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4489b f20891b = new C4493d();

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4489b f20892c = new C4494e();

    /* JADX INFO: renamed from: d */
    public static final InterfaceC4489b f20893d = new C4495f();

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4489b f20894e = new C4496g();

    /* JADX INFO: renamed from: f */
    public static final InterfaceC4489b f20895f = new C4497h();

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4489b f20896g = new C4498i();

    /* JADX INFO: renamed from: p */
    public static final InterfaceC4489b f20905p = new C4499j();

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    @DynamiteApi
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4488a extends Exception {
        /* synthetic */ C4488a(String str, AbstractC6203e abstractC6203e) {
            super(str);
        }

        /* synthetic */ C4488a(String str, Throwable th, AbstractC6203e abstractC6203e) {
            super(str, th);
        }
    }

    /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4489b {

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public interface a {
            /* JADX INFO: renamed from: a */
            int mo23491a(Context context, String str, boolean z8);

            /* JADX INFO: renamed from: b */
            int mo23492b(Context context, String str);
        }

        /* JADX INFO: renamed from: com.google.android.gms.dynamite.DynamiteModule$b$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class b {

            /* JADX INFO: renamed from: a */
            public int f20909a = 0;

            /* JADX INFO: renamed from: b */
            public int f20910b = 0;

            /* JADX INFO: renamed from: c */
            public int f20911c = 0;
        }

        /* JADX INFO: renamed from: a */
        b mo23490a(Context context, String str, a aVar);
    }

    private DynamiteModule(Context context) {
        AbstractC3261n.m14643j(context);
        this.f20908a = context;
    }

    /* JADX INFO: renamed from: a */
    public static int m23479a(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (AbstractC3259m.m14630a(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e9) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e9.getMessage())));
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m23480b(Context context, String str) {
        return m23482e(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0244  */
    /* JADX WARN: Code duplicated, block: B:118:0x024a  */
    /* JADX WARN: Code duplicated, block: B:121:0x0253  */
    /* JADX WARN: Code duplicated, block: B:126:0x0265 A[Catch: all -> 0x007d, TryCatch #7 {all -> 0x007d, blocks: (B:7:0x0040, B:11:0x0077, B:18:0x0083, B:21:0x0089, B:24:0x0091, B:103:0x01f7, B:104:0x0202, B:107:0x0205, B:108:0x0206, B:109:0x020e, B:126:0x0265, B:127:0x027c, B:110:0x020f, B:112:0x022d, B:114:0x023c, B:124:0x025c, B:125:0x0264, B:128:0x027d, B:129:0x02ad), top: B:149:0x0040, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0091 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0096 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x0089 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #7 {all -> 0x007d, blocks: (B:7:0x0040, B:11:0x0077, B:18:0x0083, B:21:0x0089, B:24:0x0091, B:103:0x01f7, B:104:0x0202, B:107:0x0205, B:108:0x0206, B:109:0x020e, B:126:0x0265, B:127:0x027c, B:110:0x020f, B:112:0x022d, B:114:0x023c, B:124:0x025c, B:125:0x0264, B:128:0x027d, B:129:0x02ad), top: B:149:0x0040, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x008f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x009c A[Catch: all -> 0x01ea, TryCatch #5 {, blocks: (B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4), top: B:146:0x0096, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TRY_ENTER, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ce A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TRY_ENTER, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0148 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0154 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0178 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x017f A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0187 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0196 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01b1 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c6 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01cf A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01d8 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01e1 A[Catch: all -> 0x0106, a -> 0x0109, RemoteException -> 0x010c, TryCatch #8 {RemoteException -> 0x010c, a -> 0x0109, all -> 0x0106, blocks: (B:26:0x0095, B:32:0x00a1, B:34:0x00a8, B:35:0x00c8, B:39:0x00ce, B:41:0x00d6, B:43:0x00da, B:44:0x00e5, B:52:0x00f2, B:60:0x0122, B:62:0x012a, B:64:0x0132, B:65:0x013b, B:59:0x010f, B:68:0x013e, B:69:0x013f, B:70:0x0147, B:71:0x0148, B:72:0x0150, B:75:0x0153, B:76:0x0154, B:78:0x0178, B:80:0x017f, B:82:0x0187, B:88:0x01c0, B:90:0x01c6, B:91:0x01cf, B:92:0x01d7, B:83:0x0196, B:84:0x019e, B:86:0x01a1, B:87:0x01b1, B:93:0x01d8, B:94:0x01e0, B:95:0x01e1, B:96:0x01e9, B:102:0x01f6, B:36:0x00c9, B:37:0x00cb, B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4, B:46:0x00e8, B:50:0x00ef), top: B:152:0x0095, inners: #0, #5, #6 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01ec A[Catch: all -> 0x01ea, TRY_ENTER, TryCatch #5 {, blocks: (B:27:0x0096, B:29:0x009c, B:30:0x009e, B:99:0x01ec, B:100:0x01f4), top: B:146:0x0096, outer: #8 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:126:0x0265, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00a8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x0154, please report this as an issue */
    /* JADX INFO: renamed from: d */
    public static DynamiteModule m23481d(Context context, InterfaceC4489b interfaceC4489b, String str) throws Throwable {
        long j8;
        DynamiteModule dynamiteModuleM23484g;
        int i8;
        Boolean bool;
        C4502m c4502mM23488k;
        int iM23499i;
        InterfaceC6071a interfaceC6071aM23495e0;
        Object objM30589i;
        DynamiteModule dynamiteModule;
        C4500k c4500k;
        C4503n c4503n;
        C4500k c4500k2;
        boolean z8;
        InterfaceC6071a interfaceC6071aM23501i;
        Cursor cursor;
        Context applicationContext = context.getApplicationContext();
        AbstractC6203e abstractC6203e = null;
        if (applicationContext == null) {
            throw new C4488a("null application Context", null);
        }
        ThreadLocal threadLocal = f20902m;
        C4500k c4500k3 = (C4500k) threadLocal.get();
        C4500k c4500k4 = new C4500k(null);
        threadLocal.set(c4500k4);
        ThreadLocal threadLocal2 = f20903n;
        Long l8 = (Long) threadLocal2.get();
        long jLongValue = l8.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            InterfaceC4489b.b bVarMo23490a = interfaceC4489b.mo23490a(context, str, f20904o);
            int i9 = bVarMo23490a.f20909a;
            j8 = 0;
            try {
                Log.i("DynamiteModule", "Considering local module " + str + ":" + i9 + " and remote module " + str + ":" + bVarMo23490a.f20910b);
                int i10 = bVarMo23490a.f20911c;
                if (i10 != 0) {
                    if (i10 != -1) {
                        if (i10 == 1 || bVarMo23490a.f20910b != 0) {
                            if (i10 == -1) {
                                dynamiteModuleM23484g = m23484g(applicationContext, str);
                            } else {
                                if (i10 == 1) {
                                    throw new C4488a("VersionPolicy returned invalid code:" + i10, null);
                                }
                                try {
                                    i8 = bVarMo23490a.f20910b;
                                    try {
                                        synchronized (DynamiteModule.class) {
                                            if (m23487j(context)) {
                                                throw new C4488a("Remote loading disabled", null);
                                            }
                                            bool = f20897h;
                                        }
                                        if (bool != null) {
                                            throw new C4488a("Failed to determine which loading route to use.", null);
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                            synchronized (DynamiteModule.class) {
                                                c4503n = f20907r;
                                            }
                                            if (c4503n != null) {
                                                throw new C4488a("DynamiteLoaderV2 was not cached.", null);
                                            }
                                            c4500k2 = (C4500k) threadLocal.get();
                                            if (c4500k2 != null || c4500k2.f20912a == null) {
                                                throw new C4488a("No result cursor", null);
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor2 = c4500k2.f20912a;
                                            BinderC6072b.m30588c0(null);
                                            synchronized (DynamiteModule.class) {
                                                z8 = f20900k >= 2;
                                            }
                                            if (z8) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                interfaceC6071aM23501i = c4503n.m23500c0(BinderC6072b.m30588c0(applicationContext2), str, i8, BinderC6072b.m30588c0(cursor2));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                interfaceC6071aM23501i = c4503n.m23501i(BinderC6072b.m30588c0(applicationContext2), str, i8, BinderC6072b.m30588c0(cursor2));
                                            }
                                            Context context2 = (Context) BinderC6072b.m30589i(interfaceC6071aM23501i);
                                            if (context2 == null) {
                                                throw new C4488a("Failed to get module context", abstractC6203e);
                                            }
                                            dynamiteModule = new DynamiteModule(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                            c4502mM23488k = m23488k(context);
                                            if (c4502mM23488k != null) {
                                                throw new C4488a("Failed to create IDynamiteLoader.", null);
                                            }
                                            iM23499i = c4502mM23488k.m23499i();
                                            if (iM23499i >= 3) {
                                                c4500k = (C4500k) threadLocal.get();
                                                if (c4500k != null) {
                                                    throw new C4488a("No cached result cursor holder", null);
                                                }
                                                interfaceC6071aM23495e0 = c4502mM23488k.m23496f0(BinderC6072b.m30588c0(context), str, i8, BinderC6072b.m30588c0(c4500k.f20912a));
                                            } else if (iM23499i == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                interfaceC6071aM23495e0 = c4502mM23488k.m23497g0(BinderC6072b.m30588c0(context), str, i8);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                interfaceC6071aM23495e0 = c4502mM23488k.m23495e0(BinderC6072b.m30588c0(context), str, i8);
                                            }
                                            objM30589i = BinderC6072b.m30589i(interfaceC6071aM23495e0);
                                            if (objM30589i != null) {
                                                throw new C4488a("Failed to load remote module.", null);
                                            }
                                            dynamiteModule = new DynamiteModule((Context) objM30589i);
                                        }
                                        dynamiteModuleM23484g = dynamiteModule;
                                    } catch (RemoteException e9) {
                                        throw new C4488a("Failed to load remote module.", e9, null);
                                    } catch (C4488a e10) {
                                        throw e10;
                                    } catch (Throwable th) {
                                        AbstractC4472g.m23447a(context, th);
                                        throw new C4488a("Failed to load remote module.", th, null);
                                    }
                                } catch (C4488a e11) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e11.getMessage());
                                    int i11 = bVarMo23490a.f20909a;
                                    if (i11 == 0 || interfaceC4489b.mo23490a(context, str, new C4501l(i11, 0)).f20911c != -1) {
                                        throw new C4488a("Remote load failed. No local fallback found.", e11, null);
                                    }
                                    dynamiteModuleM23484g = m23484g(applicationContext, str);
                                }
                            }
                            if (jLongValue == 0) {
                                f20903n.remove();
                            } else {
                                f20903n.set(l8);
                            }
                            cursor = c4500k4.f20912a;
                            if (cursor != null) {
                                cursor.close();
                            }
                            f20902m.set(c4500k3);
                            return dynamiteModuleM23484g;
                        }
                    } else if (bVarMo23490a.f20909a != 0) {
                        i10 = -1;
                        if (i10 == 1) {
                        }
                        if (i10 == -1) {
                            dynamiteModuleM23484g = m23484g(applicationContext, str);
                        } else {
                            if (i10 == 1) {
                                throw new C4488a("VersionPolicy returned invalid code:" + i10, null);
                            }
                            i8 = bVarMo23490a.f20910b;
                            synchronized (DynamiteModule.class) {
                                if (m23487j(context)) {
                                    throw new C4488a("Remote loading disabled", null);
                                }
                                bool = f20897h;
                                if (bool != null) {
                                    throw new C4488a("Failed to determine which loading route to use.", null);
                                }
                                if (bool.booleanValue()) {
                                    Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                    synchronized (DynamiteModule.class) {
                                        c4503n = f20907r;
                                        if (c4503n != null) {
                                            throw new C4488a("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        c4500k2 = (C4500k) threadLocal.get();
                                        if (c4500k2 != null) {
                                        }
                                        throw new C4488a("No result cursor", null);
                                    }
                                }
                                Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i8);
                                c4502mM23488k = m23488k(context);
                                if (c4502mM23488k != null) {
                                    throw new C4488a("Failed to create IDynamiteLoader.", null);
                                }
                                iM23499i = c4502mM23488k.m23499i();
                                if (iM23499i >= 3) {
                                    c4500k = (C4500k) threadLocal.get();
                                    if (c4500k != null) {
                                        throw new C4488a("No cached result cursor holder", null);
                                    }
                                    interfaceC6071aM23495e0 = c4502mM23488k.m23496f0(BinderC6072b.m30588c0(context), str, i8, BinderC6072b.m30588c0(c4500k.f20912a));
                                } else if (iM23499i == 2) {
                                    Log.w("DynamiteModule", "IDynamite loader version = 2");
                                    interfaceC6071aM23495e0 = c4502mM23488k.m23497g0(BinderC6072b.m30588c0(context), str, i8);
                                } else {
                                    Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                    interfaceC6071aM23495e0 = c4502mM23488k.m23495e0(BinderC6072b.m30588c0(context), str, i8);
                                }
                                objM30589i = BinderC6072b.m30589i(interfaceC6071aM23495e0);
                                if (objM30589i != null) {
                                    throw new C4488a("Failed to load remote module.", null);
                                }
                                dynamiteModule = new DynamiteModule((Context) objM30589i);
                                dynamiteModuleM23484g = dynamiteModule;
                            }
                        }
                        if (jLongValue == 0) {
                            f20903n.remove();
                        } else {
                            f20903n.set(l8);
                        }
                        cursor = c4500k4.f20912a;
                        if (cursor != null) {
                            cursor.close();
                        }
                        f20902m.set(c4500k3);
                        return dynamiteModuleM23484g;
                    }
                }
                throw new C4488a("No acceptable module " + str + " found. Local version is " + bVarMo23490a.f20909a + " and remote version is " + bVarMo23490a.f20910b + ".", null);
            } catch (Throwable th2) {
                th = th2;
                if (jLongValue == j8) {
                    f20903n.remove();
                } else {
                    f20903n.set(l8);
                }
                Cursor cursor3 = c4500k4.f20912a;
                if (cursor3 != null) {
                    cursor3.close();
                }
                f20902m.set(c4500k3);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            j8 = 0;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:140:0x01cc */
    /* JADX WARN: Code duplicated, block: B:106:0x017d A[Catch: all -> 0x00ec, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x00ec, blocks: (B:3:0x0002, B:64:0x00e1, B:66:0x00e7, B:74:0x010d, B:102:0x016f, B:106:0x017d, B:124:0x01d2, B:125:0x01d5, B:119:0x01c9, B:72:0x00f2, B:127:0x01d7, B:4:0x0003, B:7:0x0009, B:8:0x0025, B:62:0x00de, B:21:0x0049, B:45:0x00a1, B:48:0x00a4, B:55:0x00bc, B:63:0x00e0, B:61:0x00c2), top: B:134:0x0002, inners: #5, #12 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0 A[Catch: all -> 0x0036, TryCatch #11 {all -> 0x0036, blocks: (B:9:0x0026, B:11:0x0032, B:52:0x00b9, B:16:0x003b, B:18:0x0042, B:20:0x0048, B:25:0x004f, B:27:0x0053, B:31:0x005d, B:33:0x0065, B:36:0x006c, B:43:0x0098, B:44:0x00a0, B:39:0x0073, B:41:0x0079, B:42:0x008a, B:47:0x00a3, B:50:0x00a6, B:51:0x00b0, B:17:0x003e), top: B:143:0x0026, inners: #2 }] */
    /* JADX INFO: renamed from: e */
    public static int m23482e(Context context, String str, boolean z8) {
        Throwable th;
        RemoteException remoteException;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = f20897h;
                Cursor cursor2 = null;
                int iM23493c0 = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        m23485h(classLoader);
                                    } catch (C4488a unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!m23487j(context)) {
                                        return 0;
                                    }
                                    if (f20899j) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iM23483f = m23483f(context, str, z8, true);
                                                String str2 = f20898i;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderM30915a = AbstractC6202d.m30915a();
                                                    if (classLoaderM30915a == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            AbstractC6200b.m30914a();
                                                            String str3 = f20898i;
                                                            AbstractC3261n.m14643j(str3);
                                                            classLoaderM30915a = AbstractC6199a.m30913a(str3, ClassLoader.getSystemClassLoader());
                                                        } else {
                                                            String str4 = f20898i;
                                                            AbstractC3261n.m14643j(str4);
                                                            classLoaderM30915a = new C4490a(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    m23485h(classLoaderM30915a);
                                                    declaredField.set(null, classLoaderM30915a);
                                                    f20897h = bool2;
                                                    return iM23483f;
                                                }
                                                return iM23483f;
                                            } catch (C4488a unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                f20897h = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e9) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e9.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return m23483f(context, str, z8, false);
                    } catch (C4488a e10) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e10.getMessage());
                        return 0;
                    }
                }
                C4502m c4502mM23488k = m23488k(context);
                try {
                    if (c4502mM23488k != null) {
                        try {
                            int iM23499i = c4502mM23488k.m23499i();
                            if (iM23499i >= 3) {
                                C4500k c4500k = (C4500k) f20902m.get();
                                if (c4500k == null || (cursor = c4500k.f20912a) == null) {
                                    Cursor cursor3 = (Cursor) BinderC6072b.m30589i(c4502mM23488k.m23498h0(BinderC6072b.m30588c0(context), str, z8, ((Long) f20903n.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i8 = cursor3.getInt(0);
                                                cursor2 = (i8 <= 0 || !m23486i(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iM23493c0 = i8;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e11) {
                                            remoteException = e11;
                                            cursor2 = cursor3;
                                            Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor3;
                                            if (cursor2 == null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iM23493c0 = cursor.getInt(0);
                                }
                            } else if (iM23499i == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iM23493c0 = c4502mM23488k.m23494d0(BinderC6072b.m30588c0(context), str, z8);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iM23493c0 = c4502mM23488k.m23493c0(BinderC6072b.m30588c0(context), str, z8);
                            }
                        } catch (RemoteException e12) {
                            remoteException = e12;
                        }
                    }
                    return iM23493c0;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            AbstractC4472g.m23447a(context, th5);
            throw th5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x017e  */
    /* JADX WARN: Code duplicated, block: B:127:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0144: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:325), block:B:93:0x0144 */
    /* JADX INFO: renamed from: f */
    private static int m23483f(Context context, String str, boolean z8, boolean z9) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                boolean z10 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z8 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) f20903n.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z11 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i8 = 0; i8 < count; i8++) {
                                    if (!cursorQuery.moveToPosition(i8)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr4 = new Object[columnCount];
                                    for (int i9 = 0; i9 < columnCount; i9++) {
                                        int type = cursorQuery.getType(i9);
                                        if (type == 0) {
                                            objArr4[i9] = null;
                                        } else if (type == 1) {
                                            objArr4[i9] = Long.valueOf(cursorQuery.getLong(i9));
                                        } else if (type == 2) {
                                            objArr4[i9] = Double.valueOf(cursorQuery.getDouble(i9));
                                        } else if (type == 3) {
                                            objArr4[i9] = cursorQuery.getString(i9);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr4[i9] = cursorQuery.getBlob(i9);
                                        }
                                    }
                                    matrixCursor.addRow(objArr4);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th2) {
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i10 = matrixCursor.getInt(0);
                            if (i10 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        f20898i = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f20900k = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (matrixCursor.getInt(columnIndex2) == 0) {
                                                z10 = false;
                                            }
                                            f20899j = z10;
                                            z11 = z10;
                                        }
                                    } catch (Throwable th5) {
                                        throw th5;
                                    }
                                }
                                if (m23486i(matrixCursor)) {
                                    matrixCursor = null;
                                }
                            }
                            if (z9 && z11) {
                                throw new C4488a("forcing fallback to container DynamiteLoader impl", objArr2 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i10;
                        }
                    } catch (Exception e9) {
                        exc = e9;
                        if (exc instanceof C4488a) {
                            throw exc;
                        }
                        throw new C4488a("V2 version check failed: " + exc.getMessage(), exc, objArr == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new C4488a("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
            } catch (Throwable th6) {
                th = th6;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (Exception e10) {
            exc = e10;
        } catch (Throwable th7) {
            th = th7;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    private static DynamiteModule m23484g(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    /* JADX INFO: renamed from: h */
    private static void m23485h(ClassLoader classLoader) throws C4488a {
        C4503n c4503n;
        AbstractC6203e abstractC6203e = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                c4503n = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                c4503n = iInterfaceQueryLocalInterface instanceof C4503n ? (C4503n) iInterfaceQueryLocalInterface : new C4503n(iBinder);
            }
            f20907r = c4503n;
        } catch (ClassNotFoundException e9) {
            e = e9;
            throw new C4488a("Failed to instantiate dynamite loader", e, abstractC6203e);
        } catch (IllegalAccessException e10) {
            e = e10;
            throw new C4488a("Failed to instantiate dynamite loader", e, abstractC6203e);
        } catch (InstantiationException e11) {
            e = e11;
            throw new C4488a("Failed to instantiate dynamite loader", e, abstractC6203e);
        } catch (NoSuchMethodException e12) {
            e = e12;
            throw new C4488a("Failed to instantiate dynamite loader", e, abstractC6203e);
        } catch (InvocationTargetException e13) {
            e = e13;
            throw new C4488a("Failed to instantiate dynamite loader", e, abstractC6203e);
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m23486i(Cursor cursor) {
        C4500k c4500k = (C4500k) f20902m.get();
        if (c4500k == null || c4500k.f20912a != null) {
            return false;
        }
        c4500k.f20912a = cursor;
        return true;
    }

    /* JADX INFO: renamed from: j */
    private static boolean m23487j(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f20901l)) {
            return true;
        }
        boolean z8 = false;
        if (f20901l == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != AbstractC4477l.m23464f() ? 0 : 268435456);
            if (C2844k.m13370f().mo13356h(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z8 = true;
            }
            f20901l = Boolean.valueOf(z8);
            if (z8 && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f20899j = true;
            }
        }
        if (!z8) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z8;
    }

    /* JADX INFO: renamed from: k */
    private static C4502m m23488k(Context context) {
        C4502m c4502m;
        synchronized (DynamiteModule.class) {
            C4502m c4502m2 = f20906q;
            if (c4502m2 != null) {
                return c4502m2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c4502m = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c4502m = iInterfaceQueryLocalInterface instanceof C4502m ? (C4502m) iInterfaceQueryLocalInterface : new C4502m(iBinder);
                }
                if (c4502m != null) {
                    f20906q = c4502m;
                    return c4502m;
                }
            } catch (Exception e9) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e9.getMessage());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public IBinder m23489c(String str) throws C4488a {
        try {
            return (IBinder) this.f20908a.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e9) {
            throw new C4488a("Failed to instantiate module class: ".concat(String.valueOf(str)), e9, null);
        }
    }
}
