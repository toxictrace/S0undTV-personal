package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p280e2.InterfaceC5969a;
import p320i2.AbstractC6310O;
import p320i2.AbstractC6340v;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC5969a {

    /* JADX INFO: renamed from: a */
    private static final String f19623a = AbstractC6340v.m31331i("WrkMgrInitializer");

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: a */
    public List mo16821a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p280e2.InterfaceC5969a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC6310O mo16822b(Context context) {
        AbstractC6340v.m31329e().mo31332a(f19623a, "Initializing WorkManager with default configuration.");
        AbstractC6310O.m31239e(context, new C4192a.a().m22026a());
        return AbstractC6310O.m31238d(context);
    }
}
