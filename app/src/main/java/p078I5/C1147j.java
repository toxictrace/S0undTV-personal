package p078I5;

import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p205W6.InterfaceC2717e;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p389p7.AbstractC6924c;
import p389p7.C6922a;
import p389p7.EnumC6925d;

/* JADX INFO: renamed from: I5.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1147j {

    /* JADX INFO: renamed from: c */
    public static final a f4568c = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC1152o f4569a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1152o f4570b;

    /* JADX INFO: renamed from: I5.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: I5.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f4571n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f4572o;

        /* JADX INFO: renamed from: q */
        int f4574q;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f4572o = obj;
            this.f4574q |= Integer.MIN_VALUE;
            return C1147j.this.m5124f(this);
        }
    }

    public C1147j(InterfaceC1152o interfaceC1152o, InterfaceC1152o interfaceC1152o2) {
        AbstractC6232n.m31003e(interfaceC1152o, "localOverrideSettings");
        AbstractC6232n.m31003e(interfaceC1152o2, "remoteSettings");
        this.f4569a = interfaceC1152o;
        this.f4570b = interfaceC1152o2;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m5119d(double d9) {
        return 0.0d <= d9 && d9 <= 1.0d;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m5120e(long j8) {
        return C6922a.m32867G(j8) && C6922a.m32862B(j8);
    }

    /* JADX INFO: renamed from: a */
    public final double m5121a() {
        Double dMo5089d = this.f4569a.mo5089d();
        if (dMo5089d != null) {
            double dDoubleValue = dMo5089d.doubleValue();
            if (m5119d(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dMo5089d2 = this.f4570b.mo5089d();
        if (dMo5089d2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dMo5089d2.doubleValue();
        if (m5119d(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* JADX INFO: renamed from: b */
    public final long m5122b() {
        C6922a c6922aMo5088c = this.f4569a.mo5088c();
        if (c6922aMo5088c != null) {
            long jM32890L = c6922aMo5088c.m32890L();
            if (m5120e(jM32890L)) {
                return jM32890L;
            }
        }
        C6922a c6922aMo5088c2 = this.f4570b.mo5088c();
        if (c6922aMo5088c2 != null) {
            long jM32890L2 = c6922aMo5088c2.m32890L();
            if (m5120e(jM32890L2)) {
                return jM32890L2;
            }
        }
        C6922a.a aVar = C6922a.f29952o;
        return AbstractC6924c.m32907o(30, EnumC6925d.MINUTES);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5123c() {
        Boolean boolMo5086a = this.f4569a.mo5086a();
        if (boolMo5086a != null) {
            return boolMo5086a.booleanValue();
        }
        Boolean boolMo5086a2 = this.f4570b.mo5086a();
        if (boolMo5086a2 != null) {
            return boolMo5086a2.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.mo5087b(r0) == r1) goto L22;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m5124f(p205W6.InterfaceC2717e r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof p078I5.C1147j.b
            if (r0 == 0) goto L13
            r0 = r6
            I5.j$b r0 = (p078I5.C1147j.b) r0
            int r1 = r0.f4574q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4574q = r1
            goto L18
        L13:
            I5.j$b r0 = new I5.j$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f4572o
            java.lang.Object r1 = p214X6.AbstractC2870b.m13422e()
            int r2 = r0.f4574q
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p160R6.AbstractC2284p.m10703b(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.f4571n
            I5.j r2 = (p078I5.C1147j) r2
            p160R6.AbstractC2284p.m10703b(r6)
            goto L4d
        L3c:
            p160R6.AbstractC2284p.m10703b(r6)
            I5.o r6 = r5.f4569a
            r0.f4571n = r5
            r0.f4574q = r4
            java.lang.Object r6 = r6.mo5087b(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            I5.o r6 = r2.f4570b
            r2 = 0
            r0.f4571n = r2
            r0.f4574q = r3
            java.lang.Object r6 = r6.mo5087b(r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            R6.A r6 = p160R6.C2267A.f9604a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p078I5.C1147j.m5124f(W6.e):java.lang.Object");
    }
}
