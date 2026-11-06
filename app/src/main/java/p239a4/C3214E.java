package p239a4;

import android.content.Context;
import android.util.SparseIntArray;
import p211X3.C2844k;
import p220Y3.C2954a;

/* JADX INFO: renamed from: a4.E */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3214E {

    /* JADX INFO: renamed from: a */
    private final SparseIntArray f13076a = new SparseIntArray();

    /* JADX INFO: renamed from: b */
    private C2844k f13077b;

    public C3214E(C2844k c2844k) {
        AbstractC3261n.m14643j(c2844k);
        this.f13077b = c2844k;
    }

    /* JADX INFO: renamed from: a */
    public final int m14497a(Context context, int i8) {
        return this.f13076a.get(i8, -1);
    }

    /* JADX INFO: renamed from: b */
    public final int m14498b(Context context, C2954a.f fVar) {
        AbstractC3261n.m14643j(context);
        AbstractC3261n.m14643j(fVar);
        int iMo13356h = 0;
        if (!fVar.m13713k()) {
            return 0;
        }
        int iMo13714l = fVar.mo13714l();
        int iM14497a = m14497a(context, iMo13714l);
        if (iM14497a != -1) {
            return iM14497a;
        }
        int i8 = 0;
        while (true) {
            if (i8 >= this.f13076a.size()) {
                iMo13356h = -1;
                break;
            }
            int iKeyAt = this.f13076a.keyAt(i8);
            if (iKeyAt > iMo13714l && this.f13076a.get(iKeyAt) == 0) {
                break;
            }
            i8++;
        }
        if (iMo13356h == -1) {
            iMo13356h = this.f13077b.mo13356h(context, iMo13714l);
        }
        this.f13076a.put(iMo13714l, iMo13356h);
        return iMo13356h;
    }

    /* JADX INFO: renamed from: c */
    public final void m14499c() {
        this.f13076a.clear();
    }
}
