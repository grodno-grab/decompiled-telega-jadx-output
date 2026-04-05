package org.telegram.messenger;

import android.content.Context;
import android.content.DialogInterface;
import android.os.CancellationSignal;
import android.util.Base64;
import androidx.credentials.CreateCredentialResponse;
import androidx.credentials.CreatePublicKeyCredentialRequest;
import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.GetPublicKeyCredentialOption;
import androidx.credentials.exceptions.CreateCredentialCancellationException;
import androidx.credentials.exceptions.CreateCredentialInterruptedException;
import androidx.credentials.exceptions.GetCredentialCancellationException;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.credentials.exceptions.GetCredentialInterruptedException;
import androidx.credentials.exceptions.NoCredentialException;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Arrays;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import org.json.JSONObject;
import org.telegram.messenger.PasskeysController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account$Passkey;
import org.telegram.tgnet.tl.TL_account$finishPasskeyLogin;
import org.telegram.tgnet.tl.TL_account$initPasskeyLogin;
import org.telegram.tgnet.tl.TL_account$inputPasskeyCredentialPublicKey;
import org.telegram.tgnet.tl.TL_account$inputPasskeyResponseLogin;
import org.telegram.tgnet.tl.TL_account$inputPasskeyResponseRegister;
import org.telegram.tgnet.tl.TL_account$passkeyLoginOptions;
import org.telegram.tgnet.tl.TL_account$passkeyRegistrationOptions;
import org.telegram.tgnet.tl.TL_account$registerPasskey;
import org.telegram.ui.ActionBar.AlertDialog;

