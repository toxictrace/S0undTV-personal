package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.AbstractC4758d0;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h2 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C5217h2 extends AbstractC4758d0 {

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C5225i2 f22445n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5217h2(C5225i2 c5225i2, Context context, String str) {
        super(context, "google_app_measurement_local.db", null, 1);
        Objects.requireNonNull(c5225i2);
        this.f22445n = c5225i2;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e9) {
            throw e9;
        } catch (SQLiteException unused) {
            C5140X2 c5140x2 = this.f22445n.f21719a;
            c5140x2.mo25154a().m25587o().m25570a("Opening the local database failed, dropping and recreating it");
            c5140x2.m25422w();
            if (!c5140x2.mo25157e().getDatabasePath("google_app_measurement_local.db").delete()) {
                c5140x2.mo25154a().m25587o().m25571b("Failed to delete corrupted local db file", "google_app_measurement_local.db");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e10) {
                this.f22445n.f21719a.mo25154a().m25587o().m25571b("Failed to open local database. Events will bypass local storage", e10);
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC5326v.m25839b(this.f22445n.f21719a.mo25154a(), sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) throws Throwable {
        AbstractC5326v.m25838a(this.f22445n.f21719a.mo25154a(), sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", C5225i2.f22472e);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
    }
}
