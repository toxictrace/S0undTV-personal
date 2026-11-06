package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v4.media.session.AbstractC3307b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.joda.time.DateTimeConstants;
import p426u.AbstractC7410e;
import p453x.AbstractC7747k;
import p453x.AbstractC7748l;
import p453x.C7740d;
import p453x.C7741e;
import p453x.C7742f;
import p453x.C7744h;
import p462y.C7828b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: L */
    private static C3454i f14238L;

    /* JADX INFO: renamed from: A */
    private int f14239A;

    /* JADX INFO: renamed from: B */
    private int f14240B;

    /* JADX INFO: renamed from: C */
    int f14241C;

    /* JADX INFO: renamed from: D */
    int f14242D;

    /* JADX INFO: renamed from: E */
    int f14243E;

    /* JADX INFO: renamed from: F */
    int f14244F;

    /* JADX INFO: renamed from: G */
    private SparseArray f14245G;

    /* JADX INFO: renamed from: H */
    C3445c f14246H;

    /* JADX INFO: renamed from: I */
    private int f14247I;

    /* JADX INFO: renamed from: J */
    private int f14248J;

    /* JADX INFO: renamed from: K */
    private ArrayList f14249K;

    /* JADX INFO: renamed from: n */
    SparseArray f14250n;

    /* JADX INFO: renamed from: o */
    private ArrayList f14251o;

    /* JADX INFO: renamed from: p */
    protected C7742f f14252p;

    /* JADX INFO: renamed from: q */
    private int f14253q;

    /* JADX INFO: renamed from: r */
    private int f14254r;

    /* JADX INFO: renamed from: s */
    private int f14255s;

    /* JADX INFO: renamed from: t */
    private int f14256t;

    /* JADX INFO: renamed from: u */
    protected boolean f14257u;

    /* JADX INFO: renamed from: v */
    private int f14258v;

    /* JADX INFO: renamed from: w */
    private C3450e f14259w;

    /* JADX INFO: renamed from: x */
    protected C3449d f14260x;

    /* JADX INFO: renamed from: y */
    private int f14261y;

    /* JADX INFO: renamed from: z */
    private HashMap f14262z;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static /* synthetic */ class C3443a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14263a;

        static {
            int[] iArr = new int[C7741e.b.values().length];
            f14263a = iArr;
            try {
                iArr[C7741e.b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14263a[C7741e.b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14263a[C7741e.b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14263a[C7741e.b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3445c implements C7828b.b {

        /* JADX INFO: renamed from: a */
        ConstraintLayout f14340a;

        /* JADX INFO: renamed from: b */
        int f14341b;

        /* JADX INFO: renamed from: c */
        int f14342c;

        /* JADX INFO: renamed from: d */
        int f14343d;

        /* JADX INFO: renamed from: e */
        int f14344e;

        /* JADX INFO: renamed from: f */
        int f14345f;

        /* JADX INFO: renamed from: g */
        int f14346g;

        C3445c(ConstraintLayout constraintLayout) {
            this.f14340a = constraintLayout;
        }

        /* JADX INFO: renamed from: d */
        private boolean m15654d(int i8, int i9, int i10) {
            if (i8 == i9) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i8);
            int mode2 = View.MeasureSpec.getMode(i9);
            int size = View.MeasureSpec.getSize(i9);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i10 == size;
            }
            return false;
        }

        @Override // p462y.C7828b.b
        /* JADX INFO: renamed from: a */
        public final void mo15655a() {
            int childCount = this.f14340a.getChildCount();
            for (int i8 = 0; i8 < childCount; i8++) {
                this.f14340a.getChildAt(i8);
            }
            int size = this.f14340a.f14251o.size();
            if (size > 0) {
                for (int i9 = 0; i9 < size; i9++) {
                    ((AbstractC3448c) this.f14340a.f14251o.get(i9)).m15673l(this.f14340a);
                }
            }
        }

        @Override // p462y.C7828b.b
        /* JADX INFO: renamed from: b */
        public final void mo15656b(C7741e c7741e, C7828b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            int baseline;
            int iMax;
            int iMax2;
            int i8;
            if (c7741e == null) {
                return;
            }
            if (c7741e.m35718V() == 8 && !c7741e.m35748j0()) {
                aVar.f34096e = 0;
                aVar.f34097f = 0;
                aVar.f34098g = 0;
                return;
            }
            if (c7741e.m35698K() == null) {
                return;
            }
            ConstraintLayout.m15633h(ConstraintLayout.this);
            C7741e.b bVar = aVar.f34092a;
            C7741e.b bVar2 = aVar.f34093b;
            int i9 = aVar.f34094c;
            int i10 = aVar.f34095d;
            int i11 = this.f14341b + this.f14342c;
            int i12 = this.f14343d;
            View view = (View) c7741e.m35772s();
            int[] iArr = C3443a.f14263a;
            int i13 = iArr[bVar.ordinal()];
            if (i13 == 1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
            } else if (i13 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14345f, i12, -2);
            } else if (i13 == 3) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14345f, i12 + c7741e.m35680B(), -1);
            } else if (i13 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f14345f, i12, -2);
                boolean z8 = c7741e.f33436w == 1;
                int i14 = aVar.f34101j;
                if (i14 == C7828b.a.f34090l || i14 == C7828b.a.f34091m) {
                    boolean z9 = view.getMeasuredHeight() == c7741e.m35782x();
                    if (aVar.f34101j == C7828b.a.f34091m || !z8 || ((z8 && z9) || c7741e.mo35635n0())) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c7741e.m35720W(), 1073741824);
                    }
                }
            }
            int i15 = iArr[bVar2.ordinal()];
            if (i15 == 1) {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
            } else if (i15 == 2) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f14346g, i11, -2);
            } else if (i15 == 3) {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f14346g, i11 + c7741e.m35716U(), -1);
            } else if (i15 != 4) {
                iMakeMeasureSpec2 = 0;
            } else {
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f14346g, i11, -2);
                boolean z10 = c7741e.f33438x == 1;
                int i16 = aVar.f34101j;
                if (i16 == C7828b.a.f34090l || i16 == C7828b.a.f34091m) {
                    boolean z11 = view.getMeasuredWidth() == c7741e.m35720W();
                    if (aVar.f34101j == C7828b.a.f34091m || !z10 || ((z10 && z11) || c7741e.mo35636o0())) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c7741e.m35782x(), 1073741824);
                    }
                }
            }
            C7742f c7742f = (C7742f) c7741e.m35698K();
            if (c7742f != null && AbstractC7747k.m35893b(ConstraintLayout.this.f14258v, 256) && view.getMeasuredWidth() == c7741e.m35720W() && view.getMeasuredWidth() < c7742f.m35720W() && view.getMeasuredHeight() == c7741e.m35782x() && view.getMeasuredHeight() < c7742f.m35782x() && view.getBaseline() == c7741e.m35763p() && !c7741e.m35757m0() && m15654d(c7741e.m35682C(), iMakeMeasureSpec, c7741e.m35720W()) && m15654d(c7741e.m35684D(), iMakeMeasureSpec2, c7741e.m35782x())) {
                aVar.f34096e = c7741e.m35720W();
                aVar.f34097f = c7741e.m35782x();
                aVar.f34098g = c7741e.m35763p();
                return;
            }
            C7741e.b bVar3 = C7741e.b.MATCH_CONSTRAINT;
            boolean z12 = bVar == bVar3;
            boolean z13 = bVar2 == bVar3;
            C7741e.b bVar4 = C7741e.b.MATCH_PARENT;
            boolean z14 = bVar2 == bVar4 || bVar2 == C7741e.b.FIXED;
            boolean z15 = bVar == bVar4 || bVar == C7741e.b.FIXED;
            boolean z16 = z12 && c7741e.f33399d0 > 0.0f;
            boolean z17 = z13 && c7741e.f33399d0 > 0.0f;
            if (view == null) {
                return;
            }
            C3444b c3444b = (C3444b) view.getLayoutParams();
            int i17 = aVar.f34101j;
            if (i17 != C7828b.a.f34090l && i17 != C7828b.a.f34091m && z12 && c7741e.f33436w == 0 && z13 && c7741e.f33438x == 0) {
                i8 = -1;
                iMax2 = 0;
                baseline = 0;
                iMax = 0;
            } else {
                if ((view instanceof AbstractC3455j) && (c7741e instanceof AbstractC7748l)) {
                    ((AbstractC3455j) view).mo15630p((AbstractC7748l) c7741e, iMakeMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                }
                c7741e.m35721W0(iMakeMeasureSpec, iMakeMeasureSpec2);
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                int i18 = c7741e.f33442z;
                iMax = i18 > 0 ? Math.max(i18, measuredWidth) : measuredWidth;
                int i19 = c7741e.f33356A;
                if (i19 > 0) {
                    iMax = Math.min(i19, iMax);
                }
                int i20 = c7741e.f33360C;
                iMax2 = i20 > 0 ? Math.max(i20, measuredHeight) : measuredHeight;
                boolean z18 = z15;
                int i21 = c7741e.f33362D;
                if (i21 > 0) {
                    iMax2 = Math.min(i21, iMax2);
                }
                boolean z19 = z14;
                if (!AbstractC7747k.m35893b(ConstraintLayout.this.f14258v, 1)) {
                    if (z16 && z19) {
                        iMax = (int) ((iMax2 * c7741e.f33399d0) + 0.5f);
                    } else if (z17 && z18) {
                        iMax2 = (int) ((iMax / c7741e.f33399d0) + 0.5f);
                    }
                }
                if (measuredWidth != iMax || measuredHeight != iMax2) {
                    if (measuredWidth != iMax) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                    }
                    if (measuredHeight != iMax2) {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                    }
                    view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                    c7741e.m35721W0(iMakeMeasureSpec, iMakeMeasureSpec2);
                    iMax = view.getMeasuredWidth();
                    iMax2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i8 = -1;
            }
            boolean z20 = baseline != i8;
            aVar.f34100i = (iMax == aVar.f34094c && iMax2 == aVar.f34095d) ? false : true;
            if (c3444b.f14303g0) {
                z20 = true;
            }
            if (z20 && baseline != -1 && c7741e.m35763p() != baseline) {
                aVar.f34100i = true;
            }
            aVar.f34096e = iMax;
            aVar.f34097f = iMax2;
            aVar.f34099h = z20;
            aVar.f34098g = baseline;
            ConstraintLayout.m15633h(ConstraintLayout.this);
        }

        /* JADX INFO: renamed from: c */
        public void m15657c(int i8, int i9, int i10, int i11, int i12, int i13) {
            this.f14341b = i10;
            this.f14342c = i11;
            this.f14343d = i12;
            this.f14344e = i13;
            this.f14345f = i8;
            this.f14346g = i9;
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14250n = new SparseArray();
        this.f14251o = new ArrayList(4);
        this.f14252p = new C7742f();
        this.f14253q = 0;
        this.f14254r = 0;
        this.f14255s = Integer.MAX_VALUE;
        this.f14256t = Integer.MAX_VALUE;
        this.f14257u = true;
        this.f14258v = 257;
        this.f14259w = null;
        this.f14260x = null;
        this.f14261y = -1;
        this.f14262z = new HashMap();
        this.f14239A = -1;
        this.f14240B = -1;
        this.f14241C = -1;
        this.f14242D = -1;
        this.f14243E = 0;
        this.f14244F = 0;
        this.f14245G = new SparseArray();
        this.f14246H = new C3445c(this);
        this.f14247I = 0;
        this.f14248J = 0;
        m15637s(attributeSet, 0, 0);
    }

    /* JADX INFO: renamed from: B */
    private void m15631B(C7741e c7741e, C3444b c3444b, SparseArray sparseArray, int i8, C7740d.a aVar) {
        View view = (View) this.f14250n.get(i8);
        C7741e c7741e2 = (C7741e) sparseArray.get(i8);
        if (c7741e2 == null || view == null || !(view.getLayoutParams() instanceof C3444b)) {
            return;
        }
        c3444b.f14303g0 = true;
        C7740d.a aVar2 = C7740d.a.BASELINE;
        if (aVar == aVar2) {
            C3444b c3444b2 = (C3444b) view.getLayoutParams();
            c3444b2.f14303g0 = true;
            c3444b2.f14333v0.m35701L0(true);
        }
        c7741e.mo35761o(aVar2).m35649b(c7741e2.mo35761o(aVar), c3444b.f14267D, c3444b.f14266C, true);
        c7741e.m35701L0(true);
        c7741e.mo35761o(C7740d.a.TOP).m35664q();
        c7741e.mo35761o(C7740d.a.BOTTOM).m35664q();
    }

    /* JADX INFO: renamed from: C */
    private boolean m15632C() {
        int childCount = getChildCount();
        boolean z8 = false;
        for (int i8 = 0; i8 < childCount; i8++) {
            if (getChildAt(i8).isLayoutRequested()) {
                z8 = true;
                break;
            }
        }
        if (z8) {
            m15639y();
        }
        return z8;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static C3454i getSharedValues() {
        if (f14238L == null) {
            f14238L = new C3454i();
        }
        return f14238L;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ AbstractC7410e m15633h(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    /* JADX INFO: renamed from: p */
    private C7741e m15636p(int i8) {
        if (i8 == 0) {
            return this.f14252p;
        }
        View viewFindViewById = (View) this.f14250n.get(i8);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i8)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.f14252p;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((C3444b) viewFindViewById.getLayoutParams()).f14333v0;
    }

    /* JADX INFO: renamed from: s */
    private void m15637s(AttributeSet attributeSet, int i8, int i9) {
        this.f14252p.m35683C0(this);
        this.f14252p.m35810X1(this.f14246H);
        this.f14250n.put(getId(), this);
        this.f14259w = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3453h.f14696V0, i8, i9);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == AbstractC3453h.f14779f1) {
                    this.f14253q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14253q);
                } else if (index == AbstractC3453h.f14787g1) {
                    this.f14254r = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14254r);
                } else if (index == AbstractC3453h.f14763d1) {
                    this.f14255s = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14255s);
                } else if (index == AbstractC3453h.f14771e1) {
                    this.f14256t = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14256t);
                } else if (index == AbstractC3453h.f14642O2) {
                    this.f14258v = typedArrayObtainStyledAttributes.getInt(index, this.f14258v);
                } else if (index == AbstractC3453h.f14601J1) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            m15649v(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f14260x = null;
                        }
                    }
                } else if (index == AbstractC3453h.f14843n1) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        C3450e c3450e = new C3450e();
                        this.f14259w = c3450e;
                        c3450e.m15697k(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.f14259w = null;
                    }
                    this.f14261y = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f14252p.m35811Y1(this.f14258v);
    }

    /* JADX INFO: renamed from: u */
    private void m15638u() {
        this.f14257u = true;
        this.f14239A = -1;
        this.f14240B = -1;
        this.f14241C = -1;
        this.f14242D = -1;
        this.f14243E = 0;
        this.f14244F = 0;
    }

    /* JADX INFO: renamed from: y */
    private void m15639y() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            C7741e c7741eM15647r = m15647r(getChildAt(i8));
            if (c7741eM15647r != null) {
                c7741eM15647r.mo35775t0();
            }
        }
        if (zIsInEditMode) {
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    m15652z(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    m15636p(childAt.getId()).m35685D0(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.f14261y != -1) {
            for (int i10 = 0; i10 < childCount; i10++) {
                getChildAt(i10).getId();
            }
        }
        C3450e c3450e = this.f14259w;
        if (c3450e != null) {
            c3450e.m15693d(this, true);
        }
        this.f14252p.m35918v1();
        int size = this.f14251o.size();
        if (size > 0) {
            for (int i11 = 0; i11 < size; i11++) {
                ((AbstractC3448c) this.f14251o.get(i11)).m15675n(this);
            }
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            getChildAt(i12);
        }
        this.f14245G.clear();
        this.f14245G.put(0, this.f14252p);
        this.f14245G.put(getId(), this.f14252p);
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            this.f14245G.put(childAt2.getId(), m15647r(childAt2));
        }
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt3 = getChildAt(i14);
            C7741e c7741eM15647r2 = m15647r(childAt3);
            if (c7741eM15647r2 != null) {
                C3444b c3444b = (C3444b) childAt3.getLayoutParams();
                this.f14252p.m35915c(c7741eM15647r2);
                m15641k(zIsInEditMode, childAt3, c7741eM15647r2, c3444b, this.f14245G);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
      0x003e: PHI (r2v4 x.e$b) = (r2v3 x.e$b), (r2v0 x.e$b) binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: A */
    protected void m15640A(C7742f c7742f, int i8, int i9, int i10, int i11) {
        C7741e.b bVar;
        C3445c c3445c = this.f14246H;
        int i12 = c3445c.f14344e;
        int i13 = c3445c.f14343d;
        C7741e.b bVar2 = C7741e.b.FIXED;
        int childCount = getChildCount();
        if (i8 == Integer.MIN_VALUE) {
            bVar = C7741e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i9 = Math.max(0, this.f14253q);
            }
        } else if (i8 == 0) {
            bVar = C7741e.b.WRAP_CONTENT;
            i9 = childCount == 0 ? Math.max(0, this.f14253q) : 0;
        } else if (i8 != 1073741824) {
            bVar = bVar2;
        } else {
            i9 = Math.min(this.f14255s - i13, i9);
            bVar = bVar2;
        }
        if (i10 == Integer.MIN_VALUE) {
            bVar2 = C7741e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f14254r);
            }
        } else if (i10 == 0) {
            bVar2 = C7741e.b.WRAP_CONTENT;
            if (childCount == 0) {
                i11 = Math.max(0, this.f14254r);
            } else {
                i11 = 0;
            }
        } else if (i10 != 1073741824) {
            i11 = 0;
        } else {
            i11 = Math.min(this.f14256t - i12, i11);
        }
        if (i9 != c7742f.m35720W() || i11 != c7742f.m35782x()) {
            c7742f.m35804P1();
        }
        c7742f.m35760n1(0);
        c7742f.m35762o1(0);
        c7742f.m35725Y0(this.f14255s - i13);
        c7742f.m35723X0(this.f14256t - i12);
        c7742f.m35731b1(0);
        c7742f.m35729a1(0);
        c7742f.m35709Q0(bVar);
        c7742f.m35755l1(i9);
        c7742f.m35744h1(bVar2);
        c7742f.m35703M0(i11);
        c7742f.m35731b1(this.f14253q - i13);
        c7742f.m35729a1(this.f14254r - i12);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C3444b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.f14251o;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i8 = 0; i8 < size; i8++) {
                ((AbstractC3448c) this.f14251o.get(i8)).m15674m(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i10 = Integer.parseInt(strArrSplit[0]);
                        int i11 = Integer.parseInt(strArrSplit[1]);
                        int i12 = Integer.parseInt(strArrSplit[2]);
                        int i13 = (int) ((i10 / 1080.0f) * width);
                        int i14 = (int) ((i11 / 1920.0f) * height);
                        int i15 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f9 = i13;
                        float f10 = i14;
                        float f11 = i13 + ((int) ((i12 / 1080.0f) * width));
                        canvas.drawLine(f9, f10, f11, f10, paint);
                        float f12 = i14 + i15;
                        canvas.drawLine(f11, f10, f11, f12, paint);
                        canvas.drawLine(f11, f12, f9, f12, paint);
                        canvas.drawLine(f9, f12, f9, f10, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f9, f10, f11, f12, paint);
                        canvas.drawLine(f9, f12, f11, f10, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        m15638u();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.f14256t;
    }

    public int getMaxWidth() {
        return this.f14255s;
    }

    public int getMinHeight() {
        return this.f14254r;
    }

    public int getMinWidth() {
        return this.f14253q;
    }

    public int getOptimizationLevel() {
        return this.f14252p.m35800L1();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.f14252p.f33420o == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.f14252p.f33420o = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.f14252p.f33420o = "parent";
            }
        }
        if (this.f14252p.m35774t() == null) {
            C7742f c7742f = this.f14252p;
            c7742f.m35685D0(c7742f.f33420o);
            Log.v("ConstraintLayout", " setDebugName " + this.f14252p.m35774t());
        }
        ArrayList arrayListM35916s1 = this.f14252p.m35916s1();
        int size = arrayListM35916s1.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayListM35916s1.get(i8);
            i8++;
            C7741e c7741e = (C7741e) obj;
            View view = (View) c7741e.m35772s();
            if (view != null) {
                if (c7741e.f33420o == null && (id = view.getId()) != -1) {
                    c7741e.f33420o = getContext().getResources().getResourceEntryName(id);
                }
                if (c7741e.m35774t() == null) {
                    c7741e.m35685D0(c7741e.f33420o);
                    Log.v("ConstraintLayout", " setDebugName " + c7741e.m35774t());
                }
            }
        }
        this.f14252p.mo35706O(sb);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX INFO: renamed from: k */
    protected void m15641k(boolean z8, View view, C7741e c7741e, C3444b c3444b, SparseArray sparseArray) {
        C7741e c7741e2;
        C7741e c7741e3;
        C7741e c7741e4;
        C7741e c7741e5;
        C3444b c3444b2;
        C7741e c7741e6;
        float f9;
        int i8;
        c3444b.m15653a();
        c3444b.f14335w0 = false;
        c7741e.m35752k1(view.getVisibility());
        if (c3444b.f14309j0) {
            c7741e.m35717U0(true);
            c7741e.m35752k1(8);
        }
        c7741e.m35683C0(view);
        if (view instanceof AbstractC3448c) {
            ((AbstractC3448c) view).mo15629j(c7741e, this.f14252p.m35806R1());
        }
        if (c3444b.f14305h0) {
            C7744h c7744h = (C7744h) c7741e;
            int i9 = c3444b.f14327s0;
            int i10 = c3444b.f14329t0;
            float f10 = c3444b.f14331u0;
            if (f10 != -1.0f) {
                c7744h.m35877A1(f10);
                return;
            } else if (i9 != -1) {
                c7744h.m35885y1(i9);
                return;
            } else {
                if (i10 != -1) {
                    c7744h.m35886z1(i10);
                    return;
                }
                return;
            }
        }
        int i11 = c3444b.f14313l0;
        int i12 = c3444b.f14315m0;
        int i13 = c3444b.f14317n0;
        int i14 = c3444b.f14319o0;
        int i15 = c3444b.f14321p0;
        int i16 = c3444b.f14323q0;
        float f11 = c3444b.f14325r0;
        int i17 = c3444b.f14320p;
        if (i17 != -1) {
            C7741e c7741e7 = (C7741e) sparseArray.get(i17);
            if (c7741e7 != null) {
                c7741e.m35753l(c7741e7, c3444b.f14324r, c3444b.f14322q);
            }
            c7741e6 = c7741e;
            c3444b2 = c3444b;
        } else {
            if (i11 != -1) {
                C7741e c7741e8 = (C7741e) sparseArray.get(i11);
                if (c7741e8 != null) {
                    C7740d.a aVar = C7740d.a.LEFT;
                    c7741e.m35737e0(aVar, c7741e8, aVar, ((ViewGroup.MarginLayoutParams) c3444b).leftMargin, i15);
                }
            } else if (i12 != -1 && (c7741e2 = (C7741e) sparseArray.get(i12)) != null) {
                c7741e.m35737e0(C7740d.a.LEFT, c7741e2, C7740d.a.RIGHT, ((ViewGroup.MarginLayoutParams) c3444b).leftMargin, i15);
            }
            if (i13 != -1) {
                C7741e c7741e9 = (C7741e) sparseArray.get(i13);
                if (c7741e9 != null) {
                    c7741e.m35737e0(C7740d.a.RIGHT, c7741e9, C7740d.a.LEFT, ((ViewGroup.MarginLayoutParams) c3444b).rightMargin, i16);
                }
            } else if (i14 != -1 && (c7741e3 = (C7741e) sparseArray.get(i14)) != null) {
                C7740d.a aVar2 = C7740d.a.RIGHT;
                c7741e.m35737e0(aVar2, c7741e3, aVar2, ((ViewGroup.MarginLayoutParams) c3444b).rightMargin, i16);
            }
            int i18 = c3444b.f14306i;
            if (i18 != -1) {
                C7741e c7741e10 = (C7741e) sparseArray.get(i18);
                if (c7741e10 != null) {
                    C7740d.a aVar3 = C7740d.a.TOP;
                    c7741e.m35737e0(aVar3, c7741e10, aVar3, ((ViewGroup.MarginLayoutParams) c3444b).topMargin, c3444b.f14336x);
                }
            } else {
                int i19 = c3444b.f14308j;
                if (i19 != -1 && (c7741e4 = (C7741e) sparseArray.get(i19)) != null) {
                    c7741e.m35737e0(C7740d.a.TOP, c7741e4, C7740d.a.BOTTOM, ((ViewGroup.MarginLayoutParams) c3444b).topMargin, c3444b.f14336x);
                }
            }
            int i20 = c3444b.f14310k;
            if (i20 != -1) {
                C7741e c7741e11 = (C7741e) sparseArray.get(i20);
                if (c7741e11 != null) {
                    c7741e.m35737e0(C7740d.a.BOTTOM, c7741e11, C7740d.a.TOP, ((ViewGroup.MarginLayoutParams) c3444b).bottomMargin, c3444b.f14338z);
                }
            } else {
                int i21 = c3444b.f14312l;
                if (i21 != -1 && (c7741e5 = (C7741e) sparseArray.get(i21)) != null) {
                    C7740d.a aVar4 = C7740d.a.BOTTOM;
                    c7741e.m35737e0(aVar4, c7741e5, aVar4, ((ViewGroup.MarginLayoutParams) c3444b).bottomMargin, c3444b.f14338z);
                }
            }
            int i22 = c3444b.f14314m;
            if (i22 != -1) {
                c3444b2 = c3444b;
                m15631B(c7741e, c3444b2, sparseArray, i22, C7740d.a.BASELINE);
            } else {
                c3444b2 = c3444b;
                int i23 = c3444b2.f14316n;
                if (i23 != -1) {
                    m15631B(c7741e, c3444b2, sparseArray, i23, C7740d.a.TOP);
                } else {
                    int i24 = c3444b2.f14318o;
                    if (i24 != -1) {
                        m15631B(c7741e, c3444b2, sparseArray, i24, C7740d.a.BOTTOM);
                        c7741e6 = c7741e;
                    }
                    if (f11 >= 0.0f) {
                        c7741e6.m35705N0(f11);
                    }
                    f9 = c3444b2.f14271H;
                    if (f9 >= 0.0f) {
                        c7741e6.m35738e1(f9);
                    }
                }
            }
            c7741e6 = c7741e;
            if (f11 >= 0.0f) {
                c7741e6.m35705N0(f11);
            }
            f9 = c3444b2.f14271H;
            if (f9 >= 0.0f) {
                c7741e6.m35738e1(f9);
            }
        }
        if (z8 && ((i8 = c3444b2.f14287X) != -1 || c3444b2.f14288Y != -1)) {
            c7741e6.m35733c1(i8, c3444b2.f14288Y);
        }
        if (c3444b2.f14299e0) {
            c7741e6.m35709Q0(C7741e.b.FIXED);
            c7741e6.m35755l1(((ViewGroup.MarginLayoutParams) c3444b2).width);
            if (((ViewGroup.MarginLayoutParams) c3444b2).width == -2) {
                c7741e6.m35709Q0(C7741e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c3444b2).width == -1) {
            if (c3444b2.f14291a0) {
                c7741e6.m35709Q0(C7741e.b.MATCH_CONSTRAINT);
            } else {
                c7741e6.m35709Q0(C7741e.b.MATCH_PARENT);
            }
            c7741e6.mo35761o(C7740d.a.LEFT).f33342g = ((ViewGroup.MarginLayoutParams) c3444b2).leftMargin;
            c7741e6.mo35761o(C7740d.a.RIGHT).f33342g = ((ViewGroup.MarginLayoutParams) c3444b2).rightMargin;
        } else {
            c7741e6.m35709Q0(C7741e.b.MATCH_CONSTRAINT);
            c7741e6.m35755l1(0);
        }
        if (c3444b2.f14301f0) {
            c7741e6.m35744h1(C7741e.b.FIXED);
            c7741e6.m35703M0(((ViewGroup.MarginLayoutParams) c3444b2).height);
            if (((ViewGroup.MarginLayoutParams) c3444b2).height == -2) {
                c7741e6.m35744h1(C7741e.b.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) c3444b2).height == -1) {
            if (c3444b2.f14293b0) {
                c7741e6.m35744h1(C7741e.b.MATCH_CONSTRAINT);
            } else {
                c7741e6.m35744h1(C7741e.b.MATCH_PARENT);
            }
            c7741e6.mo35761o(C7740d.a.TOP).f33342g = ((ViewGroup.MarginLayoutParams) c3444b2).topMargin;
            c7741e6.mo35761o(C7740d.a.BOTTOM).f33342g = ((ViewGroup.MarginLayoutParams) c3444b2).bottomMargin;
        } else {
            c7741e6.m35744h1(C7741e.b.MATCH_CONSTRAINT);
            c7741e6.m35703M0(0);
        }
        c7741e6.m35687E0(c3444b2.f14272I);
        c7741e6.m35713S0(c3444b2.f14275L);
        c7741e6.m35749j1(c3444b2.f14276M);
        c7741e6.m35707O0(c3444b2.f14277N);
        c7741e6.m35740f1(c3444b2.f14278O);
        c7741e6.m35758m1(c3444b2.f14297d0);
        c7741e6.m35711R0(c3444b2.f14279P, c3444b2.f14281R, c3444b2.f14283T, c3444b2.f14285V);
        c7741e6.m35746i1(c3444b2.f14280Q, c3444b2.f14282S, c3444b2.f14284U, c3444b2.f14286W);
    }

    /* JADX INFO: renamed from: l */
    protected boolean m15642l(int i8, int i9) {
        if (this.f14249K == null) {
            return false;
        }
        View.MeasureSpec.getSize(i8);
        View.MeasureSpec.getSize(i9);
        ArrayList arrayList = this.f14249K;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            AbstractC3307b.m14783a(obj);
            Iterator it = this.f14252p.m35916s1().iterator();
            if (it.hasNext()) {
                View view = (View) ((C7741e) it.next()).m35772s();
                view.getId();
                throw null;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C3444b generateDefaultLayoutParams() {
        return new C3444b(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C3444b generateLayoutParams(AttributeSet attributeSet) {
        return new C3444b(getContext(), attributeSet);
    }

    /* JADX INFO: renamed from: o */
    public Object m15645o(int i8, Object obj) {
        if (i8 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap map = this.f14262z;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f14262z.get(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z8, int i8, int i9, int i10, int i11) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            C3444b c3444b = (C3444b) childAt.getLayoutParams();
            C7741e c7741e = c3444b.f14333v0;
            if ((childAt.getVisibility() != 8 || c3444b.f14305h0 || c3444b.f14307i0 || c3444b.f14311k0 || zIsInEditMode) && !c3444b.f14309j0) {
                int iM35722X = c7741e.m35722X();
                int iM35724Y = c7741e.m35724Y();
                childAt.layout(iM35722X, iM35724Y, c7741e.m35720W() + iM35722X, c7741e.m35782x() + iM35724Y);
            }
        }
        int size = this.f14251o.size();
        if (size > 0) {
            for (int i13 = 0; i13 < size; i13++) {
                ((AbstractC3448c) this.f14251o.get(i13)).m15672k(this);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        boolean zM15642l = this.f14257u | m15642l(i8, i9);
        this.f14257u = zM15642l;
        if (!zM15642l) {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).isLayoutRequested()) {
                    this.f14257u = true;
                    break;
                }
            }
        }
        this.f14247I = i8;
        this.f14248J = i9;
        this.f14252p.m35813a2(m15648t());
        if (this.f14257u) {
            this.f14257u = false;
            if (m15632C()) {
                this.f14252p.m35815c2();
            }
        }
        this.f14252p.m35798J1(null);
        m15651x(this.f14252p, this.f14258v, i8, i9);
        m15650w(i8, i9, this.f14252p.m35720W(), this.f14252p.m35782x(), this.f14252p.m35807S1(), this.f14252p.m35805Q1());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C7741e c7741eM15647r = m15647r(view);
        if ((view instanceof Guideline) && !(c7741eM15647r instanceof C7744h)) {
            C3444b c3444b = (C3444b) view.getLayoutParams();
            C7744h c7744h = new C7744h();
            c3444b.f14333v0 = c7744h;
            c3444b.f14305h0 = true;
            c7744h.m35878B1(c3444b.f14289Z);
        }
        if (view instanceof AbstractC3448c) {
            AbstractC3448c abstractC3448c = (AbstractC3448c) view;
            abstractC3448c.m15676o();
            ((C3444b) view.getLayoutParams()).f14307i0 = true;
            if (!this.f14251o.contains(abstractC3448c)) {
                this.f14251o.add(abstractC3448c);
            }
        }
        this.f14250n.put(view.getId(), view);
        this.f14257u = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f14250n.remove(view.getId());
        this.f14252p.m35917u1(m15647r(view));
        this.f14251o.remove(view);
        this.f14257u = true;
    }

    /* JADX INFO: renamed from: q */
    public View m15646q(int i8) {
        return (View) this.f14250n.get(i8);
    }

    /* JADX INFO: renamed from: r */
    public final C7741e m15647r(View view) {
        if (view == this) {
            return this.f14252p;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof C3444b) {
            return ((C3444b) view.getLayoutParams()).f14333v0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof C3444b) {
            return ((C3444b) view.getLayoutParams()).f14333v0;
        }
        return null;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        m15638u();
        super.requestLayout();
    }

    public void setConstraintSet(C3450e c3450e) {
        this.f14259w = c3450e;
    }

    @Override // android.view.View
    public void setId(int i8) {
        this.f14250n.remove(getId());
        super.setId(i8);
        this.f14250n.put(getId(), this);
    }

    public void setMaxHeight(int i8) {
        if (i8 == this.f14256t) {
            return;
        }
        this.f14256t = i8;
        requestLayout();
    }

    public void setMaxWidth(int i8) {
        if (i8 == this.f14255s) {
            return;
        }
        this.f14255s = i8;
        requestLayout();
    }

    public void setMinHeight(int i8) {
        if (i8 == this.f14254r) {
            return;
        }
        this.f14254r = i8;
        requestLayout();
    }

    public void setMinWidth(int i8) {
        if (i8 == this.f14253q) {
            return;
        }
        this.f14253q = i8;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC3451f abstractC3451f) {
        C3449d c3449d = this.f14260x;
        if (c3449d != null) {
            c3449d.m15679c(abstractC3451f);
        }
    }

    public void setOptimizationLevel(int i8) {
        this.f14258v = i8;
        this.f14252p.m35811Y1(i8);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: t */
    protected boolean m15648t() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    /* JADX INFO: renamed from: v */
    protected void m15649v(int i8) {
        this.f14260x = new C3449d(getContext(), this, i8);
    }

    /* JADX INFO: renamed from: w */
    protected void m15650w(int i8, int i9, int i10, int i11, boolean z8, boolean z9) {
        C3445c c3445c = this.f14246H;
        int i12 = c3445c.f14344e;
        int iResolveSizeAndState = View.resolveSizeAndState(i10 + c3445c.f14343d, i8, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i11 + i12, i9, 0) & 16777215;
        int iMin = Math.min(this.f14255s, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.f14256t, iResolveSizeAndState2);
        if (z8) {
            iMin |= 16777216;
        }
        if (z9) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.f14239A = iMin;
        this.f14240B = iMin2;
    }

    /* JADX INFO: renamed from: x */
    protected void m15651x(C7742f c7742f, int i8, int i9, int i10) {
        int i11;
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i10);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i12 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        this.f14246H.m15657c(i9, i10, iMax, iMax2, paddingWidth, i12);
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 > 0 || iMax4 > 0) {
            if (m15648t()) {
                i11 = iMax4;
            }
            int i13 = size - paddingWidth;
            int i14 = size2 - i12;
            m15640A(c7742f, mode, i13, mode2, i14);
            c7742f.m35808T1(i8, mode, i13, mode2, i14, this.f14239A, this.f14240B, i11, iMax);
        }
        iMax3 = Math.max(0, getPaddingLeft());
        i11 = iMax3;
        int i15 = size - paddingWidth;
        int i16 = size2 - i12;
        m15640A(c7742f, mode, i15, mode2, i16);
        c7742f.m35808T1(i8, mode, i15, mode2, i16, this.f14239A, this.f14240B, i11, iMax);
    }

    /* JADX INFO: renamed from: z */
    public void m15652z(int i8, Object obj, Object obj2) {
        if (i8 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f14262z == null) {
                this.f14262z = new HashMap();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f14262z.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C3444b(layoutParams);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f14250n = new SparseArray();
        this.f14251o = new ArrayList(4);
        this.f14252p = new C7742f();
        this.f14253q = 0;
        this.f14254r = 0;
        this.f14255s = Integer.MAX_VALUE;
        this.f14256t = Integer.MAX_VALUE;
        this.f14257u = true;
        this.f14258v = 257;
        this.f14259w = null;
        this.f14260x = null;
        this.f14261y = -1;
        this.f14262z = new HashMap();
        this.f14239A = -1;
        this.f14240B = -1;
        this.f14241C = -1;
        this.f14242D = -1;
        this.f14243E = 0;
        this.f14244F = 0;
        this.f14245G = new SparseArray();
        this.f14246H = new C3445c(this);
        this.f14247I = 0;
        this.f14248J = 0;
        m15637s(attributeSet, i8, 0);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class C3444b extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: A */
        public int f14264A;

        /* JADX INFO: renamed from: B */
        public int f14265B;

        /* JADX INFO: renamed from: C */
        public int f14266C;

        /* JADX INFO: renamed from: D */
        public int f14267D;

        /* JADX INFO: renamed from: E */
        boolean f14268E;

        /* JADX INFO: renamed from: F */
        boolean f14269F;

        /* JADX INFO: renamed from: G */
        public float f14270G;

        /* JADX INFO: renamed from: H */
        public float f14271H;

        /* JADX INFO: renamed from: I */
        public String f14272I;

        /* JADX INFO: renamed from: J */
        float f14273J;

        /* JADX INFO: renamed from: K */
        int f14274K;

        /* JADX INFO: renamed from: L */
        public float f14275L;

        /* JADX INFO: renamed from: M */
        public float f14276M;

        /* JADX INFO: renamed from: N */
        public int f14277N;

        /* JADX INFO: renamed from: O */
        public int f14278O;

        /* JADX INFO: renamed from: P */
        public int f14279P;

        /* JADX INFO: renamed from: Q */
        public int f14280Q;

        /* JADX INFO: renamed from: R */
        public int f14281R;

        /* JADX INFO: renamed from: S */
        public int f14282S;

        /* JADX INFO: renamed from: T */
        public int f14283T;

        /* JADX INFO: renamed from: U */
        public int f14284U;

        /* JADX INFO: renamed from: V */
        public float f14285V;

        /* JADX INFO: renamed from: W */
        public float f14286W;

        /* JADX INFO: renamed from: X */
        public int f14287X;

        /* JADX INFO: renamed from: Y */
        public int f14288Y;

        /* JADX INFO: renamed from: Z */
        public int f14289Z;

        /* JADX INFO: renamed from: a */
        public int f14290a;

        /* JADX INFO: renamed from: a0 */
        public boolean f14291a0;

        /* JADX INFO: renamed from: b */
        public int f14292b;

        /* JADX INFO: renamed from: b0 */
        public boolean f14293b0;

        /* JADX INFO: renamed from: c */
        public float f14294c;

        /* JADX INFO: renamed from: c0 */
        public String f14295c0;

        /* JADX INFO: renamed from: d */
        public boolean f14296d;

        /* JADX INFO: renamed from: d0 */
        public int f14297d0;

        /* JADX INFO: renamed from: e */
        public int f14298e;

        /* JADX INFO: renamed from: e0 */
        boolean f14299e0;

        /* JADX INFO: renamed from: f */
        public int f14300f;

        /* JADX INFO: renamed from: f0 */
        boolean f14301f0;

        /* JADX INFO: renamed from: g */
        public int f14302g;

        /* JADX INFO: renamed from: g0 */
        boolean f14303g0;

        /* JADX INFO: renamed from: h */
        public int f14304h;

        /* JADX INFO: renamed from: h0 */
        boolean f14305h0;

        /* JADX INFO: renamed from: i */
        public int f14306i;

        /* JADX INFO: renamed from: i0 */
        boolean f14307i0;

        /* JADX INFO: renamed from: j */
        public int f14308j;

        /* JADX INFO: renamed from: j0 */
        boolean f14309j0;

        /* JADX INFO: renamed from: k */
        public int f14310k;

        /* JADX INFO: renamed from: k0 */
        boolean f14311k0;

        /* JADX INFO: renamed from: l */
        public int f14312l;

        /* JADX INFO: renamed from: l0 */
        int f14313l0;

        /* JADX INFO: renamed from: m */
        public int f14314m;

        /* JADX INFO: renamed from: m0 */
        int f14315m0;

        /* JADX INFO: renamed from: n */
        public int f14316n;

        /* JADX INFO: renamed from: n0 */
        int f14317n0;

        /* JADX INFO: renamed from: o */
        public int f14318o;

        /* JADX INFO: renamed from: o0 */
        int f14319o0;

        /* JADX INFO: renamed from: p */
        public int f14320p;

        /* JADX INFO: renamed from: p0 */
        int f14321p0;

        /* JADX INFO: renamed from: q */
        public int f14322q;

        /* JADX INFO: renamed from: q0 */
        int f14323q0;

        /* JADX INFO: renamed from: r */
        public float f14324r;

        /* JADX INFO: renamed from: r0 */
        float f14325r0;

        /* JADX INFO: renamed from: s */
        public int f14326s;

        /* JADX INFO: renamed from: s0 */
        int f14327s0;

        /* JADX INFO: renamed from: t */
        public int f14328t;

        /* JADX INFO: renamed from: t0 */
        int f14329t0;

        /* JADX INFO: renamed from: u */
        public int f14330u;

        /* JADX INFO: renamed from: u0 */
        float f14331u0;

        /* JADX INFO: renamed from: v */
        public int f14332v;

        /* JADX INFO: renamed from: v0 */
        C7741e f14333v0;

        /* JADX INFO: renamed from: w */
        public int f14334w;

        /* JADX INFO: renamed from: w0 */
        public boolean f14335w0;

        /* JADX INFO: renamed from: x */
        public int f14336x;

        /* JADX INFO: renamed from: y */
        public int f14337y;

        /* JADX INFO: renamed from: z */
        public int f14338z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        private static class a {

            /* JADX INFO: renamed from: a */
            public static final SparseIntArray f14339a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f14339a = sparseIntArray;
                sparseIntArray.append(AbstractC3453h.f14940z2, 64);
                sparseIntArray.append(AbstractC3453h.f14756c2, 65);
                sparseIntArray.append(AbstractC3453h.f14828l2, 8);
                sparseIntArray.append(AbstractC3453h.f14836m2, 9);
                sparseIntArray.append(AbstractC3453h.f14852o2, 10);
                sparseIntArray.append(AbstractC3453h.f14860p2, 11);
                sparseIntArray.append(AbstractC3453h.f14908v2, 12);
                sparseIntArray.append(AbstractC3453h.f14900u2, 13);
                sparseIntArray.append(AbstractC3453h.f14673S1, 14);
                sparseIntArray.append(AbstractC3453h.f14665R1, 15);
                sparseIntArray.append(AbstractC3453h.f14633N1, 16);
                sparseIntArray.append(AbstractC3453h.f14649P1, 52);
                sparseIntArray.append(AbstractC3453h.f14641O1, 53);
                sparseIntArray.append(AbstractC3453h.f14681T1, 2);
                sparseIntArray.append(AbstractC3453h.f14697V1, 3);
                sparseIntArray.append(AbstractC3453h.f14689U1, 4);
                sparseIntArray.append(AbstractC3453h.f14562E2, 49);
                sparseIntArray.append(AbstractC3453h.f14570F2, 50);
                sparseIntArray.append(AbstractC3453h.f14729Z1, 5);
                sparseIntArray.append(AbstractC3453h.f14738a2, 6);
                sparseIntArray.append(AbstractC3453h.f14747b2, 7);
                sparseIntArray.append(AbstractC3453h.f14593I1, 67);
                sparseIntArray.append(AbstractC3453h.f14704W0, 1);
                sparseIntArray.append(AbstractC3453h.f14868q2, 17);
                sparseIntArray.append(AbstractC3453h.f14876r2, 18);
                sparseIntArray.append(AbstractC3453h.f14721Y1, 19);
                sparseIntArray.append(AbstractC3453h.f14713X1, 20);
                sparseIntArray.append(AbstractC3453h.f14602J2, 21);
                sparseIntArray.append(AbstractC3453h.f14626M2, 22);
                sparseIntArray.append(AbstractC3453h.f14610K2, 23);
                sparseIntArray.append(AbstractC3453h.f14586H2, 24);
                sparseIntArray.append(AbstractC3453h.f14618L2, 25);
                sparseIntArray.append(AbstractC3453h.f14594I2, 26);
                sparseIntArray.append(AbstractC3453h.f14578G2, 55);
                sparseIntArray.append(AbstractC3453h.f14634N2, 54);
                sparseIntArray.append(AbstractC3453h.f14796h2, 29);
                sparseIntArray.append(AbstractC3453h.f14916w2, 30);
                sparseIntArray.append(AbstractC3453h.f14705W1, 44);
                sparseIntArray.append(AbstractC3453h.f14812j2, 45);
                sparseIntArray.append(AbstractC3453h.f14932y2, 46);
                sparseIntArray.append(AbstractC3453h.f14804i2, 47);
                sparseIntArray.append(AbstractC3453h.f14924x2, 48);
                sparseIntArray.append(AbstractC3453h.f14617L1, 27);
                sparseIntArray.append(AbstractC3453h.f14609K1, 28);
                sparseIntArray.append(AbstractC3453h.f14530A2, 31);
                sparseIntArray.append(AbstractC3453h.f14764d2, 32);
                sparseIntArray.append(AbstractC3453h.f14546C2, 33);
                sparseIntArray.append(AbstractC3453h.f14538B2, 34);
                sparseIntArray.append(AbstractC3453h.f14554D2, 35);
                sparseIntArray.append(AbstractC3453h.f14780f2, 36);
                sparseIntArray.append(AbstractC3453h.f14772e2, 37);
                sparseIntArray.append(AbstractC3453h.f14788g2, 38);
                sparseIntArray.append(AbstractC3453h.f14820k2, 39);
                sparseIntArray.append(AbstractC3453h.f14892t2, 40);
                sparseIntArray.append(AbstractC3453h.f14844n2, 41);
                sparseIntArray.append(AbstractC3453h.f14657Q1, 42);
                sparseIntArray.append(AbstractC3453h.f14625M1, 43);
                sparseIntArray.append(AbstractC3453h.f14884s2, 51);
                sparseIntArray.append(AbstractC3453h.f14650P2, 66);
            }
        }

        public C3444b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14290a = -1;
            this.f14292b = -1;
            this.f14294c = -1.0f;
            this.f14296d = true;
            this.f14298e = -1;
            this.f14300f = -1;
            this.f14302g = -1;
            this.f14304h = -1;
            this.f14306i = -1;
            this.f14308j = -1;
            this.f14310k = -1;
            this.f14312l = -1;
            this.f14314m = -1;
            this.f14316n = -1;
            this.f14318o = -1;
            this.f14320p = -1;
            this.f14322q = 0;
            this.f14324r = 0.0f;
            this.f14326s = -1;
            this.f14328t = -1;
            this.f14330u = -1;
            this.f14332v = -1;
            this.f14334w = Integer.MIN_VALUE;
            this.f14336x = Integer.MIN_VALUE;
            this.f14337y = Integer.MIN_VALUE;
            this.f14338z = Integer.MIN_VALUE;
            this.f14264A = Integer.MIN_VALUE;
            this.f14265B = Integer.MIN_VALUE;
            this.f14266C = Integer.MIN_VALUE;
            this.f14267D = 0;
            this.f14268E = true;
            this.f14269F = true;
            this.f14270G = 0.5f;
            this.f14271H = 0.5f;
            this.f14272I = null;
            this.f14273J = 0.0f;
            this.f14274K = 1;
            this.f14275L = -1.0f;
            this.f14276M = -1.0f;
            this.f14277N = 0;
            this.f14278O = 0;
            this.f14279P = 0;
            this.f14280Q = 0;
            this.f14281R = 0;
            this.f14282S = 0;
            this.f14283T = 0;
            this.f14284U = 0;
            this.f14285V = 1.0f;
            this.f14286W = 1.0f;
            this.f14287X = -1;
            this.f14288Y = -1;
            this.f14289Z = -1;
            this.f14291a0 = false;
            this.f14293b0 = false;
            this.f14295c0 = null;
            this.f14297d0 = 0;
            this.f14299e0 = true;
            this.f14301f0 = true;
            this.f14303g0 = false;
            this.f14305h0 = false;
            this.f14307i0 = false;
            this.f14309j0 = false;
            this.f14311k0 = false;
            this.f14313l0 = -1;
            this.f14315m0 = -1;
            this.f14317n0 = -1;
            this.f14319o0 = -1;
            this.f14321p0 = Integer.MIN_VALUE;
            this.f14323q0 = Integer.MIN_VALUE;
            this.f14325r0 = 0.5f;
            this.f14333v0 = new C7741e();
            this.f14335w0 = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof C3444b) {
                C3444b c3444b = (C3444b) layoutParams;
                this.f14290a = c3444b.f14290a;
                this.f14292b = c3444b.f14292b;
                this.f14294c = c3444b.f14294c;
                this.f14296d = c3444b.f14296d;
                this.f14298e = c3444b.f14298e;
                this.f14300f = c3444b.f14300f;
                this.f14302g = c3444b.f14302g;
                this.f14304h = c3444b.f14304h;
                this.f14306i = c3444b.f14306i;
                this.f14308j = c3444b.f14308j;
                this.f14310k = c3444b.f14310k;
                this.f14312l = c3444b.f14312l;
                this.f14314m = c3444b.f14314m;
                this.f14316n = c3444b.f14316n;
                this.f14318o = c3444b.f14318o;
                this.f14320p = c3444b.f14320p;
                this.f14322q = c3444b.f14322q;
                this.f14324r = c3444b.f14324r;
                this.f14326s = c3444b.f14326s;
                this.f14328t = c3444b.f14328t;
                this.f14330u = c3444b.f14330u;
                this.f14332v = c3444b.f14332v;
                this.f14334w = c3444b.f14334w;
                this.f14336x = c3444b.f14336x;
                this.f14337y = c3444b.f14337y;
                this.f14338z = c3444b.f14338z;
                this.f14264A = c3444b.f14264A;
                this.f14265B = c3444b.f14265B;
                this.f14266C = c3444b.f14266C;
                this.f14267D = c3444b.f14267D;
                this.f14270G = c3444b.f14270G;
                this.f14271H = c3444b.f14271H;
                this.f14272I = c3444b.f14272I;
                this.f14273J = c3444b.f14273J;
                this.f14274K = c3444b.f14274K;
                this.f14275L = c3444b.f14275L;
                this.f14276M = c3444b.f14276M;
                this.f14277N = c3444b.f14277N;
                this.f14278O = c3444b.f14278O;
                this.f14291a0 = c3444b.f14291a0;
                this.f14293b0 = c3444b.f14293b0;
                this.f14279P = c3444b.f14279P;
                this.f14280Q = c3444b.f14280Q;
                this.f14281R = c3444b.f14281R;
                this.f14283T = c3444b.f14283T;
                this.f14282S = c3444b.f14282S;
                this.f14284U = c3444b.f14284U;
                this.f14285V = c3444b.f14285V;
                this.f14286W = c3444b.f14286W;
                this.f14287X = c3444b.f14287X;
                this.f14288Y = c3444b.f14288Y;
                this.f14289Z = c3444b.f14289Z;
                this.f14299e0 = c3444b.f14299e0;
                this.f14301f0 = c3444b.f14301f0;
                this.f14303g0 = c3444b.f14303g0;
                this.f14305h0 = c3444b.f14305h0;
                this.f14313l0 = c3444b.f14313l0;
                this.f14315m0 = c3444b.f14315m0;
                this.f14317n0 = c3444b.f14317n0;
                this.f14319o0 = c3444b.f14319o0;
                this.f14321p0 = c3444b.f14321p0;
                this.f14323q0 = c3444b.f14323q0;
                this.f14325r0 = c3444b.f14325r0;
                this.f14295c0 = c3444b.f14295c0;
                this.f14297d0 = c3444b.f14297d0;
                this.f14333v0 = c3444b.f14333v0;
                this.f14268E = c3444b.f14268E;
                this.f14269F = c3444b.f14269F;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m15653a() {
            this.f14305h0 = false;
            this.f14299e0 = true;
            this.f14301f0 = true;
            int i8 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i8 == -2 && this.f14291a0) {
                this.f14299e0 = false;
                if (this.f14279P == 0) {
                    this.f14279P = 1;
                }
            }
            int i9 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i9 == -2 && this.f14293b0) {
                this.f14301f0 = false;
                if (this.f14280Q == 0) {
                    this.f14280Q = 1;
                }
            }
            if (i8 == 0 || i8 == -1) {
                this.f14299e0 = false;
                if (i8 == 0 && this.f14279P == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f14291a0 = true;
                }
            }
            if (i9 == 0 || i9 == -1) {
                this.f14301f0 = false;
                if (i9 == 0 && this.f14280Q == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f14293b0 = true;
                }
            }
            if (this.f14294c == -1.0f && this.f14290a == -1 && this.f14292b == -1) {
                return;
            }
            this.f14305h0 = true;
            this.f14299e0 = true;
            this.f14301f0 = true;
            if (!(this.f14333v0 instanceof C7744h)) {
                this.f14333v0 = new C7744h();
            }
            ((C7744h) this.f14333v0).m35878B1(this.f14289Z);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:41:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x008d  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i8) {
            int i9;
            int i10;
            int i11;
            int i12;
            int i13 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i14 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i8);
            boolean z8 = false;
            boolean z9 = 1 == getLayoutDirection();
            this.f14317n0 = -1;
            this.f14319o0 = -1;
            this.f14313l0 = -1;
            this.f14315m0 = -1;
            this.f14321p0 = this.f14334w;
            this.f14323q0 = this.f14337y;
            float f9 = this.f14270G;
            this.f14325r0 = f9;
            int i15 = this.f14290a;
            this.f14327s0 = i15;
            int i16 = this.f14292b;
            this.f14329t0 = i16;
            float f10 = this.f14294c;
            this.f14331u0 = f10;
            if (z9) {
                int i17 = this.f14326s;
                if (i17 != -1) {
                    this.f14317n0 = i17;
                } else {
                    int i18 = this.f14328t;
                    if (i18 != -1) {
                        this.f14319o0 = i18;
                    } else {
                        i9 = this.f14330u;
                        if (i9 != -1) {
                            this.f14315m0 = i9;
                            z8 = true;
                        }
                        i10 = this.f14332v;
                        if (i10 != -1) {
                            this.f14313l0 = i10;
                            z8 = true;
                        }
                        i11 = this.f14264A;
                        if (i11 != Integer.MIN_VALUE) {
                            this.f14323q0 = i11;
                        }
                        i12 = this.f14265B;
                        if (i12 != Integer.MIN_VALUE) {
                            this.f14321p0 = i12;
                        }
                        if (z8) {
                            this.f14325r0 = 1.0f - f9;
                        }
                        if (this.f14305h0 && this.f14289Z == 1 && this.f14296d) {
                            if (f10 != -1.0f) {
                                this.f14331u0 = 1.0f - f10;
                                this.f14327s0 = -1;
                                this.f14329t0 = -1;
                            } else if (i15 != -1) {
                                this.f14329t0 = i15;
                                this.f14327s0 = -1;
                                this.f14331u0 = -1.0f;
                            } else if (i16 != -1) {
                                this.f14327s0 = i16;
                                this.f14329t0 = -1;
                                this.f14331u0 = -1.0f;
                            }
                        }
                    }
                }
                z8 = true;
                i9 = this.f14330u;
                if (i9 != -1) {
                    this.f14315m0 = i9;
                    z8 = true;
                }
                i10 = this.f14332v;
                if (i10 != -1) {
                    this.f14313l0 = i10;
                    z8 = true;
                }
                i11 = this.f14264A;
                if (i11 != Integer.MIN_VALUE) {
                    this.f14323q0 = i11;
                }
                i12 = this.f14265B;
                if (i12 != Integer.MIN_VALUE) {
                    this.f14321p0 = i12;
                }
                if (z8) {
                    this.f14325r0 = 1.0f - f9;
                }
                if (this.f14305h0) {
                    if (f10 != -1.0f) {
                        this.f14331u0 = 1.0f - f10;
                        this.f14327s0 = -1;
                        this.f14329t0 = -1;
                    } else if (i15 != -1) {
                        this.f14329t0 = i15;
                        this.f14327s0 = -1;
                        this.f14331u0 = -1.0f;
                    } else if (i16 != -1) {
                        this.f14327s0 = i16;
                        this.f14329t0 = -1;
                        this.f14331u0 = -1.0f;
                    }
                }
            } else {
                int i19 = this.f14326s;
                if (i19 != -1) {
                    this.f14315m0 = i19;
                }
                int i20 = this.f14328t;
                if (i20 != -1) {
                    this.f14313l0 = i20;
                }
                int i21 = this.f14330u;
                if (i21 != -1) {
                    this.f14317n0 = i21;
                }
                int i22 = this.f14332v;
                if (i22 != -1) {
                    this.f14319o0 = i22;
                }
                int i23 = this.f14264A;
                if (i23 != Integer.MIN_VALUE) {
                    this.f14321p0 = i23;
                }
                int i24 = this.f14265B;
                if (i24 != Integer.MIN_VALUE) {
                    this.f14323q0 = i24;
                }
            }
            if (this.f14330u == -1 && this.f14332v == -1 && this.f14328t == -1 && this.f14326s == -1) {
                int i25 = this.f14302g;
                if (i25 != -1) {
                    this.f14317n0 = i25;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i14 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i14;
                    }
                } else {
                    int i26 = this.f14304h;
                    if (i26 != -1) {
                        this.f14319o0 = i26;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i14 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i14;
                        }
                    }
                }
                int i27 = this.f14298e;
                if (i27 != -1) {
                    this.f14313l0 = i27;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i13 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i13;
                    return;
                }
                int i28 = this.f14300f;
                if (i28 != -1) {
                    this.f14315m0 = i28;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i13 <= 0) {
                        return;
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i13;
                }
            }
        }

        public C3444b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14290a = -1;
            this.f14292b = -1;
            this.f14294c = -1.0f;
            this.f14296d = true;
            this.f14298e = -1;
            this.f14300f = -1;
            this.f14302g = -1;
            this.f14304h = -1;
            this.f14306i = -1;
            this.f14308j = -1;
            this.f14310k = -1;
            this.f14312l = -1;
            this.f14314m = -1;
            this.f14316n = -1;
            this.f14318o = -1;
            this.f14320p = -1;
            this.f14322q = 0;
            this.f14324r = 0.0f;
            this.f14326s = -1;
            this.f14328t = -1;
            this.f14330u = -1;
            this.f14332v = -1;
            this.f14334w = Integer.MIN_VALUE;
            this.f14336x = Integer.MIN_VALUE;
            this.f14337y = Integer.MIN_VALUE;
            this.f14338z = Integer.MIN_VALUE;
            this.f14264A = Integer.MIN_VALUE;
            this.f14265B = Integer.MIN_VALUE;
            this.f14266C = Integer.MIN_VALUE;
            this.f14267D = 0;
            this.f14268E = true;
            this.f14269F = true;
            this.f14270G = 0.5f;
            this.f14271H = 0.5f;
            this.f14272I = null;
            this.f14273J = 0.0f;
            this.f14274K = 1;
            this.f14275L = -1.0f;
            this.f14276M = -1.0f;
            this.f14277N = 0;
            this.f14278O = 0;
            this.f14279P = 0;
            this.f14280Q = 0;
            this.f14281R = 0;
            this.f14282S = 0;
            this.f14283T = 0;
            this.f14284U = 0;
            this.f14285V = 1.0f;
            this.f14286W = 1.0f;
            this.f14287X = -1;
            this.f14288Y = -1;
            this.f14289Z = -1;
            this.f14291a0 = false;
            this.f14293b0 = false;
            this.f14295c0 = null;
            this.f14297d0 = 0;
            this.f14299e0 = true;
            this.f14301f0 = true;
            this.f14303g0 = false;
            this.f14305h0 = false;
            this.f14307i0 = false;
            this.f14309j0 = false;
            this.f14311k0 = false;
            this.f14313l0 = -1;
            this.f14315m0 = -1;
            this.f14317n0 = -1;
            this.f14319o0 = -1;
            this.f14321p0 = Integer.MIN_VALUE;
            this.f14323q0 = Integer.MIN_VALUE;
            this.f14325r0 = 0.5f;
            this.f14333v0 = new C7741e();
            this.f14335w0 = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3453h.f14696V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                int i9 = a.f14339a.get(index);
                switch (i9) {
                    case 1:
                        this.f14289Z = typedArrayObtainStyledAttributes.getInt(index, this.f14289Z);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f14320p);
                        this.f14320p = resourceId;
                        if (resourceId == -1) {
                            this.f14320p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.f14322q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14322q);
                        break;
                    case 4:
                        float f9 = typedArrayObtainStyledAttributes.getFloat(index, this.f14324r) % 360.0f;
                        this.f14324r = f9;
                        if (f9 < 0.0f) {
                            this.f14324r = (360.0f - f9) % 360.0f;
                        }
                        break;
                    case 5:
                        this.f14290a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14290a);
                        break;
                    case 6:
                        this.f14292b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14292b);
                        break;
                    case 7:
                        this.f14294c = typedArrayObtainStyledAttributes.getFloat(index, this.f14294c);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14298e);
                        this.f14298e = resourceId2;
                        if (resourceId2 == -1) {
                            this.f14298e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14300f);
                        this.f14300f = resourceId3;
                        if (resourceId3 == -1) {
                            this.f14300f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14302g);
                        this.f14302g = resourceId4;
                        if (resourceId4 == -1) {
                            this.f14302g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case DateTimeConstants.NOVEMBER /* 11 */:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14304h);
                        this.f14304h = resourceId5;
                        if (resourceId5 == -1) {
                            this.f14304h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case DateTimeConstants.DECEMBER /* 12 */:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14306i);
                        this.f14306i = resourceId6;
                        if (resourceId6 == -1) {
                            this.f14306i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14308j);
                        this.f14308j = resourceId7;
                        if (resourceId7 == -1) {
                            this.f14308j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14310k);
                        this.f14310k = resourceId8;
                        if (resourceId8 == -1) {
                            this.f14310k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14312l);
                        this.f14312l = resourceId9;
                        if (resourceId9 == -1) {
                            this.f14312l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14314m);
                        this.f14314m = resourceId10;
                        if (resourceId10 == -1) {
                            this.f14314m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14326s);
                        this.f14326s = resourceId11;
                        if (resourceId11 == -1) {
                            this.f14326s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14328t);
                        this.f14328t = resourceId12;
                        if (resourceId12 == -1) {
                            this.f14328t = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14330u);
                        this.f14330u = resourceId13;
                        if (resourceId13 == -1) {
                            this.f14330u = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14332v);
                        this.f14332v = resourceId14;
                        if (resourceId14 == -1) {
                            this.f14332v = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.f14334w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14334w);
                        break;
                    case 22:
                        this.f14336x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14336x);
                        break;
                    case 23:
                        this.f14337y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14337y);
                        break;
                    case DateTimeConstants.HOURS_PER_DAY /* 24 */:
                        this.f14338z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14338z);
                        break;
                    case 25:
                        this.f14264A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14264A);
                        break;
                    case 26:
                        this.f14265B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14265B);
                        break;
                    case 27:
                        this.f14291a0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14291a0);
                        break;
                    case 28:
                        this.f14293b0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f14293b0);
                        break;
                    case 29:
                        this.f14270G = typedArrayObtainStyledAttributes.getFloat(index, this.f14270G);
                        break;
                    case 30:
                        this.f14271H = typedArrayObtainStyledAttributes.getFloat(index, this.f14271H);
                        break;
                    case 31:
                        int i10 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f14279P = i10;
                        if (i10 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                        }
                        break;
                    case 32:
                        int i11 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.f14280Q = i11;
                        if (i11 == 1) {
                            Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                        }
                        break;
                    case 33:
                        try {
                            this.f14281R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14281R);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14281R) == -2) {
                                this.f14281R = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.f14283T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14283T);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14283T) == -2) {
                                this.f14283T = -2;
                            }
                        }
                        break;
                    case 35:
                        this.f14285V = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f14285V));
                        this.f14279P = 2;
                        break;
                    case 36:
                        try {
                            this.f14282S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14282S);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14282S) == -2) {
                                this.f14282S = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.f14284U = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14284U);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.f14284U) == -2) {
                                this.f14284U = -2;
                            }
                        }
                        break;
                    case 38:
                        this.f14286W = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.f14286W));
                        this.f14280Q = 2;
                        break;
                    default:
                        switch (i9) {
                            case 44:
                                C3450e.m15689p(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f14275L = typedArrayObtainStyledAttributes.getFloat(index, this.f14275L);
                                break;
                            case 46:
                                this.f14276M = typedArrayObtainStyledAttributes.getFloat(index, this.f14276M);
                                break;
                            case 47:
                                this.f14277N = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f14278O = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f14287X = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14287X);
                                break;
                            case 50:
                                this.f14288Y = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f14288Y);
                                break;
                            case 51:
                                this.f14295c0 = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14316n);
                                this.f14316n = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f14316n = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.f14318o);
                                this.f14318o = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f14318o = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.f14267D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14267D);
                                break;
                            case 55:
                                this.f14266C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f14266C);
                                break;
                            default:
                                switch (i9) {
                                    case 64:
                                        C3450e.m15687n(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.f14268E = true;
                                        break;
                                    case 65:
                                        C3450e.m15687n(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.f14269F = true;
                                        break;
                                    case 66:
                                        this.f14297d0 = typedArrayObtainStyledAttributes.getInt(index, this.f14297d0);
                                        break;
                                    case 67:
                                        this.f14296d = typedArrayObtainStyledAttributes.getBoolean(index, this.f14296d);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            m15653a();
        }

        public C3444b(int i8, int i9) {
            super(i8, i9);
            this.f14290a = -1;
            this.f14292b = -1;
            this.f14294c = -1.0f;
            this.f14296d = true;
            this.f14298e = -1;
            this.f14300f = -1;
            this.f14302g = -1;
            this.f14304h = -1;
            this.f14306i = -1;
            this.f14308j = -1;
            this.f14310k = -1;
            this.f14312l = -1;
            this.f14314m = -1;
            this.f14316n = -1;
            this.f14318o = -1;
            this.f14320p = -1;
            this.f14322q = 0;
            this.f14324r = 0.0f;
            this.f14326s = -1;
            this.f14328t = -1;
            this.f14330u = -1;
            this.f14332v = -1;
            this.f14334w = Integer.MIN_VALUE;
            this.f14336x = Integer.MIN_VALUE;
            this.f14337y = Integer.MIN_VALUE;
            this.f14338z = Integer.MIN_VALUE;
            this.f14264A = Integer.MIN_VALUE;
            this.f14265B = Integer.MIN_VALUE;
            this.f14266C = Integer.MIN_VALUE;
            this.f14267D = 0;
            this.f14268E = true;
            this.f14269F = true;
            this.f14270G = 0.5f;
            this.f14271H = 0.5f;
            this.f14272I = null;
            this.f14273J = 0.0f;
            this.f14274K = 1;
            this.f14275L = -1.0f;
            this.f14276M = -1.0f;
            this.f14277N = 0;
            this.f14278O = 0;
            this.f14279P = 0;
            this.f14280Q = 0;
            this.f14281R = 0;
            this.f14282S = 0;
            this.f14283T = 0;
            this.f14284U = 0;
            this.f14285V = 1.0f;
            this.f14286W = 1.0f;
            this.f14287X = -1;
            this.f14288Y = -1;
            this.f14289Z = -1;
            this.f14291a0 = false;
            this.f14293b0 = false;
            this.f14295c0 = null;
            this.f14297d0 = 0;
            this.f14299e0 = true;
            this.f14301f0 = true;
            this.f14303g0 = false;
            this.f14305h0 = false;
            this.f14307i0 = false;
            this.f14309j0 = false;
            this.f14311k0 = false;
            this.f14313l0 = -1;
            this.f14315m0 = -1;
            this.f14317n0 = -1;
            this.f14319o0 = -1;
            this.f14321p0 = Integer.MIN_VALUE;
            this.f14323q0 = Integer.MIN_VALUE;
            this.f14325r0 = 0.5f;
            this.f14333v0 = new C7741e();
            this.f14335w0 = false;
        }
    }
}
