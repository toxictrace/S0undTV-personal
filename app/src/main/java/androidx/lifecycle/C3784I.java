package androidx.lifecycle;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import p209X1.AbstractC2783c;
import p209X1.C2786f;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p427u0.C7417b;

/* JADX INFO: renamed from: androidx.lifecycle.I */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3784I {

    /* JADX INFO: renamed from: c */
    public static final a f17226c = new a(null);

    /* JADX INFO: renamed from: a */
    private final Map f17227a;

    /* JADX INFO: renamed from: b */
    private C7417b f17228b;

    /* JADX INFO: renamed from: androidx.lifecycle.I$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C3784I m18929a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                return new C3784I();
            }
            ClassLoader classLoader = C3784I.class.getClassLoader();
            AbstractC6232n.m31000b(classLoader);
            bundle.setClassLoader(classLoader);
            return new C3784I(AbstractC2783c.m13181g(AbstractC2783c.m13175a(bundle)));
        }

        private a() {
        }
    }

    public C3784I(Map map) {
        AbstractC6232n.m31003e(map, "initialState");
        this.f17227a = new LinkedHashMap();
        this.f17228b = new C7417b(map);
    }

    /* JADX INFO: renamed from: a */
    public final C2786f.b m18928a() {
        return this.f17228b.m34936b();
    }

    public C3784I() {
        this.f17227a = new LinkedHashMap();
        this.f17228b = new C7417b(null, 1, null);
    }
}
