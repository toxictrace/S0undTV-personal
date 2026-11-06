package p425t7;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p305g7.AbstractC6232n;
import p416s7.EnumC7269a;
import p434u7.AbstractC7457b;
import p434u7.AbstractC7459d;
import p434u7.AbstractC7473r;
import p434u7.InterfaceC7470o;
import p443v7.C7615E;

/* JADX INFO: renamed from: t7.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C7376C extends AbstractC7457b implements InterfaceC7401v, InterfaceC7384e, InterfaceC7470o {

    /* JADX INFO: renamed from: r */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f31908r = AtomicReferenceFieldUpdater.newUpdater(C7376C.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: q */
    private int f31909q;

    /* JADX INFO: renamed from: t7.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f31910n;

        /* JADX INFO: renamed from: o */
        Object f31911o;

        /* JADX INFO: renamed from: p */
        Object f31912p;

        /* JADX INFO: renamed from: q */
        Object f31913q;

        /* JADX INFO: renamed from: r */
        Object f31914r;

        /* JADX INFO: renamed from: s */
        /* synthetic */ Object f31915s;

        /* JADX INFO: renamed from: u */
        int f31917u;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f31915s = obj;
            this.f31917u |= Integer.MIN_VALUE;
            return C7376C.this.mo11351a(null, this);
        }
    }

    public C7376C(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX INFO: renamed from: p */
    private final boolean m34711p(Object obj, Object obj2) {
        int i8;
        AbstractC7459d[] abstractC7459dArrM35118l;
        synchronized (this) {
            Object obj3 = f31908r.get(this);
            if (obj != null && !AbstractC6232n.m30999a(obj3, obj)) {
                return false;
            }
            if (AbstractC6232n.m30999a(obj3, obj2)) {
                return true;
            }
            f31908r.set(this, obj2);
            int i9 = this.f31909q;
            if ((i9 & 1) != 0) {
                this.f31909q = i9 + 2;
                return true;
            }
            int i10 = i9 + 1;
            this.f31909q = i10;
            AbstractC7459d[] abstractC7459dArrM35118l2 = m35118l();
            C2267A c2267a = C2267A.f9604a;
            while (true) {
                C7378E[] c7378eArr = (C7378E[]) abstractC7459dArrM35118l2;
                if (c7378eArr != null) {
                    for (C7378E c7378e : c7378eArr) {
                        if (c7378e != null) {
                            c7378e.m34726g();
                        }
                    }
                }
                synchronized (this) {
                    i8 = this.f31909q;
                    if (i8 == i10) {
                        this.f31909q = i10 + 1;
                        return true;
                    }
                    abstractC7459dArrM35118l = m35118l();
                    C2267A c2267a2 = C2267A.f9604a;
                }
                abstractC7459dArrM35118l2 = abstractC7459dArrM35118l;
                i10 = i8;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[Catch: all -> 0x0042, PHI: r2 r6 r7 r8 r11
      0x008f: PHI (r2v4 q7.B0) = (r2v2 q7.B0), (r2v3 q7.B0), (r2v3 q7.B0), (r2v9 q7.B0) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r6v4 t7.E) = (r6v2 t7.E), (r6v3 t7.E), (r6v3 t7.E), (r6v10 t7.E) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r7v2 t7.f) = (r7v0 t7.f), (r7v1 t7.f), (r7v1 t7.f), (r7v6 t7.f) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r8v4 t7.C) = (r8v2 t7.C), (r8v3 t7.C), (r8v3 t7.C), (r8v10 t7.C) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
      0x008f: PHI (r11v5 java.lang.Object) = (r11v3 java.lang.Object), (r11v4 java.lang.Object), (r11v4 java.lang.Object), (r11v18 java.lang.Object) binds: [B:28:0x0080, B:44:0x00c3, B:46:0x00d5, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p425t7.InterfaceC7403x, p425t7.InterfaceC7384e
    /* JADX INFO: renamed from: a */
    public java.lang.Object mo11351a(p425t7.InterfaceC7385f r11, p205W6.InterfaceC2717e r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p425t7.C7376C.mo11351a(t7.f, W6.e):java.lang.Object");
    }

    @Override // p425t7.InterfaceC7400u, p425t7.InterfaceC7385f
    /* JADX INFO: renamed from: b */
    public Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
        setValue(obj);
        return C2267A.f9604a;
    }

    @Override // p434u7.InterfaceC7470o
    /* JADX INFO: renamed from: c */
    public InterfaceC7384e mo34712c(InterfaceC2721i interfaceC2721i, int i8, EnumC7269a enumC7269a) {
        return AbstractC7377D.m34721d(this, interfaceC2721i, i8, enumC7269a);
    }

    @Override // p425t7.InterfaceC7401v
    /* JADX INFO: renamed from: d */
    public boolean mo34713d(Object obj, Object obj2) {
        if (obj == null) {
            obj = AbstractC7473r.f32516a;
        }
        if (obj2 == null) {
            obj2 = AbstractC7473r.f32516a;
        }
        return m34711p(obj, obj2);
    }

    @Override // p425t7.InterfaceC7401v
    public Object getValue() {
        C7615E c7615e = AbstractC7473r.f32516a;
        Object obj = f31908r.get(this);
        if (obj == c7615e) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p434u7.AbstractC7457b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C7378E mo34714h() {
        return new C7378E();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p434u7.AbstractC7457b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C7378E[] mo34715i(int i8) {
        return new C7378E[i8];
    }

    @Override // p425t7.InterfaceC7401v
    public void setValue(Object obj) {
        if (obj == null) {
            obj = AbstractC7473r.f32516a;
        }
        m34711p(null, obj);
    }
}
