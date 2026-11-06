package com.google.firebase.remoteconfig.internal;

import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p176T4.InterfaceC2457a;
import p432u5.InterfaceC7433b;

/* JADX INFO: renamed from: com.google.firebase.remoteconfig.internal.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C5640v {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7433b f24461a;

    /* JADX INFO: renamed from: b */
    private final Map f24462b = Collections.synchronizedMap(new HashMap());

    public C5640v(InterfaceC7433b interfaceC7433b) {
        this.f24461a = interfaceC7433b;
    }

    /* JADX INFO: renamed from: a */
    public void m28084a(String str, C5625g c5625g) {
        JSONObject jSONObjectOptJSONObject;
        InterfaceC2457a interfaceC2457a = (InterfaceC2457a) this.f24461a.get();
        if (interfaceC2457a == null) {
            return;
        }
        JSONObject jSONObjectM27975i = c5625g.m27975i();
        if (jSONObjectM27975i.length() < 1) {
            return;
        }
        JSONObject jSONObjectM27973g = c5625g.m27973g();
        if (jSONObjectM27973g.length() >= 1 && (jSONObjectOptJSONObject = jSONObjectM27975i.optJSONObject(str)) != null) {
            String strOptString = jSONObjectOptJSONObject.optString("choiceId");
            if (strOptString.isEmpty()) {
                return;
            }
            synchronized (this.f24462b) {
                try {
                    if (strOptString.equals(this.f24462b.get(str))) {
                        return;
                    }
                    this.f24462b.put(str, strOptString);
                    Bundle bundle = new Bundle();
                    bundle.putString("arm_key", str);
                    bundle.putString("arm_value", jSONObjectM27973g.optString(str));
                    bundle.putString("personalization_id", jSONObjectOptJSONObject.optString("personalizationId"));
                    bundle.putInt("arm_index", jSONObjectOptJSONObject.optInt("armIndex", -1));
                    bundle.putString("group", jSONObjectOptJSONObject.optString("group"));
                    interfaceC2457a.mo11555d("fp", "personalization_assignment", bundle);
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("_fpid", strOptString);
                    interfaceC2457a.mo11555d("fp", "_fpc", bundle2);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
