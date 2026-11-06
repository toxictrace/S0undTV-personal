package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import p395q4.AbstractC6954d;
import p395q4.AbstractC6958h;

/* JADX INFO: renamed from: com.google.android.material.textfield.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C5498B extends AbstractC5540v {

    /* JADX INFO: renamed from: e */
    private int f23832e;

    /* JADX INFO: renamed from: f */
    private EditText f23833f;

    /* JADX INFO: renamed from: g */
    private final View.OnClickListener f23834g;

    C5498B(C5539u c5539u, int i8) {
        super(c5539u);
        this.f23832e = AbstractC6954d.f30158a;
        this.f23834g = new View.OnClickListener() { // from class: com.google.android.material.textfield.A
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C5498B.m27345v(this.f23831n, view);
            }
        };
        if (i8 != 0) {
            this.f23832e = i8;
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m27345v(C5498B c5498b, View view) {
        EditText editText = c5498b.f23833f;
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (c5498b.m27346w()) {
            c5498b.f23833f.setTransformationMethod(null);
        } else {
            c5498b.f23833f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        if (selectionEnd >= 0) {
            c5498b.f23833f.setSelection(selectionEnd);
        }
        c5498b.m27610r();
    }

    /* JADX INFO: renamed from: w */
    private boolean m27346w() {
        EditText editText = this.f23833f;
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    /* JADX INFO: renamed from: x */
    private static boolean m27347x(EditText editText) {
        if (editText != null) {
            return editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: b */
    void mo27348b(CharSequence charSequence, int i8, int i9, int i10) {
        m27610r();
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: c */
    int mo27349c() {
        return AbstractC6958h.f30225C;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: d */
    int mo27350d() {
        return this.f23832e;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: f */
    View.OnClickListener mo27351f() {
        return this.f23834g;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: l */
    boolean mo27352l() {
        return true;
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: m */
    boolean mo27353m() {
        return !m27346w();
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: n */
    void mo27354n(EditText editText) {
        this.f23833f = editText;
        m27610r();
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: s */
    void mo27355s() {
        if (m27347x(this.f23833f)) {
            this.f23833f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }

    @Override // com.google.android.material.textfield.AbstractC5540v
    /* JADX INFO: renamed from: u */
    void mo27356u() {
        EditText editText = this.f23833f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
