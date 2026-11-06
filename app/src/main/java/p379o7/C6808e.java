package p379o7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p160R6.C2282n;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;
import p352l7.C6583c;
import p370n7.InterfaceC6743d;

/* JADX INFO: renamed from: o7.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
final class C6808e implements InterfaceC6743d {

    /* JADX INFO: renamed from: a */
    private final CharSequence f29682a;

    /* JADX INFO: renamed from: b */
    private final int f29683b;

    /* JADX INFO: renamed from: c */
    private final int f29684c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6127p f29685d;

    /* JADX INFO: renamed from: o7.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements Iterator {

        /* JADX INFO: renamed from: n */
        private int f29686n = -1;

        /* JADX INFO: renamed from: o */
        private int f29687o;

        /* JADX INFO: renamed from: p */
        private int f29688p;

        /* JADX INFO: renamed from: q */
        private C6583c f29689q;

        /* JADX INFO: renamed from: r */
        private int f29690r;

        a() {
            int iG = AbstractC6584d.m32093g(C6808e.this.f29683b, 0, C6808e.this.f29682a.length());
            this.f29687o = iG;
            this.f29688p = iG;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0022  */
        /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:18:0x0097  */
        /* JADX INFO: renamed from: c */
        private final void m32575c() {
            C2282n c2282n;
            if (this.f29688p < 0) {
                this.f29686n = 0;
                this.f29689q = null;
                return;
            }
            if (C6808e.this.f29684c > 0) {
                int i8 = this.f29690r + 1;
                this.f29690r = i8;
                if (i8 >= C6808e.this.f29684c) {
                    this.f29689q = new C6583c(this.f29687o, AbstractC6801C.m32534Z(C6808e.this.f29682a));
                    this.f29688p = -1;
                } else if (this.f29688p > C6808e.this.f29682a.length() && (c2282n = (C2282n) C6808e.this.f29685d.invoke(C6808e.this.f29682a, Integer.valueOf(this.f29688p))) != null) {
                    int iIntValue = ((Number) c2282n.m10689a()).intValue();
                    int iIntValue2 = ((Number) c2282n.m10690b()).intValue();
                    this.f29689q = AbstractC6584d.m32097k(this.f29687o, iIntValue);
                    int i9 = iIntValue + iIntValue2;
                    this.f29687o = i9;
                    this.f29688p = i9 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f29689q = new C6583c(this.f29687o, AbstractC6801C.m32534Z(C6808e.this.f29682a));
                    this.f29688p = -1;
                }
            } else if (this.f29688p > C6808e.this.f29682a.length()) {
                this.f29689q = new C6583c(this.f29687o, AbstractC6801C.m32534Z(C6808e.this.f29682a));
                this.f29688p = -1;
            } else {
                int iIntValue3 = ((Number) c2282n.m10689a()).intValue();
                int iIntValue4 = ((Number) c2282n.m10690b()).intValue();
                this.f29689q = AbstractC6584d.m32097k(this.f29687o, iIntValue3);
                int i10 = iIntValue3 + iIntValue4;
                this.f29687o = i10;
                this.f29688p = i10 + (iIntValue4 == 0 ? 1 : 0);
            }
            this.f29686n = 1;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public C6583c next() {
            if (this.f29686n == -1) {
                m32575c();
            }
            if (this.f29686n == 0) {
                throw new NoSuchElementException();
            }
            C6583c c6583c = this.f29689q;
            AbstractC6232n.m31001c(c6583c, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f29689q = null;
            this.f29686n = -1;
            return c6583c;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f29686n == -1) {
                m32575c();
            }
            return this.f29686n == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C6808e(CharSequence charSequence, int i8, int i9, InterfaceC6127p interfaceC6127p) {
        AbstractC6232n.m31003e(charSequence, "input");
        AbstractC6232n.m31003e(interfaceC6127p, "getNextMatch");
        this.f29682a = charSequence;
        this.f29683b = i8;
        this.f29684c = i9;
        this.f29685d = interfaceC6127p;
    }

    @Override // p370n7.InterfaceC6743d
    public Iterator iterator() {
        return new a();
    }
}
