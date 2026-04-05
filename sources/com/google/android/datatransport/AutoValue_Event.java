package com.google.android.datatransport;

/* JADX INFO: loaded from: classes.dex */
final class AutoValue_Event extends Event {
    private final Integer code;
    private final Object payload;
    private final Priority priority;

    @Override // com.google.android.datatransport.Event
    public EventContext getEventContext() {
        return null;
    }

    @Override // com.google.android.datatransport.Event
    public ProductData getProductData() {
        return null;
    }

    AutoValue_Event(Integer num, Object obj, Priority priority, ProductData productData, EventContext eventContext) {
        this.code = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.payload = obj;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.priority = priority;
    }

    @Override // com.google.android.datatransport.Event
    public Integer getCode() {
        return this.code;
    }

    @Override // com.google.android.datatransport.Event
    public Object getPayload() {
        return this.payload;
    }

    @Override // com.google.android.datatransport.Event
    public Priority getPriority() {
        return this.priority;
    }

    public String toString() {
        return "Event{code=" + this.code + ", payload=" + this.payload + ", priority=" + this.priority + ", productData=" + ((Object) null) + ", eventContext=" + ((Object) null) + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Event)) {
            return false;
        }
        Event event = (Event) obj;
        Integer num = this.code;
        if (num != null ? num.equals(event.getCode()) : event.getCode() == null) {
            if (this.payload.equals(event.getPayload()) && this.priority.equals(event.getPriority())) {
                event.getProductData();
                event.getEventContext();
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.code;
        return ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.payload.hashCode()) * 1000003) ^ this.priority.hashCode()) * (-721379959);
    }
}
