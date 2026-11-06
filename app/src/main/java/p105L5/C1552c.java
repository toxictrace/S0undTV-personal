package p105L5;

import android.support.v4.media.session.AbstractC3307b;
import com.google.gson.C5656h;
import com.google.gson.EnumC5681p;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import p123N5.AbstractC1754a;

/* JADX INFO: renamed from: L5.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1552c {

    /* JADX INFO: renamed from: a */
    private final Map f6718a;

    /* JADX INFO: renamed from: b */
    private final boolean f6719b;

    /* JADX INFO: renamed from: c */
    private final List f6720c;

    /* JADX INFO: renamed from: L5.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC1559j {
        a() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new TreeSet();
        }
    }

    /* JADX INFO: renamed from: L5.c$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b implements InterfaceC1559j {
        b() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new LinkedHashSet();
        }
    }

    /* JADX INFO: renamed from: L5.c$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c implements InterfaceC1559j {
        c() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new ArrayDeque();
        }
    }

    /* JADX INFO: renamed from: L5.c$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d implements InterfaceC1559j {
        d() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new ArrayList();
        }
    }

    /* JADX INFO: renamed from: L5.c$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e implements InterfaceC1559j {
        e() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new ConcurrentSkipListMap();
        }
    }

    /* JADX INFO: renamed from: L5.c$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class f implements InterfaceC1559j {
        f() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new ConcurrentHashMap();
        }
    }

    /* JADX INFO: renamed from: L5.c$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class g implements InterfaceC1559j {
        g() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new TreeMap();
        }
    }

    /* JADX INFO: renamed from: L5.c$h */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class h implements InterfaceC1559j {
        h() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new LinkedHashMap();
        }
    }

    /* JADX INFO: renamed from: L5.c$i */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class i implements InterfaceC1559j {
        i() {
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            return new C1557h();
        }
    }

    /* JADX INFO: renamed from: L5.c$j */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class j implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Class f6721a;

        j(Class cls) {
            this.f6721a = cls;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            try {
                return AbstractC1565p.f6778a.mo7375d(this.f6721a);
            } catch (Exception e9) {
                throw new RuntimeException("Unable to create instance of " + this.f6721a + ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem.", e9);
            }
        }
    }

    /* JADX INFO: renamed from: L5.c$k */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class k implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6723a;

        k(String str) {
            this.f6723a = str;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            throw new C5656h(this.f6723a);
        }
    }

    /* JADX INFO: renamed from: L5.c$l */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class l implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6725a;

        l(String str) {
            this.f6725a = str;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            throw new C5656h(this.f6725a);
        }
    }

    /* JADX INFO: renamed from: L5.c$m */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class m implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6727a;

        m(String str) {
            this.f6727a = str;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            throw new C5656h(this.f6727a);
        }
    }

    /* JADX INFO: renamed from: L5.c$n */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class n implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Type f6729a;

        n(Type type) {
            this.f6729a = type;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            Type type = this.f6729a;
            if (!(type instanceof ParameterizedType)) {
                throw new C5656h("Invalid EnumSet type: " + this.f6729a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return EnumSet.noneOf((Class) type2);
            }
            throw new C5656h("Invalid EnumSet type: " + this.f6729a.toString());
        }
    }

    /* JADX INFO: renamed from: L5.c$o */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class o implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Type f6730a;

        o(Type type) {
            this.f6730a = type;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            Type type = this.f6730a;
            if (!(type instanceof ParameterizedType)) {
                throw new C5656h("Invalid EnumMap type: " + this.f6730a.toString());
            }
            Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof Class) {
                return new EnumMap((Class) type2);
            }
            throw new C5656h("Invalid EnumMap type: " + this.f6730a.toString());
        }
    }

    /* JADX INFO: renamed from: L5.c$p */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class p implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6731a;

        p(String str) {
            this.f6731a = str;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            throw new C5656h(this.f6731a);
        }
    }

    /* JADX INFO: renamed from: L5.c$q */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class q implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f6732a;

        q(String str) {
            this.f6732a = str;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            throw new C5656h(this.f6732a);
        }
    }

    /* JADX INFO: renamed from: L5.c$r */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class r implements InterfaceC1559j {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Constructor f6733a;

        r(Constructor constructor) {
            this.f6733a = constructor;
        }

        @Override // p105L5.InterfaceC1559j
        /* JADX INFO: renamed from: a */
        public Object mo7324a() {
            try {
                return this.f6733a.newInstance(null);
            } catch (IllegalAccessException e9) {
                throw AbstractC1754a.m8365e(e9);
            } catch (InstantiationException e10) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC1754a.m8363c(this.f6733a) + "' with no args", e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC1754a.m8363c(this.f6733a) + "' with no args", e11.getCause());
            }
        }
    }

    public C1552c(Map map, boolean z8, List list) {
        this.f6718a = map;
        this.f6719b = z8;
        this.f6720c = list;
    }

    /* JADX INFO: renamed from: a */
    static String m7318a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + cls.getName();
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + AbstractC1564o.m7371a("r8-abstract-class");
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC1559j m7319c(Class cls, EnumC5681p enumC5681p) {
        String strM8376p;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            EnumC5681p enumC5681p2 = EnumC5681p.ALLOW;
            if (enumC5681p == enumC5681p2 || (AbstractC1562m.m7366a(declaredConstructor, null) && (enumC5681p != EnumC5681p.BLOCK_ALL || Modifier.isPublic(declaredConstructor.getModifiers())))) {
                return (enumC5681p != enumC5681p2 || (strM8376p = AbstractC1754a.m8376p(declaredConstructor)) == null) ? new r(declaredConstructor) : new q(strM8376p);
            }
            return new p("Unable to invoke no-args constructor of " + cls + "; constructor is not accessible and ReflectionAccessFilter does not permit making it accessible. Register an InstanceCreator or a TypeAdapter for this type, change the visibility of the constructor or adjust the access filter.");
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static InterfaceC1559j m7320d(Type type, Class cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new a();
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new b();
            }
            return Queue.class.isAssignableFrom(cls) ? new c() : new d();
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new e();
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new f();
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new g();
        }
        return (!(type instanceof ParameterizedType) || String.class.isAssignableFrom(TypeToken.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) ? new i() : new h();
    }

    /* JADX INFO: renamed from: e */
    private static InterfaceC1559j m7321e(Type type, Class cls) {
        if (EnumSet.class.isAssignableFrom(cls)) {
            return new n(type);
        }
        if (cls == EnumMap.class) {
            return new o(type);
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    private InterfaceC1559j m7322f(Class cls) {
        if (this.f6719b) {
            return new j(cls);
        }
        String str = "Unable to create instance of " + cls + "; usage of JDK Unsafe is disabled. Registering an InstanceCreator or a TypeAdapter for this type, adding a no-args constructor, or enabling usage of JDK Unsafe may fix this problem.";
        if (cls.getDeclaredConstructors().length == 0) {
            str = str + " Or adjust your R8 configuration to keep the no-args constructor of the class.";
        }
        return new k(str);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC1559j m7323b(TypeToken typeToken) {
        Type type = typeToken.getType();
        Class rawType = typeToken.getRawType();
        AbstractC3307b.m14783a(this.f6718a.get(type));
        AbstractC3307b.m14783a(this.f6718a.get(rawType));
        InterfaceC1559j interfaceC1559jM7321e = m7321e(type, rawType);
        if (interfaceC1559jM7321e != null) {
            return interfaceC1559jM7321e;
        }
        EnumC5681p enumC5681pM7367b = AbstractC1562m.m7367b(this.f6720c, rawType);
        InterfaceC1559j interfaceC1559jM7319c = m7319c(rawType, enumC5681pM7367b);
        if (interfaceC1559jM7319c != null) {
            return interfaceC1559jM7319c;
        }
        InterfaceC1559j interfaceC1559jM7320d = m7320d(type, rawType);
        if (interfaceC1559jM7320d != null) {
            return interfaceC1559jM7320d;
        }
        String strM7318a = m7318a(rawType);
        if (strM7318a != null) {
            return new l(strM7318a);
        }
        if (enumC5681pM7367b == EnumC5681p.ALLOW) {
            return m7322f(rawType);
        }
        return new m("Unable to create instance of " + rawType + "; ReflectionAccessFilter does not permit using reflection or Unsafe. Register an InstanceCreator or a TypeAdapter for this type or adjust the access filter to allow using reflection.");
    }

    public String toString() {
        return this.f6718a.toString();
    }
}
