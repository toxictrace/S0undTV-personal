package androidx.emoji2.text;

import android.text.TextPaint;
import p054G.AbstractC0579e;

/* JADX INFO: renamed from: androidx.emoji2.text.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3560e implements C3561f.e {

    /* JADX INFO: renamed from: b */
    private static final ThreadLocal f15444b = new ThreadLocal();

    /* JADX INFO: renamed from: a */
    private final TextPaint f15445a;

    C3560e() {
        TextPaint textPaint = new TextPaint();
        this.f15445a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    /* JADX INFO: renamed from: b */
    private static StringBuilder m16851b() {
        ThreadLocal threadLocal = f15444b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.C3561f.e
    /* JADX INFO: renamed from: a */
    public boolean mo16852a(CharSequence charSequence, int i8, int i9, int i10) {
        StringBuilder sbM16851b = m16851b();
        sbM16851b.setLength(0);
        while (i8 < i9) {
            sbM16851b.append(charSequence.charAt(i8));
            i8++;
        }
        return AbstractC0579e.m2725a(this.f15445a, sbM16851b.toString());
    }
}
