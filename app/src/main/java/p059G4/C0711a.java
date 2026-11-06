package p059G4;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: G4.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C0711a implements InterfaceC0714d {

    /* JADX INFO: renamed from: a */
    private final float f3003a;

    public C0711a(float f9) {
        this.f3003a = f9;
    }

    @Override // p059G4.InterfaceC0714d
    /* JADX INFO: renamed from: a */
    public float mo3178a(RectF rectF) {
        return this.f3003a;
    }

    /* JADX INFO: renamed from: b */
    public float m3179b() {
        return this.f3003a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0711a) && this.f3003a == ((C0711a) obj).f3003a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3003a)});
    }

    public String toString() {
        return m3179b() + "px";
    }
}
