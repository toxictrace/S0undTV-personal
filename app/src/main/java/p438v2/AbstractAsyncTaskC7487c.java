package p438v2;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;
import p385p3.C6865c;
import p394q3.InterfaceC6949c;

/* JADX INFO: renamed from: v2.c */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractAsyncTaskC7487c extends AsyncTask {

    /* JADX INFO: renamed from: H */
    private static final SparseArray f32578H;

    /* JADX INFO: renamed from: j */
    static boolean f32579j = false;

    /* JADX INFO: renamed from: k */
    private static String f32580k;

    /* JADX INFO: renamed from: l */
    private static String f32581l;

    /* JADX INFO: renamed from: m */
    private static String f32582m;

    /* JADX INFO: renamed from: a */
    private WeakReference f32596a;

    /* JADX INFO: renamed from: b */
    private String f32597b;

    /* JADX INFO: renamed from: c */
    private C7486b f32598c;

    /* JADX INFO: renamed from: d */
    private boolean f32599d = true;

    /* JADX INFO: renamed from: e */
    private boolean f32600e = false;

    /* JADX INFO: renamed from: f */
    private String f32601f;

    /* JADX INFO: renamed from: g */
    private volatile String f32602g;

    /* JADX INFO: renamed from: h */
    private final Lock f32603h;

    /* JADX INFO: renamed from: i */
    private final Condition f32604i;

    /* JADX INFO: renamed from: n */
    private static final Pattern f32583n = Pattern.compile("(http|https)://(www\\.|m.|)youtube\\.com/watch\\?v=(.+?)( |\\z|&)");

    /* JADX INFO: renamed from: o */
    private static final Pattern f32584o = Pattern.compile("(http|https)://(www\\.|)youtu.be/(.+?)( |\\z|&)");

    /* JADX INFO: renamed from: p */
    private static final Pattern f32585p = Pattern.compile("\"title\"\\s*:\\s*\"(.*?)\"");

    /* JADX INFO: renamed from: q */
    private static final Pattern f32586q = Pattern.compile("\"author\"\\s*:\\s*\"(.+?)\"");

    /* JADX INFO: renamed from: r */
    private static final Pattern f32587r = Pattern.compile("\"channelId\"\\s*:\\s*\"(.+?)\"");

    /* JADX INFO: renamed from: s */
    private static final Pattern f32588s = Pattern.compile("\"lengthSeconds\"\\s*:\\s*\"(\\d+?)\"");

    /* JADX INFO: renamed from: t */
    private static final Pattern f32589t = Pattern.compile("\"viewCount\"\\s*:\\s*\"(\\d+?)\"");

    /* JADX INFO: renamed from: u */
    private static final Pattern f32590u = Pattern.compile("\"shortDescription\"\\s*:\\s*\"(.+?)\"");

    /* JADX INFO: renamed from: v */
    private static final Pattern f32591v = Pattern.compile("status=ok(&|,|\\z)");

    /* JADX INFO: renamed from: w */
    private static final Pattern f32592w = Pattern.compile("hlsvp=(.+?)(&|\\z)");

    /* JADX INFO: renamed from: x */
    private static final Pattern f32593x = Pattern.compile("/itag/(\\d+?)/");

    /* JADX INFO: renamed from: y */
    private static final Pattern f32594y = Pattern.compile("itag=([0-9]+?)(&|\\z)");

    /* JADX INFO: renamed from: z */
    private static final Pattern f32595z = Pattern.compile("s=(.{10,}?)(\\\\\\\\u0026|\\z)");

    /* JADX INFO: renamed from: A */
    private static final Pattern f32571A = Pattern.compile("\"url\"\\s*:\\s*\"(.+?)\"");

    /* JADX INFO: renamed from: B */
    private static final Pattern f32572B = Pattern.compile("\"cipher\"\\s*:\\s*\"(.+?)\"");

    /* JADX INFO: renamed from: C */
    private static final Pattern f32573C = Pattern.compile("url=(.+?)(\\\\\\\\u0026|\\z)");

    /* JADX INFO: renamed from: D */
    private static final Pattern f32574D = Pattern.compile("([{; =])([a-zA-Z$][a-zA-Z0-9$]{0,2})\\.([a-zA-Z$][a-zA-Z0-9$]{0,2})\\(");

    /* JADX INFO: renamed from: E */
    private static final Pattern f32575E = Pattern.compile("([{; =])([a-zA-Z$_][a-zA-Z0-9$]{0,2})\\(");

    /* JADX INFO: renamed from: F */
    private static final Pattern f32576F = Pattern.compile("\\\\/s\\\\/player\\\\/([^\"]+?)\\.js");

    /* JADX INFO: renamed from: G */
    private static final Pattern f32577G = Pattern.compile("\\b([\\w$]{2})\\s*=\\s*function\\((\\w+)\\)\\{\\s*\\2=\\s*\\2\\.split\\(\"\"\\)\\s*;");

    /* JADX INFO: renamed from: v2.c$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    class a implements Runnable {

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Context f32605n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ StringBuilder f32606o;

        /* JADX INFO: renamed from: v2.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        class C8175a implements InterfaceC6949c {
            C8175a() {
            }

            @Override // p394q3.InterfaceC6949c
            /* JADX INFO: renamed from: a */
            public void mo32966a(String str) {
                AbstractAsyncTaskC7487c.this.f32603h.lock();
                try {
                    AbstractAsyncTaskC7487c.this.f32602g = str;
                    AbstractAsyncTaskC7487c.this.f32604i.signal();
                } finally {
                    AbstractAsyncTaskC7487c.this.f32603h.unlock();
                }
            }

            @Override // p394q3.InterfaceC6949c
            /* JADX INFO: renamed from: b */
            public void mo32967b(String str) {
                AbstractAsyncTaskC7487c.this.f32603h.lock();
                try {
                    if (AbstractAsyncTaskC7487c.f32579j) {
                        Log.e("YouTubeExtractor", str);
                    }
                    AbstractAsyncTaskC7487c.this.f32604i.signal();
                } finally {
                    AbstractAsyncTaskC7487c.this.f32603h.unlock();
                }
            }
        }

        a(Context context, StringBuilder sb) {
            this.f32605n = context;
            this.f32606o = sb;
        }

        @Override // java.lang.Runnable
        public void run() {
            new C6865c(this.f32605n).m32738g(this.f32606o.toString(), new C8175a());
        }
    }

    static {
        SparseArray sparseArray = new SparseArray();
        f32578H = sparseArray;
        C7485a.b bVar = C7485a.b.MPEG4;
        C7485a.a aVar = C7485a.a.AAC;
        sparseArray.put(17, new C7485a(17, "3gp", 144, bVar, aVar, 24, false));
        sparseArray.put(36, new C7485a(36, "3gp", 240, bVar, aVar, 32, false));
        sparseArray.put(5, new C7485a(5, "flv", 240, C7485a.b.H263, C7485a.a.MP3, 64, false));
        C7485a.b bVar2 = C7485a.b.VP8;
        C7485a.a aVar2 = C7485a.a.VORBIS;
        sparseArray.put(43, new C7485a(43, "webm", 360, bVar2, aVar2, 128, false));
        C7485a.b bVar3 = C7485a.b.H264;
        sparseArray.put(18, new C7485a(18, "mp4", 360, bVar3, aVar, 96, false));
        sparseArray.put(22, new C7485a(22, "mp4", 720, bVar3, aVar, 192, false));
        C7485a.a aVar3 = C7485a.a.NONE;
        sparseArray.put(160, new C7485a(160, "mp4", 144, bVar3, aVar3, true));
        sparseArray.put(133, new C7485a(133, "mp4", 240, bVar3, aVar3, true));
        sparseArray.put(134, new C7485a(134, "mp4", 360, bVar3, aVar3, true));
        sparseArray.put(135, new C7485a(135, "mp4", 480, bVar3, aVar3, true));
        sparseArray.put(136, new C7485a(136, "mp4", 720, bVar3, aVar3, true));
        sparseArray.put(137, new C7485a(137, "mp4", 1080, bVar3, aVar3, true));
        sparseArray.put(264, new C7485a(264, "mp4", DateTimeConstants.MINUTES_PER_DAY, bVar3, aVar3, true));
        sparseArray.put(266, new C7485a(266, "mp4", 2160, bVar3, aVar3, true));
        sparseArray.put(298, new C7485a(298, "mp4", 720, bVar3, 60, aVar3, true));
        sparseArray.put(299, new C7485a(299, "mp4", 1080, bVar3, 60, aVar3, true));
        C7485a.b bVar4 = C7485a.b.NONE;
        sparseArray.put(140, new C7485a(140, "m4a", bVar4, aVar, 128, true));
        sparseArray.put(141, new C7485a(141, "m4a", bVar4, aVar, 256, true));
        sparseArray.put(256, new C7485a(256, "m4a", bVar4, aVar, 192, true));
        sparseArray.put(258, new C7485a(258, "m4a", bVar4, aVar, 384, true));
        C7485a.b bVar5 = C7485a.b.VP9;
        sparseArray.put(278, new C7485a(278, "webm", 144, bVar5, aVar3, true));
        sparseArray.put(242, new C7485a(242, "webm", 240, bVar5, aVar3, true));
        sparseArray.put(243, new C7485a(243, "webm", 360, bVar5, aVar3, true));
        sparseArray.put(244, new C7485a(244, "webm", 480, bVar5, aVar3, true));
        sparseArray.put(247, new C7485a(247, "webm", 720, bVar5, aVar3, true));
        sparseArray.put(248, new C7485a(248, "webm", 1080, bVar5, aVar3, true));
        sparseArray.put(271, new C7485a(271, "webm", DateTimeConstants.MINUTES_PER_DAY, bVar5, aVar3, true));
        sparseArray.put(313, new C7485a(313, "webm", 2160, bVar5, aVar3, true));
        sparseArray.put(302, new C7485a(302, "webm", 720, bVar5, 60, aVar3, true));
        sparseArray.put(308, new C7485a(308, "webm", DateTimeConstants.MINUTES_PER_DAY, bVar5, 60, aVar3, true));
        sparseArray.put(303, new C7485a(303, "webm", 1080, bVar5, 60, aVar3, true));
        sparseArray.put(315, new C7485a(315, "webm", 2160, bVar5, 60, aVar3, true));
        sparseArray.put(171, new C7485a(171, "webm", bVar4, aVar2, 128, true));
        C7485a.a aVar4 = C7485a.a.OPUS;
        sparseArray.put(249, new C7485a(249, "webm", bVar4, aVar4, 48, true));
        sparseArray.put(250, new C7485a(250, "webm", bVar4, aVar4, 64, true));
        sparseArray.put(251, new C7485a(251, "webm", bVar4, aVar4, 160, true));
        sparseArray.put(91, new C7485a(91, "mp4", 144, bVar3, aVar, 48, false, true));
        sparseArray.put(92, new C7485a(92, "mp4", 240, bVar3, aVar, 48, false, true));
        sparseArray.put(93, new C7485a(93, "mp4", 360, bVar3, aVar, 128, false, true));
        sparseArray.put(94, new C7485a(94, "mp4", 480, bVar3, aVar, 128, false, true));
        sparseArray.put(95, new C7485a(95, "mp4", 720, bVar3, aVar, 256, false, true));
        sparseArray.put(96, new C7485a(96, "mp4", 1080, bVar3, aVar, 256, false, true));
    }

    public AbstractAsyncTaskC7487c(Context context) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f32603h = reentrantLock;
        this.f32604i = reentrantLock.newCondition();
        this.f32596a = new WeakReference(context);
        this.f32601f = context.getCacheDir().getAbsolutePath();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private boolean m35155d(SparseArray sparseArray) throws Throwable {
        String str;
        int i8 = 1;
        if (f32582m != null && f32581l != null) {
            m35156e(sparseArray);
            return true;
        }
        String str2 = "https://youtube.com" + f32580k;
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.115 Safari/537.36");
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            try {
                StringBuilder sb = new StringBuilder("");
                while (true) {
                    String line = bufferedReader2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append(" ");
                }
                String string = sb.toString();
                bufferedReader2.close();
                httpURLConnection.disconnect();
                if (f32579j) {
                    Log.d("YouTubeExtractor", "Decipher FunctURL: " + str2);
                }
                Matcher matcher = f32577G.matcher(string);
                if (!matcher.find()) {
                    return false;
                }
                f32582m = matcher.group(1);
                if (f32579j) {
                    Log.d("YouTubeExtractor", "Decipher Functname: " + f32582m);
                }
                Matcher matcher2 = Pattern.compile("(var |\\s|,|;)" + f32582m.replace("$", "\\$") + "(=function\\((.{1,3})\\)\\{)").matcher(string);
                if (matcher2.find()) {
                    str = "var " + f32582m + matcher2.group(2);
                } else {
                    matcher2 = Pattern.compile("function " + f32582m.replace("$", "\\$") + "(\\((.{1,3})\\)\\{)").matcher(string);
                    if (!matcher2.find()) {
                        return false;
                    }
                    str = "function " + f32582m + matcher2.group(2);
                }
                int iEnd = matcher2.end();
                int i9 = 1;
                for (int i10 = iEnd; i10 < string.length(); i10++) {
                    if (i9 == 0 && iEnd + 5 < i10) {
                        str = str + string.substring(iEnd, i10) + ";";
                        break;
                    }
                    if (string.charAt(i10) == '{') {
                        i9++;
                    } else if (string.charAt(i10) == '}') {
                        i9--;
                    }
                }
                f32581l = str;
                Matcher matcher3 = f32574D.matcher(str);
                while (matcher3.find()) {
                    String str3 = "var " + matcher3.group(2) + "={";
                    if (!f32581l.contains(str3)) {
                        int iIndexOf = string.indexOf(str3) + str3.length();
                        int i11 = i8;
                        for (int i12 = iIndexOf; i12 < string.length(); i12++) {
                            if (i11 == 0) {
                                f32581l += str3 + string.substring(iIndexOf, i12) + ";";
                                break;
                            }
                            if (string.charAt(i12) == '{') {
                                i11++;
                            } else if (string.charAt(i12) == '}') {
                                i11--;
                            }
                        }
                        i8 = i11;
                    }
                }
                boolean z8 = i8;
                Matcher matcher4 = f32575E.matcher(str);
                while (matcher4.find()) {
                    String str4 = "function " + matcher4.group(2) + "(";
                    if (!f32581l.contains(str4)) {
                        int iIndexOf2 = string.indexOf(str4) + str4.length();
                        int i13 = 0;
                        for (int i14 = iIndexOf2; i14 < string.length(); i14++) {
                            if (i13 == 0 && iIndexOf2 + 5 < i14) {
                                f32581l += str4 + string.substring(iIndexOf2, i14) + ";";
                                break;
                            }
                            if (string.charAt(i14) == '{') {
                                i13++;
                            } else if (string.charAt(i14) == '}') {
                                i13--;
                            }
                        }
                    }
                }
                if (f32579j) {
                    Log.d("YouTubeExtractor", "Decipher Function: " + f32581l);
                }
                m35156e(sparseArray);
                m35160m();
                return z8;
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m35156e(SparseArray sparseArray) {
        Context context = (Context) this.f32596a.get();
        if (context == null) {
            return;
        }
        StringBuilder sb = new StringBuilder(f32581l + " function decipher(");
        sb.append("){return ");
        for (int i8 = 0; i8 < sparseArray.size(); i8++) {
            int iKeyAt = sparseArray.keyAt(i8);
            if (i8 < sparseArray.size() - 1) {
                sb.append(f32582m);
                sb.append("('");
                sb.append((String) sparseArray.get(iKeyAt));
                sb.append("')+\"\\n\"+");
            } else {
                sb.append(f32582m);
                sb.append("('");
                sb.append((String) sparseArray.get(iKeyAt));
                sb.append("')");
            }
        }
        sb.append("};decipher();");
        new Handler(Looper.getMainLooper()).post(new a(context, sb));
    }

    /* JADX INFO: renamed from: h */
    private SparseArray m35157h() throws Throwable {
        boolean z8;
        boolean z9;
        SparseArray sparseArray;
        String strGroup;
        String strDecode;
        String str = this.f32600e ? "http://" : "https://";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("www.youtube.com/get_video_info?video_id=");
        sb.append(this.f32597b);
        sb.append("&eurl=");
        sb.append(URLEncoder.encode("https://youtube.googleapis.com/v/" + this.f32597b, "UTF-8"));
        String string = sb.toString();
        URL url = new URL(string);
        if (f32579j) {
            Log.d("YouTubeExtractor", "infoUrl: " + string);
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.115 Safari/537.36");
        BufferedReader bufferedReader = null;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
            try {
                String line = bufferedReader2.readLine();
                bufferedReader2.close();
                httpURLConnection.disconnect();
                String strReplace = URLDecoder.decode(line, "UTF-8").replace("\\u0026", "&");
                m35158k(strReplace);
                if (!this.f32598c.m35151a()) {
                    if (f32572B.matcher(strReplace).find()) {
                        z8 = false;
                        z9 = true;
                    } else if (f32591v.matcher(strReplace).find()) {
                        z9 = false;
                        z8 = false;
                    } else {
                        z9 = false;
                        z8 = true;
                    }
                    if (z9 || z8) {
                        if (f32580k == null || f32581l == null || f32582m == null) {
                            m35159l();
                        }
                        if (f32579j) {
                            Log.d("YouTubeExtractor", "Get from youtube page");
                        }
                        HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://youtube.com/watch?v=" + this.f32597b).openConnection();
                        httpURLConnection2.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.115 Safari/537.36");
                        try {
                            BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                            try {
                                StringBuilder sb2 = new StringBuilder();
                                while (true) {
                                    String line2 = bufferedReader3.readLine();
                                    if (line2 == null) {
                                        break;
                                    }
                                    sb2.append(line2.replace("\\\"", "\""));
                                }
                                String string2 = sb2.toString();
                                bufferedReader3.close();
                                httpURLConnection2.disconnect();
                                SparseArray sparseArray2 = new SparseArray();
                                Matcher matcher = f32576F.matcher(string2);
                                if (matcher.find()) {
                                    String strReplace2 = matcher.group(0).replace("\\/", "/");
                                    String str2 = f32580k;
                                    if (str2 == null || !str2.equals(strReplace2)) {
                                        f32581l = null;
                                        f32582m = null;
                                    }
                                    f32580k = strReplace2;
                                }
                                strReplace = string2;
                                sparseArray = sparseArray2;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader2 = bufferedReader3;
                                bufferedReader2.close();
                                httpURLConnection2.disconnect();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } else {
                        sparseArray = null;
                    }
                    SparseArray sparseArray3 = new SparseArray();
                    Matcher matcher2 = z9 ? f32572B.matcher(strReplace) : f32571A.matcher(strReplace);
                    while (matcher2.find()) {
                        if (z9) {
                            String strGroup2 = matcher2.group(1);
                            Matcher matcher3 = f32573C.matcher(strGroup2);
                            if (matcher3.find()) {
                                strGroup = URLDecoder.decode(matcher3.group(1), "UTF-8");
                                Matcher matcher4 = f32595z.matcher(strGroup2);
                                if (matcher4.find()) {
                                    strDecode = URLDecoder.decode(matcher4.group(1), "UTF-8");
                                }
                            }
                        } else {
                            strGroup = matcher2.group(1);
                            strDecode = null;
                        }
                        Matcher matcher5 = f32594y.matcher(strGroup);
                        if (matcher5.find()) {
                            int i8 = Integer.parseInt(matcher5.group(1));
                            SparseArray sparseArray4 = f32578H;
                            if (sparseArray4.get(i8) == null) {
                                if (f32579j) {
                                    Log.d("YouTubeExtractor", "Itag not in list:" + i8);
                                }
                            } else if ((this.f32599d || !((C7485a) sparseArray4.get(i8)).m35150a().equals("webm")) && !strGroup.contains("&source=yt_otf&")) {
                                if (f32579j) {
                                    Log.d("YouTubeExtractor", "Itag found:" + i8);
                                }
                                if (strDecode != null) {
                                    sparseArray.append(i8, strDecode);
                                }
                                sparseArray3.put(i8, new C7488d((C7485a) sparseArray4.get(i8), strGroup));
                            }
                        }
                    }
                    if (sparseArray != null) {
                        if (f32579j) {
                            Log.d("YouTubeExtractor", "Decipher signatures: " + sparseArray.size() + ", videos: " + sparseArray3.size());
                        }
                        this.f32602g = null;
                        if (m35155d(sparseArray)) {
                            this.f32603h.lock();
                            try {
                                this.f32604i.await(7L, TimeUnit.SECONDS);
                                this.f32603h.unlock();
                            } catch (Throwable th3) {
                                this.f32603h.unlock();
                                throw th3;
                            }
                        }
                        String str3 = this.f32602g;
                        if (str3 == null) {
                            return null;
                        }
                        String[] strArrSplit = str3.split("\n");
                        for (int i9 = 0; i9 < sparseArray.size() && i9 < strArrSplit.length; i9++) {
                            int iKeyAt = sparseArray.keyAt(i9);
                            sparseArray3.put(iKeyAt, new C7488d((C7485a) f32578H.get(iKeyAt), ((C7488d) sparseArray3.get(iKeyAt)).m35164a() + "&sig=" + strArrSplit[i9]));
                        }
                    }
                    if (sparseArray3.size() != 0) {
                        return sparseArray3;
                    }
                    if (f32579j) {
                        Log.d("YouTubeExtractor", strReplace);
                    }
                    return null;
                }
                Matcher matcher6 = f32592w.matcher(strReplace);
                if (!matcher6.find()) {
                    return null;
                }
                String strDecode2 = URLDecoder.decode(matcher6.group(1), "UTF-8");
                SparseArray sparseArray5 = new SparseArray();
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) new URL(strDecode2).openConnection();
                httpURLConnection3.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/40.0.2214.115 Safari/537.36");
                try {
                    BufferedReader bufferedReader4 = new BufferedReader(new InputStreamReader(httpURLConnection3.getInputStream()));
                    while (true) {
                        try {
                            String line3 = bufferedReader4.readLine();
                            if (line3 == null) {
                                break;
                            }
                            if (line3.startsWith("https://") || line3.startsWith("http://")) {
                                Matcher matcher7 = f32593x.matcher(line3);
                                if (matcher7.find()) {
                                    int i10 = Integer.parseInt(matcher7.group(1));
                                    sparseArray5.put(i10, new C7488d((C7485a) f32578H.get(i10), line3));
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader4;
                            bufferedReader2.close();
                            httpURLConnection3.disconnect();
                            throw th;
                        }
                    }
                    bufferedReader4.close();
                    httpURLConnection3.disconnect();
                    if (sparseArray5.size() != 0) {
                        return sparseArray5;
                    }
                    if (f32579j) {
                        Log.d("YouTubeExtractor", strReplace);
                    }
                    return null;
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                bufferedReader = bufferedReader2;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m35158k(String str) {
        Matcher matcher = f32585p.matcher(str);
        String strGroup = matcher.find() ? matcher.group(1) : null;
        boolean zFind = f32592w.matcher(str).find();
        Matcher matcher2 = f32586q.matcher(str);
        String strGroup2 = matcher2.find() ? matcher2.group(1) : null;
        Matcher matcher3 = f32587r.matcher(str);
        String strGroup3 = matcher3.find() ? matcher3.group(1) : null;
        Matcher matcher4 = f32590u.matcher(str);
        String strGroup4 = matcher4.find() ? matcher4.group(1) : null;
        Matcher matcher5 = f32588s.matcher(str);
        long j8 = matcher5.find() ? Long.parseLong(matcher5.group(1)) : 0L;
        Matcher matcher6 = f32589t.matcher(str);
        this.f32598c = new C7486b(this.f32597b, strGroup, strGroup2, strGroup3, j8, matcher6.find() ? Long.parseLong(matcher6.group(1)) : 0L, zFind, strGroup4);
    }

    /* JADX INFO: renamed from: l */
    private void m35159l() throws Throwable {
        File file = new File(this.f32601f + "/decipher_js_funct");
        if (!file.exists() || System.currentTimeMillis() - file.lastModified() >= 1209600000) {
            return;
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
                    try {
                        f32580k = bufferedReader2.readLine();
                        f32582m = bufferedReader2.readLine();
                        f32581l = bufferedReader2.readLine();
                        bufferedReader2.close();
                    } catch (Exception e9) {
                        e = e9;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: m */
    private void m35160m() throws Throwable {
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(this.f32601f + "/decipher_js_funct")), "UTF-8"));
                    try {
                        bufferedWriter2.write(f32580k + "\n");
                        bufferedWriter2.write(f32582m + "\n");
                        bufferedWriter2.write(f32581l);
                        bufferedWriter2.close();
                    } catch (Exception e9) {
                        e = e9;
                        bufferedWriter = bufferedWriter2;
                        e.printStackTrace();
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedWriter = bufferedWriter2;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public SparseArray doInBackground(String... strArr) {
        this.f32597b = null;
        String str = strArr[0];
        if (str == null) {
            return null;
        }
        Matcher matcher = f32583n.matcher(str);
        if (matcher.find()) {
            this.f32597b = matcher.group(3);
        } else {
            Matcher matcher2 = f32584o.matcher(str);
            if (matcher2.find()) {
                this.f32597b = matcher2.group(3);
            } else if (str.matches("\\p{Graph}+?")) {
                this.f32597b = str;
            }
        }
        if (this.f32597b != null) {
            try {
                return m35157h();
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        } else {
            Log.e("YouTubeExtractor", "Wrong YouTube link format");
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public void m35162g(String str, boolean z8, boolean z9) {
        this.f32599d = z9;
        execute(str);
    }

    /* JADX INFO: renamed from: i */
    protected abstract void mo28838i(SparseArray sparseArray, C7486b c7486b);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(SparseArray sparseArray) {
        mo28838i(sparseArray, this.f32598c);
    }
}
