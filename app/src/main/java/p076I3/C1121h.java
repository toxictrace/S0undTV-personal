package p076I3;

import java.util.Arrays;
import p058G3.C0702b;

/* JADX INFO: renamed from: I3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1121h {

    /* JADX INFO: renamed from: a */
    private final C0702b f4497a;

    /* JADX INFO: renamed from: b */
    private final byte[] f4498b;

    public C1121h(C0702b c0702b, byte[] bArr) {
        if (c0702b == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f4497a = c0702b;
        this.f4498b = bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m5045a() {
        return this.f4498b;
    }

    /* JADX INFO: renamed from: b */
    public C0702b m5046b() {
        return this.f4497a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1121h)) {
            return false;
        }
        C1121h c1121h = (C1121h) obj;
        if (this.f4497a.equals(c1121h.f4497a)) {
            return Arrays.equals(this.f4498b, c1121h.f4498b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f4497a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f4498b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f4497a + ", bytes=[...]}";
    }
}
