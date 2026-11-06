package p211X3;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p239a4.AbstractBinderC3268q0;
import p239a4.AbstractC3261n;
import p239a4.InterfaceC3221L;
import p292f4.BinderC6072b;
import p292f4.InterfaceC6071a;

/* JADX INFO: renamed from: X3.A */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractBinderC2819A extends AbstractBinderC3268q0 {

    /* JADX INFO: renamed from: d */
    private final int f11837d;

    protected AbstractBinderC2819A(byte[] bArr) {
        AbstractC3261n.m14634a(bArr.length == 25);
        this.f11837d = Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: i */
    protected static byte[] m13311i(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e9) {
            throw new AssertionError(e9);
        }
    }

    @Override // p239a4.InterfaceC3221L
    /* JADX INFO: renamed from: b */
    public final int mo13312b() {
        return this.f11837d;
    }

    /* JADX INFO: renamed from: c0 */
    abstract byte[] mo13313c0();

    @Override // p239a4.InterfaceC3221L
    /* JADX INFO: renamed from: d */
    public final InterfaceC6071a mo13314d() {
        return BinderC6072b.m30588c0(mo13313c0());
    }

    public final boolean equals(Object obj) {
        InterfaceC6071a interfaceC6071aMo13314d;
        if (obj != null && (obj instanceof InterfaceC3221L)) {
            try {
                InterfaceC3221L interfaceC3221L = (InterfaceC3221L) obj;
                if (interfaceC3221L.mo13312b() == this.f11837d && (interfaceC6071aMo13314d = interfaceC3221L.mo13314d()) != null) {
                    return Arrays.equals(mo13313c0(), (byte[]) BinderC6072b.m30589i(interfaceC6071aMo13314d));
                }
                return false;
            } catch (RemoteException e9) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e9);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f11837d;
    }
}
