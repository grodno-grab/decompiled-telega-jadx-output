package ru.dahl.messenger.bridge;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestTimeDelegate;
import ru.dahl.messenger.proxy.ProxyRepository;
import ru.dahl.messenger.proxy.TProxyInfo;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlProxySettings;

/* JADX INFO: compiled from: ProxyBridge.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProxyBridge implements ProxyRepository.Bridge, NotificationCenter.NotificationCenterDelegate {
    private Function1 onConnectionStateChange;

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public long getCurrentUserId() {
        return UserConfig.getInstance(UserConfig.selectedAccount).clientUserId;
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public TProxyInfo getFallbackProxy() {
        return new TProxyInfo("", 8080, "", 0L, 0L, false, false, 0L, 248, null);
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public boolean isProxySettingsEnabled() {
        return MessagesController.getGlobalMainSettings().getBoolean("proxy_enabled", false);
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public void setProxySettingsEnabled(boolean z) {
        if (!z) {
            setCurrentProxy(null);
            return;
        }
        SharedPreferences globalMainSettings = MessagesController.getGlobalMainSettings();
        Intrinsics.checkNotNullExpressionValue(globalMainSettings, "getGlobalMainSettings(...)");
        SharedPreferences.Editor editorEdit = globalMainSettings.edit();
        editorEdit.putBoolean("proxy_enabled", true);
        editorEdit.apply();
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public boolean isStableCallsEnabled(long j) {
        return DahlProxySettings.isStableCallsEnabled() && FeatureManager.Companion.getInstance(j).isStableCallsEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeFromSharedConfig$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public void removeFromSharedConfig(final TProxyInfo proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        ArrayList<SharedConfig.ProxyInfo> arrayList = SharedConfig.proxyList;
        final Function1 function1 = new Function1() { // from class: ru.dahl.messenger.bridge.ProxyBridge$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(ProxyBridge.removeFromSharedConfig$lambda$1(proxy, (SharedConfig.ProxyInfo) obj));
            }
        };
        arrayList.removeIf(new Predicate() { // from class: ru.dahl.messenger.bridge.ProxyBridge$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ProxyBridge.removeFromSharedConfig$lambda$2(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeFromSharedConfig$lambda$1(TProxyInfo tProxyInfo, SharedConfig.ProxyInfo proxyInfo) {
        return Intrinsics.areEqual(proxyInfo.address, tProxyInfo.getAddress()) && proxyInfo.port == tProxyInfo.getPort();
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public TProxyInfo getCurrentProxy() {
        SharedConfig.ProxyInfo proxyInfo = SharedConfig.currentProxy;
        if (proxyInfo != null) {
            return ProxyBridgeKt.toTProxyInfo(proxyInfo);
        }
        return null;
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public void setCurrentProxy(TProxyInfo tProxyInfo) {
        SharedPreferences.Editor editorEdit = MessagesController.getGlobalMainSettings().edit();
        if (tProxyInfo != null) {
            SharedConfig.currentProxy = ProxyBridgeKt.toProxyInfo(tProxyInfo);
            editorEdit.putBoolean("proxy_enabled", true).putString("proxy_ip", tProxyInfo.getAddress()).putString("proxy_pass", null).putString("proxy_user", null).putInt("proxy_port", tProxyInfo.getPort()).putString("proxy_secret", tProxyInfo.getSecret()).apply();
            ConnectionsManager.setProxySettings(true, tProxyInfo.getAddress(), tProxyInfo.getPort(), null, null, tProxyInfo.getSecret());
        } else {
            editorEdit.putBoolean("proxy_enabled", false).putString("proxy_ip", "").putString("proxy_pass", null).putString("proxy_user", null).putInt("proxy_port", 1080).putString("proxy_secret", "").apply();
            ConnectionsManager.setProxySettings(false, "", 1080, "", "", "");
        }
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public long checkProxy(TProxyInfo proxy, final Function1 onComplete) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        return ConnectionsManager.getInstance(UserConfig.selectedAccount).checkProxy(proxy.getAddress(), proxy.getPort(), null, null, proxy.getSecret(), new RequestTimeDelegate() { // from class: ru.dahl.messenger.bridge.ProxyBridge$$ExternalSyntheticLambda0
            @Override // org.telegram.tgnet.RequestTimeDelegate
            public final void run(long j) {
                ProxyBridge.checkProxy$lambda$3(onComplete, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkProxy$lambda$3(Function1 function1, long j) {
        function1.invoke(Long.valueOf(j));
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public boolean checkHostForPunycode(String str) {
        return AndroidUtilities.checkHostForPunycode(str);
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public void startToObserveConnectionState(Function1 onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.onConnectionStateChange = onChange;
        for (int i = 0; i < 4; i++) {
            NotificationCenter.getInstance(i).addObserver(this, NotificationCenter.didUpdateConnectionState);
        }
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public void stopToObserveConnectionState() {
        this.onConnectionStateChange = null;
        for (int i = 0; i < 4; i++) {
            NotificationCenter.getInstance(i).removeObserver(this, NotificationCenter.didUpdateConnectionState);
        }
    }

    @Override // ru.dahl.messenger.proxy.ProxyRepository.Bridge
    public boolean isTelegaMode() {
        return ConnectionsManager.getInstance(UserConfig.selectedAccount).isTelegaMode();
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (i == NotificationCenter.didUpdateConnectionState && i2 == UserConfig.selectedAccount) {
            int connectionState = ConnectionsManager.getInstance(i2).getConnectionState();
            Function1 function1 = this.onConnectionStateChange;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(connectionState));
            }
        }
    }
}
