package p364n1;

import java.util.Arrays;

/* JADX INFO: renamed from: n1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6689b extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final byte[] f29389b;

    public C6689b(String str, byte[] bArr) {
        super(str);
        this.f29389b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6689b.class == obj.getClass()) {
            C6689b c6689b = (C6689b) obj;
            if (this.f29415a.equals(c6689b.f29415a) && Arrays.equals(this.f29389b, c6689b.f29389b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.f29415a.hashCode()) * 31) + Arrays.hashCode(this.f29389b);
    }
}
