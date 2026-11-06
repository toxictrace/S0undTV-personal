package com.google.android.gms.dynamite;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.dynamite.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4495f implements DynamiteModule.InterfaceC4489b {
    C4495f() {
    }

    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC4489b
    /* JADX INFO: renamed from: a */
    public final DynamiteModule.InterfaceC4489b.b mo23490a(Context context, String str, DynamiteModule.InterfaceC4489b.a aVar) {
        DynamiteModule.InterfaceC4489b.b bVar = new DynamiteModule.InterfaceC4489b.b();
        int iMo23491a = aVar.mo23491a(context, str, false);
        bVar.f20910b = iMo23491a;
        bVar.f20911c = iMo23491a != 0 ? 1 : 0;
        return bVar;
    }
}
