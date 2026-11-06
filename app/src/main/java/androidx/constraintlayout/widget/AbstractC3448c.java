package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Arrays;
import java.util.HashMap;
import p453x.C7741e;
import p453x.InterfaceC7745i;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3448c extends View {

    /* JADX INFO: renamed from: n */
    protected int[] f14369n;

    /* JADX INFO: renamed from: o */
    protected int f14370o;

    /* JADX INFO: renamed from: p */
    protected Context f14371p;

    /* JADX INFO: renamed from: q */
    protected InterfaceC7745i f14372q;

    /* JADX INFO: renamed from: r */
    protected boolean f14373r;

    /* JADX INFO: renamed from: s */
    protected String f14374s;

    /* JADX INFO: renamed from: t */
    protected String f14375t;

    /* JADX INFO: renamed from: u */
    private View[] f14376u;

    /* JADX INFO: renamed from: v */
    protected HashMap f14377v;

    public AbstractC3448c(Context context) {
        super(context);
        this.f14369n = new int[32];
        this.f14373r = false;
        this.f14376u = null;
        this.f14377v = new HashMap();
        this.f14371p = context;
        mo15628i(null);
    }

    /* JADX INFO: renamed from: a */
    private void m15664a(String str) {
        if (str == null || str.length() == 0 || this.f14371p == null) {
            return;
        }
        String strTrim = str.trim();
        int iM15668h = m15668h(strTrim);
        if (iM15668h != 0) {
            this.f14377v.put(Integer.valueOf(iM15668h), strTrim);
            m15665b(iM15668h);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    /* JADX INFO: renamed from: b */
    private void m15665b(int i8) {
        if (i8 == getId()) {
            return;
        }
        int i9 = this.f14370o + 1;
        int[] iArr = this.f14369n;
        if (i9 > iArr.length) {
            this.f14369n = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f14369n;
        int i10 = this.f14370o;
        iArr2[i10] = i8;
        this.f14370o = i10 + 1;
    }

    /* JADX INFO: renamed from: c */
    private void m15666c(String str) {
        if (str == null || str.length() == 0 || this.f14371p == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C3444b) && strTrim.equals(((ConstraintLayout.C3444b) layoutParams).f14295c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m15665b(childAt.getId());
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private int m15667g(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f14371p.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = constraintLayout.getChildAt(i8);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private int m15668h(String str) {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM15667g = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objM15645o = constraintLayout.m15645o(0, str);
            if (objM15645o instanceof Integer) {
                iM15667g = ((Integer) objM15645o).intValue();
            }
        }
        if (iM15667g == 0 && constraintLayout != null) {
            iM15667g = m15667g(constraintLayout, str);
        }
        if (iM15667g == 0) {
            try {
                iM15667g = AbstractC3452g.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM15667g == 0 ? this.f14371p.getResources().getIdentifier(str, "id", this.f14371p.getPackageName()) : iM15667g;
    }

    /* JADX INFO: renamed from: d */
    protected void m15669d() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m15670e((ConstraintLayout) parent);
    }

    /* JADX INFO: renamed from: e */
    protected void m15670e(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i8 = 0; i8 < this.f14370o; i8++) {
            View viewM15646q = constraintLayout.m15646q(this.f14369n[i8]);
            if (viewM15646q != null) {
                viewM15646q.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM15646q.setTranslationZ(viewM15646q.getTranslationZ() + elevation);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f14369n, this.f14370o);
    }

    /* JADX INFO: renamed from: i */
    protected void mo15628i(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC3453h.f14696V0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == AbstractC3453h.f14851o1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f14374s = string;
                    setIds(string);
                } else if (index == AbstractC3453h.f14859p1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f14375t = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo15629j(C7741e c7741e, boolean z8);

    /* JADX INFO: renamed from: n */
    public void m15675n(ConstraintLayout constraintLayout) {
        String str;
        int iM15667g;
        if (isInEditMode()) {
            setIds(this.f14374s);
        }
        InterfaceC7745i interfaceC7745i = this.f14372q;
        if (interfaceC7745i == null) {
            return;
        }
        interfaceC7745i.mo35887a();
        for (int i8 = 0; i8 < this.f14370o; i8++) {
            int i9 = this.f14369n[i8];
            View viewM15646q = constraintLayout.m15646q(i9);
            if (viewM15646q == null && (iM15667g = m15667g(constraintLayout, (str = (String) this.f14377v.get(Integer.valueOf(i9))))) != 0) {
                this.f14369n[i8] = iM15667g;
                this.f14377v.put(Integer.valueOf(iM15667g), str);
                viewM15646q = constraintLayout.m15646q(iM15667g);
            }
            if (viewM15646q != null) {
                this.f14372q.mo35889c(constraintLayout.m15647r(viewM15646q));
            }
        }
        this.f14372q.mo35888b(constraintLayout.f14252p);
    }

    /* JADX INFO: renamed from: o */
    public void m15676o() {
        if (this.f14372q == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C3444b) {
            ((ConstraintLayout.C3444b) layoutParams).f14333v0 = (C7741e) this.f14372q;
        }
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f14374s;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f14375t;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i8, int i9) {
        if (this.f14373r) {
            super.onMeasure(i8, i9);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void setIds(String str) {
        this.f14374s = str;
        if (str == null) {
            return;
        }
        int i8 = 0;
        this.f14370o = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i8);
            if (iIndexOf == -1) {
                m15664a(str.substring(i8));
                return;
            } else {
                m15664a(str.substring(i8, iIndexOf));
                i8 = iIndexOf + 1;
            }
        }
    }

    protected void setReferenceTags(String str) {
        this.f14375t = str;
        if (str == null) {
            return;
        }
        int i8 = 0;
        this.f14370o = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i8);
            if (iIndexOf == -1) {
                m15666c(str.substring(i8));
                return;
            } else {
                m15666c(str.substring(i8, iIndexOf));
                i8 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f14374s = null;
        this.f14370o = 0;
        for (int i8 : iArr) {
            m15665b(i8);
        }
    }

    @Override // android.view.View
    public void setTag(int i8, Object obj) {
        super.setTag(i8, obj);
        if (obj == null && this.f14374s == null) {
            m15665b(i8);
        }
    }

    public AbstractC3448c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14369n = new int[32];
        this.f14373r = false;
        this.f14376u = null;
        this.f14377v = new HashMap();
        this.f14371p = context;
        mo15628i(attributeSet);
    }

    /* JADX INFO: renamed from: f */
    protected void mo15671f(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: k */
    public void m15672k(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: l */
    public void m15673l(ConstraintLayout constraintLayout) {
    }

    /* JADX INFO: renamed from: m */
    public void m15674m(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }
}
