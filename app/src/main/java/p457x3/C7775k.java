package p457x3;

import android.graphics.Color;
import android.graphics.DashPathEffect;
import java.util.List;
import p013B3.InterfaceC0183c;
import p169S6.AbstractC2370p;
import p223Y6.AbstractC2981b;
import p223Y6.InterfaceC2980a;
import p305g7.AbstractC6232n;
import p466y3.C7915b;
import p466y3.InterfaceC7919f;

/* JADX INFO: renamed from: x3.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7775k extends AbstractC7776l implements InterfaceC0183c {

    /* JADX INFO: renamed from: I */
    private a f33700I;

    /* JADX INFO: renamed from: J */
    private List f33701J;

    /* JADX INFO: renamed from: K */
    private int f33702K;

    /* JADX INFO: renamed from: L */
    private boolean f33703L;

    /* JADX INFO: renamed from: M */
    private float f33704M;

    /* JADX INFO: renamed from: N */
    private float f33705N;

    /* JADX INFO: renamed from: O */
    private float f33706O;

    /* JADX INFO: renamed from: P */
    private float f33707P;

    /* JADX INFO: renamed from: Q */
    private DashPathEffect f33708Q;

    /* JADX INFO: renamed from: R */
    private InterfaceC7919f f33709R;

    /* JADX INFO: renamed from: S */
    private boolean f33710S;

    /* JADX INFO: renamed from: T */
    private boolean f33711T;

    /* JADX INFO: renamed from: x3.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum a {
        LINEAR,
        STEPPED,
        CUBIC_BEZIER,
        HORIZONTAL_BEZIER;


        /* JADX INFO: renamed from: s */
        private static final /* synthetic */ InterfaceC2980a f33717s = AbstractC2981b.m13799a(m36077b());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7775k(List list, String str) {
        super(list, str);
        AbstractC6232n.m31003e(list, "entries");
        AbstractC6232n.m31003e(str, "label");
        this.f33700I = a.LINEAR;
        this.f33701J = AbstractC2370p.m11030d(Integer.valueOf(Color.rgb(140, 234, 255)));
        this.f33702K = -1;
        this.f33704M = 5.0f;
        this.f33705N = 4.0f;
        this.f33706O = 2.0f;
        this.f33707P = 0.2f;
        this.f33709R = new C7915b();
        this.f33710S = true;
        this.f33711T = true;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: D */
    public float mo704D() {
        return this.f33705N;
    }

    /* JADX INFO: renamed from: E0 */
    public void m36075E0(boolean z8) {
        this.f33710S = z8;
    }

    /* JADX INFO: renamed from: F0 */
    public void m36076F0(a aVar) {
        AbstractC6232n.m31003e(aVar, "<set-?>");
        this.f33700I = aVar;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: G */
    public a mo705G() {
        return this.f33700I;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: T */
    public int mo706T(int i8) {
        return AbstractC7769e.m36037a(this.f33701J, i8);
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: a */
    public float mo707a() {
        return this.f33704M;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: a0 */
    public boolean mo708a0() {
        return this.f33710S;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: c */
    public int mo709c() {
        return this.f33701J.size();
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: f0 */
    public float mo710f0() {
        return this.f33706O;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: i0 */
    public boolean mo711i0() {
        return this.f33711T;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: j */
    public InterfaceC7919f mo712j() {
        return this.f33709R;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: n */
    public boolean mo713n() {
        return this.f33703L;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: o */
    public boolean mo714o() {
        return mo717w() != null;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: r */
    public int mo715r() {
        return this.f33702K;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: v */
    public float mo716v() {
        return this.f33707P;
    }

    @Override // p013B3.InterfaceC0183c
    /* JADX INFO: renamed from: w */
    public DashPathEffect mo717w() {
        return this.f33708Q;
    }
}
