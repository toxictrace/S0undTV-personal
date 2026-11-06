package p126O;

import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C1768f implements InterfaceC1767e {

    /* JADX INFO: renamed from: a */
    private final Object[] f7808a;

    /* JADX INFO: renamed from: b */
    private int f7809b;

    public C1768f(int i8) {
        if (i8 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f7808a = new Object[i8];
    }

    /* JADX INFO: renamed from: c */
    private final boolean m8436c(Object obj) {
        int i8 = this.f7809b;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f7808a[i9] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // p126O.InterfaceC1767e
    /* JADX INFO: renamed from: a */
    public boolean mo8434a(Object obj) {
        AbstractC6232n.m31003e(obj, "instance");
        if (m8436c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i8 = this.f7809b;
        Object[] objArr = this.f7808a;
        if (i8 >= objArr.length) {
            return false;
        }
        objArr[i8] = obj;
        this.f7809b = i8 + 1;
        return true;
    }

    @Override // p126O.InterfaceC1767e
    /* JADX INFO: renamed from: b */
    public Object mo8435b() {
        int i8 = this.f7809b;
        if (i8 <= 0) {
            return null;
        }
        int i9 = i8 - 1;
        Object obj = this.f7808a[i9];
        AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f7808a[i9] = null;
        this.f7809b--;
        return obj;
    }
}
