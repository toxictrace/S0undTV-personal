package androidx.leanback.widget;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import p354m0.AbstractC6592c;
import p354m0.AbstractC6594e;
import p354m0.AbstractC6595f;
import p354m0.AbstractC6598i;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class SpeechOrbView extends SearchOrbView {

    /* JADX INFO: renamed from: F */
    private final float f16800F;

    /* JADX INFO: renamed from: G */
    private SearchOrbView.C3710a f16801G;

    /* JADX INFO: renamed from: H */
    private SearchOrbView.C3710a f16802H;

    /* JADX INFO: renamed from: I */
    private int f16803I;

    /* JADX INFO: renamed from: J */
    private boolean f16804J;

    public SpeechOrbView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.leanback.widget.SearchOrbView
    int getLayoutResourceId() {
        return AbstractC6598i.f29177M;
    }

    /* JADX INFO: renamed from: h */
    public void m18473h() {
        setOrbColors(this.f16801G);
        setOrbIcon(getResources().getDrawable(AbstractC6594e.f29058d));
        m18468c(true);
        m18469d(false);
        m18470e(1.0f);
        this.f16803I = 0;
        this.f16804J = true;
    }

    /* JADX INFO: renamed from: i */
    public void m18474i() {
        setOrbColors(this.f16802H);
        setOrbIcon(getResources().getDrawable(AbstractC6594e.f29059e));
        m18468c(hasFocus());
        m18470e(1.0f);
        this.f16804J = false;
    }

    public void setListeningOrbColors(SearchOrbView.C3710a c3710a) {
        this.f16801G = c3710a;
    }

    public void setNotListeningOrbColors(SearchOrbView.C3710a c3710a) {
        this.f16802H = c3710a;
    }

    public void setSoundLevel(int i8) {
        if (this.f16804J) {
            int i9 = this.f16803I;
            if (i8 > i9) {
                this.f16803I = i9 + ((i8 - i9) / 2);
            } else {
                this.f16803I = (int) (i9 * 0.7f);
            }
            m18470e((((this.f16800F - getFocusedZoom()) * this.f16803I) / 100.0f) + 1.0f);
        }
    }

    public SpeechOrbView(Context context, AttributeSet attributeSet, int i8) {
        super(context, attributeSet, i8);
        this.f16803I = 0;
        this.f16804J = false;
        Resources resources = context.getResources();
        this.f16800F = resources.getFraction(AbstractC6595f.f29068g, 1, 1);
        this.f16802H = new SearchOrbView.C3710a(resources.getColor(AbstractC6592c.f29000m), resources.getColor(AbstractC6592c.f29002o), resources.getColor(AbstractC6592c.f29001n));
        this.f16801G = new SearchOrbView.C3710a(resources.getColor(AbstractC6592c.f29003p), resources.getColor(AbstractC6592c.f29003p), 0);
        m18474i();
    }
}
