package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5639u {

    /* JADX INFO: renamed from: c */
    private static final Map f24458c = new HashMap();

    /* JADX INFO: renamed from: a */
    private final Context f24459a;

    /* JADX INFO: renamed from: b */
    private final String f24460b;

    private C5639u(Context context, String str) {
        this.f24459a = context;
        this.f24460b = str;
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C5639u m28079c(Context context, String str) {
        Map map;
        try {
            map = f24458c;
            if (!map.containsKey(str)) {
                map.put(str, new C5639u(context, str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (C5639u) map.get(str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized Void m28080a() {
        this.f24459a.deleteFile(this.f24460b);
        return null;
    }

    /* JADX INFO: renamed from: b */
    String m28081b() {
        return this.f24460b;
    }

    /* JADX INFO: renamed from: d */
    public synchronized C5625g m28082d() {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        try {
            try {
                fileInputStreamOpenFileInput = this.f24459a.openFileInput(this.f24460b);
                try {
                    int iAvailable = fileInputStreamOpenFileInput.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                    C5625g c5625gM27967b = C5625g.m27967b(new JSONObject(new String(bArr, "UTF-8")));
                    fileInputStreamOpenFileInput.close();
                    return c5625gM27967b;
                } catch (FileNotFoundException | JSONException unused) {
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (FileNotFoundException | JSONException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th4) {
            fileInputStreamOpenFileInput = null;
            th = th4;
        }
    }

    /* JADX INFO: renamed from: e */
    public synchronized Void m28083e(C5625g c5625g) {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f24459a.openFileOutput(this.f24460b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(c5625g.toString().getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable th) {
            fileOutputStreamOpenFileOutput.close();
            throw th;
        }
        return null;
    }
}
