package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import p160R6.C2267A;
import p305g7.AbstractC6232n;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: n */
    private int f19273n;

    /* JADX INFO: renamed from: o */
    private final Map f19274o = new LinkedHashMap();

    /* JADX INFO: renamed from: p */
    private final RemoteCallbackList f19275p = new RemoteCallbackListC4129b();

    /* JADX INFO: renamed from: q */
    private final InterfaceC4131b.a f19276q = new BinderC4128a();

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationService$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class BinderC4128a extends InterfaceC4131b.a {
        BinderC4128a() {
        }

        @Override // androidx.room.InterfaceC4131b
        /* JADX INFO: renamed from: W */
        public void mo21646W(int i8, String[] strArr) {
            AbstractC6232n.m31003e(strArr, "tables");
            RemoteCallbackList remoteCallbackListM21642a = MultiInstanceInvalidationService.this.m21642a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM21642a) {
                String str = (String) multiInstanceInvalidationService.m21643b().get(Integer.valueOf(i8));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int iBeginBroadcast = multiInstanceInvalidationService.m21642a().beginBroadcast();
                for (int i9 = 0; i9 < iBeginBroadcast; i9++) {
                    try {
                        Object broadcastCookie = multiInstanceInvalidationService.m21642a().getBroadcastCookie(i9);
                        AbstractC6232n.m31001c(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        Integer num = (Integer) broadcastCookie;
                        int iIntValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.m21643b().get(num);
                        if (i8 != iIntValue && AbstractC6232n.m30999a(str, str2)) {
                            try {
                                ((InterfaceC4130a) multiInstanceInvalidationService.m21642a().getBroadcastItem(i9)).mo21650p(strArr);
                                C2267A c2267a = C2267A.f9604a;
                            } catch (RemoteException e9) {
                                Log.w("ROOM", "Error invoking a remote callback", e9);
                            }
                        }
                    } catch (Throwable th) {
                        multiInstanceInvalidationService.m21642a().finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService.m21642a().finishBroadcast();
                C2267A c2267a2 = C2267A.f9604a;
            }
        }

        @Override // androidx.room.InterfaceC4131b
        /* JADX INFO: renamed from: X */
        public void mo21647X(InterfaceC4130a interfaceC4130a, int i8) {
            AbstractC6232n.m31003e(interfaceC4130a, "callback");
            RemoteCallbackList remoteCallbackListM21642a = MultiInstanceInvalidationService.this.m21642a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM21642a) {
                multiInstanceInvalidationService.m21642a().unregister(interfaceC4130a);
            }
        }

        @Override // androidx.room.InterfaceC4131b
        /* JADX INFO: renamed from: t */
        public int mo21648t(InterfaceC4130a interfaceC4130a, String str) {
            AbstractC6232n.m31003e(interfaceC4130a, "callback");
            int i8 = 0;
            if (str == null) {
                return 0;
            }
            RemoteCallbackList remoteCallbackListM21642a = MultiInstanceInvalidationService.this.m21642a();
            MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
            synchronized (remoteCallbackListM21642a) {
                try {
                    multiInstanceInvalidationService.m21645d(multiInstanceInvalidationService.m21644c() + 1);
                    int iM21644c = multiInstanceInvalidationService.m21644c();
                    if (multiInstanceInvalidationService.m21642a().register(interfaceC4130a, Integer.valueOf(iM21644c))) {
                        multiInstanceInvalidationService.m21643b().put(Integer.valueOf(iM21644c), str);
                        i8 = iM21644c;
                    } else {
                        multiInstanceInvalidationService.m21645d(multiInstanceInvalidationService.m21644c() - 1);
                        multiInstanceInvalidationService.m21644c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return i8;
        }
    }

    /* JADX INFO: renamed from: androidx.room.MultiInstanceInvalidationService$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class RemoteCallbackListC4129b extends RemoteCallbackList {
        RemoteCallbackListC4129b() {
        }

        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(InterfaceC4130a interfaceC4130a, Object obj) {
            AbstractC6232n.m31003e(interfaceC4130a, "callback");
            AbstractC6232n.m31003e(obj, "cookie");
            MultiInstanceInvalidationService.this.m21643b().remove((Integer) obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public final RemoteCallbackList m21642a() {
        return this.f19275p;
    }

    /* JADX INFO: renamed from: b */
    public final Map m21643b() {
        return this.f19274o;
    }

    /* JADX INFO: renamed from: c */
    public final int m21644c() {
        return this.f19273n;
    }

    /* JADX INFO: renamed from: d */
    public final void m21645d(int i8) {
        this.f19273n = i8;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        AbstractC6232n.m31003e(intent, "intent");
        return this.f19276q;
    }
}
