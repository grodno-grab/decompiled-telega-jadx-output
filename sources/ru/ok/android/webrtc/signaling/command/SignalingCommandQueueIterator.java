package ru.ok.android.webrtc.signaling.command;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: loaded from: classes5.dex */
public class SignalingCommandQueueIterator {
    public final List a;
    public final RTCLog b;
    public final Function2 c;
    public int d;

    public static class CommandsQueueItem {
        public final SignalingCommand a;
        public final long b;

        public CommandsQueueItem(SignalingCommand command, long j) {
            Intrinsics.checkNotNullParameter(command, "command");
            this.a = command;
            this.b = j;
        }

        public final SignalingCommand getCommand() {
            return this.a;
        }

        public long getSeq() {
            return this.b;
        }

        public abstract void onDiscard();
    }

    public SignalingCommandQueueIterator(List list, RTCLog log, Function2 createItem) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(createItem, "createItem");
        this.a = list;
        this.b = log;
        this.c = createItem;
        this.d = list.size();
    }

    public final boolean hasNext() {
        return this.d > 0;
    }

    public final CommandsQueueItem next() {
        int i = this.d;
        if (i <= 0) {
            throw new IndexOutOfBoundsException("No more elements in the list");
        }
        int i2 = i - 1;
        this.d = i2;
        return (CommandsQueueItem) this.a.get(i2);
    }

    public final boolean replace(SignalingCommand command) {
        String strOptString;
        Intrinsics.checkNotNullParameter(command, "command");
        CommandsQueueItem commandsQueueItem = (CommandsQueueItem) this.a.get(this.d);
        CommandsQueueItem commandsQueueItem2 = (CommandsQueueItem) this.c.invoke(command, Long.valueOf(commandsQueueItem.getSeq()));
        if (commandsQueueItem2 == null) {
            return false;
        }
        try {
            commandsQueueItem.onDiscard();
        } catch (Throwable th) {
            RTCLog rTCLog = this.b;
            SignalingCommand command2 = commandsQueueItem.getCommand();
            Intrinsics.checkNotNullParameter(command2, "command");
            try {
                strOptString = command2.extractParams().optString("command");
                Intrinsics.checkNotNull(strOptString);
            } catch (JSONException unused) {
                strOptString = "";
            }
            rTCLog.logException("SignalingCommandQueueIterator", "Error on discard command " + strOptString, th);
        }
        this.a.set(this.d, commandsQueueItem2);
        return true;
    }
}
