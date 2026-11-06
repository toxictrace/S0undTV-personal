package com.airbnb.lottie;

import android.os.Build;
import java.util.HashSet;
import p084J2.AbstractC1268g;
import p447w2.EnumC7710u;

/* JADX INFO: renamed from: com.airbnb.lottie.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4415p {

    /* JADX INFO: renamed from: a */
    private final HashSet f20531a = new HashSet();

    C4415p() {
    }

    /* JADX INFO: renamed from: a */
    public boolean m23141a(EnumC7710u enumC7710u, boolean z8) {
        if (!z8) {
            return this.f20531a.remove(enumC7710u);
        }
        if (Build.VERSION.SDK_INT >= enumC7710u.f33085n) {
            return this.f20531a.add(enumC7710u);
        }
        AbstractC1268g.m5461c(String.format("%s is not supported pre SDK %d", enumC7710u.name(), Integer.valueOf(enumC7710u.f33085n)));
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23142b(EnumC7710u enumC7710u) {
        return this.f20531a.contains(enumC7710u);
    }
}
