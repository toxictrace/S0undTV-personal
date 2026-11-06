package p398q7;

import java.io.Closeable;
import java.util.concurrent.Executor;
import p205W6.AbstractC2714b;
import p205W6.InterfaceC2721i;
import p295f7.InterfaceC6123l;
import p305g7.AbstractC6226h;

/* JADX INFO: renamed from: q7.s0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7069s0 extends AbstractC6993K implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: p */
    public static final a f30768p = new a(null);

    /* JADX INFO: renamed from: q7.s0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends AbstractC2714b {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final AbstractC7069s0 m33386d(InterfaceC2721i.b bVar) {
            if (bVar instanceof AbstractC7069s0) {
                return (AbstractC7069s0) bVar;
            }
            return null;
        }

        private a() {
            super(AbstractC6993K.f30689o, new InterfaceC6123l() { // from class: q7.r0
                @Override // p295f7.InterfaceC6123l
                /* JADX INFO: renamed from: a */
                public final Object mo103a(Object obj) {
                    return AbstractC7069s0.a.m33386d((InterfaceC2721i.b) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: j1 */
    public abstract Executor mo33384j1();
}
