package p276d8;

import java.util.concurrent.locks.ReentrantLock;
import p305g7.AbstractC6232n;
import p379o7.C6807d;

/* JADX INFO: renamed from: d8.i0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5929i0 {
    /* JADX INFO: renamed from: a */
    public static final byte[] m29812a(String str) {
        AbstractC6232n.m31003e(str, "<this>");
        byte[] bytes = str.getBytes(C6807d.f29674b);
        AbstractC6232n.m31002d(bytes, "getBytes(...)");
        return bytes;
    }

    /* JADX INFO: renamed from: b */
    public static final ReentrantLock m29813b() {
        return new ReentrantLock();
    }

    /* JADX INFO: renamed from: c */
    public static final String m29814c(byte[] bArr) {
        AbstractC6232n.m31003e(bArr, "<this>");
        return new String(bArr, C6807d.f29674b);
    }
}
