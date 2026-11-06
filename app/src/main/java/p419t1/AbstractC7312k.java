package p419t1;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p463y0.AbstractC7848F;
import p463y0.C7889x;

/* JADX INFO: renamed from: t1.k */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC7312k {
    /* JADX INFO: renamed from: a */
    public static String m34460a(List list) {
        Iterator it = list.iterator();
        boolean z8 = false;
        String str = null;
        while (it.hasNext()) {
            String str2 = ((C7300A) it.next()).f31531a.f31740g.f34893q;
            if (AbstractC7848F.m36767s(str2)) {
                return "video/mp4";
            }
            if (AbstractC7848F.m36763o(str2)) {
                z8 = true;
            } else if (AbstractC7848F.m36765q(str2)) {
                if (Objects.equals(str2, "image/heic")) {
                    str = "image/heif";
                } else if (Objects.equals(str2, "image/avif")) {
                    str = "image/avif";
                }
            }
        }
        if (z8) {
            return "audio/mp4";
        }
        return str != null ? str : "application/mp4";
    }

    /* JADX INFO: renamed from: b */
    public static String m34461b(C7889x c7889x) {
        String str = c7889x.f34893q;
        if (AbstractC7848F.m36767s(str)) {
            return "video/mp4";
        }
        if (AbstractC7848F.m36763o(str)) {
            return "audio/mp4";
        }
        if (!AbstractC7848F.m36765q(str)) {
            return "application/mp4";
        }
        if (Objects.equals(str, "image/heic")) {
            return "image/heif";
        }
        return Objects.equals(str, "image/avif") ? "image/avif" : "application/mp4";
    }
}
