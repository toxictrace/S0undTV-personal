package p352l7;

import java.util.NoSuchElementException;
import p169S6.AbstractC2344F;

/* JADX INFO: renamed from: l7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6582b extends AbstractC2344F {

    /* JADX INFO: renamed from: n */
    private final int f28901n;

    /* JADX INFO: renamed from: o */
    private final int f28902o;

    /* JADX INFO: renamed from: p */
    private boolean f28903p;

    /* JADX INFO: renamed from: q */
    private int f28904q;

    public C6582b(int i8, int i9, int i10) {
        this.f28901n = i10;
        this.f28902o = i9;
        boolean z8 = false;
        if (i10 <= 0 ? i8 >= i9 : i8 <= i9) {
            z8 = true;
        }
        this.f28903p = z8;
        this.f28904q = z8 ? i8 : i9;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f28903p;
    }

    @Override // p169S6.AbstractC2344F
    public int nextInt() {
        int i8 = this.f28904q;
        if (i8 != this.f28902o) {
            this.f28904q = this.f28901n + i8;
            return i8;
        }
        if (!this.f28903p) {
            throw new NoSuchElementException();
        }
        this.f28903p = false;
        return i8;
    }
}
