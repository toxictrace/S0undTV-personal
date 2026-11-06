package p148Q3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: Q3.W */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C2145W extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: p */
    private static final String f9185p = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";

    /* JADX INFO: renamed from: q */
    static int f9186q = 7;

    /* JADX INFO: renamed from: r */
    private static final a f9187r;

    /* JADX INFO: renamed from: s */
    private static final a f9188s;

    /* JADX INFO: renamed from: t */
    private static final a f9189t;

    /* JADX INFO: renamed from: u */
    private static final a f9190u;

    /* JADX INFO: renamed from: v */
    private static final a f9191v;

    /* JADX INFO: renamed from: w */
    private static final a f9192w;

    /* JADX INFO: renamed from: x */
    private static final a f9193x;

    /* JADX INFO: renamed from: y */
    private static final List f9194y;

    /* JADX INFO: renamed from: n */
    private final int f9195n;

    /* JADX INFO: renamed from: o */
    private boolean f9196o;

    /* JADX INFO: renamed from: Q3.W$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo10237a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: Q3.O
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                C2145W.m10240a(sQLiteDatabase);
            }
        };
        f9187r = aVar;
        a aVar2 = new a() { // from class: Q3.P
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                C2145W.m10245n(sQLiteDatabase);
            }
        };
        f9188s = aVar2;
        a aVar3 = new a() { // from class: Q3.Q
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f9189t = aVar3;
        a aVar4 = new a() { // from class: Q3.S
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                C2145W.m10246r(sQLiteDatabase);
            }
        };
        f9190u = aVar4;
        a aVar5 = new a() { // from class: Q3.T
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                C2145W.m10243k(sQLiteDatabase);
            }
        };
        f9191v = aVar5;
        a aVar6 = new a() { // from class: Q3.U
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f9192w = aVar6;
        a aVar7 = new a() { // from class: Q3.V
            @Override // p148Q3.C2145W.a
            /* JADX INFO: renamed from: a */
            public final void mo10237a(SQLiteDatabase sQLiteDatabase) {
                C2145W.m10241b(sQLiteDatabase);
            }
        };
        f9193x = aVar7;
        f9194y = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    C2145W(Context context, String str, int i8) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i8);
        this.f9196o = false;
        this.f9195n = i8;
    }

    /* JADX INFO: renamed from: J */
    private void m10238J(SQLiteDatabase sQLiteDatabase, int i8) {
        m10247v(sQLiteDatabase);
        m10239O(sQLiteDatabase, 0, i8);
    }

    /* JADX INFO: renamed from: O */
    private void m10239O(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        List list = f9194y;
        if (i9 <= list.size()) {
            while (i8 < i9) {
                ((a) f9194y.get(i8)).mo10237a(sQLiteDatabase);
                i8++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i8 + " to " + i9 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m10240a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m10241b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m10243k(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f9185p);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m10245n(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m10246r(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    /* JADX INFO: renamed from: v */
    private void m10247v(SQLiteDatabase sQLiteDatabase) {
        if (this.f9196o) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f9196o = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        m10238J(sQLiteDatabase, this.f9195n);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        m10238J(sQLiteDatabase, i9);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        m10247v(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        m10247v(sQLiteDatabase);
        m10239O(sQLiteDatabase, i8, i9);
    }
}
