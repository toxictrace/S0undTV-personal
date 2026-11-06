package p001A0;

import android.os.Bundle;
import p010B0.AbstractC0144e0;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: A0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0009g implements InterfaceC0008f {

    /* JADX INFO: renamed from: c */
    private static final String f86c = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: d */
    private static final String f87d = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    public final String f88a;

    /* JADX INFO: renamed from: b */
    public final int f89b;

    public C0009g(String str, int i8) {
        this.f88a = str;
        this.f89b = i8;
    }

    /* JADX INFO: renamed from: a */
    public static C0009g m28a(Bundle bundle) {
        return new C0009g((String) AbstractC1315o.m5662p(bundle.getString(f86c)), bundle.getInt(f87d));
    }

    /* JADX INFO: renamed from: b */
    public Bundle m29b() {
        Bundle bundle = new Bundle();
        bundle.putString(f86c, this.f88a);
        bundle.putInt(f87d, this.f89b);
        return bundle;
    }
}
