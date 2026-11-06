package p021C2;

import java.util.List;

/* JADX INFO: renamed from: C2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0253d {

    /* JADX INFO: renamed from: a */
    private final List f999a;

    /* JADX INFO: renamed from: b */
    private final char f1000b;

    /* JADX INFO: renamed from: c */
    private final double f1001c;

    /* JADX INFO: renamed from: d */
    private final double f1002d;

    /* JADX INFO: renamed from: e */
    private final String f1003e;

    /* JADX INFO: renamed from: f */
    private final String f1004f;

    public C0253d(List list, char c9, double d9, double d10, String str, String str2) {
        this.f999a = list;
        this.f1000b = c9;
        this.f1001c = d9;
        this.f1002d = d10;
        this.f1003e = str;
        this.f1004f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m1076c(char c9, String str, String str2) {
        return (((c9 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List m1077a() {
        return this.f999a;
    }

    /* JADX INFO: renamed from: b */
    public double m1078b() {
        return this.f1002d;
    }

    public int hashCode() {
        return m1076c(this.f1000b, this.f1004f, this.f1003e);
    }
}
