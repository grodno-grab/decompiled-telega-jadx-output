package org.telegram.messenger;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import ru.dahl.messenger.data.repository.UserRepository;
import ru.dahl.messenger.waitlist.WaitlistRepository;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class PushListenerController {
    public static final int NOTIFICATION_ID = 1;
    public static final int PUSH_TYPE_FIREBASE = 2;
    public static final int PUSH_TYPE_HUAWEI = 13;
    private static CountDownLatch countDownLatch = new CountDownLatch(1);

    @Keep
    public interface IPushListenerServiceProvider {
        String getLogTitle();

        int getPushType();

        boolean hasServices();

        void onRequestPushToken();
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface PushType {
    }

    public static void sendRegistrationToServer(final int i, final String str) {
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.PushListenerController$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PushListenerController.lambda$sendRegistrationToServer$1(str, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$1(final String str, final int i) {
        boolean z;
        ConnectionsManager.setRegId(str, i, SharedConfig.pushStringStatus);
        if (str == null) {
            return;
        }
        if (UserConfig.getActivatedAccountsCount() == 0) {
            WaitlistRepository.registerPushToken(str, i == 13 ? UserRepository.PUSH_TYPE_HUAWEI : UserRepository.PUSH_TYPE_FIREBASE);
        }
        if (SharedConfig.pushStringGetTimeStart == 0 || SharedConfig.pushStringGetTimeEnd == 0 || (SharedConfig.pushStatSent && TextUtils.equals(SharedConfig.pushString, str))) {
            z = false;
        } else {
            SharedConfig.pushStatSent = false;
            z = true;
        }
        SharedConfig.pushString = str;
        SharedConfig.pushType = i;
        for (final int i2 = 0; i2 < 4; i2++) {
            UserConfig userConfig = UserConfig.getInstance(i2);
            userConfig.registeredForPush = false;
            userConfig.saveConfig(false);
            if (userConfig.getClientUserId() != 0) {
                if (z) {
                    String str2 = i == 2 ? UserRepository.PUSH_TYPE_FIREBASE : "hcm";
                    TLRPC.TL_help_saveAppLog tL_help_saveAppLog = new TLRPC.TL_help_saveAppLog();
                    TLRPC.TL_inputAppEvent tL_inputAppEvent = new TLRPC.TL_inputAppEvent();
                    tL_inputAppEvent.time = SharedConfig.pushStringGetTimeStart;
                    tL_inputAppEvent.type = str2 + "_token_request";
                    tL_inputAppEvent.peer = 0L;
                    tL_inputAppEvent.data = new TLRPC.TL_jsonNull();
                    tL_help_saveAppLog.events.add(tL_inputAppEvent);
                    TLRPC.TL_inputAppEvent tL_inputAppEvent2 = new TLRPC.TL_inputAppEvent();
                    tL_inputAppEvent2.time = SharedConfig.pushStringGetTimeEnd;
                    tL_inputAppEvent2.type = str2 + "_token_response";
                    tL_inputAppEvent2.peer = SharedConfig.pushStringGetTimeEnd - SharedConfig.pushStringGetTimeStart;
                    tL_inputAppEvent2.data = new TLRPC.TL_jsonNull();
                    tL_help_saveAppLog.events.add(tL_inputAppEvent2);
                    SharedConfig.pushStatSent = true;
                    SharedConfig.saveConfig();
                    ConnectionsManager.getInstance(i2).sendRequest(tL_help_saveAppLog, null);
                    z = false;
                }
                AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PushListenerController$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        PushListenerController.lambda$sendRegistrationToServer$0(i2, i, str);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$sendRegistrationToServer$0(int i, int i2, String str) {
        MessagesController.getInstance(i).registerForPush(i2, str);
    }

    public static void processRemoteMessage(int i, final String str, final long j) {
        final String str2 = i == 2 ? "FCM" : "HCM";
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d(str2 + " PRE START PROCESSING");
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.messenger.PushListenerController$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                PushListenerController.lambda$processRemoteMessage$7(str2, str, j);
            }
        });
        try {
            countDownLatch.await();
        } catch (Throwable unused) {
        }
        if (BuildVars.DEBUG_VERSION) {
            FileLog.d("finished " + str2 + " service, time = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$7(final String str, final String str2, final long j) {
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d(str + " PRE INIT APP");
        }
        ApplicationLoader.postInitApplication();
        if (BuildVars.LOGS_ENABLED) {
            FileLog.d(str + " POST INIT APP");
        }
        Utilities.stageQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.PushListenerController$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                PushListenerController.lambda$processRemoteMessage$6(str, str2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to find 'out' block for switch in B:340:0x06fb. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:1468:0x221c  */
    /* JADX WARN: Removed duplicated region for block: B:1472:0x2234 A[Catch: all -> 0x0fa2, TryCatch #0 {all -> 0x0fa2, blocks: (B:1469:0x222a, B:1470:0x2230, B:1472:0x2234, B:1474:0x225f, B:1478:0x226f, B:1482:0x227b, B:1484:0x2286, B:1486:0x228f, B:1487:0x2296, B:1489:0x229e, B:1494:0x22cf, B:1496:0x22db, B:1508:0x2311, B:1510:0x2330, B:1511:0x2344, B:1513:0x234e, B:1515:0x2356, B:1519:0x2361, B:1521:0x236b, B:1527:0x2379, B:1529:0x23b3, B:1531:0x23b7, B:1533:0x23bb, B:1535:0x23bf, B:1540:0x23c9, B:1541:0x23d3, B:1499:0x22eb, B:1501:0x22f9, B:1502:0x2305, B:1492:0x22b2, B:1493:0x22c0, B:812:0x0f87, B:814:0x0f93, B:816:0x0f9c, B:821:0x0faa, B:823:0x0fb3, B:826:0x0fbd, B:829:0x0fd1, B:831:0x0fdd, B:833:0x0fe5, B:835:0x0ff1, B:836:0x0ff7, B:838:0x1000, B:841:0x100a, B:843:0x1016, B:845:0x101e, B:847:0x102a, B:848:0x1030, B:850:0x1039, B:853:0x1043, B:855:0x104f, B:857:0x1057, B:859:0x1063, B:860:0x1069, B:862:0x1072, B:865:0x107c, B:867:0x1088, B:869:0x1090, B:871:0x109c, B:872:0x10a2, B:874:0x10ab, B:877:0x10b5, B:879:0x10c1, B:881:0x10c9, B:883:0x10d5, B:884:0x10db, B:886:0x10e4, B:889:0x10ee, B:891:0x10fa, B:893:0x1102, B:895:0x110e, B:896:0x1114, B:898:0x111d, B:901:0x1127, B:903:0x1133, B:905:0x113b, B:907:0x114a, B:908:0x1150, B:910:0x115c, B:913:0x1166, B:915:0x1172, B:917:0x117a, B:919:0x1189, B:920:0x118f, B:922:0x119b, B:925:0x11a5, B:927:0x11b1, B:929:0x11b9, B:931:0x11c8, B:932:0x11ce, B:934:0x11da, B:935:0x11e0, B:937:0x11eb, B:940:0x11f5, B:942:0x1203, B:944:0x120b, B:946:0x121c, B:947:0x1222, B:949:0x1230, B:952:0x123a, B:954:0x1248, B:956:0x1250, B:958:0x125e, B:959:0x1264, B:961:0x126f, B:964:0x1279, B:966:0x127d, B:968:0x1285, B:970:0x1292, B:971:0x1298, B:973:0x12a3, B:975:0x12ab, B:977:0x12af, B:979:0x12b7, B:981:0x12c7, B:982:0x12cd, B:984:0x12db, B:985:0x12e1, B:987:0x12e5, B:989:0x12ed, B:991:0x12fa, B:992:0x1300, B:994:0x130b, B:997:0x1315, B:999:0x1323, B:1001:0x132b, B:1003:0x1339, B:1004:0x133f, B:1006:0x134a, B:1009:0x1354, B:1011:0x1362, B:1013:0x136a, B:1015:0x1378, B:1016:0x137e, B:1018:0x1389, B:1021:0x1393, B:1023:0x13a1, B:1025:0x13a9, B:1027:0x13b7, B:1028:0x13bd, B:1030:0x13c8, B:1033:0x13d2, B:1035:0x13e0, B:1037:0x13e8, B:1039:0x13f6, B:1040:0x13fc, B:1042:0x1407, B:1045:0x1411, B:1047:0x141f, B:1049:0x1427, B:1051:0x1435, B:1052:0x143b, B:1054:0x1446, B:1057:0x1450, B:1059:0x145e, B:1061:0x1466, B:1063:0x1477, B:1064:0x147d, B:1066:0x148b, B:1067:0x1491, B:1069:0x14a1, B:1070:0x14a7, B:1072:0x14c9, B:1073:0x14cf, B:1075:0x14f1, B:1076:0x14f7, B:1078:0x1519, B:1079:0x151f, B:1081:0x1541, B:1082:0x1547, B:1084:0x1568, B:1085:0x156e, B:1087:0x157e, B:1088:0x1584, B:1090:0x1594, B:1091:0x159a, B:1093:0x15aa, B:1094:0x15b0, B:1096:0x15c0, B:1097:0x15c6, B:1099:0x15d6, B:1100:0x15dc, B:1105:0x15f5, B:1103:0x15ef, B:1106:0x15fb, B:1108:0x160b, B:1109:0x1611, B:1111:0x1621, B:1112:0x1627, B:1114:0x163a, B:1115:0x1640, B:1117:0x1650, B:1118:0x1656, B:1120:0x1669, B:1121:0x166f, B:1123:0x167f, B:1124:0x1685, B:1126:0x1695, B:1127:0x169b, B:1129:0x16ab, B:1130:0x16b1, B:1132:0x16c4, B:1134:0x16d3, B:1136:0x16e9, B:1137:0x16ef, B:1139:0x1702, B:1140:0x170d, B:1142:0x171d, B:1143:0x1728, B:1145:0x1738, B:1146:0x1743, B:1148:0x1753, B:1149:0x175f, B:1151:0x1770, B:1152:0x1776, B:1154:0x1787, B:1155:0x178d, B:1157:0x179e, B:1158:0x17aa, B:1160:0x17bb, B:1161:0x17c7, B:1163:0x17da, B:1164:0x17e6, B:1166:0x17f9, B:1167:0x1805, B:1169:0x1815, B:1170:0x1821, B:1172:0x1827, B:1174:0x182f, B:1176:0x1840, B:1177:0x1862, B:1179:0x1872, B:1180:0x1892, B:1182:0x18a2, B:1183:0x18ae, B:1185:0x18be, B:1186:0x18ca, B:1188:0x18da, B:1189:0x18e6, B:1191:0x18f6, B:1192:0x1902, B:1194:0x190f, B:1195:0x191b, B:1197:0x192b, B:1198:0x1937, B:1200:0x194a, B:1203:0x1955, B:1206:0x195d, B:1208:0x1974, B:1209:0x1980, B:1211:0x1996, B:1212:0x19a2, B:1214:0x19af, B:1215:0x19b5, B:1217:0x19d3, B:1218:0x19d9, B:1220:0x19f7, B:1221:0x19fd, B:1223:0x1a1b, B:1224:0x1a21, B:1226:0x1a3f, B:1227:0x1a45, B:1229:0x1a67, B:1230:0x1a6d, B:1232:0x1a7a, B:1233:0x1a86, B:1235:0x1a93, B:1236:0x1a9f, B:1238:0x1aac, B:1239:0x1ab8, B:1241:0x1ac5, B:1242:0x1ad1, B:1244:0x1adf, B:1245:0x1ae5, B:1247:0x1af3, B:1248:0x1af9, B:1250:0x1b07, B:1251:0x1b13, B:1253:0x1b21, B:1254:0x1b2d, B:1256:0x1b3d, B:1257:0x1b49, B:1259:0x1b59, B:1260:0x1b65, B:1262:0x1b72, B:1263:0x1b7e, B:1265:0x1b86, B:1267:0x1b8e, B:1269:0x1b9b, B:1270:0x1bbb, B:1272:0x1bc6, B:1273:0x1bd2, B:1275:0x1bdf, B:1276:0x1beb, B:1278:0x1bf8, B:1279:0x1c04, B:1281:0x1c11, B:1282:0x1c1d, B:1284:0x1c2a, B:1285:0x1c36, B:1287:0x1c43, B:1288:0x1c4f, B:1290:0x1c5c, B:1293:0x1c6b, B:1296:0x1c73, B:1298:0x1c87, B:1299:0x1c93, B:1301:0x1ca6, B:1302:0x1cb2, B:1304:0x1cbd, B:1305:0x1cc3, B:1307:0x1cce, B:1310:0x1cd7, B:1313:0x1cdf, B:1315:0x1cf3, B:1316:0x1cf9, B:1318:0x1d0c, B:1319:0x1d12, B:1321:0x1d32, B:1322:0x1d38, B:1324:0x1d56, B:1325:0x1d5c, B:1327:0x1d7a, B:1328:0x1d7f, B:1330:0x1d9d, B:1331:0x1da2, B:1333:0x1dc0, B:1334:0x1dc5, B:1336:0x1de3, B:1339:0x1df2, B:1341:0x1e02, B:1342:0x1e0e, B:1344:0x1e21, B:1345:0x1e27, B:1347:0x1e37, B:1348:0x1e43, B:1350:0x1e50, B:1351:0x1e5c, B:1353:0x1e69, B:1354:0x1e75, B:1356:0x1e82, B:1357:0x1e8e, B:1359:0x1e9c, B:1360:0x1ea8, B:1362:0x1eb6, B:1363:0x1ec2, B:1365:0x1ed0, B:1366:0x1edc, B:1368:0x1eea, B:1369:0x1ef6, B:1371:0x1f01, B:1372:0x1f0d, B:1374:0x1f15, B:1376:0x1f1d, B:1378:0x1f2a, B:1379:0x1f4a, B:1381:0x1f55, B:1382:0x1f61, B:1384:0x1f6e, B:1385:0x1f7a, B:1387:0x1f87, B:1388:0x1f93, B:1389:0x1fa6, B:1391:0x1fb3, B:1392:0x1fbf, B:1394:0x1fcc, B:1395:0x1fd8, B:1397:0x1fe5, B:1398:0x1ff1, B:1400:0x1ffe, B:1401:0x200a, B:1404:0x201a, B:1406:0x2027, B:1407:0x2033, B:1409:0x2040, B:1410:0x204c, B:1412:0x205c, B:1414:0x2066, B:1416:0x206e, B:1418:0x207e, B:1420:0x2088, B:1421:0x208d, B:1423:0x20a2, B:1425:0x20b0, B:1427:0x20c2, B:1428:0x20cf, B:1430:0x20e1, B:1433:0x20fa, B:1435:0x2105, B:1437:0x2112, B:1439:0x2126, B:1440:0x2131, B:1442:0x213c, B:1443:0x2147, B:1445:0x2152, B:1446:0x215d, B:1448:0x2171, B:1449:0x2183, B:1451:0x2193, B:1452:0x219b, B:1454:0x21ab, B:1455:0x21b7, B:1457:0x21c4, B:1458:0x21d0, B:1460:0x21dd, B:1464:0x21fa, B:1465:0x2207, B:1466:0x2210, B:1543:0x23e3, B:1545:0x23ed), top: B:1604:0x05d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1474:0x225f A[Catch: all -> 0x0fa2, TryCatch #0 {all -> 0x0fa2, blocks: (B:1469:0x222a, B:1470:0x2230, B:1472:0x2234, B:1474:0x225f, B:1478:0x226f, B:1482:0x227b, B:1484:0x2286, B:1486:0x228f, B:1487:0x2296, B:1489:0x229e, B:1494:0x22cf, B:1496:0x22db, B:1508:0x2311, B:1510:0x2330, B:1511:0x2344, B:1513:0x234e, B:1515:0x2356, B:1519:0x2361, B:1521:0x236b, B:1527:0x2379, B:1529:0x23b3, B:1531:0x23b7, B:1533:0x23bb, B:1535:0x23bf, B:1540:0x23c9, B:1541:0x23d3, B:1499:0x22eb, B:1501:0x22f9, B:1502:0x2305, B:1492:0x22b2, B:1493:0x22c0, B:812:0x0f87, B:814:0x0f93, B:816:0x0f9c, B:821:0x0faa, B:823:0x0fb3, B:826:0x0fbd, B:829:0x0fd1, B:831:0x0fdd, B:833:0x0fe5, B:835:0x0ff1, B:836:0x0ff7, B:838:0x1000, B:841:0x100a, B:843:0x1016, B:845:0x101e, B:847:0x102a, B:848:0x1030, B:850:0x1039, B:853:0x1043, B:855:0x104f, B:857:0x1057, B:859:0x1063, B:860:0x1069, B:862:0x1072, B:865:0x107c, B:867:0x1088, B:869:0x1090, B:871:0x109c, B:872:0x10a2, B:874:0x10ab, B:877:0x10b5, B:879:0x10c1, B:881:0x10c9, B:883:0x10d5, B:884:0x10db, B:886:0x10e4, B:889:0x10ee, B:891:0x10fa, B:893:0x1102, B:895:0x110e, B:896:0x1114, B:898:0x111d, B:901:0x1127, B:903:0x1133, B:905:0x113b, B:907:0x114a, B:908:0x1150, B:910:0x115c, B:913:0x1166, B:915:0x1172, B:917:0x117a, B:919:0x1189, B:920:0x118f, B:922:0x119b, B:925:0x11a5, B:927:0x11b1, B:929:0x11b9, B:931:0x11c8, B:932:0x11ce, B:934:0x11da, B:935:0x11e0, B:937:0x11eb, B:940:0x11f5, B:942:0x1203, B:944:0x120b, B:946:0x121c, B:947:0x1222, B:949:0x1230, B:952:0x123a, B:954:0x1248, B:956:0x1250, B:958:0x125e, B:959:0x1264, B:961:0x126f, B:964:0x1279, B:966:0x127d, B:968:0x1285, B:970:0x1292, B:971:0x1298, B:973:0x12a3, B:975:0x12ab, B:977:0x12af, B:979:0x12b7, B:981:0x12c7, B:982:0x12cd, B:984:0x12db, B:985:0x12e1, B:987:0x12e5, B:989:0x12ed, B:991:0x12fa, B:992:0x1300, B:994:0x130b, B:997:0x1315, B:999:0x1323, B:1001:0x132b, B:1003:0x1339, B:1004:0x133f, B:1006:0x134a, B:1009:0x1354, B:1011:0x1362, B:1013:0x136a, B:1015:0x1378, B:1016:0x137e, B:1018:0x1389, B:1021:0x1393, B:1023:0x13a1, B:1025:0x13a9, B:1027:0x13b7, B:1028:0x13bd, B:1030:0x13c8, B:1033:0x13d2, B:1035:0x13e0, B:1037:0x13e8, B:1039:0x13f6, B:1040:0x13fc, B:1042:0x1407, B:1045:0x1411, B:1047:0x141f, B:1049:0x1427, B:1051:0x1435, B:1052:0x143b, B:1054:0x1446, B:1057:0x1450, B:1059:0x145e, B:1061:0x1466, B:1063:0x1477, B:1064:0x147d, B:1066:0x148b, B:1067:0x1491, B:1069:0x14a1, B:1070:0x14a7, B:1072:0x14c9, B:1073:0x14cf, B:1075:0x14f1, B:1076:0x14f7, B:1078:0x1519, B:1079:0x151f, B:1081:0x1541, B:1082:0x1547, B:1084:0x1568, B:1085:0x156e, B:1087:0x157e, B:1088:0x1584, B:1090:0x1594, B:1091:0x159a, B:1093:0x15aa, B:1094:0x15b0, B:1096:0x15c0, B:1097:0x15c6, B:1099:0x15d6, B:1100:0x15dc, B:1105:0x15f5, B:1103:0x15ef, B:1106:0x15fb, B:1108:0x160b, B:1109:0x1611, B:1111:0x1621, B:1112:0x1627, B:1114:0x163a, B:1115:0x1640, B:1117:0x1650, B:1118:0x1656, B:1120:0x1669, B:1121:0x166f, B:1123:0x167f, B:1124:0x1685, B:1126:0x1695, B:1127:0x169b, B:1129:0x16ab, B:1130:0x16b1, B:1132:0x16c4, B:1134:0x16d3, B:1136:0x16e9, B:1137:0x16ef, B:1139:0x1702, B:1140:0x170d, B:1142:0x171d, B:1143:0x1728, B:1145:0x1738, B:1146:0x1743, B:1148:0x1753, B:1149:0x175f, B:1151:0x1770, B:1152:0x1776, B:1154:0x1787, B:1155:0x178d, B:1157:0x179e, B:1158:0x17aa, B:1160:0x17bb, B:1161:0x17c7, B:1163:0x17da, B:1164:0x17e6, B:1166:0x17f9, B:1167:0x1805, B:1169:0x1815, B:1170:0x1821, B:1172:0x1827, B:1174:0x182f, B:1176:0x1840, B:1177:0x1862, B:1179:0x1872, B:1180:0x1892, B:1182:0x18a2, B:1183:0x18ae, B:1185:0x18be, B:1186:0x18ca, B:1188:0x18da, B:1189:0x18e6, B:1191:0x18f6, B:1192:0x1902, B:1194:0x190f, B:1195:0x191b, B:1197:0x192b, B:1198:0x1937, B:1200:0x194a, B:1203:0x1955, B:1206:0x195d, B:1208:0x1974, B:1209:0x1980, B:1211:0x1996, B:1212:0x19a2, B:1214:0x19af, B:1215:0x19b5, B:1217:0x19d3, B:1218:0x19d9, B:1220:0x19f7, B:1221:0x19fd, B:1223:0x1a1b, B:1224:0x1a21, B:1226:0x1a3f, B:1227:0x1a45, B:1229:0x1a67, B:1230:0x1a6d, B:1232:0x1a7a, B:1233:0x1a86, B:1235:0x1a93, B:1236:0x1a9f, B:1238:0x1aac, B:1239:0x1ab8, B:1241:0x1ac5, B:1242:0x1ad1, B:1244:0x1adf, B:1245:0x1ae5, B:1247:0x1af3, B:1248:0x1af9, B:1250:0x1b07, B:1251:0x1b13, B:1253:0x1b21, B:1254:0x1b2d, B:1256:0x1b3d, B:1257:0x1b49, B:1259:0x1b59, B:1260:0x1b65, B:1262:0x1b72, B:1263:0x1b7e, B:1265:0x1b86, B:1267:0x1b8e, B:1269:0x1b9b, B:1270:0x1bbb, B:1272:0x1bc6, B:1273:0x1bd2, B:1275:0x1bdf, B:1276:0x1beb, B:1278:0x1bf8, B:1279:0x1c04, B:1281:0x1c11, B:1282:0x1c1d, B:1284:0x1c2a, B:1285:0x1c36, B:1287:0x1c43, B:1288:0x1c4f, B:1290:0x1c5c, B:1293:0x1c6b, B:1296:0x1c73, B:1298:0x1c87, B:1299:0x1c93, B:1301:0x1ca6, B:1302:0x1cb2, B:1304:0x1cbd, B:1305:0x1cc3, B:1307:0x1cce, B:1310:0x1cd7, B:1313:0x1cdf, B:1315:0x1cf3, B:1316:0x1cf9, B:1318:0x1d0c, B:1319:0x1d12, B:1321:0x1d32, B:1322:0x1d38, B:1324:0x1d56, B:1325:0x1d5c, B:1327:0x1d7a, B:1328:0x1d7f, B:1330:0x1d9d, B:1331:0x1da2, B:1333:0x1dc0, B:1334:0x1dc5, B:1336:0x1de3, B:1339:0x1df2, B:1341:0x1e02, B:1342:0x1e0e, B:1344:0x1e21, B:1345:0x1e27, B:1347:0x1e37, B:1348:0x1e43, B:1350:0x1e50, B:1351:0x1e5c, B:1353:0x1e69, B:1354:0x1e75, B:1356:0x1e82, B:1357:0x1e8e, B:1359:0x1e9c, B:1360:0x1ea8, B:1362:0x1eb6, B:1363:0x1ec2, B:1365:0x1ed0, B:1366:0x1edc, B:1368:0x1eea, B:1369:0x1ef6, B:1371:0x1f01, B:1372:0x1f0d, B:1374:0x1f15, B:1376:0x1f1d, B:1378:0x1f2a, B:1379:0x1f4a, B:1381:0x1f55, B:1382:0x1f61, B:1384:0x1f6e, B:1385:0x1f7a, B:1387:0x1f87, B:1388:0x1f93, B:1389:0x1fa6, B:1391:0x1fb3, B:1392:0x1fbf, B:1394:0x1fcc, B:1395:0x1fd8, B:1397:0x1fe5, B:1398:0x1ff1, B:1400:0x1ffe, B:1401:0x200a, B:1404:0x201a, B:1406:0x2027, B:1407:0x2033, B:1409:0x2040, B:1410:0x204c, B:1412:0x205c, B:1414:0x2066, B:1416:0x206e, B:1418:0x207e, B:1420:0x2088, B:1421:0x208d, B:1423:0x20a2, B:1425:0x20b0, B:1427:0x20c2, B:1428:0x20cf, B:1430:0x20e1, B:1433:0x20fa, B:1435:0x2105, B:1437:0x2112, B:1439:0x2126, B:1440:0x2131, B:1442:0x213c, B:1443:0x2147, B:1445:0x2152, B:1446:0x215d, B:1448:0x2171, B:1449:0x2183, B:1451:0x2193, B:1452:0x219b, B:1454:0x21ab, B:1455:0x21b7, B:1457:0x21c4, B:1458:0x21d0, B:1460:0x21dd, B:1464:0x21fa, B:1465:0x2207, B:1466:0x2210, B:1543:0x23e3, B:1545:0x23ed), top: B:1604:0x05d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:1579:0x24e2 A[Catch: all -> 0x241f, TryCatch #18 {all -> 0x241f, blocks: (B:1568:0x2463, B:1567:0x245e, B:1547:0x23f9, B:1549:0x2409, B:1551:0x2416, B:1555:0x2424, B:1557:0x2435, B:1559:0x2439, B:1561:0x243d, B:1563:0x2444, B:1564:0x2454, B:1573:0x2477, B:1575:0x2489, B:1577:0x2499, B:1579:0x24e2, B:1581:0x24ee, B:1583:0x24f4, B:1585:0x250a, B:1587:0x2510), top: B:1634:0x0263 }] */
    /* JADX WARN: Removed duplicated region for block: B:1597:0x2545  */
    /* JADX WARN: Removed duplicated region for block: B:1598:0x2555  */
    /* JADX WARN: Removed duplicated region for block: B:1601:0x255c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x06df A[Catch: all -> 0x0fb9, TryCatch #13 {all -> 0x0fb9, blocks: (B:172:0x0348, B:175:0x0355, B:192:0x03e0, B:196:0x03f7, B:201:0x0410, B:212:0x0489, B:222:0x050d, B:224:0x0513, B:233:0x052a, B:250:0x0599, B:256:0x05a8, B:274:0x05da, B:281:0x0604, B:287:0x061b, B:293:0x063e, B:306:0x066a, B:333:0x06d9, B:335:0x06df, B:339:0x06f7, B:810:0x0f7d, B:797:0x0f36, B:323:0x06b7, B:330:0x06ce, B:265:0x05c5, B:228:0x051e), top: B:1625:0x0348 }] */
    /* JADX WARN: Type inference failed for: r15v0, types: [int] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v671 */
    /* JADX WARN: Type inference failed for: r7v692 */
    /* JADX WARN: Type inference failed for: r7v693 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void lambda$processRemoteMessage$6(java.lang.String r53, java.lang.String r54, long r55) {
        /*
            Method dump skipped, instruction units count: 10514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.PushListenerController.lambda$processRemoteMessage$6(java.lang.String, java.lang.String, long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$2(int i, TLRPC.TL_updates tL_updates) {
        MessagesController.getInstance(i).processUpdates(tL_updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$3(int i) {
        if (UserConfig.getInstance(i).getClientUserId() != 0) {
            UserConfig.getInstance(i).clearConfig();
            MessagesController.getInstance(i).performLogout(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$4(int i) {
        LocationController.getInstance(i).setNewLocationEndWatchTime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$processRemoteMessage$5(int i, long j, int i2) {
        MessagesController.getInstance(i).reportMessageDelivery(j, i2, true);
    }

    private static String getReactedText(String str, Object[] objArr) {
        str.hashCode();
        switch (str) {
            case "CHAT_REACT_CONTACT":
                return LocaleController.formatString(R.string.PushChatReactContact, objArr);
            case "REACT_GEOLIVE":
                return LocaleController.formatString(R.string.PushReactGeoLocation, objArr);
            case "REACT_STORY_HIDDEN":
                return LocaleController.formatString(R.string.PushReactStoryHidden, objArr);
            case "REACT_HIDDEN":
                return LocaleController.formatString(R.string.PushReactHidden, objArr);
            case "CHAT_REACT_NOTEXT":
                return LocaleController.formatString(R.string.PushChatReactNotext, objArr);
            case "REACT_NOTEXT":
                return LocaleController.formatString(R.string.PushReactNoText, objArr);
            case "CHAT_REACT_INVOICE":
                return LocaleController.formatString(R.string.PushChatReactInvoice, objArr);
            case "REACT_CONTACT":
                return LocaleController.formatString(R.string.PushReactContect, objArr);
            case "CHAT_REACT_STICKER":
                return LocaleController.formatString(R.string.PushChatReactSticker, objArr);
            case "REACT_GAME":
                return LocaleController.formatString(R.string.PushReactGame, objArr);
            case "REACT_POLL":
                return LocaleController.formatString(R.string.PushReactPoll, objArr);
            case "REACT_QUIZ":
                return LocaleController.formatString(R.string.PushReactQuiz, objArr);
            case "REACT_TEXT":
                return LocaleController.formatString(R.string.PushReactText, objArr);
            case "REACT_TODO":
                return LocaleController.formatString(R.string.PushReactTodo, objArr);
            case "REACT_INVOICE":
                return LocaleController.formatString(R.string.PushReactInvoice, objArr);
            case "CHAT_REACT_DOC":
                return LocaleController.formatString(R.string.PushChatReactDoc, objArr);
            case "CHAT_REACT_GEO":
                return LocaleController.formatString(R.string.PushChatReactGeo, objArr);
            case "CHAT_REACT_GIF":
                return LocaleController.formatString(R.string.PushChatReactGif, objArr);
            case "REACT_STICKER":
                return LocaleController.formatString(R.string.PushReactSticker, objArr);
            case "CHAT_REACT_AUDIO":
                return LocaleController.formatString(R.string.PushChatReactAudio, objArr);
            case "CHAT_REACT_PHOTO":
                return LocaleController.formatString(R.string.PushChatReactPhoto, objArr);
            case "CHAT_REACT_ROUND":
                return LocaleController.formatString(R.string.PushChatReactRound, objArr);
            case "CHAT_REACT_VIDEO":
                return LocaleController.formatString(R.string.PushChatReactVideo, objArr);
            case "CHAT_REACT_GIVEAWAY":
                return LocaleController.formatString(R.string.NotificationChatReactGiveaway, objArr);
            case "REACT_GIVEAWAY":
                return LocaleController.formatString(R.string.NotificationReactGiveaway, objArr);
            case "CHAT_REACT_GEOLIVE":
                return LocaleController.formatString(R.string.PushChatReactGeoLive, objArr);
            case "REACT_AUDIO":
                return LocaleController.formatString(R.string.PushReactAudio, objArr);
            case "REACT_PHOTO":
                return LocaleController.formatString(R.string.PushReactPhoto, objArr);
            case "REACT_ROUND":
                return LocaleController.formatString(R.string.PushReactRound, objArr);
            case "REACT_STORY":
                return LocaleController.formatString(R.string.PushReactStory, objArr);
            case "REACT_VIDEO":
                return LocaleController.formatString(R.string.PushReactVideo, objArr);
            case "REACT_DOC":
                return LocaleController.formatString(R.string.PushReactDoc, objArr);
            case "REACT_GEO":
                return LocaleController.formatString(R.string.PushReactGeo, objArr);
            case "REACT_GIF":
                return LocaleController.formatString(R.string.PushReactGif, objArr);
            case "CHAT_REACT_GAME":
                return LocaleController.formatString(R.string.PushChatReactGame, objArr);
            case "CHAT_REACT_POLL":
                return LocaleController.formatString(R.string.PushChatReactPoll, objArr);
            case "CHAT_REACT_QUIZ":
                return LocaleController.formatString(R.string.PushChatReactQuiz, objArr);
            case "CHAT_REACT_TEXT":
                return LocaleController.formatString(R.string.PushChatReactText, objArr);
            case "CHAT_REACT_TODO":
                return LocaleController.formatString(R.string.PushChatReactTodo, objArr);
            default:
                return null;
        }
    }

    private static void onDecryptError() {
        for (int i = 0; i < 4; i++) {
            if (UserConfig.getInstance(i).isClientActivated()) {
                ConnectionsManager.onInternalPushReceived(i);
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
            }
        }
        countDownLatch.countDown();
    }

    public static final class GooglePushListenerServiceProvider implements IPushListenerServiceProvider {
        public static final GooglePushListenerServiceProvider INSTANCE = new GooglePushListenerServiceProvider();
        private Boolean hasServices;

        @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
        public int getPushType() {
            return 2;
        }

        private GooglePushListenerServiceProvider() {
        }

        @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
        public String getLogTitle() {
            return "Google Play Services";
        }

        @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
        public void onRequestPushToken() {
            String str = SharedConfig.pushString;
            if (!TextUtils.isEmpty(str)) {
                if (BuildVars.DEBUG_PRIVATE_VERSION && BuildVars.LOGS_ENABLED) {
                    FileLog.d("FCM regId = " + str);
                }
            } else if (BuildVars.LOGS_ENABLED) {
                FileLog.d("FCM Registration not found.");
            }
            Utilities.globalQueue.postRunnable(new Runnable() { // from class: org.telegram.messenger.PushListenerController$GooglePushListenerServiceProvider$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onRequestPushToken$1();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRequestPushToken$1() {
            try {
                SharedConfig.pushStringGetTimeStart = SystemClock.elapsedRealtime();
                FirebaseApp.initializeApp(ApplicationLoader.applicationContext);
                FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new OnCompleteListener() { // from class: org.telegram.messenger.PushListenerController$GooglePushListenerServiceProvider$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.tasks.OnCompleteListener
                    public final void onComplete(Task task) {
                        this.f$0.lambda$onRequestPushToken$0(task);
                    }
                });
            } catch (Throwable th) {
                FileLog.e(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRequestPushToken$0(Task task) {
            SharedConfig.pushStringGetTimeEnd = SystemClock.elapsedRealtime();
            if (!task.isSuccessful()) {
                if (BuildVars.LOGS_ENABLED) {
                    FileLog.d("Failed to get regid");
                }
                SharedConfig.pushStringStatus = "__FIREBASE_FAILED__";
                PushListenerController.sendRegistrationToServer(getPushType(), null);
                return;
            }
            String str = (String) task.getResult();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            PushListenerController.sendRegistrationToServer(getPushType(), str);
        }

        @Override // org.telegram.messenger.PushListenerController.IPushListenerServiceProvider
        public boolean hasServices() {
            if (this.hasServices == null) {
                try {
                    this.hasServices = Boolean.valueOf(GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(ApplicationLoader.applicationContext) == 0);
                } catch (Exception e) {
                    FileLog.e(e);
                    this.hasServices = Boolean.FALSE;
                }
            }
            return this.hasServices.booleanValue();
        }
    }
}
