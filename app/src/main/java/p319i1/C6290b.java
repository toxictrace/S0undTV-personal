package p319i1;

import java.util.Objects;
import p086J4.AbstractC1315o;
import p131O4.AbstractC1800j;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7889x;
import p463y0.C7891z;

/* JADX INFO: renamed from: i1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6290b implements InterfaceC6289a {

    /* JADX INFO: renamed from: a */
    private final long f28061a;

    /* JADX INFO: renamed from: b */
    private final long f28062b;

    /* JADX INFO: renamed from: c */
    private final boolean f28063c;

    /* JADX INFO: renamed from: d */
    private final C7891z f28064d;

    public C6290b(long j8, long j9, boolean z8, C7891z c7891z) {
        AbstractC1315o.m5650d(j8 == -9223372036854775807L || j9 == -9223372036854775807L || j8 <= j9);
        this.f28061a = j8;
        this.f28062b = j9;
        this.f28063c = z8;
        this.f28064d = c7891z;
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo864b(C7845C.b bVar) {
        AbstractC7846D.m36738c(this, bVar);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6290b.class == obj.getClass()) {
            C6290b c6290b = (C6290b) obj;
            if (this.f28061a == c6290b.f28061a && this.f28062b == c6290b.f28062b && this.f28063c == c6290b.f28063c && Objects.equals(this.f28064d, c6290b.f28064d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iM8581c = (((((527 + AbstractC1800j.m8581c(this.f28061a)) * 31) + AbstractC1800j.m8581c(this.f28062b)) * 31) + (this.f28063c ? 1 : 0)) * 31;
        C7891z c7891z = this.f28064d;
        return iM8581c + (c7891z != null ? c7891z.hashCode() : 0);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("Chapter: startTimeMs=");
        long j8 = this.f28061a;
        sb.append(j8 == -9223372036854775807L ? "UNSET" : Long.valueOf(j8));
        String str2 = "";
        if (this.f28062b == -9223372036854775807L) {
            str = "";
        } else {
            str = ", endTimeMs=" + this.f28062b;
        }
        sb.append(str);
        sb.append(this.f28063c ? ", hidden" : "");
        if (this.f28064d != null) {
            str2 = ", title=" + this.f28064d;
        }
        sb.append(str2);
        return sb.toString();
    }
}
