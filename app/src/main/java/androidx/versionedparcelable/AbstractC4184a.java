package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p310h2.InterfaceC6256a;
import p408s.C7161a;

/* JADX INFO: renamed from: androidx.versionedparcelable.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4184a {

    /* JADX INFO: renamed from: a */
    protected final C7161a f19604a;

    /* JADX INFO: renamed from: b */
    protected final C7161a f19605b;

    /* JADX INFO: renamed from: c */
    protected final C7161a f19606c;

    public AbstractC4184a(C7161a c7161a, C7161a c7161a2, C7161a c7161a3) {
        this.f19604a = c7161a;
        this.f19605b = c7161a2;
        this.f19606c = c7161a3;
    }

    /* JADX INFO: renamed from: N */
    private void m21945N(InterfaceC6256a interfaceC6256a) {
        try {
            mo21957I(m21946c(interfaceC6256a.getClass()).getName());
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException(interfaceC6256a.getClass().getSimpleName() + " does not have a Parcelizer", e9);
        }
    }

    /* JADX INFO: renamed from: c */
    private Class m21946c(Class cls) throws ClassNotFoundException {
        Class cls2 = (Class) this.f19606c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f19606c.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: d */
    private Method m21947d(String str) throws NoSuchMethodException {
        Method method = (Method) this.f19604a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC4184a.class.getClassLoader()).getDeclaredMethod("read", AbstractC4184a.class);
        this.f19604a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private Method m21948e(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        Method method = (Method) this.f19605b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM21946c = m21946c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM21946c.getDeclaredMethod("write", cls, AbstractC4184a.class);
        this.f19605b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: A */
    protected abstract void mo21949A(byte[] bArr);

    /* JADX INFO: renamed from: B */
    public void m21950B(byte[] bArr, int i8) {
        mo21981w(i8);
        mo21949A(bArr);
    }

    /* JADX INFO: renamed from: C */
    protected abstract void mo21951C(CharSequence charSequence);

    /* JADX INFO: renamed from: D */
    public void m21952D(CharSequence charSequence, int i8) {
        mo21981w(i8);
        mo21951C(charSequence);
    }

    /* JADX INFO: renamed from: E */
    protected abstract void mo21953E(int i8);

    /* JADX INFO: renamed from: F */
    public void m21954F(int i8, int i9) {
        mo21981w(i9);
        mo21953E(i8);
    }

    /* JADX INFO: renamed from: G */
    protected abstract void mo21955G(Parcelable parcelable);

    /* JADX INFO: renamed from: H */
    public void m21956H(Parcelable parcelable, int i8) {
        mo21981w(i8);
        mo21955G(parcelable);
    }

    /* JADX INFO: renamed from: I */
    protected abstract void mo21957I(String str);

    /* JADX INFO: renamed from: J */
    public void m21958J(String str, int i8) {
        mo21981w(i8);
        mo21957I(str);
    }

    /* JADX INFO: renamed from: K */
    protected void m21959K(InterfaceC6256a interfaceC6256a, AbstractC4184a abstractC4184a) {
        try {
            m21948e(interfaceC6256a.getClass()).invoke(null, interfaceC6256a, abstractC4184a);
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e9);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e11);
        } catch (InvocationTargetException e12) {
            if (!(e12.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e12);
            }
            throw ((RuntimeException) e12.getCause());
        }
    }

    /* JADX INFO: renamed from: L */
    protected void m21960L(InterfaceC6256a interfaceC6256a) {
        if (interfaceC6256a == null) {
            mo21957I(null);
            return;
        }
        m21945N(interfaceC6256a);
        AbstractC4184a abstractC4184aMo21963b = mo21963b();
        m21959K(interfaceC6256a, abstractC4184aMo21963b);
        abstractC4184aMo21963b.mo21962a();
    }

    /* JADX INFO: renamed from: M */
    public void m21961M(InterfaceC6256a interfaceC6256a, int i8) {
        mo21981w(i8);
        m21960L(interfaceC6256a);
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo21962a();

    /* JADX INFO: renamed from: b */
    protected abstract AbstractC4184a mo21963b();

    /* JADX INFO: renamed from: f */
    public boolean m21964f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    protected abstract boolean mo21965g();

    /* JADX INFO: renamed from: h */
    public boolean m21966h(boolean z8, int i8) {
        return !mo21971m(i8) ? z8 : mo21965g();
    }

    /* JADX INFO: renamed from: i */
    protected abstract byte[] mo21967i();

    /* JADX INFO: renamed from: j */
    public byte[] m21968j(byte[] bArr, int i8) {
        return !mo21971m(i8) ? bArr : mo21967i();
    }

    /* JADX INFO: renamed from: k */
    protected abstract CharSequence mo21969k();

    /* JADX INFO: renamed from: l */
    public CharSequence m21970l(CharSequence charSequence, int i8) {
        return !mo21971m(i8) ? charSequence : mo21969k();
    }

    /* JADX INFO: renamed from: m */
    protected abstract boolean mo21971m(int i8);

    /* JADX INFO: renamed from: n */
    protected InterfaceC6256a m21972n(String str, AbstractC4184a abstractC4184a) {
        try {
            return (InterfaceC6256a) m21947d(str).invoke(null, abstractC4184a);
        } catch (ClassNotFoundException e9) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e9);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e11);
        } catch (InvocationTargetException e12) {
            if (e12.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e12.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e12);
        }
    }

    /* JADX INFO: renamed from: o */
    protected abstract int mo21973o();

    /* JADX INFO: renamed from: p */
    public int m21974p(int i8, int i9) {
        return !mo21971m(i9) ? i8 : mo21973o();
    }

    /* JADX INFO: renamed from: q */
    protected abstract Parcelable mo21975q();

    /* JADX INFO: renamed from: r */
    public Parcelable m21976r(Parcelable parcelable, int i8) {
        return !mo21971m(i8) ? parcelable : mo21975q();
    }

    /* JADX INFO: renamed from: s */
    protected abstract String mo21977s();

    /* JADX INFO: renamed from: t */
    public String m21978t(String str, int i8) {
        return !mo21971m(i8) ? str : mo21977s();
    }

    /* JADX INFO: renamed from: u */
    protected InterfaceC6256a m21979u() {
        String strMo21977s = mo21977s();
        if (strMo21977s == null) {
            return null;
        }
        return m21972n(strMo21977s, mo21963b());
    }

    /* JADX INFO: renamed from: v */
    public InterfaceC6256a m21980v(InterfaceC6256a interfaceC6256a, int i8) {
        return !mo21971m(i8) ? interfaceC6256a : m21979u();
    }

    /* JADX INFO: renamed from: w */
    protected abstract void mo21981w(int i8);

    /* JADX INFO: renamed from: y */
    protected abstract void mo21983y(boolean z8);

    /* JADX INFO: renamed from: z */
    public void m21984z(boolean z8, int i8) {
        mo21981w(i8);
        mo21983y(z8);
    }

    /* JADX INFO: renamed from: x */
    public void m21982x(boolean z8, boolean z9) {
    }
}
