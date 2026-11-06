package p082J0;

import android.net.Uri;
import android.text.TextUtils;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import p028D0.C0291k;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;
import p095K4.AbstractC1453y;
import p122N4.C1753c;
import p131O4.AbstractC1792b;
import p463y0.AbstractC7878m;

/* JADX INFO: renamed from: J0.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1198P implements InterfaceC1201T {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0287g.a f4723a;

    /* JADX INFO: renamed from: b */
    private final String f4724b;

    /* JADX INFO: renamed from: c */
    private final boolean f4725c;

    /* JADX INFO: renamed from: d */
    private final Map f4726d;

    public C1198P(String str, boolean z8, InterfaceC0287g.a aVar) {
        AbstractC1315o.m5650d((z8 && TextUtils.isEmpty(str)) ? false : true);
        this.f4723a = aVar;
        this.f4724b = str;
        this.f4725c = z8;
        this.f4726d = new HashMap();
    }

    @Override // p082J0.InterfaceC1201T
    /* JADX INFO: renamed from: a */
    public InterfaceC1201T.b mo5288a(UUID uuid, InterfaceC1188F.d dVar) {
        Charset charset = StandardCharsets.UTF_8;
        byte[] bArrM8529b = AbstractC1792b.m8529b("{\"signedRequest\":\"".getBytes(charset), dVar.m5263a(), "\"}".getBytes(charset));
        return AbstractC1184B.m5231a(this.f4723a.mo1230a(), dVar.m5264b(), bArrM8529b, AbstractC1453y.m6751k("Content-Type", C1753c.f7641D0.toString(), "Content-Length", String.valueOf(bArrM8529b.length)));
    }

    @Override // p082J0.InterfaceC1201T
    /* JADX INFO: renamed from: b */
    public InterfaceC1201T.b mo5289b(UUID uuid, InterfaceC1188F.a aVar) throws C1202U {
        String str;
        String strM5260b = aVar.m5260b();
        if (this.f4725c || TextUtils.isEmpty(strM5260b)) {
            strM5260b = this.f4724b;
        }
        if (TextUtils.isEmpty(strM5260b)) {
            C0291k.b bVar = new C0291k.b();
            Uri uri = Uri.EMPTY;
            throw new C1202U(bVar.m1248i(uri).m1240a(), uri, AbstractC1453y.m6750j(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = AbstractC7878m.f34764f;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = AbstractC7878m.f34762d.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.f4726d) {
            map.putAll(this.f4726d);
        }
        return AbstractC1184B.m5231a(this.f4723a.mo1230a(), strM5260b, aVar.m5259a(), map);
    }

    /* JADX INFO: renamed from: c */
    public void m5290c(String str, String str2) {
        AbstractC1315o.m5662p(str);
        AbstractC1315o.m5662p(str2);
        synchronized (this.f4726d) {
            this.f4726d.put(str, str2);
        }
    }
}
