package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4497h implements DynamiteModule.InterfaceC4489b {
    C4497h() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC4489b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC4489b.b mo23490a(Context context, String str, DynamiteModule.InterfaceC4489b.a aVar) {
        int iMo23491a;
        DynamiteModule.InterfaceC4489b.b bVar = new DynamiteModule.InterfaceC4489b.b();
        int iMo23492b = aVar.mo23492b(context, str);
        bVar.f20909a = iMo23492b;
        int i8 = 1;
        int i9 = 0;
        if (iMo23492b != 0) {
            iMo23491a = aVar.mo23491a(context, str, false);
            bVar.f20910b = iMo23491a;
        } else {
            iMo23491a = aVar.mo23491a(context, str, true);
            bVar.f20910b = iMo23491a;
        }
        int i10 = bVar.f20909a;
        if (i10 == 0) {
            if (iMo23491a == 0) {
                i8 = 0;
            }
            bVar.f20911c = i8;
            return bVar;
        }
        i9 = i10;
        if (i9 >= iMo23491a) {
            i8 = -1;
        }
        bVar.f20911c = i8;
        return bVar;
    }
}
