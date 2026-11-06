package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.emoji2.text.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3565j extends ReplacementSpan {

    /* JADX INFO: renamed from: o */
    private final C3571p f15500o;

    /* JADX INFO: renamed from: n */
    private final Paint.FontMetricsInt f15499n = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: p */
    private short f15501p = -1;

    /* JADX INFO: renamed from: q */
    private short f15502q = -1;

    /* JADX INFO: renamed from: r */
    private float f15503r = 1.0f;

    AbstractC3565j(C3571p c3571p) {
        AbstractC1770h.m8444h(c3571p, "rasterizer cannot be null");
        this.f15500o = c3571p;
    }

    /* JADX INFO: renamed from: a */
    public final C3571p m16908a() {
        return this.f15500o;
    }

    /* JADX INFO: renamed from: b */
    final int m16909b() {
        return this.f15501p;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i8, int i9, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f15499n);
        Paint.FontMetricsInt fontMetricsInt2 = this.f15499n;
        this.f15503r = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f15500o.m16955e();
        this.f15502q = (short) (this.f15500o.m16955e() * this.f15503r);
        short sM16958i = (short) (this.f15500o.m16958i() * this.f15503r);
        this.f15501p = sM16958i;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f15499n;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sM16958i;
    }
}
