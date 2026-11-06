package p179T7;

import p276d8.C5926h;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: T7.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2480d {

    /* JADX INFO: renamed from: d */
    public static final a f10499d = new a(null);

    /* JADX INFO: renamed from: e */
    public static final C5926h f10500e;

    /* JADX INFO: renamed from: f */
    public static final C5926h f10501f;

    /* JADX INFO: renamed from: g */
    public static final C5926h f10502g;

    /* JADX INFO: renamed from: h */
    public static final C5926h f10503h;

    /* JADX INFO: renamed from: i */
    public static final C5926h f10504i;

    /* JADX INFO: renamed from: j */
    public static final C5926h f10505j;

    /* JADX INFO: renamed from: a */
    public final C5926h f10506a;

    /* JADX INFO: renamed from: b */
    public final C5926h f10507b;

    /* JADX INFO: renamed from: c */
    public final int f10508c;

    /* JADX INFO: renamed from: T7.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    static {
        C5926h.a aVar = C5926h.f26436q;
        f10500e = aVar.m29798d(":");
        f10501f = aVar.m29798d(":status");
        f10502g = aVar.m29798d(":method");
        f10503h = aVar.m29798d(":path");
        f10504i = aVar.m29798d(":scheme");
        f10505j = aVar.m29798d(":authority");
    }

    public C2480d(C5926h c5926h, C5926h c5926h2) {
        AbstractC6232n.m31003e(c5926h, "name");
        AbstractC6232n.m31003e(c5926h2, "value");
        this.f10506a = c5926h;
        this.f10507b = c5926h2;
        this.f10508c = c5926h.size() + 32 + c5926h2.size();
    }

    /* JADX INFO: renamed from: a */
    public final C5926h m11716a() {
        return this.f10506a;
    }

    /* JADX INFO: renamed from: b */
    public final C5926h m11717b() {
        return this.f10507b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2480d)) {
            return false;
        }
        C2480d c2480d = (C2480d) obj;
        return AbstractC6232n.m30999a(this.f10506a, c2480d.f10506a) && AbstractC6232n.m30999a(this.f10507b, c2480d.f10507b);
    }

    public int hashCode() {
        return (this.f10506a.hashCode() * 31) + this.f10507b.hashCode();
    }

    public String toString() {
        return this.f10506a.m29785O() + ": " + this.f10507b.m29785O();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2480d(String str, String str2) {
        AbstractC6232n.m31003e(str, "name");
        AbstractC6232n.m31003e(str2, "value");
        C5926h.a aVar = C5926h.f26436q;
        this(aVar.m29798d(str), aVar.m29798d(str2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2480d(C5926h c5926h, String str) {
        this(c5926h, C5926h.f26436q.m29798d(str));
        AbstractC6232n.m31003e(c5926h, "name");
        AbstractC6232n.m31003e(str, "value");
    }
}
