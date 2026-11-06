package com.google.gson;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;
import p105L5.AbstractC1558i;
import p105L5.C1556g;

/* JADX INFO: renamed from: com.google.gson.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5678m extends AbstractC5655g {

    /* JADX INFO: renamed from: n */
    private final Object f24707n;

    public C5678m(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f24707n = bool;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m28328C(C5678m c5678m) {
        Object obj = c5678m.f24707n;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* JADX INFO: renamed from: A */
    public Number m28329A() {
        Object obj = this.f24707n;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new C1556g((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    /* JADX INFO: renamed from: B */
    public boolean m28330B() {
        return this.f24707n instanceof Boolean;
    }

    /* JADX INFO: renamed from: D */
    public boolean m28331D() {
        return this.f24707n instanceof Number;
    }

    /* JADX INFO: renamed from: E */
    public boolean m28332E() {
        return this.f24707n instanceof String;
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: b */
    public boolean mo28174b() {
        return m28330B() ? ((Boolean) this.f24707n).booleanValue() : Boolean.parseBoolean(mo28179r());
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: d */
    public double mo28175d() {
        return m28331D() ? m28329A().doubleValue() : Double.parseDouble(mo28179r());
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: e */
    public float mo28176e() {
        return m28331D() ? m28329A().floatValue() : Float.parseFloat(mo28179r());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5678m.class != obj.getClass()) {
            return false;
        }
        C5678m c5678m = (C5678m) obj;
        if (this.f24707n == null) {
            return c5678m.f24707n == null;
        }
        if (m28328C(this) && m28328C(c5678m)) {
            if ((this.f24707n instanceof BigInteger) || (c5678m.f24707n instanceof BigInteger)) {
                return m28334z().equals(c5678m.m28334z());
            }
            return m28329A().longValue() == c5678m.m28329A().longValue();
        }
        Object obj2 = this.f24707n;
        if (obj2 instanceof Number) {
            Object obj3 = c5678m.f24707n;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return m28333y().compareTo(c5678m.m28333y()) == 0;
                }
                double dMo28175d = mo28175d();
                double dMo28175d2 = c5678m.mo28175d();
                return dMo28175d == dMo28175d2 || (Double.isNaN(dMo28175d) && Double.isNaN(dMo28175d2));
            }
        }
        return obj2.equals(c5678m.f24707n);
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: f */
    public int mo28177f() {
        return m28331D() ? m28329A().intValue() : Integer.parseInt(mo28179r());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.f24707n == null) {
            return 31;
        }
        if (m28328C(this)) {
            jDoubleToLongBits = m28329A().longValue();
        } else {
            Object obj = this.f24707n;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m28329A().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: o */
    public long mo28178o() {
        return m28331D() ? m28329A().longValue() : Long.parseLong(mo28179r());
    }

    @Override // com.google.gson.AbstractC5655g
    /* JADX INFO: renamed from: r */
    public String mo28179r() {
        Object obj = this.f24707n;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (m28331D()) {
            return m28329A().toString();
        }
        if (m28330B()) {
            return ((Boolean) this.f24707n).toString();
        }
        throw new AssertionError("Unexpected value type: " + this.f24707n.getClass());
    }

    /* JADX INFO: renamed from: y */
    public BigDecimal m28333y() {
        Object obj = this.f24707n;
        return obj instanceof BigDecimal ? (BigDecimal) obj : AbstractC1558i.m7359b(mo28179r());
    }

    /* JADX INFO: renamed from: z */
    public BigInteger m28334z() {
        Object obj = this.f24707n;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return m28328C(this) ? BigInteger.valueOf(m28329A().longValue()) : AbstractC1558i.m7360c(mo28179r());
    }

    public C5678m(Number number) {
        Objects.requireNonNull(number);
        this.f24707n = number;
    }

    public C5678m(String str) {
        Objects.requireNonNull(str);
        this.f24707n = str;
    }
}
