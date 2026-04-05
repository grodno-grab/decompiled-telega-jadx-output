package org.telegram.messenger;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.LongSparseArray;
import androidx.core.util.Consumer;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.NotificationCenter;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.PermissionRequest;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"MissingPermission"})
public class LocationController extends BaseController implements NotificationCenter.NotificationCenterDelegate, ILocationServiceProvider.IAPIConnectionCallbacks, ILocationServiceProvider.IAPIOnConnectionFailedListener {
    private static final int BACKGROUD_UPDATE_TIME = 30000;
    private static final long FASTEST_INTERVAL = 1000;
    private static final int FOREGROUND_UPDATE_TIME = 20000;
    private static final int LOCATION_ACQUIRE_TIME = 10000;
    private static final int PLAY_SERVICES_RESOLUTION_REQUEST = 9000;
    private static final int SEND_NEW_LOCATION_TIME = 2000;
    public static final int TYPE_BIZ = 1;
    public static final int TYPE_STORY = 2;
    private static final long UPDATE_INTERVAL = 1000;
    private static final int WATCH_LOCATION_TIMEOUT = 65000;
    private ILocationServiceProvider.IMapApiClient apiClient;
    private LongSparseArray cacheRequests;
    private FusedLocationListener fusedLocationListener;
    private GpsLocationListener gpsLocationListener;
    private Location lastKnownLocation;
    private boolean lastLocationByMaps;
    private long lastLocationSendTime;
    private long lastLocationStartTime;
    private LongSparseArray lastReadLocationTime;
    private long locationEndWatchTime;
    private LocationManager locationManager;
    private ILocationServiceProvider.ILocationRequest locationRequest;
    private boolean locationSentSinceLastMapUpdate;
    public LongSparseArray locationsCache;
    private GpsLocationListener networkLocationListener;
    private GpsLocationListener passiveLocationListener;
    private SparseIntArray requests;
    private Boolean servicesAvailable;
    private ArrayList<SharingLocationInfo> sharingLocations;
    private LongSparseArray sharingLocationsMap;
    private LongSparseArray sharingLocationsMapUI;
    public ArrayList<SharingLocationInfo> sharingLocationsUI;
    private boolean started;
    private boolean wasConnectedToPlayServices;
    private static volatile LocationController[] Instance = new LocationController[4];
    public static String[] unnamedRoads = {"Unnamed Road", "Вulicya bez nazvi", "Нeizvestnaya doroga", "İsimsiz Yol", "Ceļš bez nosaukuma", "Kelias be pavadinimo", "Droga bez nazwy", "Cesta bez názvu", "Silnice bez názvu", "Drum fără nume", "Route sans nom", "Vía sin nombre", "Estrada sem nome", "Οdos xoris onomasia", "Rrugë pa emër", "Пat bez ime", "Нeimenovani put", "Strada senza nome", "Straße ohne Straßennamen"};
    private static HashMap<LocationFetchCallback, Runnable> callbacks = new HashMap<>();

    public interface LocationFetchCallback {
        void onLocationAddressAvailable(String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location);
    }

    public static class SharingLocationInfo {
        public int account;
        public long did;
        public int lastSentProximityMeters;
        public MessageObject messageObject;
        public int mid;
        public int period;
        public int proximityMeters;
        public int stopTime;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider.IAPIConnectionCallbacks
    public void onConnectionSuspended(int i) {
    }

    public static LocationController getInstance(int i) {
        LocationController locationController = Instance[i];
        if (locationController == null) {
            synchronized (LocationController.class) {
                try {
                    locationController = Instance[i];
                    if (locationController == null) {
                        LocationController[] locationControllerArr = Instance;
                        LocationController locationController2 = new LocationController(i);
                        locationControllerArr[i] = locationController2;
                        locationController = locationController2;
                    }
                } finally {
                }
            }
        }
        return locationController;
    }

    private class GpsLocationListener implements LocationListener {
        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        private GpsLocationListener() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            LocationController locationController = LocationController.this;
            Location location2 = locationController.lastKnownLocation;
            if (location2 != null && (this == locationController.networkLocationListener || this == locationController.passiveLocationListener)) {
                if (locationController.started || location.distanceTo(location2) <= 20.0f) {
                    return;
                }
                LocationController.this.setLastKnownLocation(location);
                LocationController.this.lastLocationSendTime = SystemClock.elapsedRealtime() - 25000;
                return;
            }
            locationController.setLastKnownLocation(location);
        }
    }

    private class FusedLocationListener implements ILocationServiceProvider.ILocationListener {
        private FusedLocationListener() {
        }

