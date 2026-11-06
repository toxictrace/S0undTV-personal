package p216Y;

import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2903O implements InterfaceC2721i.b {

    /* JADX INFO: renamed from: p */
    public static final a f12016p = new a(null);

    /* JADX INFO: renamed from: q */
    private static final String f12017q = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: n */
    private final C2903O f12018n;

    /* JADX INFO: renamed from: o */
    private final C2915k f12019o;

    /* JADX INFO: renamed from: Y.O$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: Y.O$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8073a implements InterfaceC2721i.c {

            /* JADX INFO: renamed from: n */
            public static final C8073a f12020n = new C8073a();

            private C8073a() {
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C2903O(C2903O c2903o, C2915k c2915k) {
        AbstractC6232n.m31003e(c2915k, "instance");
        this.f12018n = c2903o;
        this.f12019o = c2915k;
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC2721i.b.a.m12806d(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        return InterfaceC2721i.b.a.m12803a(this, obj, interfaceC6127p);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12805c(this, cVar);
    }

    /* JADX INFO: renamed from: b */
    public final void m13505b(InterfaceC2913i interfaceC2913i) {
        AbstractC6232n.m31003e(interfaceC2913i, "candidate");
        if (this.f12019o == interfaceC2913i) {
            throw new IllegalStateException(f12017q.toString());
        }
        C2903O c2903o = this.f12018n;
        if (c2903o != null) {
            c2903o.m13505b(interfaceC2913i);
        }
    }

    @Override // p205W6.InterfaceC2721i.b, p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        return InterfaceC2721i.b.a.m12804b(this, cVar);
    }

    @Override // p205W6.InterfaceC2721i.b
    public InterfaceC2721i.c getKey() {
        return a.C8073a.f12020n;
    }
}
