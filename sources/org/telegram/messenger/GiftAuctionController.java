package org.telegram.messenger;

import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.ToIntFunction;
import me.vkryl.core.reference.ReferenceList;
import me.vkryl.core.reference.ReferenceMap;
import org.telegram.messenger.GiftAuctionController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments$StarGiftActiveAuctions;
import org.telegram.tgnet.tl.TL_payments$TL_StarGiftAuctionAcquiredGifts;
import org.telegram.tgnet.tl.TL_payments$TL_StarGiftAuctionState;
import org.telegram.tgnet.tl.TL_payments$TL_getStarGiftActiveAuctions;
import org.telegram.tgnet.tl.TL_payments$TL_getStarGiftAuctionAcquiredGifts;
import org.telegram.tgnet.tl.TL_payments$TL_getStarGiftAuctionState;
import org.telegram.tgnet.tl.TL_payments$TL_starGiftActiveAuctions;
import org.telegram.tgnet.tl.TL_payments$TL_starGiftActiveAuctionsNotModified;
import org.telegram.tgnet.tl.TL_stars$InputStarGiftAuction;
import org.telegram.tgnet.tl.TL_stars$StarGift;
import org.telegram.tgnet.tl.TL_stars$StarGiftAttribute;
import org.telegram.tgnet.tl.TL_stars$StarGiftAuctionState;
import org.telegram.tgnet.tl.TL_stars$TL_AuctionBidLevel;
import org.telegram.tgnet.tl.TL_stars$TL_StarGiftActiveAuctionState;
import org.telegram.tgnet.tl.TL_stars$TL_StarGiftAuctionAcquiredGift;
import org.telegram.tgnet.tl.TL_stars$TL_StarGiftAuctionUserState;
import org.telegram.tgnet.tl.TL_stars$TL_inputStarGiftAuction;
import org.telegram.tgnet.tl.TL_stars$TL_inputStarGiftAuctionSlug;
import org.telegram.tgnet.tl.TL_stars$TL_payments_sendStarsForm;
import org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionState;
import org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionStateFinished;
import org.telegram.tgnet.tl.TL_stars$getStarGiftUpgradeAttributes;
import org.telegram.tgnet.tl.TL_stars$starGiftUpgradeAttributes;
import org.telegram.ui.Gifts.AuctionBidSheet;
import org.telegram.ui.Stars.StarsController;

/* JADX INFO: loaded from: classes4.dex */
public class GiftAuctionController extends BaseController {
    private static volatile GiftAuctionController[] Instance = new GiftAuctionController[4];
    private final ArrayList<Auction> activeAuctions;
    private final LongSparseArray<AuctionInternal> auctions;
    private final ReferenceMap listeners;
    private final ReferenceList onActiveAuctionsUpdateListeners;
    private final LongSparseArray<Boolean> upgrades;
    private boolean wasRequestedActiveAuctions;

    public interface OnActiveAuctionsUpdateListeners {
        void onActiveAuctionsUpdate(List<Auction> list);
    }

    public interface OnAuctionUpdateListener {
        void onUpdate(Auction auction);
    }

    public boolean hasActiveAuctions() {
        if (!this.wasRequestedActiveAuctions && getMessagesController().giftAuctionUpdateWasRecently()) {
            this.wasRequestedActiveAuctions = true;
            requestUserAuctions();
        }
        return !this.activeAuctions.isEmpty();
    }

    public ArrayList<Auction> getActiveAuctions() {
        return this.activeAuctions;
    }

    public Auction subscribeToGiftAuction(long j, OnAuctionUpdateListener onAuctionUpdateListener) {
        this.listeners.add(Long.valueOf(j), onAuctionUpdateListener);
        subscribeToGiftAuctionStateInternal(j);
        return getAuction(j);
    }

    public void unsubscribeFromGiftAuction(long j, OnAuctionUpdateListener onAuctionUpdateListener) {
        this.listeners.remove(Long.valueOf(j), onAuctionUpdateListener);
        AuctionInternal auctionInternal = this.auctions.get(j);
        if (auctionInternal == null) {
            return;
        }
        auctionInternal.subscription = this.listeners.has(Long.valueOf(j));
        Runnable runnable = auctionInternal.resubscribe;
        if (runnable != null) {
            AndroidUtilities.cancelRunOnUIThread(runnable);
            auctionInternal.resubscribe = null;
        }
    }

