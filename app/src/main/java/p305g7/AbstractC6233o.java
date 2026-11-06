package p305g7;

import java.io.Serializable;

/* JADX INFO: renamed from: g7.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6233o implements InterfaceC6228j, Serializable {

    /* JADX INFO: renamed from: n */
    private final int f27876n;

    public AbstractC6233o(int i8) {
        this.f27876n = i8;
    }

    @Override // p305g7.InterfaceC6228j
    public int getArity() {
        return this.f27876n;
    }

    public String toString() {
        String strM30959h = AbstractC6215C.m30959h(this);
        AbstractC6232n.m31002d(strM30959h, "renderLambdaToString(...)");
        return strM30959h;
    }
}
