package p424t6;

import android.graphics.Rect;
import java.util.List;
import p415s6.C7266q;

/* JADX INFO: renamed from: t6.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C7369m {

    /* JADX INFO: renamed from: a */
    private C7266q f31898a;

    /* JADX INFO: renamed from: b */
    private int f31899b;

    /* JADX INFO: renamed from: c */
    private boolean f31900c = false;

    /* JADX INFO: renamed from: d */
    private AbstractC7373q f31901d = new C7370n();

    public C7369m(int i8, C7266q c7266q) {
        this.f31899b = i8;
        this.f31898a = c7266q;
    }

    /* JADX INFO: renamed from: a */
    public C7266q m34697a(List list, boolean z8) {
        return this.f31901d.m34704b(list, m34698b(z8));
    }

    /* JADX INFO: renamed from: b */
    public C7266q m34698b(boolean z8) {
        C7266q c7266q = this.f31898a;
        if (c7266q == null) {
            return null;
        }
        return z8 ? c7266q.m34081f() : c7266q;
    }

    /* JADX INFO: renamed from: c */
    public int m34699c() {
        return this.f31899b;
    }

    /* JADX INFO: renamed from: d */
    public Rect m34700d(C7266q c7266q) {
        return this.f31901d.mo34696d(c7266q, this.f31898a);
    }

    /* JADX INFO: renamed from: e */
    public void m34701e(AbstractC7373q abstractC7373q) {
        this.f31901d = abstractC7373q;
    }
}
