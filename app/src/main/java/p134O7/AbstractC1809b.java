package p134O7;

import java.net.Socket;
import p276d8.AbstractC5900N;
import p276d8.InterfaceC5919d0;
import p276d8.InterfaceC5922f;
import p276d8.InterfaceC5924g;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: O7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1809b {

    /* JADX INFO: renamed from: O7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a implements InterfaceC1808a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC5919d0 f7970a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC5924g f7971b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC5922f f7972c;

        a(InterfaceC5919d0 interfaceC5919d0) {
            this.f7970a = interfaceC5919d0;
            this.f7971b = AbstractC5900N.m29563c(interfaceC5919d0.mo8655a());
            this.f7972c = AbstractC5900N.m29562b(interfaceC5919d0.mo8656b());
        }

        @Override // p276d8.InterfaceC5919d0
        public void cancel() {
            this.f7970a.cancel();
        }

        @Override // p276d8.InterfaceC5919d0
        /* JADX INFO: renamed from: a */
        public InterfaceC5924g mo8655a() {
            return this.f7971b;
        }

        @Override // p276d8.InterfaceC5919d0
        /* JADX INFO: renamed from: b */
        public InterfaceC5922f mo8656b() {
            return this.f7972c;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC1808a m8657a(InterfaceC5919d0 interfaceC5919d0) {
        AbstractC6232n.m31003e(interfaceC5919d0, "<this>");
        return new a(interfaceC5919d0);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC1808a m8658b(Socket socket) {
        AbstractC6232n.m31003e(socket, "<this>");
        return m8657a(AbstractC5900N.m29570j(socket));
    }
}
