package androidx.media;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public int f17352a = 0;

    /* JADX INFO: renamed from: b */
    public int f17353b = 0;

    /* JADX INFO: renamed from: c */
    public int f17354c = 0;

    /* JADX INFO: renamed from: d */
    public int f17355d = -1;

    /* JADX INFO: renamed from: a */
    public int m19074a() {
        return this.f17353b;
    }

    /* JADX INFO: renamed from: b */
    public int m19075b() {
        int i8 = this.f17354c;
        int iM19076c = m19076c();
        if (iM19076c == 6) {
            i8 |= 4;
        } else if (iM19076c == 7) {
            i8 |= 1;
        }
        return i8 & 273;
    }

    /* JADX INFO: renamed from: c */
    public int m19076c() {
        int i8 = this.f17355d;
        return i8 != -1 ? i8 : AudioAttributesCompat.m19072a(false, this.f17354c, this.f17352a);
    }

    /* JADX INFO: renamed from: d */
    public int m19077d() {
        return this.f17352a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f17353b == audioAttributesImplBase.m19074a() && this.f17354c == audioAttributesImplBase.m19075b() && this.f17352a == audioAttributesImplBase.m19077d() && this.f17355d == audioAttributesImplBase.f17355d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17353b), Integer.valueOf(this.f17354c), Integer.valueOf(this.f17352a), Integer.valueOf(this.f17355d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f17355d != -1) {
            sb.append(" stream=");
            sb.append(this.f17355d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.m19073b(this.f17352a));
        sb.append(" content=");
        sb.append(this.f17353b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f17354c).toUpperCase());
        return sb.toString();
    }
}
