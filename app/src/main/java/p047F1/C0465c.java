package p047F1;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p086J4.AbstractC1303c;

/* JADX INFO: renamed from: F1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0465c {

    /* JADX INFO: renamed from: f */
    private int f1880f;

    /* JADX INFO: renamed from: h */
    private int f1882h;

    /* JADX INFO: renamed from: o */
    private float f1889o;

    /* JADX INFO: renamed from: a */
    private String f1875a = "";

    /* JADX INFO: renamed from: b */
    private String f1876b = "";

    /* JADX INFO: renamed from: c */
    private Set f1877c = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: d */
    private String f1878d = "";

    /* JADX INFO: renamed from: e */
    private String f1879e = null;

    /* JADX INFO: renamed from: g */
    private boolean f1881g = false;

    /* JADX INFO: renamed from: i */
    private boolean f1883i = false;

    /* JADX INFO: renamed from: j */
    private int f1884j = -1;

    /* JADX INFO: renamed from: k */
    private int f1885k = -1;

    /* JADX INFO: renamed from: l */
    private int f1886l = -1;

    /* JADX INFO: renamed from: m */
    private int f1887m = -1;

    /* JADX INFO: renamed from: n */
    private int f1888n = -1;

    /* JADX INFO: renamed from: p */
    private int f1890p = -1;

    /* JADX INFO: renamed from: q */
    private boolean f1891q = false;

    /* JADX INFO: renamed from: B */
    private static int m2174B(int i8, String str, String str2, int i9) {
        if (str.isEmpty() || i8 == -1) {
            return i8;
        }
        if (str.equals(str2)) {
            return i8 + i9;
        }
        return -1;
    }

    /* JADX INFO: renamed from: A */
    public C0465c m2175A(boolean z8) {
        this.f1885k = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public int m2176a() {
        if (this.f1883i) {
            return this.f1882h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    /* JADX INFO: renamed from: b */
    public boolean m2177b() {
        return this.f1891q;
    }

    /* JADX INFO: renamed from: c */
    public int m2178c() {
        if (this.f1881g) {
            return this.f1880f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    /* JADX INFO: renamed from: d */
    public String m2179d() {
        return this.f1879e;
    }

    /* JADX INFO: renamed from: e */
    public float m2180e() {
        return this.f1889o;
    }

    /* JADX INFO: renamed from: f */
    public int m2181f() {
        return this.f1888n;
    }

    /* JADX INFO: renamed from: g */
    public int m2182g() {
        return this.f1890p;
    }

    /* JADX INFO: renamed from: h */
    public int m2183h(String str, String str2, Set set, String str3) {
        if (this.f1875a.isEmpty() && this.f1876b.isEmpty() && this.f1877c.isEmpty() && this.f1878d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int iM2174B = m2174B(m2174B(m2174B(0, this.f1875a, str, 1073741824), this.f1876b, str2, 2), this.f1878d, str3, 4);
        if (iM2174B == -1 || !set.containsAll(this.f1877c)) {
            return 0;
        }
        return iM2174B + (this.f1877c.size() * 4);
    }

    /* JADX INFO: renamed from: i */
    public int m2184i() {
        int i8 = this.f1886l;
        if (i8 == -1 && this.f1887m == -1) {
            return -1;
        }
        return (i8 == 1 ? 1 : 0) | (this.f1887m == 1 ? 2 : 0);
    }

    /* JADX INFO: renamed from: j */
    public boolean m2185j() {
        return this.f1883i;
    }

    /* JADX INFO: renamed from: k */
    public boolean m2186k() {
        return this.f1881g;
    }

    /* JADX INFO: renamed from: l */
    public boolean m2187l() {
        return this.f1884j == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m2188m() {
        return this.f1885k == 1;
    }

    /* JADX INFO: renamed from: n */
    public C0465c m2189n(int i8) {
        this.f1882h = i8;
        this.f1883i = true;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public C0465c m2190o(boolean z8) {
        this.f1886l = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C0465c m2191p(boolean z8) {
        this.f1891q = z8;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C0465c m2192q(int i8) {
        this.f1880f = i8;
        this.f1881g = true;
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C0465c m2193r(String str) {
        this.f1879e = str == null ? null : AbstractC1303c.m5596f(str);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C0465c m2194s(float f9) {
        this.f1889o = f9;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C0465c m2195t(int i8) {
        this.f1888n = i8;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public C0465c m2196u(boolean z8) {
        this.f1887m = z8 ? 1 : 0;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public C0465c m2197v(int i8) {
        this.f1890p = i8;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public void m2198w(String[] strArr) {
        this.f1877c = new HashSet(Arrays.asList(strArr));
    }

    /* JADX INFO: renamed from: x */
    public void m2199x(String str) {
        this.f1875a = str;
    }

    /* JADX INFO: renamed from: y */
    public void m2200y(String str) {
        this.f1876b = str;
    }

    /* JADX INFO: renamed from: z */
    public void m2201z(String str) {
        this.f1878d = str;
    }
}
