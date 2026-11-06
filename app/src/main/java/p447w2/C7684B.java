package p447w2;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p084J2.C1272k;
import p126O.AbstractC1766d;
import p408s.C7162b;

/* JADX INFO: renamed from: w2.B */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7684B {

    /* JADX INFO: renamed from: a */
    private boolean f32986a = false;

    /* JADX INFO: renamed from: b */
    private final Set f32987b = new C7162b();

    /* JADX INFO: renamed from: c */
    private final Map f32988c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Comparator f32989d = new a();

    /* JADX INFO: renamed from: w2.B$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Comparator {
        a() {
        }

        /* JADX INFO: renamed from: a */
        public int m35366a(AbstractC1766d abstractC1766d, AbstractC1766d abstractC1766d2) {
            throw null;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            AbstractC3307b.m14783a(obj);
            AbstractC3307b.m14783a(obj2);
            return m35366a(null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35364a(String str, float f9) {
        if (this.f32986a) {
            C1272k c1272k = (C1272k) this.f32988c.get(str);
            if (c1272k == null) {
                c1272k = new C1272k();
                this.f32988c.put(str, c1272k);
            }
            c1272k.m5490a(f9);
            if (str.equals("__container")) {
                Iterator it = this.f32987b.iterator();
                if (it.hasNext()) {
                    AbstractC3307b.m14783a(it.next());
                    throw null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m35365b(boolean z8) {
        this.f32986a = z8;
    }
}
