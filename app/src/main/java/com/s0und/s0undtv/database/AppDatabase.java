package com.s0und.s0undtv.database;

import android.content.Context;
import p115M6.AbstractC1642e;
import p155R1.AbstractC2246y;
import p155R1.C2239r;
import p182U1.AbstractC2527b;
import p237a2.InterfaceC3145d;
import p469y6.InterfaceC7924a;
import p469y6.InterfaceC7934k;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AppDatabase extends AbstractC2246y {

    /* JADX INFO: renamed from: q */
    private static AppDatabase f25373q;

    /* JADX INFO: renamed from: r */
    static final AbstractC2527b f25374r = new C5772a(1, 2);

    /* JADX INFO: renamed from: s */
    static final AbstractC2527b f25375s = new C5773b(2, 3);

    /* JADX INFO: renamed from: t */
    static final AbstractC2527b f25376t = new C5774c(3, 4);

    /* JADX INFO: renamed from: com.s0und.s0undtv.database.AppDatabase$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5772a extends AbstractC2527b {
        C5772a(int i8, int i9) {
            super(i8, i9);
        }

        @Override // p182U1.AbstractC2527b
        /* JADX INFO: renamed from: b */
        public void mo12047b(InterfaceC3145d interfaceC3145d) {
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN last_access TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN published_date TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN video_thumbnail TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN logo_image TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN vod_legth INTEGER NOT NULL DEFAULT 0;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN channel_name TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN category_name TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN title TEXT;");
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN channel_id INTEGER NOT NULL DEFAULT 0;");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.database.AppDatabase$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5773b extends AbstractC2527b {
        C5773b(int i8, int i9) {
            super(i8, i9);
        }

        @Override // p182U1.AbstractC2527b
        /* JADX INFO: renamed from: b */
        public void mo12047b(InterfaceC3145d interfaceC3145d) {
            interfaceC3145d.mo12225B("ALTER TABLE vod_info ADD COLUMN channel_name_english TEXT;");
        }
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.database.AppDatabase$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5774c extends AbstractC2527b {
        C5774c(int i8, int i9) {
            super(i8, i9);
        }

        @Override // p182U1.AbstractC2527b
        /* JADX INFO: renamed from: b */
        public void mo12047b(InterfaceC3145d interfaceC3145d) {
            interfaceC3145d.mo12225B("ALTER TABLE favorite_info ADD COLUMN favorite_type TEXT NOT NULL DEFAULT 'CHANNEL';");
        }
    }

    /* JADX INFO: renamed from: c0 */
    public static AppDatabase m28918c0(Context context) {
        if (f25373q == null) {
            try {
                f25373q = (AppDatabase) C2239r.m10534a(context.getApplicationContext(), AppDatabase.class, "database").m10599b(f25374r, f25375s, f25376t).m10601d();
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
            }
        }
        return f25373q;
    }

    /* JADX INFO: renamed from: a0 */
    public abstract InterfaceC7924a mo28919a0();

    /* JADX INFO: renamed from: b0 */
    public abstract InterfaceC7934k mo28920b0();
}
