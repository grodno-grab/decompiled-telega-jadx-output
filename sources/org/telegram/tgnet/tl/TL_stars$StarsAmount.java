package org.telegram.tgnet.tl;

import org.telegram.messenger.utils.tlutils.AmountUtils$Currency;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarsAmount extends TLObject {
    public long amount;
    public int nanos;

    public abstract AmountUtils$Currency getCurrency();

    public static TL_stars$StarsAmount TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stars$TL_starsAmount;
        if (i == -1145654109) {
            tL_stars$TL_starsAmount = new TL_stars$TL_starsAmount();
        } else {
            tL_stars$TL_starsAmount = i != 1957618656 ? null : new TL_stars$TL_starsTonAmount();
        }
        return (TL_stars$StarsAmount) TLObject.TLdeserialize(TL_stars$StarsAmount.class, tL_stars$TL_starsAmount, inputSerializedData, i, z);
    }

    public static TL_stars$StarsAmount ofStars(long j) {
        TL_stars$TL_starsAmount tL_stars$TL_starsAmount = new TL_stars$TL_starsAmount();
        tL_stars$TL_starsAmount.amount = j;
        return tL_stars$TL_starsAmount;
    }

    public boolean equals(TL_stars$StarsAmount tL_stars$StarsAmount) {
        return tL_stars$StarsAmount != null && this.amount == tL_stars$StarsAmount.amount && this.nanos == tL_stars$StarsAmount.nanos;
    }

    public double toDouble() {
        return this.amount + (((double) this.nanos) / 1.0E9d);
    }

    public boolean positive() {
        long j = this.amount;
        return j != 0 ? j > 0 : this.nanos > 0;
    }

    public boolean negative() {
        long j = this.amount;
        return j != 0 ? j < 0 : this.nanos < 0;
    }
}
