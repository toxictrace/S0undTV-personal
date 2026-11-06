package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: androidx.emoji2.text.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3564i {

    /* JADX INFO: renamed from: a */
    private final C3561f.j f15483a;

    /* JADX INFO: renamed from: b */
    private final C3569n f15484b;

    /* JADX INFO: renamed from: c */
    private C3561f.e f15485c;

    /* JADX INFO: renamed from: d */
    private final boolean f15486d;

    /* JADX INFO: renamed from: e */
    private final int[] f15487e;

    /* JADX INFO: renamed from: androidx.emoji2.text.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        /* JADX INFO: renamed from: a */
        static int m16894a(CharSequence charSequence, int i8, int i9) {
            int length = charSequence.length();
            if (i8 < 0 || length < i8 || i9 < 0) {
                return -1;
            }
            while (true) {
                boolean z8 = false;
                while (i9 != 0) {
                    i8--;
                    if (i8 < 0) {
                        return z8 ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i8);
                    if (z8) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i9--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i9--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z8 = true;
                    }
                }
                return i8;
            }
        }

        /* JADX INFO: renamed from: b */
        static int m16895b(CharSequence charSequence, int i8, int i9) {
            int length = charSequence.length();
            if (i8 < 0 || length < i8 || i9 < 0) {
                return -1;
            }
            while (true) {
                boolean z8 = false;
                while (i9 != 0) {
                    if (i8 >= length) {
                        if (z8) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i8);
                    if (z8) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i9--;
                        i8++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i9--;
                        i8++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i8++;
                        z8 = true;
                    }
                }
                return i8;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class b implements c {

        /* JADX INFO: renamed from: a */
        public C3575t f15488a;

        /* JADX INFO: renamed from: b */
        private final C3561f.j f15489b;

        b(C3575t c3575t, C3561f.j jVar) {
            this.f15488a = c3575t;
            this.f15489b = jVar;
        }

        @Override // androidx.emoji2.text.C3564i.c
        /* JADX INFO: renamed from: b */
        public boolean mo16897b(CharSequence charSequence, int i8, int i9, C3571p c3571p) {
            if (c3571p.m16960k()) {
                return true;
            }
            if (this.f15488a == null) {
                this.f15488a = new C3575t(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f15488a.setSpan(this.f15489b.mo16881a(c3571p), i8, i9, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C3564i.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public C3575t mo16896a() {
            return this.f15488a;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.i$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface c {
        /* JADX INFO: renamed from: a */
        Object mo16896a();

        /* JADX INFO: renamed from: b */
        boolean mo16897b(CharSequence charSequence, int i8, int i9, C3571p c3571p);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.i$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class e {

        /* JADX INFO: renamed from: a */
        private int f15491a = 1;

        /* JADX INFO: renamed from: b */
        private final C3569n.a f15492b;

        /* JADX INFO: renamed from: c */
        private C3569n.a f15493c;

        /* JADX INFO: renamed from: d */
        private C3569n.a f15494d;

        /* JADX INFO: renamed from: e */
        private int f15495e;

        /* JADX INFO: renamed from: f */
        private int f15496f;

        /* JADX INFO: renamed from: g */
        private final boolean f15497g;

        /* JADX INFO: renamed from: h */
        private final int[] f15498h;

        e(C3569n.a aVar, boolean z8, int[] iArr) {
            this.f15492b = aVar;
            this.f15493c = aVar;
            this.f15497g = z8;
            this.f15498h = iArr;
        }

        /* JADX INFO: renamed from: d */
        private static boolean m16900d(int i8) {
            return i8 == 65039;
        }

        /* JADX INFO: renamed from: f */
        private static boolean m16901f(int i8) {
            return i8 == 65038;
        }

        /* JADX INFO: renamed from: g */
        private int m16902g() {
            this.f15491a = 1;
            this.f15493c = this.f15492b;
            this.f15496f = 0;
            return 1;
        }

        /* JADX INFO: renamed from: h */
        private boolean m16903h() {
            if (this.f15493c.m16936b().m16959j() || m16900d(this.f15495e)) {
                return true;
            }
            if (this.f15497g) {
                if (this.f15498h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f15498h, this.f15493c.m16936b().m16952b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: a */
        int m16904a(int i8) {
            C3569n.a aVarM16935a = this.f15493c.m16935a(i8);
            int iM16902g = 2;
            if (this.f15491a != 2) {
                if (aVarM16935a == null) {
                    iM16902g = m16902g();
                } else {
                    this.f15491a = 2;
                    this.f15493c = aVarM16935a;
                    this.f15496f = 1;
                }
            } else if (aVarM16935a != null) {
                this.f15493c = aVarM16935a;
                this.f15496f++;
            } else if (m16901f(i8)) {
                iM16902g = m16902g();
            } else if (!m16900d(i8)) {
                if (this.f15493c.m16936b() != null) {
                    iM16902g = 3;
                    if (this.f15496f != 1 || m16903h()) {
                        this.f15494d = this.f15493c;
                        m16902g();
                    } else {
                        iM16902g = m16902g();
                    }
                } else {
                    iM16902g = m16902g();
                }
            }
            this.f15495e = i8;
            return iM16902g;
        }

        /* JADX INFO: renamed from: b */
        C3571p m16905b() {
            return this.f15493c.m16936b();
        }

        /* JADX INFO: renamed from: c */
        C3571p m16906c() {
            return this.f15494d.m16936b();
        }

        /* JADX INFO: renamed from: e */
        boolean m16907e() {
            if (this.f15491a != 2 || this.f15493c.m16936b() == null) {
                return false;
            }
            return this.f15496f > 1 || m16903h();
        }
    }

    C3564i(C3569n c3569n, C3561f.j jVar, C3561f.e eVar, boolean z8, int[] iArr, Set set) {
        this.f15483a = jVar;
        this.f15484b = c3569n;
        this.f15485c = eVar;
        this.f15486d = z8;
        this.f15487e = iArr;
        m16891g(set);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m16885a(Editable editable, KeyEvent keyEvent, boolean z8) {
        AbstractC3565j[] abstractC3565jArr;
        if (m16890f(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!m16889e(selectionStart, selectionEnd) && (abstractC3565jArr = (AbstractC3565j[]) editable.getSpans(selectionStart, selectionEnd, AbstractC3565j.class)) != null && abstractC3565jArr.length > 0) {
            for (AbstractC3565j abstractC3565j : abstractC3565jArr) {
                int spanStart = editable.getSpanStart(abstractC3565j);
                int spanEnd = editable.getSpanEnd(abstractC3565j);
                if ((z8 && spanStart == selectionStart) || ((!z8 && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    static boolean m16886b(InputConnection inputConnection, Editable editable, int i8, int i9, boolean z8) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i8 >= 0 && i9 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (m16889e(selectionStart, selectionEnd)) {
                return false;
            }
            if (z8) {
                iMax = a.m16894a(editable, selectionStart, Math.max(i8, 0));
                iMin = a.m16895b(editable, selectionEnd, Math.max(i9, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i8, 0);
                iMin = Math.min(selectionEnd + i9, editable.length());
            }
            AbstractC3565j[] abstractC3565jArr = (AbstractC3565j[]) editable.getSpans(iMax, iMin, AbstractC3565j.class);
            if (abstractC3565jArr != null && abstractC3565jArr.length > 0) {
                for (AbstractC3565j abstractC3565j : abstractC3565jArr) {
                    int spanStart = editable.getSpanStart(abstractC3565j);
                    int spanEnd = editable.getSpanEnd(abstractC3565j);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    static boolean m16887c(Editable editable, int i8, KeyEvent keyEvent) {
        boolean zM16885a;
        if (i8 != 67) {
            zM16885a = i8 != 112 ? false : m16885a(editable, keyEvent, true);
        } else {
            zM16885a = m16885a(editable, keyEvent, false);
        }
        if (!zM16885a) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    /* JADX INFO: renamed from: d */
    private boolean m16888d(CharSequence charSequence, int i8, int i9, C3571p c3571p) {
        if (c3571p.m16954d() == 0) {
            c3571p.m16962m(this.f15485c.mo16852a(charSequence, i8, i9, c3571p.m16957h()));
        }
        return c3571p.m16954d() == 2;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m16889e(int i8, int i9) {
        return i8 == -1 || i9 == -1 || i8 != i9;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m16890f(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    /* JADX INFO: renamed from: g */
    private void m16891g(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m16892i(str, 0, str.length(), 1, true, new d(str));
        }
    }

    /* JADX INFO: renamed from: i */
    private Object m16892i(CharSequence charSequence, int i8, int i9, int i10, boolean z8, c cVar) {
        int iCharCount;
        e eVar = new e(this.f15484b.m16932f(), this.f15486d, this.f15487e);
        int i11 = 0;
        boolean zMo16897b = true;
        int iCodePointAt = Character.codePointAt(charSequence, i8);
        loop0: while (true) {
            iCharCount = i8;
            while (true) {
                if (i8 >= i9 || i11 >= i10 || !zMo16897b) {
                    break loop0;
                }
                int iM16904a = eVar.m16904a(iCodePointAt);
                if (iM16904a == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i9) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i8 = iCharCount;
                } else if (iM16904a == 2) {
                    i8 += Character.charCount(iCodePointAt);
                    if (i8 < i9) {
                        iCodePointAt = Character.codePointAt(charSequence, i8);
                    }
                } else if (iM16904a != 3) {
                }
            }
            if (z8 || !m16888d(charSequence, iCharCount, i8, eVar.m16906c())) {
                zMo16897b = cVar.mo16897b(charSequence, iCharCount, i8, eVar.m16906c());
                i11++;
            }
        }
        if (eVar.m16907e() && i11 < i10 && zMo16897b && (z8 || !m16888d(charSequence, iCharCount, i8, eVar.m16905b()))) {
            cVar.mo16897b(charSequence, iCharCount, i8, eVar.m16905b());
        }
        return cVar.mo16896a();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004b A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:7:0x000e, B:10:0x0013, B:12:0x0017, B:14:0x0024, B:22:0x003c, B:24:0x0044, B:26:0x0047, B:28:0x004b, B:30:0x0057, B:31:0x005a, B:41:0x0078), top: B:70:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: h */
    CharSequence m16893h(CharSequence charSequence, int i8, int i9, int i10, boolean z8) throws Throwable {
        C3575t c3575t;
        CharSequence charSequence2;
        Throwable th;
        int i11;
        int i12;
        C3570o c3570o;
        AbstractC3565j[] abstractC3565jArr;
        int i13;
        int spanStart;
        boolean z9 = charSequence instanceof C3570o;
        if (z9) {
            ((C3570o) charSequence).m16945a();
        }
        if (z9) {
            c3575t = new C3575t((Spannable) charSequence);
            if (c3575t != null) {
                for (AbstractC3565j abstractC3565j : abstractC3565jArr) {
                    spanStart = c3575t.getSpanStart(abstractC3565j);
                    int spanEnd = c3575t.getSpanEnd(abstractC3565j);
                    if (spanStart != i9) {
                        c3575t.removeSpan(abstractC3565j);
                    }
                    i8 = Math.min(spanStart, i8);
                    i9 = Math.max(spanEnd, i9);
                }
            }
            i11 = i8;
            i12 = i9;
            if (i11 == i12) {
                charSequence2 = charSequence;
                if (!z9) {
                    return charSequence2;
                }
                c3570o = (C3570o) charSequence2;
                c3570o.m16946d();
            } else {
                charSequence2 = charSequence;
                if (!z9) {
                    return charSequence2;
                }
                c3570o = (C3570o) charSequence2;
                c3570o.m16946d();
            }
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    c3575t = new C3575t((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z9) {
                        throw th;
                    }
                    ((C3570o) charSequence2).m16946d();
                    throw th;
                }
            } else {
                c3575t = (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i8 + (-1), i9 + 1, AbstractC3565j.class) > i9) ? null : new C3575t(charSequence);
            }
            if (c3575t != null && (abstractC3565jArr = (AbstractC3565j[]) c3575t.getSpans(i8, i9, AbstractC3565j.class)) != null && abstractC3565jArr.length > 0) {
                while (i13 < r5) {
                    spanStart = c3575t.getSpanStart(abstractC3565j);
                    int spanEnd2 = c3575t.getSpanEnd(abstractC3565j);
                    if (spanStart != i9) {
                        c3575t.removeSpan(abstractC3565j);
                    }
                    i8 = Math.min(spanStart, i8);
                    i9 = Math.max(spanEnd2, i9);
                }
            }
            i11 = i8;
            i12 = i9;
            if (i11 == i12 && i11 < charSequence.length()) {
                if (i10 != Integer.MAX_VALUE && c3575t != null) {
                    i10 -= ((AbstractC3565j[]) c3575t.getSpans(0, c3575t.length(), AbstractC3565j.class)).length;
                }
                charSequence2 = charSequence;
                try {
                    C3575t c3575t2 = (C3575t) m16892i(charSequence2, i11, i12, i10, z8, new b(c3575t, this.f15483a));
                    if (c3575t2 == null) {
                        if (z9) {
                            c3570o = (C3570o) charSequence2;
                        }
                        return charSequence2;
                    }
                    Spannable spannableM16970b = c3575t2.m16970b();
                    if (z9) {
                        ((C3570o) charSequence2).m16946d();
                    }
                    return spannableM16970b;
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z9) {
                        throw th;
                    }
                    ((C3570o) charSequence2).m16946d();
                    throw th;
                }
            }
            charSequence2 = charSequence;
            if (!z9) {
                return charSequence2;
            }
            c3570o = (C3570o) charSequence2;
            c3570o.m16946d();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z9) {
            throw th;
        }
        ((C3570o) charSequence2).m16946d();
        throw th;
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.i$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class d implements c {

        /* JADX INFO: renamed from: a */
        private final String f15490a;

        d(String str) {
            this.f15490a = str;
        }

        @Override // androidx.emoji2.text.C3564i.c
        /* JADX INFO: renamed from: b */
        public boolean mo16897b(CharSequence charSequence, int i8, int i9, C3571p c3571p) {
            if (!TextUtils.equals(charSequence.subSequence(i8, i9), this.f15490a)) {
                return true;
            }
            c3571p.m16961l(true);
            return false;
        }

        @Override // androidx.emoji2.text.C3564i.c
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public d mo16896a() {
            return this;
        }
    }
}
