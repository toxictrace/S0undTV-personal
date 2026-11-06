package p057G2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p084J2.AbstractC1268g;

/* JADX INFO: renamed from: G2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0693a implements InterfaceC0696d {

    /* JADX INFO: renamed from: n */
    private final HttpURLConnection f2985n;

    public C0693a(HttpURLConnection httpURLConnection) {
        this.f2985n = httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private String m3142a(HttpURLConnection httpURLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // p057G2.InterfaceC0696d
    /* JADX INFO: renamed from: J0 */
    public boolean mo3143J0() {
        try {
            return this.f2985n.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2985n.disconnect();
    }

    @Override // p057G2.InterfaceC0696d
    /* JADX INFO: renamed from: l0 */
    public String mo3144l0() {
        return this.f2985n.getContentType();
    }

    @Override // p057G2.InterfaceC0696d
    /* JADX INFO: renamed from: q0 */
    public String mo3145q0() {
        try {
            if (mo3143J0()) {
                return null;
            }
            return "Unable to fetch " + this.f2985n.getURL() + ". Failed with " + this.f2985n.getResponseCode() + "\n" + m3142a(this.f2985n);
        } catch (IOException | NullPointerException e9) {
            AbstractC1268g.m5462d("get error failed ", e9);
            return e9.getMessage();
        }
    }

    @Override // p057G2.InterfaceC0696d
    /* JADX INFO: renamed from: u0 */
    public InputStream mo3146u0() {
        return this.f2985n.getInputStream();
    }
}
