package p059G4;

/* JADX INFO: renamed from: G4.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C0716f extends AbstractC0715e {

    /* JADX INFO: renamed from: a */
    float f3007a = -1.0f;

    @Override // p059G4.AbstractC0715e
    /* JADX INFO: renamed from: a */
    public void mo3181a(C0725o c0725o, float f9, float f10, float f11) {
        float f12 = f11 * f10;
        c0725o.m3373o(0.0f, f12, 180.0f, 180.0f - f9);
        double d9 = f12;
        c0725o.m3371m((float) (Math.sin(Math.toRadians(f9)) * d9), (float) (Math.sin(Math.toRadians(90.0f - f9)) * d9));
    }
}
