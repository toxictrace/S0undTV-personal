package p205W6;

import java.io.Serializable;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2716d implements InterfaceC2721i, Serializable {

    /* JADX INFO: renamed from: n */
    private final InterfaceC2721i f11417n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2721i.b f11418o;

    public C2716d(InterfaceC2721i interfaceC2721i, InterfaceC2721i.b bVar) {
        AbstractC6232n.m31003e(interfaceC2721i, "left");
        AbstractC6232n.m31003e(bVar, "element");
        this.f11417n = interfaceC2721i;
        this.f11418o = bVar;
    }

    /* JADX INFO: renamed from: d */
    private final boolean m12791d(InterfaceC2721i.b bVar) {
        return AbstractC6232n.m30999a(mo10367c(bVar.getKey()), bVar);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m12792e(C2716d c2716d) {
        while (m12791d(c2716d.f11418o)) {
            InterfaceC2721i interfaceC2721i = c2716d.f11417n;
            if (!(interfaceC2721i instanceof C2716d)) {
                AbstractC6232n.m31001c(interfaceC2721i, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return m12791d((InterfaceC2721i.b) interfaceC2721i);
            }
            c2716d = (C2716d) interfaceC2721i;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private final int m12793f() {
        int i8 = 2;
        C2716d c2716d = this;
        while (true) {
            InterfaceC2721i interfaceC2721i = c2716d.f11417n;
            c2716d = interfaceC2721i instanceof C2716d ? (C2716d) interfaceC2721i : null;
            if (c2716d == null) {
                return i8;
            }
            i8++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final String m12794g(String str, InterfaceC2721i.b bVar) {
        AbstractC6232n.m31003e(str, "acc");
        AbstractC6232n.m31003e(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: W0 */
    public /* bridge */ InterfaceC2721i mo10364W0(InterfaceC2721i interfaceC2721i) {
        return InterfaceC2721i.a.m12801b(this, interfaceC2721i);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: X */
    public Object mo10365X(Object obj, InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(interfaceC6127p, "operation");
        return interfaceC6127p.invoke(this.f11417n.mo10365X(obj, interfaceC6127p), this.f11418o);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: Y */
    public InterfaceC2721i mo10366Y(InterfaceC2721i.c cVar) {
        AbstractC6232n.m31003e(cVar, "key");
        if (this.f11418o.mo10367c(cVar) != null) {
            return this.f11417n;
        }
        InterfaceC2721i interfaceC2721iMo10366Y = this.f11417n.mo10366Y(cVar);
        if (interfaceC2721iMo10366Y == this.f11417n) {
            return this;
        }
        return interfaceC2721iMo10366Y == C2722j.f11421n ? this.f11418o : new C2716d(interfaceC2721iMo10366Y, this.f11418o);
    }

    @Override // p205W6.InterfaceC2721i
    /* JADX INFO: renamed from: c */
    public InterfaceC2721i.b mo10367c(InterfaceC2721i.c cVar) {
        AbstractC6232n.m31003e(cVar, "key");
        C2716d c2716d = this;
        while (true) {
            InterfaceC2721i.b bVarMo10367c = c2716d.f11418o.mo10367c(cVar);
            if (bVarMo10367c != null) {
                return bVarMo10367c;
            }
            InterfaceC2721i interfaceC2721i = c2716d.f11417n;
            if (!(interfaceC2721i instanceof C2716d)) {
                return interfaceC2721i.mo10367c(cVar);
            }
            c2716d = (C2716d) interfaceC2721i;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2716d)) {
            return false;
        }
        C2716d c2716d = (C2716d) obj;
        return c2716d.m12793f() == m12793f() && c2716d.m12792e(this);
    }

    public int hashCode() {
        return this.f11417n.hashCode() + this.f11418o.hashCode();
    }

    public String toString() {
        return '[' + ((String) mo10365X("", new InterfaceC6127p() { // from class: W6.c
            @Override // p295f7.InterfaceC6127p
            public final Object invoke(Object obj, Object obj2) {
                return C2716d.m12794g((String) obj, (InterfaceC2721i.b) obj2);
            }
        })) + ']';
    }
}
