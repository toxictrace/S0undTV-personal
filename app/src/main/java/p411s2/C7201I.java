package p411s2;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C4214a;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import java.util.UUID;
import p295f7.InterfaceC6112a;
import p320i2.AbstractC6339u;
import p320i2.AbstractC6340v;
import p320i2.C6329k;
import p320i2.InterfaceC6330l;
import p393q2.InterfaceC6946a;
import p402r2.AbstractC7126z;
import p402r2.C7123w;
import p402r2.InterfaceC7124x;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: s2.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7201I implements InterfaceC6330l {

    /* JADX INFO: renamed from: d */
    private static final String f31345d = AbstractC6340v.m31331i("WMFgUpdater");

    /* JADX INFO: renamed from: a */
    private final InterfaceC7330c f31346a;

    /* JADX INFO: renamed from: b */
    final InterfaceC6946a f31347b;

    /* JADX INFO: renamed from: c */
    final InterfaceC7124x f31348c;

    public C7201I(WorkDatabase workDatabase, InterfaceC6946a interfaceC6946a, InterfaceC7330c interfaceC7330c) {
        this.f31347b = interfaceC6946a;
        this.f31346a = interfaceC7330c;
        this.f31348c = workDatabase.mo22088f0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m33962b(C7201I c7201i, UUID uuid, C6329k c6329k, Context context) {
        c7201i.getClass();
        String string = uuid.toString();
        C7123w c7123wMo33592s = c7201i.f31348c.mo33592s(string);
        if (c7123wMo33592s == null || c7123wMo33592s.f31016b.m31237f()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        c7201i.f31347b.mo31654a(string, c6329k);
        context.startService(C4214a.m22167c(context, AbstractC7126z.m33605a(c7123wMo33592s), c6329k));
        return null;
    }

    @Override // p320i2.InterfaceC6330l
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC5571h mo31312a(final Context context, final UUID uuid, final C6329k c6329k) {
        return AbstractC6339u.m31321f(this.f31346a.mo34563c(), "setForegroundAsync", new InterfaceC6112a() { // from class: s2.H
            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: c */
            public final Object mo1354c() {
                return C7201I.m33962b(this.f31341n, uuid, c6329k, context);
            }
        });
    }
}
