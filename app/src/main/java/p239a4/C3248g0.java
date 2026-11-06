package p239a4;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.ContentProviderClient;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import p211X3.C2835b;

/* JADX INFO: renamed from: a4.g0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C3248g0 {

    /* JADX INFO: renamed from: f */
    private static final Uri f13183f = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").build();

    /* JADX INFO: renamed from: a */
    private final String f13184a;

    /* JADX INFO: renamed from: b */
    private final String f13185b;

    /* JADX INFO: renamed from: c */
    private final ComponentName f13186c;

    /* JADX INFO: renamed from: d */
    private final int f13187d;

    /* JADX INFO: renamed from: e */
    private final boolean f13188e;

    public C3248g0(String str, String str2, int i8, boolean z8) {
        AbstractC3261n.m14637d(str);
        this.f13184a = str;
        AbstractC3261n.m14637d(str2);
        this.f13185b = str2;
        this.f13186c = null;
        this.f13187d = 4225;
        this.f13188e = z8;
    }

    /* JADX INFO: renamed from: a */
    public final ComponentName m14605a() {
        return this.f13186c;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[RETURN] */
    /* JADX INFO: renamed from: b */
    public final Intent m14606b(Context context) throws C3229U {
        Bundle bundleCall;
        PendingIntent pendingIntent;
        if (this.f13184a == null) {
            return new Intent().setComponent(this.f13186c);
        }
        Intent intent = null;
        if (this.f13188e) {
            Bundle bundle = new Bundle();
            bundle.putString("serviceActionBundleKey", this.f13184a);
            try {
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(f13183f);
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    throw new RemoteException("Failed to acquire ContentProviderClient");
                }
                try {
                    bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call("serviceIntentCall", null, bundle);
                    try {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                    } catch (RemoteException e9) {
                        e = e9;
                        Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                    } catch (IllegalArgumentException e10) {
                        e = e10;
                        Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                    }
                    if (bundleCall == null && (intent = (Intent) bundleCall.getParcelable("serviceResponseIntentKey")) == null && (pendingIntent = (PendingIntent) bundleCall.getParcelable("serviceMissingResolutionIntentKey")) != null) {
                        Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action " + this.f13184a + " but has possible resolution");
                        throw new C3229U(new C2835b(25, pendingIntent));
                    }
                    if (intent == null) {
                        Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f13184a)));
                    }
                } catch (Throwable th) {
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    throw th;
                }
            } catch (RemoteException e11) {
                e = e11;
                bundleCall = null;
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                if (bundleCall == null) {
                }
                if (intent == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f13184a)));
                }
                if (intent == null) {
                    return new Intent(this.f13184a).setPackage(this.f13185b);
                }
                return intent;
            } catch (IllegalArgumentException e12) {
                e = e12;
                bundleCall = null;
                Log.w("ConnectionStatusConfig", "Dynamic intent resolution failed: ".concat(e.toString()));
                if (bundleCall == null) {
                }
                if (intent == null) {
                    Log.w("ConnectionStatusConfig", "Dynamic lookup for intent failed for action: ".concat(String.valueOf(this.f13184a)));
                }
                if (intent == null) {
                    return new Intent(this.f13184a).setPackage(this.f13185b);
                }
                return intent;
            }
        }
        if (intent == null) {
            return new Intent(this.f13184a).setPackage(this.f13185b);
        }
        return intent;
    }

    /* JADX INFO: renamed from: c */
    public final String m14607c() {
        return this.f13185b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3248g0)) {
            return false;
        }
        C3248g0 c3248g0 = (C3248g0) obj;
        return AbstractC3259m.m14630a(this.f13184a, c3248g0.f13184a) && AbstractC3259m.m14630a(this.f13185b, c3248g0.f13185b) && AbstractC3259m.m14630a(this.f13186c, c3248g0.f13186c) && this.f13188e == c3248g0.f13188e;
    }

    public final int hashCode() {
        return AbstractC3259m.m14631b(this.f13184a, this.f13185b, this.f13186c, 4225, Boolean.valueOf(this.f13188e));
    }

    public final String toString() {
        String str = this.f13184a;
        if (str != null) {
            return str;
        }
        AbstractC3261n.m14643j(this.f13186c);
        return this.f13186c.flattenToString();
    }
}
