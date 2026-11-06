package p028D0;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: D0.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0302v extends C0300t {

    /* JADX INFO: renamed from: q */
    public final int f1159q;

    /* JADX INFO: renamed from: r */
    public final String f1160r;

    /* JADX INFO: renamed from: s */
    public final Map f1161s;

    /* JADX INFO: renamed from: t */
    public final byte[] f1162t;

    public C0302v(int i8, String str, IOException iOException, Map map, C0291k c0291k, byte[] bArr) {
        super("Response code: " + i8, iOException, c0291k, 2004, 1);
        this.f1159q = i8;
        this.f1160r = str;
        this.f1161s = map;
        this.f1162t = bArr;
    }
}
