package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.widget.C3484e;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p063H.AbstractC0746a;
import p297g.AbstractC6152a;
import p326j.AbstractC6388d;

/* JADX INFO: renamed from: androidx.appcompat.widget.K */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3367K extends ListView {

    /* JADX INFO: renamed from: n */
    private final Rect f13749n;

    /* JADX INFO: renamed from: o */
    private int f13750o;

    /* JADX INFO: renamed from: p */
    private int f13751p;

    /* JADX INFO: renamed from: q */
    private int f13752q;

    /* JADX INFO: renamed from: r */
    private int f13753r;

    /* JADX INFO: renamed from: s */
    private int f13754s;

    /* JADX INFO: renamed from: t */
    private c f13755t;

    /* JADX INFO: renamed from: u */
    private boolean f13756u;

    /* JADX INFO: renamed from: v */
    private boolean f13757v;

    /* JADX INFO: renamed from: w */
    private boolean f13758w;

    /* JADX INFO: renamed from: x */
    private C3484e f13759x;

    /* JADX INFO: renamed from: y */
    e f13760y;

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {

        /* JADX INFO: renamed from: a */
        private static Method f13761a;

        /* JADX INFO: renamed from: b */
        private static Method f13762b;

        /* JADX INFO: renamed from: c */
        private static Method f13763c;

        /* JADX INFO: renamed from: d */
        private static boolean f13764d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f13761a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f13762b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f13763c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f13764d = true;
            } catch (NoSuchMethodException e9) {
                e9.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: a */
        static boolean m15153a() {
            return f13764d;
        }

        /* JADX INFO: renamed from: b */
        static void m15154b(AbstractC3367K abstractC3367K, int i8, View view) {
            try {
                f13761a.invoke(abstractC3367K, Integer.valueOf(i8), view, Boolean.FALSE, -1, -1);
                f13762b.invoke(abstractC3367K, Integer.valueOf(i8));
                f13763c.invoke(abstractC3367K, Integer.valueOf(i8));
            } catch (IllegalAccessException e9) {
                e9.printStackTrace();
            } catch (InvocationTargetException e10) {
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static boolean m15155a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* JADX INFO: renamed from: b */
        static void m15156b(AbsListView absListView, boolean z8) {
            absListView.setSelectedChildViewEnabled(z8);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class c extends AbstractC6388d {

        /* JADX INFO: renamed from: o */
        private boolean f13765o;

        c(Drawable drawable) {
            super(drawable);
            this.f13765o = true;
        }

        /* JADX INFO: renamed from: b */
        void m15157b(boolean z8) {
            this.f13765o = z8;
        }

        @Override // p326j.AbstractC6388d, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f13765o) {
                super.draw(canvas);
            }
        }

        @Override // p326j.AbstractC6388d, android.graphics.drawable.Drawable
        public void setHotspot(float f9, float f10) {
            if (this.f13765o) {
                super.setHotspot(f9, f10);
            }
        }

        @Override // p326j.AbstractC6388d, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i8, int i9, int i10, int i11) {
            if (this.f13765o) {
                super.setHotspotBounds(i8, i9, i10, i11);
            }
        }

        @Override // p326j.AbstractC6388d, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f13765o) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p326j.AbstractC6388d, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z8, boolean z9) {
            if (this.f13765o) {
                return super.setVisible(z8, z9);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d {

        /* JADX INFO: renamed from: a */
        private static final Field f13766a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e9) {
                e9.printStackTrace();
            }
            f13766a = declaredField;
        }

        /* JADX INFO: renamed from: a */
        static boolean m15158a(AbsListView absListView) {
            Field field = f13766a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e9) {
                e9.printStackTrace();
                return false;
            }
        }

        /* JADX INFO: renamed from: b */
        static void m15159b(AbsListView absListView, boolean z8) {
            Field field = f13766a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z8));
                } catch (IllegalAccessException e9) {
                    e9.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.K$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class e implements Runnable {
        e() {
        }

        /* JADX INFO: renamed from: a */
        public void m15160a() {
            AbstractC3367K abstractC3367K = AbstractC3367K.this;
            abstractC3367K.f13760y = null;
            abstractC3367K.removeCallbacks(this);
        }

        /* JADX INFO: renamed from: b */
        public void m15161b() {
            AbstractC3367K.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3367K abstractC3367K = AbstractC3367K.this;
            abstractC3367K.f13760y = null;
            abstractC3367K.drawableStateChanged();
        }
    }

    AbstractC3367K(Context context, boolean z8) {
        super(context, null, AbstractC6152a.f27388o);
        this.f13749n = new Rect();
        this.f13750o = 0;
        this.f13751p = 0;
        this.f13752q = 0;
        this.f13753r = 0;
        this.f13757v = z8;
        setCacheColorHint(0);
    }

    /* JADX INFO: renamed from: a */
    private void m15139a() {
        this.f13758w = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f13754s - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m15140b(View view, int i8) {
        performItemClick(view, i8, getItemIdAtPosition(i8));
    }

    /* JADX INFO: renamed from: c */
    private void m15141c(Canvas canvas) {
        Drawable selector;
        if (this.f13749n.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f13749n);
        selector.draw(canvas);
    }

    /* JADX INFO: renamed from: f */
    private void m15142f(int i8, View view) {
        Rect rect = this.f13749n;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f13750o;
        rect.top -= this.f13751p;
        rect.right += this.f13752q;
        rect.bottom += this.f13753r;
        boolean zM15147k = m15147k();
        if (view.isEnabled() != zM15147k) {
            m15148l(!zM15147k);
            if (i8 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m15143g(int i8, View view) {
        Drawable selector = getSelector();
        boolean z8 = (selector == null || i8 == -1) ? false : true;
        if (z8) {
            selector.setVisible(false, false);
        }
        m15142f(i8, view);
        if (z8) {
            Rect rect = this.f13749n;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            AbstractC0746a.m3519k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m15144h(int i8, View view, float f9, float f10) {
        m15143g(i8, view);
        Drawable selector = getSelector();
        if (selector == null || i8 == -1) {
            return;
        }
        AbstractC0746a.m3519k(selector, f9, f10);
    }

    /* JADX INFO: renamed from: i */
    private void m15145i(View view, int i8, float f9, float f10) {
        View childAt;
        this.f13758w = true;
        drawableHotspotChanged(f9, f10);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i9 = this.f13754s;
        if (i9 != -1 && (childAt = getChildAt(i9 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f13754s = i8;
        view.drawableHotspotChanged(f9 - view.getLeft(), f10 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m15144h(i8, view, f9, f10);
        m15146j(false);
        refreshDrawableState();
    }

    /* JADX INFO: renamed from: j */
    private void m15146j(boolean z8) {
        c cVar = this.f13755t;
        if (cVar != null) {
            cVar.m15157b(z8);
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m15147k() {
        return Build.VERSION.SDK_INT >= 33 ? b.m15155a(this) : d.m15158a(this);
    }

    /* JADX INFO: renamed from: l */
    private void m15148l(boolean z8) {
        if (Build.VERSION.SDK_INT >= 33) {
            b.m15156b(this, z8);
        } else {
            d.m15159b(this, z8);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m15149m() {
        return this.f13758w;
    }

    /* JADX INFO: renamed from: n */
    private void m15150n() {
        Drawable selector = getSelector();
        if (selector != null && m15149m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    /* JADX INFO: renamed from: d */
    public int mo15151d(int i8, int i9, int i10, int i11, int i12) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        View view = null;
        while (i13 < count) {
            int itemViewType = adapter.getItemViewType(i13);
            if (itemViewType != i14) {
                view = null;
                i14 = itemViewType;
            }
            view = adapter.getView(i13, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i16 = layoutParams.height;
            view.measure(i8, i16 > 0 ? View.MeasureSpec.makeMeasureSpec(i16, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i13 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i11) {
                return (i12 < 0 || i13 <= i12 || i15 <= 0 || measuredHeight == i11) ? i11 : i15;
            }
            if (i12 >= 0 && i13 >= i12) {
                i15 = measuredHeight;
            }
            i13++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        m15141c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.f13760y != null) {
            return;
        }
        super.drawableStateChanged();
        m15146j(true);
        m15150n();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    /* JADX INFO: renamed from: e */
    public boolean mo15152e(MotionEvent motionEvent, int i8) {
        boolean z8;
        boolean z9;
        C3484e c3484e;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z8 = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z8 = true;
                    z9 = false;
                } else {
                    z9 = false;
                    z8 = false;
                }
                if (z8 || z9) {
                    m15139a();
                }
                if (z8) {
                    c3484e = this.f13759x;
                    if (c3484e != null) {
                        c3484e.m15940m(false);
                    }
                    return z8;
                }
                if (this.f13759x == null) {
                    this.f13759x = new C3484e(this);
                }
                this.f13759x.m15940m(true);
                this.f13759x.onTouch(this, motionEvent);
                return z8;
            }
            z8 = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i8);
        if (iFindPointerIndex < 0) {
            z9 = false;
            z8 = false;
        } else {
            int x8 = (int) motionEvent.getX(iFindPointerIndex);
            int y8 = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x8, y8);
            if (iPointToPosition == -1) {
                z9 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                m15145i(childAt, iPointToPosition, x8, y8);
                if (actionMasked == 1) {
                    m15140b(childAt, iPointToPosition);
                }
                z8 = true;
                z9 = false;
            }
        }
        if (z8) {
            m15139a();
        } else {
            m15139a();
        }
        if (z8) {
            c3484e = this.f13759x;
            if (c3484e != null) {
                c3484e.m15940m(false);
            }
            return z8;
        }
        if (this.f13759x == null) {
            this.f13759x = new C3484e(this);
        }
        this.f13759x.m15940m(true);
        this.f13759x.onTouch(this, motionEvent);
        return z8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f13757v || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f13757v || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f13757v || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f13757v && this.f13756u) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.f13760y = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f13760y == null) {
            e eVar = new e();
            this.f13760y = eVar;
            eVar.m15161b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i8 < 30 || !a.m15153a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    a.m15154b(this, iPointToPosition, childAt);
                }
            }
            m15150n();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f13754s = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        e eVar = this.f13760y;
        if (eVar != null) {
            eVar.m15160a();
        }
        return super.onTouchEvent(motionEvent);
    }

    void setListSelectionHidden(boolean z8) {
        this.f13756u = z8;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        c cVar = drawable != null ? new c(drawable) : null;
        this.f13755t = cVar;
        super.setSelector(cVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f13750o = rect.left;
        this.f13751p = rect.top;
        this.f13752q = rect.right;
        this.f13753r = rect.bottom;
    }
}
