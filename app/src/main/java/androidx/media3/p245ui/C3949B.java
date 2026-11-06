package androidx.media3.p245ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import java.util.Objects;
import p001A0.C0003a;
import p010B0.AbstractC0172u;
import p083J1.C1236a;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: androidx.media3.ui.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3949B {

    /* JADX INFO: renamed from: A */
    private int f18163A;

    /* JADX INFO: renamed from: B */
    private int f18164B;

    /* JADX INFO: renamed from: C */
    private int f18165C;

    /* JADX INFO: renamed from: D */
    private int f18166D;

    /* JADX INFO: renamed from: E */
    private StaticLayout f18167E;

    /* JADX INFO: renamed from: F */
    private StaticLayout f18168F;

    /* JADX INFO: renamed from: G */
    private int f18169G;

    /* JADX INFO: renamed from: H */
    private int f18170H;

    /* JADX INFO: renamed from: I */
    private int f18171I;

    /* JADX INFO: renamed from: J */
    private Rect f18172J;

    /* JADX INFO: renamed from: a */
    private final float f18173a;

    /* JADX INFO: renamed from: b */
    private final float f18174b;

    /* JADX INFO: renamed from: c */
    private final float f18175c;

    /* JADX INFO: renamed from: d */
    private final float f18176d;

    /* JADX INFO: renamed from: e */
    private final float f18177e;

    /* JADX INFO: renamed from: f */
    private final TextPaint f18178f;

    /* JADX INFO: renamed from: g */
    private final Paint f18179g;

    /* JADX INFO: renamed from: h */
    private final Paint f18180h;

    /* JADX INFO: renamed from: i */
    private CharSequence f18181i;

    /* JADX INFO: renamed from: j */
    private Layout.Alignment f18182j;

    /* JADX INFO: renamed from: k */
    private Bitmap f18183k;

    /* JADX INFO: renamed from: l */
    private float f18184l;

    /* JADX INFO: renamed from: m */
    private int f18185m;

    /* JADX INFO: renamed from: n */
    private int f18186n;

    /* JADX INFO: renamed from: o */
    private float f18187o;

    /* JADX INFO: renamed from: p */
    private int f18188p;

    /* JADX INFO: renamed from: q */
    private float f18189q;

    /* JADX INFO: renamed from: r */
    private float f18190r;

    /* JADX INFO: renamed from: s */
    private int f18191s;

    /* JADX INFO: renamed from: t */
    private int f18192t;

    /* JADX INFO: renamed from: u */
    private int f18193u;

    /* JADX INFO: renamed from: v */
    private int f18194v;

    /* JADX INFO: renamed from: w */
    private int f18195w;

    /* JADX INFO: renamed from: x */
    private float f18196x;

    /* JADX INFO: renamed from: y */
    private float f18197y;

    /* JADX INFO: renamed from: z */
    private float f18198z;

    public C3949B(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.f18177e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f18176d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.f18173a = fRound;
        this.f18174b = fRound;
        this.f18175c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f18178f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.f18179g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.f18180h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m19995a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private void m19996c(Canvas canvas) {
        canvas.drawBitmap(this.f18183k, (Rect) null, this.f18172J, this.f18180h);
    }

    /* JADX INFO: renamed from: d */
    private void m19997d(Canvas canvas, boolean z8) {
        if (z8) {
            m19998e(canvas);
            return;
        }
        AbstractC1315o.m5662p(this.f18172J);
        AbstractC1315o.m5662p(this.f18183k);
        m19996c(canvas);
    }

    /* JADX INFO: renamed from: e */
    private void m19998e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.f18167E;
        StaticLayout staticLayout2 = this.f18168F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.f18169G, this.f18170H);
        if (Color.alpha(this.f18193u) > 0) {
            this.f18179g.setColor(this.f18193u);
            canvas2 = canvas;
            canvas2.drawRect(-this.f18171I, 0.0f, staticLayout.getWidth() + this.f18171I, staticLayout.getHeight(), this.f18179g);
        } else {
            canvas2 = canvas;
        }
        int i8 = this.f18195w;
        if (i8 == 1) {
            this.f18178f.setStrokeJoin(Paint.Join.ROUND);
            this.f18178f.setStrokeWidth(this.f18173a);
            this.f18178f.setColor(this.f18194v);
            this.f18178f.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i8 == 2) {
            TextPaint textPaint = this.f18178f;
            float f9 = this.f18174b;
            float f10 = this.f18175c;
            textPaint.setShadowLayer(f9, f10, f10, this.f18194v);
        } else if (i8 == 3 || i8 == 4) {
            boolean z8 = i8 == 3;
            int i9 = z8 ? -1 : this.f18194v;
            int i10 = z8 ? this.f18194v : -1;
            float f11 = this.f18174b / 2.0f;
            this.f18178f.setColor(this.f18191s);
            this.f18178f.setStyle(Paint.Style.FILL);
            float f12 = -f11;
            this.f18178f.setShadowLayer(this.f18174b, f12, f12, i9);
            staticLayout2.draw(canvas2);
            this.f18178f.setShadowLayer(this.f18174b, f11, f11, i10);
        }
        this.f18178f.setColor(this.f18191s);
        this.f18178f.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        this.f18178f.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX INFO: renamed from: f */
    private void m19999f() {
        float f9;
        int i8;
        float f10;
        Bitmap bitmap = this.f18183k;
        int i9 = this.f18165C;
        int i10 = this.f18163A;
        int i11 = this.f18166D;
        int i12 = this.f18164B;
        float f11 = i9 - i10;
        float f12 = i10 + (this.f18187o * f11);
        float f13 = i11 - i12;
        float f14 = i12 + (this.f18184l * f13);
        int iRound = Math.round(f11 * this.f18189q);
        float f15 = this.f18190r;
        int iRound2 = f15 != -3.4028235E38f ? Math.round(f13 * f15) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i13 = this.f18188p;
        if (i13 != 2) {
            if (i13 == 1) {
                f9 = iRound / 2;
            }
            int iRound3 = Math.round(f12);
            i8 = this.f18186n;
            if (i8 == 2) {
                if (i8 == 1) {
                    f10 = iRound2 / 2;
                }
                int iRound4 = Math.round(f14);
                this.f18172J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f10 = iRound2;
            f14 -= f10;
            int iRound5 = Math.round(f14);
            this.f18172J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f9 = iRound;
        f12 -= f9;
        int iRound6 = Math.round(f12);
        i8 = this.f18186n;
        if (i8 == 2) {
            if (i8 == 1) {
                f10 = iRound2 / 2;
            }
            int iRound7 = Math.round(f14);
            this.f18172J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f10 = iRound2;
        f14 -= f10;
        int iRound8 = Math.round(f14);
        this.f18172J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    /* JADX INFO: renamed from: g */
    private void m20000g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.f18181i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.f18181i);
        int i8 = this.f18165C - this.f18163A;
        int i9 = this.f18166D - this.f18164B;
        this.f18178f.setTextSize(this.f18196x);
        int i10 = (int) ((this.f18196x * 0.125f) + 0.5f);
        int i11 = i10 * 2;
        int i12 = i8 - i11;
        float f9 = this.f18189q;
        float f10 = -3.4028235E38f;
        if (f9 != -3.4028235E38f) {
            i12 = (int) (i12 * f9);
        }
        int i13 = i12;
        String str = "SubtitlePainter";
        if (i13 <= 0) {
            AbstractC0172u.m613h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.f18197y > 0.0f) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.f18197y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.f18195w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i14 = 0;
            while (i14 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i14]);
                i14++;
                f10 = f10;
            }
        }
        float f11 = f10;
        if (Color.alpha(this.f18192t) > 0) {
            int i15 = this.f18195w;
            if (i15 == 0 || i15 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f18192t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.f18192t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout.Alignment alignment = this.f18182j;
        if (alignment == null) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        Layout.Alignment alignment2 = alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f18178f, i13, alignment2, this.f18176d, this.f18177e, true);
        this.f18167E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.f18167E.getLineCount();
        int iMax2 = 0;
        int i16 = 0;
        while (i16 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.f18167E.getLineWidth(i16)), iMax2);
            i16++;
            str = str;
        }
        String str2 = str;
        if (this.f18189q == f11 || iMax2 >= i13) {
            i13 = iMax2;
        }
        int i17 = i13 + i11;
        float f12 = this.f18187o;
        if (f12 != f11) {
            int iRound2 = Math.round(i8 * f12);
            int i18 = this.f18163A;
            int i19 = iRound2 + i18;
            int i20 = this.f18188p;
            if (i20 == 1) {
                i19 = ((i19 * 2) - i17) / 2;
            } else if (i20 == 2) {
                i19 -= i17;
            }
            iMax = Math.max(i19, i18);
            iMin = Math.min(i17 + iMax, this.f18165C);
        } else {
            iMax = ((i8 - i17) / 2) + this.f18163A;
            iMin = iMax + i17;
        }
        int i21 = iMin - iMax;
        if (i21 <= 0) {
            AbstractC0172u.m613h(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f13 = this.f18184l;
        if (f13 != f11) {
            if (this.f18185m == 0) {
                iRound = Math.round(i9 * f13) + this.f18164B;
                int i22 = this.f18186n;
                if (i22 == 2) {
                    iRound -= height;
                } else if (i22 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.f18167E.getLineBottom(0) - this.f18167E.getLineTop(0);
                float f14 = this.f18184l;
                if (f14 >= 0.0f) {
                    iRound = Math.round(f14 * lineBottom) + this.f18164B;
                } else {
                    iRound = Math.round((f14 + 1.0f) * lineBottom) + this.f18166D;
                    iRound -= height;
                }
            }
            int i23 = iRound + height;
            int i24 = this.f18166D;
            if (i23 > i24) {
                iRound = i24 - height;
            } else {
                int i25 = this.f18164B;
                if (iRound < i25) {
                    iRound = i25;
                }
            }
        } else {
            iRound = (this.f18166D - height) - ((int) (i9 * this.f18198z));
        }
        this.f18167E = new StaticLayout(spannableStringBuilder, this.f18178f, i21, alignment2, this.f18176d, this.f18177e, true);
        this.f18168F = new StaticLayout(spannableStringBuilder2, this.f18178f, i21, alignment2, this.f18176d, this.f18177e, true);
        this.f18169G = iMax;
        this.f18170H = iRound;
        this.f18171I = i10;
    }

    /* JADX INFO: renamed from: b */
    public void m20001b(C0003a c0003a, C1236a c1236a, float f9, float f10, float f11, Canvas canvas, int i8, int i9, int i10, int i11) {
        int i12;
        boolean z8 = c0003a.f42d == null;
        if (!z8) {
            i12 = -16777216;
        } else if (TextUtils.isEmpty(c0003a.f39a)) {
            return;
        } else {
            i12 = c0003a.f50l ? c0003a.f51m : c1236a.f4954c;
        }
        if (m19995a(this.f18181i, c0003a.f39a) && Objects.equals(this.f18182j, c0003a.f40b) && this.f18183k == c0003a.f42d && this.f18184l == c0003a.f43e && this.f18185m == c0003a.f44f && Integer.valueOf(this.f18186n).equals(Integer.valueOf(c0003a.f45g)) && this.f18187o == c0003a.f46h && Integer.valueOf(this.f18188p).equals(Integer.valueOf(c0003a.f47i)) && this.f18189q == c0003a.f48j && this.f18190r == c0003a.f49k && this.f18191s == c1236a.f4952a && this.f18192t == c1236a.f4953b && this.f18193u == i12 && this.f18195w == c1236a.f4955d && this.f18194v == c1236a.f4956e && Objects.equals(this.f18178f.getTypeface(), c1236a.f4957f) && this.f18196x == f9 && this.f18197y == f10 && this.f18198z == f11 && this.f18163A == i8 && this.f18164B == i9 && this.f18165C == i10 && this.f18166D == i11) {
            m19997d(canvas, z8);
            return;
        }
        this.f18181i = AbstractC3978a.m20242a(c0003a.f39a) ? AbstractC3978a.m20243b(c0003a.f39a) : c0003a.f39a;
        this.f18182j = c0003a.f40b;
        this.f18183k = c0003a.f42d;
        this.f18184l = c0003a.f43e;
        this.f18185m = c0003a.f44f;
        this.f18186n = c0003a.f45g;
        this.f18187o = c0003a.f46h;
        this.f18188p = c0003a.f47i;
        this.f18189q = c0003a.f48j;
        this.f18190r = c0003a.f49k;
        this.f18191s = c1236a.f4952a;
        this.f18192t = c1236a.f4953b;
        this.f18193u = i12;
        this.f18195w = c1236a.f4955d;
        this.f18194v = c1236a.f4956e;
        this.f18178f.setTypeface(c1236a.f4957f);
        this.f18196x = f9;
        this.f18197y = f10;
        this.f18198z = f11;
        this.f18163A = i8;
        this.f18164B = i9;
        this.f18165C = i10;
        this.f18166D = i11;
        if (z8) {
            AbstractC1315o.m5662p(this.f18181i);
            m20000g();
        } else {
            AbstractC1315o.m5662p(this.f18183k);
            m19999f();
        }
        m19997d(canvas, z8);
    }
}
