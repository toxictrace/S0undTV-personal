package p229Z3;

import android.support.v4.media.session.AbstractC3307b;
import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import p220Y3.C2955b;
import p386p4.C6896m;

/* JADX INFO: renamed from: Z3.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3102p {

    /* JADX INFO: renamed from: a */
    private final Map f12820a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    private final Map f12821b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: f */
    private final void m14174f(boolean z8, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f12820a) {
            map = new HashMap(this.f12820a);
        }
        synchronized (this.f12821b) {
            map2 = new HashMap(this.f12821b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z8 || ((Boolean) entry.getValue()).booleanValue()) {
                AbstractC3307b.m14783a(entry.getKey());
                throw null;
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z8 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C6896m) entry2.getKey()).m32785c(new C2955b(status));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    final void m14175b(C6896m c6896m, boolean z8) {
        this.f12821b.put(c6896m, Boolean.valueOf(z8));
        c6896m.m32783a().mo32760c(new C3101o(this, c6896m));
    }

    /* JADX INFO: renamed from: c */
    final void m14176c(int i8, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i8 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i8 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        m14174f(true, new Status(20, sb.toString()));
    }

    /* JADX INFO: renamed from: d */
    public final void m14177d() {
        m14174f(false, C3091e.f12790C);
    }

    /* JADX INFO: renamed from: e */
    final boolean m14178e() {
        return (this.f12820a.isEmpty() && this.f12821b.isEmpty()) ? false : true;
    }
}
