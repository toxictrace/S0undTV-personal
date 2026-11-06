package p128O1;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC4034a;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC4035b;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC4046m;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC4047n;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC4048o;
import com.google.common.util.concurrent.InterfaceFutureC5571h;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p119N1.AbstractC1743b;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.C7040f0;
import p398q7.InterfaceC7001O;

/* JADX INFO: renamed from: O1.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1776a {

    /* JADX INFO: renamed from: a */
    public static final b f7823a = new b(null);

    /* JADX INFO: renamed from: O1.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class a extends AbstractC1776a {

        /* JADX INFO: renamed from: b */
        private final AbstractC4035b f7824b;

        /* JADX INFO: renamed from: O1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8046a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7825n;

            C8046a(AbstractC4034a abstractC4034a, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new C8046a(null, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7825n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4035b abstractC4035b = a.this.f7824b;
                    this.f7825n = 1;
                    if (abstractC4035b.mo20572a(null, this) == objE) {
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
                return ((C8046a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: O1.a$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class b extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7827n;

            b(InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new b(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7827n;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj);
                    return obj;
                }
                AbstractC2284p.m10703b(obj);
                AbstractC4035b abstractC4035b = a.this.f7824b;
                this.f7827n = 1;
                Object objMo20573b = abstractC4035b.mo20573b(this);
                return objMo20573b == objE ? objE : objMo20573b;
            }

            @Override // p295f7.InterfaceC6127p
            public final Object invoke(InterfaceC7001O interfaceC7001O, InterfaceC2717e interfaceC2717e) {
                return ((b) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: O1.a$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class c extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7829n;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ Uri f7831p;

            /* JADX INFO: renamed from: q */
            final /* synthetic */ InputEvent f7832q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Uri uri, InputEvent inputEvent, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f7831p = uri;
                this.f7832q = inputEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new c(this.f7831p, this.f7832q, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7829n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4035b abstractC4035b = a.this.f7824b;
                    Uri uri = this.f7831p;
                    InputEvent inputEvent = this.f7832q;
                    this.f7829n = 1;
                    if (abstractC4035b.mo20574c(uri, inputEvent, this) == objE) {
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

        /* JADX INFO: renamed from: O1.a$a$d */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class d extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7833n;

            d(AbstractC4046m abstractC4046m, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new d(null, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7833n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4035b abstractC4035b = a.this.f7824b;
                    this.f7833n = 1;
                    if (abstractC4035b.mo20575d(null, this) == objE) {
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
                return ((d) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: O1.a$a$e */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class e extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7835n;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ Uri f7837p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(Uri uri, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f7837p = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new e(this.f7837p, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7835n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4035b abstractC4035b = a.this.f7824b;
                    Uri uri = this.f7837p;
                    this.f7835n = 1;
                    if (abstractC4035b.mo20576e(uri, this) == objE) {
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
                return ((e) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: O1.a$a$f */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class f extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7838n;

            f(AbstractC4047n abstractC4047n, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new f(null, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7838n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4035b abstractC4035b = a.this.f7824b;
                    this.f7838n = 1;
                    if (abstractC4035b.mo20577f(null, this) == objE) {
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
                return ((f) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        /* JADX INFO: renamed from: O1.a$a$g */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class g extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f7840n;

            g(AbstractC4048o abstractC4048o, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                return a.this.new g(null, interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f7840n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    AbstractC4035b abstractC4035b = a.this.f7824b;
                    this.f7840n = 1;
                    if (abstractC4035b.mo20578g(null, this) == objE) {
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
                return ((g) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }
        }

        public a(AbstractC4035b abstractC4035b) {
            AbstractC6232n.m31003e(abstractC4035b, "mMeasurementManager");
            this.f7824b = abstractC4035b;
        }

        @Override // p128O1.AbstractC1776a
        /* JADX INFO: renamed from: b */
        public InterfaceFutureC5571h mo8457b() {
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // p128O1.AbstractC1776a
        /* JADX INFO: renamed from: c */
        public InterfaceFutureC5571h mo8458c(Uri uri) {
            AbstractC6232n.m31003e(uri, "trigger");
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new e(uri, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: e */
        public InterfaceFutureC5571h m8460e(AbstractC4034a abstractC4034a) {
            AbstractC6232n.m31003e(abstractC4034a, "deletionRequest");
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new C8046a(abstractC4034a, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: f */
        public InterfaceFutureC5571h m8461f(Uri uri, InputEvent inputEvent) {
            AbstractC6232n.m31003e(uri, "attributionSource");
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new c(uri, inputEvent, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: g */
        public InterfaceFutureC5571h m8462g(AbstractC4046m abstractC4046m) {
            AbstractC6232n.m31003e(abstractC4046m, "request");
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new d(abstractC4046m, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: h */
        public InterfaceFutureC5571h m8463h(AbstractC4047n abstractC4047n) {
            AbstractC6232n.m31003e(abstractC4047n, "request");
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new f(abstractC4047n, null), 3, null), null, 1, null);
        }

        /* JADX INFO: renamed from: i */
        public InterfaceFutureC5571h m8464i(AbstractC4048o abstractC4048o) {
            AbstractC6232n.m31003e(abstractC4048o, "request");
            return AbstractC1743b.m8293c(AbstractC7052k.m33293b(AbstractC7003P.m33195a(C7040f0.m33277a()), null, null, new g(abstractC4048o, null), 3, null), null, 1, null);
        }
    }

    /* JADX INFO: renamed from: O1.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {
        public /* synthetic */ b(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1776a m8465a(Context context) {
            AbstractC6232n.m31003e(context, "context");
            AbstractC4035b abstractC4035bM20579a = AbstractC4035b.f18680a.m20579a(context);
            if (abstractC4035bM20579a != null) {
                return new a(abstractC4035bM20579a);
            }
            return null;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC1776a m8456a(Context context) {
        return f7823a.m8465a(context);
    }

    /* JADX INFO: renamed from: b */
    public abstract InterfaceFutureC5571h mo8457b();

    /* JADX INFO: renamed from: c */
    public abstract InterfaceFutureC5571h mo8458c(Uri uri);
}