/* JADX INFO: loaded from: classes4.dex */
public class PasskeysController {
    public static void create(final Context context, final int i, final Utilities.Callback2<TL_account$Passkey, String> callback2) {
        if (BuildVars.SUPPORTS_PASSKEYS) {
            final CredentialManager credentialManagerCreate = CredentialManager.create(context);
            final AlertDialog alertDialog = new AlertDialog(context, 3);
            alertDialog.showDelayed(500L);
            ConnectionsManager.getInstance(i).sendRequestTyped(new TLMethod() { // from class: org.telegram.tgnet.tl.TL_account$initPasskeyRegistration
                @Override // org.telegram.tgnet.TLMethod
                public TL_account$passkeyRegistrationOptions deserializeResponseT(InputSerializedData inputSerializedData, int i2, boolean z) {
                    return TL_account$passkeyRegistrationOptions.TLdeserialize(inputSerializedData, i2, z);
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(1117079528);
                }
            }, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda10
                @Override // org.telegram.messenger.Utilities.Callback2
                public final void run(Object obj, Object obj2) {
                    PasskeysController.lambda$create$8(alertDialog, callback2, credentialManagerCreate, context, i, (TL_account$passkeyRegistrationOptions) obj, (TLRPC.TL_error) obj2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$8(AlertDialog alertDialog, final Utilities.Callback2 callback2, CredentialManager credentialManager, final Context context, final int i, TL_account$passkeyRegistrationOptions tL_account$passkeyRegistrationOptions, TLRPC.TL_error tL_error) {
        alertDialog.dismiss();
        if (tL_error != null) {
            callback2.run(null, tL_error.text);
            return;
        }
        try {
            try {
                credentialManager.createCredential(context, new CreatePublicKeyCredentialRequest(new JSONObject(tL_account$passkeyRegistrationOptions.options.data).getJSONObject("publicKey").toString()), ktxCallback(new Utilities.Callback2() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda4
                    @Override // org.telegram.messenger.Utilities.Callback2
                    public final void run(Object obj, Object obj2) {
                        PasskeysController.lambda$create$6(callback2, context, i, (CreateCredentialResponse) obj, (Throwable) obj2);
                    }
                }));
            } catch (Exception e) {
                FileLog.e(e);
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        PasskeysController.lambda$create$7(callback2, e);
                    }
                });
            }
        } catch (Exception e2) {
            FileLog.e(e2);
            callback2.run(null, e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$6(final Utilities.Callback2 callback2, final Context context, final int i, CreateCredentialResponse createCredentialResponse, final Throwable th) {
        if ((th instanceof CreateCredentialCancellationException) || (th instanceof CreateCredentialInterruptedException)) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    callback2.run(null, "CANCELLED");
                }
            });
            return;
        }
        if (th != null) {
            FileLog.e(th);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    PasskeysController.lambda$create$1(callback2, th);
                }
            });
            return;
        }
        final TL_account$registerPasskey tL_account$registerPasskey = new TL_account$registerPasskey();
        try {
            JSONObject jSONObject = new JSONObject(createCredentialResponse.getData().getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
            TL_account$inputPasskeyCredentialPublicKey tL_account$inputPasskeyCredentialPublicKey = new TL_account$inputPasskeyCredentialPublicKey();
            tL_account$registerPasskey.credential = tL_account$inputPasskeyCredentialPublicKey;
            tL_account$inputPasskeyCredentialPublicKey.id = jSONObject.getString("id");
            tL_account$registerPasskey.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            TL_account$inputPasskeyResponseRegister tL_account$inputPasskeyResponseRegister = new TL_account$inputPasskeyResponseRegister();
            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
            tL_account$inputPasskeyResponseRegister.client_data = tL_dataJSON;
            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            tL_account$inputPasskeyResponseRegister.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
            FileLog.d("AAGUID: " + bytesToHex(Arrays.copyOfRange(tL_account$inputPasskeyResponseRegister.attestation_object, 67, 83)));
            tL_account$registerPasskey.credential.response = tL_account$inputPasskeyResponseRegister;
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    PasskeysController.lambda$create$5(context, i, tL_account$registerPasskey, callback2);
                }
            });
        } catch (Exception e) {
            FileLog.e(e);
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    PasskeysController.lambda$create$2(callback2, e);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$1(Utilities.Callback2 callback2, Throwable th) {
        callback2.run(null, th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$2(Utilities.Callback2 callback2, Exception exc) {
        callback2.run(null, exc.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$5(Context context, final int i, TL_account$registerPasskey tL_account$registerPasskey, final Utilities.Callback2 callback2) {
        final AlertDialog alertDialog = new AlertDialog(context, 3);
        alertDialog.showDelayed(500L);
        final int iSendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tL_account$registerPasskey, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda11
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                PasskeysController.lambda$create$3(alertDialog, callback2, (TL_account$Passkey) obj, (TLRPC.TL_error) obj2);
            }
        });
        alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                PasskeysController.lambda$create$4(i, iSendRequestTyped, callback2, dialogInterface);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$3(AlertDialog alertDialog, Utilities.Callback2 callback2, TL_account$Passkey tL_account$Passkey, TLRPC.TL_error tL_error) {
        alertDialog.dismiss();
        if (tL_error != null) {
            callback2.run(null, tL_error.text);
        } else {
            callback2.run(tL_account$Passkey, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$4(int i, int i2, Utilities.Callback2 callback2, DialogInterface dialogInterface) {
        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
        callback2.run(null, "CANCELLED");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$create$7(Utilities.Callback2 callback2, Exception exc) {
        callback2.run(null, exc.getMessage());
    }

    public static Runnable login(final Context context, final int i, final boolean z, final Utilities.Callback3<Long, TLRPC.auth_Authorization, String> callback3) {
        if (!BuildVars.SUPPORTS_PASSKEYS) {
            return null;
        }
        final CredentialManager credentialManagerCreate = CredentialManager.create(context);
        final boolean[] zArr = new boolean[1];
        TL_account$initPasskeyLogin tL_account$initPasskeyLogin = new TL_account$initPasskeyLogin();
        tL_account$initPasskeyLogin.api_id = BuildVars.APP_ID;
        tL_account$initPasskeyLogin.api_hash = BuildVars.APP_HASH;
        final int iSendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tL_account$initPasskeyLogin, new BotForumHelper$$ExternalSyntheticLambda2(), new Utilities.Callback2() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda1
            @Override // org.telegram.messenger.Utilities.Callback2
            public final void run(Object obj, Object obj2) {
                PasskeysController.lambda$login$9(zArr, callback3, z, credentialManagerCreate, context, i, runnableArr, (TL_account$passkeyLoginOptions) obj, (TLRPC.TL_error) obj2);
            }
        }, 8);
        final Runnable[] runnableArr = {new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PasskeysController.lambda$login$10(i, iSendRequestTyped);
            }
        }};
        return new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                PasskeysController.lambda$login$11(zArr, runnableArr);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$login$9(boolean[] zArr, Utilities.Callback3 callback3, boolean z, CredentialManager credentialManager, Context context, int i, Runnable[] runnableArr, TL_account$passkeyLoginOptions tL_account$passkeyLoginOptions, TLRPC.TL_error tL_error) {
        if (zArr[0]) {
            return;
        }
        if (tL_error != null) {
            callback3.run(0L, null, tL_error.text);
            return;
        }
        try {
            GetCredentialRequest getCredentialRequestBuild = new GetCredentialRequest.Builder().addCredentialOption(new GetPublicKeyCredentialOption(new JSONObject(tL_account$passkeyLoginOptions.options.data).getJSONObject("publicKey").toString())).setPreferImmediatelyAvailableCredentials(!z).build();
            try {
                final CancellationSignal cancellationSignal = new CancellationSignal();
                credentialManager.getCredentialAsync(context, getCredentialRequestBuild, cancellationSignal, context.getMainExecutor(), new AnonymousClass1(callback3, context, i));
                runnableArr[0] = new Runnable() { // from class: org.telegram.messenger.PasskeysController$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        cancellationSignal.cancel();
                    }
                };
            } catch (Exception e) {
                callback3.run(0L, null, e.getMessage());
            }
        } catch (Exception e2) {
            FileLog.e(e2);
            callback3.run(0L, null, e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: org.telegram.messenger.PasskeysController$1, reason: invalid class name */
    class AnonymousClass1 implements CredentialManagerCallback {
        final /* synthetic */ Context val$context;
        final /* synthetic */ int val$currentAccount;
        final /* synthetic */ Utilities.Callback3 val$done;

        AnonymousClass1(Utilities.Callback3 callback3, Context context, int i) {
            this.val$done = callback3;
            this.val$context = context;
            this.val$currentAccount = i;
        }

        @Override // androidx.credentials.CredentialManagerCallback
        public void onResult(GetCredentialResponse getCredentialResponse) {
            Credential credential = getCredentialResponse.getCredential();
            TL_account$finishPasskeyLogin tL_account$finishPasskeyLogin = new TL_account$finishPasskeyLogin();
            tL_account$finishPasskeyLogin.credential = new TL_account$inputPasskeyCredentialPublicKey();
            try {
                JSONObject jSONObject = new JSONObject(credential.getData().getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
                tL_account$finishPasskeyLogin.credential.id = jSONObject.getString("id");
                tL_account$finishPasskeyLogin.credential.raw_id = jSONObject.getString("rawId");
                JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                TL_account$inputPasskeyResponseLogin tL_account$inputPasskeyResponseLogin = new TL_account$inputPasskeyResponseLogin();
                TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                tL_account$inputPasskeyResponseLogin.client_data = tL_dataJSON;
                tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                tL_account$inputPasskeyResponseLogin.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
                tL_account$inputPasskeyResponseLogin.signature = Base64.decode(jSONObject2.getString("signature"), 8);
                String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
                tL_account$inputPasskeyResponseLogin.user_handle = str;
                int i = Integer.parseInt(str.split(StringUtils.PROCESS_POSTFIX_DELIMITER)[0]);
                final long j = Long.parseLong(tL_account$inputPasskeyResponseLogin.user_handle.split(StringUtils.PROCESS_POSTFIX_DELIMITER)[1]);
                tL_account$finishPasskeyLogin.credential.response = tL_account$inputPasskeyResponseLogin;
                final AlertDialog alertDialog = new AlertDialog(this.val$context, 3);
                alertDialog.showDelayed(500L);
                if (i != ConnectionsManager.getInstance(this.val$currentAccount).getCurrentDatacenterId()) {
                    int currentDatacenterId = ConnectionsManager.getInstance(this.val$currentAccount).getCurrentDatacenterId();
                    long currentAuthKeyId = ConnectionsManager.getInstance(this.val$currentAccount).getCurrentAuthKeyId();
                    ConnectionsManager.getInstance(this.val$currentAccount).setDefaultDatacenterId(i);
                    tL_account$finishPasskeyLogin.flags = 1 | tL_account$finishPasskeyLogin.flags;
                    tL_account$finishPasskeyLogin.from_dc_id = currentDatacenterId;
                    tL_account$finishPasskeyLogin.from_auth_key_id = currentAuthKeyId;
                }
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.val$currentAccount);
                BotForumHelper$$ExternalSyntheticLambda2 botForumHelper$$ExternalSyntheticLambda2 = new BotForumHelper$$ExternalSyntheticLambda2();
                final Utilities.Callback3 callback3 = this.val$done;
                final int iSendRequestTyped = connectionsManager.sendRequestTyped(tL_account$finishPasskeyLogin, botForumHelper$$ExternalSyntheticLambda2, new Utilities.Callback2() { // from class: org.telegram.messenger.PasskeysController$1$$ExternalSyntheticLambda0
                    @Override // org.telegram.messenger.Utilities.Callback2
                    public final void run(Object obj, Object obj2) {
                        PasskeysController.AnonymousClass1.lambda$onResult$0(alertDialog, callback3, j, (TLRPC.auth_Authorization) obj, (TLRPC.TL_error) obj2);
                    }
                }, i, 72);
                final int i2 = this.val$currentAccount;
                final Utilities.Callback3 callback32 = this.val$done;
                alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: org.telegram.messenger.PasskeysController$1$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        PasskeysController.AnonymousClass1.lambda$onResult$1(i2, iSendRequestTyped, callback32, j, dialogInterface);
                    }
                });
            } catch (Exception e) {
                FileLog.e(e);
                this.val$done.run(0L, null, e.getMessage());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onResult$0(AlertDialog alertDialog, Utilities.Callback3 callback3, long j, TLRPC.auth_Authorization auth_authorization, TLRPC.TL_error tL_error) {
            alertDialog.dismiss();
            if (tL_error != null) {
                callback3.run(Long.valueOf(j), null, tL_error.text);
            } else {
                callback3.run(Long.valueOf(j), auth_authorization, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onResult$1(int i, int i2, Utilities.Callback3 callback3, long j, DialogInterface dialogInterface) {
            ConnectionsManager.getInstance(i).cancelRequest(i2, true);
            callback3.run(Long.valueOf(j), null, "CANCELLED");
        }

        @Override // androidx.credentials.CredentialManagerCallback
        public void onError(GetCredentialException getCredentialException) {
            if (getCredentialException instanceof NoCredentialException) {
                this.val$done.run(0L, null, "EMPTY");
                return;
            }
            if (getCredentialException instanceof GetCredentialCancellationException) {
                this.val$done.run(0L, null, "CANCELLED");
            } else if (getCredentialException instanceof GetCredentialInterruptedException) {
                this.val$done.run(0L, null, "CANCELLED");
            } else if (getCredentialException != null) {
                this.val$done.run(0L, null, getCredentialException.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$login$10(int i, int i2) {
        ConnectionsManager.getInstance(i).cancelRequest(i2, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$login$11(boolean[] zArr, Runnable[] runnableArr) {
        zArr[0] = true;
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            runnable.run();
        }
    }

    public static <T> Continuation<T> ktxCallback(Utilities.Callback2<T, Throwable> callback2) {
        return ktxCallback(EmptyCoroutineContext.INSTANCE, callback2);
    }

    public static <T> Continuation<T> ktxCallback(final CoroutineContext coroutineContext, final Utilities.Callback2<T, Throwable> callback2) {
        return new Continuation<T>() { // from class: org.telegram.messenger.PasskeysController.2
            @Override // kotlin.coroutines.Continuation
            public CoroutineContext getContext() {
                return coroutineContext;
            }

            @Override // kotlin.coroutines.Continuation
            public void resumeWith(Object obj) {
                if (obj instanceof Result.Failure) {
                    callback2.run(null, ((Result.Failure) obj).exception);
                } else {
                    callback2.run(obj, null);
                }
            }
        };
    }

    public static String bytesToHex(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }
}
