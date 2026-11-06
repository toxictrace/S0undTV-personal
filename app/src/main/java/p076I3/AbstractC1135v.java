package p076I3;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p148Q3.InterfaceC2150d;

/* JADX INFO: renamed from: I3.v */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1135v implements Closeable {

    /* JADX INFO: renamed from: I3.v$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface a {
        /* JADX INFO: renamed from: a */
        a mo5039a(Context context);

        AbstractC1135v build();
    }

    AbstractC1135v() {
    }

    /* JADX INFO: renamed from: a */
    abstract InterfaceC2150d mo5042a();

    /* JADX INFO: renamed from: b */
    abstract C1134u mo5043b();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        mo5042a().close();
    }
}
