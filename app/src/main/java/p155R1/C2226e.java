package p155R1;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import p200W1.AbstractC2672h;
import p205W6.InterfaceC2721i;
import p227Z1.InterfaceC3042c;
import p237a2.InterfaceC3146e;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: R1.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2226e {

    /* JADX INFO: renamed from: a */
    public final Context f9443a;

    /* JADX INFO: renamed from: b */
    public final String f9444b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3146e.c f9445c;

    /* JADX INFO: renamed from: d */
    public final AbstractC2246y.e f9446d;

    /* JADX INFO: renamed from: e */
    public final List f9447e;

    /* JADX INFO: renamed from: f */
    public final boolean f9448f;

    /* JADX INFO: renamed from: g */
    public final AbstractC2246y.d f9449g;

    /* JADX INFO: renamed from: h */
    public final Executor f9450h;

    /* JADX INFO: renamed from: i */
    public final Executor f9451i;

    /* JADX INFO: renamed from: j */
    public final Intent f9452j;

    /* JADX INFO: renamed from: k */
    public final boolean f9453k;

    /* JADX INFO: renamed from: l */
    public final boolean f9454l;

    /* JADX INFO: renamed from: m */
    private final Set f9455m;

    /* JADX INFO: renamed from: n */
    public final String f9456n;

    /* JADX INFO: renamed from: o */
    public final File f9457o;

    /* JADX INFO: renamed from: p */
    public final Callable f9458p;

    /* JADX INFO: renamed from: q */
    public final List f9459q;

    /* JADX INFO: renamed from: r */
    public final List f9460r;

    /* JADX INFO: renamed from: s */
    public final boolean f9461s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC3042c f9462t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC2721i f9463u;

    /* JADX INFO: renamed from: v */
    public final boolean f9464v;

    /* JADX INFO: renamed from: w */
    private boolean f9465w;

    /* JADX INFO: renamed from: x */
    private int f9466x;

    public C2226e(Context context, String str, InterfaceC3146e.c cVar, AbstractC2246y.e eVar, List list, boolean z8, AbstractC2246y.d dVar, Executor executor, Executor executor2, Intent intent, boolean z9, boolean z10, Set set, String str2, File file, Callable callable, AbstractC2246y.f fVar, List list2, List list3, boolean z11, InterfaceC3042c interfaceC3042c, InterfaceC2721i interfaceC2721i) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(eVar, "migrationContainer");
        AbstractC6232n.m31003e(dVar, "journalMode");
        AbstractC6232n.m31003e(executor, "queryExecutor");
        AbstractC6232n.m31003e(executor2, "transactionExecutor");
        AbstractC6232n.m31003e(list2, "typeConverters");
        AbstractC6232n.m31003e(list3, "autoMigrationSpecs");
        this.f9443a = context;
        this.f9444b = str;
        this.f9445c = cVar;
        this.f9446d = eVar;
        this.f9447e = list;
        this.f9448f = z8;
        this.f9449g = dVar;
        this.f9450h = executor;
        this.f9451i = executor2;
        this.f9452j = intent;
        this.f9453k = z9;
        this.f9454l = z10;
        this.f9455m = set;
        this.f9456n = str2;
        this.f9457o = file;
        this.f9458p = callable;
        this.f9459q = list2;
        this.f9460r = list3;
        this.f9461s = z11;
        this.f9462t = interfaceC3042c;
        this.f9463u = interfaceC2721i;
        this.f9464v = intent != null;
        this.f9465w = true;
        this.f9466x = 25;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C2226e m10500b(C2226e c2226e, Context context, String str, InterfaceC3146e.c cVar, AbstractC2246y.e eVar, List list, boolean z8, AbstractC2246y.d dVar, Executor executor, Executor executor2, Intent intent, boolean z9, boolean z10, Set set, String str2, File file, Callable callable, AbstractC2246y.f fVar, List list2, List list3, boolean z11, InterfaceC3042c interfaceC3042c, InterfaceC2721i interfaceC2721i, int i8, Object obj) {
        AbstractC2246y.f fVar2;
        InterfaceC2721i interfaceC2721i2;
        InterfaceC3042c interfaceC3042c2;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        Context context2 = (i8 & 1) != 0 ? c2226e.f9443a : context;
        String str3 = (i8 & 2) != 0 ? c2226e.f9444b : str;
        InterfaceC3146e.c cVar2 = (i8 & 4) != 0 ? c2226e.f9445c : cVar;
        AbstractC2246y.e eVar2 = (i8 & 8) != 0 ? c2226e.f9446d : eVar;
        List list4 = (i8 & 16) != 0 ? c2226e.f9447e : list;
        boolean z12 = (i8 & 32) != 0 ? c2226e.f9448f : z8;
        AbstractC2246y.d dVar2 = (i8 & 64) != 0 ? c2226e.f9449g : dVar;
        Executor executor3 = (i8 & 128) != 0 ? c2226e.f9450h : executor;
        Executor executor4 = (i8 & 256) != 0 ? c2226e.f9451i : executor2;
        Intent intent2 = (i8 & 512) != 0 ? c2226e.f9452j : intent;
        boolean z13 = (i8 & 1024) != 0 ? c2226e.f9453k : z9;
        boolean z14 = (i8 & 2048) != 0 ? c2226e.f9454l : z10;
        Set set2 = (i8 & 4096) != 0 ? c2226e.f9455m : set;
        String str4 = (i8 & 8192) != 0 ? c2226e.f9456n : str2;
        Context context3 = context2;
        File file2 = (i8 & 16384) != 0 ? c2226e.f9457o : file;
        Callable callable2 = (i8 & 32768) != 0 ? c2226e.f9458p : callable;
        if ((i8 & 65536) != 0) {
            c2226e.getClass();
            fVar2 = null;
        } else {
            fVar2 = fVar;
        }
        Callable callable3 = callable2;
        List list5 = (i8 & 131072) != 0 ? c2226e.f9459q : list2;
        List list6 = (i8 & 262144) != 0 ? c2226e.f9460r : list3;
        boolean z15 = (i8 & 524288) != 0 ? c2226e.f9461s : z11;
        InterfaceC3042c interfaceC3042c3 = (i8 & 1048576) != 0 ? c2226e.f9462t : interfaceC3042c;
        if ((i8 & 2097152) != 0) {
            interfaceC3042c2 = interfaceC3042c3;
            interfaceC2721i2 = c2226e.f9463u;
        } else {
            interfaceC2721i2 = interfaceC2721i;
            interfaceC3042c2 = interfaceC3042c3;
        }
        return c2226e.m10501a(context3, str3, cVar2, eVar2, list4, z12, dVar2, executor3, executor4, intent2, z13, z14, set2, str4, file2, callable3, fVar2, list5, list6, z15, interfaceC3042c2, interfaceC2721i2);
    }

    /* JADX INFO: renamed from: a */
    public final C2226e m10501a(Context context, String str, InterfaceC3146e.c cVar, AbstractC2246y.e eVar, List list, boolean z8, AbstractC2246y.d dVar, Executor executor, Executor executor2, Intent intent, boolean z9, boolean z10, Set set, String str2, File file, Callable callable, AbstractC2246y.f fVar, List list2, List list3, boolean z11, InterfaceC3042c interfaceC3042c, InterfaceC2721i interfaceC2721i) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(eVar, "migrationContainer");
        AbstractC6232n.m31003e(dVar, "journalMode");
        AbstractC6232n.m31003e(executor, "queryExecutor");
        AbstractC6232n.m31003e(executor2, "transactionExecutor");
        AbstractC6232n.m31003e(list2, "typeConverters");
        AbstractC6232n.m31003e(list3, "autoMigrationSpecs");
        C2226e c2226e = new C2226e(context, str, cVar, eVar, list, z8, dVar, executor, executor2, intent, z9, z10, set, str2, file, callable, fVar, list2, list3, z11, interfaceC3042c, interfaceC2721i);
        c2226e.f9465w = this.f9465w;
        c2226e.f9466x = this.f9466x;
        return c2226e;
    }

    /* JADX INFO: renamed from: c */
    public final Set m10502c() {
        return this.f9455m;
    }

    /* JADX INFO: renamed from: d */
    public final int m10503d() {
        return this.f9466x;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10504e() {
        return this.f9465w;
    }

    /* JADX INFO: renamed from: f */
    public boolean m10505f(int i8, int i9) {
        return AbstractC2672h.m12611d(this, i8, i9);
    }

    /* JADX INFO: renamed from: g */
    public final void m10506g(boolean z8) {
        this.f9465w = z8;
    }
}
