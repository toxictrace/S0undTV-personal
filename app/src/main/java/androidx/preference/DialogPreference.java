package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class DialogPreference extends Preference {

    /* JADX INFO: renamed from: c0 */
    private CharSequence f18510c0;

    /* JADX INFO: renamed from: d0 */
    private CharSequence f18511d0;

    /* JADX INFO: renamed from: e0 */
    private Drawable f18512e0;

    /* JADX INFO: renamed from: f0 */
    private CharSequence f18513f0;

    /* JADX INFO: renamed from: g0 */
    private CharSequence f18514g0;

    /* JADX INFO: renamed from: h0 */
    private int f18515h0;

    /* JADX INFO: renamed from: androidx.preference.DialogPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4005a {
        /* JADX INFO: renamed from: a */
        Preference mo20326a(CharSequence charSequence);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6498D, i8, i9);
        String strM2093o = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6528N, AbstractC1540m.f6501E);
        this.f18510c0 = strM2093o;
        if (strM2093o == null) {
            this.f18510c0 = m20383I();
        }
        this.f18511d0 = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6525M, AbstractC1540m.f6504F);
        this.f18512e0 = AbstractC0449n.m2081c(typedArrayObtainStyledAttributes, AbstractC1540m.f6519K, AbstractC1540m.f6507G);
        this.f18513f0 = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6534P, AbstractC1540m.f6510H);
        this.f18514g0 = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes, AbstractC1540m.f6531O, AbstractC1540m.f6513I);
        this.f18515h0 = AbstractC0449n.m2092n(typedArrayObtainStyledAttributes, AbstractC1540m.f6522L, AbstractC1540m.f6516J, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: Q0 */
    public Drawable m20319Q0() {
        return this.f18512e0;
    }

    /* JADX INFO: renamed from: R0 */
    public int m20320R0() {
        return this.f18515h0;
    }

    /* JADX INFO: renamed from: S0 */
    public CharSequence m20321S0() {
        return this.f18511d0;
    }

    /* JADX INFO: renamed from: T0 */
    public CharSequence m20322T0() {
        return this.f18510c0;
    }

    /* JADX INFO: renamed from: U0 */
    public CharSequence m20323U0() {
        return this.f18514g0;
    }

    /* JADX INFO: renamed from: V0 */
    public CharSequence m20324V0() {
        return this.f18513f0;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: X */
    protected void mo20325X() {
        m20377E().m20566y(this);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6463b, R.attr.dialogPreferenceStyle));
    }
}
