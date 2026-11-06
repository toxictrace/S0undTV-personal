package p093K2;

/* JADX INFO: renamed from: K2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1390d {

    /* JADX INFO: renamed from: a */
    private float f5804a;

    /* JADX INFO: renamed from: b */
    private float f5805b;

    public C1390d(float f9, float f10) {
        this.f5804a = f9;
        this.f5805b = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6333a(float f9, float f10) {
        return this.f5804a == f9 && this.f5805b == f10;
    }

    /* JADX INFO: renamed from: b */
    public float m6334b() {
        return this.f5804a;
    }

    /* JADX INFO: renamed from: c */
    public float m6335c() {
        return this.f5805b;
    }

    /* JADX INFO: renamed from: d */
    public void m6336d(float f9, float f10) {
        this.f5804a = f9;
        this.f5805b = f10;
    }

    public String toString() {
        return m6334b() + "x" + m6335c();
    }

    public C1390d() {
        this(1.0f, 1.0f);
    }
}
