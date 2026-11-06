package p001A0;

import android.os.Bundle;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: A0.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0012j {

    /* JADX INFO: renamed from: b */
    private static final String f96b = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: a */
    public final String f97a;

    public C0012j(String str) {
        this.f97a = str;
    }

    /* JADX INFO: renamed from: a */
    public static C0012j m35a(Bundle bundle) {
        return new C0012j((String) AbstractC1315o.m5662p(bundle.getString(f96b)));
    }

    /* JADX INFO: renamed from: b */
    public Bundle m36b() {
        Bundle bundle = new Bundle();
        bundle.putString(f96b, this.f97a);
        return bundle;
    }
}
