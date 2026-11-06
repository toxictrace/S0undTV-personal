package kotlin.coroutines.jvm.internal;

import p205W6.InterfaceC2717e;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6232n;
import p305g7.InterfaceC6228j;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6560k extends AbstractC6559j implements InterfaceC6228j {

    /* JADX INFO: renamed from: n */
    private final int f28853n;

    public AbstractC6560k(int i8, InterfaceC2717e interfaceC2717e) {
        super(interfaceC2717e);
        this.f28853n = i8;
    }

    @Override // p305g7.InterfaceC6228j
    public int getArity() {
        return this.f28853n;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strM30958g = AbstractC6215C.m30958g(this);
        AbstractC6232n.m31002d(strM30958g, "renderLambdaToString(...)");
        return strM30958g;
    }
}
