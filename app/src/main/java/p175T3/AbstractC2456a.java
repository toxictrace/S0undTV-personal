package p175T3;

import android.util.SparseArray;
import java.util.HashMap;
import p058G3.EnumC0705e;

/* JADX INFO: renamed from: T3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2456a {

    /* JADX INFO: renamed from: a */
    private static SparseArray f10384a = new SparseArray();

    /* JADX INFO: renamed from: b */
    private static HashMap f10385b;

    static {
        HashMap map = new HashMap();
        f10385b = map;
        map.put(EnumC0705e.DEFAULT, 0);
        f10385b.put(EnumC0705e.VERY_LOW, 1);
        f10385b.put(EnumC0705e.HIGHEST, 2);
        for (EnumC0705e enumC0705e : f10385b.keySet()) {
            f10384a.append(((Integer) f10385b.get(enumC0705e)).intValue(), enumC0705e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m11550a(EnumC0705e enumC0705e) {
        Integer num = (Integer) f10385b.get(enumC0705e);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + enumC0705e);
    }

    /* JADX INFO: renamed from: b */
    public static EnumC0705e m11551b(int i8) {
        EnumC0705e enumC0705e = (EnumC0705e) f10384a.get(i8);
        if (enumC0705e != null) {
            return enumC0705e;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i8);
    }
}
