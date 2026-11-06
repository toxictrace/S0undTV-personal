package p443v7;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: v7.P */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7626P {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f32861b = AtomicIntegerFieldUpdater.newUpdater(C7626P.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    private InterfaceC7627Q[] f32862a;

    /* JADX INFO: renamed from: g */
    private final InterfaceC7627Q[] m35210g() {
        InterfaceC7627Q[] interfaceC7627QArr = this.f32862a;
        if (interfaceC7627QArr == null) {
            InterfaceC7627Q[] interfaceC7627QArr2 = new InterfaceC7627Q[4];
            this.f32862a = interfaceC7627QArr2;
            return interfaceC7627QArr2;
        }
        if (m35217c() < interfaceC7627QArr.length) {
            return interfaceC7627QArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC7627QArr, m35217c() * 2);
        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
        InterfaceC7627Q[] interfaceC7627QArr3 = (InterfaceC7627Q[]) objArrCopyOf;
        this.f32862a = interfaceC7627QArr3;
        return interfaceC7627QArr3;
    }

    /* JADX INFO: renamed from: k */
    private final void m35211k(int i8) {
        f32861b.set(this, i8);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: l */
    private final void m35212l(int i8) {
        while (true) {
            int i9 = i8 * 2;
            int i10 = i9 + 1;
            if (i10 >= m35217c()) {
                return;
            }
            InterfaceC7627Q[] interfaceC7627QArr = this.f32862a;
            AbstractC6232n.m31000b(interfaceC7627QArr);
            int i11 = i9 + 2;
            if (i11 < m35217c()) {
                InterfaceC7627Q interfaceC7627Q = interfaceC7627QArr[i11];
                AbstractC6232n.m31000b(interfaceC7627Q);
                InterfaceC7627Q interfaceC7627Q2 = interfaceC7627QArr[i10];
                AbstractC6232n.m31000b(interfaceC7627Q2);
                if (((Comparable) interfaceC7627Q).compareTo(interfaceC7627Q2) >= 0) {
                    i11 = i10;
                }
            } else {
                i11 = i10;
            }
            InterfaceC7627Q interfaceC7627Q3 = interfaceC7627QArr[i8];
            AbstractC6232n.m31000b(interfaceC7627Q3);
            InterfaceC7627Q interfaceC7627Q4 = interfaceC7627QArr[i11];
            AbstractC6232n.m31000b(interfaceC7627Q4);
            if (((Comparable) interfaceC7627Q3).compareTo(interfaceC7627Q4) <= 0) {
                return;
            }
            m35214n(i8, i11);
            i8 = i11;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m35213m(int i8) {
        while (i8 > 0) {
            InterfaceC7627Q[] interfaceC7627QArr = this.f32862a;
            AbstractC6232n.m31000b(interfaceC7627QArr);
            int i9 = (i8 - 1) / 2;
            InterfaceC7627Q interfaceC7627Q = interfaceC7627QArr[i9];
            AbstractC6232n.m31000b(interfaceC7627Q);
            InterfaceC7627Q interfaceC7627Q2 = interfaceC7627QArr[i8];
            AbstractC6232n.m31000b(interfaceC7627Q2);
            if (((Comparable) interfaceC7627Q).compareTo(interfaceC7627Q2) <= 0) {
                return;
            }
            m35214n(i8, i9);
            i8 = i9;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m35214n(int i8, int i9) {
        InterfaceC7627Q[] interfaceC7627QArr = this.f32862a;
        AbstractC6232n.m31000b(interfaceC7627QArr);
        InterfaceC7627Q interfaceC7627Q = interfaceC7627QArr[i9];
        AbstractC6232n.m31000b(interfaceC7627Q);
        InterfaceC7627Q interfaceC7627Q2 = interfaceC7627QArr[i8];
        AbstractC6232n.m31000b(interfaceC7627Q2);
        interfaceC7627QArr[i8] = interfaceC7627Q;
        interfaceC7627QArr[i9] = interfaceC7627Q2;
        interfaceC7627Q.setIndex(i8);
        interfaceC7627Q2.setIndex(i9);
    }

    /* JADX INFO: renamed from: a */
    public final void m35215a(InterfaceC7627Q interfaceC7627Q) {
        interfaceC7627Q.mo33326b(this);
        InterfaceC7627Q[] interfaceC7627QArrM35210g = m35210g();
        int iM35217c = m35217c();
        m35211k(iM35217c + 1);
        interfaceC7627QArrM35210g[iM35217c] = interfaceC7627Q;
        interfaceC7627Q.setIndex(iM35217c);
        m35213m(iM35217c);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7627Q m35216b() {
        InterfaceC7627Q[] interfaceC7627QArr = this.f32862a;
        if (interfaceC7627QArr != null) {
            return interfaceC7627QArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m35217c() {
        return f32861b.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m35218e() {
        return m35217c() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC7627Q m35219f() {
        InterfaceC7627Q interfaceC7627QM35216b;
        synchronized (this) {
            interfaceC7627QM35216b = m35216b();
        }
        return interfaceC7627QM35216b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m35220h(InterfaceC7627Q interfaceC7627Q) {
        boolean z8;
        synchronized (this) {
            if (interfaceC7627Q.mo33327i() == null) {
                z8 = false;
            } else {
                m35221i(interfaceC7627Q.getIndex());
                z8 = true;
            }
        }
        return z8;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: i */
    public final InterfaceC7627Q m35221i(int i8) {
        InterfaceC7627Q[] interfaceC7627QArr = this.f32862a;
        AbstractC6232n.m31000b(interfaceC7627QArr);
        m35211k(m35217c() - 1);
        if (i8 < m35217c()) {
            m35214n(i8, m35217c());
            int i9 = (i8 - 1) / 2;
            if (i8 > 0) {
                InterfaceC7627Q interfaceC7627Q = interfaceC7627QArr[i8];
                AbstractC6232n.m31000b(interfaceC7627Q);
                InterfaceC7627Q interfaceC7627Q2 = interfaceC7627QArr[i9];
                AbstractC6232n.m31000b(interfaceC7627Q2);
                if (((Comparable) interfaceC7627Q).compareTo(interfaceC7627Q2) < 0) {
                    m35214n(i8, i9);
                    m35213m(i9);
                } else {
                    m35212l(i8);
                }
            } else {
                m35212l(i8);
            }
        }
        InterfaceC7627Q interfaceC7627Q3 = interfaceC7627QArr[m35217c()];
        AbstractC6232n.m31000b(interfaceC7627Q3);
        interfaceC7627Q3.mo33326b(null);
        interfaceC7627Q3.setIndex(-1);
        interfaceC7627QArr[m35217c()] = null;
        return interfaceC7627Q3;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC7627Q m35222j() {
        InterfaceC7627Q interfaceC7627QM35221i;
        synchronized (this) {
            interfaceC7627QM35221i = m35217c() > 0 ? m35221i(0) : null;
        }
        return interfaceC7627QM35221i;
    }
}
