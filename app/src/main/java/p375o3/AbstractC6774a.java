package p375o3;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p126O.C1769g;
import p126O.InterfaceC1767e;

/* JADX INFO: renamed from: o3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6774a {

    /* JADX INFO: renamed from: a */
    private static final g f29642a = new a();

    /* JADX INFO: renamed from: o3.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements d {
        b() {
        }

        @Override // p375o3.AbstractC6774a.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public List mo11494a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: o3.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements g {
        c() {
        }

        @Override // p375o3.AbstractC6774a.g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo32464a(List list) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: o3.a$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface d {
        /* JADX INFO: renamed from: a */
        Object mo11494a();
    }

    /* JADX INFO: renamed from: o3.a$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e implements InterfaceC1767e {

        /* JADX INFO: renamed from: a */
        private final d f29643a;

        /* JADX INFO: renamed from: b */
        private final g f29644b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC1767e f29645c;

        e(InterfaceC1767e interfaceC1767e, d dVar, g gVar) {
            this.f29645c = interfaceC1767e;
            this.f29643a = dVar;
            this.f29644b = gVar;
        }

        @Override // p126O.InterfaceC1767e
        /* JADX INFO: renamed from: a */
        public boolean mo8434a(Object obj) {
            if (obj instanceof f) {
                ((f) obj).mo11453j().mo32474b(true);
            }
            this.f29644b.mo32464a(obj);
            return this.f29645c.mo8434a(obj);
        }

        @Override // p126O.InterfaceC1767e
        /* JADX INFO: renamed from: b */
        public Object mo8435b() {
            Object objMo8435b = this.f29645c.mo8435b();
            if (objMo8435b == null) {
                objMo8435b = this.f29643a.mo11494a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    Log.v("FactoryPools", "Created new " + objMo8435b.getClass());
                }
            }
            if (objMo8435b instanceof f) {
                ((f) objMo8435b).mo11453j().mo32474b(false);
            }
            return objMo8435b;
        }
    }

    /* JADX INFO: renamed from: o3.a$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface f {
        /* JADX INFO: renamed from: j */
        AbstractC6776c mo11453j();
    }

    /* JADX INFO: renamed from: o3.a$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo32464a(Object obj);
    }

    /* JADX INFO: renamed from: a */
    private static InterfaceC1767e m32458a(InterfaceC1767e interfaceC1767e, d dVar) {
        return m32459b(interfaceC1767e, dVar, m32460c());
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC1767e m32459b(InterfaceC1767e interfaceC1767e, d dVar, g gVar) {
        return new e(interfaceC1767e, dVar, gVar);
    }

    /* JADX INFO: renamed from: c */
    private static g m32460c() {
        return f29642a;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC1767e m32461d(int i8, d dVar) {
        return m32458a(new C1769g(i8), dVar);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC1767e m32462e() {
        return m32463f(20);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC1767e m32463f(int i8) {
        return m32459b(new C1769g(i8), new b(), new c());
    }

    /* JADX INFO: renamed from: o3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements g {
        a() {
        }

        @Override // p375o3.AbstractC6774a.g
        /* JADX INFO: renamed from: a */
        public void mo32464a(Object obj) {
        }
    }
}
