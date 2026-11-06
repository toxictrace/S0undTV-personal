package p117N;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import p126O.AbstractC1765c;

/* JADX INFO: renamed from: N.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1684m implements Spannable {

    /* JADX INFO: renamed from: N.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final TextPaint f7372a;

        /* JADX INFO: renamed from: b */
        private final TextDirectionHeuristic f7373b;

        /* JADX INFO: renamed from: c */
        private final int f7374c;

        /* JADX INFO: renamed from: d */
        private final int f7375d;

        /* JADX INFO: renamed from: e */
        final PrecomputedText.Params f7376e;

        /* JADX INFO: renamed from: N.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class C8045a {

            /* JADX INFO: renamed from: a */
            private final TextPaint f7377a;

            /* JADX INFO: renamed from: c */
            private int f7379c = 1;

            /* JADX INFO: renamed from: d */
            private int f7380d = 1;

            /* JADX INFO: renamed from: b */
            private TextDirectionHeuristic f7378b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C8045a(TextPaint textPaint) {
                this.f7377a = textPaint;
            }

            /* JADX INFO: renamed from: a */
            public a m7983a() {
                return new a(this.f7377a, this.f7378b, this.f7379c, this.f7380d);
            }

            /* JADX INFO: renamed from: b */
            public C8045a m7984b(int i8) {
                this.f7379c = i8;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C8045a m7985c(int i8) {
                this.f7380d = i8;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public C8045a m7986d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f7378b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i8, int i9) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f7376e = AbstractC1674c.m7968a(textPaint).setBreakStrategy(i8).setHyphenationFrequency(i9).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f7376e = null;
            }
            this.f7372a = textPaint;
            this.f7373b = textDirectionHeuristic;
            this.f7374c = i8;
            this.f7375d = i9;
        }

        /* JADX INFO: renamed from: a */
        public boolean m7978a(a aVar) {
            if (this.f7374c != aVar.m7979b() || this.f7375d != aVar.m7980c() || this.f7372a.getTextSize() != aVar.m7982e().getTextSize() || this.f7372a.getTextScaleX() != aVar.m7982e().getTextScaleX() || this.f7372a.getTextSkewX() != aVar.m7982e().getTextSkewX() || this.f7372a.getLetterSpacing() != aVar.m7982e().getLetterSpacing() || !TextUtils.equals(this.f7372a.getFontFeatureSettings(), aVar.m7982e().getFontFeatureSettings()) || this.f7372a.getFlags() != aVar.m7982e().getFlags()) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (!this.f7372a.getTextLocales().equals(aVar.m7982e().getTextLocales())) {
                    return false;
                }
            } else if (!this.f7372a.getTextLocale().equals(aVar.m7982e().getTextLocale())) {
                return false;
            }
            if (this.f7372a.getTypeface() == null) {
                return aVar.m7982e().getTypeface() == null;
            }
            return this.f7372a.getTypeface().equals(aVar.m7982e().getTypeface());
        }

        /* JADX INFO: renamed from: b */
        public int m7979b() {
            return this.f7374c;
        }

        /* JADX INFO: renamed from: c */
        public int m7980c() {
            return this.f7375d;
        }

        /* JADX INFO: renamed from: d */
        public TextDirectionHeuristic m7981d() {
            return this.f7373b;
        }

        /* JADX INFO: renamed from: e */
        public TextPaint m7982e() {
            return this.f7372a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m7978a(aVar) && this.f7373b == aVar.m7981d();
        }

        public int hashCode() {
            return Build.VERSION.SDK_INT >= 24 ? AbstractC1765c.m8431b(Float.valueOf(this.f7372a.getTextSize()), Float.valueOf(this.f7372a.getTextScaleX()), Float.valueOf(this.f7372a.getTextSkewX()), Float.valueOf(this.f7372a.getLetterSpacing()), Integer.valueOf(this.f7372a.getFlags()), this.f7372a.getTextLocales(), this.f7372a.getTypeface(), Boolean.valueOf(this.f7372a.isElegantTextHeight()), this.f7373b, Integer.valueOf(this.f7374c), Integer.valueOf(this.f7375d)) : AbstractC1765c.m8431b(Float.valueOf(this.f7372a.getTextSize()), Float.valueOf(this.f7372a.getTextScaleX()), Float.valueOf(this.f7372a.getTextSkewX()), Float.valueOf(this.f7372a.getLetterSpacing()), Integer.valueOf(this.f7372a.getFlags()), this.f7372a.getTextLocale(), this.f7372a.getTypeface(), Boolean.valueOf(this.f7372a.isElegantTextHeight()), this.f7373b, Integer.valueOf(this.f7374c), Integer.valueOf(this.f7375d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f7372a.getTextSize());
            sb.append(", textScaleX=" + this.f7372a.getTextScaleX());
            sb.append(", textSkewX=" + this.f7372a.getTextSkewX());
            sb.append(", letterSpacing=" + this.f7372a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f7372a.isElegantTextHeight());
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 24) {
                sb.append(", textLocale=" + this.f7372a.getTextLocales());
            } else {
                sb.append(", textLocale=" + this.f7372a.getTextLocale());
            }
            sb.append(", typeface=" + this.f7372a.getTypeface());
            if (i8 >= 26) {
                sb.append(", variationSettings=" + this.f7372a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f7373b);
            sb.append(", breakStrategy=" + this.f7374c);
            sb.append(", hyphenationFrequency=" + this.f7375d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f7372a = params.getTextPaint();
            this.f7373b = params.getTextDirection();
            this.f7374c = params.getBreakStrategy();
            this.f7375d = params.getHyphenationFrequency();
            this.f7376e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
