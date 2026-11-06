package com.s0und.s0undtv.eventSub;

import p096K5.InterfaceC1457c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class EventSubWelcomeModel {

    @InterfaceC1457c("metadata")
    public MetadataDTO metadata;

    @InterfaceC1457c("payload")
    public PayloadDTO payload;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class MetadataDTO {

        @InterfaceC1457c("message_id")
        public String messageId;

        @InterfaceC1457c("message_timestamp")
        public String messageTimestamp;

        @InterfaceC1457c("message_type")
        public String messageType;

        public MetadataDTO() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public class PayloadDTO {

        @InterfaceC1457c("session")
        public SessionDTO session;

        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public class SessionDTO {

            @InterfaceC1457c("connected_at")
            public String connectedAt;

            /* JADX INFO: renamed from: id */
            @InterfaceC1457c("id")
            public String f25385id;

            @InterfaceC1457c("keepalive_timeout_seconds")
            public Integer keepaliveTimeoutSeconds;

            @InterfaceC1457c("reconnect_url")
            public Object reconnectUrl;

            @InterfaceC1457c("status")
            public String status;

            public SessionDTO() {
            }
        }

        public PayloadDTO() {
        }
    }
}
