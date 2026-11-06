package p389p7;

import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: p7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6924c {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final long m32900h(long j8, int i8) {
        return C6922a.m32876m((j8 << 1) + ((long) i8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final long m32901i(long j8) {
        return C6922a.m32876m((j8 << 1) + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final long m32902j(long j8) {
        return (-4611686018426L > j8 || j8 >= 4611686018427L) ? m32901i(AbstractC6584d.m32094h(j8, -4611686018427387903L, 4611686018427387903L)) : m32903k(m32905m(j8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final long m32903k(long j8) {
        return C6922a.m32876m(j8 << 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final long m32904l(long j8) {
        return (-4611686018426999999L > j8 || j8 >= 4611686018427000000L) ? m32901i(m32906n(j8)) : m32903k(j8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final long m32905m(long j8) {
        return j8 * ((long) 1000000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final long m32906n(long j8) {
        return j8 / ((long) 1000000);
    }

    /* JADX INFO: renamed from: o */
    public static final long m32907o(int i8, EnumC6925d enumC6925d) {
        AbstractC6232n.m31003e(enumC6925d, "unit");
        return enumC6925d.compareTo(EnumC6925d.SECONDS) <= 0 ? m32903k(AbstractC6926e.m32912b(i8, enumC6925d, EnumC6925d.NANOSECONDS)) : m32908p(i8, enumC6925d);
    }

    /* JADX INFO: renamed from: p */
    public static final long m32908p(long j8, EnumC6925d enumC6925d) {
        AbstractC6232n.m31003e(enumC6925d, "unit");
        EnumC6925d enumC6925d2 = EnumC6925d.NANOSECONDS;
        long jM32912b = AbstractC6926e.m32912b(4611686018426999999L, enumC6925d2, enumC6925d);
        return ((-jM32912b) > j8 || j8 > jM32912b) ? m32901i(AbstractC6584d.m32094h(AbstractC6926e.m32911a(j8, enumC6925d, EnumC6925d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m32903k(AbstractC6926e.m32912b(j8, enumC6925d, enumC6925d2));
    }
}
