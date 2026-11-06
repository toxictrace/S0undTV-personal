package p384p2;

import android.content.Context;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p420t2.InterfaceC7330c;

/* JADX INFO: renamed from: p2.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6862o {

    /* JADX INFO: renamed from: a */
    private final Context f29822a;

    /* JADX INFO: renamed from: b */
    private final AbstractC6855h f29823b;

    /* JADX INFO: renamed from: c */
    private final C6850c f29824c;

    /* JADX INFO: renamed from: d */
    private final AbstractC6855h f29825d;

    /* JADX INFO: renamed from: e */
    private final AbstractC6855h f29826e;

    public C6862o(Context context, InterfaceC7330c interfaceC7330c, AbstractC6855h abstractC6855h, C6850c c6850c, AbstractC6855h abstractC6855h2, AbstractC6855h abstractC6855h3) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(interfaceC7330c, "taskExecutor");
        AbstractC6232n.m31003e(abstractC6855h, "batteryChargingTracker");
        AbstractC6232n.m31003e(c6850c, "batteryNotLowTracker");
        AbstractC6232n.m31003e(abstractC6855h2, "networkStateTracker");
        AbstractC6232n.m31003e(abstractC6855h3, "storageNotLowTracker");
        this.f29822a = context;
        this.f29823b = abstractC6855h;
        this.f29824c = c6850c;
        this.f29825d = abstractC6855h2;
        this.f29826e = abstractC6855h3;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC6855h m32725a() {
        return this.f29823b;
    }

    /* JADX INFO: renamed from: b */
    public final C6850c m32726b() {
        return this.f29824c;
    }

    /* JADX INFO: renamed from: c */
    public final Context m32727c() {
        return this.f29822a;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC6855h m32728d() {
        return this.f29825d;
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC6855h m32729e() {
        return this.f29826e;
    }

    public /* synthetic */ C6862o(Context context, InterfaceC7330c interfaceC7330c, AbstractC6855h abstractC6855h, C6850c c6850c, AbstractC6855h abstractC6855h2, AbstractC6855h abstractC6855h3, int i8, AbstractC6226h abstractC6226h) {
        AbstractC6855h c6848a;
        C6850c c6850c2;
        AbstractC6855h abstractC6855hM32717a;
        AbstractC6855h c6860m;
        if ((i8 & 4) != 0) {
            Context applicationContext = context.getApplicationContext();
            AbstractC6232n.m31002d(applicationContext, "context.applicationContext");
            c6848a = new C6848a(applicationContext, interfaceC7330c);
        } else {
            c6848a = abstractC6855h;
        }
        if ((i8 & 8) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            AbstractC6232n.m31002d(applicationContext2, "context.applicationContext");
            c6850c2 = new C6850c(applicationContext2, interfaceC7330c);
        } else {
            c6850c2 = c6850c;
        }
        if ((i8 & 16) != 0) {
            Context applicationContext3 = context.getApplicationContext();
            AbstractC6232n.m31002d(applicationContext3, "context.applicationContext");
            abstractC6855hM32717a = AbstractC6858k.m32717a(applicationContext3, interfaceC7330c);
        } else {
            abstractC6855hM32717a = abstractC6855h2;
        }
        if ((i8 & 32) != 0) {
            Context applicationContext4 = context.getApplicationContext();
            AbstractC6232n.m31002d(applicationContext4, "context.applicationContext");
            c6860m = new C6860m(applicationContext4, interfaceC7330c);
        } else {
            c6860m = abstractC6855h3;
        }
        this(context, interfaceC7330c, c6848a, c6850c2, abstractC6855hM32717a, c6860m);
    }
}
