package com.google.android.gms.internal.measurement;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4771e4 extends AbstractC4843m4 {
    C4771e4(C4789g4 c4789g4, String str, Double d9, boolean z8) {
        super(c4789g4, "measurement.test.double_flag", d9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4843m4
    /* JADX INFO: renamed from: a */
    final /* synthetic */ Object mo24438a(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        String str = this.f21480b;
        String string = obj.toString();
        StringBuilder sb = new StringBuilder(str.length() + 27 + string.length());
        sb.append("Invalid double value for ");
        sb.append(str);
        sb.append(": ");
        sb.append(string);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
