package androidx.leanback.widget.picker;

/* JADX INFO: renamed from: androidx.leanback.widget.picker.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3754b {

    /* JADX INFO: renamed from: a */
    private int f17028a;

    /* JADX INFO: renamed from: b */
    private int f17029b;

    /* JADX INFO: renamed from: c */
    private int f17030c;

    /* JADX INFO: renamed from: d */
    private CharSequence[] f17031d;

    /* JADX INFO: renamed from: e */
    private String f17032e;

    /* JADX INFO: renamed from: a */
    public int m18699a() {
        return (this.f17030c - this.f17029b) + 1;
    }

    /* JADX INFO: renamed from: b */
    public int m18700b() {
        return this.f17028a;
    }

    /* JADX INFO: renamed from: c */
    public CharSequence m18701c(int i8) {
        CharSequence[] charSequenceArr = this.f17031d;
        return charSequenceArr == null ? String.format(this.f17032e, Integer.valueOf(i8)) : charSequenceArr[i8];
    }

    /* JADX INFO: renamed from: d */
    public int m18702d() {
        return this.f17030c;
    }

    /* JADX INFO: renamed from: e */
    public int m18703e() {
        return this.f17029b;
    }

    /* JADX INFO: renamed from: f */
    public void m18704f(int i8) {
        this.f17028a = i8;
    }

    /* JADX INFO: renamed from: g */
    public void m18705g(String str) {
        this.f17032e = str;
    }

    /* JADX INFO: renamed from: h */
    public void m18706h(int i8) {
        this.f17030c = i8;
    }

    /* JADX INFO: renamed from: i */
    public void m18707i(int i8) {
        this.f17029b = i8;
    }

    /* JADX INFO: renamed from: j */
    public void m18708j(CharSequence[] charSequenceArr) {
        this.f17031d = charSequenceArr;
    }
}
