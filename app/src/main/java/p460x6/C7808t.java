package p460x6;

import android.graphics.drawable.Drawable;
import android.util.LruCache;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.WeakHashMap;
import p169S6.AbstractC2370p;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import pl.droidsonroids.gif.C6932f;

/* JADX INFO: renamed from: x6.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7808t {

    /* JADX INFO: renamed from: c */
    public static final a f34021c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final WeakHashMap f34022d = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    private final HashMap f34023a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final LruCache f34024b = new LruCache(30);

    /* JADX INFO: renamed from: x6.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m36449a(Drawable drawable, View view) {
            AbstractC6232n.m31003e(drawable, "drawable");
            AbstractC6232n.m31003e(view, "view");
            WeakHashMap weakHashMap = C7808t.f34022d;
            Object obj = weakHashMap.get(drawable);
            Object obj2 = obj;
            if (obj == null) {
                C6932f c6932f = new C6932f(true);
                drawable.setCallback(c6932f);
                weakHashMap.put(drawable, c6932f);
                obj2 = c6932f;
            }
            ((C6932f) obj2).m32950a(view);
        }

        /* JADX INFO: renamed from: b */
        public final void m36450b(Drawable drawable, View view) {
            AbstractC6232n.m31003e(drawable, "drawable");
            AbstractC6232n.m31003e(view, "view");
            C6932f c6932f = (C6932f) C7808t.f34022d.get(drawable);
            if (c6932f != null) {
                c6932f.m32951b(view);
            }
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: x6.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        Drawable mo36194a();
    }

    /* JADX INFO: renamed from: c */
    public static final void m36445c(Drawable drawable, View view) {
        f34021c.m36449a(drawable, view);
    }

    /* JADX INFO: renamed from: d */
    public static final void m36446d(Drawable drawable, View view) {
        f34021c.m36450b(drawable, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final boolean m36447f(WeakReference weakReference) {
        AbstractC6232n.m31003e(weakReference, "it");
        return weakReference.get() == null;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized Drawable m36448e(String str, b bVar) {
        Drawable drawable;
        AbstractC6232n.m31003e(str, "key");
        AbstractC6232n.m31003e(bVar, "loader");
        WeakReference weakReference = (WeakReference) this.f34023a.get(str);
        if (weakReference != null && (drawable = (Drawable) weakReference.get()) != null) {
            this.f34024b.put(str, drawable);
            return drawable;
        }
        Drawable drawableMo36194a = bVar.mo36194a();
        if (drawableMo36194a == null) {
            return null;
        }
        Collection collectionValues = this.f34023a.values();
        AbstractC6232n.m31002d(collectionValues, "<get-values>(...)");
        AbstractC2370p.m11052B(collectionValues, new InterfaceC6123l() { // from class: x6.s
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return Boolean.valueOf(C7808t.m36447f((WeakReference) obj));
            }
        });
        this.f34023a.put(str, new WeakReference(drawableMo36194a));
        this.f34024b.put(str, drawableMo36194a);
        return drawableMo36194a;
    }
}
