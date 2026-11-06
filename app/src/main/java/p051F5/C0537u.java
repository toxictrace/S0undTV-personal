package p051F5;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p205W6.InterfaceC2717e;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: F5.u */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0537u {

    /* JADX INFO: renamed from: c */
    public static final a f2341c = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f2342a;

    /* JADX INFO: renamed from: b */
    private final String f2343b;

    /* JADX INFO: renamed from: F5.u$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: F5.u$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8027a extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            Object f2344n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f2345o;

            /* JADX INFO: renamed from: q */
            int f2347q;

            C8027a(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f2345o = obj;
                this.f2347q |= Integer.MIN_VALUE;
                return a.this.m2608a(null, this);
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0082, code lost:
        
            if (r10 == r1) goto L33;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v17 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [v5.e] */
        /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, v5.e] */
        /* JADX WARN: Type inference failed for: r9v1 */
        /* JADX WARN: Type inference failed for: r9v14 */
        /* JADX WARN: Type inference failed for: r9v15 */
        /* JADX WARN: Type inference failed for: r9v16 */
        /* JADX WARN: Type inference failed for: r9v17 */
        /* JADX WARN: Type inference failed for: r9v18 */
        /* JADX WARN: Type inference failed for: r9v19 */
        /* JADX WARN: Type inference failed for: r9v2 */
        /* JADX WARN: Type inference failed for: r9v20 */
        /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r9v6 */
        /* JADX WARN: Type inference failed for: r9v7 */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object m2608a(p441v5.InterfaceC7497e r9, p205W6.InterfaceC2717e r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof p051F5.C0537u.a.C8027a
                if (r0 == 0) goto L13
                r0 = r10
                F5.u$a$a r0 = (p051F5.C0537u.a.C8027a) r0
                int r1 = r0.f2347q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f2347q = r1
                goto L18
            L13:
                F5.u$a$a r0 = new F5.u$a$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f2345o
                java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
                int r2 = r0.f2347q
                java.lang.String r3 = "FirebaseSessions"
                r4 = 2
                r5 = 1
                java.lang.String r6 = ""
                if (r2 == 0) goto L48
                if (r2 == r5) goto L3e
                if (r2 != r4) goto L36
                java.lang.Object r9 = r0.f2344n
                java.lang.String r9 = (java.lang.String) r9
                p160R6.AbstractC2284p.m10703b(r10)     // Catch: java.lang.Exception -> L34
                goto L85
            L34:
                r10 = move-exception
                goto L8c
            L36:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3e:
                java.lang.Object r9 = r0.f2344n
                v5.e r9 = (p441v5.InterfaceC7497e) r9
                p160R6.AbstractC2284p.m10703b(r10)     // Catch: java.lang.Exception -> L46
                goto L60
            L46:
                r10 = move-exception
                goto L6a
            L48:
                p160R6.AbstractC2284p.m10703b(r10)
                r10 = 0
                p4.l r10 = r9.mo27871a(r10)     // Catch: java.lang.Exception -> L46
                java.lang.String r2 = "getToken(...)"
                p305g7.AbstractC6232n.m31002d(r10, r2)     // Catch: java.lang.Exception -> L46
                r0.f2344n = r9     // Catch: java.lang.Exception -> L46
                r0.f2347q = r5     // Catch: java.lang.Exception -> L46
                java.lang.Object r10 = p008A7.AbstractC0106b.m101a(r10, r0)     // Catch: java.lang.Exception -> L46
                if (r10 != r1) goto L60
                goto L84
            L60:
                com.google.firebase.installations.g r10 = (com.google.firebase.installations.AbstractC5613g) r10     // Catch: java.lang.Exception -> L46
                java.lang.String r10 = r10.mo27838b()     // Catch: java.lang.Exception -> L46
                r7 = r10
                r10 = r9
                r9 = r7
                goto L71
            L6a:
                java.lang.String r2 = "Error getting authentication token."
                android.util.Log.w(r3, r2, r10)
                r10 = r9
                r9 = r6
            L71:
                p4.l r10 = r10.getId()     // Catch: java.lang.Exception -> L34
                java.lang.String r2 = "getId(...)"
                p305g7.AbstractC6232n.m31002d(r10, r2)     // Catch: java.lang.Exception -> L34
                r0.f2344n = r9     // Catch: java.lang.Exception -> L34
                r0.f2347q = r4     // Catch: java.lang.Exception -> L34
                java.lang.Object r10 = p008A7.AbstractC0106b.m101a(r10, r0)     // Catch: java.lang.Exception -> L34
                if (r10 != r1) goto L85
            L84:
                return r1
            L85:
                java.lang.String r10 = (java.lang.String) r10     // Catch: java.lang.Exception -> L34
                if (r10 != 0) goto L8a
                goto L91
            L8a:
                r6 = r10
                goto L91
            L8c:
                java.lang.String r0 = "Error getting Firebase installation id ."
                android.util.Log.w(r3, r0, r10)
            L91:
                F5.u r10 = new F5.u
                r0 = 0
                r10.<init>(r6, r9, r0)
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: p051F5.C0537u.a.m2608a(v5.e, W6.e):java.lang.Object");
        }

        private a() {
        }
    }

    public /* synthetic */ C0537u(String str, String str2, AbstractC6226h abstractC6226h) {
        this(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final String m2606a() {
        return this.f2343b;
    }

    /* JADX INFO: renamed from: b */
    public final String m2607b() {
        return this.f2342a;
    }

    private C0537u(String str, String str2) {
        this.f2342a = str;
        this.f2343b = str2;
    }
}
