package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.e0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3523e0 extends RuntimeException {

    /* JADX INFO: renamed from: n */
    private final List f15199n;

    public C3523e0(InterfaceC3498J interfaceC3498J) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f15199n = null;
    }

    /* JADX INFO: renamed from: a */
    public C3547v m16292a() {
        return new C3547v(getMessage());
    }
}
