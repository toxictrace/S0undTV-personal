package androidx.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p045F.AbstractC0449n;
import p101L1.AbstractC1534g;
import p101L1.AbstractC1540m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class MultiSelectListPreference extends DialogPreference {

    /* JADX INFO: renamed from: i0 */
    private CharSequence[] f18531i0;

    /* JADX INFO: renamed from: j0 */
    private CharSequence[] f18532j0;

    /* JADX INFO: renamed from: k0 */
    private Set f18533k0;

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18533k0 = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6598j0, i8, i9);
        this.f18531i0 = AbstractC0449n.m2095q(typedArrayObtainStyledAttributes, AbstractC1540m.f6607m0, AbstractC1540m.f6601k0);
        this.f18532j0 = AbstractC0449n.m2095q(typedArrayObtainStyledAttributes, AbstractC1540m.f6610n0, AbstractC1540m.f6604l0);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: W0 */
    public CharSequence[] m20356W0() {
        return this.f18531i0;
    }

    /* JADX INFO: renamed from: X0 */
    public CharSequence[] m20357X0() {
        return this.f18532j0;
    }

    /* JADX INFO: renamed from: Y0 */
    public Set m20358Y0() {
        return this.f18533k0;
    }

    /* JADX INFO: renamed from: Z0 */
    public void m20359Z0(Set set) {
        this.f18533k0.clear();
        this.f18533k0.addAll(set);
        m20416n0(set);
        mo20329Q();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: a0 */
    protected Object mo20334a0(TypedArray typedArray, int i8) {
        CharSequence[] textArray = typedArray.getTextArray(i8);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(C4011a.class)) {
            super.mo20335e0(parcelable);
            return;
        }
        C4011a c4011a = (C4011a) parcelable;
        super.mo20335e0(c4011a.getSuperState());
        m20359Z0(c4011a.f18534n);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        Parcelable parcelableMo20336f0 = super.mo20336f0();
        if (m20392N()) {
            return parcelableMo20336f0;
        }
        C4011a c4011a = new C4011a(parcelableMo20336f0);
        c4011a.f18534n = m20358Y0();
        return c4011a;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: g0 */
    protected void mo20337g0(Object obj) {
        m20359Z0(m20373C((Set) obj));
    }

    /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C4011a extends Preference.C4013b {
        public static final Parcelable.Creator<C4011a> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        Set f18534n;

        /* JADX INFO: renamed from: androidx.preference.MultiSelectListPreference$a$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4011a createFromParcel(Parcel parcel) {
                return new C4011a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4011a[] newArray(int i8) {
                return new C4011a[i8];
            }
        }

        C4011a(Parcel parcel) {
            super(parcel);
            int i8 = parcel.readInt();
            this.f18534n = new HashSet();
            String[] strArr = new String[i8];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f18534n, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f18534n.size());
            Set set = this.f18534n;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }

        C4011a(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC0449n.m2079a(context, AbstractC1534g.f6463b, R.attr.dialogPreferenceStyle));
    }
}
