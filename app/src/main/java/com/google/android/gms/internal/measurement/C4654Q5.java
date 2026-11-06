package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4654Q5 extends AbstractC4688U5 {
    C4654Q5() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC4688U5
    /* JADX INFO: renamed from: a */
    public final void mo23951a() {
        if (!m24031b()) {
            if (m24032c() > 0) {
                AbstractC3307b.m14783a(((C4662R5) m24033d(0)).m23980b());
                throw null;
            }
            Iterator it = m24034e().iterator();
            if (it.hasNext()) {
                AbstractC3307b.m14783a(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.mo23951a();
    }
}
