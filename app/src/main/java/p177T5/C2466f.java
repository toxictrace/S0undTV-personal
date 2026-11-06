package p177T5;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p204W5.C2697a;

/* JADX INFO: renamed from: T5.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2466f {

    /* JADX INFO: renamed from: f */
    static final C2466f f10425f = new C2466f(AbstractC2467g.f10431b, 0, 0, 0);

    /* JADX INFO: renamed from: a */
    private final int f10426a;

    /* JADX INFO: renamed from: b */
    private final AbstractC2467g f10427b;

    /* JADX INFO: renamed from: c */
    private final int f10428c;

    /* JADX INFO: renamed from: d */
    private final int f10429d;

    /* JADX INFO: renamed from: e */
    private final int f10430e;

    private C2466f(AbstractC2467g abstractC2467g, int i8, int i9, int i10) {
        this.f10427b = abstractC2467g;
        this.f10426a = i8;
        this.f10428c = i9;
        this.f10429d = i10;
        this.f10430e = m11587c(i9);
    }

    /* JADX INFO: renamed from: c */
    private static int m11587c(int i8) {
        if (i8 > 62) {
            return 21;
        }
        if (i8 > 31) {
            return 20;
        }
        return i8 > 0 ? 10 : 0;
    }

    /* JADX INFO: renamed from: a */
    C2466f m11588a(int i8) {
        int i9;
        AbstractC2467g abstractC2467gM11598a = this.f10427b;
        int i10 = this.f10426a;
        int i11 = this.f10429d;
        if (i10 == 4 || i10 == 2) {
            int i12 = C2464d.f10417d[i10][0];
            int i13 = 65535 & i12;
            int i14 = i12 >> 16;
            abstractC2467gM11598a = abstractC2467gM11598a.m11598a(i13, i14);
            i11 += i14;
            i10 = 0;
        }
        int i15 = this.f10428c;
        if (i15 == 0 || i15 == 31) {
            i9 = 18;
        } else {
            i9 = i15 == 62 ? 9 : 8;
        }
        C2466f c2466f = new C2466f(abstractC2467gM11598a, i10, i15 + 1, i11 + i9);
        return c2466f.f10428c == 2078 ? c2466f.m11590d(i8 + 1) : c2466f;
    }

    /* JADX INFO: renamed from: b */
    C2466f m11589b(int i8) {
        AbstractC2467g abstractC2467gM11598a;
        AbstractC2467g abstractC2467g = m11596j(4, 0).f10427b;
        int length = 3;
        if (i8 < 0) {
            abstractC2467gM11598a = abstractC2467g.m11598a(0, 3);
        } else {
            if (i8 > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i8).getBytes(StandardCharsets.ISO_8859_1);
            AbstractC2467g abstractC2467gM11598a2 = abstractC2467g.m11598a(bytes.length, 3);
            for (byte b9 : bytes) {
                abstractC2467gM11598a2 = abstractC2467gM11598a2.m11598a(b9 - 46, 4);
            }
            length = 3 + (bytes.length * 4);
            abstractC2467gM11598a = abstractC2467gM11598a2;
        }
        return new C2466f(abstractC2467gM11598a, this.f10426a, 0, this.f10429d + length);
    }

    /* JADX INFO: renamed from: d */
    C2466f m11590d(int i8) {
        int i9 = this.f10428c;
        return i9 == 0 ? this : new C2466f(this.f10427b.m11599b(i8 - i9, i9), this.f10426a, 0, this.f10429d);
    }

    /* JADX INFO: renamed from: e */
    int m11591e() {
        return this.f10428c;
    }

    /* JADX INFO: renamed from: f */
    int m11592f() {
        return this.f10429d;
    }

    /* JADX INFO: renamed from: g */
    int m11593g() {
        return this.f10426a;
    }

    /* JADX INFO: renamed from: h */
    boolean m11594h(C2466f c2466f) {
        int i8 = this.f10429d + (C2464d.f10417d[this.f10426a][c2466f.f10426a] >> 16);
        int i9 = this.f10428c;
        int i10 = c2466f.f10428c;
        if (i9 < i10) {
            i8 += c2466f.f10430e - this.f10430e;
        } else if (i9 > i10 && i10 > 0) {
            i8 += 10;
        }
        return i8 <= c2466f.f10429d;
    }

    /* JADX INFO: renamed from: i */
    C2466f m11595i(int i8, int i9) {
        int i10 = this.f10429d;
        AbstractC2467g abstractC2467gM11598a = this.f10427b;
        int i11 = this.f10426a;
        if (i8 != i11) {
            int i12 = C2464d.f10417d[i11][i8];
            int i13 = 65535 & i12;
            int i14 = i12 >> 16;
            abstractC2467gM11598a = abstractC2467gM11598a.m11598a(i13, i14);
            i10 += i14;
        }
        int i15 = i8 == 2 ? 4 : 5;
        return new C2466f(abstractC2467gM11598a.m11598a(i9, i15), i8, 0, i10 + i15);
    }

    /* JADX INFO: renamed from: j */
    C2466f m11596j(int i8, int i9) {
        AbstractC2467g abstractC2467g = this.f10427b;
        int i10 = this.f10426a;
        int i11 = i10 == 2 ? 4 : 5;
        return new C2466f(abstractC2467g.m11598a(C2464d.f10419f[i10][i8], i11).m11598a(i9, 5), this.f10426a, 0, this.f10429d + i11 + 5);
    }

    /* JADX INFO: renamed from: k */
    C2697a m11597k(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC2467g abstractC2467gM11600d = m11590d(bArr.length).f10427b; abstractC2467gM11600d != null; abstractC2467gM11600d = abstractC2467gM11600d.m11600d()) {
            arrayList.add(abstractC2467gM11600d);
        }
        C2697a c2697a = new C2697a();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC2467g) arrayList.get(size)).mo11569c(c2697a, bArr);
        }
        return c2697a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", C2464d.f10416c[this.f10426a], Integer.valueOf(this.f10429d), Integer.valueOf(this.f10428c));
    }
}
