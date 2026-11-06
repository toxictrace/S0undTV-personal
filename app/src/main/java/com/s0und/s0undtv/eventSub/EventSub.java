package com.s0und.s0undtv.eventSub;

import android.content.Context;
import java.lang.ref.WeakReference;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p398q7.AbstractC7003P;
import p398q7.AbstractC7052k;
import p398q7.C7040f0;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class EventSub {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC6226h abstractC6226h) {
            this();
        }

        public final void DeleteDisconnectedEvents(WeakReference<Context> weakReference) {
            AbstractC6232n.m31003e(weakReference, "context");
            AbstractC7052k.m33295d(AbstractC7003P.m33195a(C7040f0.m33278b()), null, null, new EventSub$Companion$DeleteDisconnectedEvents$1(weakReference, null), 3, null);
        }

        private Companion() {
        }
    }
}
