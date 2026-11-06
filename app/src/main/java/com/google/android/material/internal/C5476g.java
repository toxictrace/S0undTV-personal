package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.google.android.material.internal.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5476g {

    /* JADX INFO: renamed from: o */
    static final int f23732o = 1;

    /* JADX INFO: renamed from: a */
    private CharSequence f23733a;

    /* JADX INFO: renamed from: b */
    private final TextPaint f23734b;

    /* JADX INFO: renamed from: c */
    private final int f23735c;

    /* JADX INFO: renamed from: e */
    private int f23737e;

    /* JADX INFO: renamed from: l */
    private boolean f23744l;

    /* JADX INFO: renamed from: n */
    private InterfaceC5477h f23746n;

    /* JADX INFO: renamed from: d */
    private int f23736d = 0;

    /* JADX INFO: renamed from: f */
    private Layout.Alignment f23738f = Layout.Alignment.ALIGN_NORMAL;

    /* JADX INFO: renamed from: g */
    private int f23739g = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    private float f23740h = 0.0f;

    /* JADX INFO: renamed from: i */
    private float f23741i = 1.0f;

    /* JADX INFO: renamed from: j */
    private int f23742j = f23732o;

    /* JADX INFO: renamed from: k */
    private boolean f23743k = true;

    /* JADX INFO: renamed from: m */
    private TextUtils.TruncateAt f23745m = null;

    /* JADX INFO: renamed from: com.google.android.material.internal.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends Exception {
    }

    private C5476g(CharSequence charSequence, TextPaint textPaint, int i8) {
        this.f23733a = charSequence;
        this.f23734b = textPaint;
        this.f23735c = i8;
        this.f23737e = charSequence.length();
    }

    /* JADX INFO: renamed from: b */
    public static C5476g m27203b(CharSequence charSequence, TextPaint textPaint, int i8) {
        return new C5476g(charSequence, textPaint, i8);
    }

    /* JADX INFO: renamed from: a */
    public StaticLayout m27204a() {
        if (this.f23733a == null) {
            this.f23733a = "";
        }
        int iMax = Math.max(0, this.f23735c);
        CharSequence charSequenceEllipsize = this.f23733a;
        if (this.f23739g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.f23734b, iMax, this.f23745m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f23737e);
        this.f23737e = iMin;
        if (this.f23744l && this.f23739g == 1) {
            this.f23738f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.f23736d, iMin, this.f23734b, iMax);
        builderObtain.setAlignment(this.f23738f);
        builderObtain.setIncludePad(this.f23743k);
        builderObtain.setTextDirection(this.f23744l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f23745m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f23739g);
        float f9 = this.f23740h;
        if (f9 != 0.0f || this.f23741i != 1.0f) {
            builderObtain.setLineSpacing(f9, this.f23741i);
        }
        if (this.f23739g > 1) {
            builderObtain.setHyphenationFrequency(this.f23742j);
        }
        InterfaceC5477h interfaceC5477h = this.f23746n;
        if (interfaceC5477h != null) {
            interfaceC5477h.mo27213a(builderObtain);
        }
        return builderObtain.build();
    }

    /* JADX INFO: renamed from: c */
    public C5476g m27205c(Layout.Alignment alignment) {
        this.f23738f = alignment;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C5476g m27206d(TextUtils.TruncateAt truncateAt) {
        this.f23745m = truncateAt;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C5476g m27207e(int i8) {
        this.f23742j = i8;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C5476g m27208f(boolean z8) {
        this.f23743k = z8;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C5476g m27209g(boolean z8) {
        this.f23744l = z8;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C5476g m27210h(float f9, float f10) {
        this.f23740h = f9;
        this.f23741i = f10;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C5476g m27211i(int i8) {
        this.f23739g = i8;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C5476g m27212j(InterfaceC5477h interfaceC5477h) {
        this.f23746n = interfaceC5477h;
        return this;
    }
}
