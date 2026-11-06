package p439v3;

import android.animation.ValueAnimator;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: v3.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C7489a {

    /* JADX INFO: renamed from: e */
    public static final a f32611e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final Object f32612f = new Object();

    /* JADX INFO: renamed from: g */
    private static final Object f32613g = new Object();

    /* JADX INFO: renamed from: h */
    private static final Object f32614h = new Object();

    /* JADX INFO: renamed from: i */
    private static final Object f32615i = new Object();

    /* JADX INFO: renamed from: a */
    private final ValueAnimator.AnimatorUpdateListener f32616a;

    /* JADX INFO: renamed from: b */
    private float f32617b = 1.0f;

    /* JADX INFO: renamed from: c */
    private float f32618c = 1.0f;

    /* JADX INFO: renamed from: d */
    private final IdentityHashMap f32619d = new IdentityHashMap();

    /* JADX INFO: renamed from: v3.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    public C7489a(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f32616a = animatorUpdateListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m35165a() {
        Set setEntrySet = this.f32619d.entrySet();
        AbstractC6232n.m31002d(setEntrySet, "<get-entries>(...)");
        for (Object obj : AbstractC2370p.m11089k0(setEntrySet)) {
            AbstractC6232n.m31002d(obj, "next(...)");
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            ValueAnimator valueAnimator = (ValueAnimator) entry.getValue();
            if (key != f32612f && key != f32613g && key != f32614h) {
                valueAnimator.end();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m35166b() {
        return this.f32618c;
    }

    /* JADX INFO: renamed from: c */
    public final float m35167c() {
        return this.f32617b;
    }

    /* JADX INFO: renamed from: d */
    public final void m35168d() {
        Collection collectionValues = this.f32619d.values();
        AbstractC6232n.m31002d(collectionValues, "<get-values>(...)");
        Iterator it = AbstractC2370p.m11089k0(collectionValues).iterator();
        while (it.hasNext()) {
            ((ValueAnimator) it.next()).end();
        }
    }
}
