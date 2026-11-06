package p055G0;

import android.text.TextUtils;
import p086J4.AbstractC1315o;
import p463y0.C7889x;

/* JADX INFO: renamed from: G0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0628d {

    /* JADX INFO: renamed from: a */
    public final String f2535a;

    /* JADX INFO: renamed from: b */
    public final C7889x f2536b;

    /* JADX INFO: renamed from: c */
    public final C7889x f2537c;

    /* JADX INFO: renamed from: d */
    public final int f2538d;

    /* JADX INFO: renamed from: e */
    public final int f2539e;

    public C0628d(String str, C7889x c7889x, C7889x c7889x2, int i8, int i9) {
        AbstractC1315o.m5650d(i8 == 0 || i9 == 0);
        AbstractC1315o.m5650d(true ^ TextUtils.isEmpty(str));
        this.f2535a = str;
        this.f2536b = (C7889x) AbstractC1315o.m5662p(c7889x);
        this.f2537c = (C7889x) AbstractC1315o.m5662p(c7889x2);
        this.f2538d = i8;
        this.f2539e = i9;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0628d.class == obj.getClass()) {
            C0628d c0628d = (C0628d) obj;
            if (this.f2538d == c0628d.f2538d && this.f2539e == c0628d.f2539e && this.f2535a.equals(c0628d.f2535a) && this.f2536b.equals(c0628d.f2536b) && this.f2537c.equals(c0628d.f2537c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f2538d) * 31) + this.f2539e) * 31) + this.f2535a.hashCode()) * 31) + this.f2536b.hashCode()) * 31) + this.f2537c.hashCode();
    }
}
