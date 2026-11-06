package p454x0;

import androidx.lifecycle.AbstractC3795U;
import p305g7.AbstractC6232n;
import p361m7.InterfaceC6677b;

/* JADX INFO: renamed from: x0.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7757h {

    /* JADX INFO: renamed from: a */
    public static final C7757h f33559a = new C7757h();

    private C7757h() {
    }

    /* JADX INFO: renamed from: a */
    public final String m35934a(InterfaceC6677b interfaceC6677b) {
        AbstractC6232n.m31003e(interfaceC6677b, "modelClass");
        String strM35919a = AbstractC7750a.m35919a(interfaceC6677b);
        if (strM35919a == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strM35919a;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC3795U m35935b() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
