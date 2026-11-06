package p091K0;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p463y0.AbstractC7846D;
import p463y0.C7845C;
import p463y0.C7847E;
import p463y0.C7889x;

/* JADX INFO: renamed from: K0.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C1380k implements C7847E.a {

    /* JADX INFO: renamed from: a */
    public final String f5708a;

    /* JADX INFO: renamed from: b */
    public final String f5709b;

    /* JADX INFO: renamed from: c */
    public final List f5710c;

    /* JADX INFO: renamed from: K0.k$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f5711a;

        /* JADX INFO: renamed from: b */
        public final int f5712b;

        /* JADX INFO: renamed from: c */
        public final String f5713c;

        /* JADX INFO: renamed from: d */
        public final String f5714d;

        /* JADX INFO: renamed from: e */
        public final String f5715e;

        /* JADX INFO: renamed from: f */
        public final String f5716f;

        public a(int i8, int i9, String str, String str2, String str3, String str4) {
            this.f5711a = i8;
            this.f5712b = i9;
            this.f5713c = str;
            this.f5714d = str2;
            this.f5715e = str3;
            this.f5716f = str4;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f5711a == aVar.f5711a && this.f5712b == aVar.f5712b && TextUtils.equals(this.f5713c, aVar.f5713c) && TextUtils.equals(this.f5714d, aVar.f5714d) && TextUtils.equals(this.f5715e, aVar.f5715e) && TextUtils.equals(this.f5716f, aVar.f5716f)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i8 = ((this.f5711a * 31) + this.f5712b) * 31;
            String str = this.f5713c;
            int iHashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f5714d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f5715e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f5716f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }
    }

    public C1380k(String str, String str2, List list) {
        this.f5708a = str;
        this.f5709b = str2;
        this.f5710c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: a */
    public /* synthetic */ C7889x mo863a() {
        return AbstractC7846D.m36737b(this);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo864b(C7845C.b bVar) {
        AbstractC7846D.m36738c(this, bVar);
    }

    @Override // p463y0.C7847E.a
    /* JADX INFO: renamed from: c */
    public /* synthetic */ byte[] mo865c() {
        return AbstractC7846D.m36736a(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1380k.class == obj.getClass()) {
            C1380k c1380k = (C1380k) obj;
            if (TextUtils.equals(this.f5708a, c1380k.f5708a) && TextUtils.equals(this.f5709b, c1380k.f5709b) && this.f5710c.equals(c1380k.f5710c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f5708a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f5709b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.f5710c.hashCode();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("HlsTrackMetadataEntry");
        if (this.f5708a != null) {
            str = " [" + this.f5708a + ", " + this.f5709b + "]";
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }
}
