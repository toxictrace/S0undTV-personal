package com.google.android.gms.internal.measurement;

import org.joda.time.DateTimeConstants;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.V5 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC4696V5 {
    /* JADX INFO: renamed from: a */
    static String m24046a(AbstractC4563G4 abstractC4563G4) {
        StringBuilder sb = new StringBuilder(abstractC4563G4.mo23557e());
        for (int i8 = 0; i8 < abstractC4563G4.mo23557e(); i8++) {
            byte bMo23555b = abstractC4563G4.mo23555b(i8);
            if (bMo23555b == 34) {
                sb.append("\\\"");
            } else if (bMo23555b == 39) {
                sb.append("\\'");
            } else if (bMo23555b != 92) {
                switch (bMo23555b) {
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
                        if (bMo23555b < 32 || bMo23555b > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo23555b >>> 6) & 3) + 48));
                            sb.append((char) (((bMo23555b >>> 3) & 7) + 48));
                            sb.append((char) ((bMo23555b & 7) + 48));
                        } else {
                            sb.append((char) bMo23555b);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
