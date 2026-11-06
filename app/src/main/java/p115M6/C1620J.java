package p115M6;

import android.app.Activity;
import android.util.Pair;
import com.s0und.s0undtv.AbstractC5844p;
import java.lang.ref.WeakReference;
import p118N0.AbstractC1698K;
import p118N0.AbstractC1712Z;
import p463y0.AbstractC7850H;
import p463y0.InterfaceC7885t;

/* JADX INFO: renamed from: M6.J */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class C1620J implements InterfaceC7885t {

    /* JADX INFO: renamed from: a */
    private WeakReference f6974a;

    /* JADX INFO: renamed from: b */
    private int f6975b;

    /* JADX INFO: renamed from: c */
    private boolean f6976c;

    public C1620J(Activity activity, int i8, boolean z8) {
        this.f6974a = new WeakReference(activity);
        this.f6975b = i8;
        this.f6976c = z8;
    }

    @Override // p463y0.InterfaceC7885t
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Pair mo7623a(AbstractC7850H abstractC7850H) {
        String message;
        Throwable cause = abstractC7850H.getCause();
        if (cause instanceof AbstractC1698K.c) {
            AbstractC1698K.c cVar = (AbstractC1698K.c) cause;
            if (cVar.f7490p != null) {
                message = ((Activity) this.f6974a.get()).getString(AbstractC5844p.f26033J, cVar.f7490p.f7397a);
            } else if (cVar.getCause() instanceof AbstractC1712Z.c) {
                message = ((Activity) this.f6974a.get()).getString(AbstractC5844p.f26042M);
            } else {
                message = cVar.f7489o ? ((Activity) this.f6974a.get()).getString(AbstractC5844p.f26039L, cVar.f7488n) : ((Activity) this.f6974a.get()).getString(AbstractC5844p.f26036K, cVar.f7488n);
            }
        } else {
            message = "";
        }
        if (message.length() == 0) {
            message = abstractC7850H.getMessage();
        }
        return Pair.create(0, message);
    }
}
