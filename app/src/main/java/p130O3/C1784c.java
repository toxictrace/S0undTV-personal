package p130O3;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p058G3.InterfaceC0710j;
import p076I3.AbstractC1122i;
import p076I3.AbstractC1129p;
import p076I3.C1134u;
import p085J3.InterfaceC1292e;
import p085J3.InterfaceC1300m;
import p139P3.InterfaceC1971x;
import p148Q3.InterfaceC2150d;
import p157R3.InterfaceC2262b;

/* JADX INFO: renamed from: O3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1784c implements InterfaceC1786e {

    /* JADX INFO: renamed from: f */
    private static final Logger f7898f = Logger.getLogger(C1134u.class.getName());

    /* JADX INFO: renamed from: a */
    private final InterfaceC1971x f7899a;

    /* JADX INFO: renamed from: b */
    private final Executor f7900b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1292e f7901c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2150d f7902d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2262b f7903e;

    public C1784c(Executor executor, InterfaceC1292e interfaceC1292e, InterfaceC1971x interfaceC1971x, InterfaceC2150d interfaceC2150d, InterfaceC2262b interfaceC2262b) {
        this.f7900b = executor;
        this.f7901c = interfaceC1292e;
        this.f7899a = interfaceC1971x;
        this.f7902d = interfaceC2150d;
        this.f7903e = interfaceC2262b;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m8513b(C1784c c1784c, AbstractC1129p abstractC1129p, AbstractC1122i abstractC1122i) {
        c1784c.f7902d.mo10225g0(abstractC1129p, abstractC1122i);
        c1784c.f7899a.mo9365a(abstractC1129p, 1);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8514c(final C1784c c1784c, final AbstractC1129p abstractC1129p, InterfaceC0710j interfaceC0710j, AbstractC1122i abstractC1122i) {
        c1784c.getClass();
        try {
            InterfaceC1300m interfaceC1300mMo5564a = c1784c.f7901c.mo5564a(abstractC1129p.mo5031b());
            if (interfaceC1300mMo5564a == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC1129p.mo5031b());
                f7898f.warning(str);
                interfaceC0710j.mo3177a(new IllegalArgumentException(str));
            } else {
                final AbstractC1122i abstractC1122iMo5583b = interfaceC1300mMo5564a.mo5583b(abstractC1122i);
                c1784c.f7903e.mo10222a(new InterfaceC2262b.a() { // from class: O3.b
                    @Override // p157R3.InterfaceC2262b.a
                    /* JADX INFO: renamed from: f */
                    public final Object mo8512f() {
                        return C1784c.m8513b(this.f7895a, abstractC1129p, abstractC1122iMo5583b);
                    }
                });
                interfaceC0710j.mo3177a(null);
            }
        } catch (Exception e9) {
            f7898f.warning("Error scheduling event " + e9.getMessage());
            interfaceC0710j.mo3177a(e9);
        }
    }

    @Override // p130O3.InterfaceC1786e
    /* JADX INFO: renamed from: a */
    public void mo8515a(final AbstractC1129p abstractC1129p, final AbstractC1122i abstractC1122i, final InterfaceC0710j interfaceC0710j) {
        this.f7900b.execute(new Runnable() { // from class: O3.a
            @Override // java.lang.Runnable
            public final void run() {
                C1784c.m8514c(this.f7891n, abstractC1129p, interfaceC0710j, abstractC1122i);
            }
        });
    }
}
