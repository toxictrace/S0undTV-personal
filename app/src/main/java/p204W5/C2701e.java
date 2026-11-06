package p204W5;

import java.util.List;

/* JADX INFO: renamed from: W5.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2701e {

    /* JADX INFO: renamed from: a */
    private final byte[] f11370a;

    /* JADX INFO: renamed from: b */
    private int f11371b;

    /* JADX INFO: renamed from: c */
    private final String f11372c;

    /* JADX INFO: renamed from: d */
    private final List f11373d;

    /* JADX INFO: renamed from: e */
    private final String f11374e;

    /* JADX INFO: renamed from: f */
    private Integer f11375f;

    /* JADX INFO: renamed from: g */
    private Integer f11376g;

    /* JADX INFO: renamed from: h */
    private Object f11377h;

    /* JADX INFO: renamed from: i */
    private final int f11378i;

    /* JADX INFO: renamed from: j */
    private final int f11379j;

    /* JADX INFO: renamed from: k */
    private final int f11380k;

    public C2701e(byte[] bArr, String str, List list, String str2) {
        this(bArr, str, list, str2, -1, -1, 0);
    }

    /* JADX INFO: renamed from: a */
    public List m12724a() {
        return this.f11373d;
    }

    /* JADX INFO: renamed from: b */
    public String m12725b() {
        return this.f11374e;
    }

    /* JADX INFO: renamed from: c */
    public Integer m12726c() {
        return this.f11376g;
    }

    /* JADX INFO: renamed from: d */
    public Integer m12727d() {
        return this.f11375f;
    }

    /* JADX INFO: renamed from: e */
    public int m12728e() {
        return this.f11371b;
    }

    /* JADX INFO: renamed from: f */
    public Object m12729f() {
        return this.f11377h;
    }

    /* JADX INFO: renamed from: g */
    public byte[] m12730g() {
        return this.f11370a;
    }

    /* JADX INFO: renamed from: h */
    public int m12731h() {
        return this.f11378i;
    }

    /* JADX INFO: renamed from: i */
    public int m12732i() {
        return this.f11379j;
    }

    /* JADX INFO: renamed from: j */
    public int m12733j() {
        return this.f11380k;
    }

    /* JADX INFO: renamed from: k */
    public String m12734k() {
        return this.f11372c;
    }

    /* JADX INFO: renamed from: l */
    public boolean m12735l() {
        return this.f11378i >= 0 && this.f11379j >= 0;
    }

    /* JADX INFO: renamed from: m */
    public void m12736m(Integer num) {
        this.f11376g = num;
    }

    /* JADX INFO: renamed from: n */
    public void m12737n(Integer num) {
        this.f11375f = num;
    }

    /* JADX INFO: renamed from: o */
    public void m12738o(int i8) {
        this.f11371b = i8;
    }

    /* JADX INFO: renamed from: p */
    public void m12739p(Object obj) {
        this.f11377h = obj;
    }

    public C2701e(byte[] bArr, String str, List list, String str2, int i8) {
        this(bArr, str, list, str2, -1, -1, i8);
    }

    public C2701e(byte[] bArr, String str, List list, String str2, int i8, int i9, int i10) {
        this.f11370a = bArr;
        this.f11371b = bArr == null ? 0 : bArr.length * 8;
        this.f11372c = str;
        this.f11373d = list;
        this.f11374e = str2;
        this.f11378i = i9;
        this.f11379j = i8;
        this.f11380k = i10;
    }
}
