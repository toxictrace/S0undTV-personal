package androidx.leanback.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import p354m0.AbstractC6591b;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class TitleView extends FrameLayout implements AbstractC3662D0.a {

    /* JADX INFO: renamed from: n */
    private ImageView f16816n;

    /* JADX INFO: renamed from: o */
    private TextView f16817o;

    /* JADX INFO: renamed from: p */
    private SearchOrbView f16818p;

    /* JADX INFO: renamed from: q */
    private int f16819q;

    /* JADX INFO: renamed from: r */
    private boolean f16820r;

    /* JADX INFO: renamed from: s */
    private final AbstractC3662D0 f16821s;

    /* JADX INFO: renamed from: androidx.leanback.widget.TitleView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C3713a extends AbstractC3662D0 {
        C3713a() {
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: a */
        public View mo18038a() {
            return TitleView.this.getSearchAffordanceView();
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: b */
        public void mo18039b(boolean z8) {
            TitleView.this.m18501a(z8);
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: c */
        public void mo18040c(Drawable drawable) {
            TitleView.this.setBadgeDrawable(drawable);
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: d */
        public void mo18041d(View.OnClickListener onClickListener) {
            TitleView.this.setOnSearchClickedListener(onClickListener);
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: e */
        public void mo18042e(SearchOrbView.C3710a c3710a) {
            TitleView.this.setSearchAffordanceColors(c3710a);
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: f */
        public void mo18043f(CharSequence charSequence) {
            TitleView.this.setTitle(charSequence);
        }

        @Override // androidx.leanback.widget.AbstractC3662D0
        /* JADX INFO: renamed from: g */
        public void mo18044g(int i8) {
            TitleView.this.m18502c(i8);
        }
    }

    public TitleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC6591b.f28968b);
    }

    /* JADX INFO: renamed from: b */
    private void m18499b() {
        if (this.f16816n.getDrawable() != null) {
            this.f16816n.setVisibility(0);
            this.f16817o.setVisibility(8);
        } else {
            this.f16816n.setVisibility(8);
            this.f16817o.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m18500d() {
        int i8 = 4;
        if (this.f16820r && (this.f16819q & 4) == 4) {
            i8 = 0;
        }
        this.f16818p.setVisibility(i8);
    }

    /* JADX INFO: renamed from: a */
    public void m18501a(boolean z8) {
        SearchOrbView searchOrbView = this.f16818p;
        searchOrbView.m18469d(z8 && searchOrbView.hasFocus());
    }

    /* JADX INFO: renamed from: c */
    public void m18502c(int i8) {
        this.f16819q = i8;
        if ((i8 & 2) == 2) {
            m18499b();
        } else {
            this.f16816n.setVisibility(8);
            this.f16817o.setVisibility(8);
        }
        m18500d();
    }

    public Drawable getBadgeDrawable() {
        return this.f16816n.getDrawable();
    }

    public SearchOrbView.C3710a getSearchAffordanceColors() {
        return this.f16818p.getOrbColors();
    }

    public View getSearchAffordanceView() {
        return this.f16818p;
    }

    public CharSequence getTitle() {
        return this.f16817o.getText();
    }

    @Override // androidx.leanback.widget.AbstractC3662D0.a
    public AbstractC3662D0 getTitleViewAdapter() {
        return this.f16821s;
    }

    public void setBadgeDrawable(Drawable drawable) {
        this.f16816n.setImageDrawable(drawable);
        m18499b();
    }

    public void setOnSearchClickedListener(View.OnClickListener onClickListener) {
        this.f16820r = onClickListener != null;
        this.f16818p.setOnOrbClickedListener(onClickListener);
        m18500d();
    }

    public void setSearchAffordanceColors(SearchOrbView.C3710a c3710a) {
        this.f16818p.setOrbColors(c3710a);
    }

    public void setTitle(CharSequence charSequence) {
        this.f16817o.setText(charSequence);
        m18499b();
    }

    public TitleView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16819q = 6;
        this.f16820r = false;
        this.f16821s = new C3713a();
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC6598i.f29178N, this);
        this.f16816n = (ImageView) viewInflate.findViewById(AbstractC6596g.f29077C0);
        this.f16817o = (TextView) viewInflate.findViewById(AbstractC6596g.f29081E0);
        this.f16818p = (SearchOrbView) viewInflate.findViewById(AbstractC6596g.f29079D0);
        setClipToPadding(false);
        setClipChildren(false);
    }
}
