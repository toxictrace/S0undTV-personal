package p364n1;

import java.util.Arrays;
import java.util.Objects;
import p463y0.C7845C;

/* JADX INFO: renamed from: n1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6688a extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29385b;

    /* JADX INFO: renamed from: c */
    public final String f29386c;

    /* JADX INFO: renamed from: d */
    public final int f29387d;

    /* JADX INFO: renamed from: e */
    public final byte[] f29388e;

    public C6688a(String str, String str2, int i8, byte[] bArr) {
        super("APIC");
        this.f29385b = str;
        this.f29386c = str2;
        this.f29387d = i8;
        this.f29388e = bArr;
    }

    @Override // p364n1.AbstractC6697j, p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public void mo864b(C7845C.b bVar) {
        bVar.m36699N(this.f29388e, this.f29387d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6688a.class == obj.getClass()) {
            C6688a c6688a = (C6688a) obj;
            if (this.f29387d == c6688a.f29387d && Objects.equals(this.f29385b, c6688a.f29385b) && Objects.equals(this.f29386c, c6688a.f29386c) && Arrays.equals(this.f29388e, c6688a.f29388e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = (527 + this.f29387d) * 31;
        String str = this.f29385b;
        int iHashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f29386c;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f29388e);
    }

    @Override // p364n1.AbstractC6697j
    public String toString() {
        return this.f29415a + ": mimeType=" + this.f29385b + ", description=" + this.f29386c;
    }
}
