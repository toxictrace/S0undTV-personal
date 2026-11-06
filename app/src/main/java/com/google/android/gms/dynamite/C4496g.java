package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4496g implements DynamiteModule.InterfaceC4489b {
    C4496g() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b A[DONT_INVERT, PHI: r4
      0x001b: PHI (r4v2 int) = (r4v1 int), (r4v3 int) binds: [B:3:0x0014, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC4489b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC4489b.b mo23490a(Context context, String str, DynamiteModule.InterfaceC4489b.a aVar) {
        DynamiteModule.InterfaceC4489b.b bVar = new DynamiteModule.InterfaceC4489b.b();
        bVar.f20909a = aVar.mo23492b(context, str);
        int i8 = 1;
        int iMo23491a = aVar.mo23491a(context, str, true);
        bVar.f20910b = iMo23491a;
        int i9 = bVar.f20909a;
        if (i9 == 0) {
            i9 = 0;
            if (iMo23491a == 0) {
                i8 = 0;
            } else if (i9 >= iMo23491a) {
                i8 = -1;
            }
        } else if (i9 >= iMo23491a) {
            i8 = -1;
        }
        bVar.f20911c = i8;
        return bVar;
    }
}
