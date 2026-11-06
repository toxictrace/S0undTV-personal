package com.s0und.s0undtv.activities;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.s0und.s0undtv.AbstractC5768b;
import com.s0und.s0undtv.AbstractC5842n;
import com.s0und.s0undtv.AbstractC5843o;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import p115M6.AbstractC1617G;
import p115M6.AbstractC1640c;
import p115M6.AbstractC1642e;
import p115M6.C1635Z;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class DebugActivity extends Activity {

    /* JADX INFO: renamed from: n */
    ListView f24918n;

    /* JADX INFO: renamed from: o */
    ListView f24919o;

    /* JADX INFO: renamed from: p */
    ListView f24920p;

    /* JADX INFO: renamed from: q */
    ListView f24921q;

    /* JADX INFO: renamed from: a */
    private void m28475a() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("Version name: beta_147");
        arrayList.add("Version code: 147");
        arrayList.add("User ID: " + AbstractC1640c.f7085f);
        arrayList.add("Build type: " + "release".toUpperCase());
        arrayList.add("Build time: " + AbstractC5768b.f25360b.toString());
        arrayList.add("Build branch: beta (88ee1f9b)");
        arrayList.add("Build variant: standalone");
        this.f24918n.setAdapter((ListAdapter) new ArrayAdapter(this, AbstractC5843o.f25967A, arrayList));
    }

    /* JADX INFO: renamed from: b */
    private void m28476b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("Brand: " + Build.BRAND);
        arrayList.add("Model: " + Build.MODEL);
        arrayList.add("Device: " + Build.DEVICE);
        arrayList.add("SDK: " + Build.VERSION.SDK_INT);
        arrayList.add("Android " + Build.VERSION.RELEASE);
        arrayList.add("Security patch: " + Build.VERSION.SECURITY_PATCH);
        arrayList.add(Build.DISPLAY);
        arrayList.add(Build.HOST);
        arrayList.add(Build.ID);
        this.f24920p.setAdapter((ListAdapter) new ArrayAdapter(this, AbstractC5843o.f25967A, arrayList));
    }

    /* JADX INFO: renamed from: c */
    private void m28477c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("Connection Type: " + m28479e());
        arrayList.addAll(m28478d());
        this.f24919o.setAdapter((ListAdapter) new ArrayAdapter(this, AbstractC5843o.f25967A, arrayList));
    }

    /* JADX INFO: renamed from: d */
    private List m28478d() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        arrayList.add(networkInterfaceNextElement.getName() + " - " + inetAddressNextElement.getHostAddress());
                    }
                }
            }
            return arrayList;
        } catch (SocketException e9) {
            AbstractC1642e.m7753b(e9);
            e9.printStackTrace();
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: e */
    private String m28479e() {
        try {
            return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo().getTypeName();
        } catch (Exception e9) {
            e9.printStackTrace();
            AbstractC1642e.m7753b(e9);
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    private void m28480f() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("Server ads: " + AbstractC1640c.f7075Y);
        arrayList.add("Show ads: " + AbstractC1640c.f7076Z);
        arrayList.add("Platform: " + AbstractC1640c.f7078a0);
        arrayList.add("Player type: " + AbstractC1640c.f7080b0);
        arrayList.add("Param: " + AbstractC1640c.f7082c0);
        this.f24921q.setAdapter((ListAdapter) new ArrayAdapter(this, AbstractC5843o.f25967A, arrayList));
    }

    /* JADX INFO: renamed from: g */
    private void m28481g() {
        m28475a();
        m28476b();
        m28477c();
        m28480f();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(AbstractC1617G.m7609d(context));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTheme(C1635Z.m7695i());
        C1635Z.m7688a(this);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(128);
        if (Build.VERSION.SDK_INT >= 28) {
            getWindow().setFlags(512, 512);
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        getWindow().requestFeature(13);
        getWindow().requestFeature(12);
        setContentView(AbstractC5843o.f25984e);
        this.f24918n = (ListView) findViewById(AbstractC5842n.f25816O);
        this.f24919o = (ListView) findViewById(AbstractC5842n.f25822Q);
        this.f24920p = (ListView) findViewById(AbstractC5842n.f25819P);
        this.f24921q = (ListView) findViewById(AbstractC5842n.f25825R);
        m28481g();
    }
}
