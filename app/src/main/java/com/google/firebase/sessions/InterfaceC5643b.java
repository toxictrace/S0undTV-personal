package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import com.google.firebase.sessions.InterfaceC5643b;
import java.io.File;
import java.util.List;
import p051F5.C0495F;
import p051F5.C0496G;
import p051F5.C0500K;
import p051F5.C0514Z;
import p051F5.C0517b;
import p051F5.C0518b0;
import p051F5.C0529m;
import p051F5.InterfaceC0509U;
import p051F5.InterfaceC0513Y;
import p051F5.InterfaceC0516a0;
import p078I5.C1145h;
import p078I5.C1146i;
import p149Q4.C2178f;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2721i;
import p207X.AbstractC2729a;
import p216Y.C2908d;
import p216Y.C2914j;
import p216Y.C2929y;
import p216Y.InterfaceC2893E;
import p216Y.InterfaceC2913i;
import p225Z.C2985b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.InterfaceC7001O;
import p432u5.InterfaceC7433b;
import p441v5.InterfaceC7497e;

/* JADX INFO: renamed from: com.google.firebase.sessions.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5643b {

    /* JADX INFO: renamed from: com.google.firebase.sessions.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        a mo28088a(C2178f c2178f);

        /* JADX INFO: renamed from: b */
        a mo28089b(InterfaceC2721i interfaceC2721i);

        InterfaceC5643b build();

        /* JADX INFO: renamed from: c */
        a mo28090c(InterfaceC2721i interfaceC2721i);

        /* JADX INFO: renamed from: d */
        a mo28091d(InterfaceC7497e interfaceC7497e);

        /* JADX INFO: renamed from: e */
        a mo28092e(Context context);

        /* JADX INFO: renamed from: f */
        a mo28093f(InterfaceC7433b interfaceC7433b);
    }

    /* JADX INFO: renamed from: com.google.firebase.sessions.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {

        /* JADX INFO: renamed from: a */
        public static final a f24494a = a.f24495a;

        /* JADX INFO: renamed from: com.google.firebase.sessions.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class a {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ a f24495a = new a();

            private a() {
            }

            /* JADX INFO: renamed from: f */
            private final InterfaceC2913i m28107f(InterfaceC2893E interfaceC2893E, C2985b c2985b, List list, InterfaceC7001O interfaceC7001O, InterfaceC6112a interfaceC6112a) {
                return m28109h() ? C2929y.f12278a.m13617a(interfaceC2893E, c2985b, list, interfaceC7001O, interfaceC6112a) : C2914j.f12043a.m13525a(interfaceC2893E, c2985b, list, interfaceC7001O, interfaceC6112a);
            }

            /* JADX INFO: renamed from: g */
            static /* synthetic */ InterfaceC2913i m28108g(a aVar, InterfaceC2893E interfaceC2893E, C2985b c2985b, List list, InterfaceC7001O interfaceC7001O, InterfaceC6112a interfaceC6112a, int i8, Object obj) {
                if ((i8 & 4) != 0) {
                    list = AbstractC2370p.m11036j();
                }
                return aVar.m28107f(interfaceC2893E, c2985b, list, interfaceC7001O, interfaceC6112a);
            }

            /* JADX INFO: renamed from: h */
            private final boolean m28109h() {
                try {
                    System.loadLibrary("datastore_shared_counter");
                    return true;
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    return false;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: j */
            public static final C1145h m28110j(C2908d c2908d) {
                AbstractC6232n.m31003e(c2908d, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", c2908d);
                return C1146i.f4566a.mo2485a();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: k */
            public static final File m28111k(Context context) {
                return AbstractC2729a.m12814a(context, "aqs/sessionConfigsDataStore.data");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: m */
            public static final C0495F m28112m(C0496G c0496g, C2908d c2908d) {
                AbstractC6232n.m31003e(c2908d, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", c2908d);
                return c0496g.mo2485a();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: n */
            public static final File m28113n(Context context) {
                return AbstractC2729a.m12814a(context, "aqs/sessionDataStore.data");
            }

            /* JADX INFO: renamed from: e */
            public final C0517b m28114e(C2178f c2178f) {
                AbstractC6232n.m31003e(c2178f, "firebaseApp");
                return C0500K.f2163a.m2505b(c2178f);
            }

            /* JADX INFO: renamed from: i */
            public final InterfaceC2913i m28115i(final Context context, InterfaceC2721i interfaceC2721i) {
                AbstractC6232n.m31003e(context, "appContext");
                AbstractC6232n.m31003e(interfaceC2721i, "blockingDispatcher");
                return m28108g(this, C1146i.f4566a, new C2985b(new InterfaceC6123l() { // from class: F5.n
                    @Override // p295f7.InterfaceC6123l
                    /* JADX INFO: renamed from: a */
                    public final Object mo103a(Object obj) {
                        return InterfaceC5643b.b.a.m28110j((C2908d) obj);
                    }
                }), null, AbstractC7003P.m33195a(interfaceC2721i), new InterfaceC6112a() { // from class: F5.o
                    @Override // p295f7.InterfaceC6112a
                    /* JADX INFO: renamed from: c */
                    public final Object mo1354c() {
                        return InterfaceC5643b.b.a.m28111k(context);
                    }
                }, 4, null);
            }

            /* JADX INFO: renamed from: l */
            public final InterfaceC2913i m28116l(final Context context, InterfaceC2721i interfaceC2721i, final C0496G c0496g) {
                AbstractC6232n.m31003e(context, "appContext");
                AbstractC6232n.m31003e(interfaceC2721i, "blockingDispatcher");
                AbstractC6232n.m31003e(c0496g, "sessionDataSerializer");
                return m28108g(this, c0496g, new C2985b(new InterfaceC6123l() { // from class: F5.p
                    @Override // p295f7.InterfaceC6123l
                    /* JADX INFO: renamed from: a */
                    public final Object mo103a(Object obj) {
                        return InterfaceC5643b.b.a.m28112m(c0496g, (C2908d) obj);
                    }
                }), null, AbstractC7003P.m33195a(interfaceC2721i), new InterfaceC6112a() { // from class: F5.q
                    @Override // p295f7.InterfaceC6112a
                    /* JADX INFO: renamed from: c */
                    public final Object mo1354c() {
                        return InterfaceC5643b.b.a.m28113n(context);
                    }
                }, 4, null);
            }

            /* JADX INFO: renamed from: o */
            public final InterfaceC0513Y m28117o() {
                return C0514Z.f2256a;
            }

            /* JADX INFO: renamed from: p */
            public final InterfaceC0516a0 m28118p() {
                return C0518b0.f2269a;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    C0529m mo28101a();

    /* JADX INFO: renamed from: b */
    InterfaceC0509U mo28102b();
}
