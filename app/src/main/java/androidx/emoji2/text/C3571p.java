package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import p288f0.C6050a;

/* JADX INFO: renamed from: androidx.emoji2.text.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3571p {

    /* JADX INFO: renamed from: d */
    private static final ThreadLocal f15529d = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    private final int f15530a;

    /* JADX INFO: renamed from: b */
    private final C3569n f15531b;

    /* JADX INFO: renamed from: c */
    private volatile int f15532c = 0;

    C3571p(C3569n c3569n, int i8) {
        this.f15531b = c3569n;
        this.f15530a = i8;
    }

    /* JADX INFO: renamed from: g */
    private C6050a m16950g() {
        ThreadLocal threadLocal = f15529d;
        C6050a c6050a = (C6050a) threadLocal.get();
        if (c6050a == null) {
            c6050a = new C6050a();
            threadLocal.set(c6050a);
        }
        this.f15531b.m16930d().m30533j(c6050a, this.f15530a);
        return c6050a;
    }

    /* JADX INFO: renamed from: a */
    public void m16951a(Canvas canvas, float f9, float f10, Paint paint) {
        Typeface typefaceM16933g = this.f15531b.m16933g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceM16933g);
        canvas.drawText(this.f15531b.m16929c(), this.f15530a * 2, 2, f9, f10, paint);
        paint.setTypeface(typeface);
    }

    /* JADX INFO: renamed from: b */
    public int m16952b(int i8) {
        return m16950g().m30522h(i8);
    }

    /* JADX INFO: renamed from: c */
    public int m16953c() {
        return m16950g().m30523i();
    }

    /* JADX INFO: renamed from: d */
    public int m16954d() {
        return this.f15532c & 3;
    }

    /* JADX INFO: renamed from: e */
    public int m16955e() {
        return m16950g().m30525k();
    }

    /* JADX INFO: renamed from: f */
    public int m16956f() {
        return m16950g().m30526l();
    }

    /* JADX INFO: renamed from: h */
    public short m16957h() {
        return m16950g().m30527m();
    }

    /* JADX INFO: renamed from: i */
    public int m16958i() {
        return m16950g().m30528n();
    }

    /* JADX INFO: renamed from: j */
    public boolean m16959j() {
        return m16950g().m30524j();
    }

    /* JADX INFO: renamed from: k */
    public boolean m16960k() {
        return (this.f15532c & 4) > 0;
    }

    /* JADX INFO: renamed from: l */
    public void m16961l(boolean z8) {
        int iM16954d = m16954d();
        if (z8) {
            this.f15532c = iM16954d | 4;
        } else {
            this.f15532c = iM16954d;
        }
    }

    /* JADX INFO: renamed from: m */
    public void m16962m(boolean z8) {
        int i8 = this.f15532c & 4;
        this.f15532c = z8 ? i8 | 2 : i8 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(m16956f()));
        sb.append(", codepoints:");
        int iM16953c = m16953c();
        for (int i8 = 0; i8 < iM16953c; i8++) {
            sb.append(Integer.toHexString(m16952b(i8)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
