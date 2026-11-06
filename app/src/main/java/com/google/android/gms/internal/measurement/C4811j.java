package com.google.android.gms.internal.measurement;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4811j implements InterfaceC4883r {

    /* JADX INFO: renamed from: n */
    private final Double f21411n;

    public C4811j(Double d9) {
        if (d9 == null) {
            this.f21411n = Double.valueOf(Double.NaN);
        } else {
            this.f21411n = d9;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: b */
    public final String mo24541b() {
        Double d9 = this.f21411n;
        if (Double.isNaN(d9.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d9.doubleValue())) {
            return d9.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalM24640a = AbstractC4802i.m24640a(BigDecimal.valueOf(d9.doubleValue()));
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimalM24640a.scale() > 0 ? bigDecimalM24640a.precision() : bigDecimalM24640a.scale()) - 1);
        String str = decimalFormat.format(bigDecimalM24640a);
        int iIndexOf = str.indexOf("E");
        if (iIndexOf <= 0) {
            return str;
        }
        int i8 = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i8 >= 0 || i8 <= -7) && (i8 < 0 || i8 >= 21)) ? str.replace("E-", "e-").replace("E", "e+") : bigDecimalM24640a.toPlainString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: d */
    public final Double mo24542d() {
        return this.f21411n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: e */
    public final Iterator mo24543e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C4811j) {
            return this.f21411n.equals(((C4811j) obj).f21411n);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: f */
    public final Boolean mo24544f() {
        Double d9 = this.f21411n;
        boolean z8 = false;
        if (!Double.isNaN(d9.doubleValue()) && d9.doubleValue() != 0.0d) {
            z8 = true;
        }
        return Boolean.valueOf(z8);
    }

    public final int hashCode() {
        return this.f21411n.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: m */
    public final InterfaceC4883r mo24546m() {
        return new C4811j(this.f21411n);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4883r
    /* JADX INFO: renamed from: o */
    public final InterfaceC4883r mo24548o(String str, C4676T1 c4676t1, List list) {
        if ("toString".equals(str)) {
            return new C4919v(mo24541b());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", mo24541b(), str));
    }

    public final String toString() {
        return mo24541b();
    }
}
