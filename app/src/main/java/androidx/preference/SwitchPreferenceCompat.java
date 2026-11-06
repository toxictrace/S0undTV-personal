package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1536i;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* JADX INFO: renamed from: h0 */
    private final C4025a f18610h0;

    /* JADX INFO: renamed from: i0 */
    private CharSequence f18611i0;

    /* JADX INFO: renamed from: j0 */
    private CharSequence f18612j0;

    /* JADX INFO: renamed from: androidx.preference.SwitchPreferenceCompat$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C4025a implements CompoundButton.OnCheckedChangeListener {
        C4025a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z8) {
            if (SwitchPreferenceCompat.this.m20406f(Boolean.valueOf(z8))) {
                SwitchPreferenceCompat.this.m20480R0(z8);
            } else {
                compoundButton.setChecked(!z8);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18610h0 = new C4025a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6530N1, i8, i9);
        m20483U0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6554V1, AbstractC1540m.f6533O1));
        m20482T0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6551U1, AbstractC1540m.f6536P1));
        m20478Y0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6560X1, AbstractC1540m.f6542R1));
        m20477X0(AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6557W1, AbstractC1540m.f6545S1));
        m20481S0(AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, AbstractC1540m.f6548T1, AbstractC1540m.f6539Q1, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Z0 */
    private void m20475Z0(View view) {
        boolean z8 = view instanceof SwitchCompat;
        if (z8) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f18614c0);
        }
        if (z8) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f18611i0);
            switchCompat.setTextOff(this.f18612j0);
            switchCompat.setOnCheckedChangeListener(this.f18610h0);
        }
    }

    /* JADX INFO: renamed from: a1 */
    private void m20476a1(View view) {
        if (((AccessibilityManager) m20418p().getSystemService("accessibility")).isEnabled()) {
            m20475Z0(view.findViewById(AbstractC1536i.f6479e));
            m20484V0(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        m20475Z0(c4033g.m20567O(AbstractC1536i.f6479e));
        m20485W0(c4033g);
    }

    /* JADX INFO: renamed from: X0 */
    public void m20477X0(CharSequence charSequence) {
        this.f18612j0 = charSequence;
        mo20329Q();
    }

    /* JADX INFO: renamed from: Y0 */
    public void m20478Y0(CharSequence charSequence) {
        this.f18611i0 = charSequence;
        mo20329Q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: j0 */
    protected void mo20318j0(View view) {
        super.mo20318j0(view);
        m20476a1(view);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1534g.f6472k);
    }
}
