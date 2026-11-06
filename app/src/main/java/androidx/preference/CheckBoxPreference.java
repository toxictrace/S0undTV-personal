package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class CheckBoxPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: h0 */
    private final C4004a f18508h0;

    /* JADX INFO: renamed from: androidx.preference.CheckBoxPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C4004a implements CompoundButton.OnCheckedChangeListener {
        C4004a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
            if (CheckBoxPreference.this.m20406f(Boolean.valueOf(z8))) {
                CheckBoxPreference.this.m20480R0(z8);
            } else {
                compoundButton.setChecked(!z8);
            }
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    private void m20315X0(View view) {
        boolean z8 = view instanceof CompoundButton;
        if (z8) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f18614c0);
        }
        if (z8) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.f18508h0);
        }
    }

    /* JADX INFO: renamed from: Y0 */
    private void m20316Y0(View view) {
        if (((AccessibilityManager) m20418p().getSystemService("accessibility")).isEnabled()) {
            m20315X0(view.findViewById(R.id.checkbox));
            m20484V0(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        m20315X0(c4033g.m20567O(R.id.checkbox));
        m20485W0(c4033g);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: j0 */
    protected void mo20318j0(View view) {
        super.mo20318j0(view);
        m20316Y0(view);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18508h0 = new C4004a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6624s, i8, i9);
        m20483U0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6642y, AbstractC1540m.f6627t));
        m20482T0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6639x, AbstractC1540m.f6630u));
        m20481S0(AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6636w, AbstractC1540m.f6633v, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6462a, R.attr.checkBoxPreferenceStyle));
    }
}
