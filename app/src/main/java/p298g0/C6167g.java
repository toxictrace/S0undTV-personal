package p298g0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.C3561f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: g0.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6167g implements TextWatcher {

    /* JADX INFO: renamed from: n */
    private final EditText f27730n;

    /* JADX INFO: renamed from: o */
    private final boolean f27731o;

    /* JADX INFO: renamed from: p */
    private C3561f.f f27732p;

    /* JADX INFO: renamed from: q */
    private int f27733q = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: r */
    private int f27734r = 0;

    /* JADX INFO: renamed from: s */
    private boolean f27735s = true;

    /* JADX INFO: renamed from: g0.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a extends C3561f.f {

        /* JADX INFO: renamed from: a */
        private final Reference f27736a;

        a(EditText editText) {
            this.f27736a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.C3561f.f
        /* JADX INFO: renamed from: b */
        public void mo15245b() {
            super.mo15245b();
            C6167g.m30794b((EditText) this.f27736a.get(), 1);
        }
    }

    C6167g(EditText editText, boolean z8) {
        this.f27730n = editText;
        this.f27731o = z8;
    }

    /* JADX INFO: renamed from: a */
    private C3561f.f m30793a() {
        if (this.f27732p == null) {
            this.f27732p = new a(this.f27730n);
        }
        return this.f27732p;
    }

    /* JADX INFO: renamed from: b */
    static void m30794b(EditText editText, int i8) {
        if (i8 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C3561f.m16855c().m16868p(editableText);
            C6164d.m30771b(editableText, selectionStart, selectionEnd);
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m30795d() {
        if (this.f27735s) {
            return (this.f27731o || C3561f.m16859i()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m30796c(boolean z8) {
        if (this.f27735s != z8) {
            if (this.f27732p != null) {
                C3561f.m16855c().m16873u(this.f27732p);
            }
            this.f27735s = z8;
            if (z8) {
                m30794b(this.f27730n, C3561f.m16855c().m16863e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
        if (this.f27730n.isInEditMode() || m30795d() || i9 > i10 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iM16863e = C3561f.m16855c().m16863e();
        if (iM16863e != 0) {
            if (iM16863e == 1) {
                C3561f.m16855c().m16871s((Spannable) charSequence, i8, i8 + i10, this.f27733q, this.f27734r);
                return;
            } else if (iM16863e != 3) {
                return;
            }
        }
        C3561f.m16855c().m16872t(m30793a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i8, int i9, int i10) {
    }
}
