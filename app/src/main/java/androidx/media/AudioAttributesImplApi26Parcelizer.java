package androidx.media;

import android.media.AudioAttributes;
import androidx.versionedparcelable.AbstractC4184a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(AbstractC4184a abstractC4184a) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.f17350a = (AudioAttributes) abstractC4184a.m21976r(audioAttributesImplApi26.f17350a, 1);
        audioAttributesImplApi26.f17351b = abstractC4184a.m21974p(audioAttributesImplApi26.f17351b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, AbstractC4184a abstractC4184a) {
        abstractC4184a.m21982x(false, false);
        abstractC4184a.m21956H(audioAttributesImplApi26.f17350a, 1);
        abstractC4184a.m21954F(audioAttributesImplApi26.f17351b, 2);
    }
}
