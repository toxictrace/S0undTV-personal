package androidx.media;

import androidx.versionedparcelable.AbstractC4184a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(AbstractC4184a abstractC4184a) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f17352a = abstractC4184a.m21974p(audioAttributesImplBase.f17352a, 1);
        audioAttributesImplBase.f17353b = abstractC4184a.m21974p(audioAttributesImplBase.f17353b, 2);
        audioAttributesImplBase.f17354c = abstractC4184a.m21974p(audioAttributesImplBase.f17354c, 3);
        audioAttributesImplBase.f17355d = abstractC4184a.m21974p(audioAttributesImplBase.f17355d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, AbstractC4184a abstractC4184a) {
        abstractC4184a.m21982x(false, false);
        abstractC4184a.m21954F(audioAttributesImplBase.f17352a, 1);
        abstractC4184a.m21954F(audioAttributesImplBase.f17353b, 2);
        abstractC4184a.m21954F(audioAttributesImplBase.f17354c, 3);
        abstractC4184a.m21954F(audioAttributesImplBase.f17355d, 4);
    }
}