    private void subscribeToGiftAuctionStateInternal(final long j) {
        AuctionInternal orCreateAuction = getOrCreateAuction(j);
        orCreateAuction.subscription = true;
        Runnable runnable = orCreateAuction.resubscribe;
        if (runnable != null) {
            AndroidUtilities.cancelRunOnUIThread(runnable);
            orCreateAuction.resubscribe = null;
        }
        TL_payments$TL_getStarGiftAuctionState tL_payments$TL_getStarGiftAuctionState = new TL_payments$TL_getStarGiftAuctionState();
        TL_stars$TL_inputStarGiftAuction tL_stars$TL_inputStarGiftAuction = new TL_stars$TL_inputStarGiftAuction();
        tL_stars$TL_inputStarGiftAuction.gift_id = orCreateAuction.giftId;
        tL_payments$TL_getStarGiftAuctionState.auction = tL_stars$TL_inputStarGiftAuction;
        tL_payments$TL_getStarGiftAuctionState.version = orCreateAuction.getVersion();
        getConnectionsManager().sendRequestTyped(tL_payments$TL_getStarGiftAuctionState, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda8
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                this.f$0.lambda$subscribeToGiftAuctionStateInternal$1(j, (TL_payments$TL_StarGiftAuctionState) obj, (TLRPC.TL_error) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeToGiftAuctionStateInternal$1(final long j, final TL_payments$TL_StarGiftAuctionState tL_payments$TL_StarGiftAuctionState, TLRPC.TL_error tL_error) {
        if (tL_payments$TL_StarGiftAuctionState != null) {
            getMessagesController().putUsers(tL_payments$TL_StarGiftAuctionState.users, false);
            getMessagesController().putChats(tL_payments$TL_StarGiftAuctionState.chats, false);
        }
        if (tL_payments$TL_StarGiftAuctionState != null && !this.upgrades.get(j, Boolean.FALSE).booleanValue()) {
            this.upgrades.put(j, Boolean.TRUE);
            requestAuctionUpgrades(j, new Utilities.Callback() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda5
                @Override // org.telegram.messenger.Utilities.Callback
                public final void run(Object obj) {
                    this.f$0.lambda$subscribeToGiftAuctionStateInternal$0(j, tL_payments$TL_StarGiftAuctionState, (ArrayList) obj);
                }
            });
        } else if (tL_payments$TL_StarGiftAuctionState != null) {
            onGiftAuctionStateReceivedInternal(j, tL_payments$TL_StarGiftAuctionState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$subscribeToGiftAuctionStateInternal$0(long j, TL_payments$TL_StarGiftAuctionState tL_payments$TL_StarGiftAuctionState, ArrayList arrayList) {
        getOrCreateAuction(j).previewAttributes = arrayList;
        onGiftAuctionStateReceivedInternal(j, tL_payments$TL_StarGiftAuctionState);
    }

    private void onGiftAuctionStateReceivedInternal(final long j, TL_payments$TL_StarGiftAuctionState tL_payments$TL_StarGiftAuctionState) {
        applyGiftAuctionStateAndPerformUpdate(tL_payments$TL_StarGiftAuctionState.gift, tL_payments$TL_StarGiftAuctionState.state, tL_payments$TL_StarGiftAuctionState.user_state);
        final AuctionInternal auctionInternal = this.auctions.get(j);
        if (auctionInternal == null || !auctionInternal.subscription) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onGiftAuctionStateReceivedInternal$2(auctionInternal, j);
            }
        };
        auctionInternal.resubscribe = runnable;
        AndroidUtilities.runOnUIThread(runnable, ((long) tL_payments$TL_StarGiftAuctionState.timeout) * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGiftAuctionStateReceivedInternal$2(AuctionInternal auctionInternal, long j) {
        auctionInternal.resubscribe = null;
        subscribeToGiftAuctionStateInternal(j);
    }

    public int requestGiftAuctionById(long j, Utilities.Callback2<TL_payments$TL_StarGiftAuctionState, TLRPC.TL_error> callback2) {
        TL_stars$TL_inputStarGiftAuction tL_stars$TL_inputStarGiftAuction = new TL_stars$TL_inputStarGiftAuction();
        tL_stars$TL_inputStarGiftAuction.gift_id = j;
        return requestGiftAuctionInternal(tL_stars$TL_inputStarGiftAuction, callback2);
    }

    public int requestGiftAuctionBySlug(String str, Utilities.Callback2<TL_payments$TL_StarGiftAuctionState, TLRPC.TL_error> callback2) {
        TL_stars$TL_inputStarGiftAuctionSlug tL_stars$TL_inputStarGiftAuctionSlug = new TL_stars$TL_inputStarGiftAuctionSlug();
        tL_stars$TL_inputStarGiftAuctionSlug.slug = str;
        return requestGiftAuctionInternal(tL_stars$TL_inputStarGiftAuctionSlug, callback2);
    }

    private int requestGiftAuctionInternal(TL_stars$InputStarGiftAuction tL_stars$InputStarGiftAuction, final Utilities.Callback2<TL_payments$TL_StarGiftAuctionState, TLRPC.TL_error> callback2) {
        TL_payments$TL_getStarGiftAuctionState tL_payments$TL_getStarGiftAuctionState = new TL_payments$TL_getStarGiftAuctionState();
        tL_payments$TL_getStarGiftAuctionState.auction = tL_stars$InputStarGiftAuction;
        tL_payments$TL_getStarGiftAuctionState.version = 0;
        return getConnectionsManager().sendRequestTyped(tL_payments$TL_getStarGiftAuctionState, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda7
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                this.f$0.lambda$requestGiftAuctionInternal$4(callback2, (TL_payments$TL_StarGiftAuctionState) obj, (TLRPC.TL_error) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestGiftAuctionInternal$4(final Utilities.Callback2 callback2, final TL_payments$TL_StarGiftAuctionState tL_payments$TL_StarGiftAuctionState, final TLRPC.TL_error tL_error) {
        if (tL_payments$TL_StarGiftAuctionState != null) {
            getMessagesController().putUsers(tL_payments$TL_StarGiftAuctionState.users, false);
            getMessagesController().putChats(tL_payments$TL_StarGiftAuctionState.chats, false);
        }
        if (tL_payments$TL_StarGiftAuctionState != null && !this.upgrades.get(tL_payments$TL_StarGiftAuctionState.gift.id, Boolean.FALSE).booleanValue()) {
            this.upgrades.put(tL_payments$TL_StarGiftAuctionState.gift.id, Boolean.TRUE);
            requestAuctionUpgrades(tL_payments$TL_StarGiftAuctionState.gift.id, new Utilities.Callback() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda1
                @Override // org.telegram.messenger.Utilities.Callback
                public final void run(Object obj) {
                    this.f$0.lambda$requestGiftAuctionInternal$3(tL_payments$TL_StarGiftAuctionState, callback2, tL_error, (ArrayList) obj);
                }
            });
        } else {
            if (tL_payments$TL_StarGiftAuctionState != null) {
                onGiftAuctionStateReceivedInternal(tL_payments$TL_StarGiftAuctionState.gift.id, tL_payments$TL_StarGiftAuctionState);
            }
            callback2.run(tL_payments$TL_StarGiftAuctionState, tL_error);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestGiftAuctionInternal$3(TL_payments$TL_StarGiftAuctionState tL_payments$TL_StarGiftAuctionState, Utilities.Callback2 callback2, TLRPC.TL_error tL_error, ArrayList arrayList) {
        getOrCreateAuction(tL_payments$TL_StarGiftAuctionState.gift.id).previewAttributes = arrayList;
        onGiftAuctionStateReceivedInternal(tL_payments$TL_StarGiftAuctionState.gift.id, tL_payments$TL_StarGiftAuctionState);
        callback2.run(tL_payments$TL_StarGiftAuctionState, tL_error);
    }

    private void requestAuctionUpgrades(long j, final Utilities.Callback<ArrayList<TL_stars$StarGiftAttribute>> callback) {
        TL_stars$getStarGiftUpgradeAttributes tL_stars$getStarGiftUpgradeAttributes = new TL_stars$getStarGiftUpgradeAttributes();
        tL_stars$getStarGiftUpgradeAttributes.gift_id = j;
        getConnectionsManager().sendRequestTyped(tL_stars$getStarGiftUpgradeAttributes, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda6
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                GiftAuctionController.lambda$requestAuctionUpgrades$5(callback, (TL_stars$starGiftUpgradeAttributes) obj, (TLRPC.TL_error) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$requestAuctionUpgrades$5(Utilities.Callback callback, TL_stars$starGiftUpgradeAttributes tL_stars$starGiftUpgradeAttributes, TLRPC.TL_error tL_error) {
        if (tL_stars$starGiftUpgradeAttributes != null) {
            callback.run(tL_stars$starGiftUpgradeAttributes.attributes);
        } else {
            callback.run(null);
        }
    }

    public void sendBid(final long j, final AuctionBidSheet.Params params, final long j2, final Utilities.Callback2<Boolean, String> callback2) {
        final AuctionInternal auctionInternal = this.auctions.get(j);
        if (auctionInternal == null || auctionInternal.pendingBid) {
            callback2.run(Boolean.FALSE, null);
            return;
        }
        if (!StarsController.getInstance(this.currentAccount).balanceAvailable()) {
            StarsController.getInstance(this.currentAccount).getBalance(new Runnable() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$sendBid$6(callback2, j, params, j2);
                }
            });
            return;
        }
        boolean zHasBid = auctionInternal.hasBid();
        auctionInternal.pendingBid = true;
        final TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm = new TLRPC.TL_payments_getPaymentForm();
        TLRPC.TL_inputInvoiceStarGiftAuctionBid tL_inputInvoiceStarGiftAuctionBid = new TLRPC.TL_inputInvoiceStarGiftAuctionBid();
        tL_inputInvoiceStarGiftAuctionBid.gift_id = j;
        tL_inputInvoiceStarGiftAuctionBid.bid_amount = j2;
        tL_inputInvoiceStarGiftAuctionBid.update_bid = zHasBid;
        if (params != null) {
            if (params.dialogId == 0) {
                tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            } else {
                tL_inputInvoiceStarGiftAuctionBid.peer = getMessagesController().getInputPeer(params.dialogId);
            }
            tL_inputInvoiceStarGiftAuctionBid.message = params.message;
            tL_inputInvoiceStarGiftAuctionBid.hide_name = params.hideName;
        } else if (!zHasBid) {
            tL_inputInvoiceStarGiftAuctionBid.peer = new TLRPC.TL_inputPeerSelf();
            tL_inputInvoiceStarGiftAuctionBid.hide_name = false;
        }
        tL_payments_getPaymentForm.invoice = tL_inputInvoiceStarGiftAuctionBid;
        getConnectionsManager().sendRequestTyped(tL_payments_getPaymentForm, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda12
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                this.f$0.lambda$sendBid$9(callback2, auctionInternal, tL_payments_getPaymentForm, (TLRPC.PaymentForm) obj, (TLRPC.TL_error) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendBid$6(Utilities.Callback2 callback2, long j, AuctionBidSheet.Params params, long j2) {
        if (StarsController.getInstance(this.currentAccount).balanceAvailable()) {
            sendBid(j, params, j2, callback2);
        } else if (callback2 != null) {
            callback2.run(Boolean.FALSE, "NO_BALANCE");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendBid$9(final Utilities.Callback2 callback2, final AuctionInternal auctionInternal, TLRPC.TL_payments_getPaymentForm tL_payments_getPaymentForm, TLRPC.PaymentForm paymentForm, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            callback2.run(Boolean.FALSE, tL_error.text);
            auctionInternal.pendingBid = false;
        } else if (!(paymentForm instanceof TLRPC.TL_payments_paymentFormStarGift)) {
            callback2.run(Boolean.FALSE, "NO_PAYMENT_FORM");
            auctionInternal.pendingBid = false;
        } else {
            TL_stars$TL_payments_sendStarsForm tL_stars$TL_payments_sendStarsForm = new TL_stars$TL_payments_sendStarsForm();
            tL_stars$TL_payments_sendStarsForm.form_id = ((TLRPC.TL_payments_paymentFormStarGift) paymentForm).form_id;
            tL_stars$TL_payments_sendStarsForm.invoice = tL_payments_getPaymentForm.invoice;
            getConnectionsManager().sendRequestTyped(tL_stars$TL_payments_sendStarsForm, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda0
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    this.f$0.lambda$sendBid$8(auctionInternal, callback2, (TLRPC.payments_PaymentResult) obj, (TLRPC.TL_error) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendBid$8(AuctionInternal auctionInternal, Utilities.Callback2 callback2, TLRPC.payments_PaymentResult payments_paymentresult, TLRPC.TL_error tL_error) {
        auctionInternal.pendingBid = false;
        if (payments_paymentresult instanceof TLRPC.TL_payments_paymentResult) {
            final TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) payments_paymentresult;
            Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$sendBid$7(tL_payments_paymentResult);
                }
            });
            callback2.run(Boolean.TRUE, null);
        } else if (tL_error != null) {
            callback2.run(Boolean.FALSE, tL_error.text);
        } else {
            callback2.run(Boolean.FALSE, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendBid$7(TLRPC.TL_payments_paymentResult tL_payments_paymentResult) {
        MessagesController.getInstance(this.currentAccount).processUpdates(tL_payments_paymentResult.updates, false);
    }

    private long calculateUserAuctionsHash() {
        Auction auction;
        TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState;
        int i;
        ArrayList<Long> arrayList = new ArrayList();
        int size = this.auctions.size();
        for (int i2 = 0; i2 < size; i2++) {
            AuctionInternal auctionInternalValueAt = this.auctions.valueAt(i2);
            Auction auction2 = auctionInternalValueAt.internalState;
            if (auction2 != null && !auction2.isFinished() && (tL_stars$TL_starGiftAuctionState = (auction = auctionInternalValueAt.internalState).auctionStateActive) != null && (i = auction.auctionUserState.bid_date) > 0) {
                arrayList.add(Long.valueOf((((long) i) << 32) | ((long) tL_stars$TL_starGiftAuctionState.version)));
            }
        }
        Collections.sort(arrayList);
        long jCalcHash = 0;
        for (Long l : arrayList) {
            jCalcHash = MediaDataController.calcHash(MediaDataController.calcHash(jCalcHash, l.longValue() & 4294967295L), l.longValue() >> 32);
        }
        return jCalcHash;
    }

    public void requestUserAuctions() {
        TL_payments$TL_getStarGiftActiveAuctions tL_payments$TL_getStarGiftActiveAuctions = new TL_payments$TL_getStarGiftActiveAuctions();
        tL_payments$TL_getStarGiftActiveAuctions.hash = calculateUserAuctionsHash();
        getConnectionsManager().sendRequestTyped(tL_payments$TL_getStarGiftActiveAuctions, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda13
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                this.f$0.lambda$requestUserAuctions$10((TL_payments$StarGiftActiveAuctions) obj, (TLRPC.TL_error) obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$requestUserAuctions$10(TL_payments$StarGiftActiveAuctions tL_payments$StarGiftActiveAuctions, TLRPC.TL_error tL_error) {
        if (tL_payments$StarGiftActiveAuctions == null || tL_error != null) {
            return;
        }
        if (tL_payments$StarGiftActiveAuctions instanceof TL_payments$TL_starGiftActiveAuctions) {
            TL_payments$TL_starGiftActiveAuctions tL_payments$TL_starGiftActiveAuctions = (TL_payments$TL_starGiftActiveAuctions) tL_payments$StarGiftActiveAuctions;
            getMessagesController().putUsers(tL_payments$TL_starGiftActiveAuctions.users, false);
            getMessagesController().putChats(tL_payments$TL_starGiftActiveAuctions.chats, false);
            for (TL_stars$TL_StarGiftActiveAuctionState tL_stars$TL_StarGiftActiveAuctionState : tL_payments$TL_starGiftActiveAuctions.auctions) {
                applyGiftAuctionStateAndPerformUpdate(tL_stars$TL_StarGiftActiveAuctionState.gift, tL_stars$TL_StarGiftActiveAuctionState.state, tL_stars$TL_StarGiftActiveAuctionState.user_state);
            }
            return;
        }
        boolean z = tL_payments$StarGiftActiveAuctions instanceof TL_payments$TL_starGiftActiveAuctionsNotModified;
    }

    public void getOrRequestAcquiredGifts(long j, final Utilities.Callback<List<TL_stars$TL_StarGiftAuctionAcquiredGift>> callback) {
        Auction auction;
        final AuctionInternal auctionInternal = this.auctions.get(j);
        if (auctionInternal == null || (auction = auctionInternal.internalState) == null) {
            callback.run(null);
            return;
        }
        ArrayList arrayList = auctionInternal.acquiredGifts;
        if (arrayList == null || auction.auctionUserState.acquired_count != arrayList.size()) {
            TL_payments$TL_getStarGiftAuctionAcquiredGifts tL_payments$TL_getStarGiftAuctionAcquiredGifts = new TL_payments$TL_getStarGiftAuctionAcquiredGifts();
            tL_payments$TL_getStarGiftAuctionAcquiredGifts.gift_id = j;
            getConnectionsManager().sendRequestTyped(tL_payments$TL_getStarGiftAuctionAcquiredGifts, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda9
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    this.f$0.lambda$getOrRequestAcquiredGifts$11(callback, auctionInternal, (TL_payments$TL_StarGiftAuctionAcquiredGifts) obj, (TLRPC.TL_error) obj2);
                }
            });
            return;
        }
        callback.run(auctionInternal.acquiredGifts);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getOrRequestAcquiredGifts$11(Utilities.Callback callback, AuctionInternal auctionInternal, TL_payments$TL_StarGiftAuctionAcquiredGifts tL_payments$TL_StarGiftAuctionAcquiredGifts, TLRPC.TL_error tL_error) {
        if (tL_payments$TL_StarGiftAuctionAcquiredGifts == null) {
            callback.run(null);
            return;
        }
        getMessagesController().putUsers(tL_payments$TL_StarGiftAuctionAcquiredGifts.users, false);
        getMessagesController().putChats(tL_payments$TL_StarGiftAuctionAcquiredGifts.chats, false);
        ArrayList arrayList = tL_payments$TL_StarGiftAuctionAcquiredGifts.gifts;
        auctionInternal.acquiredGifts = arrayList;
        callback.run(arrayList);
    }

    public void getOrRequestAuction(final long j, final Utilities.Callback2<Auction, TLRPC.TL_error> callback2) {
        Auction auction = getAuction(j);
        if (auction != null) {
            callback2.run(auction, null);
        } else {
            requestGiftAuctionById(j, new Utilities.Callback2() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda10
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    this.f$0.lambda$getOrRequestAuction$12(callback2, j, (TL_payments$TL_StarGiftAuctionState) obj, (TLRPC.TL_error) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getOrRequestAuction$12(Utilities.Callback2 callback2, long j, TL_payments$TL_StarGiftAuctionState tL_payments$TL_StarGiftAuctionState, TLRPC.TL_error tL_error) {
        callback2.run(getAuction(j), tL_error);
    }

    public void processUpdate(TLRPC.TL_updateStarGiftAuctionState tL_updateStarGiftAuctionState) {
        Auction auction;
        AuctionInternal auctionInternal = this.auctions.get(tL_updateStarGiftAuctionState.gift_id);
        if (auctionInternal == null || (auction = auctionInternal.internalState) == null || !auction.applyAuctionState(tL_updateStarGiftAuctionState.state)) {
            return;
        }
        updateActiveAuctions();
        performAuctionUpdate(auctionInternal.giftId);
    }

    public void processUpdate(TLRPC.TL_updateStarGiftAuctionUserState tL_updateStarGiftAuctionUserState) {
        Auction auction;
        AuctionInternal auctionInternal = this.auctions.get(tL_updateStarGiftAuctionUserState.gift_id);
        if (auctionInternal == null || (auction = auctionInternal.internalState) == null || !auction.applyUserState(tL_updateStarGiftAuctionUserState.user_state)) {
            return;
        }
        updateActiveAuctions();
        performAuctionUpdate(auctionInternal.giftId);
    }

    private void applyGiftAuctionStateAndPerformUpdate(TL_stars$StarGift tL_stars$StarGift, TL_stars$StarGiftAuctionState tL_stars$StarGiftAuctionState, TL_stars$TL_StarGiftAuctionUserState tL_stars$TL_StarGiftAuctionUserState) {
        boolean zApplyAuctionState;
        AuctionInternal orCreateAuction = getOrCreateAuction(tL_stars$StarGift.id);
        Auction auction = orCreateAuction.internalState;
        if (auction == null) {
            Auction auction2 = new Auction(this.currentAccount, tL_stars$StarGift, tL_stars$StarGiftAuctionState, tL_stars$TL_StarGiftAuctionUserState);
            orCreateAuction.internalState = auction2;
            auction2.previewAttributes = orCreateAuction.previewAttributes;
            zApplyAuctionState = true;
        } else {
            zApplyAuctionState = orCreateAuction.internalState.applyAuctionState(tL_stars$StarGiftAuctionState) | auction.applyGift(tL_stars$StarGift) | orCreateAuction.internalState.applyUserState(tL_stars$TL_StarGiftAuctionUserState);
        }
        if (zApplyAuctionState) {
            updateActiveAuctions();
            performAuctionUpdate(tL_stars$StarGift.id);
        }
    }

    private void performAuctionUpdate(long j) {
        Auction auction = getAuction(j);
        Iterator it = this.listeners.iterator(Long.valueOf(j));
        if (auction == null || it == null) {
            return;
        }
        while (it.hasNext()) {
            ((OnAuctionUpdateListener) it.next()).onUpdate(auction);
        }
    }

    public Auction getAuction(long j) {
        AuctionInternal auctionInternal = this.auctions.get(j);
        if (auctionInternal != null) {
            return auctionInternal.internalState;
        }
        return null;
    }

    private Auction findAuctionBySlug(String str) {
        int size = this.auctions.size();
        for (int i = 0; i < size; i++) {
            AuctionInternal auctionInternalValueAt = this.auctions.valueAt(i);
            Auction auction = auctionInternalValueAt.internalState;
            if (auction != null && TextUtils.equals(auction.gift.auction_slug, str)) {
                Auction auction2 = auctionInternalValueAt.internalState;
                if (auction2 != null) {
                    return auction2;
                }
                return null;
            }
        }
        return null;
    }

    private AuctionInternal getOrCreateAuction(long j) {
        AuctionInternal auctionInternal = this.auctions.get(j);
        if (auctionInternal != null) {
            return auctionInternal;
        }
        AuctionInternal auctionInternal2 = new AuctionInternal(j);
        this.auctions.put(j, auctionInternal2);
        return auctionInternal2;
    }

    private void updateActiveAuctions() {
        getMessagesController().putLastGiftAuctionUpdate();
        this.activeAuctions.clear();
        int size = this.auctions.size();
        for (int i = 0; i < size; i++) {
            AuctionInternal auctionInternalValueAt = this.auctions.valueAt(i);
            Auction auction = auctionInternalValueAt.internalState;
            if (auction != null && !auction.isFinished()) {
                Auction auction2 = auctionInternalValueAt.internalState;
                if (auction2.auctionUserState.bid_amount > 0) {
                    this.activeAuctions.add(auction2);
                }
            }
        }
        this.activeAuctions.sort(Comparator.comparingInt(new ToIntFunction() { // from class: org.telegram.messenger.GiftAuctionController$$ExternalSyntheticLambda4
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return GiftAuctionController.lambda$updateActiveAuctions$13((GiftAuctionController.Auction) obj);
            }
        }));
        performUpdateActiveAuctions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$updateActiveAuctions$13(Auction auction) {
        return auction.auctionUserState.bid_date;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class AuctionInternal {
        private ArrayList<TL_stars$TL_StarGiftAuctionAcquiredGift> acquiredGifts;
        public final long giftId;
        private Auction internalState;
        private boolean pendingBid;
        private ArrayList<TL_stars$StarGiftAttribute> previewAttributes;
        private Runnable resubscribe;
        private boolean subscription;

        private AuctionInternal(long j) {
            this.giftId = j;
        }

        public int getVersion() {
            Auction auction = this.internalState;
            if (auction != null) {
                return auction.getVersion();
            }
            return 0;
        }

        public boolean hasBid() {
            Auction auction = this.internalState;
            return auction != null && auction.auctionUserState.bid_amount > 0;
        }
    }

    public void subscribeToActiveAuctionsUpdates(OnActiveAuctionsUpdateListeners onActiveAuctionsUpdateListeners) {
        this.onActiveAuctionsUpdateListeners.add(onActiveAuctionsUpdateListeners);
    }

    public void unsubscribeFromActiveAuctionsUpdates(OnActiveAuctionsUpdateListeners onActiveAuctionsUpdateListeners) {
        this.onActiveAuctionsUpdateListeners.remove(onActiveAuctionsUpdateListeners);
    }

    private void performUpdateActiveAuctions() {
        Iterator it = this.onActiveAuctionsUpdateListeners.iterator();
        while (it.hasNext()) {
            ((OnActiveAuctionsUpdateListeners) it.next()).onActiveAuctionsUpdate(this.activeAuctions);
        }
        NotificationCenter.getInstance(this.currentAccount).lambda$postNotificationNameOnUIThread$1(NotificationCenter.activeAuctionsUpdated, new Object[0]);
    }

    public static class Auction {
        private int approximatedMyPlace;
        public TL_stars$StarGiftAuctionState auctionState;
        public TL_stars$TL_starGiftAuctionState auctionStateActive;
        public TL_stars$TL_starGiftAuctionStateFinished auctionStateFinished;
        public TL_stars$TL_StarGiftAuctionUserState auctionUserState;
        public final int currentAccount;
        public TL_stars$StarGift gift;
        public final String giftAuctionSlug;
        public final long giftDocumentId;
        public final long giftId;
        public ArrayList<TL_stars$StarGiftAttribute> previewAttributes;

        private Auction(int i, TL_stars$StarGift tL_stars$StarGift, TL_stars$StarGiftAuctionState tL_stars$StarGiftAuctionState, TL_stars$TL_StarGiftAuctionUserState tL_stars$TL_StarGiftAuctionUserState) {
            this.currentAccount = i;
            this.gift = tL_stars$StarGift;
            this.auctionState = tL_stars$StarGiftAuctionState;
            this.auctionUserState = tL_stars$TL_StarGiftAuctionUserState;
            this.giftId = tL_stars$StarGift.id;
            TLRPC.Document document = tL_stars$StarGift.sticker;
            this.giftDocumentId = document != null ? document.id : 0L;
            this.giftAuctionSlug = tL_stars$StarGift.auction_slug;
            applyAuctionState(tL_stars$StarGiftAuctionState);
        }

        public boolean isUpcoming() {
            return isUpcoming(ConnectionsManager.getInstance(UserConfig.selectedAccount).getCurrentTime());
        }

        public boolean isUpcoming(int i) {
            return this.gift.auction_start_date > i;
        }

        public BidStatus getBidStatus() {
            TL_stars$TL_StarGiftAuctionUserState tL_stars$TL_StarGiftAuctionUserState = this.auctionUserState;
            if (tL_stars$TL_StarGiftAuctionUserState.returned) {
                return BidStatus.RETURNED;
            }
            if (tL_stars$TL_StarGiftAuctionUserState.bid_amount == 0) {
                return BidStatus.NO_BID;
            }
            if (getApproximatedMyPlace() <= this.gift.gifts_per_round) {
                return BidStatus.WINNING;
            }
            return BidStatus.OUTBID;
        }

        public enum BidStatus {
            WINNING,
            OUTBID,
            RETURNED,
            NO_BID;

            public boolean isOutbid() {
                return this == OUTBID || this == RETURNED;
            }
        }

        public boolean isFinished() {
            return this.auctionStateFinished != null;
        }

        public long getMinimumBid() {
            TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = this.auctionStateActive;
            if (tL_stars$TL_starGiftAuctionState != null) {
                long j = this.auctionUserState.min_bid_amount;
                if (j > 0) {
                    return Math.max(tL_stars$TL_starGiftAuctionState.min_bid_amount, j);
                }
            }
            long j2 = this.auctionUserState.min_bid_amount;
            if (j2 > 0) {
                return j2;
            }
            if (tL_stars$TL_starGiftAuctionState != null) {
                return tL_stars$TL_starGiftAuctionState.min_bid_amount;
            }
            return 0L;
        }

        public long getCurrentMyBid() {
            return this.auctionUserState.bid_amount;
        }

        public long getCurrentTopBid() {
            ArrayList arrayList;
            TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = this.auctionStateActive;
            if (tL_stars$TL_starGiftAuctionState == null || (arrayList = tL_stars$TL_starGiftAuctionState.bid_levels) == null || arrayList.isEmpty()) {
                return 0L;
            }
            return ((TL_stars$TL_AuctionBidLevel) this.auctionStateActive.bid_levels.get(0)).amount;
        }

        public long getMaximumBid() {
            return Math.max(50000L, (getCurrentTopBid() * 3) / 2);
        }

        public int getApproximatedMyPlace() {
            return this.approximatedMyPlace;
        }

        public long approximateBidAmountFromPlace(int i) {
            ArrayList<TL_stars$TL_AuctionBidLevel> arrayList;
            TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = this.auctionStateActive;
            if (tL_stars$TL_starGiftAuctionState == null || (arrayList = tL_stars$TL_starGiftAuctionState.bid_levels) == null) {
                return getMinimumBid();
            }
            for (TL_stars$TL_AuctionBidLevel tL_stars$TL_AuctionBidLevel : arrayList) {
                if (i <= tL_stars$TL_AuctionBidLevel.pos) {
                    return tL_stars$TL_AuctionBidLevel.amount;
                }
            }
            return getMinimumBid();
        }

        public int approximatePlaceFromStars(long j) {
            return approximatePlaceFromStars(j, ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        }

        public int approximatePlaceFromStars(long j, int i) {
            ArrayList<TL_stars$TL_AuctionBidLevel> arrayList;
            TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = this.auctionStateActive;
            if (tL_stars$TL_starGiftAuctionState == null || (arrayList = tL_stars$TL_starGiftAuctionState.bid_levels) == null) {
                return -1;
            }
            int i2 = 0;
            for (TL_stars$TL_AuctionBidLevel tL_stars$TL_AuctionBidLevel : arrayList) {
                long j2 = tL_stars$TL_AuctionBidLevel.amount;
                if (j > j2 || (j == j2 && i <= tL_stars$TL_AuctionBidLevel.date)) {
                    return tL_stars$TL_AuctionBidLevel.pos;
                }
                i2 = tL_stars$TL_AuctionBidLevel.pos;
            }
            return i2 + 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int getVersion() {
            if (isFinished()) {
                return ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = this.auctionStateActive;
            if (tL_stars$TL_starGiftAuctionState != null) {
                return tL_stars$TL_starGiftAuctionState.version;
            }
            return 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean applyGift(TL_stars$StarGift tL_stars$StarGift) {
            this.gift = tL_stars$StarGift;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean applyAuctionState(TL_stars$StarGiftAuctionState tL_stars$StarGiftAuctionState) {
            if (tL_stars$StarGiftAuctionState instanceof TL_stars$TL_starGiftAuctionState) {
                TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = (TL_stars$TL_starGiftAuctionState) tL_stars$StarGiftAuctionState;
                if (tL_stars$TL_starGiftAuctionState.version <= getVersion()) {
                    return false;
                }
                this.auctionState = tL_stars$StarGiftAuctionState;
                this.auctionStateActive = tL_stars$TL_starGiftAuctionState;
                onUpdateUserOrAuctionState();
                return true;
            }
            if (!(tL_stars$StarGiftAuctionState instanceof TL_stars$TL_starGiftAuctionStateFinished) || isFinished()) {
                return false;
            }
            this.auctionState = tL_stars$StarGiftAuctionState;
            this.auctionStateFinished = (TL_stars$TL_starGiftAuctionStateFinished) tL_stars$StarGiftAuctionState;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean applyUserState(TL_stars$TL_StarGiftAuctionUserState tL_stars$TL_StarGiftAuctionUserState) {
            this.auctionUserState = tL_stars$TL_StarGiftAuctionUserState;
            onUpdateUserOrAuctionState();
            return true;
        }

        private void onUpdateUserOrAuctionState() {
            this.approximatedMyPlace = approximateMyPlace();
        }

        private int approximateMyPlace() {
            TL_stars$TL_starGiftAuctionState tL_stars$TL_starGiftAuctionState = this.auctionStateActive;
            if (tL_stars$TL_starGiftAuctionState == null) {
                return -1;
            }
            if (tL_stars$TL_starGiftAuctionState.top_bidders != null) {
                long clientUserId = UserConfig.getInstance(this.currentAccount).getClientUserId();
                int i = 0;
                while (i < this.auctionStateActive.top_bidders.size()) {
                    long jLongValue = ((Long) this.auctionStateActive.top_bidders.get(i)).longValue();
                    i++;
                    if (clientUserId == jLongValue) {
                        return i;
                    }
                }
            }
            TL_stars$TL_StarGiftAuctionUserState tL_stars$TL_StarGiftAuctionUserState = this.auctionUserState;
            long j = tL_stars$TL_StarGiftAuctionUserState.bid_amount;
            if (j <= 0 || tL_stars$TL_StarGiftAuctionUserState.returned) {
                return -1;
            }
            return approximatePlaceFromStars(j, tL_stars$TL_StarGiftAuctionUserState.bid_date);
        }
    }

    private GiftAuctionController(int i) {
        super(i);
        this.listeners = new ReferenceMap(false);
        this.auctions = new LongSparseArray<>();
        this.activeAuctions = new ArrayList<>();
        this.upgrades = new LongSparseArray<>();
        this.onActiveAuctionsUpdateListeners = new ReferenceList(false);
    }

    public static GiftAuctionController getInstance(int i) {
        GiftAuctionController giftAuctionController = Instance[i];
        if (giftAuctionController == null) {
            synchronized (GiftAuctionController.class) {
                try {
                    giftAuctionController = Instance[i];
                    if (giftAuctionController == null) {
                        GiftAuctionController[] giftAuctionControllerArr = Instance;
                        GiftAuctionController giftAuctionController2 = new GiftAuctionController(i);
                        giftAuctionControllerArr[i] = giftAuctionController2;
                        giftAuctionController = giftAuctionController2;
                    }
                } finally {
                }
            }
        }
        return giftAuctionController;
    }
}
