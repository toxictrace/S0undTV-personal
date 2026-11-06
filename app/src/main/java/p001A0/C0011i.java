package p001A0;

import android.os.Bundle;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: A0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0011i implements InterfaceC0008f {

    /* JADX INFO: renamed from: d */
    private static final String f90d = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: e */
    private static final String f91e = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: f */
    private static final String f92f = AbstractC0144e0.m337I0(2);

    /* JADX INFO: renamed from: a */
    public int f93a;

    /* JADX INFO: renamed from: b */
    public int f94b;

    /* JADX INFO: renamed from: c */
    public final int f95c;

    public C0011i(int i8, int i9, int i10) {
        this.f93a = i8;
        this.f94b = i9;
        this.f95c = i10;
    }

    /* JADX INFO: renamed from: a */
    public static C0011i m33a(Bundle bundle) {
        return new C0011i(bundle.getInt(f90d), bundle.getInt(f91e), bundle.getInt(f92f));
    }

    /* JADX INFO: renamed from: b */
    public Bundle m34b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f90d, this.f93a);
        bundle.putInt(f91e, this.f94b);
        bundle.putInt(f92f, this.f95c);
        return bundle;
    }
}
