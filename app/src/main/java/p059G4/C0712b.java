package p059G4;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: G4.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0712b implements InterfaceC0714d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0714d f3004a;

    /* JADX INFO: renamed from: b */
    private final float f3005b;

    public C0712b(float f9, InterfaceC0714d interfaceC0714d) {
        while (interfaceC0714d instanceof C0712b) {
            interfaceC0714d = ((C0712b) interfaceC0714d).f3004a;
            f9 += ((C0712b) interfaceC0714d).f3005b;
        }
        this.f3004a = interfaceC0714d;
        this.f3005b = f9;
    }

    @Override // p059G4.InterfaceC0714d
    /* JADX INFO: renamed from: a */
    public float mo3178a(RectF rectF) {
        return Math.max(0.0f, this.f3004a.mo3178a(rectF) + this.f3005b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0712b)) {
            return false;
        }
        C0712b c0712b = (C0712b) obj;
        return this.f3004a.equals(c0712b.f3004a) && this.f3005b == c0712b.f3005b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f3004a, Float.valueOf(this.f3005b)});
    }
}
