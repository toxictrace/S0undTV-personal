package p364n1;

import java.util.Objects;

/* JADX INFO: renamed from: n1.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6703p extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29430b;

    /* JADX INFO: renamed from: c */
    public final String f29431c;

    public C6703p(String str, String str2, String str3) {
        super(str);
        this.f29430b = str2;
        this.f29431c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6703p.class == obj.getClass()) {
            C6703p c6703p = (C6703p) obj;
            if (this.f29415a.equals(c6703p.f29415a) && Objects.equals(this.f29430b, c6703p.f29430b) && Objects.equals(this.f29431c, c6703p.f29431c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (527 + this.f29415a.hashCode()) * 31;
        String str = this.f29430b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f29431c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": url=" + this.f29431c;
    }
}
