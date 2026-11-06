package p148Q3;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p058G3.C0702b;
import p058G3.EnumC0705e;
import p076I3.AbstractC1122i;
import p076I3.AbstractC1129p;
import p076I3.C1121h;
import p103L3.C1542a;
import p103L3.C1543b;
import p103L3.C1544c;
import p103L3.C1545d;
import p103L3.C1546e;
import p103L3.C1547f;
import p112M3.AbstractC1604a;
import p133O6.InterfaceC1807a;
import p157R3.C2261a;
import p157R3.InterfaceC2262b;
import p166S3.InterfaceC2331a;
import p175T3.AbstractC2456a;

/* JADX INFO: renamed from: Q3.M */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C2136M implements InterfaceC2150d, InterfaceC2262b, InterfaceC2149c {

    /* JADX INFO: renamed from: s */
    private static final C0702b f9172s = C0702b.m3170b("proto");

    /* JADX INFO: renamed from: n */
    private final C2145W f9173n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2331a f9174o;

    /* JADX INFO: renamed from: p */
    private final InterfaceC2331a f9175p;

    /* JADX INFO: renamed from: q */
    private final AbstractC2151e f9176q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC1807a f9177r;

    /* JADX INFO: renamed from: Q3.M$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
        Object apply(Object obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q3.M$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {

        /* JADX INFO: renamed from: a */
        final String f9178a;

        /* JADX INFO: renamed from: b */
        final String f9179b;

        private c(String str, String str2) {
            this.f9178a = str;
            this.f9179b = str2;
        }
    }

    /* JADX INFO: renamed from: Q3.M$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface d {
        /* JADX INFO: renamed from: a */
        Object mo10173a();
    }

    C2136M(InterfaceC2331a interfaceC2331a, InterfaceC2331a interfaceC2331a2, AbstractC2151e abstractC2151e, C2145W c2145w, InterfaceC1807a interfaceC1807a) {
        this.f9173n = c2145w;
        this.f9174o = interfaceC2331a;
        this.f9175p = interfaceC2331a2;
        this.f9176q = abstractC2151e;
        this.f9177r = interfaceC1807a;
    }

    /* JADX INFO: renamed from: A0 */
    public static /* synthetic */ Long m10174A0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public static /* synthetic */ Object m10175D0(Throwable th) {
        throw new C2261a("Timed out while trying to acquire the lock.", th);
    }

    /* JADX INFO: renamed from: F0 */
    public static /* synthetic */ Object m10176F0(String str, C1544c.b bVar, long j8, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) m10217z1(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.mo7258e())}), new b() { // from class: Q3.y
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j8 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.mo7258e())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.mo7258e()));
        contentValues.put("events_dropped_count", Long.valueOf(j8));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public static /* synthetic */ Object m10177H0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j8 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j8));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j8), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    /* JADX INFO: renamed from: J */
    public static /* synthetic */ SQLiteDatabase m10178J(Throwable th) {
        throw new C2261a("Timed out while trying to open db.", th);
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ Integer m10179L0(final C2136M c2136m, long j8, SQLiteDatabase sQLiteDatabase) {
        c2136m.getClass();
        String[] strArr = {String.valueOf(j8)};
        m10217z1(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: Q3.r
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10181O(this.f9230a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ Object m10180M0(C2136M c2136m, List list, AbstractC1129p abstractC1129p, Cursor cursor) {
        c2136m.getClass();
        while (cursor.moveToNext()) {
            long j8 = cursor.getLong(0);
            boolean z8 = cursor.getInt(7) != 0;
            AbstractC1122i.a aVarMo5019o = AbstractC1122i.m5047a().mo5018n(cursor.getString(1)).mo5013i(cursor.getLong(2)).mo5019o(cursor.getLong(3));
            if (z8) {
                aVarMo5019o.mo5012h(new C1121h(m10214x1(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarMo5019o.mo5012h(new C1121h(m10214x1(cursor.getString(4)), c2136m.m10212v1(j8)));
            }
            if (!cursor.isNull(6)) {
                aVarMo5019o.mo5011g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarMo5019o.mo5016l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarMo5019o.mo5017m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarMo5019o.mo5014j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarMo5019o.mo5015k(cursor.getBlob(11));
            }
            list.add(AbstractC2157k.m10285a(j8, abstractC1129p, aVarMo5019o.mo5008d()));
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ Object m10181O(C2136M c2136m, Cursor cursor) {
        c2136m.getClass();
        while (cursor.moveToNext()) {
            c2136m.mo10224c(cursor.getInt(0), C1544c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public static /* synthetic */ Object m10182P0(C2136M c2136m, SQLiteDatabase sQLiteDatabase) {
        c2136m.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c2136m.f9174o.mo10864a()).execute();
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public static /* synthetic */ C1542a m10183S0(final C2136M c2136m, String str, final Map map, final C1542a.a aVar, SQLiteDatabase sQLiteDatabase) {
        c2136m.getClass();
        return (C1542a) m10217z1(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: Q3.A
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10190d0(this.f9159a, map, aVar, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: V */
    public static /* synthetic */ Object m10184V(final C2136M c2136m, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        c2136m.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        m10217z1(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: Q3.u
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10211v(this.f9235a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public static /* synthetic */ Long m10185W0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    /* JADX INFO: renamed from: X */
    public static /* synthetic */ Boolean m10186X(C2136M c2136m, AbstractC1129p abstractC1129p, SQLiteDatabase sQLiteDatabase) {
        Long lM10203n1 = c2136m.m10203n1(sQLiteDatabase, abstractC1129p);
        return lM10203n1 == null ? Boolean.FALSE : (Boolean) m10217z1(c2136m.m10227i1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lM10203n1.toString()}), new b() { // from class: Q3.t
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ Object m10187Y(long j8, AbstractC1129p abstractC1129p, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j8));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{abstractC1129p.mo5031b(), String.valueOf(AbstractC2456a.m11550a(abstractC1129p.mo5033d()))}) < 1) {
            contentValues.put("backend_name", abstractC1129p.mo5031b());
            contentValues.put("priority", Integer.valueOf(AbstractC2456a.m11550a(abstractC1129p.mo5033d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ byte[] m10188Z(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            byte[] bArr2 = (byte[]) arrayList.get(i8);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ List m10189c0(SQLiteDatabase sQLiteDatabase) {
        return (List) m10217z1(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: Q3.J
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10206r((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ C1542a m10190d0(C2136M c2136m, Map map, C1542a.a aVar, Cursor cursor) {
        c2136m.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            C1544c.b bVarM10192e1 = c2136m.m10192e1(cursor.getInt(1));
            long j8 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(C1544c.m7252c().m7257c(bVarM10192e1).m7256b(j8).m7255a());
        }
        c2136m.m10210u1(aVar, map);
        return aVar.m7247e(c2136m.m10200m1()).m7246d(c2136m.m10195j1()).m7245c((String) c2136m.f9177r.get()).m7244b();
    }

    /* JADX INFO: renamed from: d1 */
    public static /* synthetic */ C1547f m10191d1(final long j8, SQLiteDatabase sQLiteDatabase) {
        return (C1547f) m10217z1(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: Q3.D
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10199m(j8, (Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: e1 */
    private C1544c.b m10192e1(int i8) {
        C1544c.b bVar = C1544c.b.REASON_UNKNOWN;
        if (i8 == bVar.mo7258e()) {
            return bVar;
        }
        C1544c.b bVar2 = C1544c.b.MESSAGE_TOO_OLD;
        if (i8 == bVar2.mo7258e()) {
            return bVar2;
        }
        C1544c.b bVar3 = C1544c.b.CACHE_FULL;
        if (i8 == bVar3.mo7258e()) {
            return bVar3;
        }
        C1544c.b bVar4 = C1544c.b.PAYLOAD_TOO_BIG;
        if (i8 == bVar4.mo7258e()) {
            return bVar4;
        }
        C1544c.b bVar5 = C1544c.b.MAX_RETRIES_REACHED;
        if (i8 == bVar5.mo7258e()) {
            return bVar5;
        }
        C1544c.b bVar6 = C1544c.b.INVALID_PAYLOD;
        if (i8 == bVar6.mo7258e()) {
            return bVar6;
        }
        C1544c.b bVar7 = C1544c.b.SERVER_ERROR;
        if (i8 == bVar7.mo7258e()) {
            return bVar7;
        }
        AbstractC1604a.m7514b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i8));
        return bVar;
    }

    /* JADX INFO: renamed from: f1 */
    private void m10193f1(final SQLiteDatabase sQLiteDatabase) {
        m10213w1(new d() { // from class: Q3.l
            @Override // p148Q3.C2136M.d
            /* JADX INFO: renamed from: a */
            public final Object mo10173a() {
                return C2136M.m10215y0(sQLiteDatabase);
            }
        }, new b() { // from class: Q3.w
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10175D0((Throwable) obj);
            }
        });
    }

    /* JADX INFO: renamed from: g1 */
    private long m10194g1(SQLiteDatabase sQLiteDatabase, AbstractC1129p abstractC1129p) {
        Long lM10203n1 = m10203n1(sQLiteDatabase, abstractC1129p);
        if (lM10203n1 != null) {
            return lM10203n1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", abstractC1129p.mo5031b());
        contentValues.put("priority", Integer.valueOf(AbstractC2456a.m11550a(abstractC1129p.mo5033d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (abstractC1129p.mo5032c() != null) {
            contentValues.put("extras", Base64.encodeToString(abstractC1129p.mo5032c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    /* JADX INFO: renamed from: j1 */
    private C1543b m10195j1() {
        return C1543b.m7248b().m7251b(C1546e.m7265c().m7269b(m10226h1()).m7270c(AbstractC2151e.f9213a.mo10255f()).m7268a()).m7250a();
    }

    /* JADX INFO: renamed from: k1 */
    private long m10197k1() {
        return m10227i1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* JADX INFO: renamed from: l1 */
    private long m10198l1() {
        return m10227i1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ C1547f m10199m(long j8, Cursor cursor) {
        cursor.moveToNext();
        return C1547f.m7271c().m7276c(cursor.getLong(0)).m7275b(j8).m7274a();
    }

    /* JADX INFO: renamed from: m1 */
    private C1547f m10200m1() {
        final long jMo10864a = this.f9174o.mo10864a();
        return (C1547f) m10229o1(new b() { // from class: Q3.C
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10191d1(jMo10864a, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ List m10201n(C2136M c2136m, AbstractC1129p abstractC1129p, SQLiteDatabase sQLiteDatabase) {
        List listM10207r1 = c2136m.m10207r1(sQLiteDatabase, abstractC1129p, c2136m.f9176q.mo10253d());
        for (EnumC0705e enumC0705e : EnumC0705e.values()) {
            if (enumC0705e != abstractC1129p.mo5033d()) {
                int iMo10253d = c2136m.f9176q.mo10253d() - listM10207r1.size();
                if (iMo10253d <= 0) {
                    break;
                }
                listM10207r1.addAll(c2136m.m10207r1(sQLiteDatabase, abstractC1129p.m5067f(enumC0705e), iMo10253d));
            }
        }
        return c2136m.m10205q1(listM10207r1, c2136m.m10208s1(sQLiteDatabase, listM10207r1));
    }

    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ Long m10202n0(C2136M c2136m, AbstractC1122i abstractC1122i, AbstractC1129p abstractC1129p, SQLiteDatabase sQLiteDatabase) {
        if (c2136m.m10204p1()) {
            c2136m.mo10224c(1L, C1544c.b.CACHE_FULL, abstractC1122i.mo5006n());
            return -1L;
        }
        long jM10194g1 = c2136m.m10194g1(sQLiteDatabase, abstractC1129p);
        int iMo10254e = c2136m.f9176q.mo10254e();
        byte[] bArrM5045a = abstractC1122i.mo5000e().m5045a();
        boolean z8 = bArrM5045a.length <= iMo10254e;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jM10194g1));
        contentValues.put("transport_name", abstractC1122i.mo5006n());
        contentValues.put("timestamp_ms", Long.valueOf(abstractC1122i.mo5001f()));
        contentValues.put("uptime_ms", Long.valueOf(abstractC1122i.mo5007o()));
        contentValues.put("payload_encoding", abstractC1122i.mo5000e().m5046b().m3171a());
        contentValues.put("code", abstractC1122i.mo4999d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z8));
        contentValues.put("payload", z8 ? bArrM5045a : new byte[0]);
        contentValues.put("product_id", abstractC1122i.mo5004l());
        contentValues.put("pseudonymous_id", abstractC1122i.mo5005m());
        contentValues.put("experiment_ids_clear_blob", abstractC1122i.mo5002g());
        contentValues.put("experiment_ids_encrypted_blob", abstractC1122i.mo5003h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z8) {
            int iCeil = (int) Math.ceil(((double) bArrM5045a.length) / ((double) iMo10254e));
            for (int i8 = 1; i8 <= iCeil; i8++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrM5045a, (i8 - 1) * iMo10254e, Math.min(i8 * iMo10254e, bArrM5045a.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i8));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry entry : abstractC1122i.m5051k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", (String) entry.getKey());
            contentValues3.put("value", (String) entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    /* JADX INFO: renamed from: n1 */
    private Long m10203n1(SQLiteDatabase sQLiteDatabase, AbstractC1129p abstractC1129p) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(abstractC1129p.mo5031b(), String.valueOf(AbstractC2456a.m11550a(abstractC1129p.mo5033d()))));
        if (abstractC1129p.mo5032c() != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(abstractC1129p.mo5032c(), 0));
        } else {
            sb.append(" and extras is null");
        }
        return (Long) m10217z1(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: Q3.x
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10174A0((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: p1 */
    private boolean m10204p1() {
        return m10197k1() * m10198l1() >= this.f9176q.mo10255f();
    }

    /* JADX INFO: renamed from: q1 */
    private List m10205q1(List list, Map map) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AbstractC2157k abstractC2157k = (AbstractC2157k) listIterator.next();
            if (map.containsKey(Long.valueOf(abstractC2157k.mo10263c()))) {
                AbstractC1122i.a aVarM5052p = abstractC2157k.mo10262b().m5052p();
                for (c cVar : (Set) map.get(Long.valueOf(abstractC2157k.mo10263c()))) {
                    aVarM5052p.m5055c(cVar.f9178a, cVar.f9179b);
                }
                listIterator.set(AbstractC2157k.m10285a(abstractC2157k.mo10263c(), abstractC2157k.mo10264d(), aVarM5052p.mo5008d()));
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ List m10206r(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(AbstractC1129p.m5065a().mo5035b(cursor.getString(1)).mo5037d(AbstractC2456a.m11551b(cursor.getInt(2))).mo5036c(m10209t1(cursor.getString(3))).mo5034a());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: r1 */
    private List m10207r1(SQLiteDatabase sQLiteDatabase, final AbstractC1129p abstractC1129p, int i8) {
        final ArrayList arrayList = new ArrayList();
        Long lM10203n1 = m10203n1(sQLiteDatabase, abstractC1129p);
        if (lM10203n1 == null) {
            return arrayList;
        }
        m10217z1(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lM10203n1.toString()}, null, null, null, String.valueOf(i8)), new b() { // from class: Q3.v
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10180M0(this.f9236a, arrayList, abstractC1129p, (Cursor) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: s1 */
    private Map m10208s1(SQLiteDatabase sQLiteDatabase, List list) {
        final HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i8 = 0; i8 < list.size(); i8++) {
            sb.append(((AbstractC2157k) list.get(i8)).mo10263c());
            if (i8 < list.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        m10217z1(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null), new b() { // from class: Q3.z
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10177H0(map, (Cursor) obj);
            }
        });
        return map;
    }

    /* JADX INFO: renamed from: t1 */
    private static byte[] m10209t1(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* JADX INFO: renamed from: u1 */
    private void m10210u1(C1542a.a aVar, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            aVar.m7243a(C1545d.m7259c().m7264c((String) entry.getKey()).m7263b((List) entry.getValue()).m7262a());
        }
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ Object m10211v(C2136M c2136m, Cursor cursor) {
        c2136m.getClass();
        while (cursor.moveToNext()) {
            c2136m.mo10224c(cursor.getInt(0), C1544c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: v1 */
    private byte[] m10212v1(long j8) {
        return (byte[]) m10217z1(m10227i1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j8)}, null, null, "sequence_num"), new b() { // from class: Q3.B
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10188Z((Cursor) obj);
            }
        });
    }

    /* JADX INFO: renamed from: w1 */
    private Object m10213w1(d dVar, b bVar) {
        long jMo10864a = this.f9175p.mo10864a();
        while (true) {
            try {
                return dVar.mo10173a();
            } catch (SQLiteDatabaseLockedException e9) {
                if (this.f9175p.mo10864a() >= ((long) this.f9176q.mo10251b()) + jMo10864a) {
                    return bVar.apply(e9);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    /* JADX INFO: renamed from: x1 */
    private static C0702b m10214x1(String str) {
        return str == null ? f9172s : C0702b.m3170b(str);
    }

    /* JADX INFO: renamed from: y0 */
    public static /* synthetic */ Object m10215y0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    /* JADX INFO: renamed from: y1 */
    private static String m10216y1(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((AbstractC2157k) it.next()).mo10263c());
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: z1 */
    static Object m10217z1(Cursor cursor, b bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: I */
    public long mo10218I(AbstractC1129p abstractC1129p) {
        return ((Long) m10217z1(m10227i1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{abstractC1129p.mo5031b(), String.valueOf(AbstractC2456a.m11550a(abstractC1129p.mo5033d()))}), new b() { // from class: Q3.H
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10185W0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: R */
    public boolean mo10219R(final AbstractC1129p abstractC1129p) {
        return ((Boolean) m10229o1(new b() { // from class: Q3.n
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10186X(this.f9222a, abstractC1129p, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: S */
    public Iterable mo10220S() {
        return (Iterable) m10229o1(new b() { // from class: Q3.G
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10189c0((SQLiteDatabase) obj);
            }
        });
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: T0 */
    public void mo10221T0(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + m10216y1(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            m10229o1(new b() { // from class: Q3.K
                @Override // p148Q3.C2136M.b
                public final Object apply(Object obj) {
                    return C2136M.m10184V(this.f9167a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // p157R3.InterfaceC2262b
    /* JADX INFO: renamed from: a */
    public Object mo10222a(InterfaceC2262b.a aVar) {
        SQLiteDatabase sQLiteDatabaseM10227i1 = m10227i1();
        m10193f1(sQLiteDatabaseM10227i1);
        try {
            Object objMo8512f = aVar.mo8512f();
            sQLiteDatabaseM10227i1.setTransactionSuccessful();
            return objMo8512f;
        } finally {
            sQLiteDatabaseM10227i1.endTransaction();
        }
    }

    @Override // p148Q3.InterfaceC2149c
    /* JADX INFO: renamed from: b */
    public void mo10223b() {
        m10229o1(new b() { // from class: Q3.p
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10182P0(this.f9226a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p148Q3.InterfaceC2149c
    /* JADX INFO: renamed from: c */
    public void mo10224c(final long j8, final C1544c.b bVar, final String str) {
        m10229o1(new b() { // from class: Q3.q
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10176F0(str, bVar, j8, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f9173n.close();
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: g0 */
    public AbstractC2157k mo10225g0(final AbstractC1129p abstractC1129p, final AbstractC1122i abstractC1122i) {
        AbstractC1604a.m7515c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", abstractC1129p.mo5033d(), abstractC1122i.mo5006n(), abstractC1129p.mo5031b());
        long jLongValue = ((Long) m10229o1(new b() { // from class: Q3.m
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10202n0(this.f9219a, abstractC1122i, abstractC1129p, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return AbstractC2157k.m10285a(jLongValue, abstractC1129p, abstractC1122i);
    }

    /* JADX INFO: renamed from: h1 */
    long m10226h1() {
        return m10197k1() * m10198l1();
    }

    /* JADX INFO: renamed from: i1 */
    SQLiteDatabase m10227i1() {
        final C2145W c2145w = this.f9173n;
        Objects.requireNonNull(c2145w);
        return (SQLiteDatabase) m10213w1(new d() { // from class: Q3.E
            @Override // p148Q3.C2136M.d
            /* JADX INFO: renamed from: a */
            public final Object mo10173a() {
                return c2145w.getWritableDatabase();
            }
        }, new b() { // from class: Q3.F
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10178J((Throwable) obj);
            }
        });
    }

    @Override // p148Q3.InterfaceC2149c
    /* JADX INFO: renamed from: k */
    public C1542a mo10228k() {
        final C1542a.a aVarM7237e = C1542a.m7237e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (C1542a) m10229o1(new b() { // from class: Q3.s
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10183S0(this.f9231a, str, map, aVarM7237e, (SQLiteDatabase) obj);
            }
        });
    }

    /* JADX INFO: renamed from: o1 */
    Object m10229o1(b bVar) {
        SQLiteDatabase sQLiteDatabaseM10227i1 = m10227i1();
        sQLiteDatabaseM10227i1.beginTransaction();
        try {
            Object objApply = bVar.apply(sQLiteDatabaseM10227i1);
            sQLiteDatabaseM10227i1.setTransactionSuccessful();
            return objApply;
        } finally {
            sQLiteDatabaseM10227i1.endTransaction();
        }
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: p0 */
    public Iterable mo10230p0(final AbstractC1129p abstractC1129p) {
        return (Iterable) m10229o1(new b() { // from class: Q3.L
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10201n(this.f9170a, abstractC1129p, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: s */
    public int mo10231s() {
        final long jMo10864a = this.f9174o.mo10864a() - this.f9176q.mo10252c();
        return ((Integer) m10229o1(new b() { // from class: Q3.I
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10179L0(this.f9165a, jMo10864a, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: u */
    public void mo10232u(Iterable iterable) {
        if (iterable.iterator().hasNext()) {
            m10227i1().compileStatement("DELETE FROM events WHERE _id in " + m10216y1(iterable)).execute();
        }
    }

    @Override // p148Q3.InterfaceC2150d
    /* JADX INFO: renamed from: z */
    public void mo10233z(final AbstractC1129p abstractC1129p, final long j8) {
        m10229o1(new b() { // from class: Q3.o
            @Override // p148Q3.C2136M.b
            public final Object apply(Object obj) {
                return C2136M.m10187Y(j8, abstractC1129p, (SQLiteDatabase) obj);
            }
        });
    }
}
