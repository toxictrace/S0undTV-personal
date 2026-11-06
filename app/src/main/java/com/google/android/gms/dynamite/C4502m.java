package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p292f4.InterfaceC6071a;
import p331j4.AbstractC6475a;
import p331j4.AbstractC6479e;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4502m extends AbstractC6475a implements IInterface {
    C4502m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    /* JADX INFO: renamed from: c0 */
    public final int m23493c0(InterfaceC6071a interfaceC6071a, String str, boolean z8) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(z8 ? 1 : 0);
        Parcel parcelM31766a = m31766a(3, parcelM31767h);
        int i8 = parcelM31766a.readInt();
        parcelM31766a.recycle();
        return i8;
    }

    /* JADX INFO: renamed from: d0 */
    public final int m23494d0(InterfaceC6071a interfaceC6071a, String str, boolean z8) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(z8 ? 1 : 0);
        Parcel parcelM31766a = m31766a(5, parcelM31767h);
        int i8 = parcelM31766a.readInt();
        parcelM31766a.recycle();
        return i8;
    }

    /* JADX INFO: renamed from: e0 */
    public final InterfaceC6071a m23495e0(InterfaceC6071a interfaceC6071a, String str, int i8) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(i8);
        Parcel parcelM31766a = m31766a(2, parcelM31767h);
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }

    /* JADX INFO: renamed from: f0 */
    public final InterfaceC6071a m23496f0(InterfaceC6071a interfaceC6071a, String str, int i8, InterfaceC6071a interfaceC6071a2) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(i8);
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a2);
        Parcel parcelM31766a = m31766a(8, parcelM31767h);
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }

    /* JADX INFO: renamed from: g0 */
    public final InterfaceC6071a m23497g0(InterfaceC6071a interfaceC6071a, String str, int i8) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(i8);
        Parcel parcelM31766a = m31766a(4, parcelM31767h);
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }

    /* JADX INFO: renamed from: h0 */
    public final InterfaceC6071a m23498h0(InterfaceC6071a interfaceC6071a, String str, boolean z8, long j8) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(z8 ? 1 : 0);
        parcelM31767h.writeLong(j8);
        Parcel parcelM31766a = m31766a(7, parcelM31767h);
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }

    /* JADX INFO: renamed from: i */
    public final int m23499i() {
        Parcel parcelM31766a = m31766a(6, m31767h());
        int i8 = parcelM31766a.readInt();
        parcelM31766a.recycle();
        return i8;
    }
}
