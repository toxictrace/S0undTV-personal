package p466y3;

import java.text.DecimalFormat;
import p049F3.C0488g;
import p305g7.AbstractC6232n;
import p457x3.C7773i;

/* JADX INFO: renamed from: y3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7916c implements InterfaceC7920g {

    /* JADX INFO: renamed from: a */
    protected DecimalFormat f35166a;

    /* JADX INFO: renamed from: b */
    private int f35167b;

    public C7916c(int i8) {
        m37203d(i8);
    }

    @Override // p466y3.InterfaceC7920g
    /* JADX INFO: renamed from: a */
    public String mo37200a(float f9, C7773i c7773i, int i8, C0488g c0488g) {
        AbstractC6232n.m31003e(c7773i, "entry");
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        String str = m37201b().format(f9);
        AbstractC6232n.m31002d(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: b */
    protected final DecimalFormat m37201b() {
        DecimalFormat decimalFormat = this.f35166a;
        if (decimalFormat != null) {
            return decimalFormat;
        }
        AbstractC6232n.m31013o("format");
        return null;
    }

    /* JADX INFO: renamed from: c */
    protected final void m37202c(DecimalFormat decimalFormat) {
        AbstractC6232n.m31003e(decimalFormat, "<set-?>");
        this.f35166a = decimalFormat;
    }

    /* JADX INFO: renamed from: d */
    public final void m37203d(int i8) {
        if (this.f35166a == null || i8 != this.f35167b) {
            this.f35167b = i8;
            m37202c(new DecimalFormat("###,###,###,##0" + AbstractC7917d.m37204a(i8)));
        }
    }
}
