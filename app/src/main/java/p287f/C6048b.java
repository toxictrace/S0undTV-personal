package p287f;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p027D.AbstractC0274b;
import p160R6.AbstractC2287s;
import p160R6.C2282n;
import p169S6.AbstractC2345G;
import p169S6.AbstractC2364j;
import p169S6.AbstractC2370p;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p352l7.AbstractC6584d;

/* JADX INFO: renamed from: f.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6048b extends AbstractC6047a {

    /* JADX INFO: renamed from: a */
    public static final a f27156a = new a(null);

    /* JADX INFO: renamed from: f.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Intent m30517a(String[] strArr) {
            AbstractC6232n.m31003e(strArr, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr);
            AbstractC6232n.m31002d(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // p287f.AbstractC6047a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo17439a(Context context, String[] strArr) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(strArr, "input");
        return f27156a.m30517a(strArr);
    }

    @Override // p287f.AbstractC6047a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC6047a.a mo30512b(Context context, String[] strArr) {
        AbstractC6232n.m31003e(context, "context");
        AbstractC6232n.m31003e(strArr, "input");
        if (strArr.length == 0) {
            return new AbstractC6047a.a(AbstractC2345G.m10924i());
        }
        for (String str : strArr) {
            if (AbstractC0274b.m1178a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC6584d.m32088b(AbstractC2345G.m10920e(strArr.length), 16));
        for (String str2 : strArr) {
            C2282n c2282nM10704a = AbstractC2287s.m10704a(str2, Boolean.TRUE);
            linkedHashMap.put(c2282nM10704a.m10691c(), c2282nM10704a.m10692d());
        }
        return new AbstractC6047a.a(linkedHashMap);
    }

    @Override // p287f.AbstractC6047a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map mo17440c(int i8, Intent intent) {
        if (i8 != -1) {
            return AbstractC2345G.m10924i();
        }
        if (intent == null) {
            return AbstractC2345G.m10924i();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return AbstractC2345G.m10924i();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i9 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i9 == 0));
        }
        return AbstractC2345G.m10932q(AbstractC2370p.m11094p0(AbstractC2364j.m11001A(stringArrayExtra), arrayList));
    }
}
