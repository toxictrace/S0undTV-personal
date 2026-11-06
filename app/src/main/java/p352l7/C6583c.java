package p352l7;

import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: l7.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6583c extends C6581a {

    /* JADX INFO: renamed from: r */
    public static final a f28905r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final C6583c f28906s = new C6583c(1, 0);

    /* JADX INFO: renamed from: l7.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6583c m32086a() {
            return C6583c.f28906s;
        }

        private a() {
        }
    }

    public C6583c(int i8, int i9) {
        super(i8, i9, 1);
    }

    @Override // p352l7.C6581a
    public boolean equals(Object obj) {
        if (!(obj instanceof C6583c)) {
            return false;
        }
        if (isEmpty() && ((C6583c) obj).isEmpty()) {
            return true;
        }
        C6583c c6583c = (C6583c) obj;
        return m32078b() == c6583c.m32078b() && m32079d() == c6583c.m32079d();
    }

    @Override // p352l7.C6581a
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (m32078b() * 31) + m32079d();
    }

    @Override // p352l7.C6581a
    public boolean isEmpty() {
        return m32078b() > m32079d();
    }

    /* JADX INFO: renamed from: m */
    public Integer m32084m() {
        return Integer.valueOf(m32079d());
    }

    /* JADX INFO: renamed from: n */
    public Integer m32085n() {
        return Integer.valueOf(m32078b());
    }

    @Override // p352l7.C6581a
    public String toString() {
        return m32078b() + ".." + m32079d();
    }
}
