package ru.dahl.messenger.data.rest;

import kotlin.Unit;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PATCH;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ru.dahl.messenger.data.entity.DahlSettingsObject;
import ru.dahl.messenger.data.entity.TelegaConfigResponse;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: SettingsService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface SettingsService {
    @GET("api/account/config")
    Call<TelegaConfigResponse> getSettings(@Query(Tracker.InviteAnalyticsConstants.PARAM_TYPE) String str);

    @GET("api/account/config")
    Call<TelegaConfigResponse> getUserSettings(@Query(Tracker.InviteAnalyticsConstants.PARAM_TYPE) String str);

    @PATCH("api/account/config")
    Call<Unit> patchSettings(@Body DahlSettingsObject dahlSettingsObject);

    @POST("api/account/config/reset")
    Call<Unit> resetSettings();

    /* JADX INFO: compiled from: SettingsService.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Call getSettings$default(SettingsService settingsService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSettings");
            }
            if ((i & 1) != 0) {
                str = ConfigType.SESSION.getValue();
            }
            return settingsService.getSettings(str);
        }

        public static /* synthetic */ Call getUserSettings$default(SettingsService settingsService, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUserSettings");
            }
            if ((i & 1) != 0) {
                str = ConfigType.USER.getValue();
            }
            return settingsService.getUserSettings(str);
        }
    }
}
