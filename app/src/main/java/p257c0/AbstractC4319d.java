package p257c0;

import androidx.datastore.preferences.protobuf.C3547v;
import java.io.InputStream;
import p216Y.C2908d;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: c0.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4319d {

    /* JADX INFO: renamed from: a */
    public static final a f20177a = new a(null);

    /* JADX INFO: renamed from: c0.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C4321f m22652a(InputStream inputStream) throws C2908d {
            AbstractC6232n.m31003e(inputStream, "input");
            try {
                C4321f c4321fM22659V = C4321f.m22659V(inputStream);
                AbstractC6232n.m31002d(c4321fM22659V, "{\n                Prefer…From(input)\n            }");
                return c4321fM22659V;
            } catch (C3547v e9) {
                throw new C2908d("Unable to parse preferences proto.", e9);
            }
        }

        private a() {
        }
    }
}
