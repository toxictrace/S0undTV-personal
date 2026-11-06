package p169S6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6221c;
import p305g7.AbstractC6232n;
import p352l7.C6583c;
import p379o7.AbstractC6817n;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: S6.n */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2368n extends AbstractC2367m {

    /* JADX INFO: renamed from: S6.n$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Iterable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Object[] f9771n;

        public a(Object[] objArr) {
            this.f9771n = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return AbstractC6221c.m30975a(this.f9771n);
        }
    }

    /* JADX INFO: renamed from: A */
    public static List m11001A(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        return (List) m11002B(objArr, new ArrayList());
    }

    /* JADX INFO: renamed from: B */
    public static final Collection m11002B(Object[] objArr, Collection collection) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    /* JADX INFO: renamed from: C */
    public static int m11003C(long[] jArr) {
        AbstractC6232n.m31003e(jArr, "<this>");
        return jArr.length - 1;
    }

    /* JADX INFO: renamed from: D */
    public static int m11004D(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        return objArr.length - 1;
    }

    /* JADX INFO: renamed from: E */
    public static Object m11005E(Object[] objArr, int i8) {
        AbstractC6232n.m31003e(objArr, "<this>");
        if (i8 < 0 || i8 >= objArr.length) {
            return null;
        }
        return objArr[i8];
    }

    /* JADX INFO: renamed from: F */
    public static final int m11006F(int[] iArr, int i8) {
        AbstractC6232n.m31003e(iArr, "<this>");
        int length = iArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            if (i8 == iArr[i9]) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: G */
    public static final int m11007G(Object[] objArr, Object obj) {
        AbstractC6232n.m31003e(objArr, "<this>");
        int i8 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i8 < length) {
                if (objArr[i8] == null) {
                    return i8;
                }
                i8++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i8 < length2) {
            if (AbstractC6232n.m30999a(obj, objArr[i8])) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: H */
    public static final Appendable m11008H(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) throws IOException {
        AbstractC6232n.m31003e(bArr, "<this>");
        AbstractC6232n.m31003e(appendable, "buffer");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i9 = 0;
        for (byte b9 : bArr) {
            i9++;
            if (i9 > 1) {
                appendable.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            }
            if (interfaceC6123l != null) {
                appendable.append((CharSequence) interfaceC6123l.mo103a(Byte.valueOf(b9)));
            } else {
                appendable.append(String.valueOf((int) b9));
            }
        }
        if (i8 >= 0 && i9 > i8) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: I */
    public static final Appendable m11009I(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) throws IOException {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(appendable, "buffer");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i9 = 0;
        for (Object obj : objArr) {
            i9++;
            if (i9 > 1) {
                appendable.append(charSequence);
            }
            if (i8 >= 0 && i9 > i8) {
                break;
            }
            AbstractC6817n.m32598a(appendable, obj, interfaceC6123l);
        }
        if (i8 >= 0 && i9 > i8) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: J */
    public static final String m11010J(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(bArr, "<this>");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        return ((StringBuilder) m11008H(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, interfaceC6123l)).toString();
    }

    /* JADX INFO: renamed from: K */
    public static final String m11011K(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(charSequence, "separator");
        AbstractC6232n.m31003e(charSequence2, "prefix");
        AbstractC6232n.m31003e(charSequence3, "postfix");
        AbstractC6232n.m31003e(charSequence4, "truncated");
        return ((StringBuilder) m11009I(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i8, charSequence4, interfaceC6123l)).toString();
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ String m11012L(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i9 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i9 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i9 & 8) != 0) {
            i8 = -1;
        }
        if ((i9 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i9 & 32) != 0) {
            interfaceC6123l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC6123l interfaceC6123l2 = interfaceC6123l;
        return m11010J(bArr, charSequence, charSequence2, charSequence3, i8, charSequence5, interfaceC6123l2);
    }

    /* JADX INFO: renamed from: M */
    public static /* synthetic */ String m11013M(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i8, CharSequence charSequence4, InterfaceC6123l interfaceC6123l, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i9 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i9 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i9 & 8) != 0) {
            i8 = -1;
        }
        if ((i9 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i9 & 32) != 0) {
            interfaceC6123l = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC6123l interfaceC6123l2 = interfaceC6123l;
        return m11011K(objArr, charSequence, charSequence2, charSequence3, i8, charSequence5, interfaceC6123l2);
    }

    /* JADX INFO: renamed from: N */
    public static char m11014N(char[] cArr) {
        AbstractC6232n.m31003e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    /* JADX INFO: renamed from: O */
    public static Object m11015O(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    public static byte[] m11016P(byte[] bArr, C6583c c6583c) {
        AbstractC6232n.m31003e(bArr, "<this>");
        AbstractC6232n.m31003e(c6583c, "indices");
        return c6583c.isEmpty() ? new byte[0] : AbstractC2367m.m10990m(bArr, c6583c.m32085n().intValue(), c6583c.m32084m().intValue() + 1);
    }

    /* JADX INFO: renamed from: Q */
    public static final Object[] m11017Q(Object[] objArr, Comparator comparator) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(comparator, "comparator");
        if (objArr.length == 0) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC6232n.m31002d(objArrCopyOf, "copyOf(...)");
        AbstractC2367m.m11000w(objArrCopyOf, comparator);
        return objArrCopyOf;
    }

    /* JADX INFO: renamed from: R */
    public static List m11018R(Object[] objArr, Comparator comparator) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(comparator, "comparator");
        return AbstractC2367m.m10982e(m11017Q(objArr, comparator));
    }

    /* JADX INFO: renamed from: S */
    public static final Collection m11019S(Object[] objArr, Collection collection) {
        AbstractC6232n.m31003e(objArr, "<this>");
        AbstractC6232n.m31003e(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    /* JADX INFO: renamed from: T */
    public static List m11020T(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? m11021U(objArr) : AbstractC2371q.m11030d(objArr[0]);
        }
        return AbstractC2372r.m11036j();
    }

    /* JADX INFO: renamed from: U */
    public static List m11021U(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        return new ArrayList(AbstractC2372r.m11033g(objArr, false, 1, null));
    }

    /* JADX INFO: renamed from: V */
    public static Set m11022V(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) m11019S(objArr, new LinkedHashSet(AbstractC2347I.m10920e(objArr.length))) : AbstractC2352N.m10939c(objArr[0]);
        }
        return AbstractC2353O.m10940d();
    }

    /* JADX INFO: renamed from: x */
    public static Iterable m11023x(Object[] objArr) {
        AbstractC6232n.m31003e(objArr, "<this>");
        return objArr.length == 0 ? AbstractC2372r.m11036j() : new a(objArr);
    }

    /* JADX INFO: renamed from: y */
    public static boolean m11024y(int[] iArr, int i8) {
        AbstractC6232n.m31003e(iArr, "<this>");
        return m11006F(iArr, i8) >= 0;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m11025z(Object[] objArr, Object obj) {
        AbstractC6232n.m31003e(objArr, "<this>");
        return m11007G(objArr, obj) >= 0;
    }
}
