package com.google.gson;

import com.google.gson.internal.bind.AbstractC5668k;
import com.google.gson.internal.bind.AbstractC5670m;
import com.google.gson.internal.bind.C5658a;
import com.google.gson.internal.bind.C5659b;
import com.google.gson.internal.bind.C5660c;
import com.google.gson.internal.bind.C5661d;
import com.google.gson.internal.bind.C5662e;
import com.google.gson.internal.bind.C5664g;
import com.google.gson.internal.bind.C5665h;
import com.google.gson.internal.bind.C5666i;
import com.google.gson.internal.bind.C5667j;
import com.google.gson.internal.sql.AbstractC5674d;
import com.google.gson.reflect.TypeToken;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import p105L5.AbstractC1561l;
import p105L5.C1552c;
import p105L5.C1553d;
import p105L5.C1556g;
import p132O5.C1803a;
import p132O5.C1805c;
import p132O5.C1806d;
import p132O5.EnumC1804b;

/* JADX INFO: renamed from: com.google.gson.e */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5653e {

    /* JADX INFO: renamed from: A */
    static final C5652d f24518A = C5652d.f24513d;

    /* JADX INFO: renamed from: B */
    static final String f24519B = null;

    /* JADX INFO: renamed from: C */
    static final InterfaceC5651c f24520C = EnumC5650b.f24505n;

    /* JADX INFO: renamed from: D */
    static final InterfaceC5684s f24521D = EnumC5683r.f24720n;

    /* JADX INFO: renamed from: E */
    static final InterfaceC5684s f24522E = EnumC5683r.f24721o;

    /* JADX INFO: renamed from: z */
    static final EnumC5682q f24523z = null;

    /* JADX INFO: renamed from: a */
    private final ThreadLocal f24524a;

    /* JADX INFO: renamed from: b */
    private final ConcurrentMap f24525b;

    /* JADX INFO: renamed from: c */
    private final C1552c f24526c;

    /* JADX INFO: renamed from: d */
    private final C5661d f24527d;

    /* JADX INFO: renamed from: e */
    final List f24528e;

    /* JADX INFO: renamed from: f */
    final C1553d f24529f;

    /* JADX INFO: renamed from: g */
    final InterfaceC5651c f24530g;

    /* JADX INFO: renamed from: h */
    final Map f24531h;

    /* JADX INFO: renamed from: i */
    final boolean f24532i;

    /* JADX INFO: renamed from: j */
    final boolean f24533j;

    /* JADX INFO: renamed from: k */
    final boolean f24534k;

    /* JADX INFO: renamed from: l */
    final boolean f24535l;

    /* JADX INFO: renamed from: m */
    final C5652d f24536m;

    /* JADX INFO: renamed from: n */
    final EnumC5682q f24537n;

    /* JADX INFO: renamed from: o */
    final boolean f24538o;

    /* JADX INFO: renamed from: p */
    final boolean f24539p;

    /* JADX INFO: renamed from: q */
    final String f24540q;

    /* JADX INFO: renamed from: r */
    final int f24541r;

    /* JADX INFO: renamed from: s */
    final int f24542s;

    /* JADX INFO: renamed from: t */
    final EnumC5680o f24543t;

    /* JADX INFO: renamed from: u */
    final List f24544u;

    /* JADX INFO: renamed from: v */
    final List f24545v;

    /* JADX INFO: renamed from: w */
    final InterfaceC5684s f24546w;

    /* JADX INFO: renamed from: x */
    final InterfaceC5684s f24547x;

    /* JADX INFO: renamed from: y */
    final List f24548y;

    /* JADX INFO: renamed from: com.google.gson.e$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC5685t {
        a() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return Double.valueOf(c1803a.mo8624n0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
                return;
            }
            double dDoubleValue = number.doubleValue();
            C5653e.m28145d(dDoubleValue);
            c1805c.mo8639D0(dDoubleValue);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.e$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC5685t {
        b() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return Float.valueOf((float) c1803a.mo8624n0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
                return;
            }
            float fFloatValue = number.floatValue();
            C5653e.m28145d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            c1805c.mo8643L0(number);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.e$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC5685t {
        c() {
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number mo7334b(C1803a c1803a) throws IOException {
            if (c1803a.mo8611S0() != EnumC1804b.NULL) {
                return Long.valueOf(c1803a.mo8607A0());
            }
            c1803a.mo8609H0();
            return null;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, Number number) throws IOException {
            if (number == null) {
                c1805c.mo8647Y();
            } else {
                c1805c.mo8644M0(number.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.google.gson.e$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC5685t f24551a;

        d(AbstractC5685t abstractC5685t) {
            this.f24551a = abstractC5685t;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong mo7334b(C1803a c1803a) {
            return new AtomicLong(((Number) this.f24551a.mo7334b(c1803a)).longValue());
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, AtomicLong atomicLong) {
            this.f24551a.mo7335d(c1805c, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.e$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC5685t {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC5685t f24552a;

        e(AbstractC5685t abstractC5685t) {
            this.f24552a = abstractC5685t;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray mo7334b(C1803a c1803a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c1803a.mo8616b();
            while (c1803a.mo8614Y()) {
                arrayList.add(Long.valueOf(((Number) this.f24552a.mo7334b(c1803a)).longValue()));
            }
            c1803a.mo8625r();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i8 = 0; i8 < size; i8++) {
                atomicLongArray.set(i8, ((Long) arrayList.get(i8)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void mo7335d(C1805c c1805c, AtomicLongArray atomicLongArray) throws IOException {
            c1805c.mo8648c();
            int length = atomicLongArray.length();
            for (int i8 = 0; i8 < length; i8++) {
                this.f24552a.mo7335d(c1805c, Long.valueOf(atomicLongArray.get(i8)));
            }
            c1805c.mo8650n();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.e$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class f extends AbstractC5668k {

        /* JADX INFO: renamed from: a */
        private AbstractC5685t f24553a = null;

        f() {
        }

        /* JADX INFO: renamed from: f */
        private AbstractC5685t m28170f() {
            AbstractC5685t abstractC5685t = this.f24553a;
            if (abstractC5685t != null) {
                return abstractC5685t;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: b */
        public Object mo7334b(C1803a c1803a) {
            return m28170f().mo7334b(c1803a);
        }

        @Override // com.google.gson.AbstractC5685t
        /* JADX INFO: renamed from: d */
        public void mo7335d(C1805c c1805c, Object obj) {
            m28170f().mo7335d(c1805c, obj);
        }

        @Override // com.google.gson.internal.bind.AbstractC5668k
        /* JADX INFO: renamed from: e */
        public AbstractC5685t mo28171e() {
            return m28170f();
        }

        /* JADX INFO: renamed from: g */
        public void m28172g(AbstractC5685t abstractC5685t) {
            if (this.f24553a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f24553a = abstractC5685t;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5653e() {
        C1553d c1553d = C1553d.f6734t;
        InterfaceC5651c interfaceC5651c = f24520C;
        Map map = Collections.EMPTY_MAP;
        C5652d c5652d = f24518A;
        EnumC5682q enumC5682q = f24523z;
        EnumC5680o enumC5680o = EnumC5680o.f24708n;
        String str = f24519B;
        List list = Collections.EMPTY_LIST;
        this(c1553d, interfaceC5651c, map, false, false, false, true, c5652d, enumC5682q, false, true, enumC5680o, str, 2, 2, list, list, list, f24521D, f24522E, list);
    }

    /* JADX INFO: renamed from: a */
    private static void m28142a(Object obj, C1803a c1803a) {
        if (obj != null) {
            try {
                if (c1803a.mo8611S0() == EnumC1804b.END_DOCUMENT) {
                } else {
                    throw new C5679n("JSON document was not fully consumed.");
                }
            } catch (C1806d e9) {
                throw new C5679n(e9);
            } catch (IOException e10) {
                throw new C5656h(e10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC5685t m28143b(AbstractC5685t abstractC5685t) {
        return new d(abstractC5685t).m28339a();
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC5685t m28144c(AbstractC5685t abstractC5685t) {
        return new e(abstractC5685t).m28339a();
    }

    /* JADX INFO: renamed from: d */
    static void m28145d(double d9) {
        if (Double.isNaN(d9) || Double.isInfinite(d9)) {
            throw new IllegalArgumentException(d9 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    /* JADX INFO: renamed from: e */
    private AbstractC5685t m28146e(boolean z8) {
        return z8 ? AbstractC5670m.f24671v : new a();
    }

    /* JADX INFO: renamed from: f */
    private AbstractC5685t m28147f(boolean z8) {
        return z8 ? AbstractC5670m.f24670u : new b();
    }

    /* JADX INFO: renamed from: q */
    private static AbstractC5685t m28148q(EnumC5680o enumC5680o) {
        return enumC5680o == EnumC5680o.f24708n ? AbstractC5670m.f24669t : new c();
    }

    /* JADX INFO: renamed from: g */
    public Object m28149g(C1803a c1803a, TypeToken typeToken) {
        boolean z8;
        EnumC5682q enumC5682qM8613X = c1803a.m8613X();
        EnumC5682q enumC5682q = this.f24537n;
        if (enumC5682q != null) {
            c1803a.m8619g1(enumC5682q);
        } else if (c1803a.m8613X() == EnumC5682q.LEGACY_STRICT) {
            c1803a.m8619g1(EnumC5682q.LENIENT);
        }
        try {
            try {
                try {
                    try {
                        c1803a.mo8611S0();
                        z8 = false;
                        try {
                            Object objMo7334b = m28156n(typeToken).mo7334b(c1803a);
                            c1803a.m8619g1(enumC5682qM8613X);
                            return objMo7334b;
                        } catch (EOFException e9) {
                            e = e9;
                            if (!z8) {
                                throw new C5679n(e);
                            }
                            c1803a.m8619g1(enumC5682qM8613X);
                            return null;
                        }
                    } catch (Throwable th) {
                        c1803a.m8619g1(enumC5682qM8613X);
                        throw th;
                    }
                } catch (EOFException e10) {
                    e = e10;
                    z8 = true;
                }
            } catch (IOException e11) {
                throw new C5679n(e11);
            }
        } catch (AssertionError e12) {
            throw new AssertionError("AssertionError (GSON 2.11.0): " + e12.getMessage(), e12);
        } catch (IllegalStateException e13) {
            throw new C5679n(e13);
        }
    }

    /* JADX INFO: renamed from: h */
    public Object m28150h(AbstractC5655g abstractC5655g, TypeToken typeToken) {
        if (abstractC5655g == null) {
            return null;
        }
        return m28149g(new C5662e(abstractC5655g), typeToken);
    }

    /* JADX INFO: renamed from: i */
    public Object m28151i(AbstractC5655g abstractC5655g, Class cls) {
        return AbstractC1561l.m7365b(cls).cast(m28150h(abstractC5655g, TypeToken.get(cls)));
    }

    /* JADX INFO: renamed from: j */
    public Object m28152j(Reader reader, TypeToken typeToken) {
        C1803a c1803aM28159r = m28159r(reader);
        Object objM28149g = m28149g(c1803aM28159r, typeToken);
        m28142a(objM28149g, c1803aM28159r);
        return objM28149g;
    }

    /* JADX INFO: renamed from: k */
    public Object m28153k(String str, TypeToken typeToken) {
        if (str == null) {
            return null;
        }
        return m28152j(new StringReader(str), typeToken);
    }

    /* JADX INFO: renamed from: l */
    public Object m28154l(String str, Class cls) {
        return AbstractC1561l.m7365b(cls).cast(m28153k(str, TypeToken.get(cls)));
    }

    /* JADX INFO: renamed from: m */
    public Object m28155m(String str, Type type) {
        return m28153k(str, TypeToken.get(type));
    }

    /* JADX INFO: renamed from: n */
    public AbstractC5685t m28156n(TypeToken typeToken) {
        boolean z8;
        Objects.requireNonNull(typeToken, "type must not be null");
        AbstractC5685t abstractC5685t = (AbstractC5685t) this.f24525b.get(typeToken);
        if (abstractC5685t != null) {
            return abstractC5685t;
        }
        Map map = (Map) this.f24524a.get();
        if (map == null) {
            map = new HashMap();
            this.f24524a.set(map);
            z8 = true;
        } else {
            AbstractC5685t abstractC5685t2 = (AbstractC5685t) map.get(typeToken);
            if (abstractC5685t2 != null) {
                return abstractC5685t2;
            }
            z8 = false;
        }
        try {
            f fVar = new f();
            map.put(typeToken, fVar);
            Iterator it = this.f24528e.iterator();
            AbstractC5685t abstractC5685tMo7329a = null;
            while (it.hasNext()) {
                abstractC5685tMo7329a = ((InterfaceC5686u) it.next()).mo7329a(this, typeToken);
                if (abstractC5685tMo7329a != null) {
                    fVar.m28172g(abstractC5685tMo7329a);
                    map.put(typeToken, abstractC5685tMo7329a);
                    break;
                }
            }
            if (z8) {
                this.f24524a.remove();
            }
            if (abstractC5685tMo7329a != null) {
                if (z8) {
                    this.f24525b.putAll(map);
                }
                return abstractC5685tMo7329a;
            }
            throw new IllegalArgumentException("GSON (2.11.0) cannot handle " + typeToken);
        } catch (Throwable th) {
            if (z8) {
                this.f24524a.remove();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    public AbstractC5685t m28157o(Class cls) {
        return m28156n(TypeToken.get(cls));
    }

    /* JADX INFO: renamed from: p */
    public AbstractC5685t m28158p(InterfaceC5686u interfaceC5686u, TypeToken typeToken) {
        Objects.requireNonNull(interfaceC5686u, "skipPast must not be null");
        Objects.requireNonNull(typeToken, "type must not be null");
        if (this.f24527d.m28199e(typeToken, interfaceC5686u)) {
            interfaceC5686u = this.f24527d;
        }
        boolean z8 = false;
        for (InterfaceC5686u interfaceC5686u2 : this.f24528e) {
            if (z8) {
                AbstractC5685t abstractC5685tMo7329a = interfaceC5686u2.mo7329a(this, typeToken);
                if (abstractC5685tMo7329a != null) {
                    return abstractC5685tMo7329a;
                }
            } else if (interfaceC5686u2 == interfaceC5686u) {
                z8 = true;
            }
        }
        if (!z8) {
            return m28156n(typeToken);
        }
        throw new IllegalArgumentException("GSON cannot serialize or deserialize " + typeToken);
    }

    /* JADX INFO: renamed from: r */
    public C1803a m28159r(Reader reader) {
        C1803a c1803a = new C1803a(reader);
        EnumC5682q enumC5682q = this.f24537n;
        if (enumC5682q == null) {
            enumC5682q = EnumC5682q.LEGACY_STRICT;
        }
        c1803a.m8619g1(enumC5682q);
        return c1803a;
    }

    public String toString() {
        return "{serializeNulls:" + this.f24532i + ",factories:" + this.f24528e + ",instanceCreators:" + this.f24526c + "}";
    }

    C5653e(C1553d c1553d, InterfaceC5651c interfaceC5651c, Map map, boolean z8, boolean z9, boolean z10, boolean z11, C5652d c5652d, EnumC5682q enumC5682q, boolean z12, boolean z13, EnumC5680o enumC5680o, String str, int i8, int i9, List list, List list2, List list3, InterfaceC5684s interfaceC5684s, InterfaceC5684s interfaceC5684s2, List list4) {
        this.f24524a = new ThreadLocal();
        this.f24525b = new ConcurrentHashMap();
        this.f24529f = c1553d;
        this.f24530g = interfaceC5651c;
        this.f24531h = map;
        C1552c c1552c = new C1552c(map, z13, list4);
        this.f24526c = c1552c;
        this.f24532i = z8;
        this.f24533j = z9;
        this.f24534k = z10;
        this.f24535l = z11;
        this.f24536m = c5652d;
        this.f24537n = enumC5682q;
        this.f24538o = z12;
        this.f24539p = z13;
        this.f24543t = enumC5680o;
        this.f24540q = str;
        this.f24541r = i8;
        this.f24542s = i9;
        this.f24544u = list;
        this.f24545v = list2;
        this.f24546w = interfaceC5684s;
        this.f24547x = interfaceC5684s2;
        this.f24548y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(AbstractC5670m.f24648W);
        arrayList.add(C5666i.m28220e(interfaceC5684s));
        arrayList.add(c1553d);
        arrayList.addAll(list3);
        arrayList.add(AbstractC5670m.f24628C);
        arrayList.add(AbstractC5670m.f24662m);
        arrayList.add(AbstractC5670m.f24656g);
        arrayList.add(AbstractC5670m.f24658i);
        arrayList.add(AbstractC5670m.f24660k);
        AbstractC5685t abstractC5685tM28148q = m28148q(enumC5680o);
        arrayList.add(AbstractC5670m.m28244b(Long.TYPE, Long.class, abstractC5685tM28148q));
        arrayList.add(AbstractC5670m.m28244b(Double.TYPE, Double.class, m28146e(z12)));
        arrayList.add(AbstractC5670m.m28244b(Float.TYPE, Float.class, m28147f(z12)));
        arrayList.add(C5665h.m28216e(interfaceC5684s2));
        arrayList.add(AbstractC5670m.f24664o);
        arrayList.add(AbstractC5670m.f24666q);
        arrayList.add(AbstractC5670m.m28243a(AtomicLong.class, m28143b(abstractC5685tM28148q)));
        arrayList.add(AbstractC5670m.m28243a(AtomicLongArray.class, m28144c(abstractC5685tM28148q)));
        arrayList.add(AbstractC5670m.f24668s);
        arrayList.add(AbstractC5670m.f24673x);
        arrayList.add(AbstractC5670m.f24630E);
        arrayList.add(AbstractC5670m.f24632G);
        arrayList.add(AbstractC5670m.m28243a(BigDecimal.class, AbstractC5670m.f24675z));
        arrayList.add(AbstractC5670m.m28243a(BigInteger.class, AbstractC5670m.f24626A));
        arrayList.add(AbstractC5670m.m28243a(C1556g.class, AbstractC5670m.f24627B));
        arrayList.add(AbstractC5670m.f24634I);
        arrayList.add(AbstractC5670m.f24636K);
        arrayList.add(AbstractC5670m.f24640O);
        arrayList.add(AbstractC5670m.f24642Q);
        arrayList.add(AbstractC5670m.f24646U);
        arrayList.add(AbstractC5670m.f24638M);
        arrayList.add(AbstractC5670m.f24653d);
        arrayList.add(C5660c.f24562c);
        arrayList.add(AbstractC5670m.f24644S);
        if (AbstractC5674d.f24700a) {
            arrayList.add(AbstractC5674d.f24704e);
            arrayList.add(AbstractC5674d.f24703d);
            arrayList.add(AbstractC5674d.f24705f);
        }
        arrayList.add(C5658a.f24556c);
        arrayList.add(AbstractC5670m.f24651b);
        arrayList.add(new C5659b(c1552c));
        arrayList.add(new C5664g(c1552c, z9));
        C5661d c5661d = new C5661d(c1552c);
        this.f24527d = c5661d;
        arrayList.add(c5661d);
        arrayList.add(AbstractC5670m.f24649X);
        arrayList.add(new C5667j(c1552c, interfaceC5651c, c1553d, c5661d, list4));
        this.f24528e = Collections.unmodifiableList(arrayList);
    }
}
