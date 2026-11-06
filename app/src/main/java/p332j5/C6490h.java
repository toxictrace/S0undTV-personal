package p332j5;

import org.json.JSONObject;
import p221Y4.C2969g;
import p252b5.InterfaceC4260F;

/* JADX INFO: renamed from: j5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6490h {

    /* JADX INFO: renamed from: a */
    private final InterfaceC4260F f28655a;

    C6490h(InterfaceC4260F interfaceC4260F) {
        this.f28655a = interfaceC4260F;
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC6491i m31811a(int i8) {
        if (i8 == 3) {
            return new C6495m();
        }
        C2969g.m13753f().m13756d("Could not determine SettingsJsonTransform for settings version " + i8 + ". Using default settings values.");
        return new C6484b();
    }

    /* JADX INFO: renamed from: b */
    public C6486d m31812b(JSONObject jSONObject) {
        return m31811a(jSONObject.getInt("settings_version")).mo31780a(this.f28655a, jSONObject);
    }
}
