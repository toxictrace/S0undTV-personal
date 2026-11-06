package p410s1;

import java.util.Objects;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: s1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7187h implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final float f31294a;

    /* JADX INFO: renamed from: b */
    public a f31295b;

    /* JADX INFO: renamed from: c */
    public a f31296c;

    /* JADX INFO: renamed from: s1.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f31297a;

        /* JADX INFO: renamed from: b */
        public final int f31298b;

        /* JADX INFO: renamed from: c */
        public final float f31299c;

        private a(int i8, int i9, float f9) {
            this.f31297a = i8;
            this.f31298b = i9;
            this.f31299c = f9;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static a m33939b(int i8) {
            int i9 = (i8 >> 13) & 7;
            if (i9 == 0) {
                return null;
            }
            return new a(i9, (i8 >> 10) & 7, ((i8 & 511) * ((i8 & 512) != 0 ? -1 : 1)) / 10.0f);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f31297a == aVar.f31297a && this.f31298b == aVar.f31298b && Float.compare(this.f31299c, aVar.f31299c) == 0;
        }

        public int hashCode() {
            return (((this.f31297a * 31) + this.f31298b) * 31) + Float.floatToIntBits(this.f31299c);
        }

        public String toString() {
            return "GainField{name=" + this.f31297a + ", originator=" + this.f31298b + ", gain=" + this.f31299c + '}';
        }
    }

    private C7187h(float f9, a aVar, a aVar2) {
        this.f31294a = f9;
        this.f31295b = aVar;
        this.f31296c = aVar2;
    }

    /* JADX INFO: renamed from: d */
    public static C7187h m33937d(float f9, int i8, int i9) {
        a aVarM33939b = a.m33939b(i8);
        a aVarM33939b2 = a.m33939b(i9);
        if (f9 <= 0.0f && aVarM33939b == null && aVarM33939b2 == null) {
            return null;
        }
        return new C7187h(f9, aVarM33939b, aVarM33939b2);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo864b(C7845C.b bVar) {
        AbstractC7846D.m36738c(this, bVar);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C7187h)) {
            return false;
        }
        C7187h c7187h = (C7187h) obj;
        return Float.compare(this.f31294a, c7187h.f31294a) == 0 && Objects.equals(this.f31295b, c7187h.f31295b) && Objects.equals(this.f31296c, c7187h.f31296c);
    }

    public int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.f31294a) * 31;
        a aVar = this.f31295b;
        int iHashCode = (iFloatToIntBits + (aVar != null ? aVar.hashCode() : 0)) * 31;
        a aVar2 = this.f31296c;
        return iHashCode + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f31294a + ", field 1=" + this.f31295b + ", field 2=" + this.f31296c;
    }
}
