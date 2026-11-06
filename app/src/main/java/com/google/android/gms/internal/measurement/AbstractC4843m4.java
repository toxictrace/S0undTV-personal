package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p086J4.AbstractC1312l;
import p086J4.AbstractC1315o;
import p086J4.AbstractC1322v;
import p086J4.InterfaceC1321u;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m4 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4843m4 {

    /* JADX INFO: renamed from: g */
    private static final Object f21475g = new Object();

    /* JADX INFO: renamed from: h */
    private static volatile AbstractC4798h4 f21476h;

    /* JADX INFO: renamed from: i */
    private static final AtomicInteger f21477i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f21478j = 0;

    /* JADX INFO: renamed from: a */
    final C4789g4 f21479a;

    /* JADX INFO: renamed from: b */
    final String f21480b;

    /* JADX INFO: renamed from: c */
    private Object f21481c;

    /* JADX INFO: renamed from: d */
    private volatile int f21482d = -1;

    /* JADX INFO: renamed from: e */
    private volatile Object f21483e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f21484f;

    static {
        new AtomicReference();
        AbstractC1315o.m5663q(C4825k4.f21449a, "BuildInfo must be non-null");
        f21477i = new AtomicInteger();
    }

    /* synthetic */ AbstractC4843m4(C4789g4 c4789g4, String str, Object obj, boolean z8, byte[] bArr) {
        if (c4789g4.f21354a == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f21479a = c4789g4;
        this.f21480b = str;
        this.f21481c = obj;
        this.f21484f = false;
    }

    /* JADX INFO: renamed from: b */
    public static void m24665b(final Context context) {
        if (f21476h != null || context == null) {
            return;
        }
        Object obj = f21475g;
        synchronized (obj) {
            try {
                if (f21476h == null) {
                    synchronized (obj) {
                        try {
                            AbstractC4798h4 abstractC4798h4 = f21476h;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (abstractC4798h4 == null || abstractC4798h4.mo23769a() != context) {
                                if (abstractC4798h4 != null) {
                                    C4652Q3.m23944e();
                                    C4861o4.m24689c();
                                    C4710X3.m24069d();
                                }
                                f21476h = new C4607L3(context, AbstractC1322v.m5699a(new InterfaceC1321u() { // from class: com.google.android.gms.internal.measurement.l4
                                    @Override // p086J4.InterfaceC1321u
                                    public final /* synthetic */ Object get() {
                                        int i8 = AbstractC4843m4.f21478j;
                                        return AbstractC4718Y3.m24177a(context);
                                    }
                                }));
                                f21477i.incrementAndGet();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m24666c() {
        f21477i.incrementAndGet();
    }

    /* JADX INFO: renamed from: a */
    abstract Object mo24438a(Object obj);

    /* JADX WARN: Code duplicated, block: B:16:0x004a A[PHI: r2
      0x004a: PHI (r2v1 J4.l) = (r2v0 J4.l), (r2v0 J4.l), (r2v7 J4.l) binds: [B:8:0x0016, B:10:0x001c, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public final Object m24667d() {
        String strM23978a;
        InterfaceC4686U3 interfaceC4686U3M24688b;
        String strM24070c;
        Object objMo23946a;
        int i8 = f21477i.get();
        if (this.f21482d < i8) {
            synchronized (this) {
                try {
                    if (this.f21482d < i8) {
                        AbstractC4798h4 abstractC4798h4 = f21476h;
                        AbstractC1312l abstractC1312lM5639a = AbstractC1312l.m5639a();
                        Object objMo24438a = null;
                        if (abstractC4798h4 == null || abstractC4798h4.mo23770b() == null) {
                            strM23978a = null;
                        } else {
                            abstractC1312lM5639a = (AbstractC1312l) ((InterfaceC1321u) AbstractC1315o.m5662p(abstractC4798h4.mo23770b())).get();
                            if (abstractC1312lM5639a.mo5586c()) {
                                C4660R3 c4660r3 = (C4660R3) abstractC1312lM5639a.mo5585b();
                                C4789g4 c4789g4 = this.f21479a;
                                strM23978a = c4660r3.m23978a(c4789g4.f21354a, null, c4789g4.f21356c, this.f21480b);
                            } else {
                                strM23978a = null;
                            }
                        }
                        AbstractC1315o.m5668v(abstractC4798h4 != null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        C4789g4 c4789g5 = this.f21479a;
                        Uri uri = c4789g5.f21354a;
                        if (uri != null) {
                            interfaceC4686U3M24688b = AbstractC4735a4.m24378a(abstractC4798h4.mo23769a(), uri) ? C4652Q3.m23943b(abstractC4798h4.mo23769a().getContentResolver(), uri, RunnableC4816j4.f21432n) : null;
                        } else {
                            interfaceC4686U3M24688b = C4861o4.m24688b(abstractC4798h4.mo23769a(), (String) AbstractC1315o.m5662p(null), RunnableC4807i4.f21379n);
                        }
                        Object objMo24438a2 = (interfaceC4686U3M24688b == null || (objMo23946a = interfaceC4686U3M24688b.mo23946a(this.f21480b)) == null) ? null : mo24438a(objMo23946a);
                        if (objMo24438a2 == null) {
                            if (!c4789g5.f21357d && (strM24070c = C4710X3.m24068b(abstractC4798h4.mo23769a()).mo23946a(this.f21480b)) != null) {
                                objMo24438a = mo24438a(strM24070c);
                            }
                            objMo24438a2 = objMo24438a == null ? this.f21481c : objMo24438a;
                        }
                        if (abstractC1312lM5639a.mo5586c()) {
                            objMo24438a2 = strM23978a == null ? this.f21481c : mo24438a(strM23978a);
                        }
                        this.f21483e = objMo24438a2;
                        this.f21482d = i8;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f21483e;
    }
}
