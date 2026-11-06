package p457x3;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import java.util.List;
import p013B3.InterfaceC0184d;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: x3.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7776l extends AbstractC7777m implements InterfaceC0184d {

    /* JADX INFO: renamed from: D */
    private int f33718D;

    /* JADX INFO: renamed from: E */
    private Drawable f33719E;

    /* JADX INFO: renamed from: F */
    private int f33720F;

    /* JADX INFO: renamed from: G */
    private float f33721G;

    /* JADX INFO: renamed from: H */
    private boolean f33722H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7776l(List list, String str) {
        super(list, str);
        AbstractC6232n.m31003e(list, "entries");
        AbstractC6232n.m31003e(str, "label");
        this.f33718D = Color.rgb(140, 234, 255);
        this.f33720F = 85;
        this.f33721G = 1.0f;
    }

    /* JADX INFO: renamed from: B0 */
    public void m36078B0(boolean z8) {
        this.f33722H = z8;
    }

    /* JADX INFO: renamed from: C0 */
    public void m36079C0(Drawable drawable) {
        this.f33719E = drawable;
    }

    /* JADX INFO: renamed from: D0 */
    public void m36080D0(float f9) {
        this.f33721G = AbstractC6584d.m32092f(f9, 0.0f, 10.0f);
    }

    @Override // p013B3.InterfaceC0184d
    /* JADX INFO: renamed from: E */
    public boolean mo718E() {
        return this.f33722H;
    }

    @Override // p013B3.InterfaceC0184d
    /* JADX INFO: renamed from: e */
    public int mo719e() {
        return this.f33718D;
    }

    @Override // p013B3.InterfaceC0184d
    /* JADX INFO: renamed from: h */
    public int mo720h() {
        return this.f33720F;
    }

    @Override // p013B3.InterfaceC0184d
    /* JADX INFO: renamed from: l */
    public float mo721l() {
        return this.f33721G;
    }

    @Override // p013B3.InterfaceC0184d
    /* JADX INFO: renamed from: x */
    public Drawable mo722x() {
        return this.f33719E;
    }
}
