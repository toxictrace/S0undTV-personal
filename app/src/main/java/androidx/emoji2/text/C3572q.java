package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: renamed from: androidx.emoji2.text.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3572q extends AbstractC3565j {

    /* JADX INFO: renamed from: t */
    private static Paint f15533t;

    /* JADX INFO: renamed from: s */
    private TextPaint f15534s;

    public C3572q(C3571p c3571p) {
        super(c3571p);
    }

    /* JADX INFO: renamed from: c */
    private TextPaint m16963c(CharSequence charSequence, int i8, int i9, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i8, i9, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f15534s;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f15534s = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Paint m16964e() {
        if (f15533t == null) {
            TextPaint textPaint = new TextPaint();
            f15533t = textPaint;
            textPaint.setColor(C3561f.m16855c().m16862d());
            f15533t.setStyle(Paint.Style.FILL);
        }
        return f15533t;
    }

    /* JADX INFO: renamed from: d */
    void m16965d(Canvas canvas, TextPaint textPaint, float f9, float f10, float f11, float f12) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f9, f11, f10, f12, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i8, int i9, float f9, int i10, int i11, int i12, Paint paint) {
        TextPaint textPaintM16963c = m16963c(charSequence, i8, i9, paint);
        if (textPaintM16963c != null && textPaintM16963c.bgColor != 0) {
            m16965d(canvas, textPaintM16963c, f9, f9 + m16909b(), i10, i12);
        }
        Paint paint2 = textPaintM16963c;
        if (C3561f.m16855c().m16864j()) {
            canvas.drawRect(f9, i10, f9 + m16909b(), i12, m16964e());
        }
        C3571p c3571pM16908a = m16908a();
        float f10 = i11;
        if (paint2 == null) {
            paint2 = paint;
        }
        c3571pM16908a.m16951a(canvas, f9, f10, paint2);
    }
}
