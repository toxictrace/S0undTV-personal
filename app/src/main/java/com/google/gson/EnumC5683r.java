package com.google.gson;

import java.io.IOException;
import java.math.BigDecimal;
import p105L5.AbstractC1558i;
import p105L5.C1556g;
import p132O5.C1803a;
import p132O5.C1806d;

public enum EnumC5683r implements InterfaceC5684s {
    DOUBLE {
        @Override
        public Double mo28335b(C1803a reader) throws IOException {
            return Double.valueOf(reader.mo8624n0());
        }
    },
    LAZILY_PARSED_NUMBER {
        @Override
        public Number mo28335b(C1803a reader) throws IOException {
            return new C1556g(reader.mo8610M0());
        }
    },
    LONG_OR_DOUBLE {
        @Override
        public Number mo28335b(C1803a reader) throws IOException {
            String value = reader.mo8610M0();
            if (value.indexOf(46) >= 0) {
                return parseDouble(value, reader);
            }
            try {
                return Long.valueOf(Long.parseLong(value));
            } catch (NumberFormatException ignored) {
                return parseDouble(value, reader);
            }
        }

        private Number parseDouble(String value, C1803a reader) throws C1806d {
            try {
                Double parsed = Double.valueOf(value);
                if ((parsed.isInfinite() || parsed.isNaN()) && !reader.m8615Z()) {
                    throw new C1806d("JSON forbids NaN and infinities: "
                            + parsed + "; at path " + reader.mo8612V());
                }
                return parsed;
            } catch (NumberFormatException e) {
                throw new C5676k("Cannot parse " + value + "; at path "
                        + reader.mo8612V(), e);
            }
        }
    },
    BIG_DECIMAL {
        @Override
        public BigDecimal mo28335b(C1803a reader) throws IOException {
            String value = reader.mo8610M0();
            try {
                return AbstractC1558i.m7359b(value);
            } catch (NumberFormatException e) {
                throw new C5676k("Cannot parse " + value + "; at path "
                        + reader.mo8612V(), e);
            }
        }
    };

    public static final EnumC5683r f24720n = DOUBLE;
    public static final EnumC5683r f24721o = LAZILY_PARSED_NUMBER;
    public static final EnumC5683r f24722p = LONG_OR_DOUBLE;
    public static final EnumC5683r f24723q = BIG_DECIMAL;

    public abstract Number mo28335b(C1803a reader) throws IOException;
}
