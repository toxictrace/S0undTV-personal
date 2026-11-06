package p018C;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3307b;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p408s.C7162b;

/* JADX INFO: renamed from: C.h */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
class C0219h implements InterfaceC0217f {

    /* JADX INFO: renamed from: a */
    private final Context f725a;

    /* JADX INFO: renamed from: b */
    private final Notification.Builder f726b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0218g.d f727c;

    /* JADX INFO: renamed from: d */
    private RemoteViews f728d;

    /* JADX INFO: renamed from: e */
    private RemoteViews f729e;

    /* JADX INFO: renamed from: f */
    private final Bundle f730f = new Bundle();

    /* JADX INFO: renamed from: g */
    private int f731g;

    /* JADX INFO: renamed from: h */
    private RemoteViews f732h;

    /* JADX INFO: renamed from: C.h$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m824a(Notification.Action.Builder builder, boolean z8) {
            return builder.setAllowGeneratedReplies(z8);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m825b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Builder m826c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        /* JADX INFO: renamed from: d */
        static Notification.Builder m827d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        /* JADX INFO: renamed from: e */
        static Notification.Builder m828e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    /* JADX INFO: renamed from: C.h$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class b {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m829a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m830b(Notification.Builder builder, int i8) {
            return builder.setBadgeIconType(i8);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Builder m831c(Notification.Builder builder, boolean z8) {
            return builder.setColorized(z8);
        }

        /* JADX INFO: renamed from: d */
        static Notification.Builder m832d(Notification.Builder builder, int i8) {
            return builder.setGroupAlertBehavior(i8);
        }

