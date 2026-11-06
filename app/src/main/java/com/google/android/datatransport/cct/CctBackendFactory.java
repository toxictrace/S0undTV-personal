package com.google.android.datatransport.cct;

import androidx.annotation.Keep;
import p085J3.AbstractC1295h;
import p085J3.InterfaceC1291d;
import p085J3.InterfaceC1300m;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public class CctBackendFactory implements InterfaceC1291d {
    @Override // p085J3.InterfaceC1291d
    public InterfaceC1300m create(AbstractC1295h abstractC1295h) {
        return new C4461d(abstractC1295h.mo5560b(), abstractC1295h.mo5563e(), abstractC1295h.mo5562d());
    }
}
