package p115M6;

import android.content.Context;
import com.google.gson.C5675j;

/* JADX INFO: renamed from: M6.H */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1618H {
    /* JADX INFO: renamed from: a */
    public static void m7610a(Context context, String str, String str2, String str3) {
        if (AbstractC1640c.f7085f.equals("f52731a60cef4d")) {
            C5675j c5675j = new C5675j();
            c5675j.m28316A("title", str);
            c5675j.m28316A("message1", str2);
            c5675j.m28316A("message2", str3);
            C1612B.m7564l(context, "http://192.168.1.200:5678/webhook/c8889893-6f15-435d-9a76-21521db1de2c").m7592F("Content-Type", "text/plain").m7602z(c5675j.toString()).m7600u(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7611b(Context context, String str, String str2, String str3) {
        if (AbstractC1640c.f7085f.equals("f52731a60cef4d")) {
            C5675j c5675j = new C5675j();
            c5675j.m28316A("title", str);
            c5675j.m28316A("message1", str2);
            c5675j.m28316A("message2", str3);
            C1612B.m7564l(context, "http://192.168.1.200:5678/webhook/f77a76b9-44b3-4d8d-8f7c-6ae9662e0619").m7592F("Content-Type", "text/plain").m7602z(c5675j.toString()).m7600u(null);
        }
    }
}
