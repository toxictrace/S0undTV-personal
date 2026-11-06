package p365n2;

import android.content.Context;
import android.net.ConnectivityManager;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p398q7.AbstractC6993K;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.InterfaceC6976B0;
import p398q7.InterfaceC7001O;
import p402r2.C7123w;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: n2.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6714k {

    /* JADX INFO: renamed from: a */
    private static final String f29470a;

    /* JADX INFO: renamed from: n2.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f29471n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C6713j f29472o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ C7123w f29473p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ InterfaceC6709f f29474q;

        /* JADX INFO: renamed from: n2.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8144a implements InterfaceC7385f {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InterfaceC6709f f29475n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ C7123w f29476o;

            C8144a(InterfaceC6709f interfaceC6709f, C7123w c7123w) {
                this.f29475n = interfaceC6709f;
                this.f29476o = c7123w;
            }

            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo2556b(AbstractC6705b abstractC6705b, InterfaceC2717e interfaceC2717e) {
                this.f29475n.mo22136d(this.f29476o, abstractC6705b);
                return C2267A.f9604a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(C6713j c6713j, C7123w c7123w, InterfaceC6709f interfaceC6709f, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f29472o = c6713j;
            this.f29473p = c7123w;
            this.f29474q = interfaceC6709f;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new a(this.f29472o, this.f29473p, this.f29474q, interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC2870b.m13422e();
            int i8 = this.f29471n;
            if (i8 == 0) {
                AbstractC2284p.m10703b(obj);
                InterfaceC7384e interfaceC7384eM32256b = this.f29472o.m32256b(this.f29473p);
                C8144a c8144a = new C8144a(this.f29474q, this.f29473p);
                this.f29471n = 1;
                if (interfaceC7384eM32256b.mo11351a(c8144a, this) == objE) {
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
            return ((a) create(interfaceC7001O, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("WorkConstraintsTracker");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"WorkConstraintsTracker\")");
        f29470a = strM31331i;
    }

    /* JADX INFO: renamed from: a */
    public static final C6707d m32260a(Context context) {
        AbstractC6232n.m31003e(context, "context");
        Object systemService = context.getSystemService("connectivity");
        AbstractC6232n.m31001c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return new C6707d((ConnectivityManager) systemService, 0L, 2, null);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC6976B0 m32262c(C6713j c6713j, C7123w c7123w, AbstractC6993K abstractC6993K, InterfaceC6709f interfaceC6709f) {
        AbstractC6232n.m31003e(c6713j, "<this>");
        AbstractC6232n.m31003e(c7123w, "spec");
        AbstractC6232n.m31003e(abstractC6993K, "dispatcher");
        AbstractC6232n.m31003e(interfaceC6709f, "listener");
        return AbstractC7052k.m33295d(AbstractC7003P.m33195a(abstractC6993K), null, null, new a(c6713j, c7123w, interfaceC6709f, null), 3, null);
    }
}
