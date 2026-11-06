package p155R1;

import java.util.Set;
import kotlin.coroutines.jvm.internal.AbstractC6553d;
import p160R6.AbstractC2284p;
import p160R6.C2272d;
import p205W6.InterfaceC2717e;
import p214X6.AbstractC2870b;
import p305g7.AbstractC6232n;
import p425t7.AbstractC7377D;
import p425t7.InterfaceC7385f;
import p425t7.InterfaceC7401v;

/* JADX INFO: renamed from: R1.p */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2237p {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7401v f9483a;

    /* JADX INFO: renamed from: R1.p$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6553d {

        /* JADX INFO: renamed from: n */
        /* synthetic */ Object f9484n;

        /* JADX INFO: renamed from: p */
        int f9486p;

        a(InterfaceC2717e interfaceC2717e) {
            super(interfaceC2717e);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final Object invokeSuspend(Object obj) {
            this.f9484n = obj;
            this.f9486p |= Integer.MIN_VALUE;
            return C2237p.this.m10531a(null, this);
        }
    }

    public C2237p(int i8) {
        this.f9483a = AbstractC7377D.m34718a(new int[i8]);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m10531a(InterfaceC7385f interfaceC7385f, InterfaceC2717e interfaceC2717e) {
        a aVar;
        if (interfaceC2717e instanceof a) {
            aVar = (a) interfaceC2717e;
            int i8 = aVar.f9486p;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                aVar.f9486p = i8 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC2717e);
            }
        } else {
            aVar = new a(interfaceC2717e);
        }
        Object obj = aVar.f9484n;
        Object objE = AbstractC2870b.m13422e();
        int i9 = aVar.f9486p;
        if (i9 == 0) {
            AbstractC2284p.m10703b(obj);
            InterfaceC7401v interfaceC7401v = this.f9483a;
            aVar.f9486p = 1;
            if (interfaceC7401v.mo11351a(interfaceC7385f, aVar) == objE) {
                return objE;
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC2284p.m10703b(obj);
        }
        throw new C2272d();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: b */
    public final void m10532b(Set set) {
        Object value;
        int[] iArr;
        AbstractC6232n.m31003e(set, "tableIds");
        if (set.isEmpty()) {
            return;
        }
        InterfaceC7401v interfaceC7401v = this.f9483a;
        do {
            value = interfaceC7401v.getValue();
            int[] iArr2 = (int[]) value;
            int length = iArr2.length;
            iArr = new int[length];
            for (int i8 = 0; i8 < length; i8++) {
                iArr[i8] = set.contains(Integer.valueOf(i8)) ? iArr2[i8] + 1 : iArr2[i8];
            }
        } while (!interfaceC7401v.mo34713d(value, iArr));
    }
}
