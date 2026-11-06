package p223Y6;

import java.io.Serializable;
import p169S6.AbstractC2358d;
import p169S6.AbstractC2364j;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: Y6.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C2982c extends AbstractC2358d implements InterfaceC2980a, Serializable {

    /* JADX INFO: renamed from: o */
    private final Enum[] f12468o;

    public C2982c(Enum[] enumArr) {
        AbstractC6232n.m31003e(enumArr, "entries");
        this.f12468o = enumArr;
    }

    @Override // p169S6.AbstractC2356b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m13800f((Enum) obj);
        }
        return false;
    }

    @Override // p169S6.AbstractC2356b
    /* JADX INFO: renamed from: d */
    public int mo10946d() {
        return this.f12468o.length;
    }

    /* JADX INFO: renamed from: f */
    public boolean m13800f(Enum r8) {
        AbstractC6232n.m31003e(r8, "element");
        return ((Enum) AbstractC2364j.m11005E(this.f12468o, r8.ordinal())) == r8;
    }

    @Override // p169S6.AbstractC2358d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return m13802m((Enum) obj);
        }
        return -1;
    }

    @Override // p169S6.AbstractC2358d, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Enum get(int i8) {
        AbstractC2358d.f9757n.m10952b(i8, this.f12468o.length);
        return this.f12468o[i8];
    }

    @Override // p169S6.AbstractC2358d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m13803n((Enum) obj);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public int m13802m(Enum r8) {
        AbstractC6232n.m31003e(r8, "element");
        int iOrdinal = r8.ordinal();
        if (((Enum) AbstractC2364j.m11005E(this.f12468o, iOrdinal)) == r8) {
            return iOrdinal;
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    public int m13803n(Enum r8) {
        AbstractC6232n.m31003e(r8, "element");
        return m13802m(r8);
    }
}
