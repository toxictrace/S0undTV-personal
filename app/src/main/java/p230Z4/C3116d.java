package p230Z4;

import android.os.Bundle;
import org.json.JSONException;
import org.json.JSONObject;
import p221Y4.C2969g;
import p240a5.InterfaceC3278a;
import p240a5.InterfaceC3279b;

/* JADX INFO: renamed from: Z4.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3116d implements InterfaceC3114b, InterfaceC3279b {

    /* JADX INFO: renamed from: a */
    private InterfaceC3278a f12851a;

    /* JADX INFO: renamed from: c */
    private static String m14220c(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // p240a5.InterfaceC3279b
    /* JADX INFO: renamed from: a */
    public void mo13395a(InterfaceC3278a interfaceC3278a) {
        this.f12851a = interfaceC3278a;
        C2969g.m13753f().m13754b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // p230Z4.InterfaceC3114b
    /* JADX INFO: renamed from: b */
    public void mo14219b(String str, Bundle bundle) {
        InterfaceC3278a interfaceC3278a = this.f12851a;
        if (interfaceC3278a != null) {
            try {
                interfaceC3278a.mo14679a("$A$:" + m14220c(str, bundle));
            } catch (JSONException unused) {
                C2969g.m13753f().m13762k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
