package p453x;

import java.util.ArrayList;
import java.util.Arrays;
import p462y.AbstractC7835i;
import p462y.C7841o;

/* JADX INFO: renamed from: x.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7746j extends C7741e implements InterfaceC7745i {

    /* JADX INFO: renamed from: L0 */
    public C7741e[] f33532L0 = new C7741e[4];

    /* JADX INFO: renamed from: M0 */
    public int f33533M0 = 0;

    @Override // p453x.InterfaceC7745i
    /* JADX INFO: renamed from: a */
    public void mo35887a() {
        this.f33533M0 = 0;
        Arrays.fill(this.f33532L0, (Object) null);
    }

    @Override // p453x.InterfaceC7745i
    /* JADX INFO: renamed from: c */
    public void mo35889c(C7741e c7741e) {
        if (c7741e == this || c7741e == null) {
            return;
        }
        int i8 = this.f33533M0 + 1;
        C7741e[] c7741eArr = this.f33532L0;
        if (i8 > c7741eArr.length) {
            this.f33532L0 = (C7741e[]) Arrays.copyOf(c7741eArr, c7741eArr.length * 2);
        }
        C7741e[] c7741eArr2 = this.f33532L0;
        int i9 = this.f33533M0;
        c7741eArr2[i9] = c7741e;
        this.f33533M0 = i9 + 1;
    }

    /* JADX INFO: renamed from: s1 */
    public void m35890s1(ArrayList arrayList, int i8, C7841o c7841o) {
        for (int i9 = 0; i9 < this.f33533M0; i9++) {
            c7841o.m36578a(this.f33532L0[i9]);
        }
        for (int i10 = 0; i10 < this.f33533M0; i10++) {
            AbstractC7835i.m36563a(this.f33532L0[i10], i8, arrayList, c7841o);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public int m35891t1(int i8) {
        int i9;
        int i10;
        for (int i11 = 0; i11 < this.f33533M0; i11++) {
            C7741e c7741e = this.f33532L0[i11];
            if (i8 == 0 && (i10 = c7741e.f33373I0) != -1) {
                return i10;
            }
            if (i8 == 1 && (i9 = c7741e.f33375J0) != -1) {
                return i9;
            }
        }
        return -1;
    }

    @Override // p453x.InterfaceC7745i
    /* JADX INFO: renamed from: b */
    public void mo35888b(C7742f c7742f) {
    }
}
