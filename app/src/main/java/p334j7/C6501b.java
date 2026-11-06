package p334j7;

import java.util.Random;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: j7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6501b extends AbstractC6500a {

    /* JADX INFO: renamed from: p */
    private final a f28680p = new a();

    /* JADX INFO: renamed from: j7.b$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // p334j7.AbstractC6500a
    /* JADX INFO: renamed from: f */
    public Random mo31842f() {
        Object obj = this.f28680p.get();
        AbstractC6232n.m31002d(obj, "get(...)");
        return (Random) obj;
    }
}
