package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.widget.C3393Y;
import p297g.AbstractC6152a;
import p297g.AbstractC6156e;
import p297g.AbstractC6157f;
import p297g.AbstractC6160i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC3342i.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: A */
    private Drawable f13455A;

    /* JADX INFO: renamed from: B */
    private boolean f13456B;

    /* JADX INFO: renamed from: C */
    private LayoutInflater f13457C;

    /* JADX INFO: renamed from: D */
    private boolean f13458D;

    /* JADX INFO: renamed from: n */
    private C3338e f13459n;

    /* JADX INFO: renamed from: o */
    private ImageView f13460o;

    /* JADX INFO: renamed from: p */
    private RadioButton f13461p;

    /* JADX INFO: renamed from: q */
    private TextView f13462q;

    /* JADX INFO: renamed from: r */
    private CheckBox f13463r;

    /* JADX INFO: renamed from: s */
    private TextView f13464s;

    /* JADX INFO: renamed from: t */
    private ImageView f13465t;

    /* JADX INFO: renamed from: u */
    private ImageView f13466u;

    /* JADX INFO: renamed from: v */
    private LinearLayout f13467v;

    /* JADX INFO: renamed from: w */
    private Drawable f13468w;

    /* JADX INFO: renamed from: x */
    private int f13469x;

    /* JADX INFO: renamed from: y */
    private Context f13470y;

    /* JADX INFO: renamed from: z */
    private boolean f13471z;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6152a.f27391r);
    }

    /* JADX INFO: renamed from: a */
    private void m14878a(View view) {
        m14879b(view, -1);
    }

    /* JADX INFO: renamed from: b */
    private void m14879b(View view, int i8) {
        LinearLayout linearLayout = this.f13467v;
        if (linearLayout != null) {
            linearLayout.addView(view, i8);
        } else {
            addView(view, i8);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m14880e() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(AbstractC6157f.f27480f, (ViewGroup) this, false);
        this.f13463r = checkBox;
        m14878a(checkBox);
    }

    /* JADX INFO: renamed from: f */
    private void m14881f() {
        ImageView imageView = (ImageView) getInflater().inflate(AbstractC6157f.f27481g, (ViewGroup) this, false);
        this.f13460o = imageView;
        m14879b(imageView, 0);
    }

    /* JADX INFO: renamed from: g */
    private void m14882g() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(AbstractC6157f.f27482h, (ViewGroup) this, false);
        this.f13461p = radioButton;
        m14878a(radioButton);
    }

    private LayoutInflater getInflater() {
        if (this.f13457C == null) {
            this.f13457C = LayoutInflater.from(getContext());
        }
        return this.f13457C;
    }

    private void setSubMenuArrowVisible(boolean z8) {
        ImageView imageView = this.f13465t;
        if (imageView != null) {
            imageView.setVisibility(z8 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f13466u;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f13466u.getLayoutParams();
        rect.top += this.f13466u.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    /* JADX INFO: renamed from: c */
    public boolean mo14871c() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    /* JADX INFO: renamed from: d */
    public void mo14872d(C3338e c3338e, int i8) {
        this.f13459n = c3338e;
        setVisibility(c3338e.isVisible() ? 0 : 8);
        setTitle(c3338e.m14984h(this));
        setCheckable(c3338e.isCheckable());
        m14883h(c3338e.m15002z(), c3338e.m14981e());
        setIcon(c3338e.getIcon());
        setEnabled(c3338e.isEnabled());
        setSubMenuArrowVisible(c3338e.hasSubMenu());
        setContentDescription(c3338e.getContentDescription());
    }

    @Override // androidx.appcompat.view.menu.InterfaceC3342i.a
    public C3338e getItemData() {
        return this.f13459n;
    }

    /* JADX INFO: renamed from: h */
    public void m14883h(boolean z8, char c9) {
        int i8 = (z8 && this.f13459n.m15002z()) ? 0 : 8;
        if (i8 == 0) {
            this.f13464s.setText(this.f13459n.m14982f());
        }
        if (this.f13464s.getVisibility() != i8) {
            this.f13464s.setVisibility(i8);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.f13468w);
        TextView textView = (TextView) findViewById(AbstractC6156e.f27473q);
        this.f13462q = textView;
        int i8 = this.f13469x;
        if (i8 != -1) {
            textView.setTextAppearance(this.f13470y, i8);
        }
        this.f13464s = (TextView) findViewById(AbstractC6156e.f27469m);
        ImageView imageView = (ImageView) findViewById(AbstractC6156e.f27472p);
        this.f13465t = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f13455A);
        }
        this.f13466u = (ImageView) findViewById(AbstractC6156e.f27467k);
        this.f13467v = (LinearLayout) findViewById(AbstractC6156e.f27464h);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i8, int i9) {
        if (this.f13460o != null && this.f13471z) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f13460o.getLayoutParams();
            int i10 = layoutParams.height;
            if (i10 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i10;
            }
        }
        super.onMeasure(i8, i9);
    }

    public void setCheckable(boolean z8) {
        CompoundButton compoundButton;
        View view;
        if (!z8 && this.f13461p == null && this.f13463r == null) {
            return;
        }
        if (this.f13459n.m14988l()) {
            if (this.f13461p == null) {
                m14882g();
            }
            compoundButton = this.f13461p;
            view = this.f13463r;
        } else {
            if (this.f13463r == null) {
                m14880e();
            }
            compoundButton = this.f13463r;
            view = this.f13461p;
        }
        if (z8) {
            compoundButton.setChecked(this.f13459n.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f13463r;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f13461p;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z8) {
        CompoundButton compoundButton;
        if (this.f13459n.m14988l()) {
            if (this.f13461p == null) {
                m14882g();
            }
            compoundButton = this.f13461p;
        } else {
            if (this.f13463r == null) {
                m14880e();
            }
            compoundButton = this.f13463r;
        }
        compoundButton.setChecked(z8);
    }

    public void setForceShowIcon(boolean z8) {
        this.f13458D = z8;
        this.f13471z = z8;
    }

    public void setGroupDividerEnabled(boolean z8) {
        ImageView imageView = this.f13466u;
        if (imageView != null) {
            imageView.setVisibility((this.f13456B || !z8) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        boolean z8 = this.f13459n.m15001y() || this.f13458D;
        if (z8 || this.f13471z) {
            ImageView imageView = this.f13460o;
            if (imageView == null && drawable == null && !this.f13471z) {
                return;
            }
            if (imageView == null) {
                m14881f();
            }
            if (drawable == null && !this.f13471z) {
                this.f13460o.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.f13460o;
            if (!z8) {
                drawable = null;
            }
            imageView2.setImageDrawable(drawable);
            if (this.f13460o.getVisibility() != 0) {
                this.f13460o.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f13462q.getVisibility() != 8) {
                this.f13462q.setVisibility(8);
            }
        } else {
            this.f13462q.setText(charSequence);
            if (this.f13462q.getVisibility() != 0) {
                this.f13462q.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet);
        C3393Y c3393yM15340u = C3393Y.m15340u(getContext(), attributeSet, AbstractC6160i.f27679s1, i8, 0);
        this.f13468w = c3393yM15340u.m15347g(AbstractC6160i.f27687u1);
        this.f13469x = c3393yM15340u.m15354n(AbstractC6160i.f27683t1, -1);
        this.f13471z = c3393yM15340u.m15341a(AbstractC6160i.f27691v1, false);
        this.f13470y = context;
        this.f13455A = c3393yM15340u.m15347g(AbstractC6160i.f27695w1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, AbstractC6152a.f27388o, 0);
        this.f13456B = typedArrayObtainStyledAttributes.hasValue(0);
        c3393yM15340u.m15360w();
        typedArrayObtainStyledAttributes.recycle();
    }
}
