package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a */
    public AudioAttributes f17350a;

    /* JADX INFO: renamed from: b */
    public int f17351b = -1;

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f17350a.equals(((AudioAttributesImplApi21) obj).f17350a);
        }
        return false;
    }

    public int hashCode() {
        return this.f17350a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f17350a;
    }
}
