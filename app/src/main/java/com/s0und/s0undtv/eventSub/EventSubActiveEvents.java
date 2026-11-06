package com.s0und.s0undtv.eventSub;

import java.util.List;
import p096K5.InterfaceC1457c;

/* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
/* JADX INFO: loaded from: classes2.dex */
public final class EventSubActiveEvents {

    @InterfaceC1457c("data")
    private List<DataDTO> data;

    @InterfaceC1457c("max_total_cost")
    private Integer maxTotalCost;

    @InterfaceC1457c("total")
    private Integer total;

    @InterfaceC1457c("total_cost")
    private Integer totalCost;

    /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
    public static final class DataDTO {

        @InterfaceC1457c("condition")
        private ConditionDTO condition;

        @InterfaceC1457c("cost")
        private Integer cost;

        @InterfaceC1457c("created_at")
        private String createdAt;

        /* JADX INFO: renamed from: id */
        @InterfaceC1457c("id")
        private String f25382id;

        @InterfaceC1457c("status")
        private String status;

        @InterfaceC1457c("transport")
        private TransportDTO transport;

        @InterfaceC1457c("type")
        private String type;

        @InterfaceC1457c("version")
        private String version;

        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class ConditionDTO {

            @InterfaceC1457c("from_broadcaster_user_id")
            private String fromBroadcasterUserId;

            @InterfaceC1457c("to_broadcaster_user_id")
            private String toBroadcasterUserId;

            public final String getFromBroadcasterUserId() {
                return this.fromBroadcasterUserId;
            }

            public final String getToBroadcasterUserId() {
                return this.toBroadcasterUserId;
            }

            public final void setFromBroadcasterUserId(String str) {
                this.fromBroadcasterUserId = str;
            }

            public final void setToBroadcasterUserId(String str) {
                this.toBroadcasterUserId = str;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-288452cfc58b8e65a6f3689b191c972162b5af6c7039568f0ae89966c4dd1624 */
        public static final class TransportDTO {

            @InterfaceC1457c("connected_at")
            private String connectedAt;

            @InterfaceC1457c("disconnected_at")
            private String disconnectedAt;

            @InterfaceC1457c("method")
            private String method;

            @InterfaceC1457c("session_id")
            private String sessionId;

            public final String getConnectedAt() {
                return this.connectedAt;
            }

            public final String getDisconnectedAt() {
                return this.disconnectedAt;
            }

            public final String getMethod() {
                return this.method;
            }

            public final String getSessionId() {
                return this.sessionId;
            }

            public final void setConnectedAt(String str) {
                this.connectedAt = str;
            }

            public final void setDisconnectedAt(String str) {
                this.disconnectedAt = str;
            }

            public final void setMethod(String str) {
                this.method = str;
            }

            public final void setSessionId(String str) {
                this.sessionId = str;
            }
        }

        public final ConditionDTO getCondition() {
            return this.condition;
        }

        public final Integer getCost() {
            return this.cost;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getId() {
            return this.f25382id;
        }

        public final String getStatus() {
            return this.status;
        }

        public final TransportDTO getTransport() {
            return this.transport;
        }

        public final String getType() {
            return this.type;
        }

        public final String getVersion() {
            return this.version;
        }

        public final void setCondition(ConditionDTO conditionDTO) {
            this.condition = conditionDTO;
        }

        public final void setCost(Integer num) {
            this.cost = num;
        }

        public final void setCreatedAt(String str) {
            this.createdAt = str;
        }

        public final void setId(String str) {
            this.f25382id = str;
        }

        public final void setStatus(String str) {
            this.status = str;
        }

        public final void setTransport(TransportDTO transportDTO) {
            this.transport = transportDTO;
        }

        public final void setType(String str) {
            this.type = str;
        }

        public final void setVersion(String str) {
            this.version = str;
        }
    }

    public final List<DataDTO> getData() {
        return this.data;
    }

    public final Integer getMaxTotalCost() {
        return this.maxTotalCost;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final Integer getTotalCost() {
        return this.totalCost;
    }

    public final void setData(List<DataDTO> list) {
        this.data = list;
    }

    public final void setMaxTotalCost(Integer num) {
        this.maxTotalCost = num;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }

    public final void setTotalCost(Integer num) {
        this.totalCost = num;
    }
}
