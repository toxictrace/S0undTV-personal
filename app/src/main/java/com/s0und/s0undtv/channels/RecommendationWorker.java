package com.s0und.s0undtv.channels;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import androidx.work.AbstractC4194c;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.gson.C5654f;
import com.google.gson.C5675j;
import com.s0und.s0undtv.AbstractC5840l;
import com.s0und.s0undtv.AbstractC5841m;
import com.s0und.s0undtv.AbstractC5844p;
import com.s0und.s0undtv.channels.RecommendationWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import p025C6.AbstractC0270a;
import p025C6.AbstractC0271b;
import p034D6.C0358h;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1641d;
import p115M6.AbstractC1642e;
import p115M6.AbstractC1653p;
import p115M6.C1632W;
import p115M6.InterfaceC1613C;
import p300g2.AbstractC6175d;
import p300g2.AbstractC6179h;
import p300g2.C6174c;
import p300g2.C6177f;
import p451w6.C7731a;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class RecommendationWorker extends Worker {

    /* JADX INFO: renamed from: j */
    private static final Uri f25361j = Uri.parse("content://android.media.tv/preview_program");

    /* JADX INFO: renamed from: k */
    private static String[] f25362k = {"_id", "display_name", "browsable"};

    /* JADX INFO: renamed from: e */
    private Context f25363e;

    /* JADX INFO: renamed from: f */
    private C7731a f25364f;

    /* JADX INFO: renamed from: g */
    private C7731a f25365g;

    /* JADX INFO: renamed from: h */
    private C7731a f25366h;

    /* JADX INFO: renamed from: i */
    private boolean f25367i;

    public RecommendationWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f25367i = false;
        this.f25363e = context;
        m28904K();
    }

    /* JADX INFO: renamed from: B */
    private void m28895B(long j8) {
        this.f25363e.getContentResolver().delete(AbstractC6179h.m30865b(j8), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public long m28896C(String str) {
        long id = -1;
        try {
            C6174c.a aVar = new C6174c.a();
            aVar.m30829G("TYPE_PREVIEW").m30832b(AbstractC5840l.f25693V).m30834d(C1632W.m7678f(this.f25363e)).m30841k(str);
            Uri uriInsert = this.f25363e.getContentResolver().insert(AbstractC6179h.a.f27763a, aVar.m30831a().m30821f());
            if (uriInsert == null) {
                return -1L;
            }
            id = ContentUris.parseId(uriInsert);
            AbstractC6175d.m30857a(this.f25363e, id, BitmapFactory.decodeResource(this.f25363e.getResources(), AbstractC5841m.f25750c));
            Log.d("RecommendationWorker", "createChannel: title: " + str + " -> id: " + id);
            return id;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return id;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m28897D(Context context, long j8) {
        try {
            if (j8 == -1) {
                Log.d("RecommendationWorker", "Invalid channel id " + j8);
                return;
            }
            int iDelete = context.getContentResolver().delete(AbstractC6179h.m30864a(j8), null, null);
            if (iDelete < 1) {
                Log.e("RecommendationWorker", "Delete channel failed");
            }
            Log.d("RecommendationWorker", "deleteChannel: " + iDelete);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: E */
    private void m28898E() {
        if (Build.VERSION.SDK_INT < 26 || !m28903J()) {
            return;
        }
        this.f25367i = true;
        try {
            this.f25364f = m28899F(this.f25363e, "Followed");
            this.f25365g = m28899F(this.f25363e, "Top Streams");
            AbstractC1653p.m7856l(this.f25363e, new C5770a());
            this.f25367i = false;
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            this.f25367i = false;
        }
    }

    /* JADX INFO: renamed from: F */
    private C7731a m28899F(Context context, String str) {
        Cursor cursorQuery = context.getContentResolver().query(AbstractC6179h.a.f27763a, f25362k, null, null, null);
        C7731a c7731a = null;
        try {
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        long jM30819c = -1;
                        do {
                            C6174c c6174cM30816a = C6174c.m30816a(cursorQuery);
                            if (str.equals(c6174cM30816a.m30818b())) {
                                if (jM30819c == -1) {
                                    Log.d("RecommendationWorker", "Channel found: " + str);
                                    jM30819c = c6174cM30816a.m30819c();
                                    c7731a = new C7731a(c6174cM30816a.m30819c(), c6174cM30816a.m30820e());
                                } else {
                                    Log.d("RecommendationWorker", "Duplicate channel deleted: " + str);
                                    m28897D(context, c6174cM30816a.m30819c());
                                }
                            }
                        } while (cursorQuery.moveToNext());
                    }
                    return c7731a;
                } finally {
                    cursorQuery.close();
                }
            }
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
        return c7731a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public void m28900G() {
        AbstractC0270a.m1146n(this.f25363e, new InterfaceC1613C() { // from class: w6.c
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                RecommendationWorker.m28909r(this.f33309a, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public void m28901H() {
        AbstractC0270a.m1157y(this.f25363e, "", new InterfaceC1613C() { // from class: w6.b
            @Override // p115M6.InterfaceC1613C
            /* JADX INFO: renamed from: a */
            public final void mo87a(Exception exc, Object obj) {
                RecommendationWorker.m28907p(this.f33308a, exc, (C5675j) obj);
            }
        });
    }

    /* JADX INFO: renamed from: I */
    private String m28902I(C0358h c0358h) {
        if (!c0358h.m1508V()) {
            return "";
        }
        return new String(Character.toChars(AbstractC1640c.f7074X)) + " | ";
    }

    /* JADX INFO: renamed from: J */
    private boolean m28903J() {
        try {
            return this.f25363e.getPackageManager().hasSystemFeature("android.software.leanback");
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return false;
        }
    }

    /* JADX INFO: renamed from: K */
    private void m28904K() {
        C7731a c7731aM28899F = m28899F(this.f25363e, "Featured Streams");
        this.f25366h = c7731aM28899F;
        if (c7731aM28899F != null) {
            m28897D(this.f25363e, c7731aM28899F.m35620b());
            Log.d("RecommendationWorker", "doBackgroundWork: Featured deleted");
        }
        C7731a c7731aM28899F2 = m28899F(this.f25363e, "Featured Streams");
        this.f25366h = c7731aM28899F2;
        if (c7731aM28899F2 != null) {
            Log.d("RecommendationWorker", "removeFeatured: not deleted");
        }
    }

    /* JADX INFO: renamed from: L */
    private void m28905L(long j8) {
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_link_intent_uri", C1632W.m7678f(this.f25363e).toUri(1));
            this.f25363e.getContentResolver().update(AbstractC6179h.m30864a(j8), contentValues, null, null);
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
        }
    }

    /* JADX INFO: renamed from: M */
    private void m28906M(ArrayList arrayList, long j8, AbstractC1641d.n nVar) {
        Uri uriInsert;
        try {
            int size = arrayList.size();
            m28895B(j8);
            m28905L(j8);
            int size2 = arrayList.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size2) {
                Object obj = arrayList.get(i9);
                i9++;
                C0358h c0358h = (C0358h) obj;
                C6177f.a aVar = new C6177f.a();
                C6177f.a aVar2 = (C6177f.a) ((C6177f.a) ((C6177f.a) aVar.m30861h(j8).m30810f(i8)).m30815c(c0358h.m1531j())).m30813a(c0358h.m1488J());
                StringBuilder sb = new StringBuilder();
                sb.append(m28902I(c0358h));
                sb.append(c0358h.m1551t());
                sb.append(" | ");
                Context context = this.f25363e;
                int i10 = AbstractC5844p.f26092c;
                int i11 = i8;
                Object[] objArr = new Object[1];
                objArr[i11] = c0358h.m1504R();
                sb.append(context.getString(i10, objArr));
                ((C6177f.a) ((C6177f.a) ((C6177f.a) aVar2.m30808d(sb.toString())).m30814b(Uri.parse(c0358h.m1523f() + "?" + AbstractC1640c.f7059I))).m30809e(Uri.parse("channel://com.s0und.s0undtv/startstream/" + c0358h.m1561y() + "/" + nVar.ordinal()))).m30862i(size);
                int i12 = size - 1;
                try {
                    uriInsert = this.f25363e.getContentResolver().insert(f25361j, aVar.m30860g().mo30812b());
                } catch (Exception e9) {
                    Log.e("RecommendationWorker", e9.getMessage());
                    e9.printStackTrace();
                    uriInsert = null;
                }
                if (uriInsert != null && !uriInsert.equals(Uri.EMPTY)) {
                    size = i12;
                    i8 = i11;
                }
                Log.e("RecommendationWorker", "Insert program failed");
                return;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
            AbstractC1642e.m7753b(e10);
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m28907p(RecommendationWorker recommendationWorker, Exception exc, C5675j c5675j) {
        recommendationWorker.getClass();
        if (exc != null) {
            try {
                AbstractC1642e.m7753b(exc);
                exc.printStackTrace();
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(e9);
                return;
            }
        }
        if (c5675j != null) {
            C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C == null) {
                recommendationWorker.m28895B(recommendationWorker.f25365g.m35620b());
                return;
            }
            AbstractC1641d.n nVar = AbstractC1641d.n.TOP_STREAMS;
            ArrayList arrayListM1160b = AbstractC0271b.m1160b(null, nVar, c5654fM28318C);
            if (arrayListM1160b.size() == 0) {
                recommendationWorker.m28895B(recommendationWorker.f25365g.m35620b());
            } else {
                recommendationWorker.m28906M(arrayListM1160b, recommendationWorker.f25365g.m35620b(), nVar);
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ int m28908q(C0358h c0358h, C0358h c0358h2) {
        return c0358h2.m1505S() - c0358h.m1505S();
    }

    /* JADX INFO: renamed from: r */
    public static /* synthetic */ void m28909r(RecommendationWorker recommendationWorker, Exception exc, C5675j c5675j) {
        recommendationWorker.getClass();
        if (exc != null) {
            try {
                exc.printStackTrace();
                AbstractC1642e.m7753b(exc);
            } catch (Exception e9) {
                e9.printStackTrace();
                AbstractC1642e.m7753b(exc);
                return;
            }
        }
        if (c5675j != null) {
            C5654f c5654fM28318C = c5675j.m28318C("data");
            if (c5654fM28318C == null) {
                recommendationWorker.m28895B(recommendationWorker.f25364f.m35620b());
                return;
            }
            if (c5654fM28318C.size() == 0) {
                recommendationWorker.m28895B(recommendationWorker.f25364f.m35620b());
                return;
            }
            AbstractC1641d.n nVar = AbstractC1641d.n.FOLLOWED;
            ArrayList arrayListM1160b = AbstractC0271b.m1160b(null, nVar, c5654fM28318C);
            Collections.sort(arrayListM1160b, new Comparator() { // from class: w6.d
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return RecommendationWorker.m28908q((C0358h) obj, (C0358h) obj2);
                }
            });
            AbstractC1653p.m7853i(arrayListM1160b);
            recommendationWorker.m28906M(arrayListM1160b, recommendationWorker.f25364f.m35620b(), nVar);
        }
    }

    @Override // androidx.work.Worker
    /* JADX INFO: renamed from: n */
    public AbstractC4194c.a mo21996n() {
        Log.d("RecommendationWorker", "Starting Channels update job...");
        if (!this.f25367i) {
            m28898E();
        }
        return AbstractC4194c.a.m22080c();
    }

    /* JADX INFO: renamed from: com.s0und.s0undtv.channels.RecommendationWorker$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class C5770a implements AbstractC1653p.a {
        C5770a() {
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: c */
        public void mo7862c() {
            if (AbstractC1640c.f7087h) {
                Log.d("RecommendationWorker", "user logged out, deleting channels");
                if (RecommendationWorker.this.f25364f != null) {
                    RecommendationWorker recommendationWorker = RecommendationWorker.this;
                    recommendationWorker.m28897D(recommendationWorker.f25363e, RecommendationWorker.this.f25364f.m35620b());
                }
                if (RecommendationWorker.this.f25365g != null) {
                    RecommendationWorker recommendationWorker2 = RecommendationWorker.this;
                    recommendationWorker2.m28897D(recommendationWorker2.f25363e, RecommendationWorker.this.f25365g.m35620b());
                    return;
                }
                return;
            }
            if (RecommendationWorker.this.f25364f == null) {
                RecommendationWorker recommendationWorker3 = RecommendationWorker.this;
                recommendationWorker3.f25364f = new C7731a(recommendationWorker3.m28896C("Followed"), true);
                AbstractC6179h.m30866c(RecommendationWorker.this.f25363e, RecommendationWorker.this.f25364f.m35620b());
                RecommendationWorker.this.m28900G();
            } else if (RecommendationWorker.this.f25364f.m35619a()) {
                RecommendationWorker.this.m28900G();
            }
            if (RecommendationWorker.this.f25365g != null) {
                if (RecommendationWorker.this.f25365g.m35619a()) {
                    RecommendationWorker.this.m28901H();
                }
            } else {
                RecommendationWorker recommendationWorker4 = RecommendationWorker.this;
                recommendationWorker4.f25365g = new C7731a(recommendationWorker4.m28896C("Top Streams"), false);
                AbstractC6179h.m30866c(RecommendationWorker.this.f25363e, RecommendationWorker.this.f25365g.m35620b());
                RecommendationWorker.this.m28901H();
            }
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: b */
        public void mo7861b() {
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: d */
        public void mo7863d() {
        }

        @Override // p115M6.AbstractC1653p.a
        /* JADX INFO: renamed from: a */
        public void mo7860a(String str) {
        }
    }
}
