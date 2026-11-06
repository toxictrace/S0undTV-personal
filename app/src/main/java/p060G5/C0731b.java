package p060G5;

import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p205W6.InterfaceC2717e;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: G5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0731b {

    /* JADX INFO: renamed from: a */
    public static final C0731b f3173a = new C0731b();

    /* JADX INFO: renamed from: b */
    private static final Map f3174b = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: G5.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC8012a f3175a;

        /* JADX INFO: renamed from: b */
        private InterfaceC0732c f3176b;

        public a(InterfaceC8012a interfaceC8012a, InterfaceC0732c interfaceC0732c) {
            AbstractC6232n.m31003e(interfaceC8012a, "mutex");
            this.f3175a = interfaceC8012a;
            this.f3176b = interfaceC0732c;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC8012a m3449a() {
            return this.f3175a;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC0732c m3450b() {
            return this.f3176b;
        }

        /* JADX INFO: renamed from: c */
        public final void m3451c(InterfaceC0732c interfaceC0732c) {
            this.f3176b = interfaceC0732c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return AbstractC6232n.m30999a(this.f3175a, aVar.f3175a) && AbstractC6232n.m30999a(this.f3176b, aVar.f3176b);
        }

        public int hashCode() {
            int iHashCode = this.f3175a.hashCode() * 31;
            InterfaceC0732c interfaceC0732c = this.f3176b;
            return iHashCode + (interfaceC0732c == null ? 0 : interfaceC0732c.hashCode());
        }

        public String toString() {
            return "Dependency(mutex=" + this.f3175a + ", subscriber=" + this.f3176b + ')';
        }

        public /* synthetic */ a(InterfaceC8012a interfaceC8012a, InterfaceC0732c interfaceC0732c, int i8, AbstractC6226h abstractC6226h) {
            this(interfaceC8012a, (i8 & 2) != 0 ? null : interfaceC0732c);
        }
    }

    /* JADX INFO: renamed from: G5.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f3177n;

        /* JADX INFO: renamed from: o */
        Object f3178o;

        /* JADX INFO: renamed from: p */
        Object f3179p;

        /* JADX INFO: renamed from: q */
        Object f3180q;

        /* JADX INFO: renamed from: r */
        Object f3181r;

        /* JADX INFO: renamed from: s */
        Object f3182s;

        /* JADX INFO: renamed from: t */
        /* synthetic */ Object f3183t;

        /* JADX INFO: renamed from: v */
        int f3185v;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f3183t = obj;
            this.f3185v |= Integer.MIN_VALUE;
            return C0731b.this.m3447c(this);
        }
    }

    private C0731b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m3444a(InterfaceC0732c.a aVar) {
        AbstractC6232n.m31003e(aVar, "subscriberName");
        Map map = f3174b;
        if (map.containsKey(aVar)) {
            Log.d("FirebaseSessions", "Dependency " + aVar + " already added.");
            return;
        }
        AbstractC6232n.m31002d(map, "dependencies");
        map.put(aVar, new a(AbstractC8018g.m37585a(true), null, 2, 0 == true ? 1 : 0));
        Log.d("FirebaseSessions", "Dependency to " + aVar + " added.");
    }

    /* JADX INFO: renamed from: b */
    private final a m3445b(InterfaceC0732c.a aVar) {
        Map map = f3174b;
        AbstractC6232n.m31002d(map, "dependencies");
        Object obj = map.get(aVar);
        if (obj != null) {
            AbstractC6232n.m31002d(obj, "getOrElse(...)");
            return (a) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    /* JADX INFO: renamed from: e */
    public static final void m3446e(InterfaceC0732c interfaceC0732c) {
        AbstractC6232n.m31003e(interfaceC0732c, "subscriber");
        InterfaceC0732c.a aVarMo3453b = interfaceC0732c.mo3453b();
        a aVarM3445b = f3173a.m3445b(aVarMo3453b);
        if (aVarM3445b.m3450b() != null) {
            Log.d("FirebaseSessions", "Subscriber " + aVarMo3453b + " already registered.");
            return;
        }
        aVarM3445b.m3451c(interfaceC0732c);
        Log.d("FirebaseSessions", "Subscriber " + aVarMo3453b + " registered.");
        InterfaceC8012a.a.m37567b(aVarM3445b.m3449a(), null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:19:0x009e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009f -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    /* JADX INFO: renamed from: c */
    public final java.lang.Object m3447c(p205W6.InterfaceC2717e r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof p060G5.C0731b.b
            if (r0 == 0) goto L13
            r0 = r11
            G5.b$b r0 = (p060G5.C0731b.b) r0
            int r1 = r0.f3185v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3185v = r1
            goto L18
        L13:
            G5.b$b r0 = new G5.b$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f3183t
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f3185v
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.f3182s
            java.lang.Object r5 = r0.f3181r
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.f3180q
            z7.a r6 = (p479z7.InterfaceC8012a) r6
            java.lang.Object r7 = r0.f3179p
            G5.c$a r7 = (p060G5.InterfaceC0732c.a) r7
            java.lang.Object r8 = r0.f3178o
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.f3177n
            java.util.Map r9 = (java.util.Map) r9
            p160R6.AbstractC2284p.m10703b(r11)
            goto La0
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            p160R6.AbstractC2284p.m10703b(r11)
            java.util.Map r11 = p060G5.C0731b.f3174b
            java.lang.String r2 = "dependencies"
            p305g7.AbstractC6232n.m31002d(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = p169S6.AbstractC2345G.m10920e(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L69:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb3
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            G5.c$a r7 = (p060G5.InterfaceC0732c.a) r7
            java.lang.Object r11 = r11.getValue()
            G5.b$a r11 = (p060G5.C0731b.a) r11
            z7.a r6 = r11.m3449a()
            r0.f3177n = r5
            r0.f3178o = r8
            r0.f3179p = r7
            r0.f3180q = r6
            r0.f3181r = r5
            r0.f3182s = r2
            r0.f3185v = r3
            java.lang.Object r11 = r6.mo11336n(r4, r0)
            if (r11 != r1) goto L9f
            return r1
        L9f:
            r9 = r5
        La0:
            G5.b r11 = p060G5.C0731b.f3173a     // Catch: java.lang.Throwable -> Lae
            G5.c r11 = r11.m3448d(r7)     // Catch: java.lang.Throwable -> Lae
            r6.mo11335m(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L69
        Lae:
            r11 = move-exception
            r6.mo11335m(r4)
            throw r11
        Lb3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p060G5.C0731b.m3447c(W6.e):java.lang.Object");
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC0732c m3448d(InterfaceC0732c.a aVar) {
        AbstractC6232n.m31003e(aVar, "subscriberName");
        InterfaceC0732c interfaceC0732cM3450b = m3445b(aVar).m3450b();
        if (interfaceC0732cM3450b != null) {
            return interfaceC0732cM3450b;
        }
        throw new IllegalStateException("Subscriber " + aVar + " has not been registered.");
    }
}
