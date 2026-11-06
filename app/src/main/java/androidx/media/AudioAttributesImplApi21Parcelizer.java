package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC4184a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(AbstractC4184a abstractC4184a) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f17350a = (AudioAttributes) abstractC4184a.m21976r(audioAttributesImplApi21.f17350a, 1);
        audioAttributesImplApi21.f17351b = abstractC4184a.m21974p(audioAttributesImplApi21.f17351b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, AbstractC4184a abstractC4184a) {
        abstractC4184a.m21982x(false, false);
        abstractC4184a.m21956H(audioAttributesImplApi21.f17350a, 1);
        abstractC4184a.m21954F(audioAttributesImplApi21.f17351b, 2);
    }
}
