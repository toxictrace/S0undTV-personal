package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3524f implements Iterable, Serializable {

    /* JADX INFO: renamed from: o */
    public static final AbstractC3524f f15200o = new i(AbstractC3546u.f15416d);

    /* JADX INFO: renamed from: p */
    private static final f f15201p;

    /* JADX INFO: renamed from: q */
    private static final Comparator f15202q;

    /* JADX INFO: renamed from: n */
    private int f15203n = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends c {

        /* JADX INFO: renamed from: n */
        private int f15204n = 0;

        /* JADX INFO: renamed from: o */
        private final int f15205o;

        a() {
            this.f15205o = AbstractC3524f.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.g
        /* JADX INFO: renamed from: b */
        public byte mo16312b() {
            int i8 = this.f15204n;
            if (i8 >= this.f15205o) {
                throw new NoSuchElementException();
            }
            this.f15204n = i8 + 1;
            return AbstractC3524f.this.mo16306r(i8);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15204n < this.f15205o;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(AbstractC3524f abstractC3524f, AbstractC3524f abstractC3524f2) {
            g gVarM16307u = abstractC3524f.m16307u();
            g gVarM16307u2 = abstractC3524f2.m16307u();
            while (gVarM16307u.hasNext() && gVarM16307u2.hasNext()) {
                int iCompareTo = Integer.valueOf(AbstractC3524f.m16302z(gVarM16307u.mo16312b())).compareTo(Integer.valueOf(AbstractC3524f.m16302z(gVarM16307u2.mo16312b())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(abstractC3524f.size()).compareTo(Integer.valueOf(abstractC3524f2.size()));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(mo16312b());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class d implements f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.f
        /* JADX INFO: renamed from: a */
        public byte[] mo16315a(byte[] bArr, int i8, int i9) {
            return Arrays.copyOfRange(bArr, i8, i9 + i8);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e extends i {

        /* JADX INFO: renamed from: s */
        private final int f15207s;

        /* JADX INFO: renamed from: t */
        private final int f15208t;

        e(byte[] bArr, int i8, int i9) {
            super(bArr);
            AbstractC3524f.m16298f(i8, i8 + i9, bArr.length);
            this.f15207s = i8;
            this.f15208t = i9;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.i
        /* JADX INFO: renamed from: F */
        protected int mo16316F() {
            return this.f15207s;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.i, androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: d */
        public byte mo16304d(int i8) {
            AbstractC3524f.m16297e(i8, size());
            return this.f15209r[this.f15207s + i8];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.i, androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: o */
        protected void mo16305o(byte[] bArr, int i8, int i9, int i10) {
            System.arraycopy(this.f15209r, mo16316F() + i8, bArr, i9, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.i, androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: r */
        byte mo16306r(int i8) {
            return this.f15209r[this.f15207s + i8];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.i, androidx.datastore.preferences.protobuf.AbstractC3524f
        public int size() {
            return this.f15208t;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface f {
        /* JADX INFO: renamed from: a */
        byte[] mo16315a(byte[] bArr, int i8, int i9);
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface g extends Iterator {
        /* JADX INFO: renamed from: b */
        byte mo16312b();
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class h extends AbstractC3524f {
        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.m16307u();
        }

        private h() {
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class i extends h {

        /* JADX INFO: renamed from: r */
        protected final byte[] f15209r;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f15209r = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: D */
        final void mo16303D(AbstractC3522e abstractC3522e) {
            abstractC3522e.mo16291a(this.f15209r, mo16316F(), size());
        }

        /* JADX INFO: renamed from: E */
        final boolean m16317E(AbstractC3524f abstractC3524f, int i8, int i9) {
            if (i9 > abstractC3524f.size()) {
                throw new IllegalArgumentException("Length too large: " + i9 + size());
            }
            int i10 = i8 + i9;
            if (i10 > abstractC3524f.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i8 + ", " + i9 + ", " + abstractC3524f.size());
            }
            if (!(abstractC3524f instanceof i)) {
                return abstractC3524f.mo16310x(i8, i10).equals(mo16310x(0, i9));
            }
            i iVar = (i) abstractC3524f;
            byte[] bArr = this.f15209r;
            byte[] bArr2 = iVar.f15209r;
            int iMo16316F = mo16316F() + i9;
            int iMo16316F2 = mo16316F();
            int iMo16316F3 = iVar.mo16316F() + i8;
            while (iMo16316F2 < iMo16316F) {
                if (bArr[iMo16316F2] != bArr2[iMo16316F3]) {
                    return false;
                }
                iMo16316F2++;
                iMo16316F3++;
            }
            return true;
        }

        /* JADX INFO: renamed from: F */
        protected int mo16316F() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: d */
        public byte mo16304d(int i8) {
            return this.f15209r[i8];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AbstractC3524f) || size() != ((AbstractC3524f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iM16309w = m16309w();
            int iM16309w2 = iVar.m16309w();
            if (iM16309w == 0 || iM16309w2 == 0 || iM16309w == iM16309w2) {
                return m16317E(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: o */
        protected void mo16305o(byte[] bArr, int i8, int i9, int i10) {
            System.arraycopy(this.f15209r, i8, bArr, i9, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: r */
        byte mo16306r(int i8) {
            return this.f15209r[i8];
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        public int size() {
            return this.f15209r.length;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: v */
        protected final int mo16308v(int i8, int i9, int i10) {
            return AbstractC3546u.m16800g(i8, this.f15209r, mo16316F() + i9, i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f
        /* JADX INFO: renamed from: x */
        public final AbstractC3524f mo16310x(int i8, int i9) {
            int iM16298f = AbstractC3524f.m16298f(i8, i9, size());
            return iM16298f == 0 ? AbstractC3524f.f15200o : new e(this.f15209r, mo16316F() + i8, iM16298f);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class j implements f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3524f.f
        /* JADX INFO: renamed from: a */
        public byte[] mo16315a(byte[] bArr, int i8, int i9) {
            byte[] bArr2 = new byte[i9];
            System.arraycopy(bArr, i8, bArr2, 0, i9);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f15201p = AbstractC3520d.m16286c() ? new j(aVar) : new d(aVar);
        f15202q = new b();
    }

    AbstractC3524f() {
    }

    /* JADX INFO: renamed from: A */
    private String m16293A() {
        if (size() <= 50) {
            return AbstractC3521d0.m16287a(this);
        }
        return AbstractC3521d0.m16287a(mo16310x(0, 47)) + "...";
    }

    /* JADX INFO: renamed from: B */
    static AbstractC3524f m16294B(byte[] bArr) {
        return new i(bArr);
    }

    /* JADX INFO: renamed from: C */
    static AbstractC3524f m16295C(byte[] bArr, int i8, int i9) {
        return new e(bArr, i8, i9);
    }

    /* JADX INFO: renamed from: e */
    static void m16297e(int i8, int i9) {
        if (((i9 - (i8 + 1)) | i8) < 0) {
            if (i8 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i8);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i8 + ", " + i9);
        }
    }

    /* JADX INFO: renamed from: f */
    static int m16298f(int i8, int i9, int i10) {
        int i11 = i9 - i8;
        if ((i8 | i9 | i11 | (i10 - i9)) >= 0) {
            return i11;
        }
        if (i8 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i8 + " < 0");
        }
        if (i9 < i8) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i8 + ", " + i9);
        }
        throw new IndexOutOfBoundsException("End index: " + i9 + " >= " + i10);
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC3524f m16299l(byte[] bArr) {
        return m16300m(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: m */
    public static AbstractC3524f m16300m(byte[] bArr, int i8, int i9) {
        m16298f(i8, i8 + i9, bArr.length);
        return new i(f15201p.mo16315a(bArr, i8, i9));
    }

    /* JADX INFO: renamed from: n */
    public static AbstractC3524f m16301n(String str) {
        return new i(str.getBytes(AbstractC3546u.f15414b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static int m16302z(byte b9) {
        return b9 & 255;
    }

    /* JADX INFO: renamed from: D */
    abstract void mo16303D(AbstractC3522e abstractC3522e);

    /* JADX INFO: renamed from: d */
    public abstract byte mo16304d(int i8);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iMo16308v = this.f15203n;
        if (iMo16308v == 0) {
            int size = size();
            iMo16308v = mo16308v(size, 0, size);
            if (iMo16308v == 0) {
                iMo16308v = 1;
            }
            this.f15203n = iMo16308v;
        }
        return iMo16308v;
    }

    /* JADX INFO: renamed from: o */
    protected abstract void mo16305o(byte[] bArr, int i8, int i9, int i10);

    /* JADX INFO: renamed from: r */
    abstract byte mo16306r(int i8);

    public abstract int size();

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), m16293A());
    }

    /* JADX INFO: renamed from: u */
    public g m16307u() {
        return new a();
    }

    /* JADX INFO: renamed from: v */
    protected abstract int mo16308v(int i8, int i9, int i10);

    /* JADX INFO: renamed from: w */
    protected final int m16309w() {
        return this.f15203n;
    }

    /* JADX INFO: renamed from: x */
    public abstract AbstractC3524f mo16310x(int i8, int i9);

    /* JADX INFO: renamed from: y */
    public final byte[] m16311y() {
        int size = size();
        if (size == 0) {
            return AbstractC3546u.f15416d;
        }
        byte[] bArr = new byte[size];
        mo16305o(bArr, 0, 0, size);
        return bArr;
    }
}
