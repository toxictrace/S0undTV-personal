package p034D6;

import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.format.PeriodFormatterBuilder;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: D6.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0363m {

    /* JADX INFO: renamed from: a */
    private final String f1410a;

    /* JADX INFO: renamed from: b */
    private final long f1411b;

    /* JADX INFO: renamed from: c */
    private final long f1412c;

    /* JADX INFO: renamed from: d */
    private final String f1413d;

    public C0363m(String str, long j8, long j9, String str2) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(str2, "image");
        this.f1410a = str;
        this.f1411b = j8;
        this.f1412c = j9;
        this.f1413d = str2;
    }

    /* JADX INFO: renamed from: a */
    public final String m1614a() {
        String strPrint = new PeriodFormatterBuilder().printZeroAlways().minimumPrintedDigits(2).appendHours().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendMinutes().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendSeconds().toFormatter().print(new Period(0, 0, 0, (int) this.f1412c).normalizedStandard(PeriodType.time()));
        AbstractC6232n.m31002d(strPrint, "print(...)");
        return strPrint;
    }

    /* JADX INFO: renamed from: b */
    public final String m1615b() {
        return this.f1413d;
    }

    /* JADX INFO: renamed from: c */
    public final String m1616c() {
        return this.f1410a;
    }

    /* JADX INFO: renamed from: d */
    public final long m1617d() {
        return this.f1411b;
    }
}
