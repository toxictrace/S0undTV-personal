package p466y3;

import java.text.DecimalFormat;
import p305g7.AbstractC6232n;
import p448w3.AbstractC7716a;

/* JADX INFO: renamed from: y3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7914a implements InterfaceC7918e {

    /* JADX INFO: renamed from: a */
    private final int f35164a;

    /* JADX INFO: renamed from: b */
    private final DecimalFormat f35165b;

    public C7914a(int i8) {
        this.f35164a = i8;
        this.f35165b = new DecimalFormat("###,###,###,##0" + AbstractC7917d.m37204a(i8));
    }

    @Override // p466y3.InterfaceC7918e
    /* JADX INFO: renamed from: a */
    public String mo37197a(float f9, AbstractC7716a abstractC7716a) {
        AbstractC6232n.m31003e(abstractC7716a, "axis");
        String str = this.f35165b.format(f9);
        AbstractC6232n.m31002d(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final int m37198b() {
        return this.f35164a;
    }
}
