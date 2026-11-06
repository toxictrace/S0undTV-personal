package p276d8;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import p286e8.C6032h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: d8.O */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class AbstractC5901O {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC5917c0 m29573a(File file) {
        AbstractC6232n.m31003e(file, "<this>");
        return m29576d(file, false, 1, null);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC5917c0 m29574b(File file, boolean z8) {
        AbstractC6232n.m31003e(file, "<this>");
        return AbstractC5900N.m29568h(new FileOutputStream(file, z8));
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC5917c0 m29575c(OutputStream outputStream) {
        AbstractC6232n.m31003e(outputStream, "<this>");
        return new C5904S(outputStream, new C5923f0());
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC5917c0 m29576d(File file, boolean z8, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = false;
        }
        return AbstractC5900N.m29567g(file, z8);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC5919d0 m29577e(Socket socket) {
        AbstractC6232n.m31003e(socket, "<this>");
        return new C6032h(socket);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC5921e0 m29578f(File file) {
        AbstractC6232n.m31003e(file, "<this>");
        return new C5939s(new FileInputStream(file), C5923f0.f26432e);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC5921e0 m29579g(InputStream inputStream) {
        AbstractC6232n.m31003e(inputStream, "<this>");
        return new C5939s(inputStream, new C5923f0());
    }
}
