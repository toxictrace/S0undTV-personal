package p235a0;

import java.util.LinkedHashSet;
import java.util.Set;
import p160R6.AbstractC2276h;
import p160R6.C2267A;
import p160R6.InterfaceC2275g;
import p216Y.InterfaceC2898J;
import p216Y.InterfaceC2899K;
import p216Y.InterfaceC2924t;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;

/* JADX INFO: renamed from: a0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3135d implements InterfaceC2898J {

    /* JADX INFO: renamed from: f */
    public static final b f12885f = new b(null);

    /* JADX INFO: renamed from: g */
    private static final Set f12886g = new LinkedHashSet();

    /* JADX INFO: renamed from: h */
    private static final C3139h f12887h = new C3139h();

    /* JADX INFO: renamed from: a */
    private final AbstractC5932l f12888a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3134c f12889b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6127p f12890c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6112a f12891d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2275g f12892e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: a0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC6233o implements InterfaceC6127p {

        /* JADX INFO: renamed from: o */
        public static final a f12893o = new a();

        a() {
            super(2);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2924t invoke(C5906U c5906u, AbstractC5932l abstractC5932l) {
            AbstractC6232n.m31003e(c5906u, "path");
            AbstractC6232n.m31003e(abstractC5932l, "<anonymous parameter 1>");
            return AbstractC3137f.m14272a(c5906u);
        }
    }

    /* JADX INFO: renamed from: a0.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m14267a() {
            return C3135d.f12886g;
        }

        /* JADX INFO: renamed from: b */
        public final C3139h m14268b() {
            return C3135d.f12887h;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a0.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6233o implements InterfaceC6112a {
        c() {
            super(0);
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C5906U mo1354c() {
            C5906U c5906u = (C5906U) C3135d.this.f12891d.mo1354c();
            boolean zIsAbsolute = c5906u.isAbsolute();
            C3135d c3135d = C3135d.this;
            if (zIsAbsolute) {
                return c5906u.m29604n();
            }
            throw new IllegalStateException(("OkioStorage requires absolute paths, but did not get an absolute path from producePath = " + c3135d.f12891d + ", instead got " + c5906u).toString());
        }
    }

    /* JADX INFO: renamed from: a0.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6233o implements InterfaceC6112a {
        d() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public final void m14270b() {
            b bVar = C3135d.f12885f;
            C3139h c3139hM14268b = bVar.m14268b();
            C3135d c3135d = C3135d.this;
            synchronized (c3139hM14268b) {
                bVar.m14267a().remove(c3135d.m14265f().toString());
                C2267A c2267a = C2267A.f9604a;
            }
        }

        @Override // p295f7.InterfaceC6112a
        /* JADX INFO: renamed from: c */
        public /* bridge */ /* synthetic */ Object mo1354c() {
            m14270b();
            return C2267A.f9604a;
        }
    }

    public C3135d(AbstractC5932l abstractC5932l, InterfaceC3134c interfaceC3134c, InterfaceC6127p interfaceC6127p, InterfaceC6112a interfaceC6112a) {
        AbstractC6232n.m31003e(abstractC5932l, "fileSystem");
        AbstractC6232n.m31003e(interfaceC3134c, "serializer");
        AbstractC6232n.m31003e(interfaceC6127p, "coordinatorProducer");
        AbstractC6232n.m31003e(interfaceC6112a, "producePath");
        this.f12888a = abstractC5932l;
        this.f12889b = interfaceC3134c;
        this.f12890c = interfaceC6127p;
        this.f12891d = interfaceC6112a;
        this.f12892e = AbstractC2276h.m10687b(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final C5906U m14265f() {
        return (C5906U) this.f12892e.getValue();
    }

    @Override // p216Y.InterfaceC2898J
    /* JADX INFO: renamed from: a */
    public InterfaceC2899K mo13499a() {
        String string = m14265f().toString();
        synchronized (f12887h) {
            Set set = f12886g;
            if (set.contains(string)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + string + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            set.add(string);
        }
        return new C3136e(this.f12888a, m14265f(), this.f12889b, (InterfaceC2924t) this.f12890c.invoke(m14265f(), this.f12888a), new d());
    }

    public /* synthetic */ C3135d(AbstractC5932l abstractC5932l, InterfaceC3134c interfaceC3134c, InterfaceC6127p interfaceC6127p, InterfaceC6112a interfaceC6112a, int i8, AbstractC6226h abstractC6226h) {
        this(abstractC5932l, interfaceC3134c, (i8 & 4) != 0 ? a.f12893o : interfaceC6127p, interfaceC6112a);
    }
}
