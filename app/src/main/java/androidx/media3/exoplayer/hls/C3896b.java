package androidx.media3.exoplayer.hls;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;
import p086J4.AbstractC1315o;

/* JADX INFO: renamed from: androidx.media3.exoplayer.hls.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
final class C3896b {

    /* JADX INFO: renamed from: a */
    private final LinkedHashMap f17781a;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.hls.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends LinkedHashMap {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ int f17782n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i8, float f9, boolean z8, int i9) {
            super(i8, f9, z8);
            this.f17782n = i9;
        }

        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f17782n;
        }
    }

    public C3896b(int i8) {
        this.f17781a = new a(i8 + 1, 1.0f, false, i8);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m19558a(Uri uri) {
        if (uri == null) {
            return null;
        }
        return (byte[]) this.f17781a.get(uri);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m19559b(Uri uri, byte[] bArr) {
        return (byte[]) this.f17781a.put((Uri) AbstractC1315o.m5662p(uri), (byte[]) AbstractC1315o.m5662p(bArr));
    }

    /* JADX INFO: renamed from: c */
    public byte[] m19560c(Uri uri) {
        return (byte[]) this.f17781a.remove(AbstractC1315o.m5662p(uri));
    }
}
