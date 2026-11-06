package p457x3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p169S6.AbstractC2370p;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: x3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7772h extends AbstractC7767c {

    /* JADX INFO: renamed from: q */
    private List f33687q;

    /* JADX INFO: renamed from: r */
    private float f33688r;

    /* JADX INFO: renamed from: s */
    private float f33689s;

    /* JADX INFO: renamed from: t */
    private float f33690t;

    /* JADX INFO: renamed from: u */
    private float f33691u;

    /* JADX INFO: renamed from: v */
    private boolean f33692v;

    /* JADX INFO: renamed from: x3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        UP,
        DOWN,
        CLOSEST;


        /* JADX INFO: renamed from: r */
        private static final /* synthetic */ InterfaceC2980a f33697r = AbstractC2981b.m13799a(m36071b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7772h(List list, String str) {
        super(str);
        AbstractC6232n.m31003e(list, "entries");
        AbstractC6232n.m31003e(str, "label");
        List list2 = list instanceof ArrayList ? (ArrayList) list : null;
        this.f33687q = list2 == null ? AbstractC2370p.m11091m0(list) : list2;
        this.f33688r = -3.4028235E38f;
        this.f33689s = Float.MAX_VALUE;
        this.f33690t = -3.4028235E38f;
        this.f33691u = Float.MAX_VALUE;
        m36062q0();
    }

    /* JADX INFO: renamed from: u0 */
    private final int m36060u0(C7773i c7773i) {
        float fM36072e = c7773i.m36072e();
        int size = this.f33687q.size() - 1;
        int i8 = 0;
        while (i8 <= size) {
            int i9 = (i8 + size) >>> 1;
            float fM36072e2 = ((C7773i) this.f33687q.get(i9)).m36072e();
            if (fM36072e2 < fM36072e) {
                i8 = i9 + 1;
            } else {
                if (fM36072e2 <= fM36072e) {
                    if (this.f33687q.get(i9) == c7773i) {
                        return i9;
                    }
                    for (int i10 = i9 - 1; i10 >= 0 && ((C7773i) this.f33687q.get(i10)).m36072e() == fM36072e; i10--) {
                        if (this.f33687q.get(i10) == c7773i) {
                            return i10;
                        }
                    }
                    do {
                        i9++;
                        if (i9 >= this.f33687q.size() || ((C7773i) this.f33687q.get(i9)).m36072e() != fM36072e) {
                            break;
                        }
                    } while (this.f33687q.get(i9) != c7773i);
                    return i9;
                }
                size = i9 - 1;
            }
        }
        return -1;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: A */
    public boolean mo668A() {
        return this.f33692v;
    }

    /* JADX INFO: renamed from: A0 */
    public final String m36061A0() {
        return "DataSet, label: " + mo699s() + ", entries: " + this.f33687q.size() + "\n";
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: C */
    public C7773i mo670C(int i8) {
        return (C7773i) this.f33687q.get(i8);
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: N */
    public boolean mo676N(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "e");
        m36063r0(c7773i);
        return this.f33687q.add(c7773i);
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: O */
    public void mo677O(float f9, float f10) {
        m36069y0(-3.4028235E38f);
        m36070z0(Float.MAX_VALUE);
        if (this.f33687q.isEmpty()) {
            return;
        }
        int iMo688b = mo688b(f9, Float.NaN, a.DOWN);
        int iMo688b2 = mo688b(f10, Float.NaN, a.UP);
        if (iMo688b < 0 || iMo688b2 < iMo688b || iMo688b > iMo688b2) {
            return;
        }
        while (true) {
            m36065t0((C7773i) this.f33687q.get(iMo688b));
            if (iMo688b == iMo688b2) {
                return;
            } else {
                iMo688b++;
            }
        }
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: P */
    public List mo678P(float f9) {
        ArrayList arrayList = new ArrayList();
        int size = this.f33687q.size() - 1;
        int i8 = 0;
        while (i8 <= size) {
            int i9 = (size + i8) / 2;
            C7773i c7773i = (C7773i) this.f33687q.get(i9);
            if (f9 == c7773i.m36072e()) {
                while (i9 > 0 && ((C7773i) this.f33687q.get(i9 - 1)).m36072e() == f9) {
                    i9--;
                }
                int size2 = this.f33687q.size();
                while (i9 < size2) {
                    C7773i c7773i2 = (C7773i) this.f33687q.get(i9);
                    if (c7773i2.m36072e() != f9) {
                        return arrayList;
                    }
                    arrayList.add(c7773i2);
                    i9++;
                }
                break;
            }
            if (f9 > c7773i.m36072e()) {
                i8 = i9 + 1;
            } else {
                size = i9 - 1;
            }
        }
        return arrayList;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: Q */
    public float mo679Q() {
        return this.f33690t;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: X */
    public int mo685X() {
        return this.f33687q.size();
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: b */
    public int mo688b(float f9, float f10, a aVar) {
        int i8;
        C7773i c7773i;
        AbstractC6232n.m31003e(aVar, "rounding");
        if (this.f33687q.isEmpty() || Float.isNaN(f9)) {
            return -1;
        }
        int size = this.f33687q.size() - 1;
        int i9 = 0;
        while (i9 < size) {
            int i10 = (i9 + size) / 2;
            float fM36072e = ((C7773i) this.f33687q.get(i10)).m36072e() - f9;
            int i11 = i10 + 1;
            float fM36072e2 = ((C7773i) this.f33687q.get(i11)).m36072e() - f9;
            float fAbs = Math.abs(fM36072e);
            float fAbs2 = Math.abs(fM36072e2);
            if (fAbs2 >= fAbs && (fAbs < fAbs2 || fM36072e >= 0.0d)) {
                size = i10;
            } else {
                i9 = i11;
            }
        }
        float fM36072e3 = ((C7773i) this.f33687q.get(size)).m36072e();
        if (aVar == a.UP) {
            if (fM36072e3 < f9 && size < this.f33687q.size() - 1) {
                size++;
            }
        } else if (aVar == a.DOWN && fM36072e3 > f9 && size > 0) {
            size--;
        }
        if (Float.isNaN(f10)) {
            return size;
        }
        while (size > 0 && ((C7773i) this.f33687q.get(size - 1)).m36072e() == fM36072e3) {
            size--;
        }
        float fM36040d = ((C7773i) this.f33687q.get(size)).m36040d();
        loop2: while (true) {
            i8 = size;
            do {
                size++;
                if (size >= this.f33687q.size()) {
                    break loop2;
                }
                c7773i = (C7773i) this.f33687q.get(size);
                if (c7773i.m36072e() != fM36072e3) {
                    break loop2;
                }
            } while (Math.abs(c7773i.m36040d() - f10) > Math.abs(fM36040d - f10));
            fM36040d = c7773i.m36040d();
        }
        return i8;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: b0 */
    public boolean mo689b0(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "e");
        boolean zRemove = this.f33687q.remove(c7773i);
        if (zRemove) {
            m36062q0();
        }
        return zRemove;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: d */
    public int mo691d(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "e");
        int iM36060u0 = m36060u0(c7773i);
        if (iM36060u0 >= 0) {
            return iM36060u0;
        }
        int size = this.f33687q.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (this.f33687q.get(i8) == c7773i) {
                return i8;
            }
        }
        return -1;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: e0 */
    public C7773i mo692e0(float f9, float f10, a aVar) {
        AbstractC6232n.m31003e(aVar, "rounding");
        int iMo688b = mo688b(f9, f10, aVar);
        if (iMo688b > -1) {
            return (C7773i) this.f33687q.get(iMo688b);
        }
        return null;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: i */
    public float mo694i() {
        return this.f33691u;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: k */
    public float mo695k() {
        return this.f33688r;
    }

    /* JADX INFO: renamed from: q0 */
    public void m36062q0() {
        m36066v0(false);
        m36069y0(-3.4028235E38f);
        m36070z0(Float.MAX_VALUE);
        m36067w0(-3.4028235E38f);
        m36068x0(Float.MAX_VALUE);
        if (this.f33687q.isEmpty()) {
            return;
        }
        Iterator it = this.f33687q.iterator();
        while (it.hasNext()) {
            m36063r0((C7773i) it.next());
        }
    }

    /* JADX INFO: renamed from: r0 */
    protected void m36063r0(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "e");
        m36064s0(c7773i);
        m36065t0(c7773i);
    }

    /* JADX INFO: renamed from: s0 */
    protected final void m36064s0(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "e");
        if (c7773i.m36072e() < mo694i()) {
            m36068x0(c7773i.m36072e());
        }
        if (c7773i.m36072e() > mo679Q()) {
            m36067w0(c7773i.m36072e());
        }
    }

    /* JADX INFO: renamed from: t0 */
    protected void m36065t0(C7773i c7773i) {
        AbstractC6232n.m31003e(c7773i, "e");
        float fM36040d = c7773i.m36040d();
        if (Float.isInfinite(fM36040d) || Float.isNaN(fM36040d)) {
            m36066v0(true);
            return;
        }
        if (c7773i.m36040d() < mo700u()) {
            m36070z0(c7773i.m36040d());
        }
        if (c7773i.m36040d() > mo695k()) {
            m36069y0(c7773i.m36040d());
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(m36061A0());
        Iterator it = this.f33687q.iterator();
        while (it.hasNext()) {
            sb.append(((C7773i) it.next()).toString());
            sb.append(" ");
        }
        String string = sb.toString();
        AbstractC6232n.m31002d(string, "toString(...)");
        return string;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: u */
    public float mo700u() {
        return this.f33689s;
    }

    /* JADX INFO: renamed from: v0 */
    protected void m36066v0(boolean z8) {
        this.f33692v = z8;
    }

    /* JADX INFO: renamed from: w0 */
    protected void m36067w0(float f9) {
        this.f33690t = f9;
    }

    /* JADX INFO: renamed from: x0 */
    protected void m36068x0(float f9) {
        this.f33691u = f9;
    }

    /* JADX INFO: renamed from: y0 */
    protected void m36069y0(float f9) {
        this.f33688r = f9;
    }

    /* JADX INFO: renamed from: z0 */
    protected void m36070z0(float f9) {
        this.f33689s = f9;
    }
}
