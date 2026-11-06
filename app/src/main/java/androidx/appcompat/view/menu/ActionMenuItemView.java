package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AbstractC3402d0;
import androidx.appcompat.widget.AbstractViewOnTouchListenerC3369M;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.C3345A;
import p297g.AbstractC6160i;
import p362n.InterfaceC6685b;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends C3345A implements InterfaceC3342i.a, View.OnClickListener, ActionMenuView.InterfaceC3352a {

    /* JADX INFO: renamed from: A */
    AbstractC3333b f13440A;

    /* JADX INFO: renamed from: B */
    private boolean f13441B;

    /* JADX INFO: renamed from: C */
    private boolean f13442C;

    /* JADX INFO: renamed from: D */
    private int f13443D;

    /* JADX INFO: renamed from: E */
    private int f13444E;

    /* JADX INFO: renamed from: F */
    private int f13445F;

    /* JADX INFO: renamed from: v */
    C3338e f13446v;

    /* JADX INFO: renamed from: w */
    private CharSequence f13447w;

    /* JADX INFO: renamed from: x */
    private Drawable f13448x;

    /* JADX INFO: renamed from: y */
    C3337d.b f13449y;

    /* JADX INFO: renamed from: z */
    private AbstractViewOnTouchListenerC3369M f13450z;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private class C3332a extends AbstractViewOnTouchListenerC3369M {
        public C3332a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3369M
        /* JADX INFO: renamed from: b */
        public InterfaceC6685b mo14874b() {
            AbstractC3333b abstractC3333b = ActionMenuItemView.this.f13440A;
            if (abstractC3333b != null) {
                return abstractC3333b.mo14876a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC3369M
        /* JADX INFO: renamed from: c */
        protected boolean mo14875c() {
            InterfaceC6685b interfaceC6685bMo14874b;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            C3337d.b bVar = actionMenuItemView.f13449y;
            return bVar != null && bVar.mo14877a(actionMenuItemView.f13446v) && (interfaceC6685bMo14874b = mo14874b()) != null && interfaceC6685bMo14874b.mo14906e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.ActionMenuItemView$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class AbstractC3333b {
        /* JADX INFO: renamed from: a */
        public abstract InterfaceC6685b mo14876a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: v */
    private boolean m14867v() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i8 = configuration.screenWidthDp;
        int i9 = configuration.screenHeightDp;
        if (i8 < 480) {
            return (i8 >= 640 && i9 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    private void m14868w() {
        boolean z8 = true;
        boolean z9 = !TextUtils.isEmpty(this.f13447w);
        if (this.f13448x != null && (!this.f13446v.m14978A() || (!this.f13441B && !this.f13442C))) {
            z8 = false;
        }
        boolean z10 = z9 & z8;
        setText(z10 ? this.f13447w : null);
        CharSequence contentDescription = this.f13446v.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            setContentDescription(z10 ? null : this.f13446v.getTitle());
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f13446v.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            AbstractC3402d0.m15399a(this, z10 ? null : this.f13446v.getTitle());
        } else {
            AbstractC3402d0.m15399a(this, tooltipText);
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3352a
    /* JADX INFO: renamed from: a */
    public boolean mo14869a() {
        return m14873u();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC3352a
    /* JADX INFO: renamed from: b */
    public boolean mo14870b() {
        return m14873u() && this.f13446v.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    /* JADX INFO: renamed from: c */
    public boolean mo14871c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    /* JADX INFO: renamed from: d */
    public void mo14872d(C3338e c3338e, int i8) {
        this.f13446v = c3338e;
        setIcon(c3338e.getIcon());
        setTitle(c3338e.m14984h(this));
        setId(c3338e.getItemId());
        setVisibility(c3338e.isVisible() ? 0 : 8);
        setEnabled(c3338e.isEnabled());
        if (c3338e.hasSubMenu() && this.f13450z == null) {
            this.f13450z = new C3332a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    public C3338e getItemData() {
        return this.f13446v;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C3337d.b bVar = this.f13449y;
        if (bVar != null) {
            bVar.mo14877a(this.f13446v);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f13441B = m14867v();
        m14868w();
    }

    @Override // androidx.appcompat.widget.C3345A, android.widget.TextView, android.view.View
    protected void onMeasure(int i8, int i9) {
        int i10;
        boolean zM14873u = m14873u();
        if (zM14873u && (i10 = this.f13444E) >= 0) {
            super.setPadding(i10, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i8, i9);
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        int measuredWidth = getMeasuredWidth();
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, this.f13443D) : this.f13443D;
        if (mode != 1073741824 && this.f13443D > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i9);
        }
        if (zM14873u || this.f13448x == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f13448x.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC3369M abstractViewOnTouchListenerC3369M;
        if (this.f13446v.hasSubMenu() && (abstractViewOnTouchListenerC3369M = this.f13450z) != null && abstractViewOnTouchListenerC3369M.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z8) {
        if (this.f13442C != z8) {
            this.f13442C = z8;
            C3338e c3338e = this.f13446v;
            if (c3338e != null) {
                c3338e.m14979a();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f13448x = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i8 = this.f13445F;
            if (intrinsicWidth > i8) {
                intrinsicHeight = (int) (intrinsicHeight * (i8 / intrinsicWidth));
                intrinsicWidth = i8;
            }
            if (intrinsicHeight > i8) {
                intrinsicWidth = (int) (intrinsicWidth * (i8 / intrinsicHeight));
            } else {
                i8 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i8);
        }
        setCompoundDrawables(drawable, null, null, null);
        m14868w();
    }

    public void setItemInvoker(C3337d.b bVar) {
        this.f13449y = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i8, int i9, int i10, int i11) {
        this.f13444E = i8;
        super.setPadding(i8, i9, i10, i11);
    }

    public void setPopupCallback(AbstractC3333b abstractC3333b) {
        this.f13440A = abstractC3333b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f13447w = charSequence;
        m14868w();
    }

    /* JADX INFO: renamed from: u */
    public boolean m14873u() {
        return !TextUtils.isEmpty(getText());
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        Resources resources = context.getResources();
        this.f13441B = m14867v();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC6160i.f27681t, i8, 0);
        this.f13443D = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC6160i.f27685u, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f13445F = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f13444E = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z8) {
    }

    public void setChecked(boolean z8) {
    }
}
