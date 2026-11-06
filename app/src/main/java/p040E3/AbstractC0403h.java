package p040E3;

import android.graphics.Canvas;
import android.graphics.Path;
import p013B3.InterfaceC0185e;
import p049F3.C0487f;
import p049F3.C0488g;
import p305g7.AbstractC6232n;
import p439v3.C7489a;
import p475z3.EnumC7999c;

/* JADX INFO: renamed from: E3.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0403h extends AbstractC0397b {

    /* JADX INFO: renamed from: k */
    private final Path f1677k;

    /* JADX INFO: renamed from: E3.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1678a;

        static {
            int[] iArr = new int[EnumC7999c.values().length];
            try {
                iArr[EnumC7999c.FROM_ENTRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7999c.TO_ENTRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f1678a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC0403h(C7489a c7489a, C0488g c0488g) {
        super(c7489a, c0488g);
        AbstractC6232n.m31003e(c7489a, "animator");
        AbstractC6232n.m31003e(c0488g, "viewPortHandler");
        this.f1677k = new Path();
    }

    /* JADX INFO: renamed from: z */
    protected final void m1852z(Canvas canvas, float f9, float f10, InterfaceC0185e interfaceC0185e) {
        AbstractC6232n.m31003e(canvas, "c");
        AbstractC6232n.m31003e(interfaceC0185e, "set");
        m1823i().setColor(interfaceC0185e.mo667I());
        m1823i().setStrokeWidth(C0487f.f2093a.m2378e(interfaceC0185e.mo728t()));
        m1823i().setPathEffect(interfaceC0185e.mo723L());
        if (interfaceC0185e.mo724d0()) {
            EnumC7999c enumC7999cMo725f = interfaceC0185e.mo725f();
            int[] iArr = a.f1678a;
            float fM2424h = iArr[enumC7999cMo725f.ordinal()] == 1 ? f10 : m1863a().m2424h();
            float fM2430n = iArr[interfaceC0185e.mo725f().ordinal()] == 2 ? f10 : m1863a().m2430n();
            this.f1677k.reset();
            this.f1677k.moveTo(f9, fM2424h);
            this.f1677k.lineTo(f9, fM2430n);
            canvas.drawPath(this.f1677k, m1823i());
        }
        if (interfaceC0185e.mo727g0()) {
            EnumC7999c enumC7999cMo726g = interfaceC0185e.mo726g();
            int[] iArr2 = a.f1678a;
            float fM2427k = iArr2[enumC7999cMo726g.ordinal()] == 1 ? f9 : m1863a().m2427k();
            if (iArr2[interfaceC0185e.mo726g().ordinal()] != 2) {
                f9 = m1863a().m2429m();
            }
            this.f1677k.reset();
            this.f1677k.moveTo(fM2427k, f10);
            this.f1677k.lineTo(f9, f10);
            canvas.drawPath(this.f1677k, m1823i());
        }
    }
}
