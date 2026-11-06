package p286e8;

import java.util.GregorianCalendar;

/* JADX INFO: renamed from: e8.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6046v {

    /* JADX INFO: renamed from: a */
    private static final byte[] f27154a = new byte[0];

    /* JADX INFO: renamed from: a */
    public static final long m30510a(int i8, int i9, int i10, int i11, int i12, int i13) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(14, 0);
        gregorianCalendar.set(i8, i9 - 1, i10, i11, i12, i13);
        return gregorianCalendar.getTime().getTime();
    }

    /* JADX INFO: renamed from: b */
    public static final byte[] m30511b() {
        return f27154a;
    }
}
