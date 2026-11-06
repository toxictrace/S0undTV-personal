package p256c;

import appapis.queryfiles.AppApis;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: c.a */
/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes.dex */
public class C4315a extends Thread {

    /* JADX INFO: renamed from: A */
    public static String f20133A = "200";

    /* JADX INFO: renamed from: B */
    public static String f20134B = "404";

    /* JADX INFO: renamed from: C */
    public static final Pattern f20135C = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);

    /* JADX INFO: renamed from: D */
    public static final Pattern f20136D = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);

    /* JADX INFO: renamed from: E */
    public static final Pattern f20137E = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");

    /* JADX INFO: renamed from: F */
    public static final Pattern f20138F = Pattern.compile("Content-Length:", 2);

    /* JADX INFO: renamed from: G */
    public static final Pattern f20139G = Pattern.compile("User-Agent:", 2);

    /* JADX INFO: renamed from: H */
    public static final Pattern f20140H = Pattern.compile("Host:", 2);

    /* JADX INFO: renamed from: I */
    public static final Pattern f20141I = Pattern.compile("Connection:", 2);

    /* JADX INFO: renamed from: J */
    public static final Pattern f20142J = Pattern.compile("Accept-Encoding:", 2);

    /* JADX INFO: renamed from: K */
    private static final Pattern f20143K = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);

    /* JADX INFO: renamed from: L */
    private static final Pattern f20144L = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

    /* JADX INFO: renamed from: M */
    private static final Pattern f20145M = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

    /* JADX INFO: renamed from: N */
    public static String f20146N = "/";

    /* JADX INFO: renamed from: O */
    public static String f20147O = "localhost";

    /* JADX INFO: renamed from: P */
    public static int f20148P = 9000;

    /* JADX INFO: renamed from: Q */
    public static boolean f20149Q = true;

    /* JADX INFO: renamed from: R */
    public static String f20150R = "index.html";

    /* JADX INFO: renamed from: S */
    static Hashtable f20151S = new Hashtable();

    /* JADX INFO: renamed from: y */
    private static ServerSocket f20152y = null;

    /* JADX INFO: renamed from: z */
    public static String f20153z = "text/html";

    /* JADX INFO: renamed from: n */
    private final Map f20154n = new HashMap();

    /* JADX INFO: renamed from: o */
    private String f20155o = "";

    /* JADX INFO: renamed from: p */
    private String f20156p = "";

    /* JADX INFO: renamed from: q */
    private String f20157q = "";

    /* JADX INFO: renamed from: r */
    private String f20158r = "";

    /* JADX INFO: renamed from: s */
    private String f20159s = "200";

    /* JADX INFO: renamed from: t */
    private boolean f20160t = true;

    /* JADX INFO: renamed from: u */
    private String f20161u = "Firefly http server v0.1";

    /* JADX INFO: renamed from: v */
    private String f20162v = "GET";

    /* JADX INFO: renamed from: w */
    private String f20163w = "HTTP/1.1";

    /* JADX INFO: renamed from: x */
    public b f20164x;

    /* JADX INFO: renamed from: c.a$a */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class a extends Thread {

        /* JADX INFO: renamed from: n */
        protected Socket f20165n;

        /* JADX INFO: renamed from: o */
        protected boolean f20166o = true;

        public a(Socket socket) {
            this.f20165n = socket;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            DataInputStream dataInputStream;
            DataOutputStream dataOutputStream;
            try {
                if (this.f20165n.isConnected()) {
                    dataInputStream = new DataInputStream(this.f20165n.getInputStream());
                    dataOutputStream = new DataOutputStream(this.f20165n.getOutputStream());
                } else {
                    dataInputStream = null;
                    dataOutputStream = null;
                }
                byte[] bArr = new byte[1500];
                while (dataInputStream.read(bArr) != -1) {
                    String[] strArrSplit = new String(bArr).trim().split("\\r?\\n");
                    int i8 = 0;
                    String[] strArrSplit2 = strArrSplit[0].split(" ");
                    if (strArrSplit2.length == 3) {
                        C4315a.this.m22642o(strArrSplit2[0]);
                        C4315a.this.m22641n(strArrSplit2[2]);
                    }
                    String strSubstring = "";
                    int i9 = 0;
                    String strTrim = "0";
                    String str = "";
                    while (i9 < strArrSplit.length) {
                        String strTrim2 = strArrSplit[i9].trim();
                        if (C4315a.f20138F.matcher(strTrim2).find()) {
                            strTrim = strTrim2.split(":")[1].trim();
                        } else if (C4315a.f20136D.matcher(strTrim2).find()) {
                            strTrim2.split(":")[1].getClass();
                        } else if (C4315a.f20141I.matcher(strTrim2).find()) {
                            strTrim2.split(":")[1].getClass();
                        } else if (C4315a.f20140H.matcher(strTrim2).find()) {
                            strTrim2.split(":")[1].getClass();
                        } else if (C4315a.f20139G.matcher(strTrim2).find()) {
                            String[] strArrSplit3 = strTrim2.split(":");
                            int length = strArrSplit3.length;
                            for (int i10 = i8; i10 < length; i10++) {
                                String str2 = strArrSplit3[i10];
                                if (!str2.equalsIgnoreCase("User-Agent:")) {
                                    str = str + str2.trim();
                                }
                            }
                        } else if (C4315a.f20142J.matcher(strTrim2).find()) {
                            strTrim2.split(":")[1].getClass();
                        }
                        i9++;
                        i8 = 0;
                    }
                    if (!C4315a.this.f20162v.equals("")) {
                        if (C4315a.this.f20162v.equalsIgnoreCase("POST") && !strTrim.equals("0")) {
                            strSubstring = strArrSplit[strArrSplit.length - 1];
                            if (strSubstring.length() > 0 && strTrim.length() > 0) {
                                strSubstring = strSubstring.substring(0, Integer.valueOf(strTrim).intValue());
                            }
                        }
                        String str3 = strArrSplit2[1];
                        if (str3 != null) {
                            C4315a.this.m22638j(dataOutputStream, str3, strSubstring);
                        }
                    }
                }
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: c.a$b */
    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo22643a(String str);
    }

    public C4315a(String str, int i8, b bVar) throws SocketException {
        f20151S.put("js", "application/javascript");
        f20151S.put("php", "text/html");
        f20151S.put("java", "text/html");
        f20151S.put("json", "application/json");
        f20151S.put("png", "image/png");
        f20151S.put("jpg", "image/jpeg");
        f20151S.put("html", "text/html");
        f20151S.put("css", "text/css");
        f20151S.put("mp4", "video/mp4");
        f20151S.put("mov", "video/quicktime");
        f20151S.put("wmv", "video/x-ms-wmv");
        ServerSocket serverSocket = new ServerSocket(i8, 100, InetAddress.getByName(str));
        f20152y = serverSocket;
        serverSocket.setSoTimeout(5000);
        this.f20164x = bVar;
    }

    /* JADX INFO: renamed from: b */
    private void m22625b(DataOutputStream dataOutputStream, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        Charset charset = StandardCharsets.UTF_8;
        PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(dataOutputStream, charset)), false);
        String strValueOf = String.valueOf(str.getBytes(charset).length);
        printWriter.append("HTTP/1.1 ").append((CharSequence) this.f20159s).append(" \r\n");
        String str2 = f20153z;
        if (str2 != null) {
            if (str2.startsWith("text/") && !str2.contains("charset")) {
                str2 = str2 + "; charset=utf-8";
            }
            m22637i(printWriter, "Content-Type", str2);
        }
        m22637i(printWriter, "Date", simpleDateFormat.format(new Date()));
        m22637i(printWriter, "Connection", this.f20160t ? "keep-alive" : "close");
        m22637i(printWriter, "Content-Length", strValueOf);
        m22637i(printWriter, "Server", this.f20161u);
        printWriter.append("\r\n");
        printWriter.append((CharSequence) str);
        printWriter.flush();
    }

    /* JADX INFO: renamed from: c */
    private void m22626c(DataOutputStream dataOutputStream, String str, byte[] bArr) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(dataOutputStream)), false);
            printWriter.append("HTTP/1.1 ").append((CharSequence) this.f20159s).append(" \r\n");
            String str2 = f20153z;
            if (str2 != null) {
                m22637i(printWriter, "Content-Type", str2);
            }
            m22637i(printWriter, "Date", simpleDateFormat.format(new Date()));
            m22637i(printWriter, "Connection", this.f20160t ? "keep-alive" : "close");
            m22637i(printWriter, "Content-Length", str);
            m22637i(printWriter, "Server", this.f20161u);
            printWriter.append("\r\n");
            printWriter.flush();
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m22627d(String str) {
        String strM22633s = m22633s(str);
        return strM22633s != null ? strM22633s : "text/plain";
    }

    /* JADX INFO: renamed from: g */
    public static void m22628g(String str, int i8, String str2) {
        f20147O = str;
        f20148P = i8;
        f20146N = str2;
        m22629m();
    }

    /* JADX INFO: renamed from: m */
    public static void m22629m() {
        boolean z8 = false;
        try {
            File file = new File(f20146N);
            if (file.isDirectory()) {
                boolean z9 = false;
                for (File file2 : file.listFiles()) {
                    try {
                        if (file2.getName().split("\\.")[0].equalsIgnoreCase("index")) {
                            f20150R = file2.getName();
                            z9 = true;
                        }
                    } catch (Exception unused) {
                    }
                }
                z8 = z9;
            }
        } catch (Exception unused2) {
        }
        if (z8) {
            return;
        }
        System.out.println("Index file not found !");
    }

    /* JADX INFO: renamed from: p */
    public static HashMap m22630p(String str) {
        int i8;
        try {
            HashMap map = new HashMap();
            for (String str2 : str.split("&")) {
                int iIndexOf = str2.indexOf("=");
                String strDecode = iIndexOf > 0 ? URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8") : str2;
                if (!map.containsKey(strDecode)) {
                    map.put(strDecode, "");
                }
                map.put(strDecode, (iIndexOf <= 0 || str2.length() <= (i8 = iIndexOf + 1)) ? null : URLDecoder.decode(str2.substring(i8), "UTF-8"));
            }
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m22631q(String str, int i8, String str2, b bVar) {
        try {
            f20149Q = true;
            m22628g(str, i8, str2);
            new C4315a(f20147O, f20148P, bVar).start();
            System.out.println("Server Started !");
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m22632r() {
        if (f20149Q) {
            try {
                f20149Q = false;
                f20152y.close();
                System.out.println("Server stopped running !");
            } catch (Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m22633s(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf == -1) {
            return null;
        }
        String str2 = (String) f20151S.get(str.substring(iLastIndexOf + 1));
        if (str2 != null) {
            return str2;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public URL m22634e(String str) {
        try {
            return new URL(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m22635f(String str, HashMap map) {
        try {
            int i8 = AppApis.f19820a;
            Object objNewInstance = AppApis.class.newInstance();
            Method method = objNewInstance.getClass().getMethod(str, HashMap.class);
            this.f20159s = f20133A;
            return method.invoke(objNewInstance, map).toString();
        } catch (Exception e9) {
            e9.printStackTrace();
            return m22636h();
        }
    }

    /* JADX INFO: renamed from: h */
    public String m22636h() {
        this.f20159s = f20134B;
        f20153z = "text/html";
        return "<!DOCTYPE html><html><head><title>Page not found | Firefly web server</title></head><body><h3>Requested page not found</h3></body></html>";
    }

    /* JADX INFO: renamed from: i */
    protected void m22637i(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    /* JADX INFO: renamed from: j */
    public void m22638j(DataOutputStream dataOutputStream, String str, String str2) {
        str.getClass();
        if (str.equals("/")) {
            f20153z = "text/html";
            m22625b(dataOutputStream, m22639k(f20146N + "/" + f20150R));
            return;
        }
        if (str.equals("/token")) {
            b bVar = this.f20164x;
            if (bVar != null) {
                bVar.mo22643a(str2);
                return;
            }
            return;
        }
        System.out.println("url location -> " + str);
        URL urlM22634e = m22634e("http://localhost" + str);
        String[] strArrSplit = urlM22634e.getPath().split("/");
        String path = urlM22634e.getPath();
        if (strArrSplit.length > 1) {
            String str3 = strArrSplit[strArrSplit.length - 1];
            HashMap mapM22630p = m22630p(urlM22634e.getQuery());
            if (this.f20162v.equals("POST")) {
                if (mapM22630p == null) {
                    mapM22630p = new HashMap();
                }
                mapM22630p.put("_POST", str2);
            }
            String strM22627d = m22627d(str3);
            f20153z = strM22627d;
            if (strM22627d.equals("text/plain")) {
                m22625b(dataOutputStream, m22635f(str3, mapM22630p));
                return;
            }
            if (!f20153z.equals("image/jpeg") && !f20153z.equals("image/png") && !f20153z.equals("video/mp4")) {
                String strM22639k = m22639k(f20146N + path);
                if (strM22639k.equals("")) {
                    m22636h();
                    return;
                } else {
                    m22625b(dataOutputStream, strM22639k);
                    return;
                }
            }
            byte[] bArrM22640l = m22640l(f20146N + path, f20153z);
            if (bArrM22640l == null) {
                m22636h();
                return;
            }
            m22626c(dataOutputStream, bArrM22640l.length + "", bArrM22640l);
        }
    }

    /* JADX INFO: renamed from: k */
    public String m22639k(String str) {
        try {
            if (!new File(str).exists()) {
                m22636h();
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            StringBuilder sb = new StringBuilder();
            for (byte[] bArr = new byte[10]; fileInputStream.read(bArr) != -1; bArr = new byte[10]) {
                sb.append(new String(bArr));
            }
            fileInputStream.close();
            return sb.toString();
        } catch (Exception unused) {
            m22636h();
            return "";
        }
    }

    /* JADX INFO: renamed from: l */
    public byte[] m22640l(String str, String str2) {
        try {
            if (!new File(str).exists()) {
                return null;
            }
            if (!str2.equalsIgnoreCase("image/png") && !str2.equalsIgnoreCase("image/jpeg") && !str2.equalsIgnoreCase("image/gif") && !str2.equalsIgnoreCase("image/jpg")) {
                return null;
            }
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[fileInputStream.available()];
            while (fileInputStream.read(bArr) != -1) {
            }
            fileInputStream.close();
            return bArr;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    public void m22641n(String str) {
        this.f20163w = str;
    }

    /* JADX INFO: renamed from: o */
    public void m22642o(String str) {
        this.f20162v = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (f20149Q) {
            try {
                new a(f20152y.accept()).start();
            } catch (SocketTimeoutException | IOException unused) {
            }
        }
    }
}
