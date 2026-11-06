package p379o7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: o7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6809f implements Iterator {

    /* JADX INFO: renamed from: s */
    private static final a f29692s = new a(null);

    /* JADX INFO: renamed from: n */
    private final CharSequence f29693n;

    /* JADX INFO: renamed from: o */
    private int f29694o;

    /* JADX INFO: renamed from: p */
    private int f29695p;

    /* JADX INFO: renamed from: q */
    private int f29696q;

    /* JADX INFO: renamed from: r */
    private int f29697r;

    /* JADX INFO: renamed from: o7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C6809f(CharSequence charSequence) {
        AbstractC6232n.m31003e(charSequence, "string");
        this.f29693n = charSequence;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f29694o = 0;
        int i8 = this.f29696q;
        int i9 = this.f29695p;
        this.f29695p = this.f29697r + i8;
        return this.f29693n.subSequence(i9, i8).toString();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i8;
        int i9;
        int i10 = this.f29694o;
        if (i10 != 0) {
            return i10 == 1;
        }
        if (this.f29697r < 0) {
            this.f29694o = 2;
            return false;
        }
        int length = this.f29693n.length();
        int length2 = this.f29693n.length();
        for (int i11 = this.f29695p; i11 < length2; i11++) {
            char cCharAt = this.f29693n.charAt(i11);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i8 = (cCharAt == '\r' && (i9 = i11 + 1) < this.f29693n.length() && this.f29693n.charAt(i9) == '\n') ? 2 : 1;
                length = i11;
                this.f29694o = 1;
                this.f29697r = i8;
                this.f29696q = length;
                return true;
            }
        }
        i8 = -1;
        this.f29694o = 1;
        this.f29697r = i8;
        this.f29696q = length;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
