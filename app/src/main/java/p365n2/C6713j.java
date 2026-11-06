package p365n2;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.jvm.internal.AbstractC6562m;
import p160R6.AbstractC2284p;
import p160R6.C2267A;
import p169S6.AbstractC2370p;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p295f7.InterfaceC6112a;
import p295f7.InterfaceC6123l;
import p295f7.InterfaceC6128q;
import p305g7.AbstractC6232n;
import p305g7.AbstractC6233o;
import p320i2.AbstractC6340v;
import p374o2.C6766b;
import p374o2.C6767c;
import p374o2.C6769e;
import p374o2.C6770f;
import p374o2.C6771g;
import p374o2.C6772h;
import p374o2.C6773i;
import p374o2.InterfaceC6768d;
import p384p2.C6862o;
import p402r2.C7123w;
import p425t7.AbstractC7386g;
import p425t7.InterfaceC7384e;
import p425t7.InterfaceC7385f;
import p434u7.AbstractC7465j;

/* JADX INFO: renamed from: n2.j */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6713j {

    /* JADX INFO: renamed from: a */
    private final List f29463a;

    /* JADX INFO: renamed from: n2.j$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6233o implements InterfaceC6123l {

        /* JADX INFO: renamed from: o */
        public static final a f29464o = new a();

        a() {
            super(1);
        }

        @Override // p295f7.InterfaceC6123l
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CharSequence mo103a(InterfaceC6768d interfaceC6768d) {
            AbstractC6232n.m31003e(interfaceC6768d, "it");
            String simpleName = interfaceC6768d.getClass().getSimpleName();
            AbstractC6232n.m31002d(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    /* JADX INFO: renamed from: n2.j$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b implements InterfaceC7384e {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ InterfaceC7384e[] f29465n;

        /* JADX INFO: renamed from: n2.j$b$a */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        static final class a extends AbstractC6233o implements InterfaceC6112a {

            /* JADX INFO: renamed from: o */
            final /* synthetic */ InterfaceC7384e[] f29466o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC7384e[] interfaceC7384eArr) {
                super(0);
                this.f29466o = interfaceC7384eArr;
            }

            @Override // p295f7.InterfaceC6112a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object[] mo1354c() {
                return new AbstractC6705b[this.f29466o.length];
            }
        }

        /* JADX INFO: renamed from: n2.j$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class C8143b extends AbstractC6562m implements InterfaceC6128q {

            /* JADX INFO: renamed from: n */
            int f29467n;

            /* JADX INFO: renamed from: o */
            private /* synthetic */ Object f29468o;

            /* JADX INFO: renamed from: p */
            /* synthetic */ Object f29469p;

            public C8143b(InterfaceC2717e interfaceC2717e) {
                super(3, interfaceC2717e);
            }

            @Override // p295f7.InterfaceC6128q
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object mo2553e(InterfaceC7385f interfaceC7385f, Object[] objArr, InterfaceC2717e interfaceC2717e) {
                C8143b c8143b = new C8143b(interfaceC2717e);
                c8143b.f29468o = interfaceC7385f;
                c8143b.f29469p = objArr;
                return c8143b.invokeSuspend(C2267A.f9604a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
            public final Object invokeSuspend(Object obj) {
                AbstractC6705b abstractC6705b;
                Object objE = AbstractC2870b.m13422e();
                int i8 = this.f29467n;
                if (i8 == 0) {
                    AbstractC2284p.m10703b(obj);
                    InterfaceC7385f interfaceC7385f = (InterfaceC7385f) this.f29468o;
                    AbstractC6705b[] abstractC6705bArr = (AbstractC6705b[]) ((Object[]) this.f29469p);
                    int length = abstractC6705bArr.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 >= length) {
                            abstractC6705b = null;
                            break;
                        }
                        abstractC6705b = abstractC6705bArr[i9];
                        if (!AbstractC6232n.m30999a(abstractC6705b, AbstractC6705b.a.f29432a)) {
                            break;
                        }
                        i9++;
                    }
                    if (abstractC6705b == null) {
                        abstractC6705b = AbstractC6705b.a.f29432a;
                    }
                    this.f29467n = 1;
                    if (interfaceC7385f.mo2556b(abstractC6705b, this) == objE) {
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

        public b(InterfaceC7384e[] interfaceC7384eArr) {
            this.f29465n = interfaceC7384eArr;
        }

        @Override // p425t7.InterfaceC7384e
        /* JADX INFO: renamed from: a */
        public Object mo11351a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
            InterfaceC7384e[] interfaceC7384eArr = this.f29465n;
            Object objM35134a = AbstractC7465j.m35134a(interfaceC7385f, interfaceC7384eArr, new a(interfaceC7384eArr), new C8143b(null), interfaceC2717e);
            return objM35134a == AbstractC2870b.m13422e() ? objM35134a : C2267A.f9604a;
        }
    }

    public C6713j(List list) {
        AbstractC6232n.m31003e(list, "controllers");
        this.f29463a = list;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32255a(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "workSpec");
        List list = this.f29463a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC6768d) obj).mo32238c(c7123w)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            AbstractC6340v.m31329e().mo31332a(AbstractC6714k.f29470a, "Work " + c7123w.f31015a + " constrained by " + AbstractC2370p.m11073U(arrayList, null, null, null, 0, null, a.f29464o, 31, null));
        }
        return arrayList.isEmpty();
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC7384e m32256b(C7123w c7123w) {
        AbstractC6232n.m31003e(c7123w, "spec");
        List list = this.f29463a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC6768d) obj).mo32237b(c7123w)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC2370p.m11047u(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj2 = arrayList.get(i8);
            i8++;
            arrayList2.add(((InterfaceC6768d) obj2).mo32236a(c7123w.f31024j));
        }
        return AbstractC7386g.m34740i(new b((InterfaceC7384e[]) AbstractC2370p.m11089k0(arrayList2).toArray(new InterfaceC7384e[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C6713j(C6862o c6862o) {
        this(AbstractC2370p.m11041o(new C6766b(c6862o.m32725a()), new C6767c(c6862o.m32726b()), new C6773i(c6862o.m32729e()), new C6769e(c6862o.m32728d()), new C6772h(c6862o.m32728d()), new C6771g(c6862o.m32728d()), new C6770f(c6862o.m32728d()), Build.VERSION.SDK_INT >= 28 ? AbstractC6714k.m32260a(c6862o.m32727c()) : null));
        AbstractC6232n.m31003e(c6862o, "trackers");
    }
}
