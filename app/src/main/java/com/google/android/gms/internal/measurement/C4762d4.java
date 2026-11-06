package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4762d4 extends AbstractC4843m4 {
    C4762d4(C4789g4 c4789g4, String str, Boolean bool, boolean z8) {
        super(c4789g4, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4843m4
    /* JADX INFO: renamed from: a */
    final /* synthetic */ Object mo24438a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (AbstractC4535D3.f20930c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (AbstractC4535D3.f20931d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f21480b;
        String string = obj.toString();
        StringBuilder sb = new StringBuilder(str2.length() + 28 + string.length());
        sb.append("Invalid boolean value for ");
        sb.append(str2);
        sb.append(": ");
        sb.append(string);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
