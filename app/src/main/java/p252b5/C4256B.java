package p252b5;

import java.io.File;
import java.io.IOException;
import p221Y4.C2969g;
import p313h5.C6276g;

/* JADX INFO: renamed from: b5.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C4256B {

    /* JADX INFO: renamed from: a */
    private final String f19958a;

    /* JADX INFO: renamed from: b */
    private final C6276g f19959b;

    public C4256B(String str, C6276g c6276g) {
        this.f19958a = str;
        this.f19959b = c6276g;
    }

    /* JADX INFO: renamed from: b */
    private File m22364b() {
        return this.f19959b.m31169g(this.f19958a);
    }

    /* JADX INFO: renamed from: a */
    public boolean m22365a() {
        try {
            return m22364b().createNewFile();
        } catch (IOException e9) {
            C2969g.m13753f().m13757e("Error creating marker: " + this.f19958a, e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m22366c() {
        return m22364b().exists();
    }

    /* JADX INFO: renamed from: d */
    public boolean m22367d() {
        return m22364b().delete();
    }
}
