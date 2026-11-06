package p424t6;

import android.graphics.Rect;
import android.util.Log;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p415s6.C7266q;

/* JADX INFO: renamed from: t6.q */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7373q {

    /* JADX INFO: renamed from: a */
    private static final String f31903a = "q";

    /* JADX INFO: renamed from: t6.q$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C7266q f31904n;

        a(C7266q c7266q) {
            this.f31904n = c7266q;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C7266q c7266q, C7266q c7266q2) {
            return Float.compare(AbstractC7373q.this.mo34695c(c7266q2, this.f31904n), AbstractC7373q.this.mo34695c(c7266q, this.f31904n));
        }
    }

    /* JADX INFO: renamed from: a */
    public List m34703a(List list, C7266q c7266q) {
        if (c7266q == null) {
            return list;
        }
        Collections.sort(list, new a(c7266q));
        return list;
    }

    /* JADX INFO: renamed from: b */
    public C7266q m34704b(List list, C7266q c7266q) {
        List listM34703a = m34703a(list, c7266q);
        String str = f31903a;
        Log.i(str, "Viewfinder size: " + c7266q);
        Log.i(str, "Preview in order of preference: " + listM34703a);
        return (C7266q) listM34703a.get(0);
    }

    /* JADX INFO: renamed from: c */
    protected abstract float mo34695c(C7266q c7266q, C7266q c7266q2);

    /* JADX INFO: renamed from: d */
    public abstract Rect mo34696d(C7266q c7266q, C7266q c7266q2);
}
