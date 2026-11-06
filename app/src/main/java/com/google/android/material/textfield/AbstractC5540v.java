package com.google.android.material.textfield;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import p144Q.C2031y;

/* JADX INFO: renamed from: com.google.android.material.textfield.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC5540v {

    /* JADX INFO: renamed from: a */
    final TextInputLayout f24011a;

    /* JADX INFO: renamed from: b */
    final C5539u f24012b;

    /* JADX INFO: renamed from: c */
    final Context f24013c;

    /* JADX INFO: renamed from: d */
    final CheckableImageButton f24014d;

    AbstractC5540v(C5539u c5539u) {
        this.f24011a = c5539u.f23991n;
        this.f24012b = c5539u;
        this.f24013c = c5539u.getContext();
        this.f24014d = c5539u.m27599t();
    }

    /* JADX INFO: renamed from: c */
    int mo27349c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    int mo27350d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    View.OnFocusChangeListener mo27492e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    View.OnClickListener mo27351f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    View.OnFocusChangeListener mo27493g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    AccessibilityManager.TouchExplorationStateChangeListener mo27520h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    boolean mo27521i(int i8) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    boolean mo27522j() {
        return false;
    }

    /* JADX INFO: renamed from: k */
    boolean mo27523k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    boolean mo27352l() {
        return false;
    }

    /* JADX INFO: renamed from: m */
    boolean mo27353m() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    final void m27610r() {
        this.f24012b.m27561N(false);
    }

    /* JADX INFO: renamed from: t */
    boolean mo27526t() {
        return false;
    }

    /* JADX INFO: renamed from: s */
    void mo27355s() {
    }

    /* JADX INFO: renamed from: u */
    void mo27356u() {
    }

    /* JADX INFO: renamed from: a */
    void mo27491a(Editable editable) {
    }

    /* JADX INFO: renamed from: n */
    void mo27354n(EditText editText) {
    }

    /* JADX INFO: renamed from: q */
    void mo27494q(boolean z8) {
    }

    /* JADX INFO: renamed from: o */
    void mo27524o(View view, C2031y c2031y) {
    }

    /* JADX INFO: renamed from: p */
    void mo27525p(View view, AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: b */
    void mo27348b(CharSequence charSequence, int i8, int i9, int i10) {
    }
}
