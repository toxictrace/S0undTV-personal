package p456x2;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import p084J2.AbstractC1273l;

/* JADX INFO: renamed from: x2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7764a extends Paint {
    public C7764a() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i8) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(AbstractC1273l.m5493c(i8, 0, 255));
        } else {
            setColor((AbstractC1273l.m5493c(i8, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    public C7764a(int i8) {
        super(i8);
    }

    public C7764a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C7764a(int i8, PorterDuff.Mode mode) {
        super(i8);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
