package p321i3;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: i3.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C6346b {

    /* JADX INFO: renamed from: a */
    private final List f28190a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public synchronized void m31350a(ImageHeaderParser imageHeaderParser) {
        this.f28190a.add(imageHeaderParser);
    }

    /* JADX INFO: renamed from: b */
    public synchronized List m31351b() {
        return this.f28190a;
    }
}
