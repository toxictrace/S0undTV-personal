package p082J0;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Build;
import android.os.SystemClock;
import java.util.List;
import java.util.Map;
import p010B0.AbstractC0144e0;
import p028D0.C0289i;
import p028D0.C0291k;
import p028D0.C0302v;
import p028D0.C0306z;
import p028D0.InterfaceC0287g;
import p104L4.AbstractC1549b;
import p145Q0.C2102y;

/* JADX INFO: renamed from: J0.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1184B {
    /* JADX INFO: renamed from: a */
    public static InterfaceC1201T.b m5231a(InterfaceC0287g interfaceC0287g, String str, byte[] bArr, Map map) throws Throwable {
        C0291k c0291k;
        C0306z c0306z = new C0306z(interfaceC0287g);
        C0291k c0291kM1240a = new C0291k.b().m1249j(str).m1244e(map).m1243d(2).m1242c(bArr).m1241b(1).m1240a();
        int i8 = 0;
        C0291k c0291kM1240a2 = c0291kM1240a;
        while (true) {
            try {
                C0289i c0289i = new C0289i(c0306z, c0291kM1240a2);
                try {
                    byte[] bArrM7293b = AbstractC1549b.m7293b(c0289i);
                    c0291k = c0291kM1240a;
                    try {
                        InterfaceC1201T.b bVarM5298c = new InterfaceC1201T.b.a(bArrM7293b).m5299d(new C2102y.b(-1L, c0291k, SystemClock.elapsedRealtime()).m10051o(c0306z.m1289r()).m10049m(c0306z.m1290s()).m10046j(bArrM7293b.length).m10045i()).m5298c();
                        AbstractC0144e0.m408m(c0289i);
                        return bVarM5298c;
                    } catch (C0302v e9) {
                        e = e9;
                        C0302v c0302v = e;
                        try {
                            String strM5233c = m5233c(c0302v, i8);
                            if (strM5233c == null) {
                                throw c0302v;
                            }
                            i8++;
                            c0291kM1240a2 = c0291kM1240a2.m1235a().m1249j(strM5233c).m1240a();
                            try {
                                AbstractC0144e0.m408m(c0289i);
                                c0291kM1240a = c0291k;
                            } catch (Exception e10) {
                                e = e10;
                                throw new C1202U(c0291k, c0306z.m1289r(), c0306z.mo1222i(), c0306z.m1288q(), e);
                            }
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            AbstractC0144e0.m408m(c0289i);
                            throw th2;
                        }
                    }
                } catch (C0302v e11) {
                    e = e11;
                    c0291k = c0291kM1240a;
                } catch (Throwable th3) {
                    th = th3;
                    Throwable th4 = th;
                    AbstractC0144e0.m408m(c0289i);
                    throw th4;
                }
                c0291kM1240a = c0291k;
            } catch (Exception e12) {
                e = e12;
                c0291k = c0291kM1240a;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m5232b(Throwable th, int i8) {
        if (th instanceof MediaDrm.MediaDrmStateException) {
            return AbstractC0144e0.m382d0(AbstractC0144e0.m385e0(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        }
        if (th instanceof MediaDrmResetException) {
            return 6006;
        }
        if ((th instanceof NotProvisionedException) || m5234d(th)) {
            return 6002;
        }
        if (th instanceof DeniedByServerException) {
            return 6007;
        }
        if (th instanceof C1203V) {
            return 6001;
        }
        if (th instanceof C1212h.e) {
            return 6003;
        }
        if (th instanceof C1200S) {
            return 6008;
        }
        if (i8 == 1) {
            return 6006;
        }
        if (i8 == 2) {
            return 6004;
        }
        if (i8 == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: c */
    private static String m5233c(C0302v c0302v, int i8) {
        Map map;
        List list;
        int i9 = c0302v.f1159q;
        if ((i9 != 307 && i9 != 308) || i8 >= 5 || (map = c0302v.f1161s) == null || (list = (List) map.get("Location")) == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m5234d(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/NotProvisionedException;.<init>(");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m5235e(Throwable th) {
        return Build.VERSION.SDK_INT == 34 && (th instanceof NoSuchMethodError) && th.getMessage() != null && th.getMessage().contains("Landroid/media/ResourceBusyException;.<init>(");
    }
}
