package p457x3;

import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Typeface;
import java.util.List;
import p013B3.InterfaceC0182b;
import p049F3.C0484c;
import p049F3.C0487f;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;
import p448w3.C7720e;
import p448w3.C7724i;
import p466y3.InterfaceC7920g;

/* JADX INFO: renamed from: x3.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7767c implements InterfaceC0182b {

    /* JADX INFO: renamed from: a */
    private List f33659a;

    /* JADX INFO: renamed from: b */
    private List f33660b;

    /* JADX INFO: renamed from: c */
    private String f33661c;

    /* JADX INFO: renamed from: d */
    private C7724i.a f33662d;

    /* JADX INFO: renamed from: e */
    private boolean f33663e;

    /* JADX INFO: renamed from: f */
    private InterfaceC7920g f33664f;

    /* JADX INFO: renamed from: g */
    private Typeface f33665g;

    /* JADX INFO: renamed from: h */
    private C7720e.b f33666h;

    /* JADX INFO: renamed from: i */
    private float f33667i;

    /* JADX INFO: renamed from: j */
    private float f33668j;

    /* JADX INFO: renamed from: k */
    private DashPathEffect f33669k;

    /* JADX INFO: renamed from: l */
    private boolean f33670l;

    /* JADX INFO: renamed from: m */
    private boolean f33671m;

    /* JADX INFO: renamed from: n */
    private C0484c f33672n;

    /* JADX INFO: renamed from: o */
    private float f33673o;

    /* JADX INFO: renamed from: p */
    private boolean f33674p;

    public AbstractC7767c(String str) {
        AbstractC6232n.m31003e(str, "label");
        this.f33659a = AbstractC2370p.m11030d(Integer.valueOf(Color.rgb(140, 234, 255)));
        this.f33660b = AbstractC2370p.m11042p(-16777216);
        this.f33661c = str;
        this.f33662d = C7724i.a.LEFT;
        this.f33663e = true;
        this.f33666h = C7720e.b.DEFAULT;
        this.f33667i = Float.NaN;
        this.f33668j = Float.NaN;
        this.f33670l = true;
        this.f33671m = true;
        this.f33672n = new C0484c(0.0f, 0.0f, 3, null);
        this.f33673o = 7.0f;
        this.f33674p = true;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: B */
    public float mo669B() {
        return this.f33668j;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: F */
    public float mo671F() {
        return this.f33667i;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: H */
    public int mo672H(int i8) {
        return AbstractC7769e.m36037a(mo675M(), i8);
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: J */
    public Typeface mo673J() {
        return this.f33665g;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: K */
    public int mo674K(int i8) {
        return AbstractC7769e.m36037a(m36029j0(), i8);
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: M */
    public List mo675M() {
        return this.f33659a;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: R */
    public boolean mo680R() {
        return this.f33670l;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: S */
    public void mo681S(InterfaceC7920g interfaceC7920g) {
        AbstractC6232n.m31003e(interfaceC7920g, "value");
        this.f33664f = interfaceC7920g;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: U */
    public boolean mo682U() {
        return this.f33664f == null;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: V */
    public C7724i.a mo683V() {
        return this.f33662d;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: W */
    public boolean mo684W(int i8) {
        return mo689b0(mo670C(i8));
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: Y */
    public C0484c mo686Y() {
        return this.f33672n;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: Z */
    public int mo687Z() {
        Integer num = (Integer) AbstractC2370p.m11068P(mo675M());
        if (num != null) {
            return num.intValue();
        }
        return -16777216;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: c0 */
    public boolean mo690c0() {
        return this.f33663e;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: h0 */
    public void mo693h0(String str) {
        AbstractC6232n.m31003e(str, "<set-?>");
        this.f33661c = str;
    }

    @Override // p013B3.InterfaceC0182b
    public boolean isVisible() {
        return this.f33674p;
    }

    /* JADX INFO: renamed from: j0 */
    public List m36029j0() {
        return this.f33660b;
    }

    /* JADX INFO: renamed from: k0 */
    public void m36030k0(C7724i.a aVar) {
        AbstractC6232n.m31003e(aVar, "<set-?>");
        this.f33662d = aVar;
    }

    /* JADX INFO: renamed from: l0 */
    public void m36031l0(int i8) {
        m36032m0(AbstractC2370p.m11030d(Integer.valueOf(i8)));
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: m */
    public DashPathEffect mo696m() {
        return this.f33669k;
    }

    /* JADX INFO: renamed from: m0 */
    public void m36032m0(List list) {
        AbstractC6232n.m31003e(list, "<set-?>");
        this.f33659a = list;
    }

    /* JADX INFO: renamed from: n0 */
    public void m36033n0(boolean z8) {
        this.f33670l = z8;
    }

    /* JADX INFO: renamed from: o0 */
    public void m36034o0(C7720e.b bVar) {
        AbstractC6232n.m31003e(bVar, "<set-?>");
        this.f33666h = bVar;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: p */
    public boolean mo697p() {
        return this.f33671m;
    }

    /* JADX INFO: renamed from: p0 */
    public void m36035p0(boolean z8) {
        this.f33663e = z8;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: q */
    public C7720e.b mo698q() {
        return this.f33666h;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: s */
    public String mo699s() {
        return this.f33661c;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: y */
    public float mo701y() {
        return this.f33673o;
    }

    @Override // p013B3.InterfaceC0182b
    /* JADX INFO: renamed from: z */
    public InterfaceC7920g mo702z() {
        InterfaceC7920g interfaceC7920g = this.f33664f;
        return interfaceC7920g == null ? C0487f.f2093a.m2383j() : interfaceC7920g;
    }
}
