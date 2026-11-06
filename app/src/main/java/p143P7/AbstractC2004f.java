package p143P7;

import androidx.activity.AbstractC3325r;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import p089J7.InterfaceC1361s;
import p160R6.AbstractC2284p;
import p160R6.C2283o;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: P7.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2004f {

    /* JADX INFO: renamed from: P7.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC1361s.b {

        /* JADX INFO: renamed from: a */
        private final List f8524a = new ArrayList();

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC1361s.a f8525b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ LinkedBlockingQueue f8526c;

        a(InterfaceC1361s.a aVar, LinkedBlockingQueue linkedBlockingQueue) {
            this.f8525b = aVar;
            this.f8526c = linkedBlockingQueue;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0030  */
        /* JADX WARN: Instruction removed from duplicated block: B:15:0x0030, please report this as an issue */
        /* JADX INFO: renamed from: c */
        private final void m9466c(IOException iOException) throws InterruptedException {
            Object objM10694b;
            List list = this.f8524a;
            if (AbstractC3325r.m14835a(list) && list.isEmpty()) {
                C2283o.a aVar = C2283o.f9622o;
                if (iOException == null) {
                    iOException = new UnknownHostException("DNS returned no addresses for " + this.f8525b.mo6119a().m6125a());
                }
                objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(iOException));
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1361s.e) it.next()) instanceof InterfaceC1361s.e.a) {
                        C2283o.a aVar2 = C2283o.f9622o;
                        objM10694b = C2283o.m10694b(this.f8524a);
                    }
                }
                C2283o.a aVar3 = C2283o.f9622o;
                if (iOException == null) {
                    iOException = new UnknownHostException("DNS returned no addresses for " + this.f8525b.mo6119a().m6125a());
                }
                objM10694b = C2283o.m10694b(AbstractC2284p.m10702a(iOException));
            }
            this.f8526c.put(C2283o.m10693a(objM10694b));
        }

        /* JADX INFO: renamed from: d */
        static /* synthetic */ void m9467d(a aVar, IOException iOException, int i8, Object obj) throws InterruptedException {
            if ((i8 & 1) != 0) {
                iOException = null;
            }
            aVar.m9466c(iOException);
        }

        @Override // p089J7.InterfaceC1361s.b
        /* JADX INFO: renamed from: a */
        public void mo6121a(InterfaceC1361s.a aVar, IOException iOException) throws InterruptedException {
            AbstractC6232n.m31003e(aVar, "call");
            AbstractC6232n.m31003e(iOException, "e");
            m9466c(iOException);
        }

        @Override // p089J7.InterfaceC1361s.b
        /* JADX INFO: renamed from: b */
        public void mo6122b(InterfaceC1361s.a aVar, boolean z8, List list) throws InterruptedException {
            AbstractC6232n.m31003e(aVar, "call");
            AbstractC6232n.m31003e(list, "records");
            AbstractC2370p.m11056y(this.f8524a, list);
            if (z8) {
                m9467d(this, null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static final List m9465a(InterfaceC1361s.a aVar) throws InterruptedException {
        AbstractC6232n.m31003e(aVar, "<this>");
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        aVar.mo6120b(new a(aVar, linkedBlockingQueue));
        Object objTake = linkedBlockingQueue.take();
        AbstractC6232n.m31002d(objTake, "take(...)");
        Object objM10701i = ((C2283o) objTake).m10701i();
        AbstractC2284p.m10703b(objM10701i);
        return (List) objM10701i;
    }
}
