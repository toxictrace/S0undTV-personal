package p364n1;

import java.util.Objects;

/* JADX INFO: renamed from: n1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6692e extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29402b;

    /* JADX INFO: renamed from: c */
    public final String f29403c;

    /* JADX INFO: renamed from: d */
    public final String f29404d;

    public C6692e(String str, String str2, String str3) {
        super("COMM");
        this.f29402b = str;
        this.f29403c = str2;
        this.f29404d = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6692e.class == obj.getClass()) {
            C6692e c6692e = (C6692e) obj;
            if (Objects.equals(this.f29403c, c6692e.f29403c) && Objects.equals(this.f29402b, c6692e.f29402b) && Objects.equals(this.f29404d, c6692e.f29404d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f29402b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f29403c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f29404d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": language=" + this.f29402b + ", description=" + this.f29403c + ", text=" + this.f29404d;
    }
}
