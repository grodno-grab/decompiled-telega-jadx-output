package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_bots$BotMenuButton extends TLObject {
    public static TL_bots$BotMenuButton TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_bots$TL_botMenuButton;
        if (i == -944407322) {
            tL_bots$TL_botMenuButton = new TL_bots$TL_botMenuButton();
        } else if (i != 1113113093) {
            tL_bots$TL_botMenuButton = i != 1966318984 ? null : new TL_bots$BotMenuButton() { // from class: org.telegram.tgnet.tl.TL_bots$TL_botMenuButtonDefault
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(1966318984);
                }
            };
        } else {
            tL_bots$TL_botMenuButton = new TL_bots$BotMenuButton() { // from class: org.telegram.tgnet.tl.TL_bots$TL_botMenuButtonCommands
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(1113113093);
                }
            };
        }
        return (TL_bots$BotMenuButton) TLObject.TLdeserialize(TL_bots$BotMenuButton.class, tL_bots$TL_botMenuButton, inputSerializedData, i, z);
    }
}
