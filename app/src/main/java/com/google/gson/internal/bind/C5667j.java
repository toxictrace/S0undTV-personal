package com.google.gson.internal.bind;

import com.google.gson.AbstractC5685t;
import com.google.gson.C5653e;
import com.google.gson.C5656h;
import com.google.gson.C5676k;
import com.google.gson.C5679n;
import com.google.gson.EnumC5681p;
import com.google.gson.InterfaceC5651c;
import com.google.gson.InterfaceC5686u;
import com.google.gson.reflect.TypeToken;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p096K5.InterfaceC1456b;
import p096K5.InterfaceC1457c;
import p105L5.AbstractC1551b;
import p105L5.AbstractC1561l;
import p105L5.AbstractC1562m;
import p105L5.AbstractC1564o;
import p105L5.C1552c;
import p105L5.C1553d;
import p105L5.InterfaceC1559j;
import p123N5.AbstractC1754a;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.internal.bind.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5667j implements InterfaceC5686u {

    /* JADX INFO: renamed from: n */
    private final C1552c f24598n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC5651c f24599o;

    /* JADX INFO: renamed from: p */
    private final C1553d f24600p;

    /* JADX INFO: renamed from: q */
    private final C5661d f24601q;

    /* JADX INFO: renamed from: r */
    private final List f24602r;

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5685t {
        a() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: b */
        public Object mo7334b(C1803a c1803a) throws IOException {
            c1803a.mo8622l1();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: d */
        public void mo7335d(C1805c c1805c, Object obj) throws IOException {
            c1805c.mo8647Y();
        }

        public String toString() {
            return "AnonymousOrNonStaticLocalClassAdapter";
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends d {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f24604d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Method f24605e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ AbstractC5685t f24606f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ AbstractC5685t f24607g;

        /* JADX INFO: renamed from: h */
        final /* synthetic */ boolean f24608h;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ boolean f24609i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Field field, boolean z8, Method method, AbstractC5685t abstractC5685t, AbstractC5685t abstractC5685t2, boolean z9, boolean z10) {
            super(str, field);
            this.f24604d = z8;
            this.f24605e = method;
            this.f24606f = abstractC5685t;
            this.f24607g = abstractC5685t2;
            this.f24608h = z9;
            this.f24609i = z10;
        }

        @Override // com.google.gson.internal.bind.C5667j.d
        /* JADX INFO: renamed from: a */
        void mo28231a(C1803a c1803a, int i8, Object[] objArr) {
            Object objMo7334b = this.f24607g.mo7334b(c1803a);
            if (objMo7334b != null || !this.f24608h) {
                objArr[i8] = objMo7334b;
                return;
            }
            throw new C5676k("null is not allowed as value for record component '" + this.f24614c + "' of primitive type; at path " + c1803a.mo8620i());
        }

        @Override // com.google.gson.internal.bind.C5667j.d
        /* JADX INFO: renamed from: b */
        void mo28232b(C1803a c1803a, Object obj) throws IllegalAccessException {
            Object objMo7334b = this.f24607g.mo7334b(c1803a);
            if (objMo7334b == null && this.f24608h) {
                return;
            }
            if (this.f24604d) {
                C5667j.m28225c(obj, this.f24613b);
            } else if (this.f24609i) {
                throw new C5656h("Cannot set value of 'static final' " + AbstractC1754a.m8367g(this.f24613b, false));
            }
            this.f24613b.set(obj, objMo7334b);
        }

        @Override // com.google.gson.internal.bind.C5667j.d
        /* JADX INFO: renamed from: c */
        void mo28233c(C1805c c1805c, Object obj) throws IllegalAccessException {
            Object objInvoke;
            if (this.f24604d) {
                Method method = this.f24605e;
                if (method == null) {
                    C5667j.m28225c(obj, this.f24613b);
                } else {
                    C5667j.m28225c(obj, method);
                }
            }
            Method method2 = this.f24605e;
            if (method2 != null) {
                try {
                    objInvoke = method2.invoke(obj, null);
                } catch (InvocationTargetException e9) {
                    throw new C5656h("Accessor " + AbstractC1754a.m8367g(this.f24605e, false) + " threw exception", e9.getCause());
                }
            } else {
                objInvoke = this.f24613b.get(obj);
            }
            if (objInvoke == obj) {
                return;
            }
            c1805c.mo8646V(this.f24612a);
            this.f24606f.mo7335d(c1805c, objInvoke);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static abstract class c extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        private final f f24611a;

        c(f fVar) {
            this.f24611a = fVar;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: b */
        public Object mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() == EnumC1804b.NULL) {
                c1803a.mo8609H0();
                return null;
            }
            Object objMo28234e = mo28234e();
            Map map = this.f24611a.f24617a;
            try {
                c1803a.mo8617c();
                while (c1803a.mo8614Y()) {
                    d dVar = (d) map.get(c1803a.mo8608D0());
                    if (dVar == null) {
                        c1803a.mo8622l1();
                    } else {
                        mo28236g(objMo28234e, c1803a, dVar);
                    }
                }
                c1803a.mo8626v();
                return mo28235f(objMo28234e);
            } catch (IllegalAccessException e9) {
                throw AbstractC1754a.m8365e(e9);
            } catch (IllegalStateException e10) {
                throw new C5679n(e10);
            }
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: d */
        public void mo7335d(C1805c c1805c, Object obj) throws IOException {
            if (obj == null) {
                c1805c.mo8647Y();
                return;
            }
            c1805c.mo8649k();
            try {
                Iterator it = this.f24611a.f24618b.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).mo28233c(c1805c, obj);
                }
                c1805c.mo8652r();
            } catch (IllegalAccessException e9) {
                throw AbstractC1754a.m8365e(e9);
            }
        }

        /* JADX INFO: renamed from: e */
        abstract Object mo28234e();

        /* JADX INFO: renamed from: f */
        abstract Object mo28235f(Object obj);

        /* JADX INFO: renamed from: g */
        abstract void mo28236g(Object obj, C1803a c1803a, d dVar);
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static abstract class d {

        /* JADX INFO: renamed from: a */
        final String f24612a;

        /* JADX INFO: renamed from: b */
        final Field f24613b;

        /* JADX INFO: renamed from: c */
        final String f24614c;

        protected d(String str, Field field) {
            this.f24612a = str;
            this.f24613b = field;
            this.f24614c = field.getName();
        }

        /* JADX INFO: renamed from: a */
        abstract void mo28231a(C1803a c1803a, int i8, Object[] objArr);

        /* JADX INFO: renamed from: b */
        abstract void mo28232b(C1803a c1803a, Object obj);

        /* JADX INFO: renamed from: c */
        abstract void mo28233c(C1805c c1805c, Object obj);
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static class f {

        /* JADX INFO: renamed from: c */
        public static final f f24616c = new f(Collections.EMPTY_MAP, Collections.EMPTY_LIST);

        /* JADX INFO: renamed from: a */
        public final Map f24617a;

        /* JADX INFO: renamed from: b */
        public final List f24618b;

        public f(Map map, List list) {
            this.f24617a = map;
            this.f24618b = list;
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$g */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class g extends c {

        /* JADX INFO: renamed from: e */
        static final Map f24619e = m28237j();

        /* JADX INFO: renamed from: b */
        private final Constructor f24620b;

        /* JADX INFO: renamed from: c */
        private final Object[] f24621c;

        /* JADX INFO: renamed from: d */
        private final Map f24622d;

        g(Class cls, f fVar, boolean z8) {
            super(fVar);
            this.f24622d = new HashMap();
            Constructor constructorM8369i = AbstractC1754a.m8369i(cls);
            this.f24620b = constructorM8369i;
            if (z8) {
                C5667j.m28225c(null, constructorM8369i);
            } else {
                AbstractC1754a.m8375o(constructorM8369i);
            }
            String[] strArrM8371k = AbstractC1754a.m8371k(cls);
            for (int i8 = 0; i8 < strArrM8371k.length; i8++) {
                this.f24622d.put(strArrM8371k[i8], Integer.valueOf(i8));
            }
            Class<?>[] parameterTypes = this.f24620b.getParameterTypes();
            this.f24621c = new Object[parameterTypes.length];
            for (int i9 = 0; i9 < parameterTypes.length; i9++) {
                this.f24621c[i9] = f24619e.get(parameterTypes[i9]);
            }
        }

        /* JADX INFO: renamed from: j */
        private static Map m28237j() {
            HashMap map = new HashMap();
            map.put(Byte.TYPE, (byte) 0);
            map.put(Short.TYPE, (short) 0);
            map.put(Integer.TYPE, 0);
            map.put(Long.TYPE, 0L);
            map.put(Float.TYPE, Float.valueOf(0.0f));
            map.put(Double.TYPE, Double.valueOf(0.0d));
            map.put(Character.TYPE, (char) 0);
            map.put(Boolean.TYPE, Boolean.FALSE);
            return map;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.C5667j.c
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object[] mo28234e() {
            return (Object[]) this.f24621c.clone();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.C5667j.c
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Object mo28235f(Object[] objArr) {
            try {
                return this.f24620b.newInstance(objArr);
            } catch (IllegalAccessException e9) {
                throw AbstractC1754a.m8365e(e9);
            } catch (IllegalArgumentException e10) {
                e = e10;
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC1754a.m8363c(this.f24620b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InstantiationException e11) {
                e = e11;
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC1754a.m8363c(this.f24620b) + "' with args " + Arrays.toString(objArr), e);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to invoke constructor '" + AbstractC1754a.m8363c(this.f24620b) + "' with args " + Arrays.toString(objArr), e12.getCause());
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.gson.internal.bind.C5667j.c
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo28236g(Object[] objArr, C1803a c1803a, d dVar) {
            Integer num = (Integer) this.f24622d.get(dVar.f24614c);
            if (num != null) {
                dVar.mo28231a(c1803a, num.intValue(), objArr);
                return;
            }
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC1754a.m8363c(this.f24620b) + "' for field with name '" + dVar.f24614c + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
    }

    public C5667j(C1552c c1552c, InterfaceC5651c interfaceC5651c, C1553d c1553d, C5661d c5661d, List list) {
        this.f24598n = c1552c;
        this.f24599o = interfaceC5651c;
        this.f24600p = c1553d;
        this.f24601q = c5661d;
        this.f24602r = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static void m28225c(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (AbstractC1562m.m7366a(accessibleObject, obj)) {
            return;
        }
        throw new C5656h(AbstractC1754a.m8367g(accessibleObject, true) + " is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type.");
    }

    /* JADX INFO: renamed from: d */
    private d m28226d(C5653e c5653e, Field field, Method method, String str, TypeToken typeToken, boolean z8, boolean z9) {
        AbstractC5685t c5669l;
        boolean zM7364a = AbstractC1561l.m7364a(typeToken.getRawType());
        int modifiers = field.getModifiers();
        boolean z10 = false;
        if (Modifier.isStatic(modifiers) && Modifier.isFinal(modifiers)) {
            z10 = true;
        }
        InterfaceC1456b interfaceC1456b = (InterfaceC1456b) field.getAnnotation(InterfaceC1456b.class);
        AbstractC5685t abstractC5685tM28198d = interfaceC1456b != null ? this.f24601q.m28198d(this.f24598n, c5653e, typeToken, interfaceC1456b, false) : null;
        boolean z11 = abstractC5685tM28198d != null;
        if (abstractC5685tM28198d == null) {
            abstractC5685tM28198d = c5653e.m28156n(typeToken);
        }
        AbstractC5685t abstractC5685t = abstractC5685tM28198d;
        if (z8) {
            c5669l = z11 ? abstractC5685t : new C5669l(c5653e, abstractC5685t, typeToken.getType());
        } else {
            c5669l = abstractC5685t;
        }
        return new b(str, field, z9, method, c5669l, abstractC5685t, zM7364a, z10);
    }

    /* JADX INFO: renamed from: e */
    private static IllegalArgumentException m28227e(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + AbstractC1754a.m8366f(field) + " and " + AbstractC1754a.m8366f(field2) + "\nSee " + AbstractC1564o.m7371a("duplicate-fields"));
    }

    /* JADX INFO: renamed from: f */
    private f m28228f(C5653e c5653e, TypeToken typeToken, Class cls, boolean z8, boolean z9) {
        boolean z10;
        TypeToken typeToken2;
        boolean z11;
        int i8;
        int i9;
        d dVar;
        if (cls.isInterface()) {
            return f.f24616c;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        TypeToken typeToken3 = typeToken;
        boolean z12 = z8;
        Class rawType = cls;
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            boolean z13 = true;
            boolean z14 = false;
            if (rawType != cls && declaredFields.length > 0) {
                EnumC5681p enumC5681pM7367b = AbstractC1562m.m7367b(this.f24602r, rawType);
                if (enumC5681pM7367b == EnumC5681p.BLOCK_ALL) {
                    throw new C5656h("ReflectionAccessFilter does not permit using reflection for " + rawType + " (supertype of " + cls + "). Register a TypeAdapter for this type or adjust the access filter.");
                }
                z12 = enumC5681pM7367b == EnumC5681p.BLOCK_INACCESSIBLE;
            }
            boolean z15 = z12;
            int length = declaredFields.length;
            int i10 = 0;
            while (i10 < length) {
                int i11 = i10;
                Field field = declaredFields[i11];
                boolean zM28230h = this.m28230h(field, z13);
                boolean zM28230h2 = this.m28230h(field, z14);
                if (zM28230h || zM28230h2) {
                    Method methodM8368h = null;
                    if (!z9) {
                        z10 = zM28230h2;
                    } else if (Modifier.isStatic(field.getModifiers())) {
                        z10 = z14;
                    } else {
                        methodM8368h = AbstractC1754a.m8368h(rawType, field);
                        if (!z15) {
                            AbstractC1754a.m8375o(methodM8368h);
                        }
                        if (methodM8368h.getAnnotation(InterfaceC1457c.class) != null && field.getAnnotation(InterfaceC1457c.class) == null) {
                            throw new C5656h("@SerializedName on " + AbstractC1754a.m8367g(methodM8368h, z14) + " is not supported");
                        }
                        z10 = zM28230h2;
                    }
                    if (!z15 && methodM8368h == null) {
                        AbstractC1754a.m8375o(field);
                    }
                    Type typeM7311p = AbstractC1551b.m7311p(typeToken3.getType(), rawType, field.getGenericType());
                    List<String> listM28229g = this.m28229g(field);
                    typeToken2 = typeToken3;
                    z11 = false;
                    String str = (String) listM28229g.get(0);
                    i8 = i11;
                    i9 = length;
                    d dVarM28226d = this.m28226d(c5653e, field, methodM8368h, str, TypeToken.get(typeM7311p), zM28230h, z15);
                    if (z10) {
                        for (String str2 : listM28229g) {
                            d dVar2 = (d) linkedHashMap.put(str2, dVarM28226d);
                            if (dVar2 != null) {
                                throw m28227e(cls, str2, dVar2.f24613b, field);
                            }
                        }
                    }
                    if (zM28230h && (dVar = (d) linkedHashMap2.put(str, dVarM28226d)) != null) {
                        throw m28227e(cls, str, dVar.f24613b, field);
                    }
                } else {
                    i9 = length;
                    i8 = i11;
                    typeToken2 = typeToken3;
                    z11 = z14;
                }
                i10 = i8 + 1;
                this = this;
                z14 = z11;
                typeToken3 = typeToken2;
                length = i9;
                z13 = true;
            }
            typeToken3 = TypeToken.get(AbstractC1551b.m7311p(typeToken3.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = typeToken3.getRawType();
            z12 = z15;
        }
        return new f(linkedHashMap, new ArrayList(linkedHashMap2.values()));
    }

    /* JADX INFO: renamed from: g */
    private List m28229g(Field field) {
        InterfaceC1457c interfaceC1457c = (InterfaceC1457c) field.getAnnotation(InterfaceC1457c.class);
        if (interfaceC1457c == null) {
            return Collections.singletonList(this.f24599o.mo28138b(field));
        }
        String strValue = interfaceC1457c.value();
        String[] strArrAlternate = interfaceC1457c.alternate();
        if (strArrAlternate.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrAlternate.length + 1);
        arrayList.add(strValue);
        Collections.addAll(arrayList, strArrAlternate);
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private boolean m28230h(Field field, boolean z8) {
        return !this.f24600p.m7332d(field, z8);
    }

    @Override // com.google.gson.InterfaceC5686u
    /* JADX INFO: renamed from: a */
    public AbstractC5685t mo7329a(C5653e c5653e, TypeToken typeToken) {
        Class rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        if (AbstractC1754a.m8372l(rawType)) {
            return new a();
        }
        EnumC5681p enumC5681pM7367b = AbstractC1562m.m7367b(this.f24602r, rawType);
        if (enumC5681pM7367b != EnumC5681p.BLOCK_ALL) {
            boolean z8 = enumC5681pM7367b == EnumC5681p.BLOCK_INACCESSIBLE;
            return AbstractC1754a.m8373m(rawType) ? new g(rawType, m28228f(c5653e, typeToken, rawType, z8, true), z8) : new e(this.f24598n.m7323b(typeToken), m28228f(c5653e, typeToken, rawType, z8, false));
        }
        throw new C5656h("ReflectionAccessFilter does not permit using reflection for " + rawType + ". Register a TypeAdapter for this type or adjust the access filter.");
    }

    /* JADX INFO: renamed from: com.google.gson.internal.bind.j$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class e extends c {

        /* JADX INFO: renamed from: b */
        private final InterfaceC1559j f24615b;

        e(InterfaceC1559j interfaceC1559j, f fVar) {
            super(fVar);
            this.f24615b = interfaceC1559j;
        }

        @Override // com.google.gson.internal.bind.C5667j.c
        /* JADX INFO: renamed from: e */
        Object mo28234e() {
            return this.f24615b.mo7324a();
        }

        @Override // com.google.gson.internal.bind.C5667j.c
        /* JADX INFO: renamed from: g */
        void mo28236g(Object obj, C1803a c1803a, d dVar) {
            dVar.mo28232b(c1803a, obj);
        }

        @Override // com.google.gson.internal.bind.C5667j.c
        /* JADX INFO: renamed from: f */
        Object mo28235f(Object obj) {
            return obj;
        }
    }
}
