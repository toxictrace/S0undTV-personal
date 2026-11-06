package p278e0;

import android.support.v4.media.session.AbstractC3307b;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;
import p135P.AbstractC1883a0;

/* JADX INFO: renamed from: e0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5960h implements C5955c.c {

    /* JADX INFO: renamed from: d */
    final Object f26558d;

    /* JADX INFO: renamed from: e */
    final AbstractC5961i f26559e;

    /* JADX INFO: renamed from: j */
    private float f26564j;

    /* JADX INFO: renamed from: m */
    private C5955c f26567m;

    /* JADX INFO: renamed from: n */
    public static final p f26542n = new f("translationX");

    /* JADX INFO: renamed from: o */
    public static final p f26543o = new g("translationY");

    /* JADX INFO: renamed from: p */
    public static final p f26544p = new h("translationZ");

    /* JADX INFO: renamed from: q */
    public static final p f26545q = new i("scaleX");

    /* JADX INFO: renamed from: r */
    public static final p f26546r = new j("scaleY");

    /* JADX INFO: renamed from: s */
    public static final p f26547s = new k("rotation");

    /* JADX INFO: renamed from: t */
    public static final p f26548t = new l("rotationX");

    /* JADX INFO: renamed from: u */
    public static final p f26549u = new m("rotationY");

    /* JADX INFO: renamed from: v */
    public static final p f26550v = new n("x");

    /* JADX INFO: renamed from: w */
    public static final p f26551w = new a("y");

    /* JADX INFO: renamed from: x */
    public static final p f26552x = new b("z");

    /* JADX INFO: renamed from: y */
    public static final p f26553y = new c("alpha");

    /* JADX INFO: renamed from: z */
    public static final p f26554z = new d("scrollX");

    /* JADX INFO: renamed from: A */
    public static final p f26541A = new e("scrollY");

    /* JADX INFO: renamed from: a */
    float f26555a = 0.0f;

    /* JADX INFO: renamed from: b */
    float f26556b = Float.MAX_VALUE;

    /* JADX INFO: renamed from: c */
    boolean f26557c = false;

    /* JADX INFO: renamed from: f */
    boolean f26560f = false;

    /* JADX INFO: renamed from: g */
    float f26561g = Float.MAX_VALUE;

    /* JADX INFO: renamed from: h */
    float f26562h = -Float.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    private long f26563i = 0;

    /* JADX INFO: renamed from: k */
    private final ArrayList f26565k = new ArrayList();

    /* JADX INFO: renamed from: l */
    private final ArrayList f26566l = new ArrayList();

    /* JADX INFO: renamed from: e0.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends p {
        a(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getY();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setY(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends p {
        b(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return AbstractC1883a0.m8964G(view);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            AbstractC1883a0.m9021s0(view, f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends p {
        c(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getAlpha();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setAlpha(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends p {
        d(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getScrollX();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setScrollX((int) f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends p {
        e(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getScrollY();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setScrollY((int) f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f extends p {
        f(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getTranslationX();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setTranslationX(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g extends p {
        g(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getTranslationY();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setTranslationY(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h extends p {
        h(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return AbstractC1883a0.m8961D(view);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            AbstractC1883a0.m9017q0(view, f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i extends p {
        i(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getScaleX();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setScaleX(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class j extends p {
        j(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getScaleY();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setScaleY(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k extends p {
        k(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getRotation();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setRotation(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class l extends p {
        l(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getRotationX();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setRotationX(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class m extends p {
        m(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getRotationY();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setRotationY(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class n extends p {
        n(String str) {
            super(str, null);
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo3261a(View view) {
            return view.getX();
        }

        @Override // p278e0.AbstractC5961i
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo3262b(View view, float f9) {
            view.setX(f9);
        }
    }

    /* JADX INFO: renamed from: e0.h$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class o {

        /* JADX INFO: renamed from: a */
        float f26568a;

        /* JADX INFO: renamed from: b */
        float f26569b;

        o() {
        }
    }

    /* JADX INFO: renamed from: e0.h$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class p extends AbstractC5961i {
        /* synthetic */ p(String str, f fVar) {
            this(str);
        }

        private p(String str) {
            super(str);
        }
    }

    AbstractC5960h(Object obj, AbstractC5961i abstractC5961i) {
        this.f26558d = obj;
        this.f26559e = abstractC5961i;
        if (abstractC5961i == f26547s || abstractC5961i == f26548t || abstractC5961i == f26549u) {
            this.f26564j = 0.1f;
            return;
        }
        if (abstractC5961i == f26553y) {
            this.f26564j = 0.00390625f;
        } else if (abstractC5961i == f26545q || abstractC5961i == f26546r) {
            this.f26564j = 0.002f;
        } else {
            this.f26564j = 1.0f;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m29915b(boolean z8) {
        this.f26560f = false;
        m29919c().m29904k(this);
        this.f26563i = 0L;
        this.f26557c = false;
        for (int i8 = 0; i8 < this.f26565k.size(); i8++) {
            if (this.f26565k.get(i8) != null) {
                AbstractC3307b.m14783a(this.f26565k.get(i8));
                throw null;
            }
        }
        m29917g(this.f26565k);
    }

    /* JADX INFO: renamed from: d */
    private float m29916d() {
        return this.f26559e.mo3261a(this.f26558d);
    }

    /* JADX INFO: renamed from: g */
    private static void m29917g(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m29918j() {
        if (this.f26560f) {
            return;
        }
        this.f26560f = true;
        if (!this.f26557c) {
            this.f26556b = m29916d();
        }
        float f9 = this.f26556b;
        if (f9 > this.f26561g || f9 < this.f26562h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        m29919c().m29900d(this, 0L);
    }

    @Override // p278e0.C5955c.c
    /* JADX INFO: renamed from: a */
    public boolean mo29906a(long j8) {
        long j9 = this.f26563i;
        if (j9 == 0) {
            this.f26563i = j8;
            m29922h(this.f26556b);
            return false;
        }
        long j10 = j8 - j9;
        this.f26563i = j8;
        float fM29902g = m29919c().m29902g();
        boolean zMo29924k = mo29924k(fM29902g == 0.0f ? 2147483647L : (long) (j10 / fM29902g));
        float fMin = Math.min(this.f26556b, this.f26561g);
        this.f26556b = fMin;
        float fMax = Math.max(fMin, this.f26562h);
        this.f26556b = fMax;
        m29922h(fMax);
        if (zMo29924k) {
            m29915b(false);
        }
        return zMo29924k;
    }

    /* JADX INFO: renamed from: c */
    public C5955c m29919c() {
        C5955c c5955c = this.f26567m;
        return c5955c != null ? c5955c : C5955c.m29898h();
    }

    /* JADX INFO: renamed from: e */
    float m29920e() {
        return this.f26564j * 0.75f;
    }

    /* JADX INFO: renamed from: f */
    public boolean m29921f() {
        return this.f26560f;
    }

    /* JADX INFO: renamed from: h */
    void m29922h(float f9) {
        this.f26559e.mo3262b(this.f26558d, f9);
        for (int i8 = 0; i8 < this.f26566l.size(); i8++) {
            if (this.f26566l.get(i8) != null) {
                AbstractC3307b.m14783a(this.f26566l.get(i8));
                throw null;
            }
        }
        m29917g(this.f26566l);
    }

    /* JADX INFO: renamed from: i */
    public void mo29923i() {
        if (!m29919c().m29903j()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
        }
        if (this.f26560f) {
            return;
        }
        m29918j();
    }

    /* JADX INFO: renamed from: k */
    abstract boolean mo29924k(long j8);
}
