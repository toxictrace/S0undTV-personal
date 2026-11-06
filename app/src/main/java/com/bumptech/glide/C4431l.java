package com.bumptech.glide;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C4440f;
import com.bumptech.glide.load.data.InterfaceC4439e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p126O.InterfaceC1767e;
import p156R2.InterfaceC2251d;
import p156R2.InterfaceC2258k;
import p156R2.InterfaceC2259l;
import p174T2.C2440k;
import p174T2.C2451v;
import p174T2.InterfaceC2453x;
import p210X2.C2809p;
import p210X2.InterfaceC2808o;
import p291f3.C6069f;
import p291f3.InterfaceC6068e;
import p321i3.C6345a;
import p321i3.C6346b;
import p321i3.C6347c;
import p321i3.C6348d;
import p321i3.C6349e;
import p321i3.C6350f;
import p375o3.AbstractC6774a;

/* JADX INFO: renamed from: com.bumptech.glide.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4431l {

    /* JADX INFO: renamed from: a */
    private final C2809p f20643a;

    /* JADX INFO: renamed from: b */
    private final C6345a f20644b;

    /* JADX INFO: renamed from: c */
    private final C6349e f20645c;

    /* JADX INFO: renamed from: d */
    private final C6350f f20646d;

    /* JADX INFO: renamed from: e */
    private final C4440f f20647e;

    /* JADX INFO: renamed from: f */
    private final C6069f f20648f;

    /* JADX INFO: renamed from: g */
    private final C6346b f20649g;

    /* JADX INFO: renamed from: h */
    private final C6348d f20650h = new C6348d();

    /* JADX INFO: renamed from: i */
    private final C6347c f20651i = new C6347c();

    /* JADX INFO: renamed from: j */
    private final InterfaceC1767e f20652j;

    /* JADX INFO: renamed from: com.bumptech.glide.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.l$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public c(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public c(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.l$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d extends a {
        public d(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.l$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class e extends a {
        public e(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public C4431l() {
        InterfaceC1767e interfaceC1767eM32462e = AbstractC6774a.m32462e();
        this.f20652j = interfaceC1767eM32462e;
        this.f20643a = new C2809p(interfaceC1767eM32462e);
        this.f20644b = new C6345a();
        this.f20645c = new C6349e();
        this.f20646d = new C6350f();
        this.f20647e = new C4440f();
        this.f20648f = new C6069f();
        this.f20649g = new C6346b();
        m23254v(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    /* JADX INFO: renamed from: f */
    private List m23233f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f20645c.m31361d(cls, cls2)) {
            for (Class cls5 : this.f20648f.m30583b(cls4, cls3)) {
                arrayList.add(new C2440k(cls, cls4, cls5, this.f20645c.m31360b(cls, cls4), this.f20648f.m30582a(cls4, cls5), this.f20652j));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public C4431l m23234a(Class cls, InterfaceC2251d interfaceC2251d) {
        this.f20644b.m31347a(cls, interfaceC2251d);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C4431l m23235b(Class cls, InterfaceC2259l interfaceC2259l) {
        this.f20646d.m31365a(cls, interfaceC2259l);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C4431l m23236c(Class cls, Class cls2, InterfaceC2258k interfaceC2258k) {
        m23238e("legacy_append", cls, cls2, interfaceC2258k);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C4431l m23237d(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
        this.f20643a.m13271a(cls, cls2, interfaceC2808o);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C4431l m23238e(String str, Class cls, Class cls2, InterfaceC2258k interfaceC2258k) {
        this.f20645c.m31359a(str, interfaceC2258k, cls, cls2);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public List m23239g() {
        List listM31351b = this.f20649g.m31351b();
        if (listM31351b.isEmpty()) {
            throw new b();
        }
        return listM31351b;
    }

    /* JADX INFO: renamed from: h */
    public C2451v m23240h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        C2451v c2451vM31353a = this.f20651i.m31353a(cls, cls2, cls3);
        C2451v c2451v = null;
        if (this.f20651i.m31354c(c2451vM31353a)) {
            return null;
        }
        if (c2451vM31353a != null) {
            return c2451vM31353a;
        }
        List listM23233f = m23233f(cls, cls2, cls3);
        if (listM23233f.isEmpty()) {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
        } else {
            cls4 = cls;
            cls5 = cls2;
            cls6 = cls3;
            c2451v = new C2451v(cls4, cls5, cls6, listM23233f, this.f20652j);
        }
        this.f20651i.m31355d(cls4, cls5, cls6, c2451v);
        return c2451v;
    }

    /* JADX INFO: renamed from: i */
    public List m23241i(Object obj) {
        return this.f20643a.m13273d(obj);
    }

    /* JADX INFO: renamed from: j */
    public List m23242j(Class cls, Class cls2, Class cls3) {
        List listM31356a = this.f20650h.m31356a(cls, cls2, cls3);
        if (listM31356a == null) {
            listM31356a = new ArrayList();
            Iterator it = this.f20643a.m13272c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f20645c.m31361d((Class) it.next(), cls2)) {
                    if (!this.f20648f.m30583b(cls4, cls3).isEmpty() && !listM31356a.contains(cls4)) {
                        listM31356a.add(cls4);
                    }
                }
            }
            this.f20650h.m31357b(cls, cls2, cls3, Collections.unmodifiableList(listM31356a));
        }
        return listM31356a;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC2259l m23243k(InterfaceC2453x interfaceC2453x) {
        InterfaceC2259l interfaceC2259lM31366b = this.f20646d.m31366b(interfaceC2453x.mo10141d());
        if (interfaceC2259lM31366b != null) {
            return interfaceC2259lM31366b;
        }
        throw new d(interfaceC2453x.mo10141d());
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC4439e m23244l(Object obj) {
        return this.f20647e.m23283a(obj);
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC2251d m23245m(Object obj) {
        InterfaceC2251d interfaceC2251dM31348b = this.f20644b.m31348b(obj.getClass());
        if (interfaceC2251dM31348b != null) {
            return interfaceC2251dM31348b;
        }
        throw new e(obj.getClass());
    }

    /* JADX INFO: renamed from: n */
    public boolean m23246n(InterfaceC2453x interfaceC2453x) {
        return this.f20646d.m31366b(interfaceC2453x.mo10141d()) != null;
    }

    /* JADX INFO: renamed from: o */
    public C4431l m23247o(Class cls, InterfaceC2259l interfaceC2259l) {
        this.f20646d.m31367c(cls, interfaceC2259l);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public C4431l m23248p(Class cls, Class cls2, InterfaceC2258k interfaceC2258k) {
        m23250r("legacy_prepend_all", cls, cls2, interfaceC2258k);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public C4431l m23249q(Class cls, Class cls2, InterfaceC2808o interfaceC2808o) {
        this.f20643a.m13274f(cls, cls2, interfaceC2808o);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public C4431l m23250r(String str, Class cls, Class cls2, InterfaceC2258k interfaceC2258k) {
        this.f20645c.m31362e(str, interfaceC2258k, cls, cls2);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public C4431l m23251s(ImageHeaderParser imageHeaderParser) {
        this.f20649g.m31350a(imageHeaderParser);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C4431l m23252t(InterfaceC4439e.a aVar) {
        this.f20647e.m23284b(aVar);
        return this;
    }

    /* JADX INFO: renamed from: u */
    public C4431l m23253u(Class cls, Class cls2, InterfaceC6068e interfaceC6068e) {
        this.f20648f.m30584c(cls, cls2, interfaceC6068e);
        return this;
    }

    /* JADX INFO: renamed from: v */
    public final C4431l m23254v(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f20645c.m31363f(arrayList);
        return this;
    }
}
