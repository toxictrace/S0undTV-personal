package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3545t extends AbstractC3514a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC3545t> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected C3527g0 unknownFields = C3527g0.m16405c();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class a extends AbstractC3514a.a {

        /* JADX INFO: renamed from: n */
        private final AbstractC3545t f15402n;

        /* JADX INFO: renamed from: o */
        protected AbstractC3545t f15403o;

        protected a(AbstractC3545t abstractC3545t) {
            this.f15402n = abstractC3545t;
            if (abstractC3545t.m16767C()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f15403o = m16787t();
        }

        /* JADX INFO: renamed from: s */
        private static void m16786s(Object obj, Object obj2) {
            C3508U.m16140a().m16143d(obj).mo16122a(obj, obj2);
        }

        /* JADX INFO: renamed from: t */
        private AbstractC3545t m16787t() {
            return this.f15402n.m16771I();
        }

        /* JADX INFO: renamed from: i */
        public final AbstractC3545t m16788i() {
            AbstractC3545t abstractC3545tMo16055r = mo16055r();
            if (abstractC3545tMo16055r.m16766A()) {
                return abstractC3545tMo16055r;
            }
            throw AbstractC3514a.a.m16198h(abstractC3545tMo16055r);
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3498J.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public AbstractC3545t mo16055r() {
            if (!this.f15403o.m16767C()) {
                return this.f15403o;
            }
            this.f15403o.m16768D();
            return this.f15403o;
        }

        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public a clone() {
            a aVarMo16054d = mo16056a().mo16054d();
            aVarMo16054d.f15403o = mo16055r();
            return aVarMo16054d;
        }

        /* JADX INFO: renamed from: o */
        protected final void m16791o() {
            if (this.f15403o.m16767C()) {
                return;
            }
            m16792p();
        }

        /* JADX INFO: renamed from: p */
        protected void m16792p() {
            AbstractC3545t abstractC3545tM16787t = m16787t();
            m16786s(abstractC3545tM16787t, this.f15403o);
            this.f15403o = abstractC3545tM16787t;
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC3499K
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public AbstractC3545t mo16056a() {
            return this.f15402n;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    protected static class b extends AbstractC3516b {

        /* JADX INFO: renamed from: b */
        private final AbstractC3545t f15404b;

        public b(AbstractC3545t abstractC3545t) {
            this.f15404b = abstractC3545t;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends AbstractC3534k {
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.t$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public enum d {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    /* JADX INFO: renamed from: B */
    protected static final boolean m16755B(AbstractC3545t abstractC3545t, boolean z8) {
        byte bByteValue = ((Byte) abstractC3545t.m16779p(d.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo16125d = C3508U.m16140a().m16143d(abstractC3545t).mo16125d(abstractC3545t);
        if (z8) {
            abstractC3545t.m16780q(d.SET_MEMOIZED_IS_INITIALIZED, zMo16125d ? abstractC3545t : null);
        }
        return zMo16125d;
    }

    /* JADX INFO: renamed from: F */
    protected static AbstractC3546u.b m16756F(AbstractC3546u.b bVar) {
        int size = bVar.size();
        return bVar.mo16148k(size == 0 ? 10 : size * 2);
    }

    /* JADX INFO: renamed from: H */
    protected static Object m16757H(InterfaceC3498J interfaceC3498J, String str, Object[] objArr) {
        return new C3510W(interfaceC3498J, str, objArr);
    }

    /* JADX INFO: renamed from: J */
    protected static AbstractC3545t m16758J(AbstractC3545t abstractC3545t, InputStream inputStream) {
        return m16761j(m16759K(abstractC3545t, AbstractC3526g.m16340g(inputStream), C3538m.m16712b()));
    }

    /* JADX INFO: renamed from: K */
    static AbstractC3545t m16759K(AbstractC3545t abstractC3545t, AbstractC3526g abstractC3526g, C3538m c3538m) throws C3547v {
        AbstractC3545t abstractC3545tM16771I = abstractC3545t.m16771I();
        try {
            InterfaceC3512Y interfaceC3512YM16143d = C3508U.m16140a().m16143d(abstractC3545tM16771I);
            interfaceC3512YM16143d.mo16123b(abstractC3545tM16771I, C3528h.m16422O(abstractC3526g), c3538m);
            interfaceC3512YM16143d.mo16124c(abstractC3545tM16771I);
            return abstractC3545tM16771I;
        } catch (C3523e0 e9) {
            throw e9.m16292a().m16814k(abstractC3545tM16771I);
        } catch (C3547v e10) {
            e = e10;
            if (e.m16812a()) {
                e = new C3547v(e);
            }
            throw e.m16814k(abstractC3545tM16771I);
        } catch (IOException e11) {
            if (e11.getCause() instanceof C3547v) {
                throw ((C3547v) e11.getCause());
            }
            throw new C3547v(e11).m16814k(abstractC3545tM16771I);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof C3547v) {
                throw ((C3547v) e12.getCause());
            }
            throw e12;
        }
    }

    /* JADX INFO: renamed from: L */
    protected static void m16760L(Class cls, AbstractC3545t abstractC3545t) {
        abstractC3545t.m16769E();
        defaultInstanceMap.put(cls, abstractC3545t);
    }

    /* JADX INFO: renamed from: j */
    private static AbstractC3545t m16761j(AbstractC3545t abstractC3545t) throws C3547v {
        if (abstractC3545t == null || abstractC3545t.m16766A()) {
            return abstractC3545t;
        }
        throw abstractC3545t.m16194g().m16292a().m16814k(abstractC3545t);
    }

    /* JADX INFO: renamed from: n */
    private int m16762n(InterfaceC3512Y interfaceC3512Y) {
        return interfaceC3512Y == null ? C3508U.m16140a().m16143d(this).mo16128g(this) : interfaceC3512Y.mo16128g(this);
    }

    /* JADX INFO: renamed from: t */
    protected static AbstractC3546u.b m16763t() {
        return C3509V.m16145e();
    }

    /* JADX INFO: renamed from: u */
    static AbstractC3545t m16764u(Class cls) {
        AbstractC3545t abstractC3545t = defaultInstanceMap.get(cls);
        if (abstractC3545t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC3545t = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e9) {
                throw new IllegalStateException("Class initialization cannot fail.", e9);
            }
        }
        if (abstractC3545t != null) {
            return abstractC3545t;
        }
        AbstractC3545t abstractC3545tMo16056a = ((AbstractC3545t) AbstractC3531i0.m16581i(cls)).mo16056a();
        if (abstractC3545tMo16056a == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC3545tMo16056a);
        return abstractC3545tMo16056a;
    }

    /* JADX INFO: renamed from: z */
    static Object m16765z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e9);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: A */
    public final boolean m16766A() {
        return m16755B(this, true);
    }

    /* JADX INFO: renamed from: C */
    boolean m16767C() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: D */
    protected void m16768D() {
        C3508U.m16140a().m16143d(this).mo16124c(this);
        m16769E();
    }

    /* JADX INFO: renamed from: E */
    void m16769E() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3498J
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final a mo16054d() {
        return (a) m16779p(d.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: I */
    AbstractC3545t m16771I() {
        return (AbstractC3545t) m16779p(d.NEW_MUTABLE_INSTANCE);
    }

    /* JADX INFO: renamed from: M */
    void m16772M(int i8) {
        this.memoizedHashCode = i8;
    }

    /* JADX INFO: renamed from: N */
    void m16773N(int i8) {
        if (i8 >= 0) {
            this.memoizedSerializedSize = (i8 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i8);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3498J
    /* JADX INFO: renamed from: b */
    public int mo16052b() {
        return mo16193f(null);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3498J
    /* JADX INFO: renamed from: c */
    public void mo16053c(AbstractC3530i abstractC3530i) {
        C3508U.m16140a().m16143d(this).mo16126e(this, C3532j.m16618P(abstractC3530i));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return C3508U.m16140a().m16143d(this).mo16127f(this, (AbstractC3545t) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3514a
    /* JADX INFO: renamed from: f */
    int mo16193f(InterfaceC3512Y interfaceC3512Y) {
        if (!m16767C()) {
            if (m16784x() != Integer.MAX_VALUE) {
                return m16784x();
            }
            int iM16762n = m16762n(interfaceC3512Y);
            m16773N(iM16762n);
            return iM16762n;
        }
        int iM16762n2 = m16762n(interfaceC3512Y);
        if (iM16762n2 >= 0) {
            return iM16762n2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM16762n2);
    }

    public int hashCode() {
        if (m16767C()) {
            return m16777m();
        }
        if (m16785y()) {
            m16772M(m16777m());
        }
        return m16783w();
    }

    /* JADX INFO: renamed from: i */
    Object m16774i() {
        return m16779p(d.BUILD_MESSAGE_INFO);
    }

    /* JADX INFO: renamed from: k */
    void m16775k() {
        this.memoizedHashCode = 0;
    }

    /* JADX INFO: renamed from: l */
    void m16776l() {
        m16773N(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: m */
    int m16777m() {
        return C3508U.m16140a().m16143d(this).mo16130i(this);
    }

    /* JADX INFO: renamed from: o */
    protected final a m16778o() {
        return (a) m16779p(d.NEW_BUILDER);
    }

    /* JADX INFO: renamed from: p */
    protected Object m16779p(d dVar) {
        return mo16781s(dVar, null, null);
    }

    /* JADX INFO: renamed from: q */
    protected Object m16780q(d dVar, Object obj) {
        return mo16781s(dVar, obj, null);
    }

    /* JADX INFO: renamed from: s */
    protected abstract Object mo16781s(d dVar, Object obj, Object obj2);

    public String toString() {
        return AbstractC3500L.m16062f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3499K
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final AbstractC3545t mo16056a() {
        return (AbstractC3545t) m16779p(d.GET_DEFAULT_INSTANCE);
    }

    /* JADX INFO: renamed from: w */
    int m16783w() {
        return this.memoizedHashCode;
    }

    /* JADX INFO: renamed from: x */
    int m16784x() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: y */
    boolean m16785y() {
        return m16783w() == 0;
    }
}
