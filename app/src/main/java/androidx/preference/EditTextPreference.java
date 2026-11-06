package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1538k;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class EditTextPreference extends DialogPreference {

    /* JADX INFO: renamed from: i0 */
    private String f18521i0;

    /* JADX INFO: renamed from: androidx.preference.EditTextPreference$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C4008b implements Preference.InterfaceC4017f {

        /* JADX INFO: renamed from: a */
        private static C4008b f18523a;

        private C4008b() {
        }

        /* JADX INFO: renamed from: b */
        public static C4008b m20340b() {
            if (f18523a == null) {
                f18523a = new C4008b();
            }
            return f18523a;
        }

        @Override // androidx.preference.Preference.InterfaceC4017f
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public CharSequence mo20341a(EditTextPreference editTextPreference) {
            return TextUtils.isEmpty(editTextPreference.m20332W0()) ? editTextPreference.m20418p().getString(AbstractC1538k.f6485c) : editTextPreference.m20332W0();
        }
    }

    public EditTextPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6540R, i8, i9);
        int i10 = AbstractC1540m.f6543S;
        if (AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i10, i10, false)) {
            m20382H0(C4008b.m20340b());
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: L0 */
    public boolean mo20331L0() {
        return TextUtils.isEmpty(this.f18521i0) || super.mo20331L0();
    }

    /* JADX INFO: renamed from: W0 */
    public String m20332W0() {
        return this.f18521i0;
    }

    /* JADX INFO: renamed from: X0 */
    public void mo20333X0(String str) {
        boolean zMo20331L0 = mo20331L0();
        this.f18521i0 = str;
        m20415m0(str);
        boolean zMo20331L1 = mo20331L0();
        if (zMo20331L1 != zMo20331L0) {
            mo20395R(zMo20331L1);
        }
        mo20329Q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: a0 */
    protected Object mo20334a0(TypedArray typedArray, int i8) {
        return typedArray.getString(i8);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(C4007a.class)) {
            super.mo20335e0(parcelable);
            return;
        }
        C4007a c4007a = (C4007a) parcelable;
        super.mo20335e0(c4007a.getSuperState());
        mo20333X0(c4007a.f18522n);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        Parcelable parcelableMo20336f0 = super.mo20336f0();
        if (m20392N()) {
            return parcelableMo20336f0;
        }
        C4007a c4007a = new C4007a(parcelableMo20336f0);
        c4007a.f18522n = m20332W0();
        return c4007a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
        mo20333X0(m20371B((String) obj));
    }

    /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C4007a extends Preference.C4013b {
        public static final Parcelable.Creator<C4007a> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        String f18522n;

        /* JADX INFO: renamed from: androidx.preference.EditTextPreference$a$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4007a createFromParcel(Parcel parcel) {
                return new C4007a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4007a[] newArray(int i8) {
                return new C4007a[i8];
            }
        }

        C4007a(Parcel parcel) {
            super(parcel);
            this.f18522n = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeString(this.f18522n);
        }

        C4007a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public EditTextPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public EditTextPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6465d, R.attr.editTextPreferenceStyle));
    }

    public EditTextPreference(Context context) {
        this(context, null);
    }
}
