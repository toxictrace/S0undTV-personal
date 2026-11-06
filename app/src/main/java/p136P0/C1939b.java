package p136P0;

import android.net.Uri;
import java.io.InputStream;
import java.util.List;
import p181U0.C2522q;

/* JADX INFO: renamed from: P0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1939b implements C2522q.c {

    /* JADX INFO: renamed from: a */
    private final C2522q.c f8320a;

    /* JADX INFO: renamed from: b */
    private final List f8321b;

    public C1939b(C2522q.c cVar, List list) {
        this.f8320a = cVar;
        this.f8321b = list;
    }

    @Override // p181U0.C2522q.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1938a mo7197a(Uri uri, InputStream inputStream) {
        InterfaceC1938a interfaceC1938a = (InterfaceC1938a) this.f8320a.mo7197a(uri, inputStream);
        List list = this.f8321b;
        return (list == null || list.isEmpty()) ? interfaceC1938a : (InterfaceC1938a) interfaceC1938a.mo7127a(this.f8321b);
    }
}
