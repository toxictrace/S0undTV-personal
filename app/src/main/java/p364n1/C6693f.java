package p364n1;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6693f extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29405b;

    /* JADX INFO: renamed from: c */
    public final String f29406c;

    /* JADX INFO: renamed from: d */
    public final String f29407d;

    /* JADX INFO: renamed from: e */
    public final byte[] f29408e;

    public C6693f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f29405b = str;
        this.f29406c = str2;
        this.f29407d = str3;
        this.f29408e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6693f.class == obj.getClass()) {
            C6693f c6693f = (C6693f) obj;
            if (Objects.equals(this.f29405b, c6693f.f29405b) && Objects.equals(this.f29406c, c6693f.f29406c) && Objects.equals(this.f29407d, c6693f.f29407d) && Arrays.equals(this.f29408e, c6693f.f29408e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f29405b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f29406c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f29407d;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f29408e);
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": mimeType=" + this.f29405b + ", filename=" + this.f29406c + ", description=" + this.f29407d;
    }
}
