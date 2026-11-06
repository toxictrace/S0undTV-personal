package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractC4639P;
import com.google.android.gms.internal.measurement.AbstractC4665S;
import java.util.ArrayList;
import java.util.List;
import p358m4.C6640N;
import p358m4.C6643a;
import p358m4.InterfaceC6646d;
import p358m4.InterfaceC6649g;
import p358m4.InterfaceC6652j;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5193e2 extends AbstractC4639P implements InterfaceC6646d {
    C5193e2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: B */
    public final void mo25460B(C5015G c5015g, C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c5015g);
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(1, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: D */
    public final void mo25461D(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(6, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: E */
    public final void mo25462E(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(26, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: G */
    public final void mo25463G(C4982B6 c4982b6, C5206g c5206g) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        AbstractC4665S.m23985c(parcelM23916h, c5206g);
        m23917i(30, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: H */
    public final byte[] mo25464H(C5015G c5015g, String str) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c5015g);
        parcelM23916h.writeString(str);
        Parcel parcelM23914a = m23914a(9, parcelM23916h);
        byte[] bArrCreateByteArray = parcelM23914a.createByteArray();
        parcelM23914a.recycle();
        return bArrCreateByteArray;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: J */
    public final void mo25465J(C5333v6 c5333v6, C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c5333v6);
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(2, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: K */
    public final C6643a mo25466K(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        Parcel parcelM23914a = m23914a(21, parcelM23916h);
        C6643a c6643a = (C6643a) AbstractC4665S.m23984b(parcelM23914a, C6643a.CREATOR);
        parcelM23914a.recycle();
        return c6643a;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: L */
    public final void mo25467L(Bundle bundle, C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(19, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: N */
    public final void mo25468N(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(4, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: Q */
    public final void mo25469Q(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(27, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: T */
    public final List mo25470T(String str, String str2, boolean z8, C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        int i8 = AbstractC4665S.f21158b;
        parcelM23916h.writeInt(z8 ? 1 : 0);
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        Parcel parcelM23914a = m23914a(14, parcelM23916h);
        ArrayList arrayListCreateTypedArrayList = parcelM23914a.createTypedArrayList(C5333v6.CREATOR);
        parcelM23914a.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: U */
    public final String mo25471U(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        Parcel parcelM23914a = m23914a(11, parcelM23916h);
        String string = parcelM23914a.readString();
        parcelM23914a.recycle();
        return string;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: V */
    public final List mo25472V(String str, String str2, C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        Parcel parcelM23914a = m23914a(16, parcelM23916h);
        ArrayList arrayListCreateTypedArrayList = parcelM23914a.createTypedArrayList(C5222i.CREATOR);
        parcelM23914a.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: Y */
    public final void mo25473Y(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(20, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: Z */
    public final void mo25474Z(C4982B6 c4982b6, C6640N c6640n, InterfaceC6652j interfaceC6652j) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        AbstractC4665S.m23985c(parcelM23916h, c6640n);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC6652j);
        m23917i(29, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: j */
    public final List mo25475j(String str, String str2, String str3, boolean z8) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(null);
        parcelM23916h.writeString(str2);
        parcelM23916h.writeString(str3);
        int i8 = AbstractC4665S.f21158b;
        parcelM23916h.writeInt(z8 ? 1 : 0);
        Parcel parcelM23914a = m23914a(15, parcelM23916h);
        ArrayList arrayListCreateTypedArrayList = parcelM23914a.createTypedArrayList(C5333v6.CREATOR);
        parcelM23914a.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: l */
    public final void mo25476l(C5222i c5222i, C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c5222i);
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(12, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: r */
    public final void mo25477r(long j8, String str, String str2, String str3) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeLong(j8);
        parcelM23916h.writeString(str);
        parcelM23916h.writeString(str2);
        parcelM23916h.writeString(str3);
        m23917i(10, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: s */
    public final void mo25478s(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(18, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: u */
    public final List mo25479u(String str, String str2, String str3) {
        Parcel parcelM23916h = m23916h();
        parcelM23916h.writeString(null);
        parcelM23916h.writeString(str2);
        parcelM23916h.writeString(str3);
        Parcel parcelM23914a = m23914a(17, parcelM23916h);
        ArrayList arrayListCreateTypedArrayList = parcelM23914a.createTypedArrayList(C5222i.CREATOR);
        parcelM23914a.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: x */
    public final void mo25480x(C4982B6 c4982b6) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        m23917i(25, parcelM23916h);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: y */
    public final void mo25481y(C4982B6 c4982b6, Bundle bundle, InterfaceC6649g interfaceC6649g) {
        Parcel parcelM23916h = m23916h();
        AbstractC4665S.m23985c(parcelM23916h, c4982b6);
        AbstractC4665S.m23985c(parcelM23916h, bundle);
        AbstractC4665S.m23986d(parcelM23916h, interfaceC6649g);
        m23917i(31, parcelM23916h);
    }
}
