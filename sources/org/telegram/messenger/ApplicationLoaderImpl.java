package org.telegram.messenger;

/* JADX INFO: loaded from: classes4.dex */
public class ApplicationLoaderImpl extends ApplicationLoader {
    @Override // org.telegram.messenger.ApplicationLoader
    protected String onGetApplicationId() {
        return ru.dahl.messenger.BuildConfig.LIBRARY_PACKAGE_NAME;
    }
}
