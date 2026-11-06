package p425t7;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p416s7.InterfaceC7292x;

/* JADX INFO: renamed from: t7.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7388i {

    /* JADX INFO: renamed from: t7.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31941n;

        /* JADX INFO: renamed from: o */
        Object f31942o;

        /* JADX INFO: renamed from: p */
        Object f31943p;

        /* JADX INFO: renamed from: q */
        boolean f31944q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f31945r;

        /* JADX INFO: renamed from: s */
        int f31946s;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31945r = obj;
            this.f31946s |= Integer.MIN_VALUE;
            return AbstractC7388i.m34761c(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m34760b(InterfaceC7385f interfaceC7385f, InterfaceC7292x interfaceC7292x, InterfaceC2717e interfaceC2717e) {
        Object objM34761c = m34761c(interfaceC7385f, interfaceC7292x, true, interfaceC2717e);
        return objM34761c == AbstractC2870b.m13422e() ? objM34761c : C2267A.f9604a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.mo2556b(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m34761c(p425t7.InterfaceC7385f r6, p416s7.InterfaceC7292x r7, boolean r8, p205W6.InterfaceC2717e r9) {
        /*
            boolean r0 = r9 instanceof p425t7.AbstractC7388i.a
            if (r0 == 0) goto L13
            r0 = r9
            t7.i$a r0 = (p425t7.AbstractC7388i.a) r0
            int r1 = r0.f31946s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31946s = r1
            goto L18
        L13:
            t7.i$a r0 = new t7.i$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f31945r
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f31946s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f31944q
            java.lang.Object r6 = r0.f31943p
            s7.i r6 = (p416s7.InterfaceC7277i) r6
            java.lang.Object r7 = r0.f31942o
            s7.x r7 = (p416s7.InterfaceC7292x) r7
            java.lang.Object r2 = r0.f31941n
            t7.f r2 = (p425t7.InterfaceC7385f) r2
            p160R6.AbstractC2284p.m10703b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f31944q
            java.lang.Object r6 = r0.f31943p
            s7.i r6 = (p416s7.InterfaceC7277i) r6
            java.lang.Object r7 = r0.f31942o
            s7.x r7 = (p416s7.InterfaceC7292x) r7
            java.lang.Object r2 = r0.f31941n
            t7.f r2 = (p425t7.InterfaceC7385f) r2
            p160R6.AbstractC2284p.m10703b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            p160R6.AbstractC2284p.m10703b(r9)
            p425t7.AbstractC7386g.m34744m(r6)
            s7.i r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f31941n = r6     // Catch: java.lang.Throwable -> L3c
            r0.f31942o = r7     // Catch: java.lang.Throwable -> L3c
            r0.f31943p = r9     // Catch: java.lang.Throwable -> L3c
            r0.f31944q = r8     // Catch: java.lang.Throwable -> L3c
            r0.f31946s = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.mo34215b(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f31941n = r2     // Catch: java.lang.Throwable -> L3c
            r0.f31942o = r7     // Catch: java.lang.Throwable -> L3c
            r0.f31943p = r6     // Catch: java.lang.Throwable -> L3c
            r0.f31944q = r8     // Catch: java.lang.Throwable -> L3c
            r0.f31946s = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.mo2556b(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            p416s7.AbstractC7282n.m34284a(r7, r6)
        L9a:
            R6.A r6 = p160R6.C2267A.f9604a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            p416s7.AbstractC7282n.m34284a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p425t7.AbstractC7388i.m34761c(t7.f, s7.x, boolean, W6.e):java.lang.Object");
    }
}
