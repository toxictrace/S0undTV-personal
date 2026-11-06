package p143P7;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p089J7.InterfaceC1361s;
import p098K7.AbstractC1492m;
import p125N7.AbstractC1759a;
import p125N7.C1761c;
import p125N7.C1762d;
import p160R6.C2280l;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: P7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2003e extends AbstractC1759a implements InterfaceC1361s.a {

    /* JADX INFO: renamed from: e */
    private final C1762d f8516e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1361s f8517f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1361s.f f8518g;

    /* JADX INFO: renamed from: h */
    private final AtomicReference f8519h;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {

        /* JADX INFO: renamed from: P7.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8049a implements a {

            /* JADX INFO: renamed from: a */
            public static final C8049a f8520a = new C8049a();

            private C8049a() {
            }
        }

        /* JADX INFO: renamed from: P7.e$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f8521a = new b();

            private b() {
            }
        }

        /* JADX INFO: renamed from: P7.e$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class c implements a {

            /* JADX INFO: renamed from: a */
            public static final c f8522a = new c();

            private c() {
            }
        }

        /* JADX INFO: renamed from: P7.e$a$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class d implements a {

            /* JADX INFO: renamed from: a */
            private final InterfaceC1361s.b f8523a;

            public d(InterfaceC1361s.b bVar) {
                AbstractC6232n.m31003e(bVar, "callback");
                this.f8523a = bVar;
            }

            /* JADX INFO: renamed from: a */
            public final InterfaceC1361s.b m9464a() {
                return this.f8523a;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2003e(C1762d c1762d, InterfaceC1361s interfaceC1361s, InterfaceC1361s.f fVar) {
        super(fVar.m6125a() + " dns", false);
        AbstractC6232n.m31003e(c1762d, "taskRunner");
        AbstractC6232n.m31003e(interfaceC1361s, "delegate");
        AbstractC6232n.m31003e(fVar, "request");
        this.f8516e = c1762d;
        this.f8517f = interfaceC1361s;
        this.f8518g = fVar;
        this.f8519h = new AtomicReference(a.c.f8522a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final boolean m9461m(a aVar) {
        AbstractC6232n.m31003e(aVar, "it");
        return aVar instanceof a.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final boolean m9462n(a aVar) {
        AbstractC6232n.m31003e(aVar, "it");
        return aVar instanceof a.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m9463o(a aVar) {
        AbstractC6232n.m31003e(aVar, "it");
        return aVar instanceof a.d;
    }

    @Override // p089J7.InterfaceC1361s.a
    /* JADX INFO: renamed from: a */
    public InterfaceC1361s.f mo6119a() {
        return this.f8518g;
    }

    @Override // p089J7.InterfaceC1361s.a
    /* JADX INFO: renamed from: b */
    public void mo6120b(InterfaceC1361s.b bVar) {
        AbstractC6232n.m31003e(bVar, "callback");
        a aVar = (a) AbstractC1492m.m6961p(this.f8519h, new a.d(bVar), new InterfaceC6123l() { // from class: P7.b
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return Boolean.valueOf(C2003e.m9461m((C2003e.a) obj));
            }
        });
        if (aVar instanceof a.c) {
            C1761c.m8396m(this.f8516e.m8423k(), this, 0L, 2, null);
        } else {
            if ((aVar instanceof a.d) || AbstractC6232n.m30999a(aVar, a.b.f8521a)) {
                throw new IllegalStateException("already enqueued");
            }
            if (!AbstractC6232n.m30999a(aVar, a.C8049a.f8520a)) {
                throw new C2280l();
            }
            bVar.mo6121a(this, new IOException("canceled"));
        }
    }

    @Override // p125N7.AbstractC1759a
    /* JADX INFO: renamed from: h */
    public long mo7941h() {
        InterfaceC1361s.b bVarM9464a;
        InterfaceC1361s.b bVarM9464a2;
        try {
            List listMo6117a = this.f8517f.mo6117a(mo6119a().m6125a());
            a aVar = (a) AbstractC1492m.m6961p(this.f8519h, a.b.f8521a, new InterfaceC6123l() { // from class: P7.c
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return Boolean.valueOf(C2003e.m9462n((C2003e.a) obj));
                }
            });
            a.d dVar = aVar instanceof a.d ? (a.d) aVar : null;
            if (dVar == null || (bVarM9464a2 = dVar.m9464a()) == null) {
                return -1L;
            }
            ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(listMo6117a, 10));
            Iterator it = listMo6117a.iterator();
            while (it.hasNext()) {
                arrayList.add(new InterfaceC1361s.e.a(mo6119a().m6125a(), (InetAddress) it.next()));
            }
            bVarM9464a2.mo6122b(this, true, arrayList);
            return -1L;
        } catch (UnknownHostException e9) {
            a aVar2 = (a) AbstractC1492m.m6961p(this.f8519h, a.b.f8521a, new InterfaceC6123l() { // from class: P7.d
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return Boolean.valueOf(C2003e.m9463o((C2003e.a) obj));
                }
            });
            a.d dVar2 = aVar2 instanceof a.d ? (a.d) aVar2 : null;
            if (dVar2 == null || (bVarM9464a = dVar2.m9464a()) == null) {
                return -1L;
            }
            bVarM9464a.mo6121a(this, e9);
            return -1L;
        }
    }
}
