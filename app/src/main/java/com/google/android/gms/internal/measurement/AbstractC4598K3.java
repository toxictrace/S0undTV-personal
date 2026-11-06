package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.UserManager;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.K3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4598K3 {

    /* JADX INFO: renamed from: a */
    private static UserManager f21004a;

    /* JADX INFO: renamed from: b */
    private static volatile boolean f21005b = !m23745a();

    /* JADX INFO: renamed from: a */
    public static boolean m23745a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23746b(Context context) {
        return m23745a() && !m23748d(context);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m23747c(Context context) {
        return !m23745a() || m23748d(context);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0050 A[Catch: all -> 0x000f, TryCatch #1 {all -> 0x000f, blocks: (B:7:0x0009, B:9:0x000d, B:16:0x0017, B:18:0x001b, B:19:0x0025, B:32:0x0050, B:33:0x0052, B:22:0x002b, B:24:0x0031, B:28:0x003e, B:30:0x004c), top: B:39:0x0009, inners: #0 }] */
    /* JADX INFO: renamed from: d */
    private static boolean m23748d(Context context) {
        if (f21005b) {
            return true;
        }
        synchronized (AbstractC4598K3.class) {
            try {
                if (f21005b) {
                    return true;
                }
                int i8 = 1;
                while (true) {
                    boolean z8 = false;
                    if (i8 <= 2) {
                        if (f21004a == null) {
                            f21004a = (UserManager) context.getSystemService(UserManager.class);
                        }
                        UserManager userManager = f21004a;
                        if (userManager == null) {
                            z8 = true;
                        } else {
                            try {
                                if (userManager.isUserUnlocked() || !userManager.isUserRunning(Process.myUserHandle())) {
                                    z8 = true;
                                }
                            } catch (NullPointerException e9) {
                                Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e9);
                                f21004a = null;
                                i8++;
                            }
                        }
                        if (z8) {
                            f21005b = true;
                        }
                        return z8;
                    }
                    if (z8) {
                        f21004a = null;
                    }
                    if (z8) {
                        f21005b = true;
                    }
                    return z8;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
