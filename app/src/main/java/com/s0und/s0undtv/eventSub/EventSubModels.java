package com.s0und.s0undtv.eventSub;

import com.google.gson.C5675j;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class EventSubModels {
    public static String VERSION = "1";

    public static String getRaidSub(String str, String str2) {
        C5675j c5675j = new C5675j();
        c5675j.m28316A("type", "channel.raid");
        c5675j.m28316A("version", VERSION);
        C5675j c5675j2 = new C5675j();
        c5675j2.m28316A("from_broadcaster_user_id", str);
        c5675j.m28322y("condition", c5675j2);
        C5675j c5675j3 = new C5675j();
        c5675j3.m28316A("method", "websocket");
        c5675j3.m28316A("session_id", str2);
        c5675j.m28322y("transport", c5675j3);
        return c5675j.toString();
    }
}
