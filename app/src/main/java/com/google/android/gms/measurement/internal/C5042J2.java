package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC4891r7;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.J2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5042J2 implements InterfaceC4891r7 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C5085P2 f21923a;

    C5042J2(C5085P2 c5085p2) {
        Objects.requireNonNull(c5085p2);
        this.f21923a = c5085p2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4891r7
    /* JADX INFO: renamed from: a */
    public final void mo24761a(int i8, String str, List list, boolean z8, boolean z9) {
        C5273o2 c5273o2M25594v;
        int i9 = i8 - 1;
        if (i9 == 0) {
            c5273o2M25594v = this.f21923a.f21719a.mo25154a().m25594v();
        } else if (i9 != 1) {
            if (i9 == 3) {
                c5273o2M25594v = this.f21923a.f21719a.mo25154a().m25595w();
            } else if (i9 != 4) {
                c5273o2M25594v = this.f21923a.f21719a.mo25154a().m25593u();
            } else if (z8) {
                c5273o2M25594v = this.f21923a.f21719a.mo25154a().m25591s();
            } else {
                c5273o2M25594v = !z9 ? this.f21923a.f21719a.mo25154a().m25592t() : this.f21923a.f21719a.mo25154a().m25590r();
            }
        } else if (z8) {
            c5273o2M25594v = this.f21923a.f21719a.mo25154a().m25588p();
        } else {
            c5273o2M25594v = !z9 ? this.f21923a.f21719a.mo25154a().m25589q() : this.f21923a.f21719a.mo25154a().m25587o();
        }
        int size = list.size();
        if (size == 1) {
            c5273o2M25594v.m25571b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c5273o2M25594v.m25572c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c5273o2M25594v.m25570a(str);
        } else {
            c5273o2M25594v.m25573d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
