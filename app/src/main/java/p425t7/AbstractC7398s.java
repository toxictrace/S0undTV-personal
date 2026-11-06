package p425t7;

import java.util.NoSuchElementException;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p305g7.C6214B;
import p398q7.AbstractC6982E0;
import p434u7.AbstractC7469n;
import p434u7.AbstractC7473r;
import p434u7.C7456a;

/* JADX INFO: renamed from: t7.s */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC7398s {

    /* JADX INFO: renamed from: t7.s$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7385f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C6214B f32019n;

        public a(C6214B c6214b) {
            this.f32019n = c6214b;
        }

        @Override // p425t7.InterfaceC7385f
        /* JADX INFO: renamed from: b */
        public Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
            this.f32019n.f27849n = obj;
            throw new C7456a(this);
        }
    }

    /* JADX INFO: renamed from: t7.s$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f32020n;

        /* JADX INFO: renamed from: o */
        Object f32021o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f32022p;

        /* JADX INFO: renamed from: q */
        int f32023q;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f32022p = obj;
            this.f32023q |= Integer.MIN_VALUE;
            return AbstractC7386g.m34745n(null, this);
        }
    }

    /* JADX INFO: renamed from: t7.s$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class c implements InterfaceC7385f {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ C6214B f32024n;

        public c(C6214B c6214b) {
            this.f32024n = c6214b;
        }

        @Override // p425t7.InterfaceC7385f
        /* JADX INFO: renamed from: b */
        public Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
            this.f32024n.f27849n = obj;
            throw new C7456a(this);
        }
    }

    /* JADX INFO: renamed from: t7.s$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class d extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        Object f32025n;

        /* JADX INFO: renamed from: o */
        Object f32026o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f32027p;

        /* JADX INFO: renamed from: q */
        int f32028q;

        d(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f32027p = obj;
            this.f32028q |= Integer.MIN_VALUE;
            return AbstractC7386g.m34746o(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m34788a(InterfaceC7384e interfaceC7384e, InterfaceC2717e interfaceC2717e) {
        b bVar;
        C6214B c6214b;
        C7456a e9;
        InterfaceC7385f interfaceC7385f;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f32023q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f32023q = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object obj = bVar.f32022p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = bVar.f32023q;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            C6214B c6214b2 = new C6214B();
            c6214b2.f27849n = AbstractC7473r.f32516a;
            InterfaceC7385f aVar = new a(c6214b2);
            try {
                bVar.f32020n = c6214b2;
                bVar.f32021o = aVar;
                bVar.f32023q = 1;
                if (interfaceC7384e.mo11351a(aVar, bVar) == objE) {
                    return objE;
                }
                c6214b = c6214b2;
            } catch (C7456a e10) {
                c6214b = c6214b2;
                e9 = e10;
                interfaceC7385f = aVar;
                AbstractC7469n.m35136a(e9, interfaceC7385f);
                AbstractC6982E0.m33071e(bVar.getContext());
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7385f = (a) bVar.f32021o;
            c6214b = (C6214B) bVar.f32020n;
            try {
                AbstractC2284p.m10703b(obj);
            } catch (C7456a e11) {
                e9 = e11;
                AbstractC7469n.m35136a(e9, interfaceC7385f);
                AbstractC6982E0.m33071e(bVar.getContext());
            }
        }
        Object obj2 = c6214b.f27849n;
        if (obj2 != AbstractC7473r.f32516a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m34789b(InterfaceC7384e interfaceC7384e, InterfaceC2717e interfaceC2717e) {
        d dVar;
        C6214B c6214b;
        C7456a e9;
        InterfaceC7385f interfaceC7385f;
        if (interfaceC2717e instanceof d) {
            dVar = (d) interfaceC2717e;
            int i8 = dVar.f32028q;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                dVar.f32028q = i8 - Integer.MIN_VALUE;
            } else {
                dVar = new d(interfaceC2717e);
            }
        } else {
            dVar = new d(interfaceC2717e);
        }
        Object obj = dVar.f32027p;
        Object objE = AbstractC2870b.m13422e();
        int i9 = dVar.f32028q;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            C6214B c6214b2 = new C6214B();
            InterfaceC7385f cVar = new c(c6214b2);
            try {
                dVar.f32025n = c6214b2;
                dVar.f32026o = cVar;
                dVar.f32028q = 1;
                if (interfaceC7384e.mo11351a(cVar, dVar) == objE) {
                    return objE;
                }
                c6214b = c6214b2;
            } catch (C7456a e10) {
                c6214b = c6214b2;
                e9 = e10;
                interfaceC7385f = cVar;
                AbstractC7469n.m35136a(e9, interfaceC7385f);
                AbstractC6982E0.m33071e(dVar.getContext());
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7385f = (c) dVar.f32026o;
            c6214b = (C6214B) dVar.f32025n;
            try {
                AbstractC2284p.m10703b(obj);
            } catch (C7456a e11) {
                e9 = e11;
                AbstractC7469n.m35136a(e9, interfaceC7385f);
                AbstractC6982E0.m33071e(dVar.getContext());
            }
        }
        return c6214b.f27849n;
    }
}
