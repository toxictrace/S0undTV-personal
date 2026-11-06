package androidx.leanback.widget;

import android.util.Property;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: androidx.leanback.widget.Z */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3719Z {

    /* JADX INFO: renamed from: a */
    final List f16823a;

    /* JADX INFO: renamed from: b */
    final List f16824b;

    /* JADX INFO: renamed from: c */
    private int[] f16825c;

    /* JADX INFO: renamed from: d */
    private float[] f16826d;

    /* JADX INFO: renamed from: e */
    private final List f16827e;

    /* JADX INFO: renamed from: androidx.leanback.widget.Z$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends Property {

        /* JADX INFO: renamed from: a */
        private final int f16828a;

        public a(String str, int i8) {
            super(Integer.class, str);
            this.f16828a = i8;
        }

        /* JADX INFO: renamed from: a */
        public final c m18517a(int i8) {
            return new b(this, i8, 0.0f);
        }

        /* JADX INFO: renamed from: b */
        public final c m18518b(float f9) {
            return new b(this, 0, f9);
        }

        /* JADX INFO: renamed from: c */
        public final c m18519c() {
            return new b(this, 0, 1.0f);
        }

        /* JADX INFO: renamed from: d */
        public final c m18520d() {
            return new b(this, 0);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final Integer get(AbstractC3719Z abstractC3719Z) {
            return Integer.valueOf(abstractC3719Z.m18509e(this.f16828a));
        }

        /* JADX INFO: renamed from: f */
        public final int m18522f() {
            return this.f16828a;
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void set(AbstractC3719Z abstractC3719Z, Integer num) {
            abstractC3719Z.m18513i(this.f16828a, num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.Z$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b extends c {

        /* JADX INFO: renamed from: b */
        private final int f16829b;

        /* JADX INFO: renamed from: c */
        private final float f16830c;

        b(a aVar, int i8) {
            this(aVar, i8, 0.0f);
        }

        /* JADX INFO: renamed from: b */
        final int m18524b(AbstractC3719Z abstractC3719Z) {
            return this.f16830c == 0.0f ? this.f16829b : this.f16829b + Math.round(abstractC3719Z.mo18510f() * this.f16830c);
        }

        b(a aVar, int i8, float f9) {
            super(aVar);
            this.f16829b = i8;
            this.f16830c = f9;
        }
    }

    /* JADX INFO: renamed from: androidx.leanback.widget.Z$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private final Object f16831a;

        public c(Object obj) {
            this.f16831a = obj;
        }

        /* JADX INFO: renamed from: a */
        public Object m18525a() {
            return this.f16831a;
        }
    }

    public AbstractC3719Z() {
        ArrayList arrayList = new ArrayList();
        this.f16823a = arrayList;
        this.f16824b = Collections.unmodifiableList(arrayList);
        this.f16825c = new int[4];
        this.f16826d = new float[4];
        this.f16827e = new ArrayList(4);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3721a0 m18505a(c... cVarArr) {
        AbstractC3721a0 bVar = cVarArr[0].m18525a() instanceof a ? new AbstractC3721a0.b() : new AbstractC3721a0.a();
        bVar.m18538e(cVarArr);
        this.f16827e.add(bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: b */
    public final Property m18506b(String str) {
        int size = this.f16823a.size();
        Property propertyMo18507c = mo18507c(str, size);
        if (!(propertyMo18507c instanceof a)) {
            throw new IllegalArgumentException("Invalid Property type");
        }
        int length = this.f16825c.length;
        if (length == size) {
            int[] iArr = new int[length * 2];
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = this.f16825c[i8];
            }
            this.f16825c = iArr;
        }
        this.f16825c[size] = Integer.MAX_VALUE;
        this.f16823a.add(propertyMo18507c);
        return propertyMo18507c;
    }

    /* JADX INFO: renamed from: c */
    public abstract Property mo18507c(String str, int i8);

    /* JADX INFO: renamed from: d */
    final float m18508d(int i8) {
        return this.f16826d[i8];
    }

    /* JADX INFO: renamed from: e */
    final int m18509e(int i8) {
        return this.f16825c[i8];
    }

    /* JADX INFO: renamed from: f */
    public abstract float mo18510f();

    /* JADX INFO: renamed from: g */
    public final List m18511g() {
        return this.f16824b;
    }

    /* JADX INFO: renamed from: h */
    public void m18512h(AbstractC3721a0 abstractC3721a0) {
        this.f16827e.remove(abstractC3721a0);
    }

    /* JADX INFO: renamed from: i */
    final void m18513i(int i8, int i9) {
        if (i8 >= this.f16823a.size()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f16825c[i8] = i9;
    }

    /* JADX INFO: renamed from: j */
    public void mo18514j() {
        for (int i8 = 0; i8 < this.f16827e.size(); i8++) {
            ((AbstractC3721a0) this.f16827e.get(i8)).m18537d(this);
        }
    }

    /* JADX INFO: renamed from: k */
    final void m18515k() {
        if (this.f16823a.size() < 2) {
            return;
        }
        float fM18508d = m18508d(0);
        int i8 = 1;
        while (i8 < this.f16823a.size()) {
            float fM18508d2 = m18508d(i8);
            if (fM18508d2 < fM18508d) {
                Integer numValueOf = Integer.valueOf(i8);
                String name = ((Property) this.f16823a.get(i8)).getName();
                int i9 = i8 - 1;
                throw new IllegalStateException(String.format("Parallax Property[%d]\"%s\" is smaller than Property[%d]\"%s\"", numValueOf, name, Integer.valueOf(i9), ((Property) this.f16823a.get(i9)).getName()));
            }
            if (fM18508d == -3.4028235E38f && fM18508d2 == Float.MAX_VALUE) {
                int i10 = i8 - 1;
                throw new IllegalStateException(String.format("Parallax Property[%d]\"%s\" is UNKNOWN_BEFORE and Property[%d]\"%s\" is UNKNOWN_AFTER", Integer.valueOf(i10), ((Property) this.f16823a.get(i10)).getName(), Integer.valueOf(i8), ((Property) this.f16823a.get(i8)).getName()));
            }
            i8++;
            fM18508d = fM18508d2;
        }
    }

    /* JADX INFO: renamed from: l */
    void m18516l() {
        if (this.f16823a.size() < 2) {
            return;
        }
        int iM18509e = m18509e(0);
        int i8 = 1;
        while (i8 < this.f16823a.size()) {
            int iM18509e2 = m18509e(i8);
            if (iM18509e2 < iM18509e) {
                Integer numValueOf = Integer.valueOf(i8);
                String name = ((Property) this.f16823a.get(i8)).getName();
                int i9 = i8 - 1;
                throw new IllegalStateException(String.format("Parallax Property[%d]\"%s\" is smaller than Property[%d]\"%s\"", numValueOf, name, Integer.valueOf(i9), ((Property) this.f16823a.get(i9)).getName()));
            }
            if (iM18509e == Integer.MIN_VALUE && iM18509e2 == Integer.MAX_VALUE) {
                int i10 = i8 - 1;
                throw new IllegalStateException(String.format("Parallax Property[%d]\"%s\" is UNKNOWN_BEFORE and Property[%d]\"%s\" is UNKNOWN_AFTER", Integer.valueOf(i10), ((Property) this.f16823a.get(i10)).getName(), Integer.valueOf(i8), ((Property) this.f16823a.get(i8)).getName()));
            }
            i8++;
            iM18509e = iM18509e2;
        }
    }
}
