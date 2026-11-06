package p221Y4;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import p252b5.AbstractC4295j;

/* JADX INFO: renamed from: Y4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2968f {

    /* JADX INFO: renamed from: a */
    private final Context f12437a;

    /* JADX INFO: renamed from: b */
    private b f12438b = null;

    /* JADX INFO: renamed from: Y4.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class b {

        /* JADX INFO: renamed from: a */
        private final String f12439a;

        /* JADX INFO: renamed from: b */
        private final String f12440b;

        private b() {
            int iM22525p = AbstractC4295j.m22525p(C2968f.this.f12437a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iM22525p == 0) {
                if (!C2968f.this.m13746c("flutter_assets/NOTICES.Z")) {
                    this.f12439a = null;
                    this.f12440b = null;
                    return;
                } else {
                    this.f12439a = "Flutter";
                    this.f12440b = null;
                    C2969g.m13753f().m13760i("Development platform is: Flutter");
                    return;
                }
            }
            this.f12439a = "Unity";
            String string = C2968f.this.f12437a.getResources().getString(iM22525p);
            this.f12440b = string;
            C2969g.m13753f().m13760i("Unity Editor version is: " + string);
        }
    }

    public C2968f(Context context) {
        this.f12437a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m13746c(String str) {
        if (this.f12437a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f12437a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private b m13747f() {
        if (this.f12438b == null) {
            this.f12438b = new b();
        }
        return this.f12438b;
    }

    /* JADX INFO: renamed from: d */
    public String m13748d() {
        return m13747f().f12439a;
    }

    /* JADX INFO: renamed from: e */
    public String m13749e() {
        return m13747f().f12440b;
    }
}
