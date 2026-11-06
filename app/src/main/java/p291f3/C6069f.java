package p291f3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f3.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C6069f {

    /* JADX INFO: renamed from: a */
    private final List f27205a = new ArrayList();

    /* JADX INFO: renamed from: f3.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        final Class f27206a;

        /* JADX INFO: renamed from: b */
        final Class f27207b;

        /* JADX INFO: renamed from: c */
        final InterfaceC6068e f27208c;

        a(Class cls, Class cls2, InterfaceC6068e interfaceC6068e) {
            this.f27206a = cls;
            this.f27207b = cls2;
            this.f27208c = interfaceC6068e;
        }

        /* JADX INFO: renamed from: a */
        public boolean m30585a(Class cls, Class cls2) {
            return this.f27206a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f27207b);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC6068e m30582a(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C6070g.m30586b();
        }
        for (a aVar : this.f27205a) {
            if (aVar.m30585a(cls, cls2)) {
                return aVar.f27208c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* JADX INFO: renamed from: b */
    public synchronized List m30583b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a aVar : this.f27205a) {
            if (aVar.m30585a(cls, cls2) && !arrayList.contains(aVar.f27207b)) {
                arrayList.add(aVar.f27207b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m30584c(Class cls, Class cls2, InterfaceC6068e interfaceC6068e) {
        this.f27205a.add(new a(cls, cls2, interfaceC6068e));
    }
}
