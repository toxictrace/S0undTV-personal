package p105L5;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Properties;

/* JADX INFO: renamed from: L5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1551b {

    /* JADX INFO: renamed from: a */
    static final Type[] f6711a = new Type[0];

    /* JADX INFO: renamed from: L5.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: n */
        private final Type f6712n;

        public a(Type type) {
            Objects.requireNonNull(type);
            this.f6712n = AbstractC1551b.m7297b(type);
        }

        public boolean equals(Object obj) {
            return (obj instanceof GenericArrayType) && AbstractC1551b.m7301f(this, (GenericArrayType) obj);
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f6712n;
        }

        public int hashCode() {
            return this.f6712n.hashCode();
        }

        public String toString() {
            return AbstractC1551b.m7316u(this.f6712n) + "[]";
        }
    }

    /* JADX INFO: renamed from: L5.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: n */
        private final Type f6713n;

        /* JADX INFO: renamed from: o */
        private final Type f6714o;

        /* JADX INFO: renamed from: p */
        private final Type[] f6715p;

        public b(Type type, Type type2, Type... typeArr) {
            Objects.requireNonNull(type2);
            if (type == null && AbstractC1551b.m7310o(type2)) {
                throw new IllegalArgumentException("Must specify owner type for " + type2);
            }
            this.f6713n = type == null ? null : AbstractC1551b.m7297b(type);
            this.f6714o = AbstractC1551b.m7297b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f6715p = typeArr2;
            int length = typeArr2.length;
            for (int i8 = 0; i8 < length; i8++) {
                Objects.requireNonNull(this.f6715p[i8]);
                AbstractC1551b.m7298c(this.f6715p[i8]);
                Type[] typeArr3 = this.f6715p;
                typeArr3[i8] = AbstractC1551b.m7297b(typeArr3[i8]);
            }
        }

        /* JADX INFO: renamed from: a */
        private static int m7317a(Object obj) {
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public boolean equals(Object obj) {
            return (obj instanceof ParameterizedType) && AbstractC1551b.m7301f(this, (ParameterizedType) obj);
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f6715p.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f6713n;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f6714o;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f6715p) ^ this.f6714o.hashCode()) ^ m7317a(this.f6713n);
        }

        public String toString() {
            int length = this.f6715p.length;
            if (length == 0) {
                return AbstractC1551b.m7316u(this.f6714o);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(AbstractC1551b.m7316u(this.f6714o));
            sb.append("<");
            sb.append(AbstractC1551b.m7316u(this.f6715p[0]));
            for (int i8 = 1; i8 < length; i8++) {
                sb.append(", ");
                sb.append(AbstractC1551b.m7316u(this.f6715p[i8]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: L5.b$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class c implements WildcardType, Serializable {

        /* JADX INFO: renamed from: n */
        private final Type f6716n;

        /* JADX INFO: renamed from: o */
        private final Type f6717o;

        public c(Type[] typeArr, Type[] typeArr2) {
            AbstractC1550a.m7295a(typeArr2.length <= 1);
            AbstractC1550a.m7295a(typeArr.length == 1);
            if (typeArr2.length != 1) {
                Objects.requireNonNull(typeArr[0]);
                AbstractC1551b.m7298c(typeArr[0]);
                this.f6717o = null;
                this.f6716n = AbstractC1551b.m7297b(typeArr[0]);
                return;
            }
            Objects.requireNonNull(typeArr2[0]);
            AbstractC1551b.m7298c(typeArr2[0]);
            AbstractC1550a.m7295a(typeArr[0] == Object.class);
            this.f6717o = AbstractC1551b.m7297b(typeArr2[0]);
            this.f6716n = Object.class;
        }

        public boolean equals(Object obj) {
            return (obj instanceof WildcardType) && AbstractC1551b.m7301f(this, (WildcardType) obj);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f6717o;
            return type != null ? new Type[]{type} : AbstractC1551b.f6711a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f6716n};
        }

        public int hashCode() {
            Type type = this.f6717o;
            return (type != null ? type.hashCode() + 31 : 1) ^ (this.f6716n.hashCode() + 31);
        }

        public String toString() {
            if (this.f6717o != null) {
                return "? super " + AbstractC1551b.m7316u(this.f6717o);
            }
            if (this.f6716n == Object.class) {
                return "?";
            }
            return "? extends " + AbstractC1551b.m7316u(this.f6716n);
        }
    }

    /* JADX INFO: renamed from: a */
    public static GenericArrayType m7296a(Type type) {
        return new a(type);
    }

    /* JADX INFO: renamed from: b */
    public static Type m7297b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new a(m7297b(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    /* JADX INFO: renamed from: c */
    static void m7298c(Type type) {
        AbstractC1550a.m7295a(((type instanceof Class) && ((Class) type).isPrimitive()) ? false : true);
    }

    /* JADX INFO: renamed from: d */
    private static Class m7299d(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m7300e(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m7301f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            return m7300e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m7301f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    /* JADX INFO: renamed from: g */
    public static Type m7302g(Type type) {
        return type instanceof GenericArrayType ? ((GenericArrayType) type).getGenericComponentType() : ((Class) type).getComponentType();
    }

    /* JADX INFO: renamed from: h */
    public static Type m7303h(Type type, Class cls) {
        Type typeM7307l = m7307l(type, cls, Collection.class);
        return typeM7307l instanceof ParameterizedType ? ((ParameterizedType) typeM7307l).getActualTypeArguments()[0] : Object.class;
    }

    /* JADX INFO: renamed from: i */
    private static Type m7304i(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i8 = 0; i8 < length; i8++) {
                Class<?> cls3 = interfaces[i8];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i8];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return m7304i(cls.getGenericInterfaces()[i8], interfaces[i8], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return m7304i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* JADX INFO: renamed from: j */
    public static Type[] m7305j(Type type, Class cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type typeM7307l = m7307l(type, cls, Map.class);
        return typeM7307l instanceof ParameterizedType ? ((ParameterizedType) typeM7307l).getActualTypeArguments() : new Type[]{Object.class, Object.class};
    }

    /* JADX INFO: renamed from: k */
    public static Class m7306k(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            AbstractC1550a.m7295a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m7306k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m7306k(((WildcardType) type).getUpperBounds()[0]);
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + (type == null ? "null" : type.getClass().getName()));
    }

    /* JADX INFO: renamed from: l */
    private static Type m7307l(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        AbstractC1550a.m7295a(cls2.isAssignableFrom(cls));
        return m7311p(type, cls, m7304i(type, cls, cls2));
    }

    /* JADX INFO: renamed from: m */
    private static int m7308m(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (obj.equals(objArr[i8])) {
                return i8;
            }
        }
        throw new NoSuchElementException();
    }

    /* JADX INFO: renamed from: n */
    public static ParameterizedType m7309n(Type type, Type type2, Type... typeArr) {
        return new b(type, type2, typeArr);
    }

    /* JADX INFO: renamed from: o */
    public static boolean m7310o(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getDeclaringClass() != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: p */
    public static Type m7311p(Type type, Class cls, Type type2) {
        return m7312q(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0080  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c3 A[EDGE_INSN: B:49:0x00c3->B:59:0x00dc BREAK  A[LOOP:0: B:3:0x0001->B:67:?]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d5 A[EDGE_INSN: B:56:0x00d5->B:59:0x00dc BREAK  A[LOOP:0: B:3:0x0001->B:67:?]] */
    /* JADX WARN: Code duplicated, block: B:70:0x009a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX INFO: renamed from: q */
    private static Type m7312q(Type type, Class cls, Type type2, Map map) {
        int i8;
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeM7312q;
        Type typeM7312q2;
        Type typeM7312q3;
        boolean z8;
        Type[] actualTypeArguments;
        int length;
        Type typeM7309n;
        Type typeM7312q4;
        Type genericComponentType;
        Type typeM7312q5;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length == 1) {
                                    break;
                                }
                                typeM7312q = m7312q(type, cls, upperBounds[0], map);
                                if (typeM7312q != upperBounds[0]) {
                                    break;
                                }
                                type2 = m7314s(typeM7312q);
                                break;
                            }
                            typeM7312q2 = m7312q(type, cls, lowerBounds[0], map);
                            if (typeM7312q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m7315t(typeM7312q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        typeM7312q3 = m7312q(type, cls, ownerType, map);
                        z8 = !m7300e(typeM7312q3, ownerType);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        for (i8 = 0; i8 < length; i8++) {
                            typeM7312q4 = m7312q(type, cls, actualTypeArguments[i8], map);
                            if (m7300e(typeM7312q4, actualTypeArguments[i8])) {
                                if (!z8) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z8 = true;
                                }
                                actualTypeArguments[i8] = typeM7312q4;
                            }
                        }
                        if (z8) {
                            break;
                        }
                        typeM7309n = m7309n(typeM7312q3, type2.getRawType(), actualTypeArguments);
                        type2 = typeM7309n;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM7312q5 = m7312q(type, cls, genericComponentType, map);
                    if (m7300e(genericComponentType, typeM7312q5)) {
                        typeM7309n = m7296a(typeM7312q5);
                        type2 = typeM7309n;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length == 1) {
                                    break;
                                }
                                typeM7312q = m7312q(type, cls, upperBounds[0], map);
                                if (typeM7312q != upperBounds[0]) {
                                    break;
                                }
                                type2 = m7314s(typeM7312q);
                                break;
                            }
                            typeM7312q2 = m7312q(type, cls, lowerBounds[0], map);
                            if (typeM7312q2 != lowerBounds[0]) {
                                break;
                            }
                            type2 = m7315t(typeM7312q2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        typeM7312q3 = m7312q(type, cls, ownerType2, map);
                        z8 = !m7300e(typeM7312q3, ownerType2);
                        actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        while (i8 < length) {
                            typeM7312q4 = m7312q(type, cls, actualTypeArguments[i8], map);
                            if (m7300e(typeM7312q4, actualTypeArguments[i8])) {
                                if (!z8) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z8 = true;
                                }
                                actualTypeArguments[i8] = typeM7312q4;
                            }
                        }
                        if (z8) {
                            break;
                        }
                        typeM7309n = m7309n(typeM7312q3, type2.getRawType(), actualTypeArguments);
                        type2 = typeM7309n;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeM7312q5 = m7312q(type, cls, genericComponentType, map);
                    if (m7300e(genericComponentType, typeM7312q5)) {
                        break;
                    }
                    typeM7309n = m7296a(typeM7312q5);
                    type2 = typeM7309n;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeM7312q6 = m7312q(type, cls, componentType, map);
                if (!m7300e(componentType, typeM7312q6)) {
                    typeM7309n = m7296a(typeM7312q6);
                    type2 = typeM7309n;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            type2 = m7313r(type, cls, typeVariable);
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    /* JADX INFO: renamed from: r */
    private static Type m7313r(Type type, Class cls, TypeVariable typeVariable) {
        Class clsM7299d = m7299d(typeVariable);
        if (clsM7299d != null) {
            Type typeM7304i = m7304i(type, cls, clsM7299d);
            if (typeM7304i instanceof ParameterizedType) {
                return ((ParameterizedType) typeM7304i).getActualTypeArguments()[m7308m(clsM7299d.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    /* JADX INFO: renamed from: s */
    public static WildcardType m7314s(Type type) {
        return new c(type instanceof WildcardType ? ((WildcardType) type).getUpperBounds() : new Type[]{type}, f6711a);
    }

    /* JADX INFO: renamed from: t */
    public static WildcardType m7315t(Type type) {
        return new c(new Type[]{Object.class}, type instanceof WildcardType ? ((WildcardType) type).getLowerBounds() : new Type[]{type});
    }

    /* JADX INFO: renamed from: u */
    public static String m7316u(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
