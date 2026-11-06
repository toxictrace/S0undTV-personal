package p141P5;

import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: renamed from: P5.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1990q {

    /* JADX INFO: renamed from: a */
    private final String f8481a;

    /* JADX INFO: renamed from: b */
    private final byte[] f8482b;

    /* JADX INFO: renamed from: c */
    private final int f8483c;

    /* JADX INFO: renamed from: d */
    private C1992s[] f8484d;

    /* JADX INFO: renamed from: e */
    private final EnumC1974a f8485e;

    /* JADX INFO: renamed from: f */
    private Map f8486f;

    /* JADX INFO: renamed from: g */
    private final long f8487g;

    public C1990q(String str, byte[] bArr, C1992s[] c1992sArr, EnumC1974a enumC1974a) {
        this(str, bArr, c1992sArr, enumC1974a, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public void m9438a(C1992s[] c1992sArr) {
        C1992s[] c1992sArr2 = this.f8484d;
        if (c1992sArr2 == null) {
            this.f8484d = c1992sArr;
            return;
        }
        if (c1992sArr == null || c1992sArr.length <= 0) {
            return;
        }
        C1992s[] c1992sArr3 = new C1992s[c1992sArr2.length + c1992sArr.length];
        System.arraycopy(c1992sArr2, 0, c1992sArr3, 0, c1992sArr2.length);
        System.arraycopy(c1992sArr, 0, c1992sArr3, c1992sArr2.length, c1992sArr.length);
        this.f8484d = c1992sArr3;
    }

    /* JADX INFO: renamed from: b */
    public EnumC1974a m9439b() {
        return this.f8485e;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m9440c() {
        return this.f8482b;
    }

    /* JADX INFO: renamed from: d */
    public Map m9441d() {
        return this.f8486f;
    }

    /* JADX INFO: renamed from: e */
    public C1992s[] m9442e() {
        return this.f8484d;
    }

    /* JADX INFO: renamed from: f */
    public String m9443f() {
        return this.f8481a;
    }

    /* JADX INFO: renamed from: g */
    public void m9444g(Map map) {
        if (map != null) {
            Map map2 = this.f8486f;
            if (map2 == null) {
                this.f8486f = map;
            } else {
                map2.putAll(map);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public void m9445h(EnumC1991r enumC1991r, Object obj) {
        if (this.f8486f == null) {
            this.f8486f = new EnumMap(EnumC1991r.class);
        }
        this.f8486f.put(enumC1991r, obj);
    }

    public String toString() {
        return this.f8481a;
    }

    public C1990q(String str, byte[] bArr, C1992s[] c1992sArr, EnumC1974a enumC1974a, long j8) {
        this(str, bArr, bArr == null ? 0 : bArr.length * 8, c1992sArr, enumC1974a, j8);
    }

    public C1990q(String str, byte[] bArr, int i8, C1992s[] c1992sArr, EnumC1974a enumC1974a, long j8) {
        this.f8481a = str;
        this.f8482b = bArr;
        this.f8483c = i8;
        this.f8484d = c1992sArr;
        this.f8485e = enumC1974a;
        this.f8486f = null;
        this.f8487g = j8;
    }
}
