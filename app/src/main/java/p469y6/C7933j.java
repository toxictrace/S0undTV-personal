package p469y6;

import org.joda.time.DateTime;
import org.joda.time.Period;
import org.joda.time.Seconds;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.PeriodFormatter;
import org.joda.time.format.PeriodFormatterBuilder;

/* JADX INFO: renamed from: y6.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7933j {

    /* JADX INFO: renamed from: a */
    private int f35190a;

    /* JADX INFO: renamed from: b */
    private long f35191b;

    /* JADX INFO: renamed from: c */
    private int f35192c;

    /* JADX INFO: renamed from: d */
    private String f35193d;

    /* JADX INFO: renamed from: e */
    private String f35194e;

    /* JADX INFO: renamed from: f */
    private String f35195f;

    /* JADX INFO: renamed from: g */
    private String f35196g;

    /* JADX INFO: renamed from: h */
    private int f35197h;

    /* JADX INFO: renamed from: i */
    private String f35198i;

    /* JADX INFO: renamed from: j */
    private String f35199j;

    /* JADX INFO: renamed from: k */
    private String f35200k;

    /* JADX INFO: renamed from: l */
    private int f35201l;

    /* JADX INFO: renamed from: m */
    private String f35202m;

    /* JADX INFO: renamed from: A */
    public void m37226A(String str) {
        this.f35200k = str;
    }

    /* JADX INFO: renamed from: B */
    public void m37227B(String str) {
        this.f35195f = str;
    }

    /* JADX INFO: renamed from: C */
    public void m37228C(int i8) {
        this.f35197h = i8;
    }

    /* JADX INFO: renamed from: a */
    public long m37229a() {
        return this.f35191b;
    }

    /* JADX INFO: renamed from: b */
    public String m37230b() {
        return this.f35199j;
    }

    /* JADX INFO: renamed from: c */
    public int m37231c() {
        return this.f35201l;
    }

    /* JADX INFO: renamed from: d */
    public String m37232d() {
        return this.f35198i;
    }

    /* JADX INFO: renamed from: e */
    public String m37233e() {
        return this.f35202m;
    }

    /* JADX INFO: renamed from: f */
    public String m37234f() {
        int i8 = this.f35192c;
        if (i8 == 0) {
            return "N/A";
        }
        Period period = new Period(Seconds.seconds(i8));
        PeriodFormatter formatter = new PeriodFormatterBuilder().printZeroAlways().minimumPrintedDigits(2).appendHours().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendMinutes().appendSeparator(":").printZeroAlways().minimumPrintedDigits(2).appendSeconds().toFormatter();
        return formatter != null ? formatter.print(period.normalizedStandard()) : "";
    }

    /* JADX INFO: renamed from: g */
    public int m37235g() {
        return this.f35190a;
    }

    /* JADX INFO: renamed from: h */
    public DateTime m37236h() {
        return DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ").parseDateTime(this.f35193d);
    }

    /* JADX INFO: renamed from: i */
    public String m37237i() {
        return this.f35193d;
    }

    /* JADX INFO: renamed from: j */
    public String m37238j() {
        return this.f35196g;
    }

    /* JADX INFO: renamed from: k */
    public int m37239k() {
        return this.f35192c;
    }

    /* JADX INFO: renamed from: l */
    public String m37240l() {
        return this.f35194e;
    }

    /* JADX INFO: renamed from: m */
    public String m37241m() {
        return this.f35200k;
    }

    /* JADX INFO: renamed from: n */
    public String m37242n() {
        return this.f35195f;
    }

    /* JADX INFO: renamed from: o */
    public int m37243o() {
        return this.f35197h;
    }

    /* JADX INFO: renamed from: p */
    public boolean m37244p() {
        return this.f35197h == this.f35192c;
    }

    /* JADX INFO: renamed from: q */
    public void m37245q(long j8) {
        this.f35191b = j8;
    }

    /* JADX INFO: renamed from: r */
    public void m37246r(String str) {
        this.f35199j = str;
    }

    /* JADX INFO: renamed from: s */
    public void m37247s(int i8) {
        this.f35201l = i8;
    }

    /* JADX INFO: renamed from: t */
    public void m37248t(String str) {
        this.f35198i = str;
    }

    /* JADX INFO: renamed from: u */
    public void m37249u(String str) {
        this.f35202m = str;
    }

    /* JADX INFO: renamed from: v */
    public void m37250v(int i8) {
        this.f35190a = i8;
    }

    /* JADX INFO: renamed from: w */
    public void m37251w(String str) {
        this.f35193d = str;
    }

    /* JADX INFO: renamed from: x */
    public void m37252x(String str) {
        this.f35196g = str;
    }

    /* JADX INFO: renamed from: y */
    public void m37253y(int i8) {
        this.f35192c = i8;
    }

    /* JADX INFO: renamed from: z */
    public void m37254z(String str) {
        this.f35194e = str;
    }
}
