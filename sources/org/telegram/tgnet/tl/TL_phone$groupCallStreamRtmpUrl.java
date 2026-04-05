package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_phone$groupCallStreamRtmpUrl extends TLObject {
    public String key;
    public String url;

    public static TL_phone$groupCallStreamRtmpUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_phone$groupCallStreamRtmpUrl) TLObject.TLdeserialize(TL_phone$groupCallStreamRtmpUrl.class, 767505458 != i ? null : new TL_phone$groupCallStreamRtmpUrl(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
        this.key = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(767505458);
        outputSerializedData.writeString(this.url);
        outputSerializedData.writeString(this.key);
    }
}
