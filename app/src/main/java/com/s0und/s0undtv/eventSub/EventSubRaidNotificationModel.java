package com.s0und.s0undtv.eventSub;

import p096K5.InterfaceC1457c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class EventSubRaidNotificationModel {

    @InterfaceC1457c("metadata")
    public MetadataDTO metadata;

    @InterfaceC1457c("payload")
    public PayloadDTO payload;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class MetadataDTO {

        @InterfaceC1457c("message_id")
        public String messageId;

        @InterfaceC1457c("message_timestamp")
        public String messageTimestamp;

        @InterfaceC1457c("message_type")
        public String messageType;

        @InterfaceC1457c("subscription_type")
        public String subscriptionType;

        @InterfaceC1457c("subscription_version")
        public String subscriptionVersion;
    }

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class PayloadDTO {

        @InterfaceC1457c("event")
        public EventDTO event;

        @InterfaceC1457c("subscription")
        public SubscriptionDTO subscription;

        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class EventDTO {

            @InterfaceC1457c("from_broadcaster_user_id")
            public String fromBroadcasterUserId;

            @InterfaceC1457c("from_broadcaster_user_login")
            public String fromBroadcasterUserLogin;

            @InterfaceC1457c("from_broadcaster_user_name")
            public String fromBroadcasterUserName;

            @InterfaceC1457c("to_broadcaster_user_id")
            public String toBroadcasterUserId;

            @InterfaceC1457c("to_broadcaster_user_login")
            public String toBroadcasterUserLogin;

            @InterfaceC1457c("to_broadcaster_user_name")
            public String toBroadcasterUserName;

            @InterfaceC1457c("viewers")
            public Integer viewers;
        }

        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class SubscriptionDTO {

            @InterfaceC1457c("condition")
            public ConditionDTO condition;

            @InterfaceC1457c("cost")
            public Integer cost;

            @InterfaceC1457c("created_at")
            public String createdAt;

            /* JADX INFO: renamed from: id */
            @InterfaceC1457c("id")
            public String f25384id;

            @InterfaceC1457c("status")
            public String status;

            @InterfaceC1457c("transport")
            public TransportDTO transport;

            @InterfaceC1457c("type")
            public String type;

            @InterfaceC1457c("version")
            public String version;

            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static class ConditionDTO {

                @InterfaceC1457c("from_broadcaster_user_id")
                public String fromBroadcasterUserId;

                @InterfaceC1457c("to_broadcaster_user_id")
                public String toBroadcasterUserId;
            }

            /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
            public static class TransportDTO {

                @InterfaceC1457c("method")
                public String method;

                @InterfaceC1457c("session_id")
                public String sessionId;
            }
        }
    }
}
