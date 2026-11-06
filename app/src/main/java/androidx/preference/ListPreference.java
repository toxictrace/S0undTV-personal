package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1538k;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ListPreference extends DialogPreference {

    /* JADX INFO: renamed from: i0 */
    private CharSequence[] f18524i0;

    /* JADX INFO: renamed from: j0 */
    private CharSequence[] f18525j0;

    /* JADX INFO: renamed from: k0 */
    private String f18526k0;

    /* JADX INFO: renamed from: l0 */
    private String f18527l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f18528m0;

    /* JADX INFO: renamed from: androidx.preference.ListPreference$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C4010b implements Preference.InterfaceC4017f {

        /* JADX INFO: renamed from: a */
        private static C4010b f18530a;

        private C4010b() {
        }

        /* JADX INFO: renamed from: b */
        public static C4010b m20354b() {
            if (f18530a == null) {
                f18530a = new C4010b();
            }
            return f18530a;
        }

        @Override // androidx.preference.Preference.InterfaceC4017f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence mo20341a(ListPreference listPreference) {
            return TextUtils.isEmpty(listPreference.m20348Y0()) ? listPreference.m20418p().getString(AbstractC1538k.f6485c) : listPreference.m20348Y0();
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6568a0, i8, i9);
        this.f18524i0 = AbstractC0449n.m2095q(typedArrayObtainStyledAttributes, AbstractC1540m.f6580d0, AbstractC1540m.f6572b0);
        this.f18525j0 = AbstractC0449n.m2095q(typedArrayObtainStyledAttributes, AbstractC1540m.f6583e0, AbstractC1540m.f6576c0);
        int i10 = AbstractC1540m.f6586f0;
        if (AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i10, i10, false)) {
            m20382H0(C4010b.m20354b());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6619q0, i8, i9);
        this.f18527l0 = AbstractC0449n.m2093o(typedArrayObtainStyledAttributes2, AbstractC1540m.f6562Y0, AbstractC1540m.f6643y0);
        typedArrayObtainStyledAttributes2.recycle();
    }

    /* JADX INFO: renamed from: b1 */
    private int m20343b1() {
        return m20346W0(this.f18526k0);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: G */
    public CharSequence mo20344G() {
        if (m20381H() != null) {
            return m20381H().mo20341a(this);
        }
        CharSequence charSequenceM20348Y0 = m20348Y0();
        CharSequence charSequenceMo20344G = super.mo20344G();
        String str = this.f18527l0;
        if (str != null) {
            if (charSequenceM20348Y0 == null) {
                charSequenceM20348Y0 = "";
            }
            String str2 = String.format(str, charSequenceM20348Y0);
            if (!TextUtils.equals(str2, charSequenceMo20344G)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceMo20344G;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: G0 */
    public void mo20345G0(CharSequence charSequence) {
        super.mo20345G0(charSequence);
        if (charSequence == null && this.f18527l0 != null) {
            this.f18527l0 = null;
        } else {
            if (charSequence == null || charSequence.equals(this.f18527l0)) {
                return;
            }
            this.f18527l0 = charSequence.toString();
        }
    }

    /* JADX INFO: renamed from: W0 */
    public int m20346W0(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f18525j0) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.f18525j0[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: X0 */
    public CharSequence[] m20347X0() {
        return this.f18524i0;
    }

    /* JADX INFO: renamed from: Y0 */
    public CharSequence m20348Y0() {
        CharSequence[] charSequenceArr;
        int iM20343b1 = m20343b1();
        if (iM20343b1 < 0 || (charSequenceArr = this.f18524i0) == null) {
            return null;
        }
        return charSequenceArr[iM20343b1];
    }

    /* JADX INFO: renamed from: Z0 */
    public CharSequence[] m20349Z0() {
        return this.f18525j0;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: a0 */
    protected Object mo20334a0(TypedArray typedArray, int i8) {
        return typedArray.getString(i8);
    }

    /* JADX INFO: renamed from: a1 */
    public String m20350a1() {
        return this.f18526k0;
    }

    /* JADX INFO: renamed from: c1 */
    public void m20351c1(String str) {
        boolean zEquals = TextUtils.equals(this.f18526k0, str);
        if (zEquals && this.f18528m0) {
            return;
        }
        this.f18526k0 = str;
        this.f18528m0 = true;
        m20415m0(str);
        if (zEquals) {
            return;
        }
        mo20329Q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(C4009a.class)) {
            super.mo20335e0(parcelable);
            return;
        }
        C4009a c4009a = (C4009a) parcelable;
        super.mo20335e0(c4009a.getSuperState());
        m20351c1(c4009a.f18529n);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        Parcelable parcelableMo20336f0 = super.mo20336f0();
        if (m20392N()) {
            return parcelableMo20336f0;
        }
        C4009a c4009a = new C4009a(parcelableMo20336f0);
        c4009a.f18529n = m20350a1();
        return c4009a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
        m20351c1(m20371B((String) obj));
    }

    /* JADX INFO: renamed from: androidx.preference.ListPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C4009a extends Preference.C4013b {
        public static final Parcelable.Creator<C4009a> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        String f18529n;

        /* JADX INFO: renamed from: androidx.preference.ListPreference$a$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4009a createFromParcel(Parcel parcel) {
                return new C4009a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4009a[] newArray(int i8) {
                return new C4009a[i8];
            }
        }

        C4009a(Parcel parcel) {
            super(parcel);
            this.f18529n = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeString(this.f18529n);
        }

        C4009a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6463b, R.attr.dialogPreferenceStyle));
    }
}
