package p059G4;

import android.graphics.RectF;
import java.util.Arrays;
import p081J.AbstractC1182a;

/* JADX INFO: renamed from: G4.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0713c implements InterfaceC0714d {

    /* JADX INFO: renamed from: a */
    private final float f3006a;

    public C0713c(float f9) {
        this.f3006a = f9;
    }

    /* JADX INFO: renamed from: b */
    private static float m3180b(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // p059G4.InterfaceC0714d
    /* JADX INFO: renamed from: a */
    public float mo3178a(RectF rectF) {
        return AbstractC1182a.m5228a(this.f3006a, 0.0f, m3180b(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0713c) && this.f3006a == ((C0713c) obj).f3006a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3006a)});
    }
}
