package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stats$StatsGraph extends TLObject {
    public float rate;

    public static TL_stats$StatsGraph TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stats$TL_statsGraph;
        if (i == -1901828938) {
            tL_stats$TL_statsGraph = new TL_stats$TL_statsGraph();
        } else if (i != -1092839390) {
            tL_stats$TL_statsGraph = i != 1244130093 ? null : new TL_stats$TL_statsGraphAsync();
        } else {
            tL_stats$TL_statsGraph = new TL_stats$TL_statsGraphError();
        }
        return (TL_stats$StatsGraph) TLObject.TLdeserialize(TL_stats$StatsGraph.class, tL_stats$TL_statsGraph, inputSerializedData, i, z);
    }
}