        @Override // org.telegram.messenger.ILocationServiceProvider.ILocationListener
        public void onLocationChanged(Location location) {
            if (location == null) {
                return;
            }
            LocationController.this.setLastKnownLocation(location);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocationController(int i) {
        super(i);
        this.sharingLocationsMap = new LongSparseArray();
        this.sharingLocations = new ArrayList<>();
        this.locationsCache = new LongSparseArray();
        this.lastReadLocationTime = new LongSparseArray();
        this.gpsLocationListener = new GpsLocationListener();
        this.networkLocationListener = new GpsLocationListener();
        this.passiveLocationListener = new GpsLocationListener();
        this.fusedLocationListener = new FusedLocationListener();
        this.locationSentSinceLastMapUpdate = true;
        this.requests = new SparseIntArray();
        this.cacheRequests = new LongSparseArray();
        this.sharingLocationsUI = new ArrayList<>();
        this.sharingLocationsMapUI = new LongSparseArray();
        this.locationManager = (LocationManager) ApplicationLoader.applicationContext.getSystemService("location");
        this.apiClient = ApplicationLoader.getLocationServiceProvider().onCreateLocationServicesAPI(ApplicationLoader.applicationContext, this, this);
        ILocationServiceProvider.ILocationRequest iLocationRequestOnCreateLocationRequest = ApplicationLoader.getLocationServiceProvider().onCreateLocationRequest();
        this.locationRequest = iLocationRequestOnCreateLocationRequest;
        iLocationRequestOnCreateLocationRequest.setPriority(0);
        this.locationRequest.setInterval(1000L);
        this.locationRequest.setFastestInterval(1000L);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda20
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$new$0();
            }
        });
        loadSharingLocations();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0() {
        LocationController locationController = getAccountInstance().getLocationController();
        getNotificationCenter().addObserver(locationController, NotificationCenter.didReceiveNewMessages);
        getNotificationCenter().addObserver(locationController, NotificationCenter.messagesDeleted);
        getNotificationCenter().addObserver(locationController, NotificationCenter.replaceMessagesObjects);
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        ArrayList arrayList2;
        if (i == NotificationCenter.didReceiveNewMessages) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            Long l = (Long) objArr[0];
            long jLongValue = l.longValue();
            if (isSharingLocation(jLongValue) && (arrayList2 = (ArrayList) this.locationsCache.get(jLongValue)) != null) {
                ArrayList arrayList3 = (ArrayList) objArr[1];
                boolean z = false;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    MessageObject messageObject = (MessageObject) arrayList3.get(i3);
                    if (messageObject.isLiveLocation()) {
                        int i4 = 0;
                        while (true) {
                            if (i4 >= arrayList2.size()) {
                                arrayList2.add(messageObject.messageOwner);
                                break;
                            } else {
                                if (MessageObject.getFromChatId((TLRPC.Message) arrayList2.get(i4)) == messageObject.getFromChatId()) {
                                    arrayList2.set(i4, messageObject.messageOwner);
                                    break;
                                }
                                i4++;
                            }
                        }
                        z = true;
                    } else if (messageObject.messageOwner.action instanceof TLRPC.TL_messageActionGeoProximityReached) {
                        long dialogId = messageObject.getDialogId();
                        if (DialogObject.isUserDialog(dialogId)) {
                            setProximityLocation(dialogId, 0, false);
                        }
                    }
                }
                if (z) {
                    NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsCacheChanged, l, Integer.valueOf(this.currentAccount));
                    return;
                }
                return;
            }
            return;
        }
        if (i == NotificationCenter.messagesDeleted) {
            if (((Boolean) objArr[2]).booleanValue() || this.sharingLocationsUI.isEmpty()) {
                return;
            }
            ArrayList arrayList4 = (ArrayList) objArr[0];
            long jLongValue2 = ((Long) objArr[1]).longValue();
            ArrayList arrayList5 = null;
            for (int i5 = 0; i5 < this.sharingLocationsUI.size(); i5++) {
                SharingLocationInfo sharingLocationInfo = this.sharingLocationsUI.get(i5);
                MessageObject messageObject2 = sharingLocationInfo.messageObject;
                if (jLongValue2 == (messageObject2 != null ? messageObject2.getChannelId() : 0L) && arrayList4.contains(Integer.valueOf(sharingLocationInfo.mid))) {
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                    }
                    arrayList5.add(Long.valueOf(sharingLocationInfo.did));
                }
            }
            if (arrayList5 != null) {
                for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                    removeSharingLocation(((Long) arrayList5.get(i6)).longValue());
                }
                return;
            }
            return;
        }
        if (i == NotificationCenter.replaceMessagesObjects) {
            Long l2 = (Long) objArr[0];
            long jLongValue3 = l2.longValue();
            if (isSharingLocation(jLongValue3) && (arrayList = (ArrayList) this.locationsCache.get(jLongValue3)) != null) {
                ArrayList arrayList6 = (ArrayList) objArr[1];
                boolean z2 = false;
                for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                    MessageObject messageObject3 = (MessageObject) arrayList6.get(i7);
                    int i8 = 0;
                    while (true) {
                        if (i8 >= arrayList.size()) {
                            break;
                        }
                        if (MessageObject.getFromChatId((TLRPC.Message) arrayList.get(i8)) == messageObject3.getFromChatId()) {
                            if (!messageObject3.isLiveLocation()) {
                                arrayList.remove(i8);
                            } else {
                                arrayList.set(i8, messageObject3.messageOwner);
                            }
                            z2 = true;
                        } else {
                            i8++;
                        }
                    }
                }
                if (z2) {
                    NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsCacheChanged, l2, Integer.valueOf(this.currentAccount));
                }
            }
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider.IAPIConnectionCallbacks
    public void onConnected(Bundle bundle) {
        this.wasConnectedToPlayServices = true;
        try {
            ApplicationLoader.getLocationServiceProvider().checkLocationSettings(this.locationRequest, new Consumer() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda5
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    this.f$0.lambda$onConnected$4((Integer) obj);
                }
            });
        } catch (Throwable th) {
            FileLog.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnected$4(final Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            startFusedLocationRequest(true);
        } else if (iIntValue == 1) {
            Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onConnected$2(num);
                }
            });
        } else {
            if (iIntValue != 2) {
                return;
            }
            Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onConnected$3();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnected$2(final Integer num) {
        if (this.sharingLocations.isEmpty()) {
            return;
        }
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$onConnected$1(num);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnected$1(Integer num) {
        getNotificationCenter().lambda$postNotificationNameOnUIThread$1(NotificationCenter.needShowPlayServicesAlert, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnected$3() {
        this.servicesAvailable = Boolean.FALSE;
        try {
            this.apiClient.disconnect();
            start();
        } catch (Throwable unused) {
        }
    }

    public void startFusedLocationRequest(final boolean z) {
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$startFusedLocationRequest$5(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFusedLocationRequest$5(boolean z) {
        if (!z) {
            this.servicesAvailable = Boolean.FALSE;
        }
        if (this.sharingLocations.isEmpty()) {
            return;
        }
        if (z) {
            try {
                ApplicationLoader.getLocationServiceProvider().getLastLocation(new Consumer() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda7
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        this.f$0.setLastKnownLocation((Location) obj);
                    }
                });
                ApplicationLoader.getLocationServiceProvider().requestLocationUpdates(this.locationRequest, this.fusedLocationListener);
                return;
            } catch (Throwable th) {
                FileLog.e(th);
                return;
            }
        }
        start();
    }

    @Override // org.telegram.messenger.ILocationServiceProvider.IAPIOnConnectionFailedListener
    public void onConnectionFailed() {
        if (this.wasConnectedToPlayServices) {
            return;
        }
        this.servicesAvailable = Boolean.FALSE;
        if (this.started) {
            this.started = false;
            start();
        }
    }

    private boolean checkServices() {
        if (this.servicesAvailable == null) {
            this.servicesAvailable = Boolean.valueOf(ApplicationLoader.getLocationServiceProvider().checkServices());
        }
        return this.servicesAvailable.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void broadcastLastKnownLocation(boolean r19) {
        /*
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.LocationController.broadcastLastKnownLocation(boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$broadcastLastKnownLocation$7(final SharingLocationInfo sharingLocationInfo, int[] iArr, TLRPC.TL_messages_editMessage tL_messages_editMessage, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (tL_error.text.equals("MESSAGE_ID_INVALID")) {
                this.sharingLocations.remove(sharingLocationInfo);
                this.sharingLocationsMap.remove(sharingLocationInfo.did);
                saveSharingLocation(sharingLocationInfo, 1);
                this.requests.delete(iArr[0]);
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.lambda$broadcastLastKnownLocation$6(sharingLocationInfo);
                    }
                });
                return;
            }
            return;
        }
        if ((tL_messages_editMessage.flags & 8) != 0) {
            sharingLocationInfo.lastSentProximityMeters = tL_messages_editMessage.media.proximity_notification_radius;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        boolean z = false;
        for (int i = 0; i < updates.updates.size(); i++) {
            TLRPC.Update update = updates.updates.get(i);
            if (update instanceof TLRPC.TL_updateEditMessage) {
                sharingLocationInfo.messageObject.messageOwner = ((TLRPC.TL_updateEditMessage) update).message;
            } else if (update instanceof TLRPC.TL_updateEditChannelMessage) {
                sharingLocationInfo.messageObject.messageOwner = ((TLRPC.TL_updateEditChannelMessage) update).message;
            }
            z = true;
        }
        if (z) {
            saveSharingLocation(sharingLocationInfo, 0);
        }
        getMessagesController().processUpdates(updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$broadcastLastKnownLocation$6(SharingLocationInfo sharingLocationInfo) {
        this.sharingLocationsUI.remove(sharingLocationInfo);
        this.sharingLocationsMapUI.remove(sharingLocationInfo.did);
        if (this.sharingLocationsUI.isEmpty()) {
            stopService();
        }
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsChanged, new Object[0]);
    }

    private boolean shouldStopGps() {
        return SystemClock.elapsedRealtime() > this.locationEndWatchTime;
    }

    protected void setNewLocationEndWatchTime() {
        if (this.sharingLocations.isEmpty()) {
            return;
        }
        this.locationEndWatchTime = SystemClock.elapsedRealtime() + 65000;
        start();
    }

    protected void update() {
        getUserConfig();
        if (!this.sharingLocations.isEmpty()) {
            int i = 0;
            while (i < this.sharingLocations.size()) {
                final SharingLocationInfo sharingLocationInfo = this.sharingLocations.get(i);
                if (sharingLocationInfo.stopTime <= getConnectionsManager().getCurrentTime()) {
                    this.sharingLocations.remove(i);
                    this.sharingLocationsMap.remove(sharingLocationInfo.did);
                    saveSharingLocation(sharingLocationInfo, 1);
                    AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.lambda$update$8(sharingLocationInfo);
                        }
                    });
                    i--;
                }
                i++;
            }
        }
        if (this.started) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.lastLocationByMaps || Math.abs(this.lastLocationStartTime - jElapsedRealtime) > 10000 || shouldSendLocationNow()) {
                this.lastLocationByMaps = false;
                this.locationSentSinceLastMapUpdate = true;
                boolean z = SystemClock.elapsedRealtime() - this.lastLocationSendTime > 2000;
                this.lastLocationStartTime = jElapsedRealtime;
                this.lastLocationSendTime = SystemClock.elapsedRealtime();
                broadcastLastKnownLocation(z);
                return;
            }
            return;
        }
        if (this.sharingLocations.isEmpty() || Math.abs(this.lastLocationSendTime - SystemClock.elapsedRealtime()) <= 30000) {
            return;
        }
        this.lastLocationStartTime = SystemClock.elapsedRealtime();
        start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$update$8(SharingLocationInfo sharingLocationInfo) {
        this.sharingLocationsUI.remove(sharingLocationInfo);
        this.sharingLocationsMapUI.remove(sharingLocationInfo.did);
        if (this.sharingLocationsUI.isEmpty()) {
            stopService();
        }
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsChanged, new Object[0]);
    }

    private boolean shouldSendLocationNow() {
        return shouldStopGps() && Math.abs(this.lastLocationSendTime - SystemClock.elapsedRealtime()) >= 2000;
    }

    public void cleanup() {
        this.sharingLocationsUI.clear();
        this.sharingLocationsMapUI.clear();
        this.locationsCache.clear();
        this.cacheRequests.clear();
        this.lastReadLocationTime.clear();
        stopService();
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$cleanup$9();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cleanup$9() {
        this.locationEndWatchTime = 0L;
        this.requests.clear();
        this.sharingLocationsMap.clear();
        this.sharingLocations.clear();
        setLastKnownLocation(null);
        stop(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastKnownLocation(Location location) {
        if (location == null || (SystemClock.elapsedRealtimeNanos() - location.getElapsedRealtimeNanos()) / 1000000000 <= 300) {
            this.lastKnownLocation = location;
            if (location != null) {
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        LocationController.lambda$setLastKnownLocation$10();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setLastKnownLocation$10() {
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.newLocationAvailable, new Object[0]);
    }

    protected void addSharingLocation(TLRPC.Message message) {
        final SharingLocationInfo sharingLocationInfo = new SharingLocationInfo();
        sharingLocationInfo.did = message.dialog_id;
        sharingLocationInfo.mid = message.id;
        TLRPC.MessageMedia messageMedia = message.media;
        sharingLocationInfo.period = messageMedia.period;
        int i = messageMedia.proximity_notification_radius;
        sharingLocationInfo.proximityMeters = i;
        sharingLocationInfo.lastSentProximityMeters = i;
        sharingLocationInfo.account = this.currentAccount;
        sharingLocationInfo.messageObject = new MessageObject(this.currentAccount, message, false, false);
        if (sharingLocationInfo.period == Integer.MAX_VALUE) {
            sharingLocationInfo.stopTime = ConnectionsManager.DEFAULT_DATACENTER_ID;
        } else {
            sharingLocationInfo.stopTime = getConnectionsManager().getCurrentTime() + sharingLocationInfo.period;
        }
        final SharingLocationInfo sharingLocationInfo2 = (SharingLocationInfo) this.sharingLocationsMap.get(sharingLocationInfo.did);
        this.sharingLocationsMap.put(sharingLocationInfo.did, sharingLocationInfo);
        if (sharingLocationInfo2 != null) {
            this.sharingLocations.remove(sharingLocationInfo2);
        }
        this.sharingLocations.add(sharingLocationInfo);
        saveSharingLocation(sharingLocationInfo, 0);
        this.lastLocationSendTime = SystemClock.elapsedRealtime() - 25000;
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$addSharingLocation$11(sharingLocationInfo2, sharingLocationInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSharingLocation$11(SharingLocationInfo sharingLocationInfo, SharingLocationInfo sharingLocationInfo2) {
        if (sharingLocationInfo != null) {
            this.sharingLocationsUI.remove(sharingLocationInfo);
        }
        this.sharingLocationsUI.add(sharingLocationInfo2);
        this.sharingLocationsMapUI.put(sharingLocationInfo2.did, sharingLocationInfo2);
        startService();
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsChanged, new Object[0]);
    }

    public boolean isSharingLocation(long j) {
        return this.sharingLocationsMapUI.indexOfKey(j) >= 0;
    }

    public SharingLocationInfo getSharingLocationInfo(long j) {
        return (SharingLocationInfo) this.sharingLocationsMapUI.get(j);
    }

    public boolean setProximityLocation(final long j, final int i, boolean z) {
        SharingLocationInfo sharingLocationInfo = (SharingLocationInfo) this.sharingLocationsMapUI.get(j);
        if (sharingLocationInfo != null) {
            sharingLocationInfo.proximityMeters = i;
        }
        getMessagesStorage().getStorageQueue().postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setProximityLocation$12(i, j);
            }
        });
        if (z) {
            Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$setProximityLocation$13();
                }
            });
        }
        return sharingLocationInfo != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setProximityLocation$12(int i, long j) {
        try {
            SQLitePreparedStatement sQLitePreparedStatementExecuteFast = getMessagesStorage().getDatabase().executeFast("UPDATE sharing_locations SET proximity = ? WHERE uid = ?");
            sQLitePreparedStatementExecuteFast.requery();
            sQLitePreparedStatementExecuteFast.bindInteger(1, i);
            sQLitePreparedStatementExecuteFast.bindLong(2, j);
            sQLitePreparedStatementExecuteFast.step();
            sQLitePreparedStatementExecuteFast.dispose();
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setProximityLocation$13() {
        broadcastLastKnownLocation(true);
    }

    public static int getHeading(Location location) {
        float bearing = location.getBearing();
        return (bearing <= 0.0f || bearing >= 1.0f) ? (int) bearing : bearing < 0.5f ? 360 : 1;
    }

    private void loadSharingLocations() {
        getMessagesStorage().getStorageQueue().postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadSharingLocations$17();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadSharingLocations$17() {
        final ArrayList arrayList = new ArrayList();
        final ArrayList<TLRPC.User> arrayList2 = new ArrayList<>();
        final ArrayList<TLRPC.Chat> arrayList3 = new ArrayList<>();
        try {
            ArrayList<Long> arrayList4 = new ArrayList<>();
            ArrayList arrayList5 = new ArrayList();
            SQLiteCursor sQLiteCursorQueryFinalized = getMessagesStorage().getDatabase().queryFinalized("SELECT uid, mid, date, period, message, proximity FROM sharing_locations WHERE 1", new Object[0]);
            while (sQLiteCursorQueryFinalized.next()) {
                SharingLocationInfo sharingLocationInfo = new SharingLocationInfo();
                sharingLocationInfo.did = sQLiteCursorQueryFinalized.longValue(0);
                sharingLocationInfo.mid = sQLiteCursorQueryFinalized.intValue(1);
                sharingLocationInfo.stopTime = sQLiteCursorQueryFinalized.intValue(2);
                sharingLocationInfo.period = sQLiteCursorQueryFinalized.intValue(3);
                sharingLocationInfo.proximityMeters = sQLiteCursorQueryFinalized.intValue(5);
                sharingLocationInfo.account = this.currentAccount;
                NativeByteBuffer nativeByteBufferByteBufferValue = sQLiteCursorQueryFinalized.byteBufferValue(4);
                if (nativeByteBufferByteBufferValue != null) {
                    MessageObject messageObject = new MessageObject(this.currentAccount, TLRPC.Message.TLdeserialize(nativeByteBufferByteBufferValue, nativeByteBufferByteBufferValue.readInt32(false), false), false, false);
                    sharingLocationInfo.messageObject = messageObject;
                    MessagesStorage.addUsersAndChatsFromMessage(messageObject.messageOwner, arrayList4, arrayList5, null);
                    nativeByteBufferByteBufferValue.reuse();
                }
                arrayList.add(sharingLocationInfo);
                if (DialogObject.isChatDialog(sharingLocationInfo.did)) {
                    if (!arrayList5.contains(Long.valueOf(-sharingLocationInfo.did))) {
                        arrayList5.add(Long.valueOf(-sharingLocationInfo.did));
                    }
                } else if (DialogObject.isUserDialog(sharingLocationInfo.did) && !arrayList4.contains(Long.valueOf(sharingLocationInfo.did))) {
                    arrayList4.add(Long.valueOf(sharingLocationInfo.did));
                }
            }
            sQLiteCursorQueryFinalized.dispose();
            if (!arrayList5.isEmpty()) {
                getMessagesStorage().getChatsInternal(TextUtils.join(StringUtils.COMMA, arrayList5), arrayList3);
            }
            getMessagesStorage().getUsersInternal(arrayList4, arrayList2);
        } catch (Exception e) {
            FileLog.e(e);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda27
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadSharingLocations$16(arrayList2, arrayList3, arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadSharingLocations$16(ArrayList arrayList, ArrayList arrayList2, final ArrayList arrayList3) {
        getMessagesController().putUsers(arrayList, true);
        getMessagesController().putChats(arrayList2, true);
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadSharingLocations$15(arrayList3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadSharingLocations$15(final ArrayList arrayList) {
        this.sharingLocations.addAll(arrayList);
        for (int i = 0; i < this.sharingLocations.size(); i++) {
            SharingLocationInfo sharingLocationInfo = this.sharingLocations.get(i);
            this.sharingLocationsMap.put(sharingLocationInfo.did, sharingLocationInfo);
        }
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadSharingLocations$14(arrayList);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadSharingLocations$14(ArrayList arrayList) {
        this.sharingLocationsUI.addAll(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            SharingLocationInfo sharingLocationInfo = (SharingLocationInfo) arrayList.get(i);
            this.sharingLocationsMapUI.put(sharingLocationInfo.did, sharingLocationInfo);
        }
        startService();
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsChanged, new Object[0]);
    }

    private void saveSharingLocation(final SharingLocationInfo sharingLocationInfo, final int i) {
        getMessagesStorage().getStorageQueue().postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$saveSharingLocation$18(i, sharingLocationInfo);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$saveSharingLocation$18(int i, SharingLocationInfo sharingLocationInfo) {
        try {
            if (i == 2) {
                getMessagesStorage().getDatabase().executeFast("DELETE FROM sharing_locations WHERE 1").stepThis().dispose();
            } else if (i == 1) {
                if (sharingLocationInfo == null) {
                    return;
                }
                getMessagesStorage().getDatabase().executeFast("DELETE FROM sharing_locations WHERE uid = " + sharingLocationInfo.did).stepThis().dispose();
            } else {
                if (sharingLocationInfo == null) {
                    return;
                }
                SQLitePreparedStatement sQLitePreparedStatementExecuteFast = getMessagesStorage().getDatabase().executeFast("REPLACE INTO sharing_locations VALUES(?, ?, ?, ?, ?, ?)");
                sQLitePreparedStatementExecuteFast.requery();
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(sharingLocationInfo.messageObject.messageOwner.getObjectSize());
                sharingLocationInfo.messageObject.messageOwner.serializeToStream(nativeByteBuffer);
                sQLitePreparedStatementExecuteFast.bindLong(1, sharingLocationInfo.did);
                sQLitePreparedStatementExecuteFast.bindInteger(2, sharingLocationInfo.mid);
                sQLitePreparedStatementExecuteFast.bindInteger(3, sharingLocationInfo.stopTime);
                sQLitePreparedStatementExecuteFast.bindInteger(4, sharingLocationInfo.period);
                sQLitePreparedStatementExecuteFast.bindByteBuffer(5, nativeByteBuffer);
                sQLitePreparedStatementExecuteFast.bindInteger(6, sharingLocationInfo.proximityMeters);
                sQLitePreparedStatementExecuteFast.step();
                sQLitePreparedStatementExecuteFast.dispose();
                nativeByteBuffer.reuse();
            }
        } catch (Exception e) {
            FileLog.e(e);
        }
    }

    public void removeSharingLocation(final long j) {
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$removeSharingLocation$21(j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeSharingLocation$21(long j) {
        final SharingLocationInfo sharingLocationInfo = (SharingLocationInfo) this.sharingLocationsMap.get(j);
        this.sharingLocationsMap.remove(j);
        if (sharingLocationInfo != null) {
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().getInputPeer(sharingLocationInfo.did);
            tL_messages_editMessage.id = sharingLocationInfo.mid;
            tL_messages_editMessage.flags |= 16384;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = true;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
            getConnectionsManager().sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda15
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    this.f$0.lambda$removeSharingLocation$19(tLObject, tL_error);
                }
            });
            this.sharingLocations.remove(sharingLocationInfo);
            saveSharingLocation(sharingLocationInfo, 1);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$removeSharingLocation$20(sharingLocationInfo);
                }
            });
            if (this.sharingLocations.isEmpty()) {
                stop(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeSharingLocation$19(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            return;
        }
        getMessagesController().processUpdates((TLRPC.Updates) tLObject, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeSharingLocation$20(SharingLocationInfo sharingLocationInfo) {
        this.sharingLocationsUI.remove(sharingLocationInfo);
        this.sharingLocationsMapUI.remove(sharingLocationInfo.did);
        if (this.sharingLocationsUI.isEmpty()) {
            stopService();
        }
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsChanged, new Object[0]);
    }

    private void startService() {
        try {
            if (!PermissionRequest.hasPermission("android.permission.ACCESS_COARSE_LOCATION") && !PermissionRequest.hasPermission("android.permission.ACCESS_FINE_LOCATION")) {
                return;
            }
            ApplicationLoader.applicationContext.startService(new Intent(ApplicationLoader.applicationContext, (Class<?>) LocationSharingService.class));
        } catch (Throwable th) {
            FileLog.e(th);
        }
    }

    private void stopService() {
        ApplicationLoader.applicationContext.stopService(new Intent(ApplicationLoader.applicationContext, (Class<?>) LocationSharingService.class));
    }

    public void removeAllLocationSharings() {
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$removeAllLocationSharings$24();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeAllLocationSharings$24() {
        for (int i = 0; i < this.sharingLocations.size(); i++) {
            SharingLocationInfo sharingLocationInfo = this.sharingLocations.get(i);
            TLRPC.TL_messages_editMessage tL_messages_editMessage = new TLRPC.TL_messages_editMessage();
            tL_messages_editMessage.peer = getMessagesController().getInputPeer(sharingLocationInfo.did);
            tL_messages_editMessage.id = sharingLocationInfo.mid;
            tL_messages_editMessage.flags |= 16384;
            TLRPC.TL_inputMediaGeoLive tL_inputMediaGeoLive = new TLRPC.TL_inputMediaGeoLive();
            tL_messages_editMessage.media = tL_inputMediaGeoLive;
            tL_inputMediaGeoLive.stopped = true;
            tL_inputMediaGeoLive.geo_point = new TLRPC.TL_inputGeoPointEmpty();
            getConnectionsManager().sendRequest(tL_messages_editMessage, new RequestDelegate() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda24
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    this.f$0.lambda$removeAllLocationSharings$22(tLObject, tL_error);
                }
            });
        }
        this.sharingLocations.clear();
        this.sharingLocationsMap.clear();
        saveSharingLocation(null, 2);
        stop(true);
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$removeAllLocationSharings$23();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeAllLocationSharings$22(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            return;
        }
        getMessagesController().processUpdates((TLRPC.Updates) tLObject, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeAllLocationSharings$23() {
        this.sharingLocationsUI.clear();
        this.sharingLocationsMapUI.clear();
        stopService();
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsChanged, new Object[0]);
    }

    public void setMapLocation(Location location, boolean z) {
        Location location2;
        if (location == null) {
            return;
        }
        this.lastLocationByMaps = true;
        if (z || ((location2 = this.lastKnownLocation) != null && location2.distanceTo(location) >= 20.0f)) {
            this.lastLocationSendTime = SystemClock.elapsedRealtime() - 30000;
            this.locationSentSinceLastMapUpdate = false;
        } else if (this.locationSentSinceLastMapUpdate) {
            this.lastLocationSendTime = SystemClock.elapsedRealtime() - 10000;
            this.locationSentSinceLastMapUpdate = false;
        }
        setLastKnownLocation(location);
    }

    private void start() {
        if (this.started) {
            return;
        }
        this.lastLocationStartTime = SystemClock.elapsedRealtime();
        this.started = true;
        if (checkServices()) {
            try {
                this.apiClient.connect();
                return;
            } catch (Throwable th) {
                FileLog.e(th);
            }
        }
        try {
            this.locationManager.requestLocationUpdates("gps", 1L, 0.0f, this.gpsLocationListener);
        } catch (Exception e) {
            FileLog.e(e);
        }
        try {
            this.locationManager.requestLocationUpdates("network", 1L, 0.0f, this.networkLocationListener);
        } catch (Exception e2) {
            FileLog.e(e2);
        }
        try {
            this.locationManager.requestLocationUpdates("passive", 1L, 0.0f, this.passiveLocationListener);
        } catch (Exception e3) {
            FileLog.e(e3);
        }
        if (this.lastKnownLocation == null) {
            try {
                setLastKnownLocation(this.locationManager.getLastKnownLocation("gps"));
                if (this.lastKnownLocation == null) {
                    setLastKnownLocation(this.locationManager.getLastKnownLocation("network"));
                }
            } catch (Exception e4) {
                FileLog.e(e4);
            }
        }
    }

    private void stop(boolean z) {
        this.started = false;
        if (checkServices()) {
            try {
                ApplicationLoader.getLocationServiceProvider().removeLocationUpdates(this.fusedLocationListener);
                this.apiClient.disconnect();
            } catch (Throwable th) {
                FileLog.e(th, false);
            }
        }
        this.locationManager.removeUpdates(this.gpsLocationListener);
        if (z) {
            this.locationManager.removeUpdates(this.networkLocationListener);
            this.locationManager.removeUpdates(this.passiveLocationListener);
        }
    }

    public Location getLastKnownLocation() {
        return this.lastKnownLocation;
    }

    public void loadLiveLocations(final long j) {
        if (this.cacheRequests.indexOfKey(j) >= 0) {
            return;
        }
        this.cacheRequests.put(j, Boolean.TRUE);
        TLRPC.TL_messages_getRecentLocations tL_messages_getRecentLocations = new TLRPC.TL_messages_getRecentLocations();
        tL_messages_getRecentLocations.peer = getMessagesController().getInputPeer(j);
        tL_messages_getRecentLocations.limit = 100;
        getConnectionsManager().sendRequest(tL_messages_getRecentLocations, new RequestDelegate() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda23
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                this.f$0.lambda$loadLiveLocations$26(j, tLObject, tL_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadLiveLocations$26(final long j, final TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            return;
        }
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadLiveLocations$25(j, tLObject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadLiveLocations$25(long j, TLObject tLObject) {
        this.cacheRequests.delete(j);
        TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
        int i = 0;
        while (i < messages_messages.messages.size()) {
            if (!(((TLRPC.Message) messages_messages.messages.get(i)).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                messages_messages.messages.remove(i);
                i--;
            }
            i++;
        }
        getMessagesStorage().putUsersAndChats(messages_messages.users, messages_messages.chats, true, true);
        getMessagesController().putUsers(messages_messages.users, false);
        getMessagesController().putChats(messages_messages.chats, false);
        this.locationsCache.put(j, messages_messages.messages);
        NotificationCenter.getGlobalInstance().lambda$postNotificationNameOnUIThread$1(NotificationCenter.liveLocationsCacheChanged, Long.valueOf(j), Integer.valueOf(this.currentAccount));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Type inference failed for: r1v10, types: [org.telegram.tgnet.TLRPC$TL_channels_readMessageContents] */
    /* JADX WARN: Type inference failed for: r1v6, types: [org.telegram.tgnet.TLRPC$TL_messages_readMessageContents] */
    /* JADX WARN: Type inference failed for: r1v7, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r7v2, types: [org.telegram.tgnet.ConnectionsManager] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void markLiveLoactionsAsRead(long r7) {
        /*
            r6 = this;
            boolean r0 = org.telegram.messenger.DialogObject.isEncryptedDialog(r7)
            if (r0 == 0) goto L7
            return
        L7:
            androidx.collection.LongSparseArray r0 = r6.locationsCache
            java.lang.Object r0 = r0.get(r7)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto La2
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L19
            goto La2
        L19:
            androidx.collection.LongSparseArray r1 = r6.lastReadLocationTime
            java.lang.Object r1 = r1.get(r7)
            java.lang.Integer r1 = (java.lang.Integer) r1
            long r2 = android.os.SystemClock.elapsedRealtime()
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 / r4
            int r2 = (int) r2
            if (r1 == 0) goto L34
            int r1 = r1.intValue()
            int r1 = r1 + 60
            if (r1 <= r2) goto L34
            return
        L34:
            androidx.collection.LongSparseArray r1 = r6.lastReadLocationTime
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.put(r7, r2)
            boolean r1 = org.telegram.messenger.DialogObject.isChatDialog(r7)
            r2 = 0
            if (r1 == 0) goto L77
            long r7 = -r7
            int r1 = r6.currentAccount
            boolean r1 = org.telegram.messenger.ChatObject.isChannel(r7, r1)
            if (r1 == 0) goto L77
            org.telegram.tgnet.TLRPC$TL_channels_readMessageContents r1 = new org.telegram.tgnet.TLRPC$TL_channels_readMessageContents
            r1.<init>()
            int r3 = r0.size()
        L56:
            if (r2 >= r3) goto L6c
            java.util.ArrayList r4 = r1.id
            java.lang.Object r5 = r0.get(r2)
            org.telegram.tgnet.TLRPC$Message r5 = (org.telegram.tgnet.TLRPC.Message) r5
            int r5 = r5.id
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.add(r5)
            int r2 = r2 + 1
            goto L56
        L6c:
            org.telegram.messenger.MessagesController r0 = r6.getMessagesController()
            org.telegram.tgnet.TLRPC$InputChannel r7 = r0.getInputChannel(r7)
            r1.channel = r7
            goto L96
        L77:
            org.telegram.tgnet.TLRPC$TL_messages_readMessageContents r1 = new org.telegram.tgnet.TLRPC$TL_messages_readMessageContents
            r1.<init>()
            int r7 = r0.size()
        L80:
            if (r2 >= r7) goto L96
            java.util.ArrayList r8 = r1.id
            java.lang.Object r3 = r0.get(r2)
            org.telegram.tgnet.TLRPC$Message r3 = (org.telegram.tgnet.TLRPC.Message) r3
            int r3 = r3.id
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r8.add(r3)
            int r2 = r2 + 1
            goto L80
        L96:
            org.telegram.tgnet.ConnectionsManager r7 = r6.getConnectionsManager()
            org.telegram.messenger.LocationController$$ExternalSyntheticLambda29 r8 = new org.telegram.messenger.LocationController$$ExternalSyntheticLambda29
            r8.<init>()
            r7.sendRequest(r1, r8)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.LocationController.markLiveLoactionsAsRead(long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$markLiveLoactionsAsRead$27(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof TLRPC.TL_messages_affectedMessages) {
            TLRPC.TL_messages_affectedMessages tL_messages_affectedMessages = (TLRPC.TL_messages_affectedMessages) tLObject;
            getMessagesController().processNewDifferenceParams(-1, tL_messages_affectedMessages.pts, -1, tL_messages_affectedMessages.pts_count);
        }
    }

    public static int getLocationsCount() {
        int size = 0;
        for (int i = 0; i < 4; i++) {
            size += getInstance(i).sharingLocationsUI.size();
        }
        return size;
    }

    public static void fetchLocationAddress(Location location, LocationFetchCallback locationFetchCallback) {
        fetchLocationAddress(location, 0, locationFetchCallback);
    }

    public static void fetchLocationAddress(final Location location, final int i, final LocationFetchCallback locationFetchCallback) {
        Locale systemDefaultLocale;
        if (locationFetchCallback == null) {
            return;
        }
        Runnable runnable = callbacks.get(locationFetchCallback);
        if (runnable != null) {
            Utilities.globalQueue.cancelRunnable(runnable);
            callbacks.remove(locationFetchCallback);
        }
        if (location == null) {
            locationFetchCallback.onLocationAddressAvailable(null, null, null, null, null);
            return;
        }
        try {
            systemDefaultLocale = LocaleController.getInstance().getCurrentLocale();
        } catch (Exception unused) {
            systemDefaultLocale = LocaleController.getInstance().getSystemDefaultLocale();
        }
        final Locale locale = systemDefaultLocale;
        final Locale locale2 = locale.getLanguage().contains("en") ? locale : Locale.US;
        DispatchQueue dispatchQueue = Utilities.globalQueue;
        Runnable runnable2 = new Runnable() { // from class: org.telegram.messenger.LocationController$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                LocationController.lambda$fetchLocationAddress$29(locale, location, i, locale2, locationFetchCallback);
            }
        };
        dispatchQueue.postRunnable(runnable2, 300L);
        callbacks.put(locationFetchCallback, runnable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|356|3|(1:(1:6)(1:7))(1:8)|9|(5:11|(1:17)(1:15)|18|(13:20|362|21|24|(8:366|26|352|27|368|28|348|29)(1:31)|32|(4:35|(2:37|(3:39|(2:42|40)|373)(1:372))(1:371)|43|33)|370|(4:46|(2:52|375)(1:376)|53|44)|374|54|(1:56)(1:57)|58)(17:59|(1:61)(1:62)|63|(1:65)|66|(1:68)|69|(7:71|(1:73)(1:74)|75|(1:77)|78|(1:80)|81)(1:82)|83|(1:90)(1:89)|91|(1:98)(9:95|(1:97)|100|(1:107)(25:104|(1:106)|109|(1:119)(3:115|(1:117)|118)|(9:121|(1:128)(1:127)|129|(1:136)(9:133|(1:135)|138|(1:145)(6:142|(1:144)|147|(1:157)(3:153|(1:155)|156)|158|(2:160|(2:161|(1:377)(2:163|(2:378|165)(1:166))))(0))|146|147|(4:149|157|158|(0)(0))(0)|342|343)|137|138|(5:140|145|146|147|(0)(0))(0)|342|343)(0)|167|(5:169|(1:171)|172|(3:174|(1:176)|177)|178)(1:179)|180|(1:182)(1:183)|184|185|(3:187|(1:189)|190)|(4:192|(3:194|(1:196)|197)|198|(3:200|(1:202)|203))|204|(3:206|(1:208)|209)|210|(9:212|(1:214)|215|216|(4:218|(1:220)|228|(5:233|(1:235)|243|(1:245)|246)(7:232|236|(3:238|(2:240|381)(2:241|380)|242)|379|243|(0)|246))(1:221)|222|(6:236|(0)|379|243|(0)|246)(7:228|(1:230)|233|(0)|243|(0)|246)|342|343)(1:247)|248|(3:250|(1:252)|253)|254|(3:256|(1:258)|259)|(4:261|(3:263|(1:265)|266)|267|(3:269|(1:271)|272))|273|(1:275)(1:276)|277)|108|109|(23:111|119|(0)(0)|167|(0)(0)|180|(0)(0)|184|185|(0)|(0)|204|(0)|210|(0)(0)|248|(0)|254|(0)|(0)|273|(0)(0)|277)(0)|342|343)|99|100|(5:102|107|108|109|(0)(0))(0)|342|343)|278)(3:279|(1:281)(1:282)|283)|284|(9:286|358|287|(1:289)(1:290)|291|(2:293|(1:295)(1:296))(1:298)|297|299|(4:301|(1:303)|304|(1:306)))(1:309)|360|310|311|(9:313|364|314|(1:316)|317|(1:319)|320|(1:322)|323)(1:325)|(3:350|328|(6:330|354|331|332|342|343))|335|336|342|343|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x05e8, code lost:
    
        r8 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x05e9, code lost:
    
        r19 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f3 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0213 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0290 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02d2 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02f9 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x030d A[Catch: Exception -> 0x05ec, TRY_ENTER, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x031c A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0352 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036c A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03e2 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0409 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0422 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0438 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0446 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0482 A[Catch: Exception -> 0x05ec, TryCatch #4 {Exception -> 0x05ec, blocks: (B:3:0x001a, B:9:0x004c, B:11:0x0053, B:13:0x005c, B:15:0x0062, B:20:0x006e, B:24:0x0079, B:31:0x009c, B:33:0x00a0, B:35:0x00a6, B:37:0x00ac, B:39:0x00b9, B:40:0x00bd, B:42:0x00c0, B:43:0x00ca, B:44:0x00cc, B:46:0x00d2, B:48:0x00de, B:50:0x00e8, B:53:0x00fb, B:52:0x00f6, B:54:0x00fd, B:284:0x04b9, B:286:0x04bf, B:57:0x0105, B:59:0x0113, B:61:0x012d, B:63:0x0134, B:65:0x013a, B:66:0x013e, B:68:0x0144, B:71:0x014c, B:73:0x0152, B:75:0x0159, B:77:0x015f, B:78:0x0163, B:80:0x0169, B:81:0x016d, B:83:0x0177, B:85:0x017d, B:87:0x0187, B:89:0x0195, B:91:0x019b, B:93:0x01a1, B:95:0x01ab, B:97:0x01bb, B:100:0x01c4, B:102:0x01ca, B:104:0x01d4, B:106:0x01e4, B:109:0x01ed, B:111:0x01f3, B:113:0x01f9, B:115:0x0203, B:117:0x0209, B:118:0x020c, B:121:0x0213, B:123:0x021a, B:125:0x0224, B:127:0x0232, B:129:0x0238, B:131:0x023e, B:133:0x0248, B:135:0x0258, B:138:0x0261, B:140:0x0267, B:142:0x0271, B:144:0x0281, B:147:0x028a, B:149:0x0290, B:151:0x0296, B:153:0x02a0, B:155:0x02a6, B:156:0x02a9, B:158:0x02ae, B:161:0x02b5, B:163:0x02ba, B:166:0x02c9, B:167:0x02cc, B:169:0x02d2, B:171:0x02d8, B:172:0x02db, B:174:0x02e0, B:176:0x02e6, B:177:0x02e9, B:180:0x02ef, B:182:0x02f9, B:184:0x02ff, B:187:0x030d, B:189:0x0313, B:190:0x0316, B:192:0x031c, B:194:0x0326, B:196:0x032c, B:197:0x032f, B:198:0x0332, B:200:0x033c, B:202:0x0342, B:203:0x0345, B:204:0x0348, B:206:0x0352, B:208:0x0358, B:209:0x035b, B:210:0x035e, B:212:0x036c, B:214:0x0372, B:215:0x0375, B:218:0x038e, B:222:0x039f, B:224:0x03a5, B:226:0x03ae, B:236:0x03d7, B:238:0x03e2, B:240:0x03ea, B:242:0x0400, B:243:0x0403, B:245:0x0409, B:246:0x040c, B:248:0x0418, B:250:0x0422, B:252:0x0428, B:253:0x042b, B:254:0x042e, B:256:0x0438, B:258:0x043e, B:259:0x0441, B:261:0x0446, B:263:0x0450, B:265:0x0456, B:266:0x0459, B:267:0x045c, B:269:0x0466, B:271:0x046c, B:272:0x046f, B:273:0x0472, B:276:0x0482, B:228:0x03b7, B:230:0x03c3, B:233:0x03ca, B:282:0x0498, B:7:0x0035), top: B:356:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void lambda$fetchLocationAddress$29(java.util.Locale r24, final android.location.Location r25, int r26, java.util.Locale r27, final org.telegram.messenger.LocationController.LocationFetchCallback r28) {
        /*
            Method dump skipped, instruction units count: 1564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.LocationController.lambda$fetchLocationAddress$29(java.util.Locale, android.location.Location, int, java.util.Locale, org.telegram.messenger.LocationController$LocationFetchCallback):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$fetchLocationAddress$28(LocationFetchCallback locationFetchCallback, String str, String str2, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, TLRPC.TL_messageMediaVenue tL_messageMediaVenue2, Location location) {
        callbacks.remove(locationFetchCallback);
        locationFetchCallback.onLocationAddressAvailable(str, str2, tL_messageMediaVenue, tL_messageMediaVenue2, location);
    }

    public static String countryCodeToEmoji(String str) {
        if (str == null) {
            return null;
        }
        String upperCase = str.toUpperCase();
        int iCodePointCount = upperCase.codePointCount(0, upperCase.length());
        if (iCodePointCount > 2) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iCodePointCount; i++) {
            sb.append(Character.toChars(Character.codePointAt(upperCase, i) - (-127397)));
        }
        return sb.toString();
    }

    public static String detectOcean(double d, double d2) {
        if (d2 > 65.0d) {
            return "Arctic Ocean";
        }
        if (d > -88.0d && d < 40.0d && d2 > 0.0d) {
            return "Atlantic Ocean";
        }
        if (d > -60.0d && d < 20.0d && d2 <= 0.0d) {
            return "Atlantic Ocean";
        }
        if (d2 <= 30.0d && d >= 20.0d && d < 150.0d) {
            return "Indian Ocean";
        }
        if ((d > 106.0d || d < -60.0d) && d2 > 0.0d) {
            return "Pacific Ocean";
        }
        if ((d > 150.0d || d < -60.0d) && d2 <= 0.0d) {
            return "Pacific Ocean";
        }
        return null;
    }
}
