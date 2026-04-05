package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes4.dex */
public class ShareBroadcastReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String dataString = intent.getDataString();
        if (dataString != null) {
            Intent intent2 = new Intent("android.intent.action.SEND");
            intent2.setType("text/plain");
            intent2.putExtra("android.intent.extra.TEXT", dataString);
            Intent intentCreateChooser = Intent.createChooser(intent2, LocaleController.getString(R.string.ShareLink));
            intentCreateChooser.setFlags(TLObject.FLAG_28);
            context.startActivity(intentCreateChooser);
        }
    }
}
