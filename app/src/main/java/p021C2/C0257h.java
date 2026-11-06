package p021C2;

/* JADX INFO: renamed from: C2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0257h {

    /* JADX INFO: renamed from: a */
    private final String f1010a;

    /* JADX INFO: renamed from: b */
    public final float f1011b;

    /* JADX INFO: renamed from: c */
    public final float f1012c;

    public C0257h(String str, float f9, float f10) {
        this.f1010a = str;
        this.f1012c = f10;
        this.f1011b = f9;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1093a(String str) {
        if (this.f1010a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f1010a.endsWith("\r")) {
            String str2 = this.f1010a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
