package p411s2;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import p305g7.AbstractC6232n;

/* JADX INFO: renamed from: s2.m */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public final class C7217m {

    /* JADX INFO: renamed from: a */
    private final WorkDatabase f31372a;

    public C7217m(WorkDatabase workDatabase) {
        AbstractC6232n.m31003e(workDatabase, "workDatabase");
        this.f31372a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Integer m33995d(C7217m c7217m) {
        return Integer.valueOf(AbstractC7218n.m34002d(c7217m.f31372a, "next_alarm_manager_id"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Integer m33996f(C7217m c7217m, int i8, int i9) {
        int iM34002d = AbstractC7218n.m34002d(c7217m.f31372a, "next_job_scheduler_id");
        if (i8 > iM34002d || iM34002d > i9) {
            AbstractC7218n.m34003e(c7217m.f31372a, "next_job_scheduler_id", i8 + 1);
        } else {
            i8 = iM34002d;
        }
        return Integer.valueOf(i8);
    }

    /* JADX INFO: renamed from: c */
    public final int m33997c() {
        Object objM10574T = this.f31372a.m10574T(new Callable() { // from class: s2.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7217m.m33995d(this.f31371a);
            }
        });
        AbstractC6232n.m31002d(objM10574T, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        return ((Number) objM10574T).intValue();
    }

    /* JADX INFO: renamed from: e */
    public final int m33998e(final int i8, final int i9) {
        Object objM10574T = this.f31372a.m10574T(new Callable() { // from class: s2.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C7217m.m33996f(this.f31368a, i8, i9);
            }
        });
        AbstractC6232n.m31002d(objM10574T, "workDatabase.runInTransa…d\n            }\n        )");
        return ((Number) objM10574T).intValue();
    }
}
