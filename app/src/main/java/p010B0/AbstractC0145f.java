package p010B0;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p086J4.AbstractC1315o;
import p086J4.InterfaceC1306f;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: B0.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0145f {
    /* JADX INFO: renamed from: a */
    public static AbstractC1451w m450a(InterfaceC1306f interfaceC1306f, List list) {
        AbstractC1451w.a aVarM6726u = AbstractC1451w.m6726u();
        for (int i8 = 0; i8 < list.size(); i8++) {
            aVarM6726u.mo6354a(interfaceC1306f.apply((Bundle) AbstractC1315o.m5662p((Bundle) list.get(i8))));
        }
        return aVarM6726u.m6738k();
    }

    /* JADX INFO: renamed from: b */
    public static ArrayList m451b(Collection collection, InterfaceC1306f interfaceC1306f) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) interfaceC1306f.apply(it.next()));
        }
        return arrayList;
    }
}
