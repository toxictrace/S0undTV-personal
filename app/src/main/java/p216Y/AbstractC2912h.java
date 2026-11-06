package p216Y;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2269a;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p305g7.C6214B;

/* JADX INFO: renamed from: Y.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2912h {

    /* JADX INFO: renamed from: a */
    public static final a f12025a = new a(null);

    /* JADX INFO: renamed from: Y.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: Y.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class C8074a extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            int f12026n;

            /* JADX INFO: renamed from: o */
            /* synthetic */ Object f12027o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ List f12028p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C8074a(List list, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f12028p = list;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                C8074a c8074a = new C8074a(this.f12028p, interfaceC2717e);
                c8074a.f12027o = obj;
                return c8074a;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2923s interfaceC2923s, InterfaceC2717e interfaceC2717e) {
                return ((C8074a) create(interfaceC2923s, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f12026n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC2923s interfaceC2923s = (InterfaceC2923s) this.f12027o;
                    a aVar = AbstractC2912h.f12025a;
                    List list = this.f12028p;
                    this.f12026n = 1;
                    if (aVar.m13519c(list, interfaceC2923s, this) == objE) {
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
        }

        /* JADX INFO: renamed from: Y.h$a$b */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class b extends AbstractC6553d {

            /* JADX INFO: renamed from: n */
            Object f12029n;

            /* JADX INFO: renamed from: o */
            Object f12030o;

            /* JADX INFO: renamed from: p */
            /* synthetic */ Object f12031p;

            /* JADX INFO: renamed from: r */
            int f12033r;

            b(InterfaceC2717e interfaceC2717e) {
                super(interfaceC2717e);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                this.f12031p = obj;
                this.f12033r |= Integer.MIN_VALUE;
                return a.this.m13519c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: Y.h$a$c */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class c extends AbstractC6562m implements InterfaceC6127p {

            /* JADX INFO: renamed from: n */
            Object f12034n;

            /* JADX INFO: renamed from: o */
            Object f12035o;

            /* JADX INFO: renamed from: p */
            Object f12036p;

            /* JADX INFO: renamed from: q */
            int f12037q;

            /* JADX INFO: renamed from: r */
            /* synthetic */ Object f12038r;

            /* JADX INFO: renamed from: s */
            final /* synthetic */ List f12039s;

            /* JADX INFO: renamed from: t */
            final /* synthetic */ List f12040t;

            /* JADX INFO: renamed from: Y.h$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            static final class C8075a extends AbstractC6562m implements InterfaceC6123l {

                /* JADX INFO: renamed from: n */
                int f12041n;

                /* JADX INFO: renamed from: o */
                final /* synthetic */ InterfaceC2911g f12042o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C8075a(InterfaceC2911g interfaceC2911g, InterfaceC2717e interfaceC2717e) {
                    super(1, interfaceC2717e);
                    this.f12042o = interfaceC2911g;
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final InterfaceC2717e create(InterfaceC2717e interfaceC2717e) {
                    return new C8075a(this.f12042o, interfaceC2717e);
                }

                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object mo103a(InterfaceC2717e interfaceC2717e) {
                    return ((C8075a) create(interfaceC2717e)).invokeSuspend(C2267A.f9604a);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
                public final Object invokeSuspend(Object obj) {
                    Object objE = AbstractC2870b.m13422e();
                    int i8 = this.f12041n;
                    if (i8 == 0) {
                        AbstractC2284p.m10703b(obj);
                        InterfaceC2911g interfaceC2911g = this.f12042o;
                        this.f12041n = 1;
                        if (interfaceC2911g.mo13517c(this) == objE) {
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
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, InterfaceC2717e interfaceC2717e) {
                super(2, interfaceC2717e);
                this.f12039s = list;
                this.f12040t = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
                c cVar = new c(this.f12039s, this.f12040t, interfaceC2717e);
                cVar.f12038r = obj;
                return cVar;
            }

            @Override // p295f7.InterfaceC6127p
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, InterfaceC2717e interfaceC2717e) {
                return ((c) create(obj, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004a  */
            /* JADX WARN: Code duplicated, block: B:16:0x0061  */
            /* JADX WARN: Code duplicated, block: B:19:0x006e  */
            /* JADX WARN: Code duplicated, block: B:22:0x0088  */
            /* JADX WARN: Code duplicated, block: B:23:0x008a  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                    int r1 = r9.f12037q
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f12034n
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f12038r
                    java.util.List r4 = (java.util.List) r4
                    p160R6.AbstractC2284p.m10703b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L22:
                    java.lang.Object r1 = r9.f12036p
                    java.lang.Object r4 = r9.f12035o
                    Y.g r4 = (p216Y.InterfaceC2911g) r4
                    java.lang.Object r5 = r9.f12034n
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f12038r
                    java.util.List r6 = (java.util.List) r6
                    p160R6.AbstractC2284p.m10703b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    p160R6.AbstractC2284p.m10703b(r10)
                    java.lang.Object r10 = r9.f12038r
                    java.util.List r1 = r9.f12039s
                    java.util.List r4 = r9.f12040t
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    Y.g r5 = (p216Y.InterfaceC2911g) r5
                    r9.f12038r = r4
                    r9.f12034n = r1
                    r9.f12035o = r5
                    r9.f12036p = r10
                    r9.f12037q = r3
                    java.lang.Object r6 = r5.mo13516b(r10, r9)
                    if (r6 != r0) goto L61
                    goto L87
                L61:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L66:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8a
                    Y.h$a$c$a r10 = new Y.h$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f12038r = r4
                    r9.f12034n = r5
                    r9.f12035o = r7
                    r9.f12036p = r7
                    r9.f12037q = r2
                    java.lang.Object r10 = r6.mo13515a(r1, r9)
                    if (r10 != r0) goto L88
                L87:
                    return r0
                L88:
                    r1 = r5
                    goto L44
                L8a:
                    r10 = r1
                    goto L88
                L8c:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p216Y.AbstractC2912h.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x006f  */
        /* JADX WARN: Code duplicated, block: B:37:0x0098  */
        /* JADX WARN: Code duplicated, block: B:39:0x009b  */
        /* JADX WARN: Code duplicated, block: B:43:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: c */
        public final Object m13519c(List list, InterfaceC2923s interfaceC2923s, InterfaceC2717e interfaceC2717e) throws Throwable {
            b bVar;
            List list2;
            C6214B c6214b;
            Iterator it;
            Throwable th;
            InterfaceC6123l interfaceC6123l;
            if (interfaceC2717e instanceof b) {
                bVar = (b) interfaceC2717e;
                int i8 = bVar.f12033r;
                if ((i8 & Integer.MIN_VALUE) != 0) {
                    bVar.f12033r = i8 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC2717e);
                }
            } else {
                bVar = new b(interfaceC2717e);
            }
            Object obj = bVar.f12031p;
            Object objE = AbstractC2870b.m13422e();
            int i9 = bVar.f12033r;
            if (i9 == 0) {
                AbstractC2284p.m10703b(obj);
                ArrayList arrayList = new ArrayList();
                InterfaceC6127p cVar = new c(list, arrayList, null);
                bVar.f12029n = arrayList;
                bVar.f12033r = 1;
                if (interfaceC2923s.mo13557a(cVar, bVar) != objE) {
                    list2 = arrayList;
                }
                return objE;
            }
            if (i9 == 1) {
                list2 = (List) bVar.f12029n;
                AbstractC2284p.m10703b(obj);
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f12030o;
                c6214b = (C6214B) bVar.f12029n;
                try {
                    AbstractC2284p.m10703b(obj);
                } catch (Throwable th2) {
                    Object obj2 = c6214b.f27849n;
                    if (obj2 == null) {
                        c6214b.f27849n = th2;
                    } else {
                        AbstractC6232n.m31000b(obj2);
                        AbstractC2269a.m10681a((Throwable) obj2, th2);
                    }
                }
            }
            while (it.hasNext()) {
                interfaceC6123l = (InterfaceC6123l) it.next();
                bVar.f12029n = c6214b;
                bVar.f12030o = it;
                bVar.f12033r = 2;
                if (interfaceC6123l.mo103a(bVar) == objE) {
                    return objE;
                }
            }
            th = (Throwable) c6214b.f27849n;
            if (th == null) {
                return C2267A.f9604a;
            }
            throw th;
            c6214b = new C6214B();
            it = list2.iterator();
            while (it.hasNext()) {
                interfaceC6123l = (InterfaceC6123l) it.next();
                bVar.f12029n = c6214b;
                bVar.f12030o = it;
                bVar.f12033r = 2;
                if (interfaceC6123l.mo103a(bVar) == objE) {
                    return objE;
                }
            }
            th = (Throwable) c6214b.f27849n;
            if (th == null) {
                return C2267A.f9604a;
            }
            throw th;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC6127p m13520b(List list) {
            AbstractC6232n.m31003e(list, "migrations");
            return new C8074a(list, null);
        }

        private a() {
        }
    }
}
