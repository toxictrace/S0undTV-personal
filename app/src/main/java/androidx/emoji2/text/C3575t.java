package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: renamed from: androidx.emoji2.text.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C3575t implements Spannable {

    /* JADX INFO: renamed from: n */
    private boolean f15535n = false;

    /* JADX INFO: renamed from: o */
    private Spannable f15536o;

    /* JADX INFO: renamed from: androidx.emoji2.text.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static IntStream m16971a(CharSequence charSequence) {
            return charSequence.chars();
        }

        /* JADX INFO: renamed from: b */
        static IntStream m16972b(CharSequence charSequence) {
            return charSequence.codePoints();
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        b() {
        }

        /* JADX INFO: renamed from: a */
        boolean mo16973a(CharSequence charSequence) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.t$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c extends b {
        c() {
        }

        @Override // androidx.emoji2.text.C3575t.b
        /* JADX INFO: renamed from: a */
        boolean mo16973a(CharSequence charSequence) {
            return AbstractC3576u.m16974a(charSequence);
        }
    }

    C3575t(Spannable spannable) {
        this.f15536o = spannable;
    }

    /* JADX INFO: renamed from: a */
    private void m16968a() {
        Spannable spannable = this.f15536o;
        if (!this.f15535n && m16969c().mo16973a(spannable)) {
            this.f15536o = new SpannableString(spannable);
        }
        this.f15535n = true;
    }

    /* JADX INFO: renamed from: c */
    static b m16969c() {
        return Build.VERSION.SDK_INT < 28 ? new b() : new c();
    }

    /* JADX INFO: renamed from: b */
    Spannable m16970b() {
        return this.f15536o;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i8) {
        return this.f15536o.charAt(i8);
    }

    @Override // java.lang.CharSequence
    public IntStream chars() {
        return a.m16971a(this.f15536o);
    }

    @Override // java.lang.CharSequence
    public IntStream codePoints() {
        return a.m16972b(this.f15536o);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f15536o.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f15536o.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f15536o.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public Object[] getSpans(int i8, int i9, Class cls) {
        return this.f15536o.getSpans(i8, i9, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f15536o.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i8, int i9, Class cls) {
        return this.f15536o.nextSpanTransition(i8, i9, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        m16968a();
        this.f15536o.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i8, int i9, int i10) {
        m16968a();
        this.f15536o.setSpan(obj, i8, i9, i10);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i8, int i9) {
        return this.f15536o.subSequence(i8, i9);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f15536o.toString();
    }

    C3575t(CharSequence charSequence) {
        this.f15536o = new SpannableString(charSequence);
    }
}
