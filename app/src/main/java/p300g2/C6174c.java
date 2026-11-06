package p300g2;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: renamed from: g2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6174c {

    /* JADX INFO: renamed from: b */
    public static final String[] f27759b = m30817d();

    /* JADX INFO: renamed from: a */
    ContentValues f27760a;

    /* JADX INFO: renamed from: g2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        ContentValues f27761a = new ContentValues();

        /* JADX INFO: renamed from: A */
        public a m30823A(int i8) {
            this.f27761a.put("service_id", Integer.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: B */
        public a m30824B(String str) {
            this.f27761a.put("service_type", str);
            return this;
        }

        /* JADX INFO: renamed from: C */
        public a m30825C(boolean z8) {
            this.f27761a.put("system_approved", Integer.valueOf(z8 ? 1 : 0));
            return this;
        }

        /* JADX INFO: renamed from: D */
        public a m30826D(String str) {
            this.f27761a.put("system_channel_key", str);
            return this;
        }

        /* JADX INFO: renamed from: E */
        public a m30827E(boolean z8) {
            this.f27761a.put("transient", Integer.valueOf(z8 ? 1 : 0));
            return this;
        }

        /* JADX INFO: renamed from: F */
        public a m30828F(int i8) {
            this.f27761a.put("transport_stream_id", Integer.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: G */
        public a m30829G(String str) {
            this.f27761a.put("type", str);
            return this;
        }

        /* JADX INFO: renamed from: H */
        public a m30830H(String str) {
            this.f27761a.put("video_format", str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C6174c m30831a() {
            return new C6174c(this);
        }

        /* JADX INFO: renamed from: b */
        public a m30832b(int i8) {
            this.f27761a.put("app_link_color", Integer.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m30833c(Uri uri) {
            this.f27761a.put("app_link_icon_uri", uri == null ? null : uri.toString());
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m30834d(Intent intent) {
            return m30835e(Uri.parse(intent.toUri(1)));
        }

        /* JADX INFO: renamed from: e */
        public a m30835e(Uri uri) {
            this.f27761a.put("app_link_intent_uri", uri == null ? null : uri.toString());
            return this;
        }

        /* JADX INFO: renamed from: f */
        public a m30836f(Uri uri) {
            this.f27761a.put("app_link_poster_art_uri", uri == null ? null : uri.toString());
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m30837g(String str) {
            this.f27761a.put("app_link_text", str);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m30838h(boolean z8) {
            this.f27761a.put("browsable", Integer.valueOf(z8 ? 1 : 0));
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m30839i(int i8) {
            this.f27761a.put("configuration_display_order", Integer.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: j */
        public a m30840j(String str) {
            this.f27761a.put("description", str);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m30841k(String str) {
            this.f27761a.put("display_name", str);
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m30842l(String str) {
            this.f27761a.put("display_number", str);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m30843m(String str) {
            this.f27761a.put("global_content_id", str);
            return this;
        }

        /* JADX INFO: renamed from: n */
        a m30844n(long j8) {
            this.f27761a.put("_id", Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: o */
        public a m30845o(String str) {
            this.f27761a.put("input_id", str);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public a m30846p(byte[] bArr) {
            this.f27761a.put("internal_provider_data", bArr);
            return this;
        }

        /* JADX INFO: renamed from: q */
        public a m30847q(long j8) {
            this.f27761a.put("internal_provider_flag1", Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: r */
        public a m30848r(long j8) {
            this.f27761a.put("internal_provider_flag2", Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: s */
        public a m30849s(long j8) {
            this.f27761a.put("internal_provider_flag3", Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: t */
        public a m30850t(long j8) {
            this.f27761a.put("internal_provider_flag4", Long.valueOf(j8));
            return this;
        }

        /* JADX INFO: renamed from: u */
        public a m30851u(String str) {
            this.f27761a.put("internal_provider_id", str);
            return this;
        }

        /* JADX INFO: renamed from: v */
        public a m30852v(boolean z8) {
            this.f27761a.put("locked", Integer.valueOf(z8 ? 1 : 0));
            return this;
        }

        /* JADX INFO: renamed from: w */
        public a m30853w(String str) {
            this.f27761a.put("network_affiliation", str);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public a m30854x(int i8) {
            this.f27761a.put("original_network_id", Integer.valueOf(i8));
            return this;
        }

        /* JADX INFO: renamed from: y */
        a m30855y(String str) {
            this.f27761a.put("package_name", str);
            return this;
        }

        /* JADX INFO: renamed from: z */
        public a m30856z(boolean z8) {
            this.f27761a.put("searchable", Integer.valueOf(z8 ? 1 : 0));
            return this;
        }
    }

    C6174c(a aVar) {
        this.f27760a = aVar.f27761a;
    }

    /* JADX INFO: renamed from: a */
    public static C6174c m30816a(Cursor cursor) {
        int columnIndex;
        a aVar = new a();
        int columnIndex2 = cursor.getColumnIndex("_id");
        if (columnIndex2 >= 0 && !cursor.isNull(columnIndex2)) {
            aVar.m30844n(cursor.getLong(columnIndex2));
        }
        int columnIndex3 = cursor.getColumnIndex("description");
        if (columnIndex3 >= 0 && !cursor.isNull(columnIndex3)) {
            aVar.m30840j(cursor.getString(columnIndex3));
        }
        int columnIndex4 = cursor.getColumnIndex("display_name");
        if (columnIndex4 >= 0 && !cursor.isNull(columnIndex4)) {
            aVar.m30841k(cursor.getString(columnIndex4));
        }
        int columnIndex5 = cursor.getColumnIndex("display_number");
        if (columnIndex5 >= 0 && !cursor.isNull(columnIndex5)) {
            aVar.m30842l(cursor.getString(columnIndex5));
        }
        int columnIndex6 = cursor.getColumnIndex("input_id");
        if (columnIndex6 >= 0 && !cursor.isNull(columnIndex6)) {
            aVar.m30845o(cursor.getString(columnIndex6));
        }
        int columnIndex7 = cursor.getColumnIndex("internal_provider_data");
        if (columnIndex7 >= 0 && !cursor.isNull(columnIndex7)) {
            aVar.m30846p(cursor.getBlob(columnIndex7));
        }
        int columnIndex8 = cursor.getColumnIndex("network_affiliation");
        if (columnIndex8 >= 0 && !cursor.isNull(columnIndex8)) {
            aVar.m30853w(cursor.getString(columnIndex8));
        }
        int columnIndex9 = cursor.getColumnIndex("original_network_id");
        if (columnIndex9 >= 0 && !cursor.isNull(columnIndex9)) {
            aVar.m30854x(cursor.getInt(columnIndex9));
        }
        int columnIndex10 = cursor.getColumnIndex("package_name");
        if (columnIndex10 >= 0 && !cursor.isNull(columnIndex10)) {
            aVar.m30855y(cursor.getString(columnIndex10));
        }
        int columnIndex11 = cursor.getColumnIndex("searchable");
        if (columnIndex11 >= 0 && !cursor.isNull(columnIndex11)) {
            aVar.m30856z(cursor.getInt(columnIndex11) == 1);
        }
        int columnIndex12 = cursor.getColumnIndex("service_id");
        if (columnIndex12 >= 0 && !cursor.isNull(columnIndex12)) {
            aVar.m30823A(cursor.getInt(columnIndex12));
        }
        int columnIndex13 = cursor.getColumnIndex("service_type");
        if (columnIndex13 >= 0 && !cursor.isNull(columnIndex13)) {
            aVar.m30824B(cursor.getString(columnIndex13));
        }
        int columnIndex14 = cursor.getColumnIndex("transport_stream_id");
        if (columnIndex14 >= 0 && !cursor.isNull(columnIndex14)) {
            aVar.m30828F(cursor.getInt(columnIndex14));
        }
        int columnIndex15 = cursor.getColumnIndex("type");
        if (columnIndex15 >= 0 && !cursor.isNull(columnIndex15)) {
            aVar.m30829G(cursor.getString(columnIndex15));
        }
        int columnIndex16 = cursor.getColumnIndex("video_format");
        if (columnIndex16 >= 0 && !cursor.isNull(columnIndex16)) {
            aVar.m30830H(cursor.getString(columnIndex16));
        }
        int columnIndex17 = cursor.getColumnIndex("browsable");
        if (columnIndex17 >= 0 && !cursor.isNull(columnIndex17)) {
            aVar.m30838h(cursor.getInt(columnIndex17) == 1);
        }
        int columnIndex18 = cursor.getColumnIndex("locked");
        if (columnIndex18 >= 0 && !cursor.isNull(columnIndex18)) {
            aVar.m30852v(cursor.getInt(columnIndex18) == 1);
        }
        int i8 = Build.VERSION.SDK_INT;
        int columnIndex19 = cursor.getColumnIndex("app_link_color");
        if (columnIndex19 >= 0 && !cursor.isNull(columnIndex19)) {
            aVar.m30832b(cursor.getInt(columnIndex19));
        }
        int columnIndex20 = cursor.getColumnIndex("app_link_icon_uri");
        if (columnIndex20 >= 0 && !cursor.isNull(columnIndex20)) {
            aVar.m30833c(Uri.parse(cursor.getString(columnIndex20)));
        }
        int columnIndex21 = cursor.getColumnIndex("app_link_intent_uri");
        if (columnIndex21 >= 0 && !cursor.isNull(columnIndex21)) {
            aVar.m30835e(Uri.parse(cursor.getString(columnIndex21)));
        }
        int columnIndex22 = cursor.getColumnIndex("app_link_poster_art_uri");
        if (columnIndex22 >= 0 && !cursor.isNull(columnIndex22)) {
            aVar.m30836f(Uri.parse(cursor.getString(columnIndex22)));
        }
        int columnIndex23 = cursor.getColumnIndex("app_link_text");
        if (columnIndex23 >= 0 && !cursor.isNull(columnIndex23)) {
            aVar.m30837g(cursor.getString(columnIndex23));
        }
        int columnIndex24 = cursor.getColumnIndex("internal_provider_flag1");
        if (columnIndex24 >= 0 && !cursor.isNull(columnIndex24)) {
            aVar.m30847q(cursor.getLong(columnIndex24));
        }
        int columnIndex25 = cursor.getColumnIndex("internal_provider_flag2");
        if (columnIndex25 >= 0 && !cursor.isNull(columnIndex25)) {
            aVar.m30848r(cursor.getLong(columnIndex25));
        }
        int columnIndex26 = cursor.getColumnIndex("internal_provider_flag3");
        if (columnIndex26 >= 0 && !cursor.isNull(columnIndex26)) {
            aVar.m30849s(cursor.getLong(columnIndex26));
        }
        int columnIndex27 = cursor.getColumnIndex("internal_provider_flag4");
        if (columnIndex27 >= 0 && !cursor.isNull(columnIndex27)) {
            aVar.m30850t(cursor.getLong(columnIndex27));
        }
        if (i8 >= 26) {
            int columnIndex28 = cursor.getColumnIndex("internal_provider_id");
            if (columnIndex28 >= 0 && !cursor.isNull(columnIndex28)) {
                aVar.m30851u(cursor.getString(columnIndex28));
            }
            int columnIndex29 = cursor.getColumnIndex("transient");
            if (columnIndex29 >= 0 && !cursor.isNull(columnIndex29)) {
                aVar.m30827E(cursor.getInt(columnIndex29) == 1);
            }
            int columnIndex30 = cursor.getColumnIndex("system_approved");
            if (columnIndex30 >= 0 && !cursor.isNull(columnIndex30)) {
                aVar.m30825C(cursor.getInt(columnIndex30) == 1);
            }
            int columnIndex31 = cursor.getColumnIndex("configuration_display_order");
            if (columnIndex31 >= 0 && !cursor.isNull(columnIndex31)) {
                aVar.m30839i(cursor.getInt(columnIndex31));
            }
            int columnIndex32 = cursor.getColumnIndex("system_channel_key");
            if (columnIndex32 >= 0 && !cursor.isNull(columnIndex32)) {
                aVar.m30826D(cursor.getString(columnIndex32));
            }
        }
        if (i8 >= 30 && (columnIndex = cursor.getColumnIndex("global_content_id")) >= 0 && !cursor.isNull(columnIndex)) {
            aVar.m30843m(cursor.getString(columnIndex));
        }
        return aVar.m30831a();
    }

    /* JADX INFO: renamed from: d */
    private static String[] m30817d() {
        String[] strArr = {"_id", "description", "display_name", "display_number", "input_id", "internal_provider_data", "network_affiliation", "original_network_id", "package_name", "searchable", "service_id", "service_type", "transport_stream_id", "type", "video_format", "browsable", "locked"};
        String[] strArr2 = {"app_link_color", "app_link_icon_uri", "app_link_intent_uri", "app_link_poster_art_uri", "app_link_text", "internal_provider_flag1", "internal_provider_flag2", "internal_provider_flag3", "internal_provider_flag4"};
        String[] strArr3 = {"internal_provider_id", "transient", "system_approved", "configuration_display_order", "system_channel_key"};
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            return (String[]) AbstractC6176e.m30858a(strArr, strArr2, strArr3, new String[]{"global_content_id"});
        }
        return i8 >= 26 ? (String[]) AbstractC6176e.m30858a(strArr, strArr2, strArr3) : (String[]) AbstractC6176e.m30858a(strArr, strArr2);
    }

    /* JADX INFO: renamed from: b */
    public String m30818b() {
        return this.f27760a.getAsString("display_name");
    }

    /* JADX INFO: renamed from: c */
    public long m30819c() {
        Long asLong = this.f27760a.getAsLong("_id");
        if (asLong == null) {
            return -1L;
        }
        return asLong.longValue();
    }

    /* JADX INFO: renamed from: e */
    public boolean m30820e() {
        Integer asInteger = this.f27760a.getAsInteger("browsable");
        return asInteger != null && asInteger.intValue() == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C6174c) {
            return this.f27760a.equals(((C6174c) obj).f27760a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public ContentValues m30821f() {
        return m30822g(false);
    }

    /* JADX INFO: renamed from: g */
    public ContentValues m30822g(boolean z8) {
        ContentValues contentValues = new ContentValues(this.f27760a);
        int i8 = Build.VERSION.SDK_INT;
        if (i8 < 26) {
            contentValues.remove("internal_provider_id");
            contentValues.remove("transient");
            contentValues.remove("configuration_display_order");
            contentValues.remove("system_channel_key");
        }
        if (i8 < 30) {
            contentValues.remove("global_content_id");
        }
        if (!z8) {
            contentValues.remove("browsable");
            contentValues.remove("locked");
        }
        if (i8 >= 26 && z8) {
            return contentValues;
        }
        contentValues.remove("system_approved");
        return contentValues;
    }

    public int hashCode() {
        return this.f27760a.hashCode();
    }

    public String toString() {
        return "Channel{" + this.f27760a.toString() + "}";
    }
}
