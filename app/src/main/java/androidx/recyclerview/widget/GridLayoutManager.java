package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import p144Q.C2031y;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: U */
    private static final Set f18740U = Collections.unmodifiableSet(new HashSet(Arrays.asList(17, 66, 33, 130)));

    /* JADX INFO: renamed from: I */
    boolean f18741I;

    /* JADX INFO: renamed from: J */
    int f18742J;

    /* JADX INFO: renamed from: K */
    int[] f18743K;

    /* JADX INFO: renamed from: L */
    View[] f18744L;

    /* JADX INFO: renamed from: M */
    final SparseIntArray f18745M;

    /* JADX INFO: renamed from: N */
    final SparseIntArray f18746N;

    /* JADX INFO: renamed from: O */
    AbstractC4065d f18747O;

    /* JADX INFO: renamed from: P */
    final Rect f18748P;

    /* JADX INFO: renamed from: Q */
    private boolean f18749Q;

    /* JADX INFO: renamed from: R */
    private int f18750R;

    /* JADX INFO: renamed from: S */
    int f18751S;

    /* JADX INFO: renamed from: T */
    int f18752T;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class C4062a {
        /* JADX INFO: renamed from: a */
        static boolean m20747a(View view) {
            return view.isAccessibilityFocused();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class C4063b extends AbstractC4065d {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC4065d
        /* JADX INFO: renamed from: e */
        public int mo20748e(int i8, int i9) {
            return i8 % i9;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC4065d
        /* JADX INFO: renamed from: f */
        public int mo20749f(int i8) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC4065d {

        /* JADX INFO: renamed from: a */
        final SparseIntArray f18755a = new SparseIntArray();

        /* JADX INFO: renamed from: b */
        final SparseIntArray f18756b = new SparseIntArray();

        /* JADX INFO: renamed from: c */
        private boolean f18757c = false;

        /* JADX INFO: renamed from: d */
        private boolean f18758d = false;

        /* JADX INFO: renamed from: a */
        static int m20752a(SparseIntArray sparseIntArray, int i8) {
            int size = sparseIntArray.size() - 1;
            int i9 = 0;
            while (i9 <= size) {
                int i10 = (i9 + size) >>> 1;
                if (sparseIntArray.keyAt(i10) < i8) {
                    i9 = i10 + 1;
                } else {
                    size = i10 - 1;
                }
            }
            int i11 = i9 - 1;
            if (i11 < 0 || i11 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i11);
        }

        /* JADX INFO: renamed from: b */
        int m20753b(int i8, int i9) {
            if (!this.f18758d) {
                return m20755d(i8, i9);
            }
            int i10 = this.f18756b.get(i8, -1);
            if (i10 != -1) {
                return i10;
            }
            int iM20755d = m20755d(i8, i9);
            this.f18756b.put(i8, iM20755d);
            return iM20755d;
        }

        /* JADX INFO: renamed from: c */
        int m20754c(int i8, int i9) {
            if (!this.f18757c) {
                return mo20748e(i8, i9);
            }
            int i10 = this.f18755a.get(i8, -1);
            if (i10 != -1) {
                return i10;
            }
            int iMo20748e = mo20748e(i8, i9);
            this.f18755a.put(i8, iMo20748e);
            return iMo20748e;
        }

        /* JADX INFO: renamed from: d */
        public int m20755d(int i8, int i9) {
            int i10;
            int i11;
            int iM20754c;
            int iM20752a;
            if (!this.f18758d || (iM20752a = m20752a(this.f18756b, i8)) == -1) {
                i10 = 0;
                i11 = 0;
                iM20754c = 0;
            } else {
                i10 = this.f18756b.get(iM20752a);
                i11 = iM20752a + 1;
                iM20754c = m20754c(iM20752a, i9) + mo20749f(iM20752a);
                if (iM20754c == i9) {
                    i10++;
                    iM20754c = 0;
                }
            }
            int iMo20749f = mo20749f(i8);
            while (i11 < i8) {
                int iMo20749f2 = mo20749f(i11);
                iM20754c += iMo20749f2;
                if (iM20754c == i9) {
                    i10++;
                    iM20754c = 0;
                } else if (iM20754c > i9) {
                    i10++;
                    iM20754c = iMo20749f2;
                }
                i11++;
            }
            return iM20754c + iMo20749f > i9 ? i10 + 1 : i10;
        }

        /* JADX INFO: renamed from: e */
        public abstract int mo20748e(int i8, int i9);

        /* JADX INFO: renamed from: f */
        public abstract int mo20749f(int i8);

        /* JADX INFO: renamed from: g */
        public void m20756g() {
            this.f18756b.clear();
        }

        /* JADX INFO: renamed from: h */
        public void m20757h() {
            this.f18755a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i8, int i9) {
        super(context, attributeSet, i8, i9);
        this.f18741I = false;
        this.f18742J = -1;
        this.f18745M = new SparseIntArray();
        this.f18746N = new SparseIntArray();
        this.f18747O = new C4063b();
        this.f18748P = new Rect();
        this.f18750R = -1;
        this.f18751S = -1;
        this.f18752T = -1;
        m20741v3(RecyclerView.AbstractC4092q.m21140n0(context, attributeSet, i8, i9).f18994b);
    }

    /* JADX INFO: renamed from: S2 */
    private void m20703S2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, int i8, boolean z8) {
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        if (z8) {
            i11 = 1;
            i10 = i8;
            i9 = 0;
        } else {
            i9 = i8 - 1;
            i10 = -1;
            i11 = -1;
        }
        while (i9 != i10) {
            View view = this.f18744L[i9];
            C4064c c4064c = (C4064c) view.getLayoutParams();
            int iM20724q3 = m20724q3(c4098w, c4071b, m21200m0(view));
            c4064c.f18754f = iM20724q3;
            c4064c.f18753e = i12;
            i12 += iM20724q3;
            i9 += i11;
        }
    }

    /* JADX INFO: renamed from: T2 */
    private void m20704T2() {
        int iM21172P = m21172P();
        for (int i8 = 0; i8 < iM21172P; i8++) {
            C4064c c4064c = (C4064c) m21170O(i8).getLayoutParams();
            int iM21229b = c4064c.m21229b();
            this.f18745M.put(iM21229b, c4064c.m20751h());
            this.f18746N.put(iM21229b, c4064c.m20750g());
        }
    }

    /* JADX INFO: renamed from: U2 */
    private void m20705U2(int i8) {
        this.f18743K = m20706V2(this.f18743K, this.f18742J, i8);
    }

    /* JADX INFO: renamed from: V2 */
    static int[] m20706V2(int[] iArr, int i8, int i9) {
        int i10;
        if (iArr == null || iArr.length != i8 + 1 || iArr[iArr.length - 1] != i9) {
            iArr = new int[i8 + 1];
        }
        int i11 = 0;
        iArr[0] = 0;
        int i12 = i9 / i8;
        int i13 = i9 % i8;
        int i14 = 0;
        for (int i15 = 1; i15 <= i8; i15++) {
            i11 += i13;
            if (i11 <= 0 || i8 - i11 >= i13) {
                i10 = i12;
            } else {
                i10 = i12 + 1;
                i11 -= i8;
            }
            i14 += i10;
            iArr[i15] = i14;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: W2 */
    private void m20707W2() {
        this.f18745M.clear();
        this.f18746N.clear();
    }

    /* JADX INFO: renamed from: X2 */
    private int m20708X2(RecyclerView.C4071B c4071b) {
        if (m21172P() != 0 && c4071b.m20993c() != 0) {
            m20796b2();
            boolean zM20810v2 = m20810v2();
            View viewM20800f2 = m20800f2(!zM20810v2, true);
            View viewM20799e2 = m20799e2(!zM20810v2, true);
            if (viewM20800f2 != null && viewM20799e2 != null) {
                int iM20753b = this.f18747O.m20753b(m21200m0(viewM20800f2), this.f18742J);
                int iM20753b2 = this.f18747O.m20753b(m21200m0(viewM20799e2), this.f18742J);
                int iMax = this.f18772x ? Math.max(0, ((this.f18747O.m20753b(c4071b.m20993c() - 1, this.f18742J) + 1) - Math.max(iM20753b, iM20753b2)) - 1) : Math.max(0, Math.min(iM20753b, iM20753b2));
                if (zM20810v2) {
                    return Math.round((iMax * (Math.abs(this.f18769u.mo21560d(viewM20799e2) - this.f18769u.mo21563g(viewM20800f2)) / ((this.f18747O.m20753b(m21200m0(viewM20799e2), this.f18742J) - this.f18747O.m20753b(m21200m0(viewM20800f2), this.f18742J)) + 1))) + (this.f18769u.mo21569m() - this.f18769u.mo21563g(viewM20800f2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: Y2 */
    private int m20709Y2(RecyclerView.C4071B c4071b) {
        if (m21172P() != 0 && c4071b.m20993c() != 0) {
            m20796b2();
            View viewM20800f2 = m20800f2(!m20810v2(), true);
            View viewM20799e2 = m20799e2(!m20810v2(), true);
            if (viewM20800f2 != null && viewM20799e2 != null) {
                if (!m20810v2()) {
                    return this.f18747O.m20753b(c4071b.m20993c() - 1, this.f18742J) + 1;
                }
                return (int) (((this.f18769u.mo21560d(viewM20799e2) - this.f18769u.mo21563g(viewM20800f2)) / ((this.f18747O.m20753b(m21200m0(viewM20799e2), this.f18742J) - this.f18747O.m20753b(m21200m0(viewM20800f2), this.f18742J)) + 1)) * (this.f18747O.m20753b(c4071b.m20993c() - 1, this.f18742J) + 1));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: Z2 */
    private void m20710Z2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, LinearLayoutManager.C4066a c4066a, int i8) {
        boolean z8 = i8 == 1;
        int iM20723p3 = m20723p3(c4098w, c4071b, c4066a.f18776b);
        if (z8) {
            while (iM20723p3 > 0) {
                int i9 = c4066a.f18776b;
                if (i9 <= 0) {
                    return;
                }
                int i10 = i9 - 1;
                c4066a.f18776b = i10;
                iM20723p3 = m20723p3(c4098w, c4071b, i10);
            }
            return;
        }
        int iM20993c = c4071b.m20993c() - 1;
        int i11 = c4066a.f18776b;
        while (i11 < iM20993c) {
            int i12 = i11 + 1;
            int iM20723p4 = m20723p3(c4098w, c4071b, i12);
            if (iM20723p4 <= iM20723p3) {
                break;
            }
            i11 = i12;
            iM20723p3 = iM20723p4;
        }
        c4066a.f18776b = i11;
    }

    /* JADX INFO: renamed from: a3 */
    private void m20711a3() {
        View[] viewArr = this.f18744L;
        if (viewArr == null || viewArr.length != this.f18742J) {
            this.f18744L = new View[this.f18742J];
        }
    }

    /* JADX INFO: renamed from: b3 */
    private View m20712b3() {
        for (int i8 = 0; i8 < m21172P(); i8++) {
            View viewM21170O = m21170O(i8);
            Objects.requireNonNull(viewM21170O);
            if (C4062a.m20747a(viewM21170O)) {
                return m21170O(i8);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: e3 */
    private int m20713e3(int i8, int i9, int i10) {
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            int iM20719k3 = m20719k3(i11);
            int iM20717i3 = m20717i3(i11);
            if (iM20719k3 < 0 || iM20717i3 < 0) {
                break;
            }
            if (this.f18767s == 1) {
                if (iM20719k3 < i8 && m20718j3(i11).contains(Integer.valueOf(i9))) {
                    this.f18751S = iM20719k3;
                    return i11;
                }
            } else if (iM20719k3 < i8 && iM20717i3 == i9) {
                this.f18751S = ((Integer) Collections.max(m20720l3(i11))).intValue();
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: f3 */
    private int m20714f3(int i8, int i9, int i10) {
        for (int i11 = i10 + 1; i11 < m21184e(); i11++) {
            int iM20719k3 = m20719k3(i11);
            int iM20717i3 = m20717i3(i11);
            if (iM20719k3 < 0 || iM20717i3 < 0) {
                break;
            }
            if (this.f18767s == 1) {
                if (iM20719k3 > i8 && (iM20717i3 == i9 || m20718j3(i11).contains(Integer.valueOf(i9)))) {
                    this.f18751S = iM20719k3;
                    return i11;
                }
            } else if (iM20719k3 > i8 && iM20717i3 == i9) {
                this.f18751S = m20719k3(i11);
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: g3 */
    private int m20715g3(int i8, int i9, int i10) {
        for (int i11 = i10 - 1; i11 >= 0; i11--) {
            int iM20719k3 = m20719k3(i11);
            int iM20717i3 = m20717i3(i11);
            if (iM20719k3 < 0 || iM20717i3 < 0) {
                break;
            }
            if (this.f18767s == 1) {
                if ((iM20719k3 == i8 && iM20717i3 < i9) || iM20719k3 < i8) {
                    this.f18751S = iM20719k3;
                    this.f18752T = iM20717i3;
                    return i11;
                }
            } else if (m20720l3(i11).contains(Integer.valueOf(i8)) && iM20717i3 < i9) {
                this.f18752T = iM20717i3;
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: h3 */
    private int m20716h3(int i8, int i9, int i10) {
        for (int i11 = i10 + 1; i11 < m21184e(); i11++) {
            int iM20719k3 = m20719k3(i11);
            int iM20717i3 = m20717i3(i11);
            if (iM20719k3 < 0 || iM20717i3 < 0) {
                break;
            }
            if (this.f18767s == 1) {
                if ((iM20719k3 == i8 && iM20717i3 > i9) || iM20719k3 > i8) {
                    this.f18751S = iM20719k3;
                    this.f18752T = iM20717i3;
                    return i11;
                }
            } else if (iM20717i3 > i9 && m20720l3(i11).contains(Integer.valueOf(i8))) {
                this.f18752T = iM20717i3;
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: i3 */
    private int m20717i3(int i8) {
        if (this.f18767s == 0) {
            RecyclerView recyclerView = this.f18974b;
            return m20722o3(recyclerView.f18868p, recyclerView.f18883w0, i8);
        }
        RecyclerView recyclerView2 = this.f18974b;
        return m20723p3(recyclerView2.f18868p, recyclerView2.f18883w0, i8);
    }

    /* JADX INFO: renamed from: j3 */
    private Set m20718j3(int i8) {
        return m20721m3(m20717i3(i8), i8);
    }

    /* JADX INFO: renamed from: k3 */
    private int m20719k3(int i8) {
        if (this.f18767s == 1) {
            RecyclerView recyclerView = this.f18974b;
            return m20722o3(recyclerView.f18868p, recyclerView.f18883w0, i8);
        }
        RecyclerView recyclerView2 = this.f18974b;
        return m20723p3(recyclerView2.f18868p, recyclerView2.f18883w0, i8);
    }

    /* JADX INFO: renamed from: l3 */
    private Set m20720l3(int i8) {
        return m20721m3(m20719k3(i8), i8);
    }

    /* JADX INFO: renamed from: m3 */
    private Set m20721m3(int i8, int i9) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.f18974b;
        int iM20724q3 = m20724q3(recyclerView.f18868p, recyclerView.f18883w0, i9);
        for (int i10 = i8; i10 < i8 + iM20724q3; i10++) {
            hashSet.add(Integer.valueOf(i10));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: o3 */
    private int m20722o3(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, int i8) {
        if (!c4071b.m20998h()) {
            return this.f18747O.m20753b(i8, this.f18742J);
        }
        int iM21279f = c4098w.m21279f(i8);
        if (iM21279f != -1) {
            return this.f18747O.m20753b(iM21279f, this.f18742J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i8);
        return 0;
    }

    /* JADX INFO: renamed from: p3 */
    private int m20723p3(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, int i8) {
        if (!c4071b.m20998h()) {
            return this.f18747O.m20754c(i8, this.f18742J);
        }
        int i9 = this.f18746N.get(i8, -1);
        if (i9 != -1) {
            return i9;
        }
        int iM21279f = c4098w.m21279f(i8);
        if (iM21279f != -1) {
            return this.f18747O.m20754c(iM21279f, this.f18742J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i8);
        return 0;
    }

    /* JADX INFO: renamed from: q3 */
    private int m20724q3(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, int i8) {
        if (!c4071b.m20998h()) {
            return this.f18747O.mo20749f(i8);
        }
        int i9 = this.f18745M.get(i8, -1);
        if (i9 != -1) {
            return i9;
        }
        int iM21279f = c4098w.m21279f(i8);
        if (iM21279f != -1) {
            return this.f18747O.mo20749f(iM21279f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i8);
        return 1;
    }

    /* JADX INFO: renamed from: r3 */
    private void m20725r3(float f9, int i8) {
        m20705U2(Math.max(Math.round(f9 * this.f18742J), i8));
    }

    /* JADX INFO: renamed from: s3 */
    private boolean m20726s3(int i8) {
        return (m20720l3(i8).contains(Integer.valueOf(this.f18751S)) && m20718j3(i8).contains(Integer.valueOf(this.f18752T))) ? false : true;
    }

    /* JADX INFO: renamed from: t3 */
    private void m20727t3(View view, int i8, boolean z8) {
        int iM21137Q;
        int iM21137Q2;
        C4064c c4064c = (C4064c) view.getLayoutParams();
        Rect rect = c4064c.f18998b;
        int i9 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c4064c).topMargin + ((ViewGroup.MarginLayoutParams) c4064c).bottomMargin;
        int i10 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c4064c).leftMargin + ((ViewGroup.MarginLayoutParams) c4064c).rightMargin;
        int iM20740n3 = m20740n3(c4064c.f18753e, c4064c.f18754f);
        if (this.f18767s == 1) {
            iM21137Q2 = RecyclerView.AbstractC4092q.m21137Q(iM20740n3, i8, i10, ((ViewGroup.MarginLayoutParams) c4064c).width, false);
            iM21137Q = RecyclerView.AbstractC4092q.m21137Q(this.f18769u.mo21570n(), m21183d0(), i9, ((ViewGroup.MarginLayoutParams) c4064c).height, true);
        } else {
            int iM21137Q3 = RecyclerView.AbstractC4092q.m21137Q(iM20740n3, i8, i9, ((ViewGroup.MarginLayoutParams) c4064c).height, false);
            int iM21137Q4 = RecyclerView.AbstractC4092q.m21137Q(this.f18769u.mo21570n(), m21213u0(), i10, ((ViewGroup.MarginLayoutParams) c4064c).width, true);
            iM21137Q = iM21137Q3;
            iM21137Q2 = iM21137Q4;
        }
        m20728u3(view, iM21137Q2, iM21137Q, z8);
    }

    /* JADX INFO: renamed from: u3 */
    private void m20728u3(View view, int i8, int i9, boolean z8) {
        RecyclerView.C4093r c4093r = (RecyclerView.C4093r) view.getLayoutParams();
        if (z8 ? m21173P1(view, i8, i9, c4093r) : m21169N1(view, i8, i9, c4093r)) {
            view.measure(i8, i9);
        }
    }

    /* JADX INFO: renamed from: w3 */
    private void m20729w3() {
        int iM21182c0;
        int iM21197l0;
        if (m20807t2() == 1) {
            iM21182c0 = m21211t0() - m21196k0();
            iM21197l0 = m21195j0();
        } else {
            iM21182c0 = m21182c0() - m21193i0();
            iM21197l0 = m21197l0();
        }
        m20705U2(iM21182c0 - iM21197l0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: A */
    public int mo20730A(RecyclerView.C4071B c4071b) {
        return this.f18749Q ? m20709Y2(c4071b) : super.mo20730A(c4071b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: D1 */
    public int mo18123D1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        m20729w3();
        m20711a3();
        return super.mo18123D1(i8, c4098w, c4071b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: F1 */
    public int mo18127F1(int i8, RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        m20729w3();
        m20711a3();
        return super.mo18127F1(i8, c4098w, c4071b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: J */
    public RecyclerView.C4093r mo18132J() {
        return this.f18767s == 0 ? new C4064c(-2, -1) : new C4064c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: J2 */
    public void mo20731J2(boolean z8) {
        if (z8) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo20731J2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: K */
    public RecyclerView.C4093r mo18133K(Context context, AttributeSet attributeSet) {
        return new C4064c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: K1 */
    public void mo20732K1(Rect rect, int i8, int i9) {
        int iM21141s;
        int iM21141s2;
        if (this.f18743K == null) {
            super.mo20732K1(rect, i8, i9);
        }
        int iM21195j0 = m21195j0() + m21196k0();
        int iM21197l0 = m21197l0() + m21193i0();
        if (this.f18767s == 1) {
            iM21141s2 = RecyclerView.AbstractC4092q.m21141s(i9, rect.height() + iM21197l0, m21188g0());
            int[] iArr = this.f18743K;
            iM21141s = RecyclerView.AbstractC4092q.m21141s(i8, iArr[iArr.length - 1] + iM21195j0, m21190h0());
        } else {
            iM21141s = RecyclerView.AbstractC4092q.m21141s(i8, rect.width() + iM21195j0, m21190h0());
            int[] iArr2 = this.f18743K;
            iM21141s2 = RecyclerView.AbstractC4092q.m21141s(i9, iArr2[iArr2.length - 1] + iM21197l0, m21188g0());
        }
        m21162J1(iM21141s, iM21141s2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: L */
    public RecyclerView.C4093r mo18135L(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C4064c((ViewGroup.MarginLayoutParams) layoutParams) : new C4064c(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View mo20733Q0(android.view.View r24, int r25, androidx.recyclerview.widget.RecyclerView.C4098w r26, androidx.recyclerview.widget.RecyclerView.C4071B r27) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo20733Q0(android.view.View, int, androidx.recyclerview.widget.RecyclerView$w, androidx.recyclerview.widget.RecyclerView$B):android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: T */
    public int mo18151T(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (this.f18767s == 1) {
            return Math.min(this.f18742J, m21184e());
        }
        if (c4071b.m20993c() < 1) {
            return 0;
        }
        return m20722o3(c4098w, c4071b, c4071b.m20993c() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: T1 */
    public boolean mo18152T1() {
        return this.f18762D == null && !this.f18741I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: U0 */
    public void mo18156U0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, C2031y c2031y) {
        super.mo18156U0(c4098w, c4071b, c2031y);
        c2031y.m9575q0(GridView.class.getName());
        RecyclerView.AbstractC4083h abstractC4083h = this.f18974b.f18888z;
        if (abstractC4083h == null || abstractC4083h.mo5153m() <= 1) {
            return;
        }
        c2031y.m9555b(C2031y.a.f8555V);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: V1 */
    void mo20734V1(RecyclerView.C4071B c4071b, LinearLayoutManager.C4068c c4068c, RecyclerView.AbstractC4092q.c cVar) {
        int iMo20749f = this.f18742J;
        for (int i8 = 0; i8 < this.f18742J && c4068c.m20822c(c4071b) && iMo20749f > 0; i8++) {
            int i9 = c4068c.f18787d;
            cVar.mo21227a(i9, Math.max(0, c4068c.f18790g));
            iMo20749f -= this.f18747O.mo20749f(i9);
            c4068c.f18787d += c4068c.f18788e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: W0 */
    public void mo18163W0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, View view, C2031y c2031y) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C4064c)) {
            super.m21178V0(view, c2031y);
            return;
        }
        C4064c c4064c = (C4064c) layoutParams;
        int iM20722o3 = m20722o3(c4098w, c4071b, c4064c.m21229b());
        if (this.f18767s == 0) {
            c2031y.m9580t0(C2031y.h.m9611f(c4064c.m20750g(), c4064c.m20751h(), iM20722o3, 1, false, false));
        } else {
            c2031y.m9580t0(C2031y.h.m9611f(iM20722o3, 1, c4064c.m20750g(), c4064c.m20751h(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Y0 */
    public void mo18170Y0(RecyclerView recyclerView, int i8, int i9) {
        this.f18747O.m20757h();
        this.f18747O.m20756g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: Z0 */
    public void mo18174Z0(RecyclerView recyclerView) {
        this.f18747O.m20757h();
        this.f18747O.m20756g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: a1 */
    public void mo18179a1(RecyclerView recyclerView, int i8, int i9, int i10) {
        this.f18747O.m20757h();
        this.f18747O.m20756g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: b1 */
    public void mo18182b1(RecyclerView recyclerView, int i8, int i9) {
        this.f18747O.m20757h();
        this.f18747O.m20756g();
    }

    /* JADX INFO: renamed from: c3 */
    int m20735c3(int i8) {
        if (i8 < 0 || this.f18767s == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap();
        for (int i9 = 0; i9 < m21184e(); i9++) {
            for (Integer num : m20720l3(i9)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                if (!treeMap.containsKey(num)) {
                    treeMap.put(num, Integer.valueOf(i9));
                }
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue > i8) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.f18751S = iIntValue;
                this.f18752T = 0;
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: d1 */
    public void mo20736d1(RecyclerView recyclerView, int i8, int i9, Object obj) {
        this.f18747O.m20757h();
        this.f18747O.m20756g();
    }

    /* JADX INFO: renamed from: d3 */
    int m20737d3(int i8) {
        if (i8 < 0 || this.f18767s == 1) {
            return -1;
        }
        TreeMap treeMap = new TreeMap(Collections.reverseOrder());
        for (int i9 = 0; i9 < m21184e(); i9++) {
            for (Integer num : m20720l3(i9)) {
                if (num.intValue() < 0) {
                    return -1;
                }
                treeMap.put(num, Integer.valueOf(i9));
            }
        }
        for (Integer num2 : treeMap.keySet()) {
            int iIntValue = num2.intValue();
            if (iIntValue < i8) {
                int iIntValue2 = ((Integer) treeMap.get(num2)).intValue();
                this.f18751S = iIntValue;
                this.f18752T = m20717i3(iIntValue2);
                return iIntValue2;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: e1 */
    public void mo18190e1(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (c4071b.m20998h()) {
            m20704T2();
        }
        super.mo18190e1(c4098w, c4071b);
        m20707W2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: f1 */
    public void mo18194f1(RecyclerView.C4071B c4071b) {
        View viewMo20788I;
        super.mo18194f1(c4071b);
        this.f18741I = false;
        int i8 = this.f18750R;
        if (i8 == -1 || (viewMo20788I = mo20788I(i8)) == null) {
            return;
        }
        viewMo20788I.sendAccessibilityEvent(67108864);
        this.f18750R = -1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: n1 */
    boolean mo20738n1(int i8, Bundle bundle) {
        RecyclerView.AbstractC4075F abstractC4075FM20952n0;
        int iM20715g3;
        if (i8 != C2031y.a.f8555V.m9593b() || i8 == -1) {
            if (i8 != 16908343 || bundle == null) {
                return super.mo20738n1(i8, bundle);
            }
            int i9 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
            int i10 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
            if (i9 != -1 && i10 != -1) {
                int iMo5153m = this.f18974b.f18888z.mo5153m();
                int i11 = 0;
                while (true) {
                    if (i11 >= iMo5153m) {
                        i11 = -1;
                        break;
                    }
                    RecyclerView recyclerView = this.f18974b;
                    int iM20723p3 = m20723p3(recyclerView.f18868p, recyclerView.f18883w0, i11);
                    RecyclerView recyclerView2 = this.f18974b;
                    int iM20722o3 = m20722o3(recyclerView2.f18868p, recyclerView2.f18883w0, i11);
                    if (this.f18767s != 1) {
                        if (iM20723p3 == i9 && iM20722o3 == i10) {
                            break;
                        }
                        i11++;
                    } else {
                        if (iM20723p3 == i10 && iM20722o3 == i9) {
                            break;
                        }
                        i11++;
                    }
                }
                if (i11 > -1) {
                    m20786G2(i11, 0);
                    return true;
                }
            }
            return false;
        }
        View viewM20712b3 = m20712b3();
        if (viewM20712b3 == null || bundle == null) {
            return false;
        }
        int i12 = bundle.getInt("android.view.accessibility.action.ARGUMENT_DIRECTION_INT", -1);
        if (!f18740U.contains(Integer.valueOf(i12)) || (abstractC4075FM20952n0 = this.f18974b.m20952n0(viewM20712b3)) == null) {
            return false;
        }
        int iM21031k = abstractC4075FM20952n0.m21031k();
        int iM20719k3 = m20719k3(iM21031k);
        int iM20717i3 = m20717i3(iM21031k);
        if (iM20719k3 >= 0 && iM20717i3 >= 0) {
            if (m20726s3(iM21031k)) {
                this.f18751S = iM20719k3;
                this.f18752T = iM20717i3;
            }
            int i13 = this.f18751S;
            if (i13 == -1) {
                i13 = iM20719k3;
            }
            int i14 = this.f18752T;
            if (i14 != -1) {
                iM20717i3 = i14;
            }
            if (i12 == 17) {
                iM20715g3 = m20715g3(i13, iM20717i3, iM21031k);
            } else if (i12 == 33) {
                iM20715g3 = m20713e3(i13, iM20717i3, iM21031k);
            } else if (i12 == 66) {
                iM20715g3 = m20716h3(i13, iM20717i3, iM21031k);
            } else {
                if (i12 != 130) {
                    return false;
                }
                iM20715g3 = m20714f3(i13, iM20717i3, iM21031k);
            }
            if (iM20715g3 == -1 && this.f18767s == 0) {
                if (i12 == 17) {
                    iM20715g3 = m20737d3(iM20719k3);
                } else if (i12 == 66) {
                    iM20715g3 = m20735c3(iM20719k3);
                }
            }
            if (iM20715g3 != -1) {
                mo18126E1(iM20715g3);
                this.f18750R = iM20715g3;
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: n2 */
    View mo20739n2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, boolean z8, boolean z9) {
        int i8;
        int iM21172P;
        int iM21172P2 = m21172P();
        int i9 = 1;
        if (z9) {
            iM21172P = m21172P() - 1;
            i8 = -1;
            i9 = -1;
        } else {
            i8 = iM21172P2;
            iM21172P = 0;
        }
        int iM20993c = c4071b.m20993c();
        m20796b2();
        int iMo21569m = this.f18769u.mo21569m();
        int iMo21565i = this.f18769u.mo21565i();
        View view = null;
        View view2 = null;
        while (iM21172P != i8) {
            View viewM21170O = m21170O(iM21172P);
            int iM21200m0 = m21200m0(viewM21170O);
            if (iM21200m0 >= 0 && iM21200m0 < iM20993c && m20723p3(c4098w, c4071b, iM21200m0) == 0) {
                if (((RecyclerView.C4093r) viewM21170O.getLayoutParams()).m21231d()) {
                    if (view2 == null) {
                        view2 = viewM21170O;
                    }
                } else {
                    if (this.f18769u.mo21563g(viewM21170O) < iMo21565i && this.f18769u.mo21560d(viewM21170O) >= iMo21569m) {
                        return viewM21170O;
                    }
                    if (view == null) {
                        view = viewM21170O;
                    }
                }
            }
            iM21172P += i9;
        }
        return view != null ? view : view2;
    }

    /* JADX INFO: renamed from: n3 */
    int m20740n3(int i8, int i9) {
        if (this.f18767s != 1 || !m20808u2()) {
            int[] iArr = this.f18743K;
            return iArr[i9 + i8] - iArr[i8];
        }
        int[] iArr2 = this.f18743K;
        int i10 = this.f18742J;
        return iArr2[i10 - i8] - iArr2[(i10 - i8) - i9];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: p0 */
    public int mo18221p0(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b) {
        if (this.f18767s == 0) {
            return Math.min(this.f18742J, m21184e());
        }
        if (c4071b.m20993c() < 1) {
            return 0;
        }
        return m20722o3(c4098w, c4071b, c4071b.m20993c() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: r */
    public boolean mo18228r(RecyclerView.C4093r c4093r) {
        return c4093r instanceof C4064c;
    }

    /* JADX INFO: renamed from: v3 */
    public void m20741v3(int i8) {
        if (i8 == this.f18742J) {
            return;
        }
        this.f18741I = true;
        if (i8 >= 1) {
            this.f18742J = i8;
            this.f18747O.m20757h();
            m21144A1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i8);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: w */
    public int mo20742w(RecyclerView.C4071B c4071b) {
        return this.f18749Q ? m20708X2(c4071b) : super.mo20742w(c4071b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: w2 */
    void mo20743w2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, LinearLayoutManager.C4068c c4068c, LinearLayoutManager.C4067b c4067b) {
        int i8;
        int i9;
        int iM21195j0;
        int iM21197l0;
        int iMo21562f;
        int iMo21562f2;
        int i10;
        int iM21137Q;
        int iM21137Q2;
        View viewM20823d;
        int iMo21568l = this.f18769u.mo21568l();
        boolean z8 = iMo21568l != 1073741824;
        int i11 = m21172P() > 0 ? this.f18743K[this.f18742J] : 0;
        if (z8) {
            m20729w3();
        }
        boolean z9 = c4068c.f18788e == 1;
        int iM20723p3 = this.f18742J;
        if (!z9) {
            iM20723p3 = m20723p3(c4098w, c4071b, c4068c.f18787d) + m20724q3(c4098w, c4071b, c4068c.f18787d);
        }
        int i12 = 0;
        while (i12 < this.f18742J && c4068c.m20822c(c4071b) && iM20723p3 > 0) {
            int i13 = c4068c.f18787d;
            int iM20724q3 = m20724q3(c4098w, c4071b, i13);
            if (iM20724q3 > this.f18742J) {
                throw new IllegalArgumentException("Item at position " + i13 + " requires " + iM20724q3 + " spans but GridLayoutManager has only " + this.f18742J + " spans.");
            }
            iM20723p3 -= iM20724q3;
            if (iM20723p3 < 0 || (viewM20823d = c4068c.m20823d(c4098w)) == null) {
                break;
            }
            this.f18744L[i12] = viewM20823d;
            i12++;
        }
        if (i12 == 0) {
            c4067b.f18781b = true;
            return;
        }
        m20703S2(c4098w, c4071b, i12, z9);
        float f9 = 0.0f;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            View view = this.f18744L[i15];
            if (c4068c.f18795l == null) {
                if (z9) {
                    m21192i(view);
                } else {
                    m21194j(view, 0);
                }
            } else if (z9) {
                m21187g(view);
            } else {
                m21189h(view, 0);
            }
            m21203o(view, this.f18748P);
            m20727t3(view, iMo21568l, false);
            int iMo21561e = this.f18769u.mo21561e(view);
            if (iMo21561e > i14) {
                i14 = iMo21561e;
            }
            float fMo21562f = (this.f18769u.mo21562f(view) * 1.0f) / ((C4064c) view.getLayoutParams()).f18754f;
            if (fMo21562f > f9) {
                f9 = fMo21562f;
            }
        }
        if (z8) {
            m20725r3(f9, i11);
            i14 = 0;
            for (int i16 = 0; i16 < i12; i16++) {
                View view2 = this.f18744L[i16];
                m20727t3(view2, 1073741824, true);
                int iMo21561e2 = this.f18769u.mo21561e(view2);
                if (iMo21561e2 > i14) {
                    i14 = iMo21561e2;
                }
            }
        }
        for (int i17 = 0; i17 < i12; i17++) {
            View view3 = this.f18744L[i17];
            if (this.f18769u.mo21561e(view3) != i14) {
                C4064c c4064c = (C4064c) view3.getLayoutParams();
                Rect rect = c4064c.f18998b;
                int i18 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c4064c).topMargin + ((ViewGroup.MarginLayoutParams) c4064c).bottomMargin;
                int i19 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c4064c).leftMargin + ((ViewGroup.MarginLayoutParams) c4064c).rightMargin;
                int iM20740n3 = m20740n3(c4064c.f18753e, c4064c.f18754f);
                if (this.f18767s == 1) {
                    iM21137Q2 = RecyclerView.AbstractC4092q.m21137Q(iM20740n3, 1073741824, i19, ((ViewGroup.MarginLayoutParams) c4064c).width, false);
                    iM21137Q = View.MeasureSpec.makeMeasureSpec(i14 - i18, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14 - i19, 1073741824);
                    iM21137Q = RecyclerView.AbstractC4092q.m21137Q(iM20740n3, 1073741824, i18, ((ViewGroup.MarginLayoutParams) c4064c).height, false);
                    iM21137Q2 = iMakeMeasureSpec;
                }
                m20728u3(view3, iM21137Q2, iM21137Q, true);
            }
        }
        c4067b.f18780a = i14;
        if (this.f18767s == 1) {
            if (c4068c.f18789f == -1) {
                iMo21562f2 = c4068c.f18785b;
                i10 = iMo21562f2 - i14;
            } else {
                i10 = c4068c.f18785b;
                iMo21562f2 = i10 + i14;
            }
            iM21197l0 = i10;
            iMo21562f = 0;
            iM21195j0 = 0;
        } else {
            if (c4068c.f18789f == -1) {
                i9 = c4068c.f18785b;
                i8 = i9 - i14;
            } else {
                i8 = c4068c.f18785b;
                i9 = i8 + i14;
            }
            iM21195j0 = i8;
            iM21197l0 = 0;
            iMo21562f = i9;
            iMo21562f2 = 0;
        }
        for (int i20 = 0; i20 < i12; i20++) {
            View view4 = this.f18744L[i20];
            C4064c c4064c2 = (C4064c) view4.getLayoutParams();
            if (this.f18767s != 1) {
                iM21197l0 = this.f18743K[c4064c2.f18753e] + m21197l0();
                iMo21562f2 = this.f18769u.mo21562f(view4) + iM21197l0;
            } else if (m20808u2()) {
                iMo21562f = m21195j0() + this.f18743K[this.f18742J - c4064c2.f18753e];
                iM21195j0 = iMo21562f - this.f18769u.mo21562f(view4);
            } else {
                iM21195j0 = this.f18743K[c4064c2.f18753e] + m21195j0();
                iMo21562f = this.f18769u.mo21562f(view4) + iM21195j0;
            }
            int i21 = iMo21562f2;
            int i22 = iM21197l0;
            int i23 = iMo21562f;
            int i24 = iM21195j0;
            m21154G0(view4, i24, i22, i23, i21);
            iMo21562f2 = i21;
            iM21195j0 = i24;
            iMo21562f = i23;
            iM21197l0 = i22;
            if (c4064c2.m21231d() || c4064c2.m21230c()) {
                c4067b.f18782c = true;
            }
            c4067b.f18783d = view4.hasFocusable() | c4067b.f18783d;
        }
        Arrays.fill(this.f18744L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: x */
    public int mo20744x(RecyclerView.C4071B c4071b) {
        return this.f18749Q ? m20709Y2(c4071b) : super.mo20744x(c4071b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: y2 */
    void mo20745y2(RecyclerView.C4098w c4098w, RecyclerView.C4071B c4071b, LinearLayoutManager.C4066a c4066a, int i8) {
        super.mo20745y2(c4098w, c4071b, c4066a, i8);
        m20729w3();
        if (c4071b.m20993c() > 0 && !c4071b.m20998h()) {
            m20710Z2(c4098w, c4071b, c4066a, i8);
        }
        m20711a3();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC4092q
    /* JADX INFO: renamed from: z */
    public int mo20746z(RecyclerView.C4071B c4071b) {
        return this.f18749Q ? m20708X2(c4071b) : super.mo20746z(c4071b);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C4064c extends RecyclerView.C4093r {

        /* JADX INFO: renamed from: e */
        int f18753e;

        /* JADX INFO: renamed from: f */
        int f18754f;

        public C4064c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f18753e = -1;
            this.f18754f = 0;
        }

        /* JADX INFO: renamed from: g */
        public int m20750g() {
            return this.f18753e;
        }

        /* JADX INFO: renamed from: h */
        public int m20751h() {
            return this.f18754f;
        }

        public C4064c(int i8, int i9) {
            super(i8, i9);
            this.f18753e = -1;
            this.f18754f = 0;
        }

        public C4064c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f18753e = -1;
            this.f18754f = 0;
        }

        public C4064c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f18753e = -1;
            this.f18754f = 0;
        }
    }

    public GridLayoutManager(Context context, int i8) {
        super(context);
        this.f18741I = false;
        this.f18742J = -1;
        this.f18745M = new SparseIntArray();
        this.f18746N = new SparseIntArray();
        this.f18747O = new C4063b();
        this.f18748P = new Rect();
        this.f18750R = -1;
        this.f18751S = -1;
        this.f18752T = -1;
        m20741v3(i8);
    }

    public GridLayoutManager(Context context, int i8, int i9, boolean z8) {
        super(context, i9, z8);
        this.f18741I = false;
        this.f18742J = -1;
        this.f18745M = new SparseIntArray();
        this.f18746N = new SparseIntArray();
        this.f18747O = new C4063b();
        this.f18748P = new Rect();
        this.f18750R = -1;
        this.f18751S = -1;
        this.f18752T = -1;
        m20741v3(i8);
    }
}
