package p200W1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p155R1.AbstractC2246y;
import p155R1.C2226e;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: W1.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2672h {
    /* JADX INFO: renamed from: a */
    public static final boolean m12608a(AbstractC2246y.e eVar, int i8, int i9) {
        AbstractC6232n.m31003e(eVar, "<this>");
        Map mapM10616e = eVar.m10616e();
        if (!mapM10616e.containsKey(Integer.valueOf(i8))) {
            return false;
        }
        Map mapI = (Map) mapM10616e.get(Integer.valueOf(i8));
        if (mapI == null) {
            mapI = AbstractC2345G.m10924i();
        }
        return mapI.containsKey(Integer.valueOf(i9));
    }

    /* JADX INFO: renamed from: b */
    public static final List m12609b(AbstractC2246y.e eVar, int i8, int i9) {
        AbstractC6232n.m31003e(eVar, "<this>");
        if (i8 == i9) {
            return AbstractC2370p.m11036j();
        }
        return m12610c(eVar, new ArrayList(), i9 > i8, i8, i9);
    }

    /* JADX INFO: renamed from: c */
    private static final List m12610c(AbstractC2246y.e eVar, List list, boolean z8, int i8, int i9) {
        int iIntValue;
        boolean z9;
        while (true) {
            if (z8) {
                if (i8 >= i9) {
                    return list;
                }
            } else if (i8 <= i9) {
                return list;
            }
            C2282n c2282nM10617f = z8 ? eVar.m10617f(i8) : eVar.m10618g(i8);
            if (c2282nM10617f == null) {
                return null;
            }
            Map map = (Map) c2282nM10617f.m10689a();
            Iterator it = ((Iterable) c2282nM10617f.m10690b()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = i8;
                    z9 = false;
                    break;
                }
                iIntValue = ((Number) it.next()).intValue();
                if (!z8) {
                    if (i9 <= iIntValue && iIntValue < i8) {
                        Object obj = map.get(Integer.valueOf(iIntValue));
                        AbstractC6232n.m31000b(obj);
                        list.add(obj);
                        z9 = true;
                        break;
                    }
                } else if (i8 + 1 <= iIntValue && iIntValue <= i9) {
                    Object obj2 = map.get(Integer.valueOf(iIntValue));
                    AbstractC6232n.m31000b(obj2);
                    list.add(obj2);
                    z9 = true;
                    break;
                }
            }
            if (!z9) {
                return null;
            }
            i8 = iIntValue;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m12611d(C2226e c2226e, int i8, int i9) {
        AbstractC6232n.m31003e(c2226e, "<this>");
        if (i8 > i9 && c2226e.f9454l) {
            return false;
        }
        Set setM10502c = c2226e.m10502c();
        return c2226e.f9453k && (setM10502c == null || !setM10502c.contains(Integer.valueOf(i8)));
    }
}
