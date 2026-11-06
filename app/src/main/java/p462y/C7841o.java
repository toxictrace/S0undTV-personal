package p462y;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import p426u.C7409d;
import p453x.AbstractC7738b;
import p453x.C7741e;
import p453x.C7742f;

/* JADX INFO: renamed from: y.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7841o {

    /* JADX INFO: renamed from: g */
    static int f34151g;

    /* JADX INFO: renamed from: b */
    int f34153b;

    /* JADX INFO: renamed from: d */
    int f34155d;

    /* JADX INFO: renamed from: a */
    ArrayList f34152a = new ArrayList();

    /* JADX INFO: renamed from: c */
    boolean f34154c = false;

    /* JADX INFO: renamed from: e */
    ArrayList f34156e = null;

    /* JADX INFO: renamed from: f */
    private int f34157f = -1;

    /* JADX INFO: renamed from: y.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        WeakReference f34158a;

        /* JADX INFO: renamed from: b */
        int f34159b;

        /* JADX INFO: renamed from: c */
        int f34160c;

        /* JADX INFO: renamed from: d */
        int f34161d;

        /* JADX INFO: renamed from: e */
        int f34162e;

        /* JADX INFO: renamed from: f */
        int f34163f;

        /* JADX INFO: renamed from: g */
        int f34164g;

        a(C7741e c7741e, C7409d c7409d, int i8) {
            this.f34158a = new WeakReference(c7741e);
            this.f34159b = c7409d.m34905y(c7741e.f33380O);
            this.f34160c = c7409d.m34905y(c7741e.f33381P);
            this.f34161d = c7409d.m34905y(c7741e.f33382Q);
            this.f34162e = c7409d.m34905y(c7741e.f33383R);
            this.f34163f = c7409d.m34905y(c7741e.f33384S);
            this.f34164g = i8;
        }
    }

    public C7841o(int i8) {
        int i9 = f34151g;
        f34151g = i9 + 1;
        this.f34153b = i9;
        this.f34155d = i8;
    }

    /* JADX INFO: renamed from: e */
    private String m36576e() {
        int i8 = this.f34155d;
        if (i8 == 0) {
            return "Horizontal";
        }
        if (i8 == 1) {
            return "Vertical";
        }
        return i8 == 2 ? "Both" : "Unknown";
    }

    /* JADX INFO: renamed from: j */
    private int m36577j(C7409d c7409d, ArrayList arrayList, int i8) {
        int iM34905y;
        int iM34905y2;
        C7742f c7742f = (C7742f) ((C7741e) arrayList.get(0)).m35698K();
        c7409d.m34886E();
        c7742f.mo35633g(c7409d, false);
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            ((C7741e) arrayList.get(i9)).mo35633g(c7409d, false);
        }
        if (i8 == 0 && c7742f.f33460W0 > 0) {
            AbstractC7738b.m35644b(c7742f, c7409d, arrayList, 0);
        }
        if (i8 == 1 && c7742f.f33461X0 > 0) {
            AbstractC7738b.m35644b(c7742f, c7409d, arrayList, 1);
        }
        try {
            c7409d.m34884A();
        } catch (Exception e9) {
            System.err.println(e9.toString() + "\n" + Arrays.toString(e9.getStackTrace()).replace("[", "   at ").replace(",", "\n   at").replace("]", ""));
        }
        this.f34156e = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            this.f34156e.add(new a((C7741e) arrayList.get(i10), c7409d, i8));
        }
        if (i8 == 0) {
            iM34905y = c7409d.m34905y(c7742f.f33380O);
            iM34905y2 = c7409d.m34905y(c7742f.f33382Q);
            c7409d.m34886E();
        } else {
            iM34905y = c7409d.m34905y(c7742f.f33381P);
            iM34905y2 = c7409d.m34905y(c7742f.f33383R);
            c7409d.m34886E();
        }
        return iM34905y2 - iM34905y;
    }

    /* JADX INFO: renamed from: a */
    public boolean m36578a(C7741e c7741e) {
        if (this.f34152a.contains(c7741e)) {
            return false;
        }
        this.f34152a.add(c7741e);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m36579b(ArrayList arrayList) {
        int size = this.f34152a.size();
        if (this.f34157f != -1 && size > 0) {
            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                C7841o c7841o = (C7841o) arrayList.get(i8);
                if (this.f34157f == c7841o.f34153b) {
                    m36583g(this.f34155d, c7841o);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m36580c() {
        return this.f34153b;
    }

    /* JADX INFO: renamed from: d */
    public int m36581d() {
        return this.f34155d;
    }

    /* JADX INFO: renamed from: f */
    public int m36582f(C7409d c7409d, int i8) {
        if (this.f34152a.size() == 0) {
            return 0;
        }
        return m36577j(c7409d, this.f34152a, i8);
    }

    /* JADX INFO: renamed from: g */
    public void m36583g(int i8, C7841o c7841o) {
        ArrayList arrayList = this.f34152a;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            C7741e c7741e = (C7741e) obj;
            c7841o.m36578a(c7741e);
            if (i8 == 0) {
                c7741e.f33373I0 = c7841o.m36580c();
            } else {
                c7741e.f33375J0 = c7841o.m36580c();
            }
        }
        this.f34157f = c7841o.f34153b;
    }

    /* JADX INFO: renamed from: h */
    public void m36584h(boolean z8) {
        this.f34154c = z8;
    }

    /* JADX INFO: renamed from: i */
    public void m36585i(int i8) {
        this.f34155d = i8;
    }

    public String toString() {
        String str = m36576e() + " [" + this.f34153b + "] <";
        ArrayList arrayList = this.f34152a;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            str = str + " " + ((C7741e) obj).m35774t();
        }
        return str + " >";
    }
}
