package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import p292f4.InterfaceC6071a;
import p331j4.AbstractC6475a;
import p331j4.AbstractC6479e;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4503n extends AbstractC6475a implements IInterface {
    C4503n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC6071a m23500c0(InterfaceC6071a interfaceC6071a, String str, int i8, InterfaceC6071a interfaceC6071a2) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(i8);
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a2);
        Parcel parcelM31766a = m31766a(3, parcelM31767h);
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC6071a m23501i(InterfaceC6071a interfaceC6071a, String str, int i8, InterfaceC6071a interfaceC6071a2) {
        Parcel parcelM31767h = m31767h();
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a);
        parcelM31767h.writeString(str);
        parcelM31767h.writeInt(i8);
        AbstractC6479e.m31772d(parcelM31767h, interfaceC6071a2);
        Parcel parcelM31766a = m31766a(2, parcelM31767h);
        InterfaceC6071a interfaceC6071aM30587h = InterfaceC6071a.a.m30587h(parcelM31766a.readStrongBinder());
        parcelM31766a.recycle();
        return interfaceC6071aM30587h;
    }
}
