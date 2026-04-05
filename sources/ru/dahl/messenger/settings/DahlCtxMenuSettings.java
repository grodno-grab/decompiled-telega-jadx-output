package ru.dahl.messenger.settings;

/* JADX INFO: compiled from: DahlCtxMenuSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlCtxMenuSettings {
    public static final DahlCtxMenuSettings INSTANCE = new DahlCtxMenuSettings();

    public static /* synthetic */ void getAllowDownload$annotations() {
    }

    public static /* synthetic */ void getAllowForward$annotations() {
    }

    public static /* synthetic */ void getAllowForwardNoName$annotations() {
    }

    public static /* synthetic */ void getAllowForwardToSaved$annotations() {
    }

    public static /* synthetic */ void getAllowReply$annotations() {
    }

    public static /* synthetic */ void getAllowReplyPersonally$annotations() {
    }

    public static /* synthetic */ void getAllowReport$annotations() {
    }

    private DahlCtxMenuSettings() {
    }

    private final SettingsRepository getSettingsRepository() {
        return SettingsRepository.Companion.currentInstance();
    }

    public static final boolean getAllowDownload() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_download", true);
    }

    public static final void setAllowDownload(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_download", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getAllowReply() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_reply", true);
    }

    public static final void setAllowReply(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_reply", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getAllowForward() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_forward", true);
    }

    public static final void setAllowForward(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_forward", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getAllowReport() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_report", true);
    }

    public static final void setAllowReport(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_report", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getAllowForwardToSaved() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_save", false);
    }

    public static final void setAllowForwardToSaved(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_save", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getAllowForwardNoName() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_forward_no_name", false);
    }

    public static final void setAllowForwardNoName(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_forward_no_name", Boolean.valueOf(z), false, 4, null);
    }

    public static final boolean getAllowReplyPersonally() {
        return INSTANCE.getSettingsRepository().getBoolean("cm_reply_personally", false);
    }

    public static final void setAllowReplyPersonally(boolean z) {
        SettingsRepository.applySettingChange$default(INSTANCE.getSettingsRepository(), "cm_reply_personally", Boolean.valueOf(z), false, 4, null);
    }
}
