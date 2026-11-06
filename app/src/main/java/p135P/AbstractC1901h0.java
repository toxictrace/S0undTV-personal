package p135P;

import android.view.View;
import kotlin.coroutines.jvm.internal.AbstractC6560k;
import p160R6.C2267A;
import p205W6.InterfaceC2717e;
import p295f7.InterfaceC6127p;
import p370n7.AbstractC6745f;
import p370n7.AbstractC6746g;
import p370n7.InterfaceC6743d;

/* JADX INFO: renamed from: P.h0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1901h0 {

    /* JADX INFO: renamed from: P.h0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a extends AbstractC6560k implements InterfaceC6127p {

        /* JADX INFO: renamed from: o */
        int f8213o;

        /* JADX INFO: renamed from: p */
        private /* synthetic */ Object f8214p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ View f8215q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, InterfaceC2717e interfaceC2717e) {
            super(2, interfaceC2717e);
            this.f8215q = view;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        public final InterfaceC2717e create(Object obj, InterfaceC2717e interfaceC2717e) {
            a aVar = new a(this.f8215q, interfaceC2717e);
            aVar.f8214p = obj;
            return aVar;
        }

        @Override // p295f7.InterfaceC6127p
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC6745f abstractC6745f, InterfaceC2717e interfaceC2717e) {
            return ((a) create(abstractC6745f, interfaceC2717e)).invokeSuspend(C2267A.f9604a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r1.m32377e(r5, r4) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC6550a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = p214X6.AbstractC2870b.m13422e()
                int r1 = r4.f8213o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p160R6.AbstractC2284p.m10703b(r5)
                goto L4f
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                java.lang.Object r1 = r4.f8214p
                n7.f r1 = (p370n7.AbstractC6745f) r1
                p160R6.AbstractC2284p.m10703b(r5)
                goto L37
            L22:
                p160R6.AbstractC2284p.m10703b(r5)
                java.lang.Object r5 = r4.f8214p
                r1 = r5
                n7.f r1 = (p370n7.AbstractC6745f) r1
                android.view.View r5 = r4.f8215q
                r4.f8214p = r1
                r4.f8213o = r3
                java.lang.Object r5 = r1.mo32374c(r5, r4)
                if (r5 != r0) goto L37
                goto L4e
            L37:
                android.view.View r5 = r4.f8215q
                boolean r3 = r5 instanceof android.view.ViewGroup
                if (r3 == 0) goto L4f
                android.view.ViewGroup r5 = (android.view.ViewGroup) r5
                n7.d r5 = p135P.AbstractC1899g0.m9144b(r5)
                r3 = 0
                r4.f8214p = r3
                r4.f8213o = r2
                java.lang.Object r5 = r1.m32377e(r5, r4)
                if (r5 != r0) goto L4f
            L4e:
                return r0
            L4f:
                R6.A r5 = p160R6.C2267A.f9604a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: p135P.AbstractC1901h0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC6743d m9149a(View view) {
        return AbstractC6746g.m32379b(new a(view, null));
    }
}
