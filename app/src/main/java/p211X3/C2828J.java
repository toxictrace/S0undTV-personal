package p211X3;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import p239a4.AbstractBinderC3268q0;
import p251b4.AbstractC4252a;
import p251b4.AbstractC4254c;
import p292f4.BinderC6072b;
import p292f4.InterfaceC6071a;

/* JADX INFO: renamed from: X3.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2828J extends AbstractC4252a {
    public static final Parcelable.Creator<C2828J> CREATOR = new C2829K();

    /* JADX INFO: renamed from: n */
    private final String f11859n;

    /* JADX INFO: renamed from: o */
    private final AbstractBinderC2819A f11860o;

    /* JADX INFO: renamed from: p */
    private final boolean f11861p;

    /* JADX INFO: renamed from: q */
    private final boolean f11862q;

    C2828J(String str, AbstractBinderC2819A abstractBinderC2819A, boolean z8, boolean z9) {
        this.f11859n = str;
        this.f11860o = abstractBinderC2819A;
        this.f11861p = z8;
        this.f11862q = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        String str = this.f11859n;
        int iM22319a = AbstractC4254c.m22319a(parcel);
        AbstractC4254c.m22334p(parcel, 1, str, false);
        AbstractBinderC2819A abstractBinderC2819A = this.f11860o;
        if (abstractBinderC2819A == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            abstractBinderC2819A = null;
        }
        AbstractC4254c.m22327i(parcel, 2, abstractBinderC2819A, false);
        AbstractC4254c.m22321c(parcel, 3, this.f11861p);
        AbstractC4254c.m22321c(parcel, 4, this.f11862q);
        AbstractC4254c.m22320b(parcel, iM22319a);
    }

    C2828J(String str, IBinder iBinder, boolean z8, boolean z9) {
        this.f11859n = str;
        BinderC2820B binderC2820B = null;
        if (iBinder != null) {
            try {
                InterfaceC6071a interfaceC6071aMo13314d = AbstractBinderC3268q0.m14660h(iBinder).mo13314d();
                byte[] bArr = interfaceC6071aMo13314d == null ? null : (byte[]) BinderC6072b.m30589i(interfaceC6071aMo13314d);
                if (bArr != null) {
                    binderC2820B = new BinderC2820B(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e9) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e9);
            }
        }
        this.f11860o = binderC2820B;
        this.f11861p = z8;
        this.f11862q = z9;
    }
}
