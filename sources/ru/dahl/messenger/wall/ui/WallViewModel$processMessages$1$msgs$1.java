package ru.dahl.messenger.wall.ui;

import androidx.collection.LongSparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import ru.dahl.messenger.bridge.IDahlDialog;
import ru.dahl.messenger.bridge.IDahlMessage;

/* JADX INFO: compiled from: WallViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$processMessages$1$msgs$1", f = "WallViewModel.kt", l = {}, m = "invokeSuspend")
final class WallViewModel$processMessages$1$msgs$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ArrayList<IDahlDialog> $channels;
    final /* synthetic */ LongSparseArray $messages;
    int label;
    final /* synthetic */ WallViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WallViewModel$processMessages$1$msgs$1(ArrayList<IDahlDialog> arrayList, LongSparseArray longSparseArray, WallViewModel wallViewModel, Continuation<? super WallViewModel$processMessages$1$msgs$1> continuation) {
        super(2, continuation);
        this.$channels = arrayList;
        this.$messages = longSparseArray;
        this.this$0 = wallViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WallViewModel$processMessages$1$msgs$1(this.$channels, this.$messages, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<IDahlMessage>> continuation) {
        return ((WallViewModel$processMessages$1$msgs$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ArrayList<IDahlMessage> arrayList = new ArrayList();
        Iterator<IDahlDialog> it = this.$channels.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IDahlDialog next = it.next();
            List<IDahlMessage> list = (List) this.$messages.get(next.getId());
            List list2 = list;
            if (list2 != null && !list2.isEmpty()) {
                TreeSet treeSet = (TreeSet) this.this$0.messagesIds.get(next.getId());
                for (IDahlMessage iDahlMessage : list) {
                    if (iDahlMessage.getId() > 0 && iDahlMessage.isUnread() && iDahlMessage.getId() > next.getReadInboxMaxId() && (treeSet == null || treeSet.isEmpty() || (((Number) treeSet.last()).intValue() < iDahlMessage.getId() && !treeSet.contains(Boxing.boxInt(iDahlMessage.getId()))))) {
                        arrayList.add(iDahlMessage);
                    }
                }
            }
        }
        CollectionsKt.sortWith(arrayList, this.this$0.messagesComparator);
        ArrayList arrayList2 = new ArrayList();
        long groupId = 0;
        for (IDahlMessage iDahlMessage2 : arrayList) {
            if (arrayList2.size() > this.this$0.pageSize && (!iDahlMessage2.hasValidGroupIdFast() || iDahlMessage2.getGroupId() != groupId)) {
                break;
            }
            arrayList2.add(iDahlMessage2);
            groupId = iDahlMessage2.getGroupId();
        }
        return arrayList2;
    }
}
