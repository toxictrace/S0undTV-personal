package androidx.loader.app;

import androidx.lifecycle.InterfaceC3799Y;
import androidx.lifecycle.InterfaceC3820q;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: androidx.loader.app.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3830a {
    /* JADX INFO: renamed from: b */
    public static AbstractC3830a m19066b(InterfaceC3820q interfaceC3820q) {
        return new C3831b(interfaceC3820q, ((InterfaceC3799Y) interfaceC3820q).mo14806k());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo19067a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: c */
    public abstract void mo19068c();
}
