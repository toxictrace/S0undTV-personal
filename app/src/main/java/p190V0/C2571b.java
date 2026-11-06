package p190V0;

import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p095K4.AbstractC1451w;
import p095K4.AbstractC1453y;

/* JADX INFO: renamed from: V0.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C2571b {

    /* JADX INFO: renamed from: a */
    public final int f10923a;

    /* JADX INFO: renamed from: b */
    public final long f10924b;

    /* JADX INFO: renamed from: c */
    public final Uri f10925c;

    /* JADX INFO: renamed from: d */
    public final AbstractC1451w f10926d;

    /* JADX INFO: renamed from: e */
    public final AbstractC1451w f10927e;

    /* JADX INFO: renamed from: V0.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f10928a;

        /* JADX INFO: renamed from: b */
        public final String f10929b;

        /* JADX INFO: renamed from: c */
        public final b f10930c;

        public a(String str, String str2, b bVar) {
            this.f10928a = str;
            this.f10929b = str2;
            this.f10930c = bVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Objects.equals(this.f10928a, aVar.f10928a) && Objects.equals(this.f10929b, aVar.f10929b) && Objects.equals(this.f10930c, aVar.f10930c);
        }

        public int hashCode() {
            return Objects.hash(this.f10928a, this.f10929b, this.f10930c);
        }
    }

    /* JADX INFO: renamed from: V0.b$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final String f10931a;

        /* JADX INFO: renamed from: b */
        public final AbstractC1453y f10932b;

        /* JADX INFO: renamed from: c */
        public final AbstractC1453y f10933c;

        /* JADX INFO: renamed from: d */
        public final AbstractC1453y f10934d;

        public b(String str, Map map, Map map2, Map map3) {
            this.f10931a = str;
            this.f10932b = AbstractC1453y.m6749c(map);
            this.f10933c = AbstractC1453y.m6749c(map2);
            this.f10934d = AbstractC1453y.m6749c(map3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.f10931a, bVar.f10931a) && Objects.equals(this.f10932b, bVar.f10932b) && Objects.equals(this.f10933c, bVar.f10933c) && Objects.equals(this.f10934d, bVar.f10934d);
        }

        public int hashCode() {
            return Objects.hash(this.f10931a, this.f10932b, this.f10933c, this.f10934d);
        }
    }

    public C2571b(int i8, long j8, Uri uri, List list, List list2) {
        this.f10923a = i8;
        this.f10924b = j8;
        this.f10925c = uri;
        this.f10926d = AbstractC1451w.m6729x(list);
        this.f10927e = AbstractC1451w.m6729x(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2571b)) {
            return false;
        }
        C2571b c2571b = (C2571b) obj;
        return this.f10923a == c2571b.f10923a && this.f10924b == c2571b.f10924b && Objects.equals(this.f10925c, c2571b.f10925c) && Objects.equals(this.f10926d, c2571b.f10926d) && Objects.equals(this.f10927e, c2571b.f10927e);
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f10923a), Long.valueOf(this.f10924b), this.f10925c, this.f10926d, this.f10927e);
    }
}
