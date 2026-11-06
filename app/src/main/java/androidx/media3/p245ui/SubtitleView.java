package androidx.media3.p245ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p001A0.C0003a;
import p083J1.C1236a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class SubtitleView extends FrameLayout {

    /* JADX INFO: renamed from: n */
    private List f18395n;

    /* JADX INFO: renamed from: o */
    private C1236a f18396o;

    /* JADX INFO: renamed from: p */
    private int f18397p;

    /* JADX INFO: renamed from: q */
    private float f18398q;

    /* JADX INFO: renamed from: r */
    private float f18399r;

    /* JADX INFO: renamed from: s */
    private boolean f18400s;

    /* JADX INFO: renamed from: t */
    private boolean f18401t;

    /* JADX INFO: renamed from: u */
    private int f18402u;

    /* JADX INFO: renamed from: v */
    private InterfaceC3974a f18403v;

    /* JADX INFO: renamed from: w */
    private View f18404w;

    /* JADX INFO: renamed from: androidx.media3.ui.SubtitleView$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface InterfaceC3974a {
        /* JADX INFO: renamed from: a */
        void mo20040a(List list, C1236a c1236a, float f9, int i8, float f10);
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18395n = Collections.EMPTY_LIST;
        this.f18396o = C1236a.f4951g;
        this.f18397p = 0;
        this.f18398q = 0.0533f;
        this.f18399r = 0.08f;
        this.f18400s = true;
        this.f18401t = true;
        C3979b c3979b = new C3979b(context);
        this.f18403v = c3979b;
        this.f18404w = c3979b;
        addView(c3979b);
        this.f18402u = 1;
    }

    /* JADX INFO: renamed from: a */
    private C0003a m20225a(C0003a c0003a) {
        C0003a.b bVarM2a = c0003a.m2a();
        if (!this.f18400s) {
            AbstractC3952E.m20026c(bVarM2a);
        } else if (!this.f18401t) {
            AbstractC3952E.m20027d(bVarM2a);
        }
        return bVarM2a.m4a();
    }

    /* JADX INFO: renamed from: c */
    private void m20226c(int i8, float f9) {
        this.f18397p = i8;
        this.f18398q = f9;
        m20227f();
    }

    /* JADX INFO: renamed from: f */
    private void m20227f() {
        this.f18403v.mo20040a(getCuesWithStylingPreferencesApplied(), this.f18396o, this.f18398q, this.f18397p, this.f18399r);
    }

    private List<C0003a> getCuesWithStylingPreferencesApplied() {
        if (this.f18400s && this.f18401t) {
            return this.f18395n;
        }
        ArrayList arrayList = new ArrayList(this.f18395n.size());
        for (int i8 = 0; i8 < this.f18395n.size(); i8++) {
            arrayList.add(m20225a((C0003a) this.f18395n.get(i8)));
        }
        return arrayList;
    }

    private float getUserCaptionFontScale() {
        CaptioningManager captioningManager;
        if (isInEditMode() || (captioningManager = (CaptioningManager) getContext().getSystemService("captioning")) == null || !captioningManager.isEnabled()) {
            return 1.0f;
        }
        return captioningManager.getFontScale();
    }

    private C1236a getUserCaptionStyle() {
        if (isInEditMode()) {
            return C1236a.f4951g;
        }
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return (captioningManager == null || !captioningManager.isEnabled()) ? C1236a.f4951g : C1236a.m5413a(captioningManager.getUserStyle());
    }

    private <T extends View & InterfaceC3974a> void setView(T t8) {
        removeView(this.f18404w);
        View view = this.f18404w;
        if (view instanceof C3954G) {
            ((C3954G) view).m20041g();
        }
        this.f18404w = t8;
        this.f18403v = t8;
        addView(t8);
    }

    /* JADX INFO: renamed from: b */
    public void m20228b(float f9, boolean z8) {
        m20226c(z8 ? 1 : 0, f9);
    }

    /* JADX INFO: renamed from: d */
    public void m20229d() {
        setStyle(getUserCaptionStyle());
    }

    /* JADX INFO: renamed from: e */
    public void m20230e() {
        setFractionalTextSize(getUserCaptionFontScale() * 0.0533f);
    }

    public void setApplyEmbeddedFontSizes(boolean z8) {
        this.f18401t = z8;
        m20227f();
    }

    public void setApplyEmbeddedStyles(boolean z8) {
        this.f18400s = z8;
        m20227f();
    }

    public void setBottomPaddingFraction(float f9) {
        this.f18399r = f9;
        m20227f();
    }

    public void setCues(List<C0003a> list) {
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        this.f18395n = list;
        m20227f();
    }

    public void setFractionalTextSize(float f9) {
        m20228b(f9, false);
    }

    public void setStyle(C1236a c1236a) {
        this.f18396o = c1236a;
        m20227f();
    }

    public void setViewType(int i8) {
        if (this.f18402u == i8) {
            return;
        }
        if (i8 == 1) {
            setView(new C3979b(getContext()));
        } else {
            if (i8 != 2) {
                throw new IllegalArgumentException();
            }
            setView(new C3954G(getContext()));
        }
        this.f18402u = i8;
    }
}
