package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.C */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3491C {

    /* JADX INFO: renamed from: a */
    private final a f15120a;

    /* JADX INFO: renamed from: b */
    private final Object f15121b;

    /* JADX INFO: renamed from: c */
    private final Object f15122c;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.C$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC3535k0.b f15123a;

        /* JADX INFO: renamed from: b */
        public final Object f15124b;

        /* JADX INFO: renamed from: c */
        public final AbstractC3535k0.b f15125c;

        /* JADX INFO: renamed from: d */
        public final Object f15126d;

        public a(AbstractC3535k0.b bVar, Object obj, AbstractC3535k0.b bVar2, Object obj2) {
            this.f15123a = bVar;
            this.f15124b = obj;
            this.f15125c = bVar2;
            this.f15126d = obj2;
        }
    }

    private C3491C(AbstractC3535k0.b bVar, Object obj, AbstractC3535k0.b bVar2, Object obj2) {
        this.f15120a = new a(bVar, obj, bVar2, obj2);
        this.f15121b = obj;
        this.f15122c = obj2;
    }

    /* JADX INFO: renamed from: b */
    static int m16020b(a aVar, Object obj, Object obj2) {
        return C3542q.m16727b(aVar.f15123a, 1, obj) + C3542q.m16727b(aVar.f15125c, 2, obj2);
    }

    /* JADX INFO: renamed from: d */
    public static C3491C m16021d(AbstractC3535k0.b bVar, Object obj, AbstractC3535k0.b bVar2, Object obj2) {
        return new C3491C(bVar, obj, bVar2, obj2);
    }

    /* JADX INFO: renamed from: e */
    static void m16022e(AbstractC3530i abstractC3530i, a aVar, Object obj, Object obj2) {
        C3542q.m16737u(abstractC3530i, aVar.f15123a, 1, obj);
        C3542q.m16737u(abstractC3530i, aVar.f15125c, 2, obj2);
    }

    /* JADX INFO: renamed from: a */
    public int m16023a(int i8, Object obj, Object obj2) {
        return AbstractC3530i.m16464O(i8) + AbstractC3530i.m16495y(m16020b(this.f15120a, obj, obj2));
    }

    /* JADX INFO: renamed from: c */
    a m16024c() {
        return this.f15120a;
    }
}
