package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC3816m;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p336k0.C6508c;

/* JADX INFO: renamed from: androidx.fragment.app.x */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3609x {

    /* JADX INFO: renamed from: a */
    private final AbstractC3598m f15875a;

    /* JADX INFO: renamed from: b */
    private final ClassLoader f15876b;

    /* JADX INFO: renamed from: d */
    int f15878d;

    /* JADX INFO: renamed from: e */
    int f15879e;

    /* JADX INFO: renamed from: f */
    int f15880f;

    /* JADX INFO: renamed from: g */
    int f15881g;

    /* JADX INFO: renamed from: h */
    int f15882h;

    /* JADX INFO: renamed from: i */
    boolean f15883i;

    /* JADX INFO: renamed from: k */
    String f15885k;

    /* JADX INFO: renamed from: l */
    int f15886l;

    /* JADX INFO: renamed from: m */
    CharSequence f15887m;

    /* JADX INFO: renamed from: n */
    int f15888n;

    /* JADX INFO: renamed from: o */
    CharSequence f15889o;

    /* JADX INFO: renamed from: p */
    ArrayList f15890p;

    /* JADX INFO: renamed from: q */
    ArrayList f15891q;

    /* JADX INFO: renamed from: s */
    ArrayList f15893s;

    /* JADX INFO: renamed from: c */
    ArrayList f15877c = new ArrayList();

    /* JADX INFO: renamed from: j */
    boolean f15884j = true;

    /* JADX INFO: renamed from: r */
    boolean f15892r = false;

    /* JADX INFO: renamed from: androidx.fragment.app.x$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        int f15894a;

        /* JADX INFO: renamed from: b */
        ComponentCallbacksC3594i f15895b;

        /* JADX INFO: renamed from: c */
        boolean f15896c;

        /* JADX INFO: renamed from: d */
        int f15897d;

        /* JADX INFO: renamed from: e */
        int f15898e;

        /* JADX INFO: renamed from: f */
        int f15899f;

        /* JADX INFO: renamed from: g */
        int f15900g;

        /* JADX INFO: renamed from: h */
        AbstractC3816m.b f15901h;

        /* JADX INFO: renamed from: i */
        AbstractC3816m.b f15902i;

        a() {
        }

        a(int i8, ComponentCallbacksC3594i componentCallbacksC3594i) {
            this.f15894a = i8;
            this.f15895b = componentCallbacksC3594i;
            this.f15896c = false;
            AbstractC3816m.b bVar = AbstractC3816m.b.RESUMED;
            this.f15901h = bVar;
            this.f15902i = bVar;
        }

        a(int i8, ComponentCallbacksC3594i componentCallbacksC3594i, boolean z8) {
            this.f15894a = i8;
            this.f15895b = componentCallbacksC3594i;
            this.f15896c = z8;
            AbstractC3816m.b bVar = AbstractC3816m.b.RESUMED;
            this.f15901h = bVar;
            this.f15902i = bVar;
        }
    }

    AbstractC3609x(AbstractC3598m abstractC3598m, ClassLoader classLoader) {
        this.f15875a = abstractC3598m;
        this.f15876b = classLoader;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC3609x m17518b(int i8, ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        mo17055l(i8, componentCallbacksC3594i, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: c */
    AbstractC3609x m17519c(ViewGroup viewGroup, ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        componentCallbacksC3594i.f15677U = viewGroup;
        return m17518b(viewGroup.getId(), componentCallbacksC3594i, str);
    }

    /* JADX INFO: renamed from: d */
    public AbstractC3609x m17520d(ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        mo17055l(0, componentCallbacksC3594i, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: e */
    void m17521e(a aVar) {
        this.f15877c.add(aVar);
        aVar.f15897d = this.f15878d;
        aVar.f15898e = this.f15879e;
        aVar.f15899f = this.f15880f;
        aVar.f15900g = this.f15881g;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC3609x m17522f(String str) {
        if (!this.f15884j) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.f15883i = true;
        this.f15885k = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo17051g();

    /* JADX INFO: renamed from: h */
    public abstract int mo17052h();

    /* JADX INFO: renamed from: i */
    public abstract void mo17053i();

    /* JADX INFO: renamed from: j */
    public abstract void mo17054j();

    /* JADX INFO: renamed from: k */
    public AbstractC3609x m17523k() {
        if (this.f15883i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f15884j = false;
        return this;
    }

    /* JADX INFO: renamed from: l */
    void mo17055l(int i8, ComponentCallbacksC3594i componentCallbacksC3594i, String str, int i9) {
        String str2 = componentCallbacksC3594i.f15687e0;
        if (str2 != null) {
            C6508c.m31855f(componentCallbacksC3594i, str2);
        }
        Class<?> cls = componentCallbacksC3594i.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = componentCallbacksC3594i.f15669M;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + componentCallbacksC3594i + ": was " + componentCallbacksC3594i.f15669M + " now " + str);
            }
            componentCallbacksC3594i.f15669M = str;
        }
        if (i8 != 0) {
            if (i8 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + componentCallbacksC3594i + " with tag " + str + " to container view with no id");
            }
            int i10 = componentCallbacksC3594i.f15667K;
            if (i10 != 0 && i10 != i8) {
                throw new IllegalStateException("Can't change container ID of fragment " + componentCallbacksC3594i + ": was " + componentCallbacksC3594i.f15667K + " now " + i8);
            }
            componentCallbacksC3594i.f15667K = i8;
            componentCallbacksC3594i.f15668L = i8;
        }
        m17521e(new a(i9, componentCallbacksC3594i));
    }

    /* JADX INFO: renamed from: m */
    public AbstractC3609x mo17056m(ComponentCallbacksC3594i componentCallbacksC3594i) {
        m17521e(new a(3, componentCallbacksC3594i));
        return this;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC3609x m17524n(int i8, ComponentCallbacksC3594i componentCallbacksC3594i) {
        return m17525o(i8, componentCallbacksC3594i, null);
    }

    /* JADX INFO: renamed from: o */
    public AbstractC3609x m17525o(int i8, ComponentCallbacksC3594i componentCallbacksC3594i, String str) {
        if (i8 == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        mo17055l(i8, componentCallbacksC3594i, str, 2);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public AbstractC3609x m17526p(boolean z8) {
        this.f15892r = z8;
        return this;
    }
}
