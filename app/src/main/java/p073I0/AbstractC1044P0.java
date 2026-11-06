package p073I0;

import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import p010B0.AbstractC0144e0;
import p010B0.AbstractC0172u;
import p095K4.AbstractC1451w;

/* JADX INFO: renamed from: I0.P0 */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1044P0 {

    /* JADX INFO: renamed from: a */
    private static final AbstractC1451w f4191a = AbstractC1451w.m6716C(12);

    /* JADX INFO: renamed from: a */
    private static AbstractC1451w m4707a() {
        return f4191a;
    }

    /* JADX INFO: renamed from: b */
    private static AbstractC1451w m4708b(AudioDeviceInfo audioDeviceInfo) {
        int speakerLayoutChannelMask;
        if (Build.VERSION.SDK_INT >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
            return AbstractC1451w.m6716C(Integer.valueOf(speakerLayoutChannelMask));
        }
        AbstractC0172u.m613h("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
        return f4191a;
    }

    /* JADX INFO: renamed from: c */
    private static AbstractC1451w m4709c(AudioDeviceInfo audioDeviceInfo) {
        AbstractC1451w abstractC1451wM4712f = m4712f(audioDeviceInfo);
        if (!abstractC1451wM4712f.isEmpty()) {
            return abstractC1451wM4712f;
        }
        AbstractC1451w abstractC1451wM4836c = AbstractC1092s.m4836c(audioDeviceInfo.getAudioDescriptors());
        return !abstractC1451wM4836c.isEmpty() ? abstractC1451wM4836c : f4191a;
    }

    /* JADX INFO: renamed from: d */
    private static AbstractC1451w m4710d(AudioDeviceInfo audioDeviceInfo) {
        AbstractC1451w abstractC1451wM4712f = m4712f(audioDeviceInfo);
        if (!abstractC1451wM4712f.isEmpty()) {
            return abstractC1451wM4712f;
        }
        List audioDescriptors = audioDeviceInfo.getAudioDescriptors();
        if (Build.VERSION.SDK_INT >= 34) {
            AbstractC1451w abstractC1451wM4835b = AbstractC1092s.m4835b(audioDescriptors);
            if (!abstractC1451wM4835b.isEmpty()) {
                return abstractC1451wM4835b;
            }
        }
        AbstractC1451w abstractC1451wM4836c = AbstractC1092s.m4836c(audioDescriptors);
        return !abstractC1451wM4836c.isEmpty() ? abstractC1451wM4836c : f4191a;
    }

    /* JADX INFO: renamed from: e */
    private static AbstractC1451w m4711e(AudioDeviceInfo audioDeviceInfo) {
        AbstractC1451w abstractC1451wM4712f = m4712f(audioDeviceInfo);
        return !abstractC1451wM4712f.isEmpty() ? abstractC1451wM4712f : f4191a;
    }

    /* JADX INFO: renamed from: f */
    private static AbstractC1451w m4712f(AudioDeviceInfo audioDeviceInfo) {
        List audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator.comparing(new C1090r()).reversed());
        Iterator it = audioProfiles.iterator();
        while (it.hasNext()) {
            AudioProfile audioProfileM4771a = AbstractC1056a.m4771a(it.next());
            if (audioProfileM4771a.getEncapsulationType() != 1 && AbstractC0144e0.m345M0(audioProfileM4771a.getFormat())) {
                for (int i8 : audioProfileM4771a.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i8));
                }
            }
        }
        return AbstractC1451w.m6729x(treeSet);
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC1451w m4713g(AudioDeviceInfo audioDeviceInfo) {
        if (AbstractC1024F0.m4532a(audioDeviceInfo.getType())) {
            return m4707a();
        }
        if (AbstractC1024F0.m4533b(audioDeviceInfo.getType())) {
            return AbstractC1451w.m6716C(4);
        }
        if (AbstractC1024F0.m4534c(audioDeviceInfo.getType())) {
            return m4708b(audioDeviceInfo);
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 31 && AbstractC1024F0.m4535d(audioDeviceInfo.getType())) {
            return m4709c(audioDeviceInfo);
        }
        if (i8 < 31 || !AbstractC1024F0.m4536e(audioDeviceInfo.getType())) {
            return (i8 < 31 || !AbstractC1024F0.m4537f(audioDeviceInfo.getType())) ? f4191a : m4711e(audioDeviceInfo);
        }
        return m4710d(audioDeviceInfo);
    }
}
