package p006A5;

import android.content.Context;
import p194V4.C2614c;
import p194V4.C2629r;
import p194V4.InterfaceC2616e;
import p194V4.InterfaceC2619h;

/* JADX INFO: renamed from: A5.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0030h {

    /* JADX INFO: renamed from: A5.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo86a(Object obj);
    }

    /* JADX INFO: renamed from: b */
    public static C2614c m84b(String str, String str2) {
        return C2614c.m12329l(AbstractC0028f.m82a(str, str2), AbstractC0028f.class);
    }

    /* JADX INFO: renamed from: c */
    public static C2614c m85c(final String str, final a aVar) {
        return C2614c.m12330m(AbstractC0028f.class).m12345b(C2629r.m12396j(Context.class)).m12348e(new InterfaceC2619h() { // from class: A5.g
            @Override // p194V4.InterfaceC2619h
            /* JADX INFO: renamed from: a */
            public final Object mo74a(InterfaceC2616e interfaceC2616e) {
                return AbstractC0028f.m82a(str, aVar.mo86a((Context) interfaceC2616e.mo12314a(Context.class)));
            }
        }).m12346c();
    }
}
