package com.bumptech.glide.load.data;

import java.util.HashMap;
import java.util.Map;
import p366n3.AbstractC6725k;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.f */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4440f {

    /* JADX INFO: renamed from: b */
    private static final InterfaceC4439e.a f20680b = new a();

    /* JADX INFO: renamed from: a */
    private final Map f20681a = new HashMap();

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.f$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements InterfaceC4439e.a {
        a() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: a */
        public Class mo22290a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e.a
        /* JADX INFO: renamed from: b */
        public InterfaceC4439e mo22291b(Object obj) {
            return new b(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized InterfaceC4439e m23283a(Object obj) {
        InterfaceC4439e.a aVar;
        try {
            AbstractC6725k.m32302e(obj);
            aVar = (InterfaceC4439e.a) this.f20681a.get(obj.getClass());
            if (aVar == null) {
                for (InterfaceC4439e.a aVar2 : this.f20681a.values()) {
                    if (aVar2.mo22290a().isAssignableFrom(obj.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f20680b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return aVar.mo22291b(obj);
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m23284b(InterfaceC4439e.a aVar) {
        this.f20681a.put(aVar.mo22290a(), aVar);
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.f$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private static final class b implements InterfaceC4439e {

        /* JADX INFO: renamed from: a */
        private final Object f20682a;

        b(Object obj) {
            this.f20682a = obj;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e
        /* JADX INFO: renamed from: a */
        public Object mo22287a() {
            return this.f20682a;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4439e
        /* JADX INFO: renamed from: b */
        public void mo22288b() {
        }
    }
}
