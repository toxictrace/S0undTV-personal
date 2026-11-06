package p286e8;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import p169S6.C2363i;
import p276d8.AbstractC5932l;
import p276d8.C5906U;
import p276d8.C5931k;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6028d {
    /* JADX INFO: renamed from: a */
    public static final void m30428a(AbstractC5932l abstractC5932l, C5906U c5906u, boolean z8) {
        AbstractC6232n.m31003e(abstractC5932l, "<this>");
        AbstractC6232n.m31003e(c5906u, "dir");
        C2363i c2363i = new C2363i();
        for (C5906U c5906uM29605o = c5906u; c5906uM29605o != null && !abstractC5932l.m29837O(c5906uM29605o); c5906uM29605o = c5906uM29605o.m29605o()) {
            c2363i.addFirst(c5906uM29605o);
        }
        if (z8 && c2363i.isEmpty()) {
            throw new IOException(c5906u + " already exists.");
        }
        Iterator<E> it = c2363i.iterator();
        while (it.hasNext()) {
            AbstractC5932l.m29836r(abstractC5932l, (C5906U) it.next(), false, 2, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m30429b(AbstractC5932l abstractC5932l, C5906U c5906u) {
        AbstractC6232n.m31003e(abstractC5932l, "<this>");
        AbstractC6232n.m31003e(c5906u, "path");
        return abstractC5932l.mo29559Y(c5906u) != null;
    }

    /* JADX INFO: renamed from: c */
    public static final C5931k m30430c(AbstractC5932l abstractC5932l, C5906U c5906u) throws FileNotFoundException {
        AbstractC6232n.m31003e(abstractC5932l, "<this>");
        AbstractC6232n.m31003e(c5906u, "path");
        C5931k c5931kMo29559Y = abstractC5932l.mo29559Y(c5906u);
        if (c5931kMo29559Y != null) {
            return c5931kMo29559Y;
        }
        throw new FileNotFoundException("no such file: " + c5906u);
    }
}
