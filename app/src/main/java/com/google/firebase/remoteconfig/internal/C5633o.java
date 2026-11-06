package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.google.android.gms.common.util.InterfaceC4469d;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5633o {

    /* JADX INFO: renamed from: e */
    public static final Charset f24402e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f */
    static final Pattern f24403f = Pattern.compile("^(1|true|t|yes|y|on)$", 2);

    /* JADX INFO: renamed from: g */
    static final Pattern f24404g = Pattern.compile("^(0|false|f|no|n|off|)$", 2);

    /* JADX INFO: renamed from: a */
    private final Set f24405a = new HashSet();

    /* JADX INFO: renamed from: b */
    private final Executor f24406b;

    /* JADX INFO: renamed from: c */
    private final C5624f f24407c;

    /* JADX INFO: renamed from: d */
    private final C5624f f24408d;

    public C5633o(Executor executor, C5624f c5624f, C5624f c5624f2) {
        this.f24406b = executor;
        this.f24407c = c5624f;
        this.f24408d = c5624f2;
    }

    /* JADX INFO: renamed from: c */
    private void m28018c(final String str, final C5625g c5625g) {
        if (c5625g == null) {
            return;
        }
        synchronized (this.f24405a) {
            try {
                for (final InterfaceC4469d interfaceC4469d : this.f24405a) {
                    this.f24406b.execute(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC4469d.accept(str, c5625g);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static C5625g m28019d(C5624f c5624f) {
        return c5624f.m27960f();
    }

    /* JADX INFO: renamed from: f */
    private static String m28020f(C5624f c5624f, String str) {
        C5625g c5625gM28019d = m28019d(c5624f);
        if (c5625gM28019d == null) {
            return null;
        }
        try {
            return c5625gM28019d.m27973g().getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m28021g(String str, String str2) {
        Log.w("FirebaseRemoteConfig", String.format("No value of type '%s' exists for parameter key '%s'.", str2, str));
    }

    /* JADX INFO: renamed from: b */
    public void m28022b(InterfaceC4469d interfaceC4469d) {
        synchronized (this.f24405a) {
            this.f24405a.add(interfaceC4469d);
        }
    }

    /* JADX INFO: renamed from: e */
    public String m28023e(String str) {
        String strM28020f = m28020f(this.f24407c, str);
        if (strM28020f != null) {
            m28018c(str, m28019d(this.f24407c));
            return strM28020f;
        }
        String strM28020f2 = m28020f(this.f24408d, str);
        if (strM28020f2 != null) {
            return strM28020f2;
        }
        m28021g(str, "String");
        return "";
    }
}
