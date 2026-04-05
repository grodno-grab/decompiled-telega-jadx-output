package ru.ok.android.api.http;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoHttpApiEndpointException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NoHttpApiEndpointException extends NoSuchElementException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoHttpApiEndpointException(String authority) {
        super("No endpoint for authority " + authority);
        Intrinsics.checkNotNullParameter(authority, "authority");
    }
}
