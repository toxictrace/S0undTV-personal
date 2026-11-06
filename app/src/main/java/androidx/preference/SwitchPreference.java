package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreference extends TwoStatePreference {

    /* JADX INFO: renamed from: h0 */
    private final C4024a f18606h0;

    /* JADX INFO: renamed from: i0 */
    private CharSequence f18607i0;

    /* JADX INFO: renamed from: j0 */
    private CharSequence f18608j0;

    /* JADX INFO: renamed from: androidx.preference.SwitchPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C4024a implements CompoundButton.OnCheckedChangeListener {
        C4024a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
            if (SwitchPreference.this.m20406f(Boolean.valueOf(z8))) {
                SwitchPreference.this.m20480R0(z8);
            } else {
                compoundButton.setChecked(!z8);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18606h0 = new C4024a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6497C1, i8, i9);
        m20483U0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6521K1, AbstractC1540m.f6500D1));
        m20482T0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6518J1, AbstractC1540m.f6503E1));
        m20474a1(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6527M1, AbstractC1540m.f6509G1));
        m20473Z0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6524L1, AbstractC1540m.f6512H1));
        m20481S0(AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6515I1, AbstractC1540m.f6506F1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b1 */
    private void m20469b1(View view) {
        boolean z8 = view instanceof Switch;
        if (z8) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f18614c0);
        }
        if (z8) {
            Switch r8 = (Switch) view;
            r8.setTextOn(this.f18607i0);
            r8.setTextOff(this.f18608j0);
            r8.setOnCheckedChangeListener(this.f18606h0);
        }
    }

    /* JADX INFO: renamed from: c1 */
    private void m20470c1(View view) {
        if (((AccessibilityManager) m20418p().getSystemService("accessibility")).isEnabled()) {
            m20469b1(view.findViewById(R.id.switch_widget));
            m20484V0(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        m20469b1(c4033g.m20567O(R.id.switch_widget));
        m20485W0(c4033g);
    }

    /* JADX INFO: renamed from: X0 */
    public CharSequence m20471X0() {
        return this.f18608j0;
    }

    /* JADX INFO: renamed from: Y0 */
    public CharSequence m20472Y0() {
        return this.f18607i0;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m20473Z0(CharSequence charSequence) {
        this.f18608j0 = charSequence;
        mo20329Q();
    }

    /* JADX INFO: renamed from: a1 */
    public void m20474a1(CharSequence charSequence) {
        this.f18607i0 = charSequence;
        mo20329Q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: j0 */
    protected void mo20318j0(View view) {
        super.mo20318j0(view);
        m20470c1(view);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6473l, R.attr.switchPreferenceStyle));
    }

    public SwitchPreference(Context context) {
        this(context, null);
    }
}
