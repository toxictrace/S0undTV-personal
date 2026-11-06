package p461x7;

import p398q7.AbstractC6993K;
import p443v7.AbstractC7642m;

/* JADX INFO: renamed from: x7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7817c extends AbstractC7820f {

    /* JADX INFO: renamed from: v */
    public static final C7817c f34064v = new C7817c();

    private C7817c() {
        super(AbstractC7824j.f34076c, AbstractC7824j.f34077d, AbstractC7824j.f34078e, AbstractC7824j.f34074a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p398q7.AbstractC6993K
    /* JADX INFO: renamed from: h1 */
    public AbstractC6993K mo33185h1(int i8, String str) {
        AbstractC7642m.m35271a(i8);
        return i8 >= AbstractC7824j.f34076c ? AbstractC7642m.m35272b(this, str) : super.mo33185h1(i8, str);
    }

    @Override // p398q7.AbstractC6993K
    public String toString() {
        return "Dispatchers.Default";
    }
}
