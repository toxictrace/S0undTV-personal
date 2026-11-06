package p364n1;

import java.util.Arrays;
import java.util.Objects;
import p086J4.AbstractC1315o;
import p319i1.InterfaceC6289a;
import p463y0.C7891z;

/* JADX INFO: renamed from: n1.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6690c extends AbstractC6697j implements InterfaceC6289a {

    /* JADX INFO: renamed from: b */
    public final String f29390b;

    /* JADX INFO: renamed from: c */
    public final int f29391c;

    /* JADX INFO: renamed from: d */
    public final int f29392d;

    /* JADX INFO: renamed from: e */
    private final C7891z f29393e;

    /* JADX INFO: renamed from: f */
    public final long f29394f;

    /* JADX INFO: renamed from: g */
    public final long f29395g;

    /* JADX INFO: renamed from: h */
    private final AbstractC6697j[] f29396h;

    public C6690c(String str, int i8, int i9, long j8, long j9, AbstractC6697j[] abstractC6697jArr) {
        super("CHAP");
        AbstractC1315o.m5650d(i8 <= i9);
        this.f29390b = str;
        this.f29391c = i8;
        this.f29392d = i9;
        String strM32195d = m32195d(abstractC6697jArr);
        this.f29393e = strM32195d != null ? new C7891z(null, strM32195d) : null;
        this.f29394f = j8;
        this.f29395g = j9;
        this.f29396h = abstractC6697jArr;
    }

    /* JADX INFO: renamed from: d */
    private static String m32195d(AbstractC6697j[] abstractC6697jArr) {
        for (AbstractC6697j abstractC6697j : abstractC6697jArr) {
            if (abstractC6697j instanceof C6702o) {
                C6702o c6702o = (C6702o) abstractC6697j;
                if (c6702o.f29415a.equals("TIT2") && !c6702o.f29429d.isEmpty()) {
                    return (String) c6702o.f29429d.get(0);
                }
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6690c.class == obj.getClass()) {
            C6690c c6690c = (C6690c) obj;
            if (this.f29391c == c6690c.f29391c && this.f29392d == c6690c.f29392d && this.f29394f == c6690c.f29394f && this.f29395g == c6690c.f29395g && Objects.equals(this.f29390b, c6690c.f29390b) && Arrays.equals(this.f29396h, c6690c.f29396h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i8 = (((((((527 + this.f29391c) * 31) + this.f29392d) * 31) + ((int) this.f29394f)) * 31) + ((int) this.f29395g)) * 31;
        String str = this.f29390b;
        return i8 + (str != null ? str.hashCode() : 0);
    }
}
