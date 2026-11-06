package p463y0;

import java.util.Objects;
import p010B0.AbstractC0144e0;

/* JADX INFO: renamed from: y0.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7891z {

    /* JADX INFO: renamed from: c */
    private static final String f34952c = AbstractC0144e0.m337I0(0);

    /* JADX INFO: renamed from: d */
    private static final String f34953d = AbstractC0144e0.m337I0(1);

    /* JADX INFO: renamed from: a */
    public final String f34954a;

    /* JADX INFO: renamed from: b */
    public final String f34955b;

    public C7891z(String str, String str2) {
        this.f34954a = AbstractC0144e0.m371Z0(str);
        this.f34955b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C7891z c7891z = (C7891z) obj;
            if (Objects.equals(this.f34954a, c7891z.f34954a) && Objects.equals(this.f34955b, c7891z.f34955b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f34955b.hashCode() * 31;
        String str = this.f34954a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "{ lang=" + this.f34954a + ", '" + this.f34955b + "' }";
    }
}
