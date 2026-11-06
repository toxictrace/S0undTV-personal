package p028D0;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import p086J4.AbstractC1303c;

/* JADX INFO: renamed from: D0.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0300t extends C0288h {

    /* JADX INFO: renamed from: o */
    public final C0291k f1156o;

    /* JADX INFO: renamed from: p */
    public final int f1157p;

    public C0300t(C0291k c0291k, int i8, int i9) {
        super(m1279a(i8, i9));
        this.f1156o = c0291k;
        this.f1157p = i9;
    }

    /* JADX INFO: renamed from: a */
    private static int m1279a(int i8, int i9) {
        if (i8 == 2000 && i9 == 1) {
            return 2001;
        }
        return i8;
    }

    /* JADX INFO: renamed from: b */
    public static C0300t m1280b(IOException iOException, C0291k c0291k, int i8) {
        int i9;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i9 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i9 = 1004;
        } else {
            i9 = (message == null || !AbstractC1303c.m5596f(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i9 == 2007 ? new C0298r(iOException, c0291k) : new C0300t(iOException, c0291k, i9, i8);
    }

    public C0300t(String str, C0291k c0291k, int i8, int i9) {
        super(str, m1279a(i8, i9));
        this.f1156o = c0291k;
        this.f1157p = i9;
    }

    public C0300t(IOException iOException, C0291k c0291k, int i8, int i9) {
        super(iOException, m1279a(i8, i9));
        this.f1156o = c0291k;
        this.f1157p = i9;
    }

    public C0300t(String str, IOException iOException, C0291k c0291k, int i8, int i9) {
        super(str, iOException, m1279a(i8, i9));
        this.f1156o = c0291k;
        this.f1157p = i9;
    }
}
