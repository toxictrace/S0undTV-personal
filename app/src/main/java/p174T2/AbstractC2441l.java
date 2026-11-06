package p174T2;

import p156R2.EnumC2248a;
import p156R2.EnumC2250c;

/* JADX INFO: renamed from: T2.l */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2441l {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2441l f10265a = new a();

    /* JADX INFO: renamed from: b */
    public static final AbstractC2441l f10266b = new b();

    /* JADX INFO: renamed from: c */
    public static final AbstractC2441l f10267c = new c();

    /* JADX INFO: renamed from: d */
    public static final AbstractC2441l f10268d = new d();

    /* JADX INFO: renamed from: e */
    public static final AbstractC2441l f10269e = new e();

    /* JADX INFO: renamed from: T2.l$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a extends AbstractC2441l {
        a() {
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: a */
        public boolean mo11476a() {
            return true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: b */
        public boolean mo11477b() {
            return true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: c */
        public boolean mo11478c(EnumC2248a enumC2248a) {
            return enumC2248a == EnumC2248a.REMOTE;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: d */
        public boolean mo11479d(boolean z8, EnumC2248a enumC2248a, EnumC2250c enumC2250c) {
            return (enumC2248a == EnumC2248a.RESOURCE_DISK_CACHE || enumC2248a == EnumC2248a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: T2.l$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class b extends AbstractC2441l {
        b() {
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: a */
        public boolean mo11476a() {
            return false;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: b */
        public boolean mo11477b() {
            return false;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: c */
        public boolean mo11478c(EnumC2248a enumC2248a) {
            return false;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: d */
        public boolean mo11479d(boolean z8, EnumC2248a enumC2248a, EnumC2250c enumC2250c) {
            return false;
        }
    }

    /* JADX INFO: renamed from: T2.l$c */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class c extends AbstractC2441l {
        c() {
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: a */
        public boolean mo11476a() {
            return true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: b */
        public boolean mo11477b() {
            return false;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: c */
        public boolean mo11478c(EnumC2248a enumC2248a) {
            return (enumC2248a == EnumC2248a.DATA_DISK_CACHE || enumC2248a == EnumC2248a.MEMORY_CACHE) ? false : true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: d */
        public boolean mo11479d(boolean z8, EnumC2248a enumC2248a, EnumC2250c enumC2250c) {
            return false;
        }
    }

    /* JADX INFO: renamed from: T2.l$d */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class d extends AbstractC2441l {
        d() {
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: a */
        public boolean mo11476a() {
            return false;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: b */
        public boolean mo11477b() {
            return true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: c */
        public boolean mo11478c(EnumC2248a enumC2248a) {
            return false;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: d */
        public boolean mo11479d(boolean z8, EnumC2248a enumC2248a, EnumC2250c enumC2250c) {
            return (enumC2248a == EnumC2248a.RESOURCE_DISK_CACHE || enumC2248a == EnumC2248a.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: T2.l$e */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class e extends AbstractC2441l {
        e() {
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: a */
        public boolean mo11476a() {
            return true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: b */
        public boolean mo11477b() {
            return true;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: c */
        public boolean mo11478c(EnumC2248a enumC2248a) {
            return enumC2248a == EnumC2248a.REMOTE;
        }

        @Override // p174T2.AbstractC2441l
        /* JADX INFO: renamed from: d */
        public boolean mo11479d(boolean z8, EnumC2248a enumC2248a, EnumC2250c enumC2250c) {
            return ((z8 && enumC2248a == EnumC2248a.DATA_DISK_CACHE) || enumC2248a == EnumC2248a.LOCAL) && enumC2250c == EnumC2250c.TRANSFORMED;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo11476a();

    /* JADX INFO: renamed from: b */
    public abstract boolean mo11477b();

    /* JADX INFO: renamed from: c */
    public abstract boolean mo11478c(EnumC2248a enumC2248a);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo11479d(boolean z8, EnumC2248a enumC2248a, EnumC2250c enumC2250c);
}
