package com.google.firebase.remoteconfig.ktx;

import androidx.annotation.Keep;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class FirebaseConfigLegacyRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component> getComponents() {
        return CollectionsKt.listOf(LibraryVersionComponent.create("fire-cfg-ktx", "22.1.2"));
    }
}
