package p059G4;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: G4.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0720j implements InterfaceC0714d {

    /* JADX INFO: renamed from: a */
    private final float f3068a;

    public C0720j(float f9) {
        this.f3068a = f9;
    }

    /* JADX INFO: renamed from: b */
    private static float m3271b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // p059G4.InterfaceC0714d
    /* JADX INFO: renamed from: a */
    public float mo3178a(RectF rectF) {
        return this.f3068a * m3271b(rectF);
    }

    /* JADX INFO: renamed from: c */
    public float m3272c() {
        return this.f3068a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0720j) && this.f3068a == ((C0720j) obj).f3068a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3068a)});
    }

    public String toString() {
        return ((int) (m3272c() * 100.0f)) + "%";
    }
}
