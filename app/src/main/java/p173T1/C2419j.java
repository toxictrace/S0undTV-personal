package p173T1;

import java.util.Iterator;
import p160R6.AbstractC2269a;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p205W6.InterfaceC2721i;
import p227Z1.InterfaceC3041b;
import p227Z1.InterfaceC3044e;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p408s.C7171k;
import p479z7.AbstractC8018g;
import p479z7.InterfaceC8012a;

/* JADX INFO: renamed from: T1.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2419j implements InterfaceC3041b, InterfaceC8012a {

    /* JADX INFO: renamed from: n */
    private final InterfaceC3041b f10031n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC8012a f10032o;

    /* JADX INFO: renamed from: p */
    private InterfaceC2721i f10033p;

    /* JADX INFO: renamed from: q */
    private Throwable f10034q;

    /* JADX INFO: renamed from: r */
    private final b f10035r;

    /* JADX INFO: renamed from: T1.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements InterfaceC3044e {

        /* JADX INFO: renamed from: n */
        private final InterfaceC3044e f10036n;

        public a(InterfaceC3044e interfaceC3044e) {
            AbstractC6232n.m31003e(interfaceC3044e, "delegate");
            this.f10036n = interfaceC3044e;
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: Q */
        public boolean mo11339Q(int i8) {
            return this.f10036n.mo11339Q(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: U0 */
        public boolean mo11340U0() {
            return this.f10036n.mo11340U0();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: W */
        public void mo11341W(int i8, String str) {
            AbstractC6232n.m31003e(str, "value");
            this.f10036n.mo11341W(i8, str);
        }

        @Override // p227Z1.InterfaceC3044e, java.lang.AutoCloseable
        public void close() {
            this.f10036n.reset();
            this.f10036n.mo11344l();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: g */
        public void mo11342g(int i8, long j8) {
            this.f10036n.mo11342g(i8, j8);
        }

        @Override // p227Z1.InterfaceC3044e
        public int getColumnCount() {
            return this.f10036n.getColumnCount();
        }

        @Override // p227Z1.InterfaceC3044e
        public String getColumnName(int i8) {
            return this.f10036n.getColumnName(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        public long getLong(int i8) {
            return this.f10036n.getLong(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: h */
        public void mo11343h(int i8) {
            this.f10036n.mo11343h(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        public boolean isNull(int i8) {
            return this.f10036n.isNull(i8);
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: l */
        public void mo11344l() {
            this.f10036n.mo11344l();
        }

        @Override // p227Z1.InterfaceC3044e
        public void reset() {
            this.f10036n.reset();
        }

        @Override // p227Z1.InterfaceC3044e
        /* JADX INFO: renamed from: x0 */
        public String mo11345x0(int i8) {
            return this.f10036n.mo11345x0(i8);
        }
    }

    /* JADX INFO: renamed from: T1.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private final class b extends C7171k {
        public b(int i8) {
            super(i8);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p408s.C7171k
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public InterfaceC3044e mo11346a(String str) {
            AbstractC6232n.m31003e(str, "key");
            return C2419j.this.f10031n.mo11331b1(str);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p408s.C7171k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void mo11347b(boolean z8, String str, InterfaceC3044e interfaceC3044e, InterfaceC3044e interfaceC3044e2) {
            AbstractC6232n.m31003e(str, "key");
            AbstractC6232n.m31003e(interfaceC3044e, "oldValue");
            interfaceC3044e.close();
            super.mo11347b(z8, str, interfaceC3044e, interfaceC3044e2);
        }
    }

    public C2419j(InterfaceC3041b interfaceC3041b, InterfaceC8012a interfaceC8012a, int i8) {
        AbstractC6232n.m31003e(interfaceC3041b, "delegate");
        AbstractC6232n.m31003e(interfaceC8012a, "lock");
        this.f10031n = interfaceC3041b;
        this.f10032o = interfaceC8012a;
        this.f10035r = i8 > 0 ? new b(i8) : null;
    }

    /* JADX INFO: renamed from: b */
    public final void m11330b(StringBuilder sb) {
        AbstractC6232n.m31003e(sb, "builder");
        if (this.f10033p == null && this.f10034q == null) {
            sb.append("\t\tStatus: Free connection");
            sb.append('\n');
        } else {
            sb.append("\t\tStatus: Acquired connection");
            sb.append('\n');
            InterfaceC2721i interfaceC2721i = this.f10033p;
            if (interfaceC2721i != null) {
                sb.append("\t\tCoroutine: " + interfaceC2721i);
                sb.append('\n');
            }
            Throwable th = this.f10034q;
            if (th != null) {
                sb.append("\t\tAcquired:");
                sb.append('\n');
                Iterator it = AbstractC2370p.m11061I(AbstractC6817n.m32549o0(AbstractC2269a.m10682b(th)), 1).iterator();
                while (it.hasNext()) {
                    sb.append("\t\t" + ((String) it.next()));
                    sb.append('\n');
                }
            }
        }
        if (this.f10035r != null) {
            sb.append("\t\tPrepared Statement Cache Size: " + this.f10035r.m33847i());
            sb.append('\n');
        }
    }

    @Override // p227Z1.InterfaceC3041b
    /* JADX INFO: renamed from: b1 */
    public InterfaceC3044e mo11331b1(String str) {
        AbstractC6232n.m31003e(str, "sql");
        b bVar = this.f10035r;
        if (bVar == null) {
            return this.f10031n.mo11331b1(str);
        }
        Object objM33843d = bVar.m33843d(str);
        AbstractC6232n.m31000b(objM33843d);
        return new a((InterfaceC3044e) objM33843d);
    }

    @Override // p479z7.InterfaceC8012a
    /* JADX INFO: renamed from: c */
    public boolean mo11332c(Object obj) {
        return this.f10032o.mo11332c(obj);
    }

    @Override // p227Z1.InterfaceC3041b, java.lang.AutoCloseable
    public void close() {
        b bVar = this.f10035r;
        if (bVar != null) {
            bVar.m33842c();
        }
        this.f10031n.close();
    }

    @Override // p227Z1.InterfaceC3041b
    /* JADX INFO: renamed from: j */
    public boolean mo11333j() {
        return this.f10031n.mo11333j();
    }

    @Override // p479z7.InterfaceC8012a
    /* JADX INFO: renamed from: k */
    public boolean mo11334k() {
        return this.f10032o.mo11334k();
    }

    @Override // p479z7.InterfaceC8012a
    /* JADX INFO: renamed from: m */
    public void mo11335m(Object obj) {
        this.f10032o.mo11335m(obj);
    }

    @Override // p479z7.InterfaceC8012a
    /* JADX INFO: renamed from: n */
    public Object mo11336n(Object obj, InterfaceC2717e interfaceC2717e) {
        return this.f10032o.mo11336n(obj, interfaceC2717e);
    }

    /* JADX INFO: renamed from: r */
    public final C2419j m11337r(InterfaceC2721i interfaceC2721i) {
        AbstractC6232n.m31003e(interfaceC2721i, "context");
        this.f10033p = interfaceC2721i;
        this.f10034q = new Throwable();
        return this;
    }

    public String toString() {
        return this.f10031n.toString();
    }

    /* JADX INFO: renamed from: v */
    public final C2419j m11338v() {
        this.f10033p = null;
        this.f10034q = null;
        return this;
    }

    public /* synthetic */ C2419j(InterfaceC3041b interfaceC3041b, InterfaceC8012a interfaceC8012a, int i8, int i9, AbstractC6226h abstractC6226h) {
        this(interfaceC3041b, (i9 & 2) != 0 ? AbstractC8018g.m37586b(false, 1, null) : interfaceC8012a, i8);
    }
}
