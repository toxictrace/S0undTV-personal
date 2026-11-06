package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p045F.AbstractC0449n;
import p101L1.AbstractC1540m;
import p408s.C7176p;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {

    /* JADX INFO: renamed from: c0 */
    final C7176p f18578c0;

    /* JADX INFO: renamed from: d0 */
    private final Handler f18579d0;

    /* JADX INFO: renamed from: e0 */
    private List f18580e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f18581f0;

    /* JADX INFO: renamed from: g0 */
    private int f18582g0;

    /* JADX INFO: renamed from: h0 */
    private boolean f18583h0;

    /* JADX INFO: renamed from: i0 */
    private int f18584i0;

    /* JADX INFO: renamed from: j0 */
    private final Runnable f18585j0;

    /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class RunnableC4018a implements Runnable {
        RunnableC4018a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.f18578c0.clear();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface InterfaceC4019b {
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18578c0 = new C7176p();
        this.f18579d0 = new Handler();
        this.f18581f0 = true;
        this.f18582g0 = 0;
        this.f18583h0 = false;
        this.f18584i0 = Integer.MAX_VALUE;
        this.f18585j0 = new RunnableC4018a();
        this.f18580e0 = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1540m.f6593h1, i8, i9);
        int i10 = AbstractC1540m.f6599j1;
        this.f18581f0 = AbstractC0449n.m2080b(typedArrayObtainStyledAttributes, i10, i10, true);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1540m.f6596i1)) {
            int i11 = AbstractC1540m.f6596i1;
            m20455b1(AbstractC0449n.m2082d(typedArrayObtainStyledAttributes, i11, i11, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a1 */
    private boolean m20444a1(Preference preference) {
        boolean zRemove;
        synchronized (this) {
            try {
                preference.m20405d0();
                if (preference.m20434y() == this) {
                    preference.m20402b(null);
                }
                zRemove = this.f18580e0.remove(preference);
                if (zRemove) {
                    String strM20428v = preference.m20428v();
                    if (strM20428v != null) {
                        this.f18578c0.put(strM20428v, Long.valueOf(preference.mo20425t()));
                        this.f18579d0.removeCallbacks(this.f18585j0);
                        this.f18579d0.post(this.f18585j0);
                    }
                    if (this.f18583h0) {
                        preference.mo20401Z();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zRemove;
    }

    /* JADX INFO: renamed from: Q0 */
    public void m20445Q0(Preference preference) {
        m20446R0(preference);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: R */
    public void mo20395R(boolean z8) {
        super.mo20395R(z8);
        int iM20451W0 = m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            m20450V0(i8).m20404c0(this, z8);
        }
    }

    /* JADX INFO: renamed from: R0 */
    public boolean m20446R0(Preference preference) {
        long jM20551g;
        if (this.f18580e0.contains(preference)) {
            return true;
        }
        if (preference.m20428v() != null) {
            PreferenceGroup preferenceGroupM20434y = this;
            while (preferenceGroupM20434y.m20434y() != null) {
                preferenceGroupM20434y = preferenceGroupM20434y.m20434y();
            }
            String strM20428v = preference.m20428v();
            if (preferenceGroupM20434y.m20447S0(strM20428v) != null) {
                Log.e("PreferenceGroup", "Found duplicated key: \"" + strM20428v + "\". This can cause unintended behaviour, please use unique keys for every preference.");
            }
        }
        if (preference.m20432x() == Integer.MAX_VALUE) {
            if (this.f18581f0) {
                int i8 = this.f18582g0;
                this.f18582g0 = i8 + 1;
                preference.m20374C0(i8);
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).m20456c1(this.f18581f0);
            }
        }
        int iBinarySearch = Collections.binarySearch(this.f18580e0, preference);
        if (iBinarySearch < 0) {
            iBinarySearch = (iBinarySearch * (-1)) - 1;
        }
        if (!m20453Y0(preference)) {
            return false;
        }
        synchronized (this) {
            this.f18580e0.add(iBinarySearch, preference);
        }
        C4032f c4032fM20377E = m20377E();
        String strM20428v2 = preference.m20428v();
        if (strM20428v2 == null || !this.f18578c0.containsKey(strM20428v2)) {
            jM20551g = c4032fM20377E.m20551g();
        } else {
            jM20551g = ((Long) this.f18578c0.get(strM20428v2)).longValue();
            this.f18578c0.remove(strM20428v2);
        }
        preference.m20399V(c4032fM20377E, jM20551g);
        preference.m20402b(this);
        if (this.f18583h0) {
            preference.mo20397T();
        }
        m20396S();
        return true;
    }

    /* JADX INFO: renamed from: S0 */
    public Preference m20447S0(CharSequence charSequence) {
        Preference preferenceM20447S0;
        if (charSequence == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (TextUtils.equals(m20428v(), charSequence)) {
            return this;
        }
        int iM20451W0 = m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            Preference preferenceM20450V0 = m20450V0(i8);
            if (TextUtils.equals(preferenceM20450V0.m20428v(), charSequence)) {
                return preferenceM20450V0;
            }
            if ((preferenceM20450V0 instanceof PreferenceGroup) && (preferenceM20447S0 = ((PreferenceGroup) preferenceM20450V0).m20447S0(charSequence)) != null) {
                return preferenceM20447S0;
            }
        }
        return null;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: T */
    public void mo20397T() {
        super.mo20397T();
        this.f18583h0 = true;
        int iM20451W0 = m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            m20450V0(i8).mo20397T();
        }
    }

    /* JADX INFO: renamed from: T0 */
    public int m20448T0() {
        return this.f18584i0;
    }

    /* JADX INFO: renamed from: U0 */
    public InterfaceC4019b m20449U0() {
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public Preference m20450V0(int i8) {
        return (Preference) this.f18580e0.get(i8);
    }

    /* JADX INFO: renamed from: W0 */
    public int m20451W0() {
        return this.f18580e0.size();
    }

    /* JADX INFO: renamed from: X0 */
    protected boolean mo20452X0() {
        return true;
    }

    /* JADX INFO: renamed from: Y0 */
    protected boolean m20453Y0(Preference preference) {
        preference.m20404c0(this, mo20331L0());
        return true;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: Z */
    public void mo20401Z() {
        super.mo20401Z();
        this.f18583h0 = false;
        int iM20451W0 = m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            m20450V0(i8).mo20401Z();
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public boolean m20454Z0(Preference preference) {
        boolean zM20444a1 = m20444a1(preference);
        m20396S();
        return zM20444a1;
    }

    /* JADX INFO: renamed from: b1 */
    public void m20455b1(int i8) {
        if (i8 != Integer.MAX_VALUE && !m20387K()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f18584i0 = i8;
    }

    /* JADX INFO: renamed from: c1 */
    public void m20456c1(boolean z8) {
        this.f18581f0 = z8;
    }

    /* JADX INFO: renamed from: d1 */
    void m20457d1() {
        synchronized (this) {
            Collections.sort(this.f18580e0);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: e0 */
    protected void mo20335e0(Parcelable parcelable) {
        if (parcelable == null || !parcelable.getClass().equals(C4020c.class)) {
            super.mo20335e0(parcelable);
            return;
        }
        C4020c c4020c = (C4020c) parcelable;
        this.f18584i0 = c4020c.f18587n;
        super.mo20335e0(c4020c.getSuperState());
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: f0 */
    protected Parcelable mo20336f0() {
        return new C4020c(super.mo20336f0(), this.f18584i0);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: k */
    protected void mo20411k(Bundle bundle) {
        super.mo20411k(bundle);
        int iM20451W0 = m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            m20450V0(i8).mo20411k(bundle);
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: m */
    protected void mo20414m(Bundle bundle) {
        super.mo20414m(bundle);
        int iM20451W0 = m20451W0();
        for (int i8 = 0; i8 < iM20451W0; i8++) {
            m20450V0(i8).mo20414m(bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class C4020c extends Preference.C4013b {
        public static final Parcelable.Creator<C4020c> CREATOR = new a();

        /* JADX INFO: renamed from: n */
        int f18587n;

        /* JADX INFO: renamed from: androidx.preference.PreferenceGroup$c$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C4020c createFromParcel(Parcel parcel) {
                return new C4020c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C4020c[] newArray(int i8) {
                return new C4020c[i8];
            }
        }

        C4020c(Parcel parcel) {
            super(parcel);
            this.f18587n = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i8) {
            super.writeToParcel(parcel, i8);
            parcel.writeInt(this.f18587n);
        }

        C4020c(Parcelable parcelable, int i8) {
            super(parcelable);
            this.f18587n = i8;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i8) {
        this(context, attributeSet, i8, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
