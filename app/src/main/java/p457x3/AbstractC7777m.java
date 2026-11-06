package p457x3;

import android.graphics.DashPathEffect;
import java.util.List;
import p013B3.InterfaceC0185e;
import p305g7.AbstractC6232n;
import p475z3.EnumC7999c;

/* JADX INFO: renamed from: x3.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7777m extends AbstractC7766b implements InterfaceC0185e {

    /* JADX INFO: renamed from: A */
    private EnumC7999c f33723A;

    /* JADX INFO: renamed from: B */
    private float f33724B;

    /* JADX INFO: renamed from: C */
    private DashPathEffect f33725C;

    /* JADX INFO: renamed from: x */
    private boolean f33726x;

    /* JADX INFO: renamed from: y */
    private boolean f33727y;

    /* JADX INFO: renamed from: z */
    private EnumC7999c f33728z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7777m(List list, String str) {
        super(list, str);
        AbstractC6232n.m31003e(list, "entries");
        AbstractC6232n.m31003e(str, "label");
        this.f33726x = true;
        this.f33727y = true;
        EnumC7999c enumC7999c = EnumC7999c.FULL;
        this.f33728z = enumC7999c;
        this.f33723A = enumC7999c;
        this.f33724B = 0.5f;
    }

    @Override // p013B3.InterfaceC0185e
    /* JADX INFO: renamed from: L */
    public DashPathEffect mo723L() {
        return this.f33725C;
    }

    @Override // p013B3.InterfaceC0185e
    /* JADX INFO: renamed from: d0 */
    public boolean mo724d0() {
        return this.f33726x;
    }

    @Override // p013B3.InterfaceC0185e
    /* JADX INFO: renamed from: f */
    public EnumC7999c mo725f() {
        return this.f33728z;
    }

    @Override // p013B3.InterfaceC0185e
    /* JADX INFO: renamed from: g */
    public EnumC7999c mo726g() {
        return this.f33723A;
    }

    @Override // p013B3.InterfaceC0185e
    /* JADX INFO: renamed from: g0 */
    public boolean mo727g0() {
        return this.f33727y;
    }

    @Override // p013B3.InterfaceC0185e
    /* JADX INFO: renamed from: t */
    public float mo728t() {
        return this.f33724B;
    }
}
