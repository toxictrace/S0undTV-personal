package p018C;

import android.app.RemoteInput;

/* JADX INFO: renamed from: C.o */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0226o {

    /* JADX INFO: renamed from: C.o$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        public static RemoteInput m858a(AbstractC0226o abstractC0226o) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    static RemoteInput m856a(AbstractC0226o abstractC0226o) {
        return a.m858a(abstractC0226o);
    }

    /* JADX INFO: renamed from: b */
    static RemoteInput[] m857b(AbstractC0226o[] abstractC0226oArr) {
        if (abstractC0226oArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[abstractC0226oArr.length];
        for (int i8 = 0; i8 < abstractC0226oArr.length; i8++) {
            AbstractC0226o abstractC0226o = abstractC0226oArr[i8];
            remoteInputArr[i8] = m856a(null);
        }
        return remoteInputArr;
    }
}
