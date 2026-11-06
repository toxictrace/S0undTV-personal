package androidx.datastore.preferences.protobuf;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3538m {

    /* JADX INFO: renamed from: b */
    private static volatile C3538m f15321b;

    /* JADX INFO: renamed from: c */
    static final C3538m f15322c = new C3538m(true);

    /* JADX INFO: renamed from: a */
    private final Map f15323a = Collections.EMPTY_MAP;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private final Object f15324a;

        /* JADX INFO: renamed from: b */
        private final int f15325b;

        a(Object obj, int i8) {
            this.f15324a = obj;
            this.f15325b = i8;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15324a == aVar.f15324a && this.f15325b == aVar.f15325b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f15324a) * 65535) + this.f15325b;
        }
    }

    C3538m(boolean z8) {
    }

    /* JADX INFO: renamed from: b */
    public static C3538m m16712b() {
        C3538m c3538mM16709a;
        if (C3508U.f15162d) {
            return f15322c;
        }
        C3538m c3538m = f15321b;
        if (c3538m != null) {
            return c3538m;
        }
        synchronized (C3538m.class) {
            try {
                c3538mM16709a = f15321b;
                if (c3538mM16709a == null) {
                    c3538mM16709a = AbstractC3536l.m16709a();
                    f15321b = c3538mM16709a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c3538mM16709a;
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3545t.c m16713a(InterfaceC3498J interfaceC3498J, int i8) {
        AbstractC3307b.m14783a(this.f15323a.get(new a(interfaceC3498J, i8)));
        return null;
    }
}