        /* JADX INFO: renamed from: e */
        static Notification.Builder m833e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        /* JADX INFO: renamed from: f */
        static Notification.Builder m834f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        /* JADX INFO: renamed from: g */
        static Notification.Builder m835g(Notification.Builder builder, long j8) {
            return builder.setTimeoutAfter(j8);
        }
    }

    /* JADX INFO: renamed from: C.h$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class c {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m836a(Notification.Action.Builder builder, int i8) {
            return builder.setSemanticAction(i8);
        }
    }

    /* JADX INFO: renamed from: C.h$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class d {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m837a(Notification.Builder builder, boolean z8) {
            return builder.setAllowSystemGeneratedContextualActions(z8);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m838b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        /* JADX INFO: renamed from: c */
        static Notification.Action.Builder m839c(Notification.Action.Builder builder, boolean z8) {
            return builder.setContextual(z8);
        }
    }

    /* JADX INFO: renamed from: C.h$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static class e {
        /* JADX INFO: renamed from: a */
        static Notification.Action.Builder m840a(Notification.Action.Builder builder, boolean z8) {
            return builder.setAuthenticationRequired(z8);
        }

        /* JADX INFO: renamed from: b */
        static Notification.Builder m841b(Notification.Builder builder, int i8) {
            return builder.setForegroundServiceBehavior(i8);
        }
    }

    /* JADX INFO: renamed from: C.h$f */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    static final class f {
        /* JADX INFO: renamed from: a */
        static Notification.Builder m842a(Notification.Builder builder, String str) {
            return builder.setShortCriticalText(str);
        }
    }

    C0219h(AbstractC0218g.d dVar) {
        int i8;
        this.f727c = dVar;
        Context context = dVar.f695a;
        this.f725a = context;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f726b = b.m829a(context, dVar.f684L);
        } else {
            this.f726b = new Notification.Builder(dVar.f695a);
        }
        Notification notification = dVar.f691S;
        this.f726b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, dVar.f704j).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(dVar.f699e).setContentText(dVar.f700f).setContentInfo(dVar.f706l).setContentIntent(dVar.f702h).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(dVar.f703i, (notification.flags & 128) != 0).setNumber(dVar.f707m).setProgress(dVar.f715u, dVar.f716v, dVar.f717w);
        Notification.Builder builder = this.f726b;
        IconCompat iconCompat = dVar.f705k;
        builder.setLargeIcon(iconCompat == null ? null : iconCompat.m15836k(context));
        this.f726b.setSubText(dVar.f712r).setUsesChronometer(dVar.f710p).setPriority(dVar.f708n);
        ArrayList arrayList = dVar.f696b;
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj = arrayList.get(i9);
            i9++;
            m818b((AbstractC0218g.a) obj);
        }
        Bundle bundle = dVar.f677E;
        if (bundle != null) {
            this.f730f.putAll(bundle);
        }
        this.f728d = dVar.f681I;
        this.f729e = dVar.f682J;
        this.f726b.setShowWhen(dVar.f709o);
        this.f726b.setLocalOnly(dVar.f673A);
        this.f726b.setGroup(dVar.f718x);
        this.f726b.setSortKey(dVar.f720z);
        this.f726b.setGroupSummary(dVar.f719y);
        this.f731g = dVar.f688P;
        this.f726b.setCategory(dVar.f676D);
        this.f726b.setColor(dVar.f678F);
        this.f726b.setVisibility(dVar.f679G);
        this.f726b.setPublicVersion(dVar.f680H);
        this.f726b.setSound(notification.sound, notification.audioAttributes);
        List listM819e = Build.VERSION.SDK_INT < 28 ? m819e(m820f(dVar.f697c), dVar.f694V) : dVar.f694V;
        if (listM819e != null && !listM819e.isEmpty()) {
            Iterator it = listM819e.iterator();
            while (it.hasNext()) {
                this.f726b.addPerson((String) it.next());
            }
        }
        this.f732h = dVar.f683K;
        if (dVar.f698d.size() > 0) {
            Bundle bundle2 = dVar.m802c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i10 = 0; i10 < dVar.f698d.size(); i10++) {
                bundle4.putBundle(Integer.toString(i10), AbstractC0220i.m843a((AbstractC0218g.a) dVar.f698d.get(i10)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            dVar.m802c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f730f.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj2 = dVar.f693U;
        if (obj2 != null) {
            this.f726b.setSmallIcon((Icon) obj2);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            this.f726b.setExtras(dVar.f677E);
            a.m828e(this.f726b, dVar.f714t);
            RemoteViews remoteViews = dVar.f681I;
            if (remoteViews != null) {
                a.m826c(this.f726b, remoteViews);
            }
            RemoteViews remoteViews2 = dVar.f682J;
            if (remoteViews2 != null) {
                a.m825b(this.f726b, remoteViews2);
            }
            RemoteViews remoteViews3 = dVar.f683K;
            if (remoteViews3 != null) {
                a.m827d(this.f726b, remoteViews3);
            }
        }
        if (i11 >= 26) {
            b.m830b(this.f726b, dVar.f685M);
            b.m833e(this.f726b, dVar.f713s);
            b.m834f(this.f726b, dVar.f686N);
            b.m835g(this.f726b, dVar.f687O);
            b.m832d(this.f726b, dVar.f688P);
            if (dVar.f675C) {
                b.m831c(this.f726b, dVar.f674B);
            }
            if (!TextUtils.isEmpty(dVar.f684L)) {
                this.f726b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i11 >= 28) {
            Iterator it2 = dVar.f697c.iterator();
            if (it2.hasNext()) {
                AbstractC3307b.m14783a(it2.next());
                throw null;
            }
        }
        if (i11 >= 29) {
            d.m837a(this.f726b, dVar.f690R);
            d.m838b(this.f726b, AbstractC0218g.c.m797a(null));
        }
        if (i11 >= 31 && (i8 = dVar.f689Q) != 0) {
            e.m841b(this.f726b, i8);
        }
        if (i11 >= 36) {
            f.m842a(this.f726b, dVar.f701g);
        }
        if (dVar.f692T) {
            if (this.f727c.f719y) {
                this.f731g = 2;
            } else {
                this.f731g = 1;
            }
            this.f726b.setVibrate(null);
            this.f726b.setSound(null);
            int i12 = notification.defaults & (-4);
            notification.defaults = i12;
            this.f726b.setDefaults(i12);
            if (i11 >= 26) {
                if (TextUtils.isEmpty(this.f727c.f718x)) {
                    this.f726b.setGroup("silent");
                }
                b.m832d(this.f726b, this.f731g);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m818b(AbstractC0218g.a aVar) {
        IconCompat iconCompatM786d = aVar.m786d();
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatM786d != null ? iconCompatM786d.m15835j() : null, aVar.m790h(), aVar.m783a());
        if (aVar.m787e() != null) {
            for (RemoteInput remoteInput : AbstractC0226o.m857b(aVar.m787e())) {
                builder.addRemoteInput(remoteInput);
            }
        }
        Bundle bundle = aVar.m785c() != null ? new Bundle(aVar.m785c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.m784b());
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            a.m824a(builder, aVar.m784b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.m788f());
        if (i8 >= 28) {
            c.m836a(builder, aVar.m788f());
        }
        if (i8 >= 29) {
            d.m839c(builder, aVar.m792j());
        }
        if (i8 >= 31) {
            e.m840a(builder, aVar.m791i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.m789g());
        builder.addExtras(bundle);
        this.f726b.addAction(builder.build());
    }

    /* JADX INFO: renamed from: e */
    private static List m819e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        C7162b c7162b = new C7162b(list.size() + list2.size());
        c7162b.addAll(list);
        c7162b.addAll(list2);
        return new ArrayList(c7162b);
    }

    /* JADX INFO: renamed from: f */
    private static List m820f(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        AbstractC3307b.m14783a(it.next());
        throw null;
    }

    /* JADX INFO: renamed from: g */
    private void m821g(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // p018C.InterfaceC0217f
    /* JADX INFO: renamed from: a */
    public Notification.Builder mo781a() {
        return this.f726b;
    }

    /* JADX INFO: renamed from: c */
    public Notification m822c() {
        Bundle bundleM782a;
        RemoteViews remoteViewsM816f;
        RemoteViews remoteViewsM814d;
        AbstractC0218g.e eVar = this.f727c.f711q;
        if (eVar != null) {
            eVar.mo794b(this);
        }
        RemoteViews remoteViewsM815e = eVar != null ? eVar.m815e(this) : null;
        Notification notificationM823d = m823d();
        if (remoteViewsM815e != null) {
            notificationM823d.contentView = remoteViewsM815e;
        } else {
            RemoteViews remoteViews = this.f727c.f681I;
            if (remoteViews != null) {
                notificationM823d.contentView = remoteViews;
            }
        }
        if (eVar != null && (remoteViewsM814d = eVar.m814d(this)) != null) {
            notificationM823d.bigContentView = remoteViewsM814d;
        }
        if (eVar != null && (remoteViewsM816f = this.f727c.f711q.m816f(this)) != null) {
            notificationM823d.headsUpContentView = remoteViewsM816f;
        }
        if (eVar != null && (bundleM782a = AbstractC0218g.m782a(notificationM823d)) != null) {
            eVar.mo793a(bundleM782a);
        }
        return notificationM823d;
    }

    /* JADX INFO: renamed from: d */
    protected Notification m823d() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            return this.f726b.build();
        }
        if (i8 >= 24) {
            Notification notificationBuild = this.f726b.build();
            if (this.f731g != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.f731g == 2) {
                    m821g(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.f731g == 1) {
                    m821g(notificationBuild);
                }
            }
            return notificationBuild;
        }
        this.f726b.setExtras(this.f730f);
        Notification notificationBuild2 = this.f726b.build();
        RemoteViews remoteViews = this.f728d;
        if (remoteViews != null) {
            notificationBuild2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f729e;
        if (remoteViews2 != null) {
            notificationBuild2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f732h;
        if (remoteViews3 != null) {
            notificationBuild2.headsUpContentView = remoteViews3;
        }
        if (this.f731g != 0) {
            if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.f731g == 2) {
                m821g(notificationBuild2);
            }
            if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.f731g == 1) {
                m821g(notificationBuild2);
            }
        }
        return notificationBuild2;
    }
}
