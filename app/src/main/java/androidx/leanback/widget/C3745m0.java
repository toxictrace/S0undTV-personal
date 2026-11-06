package androidx.leanback.widget;

import android.graphics.Paint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import p354m0.AbstractC6595f;
import p354m0.AbstractC6596g;
import p354m0.AbstractC6598i;

/* JADX INFO: renamed from: androidx.leanback.widget.m0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3745m0 extends AbstractC3727d0 {

    /* JADX INFO: renamed from: o */
    private final int f16959o;

    /* JADX INFO: renamed from: p */
    private final Paint f16960p;

    /* JADX INFO: renamed from: q */
    private boolean f16961q;

    /* JADX INFO: renamed from: r */
    private final boolean f16962r;

    /* JADX INFO: renamed from: androidx.leanback.widget.m0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends AbstractC3727d0.a {

        /* JADX INFO: renamed from: p */
        float f16963p;

        /* JADX INFO: renamed from: q */
        int f16964q;

        /* JADX INFO: renamed from: r */
        float f16965r;

        /* JADX INFO: renamed from: s */
        RowHeaderView f16966s;

        /* JADX INFO: renamed from: t */
        TextView f16967t;

        public a(View view) {
            super(view);
            this.f16966s = (RowHeaderView) view.findViewById(AbstractC6596g.f29152x0);
            this.f16967t = (TextView) view.findViewById(AbstractC6596g.f29154y0);
            m18644b();
        }

        /* JADX INFO: renamed from: b */
        void m18644b() {
            RowHeaderView rowHeaderView = this.f16966s;
            if (rowHeaderView != null) {
                this.f16964q = rowHeaderView.getCurrentTextColor();
            }
            this.f16965r = this.f16892n.getResources().getFraction(AbstractC6595f.f29062a, 1, 1);
        }
    }

    public C3745m0() {
        this(AbstractC6598i.f29170F);
    }

    /* JADX INFO: renamed from: k */
    protected static float m18639k(TextView textView, Paint paint) {
        if (paint.getTextSize() != textView.getTextSize()) {
            paint.setTextSize(textView.getTextSize());
        }
        if (paint.getTypeface() != textView.getTypeface()) {
            paint.setTypeface(textView.getTypeface());
        }
        return paint.descent();
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: c */
    public void mo4192c(AbstractC3727d0.a aVar, Object obj) {
        C3663E c3663eM18623a = obj == null ? null : ((AbstractC3741k0) obj).m18623a();
        a aVar2 = (a) aVar;
        if (c3663eM18623a == null) {
            RowHeaderView rowHeaderView = aVar2.f16966s;
            if (rowHeaderView != null) {
                rowHeaderView.setText((CharSequence) null);
            }
            TextView textView = aVar2.f16967t;
            if (textView != null) {
                textView.setText((CharSequence) null);
            }
            aVar.f16892n.setContentDescription(null);
            if (this.f16961q) {
                aVar.f16892n.setVisibility(8);
                return;
            }
            return;
        }
        RowHeaderView rowHeaderView2 = aVar2.f16966s;
        if (rowHeaderView2 != null) {
            rowHeaderView2.setText(c3663eM18623a.m18048d());
        }
        if (aVar2.f16967t != null) {
            if (TextUtils.isEmpty(c3663eM18623a.m18046b())) {
                aVar2.f16967t.setVisibility(8);
            } else {
                aVar2.f16967t.setVisibility(0);
            }
            aVar2.f16967t.setText(c3663eM18623a.m18046b());
        }
        aVar.f16892n.setContentDescription(c3663eM18623a.m18045a());
        aVar.f16892n.setVisibility(0);
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: e */
    public AbstractC3727d0.a mo4194e(ViewGroup viewGroup) {
        a aVar = new a(LayoutInflater.from(viewGroup.getContext()).inflate(this.f16959o, viewGroup, false));
        if (this.f16962r) {
            m18643o(aVar, 0.0f);
        }
        return aVar;
    }

    @Override // androidx.leanback.widget.AbstractC3727d0
    /* JADX INFO: renamed from: f */
    public void mo4195f(AbstractC3727d0.a aVar) {
        a aVar2 = (a) aVar;
        RowHeaderView rowHeaderView = aVar2.f16966s;
        if (rowHeaderView != null) {
            rowHeaderView.setText((CharSequence) null);
        }
        TextView textView = aVar2.f16967t;
        if (textView != null) {
            textView.setText((CharSequence) null);
        }
        if (this.f16962r) {
            m18643o(aVar2, 0.0f);
        }
    }

    /* JADX INFO: renamed from: l */
    public int m18640l(a aVar) {
        int paddingBottom = aVar.f16892n.getPaddingBottom();
        View view = aVar.f16892n;
        return view instanceof TextView ? paddingBottom + ((int) m18639k((TextView) view, this.f16960p)) : paddingBottom;
    }

    /* JADX INFO: renamed from: m */
    protected void m18641m(a aVar) {
        if (this.f16962r) {
            View view = aVar.f16892n;
            float f9 = aVar.f16965r;
            view.setAlpha(f9 + (aVar.f16963p * (1.0f - f9)));
        }
    }

    /* JADX INFO: renamed from: n */
    public void m18642n(boolean z8) {
        this.f16961q = z8;
    }

    /* JADX INFO: renamed from: o */
    public final void m18643o(a aVar, float f9) {
        aVar.f16963p = f9;
        m18641m(aVar);
    }

    public C3745m0(int i8) {
        this(i8, true);
    }

    public C3745m0(int i8, boolean z8) {
        this.f16960p = new Paint(1);
        this.f16959o = i8;
        this.f16962r = z8;
    }
}
