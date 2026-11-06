package p286e8;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import p276d8.C5916c;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: e8.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6037m extends C5916c {

    /* JADX INFO: renamed from: p */
    private final Socket f27118p;

    public C6037m(Socket socket) {
        AbstractC6232n.m31003e(socket, "socket");
        this.f27118p = socket;
    }

    @Override // p276d8.C5916c
    /* JADX INFO: renamed from: v */
    protected IOException mo11920v(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // p276d8.C5916c
    /* JADX INFO: renamed from: z */
    protected void mo8766z() {
        try {
            this.f27118p.close();
        } catch (AssertionError e9) {
            if (!AbstractC6044t.m30508b(e9)) {
                throw e9;
            }
            AbstractC6044t.f27153a.log(Level.WARNING, "Failed to close timed out socket " + this.f27118p, (Throwable) e9);
        } catch (Exception e10) {
            AbstractC6044t.f27153a.log(Level.WARNING, "Failed to close timed out socket " + this.f27118p, (Throwable) e10);
        }
    }
}
