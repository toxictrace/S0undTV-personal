package p141P5;

import p204W5.C2697a;
import p204W5.C2698b;

/* JADX INFO: renamed from: P5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1976c {

    /* JADX INFO: renamed from: a */
    private final AbstractC1975b f8428a;

    /* JADX INFO: renamed from: b */
    private C2698b f8429b;

    public C1976c(AbstractC1975b abstractC1975b) {
        if (abstractC1975b == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f8428a = abstractC1975b;
    }

    /* JADX INFO: renamed from: a */
    public C2698b m9411a() {
        if (this.f8429b == null) {
            this.f8429b = this.f8428a.mo9406b();
        }
        return this.f8429b;
    }

    /* JADX INFO: renamed from: b */
    public C2697a m9412b(int i8, C2697a c2697a) {
        return this.f8428a.mo9407c(i8, c2697a);
    }

    /* JADX INFO: renamed from: c */
    public int m9413c() {
        return this.f8428a.m9408d();
    }

    /* JADX INFO: renamed from: d */
    public int m9414d() {
        return this.f8428a.m9410f();
    }

    /* JADX INFO: renamed from: e */
    public boolean m9415e() {
        return this.f8428a.m9409e().mo9426f();
    }

    /* JADX INFO: renamed from: f */
    public C1976c m9416f() {
        return new C1976c(this.f8428a.mo9405a(this.f8428a.m9409e().mo9427g()));
    }

    public String toString() {
        try {
            return m9411a().toString();
        } catch (C1986m unused) {
            return "";
        }
    }
}
