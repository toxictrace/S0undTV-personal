package p298g0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.Spanned;
import android.widget.TextView;
import androidx.emoji2.text.C3561f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: g0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6164d implements InputFilter {

    /* JADX INFO: renamed from: a */
    private final TextView f27719a;

    /* JADX INFO: renamed from: b */
    private C3561f.f f27720b;

    /* JADX INFO: renamed from: g0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends C3561f.f {

        /* JADX INFO: renamed from: a */
        private final Reference f27721a;

        /* JADX INFO: renamed from: b */
        private final Reference f27722b;

        a(TextView textView, C6164d c6164d) {
            this.f27721a = new WeakReference(textView);
            this.f27722b = new WeakReference(c6164d);
        }

        /* JADX INFO: renamed from: c */
        private boolean m30772c(TextView textView, InputFilter inputFilter) {
            InputFilter[] filters;
            if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
                return false;
            }
            for (InputFilter inputFilter2 : filters) {
                if (inputFilter2 == inputFilter) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.emoji2.text.C3561f.f
        /* JADX INFO: renamed from: b */
        public void mo15245b() {
            CharSequence text;
            CharSequence charSequenceM16868p;
            super.mo15245b();
            TextView textView = (TextView) this.f27721a.get();
            if (m30772c(textView, (InputFilter) this.f27722b.get()) && textView.isAttachedToWindow() && text != (charSequenceM16868p = C3561f.m16855c().m16868p((text = textView.getText())))) {
                int selectionStart = Selection.getSelectionStart(charSequenceM16868p);
                int selectionEnd = Selection.getSelectionEnd(charSequenceM16868p);
                textView.setText(charSequenceM16868p);
                if (charSequenceM16868p instanceof Spannable) {
                    C6164d.m30771b((Spannable) charSequenceM16868p, selectionStart, selectionEnd);
                }
            }
        }
    }

    C6164d(TextView textView) {
        this.f27719a = textView;
    }

    /* JADX INFO: renamed from: a */
    private C3561f.f m30770a() {
        if (this.f27720b == null) {
            this.f27720b = new a(this.f27719a, this);
        }
        return this.f27720b;
    }

    /* JADX INFO: renamed from: b */
    static void m30771b(Spannable spannable, int i8, int i9) {
        if (i8 >= 0 && i9 >= 0) {
            Selection.setSelection(spannable, i8, i9);
        } else if (i8 >= 0) {
            Selection.setSelection(spannable, i8);
        } else if (i9 >= 0) {
            Selection.setSelection(spannable, i9);
        }
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i8, int i9, Spanned spanned, int i10, int i11) {
        if (this.f27719a.isInEditMode()) {
            return charSequence;
        }
        int iM16863e = C3561f.m16855c().m16863e();
        if (iM16863e != 0) {
            if (iM16863e == 1) {
                if ((i11 == 0 && i10 == 0 && spanned.length() == 0 && charSequence == this.f27719a.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i8 != 0 || i9 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i8, i9);
                }
                return C3561f.m16855c().m16869q(charSequence, 0, charSequence.length());
            }
            if (iM16863e != 3) {
                return charSequence;
            }
        }
        C3561f.m16855c().m16872t(m30770a());
        return charSequence;
    }
}
