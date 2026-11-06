package p156R2;

import java.io.IOException;

/* JADX INFO: renamed from: R2.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2252e extends IOException {

    /* JADX INFO: renamed from: n */
    private final int f9564n;

    public C2252e(int i8) {
        this("Http request failed", i8);
    }

    public C2252e(String str, int i8) {
        this(str, i8, null);
    }

    public C2252e(String str, int i8, Throwable th) {
        super(str + ", status code: " + i8, th);
        this.f9564n = i8;
    }
}
