package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import p006A5.AbstractC0030h;
import p169S6.AbstractC2370p;
import p194V4.C2614c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
@Keep
public final class FirebaseCommonLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2614c> getComponents() {
        return AbstractC2370p.m11030d(AbstractC0030h.m84b("fire-core-ktx", "21.0.0"));
    }
}
