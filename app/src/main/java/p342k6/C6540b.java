package p342k6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p333j6.AbstractC6496a;

/* JADX INFO: renamed from: k6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C6540b {

    /* JADX INFO: renamed from: a */
    private final Map f28812a = new HashMap();

    C6540b() {
    }

    /* JADX INFO: renamed from: a */
    int[] m31929a() {
        ArrayList arrayList = new ArrayList();
        int iIntValue = -1;
        for (Map.Entry entry : this.f28812a.entrySet()) {
            if (((Integer) entry.getValue()).intValue() > iIntValue) {
                iIntValue = ((Integer) entry.getValue()).intValue();
                arrayList.clear();
                arrayList.add((Integer) entry.getKey());
            } else if (((Integer) entry.getValue()).intValue() == iIntValue) {
                arrayList.add((Integer) entry.getKey());
            }
        }
        return AbstractC6496a.m31817b(arrayList);
    }

    /* JADX INFO: renamed from: b */
    void m31930b(int i8) {
        Integer num = (Integer) this.f28812a.get(Integer.valueOf(i8));
        if (num == null) {
            num = 0;
        }
        this.f28812a.put(Integer.valueOf(i8), Integer.valueOf(num.intValue() + 1));
    }
}
