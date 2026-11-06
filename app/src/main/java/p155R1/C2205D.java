package p155R1;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.D */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2205D {

    /* JADX INFO: renamed from: a */
    public static final C2205D f9306a = new C2205D();

    private C2205D() {
    }

    /* JADX INFO: renamed from: a */
    public static final String m10368a(String str) {
        AbstractC6232n.m31003e(str, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
