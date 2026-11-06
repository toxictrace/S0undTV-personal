package p287f;

import android.content.Context;
import android.content.Intent;
import p277e.C5947a;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: f.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6049c extends AbstractC6047a {

    /* JADX INFO: renamed from: a */
    public static final a f27157a = new a(null);

    /* JADX INFO: renamed from: f.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        private a() {
        }
    }

    @Override // p287f.AbstractC6047a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo17439a(Context context, Intent intent) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(intent, "input");
        return intent;
    }

    @Override // p287f.AbstractC6047a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public C5947a mo17440c(int i8, Intent intent) {
        return new C5947a(i8, intent);
    }
}
