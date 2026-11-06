package com.bumptech.glide;

import android.support.v4.media.session.AbstractC3307b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bumptech.glide.g */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4423g {

    /* JADX INFO: renamed from: a */
    private final Map f20586a;

    /* JADX INFO: renamed from: com.bumptech.glide.g$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final Map f20587a = new HashMap();

        a() {
        }

        /* JADX INFO: renamed from: b */
        C4423g m23203b() {
            return new C4423g(this);
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.g$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    interface b {
    }

    C4423g(a aVar) {
        this.f20586a = Collections.unmodifiableMap(new HashMap(aVar.f20587a));
    }

    /* JADX INFO: renamed from: a */
    b m23200a(Class cls) {
        AbstractC3307b.m14783a(this.f20586a.get(cls));
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m23201b(Class cls) {
        return this.f20586a.containsKey(cls);
    }
}
