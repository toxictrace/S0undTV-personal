package com.google.android.gms.internal.measurement;

import android.content.Context;
import p086J4.InterfaceC1321u;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.L3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4607L3 extends AbstractC4798h4 {

    /* JADX INFO: renamed from: a */
    private final Context f21016a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1321u f21017b;

    C4607L3(Context context, InterfaceC1321u interfaceC1321u) {
        this.f21016a = context;
        this.f21017b = interfaceC1321u;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4798h4
    /* JADX INFO: renamed from: a */
    final Context mo23769a() {
        return this.f21016a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4798h4
    /* JADX INFO: renamed from: b */
    final InterfaceC1321u mo23770b() {
        return this.f21017b;
    }

    public final boolean equals(Object obj) {
        InterfaceC1321u interfaceC1321u;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC4798h4) {
            AbstractC4798h4 abstractC4798h4 = (AbstractC4798h4) obj;
            if (this.f21016a.equals(abstractC4798h4.mo23769a()) && ((interfaceC1321u = this.f21017b) != null ? interfaceC1321u.equals(abstractC4798h4.mo23770b()) : abstractC4798h4.mo23770b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f21016a.hashCode() ^ 1000003;
        InterfaceC1321u interfaceC1321u = this.f21017b;
        return (iHashCode * 1000003) ^ (interfaceC1321u == null ? 0 : interfaceC1321u.hashCode());
    }

    public final String toString() {
        String string = this.f21016a.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f21017b);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb.append("FlagsContext{context=");
        sb.append(string);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }
}
