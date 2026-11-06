package p329j2;

import android.content.ContentValues;
import p182U1.InterfaceC2526a;
import p237a2.InterfaceC3145d;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: j2.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6438b implements InterfaceC2526a {
    @Override // p182U1.InterfaceC2526a
    /* JADX INFO: renamed from: a */
    public void mo12045a(InterfaceC3145d interfaceC3145d) {
        AbstractC6232n.m31003e(interfaceC3145d, "db");
        interfaceC3145d.mo12225B("UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0");
        ContentValues contentValues = new ContentValues(1);
        contentValues.put("last_enqueue_time", Long.valueOf(System.currentTimeMillis()));
        interfaceC3145d.mo12235i0("WorkSpec", 3, contentValues, "last_enqueue_time = 0 AND interval_duration <> 0 ", new Object[0]);
    }
}
