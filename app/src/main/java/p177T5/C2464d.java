package p177T5;

import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import p204W5.C2697a;
import p204W5.EnumC2700d;

/* JADX INFO: renamed from: T5.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2464d {

    /* JADX INFO: renamed from: c */
    static final String[] f10416c = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* JADX INFO: renamed from: d */
    static final int[][] f10417d = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* JADX INFO: renamed from: e */
    private static final int[][] f10418e;

    /* JADX INFO: renamed from: f */
    static final int[][] f10419f;

    /* JADX INFO: renamed from: a */
    private final byte[] f10420a;

    /* JADX INFO: renamed from: b */
    private final Charset f10421b;

    /* JADX INFO: renamed from: T5.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C2466f c2466f, C2466f c2466f2) {
            return c2466f.m11592f() - c2466f2.m11592f();
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f10418e = iArr;
        iArr[0][32] = 1;
        for (int i8 = 65; i8 <= 90; i8++) {
            f10418e[0][i8] = i8 - 63;
        }
        f10418e[1][32] = 1;
        for (int i9 = 97; i9 <= 122; i9++) {
            f10418e[1][i9] = i9 - 95;
        }
        f10418e[2][32] = 1;
        for (int i10 = 48; i10 <= 57; i10++) {
            f10418e[2][i10] = i10 - 46;
        }
        int[] iArr2 = f10418e[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i11 = 0; i11 < 28; i11++) {
            f10418e[3][iArr3[i11]] = i11;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i12 = 0; i12 < 31; i12++) {
            int i13 = iArr4[i12];
            if (i13 > 0) {
                f10418e[4][i13] = i12;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f10419f = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f10419f;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    public C2464d(byte[] bArr, Charset charset) {
        this.f10420a = bArr;
        this.f10421b = charset;
    }

    /* JADX INFO: renamed from: b */
    private static Collection m11580b(Iterable iterable) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            C2466f c2466f = (C2466f) it.next();
            Iterator it2 = linkedList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    linkedList.addFirst(c2466f);
                    break;
                }
                C2466f c2466f2 = (C2466f) it2.next();
                if (c2466f2.m11594h(c2466f)) {
                    break;
                }
                if (c2466f.m11594h(c2466f2)) {
                    it2.remove();
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: c */
    private void m11581c(C2466f c2466f, int i8, Collection collection) {
        char c9 = (char) (this.f10420a[i8] & 255);
        boolean z8 = f10418e[c2466f.m11593g()][c9] > 0;
        C2466f c2466fM11590d = null;
        for (int i9 = 0; i9 <= 4; i9++) {
            int i10 = f10418e[i9][c9];
            if (i10 > 0) {
                if (c2466fM11590d == null) {
                    c2466fM11590d = c2466f.m11590d(i8);
                }
                if (!z8 || i9 == c2466f.m11593g() || i9 == 2) {
                    collection.add(c2466fM11590d.m11595i(i9, i10));
                }
                if (!z8 && f10419f[c2466f.m11593g()][i9] >= 0) {
                    collection.add(c2466fM11590d.m11596j(i9, i10));
                }
            }
        }
        if (c2466f.m11591e() > 0 || f10418e[c2466f.m11593g()][c9] == 0) {
            collection.add(c2466f.m11588a(i8));
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m11582d(C2466f c2466f, int i8, int i9, Collection collection) {
        C2466f c2466fM11590d = c2466f.m11590d(i8);
        collection.add(c2466fM11590d.m11595i(4, i9));
        if (c2466f.m11593g() != 4) {
            collection.add(c2466fM11590d.m11596j(4, i9));
        }
        if (i9 == 3 || i9 == 4) {
            collection.add(c2466fM11590d.m11595i(2, 16 - i9).m11595i(2, 1));
        }
        if (c2466f.m11591e() > 0) {
            collection.add(c2466f.m11588a(i8).m11588a(i8 + 1));
        }
    }

    /* JADX INFO: renamed from: e */
    private Collection m11583e(Iterable iterable, int i8) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m11581c((C2466f) it.next(), i8, linkedList);
        }
        return m11580b(linkedList);
    }

    /* JADX INFO: renamed from: f */
    private static Collection m11584f(Iterable iterable, int i8, int i9) {
        LinkedList linkedList = new LinkedList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            m11582d((C2466f) it.next(), i8, i9, linkedList);
        }
        return m11580b(linkedList);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX INFO: renamed from: a */
    public C2697a m11585a() {
        int i8;
        C2466f c2466fM11589b = C2466f.f10425f;
        Charset charset = this.f10421b;
        if (charset != null) {
            EnumC2700d enumC2700dM12719f = EnumC2700d.m12719f(charset);
            if (enumC2700dM12719f == null) {
                throw new IllegalArgumentException("No ECI code for character set " + this.f10421b);
            }
            c2466fM11589b = c2466fM11589b.m11589b(enumC2700dM12719f.m12723m());
        }
        Collection collectionSingletonList = Collections.singletonList(c2466fM11589b);
        int i9 = 0;
        while (true) {
            byte[] bArr = this.f10420a;
            if (i9 >= bArr.length) {
                return ((C2466f) Collections.min(collectionSingletonList, new a())).m11597k(this.f10420a);
            }
            int i10 = i9 + 1;
            byte b9 = i10 < bArr.length ? bArr[i10] : (byte) 0;
            byte b10 = bArr[i9];
            if (b10 != 13) {
                if (b10 != 44) {
                    if (b10 != 46) {
                        if (b10 == 58 && b9 == 32) {
                            i8 = 5;
                        } else {
                            i8 = 0;
                        }
                    } else if (b9 == 32) {
                        i8 = 3;
                    } else {
                        i8 = 0;
                    }
                } else if (b9 == 32) {
                    i8 = 4;
                } else {
                    i8 = 0;
                }
            } else if (b9 == 10) {
                i8 = 2;
            } else {
                i8 = 0;
            }
            if (i8 > 0) {
                collectionSingletonList = m11584f(collectionSingletonList, i9, i8);
                i9 = i10;
            } else {
                collectionSingletonList = m11583e(collectionSingletonList, i9);
            }
            i9++;
        }
    }
}
