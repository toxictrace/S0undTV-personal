package p443v7;

import p295f7.InterfaceC6127p;

/* JADX INFO: renamed from: v7.b */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7631b {

    /* JADX INFO: renamed from: a */
    private static final C7615E f32868a = new C7615E("CLOSED");

    /* JADX INFO: renamed from: b */
    public static final AbstractC7632c m35227b(AbstractC7632c abstractC7632c) {
        while (true) {
            Object objM35232g = abstractC7632c.m35232g();
            if (objM35232g == f32868a) {
                return abstractC7632c;
            }
            AbstractC7632c abstractC7632c2 = (AbstractC7632c) objM35232g;
            if (abstractC7632c2 != null) {
                abstractC7632c = abstractC7632c2;
            } else if (abstractC7632c.m35239m()) {
                return abstractC7632c;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Object m35228c(AbstractC7612B abstractC7612B, long j8, InterfaceC6127p interfaceC6127p) {
        while (true) {
            if (abstractC7612B.f32847c >= j8 && !abstractC7612B.mo35175k()) {
                return AbstractC7613C.m35179a(abstractC7612B);
            }
            Object objM35232g = abstractC7612B.m35232g();
            if (objM35232g == f32868a) {
                return AbstractC7613C.m35179a(f32868a);
            }
            AbstractC7612B abstractC7612B2 = (AbstractC7612B) ((AbstractC7632c) objM35232g);
            if (abstractC7612B2 == null) {
                abstractC7612B2 = (AbstractC7612B) interfaceC6127p.invoke(Long.valueOf(abstractC7612B.f32847c + 1), abstractC7612B);
                if (abstractC7612B.m35241o(abstractC7612B2)) {
                    if (abstractC7612B.mo35175k()) {
                        abstractC7612B.m35240n();
                    }
                }
            }
            abstractC7612B = abstractC7612B2;
        }
    }
}
