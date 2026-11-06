package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b6 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4746b6 extends AbstractC4764d6 {
    C4746b6(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: a */
    public final void mo24413a(Object obj, long j8, byte b9) {
        if (AbstractC4773e6.f21334h) {
            AbstractC4773e6.m24507d(obj, j8, b9);
        } else {
            AbstractC4773e6.m24508e(obj, j8, b9);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: b */
    public final boolean mo24414b(Object obj, long j8) {
        return AbstractC4773e6.f21334h ? AbstractC4773e6.m24529z(obj, j8) : AbstractC4773e6.m24499A(obj, j8);
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.e6.B(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.measurement.e6.C(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z8' boolean)' in method call: com.google.android.gms.internal.measurement.e6.B(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z8' boolean)' in method call: com.google.android.gms.internal.measurement.e6.C(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: c */
    public final void mo24415c(Object obj, long j8, boolean z8) {
        if (AbstractC4773e6.f21334h) {
            AbstractC4773e6.m24500B(obj, j8, z8);
        } else {
            AbstractC4773e6.m24501C(obj, j8, z8);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: d */
    public final float mo24416d(Object obj, long j8) {
        return Float.intBitsToFloat(this.f21319a.getInt(obj, j8));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: e */
    public final void mo24417e(Object obj, long j8, float f9) {
        this.f21319a.putInt(obj, j8, Float.floatToIntBits(f9));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: f */
    public final double mo24418f(Object obj, long j8) {
        return Double.longBitsToDouble(this.f21319a.getLong(obj, j8));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4764d6
    /* JADX INFO: renamed from: g */
    public final void mo24419g(Object obj, long j8, double d9) {
        this.f21319a.putLong(obj, j8, Double.doubleToLongBits(d9));
    }
}
