package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.S5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C4671S5 implements Iterator {

    /* JADX INFO: renamed from: n */
    private int f21164n;

    /* JADX INFO: renamed from: o */
    private boolean f21165o;

    /* JADX INFO: renamed from: p */
    private Iterator f21166p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ AbstractC4688U5 f21167q;

    /* synthetic */ C4671S5(AbstractC4688U5 abstractC4688U5, byte[] bArr) {
        Objects.requireNonNull(abstractC4688U5);
        this.f21167q = abstractC4688U5;
        this.f21164n = -1;
    }

    /* JADX INFO: renamed from: c */
    private final Iterator m23990c() {
        if (this.f21166p == null) {
            this.f21166p = this.f21167q.m24040k().entrySet().iterator();
        }
        return this.f21166p;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i8 = this.f21164n + 1;
        AbstractC4688U5 abstractC4688U5 = this.f21167q;
        if (i8 >= abstractC4688U5.m24039j()) {
            return !abstractC4688U5.m24040k().isEmpty() && m23990c().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f21165o = true;
        int i8 = this.f21164n + 1;
        this.f21164n = i8;
        AbstractC4688U5 abstractC4688U5 = this.f21167q;
        return i8 < abstractC4688U5.m24039j() ? (C4662R5) abstractC4688U5.m24038i()[i8] : (Map.Entry) m23990c().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f21165o) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f21165o = false;
        AbstractC4688U5 abstractC4688U5 = this.f21167q;
        abstractC4688U5.m24037h();
        int i8 = this.f21164n;
        if (i8 >= abstractC4688U5.m24039j()) {
            m23990c().remove();
        } else {
            this.f21164n = i8 - 1;
            abstractC4688U5.m24036g(i8);
        }
    }
}
