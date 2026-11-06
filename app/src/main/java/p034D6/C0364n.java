package p034D6;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: D6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C0364n {

    /* JADX INFO: renamed from: e */
    public static final Map f1414e = new a();

    /* JADX INFO: renamed from: a */
    private String f1415a;

    /* JADX INFO: renamed from: b */
    private String f1416b;

    /* JADX INFO: renamed from: c */
    private String f1417c;

    /* JADX INFO: renamed from: d */
    private float f1418d;

    /* JADX INFO: renamed from: D6.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends HashMap {
        a() {
            put(0, Float.valueOf(0.0f));
            put(10, Float.valueOf(0.015848933f));
            put(20, Float.valueOf(0.031622775f));
            put(30, Float.valueOf(0.050118722f));
            put(40, Float.valueOf(0.07943282f));
            put(50, Float.valueOf(0.12589253f));
            put(60, Float.valueOf(0.19952624f));
            put(70, Float.valueOf(0.31622776f));
            put(80, Float.valueOf(0.5011872f));
            put(90, Float.valueOf(0.7943282f));
            put(100, Float.valueOf(1.0f));
        }
    }

    public C0364n(String str, String str2, String str3, float f9) {
        this.f1415a = str;
        this.f1416b = str2;
        this.f1417c = str3;
        this.f1418d = f9;
    }

    /* JADX INFO: renamed from: a */
    public String m1618a() {
        return this.f1417c;
    }

    /* JADX INFO: renamed from: b */
    public String m1619b() {
        return this.f1415a;
    }

    /* JADX INFO: renamed from: c */
    public String m1620c() {
        return this.f1416b;
    }

    /* JADX INFO: renamed from: d */
    public float m1621d() {
        return this.f1418d;
    }
}
