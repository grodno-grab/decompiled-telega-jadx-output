package io.appmetrica.analytics.modulesapi.internal.common;

import io.appmetrica.analytics.coreapi.internal.db.DatabaseScript;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface TableDescription {
    List<String> getColumnNames();

    String getCreateTableScript();

    Map<Integer, DatabaseScript> getDatabaseProviderUpgradeScript();

    String getDropTableScript();

    String getTableName();
}
