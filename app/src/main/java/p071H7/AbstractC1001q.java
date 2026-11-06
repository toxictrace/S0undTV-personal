package p071H7;

import p035D7.InterfaceC0368d;
import p160R6.C2272d;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: H7.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1001q {
    /* JADX INFO: renamed from: a */
    public static final C0999o m4348a(Number number, String str) {
        AbstractC6232n.m31003e(number, "value");
        AbstractC6232n.m31003e(str, "output");
        return new C0999o("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m4355h(str, 0, 1, null)));
    }

    /* JADX INFO: renamed from: b */
    public static final C0999o m4349b(InterfaceC0368d interfaceC0368d) {
        AbstractC6232n.m31003e(interfaceC0368d, "keyDescriptor");
        return new C0999o("Value of type '" + interfaceC0368d.mo1624a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + interfaceC0368d.mo1627e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: c */
    public static final C0997m m4350c(int i8, String str) {
        AbstractC6232n.m31003e(str, "message");
        if (i8 >= 0) {
            str = "Unexpected JSON token at offset " + i8 + ": " + str;
        }
        return new C0997m(str);
    }

    /* JADX INFO: renamed from: d */
    public static final C0997m m4351d(int i8, String str, CharSequence charSequence) {
        AbstractC6232n.m31003e(str, "message");
        AbstractC6232n.m31003e(charSequence, "input");
        return m4350c(i8, str + "\nJSON input: " + ((Object) m4354g(charSequence, i8)));
    }

    /* JADX INFO: renamed from: e */
    public static final Void m4352e(AbstractC0985a abstractC0985a, String str) {
        AbstractC6232n.m31003e(abstractC0985a, "<this>");
        AbstractC6232n.m31003e(str, "entity");
        abstractC0985a.m4303u("Trailing comma before the end of JSON " + str, abstractC0985a.f3916a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw new C2272d();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Void m4353f(AbstractC0985a abstractC0985a, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = "object";
        }
        return m4352e(abstractC0985a, str);
    }

    /* JADX INFO: renamed from: g */
    public static final CharSequence m4354g(CharSequence charSequence, int i8) {
        AbstractC6232n.m31003e(charSequence, "<this>");
        if (charSequence.length() >= 200) {
            if (i8 != -1) {
                int i9 = i8 - 30;
                int i10 = i8 + 30;
                return (i9 <= 0 ? "" : ".....") + charSequence.subSequence(AbstractC6584d.m32088b(i9, 0), AbstractC6584d.m32090d(i10, charSequence.length())).toString() + (i10 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ CharSequence m4355h(CharSequence charSequence, int i8, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i8 = -1;
        }
        return m4354g(charSequence, i8);
    }

    /* JADX INFO: renamed from: i */
    public static final Void m4356i(AbstractC0985a abstractC0985a, Number number) {
        AbstractC6232n.m31003e(abstractC0985a, "<this>");
        AbstractC6232n.m31003e(number, "result");
        AbstractC0985a.m4281v(abstractC0985a, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new C2272d();
    }
}
