package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.InterfaceC4956z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import p239a4.AbstractC3261n;
import p251b4.AbstractC4252a;
import p272d4.C5868b;
import p358m4.C6640N;
import p358m4.C6643a;
import p358m4.C6653k;
import p358m4.InterfaceC6646d;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5340w5 extends AbstractC5201f2 {

    /* JADX INFO: renamed from: c */
    private final ServiceConnectionC5292q5 f22837c;

    /* JADX INFO: renamed from: d */
    private InterfaceC6646d f22838d;

    /* JADX INFO: renamed from: e */
    private volatile Boolean f22839e;

    /* JADX INFO: renamed from: f */
    private final AbstractC5342x f22840f;

    /* JADX INFO: renamed from: g */
    private ScheduledExecutorService f22841g;

    /* JADX INFO: renamed from: h */
    private final C5101R5 f22842h;

    /* JADX INFO: renamed from: i */
    private final List f22843i;

    /* JADX INFO: renamed from: j */
    private final AbstractC5342x f22844j;

    protected C5340w5(C5140X2 c5140x2) {
        super(c5140x2);
        this.f22843i = new ArrayList();
        this.f22842h = new C5101R5(c5140x2.mo25158f());
        this.f22837c = new ServiceConnectionC5292q5(this);
        this.f22840f = new C5135W4(this, c5140x2);
        this.f22844j = new C5164a5(this, c5140x2);
    }

    /* JADX INFO: renamed from: R */
    private final boolean m25934R() {
        this.f21719a.mo25156c();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public final void m25948J() {
        mo25160h();
        this.f22842h.m25358a();
        this.f21719a.m25422w();
        this.f22840f.m25986b(((Long) AbstractC5185d2.f22299Z.m25442b(null)).longValue());
    }

    /* JADX INFO: renamed from: T */
    private final void m25936T(Runnable runnable) {
        mo25160h();
        if (m25956W()) {
            runnable.run();
            return;
        }
        List list = this.f22843i;
        long size = list.size();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.m25422w();
        if (size >= 1000) {
            c5140x2.mo25154a().m25587o().m25570a("Discarding data. Max runnable queue size reached");
            return;
        }
        list.add(runnable);
        this.f22844j.m25986b(60000L);
        m25980w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public final void m25950L() {
        mo25160h();
        C5273o2 c5273o2M25595w = this.f21719a.mo25154a().m25595w();
        List list = this.f22843i;
        c5273o2M25595w.m25571b("Processing queued up service tasks", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e9) {
                this.f21719a.mo25154a().m25587o().m25571b("Task exception while flushing queue", e9);
            }
        }
        this.f22843i.clear();
        this.f22844j.m25988d();
    }

    /* JADX INFO: renamed from: V */
    private final C4982B6 m25938V(boolean z8) {
        Pair pairM25189b;
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.mo25156c();
        C5209g2 c5209g2M25406L = this.f21719a.m25406L();
        String string = null;
        if (z8) {
            C5140X2 c5140x3 = c5140x2.mo25154a().f21719a;
            if (c5140x3.m25423x().f21824e != null && (pairM25189b = c5140x3.m25423x().f21824e.m25189b()) != null && pairM25189b != C5002E2.f21821A) {
                String strValueOf = String.valueOf(pairM25189b.second);
                String str = (String) pairM25189b.first;
                StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + String.valueOf(str).length());
                sb.append(strValueOf);
                sb.append(":");
                sb.append(str);
                string = sb.toString();
            }
        }
        return c5209g2M25406L.m25488o(string);
    }

    /* JADX INFO: renamed from: A */
    public final void m25939A() {
        mo25160h();
        m25484j();
        ServiceConnectionC5292q5 serviceConnectionC5292q5 = this.f22837c;
        serviceConnectionC5292q5.m25599c();
        try {
            C5868b.m29429b().m29435c(this.f21719a.mo25157e(), serviceConnectionC5292q5);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f22838d = null;
    }

    /* JADX INFO: renamed from: B */
    public final void m25940B(InterfaceC4956z0 interfaceC4956z0, C5015G c5015g, String str) {
        mo25160h();
        m25484j();
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.m25397C().m26124X(12451000) == 0) {
            m25936T(new RunnableC5156Z4(this, c5015g, str, interfaceC4956z0));
        } else {
            c5140x2.mo25154a().m25590r().m25570a("Not bundling data. Service unavailable or out of date");
            c5140x2.m25397C().m26130d0(interfaceC4956z0, new byte[0]);
        }
    }

    /* JADX INFO: renamed from: C */
    final boolean m25941C() {
        mo25160h();
        m25484j();
        return !m25982y() || this.f21719a.m25397C().m26123W() >= ((Integer) AbstractC5185d2.f22270K0.m25442b(null)).intValue();
    }

    /* JADX INFO: renamed from: D */
    final boolean m25942D() {
        mo25160h();
        m25484j();
        return !m25982y() || this.f21719a.m25397C().m26123W() >= 241200;
    }

    /* JADX INFO: renamed from: E */
    final /* synthetic */ void m25943E() {
        InterfaceC6646d interfaceC6646d = this.f22838d;
        if (interfaceC6646d == null) {
            this.f21719a.mo25154a().m25587o().m25570a("Failed to send storage consent settings to service");
            return;
        }
        try {
            C4982B6 c4982b6M25938V = m25938V(false);
            AbstractC3261n.m14643j(c4982b6M25938V);
            interfaceC6646d.mo25480x(c4982b6M25938V);
            m25948J();
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Failed to send storage consent settings to the service", e9);
        }
    }

    /* JADX INFO: renamed from: F */
    final /* synthetic */ void m25944F() {
        InterfaceC6646d interfaceC6646d = this.f22838d;
        if (interfaceC6646d == null) {
            this.f21719a.mo25154a().m25587o().m25570a("Failed to send Dma consent settings to service");
            return;
        }
        try {
            C4982B6 c4982b6M25938V = m25938V(false);
            AbstractC3261n.m14643j(c4982b6M25938V);
            interfaceC6646d.mo25462E(c4982b6M25938V);
            m25948J();
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Failed to send Dma consent settings to the service", e9);
        }
    }

    /* JADX INFO: renamed from: G */
    final /* synthetic */ void m25945G(AtomicReference atomicReference, C4982B6 c4982b6, Bundle bundle) {
        synchronized (atomicReference) {
            try {
                InterfaceC6646d interfaceC6646d = this.f22838d;
                if (interfaceC6646d == null) {
                    this.f21719a.mo25154a().m25587o().m25570a("Failed to request trigger URIs; not connected to service");
                    return;
                }
                AbstractC3261n.m14643j(c4982b6);
                interfaceC6646d.mo25481y(c4982b6, bundle, new BinderC5080O4(this, atomicReference));
                m25948J();
            } catch (RemoteException e9) {
                this.f21719a.mo25154a().m25587o().m25571b("Failed to request trigger URIs; remote exception", e9);
                atomicReference.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    final /* synthetic */ void m25946H(AtomicReference atomicReference, C4982B6 c4982b6, C6640N c6640n) {
        synchronized (atomicReference) {
            try {
                InterfaceC6646d interfaceC6646d = this.f22838d;
                if (interfaceC6646d == null) {
                    this.f21719a.mo25154a().m25587o().m25570a("[sgtm] Failed to get upload batches; not connected to service");
                    return;
                }
                AbstractC3261n.m14643j(c4982b6);
                interfaceC6646d.mo25474Z(c4982b6, c6640n, new BinderC5087P4(this, atomicReference));
                m25948J();
            } catch (RemoteException e9) {
                this.f21719a.mo25154a().m25587o().m25571b("[sgtm] Failed to get upload batches; remote exception", e9);
                atomicReference.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: I */
    final /* synthetic */ void m25947I(C4982B6 c4982b6, C5206g c5206g) {
        InterfaceC6646d interfaceC6646d = this.f22838d;
        if (interfaceC6646d == null) {
            this.f21719a.mo25154a().m25587o().m25570a("[sgtm] Discarding data. Failed to update batch upload status.");
            return;
        }
        try {
            interfaceC6646d.mo25463G(c4982b6, c5206g);
            m25948J();
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25587o().m25572c("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(c5206g.f22409n), e9);
        }
    }

    /* JADX INFO: renamed from: K */
    final /* synthetic */ void m25949K(ComponentName componentName) {
        mo25160h();
        if (this.f22838d != null) {
            this.f22838d = null;
            this.f21719a.mo25154a().m25595w().m25571b("Disconnected from device MeasurementService", componentName);
            mo25160h();
            m25980w();
        }
    }

    /* JADX INFO: renamed from: M */
    final /* synthetic */ ServiceConnectionC5292q5 m25951M() {
        return this.f22837c;
    }

    /* JADX INFO: renamed from: N */
    final /* synthetic */ InterfaceC6646d m25952N() {
        return this.f22838d;
    }

    /* JADX INFO: renamed from: O */
    final /* synthetic */ void m25953O(InterfaceC6646d interfaceC6646d) {
        this.f22838d = null;
    }

    /* JADX INFO: renamed from: P */
    final /* synthetic */ ScheduledExecutorService m25954P() {
        return this.f22841g;
    }

    /* JADX INFO: renamed from: Q */
    final /* synthetic */ void m25955Q(ScheduledExecutorService scheduledExecutorService) {
        this.f22841g = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: W */
    public final boolean m25956W() {
        mo25160h();
        m25484j();
        return this.f22838d != null;
    }

    /* JADX INFO: renamed from: X */
    protected final void m25957X() {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5172b5(this, m25938V(true)));
    }

    /* JADX INFO: renamed from: Y */
    protected final void m25958Y(boolean z8) {
        mo25160h();
        m25484j();
        if (m25941C()) {
            m25936T(new RunnableC5180c5(this, m25938V(false)));
        }
    }

    /* JADX INFO: renamed from: Z */
    protected final void m25959Z(boolean z8) {
        mo25160h();
        m25484j();
        m25936T(new Runnable() { // from class: com.google.android.gms.measurement.internal.v5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22775n.m25943E();
            }
        });
    }

    /* JADX INFO: renamed from: a0 */
    protected final void m25960a0() {
        mo25160h();
        m25484j();
        m25936T(new Runnable() { // from class: com.google.android.gms.measurement.internal.r5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22686n.m25944F();
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00fe  */
    /* JADX INFO: renamed from: b0 */
    final void m25961b0(InterfaceC6646d interfaceC6646d, AbstractC4252a abstractC4252a, C4982B6 c4982b6) {
        C4982B6 c4982b7;
        String str;
        long jMo23444c;
        long j8;
        mo25160h();
        m25484j();
        m25934R();
        C5140X2 c5140x2 = this.f21719a;
        c5140x2.m25422w();
        C4982B6 c4982b8 = c4982b6;
        int size = 100;
        int i8 = 0;
        for (int i9 = 100; i8 < 1001 && size == i9; i9 = 100) {
            C5140X2 c5140x3 = this.f21719a;
            ArrayList arrayList = new ArrayList();
            List listM25505t = c5140x3.m25399E().m25505t(i9);
            if (listM25505t != null) {
                arrayList.addAll(listM25505t);
                size = listM25505t.size();
            } else {
                size = 0;
            }
            if (abstractC4252a != 0 && size < i9) {
                arrayList.add(new C6653k(abstractC4252a, c4982b8.f21769p, c4982b8.f21776w));
            }
            String str2 = null;
            boolean zM25536H = c5140x2.m25422w().m25536H(null, AbstractC5185d2.f22280P0);
            int size2 = arrayList.size();
            int i10 = 0;
            while (i10 < size2) {
                C6653k c6653k = (C6653k) arrayList.get(i10);
                AbstractC4252a abstractC4252a2 = c6653k.f29325a;
                C5254m c5254mM25422w = c5140x2.m25422w();
                C5177c2 c5177c2 = AbstractC5185d2.f22309c1;
                if (c5254mM25422w.m25536H(str2, c5177c2)) {
                    String str3 = c6653k.f29326b;
                    if (TextUtils.isEmpty(str3)) {
                        c4982b7 = c4982b8;
                    } else {
                        c4982b7 = new C4982B6(c4982b8.f21767n, c4982b8.f21768o, str3, c6653k.f29327c, c4982b8.f21770q, c4982b8.f21771r, c4982b8.f21772s, c4982b8.f21773t, c4982b8.f21774u, c4982b8.f21775v, c4982b8.f21777x, c4982b8.f21778y, c4982b8.f21779z, c4982b8.f21749A, c4982b8.f21750B, c4982b8.f21751C, c4982b8.f21752D, c4982b8.f21753E, c4982b8.f21754F, c4982b8.f21755G, c4982b8.f21756H, c4982b8.f21757I, c4982b8.f21758J, c4982b8.f21759K, c4982b8.f21760L, c4982b8.f21761M, c4982b8.f21762N, c4982b8.f21763O, c4982b8.f21764P, c4982b8.f21765Q, c4982b8.f21766R);
                    }
                } else {
                    c4982b7 = c4982b8;
                }
                if (abstractC4252a2 instanceof C5015G) {
                    if (zM25536H) {
                        try {
                            C5140X2 c5140x4 = this.f21719a;
                            long jMo23442a = c5140x4.mo25158f().mo23442a();
                            try {
                                j8 = jMo23442a;
                                jMo23444c = c5140x4.mo25158f().mo23444c();
                            } catch (RemoteException e9) {
                                e = e9;
                                j8 = jMo23442a;
                                jMo23444c = 0;
                                this.f21719a.mo25154a().m25587o().m25571b("Failed to send event to the service", e);
                                if (zM25536H && j8 != 0) {
                                    C5140X2 c5140x5 = this.f21719a;
                                    C5257m2.m25559a(c5140x5).m25560b(36301, 13, j8, c5140x5.mo25158f().mo23442a(), (int) (c5140x5.mo25158f().mo23444c() - jMo23444c));
                                }
                                str = null;
                                i10++;
                                c4982b8 = c4982b7;
                                str2 = str;
                                c5140x2 = c5140x2;
                            }
                        } catch (RemoteException e10) {
                            e = e10;
                            jMo23444c = 0;
                            j8 = 0;
                        }
                    } else {
                        jMo23444c = 0;
                        j8 = 0;
                    }
                    try {
                        interfaceC6646d.mo25460B((C5015G) abstractC4252a2, c4982b7);
                        if (zM25536H) {
                            c5140x2.mo25154a().m25595w().m25570a("Logging telemetry for logEvent from database");
                            C5140X2 c5140x6 = this.f21719a;
                            C5257m2.m25559a(c5140x6).m25560b(36301, 0, j8, c5140x6.mo25158f().mo23442a(), (int) (c5140x6.mo25158f().mo23444c() - jMo23444c));
                        }
                    } catch (RemoteException e11) {
                        e = e11;
                        this.f21719a.mo25154a().m25587o().m25571b("Failed to send event to the service", e);
                        if (zM25536H) {
                            C5140X2 c5140x7 = this.f21719a;
                            C5257m2.m25559a(c5140x7).m25560b(36301, 13, j8, c5140x7.mo25158f().mo23442a(), (int) (c5140x7.mo25158f().mo23444c() - jMo23444c));
                        }
                    }
                } else if (abstractC4252a2 instanceof C5333v6) {
                    try {
                        interfaceC6646d.mo25465J((C5333v6) abstractC4252a2, c4982b7);
                    } catch (RemoteException e12) {
                        this.f21719a.mo25154a().m25587o().m25571b("Failed to send user property to the service", e12);
                    }
                } else {
                    if (abstractC4252a2 instanceof C5222i) {
                        try {
                            interfaceC6646d.mo25476l((C5222i) abstractC4252a2, c4982b7);
                        } catch (RemoteException e13) {
                            this.f21719a.mo25154a().m25587o().m25571b("Failed to send conditional user property to the service", e13);
                        }
                    } else {
                        C5140X2 c5140x8 = this.f21719a;
                        str = null;
                        if (c5140x8.m25422w().m25536H(null, c5177c2) && (abstractC4252a2 instanceof C4999E)) {
                            try {
                                interfaceC6646d.mo25467L(((C4999E) abstractC4252a2).m25218o(), c4982b7);
                            } catch (RemoteException e14) {
                                this.f21719a.mo25154a().m25587o().m25571b("Failed to send default event parameters to the service", e14);
                            }
                        } else {
                            c5140x8.mo25154a().m25587o().m25570a("Discarding data. Unrecognized parcel type.");
                        }
                    }
                    i10++;
                    c4982b8 = c4982b7;
                    str2 = str;
                    c5140x2 = c5140x2;
                }
                str = null;
                i10++;
                c4982b8 = c4982b7;
                str2 = str;
                c5140x2 = c5140x2;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: c0 */
    protected final void m25962c0(C5015G c5015g, String str) {
        AbstractC3261n.m14643j(c5015g);
        mo25160h();
        m25484j();
        m25934R();
        m25936T(new RunnableC5188d5(this, true, m25938V(true), this.f21719a.m25399E().m25501p(c5015g), c5015g, str));
    }

    /* JADX INFO: renamed from: d0 */
    protected final void m25963d0(C5222i c5222i) {
        AbstractC3261n.m14643j(c5222i);
        mo25160h();
        m25484j();
        this.f21719a.mo25156c();
        m25936T(new RunnableC5196e5(this, true, m25938V(true), this.f21719a.m25399E().m25503r(c5222i), new C5222i(c5222i), c5222i));
    }

    /* JADX INFO: renamed from: e0 */
    protected final void m25964e0(AtomicReference atomicReference, String str, String str2, String str3) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5204f5(this, atomicReference, null, str2, str3, m25938V(false)));
    }

    /* JADX INFO: renamed from: f0 */
    protected final void m25965f0(InterfaceC4956z0 interfaceC4956z0, String str, String str2) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5212g5(this, str, str2, m25938V(false), interfaceC4956z0));
    }

    /* JADX INFO: renamed from: g0 */
    protected final void m25966g0(AtomicReference atomicReference, String str, String str2, String str3, boolean z8) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5220h5(this, atomicReference, null, str2, str3, m25938V(false), z8));
    }

    /* JADX INFO: renamed from: h0 */
    protected final void m25967h0(InterfaceC4956z0 interfaceC4956z0, String str, String str2, boolean z8) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5073N4(this, str, str2, m25938V(false), z8, interfaceC4956z0));
    }

    /* JADX INFO: renamed from: i0 */
    protected final void m25968i0(final AtomicReference atomicReference, final Bundle bundle) {
        mo25160h();
        m25484j();
        final C4982B6 c4982b6M25938V = m25938V(false);
        m25936T(new Runnable() { // from class: com.google.android.gms.measurement.internal.s5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22696n.m25945G(atomicReference, c4982b6M25938V, bundle);
            }
        });
    }

    /* JADX INFO: renamed from: j0 */
    protected final void m25969j0(final AtomicReference atomicReference, final C6640N c6640n) {
        mo25160h();
        m25484j();
        final C4982B6 c4982b6M25938V = m25938V(false);
        m25936T(new Runnable() { // from class: com.google.android.gms.measurement.internal.t5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22725n.m25946H(atomicReference, c4982b6M25938V, c6640n);
            }
        });
    }

    /* JADX INFO: renamed from: k0 */
    protected final void m25970k0(final C5206g c5206g) {
        mo25160h();
        m25484j();
        final C4982B6 c4982b6M25938V = m25938V(true);
        AbstractC3261n.m14643j(c4982b6M25938V);
        m25936T(new Runnable() { // from class: com.google.android.gms.measurement.internal.u5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22765n.m25947I(c4982b6M25938V, c5206g);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    protected final C6643a m25971l0() {
        mo25160h();
        m25484j();
        InterfaceC6646d interfaceC6646d = this.f22838d;
        if (interfaceC6646d == null) {
            m25980w();
            this.f21719a.mo25154a().m25594v().m25570a("Failed to get consents; not connected to service yet.");
            return null;
        }
        C4982B6 c4982b6M25938V = m25938V(false);
        AbstractC3261n.m14643j(c4982b6M25938V);
        try {
            C6643a c6643aMo25466K = interfaceC6646d.mo25466K(c4982b6M25938V);
            m25948J();
            return c6643aMo25466K;
        } catch (RemoteException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Failed to get consents; remote exception", e9);
            return null;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5201f2
    /* JADX INFO: renamed from: m */
    protected final boolean mo25197m() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    protected final void m25972o(C5333v6 c5333v6) {
        mo25160h();
        m25484j();
        m25934R();
        m25936T(new RunnableC5094Q4(this, m25938V(true), this.f21719a.m25399E().m25502q(c5333v6), c5333v6));
    }

    /* JADX INFO: renamed from: p */
    protected final void m25973p() {
        mo25160h();
        m25484j();
        C4982B6 c4982b6M25938V = m25938V(false);
        m25934R();
        this.f21719a.m25399E().m25500o();
        m25936T(new RunnableC5100R4(this, c4982b6M25938V));
    }

    /* JADX INFO: renamed from: q */
    public final void m25974q(AtomicReference atomicReference) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5107S4(this, atomicReference, m25938V(false)));
    }

    /* JADX INFO: renamed from: r */
    public final void m25975r(InterfaceC4956z0 interfaceC4956z0) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5114T4(this, m25938V(false), interfaceC4956z0));
    }

    /* JADX INFO: renamed from: s */
    protected final void m25976s() {
        mo25160h();
        m25484j();
        C4982B6 c4982b6M25938V = m25938V(true);
        m25934R();
        this.f21719a.m25422w().m25536H(null, AbstractC5185d2.f22309c1);
        this.f21719a.m25399E().m25506u();
        m25936T(new RunnableC5121U4(this, c4982b6M25938V, true));
    }

    /* JADX INFO: renamed from: t */
    protected final void m25977t() {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5128V4(this, m25938V(true)));
    }

    /* JADX INFO: renamed from: u */
    protected final void m25978u(C5004E4 c5004e4) {
        mo25160h();
        m25484j();
        m25936T(new RunnableC5142X4(this, c5004e4));
    }

    /* JADX INFO: renamed from: v */
    public final void m25979v(Bundle bundle) {
        mo25160h();
        m25484j();
        C4999E c4999e = new C4999E(bundle);
        m25934R();
        m25936T(new RunnableC5149Y4(this, true, m25938V(false), this.f21719a.m25422w().m25536H(null, AbstractC5185d2.f22309c1) && this.f21719a.m25399E().m25504s(c4999e), c4999e, bundle));
    }

    /* JADX INFO: renamed from: w */
    final void m25980w() {
        mo25160h();
        m25484j();
        if (m25956W()) {
            return;
        }
        if (m25982y()) {
            this.f22837c.m25600d();
            return;
        }
        C5140X2 c5140x2 = this.f21719a;
        if (c5140x2.m25422w().m25551m()) {
            return;
        }
        c5140x2.mo25156c();
        List<ResolveInfo> listQueryIntentServices = c5140x2.mo25157e().getPackageManager().queryIntentServices(new Intent().setClassName(c5140x2.mo25157e(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            c5140x2.mo25154a().m25587o().m25570a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextMo25157e = c5140x2.mo25157e();
        c5140x2.mo25156c();
        intent.setComponent(new ComponentName(contextMo25157e, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f22837c.m25598b(intent);
    }

    /* JADX INFO: renamed from: x */
    final Boolean m25981x() {
        return this.f22839e;
    }

    /* JADX INFO: renamed from: y */
    final boolean m25982y() {
        mo25160h();
        m25484j();
        if (this.f22839e == null) {
            mo25160h();
            m25484j();
            C5140X2 c5140x2 = this.f21719a;
            C5002E2 c5002e2M25423x = c5140x2.m25423x();
            c5002e2M25423x.mo25160h();
            boolean z8 = false;
            Boolean boolValueOf = !c5002e2M25423x.m25222p().contains("use_service") ? null : Boolean.valueOf(c5002e2M25423x.m25222p().getBoolean("use_service", false));
            boolean z9 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                c5140x2.mo25156c();
                if (this.f21719a.m25406L().m25495v() == 1) {
                    z8 = true;
                } else {
                    c5140x2.mo25154a().m25595w().m25570a("Checking service availability");
                    int iM26124X = c5140x2.m25397C().m26124X(12451000);
                    if (iM26124X == 0) {
                        c5140x2.mo25154a().m25595w().m25570a("Service available");
                    } else if (iM26124X == 1) {
                        c5140x2.mo25154a().m25595w().m25570a("Service missing");
                    } else if (iM26124X != 2) {
                        if (iM26124X == 3) {
                            c5140x2.mo25154a().m25590r().m25570a("Service disabled");
                        } else if (iM26124X == 9) {
                            c5140x2.mo25154a().m25590r().m25570a("Service invalid");
                        } else if (iM26124X != 18) {
                            c5140x2.mo25154a().m25590r().m25571b("Unexpected service status", Integer.valueOf(iM26124X));
                        } else {
                            c5140x2.mo25154a().m25590r().m25570a("Service updating");
                        }
                        z9 = false;
                    } else {
                        c5140x2.mo25154a().m25594v().m25570a("Service container out of date");
                        if (c5140x2.m25397C().m26123W() >= 17443) {
                            z8 = boolValueOf == null;
                            z9 = false;
                        }
                    }
                    z8 = true;
                }
                if (!z8 && c5140x2.m25422w().m25551m()) {
                    c5140x2.mo25154a().m25587o().m25570a("No way to upload. Consider using the full version of Analytics");
                } else if (z9) {
                    C5002E2 c5002e2M25423x2 = c5140x2.m25423x();
                    c5002e2M25423x2.mo25160h();
                    SharedPreferences.Editor editorEdit = c5002e2M25423x2.m25222p().edit();
                    editorEdit.putBoolean("use_service", z8);
                    editorEdit.apply();
                }
                z9 = z8;
            }
            this.f22839e = Boolean.valueOf(z9);
        }
        return this.f22839e.booleanValue();
    }

    /* JADX INFO: renamed from: z */
    protected final void m25983z(InterfaceC6646d interfaceC6646d) {
        mo25160h();
        AbstractC3261n.m14643j(interfaceC6646d);
        this.f22838d = interfaceC6646d;
        m25948J();
        m25950L();
    }
}
