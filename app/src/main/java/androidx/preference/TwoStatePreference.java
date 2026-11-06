package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {

    /* JADX INFO: renamed from: c0 */
    protected boolean f18614c0;

    /* JADX INFO: renamed from: d0 */
    private CharSequence f18615d0;

    /* JADX INFO: renamed from: e0 */
    private CharSequence f18616e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f18617f0;

    /* JADX INFO: renamed from: g0 */
    private boolean f18618g0;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: L0 */
    public boolean mo20331L0() {
        boolean z8;
        if (this.f18618g0) {
            z8 = this.f18614c0;
        } else {
            z8 = !this.f18614c0;
        }
        return z8 || super.mo20331L0();
    }

    /* JADX INFO: renamed from: Q0 */
    public boolean m20479Q0() {
        return this.f18614c0;
    }

    /* JADX INFO: renamed from: R0 */
    public void m20480R0(boolean z8) {
        boolean z9 = this.f18614c0 != z8;
        if (z9 || !this.f18617f0) {
            this.f18614c0 = z8;
            this.f18617f0 = true;
            m20412k0(z8);
            if (z9) {
                mo20395R(mo20331L0());
                mo20329Q();
            }
        }
    }

    /* JADX INFO: renamed from: S0 */
    public void m20481S0(boolean z8) {
        this.f18618g0 = z8;
    }

    /* JADX INFO: renamed from: T0 */
    public void m20482T0(CharSequence charSequence) {
        this.f18616e0 = charSequence;
        if (m20479Q0()) {
            return;
        }
        mo20329Q();
    }

    /* JADX INFO: renamed from: U0 */
    public void m20483U0(CharSequence charSequence) {
        this.f18615d0 = charSequence;
        if (m20479Q0()) {
            mo20329Q();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: V0 */
    protected void m20484V0(View view) {
        boolean z8;
        int i8;
        CharSequence charSequenceMo20344G;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.f18614c0 || TextUtils.isEmpty(this.f18615d0)) {
                if (this.f18614c0 || TextUtils.isEmpty(this.f18616e0)) {
                    z8 = true;
                } else {
                    textView.setText(this.f18616e0);
                }
                if (z8) {
                    charSequenceMo20344G = mo20344G();
                    if (!TextUtils.isEmpty(charSequenceMo20344G)) {
                        textView.setText(charSequenceMo20344G);
                        z8 = false;
                    }
                }
                i8 = z8 ? 8 : 0;
                if (i8 != textView.getVisibility()) {
                    textView.setVisibility(i8);
                }
            }
            textView.setText(this.f18615d0);
            z8 = false;
            if (z8) {
                charSequenceMo20344G = mo20344G();
                if (!TextUtils.isEmpty(charSequenceMo20344G)) {
                    textView.setText(charSequenceMo20344G);
                    z8 = false;
                }
            }
            if (z8) {
            }
            if (i8 != textView.getVisibility()) {
                textView.setVisibility(i8);
            }
        }
    }

    /* JADX INFO: renamed from: W0 */
    protected void m20485W0(C4033g c4033g) {
        m20484V0(c4033g.m20567O(R.id.summary));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: X */
    protected void mo20325X() {
        super.mo20325X();
        boolean z8 = !m20479Q0();
        if (m20406f(Boolean.valueOf(z8))) {
            m20480R0(z8);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: a0 */
    protected Object mo20334a0(TypedArray typedArray, int i8) {
        return Boolean.valueOf(typedArray.getBoolean(i8, false));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(C4026a.class)) {
            super.mo20335e0(parcelable);
            return;
        }
        C4026a c4026a = (C4026a) parcelable;
        super.mo20335e0(c4026a.getSuperState());
        m20480R0(c4026a.f18619n);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        Parcelable parcelableMo20336f0 = super.mo20336f0();
        if (m20392N()) {
            return parcelableMo20336f0;
        }
        C4026a c4026a = new C4026a(parcelableMo20336f0);
        c4026a.f18619n = m20479Q0();
        return c4026a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        m20480R0(m20436z(((Boolean) obj).booleanValue()));
    }

    /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4026a extends Preference.C4013b {
        public static final Parcelable.Creator<C4026a> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        boolean f18619n;

        /* JADX INFO: renamed from: androidx.preference.TwoStatePreference$a$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4026a createFromParcel(Parcel parcel) {
                return new C4026a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4026a[] newArray(int i8) {
                return new C4026a[i8];
            }
        }

        C4026a(Parcel parcel) {
            super(parcel);
            this.f18619n = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f18619n ? 1 : 0);
        }

        C4026a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
