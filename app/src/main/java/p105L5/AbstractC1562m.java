package p105L5;

import android.support.v4.media.session.AbstractC3307b;
import com.google.gson.EnumC5681p;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: L5.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1562m {

    /* JADX INFO: renamed from: L5.m$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static abstract class b {

        /* JADX INFO: renamed from: a */
        public static final b f6776a;

        /* JADX INFO: renamed from: L5.m$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class a extends b {

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Method f6777b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Method method) {
                super();
                this.f6777b = method;
            }

            @Override // p105L5.AbstractC1562m.b
            /* JADX INFO: renamed from: a */
            public boolean mo7368a(AccessibleObject accessibleObject, Object obj) {
                try {
                    return ((Boolean) this.f6777b.invoke(accessibleObject, obj)).booleanValue();
                } catch (Exception e9) {
                    throw new RuntimeException("Failed invoking canAccess", e9);
                }
            }
        }

        /* JADX INFO: renamed from: L5.m$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8041b extends b {
            C8041b() {
                super();
            }

            @Override // p105L5.AbstractC1562m.b
            /* JADX INFO: renamed from: a */
            public boolean mo7368a(AccessibleObject accessibleObject, Object obj) {
                return true;
            }
        }

        static {
            b aVar;
            if (AbstractC1554e.m7338c()) {
                try {
                    aVar = new a(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
                } catch (NoSuchMethodException unused) {
                    aVar = null;
                }
            } else {
                aVar = null;
            }
            if (aVar == null) {
                aVar = new C8041b();
            }
            f6776a = aVar;
        }

        private b() {
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo7368a(AccessibleObject accessibleObject, Object obj);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7366a(AccessibleObject accessibleObject, Object obj) {
        return b.f6776a.mo7368a(accessibleObject, obj);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC5681p m7367b(List list, Class cls) {
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return EnumC5681p.ALLOW;
        }
        AbstractC3307b.m14783a(it.next());
        throw null;
    }
}
