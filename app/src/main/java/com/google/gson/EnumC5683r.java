package com.google.gson;

import java.io.IOException;
import java.math.BigDecimal;
import p105L5.AbstractC1558i;
import p105L5.C1556g;
import p132O5.C1803a;
import p132O5.C1806d;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.google.gson.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class EnumC5683r implements InterfaceC5684s {

    /* JADX INFO: renamed from: n */
    public static final EnumC5683r f24720n;

    /* JADX INFO: renamed from: o */
    public static final EnumC5683r f24721o;

    /* JADX INFO: renamed from: p */
    public static final EnumC5683r f24722p;

    /* JADX INFO: renamed from: q */
    public static final EnumC5683r f24723q;

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ EnumC5683r[] f24724r;

    /* JADX INFO: renamed from: com.google.gson.r$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    final enum a extends EnumC5683r {
        a(String str, int i8) {
            super(str, i8, null);
        }

        @Override // com.google.gson.InterfaceC5684s
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Double mo28335b(C1803a c1803a) {
            return Double.valueOf(c1803a.mo8624n0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f24720n = aVar;
        EnumC5683r enumC5683r = new EnumC5683r("LAZILY_PARSED_NUMBER", 1) { // from class: com.google.gson.r.b
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5684s
            /* JADX INFO: renamed from: b */
            public Number mo28335b(C1803a c1803a) {
                return new C1556g(c1803a.mo8610M0());
            }
        };
        f24721o = enumC5683r;
        EnumC5683r enumC5683r2 = new EnumC5683r("LONG_OR_DOUBLE", 2) { // from class: com.google.gson.r.c
            {
                a aVar2 = null;
            }

            /* JADX INFO: renamed from: f */
            private Number m28337f(String str, C1803a c1803a) throws C1806d {
                try {
                    Double dValueOf = Double.valueOf(str);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!c1803a.m8615Z()) {
                            throw new C1806d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c1803a.mo8612V());
                        }
                    }
                    return dValueOf;
                } catch (NumberFormatException e9) {
                    throw new C5676k("Cannot parse " + str + "; at path " + c1803a.mo8612V(), e9);
                }
            }

            @Override // com.google.gson.InterfaceC5684s
            /* JADX INFO: renamed from: b */
            public Number mo28335b(C1803a c1803a) throws IOException {
                String strMo8610M0 = c1803a.mo8610M0();
                if (strMo8610M0.indexOf(46) >= 0) {
                    return m28337f(strMo8610M0, c1803a);
                }
                try {
                    return Long.valueOf(Long.parseLong(strMo8610M0));
                } catch (NumberFormatException unused) {
                    return m28337f(strMo8610M0, c1803a);
                }
            }
        };
        f24722p = enumC5683r2;
        EnumC5683r enumC5683r3 = new EnumC5683r("BIG_DECIMAL", 3) { // from class: com.google.gson.r.d
            {
                a aVar2 = null;
            }

            @Override // com.google.gson.InterfaceC5684s
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public BigDecimal mo28335b(C1803a c1803a) throws IOException {
                String strMo8610M0 = c1803a.mo8610M0();
                try {
                    return AbstractC1558i.m7359b(strMo8610M0);
                } catch (NumberFormatException e9) {
                    throw new C5676k("Cannot parse " + strMo8610M0 + "; at path " + c1803a.mo8612V(), e9);
                }
            }
        };
        f24723q = enumC5683r3;
        f24724r = new EnumC5683r[]{aVar, enumC5683r, enumC5683r2, enumC5683r3};
    }

    private EnumC5683r(String str, int i8) {
        super(str, i8);
    }

    public static EnumC5683r valueOf(String str) {
        return (EnumC5683r) Enum.valueOf(EnumC5683r.class, str);
    }

    public static EnumC5683r[] values() {
        return (EnumC5683r[]) f24724r.clone();
    }

    /* synthetic */ EnumC5683r(String str, int i8, a aVar) {
        this(str, i8);
    }
}
