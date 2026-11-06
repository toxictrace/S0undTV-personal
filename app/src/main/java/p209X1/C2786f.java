package p209X1;

import android.os.Bundle;
import p218Y1.C2945b;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X1.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2786f {

    /* JADX INFO: renamed from: a */
    private final C2945b f11722a;

    /* JADX INFO: renamed from: b */
    private C2782b.b f11723b;

    /* JADX INFO: renamed from: X1.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13188a(InterfaceC2789i interfaceC2789i);
    }

    /* JADX INFO: renamed from: X1.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        Bundle mo13173a();
    }

    public C2786f(C2945b c2945b) {
        AbstractC6232n.m31003e(c2945b, "impl");
        this.f11722a = c2945b;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m13184a(String str) {
        AbstractC6232n.m31003e(str, "key");
        return this.f11722a.m13676c(str);
    }

    /* JADX INFO: renamed from: b */
    public final b m13185b(String str) {
        AbstractC6232n.m31003e(str, "key");
        return this.f11722a.m13677d(str);
    }

    /* JADX INFO: renamed from: c */
    public final void m13186c(String str, b bVar) {
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(bVar, "provider");
        this.f11722a.m13682j(str, bVar);
    }

    /* JADX INFO: renamed from: d */
    public final void m13187d(Class cls) {
        AbstractC6232n.m31003e(cls, "clazz");
        if (!this.f11722a.m13678e()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        C2782b.b bVar = this.f11723b;
        if (bVar == null) {
            bVar = new C2782b.b(this);
        }
        this.f11723b = bVar;
        try {
            cls.getDeclaredConstructor(null);
            C2782b.b bVar2 = this.f11723b;
            if (bVar2 != null) {
                String name = cls.getName();
                AbstractC6232n.m31002d(name, "getName(...)");
                bVar2.m13174b(name);
            }
        } catch (NoSuchMethodException e9) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e9);
        }
    }
}
