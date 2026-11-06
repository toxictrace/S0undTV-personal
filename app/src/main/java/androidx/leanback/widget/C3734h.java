package androidx.leanback.widget;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: androidx.leanback.widget.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3734h extends AbstractC3729e0 {

    /* JADX INFO: renamed from: a */
    private final ArrayList f16927a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final HashMap f16928b = new HashMap();

    @Override // androidx.leanback.widget.AbstractC3729e0
    /* JADX INFO: renamed from: a */
    public AbstractC3727d0 mo17673a(Object obj) {
        Object obj2;
        AbstractC3727d0 abstractC3727d0Mo17673a;
        if (obj == null) {
            return null;
        }
        Class<?> superclass = obj.getClass();
        do {
            obj2 = this.f16928b.get(superclass);
            if ((obj2 instanceof AbstractC3729e0) && (abstractC3727d0Mo17673a = ((AbstractC3729e0) obj2).mo17673a(obj)) != null) {
                return abstractC3727d0Mo17673a;
            }
            superclass = superclass.getSuperclass();
            if (obj2 != null) {
                break;
            }
        } while (superclass != null);
        return (AbstractC3727d0) obj2;
    }

    @Override // androidx.leanback.widget.AbstractC3729e0
    /* JADX INFO: renamed from: b */
    public AbstractC3727d0[] mo17674b() {
        ArrayList arrayList = this.f16927a;
        return (AbstractC3727d0[]) arrayList.toArray(new AbstractC3727d0[arrayList.size()]);
    }

    /* JADX INFO: renamed from: c */
    public C3734h m18593c(Class cls, AbstractC3727d0 abstractC3727d0) {
        this.f16928b.put(cls, abstractC3727d0);
        if (!this.f16927a.contains(abstractC3727d0)) {
            this.f16927a.add(abstractC3727d0);
        }
        return this;
    }
}
