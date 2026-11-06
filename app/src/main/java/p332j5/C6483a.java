package p332j5;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import org.json.JSONObject;
import p221Y4.C2969g;
import p252b5.AbstractC4295j;
import p313h5.C6276g;

/* JADX INFO: renamed from: j5.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6483a {

    /* JADX INFO: renamed from: a */
    private final File f28622a;

    public C6483a(C6276g c6276g) {
        this.f28622a = c6276g.m31169g("com.crashlytics.settings.json");
    }

    /* JADX INFO: renamed from: a */
    private File m31776a() {
        return this.f28622a;
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m31777b() throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        C2969g.m13753f().m13754b("Checking for cached settings...");
        FileInputStream fileInputStream2 = null;
        try {
            try {
                File fileM31776a = m31776a();
                if (fileM31776a.exists()) {
                    fileInputStream = new FileInputStream(fileM31776a);
                    try {
                        jSONObject = new JSONObject(AbstractC4295j.m22509B(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e9) {
                        e = e9;
                        C2969g.m13753f().m13757e("Failed to fetch cached settings", e);
                        AbstractC4295j.m22515f(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } else {
                    C2969g.m13753f().m13760i("Settings file does not exist.");
                    jSONObject = null;
                }
                AbstractC4295j.m22515f(fileInputStream2, "Error while closing settings cache file.");
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                AbstractC4295j.m22515f(null, "Error while closing settings cache file.");
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            AbstractC4295j.m22515f(null, "Error while closing settings cache file.");
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m31778c(long j8, JSONObject jSONObject) throws Throwable {
        C2969g.m13753f().m13760i("Writing settings to cache file...");
        if (jSONObject == null) {
            return;
        }
        FileWriter fileWriter = null;
        try {
            try {
                jSONObject.put("expires_at", j8);
                FileWriter fileWriter2 = new FileWriter(m31776a());
                try {
                    fileWriter2.write(jSONObject.toString());
                    fileWriter2.flush();
                    AbstractC4295j.m22515f(fileWriter2, "Failed to close settings writer.");
                } catch (Exception e9) {
                    e = e9;
                    fileWriter = fileWriter2;
                    C2969g.m13753f().m13757e("Failed to cache settings", e);
                    AbstractC4295j.m22515f(fileWriter, "Failed to close settings writer.");
                } catch (Throwable th) {
                    th = th;
                    fileWriter = fileWriter2;
                    AbstractC4295j.m22515f(fileWriter, "Failed to close settings writer.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
    }
}
