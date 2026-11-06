package p450w5;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import p149Q4.C2178f;

/* JADX INFO: renamed from: w5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7729c {

    /* JADX INFO: renamed from: a */
    private File f33297a;

    /* JADX INFO: renamed from: b */
    private final C2178f f33298b;

    /* JADX INFO: renamed from: w5.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public C7729c(C2178f c2178f) {
        this.f33298b = c2178f;
    }

    /* JADX INFO: renamed from: a */
    private File m35602a() {
        if (this.f33297a == null) {
            synchronized (this) {
                try {
                    if (this.f33297a == null) {
                        this.f33297a = new File(this.f33298b.m10307k().getFilesDir(), "PersistedInstallation." + this.f33298b.m10310o() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f33297a;
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m35603c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(m35602a());
            while (true) {
                try {
                    int i8 = fileInputStream.read(bArr, 0, 16384);
                    if (i8 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i8);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: b */
    public AbstractC7730d m35604b(AbstractC7730d abstractC7730d) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", abstractC7730d.mo35579d());
            jSONObject.put("Status", abstractC7730d.mo35582g().ordinal());
            jSONObject.put("AuthToken", abstractC7730d.mo35577b());
            jSONObject.put("RefreshToken", abstractC7730d.mo35581f());
            jSONObject.put("TokenCreationEpochInSecs", abstractC7730d.mo35583h());
            jSONObject.put("ExpiresInSecs", abstractC7730d.mo35578c());
            jSONObject.put("FisError", abstractC7730d.mo35580e());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f33298b.m10307k().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(m35602a())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return abstractC7730d;
    }

    /* JADX INFO: renamed from: d */
    public AbstractC7730d m35605d() {
        JSONObject jSONObjectM35603c = m35603c();
        String strOptString = jSONObjectM35603c.optString("Fid", null);
        int iOptInt = jSONObjectM35603c.optInt("Status", a.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM35603c.optString("AuthToken", null);
        String strOptString3 = jSONObjectM35603c.optString("RefreshToken", null);
        long jOptLong = jSONObjectM35603c.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM35603c.optLong("ExpiresInSecs", 0L);
        return AbstractC7730d.m35607a().mo35588d(strOptString).mo35591g(a.values()[iOptInt]).mo35586b(strOptString2).mo35590f(strOptString3).mo35592h(jOptLong).mo35587c(jOptLong2).mo35589e(jSONObjectM35603c.optString("FisError", null)).mo35585a();
    }
}
