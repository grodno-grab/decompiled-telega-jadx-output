package tech.kwik.core.send;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.common.PnSpace;
import tech.kwik.core.frame.QuicFrame;

/* JADX INFO: loaded from: classes5.dex */
public interface Sender {
    public static final Consumer NO_RETRANSMIT = new Consumer() { // from class: tech.kwik.core.send.Sender$$ExternalSyntheticLambda0
        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            Sender.lambda$static$0((QuicFrame) obj);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(QuicFrame quicFrame) {
    }

    void flush();

    void send(Function function, int i, EncryptionLevel encryptionLevel, Consumer consumer);

    void send(QuicFrame quicFrame, EncryptionLevel encryptionLevel, Consumer consumer);

    void sendAck(PnSpace pnSpace, int i);

    void sendProbe(List list, EncryptionLevel encryptionLevel);
}
