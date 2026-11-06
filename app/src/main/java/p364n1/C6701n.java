package p364n1;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n1.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6701n extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29425b;

    /* JADX INFO: renamed from: c */
    public final byte[] f29426c;

    public C6701n(String str, byte[] bArr) {
        super("PRIV");
        this.f29425b = str;
        this.f29426c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6701n.class == obj.getClass()) {
            C6701n c6701n = (C6701n) obj;
            if (Objects.equals(this.f29425b, c6701n.f29425b) && Arrays.equals(this.f29426c, c6701n.f29426c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f29425b;
        return ((527 + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f29426c);
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": owner=" + this.f29425b;
    }
}
