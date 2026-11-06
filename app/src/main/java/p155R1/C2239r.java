package p155R1;

import android.content.Context;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;

/* JADX INFO: renamed from: R1.r */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2239r {

    /* JADX INFO: renamed from: a */
    public static final C2239r f9487a = new C2239r();

    private C2239r() {
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC2246y.a m10534a(Context context, Class cls, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(cls, "klass");
        if (str == null || AbstractC6817n.m32542h0(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (AbstractC6232n.m30999a(str, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new AbstractC2246y.a(context, cls, str);
    }

    /* JADX INFO: renamed from: b */
    public static final AbstractC2246y.a m10535b(Context context, Class cls) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(cls, "klass");
        return new AbstractC2246y.a(context, cls, null);
    }
}
