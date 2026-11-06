package p332j5;

import org.joda.time.DateTimeConstants;
import org.json.JSONObject;
import p252b5.InterfaceC4260F;

/* JADX INFO: renamed from: j5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C6484b implements InterfaceC6491i {
    C6484b() {
    }

    /* JADX INFO: renamed from: b */
    static C6486d m31779b(InterfaceC4260F interfaceC4260F) {
        return new C6486d(interfaceC4260F.mo22402a() + ((long) DateTimeConstants.MILLIS_PER_HOUR), new C6486d.b(8, 4), new C6486d.a(true, false, false), 0, DateTimeConstants.SECONDS_PER_HOUR, 10.0d, 1.2d, 60);
    }

    @Override // p332j5.InterfaceC6491i
    /* JADX INFO: renamed from: a */
    public C6486d mo31780a(InterfaceC4260F interfaceC4260F, JSONObject jSONObject) {
        return m31779b(interfaceC4260F);
    }
}
