package com.s0und.s0undtv.eventSub;

import java.util.List;
import p096K5.InterfaceC1457c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public class EventSubLiveModel {

    @InterfaceC1457c("data")
    public List<DataDTO> data;

    @InterfaceC1457c("max_total_cost")
    public Integer maxTotalCost;

    @InterfaceC1457c("total")
    public Integer total;

    @InterfaceC1457c("total_cost")
    public Integer totalCost;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static class DataDTO {

        @InterfaceC1457c("condition")
        public ConditionDTO condition;

        @InterfaceC1457c("cost")
        public Integer cost;

        @InterfaceC1457c("created_at")
        public String createdAt;

        /* JADX INFO: renamed from: id */
        @InterfaceC1457c("id")
        public String f25383id;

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

            @InterfaceC1457c("broadcaster_user_id")
            public String broadcasterUserId;
        }

        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static class TransportDTO {

            @InterfaceC1457c("connected_at")
            public String connectedAt;

            @InterfaceC1457c("method")
            public String method;

            @InterfaceC1457c("session_id")
            public String sessionId;
        }
    }
}
