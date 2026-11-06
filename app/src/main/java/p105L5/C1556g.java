package p105L5;

import java.math.BigDecimal;

/* JADX INFO: renamed from: L5.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1556g extends Number {

    /* JADX INFO: renamed from: n */
    private final String f6749n;

    public C1556g(String str) {
        this.f6749n = str;
    }

    /* JADX INFO: renamed from: a */
    private BigDecimal m7342a() {
        return AbstractC1558i.m7359b(this.f6749n);
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return Double.parseDouble(this.f6749n);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1556g) {
            return this.f6749n.equals(((C1556g) obj).f6749n);
        }
        return false;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return Float.parseFloat(this.f6749n);
    }

    public int hashCode() {
        return this.f6749n.hashCode();
    }

    @Override // java.lang.Number
    public int intValue() {
        try {
            try {
                return Integer.parseInt(this.f6749n);
            } catch (NumberFormatException unused) {
                return (int) Long.parseLong(this.f6749n);
            }
        } catch (NumberFormatException unused2) {
            return m7342a().intValue();
        }
    }

    @Override // java.lang.Number
    public long longValue() {
        try {
            return Long.parseLong(this.f6749n);
        } catch (NumberFormatException unused) {
            return m7342a().longValue();
        }
    }

    public String toString() {
        return this.f6749n;
    }
}
