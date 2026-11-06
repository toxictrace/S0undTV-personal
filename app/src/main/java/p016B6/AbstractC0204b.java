package p016B6;

import com.google.gson.C5675j;
import p160R6.C2267A;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: B6.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0204b {

    /* JADX INFO: renamed from: a */
    public static final a f653a = new a(null);

    /* JADX INFO: renamed from: B6.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C5675j m753a(long j8, long j9, String str) {
            AbstractC6232n.m31003e(str, "nextCursor");
            C5675j c5675j = new C5675j();
            c5675j.m28316A("operationName", "VideoCommentsByOffsetOrCursor");
            C5675j c5675j2 = new C5675j();
            c5675j2.m28316A("videoID", String.valueOf(j8));
            if (j9 > -1) {
                c5675j2.m28323z("contentOffsetSeconds", Long.valueOf(j9));
            } else {
                c5675j2.m28316A("cursor", str);
            }
            C2267A c2267a = C2267A.f9604a;
            c5675j.m28322y("variables", c5675j2);
            C5675j c5675j3 = new C5675j();
            C5675j c5675j4 = new C5675j();
            c5675j4.m28323z("version", 1);
            c5675j4.m28316A("sha256Hash", "b70a3591ff0f4e0313d126c6a1502d79a1c02baebb288227c582044aa76adf6a");
            c5675j3.m28322y("persistedQuery", c5675j4);
            c5675j.m28322y("extensions", c5675j3);
            return c5675j;
        }

        private a() {
        }
    }
}
