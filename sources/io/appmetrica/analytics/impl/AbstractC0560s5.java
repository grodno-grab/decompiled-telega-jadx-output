package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0560s5 {
    public static final List a = CollectionUtils.createSortedListWithoutRepetitions("id", "session_id", "session_type", "number_in_session", Tracker.InviteAnalyticsConstants.PARAM_TYPE, "global_number", "time", "event_description");
}
