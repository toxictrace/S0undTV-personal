package p051F5;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p078I5.C1147j;
import p149Q4.C2178f;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: F5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0529m {

    /* JADX INFO: renamed from: c */
    public static final b f2328c = new b(null);

    /* JADX INFO: renamed from: a */
    private final C2178f f2329a;

    /* JADX INFO: renamed from: b */
    private final C1147j f2330b;

    /* JADX INFO: renamed from: F5.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f2331n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C0507S f2333p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C0507S c0507s, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f2333p = c0507s;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C0529m.this.new a(this.f2333p, interfaceC2717e);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
        
            if (r6.m5124f(r5) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                int r1 = r5.f2331n
                java.lang.String r2 = "FirebaseSessions"
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                p160R6.AbstractC2284p.m10703b(r6)
                goto L66
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1c:
                p160R6.AbstractC2284p.m10703b(r6)
                goto L2e
            L20:
                p160R6.AbstractC2284p.m10703b(r6)
                G5.b r6 = p060G5.C0731b.f3173a
                r5.f2331n = r4
                java.lang.Object r6 = r6.m3447c(r5)
                if (r6 != r0) goto L2e
                goto L65
            L2e:
                java.util.Map r6 = (java.util.Map) r6
                java.util.Collection r6 = r6.values()
                boolean r1 = androidx.activity.AbstractC3325r.m14835a(r6)
                if (r1 == 0) goto L41
                boolean r1 = r6.isEmpty()
                if (r1 == 0) goto L41
                goto L8f
            L41:
                java.util.Iterator r6 = r6.iterator()
            L45:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L8f
                java.lang.Object r1 = r6.next()
                G5.c r1 = (p060G5.InterfaceC0732c) r1
                boolean r1 = r1.mo3452a()
                if (r1 == 0) goto L45
                F5.m r6 = p051F5.C0529m.this
                I5.j r6 = p051F5.C0529m.m2602b(r6)
                r5.f2331n = r3
                java.lang.Object r6 = r6.m5124f(r5)
                if (r6 != r0) goto L66
            L65:
                return r0
            L66:
                F5.m r6 = p051F5.C0529m.this
                I5.j r6 = p051F5.C0529m.m2602b(r6)
                boolean r6 = r6.m5123c()
                if (r6 != 0) goto L7c
                java.lang.String r6 = "Sessions SDK disabled. Not listening to lifecycle events."
                int r6 = android.util.Log.d(r2, r6)
                kotlin.coroutines.jvm.internal.AbstractC6551b.m32018b(r6)
                goto L98
            L7c:
                F5.m r6 = p051F5.C0529m.this
                Q4.f r6 = p051F5.C0529m.m2601a(r6)
                F5.S r0 = r5.f2333p
                F5.l r1 = new F5.l
                r1.<init>()
                r6.m10305h(r1)
                R6.A r6 = p160R6.C2267A.f9604a
                goto L98
            L8f:
                java.lang.String r6 = "No Sessions subscribers. Not listening to lifecycle events."
                int r6 = android.util.Log.d(r2, r6)
                kotlin.coroutines.jvm.internal.AbstractC6551b.m32018b(r6)
            L98:
                R6.A r6 = p160R6.C2267A.f9604a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: p051F5.C0529m.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: F5.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        private b() {
        }
    }

    public C0529m(C2178f c2178f, C1147j c1147j, InterfaceC2721i interfaceC2721i, C0507S c0507s) {
        AbstractC6232n.m31003e(c2178f, "firebaseApp");
        AbstractC6232n.m31003e(c1147j, "settings");
        AbstractC6232n.m31003e(interfaceC2721i, "backgroundDispatcher");
        AbstractC6232n.m31003e(c0507s, "sessionsActivityLifecycleCallbacks");
        this.f2329a = c2178f;
        this.f2330b = c1147j;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.0.");
        Context applicationContext = c2178f.m10307k().getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(c0507s);
            AbstractC7052k.m33295d(AbstractC7003P.m33195a(interfaceC2721i), null, null, new a(c0507s, null), 3, null);
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
