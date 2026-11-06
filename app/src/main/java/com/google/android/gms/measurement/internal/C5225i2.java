package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import p251b4.AbstractC4253b;
import p358m4.C6653k;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C5225i2 extends AbstractC5201f2 {

    /* JADX INFO: renamed from: e */
    private static final String[] f22472e = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* JADX INFO: renamed from: c */
    private final C5217h2 f22473c;

    /* JADX INFO: renamed from: d */
    private boolean f22474d;

    C5225i2(C5140X2 c5140x2) {
        super(c5140x2);
        Context contextMo25157e = this.f21719a.mo25157e();
        this.f21719a.m25422w();
        this.f22473c = new C5217h2(this, contextMo25157e, "google_app_measurement_local.db");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0193  */
    /* JADX WARN: Code duplicated, block: B:107:0x012b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:75:0x0131 A[Catch: all -> 0x0164, TryCatch #1 {all -> 0x0164, blocks: (B:30:0x008d, B:32:0x0093, B:43:0x00b3, B:45:0x00d7, B:47:0x00e1, B:49:0x00e9, B:59:0x0103, B:73:0x012b, B:75:0x0131, B:76:0x0134, B:93:0x016b, B:83:0x0154), top: B:107:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0149  */
    /* JADX WARN: Code duplicated, block: B:86:0x015b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0160 A[PHI: r8 r10 r17
      0x0160: PHI (r8v5 int) = (r8v3 int), (r8v3 int), (r8v6 int) binds: [B:79:0x014c, B:96:0x0182, B:87:0x015e] A[DONT_GENERATE, DONT_INLINE]
      0x0160: PHI (r10v8 android.database.sqlite.SQLiteDatabase) = 
      (r10v6 android.database.sqlite.SQLiteDatabase)
      (r10v7 android.database.sqlite.SQLiteDatabase)
      (r10v9 android.database.sqlite.SQLiteDatabase)
     binds: [B:79:0x014c, B:96:0x0182, B:87:0x015e] A[DONT_GENERATE, DONT_INLINE]
      0x0160: PHI (r17v7 boolean) = (r17v4 boolean), (r17v5 boolean), (r17v8 boolean) binds: [B:79:0x014c, B:96:0x0182, B:87:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x017f  */
    /* JADX INFO: renamed from: z */
    private final boolean m25499z(int i8, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM25508w;
        boolean z8;
        boolean z9;
        Cursor cursorRawQuery;
        mo25160h();
        boolean z10 = false;
        z10 = false;
        if (!this.f22474d) {
            C5140X2 c5140x2 = this.f21719a;
            C5254m c5254mM25422w = c5140x2.m25422w();
            C5177c2 c5177c2 = AbstractC5185d2.f22309c1;
            Cursor cursor = null;
            cursor = null;
            C4982B6 c4982b6M25488o = c5254mM25422w.m25536H(null, c5177c2) ? this.f21719a.m25406L().m25488o(null) : null;
            ContentValues contentValues = new ContentValues();
            contentValues.put("type", Integer.valueOf(i8));
            contentValues.put("entry", bArr);
            if (c5140x2.m25422w().m25536H(null, c5177c2) && c4982b6M25488o != null) {
                contentValues.put("app_version", c4982b6M25488o.f21769p);
                contentValues.put("app_version_int", Long.valueOf(c4982b6M25488o.f21776w));
            }
            c5140x2.m25422w();
            int i9 = 0;
            int i10 = 5;
            for (int i11 = 5; i9 < i11; i11 = 5) {
                try {
                    sQLiteDatabaseM25508w = m25508w();
                    if (sQLiteDatabaseM25508w == null) {
                        this.f22474d = true;
                    } else {
                        try {
                            sQLiteDatabaseM25508w.beginTransaction();
                            cursorRawQuery = sQLiteDatabaseM25508w.rawQuery("select count(1) from messages", null);
                            long j8 = 0;
                            if (cursorRawQuery != null) {
                                try {
                                    if (cursorRawQuery.moveToFirst()) {
                                        j8 = cursorRawQuery.getLong(z10 ? 1 : 0);
                                    }
                                } catch (SQLiteDatabaseLockedException unused) {
                                    z8 = z10 ? 1 : 0;
                                    SystemClock.sleep(i10);
                                    i10 += 20;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM25508w != null) {
                                        sQLiteDatabaseM25508w.close();
                                    }
                                    i9++;
                                    z10 = z8;
                                } catch (SQLiteFullException e9) {
                                    e = e9;
                                    z8 = z10 ? 1 : 0;
                                    this.f21719a.mo25154a().m25587o().m25571b("Error writing entry; local database full", e);
                                    this.f22474d = true;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM25508w != null) {
                                        sQLiteDatabaseM25508w.close();
                                    }
                                    i9++;
                                    z10 = z8;
                                } catch (SQLiteException e10) {
                                    e = e10;
                                    z8 = z10 ? 1 : 0;
                                    z9 = true;
                                    if (sQLiteDatabaseM25508w != null) {
                                        try {
                                            if (sQLiteDatabaseM25508w.inTransaction()) {
                                                sQLiteDatabaseM25508w.endTransaction();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursor = cursorRawQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM25508w != null) {
                                                sQLiteDatabaseM25508w.close();
                                            }
                                            throw th;
                                        }
                                    }
                                    this.f21719a.mo25154a().m25587o().m25571b("Error writing entry to local database", e);
                                    this.f22474d = z9;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    if (sQLiteDatabaseM25508w != null) {
                                        sQLiteDatabaseM25508w.close();
                                    }
                                    i9++;
                                    z10 = z8;
                                }
                            }
                            if (j8 >= 100000) {
                                c5140x2.mo25154a().m25587o().m25570a("Data loss, local db full");
                                long j9 = 100001 - j8;
                                long jDelete = sQLiteDatabaseM25508w.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", new String[]{Long.toString(j9)});
                                if (jDelete != j9) {
                                    C5273o2 c5273o2M25587o = c5140x2.mo25154a().m25587o();
                                    z8 = z10 ? 1 : 0;
                                    try {
                                        try {
                                            z9 = true;
                                            try {
                                                c5273o2M25587o.m25573d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j9), Long.valueOf(jDelete), Long.valueOf(j9 - jDelete));
                                            } catch (SQLiteFullException e11) {
                                                e = e11;
                                                this.f21719a.mo25154a().m25587o().m25571b("Error writing entry; local database full", e);
                                                this.f22474d = true;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseM25508w != null) {
                                                    sQLiteDatabaseM25508w.close();
                                                }
                                                i9++;
                                                z10 = z8;
                                            } catch (SQLiteException e12) {
                                                e = e12;
                                                if (sQLiteDatabaseM25508w != null) {
                                                    if (sQLiteDatabaseM25508w.inTransaction()) {
                                                        sQLiteDatabaseM25508w.endTransaction();
                                                    }
                                                }
                                                this.f21719a.mo25154a().m25587o().m25571b("Error writing entry to local database", e);
                                                this.f22474d = z9;
                                                if (cursorRawQuery != null) {
                                                    cursorRawQuery.close();
                                                }
                                                if (sQLiteDatabaseM25508w != null) {
                                                    sQLiteDatabaseM25508w.close();
                                                }
                                                i9++;
                                                z10 = z8;
                                            }
                                        } catch (SQLiteDatabaseLockedException unused2) {
                                            SystemClock.sleep(i10);
                                            i10 += 20;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabaseM25508w != null) {
                                                sQLiteDatabaseM25508w.close();
                                            }
                                            i9++;
                                            z10 = z8;
                                        }
                                    } catch (SQLiteFullException e13) {
                                        e = e13;
                                        this.f21719a.mo25154a().m25587o().m25571b("Error writing entry; local database full", e);
                                        this.f22474d = true;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM25508w != null) {
                                            sQLiteDatabaseM25508w.close();
                                        }
                                        i9++;
                                        z10 = z8;
                                    } catch (SQLiteException e14) {
                                        e = e14;
                                        z9 = true;
                                        if (sQLiteDatabaseM25508w != null) {
                                            if (sQLiteDatabaseM25508w.inTransaction()) {
                                                sQLiteDatabaseM25508w.endTransaction();
                                            }
                                        }
                                        this.f21719a.mo25154a().m25587o().m25571b("Error writing entry to local database", e);
                                        this.f22474d = z9;
                                        if (cursorRawQuery != null) {
                                            cursorRawQuery.close();
                                        }
                                        if (sQLiteDatabaseM25508w != null) {
                                            sQLiteDatabaseM25508w.close();
                                        }
                                        i9++;
                                        z10 = z8;
                                    }
                                } else {
                                    z8 = z10 ? 1 : 0;
                                    z9 = true;
                                }
                            } else {
                                z8 = z10 ? 1 : 0;
                                z9 = true;
                            }
                            sQLiteDatabaseM25508w.insertOrThrow("messages", null, contentValues);
                            sQLiteDatabaseM25508w.setTransactionSuccessful();
                            sQLiteDatabaseM25508w.endTransaction();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabaseM25508w.close();
                            return z9;
                        } catch (SQLiteDatabaseLockedException unused3) {
                            z8 = z10 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteFullException e15) {
                            e = e15;
                            z8 = z10 ? 1 : 0;
                            cursorRawQuery = null;
                        } catch (SQLiteException e16) {
                            e = e16;
                            z8 = z10 ? 1 : 0;
                            z9 = true;
                            cursorRawQuery = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabaseM25508w != null) {
                                sQLiteDatabaseM25508w.close();
                            }
                            throw th;
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused4) {
                    z8 = z10 ? 1 : 0;
                    sQLiteDatabaseM25508w = null;
                    cursorRawQuery = null;
                } catch (SQLiteFullException e17) {
                    e = e17;
                    z8 = z10 ? 1 : 0;
                    sQLiteDatabaseM25508w = null;
                    cursorRawQuery = null;
                } catch (SQLiteException e18) {
                    e = e18;
                    z8 = z10 ? 1 : 0;
                    z9 = true;
                    sQLiteDatabaseM25508w = null;
                    cursorRawQuery = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteDatabaseM25508w = null;
                }
            }
            boolean z11 = z10 ? 1 : 0;
            this.f21719a.mo25154a().m25595w().m25570a("Failed to write entry to local database");
            return z11;
        }
        return z10;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC5201f2
    /* JADX INFO: renamed from: m */
    protected final boolean mo25197m() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m25500o() {
        int iDelete;
        mo25160h();
        try {
            SQLiteDatabase sQLiteDatabaseM25508w = m25508w();
            if (sQLiteDatabaseM25508w == null || (iDelete = sQLiteDatabaseM25508w.delete("messages", null, null)) <= 0) {
                return;
            }
            this.f21719a.mo25154a().m25595w().m25571b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e9) {
            this.f21719a.mo25154a().m25587o().m25571b("Error resetting local analytics data. error", e9);
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m25501p(C5015G c5015g) {
        Parcel parcelObtain = Parcel.obtain();
        C5023H.m25257a(c5015g, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return m25499z(0, bArrMarshall);
        }
        this.f21719a.mo25154a().m25588p().m25570a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m25502q(C5333v6 c5333v6) {
        Parcel parcelObtain = Parcel.obtain();
        C5341w6.m25984a(c5333v6, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return m25499z(1, bArrMarshall);
        }
        this.f21719a.mo25154a().m25588p().m25570a("User property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m25503r(C5222i c5222i) {
        C5140X2 c5140x2 = this.f21719a;
        byte[] bArrM26121T = c5140x2.m25397C().m26121T(c5222i);
        if (bArrM26121T.length <= 131072) {
            return m25499z(2, bArrM26121T);
        }
        c5140x2.mo25154a().m25588p().m25570a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m25504s(C4999E c4999e) {
        C5140X2 c5140x2 = this.f21719a;
        byte[] bArrM26121T = c5140x2.m25397C().m26121T(c4999e);
        if (bArrM26121T == null) {
            c5140x2.mo25154a().m25588p().m25570a("Null default event parameters; not writing to database");
            return false;
        }
        if (bArrM26121T.length <= 131072) {
            return m25499z(4, bArrM26121T);
        }
        c5140x2.mo25154a().m25588p().m25570a("Default event parameters too long for local database. Sending directly to service");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0335 A[Catch: all -> 0x036a, TryCatch #7 {all -> 0x036a, blocks: (B:38:0x00de, B:40:0x00e4, B:42:0x00f7, B:44:0x00fd, B:56:0x0134, B:61:0x014c, B:63:0x0151, B:181:0x032f, B:183:0x0335, B:184:0x0338, B:191:0x035a, B:201:0x0376, B:78:0x0186, B:79:0x0189, B:77:0x0182, B:87:0x019c, B:89:0x01b0, B:96:0x01cb, B:97:0x01d4, B:98:0x01d7, B:94:0x01c5, B:101:0x01db, B:105:0x01f1, B:119:0x0218, B:120:0x0222, B:121:0x0225, B:117:0x0212, B:124:0x022b, B:128:0x023f, B:142:0x0264, B:144:0x026e, B:145:0x0271, B:140:0x025e, B:148:0x0276, B:149:0x0286, B:156:0x02c5, B:158:0x02e2, B:159:0x02f1), top: B:226:0x032f }] */
    /* JADX WARN: Code duplicated, block: B:186:0x034a  */
    /* JADX WARN: Code duplicated, block: B:194:0x0361  */
    /* JADX WARN: Code duplicated, block: B:196:0x0366 A[PHI: r6 r11 r13 r17 r19 r21
      0x0366: PHI (r6v14 int) = (r6v7 int), (r6v10 int), (r6v15 int) binds: [B:187:0x034d, B:204:0x038b, B:195:0x0364] A[DONT_GENERATE, DONT_INLINE]
      0x0366: PHI (r11v3 int) = (r11v1 int), (r11v1 int), (r11v4 int) binds: [B:187:0x034d, B:204:0x038b, B:195:0x0364] A[DONT_GENERATE, DONT_INLINE]
      0x0366: PHI (r13v9 ??) = (r13v5 ??), (r13v7 ??), (r13v10 ??) binds: [B:187:0x034d, B:204:0x038b, B:195:0x0364] A[DONT_GENERATE, DONT_INLINE]
      0x0366: PHI (r17v8 java.lang.String) = (r17v3 java.lang.String), (r17v5 java.lang.String), (r17v9 java.lang.String) binds: [B:187:0x034d, B:204:0x038b, B:195:0x0364] A[DONT_GENERATE, DONT_INLINE]
      0x0366: PHI (r19v8 java.lang.String) = (r19v3 java.lang.String), (r19v5 java.lang.String), (r19v9 java.lang.String) binds: [B:187:0x034d, B:204:0x038b, B:195:0x0364] A[DONT_GENERATE, DONT_INLINE]
      0x0366: PHI (r21v8 java.lang.String) = (r21v3 java.lang.String), (r21v5 java.lang.String), (r21v9 java.lang.String) binds: [B:187:0x034d, B:204:0x038b, B:195:0x0364] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0388  */
    /* JADX WARN: Code duplicated, block: B:208:0x039d  */
    /* JADX WARN: Code duplicated, block: B:210:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:226:0x032f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x038e A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [android.database.sqlite.SQLiteClosable, android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4, types: [android.database.sqlite.SQLiteClosable] */
    /* JADX WARN: Type inference failed for: r13v5, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9, types: [android.database.sqlite.SQLiteClosable] */
    /* JADX WARN: Type inference failed for: r15v5, types: [com.google.android.gms.measurement.internal.m] */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r17v43 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX INFO: renamed from: t */
    public final List m25505t(int i8) {
        Cursor cursor;
        ?? r13;
        ?? M25508w;
        Cursor cursorQuery;
        Cursor cursorQuery2;
        long j8;
        ?? r17;
        ?? r16;
        long j9;
        String string;
        C5140X2 c5140x2;
        int i9;
        int i10;
        C4999E c4999eCreateFromParcel;
        C5222i c5222iCreateFromParcel;
        C5333v6 c5333v6CreateFromParcel;
        String str = "entry";
        String str2 = "type";
        String str3 = "rowid";
        mo25160h();
        ?? r8 = 0;
        if (this.f22474d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!m25509x()) {
            return arrayList;
        }
        int i11 = 0;
        int i12 = 5;
        int i13 = 0;
        for (int i14 = 5; i13 < i14; i14 = 5) {
            try {
                M25508w = m25508w();
                try {
                    if (M25508w == 0) {
                        this.f22474d = true;
                        return r8;
                    }
                    try {
                        M25508w.beginTransaction();
                        try {
                            cursorQuery2 = M25508w.query("messages", new String[]{str3}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                            try {
                                long j10 = -1;
                                if (cursorQuery2.moveToFirst()) {
                                    j8 = cursorQuery2.getLong(i11);
                                    cursorQuery2.close();
                                } else {
                                    cursorQuery2.close();
                                    j8 = -1;
                                }
                                if (j8 != -1) {
                                    String[] strArr = new String[1];
                                    strArr[i11] = String.valueOf(j8);
                                    r16 = "rowid<?";
                                    r17 = strArr;
                                } else {
                                    ?? r18 = r8;
                                    r17 = r18;
                                    r16 = r18;
                                }
                                String[] strArr2 = {str3, str2, str};
                                C5140X2 c5140x3 = this.f21719a;
                                ?? M25422w = c5140x3.m25422w();
                                int i15 = 1;
                                C5177c2 c5177c2 = AbstractC5185d2.f22309c1;
                                boolean zM25536H = M25422w.m25536H(r8, c5177c2);
                                int i16 = 4;
                                int i17 = 3;
                                int i18 = 2;
                                if (zM25536H) {
                                    strArr2 = new String[i14];
                                    strArr2[i11] = str3;
                                    strArr2[1] = str2;
                                    strArr2[2] = str;
                                    strArr2[3] = "app_version";
                                    strArr2[4] = "app_version_int";
                                }
                                String[] strArr3 = strArr2;
                                C5140X2 c5140x4 = c5140x3;
                                cursorQuery = M25508w.query("messages", strArr3, r16, r17, null, null, "rowid asc", Integer.toString(100));
                                while (cursorQuery.moveToNext()) {
                                    try {
                                        j10 = cursorQuery.getLong(i11);
                                        int i19 = cursorQuery.getInt(i15);
                                        byte[] blob = cursorQuery.getBlob(i18);
                                        try {
                                            if (c5140x4.m25422w().m25536H(null, c5177c2)) {
                                                string = cursorQuery.getString(i17);
                                                j9 = cursorQuery.getLong(i16);
                                            } else {
                                                j9 = 0;
                                                string = null;
                                            }
                                            String str4 = str;
                                            long j11 = j9;
                                            str2 = str2;
                                            if (i19 == 0) {
                                                try {
                                                    Parcel parcelObtain = Parcel.obtain();
                                                    c5140x2 = c5140x4;
                                                    try {
                                                        str3 = str3;
                                                        try {
                                                            try {
                                                                parcelObtain.unmarshall(blob, 0, blob.length);
                                                                parcelObtain.setDataPosition(0);
                                                                C5015G c5015gCreateFromParcel = C5015G.CREATOR.createFromParcel(parcelObtain);
                                                                try {
                                                                    parcelObtain.recycle();
                                                                    if (c5015gCreateFromParcel != null) {
                                                                        arrayList.add(new C6653k(c5015gCreateFromParcel, string, j11));
                                                                    }
                                                                    str = str4;
                                                                    i10 = 2;
                                                                    i9 = 3;
                                                                    i11 = 0;
                                                                } catch (SQLiteDatabaseLockedException unused) {
                                                                    str = str4;
                                                                    i11 = 0;
                                                                    SystemClock.sleep(i12);
                                                                    i12 += 20;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    if (M25508w != 0) {
                                                                        M25508w.close();
                                                                    }
                                                                    i13++;
                                                                    i11 = i11;
                                                                    str = str;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    r8 = 0;
                                                                } catch (SQLiteFullException e9) {
                                                                    e = e9;
                                                                    str = str4;
                                                                    i11 = 0;
                                                                    this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                                                    this.f22474d = true;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    if (M25508w != 0) {
                                                                        M25508w.close();
                                                                    }
                                                                    i13++;
                                                                    i11 = i11;
                                                                    str = str;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    r8 = 0;
                                                                } catch (SQLiteException e10) {
                                                                    e = e10;
                                                                    str = str4;
                                                                    i11 = 0;
                                                                    if (M25508w != 0) {
                                                                        try {
                                                                            if (M25508w.inTransaction()) {
                                                                                M25508w.endTransaction();
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            cursor = cursorQuery;
                                                                            r13 = M25508w;
                                                                            if (cursor != null) {
                                                                                cursor.close();
                                                                            }
                                                                            if (r13 != 0) {
                                                                                r13.close();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    }
                                                                    this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                                                    this.f22474d = true;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    if (M25508w != 0) {
                                                                        M25508w.close();
                                                                    }
                                                                    i13++;
                                                                    i11 = i11;
                                                                    str = str;
                                                                    str2 = str2;
                                                                    str3 = str3;
                                                                    r8 = 0;
                                                                }
                                                            } catch (AbstractC4253b.a unused2) {
                                                                this.f21719a.mo25154a().m25587o().m25570a("Failed to load event from local database");
                                                                parcelObtain.recycle();
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            parcelObtain.recycle();
                                                            throw th;
                                                        }
                                                    } catch (AbstractC4253b.a unused3) {
                                                        str3 = str3;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                    }
                                                } catch (SQLiteDatabaseLockedException unused4) {
                                                    str3 = str3;
                                                } catch (SQLiteFullException e11) {
                                                    e = e11;
                                                    str3 = str3;
                                                } catch (SQLiteException e12) {
                                                    e = e12;
                                                    str3 = str3;
                                                }
                                            } else {
                                                c5140x2 = c5140x4;
                                                str3 = str3;
                                                if (i19 == 1) {
                                                    Parcel parcelObtain2 = Parcel.obtain();
                                                    try {
                                                        try {
                                                            parcelObtain2.unmarshall(blob, 0, blob.length);
                                                            parcelObtain2.setDataPosition(0);
                                                            c5333v6CreateFromParcel = C5333v6.CREATOR.createFromParcel(parcelObtain2);
                                                            parcelObtain2.recycle();
                                                        } catch (AbstractC4253b.a unused5) {
                                                            this.f21719a.mo25154a().m25587o().m25570a("Failed to load user property from local database");
                                                            parcelObtain2.recycle();
                                                            c5333v6CreateFromParcel = null;
                                                        }
                                                        if (c5333v6CreateFromParcel != null) {
                                                            arrayList.add(new C6653k(c5333v6CreateFromParcel, string, j11));
                                                        }
                                                        str = str4;
                                                        i10 = 2;
                                                        i9 = 3;
                                                        i11 = 0;
                                                    } catch (Throwable th4) {
                                                        parcelObtain2.recycle();
                                                        throw th4;
                                                    }
                                                } else {
                                                    i10 = 2;
                                                    if (i19 == 2) {
                                                        Parcel parcelObtain3 = Parcel.obtain();
                                                        try {
                                                            str = str4;
                                                            try {
                                                                try {
                                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                    parcelObtain3.setDataPosition(0);
                                                                    c5222iCreateFromParcel = C5222i.CREATOR.createFromParcel(parcelObtain3);
                                                                    try {
                                                                        parcelObtain3.recycle();
                                                                        if (c5222iCreateFromParcel != null) {
                                                                            arrayList.add(new C6653k(c5222iCreateFromParcel, string, j11));
                                                                        }
                                                                        i9 = 3;
                                                                        i11 = 0;
                                                                    } catch (SQLiteDatabaseLockedException unused6) {
                                                                        i11 = 0;
                                                                        SystemClock.sleep(i12);
                                                                        i12 += 20;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (M25508w != 0) {
                                                                            M25508w.close();
                                                                        }
                                                                        i13++;
                                                                        i11 = i11;
                                                                        str = str;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        r8 = 0;
                                                                    } catch (SQLiteFullException e13) {
                                                                        e = e13;
                                                                        i11 = 0;
                                                                        this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                                                        this.f22474d = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (M25508w != 0) {
                                                                            M25508w.close();
                                                                        }
                                                                        i13++;
                                                                        i11 = i11;
                                                                        str = str;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        r8 = 0;
                                                                    } catch (SQLiteException e14) {
                                                                        e = e14;
                                                                        i11 = 0;
                                                                        if (M25508w != 0) {
                                                                            if (M25508w.inTransaction()) {
                                                                                M25508w.endTransaction();
                                                                            }
                                                                        }
                                                                        this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                                                        this.f22474d = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (M25508w != 0) {
                                                                            M25508w.close();
                                                                        }
                                                                        i13++;
                                                                        i11 = i11;
                                                                        str = str;
                                                                        str2 = str2;
                                                                        str3 = str3;
                                                                        r8 = 0;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    parcelObtain3.recycle();
                                                                    throw th;
                                                                }
                                                            } catch (AbstractC4253b.a unused7) {
                                                                this.f21719a.mo25154a().m25587o().m25570a("Failed to load conditional user property from local database");
                                                                parcelObtain3.recycle();
                                                                c5222iCreateFromParcel = null;
                                                            }
                                                        } catch (AbstractC4253b.a unused8) {
                                                            str = str4;
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            str = str4;
                                                        }
                                                    } else {
                                                        str = str4;
                                                        if (i19 == 4) {
                                                            Parcel parcelObtain4 = Parcel.obtain();
                                                            try {
                                                                i11 = 0;
                                                                try {
                                                                    try {
                                                                        parcelObtain4.unmarshall(blob, 0, blob.length);
                                                                        parcelObtain4.setDataPosition(0);
                                                                        c4999eCreateFromParcel = C4999E.CREATOR.createFromParcel(parcelObtain4);
                                                                        try {
                                                                            parcelObtain4.recycle();
                                                                            if (c4999eCreateFromParcel != null) {
                                                                                arrayList.add(new C6653k(c4999eCreateFromParcel, string, j11));
                                                                            }
                                                                            i9 = 3;
                                                                        } catch (SQLiteDatabaseLockedException unused9) {
                                                                            SystemClock.sleep(i12);
                                                                            i12 += 20;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (M25508w != 0) {
                                                                                M25508w.close();
                                                                            }
                                                                            i13++;
                                                                            i11 = i11;
                                                                            str = str;
                                                                            str2 = str2;
                                                                            str3 = str3;
                                                                            r8 = 0;
                                                                        } catch (SQLiteFullException e15) {
                                                                            e = e15;
                                                                            this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                                                            this.f22474d = true;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (M25508w != 0) {
                                                                                M25508w.close();
                                                                            }
                                                                            i13++;
                                                                            i11 = i11;
                                                                            str = str;
                                                                            str2 = str2;
                                                                            str3 = str3;
                                                                            r8 = 0;
                                                                        } catch (SQLiteException e16) {
                                                                            e = e16;
                                                                            if (M25508w != 0) {
                                                                                if (M25508w.inTransaction()) {
                                                                                    M25508w.endTransaction();
                                                                                }
                                                                            }
                                                                            this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                                                            this.f22474d = true;
                                                                            if (cursorQuery != null) {
                                                                                cursorQuery.close();
                                                                            }
                                                                            if (M25508w != 0) {
                                                                                M25508w.close();
                                                                            }
                                                                            i13++;
                                                                            i11 = i11;
                                                                            str = str;
                                                                            str2 = str2;
                                                                            str3 = str3;
                                                                            r8 = 0;
                                                                        }
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        parcelObtain4.recycle();
                                                                        throw th;
                                                                    }
                                                                } catch (AbstractC4253b.a unused10) {
                                                                    this.f21719a.mo25154a().m25587o().m25570a("Failed to load default event parameters from local database");
                                                                    parcelObtain4.recycle();
                                                                    c4999eCreateFromParcel = null;
                                                                }
                                                            } catch (AbstractC4253b.a unused11) {
                                                                i11 = 0;
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                            }
                                                        } else {
                                                            i9 = 3;
                                                            i11 = 0;
                                                            if (i19 == 3) {
                                                                this.f21719a.mo25154a().m25595w().m25570a("Skipping app launch break");
                                                            } else {
                                                                this.f21719a.mo25154a().m25587o().m25570a("Unknown record type in local database");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            i17 = i9;
                                            i11 = i11;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                            i15 = 1;
                                            i16 = 4;
                                            i18 = i10;
                                            c5140x4 = c5140x2;
                                        } catch (SQLiteDatabaseLockedException unused12) {
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        } catch (SQLiteFullException e17) {
                                            e = e17;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        } catch (SQLiteException e18) {
                                            e = e18;
                                            str = str;
                                            str2 = str2;
                                            str3 = str3;
                                        }
                                    } catch (SQLiteDatabaseLockedException unused13) {
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        i11 = i11;
                                    } catch (SQLiteFullException e19) {
                                        e = e19;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        i11 = i11;
                                    } catch (SQLiteException e20) {
                                        e = e20;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        i11 = i11;
                                    }
                                }
                                if (M25508w.delete("messages", "rowid <= ?", new String[]{Long.toString(j10)}) < arrayList.size()) {
                                    this.f21719a.mo25154a().m25587o().m25570a("Fewer entries removed from local database than expected");
                                }
                                M25508w.setTransactionSuccessful();
                                M25508w.endTransaction();
                                cursorQuery.close();
                                M25508w.close();
                                return arrayList;
                            } catch (Throwable th9) {
                                th = th9;
                                if (cursorQuery2 != null) {
                                    try {
                                        cursorQuery2.close();
                                    } catch (SQLiteDatabaseLockedException unused14) {
                                        cursorQuery = null;
                                        SystemClock.sleep(i12);
                                        i12 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (M25508w != 0) {
                                            M25508w.close();
                                        }
                                        i13++;
                                        i11 = i11;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        r8 = 0;
                                    } catch (SQLiteFullException e21) {
                                        e = e21;
                                        M25508w = M25508w;
                                        cursorQuery = null;
                                        this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                        this.f22474d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (M25508w != 0) {
                                            M25508w.close();
                                        }
                                        i13++;
                                        i11 = i11;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        r8 = 0;
                                    } catch (SQLiteException e22) {
                                        e = e22;
                                        M25508w = M25508w;
                                        cursorQuery = null;
                                        if (M25508w != 0) {
                                            if (M25508w.inTransaction()) {
                                                M25508w.endTransaction();
                                            }
                                        }
                                        this.f21719a.mo25154a().m25587o().m25571b("Error reading entries from local database", e);
                                        this.f22474d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (M25508w != 0) {
                                            M25508w.close();
                                        }
                                        i13++;
                                        i11 = i11;
                                        str = str;
                                        str2 = str2;
                                        str3 = str3;
                                        r8 = 0;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            cursorQuery2 = null;
                        }
                    } catch (SQLiteDatabaseLockedException unused15) {
                        str = str;
                        str2 = str2;
                        str3 = str3;
                        i11 = i11;
                    } catch (SQLiteFullException e23) {
                        e = e23;
                        str = str;
                        str2 = str2;
                        str3 = str3;
                        i11 = i11;
                        M25508w = M25508w;
                    } catch (SQLiteException e24) {
                        e = e24;
                        str = str;
                        str2 = str2;
                        str3 = str3;
                        i11 = i11;
                        M25508w = M25508w;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    cursor = null;
                    r13 = M25508w;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (r13 != 0) {
                        r13.close();
                    }
                    throw th;
                }
            } catch (SQLiteDatabaseLockedException unused16) {
                str = str;
                str2 = str2;
                str3 = str3;
                i11 = i11;
                M25508w = 0;
            } catch (SQLiteFullException e25) {
                e = e25;
                str = str;
                str2 = str2;
                str3 = str3;
                i11 = i11;
                M25508w = 0;
            } catch (SQLiteException e26) {
                e = e26;
                str = str;
                str2 = str2;
                str3 = str3;
                i11 = i11;
                M25508w = 0;
            } catch (Throwable th12) {
                th = th12;
                cursor = null;
                r13 = 0;
            }
        }
        this.f21719a.mo25154a().m25590r().m25570a("Failed to read events from database in reasonable time");
        return null;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m25506u() {
        return m25499z(3, new byte[0]);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0068 A[PHI: r4
      0x0068: PHI (r4v4 int) = (r4v2 int), (r4v1 int), (r4v1 int) binds: [B:28:0x0066, B:25:0x005f, B:32:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: v */
    public final boolean m25507v() {
        mo25160h();
        if (!this.f22474d && m25509x()) {
            int i8 = 5;
            for (int i9 = 0; i9 < 5; i9++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        try {
                            SQLiteDatabase sQLiteDatabaseM25508w = m25508w();
                            if (sQLiteDatabaseM25508w != null) {
                                sQLiteDatabaseM25508w.beginTransaction();
                                sQLiteDatabaseM25508w.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                                sQLiteDatabaseM25508w.setTransactionSuccessful();
                                sQLiteDatabaseM25508w.endTransaction();
                                sQLiteDatabaseM25508w.close();
                                return true;
                            }
                            this.f22474d = true;
                        } catch (SQLiteFullException e9) {
                            this.f21719a.mo25154a().m25587o().m25571b("Error deleting app launch break from local database", e9);
                            this.f22474d = true;
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                        }
                    } catch (SQLiteException e10) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th;
                            }
                        }
                        this.f21719a.mo25154a().m25587o().m25571b("Error deleting app launch break from local database", e10);
                        this.f22474d = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i8);
                    i8 += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.f21719a.mo25154a().m25590r().m25570a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    final SQLiteDatabase m25508w() {
        if (this.f22474d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f22473c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f22474d = true;
        return null;
    }

    /* JADX INFO: renamed from: x */
    final boolean m25509x() {
        C5140X2 c5140x2 = this.f21719a;
        Context contextMo25157e = c5140x2.mo25157e();
        c5140x2.m25422w();
        return contextMo25157e.getDatabasePath("google_app_measurement_local.db").exists();
    }
}
