package androidx.media;

import androidx.versionedparcelable.AbstractC4184a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC4184a abstractC4184a) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f17349a = (AudioAttributesImpl) abstractC4184a.m21980v(audioAttributesCompat.f17349a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC4184a abstractC4184a) {
        abstractC4184a.m21982x(false, false);
        abstractC4184a.m21961M(audioAttributesCompat.f17349a, 1);
    }
}
