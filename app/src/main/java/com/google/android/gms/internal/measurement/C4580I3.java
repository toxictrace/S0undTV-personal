package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.I3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4580I3 implements InterfaceC4544E3 {

    /* JADX INFO: renamed from: a */
    private final AtomicBoolean f20976a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    private HashMap f20977b = null;

    /* JADX INFO: renamed from: c */
    private final HashMap f20978c = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: d */
    private final HashMap f20979d = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: e */
    private final HashMap f20980e = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: f */
    private final HashMap f20981f = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: g */
    private Object f20982g = null;

    /* JADX INFO: renamed from: h */
    private boolean f20983h = false;

    /* JADX INFO: renamed from: i */
    private final String[] f20984i = new String[0];

    @Override // com.google.android.gms.internal.measurement.InterfaceC4544E3
    /* JADX INFO: renamed from: a */
    public final String mo23599a(ContentResolver contentResolver, String str, String str2) {
        String string;
        if (contentResolver == null) {
            throw new IllegalStateException("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (this) {
            try {
                String str3 = null;
                if (this.f20977b == null) {
                    this.f20976a.set(false);
                    this.f20977b = new HashMap(16, 1.0f);
                    this.f20982g = new Object();
                    contentResolver.registerContentObserver(AbstractC4535D3.f20928a, true, new C4562G3(this, null));
                } else if (this.f20976a.getAndSet(false)) {
                    this.f20977b.clear();
                    this.f20978c.clear();
                    this.f20979d.clear();
                    this.f20980e.clear();
                    this.f20981f.clear();
                    this.f20982g = new Object();
                    this.f20983h = false;
                }
                Object obj = this.f20982g;
                if (this.f20977b.containsKey(str)) {
                    String str4 = (String) this.f20977b.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                try {
                    Uri uri = AbstractC4535D3.f20928a;
                    ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
                    try {
                        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                            throw new C4571H3("Unable to acquire ContentProviderClient");
                        }
                        try {
                            Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, null, null, new String[]{str}, null);
                            try {
                                if (cursorQuery == null) {
                                    throw new C4571H3("ContentProvider query returned null cursor");
                                }
                                if (cursorQuery.moveToFirst()) {
                                    string = cursorQuery.getString(1);
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                } else {
                                    cursorQuery.close();
                                    contentProviderClientAcquireUnstableContentProviderClient.release();
                                    string = null;
                                }
                                if (string != null && string.equals(null)) {
                                    string = null;
                                }
                                synchronized (this) {
                                    try {
                                        if (obj == this.f20982g) {
                                            this.f20977b.put(str, string);
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (string != null) {
                                    return string;
                                }
                                return null;
                            } catch (Throwable th2) {
                                if (cursorQuery == null) {
                                    throw th2;
                                }
                                try {
                                    cursorQuery.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (RemoteException e9) {
                            throw new C4571H3("ContentProvider query failed", e9);
                        }
                    } catch (Throwable th4) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th4;
                    }
                } catch (C4571H3 unused) {
                    return null;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    final /* synthetic */ AtomicBoolean m23689b() {
        return this.f20976a;
    }
}
