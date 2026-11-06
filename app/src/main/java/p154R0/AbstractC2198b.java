package p154R0;

import android.net.Uri;
import java.util.Map;
import p028D0.C0291k;
import p028D0.C0306z;
import p028D0.InterfaceC0287g;
import p086J4.AbstractC1315o;
import p145Q0.C2102y;
import p181U0.C2520o;
import p463y0.C7889x;

/* JADX INFO: renamed from: R0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2198b implements C2520o.e {

    /* JADX INFO: renamed from: a */
    public final long f9280a = C2102y.m10035b();

    /* JADX INFO: renamed from: b */
    public final C0291k f9281b;

    /* JADX INFO: renamed from: c */
    public final int f9282c;

    /* JADX INFO: renamed from: d */
    public final C7889x f9283d;

    /* JADX INFO: renamed from: e */
    public final int f9284e;

    /* JADX INFO: renamed from: f */
    public final Object f9285f;

    /* JADX INFO: renamed from: g */
    public final long f9286g;

    /* JADX INFO: renamed from: h */
    public final long f9287h;

    /* JADX INFO: renamed from: i */
    public final String f9288i;

    /* JADX INFO: renamed from: j */
    protected final C0306z f9289j;

    public AbstractC2198b(InterfaceC0287g interfaceC0287g, C0291k c0291k, int i8, C7889x c7889x, int i9, Object obj, long j8, long j9, String str) {
        this.f9289j = new C0306z(interfaceC0287g);
        this.f9281b = (C0291k) AbstractC1315o.m5662p(c0291k);
        this.f9282c = i8;
        this.f9283d = c7889x;
        this.f9284e = i9;
        this.f9285f = obj;
        this.f9286g = j8;
        this.f9287h = j9;
        this.f9288i = str;
    }

    /* JADX INFO: renamed from: b */
    public final long m10345b() {
        return this.f9289j.m1288q();
    }

    /* JADX INFO: renamed from: d */
    public final long m10346d() {
        return this.f9287h - this.f9286g;
    }

    /* JADX INFO: renamed from: e */
    public final Map m10347e() {
        return this.f9289j.m1290s();
    }

    /* JADX INFO: renamed from: f */
    public final Uri m10348f() {
        return this.f9289j.m1289r();
    }
}
