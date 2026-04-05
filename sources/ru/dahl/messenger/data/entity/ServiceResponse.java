package ru.dahl.messenger.data.entity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ServiceResponse {
    private final Config config;
    private final Service service;

    public static /* synthetic */ ServiceResponse copy$default(ServiceResponse serviceResponse, Service service, Config config, int i, Object obj) {
        if ((i & 1) != 0) {
            service = serviceResponse.service;
        }
        if ((i & 2) != 0) {
            config = serviceResponse.config;
        }
        return serviceResponse.copy(service, config);
    }

    public final Service component1() {
        return this.service;
    }

    public final Config component2() {
        return this.config;
    }

    public final ServiceResponse copy(Service service, Config config) {
        Intrinsics.checkNotNullParameter(service, "service");
        return new ServiceResponse(service, config);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ServiceResponse)) {
            return false;
        }
        ServiceResponse serviceResponse = (ServiceResponse) obj;
        return Intrinsics.areEqual(this.service, serviceResponse.service) && Intrinsics.areEqual(this.config, serviceResponse.config);
    }

    public int hashCode() {
        int iHashCode = this.service.hashCode() * 31;
        Config config = this.config;
        return iHashCode + (config == null ? 0 : config.hashCode());
    }

    public String toString() {
        return "ServiceResponse(service=" + this.service + ", config=" + this.config + ")";
    }

    public ServiceResponse(Service service, Config config) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
        this.config = config;
    }

    public final Service getService() {
        return this.service;
    }

    public final Config getConfig() {
        return this.config;
    }
}
