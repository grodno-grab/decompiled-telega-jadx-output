package ru.ok.android.webrtc.signaling.command.merge;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;
import ru.ok.android.webrtc.signaling.command.SignalingCommandChangeMediaSettings;
import ru.ok.android.webrtc.signaling.command.SignalingCommandQueueIterator;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignalingCommandMerge {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final SignalingCommandMerge create(SignalingCommand command) {
            Intrinsics.checkNotNullParameter(command, "command");
            if (command instanceof SignalingCommandChangeMediaSettings) {
                return new MergeCommandChangeMediaSettings((SignalingCommandChangeMediaSettings) command);
            }
            return null;
        }
    }

    public interface Result {

        public static final class Continue implements Result {
            public static final Continue INSTANCE = new Continue();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Continue);
            }

            public int hashCode() {
                return -1668507927;
            }

            public String toString() {
                return "Continue";
            }
        }

        public static final class Reject implements Result {
            public static final Reject INSTANCE = new Reject();

            public boolean equals(Object obj) {
                return this == obj || (obj instanceof Reject);
            }

            public int hashCode() {
                return 127829601;
            }

            public String toString() {
                return "Reject";
            }
        }

        public static final class Replace implements Result {
            public final SignalingCommand a;

            public Replace(SignalingCommand command) {
                Intrinsics.checkNotNullParameter(command, "command");
                this.a = command;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Replace) && Intrinsics.areEqual(this.a, ((Replace) obj).a);
            }

            public final SignalingCommand getCommand() {
                return this.a;
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public String toString() {
                return "Replace(command=" + this.a + ")";
            }
        }
    }

    public static final SignalingCommandMerge create(SignalingCommand signalingCommand) {
        return Companion.create(signalingCommand);
    }

    public final boolean merge(SignalingCommandQueueIterator commands) {
        Intrinsics.checkNotNullParameter(commands, "commands");
        while (commands.hasNext()) {
            Result resultMergeWith = mergeWith(commands.next().getCommand());
            if (!Intrinsics.areEqual(resultMergeWith, Result.Continue.INSTANCE)) {
                if (resultMergeWith instanceof Result.Replace) {
                    return commands.replace(((Result.Replace) resultMergeWith).getCommand());
                }
                if (Intrinsics.areEqual(resultMergeWith, Result.Reject.INSTANCE)) {
                    return true;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    public abstract Result mergeWith(SignalingCommand signalingCommand);
}
