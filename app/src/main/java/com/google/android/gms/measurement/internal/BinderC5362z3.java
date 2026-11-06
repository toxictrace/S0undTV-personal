package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.util.AbstractC4482q;
import com.google.android.gms.internal.measurement.C4550F0;
import com.google.android.gms.internal.measurement.C4685U2;
import com.google.android.gms.internal.measurement.C4709X2;
import com.google.android.gms.internal.measurement.C4717Y2;
import com.google.android.gms.internal.measurement.C4739b;
import com.google.android.gms.internal.measurement.C4776f0;
import com.google.android.gms.internal.measurement.C4826k5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p211X3.AbstractC2847n;
import p211X3.C2848o;
import p239a4.AbstractC3261n;
import p358m4.AbstractBinderC6645c;
import p358m4.AbstractC6665w;
import p358m4.C6640N;
import p358m4.C6643a;
import p358m4.InterfaceC6649g;
import p358m4.InterfaceC6652j;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC5362z3 extends AbstractBinderC6645c {

    /* JADX INFO: renamed from: d */
    private final C5293q6 f22916d;

    /* JADX INFO: renamed from: e */
    private Boolean f22917e;

    /* JADX INFO: renamed from: f */
    private String f22918f;

    public BinderC5362z3(C5293q6 c5293q6, String str) {
        AbstractC3261n.m14643j(c5293q6);
        this.f22916d = c5293q6;
        this.f22918f = null;
    }

    /* JADX INFO: renamed from: i0 */
    private final void m26072i0(C5015G c5015g, C4982B6 c4982b6) {
        C5293q6 c5293q6 = this.f22916d;
        c5293q6.m25632E();
        c5293q6.m25664k(c5015g, c4982b6);
    }

    /* JADX INFO: renamed from: j0 */
    private final void m26073j0(C4982B6 c4982b6, boolean z8) {
        AbstractC3261n.m14643j(c4982b6);
        String str = c4982b6.f21767n;
        AbstractC3261n.m14637d(str);
        m26074k0(str, false);
        this.f22916d.m25642N0().m26136o(c4982b6.f21768o);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX INFO: renamed from: k0 */
    private final void m26074k0(String str, boolean z8) {
        boolean z9;
        if (TextUtils.isEmpty(str)) {
            this.f22916d.mo25154a().m25587o().m25570a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z8) {
            try {
                if (this.f22917e == null) {
                    if ("com.google.android.gms".equals(this.f22918f)) {
                        z9 = true;
                    } else {
                        C5293q6 c5293q6 = this.f22916d;
                        if (AbstractC4482q.m23472a(c5293q6.mo25157e(), Binder.getCallingUid()) || C2848o.m13385a(c5293q6.mo25157e()).m13390c(Binder.getCallingUid())) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    }
                    this.f22917e = Boolean.valueOf(z9);
                }
                if (this.f22917e.booleanValue()) {
                    return;
                }
            } catch (SecurityException e9) {
                this.f22916d.mo25154a().m25587o().m25571b("Measurement Service called with invalid calling package. appId", C5289q2.m25582x(str));
                throw e9;
            }
        }
        if (this.f22918f == null && AbstractC2847n.m13383i(this.f22916d.mo25157e(), Binder.getCallingUid(), str)) {
            this.f22918f = str;
        }
        if (str.equals(this.f22918f)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: B */
    public final void mo25460B(C5015G c5015g, C4982B6 c4982b6) {
        AbstractC3261n.m14643j(c5015g);
        m26073j0(c4982b6, false);
        m26087n0(new RunnableC5258m3(this, c5015g, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: D */
    public final void mo25461D(C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        m26087n0(new RunnableC5226i3(this, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: E */
    public final void mo25462E(final C4982B6 c4982b6) {
        AbstractC3261n.m14637d(c4982b6.f21767n);
        AbstractC3261n.m14643j(c4982b6.f21754F);
        m26082h(new Runnable() { // from class: com.google.android.gms.measurement.internal.s3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22693n.m26077c0(c4982b6);
            }
        });
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: G */
    public final void mo25463G(final C4982B6 c4982b6, final C5206g c5206g) {
        m26073j0(c4982b6, false);
        m26087n0(new Runnable() { // from class: com.google.android.gms.measurement.internal.w3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22832n.m26080f0(c4982b6, c5206g);
            }
        });
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: H */
    public final byte[] mo25464H(C5015G c5015g, String str) {
        AbstractC3261n.m14637d(str);
        AbstractC3261n.m14643j(c5015g);
        m26074k0(str, true);
        C5293q6 c5293q6 = this.f22916d;
        C5273o2 c5273o2M25594v = c5293q6.mo25154a().m25594v();
        C5233j2 c5233j2M25641M0 = c5293q6.m25641M0();
        String str2 = c5015g.f21872n;
        c5273o2M25594v.m25571b("Log and bundle. event", c5233j2M25641M0.m25511a(str2));
        long jMo23443b = c5293q6.mo25158f().mo23443b() / 1000000;
        try {
            byte[] bArr = (byte[]) c5293q6.mo25155b().m25374s(new CallableC5274o3(this, c5015g, str)).get();
            if (bArr == null) {
                c5293q6.mo25154a().m25587o().m25571b("Log and bundle returned null. appId", C5289q2.m25582x(str));
                bArr = new byte[0];
            }
            c5293q6.mo25154a().m25594v().m25573d("Log and bundle processed. event, size, time_ms", c5293q6.m25641M0().m25511a(str2), Integer.valueOf(bArr.length), Long.valueOf((c5293q6.mo25158f().mo23443b() / 1000000) - jMo23443b));
            return bArr;
        } catch (InterruptedException e9) {
            e = e9;
            C5293q6 c5293q7 = this.f22916d;
            c5293q7.mo25154a().m25587o().m25573d("Failed to log and bundle. appId, event, error", C5289q2.m25582x(str), c5293q7.m25641M0().m25511a(c5015g.f21872n), e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            C5293q6 c5293q8 = this.f22916d;
            c5293q8.mo25154a().m25587o().m25573d("Failed to log and bundle. appId, event, error", C5289q2.m25582x(str), c5293q8.m25641M0().m25511a(c5015g.f21872n), e);
            return null;
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: I */
    public final void mo26075I(C5222i c5222i) {
        AbstractC3261n.m14643j(c5222i);
        AbstractC3261n.m14643j(c5222i.f22461p);
        AbstractC3261n.m14637d(c5222i.f22459n);
        m26074k0(c5222i.f22459n, true);
        m26087n0(new RunnableC5186d3(this, new C5222i(c5222i)));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: J */
    public final void mo25465J(C5333v6 c5333v6, C4982B6 c4982b6) {
        AbstractC3261n.m14643j(c5333v6);
        m26073j0(c4982b6, false);
        m26087n0(new RunnableC5282p3(this, c5333v6, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: K */
    public final C6643a mo25466K(C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        AbstractC3261n.m14637d(c4982b6.f21767n);
        try {
            return (C6643a) this.f22916d.mo25155b().m25374s(new CallableC5250l3(this, c4982b6)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e9) {
            this.f22916d.mo25154a().m25587o().m25572c("Failed to get consent. appId", C5289q2.m25582x(c4982b6.f21767n), e9);
            return new C6643a(null);
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: L */
    public final void mo25467L(final Bundle bundle, final C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        final String str = c4982b6.f21767n;
        AbstractC3261n.m14643j(str);
        m26087n0(new Runnable() { // from class: com.google.android.gms.measurement.internal.x3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22853n.m26081g0(bundle, str, c4982b6);
            }
        });
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: N */
    public final void mo25468N(C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        m26087n0(new RunnableC5154Z2(this, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: Q */
    public final void mo25469Q(C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        m26087n0(new RunnableC5162a3(this, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: T */
    public final List mo25470T(String str, String str2, boolean z8, C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        String str3 = c4982b6.f21767n;
        AbstractC3261n.m14643j(str3);
        try {
            List<C5349x6> list = (List) this.f22916d.mo25155b().m25373r(new CallableC5194e3(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C5349x6 c5349x6 : list) {
                if (z8 || !C5365z6.m26094N(c5349x6.f22883c)) {
                    arrayList.add(new C5333v6(c5349x6));
                }
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            this.f22916d.mo25154a().m25587o().m25572c("Failed to query user properties. appId", C5289q2.m25582x(c4982b6.f21767n), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e10) {
            e = e10;
            this.f22916d.mo25154a().m25587o().m25572c("Failed to query user properties. appId", C5289q2.m25582x(c4982b6.f21767n), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: U */
    public final String mo25471U(C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        return this.f22916d.m25675p0(c4982b6);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: V */
    public final List mo25472V(String str, String str2, C4982B6 c4982b6) {
        m26073j0(c4982b6, false);
        String str3 = c4982b6.f21767n;
        AbstractC3261n.m14643j(str3);
        try {
            return (List) this.f22916d.mo25155b().m25373r(new CallableC5210g3(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e9) {
            this.f22916d.mo25154a().m25587o().m25571b("Failed to get conditional user properties", e9);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: Y */
    public final void mo25473Y(C4982B6 c4982b6) {
        AbstractC3261n.m14637d(c4982b6.f21767n);
        AbstractC3261n.m14643j(c4982b6.f21754F);
        m26082h(new RunnableC5242k3(this, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: Z */
    public final void mo25474Z(C4982B6 c4982b6, final C6640N c6640n, final InterfaceC6652j interfaceC6652j) {
        m26073j0(c4982b6, false);
        final String str = (String) AbstractC3261n.m14643j(c4982b6.f21767n);
        this.f22916d.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.u3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22759n.m26079e0(str, c6640n, interfaceC6652j);
            }
        });
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: a0 */
    public final List mo26076a0(C4982B6 c4982b6, boolean z8) {
        m26073j0(c4982b6, false);
        String str = c4982b6.f21767n;
        AbstractC3261n.m14643j(str);
        try {
            List<C5349x6> list = (List) this.f22916d.mo25155b().m25373r(new CallableC5147Y2(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C5349x6 c5349x6 : list) {
                if (z8 || !C5365z6.m26094N(c5349x6.f22883c)) {
                    arrayList.add(new C5333v6(c5349x6));
                }
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            this.f22916d.mo25154a().m25587o().m25572c("Failed to get user properties. appId", C5289q2.m25582x(c4982b6.f21767n), e);
            return null;
        } catch (ExecutionException e10) {
            e = e10;
            this.f22916d.mo25154a().m25587o().m25572c("Failed to get user properties. appId", C5289q2.m25582x(c4982b6.f21767n), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c0 */
    final /* synthetic */ void m26077c0(C4982B6 c4982b6) {
        C5293q6 c5293q6 = this.f22916d;
        c5293q6.m25632E();
        c5293q6.m25645Q0(c4982b6);
    }

    /* JADX INFO: renamed from: d0 */
    final /* synthetic */ void m26078d0(C4982B6 c4982b6, Bundle bundle, InterfaceC6649g interfaceC6649g, String str) {
        C5293q6 c5293q6 = this.f22916d;
        c5293q6.m25632E();
        try {
            interfaceC6649g.mo25305S(c5293q6.m25677q0(c4982b6, bundle));
        } catch (RemoteException e9) {
            this.f22916d.mo25154a().m25587o().m25572c("Failed to return trigger URIs for app", str, e9);
        }
    }

    /* JADX INFO: renamed from: e0 */
    final /* synthetic */ void m26079e0(String str, C6640N c6640n, InterfaceC6652j interfaceC6652j) {
        C5293q6 c5293q6 = this.f22916d;
        c5293q6.m25632E();
        c5293q6.mo25155b().mo25160h();
        c5293q6.m25643O0();
        List<C5317t6> listM25777o = c5293q6.m25634F0().m25777o(str, c6640n, ((Integer) AbstractC5185d2.f22251B.m25442b(null)).intValue());
        ArrayList arrayList = new ArrayList();
        for (C5317t6 c5317t6 : listM25777o) {
            if (c5293q6.m25682t(str, c5317t6.m25712e())) {
                int iM25716i = c5317t6.m25716i();
                if (iM25716i > 0) {
                    if (iM25716i <= ((Integer) AbstractC5185d2.f22363z.m25442b(null)).intValue()) {
                        if (c5293q6.mo25158f().mo23442a() >= c5317t6.m25715h() + Math.min(((Long) AbstractC5185d2.f22359x.m25442b(null)).longValue() * (1 << (iM25716i - 1)), ((Long) AbstractC5185d2.f22361y.m25442b(null)).longValue())) {
                        }
                    }
                    c5293q6.mo25154a().m25595w().m25573d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(c5317t6.m25710c()), Long.valueOf(c5317t6.m25715h()));
                }
                C5143X5 c5143x5M25709b = c5317t6.m25709b();
                try {
                    C4685U2 c4685u2 = (C4685U2) C5325u6.m25807W(C4709X2.m24051M(), c5143x5M25709b.f22158o);
                    for (int i8 = 0; i8 < c4685u2.m24018x(); i8++) {
                        C4717Y2 c4717y2 = (C4717Y2) c4685u2.m24019y(i8).m24411r();
                        c4717y2.m24145f1(c5293q6.mo25158f().mo23442a());
                        c4685u2.m24020z(i8, c4717y2);
                    }
                    c5143x5M25709b.f22158o = ((C4709X2) c4685u2.m24373s()).m24770e();
                    if (Log.isLoggable(c5293q6.mo25154a().m25597z(), 2)) {
                        c5143x5M25709b.f22163t = c5293q6.m25639K0().m25826K((C4709X2) c4685u2.m24373s());
                    }
                    arrayList.add(c5143x5M25709b);
                } catch (C4826k5 unused) {
                    c5293q6.mo25154a().m25590r().m25571b("Failed to parse queued batch. appId", str);
                }
            } else {
                c5293q6.mo25154a().m25595w().m25573d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(c5317t6.m25710c()), c5317t6.m25712e());
            }
        }
        C5157Z5 c5157z5 = new C5157Z5(arrayList);
        try {
            interfaceC6652j.mo25348O(c5157z5);
            this.f22916d.mo25154a().m25595w().m25572c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(c5157z5.f22192n.size()));
        } catch (RemoteException e9) {
            this.f22916d.mo25154a().m25587o().m25572c("[sgtm] Failed to return upload batches for app", str, e9);
        }
    }

    /* JADX INFO: renamed from: f0 */
    final /* synthetic */ void m26080f0(C4982B6 c4982b6, C5206g c5206g) {
        C5293q6 c5293q6 = this.f22916d;
        c5293q6.m25632E();
        c5293q6.m25679r0((String) AbstractC3261n.m14643j(c4982b6.f21767n), c5206g);
    }

    /* JADX INFO: renamed from: g0 */
    final /* synthetic */ void m26081g0(Bundle bundle, String str, C4982B6 c4982b6) {
        C5293q6 c5293q6 = this.f22916d;
        boolean zM25536H = c5293q6.m25627B0().m25536H(null, AbstractC5185d2.f22294W0);
        if (bundle.isEmpty() && zM25536H) {
            C5318u c5318uM25634F0 = this.f22916d.m25634F0();
            c5318uM25634F0.mo25160h();
            c5318uM25634F0.m25432j();
            try {
                c5318uM25634F0.m25787u0().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e9) {
                c5318uM25634F0.f21719a.mo25154a().m25587o().m25571b("Error clearing default event params", e9);
                return;
            }
        }
        C5318u c5318uM25634F1 = c5293q6.m25634F0();
        c5318uM25634F1.mo25160h();
        c5318uM25634F1.m25432j();
        byte[] bArrM24770e = c5318uM25634F1.f22118b.m25639K0().m25825J(new C4975B(c5318uM25634F1.f21719a, "", str, "dep", 0L, 0L, bundle)).m24770e();
        C5140X2 c5140x2 = c5318uM25634F1.f21719a;
        c5140x2.mo25154a().m25595w().m25572c("Saving default event parameters, appId, data size", str, Integer.valueOf(bArrM24770e.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrM24770e);
        try {
            if (c5318uM25634F1.m25787u0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c5140x2.mo25154a().m25587o().m25571b("Failed to insert default event parameters (got -1). appId", C5289q2.m25582x(str));
            }
        } catch (SQLiteException e10) {
            c5318uM25634F1.f21719a.mo25154a().m25587o().m25572c("Error storing default event parameters. appId", C5289q2.m25582x(str), e10);
        }
        C5293q6 c5293q7 = this.f22916d;
        C5318u c5318uM25634F2 = c5293q7.m25634F0();
        long j8 = c4982b6.f21765Q;
        if (c5318uM25634F2.m25752H(str, j8)) {
            c5293q7.m25634F0().m25754I(str, Long.valueOf(j8), null, bundle);
        }
    }

    /* JADX INFO: renamed from: h */
    final void m26082h(Runnable runnable) {
        AbstractC3261n.m14643j(runnable);
        C5293q6 c5293q6 = this.f22916d;
        if (c5293q6.mo25155b().m25371p()) {
            runnable.run();
        } else {
            c5293q6.mo25155b().m25377v(runnable);
        }
    }

    /* JADX INFO: renamed from: h0 */
    final /* synthetic */ C5293q6 m26083h0() {
        return this.f22916d;
    }

    /* JADX INFO: renamed from: i */
    final /* synthetic */ void m26084i(C4982B6 c4982b6) {
        C5293q6 c5293q6 = this.f22916d;
        c5293q6.m25632E();
        c5293q6.m25644P0(c4982b6);
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: j */
    public final List mo25475j(String str, String str2, String str3, boolean z8) {
        m26074k0(str, true);
        try {
            List<C5349x6> list = (List) this.f22916d.mo25155b().m25373r(new CallableC5202f3(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (C5349x6 c5349x6 : list) {
                if (z8 || !C5365z6.m26094N(c5349x6.f22883c)) {
                    arrayList.add(new C5333v6(c5349x6));
                }
            }
            return arrayList;
        } catch (InterruptedException e9) {
            e = e9;
            this.f22916d.mo25154a().m25587o().m25572c("Failed to get user properties as. appId", C5289q2.m25582x(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e10) {
            e = e10;
            this.f22916d.mo25154a().m25587o().m25572c("Failed to get user properties as. appId", C5289q2.m25582x(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: l */
    public final void mo25476l(C5222i c5222i, C4982B6 c4982b6) {
        AbstractC3261n.m14643j(c5222i);
        AbstractC3261n.m14643j(c5222i.f22461p);
        m26073j0(c4982b6, false);
        C5222i c5222i2 = new C5222i(c5222i);
        c5222i2.f22459n = c4982b6.f21767n;
        m26087n0(new RunnableC5178c3(this, c5222i2, c4982b6));
    }

    /* JADX INFO: renamed from: l0 */
    final void m26085l0(C5015G c5015g, C4982B6 c4982b6) {
        C5293q6 c5293q6 = this.f22916d;
        C5085P2 c5085p2M25631D0 = c5293q6.m25631D0();
        String str = c4982b6.f21767n;
        C4776f0 c4776f0 = TextUtils.isEmpty(str) ? null : (C4776f0) c5085p2M25631D0.f22011j.m33843d(str);
        if (c4776f0 == null) {
            this.f22916d.mo25154a().m25595w().m25571b("EES not loaded for", c4982b6.f21767n);
            m26072i0(c5015g, c4982b6);
            return;
        }
        try {
            Map mapM25835Z = c5293q6.m25639K0().m25835Z(c5015g.f21873o.m25218o(), true);
            String str2 = c5015g.f21872n;
            String strM32176a = AbstractC6665w.m32176a(str2);
            if (strM32176a != null) {
                str2 = strM32176a;
            }
            if (c4776f0.m24557b(new C4739b(str2, c5015g.f21875q, mapM25835Z))) {
                if (c4776f0.m24558c()) {
                    C5293q6 c5293q7 = this.f22916d;
                    c5293q7.mo25154a().m25595w().m25571b("EES edited event", c5015g.f21872n);
                    m26072i0(c5293q7.m25639K0().m25836m(c4776f0.m24560e().m24423c()), c4982b6);
                } else {
                    m26072i0(c5015g, c4982b6);
                }
                if (c4776f0.m24559d()) {
                    for (C4739b c4739b : c4776f0.m24560e().m24426f()) {
                        C5293q6 c5293q8 = this.f22916d;
                        c5293q8.mo25154a().m25595w().m25571b("EES logging created event", c4739b.m24383b());
                        m26072i0(c5293q8.m25639K0().m25836m(c4739b), c4982b6);
                    }
                    return;
                }
                return;
            }
        } catch (C4550F0 unused) {
            this.f22916d.mo25154a().m25587o().m25572c("EES error. appId, eventName", c4982b6.f21768o, c5015g.f21872n);
        }
        this.f22916d.mo25154a().m25595w().m25571b("EES was not applied to event", c5015g.f21872n);
        m26072i0(c5015g, c4982b6);
    }

    /* JADX INFO: renamed from: m0 */
    final C5015G m26086m0(C5015G c5015g, C4982B6 c4982b6) {
        C4999E c4999e;
        if ("_cmp".equals(c5015g.f21872n) && (c4999e = c5015g.f21873o) != null && c4999e.m25217n() != 0) {
            String strM25216m = c4999e.m25216m("_cis");
            if ("referrer broadcast".equals(strM25216m) || "referrer API".equals(strM25216m)) {
                this.f22916d.mo25154a().m25593u().m25571b("Event has been filtered ", c5015g.toString());
                return new C5015G("_cmpx", c4999e, c5015g.f21874p, c5015g.f21875q);
            }
        }
        return c5015g;
    }

    /* JADX INFO: renamed from: n0 */
    final void m26087n0(Runnable runnable) {
        AbstractC3261n.m14643j(runnable);
        C5293q6 c5293q6 = this.f22916d;
        if (c5293q6.mo25155b().m25371p()) {
            runnable.run();
        } else {
            c5293q6.mo25155b().m25375t(runnable);
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: o */
    public final void mo26088o(C5015G c5015g, String str, String str2) {
        AbstractC3261n.m14643j(c5015g);
        AbstractC3261n.m14637d(str);
        m26074k0(str, true);
        m26087n0(new RunnableC5266n3(this, c5015g, str));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: r */
    public final void mo25477r(long j8, String str, String str2, String str3) {
        m26087n0(new RunnableC5170b3(this, str2, str3, str, j8));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: s */
    public final void mo25478s(C4982B6 c4982b6) {
        String str = c4982b6.f21767n;
        AbstractC3261n.m14637d(str);
        m26074k0(str, false);
        m26087n0(new RunnableC5234j3(this, c4982b6));
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: u */
    public final List mo25479u(String str, String str2, String str3) {
        m26074k0(str, true);
        try {
            return (List) this.f22916d.mo25155b().m25373r(new CallableC5218h3(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e9) {
            this.f22916d.mo25154a().m25587o().m25571b("Failed to get conditional user properties as", e9);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: x */
    public final void mo25480x(final C4982B6 c4982b6) {
        AbstractC3261n.m14637d(c4982b6.f21767n);
        AbstractC3261n.m14643j(c4982b6.f21754F);
        m26082h(new Runnable() { // from class: com.google.android.gms.measurement.internal.y3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22897n.m26084i(c4982b6);
            }
        });
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: y */
    public final void mo25481y(final C4982B6 c4982b6, final Bundle bundle, final InterfaceC6649g interfaceC6649g) {
        m26073j0(c4982b6, false);
        final String str = (String) AbstractC3261n.m14643j(c4982b6.f21767n);
        this.f22916d.mo25155b().m25375t(new Runnable() { // from class: com.google.android.gms.measurement.internal.t3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f22718n.m26078d0(c4982b6, bundle, interfaceC6649g, str);
            }
        });
    }

    @Override // p358m4.InterfaceC6646d
    /* JADX INFO: renamed from: z */
    public final List mo26089z(C4982B6 c4982b6, Bundle bundle) {
        m26073j0(c4982b6, false);
        AbstractC3261n.m14643j(c4982b6.f21767n);
        C5293q6 c5293q6 = this.f22916d;
        if (!c5293q6.m25627B0().m25536H(null, AbstractC5185d2.f22300Z0)) {
            try {
                return (List) this.f22916d.mo25155b().m25373r(new CallableC5298r3(this, c4982b6, bundle)).get();
            } catch (InterruptedException | ExecutionException e9) {
                this.f22916d.mo25154a().m25587o().m25572c("Failed to get trigger URIs. appId", C5289q2.m25582x(c4982b6.f21767n), e9);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) c5293q6.mo25155b().m25374s(new CallableC5290q3(this, c4982b6, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e10) {
            this.f22916d.mo25154a().m25587o().m25572c("Failed to get trigger URIs. appId", C5289q2.m25582x(c4982b6.f21767n), e10);
            return Collections.EMPTY_LIST;
        }
    }
}
