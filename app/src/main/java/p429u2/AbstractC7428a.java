package p429u2;

import kotlin.coroutines.jvm.internal.AbstractC6551b;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6232n;
import p320i2.AbstractC6340v;
import p365n2.AbstractC6705b;
import p365n2.C6713j;
import p402r2.C7123w;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;

/* JADX INFO: renamed from: u2.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7428a {

    /* JADX INFO: renamed from: a */
    private static final String f32230a;

    /* JADX INFO: renamed from: u2.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e f32231n;

        /* JADX INFO: renamed from: u2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8151a implements InterfaceC7385f {

            /* JADX INFO: renamed from: n */
            final /* synthetic */ InterfaceC7385f f32232n;

            /* JADX INFO: renamed from: u2.a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static final class C8152a extends AbstractC6553d {

                /* JADX INFO: renamed from: n */
                /* synthetic */ Object f32233n;

                /* JADX INFO: renamed from: o */
                int f32234o;

                public C8152a(InterfaceC2717e interfaceC2717e) {
                    super(interfaceC2717e);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    this.f32233n = obj;
                    this.f32234o |= Integer.MIN_VALUE;
                    return C8151a.this.mo2556b(null, this);
                }
            }

            public C8151a(InterfaceC7385f interfaceC7385f) {
                this.f32232n = interfaceC7385f;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p425t7.InterfaceC7385f
            /* JADX INFO: renamed from: b */
            public final Object mo2556b(Object obj, InterfaceC2717e interfaceC2717e) {
                C8152a c8152a;
                if (interfaceC2717e instanceof C8152a) {
                    c8152a = (C8152a) interfaceC2717e;
                    int i8 = c8152a.f32234o;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c8152a.f32234o = i8 - Integer.MIN_VALUE;
                    } else {
                        c8152a = new C8152a(interfaceC2717e);
                    }
                } else {
                    c8152a = new C8152a(interfaceC2717e);
                }
                Object obj2 = c8152a.f32233n;
                Object objE = AbstractC2870b.m13422e();
                int i9 = c8152a.f32234o;
                if (i9 == 0) {
                    AbstractC2284p.m10703b(obj2);
                    InterfaceC7385f interfaceC7385f = this.f32232n;
                    if (obj instanceof AbstractC6705b.b) {
                        c8152a.f32234o = 1;
                        if (interfaceC7385f.mo2556b(obj, c8152a) == objE) {
                            return objE;
                        }
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC2284p.m10703b(obj2);
                }
                return C2267A.f9604a;
            }
        }

        public a(InterfaceC7384e interfaceC7384e) {
            this.f32231n = interfaceC7384e;
        }

        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            Object objMo11351a = this.f32231n.mo11351a(new C8151a(interfaceC7385f), interfaceC2717e);
            return objMo11351a == AbstractC2870b.m13422e() ? objMo11351a : C2267A.f9604a;
        }
    }

    /* JADX INFO: renamed from: u2.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class b extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f32236n;

        /* JADX INFO: renamed from: o */
        int f32237o;

        b(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f32236n = obj;
            this.f32237o |= Integer.MIN_VALUE;
            return AbstractC7428a.m34986c(null, null, this);
        }
    }

    /* JADX INFO: renamed from: u2.a$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class c extends AbstractC6562m implements InterfaceC6127p {

        /* JADX INFO: renamed from: n */
        int f32238n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ C7123w f32239o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C7123w c7123w, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f32239o = c7123w;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            return new c(this.f32239o, interfaceC2717e);
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC6705b abstractC6705b, InterfaceC2717e interfaceC2717e) {
            return ((c) create(abstractC6705b, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            AbstractC2870b.m13422e();
            if (this.f32238n != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
            String str = AbstractC7428a.f32230a;
            C7123w c7123w = this.f32239o;
            AbstractC6340v.m31329e().mo31332a(str, "Constraints changed for " + c7123w);
            return C2267A.f9604a;
        }
    }

    static {
        String strM31331i = AbstractC6340v.m31331i("ConstraintTrkngWrkr");
        AbstractC6232n.m31002d(strM31331i, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        f32230a = strM31331i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m34986c(C6713j c6713j, C7123w c7123w, InterfaceC2717e interfaceC2717e) {
        b bVar;
        if (interfaceC2717e instanceof b) {
            bVar = (b) interfaceC2717e;
            int i8 = bVar.f32237o;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                bVar.f32237o = i8 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC2717e);
            }
        } else {
            bVar = new b(interfaceC2717e);
        }
        Object objM34745n = bVar.f32236n;
        Object objE = AbstractC2870b.m13422e();
        int i9 = bVar.f32237o;
        if (i9 == 0) {
            AbstractC2284p.m10703b(objM34745n);
            a aVar = new a(AbstractC7386g.m34752u(c6713j.m32256b(c7123w), new c(c7123w, null)));
            bVar.f32237o = 1;
            objM34745n = AbstractC7386g.m34745n(aVar, bVar);
            if (objM34745n == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(objM34745n);
        }
        return AbstractC6551b.m32018b(((AbstractC6705b.b) objM34745n).m32231a());
    }
}
