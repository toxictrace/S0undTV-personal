package p209X1;

import android.os.Bundle;
import androidx.lifecycle.AbstractC3816m;
import androidx.lifecycle.InterfaceC3818o;
import androidx.lifecycle.InterfaceC3820q;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p099L.AbstractC1496d;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: X1.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2782b implements InterfaceC3818o {

    /* JADX INFO: renamed from: o */
    public static final a f11719o = new a(null);

    /* JADX INFO: renamed from: n */
    private final InterfaceC2789i f11720n;

    /* JADX INFO: renamed from: X1.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: X1.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements C2786f.b {

        /* JADX INFO: renamed from: a */
        private final Set f11721a;

        public b(C2786f c2786f) {
            AbstractC6232n.m31003e(c2786f, "registry");
            this.f11721a = new LinkedHashSet();
            c2786f.m13186c("androidx.savedstate.Restarter", this);
        }

        @Override // p209X1.C2786f.b
        /* JADX INFO: renamed from: a */
        public Bundle mo13173a() {
            C2282n[] c2282nArr;
            Map mapI = AbstractC2345G.m10924i();
            if (mapI.isEmpty()) {
                c2282nArr = new C2282n[0];
            } else {
                ArrayList arrayList = new ArrayList(mapI.size());
                for (Map.Entry entry : mapI.entrySet()) {
                    arrayList.add(AbstractC2287s.m10704a((String) entry.getKey(), entry.getValue()));
                }
                c2282nArr = (C2282n[]) arrayList.toArray(new C2282n[0]);
            }
            Bundle bundleM6976a = AbstractC1496d.m6976a((C2282n[]) Arrays.copyOf(c2282nArr, c2282nArr.length));
            AbstractC2790j.m13201d(AbstractC2790j.m13198a(bundleM6976a), "classes_to_restore", AbstractC2370p.m11089k0(this.f11721a));
            return bundleM6976a;
        }

        /* JADX INFO: renamed from: b */
        public final void m13174b(String str) {
            AbstractC6232n.m31003e(str, "className");
            this.f11721a.add(str);
        }
    }

    public C2782b(InterfaceC2789i interfaceC2789i) {
        AbstractC6232n.m31003e(interfaceC2789i, "owner");
        this.f11720n = interfaceC2789i;
    }

    /* JADX INFO: renamed from: d */
    private final void m13171d(String str) {
        try {
            Class<? extends U> clsAsSubclass = Class.forName(str, false, C2782b.class.getClassLoader()).asSubclass(C2786f.a.class);
            AbstractC6232n.m31000b(clsAsSubclass);
            try {
                Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                try {
                    Object objNewInstance = declaredConstructor.newInstance(null);
                    AbstractC6232n.m31000b(objNewInstance);
                    ((C2786f.a) objNewInstance).mo13188a(this.f11720n);
                } catch (Exception e9) {
                    throw new RuntimeException("Failed to instantiate " + str, e9);
                }
            } catch (NoSuchMethodException e10) {
                throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
            }
        } catch (ClassNotFoundException e11) {
            throw new RuntimeException("Class " + str + " wasn't found", e11);
        }
    }

    @Override // androidx.lifecycle.InterfaceC3818o
    /* JADX INFO: renamed from: c */
    public void mo13172c(InterfaceC3820q interfaceC3820q, AbstractC3816m.a aVar) {
        AbstractC6232n.m31003e(interfaceC3820q, "source");
        AbstractC6232n.m31003e(aVar, "event");
        if (aVar != AbstractC3816m.a.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        interfaceC3820q.mo14807s().mo19019c(this);
        Bundle bundleM13184a = this.f11720n.mo13197m().m13184a("androidx.savedstate.Restarter");
        if (bundleM13184a == null) {
            return;
        }
        List listM13179e = AbstractC2783c.m13179e(AbstractC2783c.m13175a(bundleM13184a), "classes_to_restore");
        if (listM13179e == null) {
            throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        Iterator it = listM13179e.iterator();
        while (it.hasNext()) {
            m13171d((String) it.next());
        }
    }
}
