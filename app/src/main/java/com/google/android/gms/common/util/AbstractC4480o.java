package com.google.android.gms.common.util;

import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import p239a4.AbstractC3261n;
import p331j4.AbstractC6476b;
import p331j4.AbstractC6481g;
import p331j4.AbstractC6482h;
import p331j4.C6477c;

/* JADX INFO: renamed from: com.google.android.gms.common.util.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4480o {

    /* JADX INFO: renamed from: a */
    private static String f20887a;

    /* JADX INFO: renamed from: b */
    private static int f20888b;

    /* JADX INFO: renamed from: c */
    private static Boolean f20889c;

    /* JADX INFO: renamed from: a */
    public static String m23469a() throws Throwable {
        BufferedReader bufferedReader;
        if (f20887a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f20887a = Application.getProcessName();
            } else {
                int iMyPid = f20888b;
                if (iMyPid == 0) {
                    iMyPid = Process.myPid();
                    f20888b = iMyPid;
                }
                String strTrim = null;
                strTrim = null;
                strTrim = null;
                BufferedReader bufferedReader2 = null;
                if (iMyPid > 0) {
                    try {
                        String str = "/proc/" + iMyPid + "/cmdline";
                        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(str));
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            try {
                                String line = bufferedReader.readLine();
                                AbstractC3261n.m14643j(line);
                                strTrim = line.trim();
                            } catch (IOException unused) {
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader;
                                AbstractC4476k.m23458a(bufferedReader2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th2;
                        }
                    } catch (IOException unused2) {
                        bufferedReader = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    AbstractC4476k.m23458a(bufferedReader);
                }
                f20887a = strTrim;
            }
        }
        return f20887a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23470b() {
        Boolean boolValueOf = f20889c;
        if (boolValueOf == null) {
            if (AbstractC4477l.m23463e()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objM31774a = AbstractC6482h.m31774a(Process.class, "isIsolated", new AbstractC6481g[0]);
                    Object[] objArr = new Object[0];
                    if (objM31774a == null) {
                        throw new C6477c(AbstractC6476b.m31768a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objM31774a;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            f20889c = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
