package p364n1;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n1.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6691d extends AbstractC6697j {

    /* JADX INFO: renamed from: b */
    public final String f29397b;

    /* JADX INFO: renamed from: c */
    public final boolean f29398c;

    /* JADX INFO: renamed from: d */
    public final boolean f29399d;

    /* JADX INFO: renamed from: e */
    public final String[] f29400e;

    /* JADX INFO: renamed from: f */
    private final AbstractC6697j[] f29401f;

    public C6691d(String str, boolean z8, boolean z9, String[] strArr, AbstractC6697j[] abstractC6697jArr) {
        super("CTOC");
        this.f29397b = str;
        this.f29398c = z8;
        this.f29399d = z9;
        this.f29400e = strArr;
        this.f29401f = abstractC6697jArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6691d.class == obj.getClass()) {
            C6691d c6691d = (C6691d) obj;
            if (this.f29398c == c6691d.f29398c && this.f29399d == c6691d.f29399d && Objects.equals(this.f29397b, c6691d.f29397b) && Arrays.equals(this.f29400e, c6691d.f29400e) && Arrays.equals(this.f29401f, c6691d.f29401f)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = (((527 + (this.f29398c ? 1 : 0)) * 31) + (this.f29399d ? 1 : 0)) * 31;
        String str = this.f29397b;
        return i8 + (str != null ? str.hashCode() : 0);
    }
}
