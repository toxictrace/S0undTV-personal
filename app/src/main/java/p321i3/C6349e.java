package p321i3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p156R2.InterfaceC2258k;

/* JADX INFO: renamed from: i3.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6349e {

    /* JADX INFO: renamed from: a */
    private final List f28196a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private final Map f28197b = new HashMap();

    /* JADX INFO: renamed from: i3.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final Class f28198a;

        /* JADX INFO: renamed from: b */
        final Class f28199b;

        /* JADX INFO: renamed from: c */
        final InterfaceC2258k f28200c;

        public a(Class cls, Class cls2, InterfaceC2258k interfaceC2258k) {
            this.f28198a = cls;
            this.f28199b = cls2;
            this.f28200c = interfaceC2258k;
        }

        /* JADX INFO: renamed from: a */
        public boolean m31364a(Class cls, Class cls2) {
            return this.f28198a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f28199b);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized List m31358c(String str) {
        List arrayList;
        try {
            if (!this.f28196a.contains(str)) {
                this.f28196a.add(str);
            }
            arrayList = (List) this.f28197b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f28197b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m31359a(String str, InterfaceC2258k interfaceC2258k, Class cls, Class cls2) {
        m31358c(str).add(new a(cls, cls2, interfaceC2258k));
    }

    /* JADX INFO: renamed from: b */
    public synchronized List m31360b(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f28196a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f28197b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.m31364a(cls, cls2)) {
                        arrayList.add(aVar.f28200c);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public synchronized List m31361d(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.f28196a.iterator();
        while (it.hasNext()) {
            List<a> list = (List) this.f28197b.get((String) it.next());
            if (list != null) {
                for (a aVar : list) {
                    if (aVar.m31364a(cls, cls2) && !arrayList.contains(aVar.f28199b)) {
                        arrayList.add(aVar.f28199b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public synchronized void m31362e(String str, InterfaceC2258k interfaceC2258k, Class cls, Class cls2) {
        m31358c(str).add(0, new a(cls, cls2, interfaceC2258k));
    }

    /* JADX INFO: renamed from: f */
    public synchronized void m31363f(List list) {
        try {
            ArrayList arrayList = new ArrayList(this.f28196a);
            this.f28196a.clear();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f28196a.add((String) it.next());
            }
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                String str = (String) obj;
                if (!list.contains(str)) {
                    this.f28196a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
