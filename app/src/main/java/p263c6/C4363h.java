package p263c6;

import java.nio.charset.StandardCharsets;
import p141P5.AbstractC1979f;

/* JADX INFO: renamed from: c6.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4363h {

    /* JADX INFO: renamed from: a */
    private final String f20260a;

    /* JADX INFO: renamed from: b */
    private EnumC4368m f20261b;

    /* JADX INFO: renamed from: c */
    private final StringBuilder f20262c;

    /* JADX INFO: renamed from: d */
    int f20263d;

    /* JADX INFO: renamed from: e */
    private int f20264e;

    /* JADX INFO: renamed from: f */
    private C4367l f20265f;

    /* JADX INFO: renamed from: g */
    private int f20266g;

    C4363h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i8 = 0; i8 < length; i8++) {
            char c9 = (char) (bytes[i8] & 255);
            if (c9 == '?' && str.charAt(i8) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb.append(c9);
        }
        this.f20260a = sb.toString();
        this.f20261b = EnumC4368m.FORCE_NONE;
        this.f20262c = new StringBuilder(str.length());
        this.f20264e = -1;
    }

    /* JADX INFO: renamed from: h */
    private int m22835h() {
        return this.f20260a.length() - this.f20266g;
    }

    /* JADX INFO: renamed from: a */
    public int m22836a() {
        return this.f20262c.length();
    }

    /* JADX INFO: renamed from: b */
    public StringBuilder m22837b() {
        return this.f20262c;
    }

    /* JADX INFO: renamed from: c */
    public char m22838c() {
        return this.f20260a.charAt(this.f20263d);
    }

    /* JADX INFO: renamed from: d */
    public String m22839d() {
        return this.f20260a;
    }

    /* JADX INFO: renamed from: e */
    public int m22840e() {
        return this.f20264e;
    }

    /* JADX INFO: renamed from: f */
    public int m22841f() {
        return m22835h() - this.f20263d;
    }

    /* JADX INFO: renamed from: g */
    public C4367l m22842g() {
        return this.f20265f;
    }

    /* JADX INFO: renamed from: i */
    public boolean m22843i() {
        return this.f20263d < m22835h();
    }

    /* JADX INFO: renamed from: j */
    public void m22844j() {
        this.f20264e = -1;
    }

    /* JADX INFO: renamed from: k */
    public void m22845k() {
        this.f20265f = null;
    }

    /* JADX INFO: renamed from: m */
    public void m22847m(int i8) {
        this.f20266g = i8;
    }

    /* JADX INFO: renamed from: n */
    public void m22848n(EnumC4368m enumC4368m) {
        this.f20261b = enumC4368m;
    }

    /* JADX INFO: renamed from: o */
    public void m22849o(int i8) {
        this.f20264e = i8;
    }

    /* JADX INFO: renamed from: p */
    public void m22850p() {
        m22851q(m22836a());
    }

    /* JADX INFO: renamed from: q */
    public void m22851q(int i8) {
        C4367l c4367l = this.f20265f;
        if (c4367l == null || i8 > c4367l.m22926a()) {
            this.f20265f = C4367l.m22925l(i8, this.f20261b, null, null, true);
        }
    }

    /* JADX INFO: renamed from: r */
    public void m22852r(char c9) {
        this.f20262c.append(c9);
    }

    /* JADX INFO: renamed from: s */
    public void m22853s(String str) {
        this.f20262c.append(str);
    }

    /* JADX INFO: renamed from: l */
    public void m22846l(AbstractC1979f abstractC1979f, AbstractC1979f abstractC1979f2) {
    }
}
