package p216Y;

import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6127p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.InterfaceC7078x;

/* JADX INFO: renamed from: Y.w */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2927w {

    /* JADX INFO: renamed from: Y.w$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC2927w {

        /* JADX INFO: renamed from: a */
        private final InterfaceC6127p f12236a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC7078x f12237b;

        /* JADX INFO: renamed from: c */
        private final AbstractC2897I f12238c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC2721i f12239d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC6127p interfaceC6127p, InterfaceC7078x interfaceC7078x, AbstractC2897I abstractC2897I, InterfaceC2721i interfaceC2721i) {
            super(null);
            AbstractC6232n.m31003e(interfaceC6127p, "transform");
            AbstractC6232n.m31003e(interfaceC7078x, "ack");
            AbstractC6232n.m31003e(interfaceC2721i, "callerContext");
            this.f12236a = interfaceC6127p;
            this.f12237b = interfaceC7078x;
            this.f12238c = abstractC2897I;
            this.f12239d = interfaceC2721i;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC7078x m13595a() {
            return this.f12237b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC2721i m13596b() {
            return this.f12239d;
        }

        /* JADX INFO: renamed from: c */
        public AbstractC2897I m13597c() {
            return this.f12238c;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC6127p m13598d() {
            return this.f12236a;
        }
    }

    public /* synthetic */ AbstractC2927w(AbstractC6226h abstractC6226h) {
        this();
    }

    private AbstractC2927w() {
    }
}
