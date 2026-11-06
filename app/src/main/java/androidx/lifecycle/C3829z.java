package androidx.lifecycle;

import java.util.HashMap;
import java.util.Map;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: androidx.lifecycle.z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C3829z {

    /* JADX INFO: renamed from: a */
    private final Map f17341a = new HashMap();

    /* JADX INFO: renamed from: a */
    public boolean m19065a(String str, int i8) {
        AbstractC6232n.m31003e(str, "name");
        Integer num = (Integer) this.f17341a.get(str);
        int iIntValue = num != null ? num.intValue() : 0;
        boolean z8 = (iIntValue & i8) != 0;
        this.f17341a.put(str, Integer.valueOf(i8 | iIntValue));
        return !z8;
    }
}
