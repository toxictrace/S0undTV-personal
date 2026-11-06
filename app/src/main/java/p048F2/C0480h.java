package p048F2;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C4414o;
import p084J2.C1265d;
import p093K2.C1389c;
import p447w2.InterfaceC7714y;
import p456x2.C7764a;
import p474z2.AbstractC7977a;
import p474z2.C7996t;

/* JADX INFO: renamed from: F2.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0480h extends AbstractC0474b {

    /* JADX INFO: renamed from: E */
    private final RectF f2022E;

    /* JADX INFO: renamed from: F */
    private final Paint f2023F;

    /* JADX INFO: renamed from: G */
    private final float[] f2024G;

    /* JADX INFO: renamed from: H */
    private final Path f2025H;

    /* JADX INFO: renamed from: I */
    private final C0477e f2026I;

    /* JADX INFO: renamed from: J */
    private AbstractC7977a f2027J;

    /* JADX INFO: renamed from: K */
    private AbstractC7977a f2028K;

    C0480h(C4414o c4414o, C0477e c0477e) {
        super(c4414o, c0477e);
        this.f2022E = new RectF();
        C7764a c7764a = new C7764a();
        this.f2023F = c7764a;
        this.f2024G = new float[8];
        this.f2025H = new Path();
        this.f2026I = c0477e;
        c7764a.setAlpha(0);
        c7764a.setStyle(Paint.Style.FILL);
        c7764a.setColor(c0477e.m2303p());
    }

    @Override // p048F2.AbstractC0474b, p465y2.InterfaceC7897e
    /* JADX INFO: renamed from: f */
    public void mo2279f(RectF rectF, Matrix matrix, boolean z8) {
        super.mo2279f(rectF, matrix, z8);
        this.f2022E.set(0.0f, 0.0f, this.f2026I.m2305r(), this.f2026I.m2304q());
        this.f1944o.mapRect(this.f2022E);
        rectF.set(this.f2022E);
    }

    @Override // p048F2.AbstractC0474b, p021C2.InterfaceC0255f
    /* JADX INFO: renamed from: j */
    public void mo1089j(Object obj, C1389c c1389c) {
        super.mo1089j(obj, c1389c);
        if (obj == InterfaceC7714y.f33105N) {
            if (c1389c == null) {
                this.f2027J = null;
                return;
            } else {
                this.f2027J = new C7996t(c1389c);
                return;
            }
        }
        if (obj == InterfaceC7714y.f33111a) {
            if (c1389c != null) {
                this.f2028K = new C7996t(c1389c);
            } else {
                this.f2028K = null;
                this.f2023F.setColor(this.f2026I.m2303p());
            }
        }
    }

    @Override // p048F2.AbstractC0474b
    /* JADX INFO: renamed from: v */
    public void mo2281v(Canvas canvas, Matrix matrix, int i8, C1265d c1265d) {
        int iAlpha = Color.alpha(this.f2026I.m2303p());
        if (iAlpha == 0) {
            return;
        }
        AbstractC7977a abstractC7977a = this.f2028K;
        Integer num = abstractC7977a == null ? null : (Integer) abstractC7977a.mo37430h();
        if (num != null) {
            this.f2023F.setColor(num.intValue());
        } else {
            this.f2023F.setColor(this.f2026I.m2303p());
        }
        int iIntValue = (int) ((i8 / 255.0f) * (((iAlpha / 255.0f) * (this.f1953x.m37489k() == null ? 100 : ((Integer) this.f1953x.m37489k().mo37430h()).intValue())) / 100.0f) * 255.0f);
        this.f2023F.setAlpha(iIntValue);
        if (c1265d != null) {
            c1265d.m5441b(this.f2023F);
        } else {
            this.f2023F.clearShadowLayer();
        }
        AbstractC7977a abstractC7977a2 = this.f2027J;
        if (abstractC7977a2 != null) {
            this.f2023F.setColorFilter((ColorFilter) abstractC7977a2.mo37430h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f2024G;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f2026I.m2305r();
            float[] fArr2 = this.f2024G;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f2026I.m2305r();
            this.f2024G[5] = this.f2026I.m2304q();
            float[] fArr3 = this.f2024G;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f2026I.m2304q();
            matrix.mapPoints(this.f2024G);
            this.f2025H.reset();
            Path path = this.f2025H;
            float[] fArr4 = this.f2024G;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f2025H;
            float[] fArr5 = this.f2024G;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f2025H;
            float[] fArr6 = this.f2024G;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f2025H;
            float[] fArr7 = this.f2024G;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f2025H;
            float[] fArr8 = this.f2024G;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f2025H.close();
            canvas.drawPath(this.f2025H, this.f2023F);
        }
    }
}
