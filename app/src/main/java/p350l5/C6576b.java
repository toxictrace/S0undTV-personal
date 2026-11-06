package p350l5;

import android.content.Context;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p216Y.InterfaceC2913i;
import p257c0.AbstractC4316a;
import p257c0.AbstractC4324i;
import p268d0.AbstractC5858f;
import p268d0.AbstractC5861i;
import p268d0.C5855c;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6215C;
import p305g7.AbstractC6232n;
import p305g7.C6240v;
import p325i7.InterfaceC6384a;
import p361m7.InterfaceC6683h;
import p398q7.AbstractC7050j;
import p398q7.InterfaceC7001O;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;

/* JADX INFO: renamed from: l5.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6576b {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ InterfaceC6683h[] f28874f = {AbstractC6215C.m30957f(new C6240v(C6576b.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: a */
    private final Context f28875a;

    /* JADX INFO: renamed from: b */
    private final String f28876b;

    /* JADX INFO: renamed from: c */
    private final ThreadLocal f28877c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC6384a f28878d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC2913i f28879e;

    /* JADX INFO: renamed from: l5.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f28880n;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ InterfaceC6123l f28882p;

        /* JADX INFO: renamed from: l5.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8140a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f28883n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f28884o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ InterfaceC6123l f28885p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8140a(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f28885p = interfaceC6123l;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                C8140a c8140a = new C8140a(this.f28885p, interfaceC2717e);
                c8140a.f28884o = obj;
                return c8140a;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C5855c c5855c, InterfaceC2717e interfaceC2717e) {
                return ((C8140a) create(c5855c, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                AbstractC2870b.m13422e();
                if (this.f28883n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
                this.f28885p.mo103a((C5855c) this.f28884o);
                return C2267A.f9604a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC6123l interfaceC6123l, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f28882p = interfaceC6123l;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C6576b.this.new a(this.f28882p, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f28880n;
            try {
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    if (AbstractC6232n.m30999a(C6576b.this.f28877c.get(), AbstractC6551b.m32017a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    C6576b.this.f28877c.set(AbstractC6551b.m32017a(true));
                    InterfaceC2913i interfaceC2913i = C6576b.this.f28879e;
                    C8140a c8140a = new C8140a(this.f28882p, null);
                    this.f28880n = 1;
                    obj = AbstractC5861i.m29414a(interfaceC2913i, c8140a, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
                AbstractC5858f abstractC5858f = (AbstractC5858f) obj;
                C6576b.this.f28877c.set(AbstractC6551b.m32017a(false));
                return abstractC5858f;
            } catch (Throwable th) {
                C6576b.this.f28877c.set(AbstractC6551b.m32017a(false));
                throw th;
            }
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    /* JADX INFO: renamed from: l5.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f28886n;

        b(InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return C6576b.this.new b(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Map mapMo29388a;
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f28886n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e data = C6576b.this.f28879e.getData();
                this.f28886n = 1;
                obj = AbstractC7386g.m34746o(data, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC2284p.m10703b(obj);
            }
            AbstractC5858f abstractC5858f = (AbstractC5858f) obj;
            return (abstractC5858f == null || (mapMo29388a = abstractC5858f.mo29388a()) == null) ? AbstractC2345G.m10924i() : mapMo29388a;
        }

        @Override // p295f7.InterfaceC6127p
        public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
            return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    public C6576b(Context context, String str) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(str, "name");
        this.f28875a = context;
        this.f28876b = str;
        this.f28877c = new ThreadLocal();
        this.f28878d = AbstractC4316a.m22645b(str, null, new InterfaceC6123l() { // from class: l5.a
            @Override // p295f7.InterfaceC6123l
            /* JADX INFO: renamed from: a */
            public final Object mo103a(Object obj) {
                return C6576b.m32048d(this.f28873n, (Context) obj);
            }
        }, null, 10, null);
        this.f28879e = m32049g(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final List m32048d(C6576b c6576b, Context context) {
        AbstractC6232n.m31003e(context, "it");
        return AbstractC2370p.m11030d(AbstractC4324i.m22709b(context, c6576b.f28876b, null, 4, null));
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC2913i m32049g(Context context) {
        return (InterfaceC2913i) this.f28878d.mo22649a(context, f28874f[0]);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC5858f m32050e(InterfaceC6123l interfaceC6123l) {
        AbstractC6232n.m31003e(interfaceC6123l, "transform");
        return (AbstractC5858f) AbstractC7050j.m33291b(null, new a(interfaceC6123l, null), 1, null);
    }

    /* JADX INFO: renamed from: f */
    public final Map m32051f() {
        return (Map) AbstractC7050j.m33291b(null, new b(null), 1, null);
    }
}
