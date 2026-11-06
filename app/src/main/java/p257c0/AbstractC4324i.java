package p257c0;

import android.content.Context;
import androidx.activity.AbstractC3325r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p247b0.C4227a;
import p247b0.C4229c;
import p268d0.AbstractC5858f;
import p268d0.AbstractC5860h;
import p268d0.C5855c;
import p295f7.InterfaceC6127p;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c0.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4324i {

    /* JADX INFO: renamed from: a */
    private static final Set f20191a = new LinkedHashSet();

    /* JADX INFO: renamed from: c0.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6128q {

        /* JADX INFO: renamed from: n */
        int f20192n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f20193o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f20194p;

        a(InterfaceC2717e interfaceC2717e) {
            super(3, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6128q
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object mo2553e(C4229c c4229c, AbstractC5858f abstractC5858f, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(interfaceC2717e);
            aVar.f20193o = c4229c;
            aVar.f20194p = abstractC5858f;
            return aVar.invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f20192n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            C4229c c4229c = (C4229c) this.f20193o;
            AbstractC5858f abstractC5858f = (AbstractC5858f) this.f20194p;
            Set setKeySet = abstractC5858f.mo29388a().keySet();
            ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC5858f.a) it.next()).m29403a());
            }
            Map mapM22212a = c4229c.m22212a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapM22212a.entrySet()) {
                if (!arrayList.contains((String) entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C5855c c5855cM29401c = abstractC5858f.m29401c();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str = (String) entry2.getKey();
                Object value = entry2.getValue();
                if (value instanceof Boolean) {
                    c5855cM29401c.m29394i(AbstractC5860h.m29406a(str), value);
                } else if (value instanceof Float) {
                    c5855cM29401c.m29394i(AbstractC5860h.m29409d(str), value);
                } else if (value instanceof Integer) {
                    c5855cM29401c.m29394i(AbstractC5860h.m29410e(str), value);
                } else if (value instanceof Long) {
                    c5855cM29401c.m29394i(AbstractC5860h.m29411f(str), value);
                } else if (value instanceof String) {
                    c5855cM29401c.m29394i(AbstractC5860h.m29412g(str), value);
                } else if (value instanceof Set) {
                    AbstractC5858f.a aVarM29413h = AbstractC5860h.m29413h(str);
                    AbstractC6232n.m31001c(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                    c5855cM29401c.m29394i(aVarM29413h, (Set) value);
                }
            }
            return c5855cM29401c.m29402d();
        }
    }

    /* JADX INFO: renamed from: c0.i$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f20195n;

        /* JADX INFO: renamed from: o */
        /* synthetic */ Object f20196o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Set f20197p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Set set, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f20197p = set;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            b bVar = new b(this.f20197p, interfaceC2717e);
            bVar.f20196o = obj;
            return bVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC5858f abstractC5858f, InterfaceC2717e interfaceC2717e) {
            return ((b) create(abstractC5858f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f20195n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            Set setKeySet = ((AbstractC5858f) this.f20196o).mo29388a().keySet();
            ArrayList arrayList = new ArrayList(AbstractC2370p.m11047u(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(((AbstractC5858f.a) it.next()).m29403a());
            }
            boolean z8 = true;
            if (this.f20197p != AbstractC4324i.m22710c()) {
                Set set = this.f20197p;
                if (AbstractC3325r.m14835a(set) && set.isEmpty()) {
                    z8 = false;
                } else {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (!arrayList.contains((String) it2.next())) {
                        }
                    }
                    z8 = false;
                }
            }
            return AbstractC6551b.m32017a(z8);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C4227a m22708a(Context context, String str, Set set) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "sharedPreferencesName");
        AbstractC6232n.m31003e(set, "keysToMigrate");
        return set == f20191a ? new C4227a(context, str, null, m22712e(set), m22711d(), 4, null) : new C4227a(context, str, set, m22712e(set), m22711d());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C4227a m22709b(Context context, String str, Set set, int i8, Object obj) {
        if ((i8 & 4) != 0) {
            set = f20191a;
        }
        return m22708a(context, str, set);
    }

    /* JADX INFO: renamed from: c */
    public static final Set m22710c() {
        return f20191a;
    }

    /* JADX INFO: renamed from: d */
    private static final InterfaceC6128q m22711d() {
        return new a(null);
    }

    /* JADX INFO: renamed from: e */
    private static final InterfaceC6127p m22712e(Set set) {
        return new b(set, null);
    }
}
