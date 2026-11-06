package p478z6;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import p100L0.AbstractC1523j;
import p100L0.C1519f;
import p100L0.C1522i;
import p100L0.C1524k;
import p181U0.C2522q;
import p264c7.AbstractC4383m;
import p305g7.AbstractC6226h;
import p305g7.AbstractC6232n;
import p379o7.AbstractC6817n;
import p379o7.C6807d;
import p463y0.C7843A;
import p463y0.C7849G;

/* JADX INFO: renamed from: z6.i */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class C8011i implements C2522q.c {

    /* JADX INFO: renamed from: b */
    public static final a f35493b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final C7843A.g f35494c;

    /* JADX INFO: renamed from: a */
    private final C1524k f35495a;

    /* JADX INFO: renamed from: z6.i$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class a {
        public /* synthetic */ a(AbstractC6226h abstractC6226h) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ String m37564b(a aVar, String str, long j8, int i8, Object obj) {
            if ((i8 & 2) != 0) {
                j8 = C8004b.f35457a.m37528f();
            }
            return aVar.m37565a(str, j8);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00b9  */
        /* JADX INFO: renamed from: a */
        public final String m37565a(String str, long j8) {
            String str2;
            String str3;
            double d9;
            AbstractC6232n.m31003e(str, "playlist");
            String str4 = "#EXT-X-TWITCH-PREFETCH:";
            int i8 = 2;
            String str5 = null;
            boolean zT = AbstractC6817n.m32523T(str, "#EXT-X-TWITCH-PREFETCH:", false, 2, null);
            String str6 = "#EXT-X-TARGETDURATION:";
            boolean z8 = AbstractC6817n.m32523T(str, "#EXT-X-TARGETDURATION:", false, 2, null) && !AbstractC6817n.m32523T(str, "#EXT-X-ENDLIST", false, 2, null);
            boolean z9 = j8 != 0 && AbstractC6817n.m32523T(str, "#EXT-X-PROGRAM-DATE-TIME:", false, 2, null);
            if (!z8 && !z9 && !AbstractC6817n.m32523T(str, "unmuted.ts", false, 2, null)) {
                return str;
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            List listO0 = AbstractC6817n.m32549o0(str);
            StringBuilder sb = new StringBuilder(str.length() + 128);
            Iterator it = listO0.iterator();
            String str7 = "2.000";
            double dMax = 0.0d;
            while (it.hasNext()) {
                Iterator it2 = it;
                String str8 = (String) it.next();
                boolean z10 = zT;
                if (AbstractC6817n.m32633N(str8, "#EXTINF:", false, i8, str5)) {
                    String strSubstring = str8.substring(8);
                    AbstractC6232n.m31002d(strSubstring, "substring(...)");
                    String strU0 = AbstractC6817n.m32526U0(strSubstring, ',', str5, i8, str5);
                    Double dR = AbstractC6817n.m32615r(strU0);
                    if (dR != null) {
                        dMax = Math.max(dMax, dR.doubleValue());
                        str7 = strU0;
                    } else {
                        dMax = dMax;
                    }
                } else {
                    dMax = dMax;
                }
                zT = z10;
                it = it2;
                str6 = str6;
                i8 = 2;
                str5 = null;
            }
            boolean z11 = zT;
            String str9 = str6;
            double d10 = dMax;
            Iterator it3 = listO0.iterator();
            while (it3.hasNext()) {
                String str10 = (String) it3.next();
                Iterator it4 = it3;
                if (z11 && AbstractC6817n.m32633N(str10, str4, false, 2, null)) {
                    sb.append("#EXTINF:");
                    sb.append(str7);
                    sb.append(',');
                    sb.append("prefetch");
                    sb.append('\n');
                    String strSubstring2 = str10.substring(23);
                    AbstractC6232n.m31002d(strSubstring2, "substring(...)");
                    sb.append(strSubstring2);
                    sb.append('\n');
                    str2 = str4;
                    str3 = str9;
                    d9 = d10;
                } else {
                    str2 = str4;
                    str3 = str9;
                    if (z8 && AbstractC6817n.m32633N(str10, str3, false, 2, null) && d10 > 0.0d) {
                        String strSubstring3 = str10.substring(22);
                        AbstractC6232n.m31002d(strSubstring3, "substring(...)");
                        Integer numS = AbstractC6817n.m32616s(AbstractC6817n.m32532X0(strSubstring3).toString());
                        d9 = d10;
                        int iCeil = (int) Math.ceil(d9);
                        sb.append(str3);
                        if (numS != null) {
                            iCeil = Math.min(numS.intValue(), iCeil);
                        }
                        sb.append(iCeil);
                        sb.append('\n');
                    } else {
                        d9 = d10;
                        if (z9 && AbstractC6817n.m32633N(str10, "#EXT-X-PROGRAM-DATE-TIME:", false, 2, null)) {
                            String strSubstring4 = str10.substring(25);
                            AbstractC6232n.m31002d(strSubstring4, "substring(...)");
                            Date date = simpleDateFormat.parse(AbstractC6817n.m32532X0(strSubstring4).toString(), new ParsePosition(0));
                            if (date != null) {
                                sb.append("#EXT-X-PROGRAM-DATE-TIME:");
                                sb.append(simpleDateFormat.format(Long.valueOf(date.getTime() + j8)));
                                sb.append('\n');
                            } else {
                                sb.append(str10);
                                sb.append('\n');
                            }
                        } else if (AbstractC6817n.m32633N(str10, "#", false, 2, null) || !AbstractC6817n.m32523T(str10, "unmuted.ts", false, 2, null)) {
                            sb.append(str10);
                            sb.append('\n');
                        } else {
                            sb.append(AbstractC6817n.m32629J(str10, "unmuted.ts", "muted.ts", false, 4, null));
                            sb.append('\n');
                        }
                    }
                }
                it3 = it4;
                d10 = d9;
                str9 = str3;
                str4 = str2;
            }
            sb.setLength(sb.length() - 1);
            String string = sb.toString();
            AbstractC6232n.m31002d(string, "toString(...)");
            return string;
        }

        private a() {
        }
    }

    static {
        C7843A.g gVarM36633f = new C7843A.g.a().m36638k(2000L).m36637j(0.97f).m36635h(1.05f).m36633f();
        AbstractC6232n.m31002d(gVarM36633f, "build(...)");
        f35494c = gVarM36633f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8011i() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // p181U0.C2522q.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC1523j mo7197a(Uri uri, InputStream inputStream) throws C7849G {
        AbstractC6232n.m31003e(uri, "uri");
        AbstractC6232n.m31003e(inputStream, "inputStream");
        Charset charset = C6807d.f29674b;
        String strM22958c = AbstractC4383m.m22958c(new BufferedReader(new InputStreamReader(inputStream, charset), 8192));
        C1524k c1524k = this.f35495a;
        byte[] bytes = a.m37564b(f35493b, strM22958c, 0L, 2, null).getBytes(charset);
        AbstractC6232n.m31002d(bytes, "getBytes(...)");
        AbstractC1523j abstractC1523jMo7197a = c1524k.mo7197a(uri, new ByteArrayInputStream(bytes));
        AbstractC6232n.m31002d(abstractC1523jMo7197a, "parse(...)");
        return abstractC1523jMo7197a;
    }

    public C8011i(C1522i c1522i, C1519f c1519f) {
        this.f35495a = c1522i == null ? new C1524k() : new C1524k(c1522i, c1519f);
    }

    public /* synthetic */ C8011i(C1522i c1522i, C1519f c1519f, int i8, AbstractC6226h abstractC6226h) {
        this((i8 & 1) != 0 ? null : c1522i, (i8 & 2) != 0 ? null : c1519f);
    }
}
