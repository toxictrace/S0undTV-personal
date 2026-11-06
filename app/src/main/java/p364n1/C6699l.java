package p364n1;

import java.util.Objects;

/* JADX INFO: renamed from: n1.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6699l extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29417b;

    /* JADX INFO: renamed from: c */
    public final String f29418c;

    /* JADX INFO: renamed from: d */
    public final String f29419d;

    public C6699l(String str, String str2, String str3) {
        super("----");
        this.f29417b = str;
        this.f29418c = str2;
        this.f29419d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6699l.class == obj.getClass()) {
            C6699l c6699l = (C6699l) obj;
            if (Objects.equals(this.f29418c, c6699l.f29418c) && Objects.equals(this.f29417b, c6699l.f29417b) && Objects.equals(this.f29419d, c6699l.f29419d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f29417b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f29418c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f29419d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": domain=" + this.f29417b + ", description=" + this.f29418c;
    }
}
