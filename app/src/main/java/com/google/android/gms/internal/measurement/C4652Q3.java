package com.google.android.gms.internal.measurement;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.RemoteException;
import android.os.StrictMode;
import android.support.v4.media.session.AbstractC3307b;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import p086J4.AbstractC1315o;
import p408s.C7161a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.Q3 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C4652Q3 implements InterfaceC4686U3 {

    /* JADX INFO: renamed from: i */
    private static final ConcurrentMap f21137i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: j */
    public static final String[] f21138j = {"key", "value"};

    /* JADX INFO: renamed from: a */
    private final ContentResolver f21139a;

    /* JADX INFO: renamed from: b */
    private final Uri f21140b;

    /* JADX INFO: renamed from: c */
    private final Runnable f21141c;

    /* JADX INFO: renamed from: g */
    private volatile Map f21145g;

    /* JADX INFO: renamed from: d */
    private ContentObserver f21142d = null;

    /* JADX INFO: renamed from: e */
    private volatile boolean f21143e = true;

    /* JADX INFO: renamed from: f */
    private final Object f21144f = new Object();

    /* JADX INFO: renamed from: h */
    private final List f21146h = new ArrayList();

    private C4652Q3(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        AbstractC1315o.m5662p(contentResolver);
        AbstractC1315o.m5662p(uri);
        this.f21139a = contentResolver;
        this.f21140b = uri;
        this.f21141c = runnable;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002b A[PHI: r1
      0x002b: PHI (r1v3 com.google.android.gms.internal.measurement.Q3) = (r1v2 com.google.android.gms.internal.measurement.Q3), (r1v4 com.google.android.gms.internal.measurement.Q3) binds: [B:6:0x001c, B:8:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    public static C4652Q3 m23943b(final ContentResolver contentResolver, final Uri uri, final Runnable runnable) {
        C4652Q3 c4652q3;
        if (Build.VERSION.SDK_INT >= 24) {
            c4652q3 = (C4652Q3) f21137i.computeIfAbsent(uri, new Function() { // from class: com.google.android.gms.internal.measurement.O3
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return C4652Q3.m23945f(contentResolver, uri, runnable, (Uri) obj);
                }
            });
        } else {
            ConcurrentMap concurrentMap = f21137i;
            C4652Q3 c4652q4 = (C4652Q3) concurrentMap.get(uri);
            if (c4652q4 == null) {
                c4652q4 = new C4652Q3(contentResolver, uri, runnable);
                c4652q3 = (C4652Q3) concurrentMap.putIfAbsent(uri, c4652q4);
                if (c4652q3 == null) {
                    c4652q3 = c4652q4;
                }
            } else {
                c4652q3 = c4652q4;
            }
        }
        try {
            if (!c4652q3.f21143e) {
                return c4652q3;
            }
            synchronized (c4652q3) {
                try {
                    if (c4652q3.f21143e) {
                        C4616M3 c4616m3 = new C4616M3(c4652q3, null);
                        c4652q3.f21139a.registerContentObserver(c4652q3.f21140b, false, c4616m3);
                        c4652q3.f21142d = c4616m3;
                        c4652q3.f21143e = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c4652q3;
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    static void m23944e() {
        Iterator it = f21137i.values().iterator();
        while (it.hasNext()) {
            C4652Q3 c4652q3 = (C4652Q3) it.next();
            synchronized (c4652q3) {
                try {
                    if (c4652q3.f21143e) {
                        c4652q3.f21143e = false;
                    } else {
                        ContentObserver contentObserver = c4652q3.f21142d;
                        if (contentObserver != null) {
                            c4652q3.f21139a.unregisterContentObserver(contentObserver);
                            c4652q3.f21142d = null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            it.remove();
        }
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ C4652Q3 m23945f(ContentResolver contentResolver, Uri uri, Runnable runnable, Uri uri2) {
        return new C4652Q3(contentResolver, uri, runnable);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4686U3
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo23946a(String str) {
        return (String) m23947c().get(str);
    }

    /* JADX INFO: renamed from: c */
    public final Map m23947c() {
        Map map;
        Map map2 = this.f21145g;
        if (map2 == null) {
            synchronized (this.f21144f) {
                map2 = this.f21145g;
                if (map2 == null) {
                    StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) AbstractC4678T3.m24005a(new InterfaceC4669S3() { // from class: com.google.android.gms.internal.measurement.N3
                                @Override // com.google.android.gms.internal.measurement.InterfaceC4669S3
                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ Object mo23874a() {
                                    return this.f21037a.m23949g();
                                }
                            });
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                            throw th;
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException e9) {
                        Log.w("ConfigurationContentLdr", "Unable to query ContentProvider, using default values", e9);
                        map = Collections.EMPTY_MAP;
                    }
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    this.f21145g = map;
                    map2 = map;
                }
            }
        }
        return map2 != null ? map2 : Collections.EMPTY_MAP;
    }

    /* JADX INFO: renamed from: d */
    public final void m23948d() {
        synchronized (this.f21144f) {
            this.f21145g = null;
            this.f21141c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f21146h.iterator();
                if (it.hasNext()) {
                    AbstractC3307b.m14783a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Map m23949g() {
        ContentResolver contentResolver = this.f21139a;
        Uri uri = this.f21140b;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(uri);
        try {
            if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.EMPTY_MAP;
            }
            try {
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uri, f21138j, null, null, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        Map map = Collections.EMPTY_MAP;
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map;
                    }
                    int count = cursorQuery.getCount();
                    if (count == 0) {
                        Map map2 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return map2;
                    }
                    Map c7161a = count <= 256 ? new C7161a(count) : new HashMap(count, 1.0f);
                    while (cursorQuery.moveToNext()) {
                        c7161a.put(cursorQuery.getString(0), cursorQuery.getString(1));
                    }
                    if (cursorQuery.isAfterLast()) {
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        return c7161a;
                    }
                    Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                    Map map3 = Collections.EMPTY_MAP;
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                    return map3;
                } catch (Throwable th) {
                    if (cursorQuery == null) {
                        throw th;
                    }
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (RemoteException e9) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e9);
                Map map4 = Collections.EMPTY_MAP;
                contentProviderClientAcquireUnstableContentProviderClient.release();
                return map4;
            }
        } catch (Throwable th3) {
            contentProviderClientAcquireUnstableContentProviderClient.release();
            throw th3;
        }
    }
}
