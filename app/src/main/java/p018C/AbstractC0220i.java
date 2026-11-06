package p018C;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: renamed from: C.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0220i {

    /* JADX INFO: renamed from: a */
    private static final Object f733a = new Object();

    /* JADX INFO: renamed from: b */
    private static final Object f734b = new Object();

    /* JADX INFO: renamed from: a */
    static Bundle m843a(AbstractC0218g.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat iconCompatM786d = aVar.m786d();
        bundle.putInt("icon", iconCompatM786d != null ? iconCompatM786d.m15828c() : 0);
        bundle.putCharSequence("title", aVar.m790h());
        bundle.putParcelable("actionIntent", aVar.m783a());
        Bundle bundle2 = aVar.m785c() != null ? new Bundle(aVar.m785c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.m784b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", m845c(aVar.m787e()));
        bundle.putBoolean("showsUserInterface", aVar.m789g());
        bundle.putInt("semanticAction", aVar.m788f());
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    private static Bundle m844b(AbstractC0226o abstractC0226o) {
        new Bundle();
        throw null;
    }

    /* JADX INFO: renamed from: c */
    private static Bundle[] m845c(AbstractC0226o[] abstractC0226oArr) {
        if (abstractC0226oArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[abstractC0226oArr.length];
        for (int i8 = 0; i8 < abstractC0226oArr.length; i8++) {
            AbstractC0226o abstractC0226o = abstractC0226oArr[i8];
            bundleArr[i8] = m844b(null);
        }
        return bundleArr;
    }
}
