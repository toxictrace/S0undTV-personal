package p192V2;

import java.io.File;

/* JADX INFO: renamed from: V2.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2597d implements InterfaceC2594a.a {

    /* JADX INFO: renamed from: a */
    private final long f11016a;

    /* JADX INFO: renamed from: b */
    private final a f11017b;

    /* JADX INFO: renamed from: V2.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        File mo12271a();
    }

    public AbstractC2597d(a aVar, long j8) {
        this.f11016a = j8;
        this.f11017b = aVar;
    }

    @Override // p192V2.InterfaceC2594a.a
    public InterfaceC2594a build() {
        File fileMo12271a = this.f11017b.mo12271a();
        if (fileMo12271a == null) {
            return null;
        }
        if (fileMo12271a.isDirectory() || fileMo12271a.mkdirs()) {
            return C2598e.m12272c(fileMo12271a, this.f11016a);
        }
        return null;
    }
}
