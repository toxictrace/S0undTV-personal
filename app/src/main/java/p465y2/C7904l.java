package p465y2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p039E2.C0384j;

/* JADX INFO: renamed from: y2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7904l implements InterfaceC7905m, InterfaceC7902j {

    /* JADX INFO: renamed from: d */
    private final String f35097d;

    /* JADX INFO: renamed from: f */
    private final C0384j f35099f;

    /* JADX INFO: renamed from: a */
    private final Path f35094a = new Path();

    /* JADX INFO: renamed from: b */
    private final Path f35095b = new Path();

    /* JADX INFO: renamed from: c */
    private final Path f35096c = new Path();

    /* JADX INFO: renamed from: e */
    private final List f35098e = new ArrayList();

    /* JADX INFO: renamed from: y2.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f35100a;

        static {
            int[] iArr = new int[C0384j.a.values().length];
            f35100a = iArr;
            try {
                iArr[C0384j.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35100a[C0384j.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35100a[C0384j.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35100a[C0384j.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35100a[C0384j.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C7904l(C0384j c0384j) {
        this.f35097d = c0384j.m1713c();
        this.f35099f = c0384j;
    }

    /* JADX INFO: renamed from: a */
    private void m37178a() {
        for (int i8 = 0; i8 < this.f35098e.size(); i8++) {
            this.f35096c.addPath(((InterfaceC7905m) this.f35098e.get(i8)).mo37164i());
        }
    }

    /* JADX INFO: renamed from: e */
    private void m37179e(Path.Op op) {
        this.f35095b.reset();
        this.f35094a.reset();
        for (int size = this.f35098e.size() - 1; size >= 1; size--) {
            InterfaceC7905m interfaceC7905m = (InterfaceC7905m) this.f35098e.get(size);
            if (interfaceC7905m instanceof C7896d) {
                C7896d c7896d = (C7896d) interfaceC7905m;
                List listM37166m = c7896d.m37166m();
                for (int size2 = listM37166m.size() - 1; size2 >= 0; size2--) {
                    Path pathMo37164i = ((InterfaceC7905m) listM37166m.get(size2)).mo37164i();
                    pathMo37164i.transform(c7896d.m37167n());
                    this.f35095b.addPath(pathMo37164i);
                }
            } else {
                this.f35095b.addPath(interfaceC7905m.mo37164i());
            }
        }
        InterfaceC7905m interfaceC7905m2 = (InterfaceC7905m) this.f35098e.get(0);
        if (interfaceC7905m2 instanceof C7896d) {
            C7896d c7896d2 = (C7896d) interfaceC7905m2;
            List listM37166m2 = c7896d2.m37166m();
            for (int i8 = 0; i8 < listM37166m2.size(); i8++) {
                Path pathMo37164i2 = ((InterfaceC7905m) listM37166m2.get(i8)).mo37164i();
                pathMo37164i2.transform(c7896d2.m37167n());
                this.f35094a.addPath(pathMo37164i2);
            }
        } else {
            this.f35094a.set(interfaceC7905m2.mo37164i());
        }
        this.f35096c.op(this.f35094a, this.f35095b, op);
    }

    @Override // p465y2.InterfaceC7895c
    /* JADX INFO: renamed from: c */
    public void mo2277c(List list, List list2) {
        for (int i8 = 0; i8 < this.f35098e.size(); i8++) {
            ((InterfaceC7905m) this.f35098e.get(i8)).mo2277c(list, list2);
        }
    }

    @Override // p465y2.InterfaceC7902j
    /* JADX INFO: renamed from: g */
    public void mo37177g(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC7895c interfaceC7895c = (InterfaceC7895c) listIterator.previous();
            if (interfaceC7895c instanceof InterfaceC7905m) {
                this.f35098e.add((InterfaceC7905m) interfaceC7895c);
                listIterator.remove();
            }
        }
    }

    @Override // p465y2.InterfaceC7905m
    /* JADX INFO: renamed from: i */
    public Path mo37164i() {
        this.f35096c.reset();
        if (this.f35099f.m1714d()) {
            return this.f35096c;
        }
        int i8 = a.f35100a[this.f35099f.m1712b().ordinal()];
        if (i8 == 1) {
            m37178a();
        } else if (i8 == 2) {
            m37179e(Path.Op.UNION);
        } else if (i8 == 3) {
            m37179e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i8 == 4) {
            m37179e(Path.Op.INTERSECT);
        } else if (i8 == 5) {
            m37179e(Path.Op.XOR);
        }
        return this.f35096c;
    }
}
