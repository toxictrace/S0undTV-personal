package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.emoji2.text.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3570o extends SpannableStringBuilder {

    /* JADX INFO: renamed from: n */
    private final Class f15525n;

    /* JADX INFO: renamed from: o */
    private final List f15526o;

    /* JADX INFO: renamed from: androidx.emoji2.text.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a implements TextWatcher, SpanWatcher {

        /* JADX INFO: renamed from: n */
        final Object f15527n;

        /* JADX INFO: renamed from: o */
        private final AtomicInteger f15528o = new AtomicInteger(0);

        a(Object obj) {
            this.f15527n = obj;
        }

        /* JADX INFO: renamed from: b */
        private boolean m16947b(Object obj) {
            return obj instanceof AbstractC3565j;
        }

        /* JADX INFO: renamed from: a */
        final void m16948a() {
            this.f15528o.incrementAndGet();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ((TextWatcher) this.f15527n).afterTextChanged(editable);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            ((TextWatcher) this.f15527n).beforeTextChanged(charSequence, i8, i9, i10);
        }

        /* JADX INFO: renamed from: c */
        final void m16949c() {
            this.f15528o.decrementAndGet();
        }

        @Override // android.text.SpanWatcher
        public void onSpanAdded(Spannable spannable, Object obj, int i8, int i9) {
            if (this.f15528o.get() <= 0 || !m16947b(obj)) {
                ((SpanWatcher) this.f15527n).onSpanAdded(spannable, obj, i8, i9);
            }
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001e A[PHI: r11
          0x001e: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0013, B:12:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.text.SpanWatcher
        public void onSpanChanged(Spannable spannable, Object obj, int i8, int i9, int i10, int i11) {
            int i12;
            int i13;
            if (this.f15528o.get() <= 0 || !m16947b(obj)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    i12 = i8;
                    i13 = i10;
                } else {
                    if (i8 > i9) {
                        i8 = 0;
                    }
                    if (i10 > i11) {
                        i12 = i8;
                        i13 = 0;
                    } else {
                        i12 = i8;
                        i13 = i10;
                    }
                }
                ((SpanWatcher) this.f15527n).onSpanChanged(spannable, obj, i12, i9, i13, i11);
            }
        }

        @Override // android.text.SpanWatcher
        public void onSpanRemoved(Spannable spannable, Object obj, int i8, int i9) {
            if (this.f15528o.get() <= 0 || !m16947b(obj)) {
                ((SpanWatcher) this.f15527n).onSpanRemoved(spannable, obj, i8, i9);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
            ((TextWatcher) this.f15527n).onTextChanged(charSequence, i8, i9, i10);
        }
    }

    C3570o(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f15526o = new ArrayList();
        AbstractC1770h.m8444h(cls, "watcherClass cannot be null");
        this.f15525n = cls;
    }

    /* JADX INFO: renamed from: b */
    private void m16938b() {
        for (int i8 = 0; i8 < this.f15526o.size(); i8++) {
            ((a) this.f15526o.get(i8)).m16948a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static C3570o m16939c(Class cls, CharSequence charSequence) {
        return new C3570o(cls, charSequence);
    }

    /* JADX INFO: renamed from: e */
    private void m16940e() {
        for (int i8 = 0; i8 < this.f15526o.size(); i8++) {
            ((a) this.f15526o.get(i8)).onTextChanged(this, 0, length(), length());
        }
    }

    /* JADX INFO: renamed from: f */
    private a m16941f(Object obj) {
        for (int i8 = 0; i8 < this.f15526o.size(); i8++) {
            a aVar = (a) this.f15526o.get(i8);
            if (aVar.f15527n == obj) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private boolean m16942g(Class cls) {
        return this.f15525n == cls;
    }

    /* JADX INFO: renamed from: h */
    private boolean m16943h(Object obj) {
        return obj != null && m16942g(obj.getClass());
    }

    /* JADX INFO: renamed from: i */
    private void m16944i() {
        for (int i8 = 0; i8 < this.f15526o.size(); i8++) {
            ((a) this.f15526o.get(i8)).m16949c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16945a() {
        m16938b();
    }

    /* JADX INFO: renamed from: d */
    public void m16946d() {
        m16944i();
        m16940e();
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanEnd(Object obj) {
        a aVarM16941f;
        if (m16943h(obj) && (aVarM16941f = m16941f(obj)) != null) {
            obj = aVarM16941f;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanFlags(Object obj) {
        a aVarM16941f;
        if (m16943h(obj) && (aVarM16941f = m16941f(obj)) != null) {
            obj = aVarM16941f;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int getSpanStart(Object obj) {
        a aVarM16941f;
        if (m16943h(obj) && (aVarM16941f = m16941f(obj)) != null) {
            obj = aVarM16941f;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public Object[] getSpans(int i8, int i9, Class cls) {
        if (!m16942g(cls)) {
            return super.getSpans(i8, i9, cls);
        }
        a[] aVarArr = (a[]) super.getSpans(i8, i9, a.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, aVarArr.length);
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            objArr[i10] = aVarArr[i10].f15527n;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public int nextSpanTransition(int i8, int i9, Class cls) {
        if (cls == null || m16942g(cls)) {
            cls = a.class;
        }
        return super.nextSpanTransition(i8, i9, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void removeSpan(Object obj) {
        a aVarM16941f;
        if (m16943h(obj)) {
            aVarM16941f = m16941f(obj);
            if (aVarM16941f != null) {
                obj = aVarM16941f;
            }
        } else {
            aVarM16941f = null;
        }
        super.removeSpan(obj);
        if (aVarM16941f != null) {
            this.f15526o.remove(aVarM16941f);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public void setSpan(Object obj, int i8, int i9, int i10) {
        if (m16943h(obj)) {
            a aVar = new a(obj);
            this.f15526o.add(aVar);
            obj = aVar;
        }
        super.setSpan(obj, i8, i9, i10);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public CharSequence subSequence(int i8, int i9) {
        return new C3570o(this.f15525n, this, i8, i9);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder delete(int i8, int i9) {
        super.delete(i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i8, CharSequence charSequence) {
        super.insert(i8, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i8, int i9, CharSequence charSequence) {
        m16938b();
        super.replace(i8, i9, charSequence);
        m16944i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder insert(int i8, CharSequence charSequence, int i9, int i10) {
        super.insert(i8, charSequence, i9, i10);
        return this;
    }

    C3570o(Class cls, CharSequence charSequence, int i8, int i9) {
        super(charSequence, i8, i9);
        this.f15526o = new ArrayList();
        AbstractC1770h.m8444h(cls, "watcherClass cannot be null");
        this.f15525n = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public SpannableStringBuilder replace(int i8, int i9, CharSequence charSequence, int i10, int i11) {
        m16938b();
        super.replace(i8, i9, charSequence, i10, i11);
        m16944i();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(char c9) {
        super.append(c9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public SpannableStringBuilder append(CharSequence charSequence, int i8, int i9) {
        super.append(charSequence, i8, i9);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public SpannableStringBuilder append(CharSequence charSequence, Object obj, int i8) {
        super.append(charSequence, obj, i8);
        return this;
    }
}
