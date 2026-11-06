package p463y0;

import java.io.IOException;

/* JADX INFO: renamed from: y0.G */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7849G extends IOException {

    /* JADX INFO: renamed from: n */
    public final boolean f34441n;

    /* JADX INFO: renamed from: o */
    public final int f34442o;

    protected C7849G(String str, Throwable th, boolean z8, int i8) {
        super(str, th);
        this.f34441n = z8;
        this.f34442o = i8;
    }

    /* JADX INFO: renamed from: a */
    public static C7849G m36770a(String str, Throwable th) {
        return new C7849G(str, th, true, 1);
    }

    /* JADX INFO: renamed from: b */
    public static C7849G m36771b(String str, Throwable th) {
        return new C7849G(str, th, true, 0);
    }

    /* JADX INFO: renamed from: c */
    public static C7849G m36772c(String str, Throwable th) {
        return new C7849G(str, th, true, 4);
    }

    /* JADX INFO: renamed from: d */
    public static C7849G m36773d(String str, Throwable th) {
        return new C7849G(str, th, true, 8);
    }

    /* JADX INFO: renamed from: e */
    public static C7849G m36774e(String str) {
        return new C7849G(str, null, false, 1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        String message = super.getMessage();
        StringBuilder sb = new StringBuilder();
        if (message != null) {
            str = message + " ";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append("{contentIsMalformed=");
        sb.append(this.f34441n);
        sb.append(", dataType=");
        sb.append(this.f34442o);
        sb.append("}");
        return sb.toString();
    }
}
