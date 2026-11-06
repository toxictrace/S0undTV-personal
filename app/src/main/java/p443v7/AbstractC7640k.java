package p443v7;

import java.util.ArrayList;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: v7.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7640k {
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m35262b(Object obj, int i8, AbstractC6226h abstractC6226h) {
        if ((i8 & 1) != 0) {
            obj = null;
        }
        return m35261a(obj);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m35263c(Object obj, Object obj2) {
        if (obj == null) {
            return m35261a(obj2);
        }
        if (obj instanceof ArrayList) {
            AbstractC6232n.m31001c(obj, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ((ArrayList) obj).add(obj2);
            return m35261a(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return m35261a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public static Object m35261a(Object obj) {
        return obj;
    }
}
