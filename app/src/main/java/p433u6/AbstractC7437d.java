package p433u6;

import android.content.Context;
import com.s0und.s0undtv.database.AppDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.AbstractC6561l;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p115M6.AbstractC1640c;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC6996L0;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7048i;
import p398q7.AbstractC7052k;
import p398q7.C7040f0;
import p398q7.InterfaceC7001O;
import p469y6.C7931h;
import p469y6.EnumC7932i;

/* JADX INFO: renamed from: u6.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7437d {

    /* JADX INFO: renamed from: a */
    public static final a f32313a = new a(null);

    /* JADX INFO: renamed from: u6.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: u6.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8154a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            Object f32314n;

            /* JADX INFO: renamed from: o */
            int f32315o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ Context f32316p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ EnumC7932i f32317q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ String f32318r;

            /* JADX INFO: renamed from: s */
            final /* synthetic */ InterfaceC7444k f32319s;

            /* JADX INFO: renamed from: u6.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8155a extends AbstractC6562m implements InterfaceC6127p {

                /* JADX INFO: renamed from: n */
                int f32320n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ List f32321o;

                /* JADX INFO: renamed from: p */
                final /* synthetic */ InterfaceC7444k f32322p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C8155a(List list, InterfaceC7444k interfaceC7444k, InterfaceC2717e interfaceC2717e) {
                    super(2, interfaceC2717e);
                    this.f32321o = list;
                    this.f32322p = interfaceC7444k;
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                    return new C8155a(this.f32321o, this.f32322p, interfaceC2717e);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    AbstractC2870b.m13422e();
                    if (this.f32320n != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                    if (this.f32321o.size() == 1) {
                        this.f32322p.mo91a(true);
                    } else {
                        this.f32322p.mo91a(false);
                    }
                    return C2267A.f9604a;
                }

                @Override // p295f7.InterfaceC6127p
                public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                    return ((C8155a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8154a(Context context, EnumC7932i enumC7932i, String str, InterfaceC7444k interfaceC7444k, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f32316p = context;
                this.f32317q = enumC7932i;
                this.f32318r = str;
                this.f32319s = interfaceC7444k;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new C8154a(this.f32316p, this.f32317q, this.f32318r, this.f32319s, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f32315o;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    a aVar = AbstractC7437d.f32313a;
                    aVar.m35053e(this.f32316p, this.f32317q);
                    List listM35052c = aVar.m35052c(this.f32317q);
                    String str = this.f32318r;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listM35052c) {
                        if (AbstractC6232n.m30999a((String) obj2, str)) {
                            arrayList.add(obj2);
                        }
                    }
                    AbstractC6996L0 abstractC6996L0M33279c = C7040f0.m33279c();
                    C8155a c8155a = new C8155a(arrayList, this.f32319s, null);
                    this.f32314n = AbstractC6561l.m32033a(arrayList);
                    this.f32315o = 1;
                    if (AbstractC7048i.m33289g(abstractC6996L0M33279c, c8155a, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
                return C2267A.f9604a;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((C8154a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: u6.d$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class b extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f32323n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Context f32324o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ String f32325p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ EnumC7932i f32326q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ InterfaceC7443j f32327r;

            /* JADX INFO: renamed from: u6.d$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8156a extends AbstractC6562m implements InterfaceC6127p {

                /* JADX INFO: renamed from: n */
                int f32328n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ InterfaceC7443j f32329o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C8156a(InterfaceC7443j interfaceC7443j, InterfaceC2717e interfaceC2717e) {
                    super(2, interfaceC2717e);
                    this.f32329o = interfaceC7443j;
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                    return new C8156a(this.f32329o, interfaceC2717e);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    AbstractC2870b.m13422e();
                    if (this.f32328n != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                    this.f32329o.mo90a();
                    return C2267A.f9604a;
                }

                @Override // p295f7.InterfaceC6127p
                public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                    return ((C8156a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Context context, String str, EnumC7932i enumC7932i, InterfaceC7443j interfaceC7443j, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f32324o = context;
                this.f32325p = str;
                this.f32326q = enumC7932i;
                this.f32327r = interfaceC7443j;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new b(this.f32324o, this.f32325p, this.f32326q, this.f32327r, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f32323n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AppDatabase.m28918c0(this.f32324o).mo28919a0().mo37207a(this.f32325p, this.f32326q.name());
                    AbstractC7437d.f32313a.m35053e(this.f32324o, this.f32326q);
                    AbstractC6996L0 abstractC6996L0M33279c = C7040f0.m33279c();
                    C8156a c8156a = new C8156a(this.f32327r, null);
                    this.f32323n = 1;
                    if (AbstractC7048i.m33289g(abstractC6996L0M33279c, c8156a, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
                return C2267A.f9604a;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: u6.d$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class c extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            Object f32330n;

            /* JADX INFO: renamed from: o */
            int f32331o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ String f32332p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ EnumC7932i f32333q;

            /* JADX INFO: renamed from: r */
            final /* synthetic */ Context f32334r;

            /* JADX INFO: renamed from: s */
            final /* synthetic */ InterfaceC7443j f32335s;

            /* JADX INFO: renamed from: u6.d$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8157a extends AbstractC6562m implements InterfaceC6127p {

                /* JADX INFO: renamed from: n */
                int f32336n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ InterfaceC7443j f32337o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C8157a(InterfaceC7443j interfaceC7443j, InterfaceC2717e interfaceC2717e) {
                    super(2, interfaceC2717e);
                    this.f32337o = interfaceC7443j;
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                    return new C8157a(this.f32337o, interfaceC2717e);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    AbstractC2870b.m13422e();
                    if (this.f32336n != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                    this.f32337o.mo90a();
                    return C2267A.f9604a;
                }

                @Override // p295f7.InterfaceC6127p
                public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                    return ((C8157a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(String str, EnumC7932i enumC7932i, Context context, InterfaceC7443j interfaceC7443j, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f32332p = str;
                this.f32333q = enumC7932i;
                this.f32334r = context;
                this.f32335s = interfaceC7443j;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return new c(this.f32332p, this.f32333q, this.f32334r, this.f32335s, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f32331o;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    C7931h c7931h = new C7931h();
                    c7931h.m37222d(this.f32332p);
                    c7931h.m37223e(this.f32333q.name());
                    AppDatabase.m28918c0(this.f32334r).mo28919a0().mo37209c(c7931h);
                    AbstractC7437d.f32313a.m35053e(this.f32334r, this.f32333q);
                    AbstractC6996L0 abstractC6996L0M33279c = C7040f0.m33279c();
                    C8157a c8157a = new C8157a(this.f32335s, null);
                    this.f32330n = AbstractC6561l.m32033a(c7931h);
                    this.f32331o = 1;
                    if (AbstractC7048i.m33289g(abstractC6996L0M33279c, c8157a, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                }
                return C2267A.f9604a;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((c) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final List m35052c(EnumC7932i enumC7932i) {
            List list;
            String str;
            if (enumC7932i == EnumC7932i.GAME) {
                list = AbstractC1640c.f7062L;
                str = "FAVORITE_GAMES";
            } else {
                list = AbstractC1640c.f7061K;
                str = "FAVORITE_CHANNELS";
            }
            AbstractC6232n.m31002d(list, str);
            return list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public final void m35053e(Context context, EnumC7932i enumC7932i) {
            List listMo37210d = AppDatabase.m28918c0(context).mo28919a0().mo37210d(enumC7932i.name());
            if (enumC7932i == EnumC7932i.GAME) {
                AbstractC1640c.f7062L = listMo37210d;
            } else {
                AbstractC1640c.f7061K = listMo37210d;
            }
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m35054h(a aVar, Context context, String str, InterfaceC7443j interfaceC7443j, EnumC7932i enumC7932i, int i8, Object obj) {
            if ((i8 & 8) != 0) {
                enumC7932i = EnumC7932i.CHANNEL;
            }
            aVar.m35058g(context, str, interfaceC7443j, enumC7932i);
        }

        /* JADX INFO: renamed from: k */
        public static /* synthetic */ void m35055k(a aVar, Context context, String str, InterfaceC7443j interfaceC7443j, EnumC7932i enumC7932i, int i8, Object obj) {
            if ((i8 & 8) != 0) {
                enumC7932i = EnumC7932i.CHANNEL;
            }
            aVar.m35060j(context, str, interfaceC7443j, enumC7932i);
        }

        /* JADX INFO: renamed from: d */
        public final void m35056d(Context context, String str, InterfaceC7444k interfaceC7444k, EnumC7932i enumC7932i) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "ID");
            AbstractC6232n.m31003e(interfaceC7444k, "callback");
            AbstractC6232n.m31003e(enumC7932i, "type");
            AbstractC7052k.m33295d(AbstractC7003P.m33195a(C7040f0.m33278b()), null, null, new C8154a(context, enumC7932i, str, interfaceC7444k, null), 3, null);
        }

        /* JADX INFO: renamed from: f */
        public final void m35057f(Context context, String str, InterfaceC7443j interfaceC7443j) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "ID");
            AbstractC6232n.m31003e(interfaceC7443j, "callback");
            m35054h(this, context, str, interfaceC7443j, null, 8, null);
        }

        /* JADX INFO: renamed from: g */
        public final void m35058g(Context context, String str, InterfaceC7443j interfaceC7443j, EnumC7932i enumC7932i) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "ID");
            AbstractC6232n.m31003e(interfaceC7443j, "callback");
            AbstractC6232n.m31003e(enumC7932i, "type");
            AbstractC7052k.m33295d(AbstractC7003P.m33195a(C7040f0.m33278b()), null, null, new b(context, str, enumC7932i, interfaceC7443j, null), 3, null);
        }

        /* JADX INFO: renamed from: i */
        public final void m35059i(Context context, String str, InterfaceC7443j interfaceC7443j) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "ID");
            AbstractC6232n.m31003e(interfaceC7443j, "callback");
            m35055k(this, context, str, interfaceC7443j, null, 8, null);
        }

        /* JADX INFO: renamed from: j */
        public final void m35060j(Context context, String str, InterfaceC7443j interfaceC7443j, EnumC7932i enumC7932i) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC6232n.m31003e(str, "ID");
            AbstractC6232n.m31003e(interfaceC7443j, "callback");
            AbstractC6232n.m31003e(enumC7932i, "type");
            AbstractC7052k.m33295d(AbstractC7003P.m33195a(C7040f0.m33278b()), null, null, new c(str, enumC7932i, context, interfaceC7443j, null), 3, null);
        }

        private a() {
        }
    }
}
