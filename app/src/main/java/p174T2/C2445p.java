package p174T2;

import java.security.MessageDigest;
import java.util.Map;
import p156R2.C2256i;
import p156R2.InterfaceC2253f;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: T2.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C2445p implements InterfaceC2253f {

    /* JADX INFO: renamed from: b */
    private final Object f10329b;

    /* JADX INFO: renamed from: c */
    private final int f10330c;

    /* JADX INFO: renamed from: d */
    private final int f10331d;

    /* JADX INFO: renamed from: e */
    private final Class f10332e;

    /* JADX INFO: renamed from: f */
    private final Class f10333f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC2253f f10334g;

    /* JADX INFO: renamed from: h */
    private final Map f10335h;

    /* JADX INFO: renamed from: i */
    private final C2256i f10336i;

    /* JADX INFO: renamed from: j */
    private int f10337j;

    C2445p(Object obj, InterfaceC2253f interfaceC2253f, int i8, int i9, Map map, Class cls, Class cls2, C2256i c2256i) {
        this.f10329b = AbstractC6725k.m32302e(obj);
        this.f10334g = (InterfaceC2253f) AbstractC6725k.m32303f(interfaceC2253f, "Signature must not be null");
        this.f10330c = i8;
        this.f10331d = i9;
        this.f10335h = (Map) AbstractC6725k.m32302e(map);
        this.f10332e = (Class) AbstractC6725k.m32303f(cls, "Resource class must not be null");
        this.f10333f = (Class) AbstractC6725k.m32303f(cls2, "Transcode class must not be null");
        this.f10336i = (C2256i) AbstractC6725k.m32302e(c2256i);
    }

    @Override // p156R2.InterfaceC2253f
    /* JADX INFO: renamed from: b */
    public void mo9456b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // p156R2.InterfaceC2253f
    public boolean equals(Object obj) {
        if (obj instanceof C2445p) {
            C2445p c2445p = (C2445p) obj;
            if (this.f10329b.equals(c2445p.f10329b) && this.f10334g.equals(c2445p.f10334g) && this.f10331d == c2445p.f10331d && this.f10330c == c2445p.f10330c && this.f10335h.equals(c2445p.f10335h) && this.f10332e.equals(c2445p.f10332e) && this.f10333f.equals(c2445p.f10333f) && this.f10336i.equals(c2445p.f10336i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p156R2.InterfaceC2253f
    public int hashCode() {
        if (this.f10337j == 0) {
            int iHashCode = this.f10329b.hashCode();
            this.f10337j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f10334g.hashCode()) * 31) + this.f10330c) * 31) + this.f10331d;
            this.f10337j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f10335h.hashCode();
            this.f10337j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f10332e.hashCode();
            this.f10337j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f10333f.hashCode();
            this.f10337j = iHashCode5;
            this.f10337j = (iHashCode5 * 31) + this.f10336i.hashCode();
        }
        return this.f10337j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f10329b + ", width=" + this.f10330c + ", height=" + this.f10331d + ", resourceClass=" + this.f10332e + ", transcodeClass=" + this.f10333f + ", signature=" + this.f10334g + ", hashCode=" + this.f10337j + ", transformations=" + this.f10335h + ", options=" + this.f10336i + '}';
    }
}
