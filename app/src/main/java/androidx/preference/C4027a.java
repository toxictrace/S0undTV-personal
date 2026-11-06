package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p101L1.AbstractC1535h;
import p101L1.AbstractC1537j;
import p101L1.AbstractC1538k;

/* JADX INFO: renamed from: androidx.preference.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4027a extends Preference {

    /* JADX INFO: renamed from: c0 */
    private long f18620c0;

    C4027a(Context context, List list, long j8) {
        super(context);
        m20488Q0();
        m20489R0(list);
        this.f18620c0 = j8 + 1000000;
    }

    /* JADX INFO: renamed from: Q0 */
    private void m20488Q0() {
        m20437z0(AbstractC1537j.f6480a);
        m20429v0(AbstractC1535h.f6474a);
        m20384I0(AbstractC1538k.f6484b);
        m20374C0(999);
    }

    /* JADX INFO: renamed from: R0 */
    private void m20489R0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        CharSequence string = null;
        while (it.hasNext()) {
            Preference preference = (Preference) it.next();
            CharSequence charSequenceM20383I = preference.m20383I();
            boolean z8 = preference instanceof PreferenceGroup;
            if (z8 && !TextUtils.isEmpty(charSequenceM20383I)) {
                arrayList.add((PreferenceGroup) preference);
            }
            if (arrayList.contains(preference.m20434y())) {
                if (z8) {
                    arrayList.add((PreferenceGroup) preference);
                }
            } else if (!TextUtils.isEmpty(charSequenceM20383I)) {
                string = string == null ? charSequenceM20383I : m20418p().getString(AbstractC1538k.f6487e, string, charSequenceM20383I);
            }
        }
        mo20345G0(string);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: W */
    public void mo20317W(C4033g c4033g) {
        super.mo20317W(c4033g);
        c4033g.m20570R(false);
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: t */
    long mo20425t() {
        return this.f18620c0;
    }
}
