package androidx.datastore.preferences.protobuf;

import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3521d0 {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3524f f15198a;

        a(AbstractC3524f abstractC3524f) {
            this.f15198a = abstractC3524f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3521d0.b
        /* JADX INFO: renamed from: a */
        public byte mo16290a(int i8) {
            return this.f15198a.mo16304d(i8);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3521d0.b
        public int size() {
            return this.f15198a.size();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    private interface b {
        /* JADX INFO: renamed from: a */
        byte mo16290a(int i8);

        int size();
    }

    /* JADX INFO: renamed from: a */
    static String m16287a(AbstractC3524f abstractC3524f) {
        return m16288b(new a(abstractC3524f));
    }

    /* JADX INFO: renamed from: b */
    static String m16288b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i8 = 0; i8 < bVar.size(); i8++) {
            byte bMo16290a = bVar.mo16290a(i8);
            if (bMo16290a == 34) {
                sb.append("\\\"");
            } else if (bMo16290a == 39) {
                sb.append("\\'");
            } else if (bMo16290a != 92) {
                switch (bMo16290a) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case DateTimeConstants.SEPTEMBER /* 9 */:
                        sb.append("\\t");
                        break;
                    case DateTimeConstants.OCTOBER /* 10 */:
                        sb.append("\\n");
                        break;
                    case DateTimeConstants.NOVEMBER /* 11 */:
                        sb.append("\\v");
                        break;
                    case DateTimeConstants.DECEMBER /* 12 */:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo16290a < 32 || bMo16290a > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo16290a >>> 6) & 3) + 48));
                            sb.append((char) (((bMo16290a >>> 3) & 7) + 48));
                            sb.append((char) ((bMo16290a & 7) + 48));
                        } else {
                            sb.append((char) bMo16290a);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: c */
    static String m16289c(String str) {
        return m16287a(AbstractC3524f.m16301n(str));
    }
}
