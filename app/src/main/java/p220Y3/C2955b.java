package p220Y3;

import com.google.android.gms.common.api.Status;

/* JADX INFO: renamed from: Y3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2955b extends Exception {

    /* JADX INFO: renamed from: n */
    protected final Status f12410n;

    public C2955b(Status status) {
        super(status.m23433e() + ": " + (status.m23434l() != null ? status.m23434l() : ""));
        this.f12410n = status;
    }

    /* JADX INFO: renamed from: a */
    public Status m13718a() {
        return this.f12410n;
    }
}
