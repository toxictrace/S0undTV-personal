package androidx.emoji2.text;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p108M.C1588f;
import p126O.AbstractC1770h;

/* JADX INFO: renamed from: androidx.emoji2.text.d */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3559d {

    /* JADX INFO: renamed from: androidx.emoji2.text.d$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final b f15443a;

        public a(b bVar) {
            this.f15443a = bVar == null ? m16843e() : bVar;
        }

        /* JADX INFO: renamed from: a */
        private C3561f.c m16840a(Context context, C1588f c1588f) {
            if (c1588f == null) {
                return null;
            }
            return new C3566k(context, c1588f);
        }

        /* JADX INFO: renamed from: b */
        private List m16841b(Signature[] signatureArr) {
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            return Collections.singletonList(arrayList);
        }

        /* JADX INFO: renamed from: d */
        private C1588f m16842d(ProviderInfo providerInfo, PackageManager packageManager) {
            String str = providerInfo.authority;
            String str2 = providerInfo.packageName;
            return new C1588f(str, str2, "emojicompat-emoji-font", m16841b(this.f15443a.mo16849b(packageManager, str2)));
        }

        /* JADX INFO: renamed from: e */
        private static b m16843e() {
            return Build.VERSION.SDK_INT >= 28 ? new d() : new c();
        }

        /* JADX INFO: renamed from: f */
        private boolean m16844f(ProviderInfo providerInfo) {
            ApplicationInfo applicationInfo;
            return (providerInfo == null || (applicationInfo = providerInfo.applicationInfo) == null || (applicationInfo.flags & 1) != 1) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        private ProviderInfo m16845g(PackageManager packageManager) {
            Iterator it = this.f15443a.mo16850c(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
            while (it.hasNext()) {
                ProviderInfo providerInfoMo16848a = this.f15443a.mo16848a((ResolveInfo) it.next());
                if (m16844f(providerInfoMo16848a)) {
                    return providerInfoMo16848a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public C3561f.c m16846c(Context context) {
            return m16840a(context, m16847h(context));
        }

        /* JADX INFO: renamed from: h */
        C1588f m16847h(Context context) {
            PackageManager packageManager = context.getPackageManager();
            AbstractC1770h.m8444h(packageManager, "Package manager required to locate emoji font provider");
            ProviderInfo providerInfoM16845g = m16845g(packageManager);
            if (providerInfoM16845g == null) {
                return null;
            }
            try {
                return m16842d(providerInfoM16845g, packageManager);
            } catch (PackageManager.NameNotFoundException e9) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e9);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class b {
        /* JADX INFO: renamed from: a */
        public abstract ProviderInfo mo16848a(ResolveInfo resolveInfo);

        /* JADX INFO: renamed from: b */
        public Signature[] mo16849b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }

        /* JADX INFO: renamed from: c */
        public abstract List mo16850c(PackageManager packageManager, Intent intent, int i8);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class c extends b {
        @Override // androidx.emoji2.text.AbstractC3559d.b
        /* JADX INFO: renamed from: a */
        public ProviderInfo mo16848a(ResolveInfo resolveInfo) {
            return resolveInfo.providerInfo;
        }

        @Override // androidx.emoji2.text.AbstractC3559d.b
        /* JADX INFO: renamed from: c */
        public List mo16850c(PackageManager packageManager, Intent intent, int i8) {
            return packageManager.queryIntentContentProviders(intent, i8);
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.d$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class d extends c {
        @Override // androidx.emoji2.text.AbstractC3559d.b
        /* JADX INFO: renamed from: b */
        public Signature[] mo16849b(PackageManager packageManager, String str) {
            return packageManager.getPackageInfo(str, 64).signatures;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C3566k m16839a(Context context) {
        return (C3566k) new a(null).m16846c(context);
    }
}
