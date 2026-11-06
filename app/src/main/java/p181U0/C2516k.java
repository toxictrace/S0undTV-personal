package p181U0;

import java.io.FileNotFoundException;
import java.io.IOException;
import org.joda.time.DateTimeConstants;
import p028D0.C0288h;
import p028D0.C0298r;
import p028D0.C0302v;
import p463y0.C7849G;

/* JADX INFO: renamed from: U0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2516k implements InterfaceC2518m {

    /* JADX INFO: renamed from: a */
    private final int f10733a;

    public C2516k() {
        this(-1);
    }

    /* JADX INFO: renamed from: e */
    private boolean m11994e(Throwable th) {
        while (th != null) {
            if (m11995g(th)) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    /* JADX INFO: renamed from: g */
    private boolean m11995g(Throwable th) {
        if ((th instanceof C7849G) || (th instanceof FileNotFoundException) || (th instanceof C0298r) || (th instanceof C2520o.h)) {
            return true;
        }
        return (th instanceof C0288h) && ((C0288h) th).f1084n == 2008;
    }

    @Override // p181U0.InterfaceC2518m
    /* JADX INFO: renamed from: a */
    public long mo11996a(InterfaceC2518m.c cVar) {
        if (m11994e(cVar.f10743c)) {
            return -9223372036854775807L;
        }
        return Math.min((cVar.f10744d - 1) * DateTimeConstants.MILLIS_PER_SECOND, 5000);
    }

    @Override // p181U0.InterfaceC2518m
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo11997b(long j8) {
        AbstractC2517l.m12001a(this, j8);
    }

    @Override // p181U0.InterfaceC2518m
    /* JADX INFO: renamed from: c */
    public InterfaceC2518m.b mo11998c(InterfaceC2518m.a aVar, InterfaceC2518m.c cVar) {
        if (!m12000f(cVar.f10743c)) {
            return null;
        }
        if (aVar.f10738e) {
            if (aVar.m12002a(2)) {
                return new InterfaceC2518m.b(2, 60000L);
            }
            if (aVar.m12002a(1)) {
                return new InterfaceC2518m.b(1, 300000L);
            }
        } else {
            if (aVar.m12002a(1)) {
                return new InterfaceC2518m.b(1, 300000L);
            }
            if (aVar.m12002a(2)) {
                return new InterfaceC2518m.b(2, 60000L);
            }
        }
        return null;
    }

    @Override // p181U0.InterfaceC2518m
    /* JADX INFO: renamed from: d */
    public int mo11999d(int i8) {
        int i9 = this.f10733a;
        if (i9 == -1) {
            return i8 == 7 ? 6 : 3;
        }
        return i9;
    }

    /* JADX INFO: renamed from: f */
    protected boolean m12000f(IOException iOException) {
        if (!(iOException instanceof C0302v)) {
            return false;
        }
        int i8 = ((C0302v) iOException).f1159q;
        return i8 == 403 || i8 == 404 || i8 == 410 || i8 == 416 || i8 == 500 || i8 == 503;
    }

    public C2516k(int i8) {
        this.f10733a = i8;
    }
}
