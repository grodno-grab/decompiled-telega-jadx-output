package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.io.Base64Utils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import io.appmetrica.analytics.profile.UserProfileUpdate;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class I2 implements Da {
    public static final HashSet n = new HashSet(Arrays.asList(1, 13));
    public static final G2 o = new G2();
    protected final Context a;
    protected final Fh b;
    protected final PublicLogger c;
    protected final Rn d;
    protected final Eg e;
    protected final C0636v6 f;
    public final C0176d0 g;
    protected final C0673wi h;
    public C0467ob i;
    public final Cf j;
    public final M9 k;
    public final Je l;
    public final C0250fn m;

    public I2(Context context, C0673wi c0673wi, Fh fh, M9 m9, C0536r6 c0536r6, Rn rn, Eg eg, C0636v6 c0636v6, C0176d0 c0176d0, Je je) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.h = c0673wi;
        this.b = fh;
        this.k = m9;
        this.d = rn;
        this.e = eg;
        this.f = c0636v6;
        this.g = c0176d0;
        this.l = je;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(fh.b().getApiKey());
        this.c = orCreatePublicLogger;
        if (Y2.a(fh.b().isLogEnabled())) {
            orCreatePublicLogger.setEnabled(true);
        }
        this.j = c0536r6;
        this.m = new C0250fn(applicationContext);
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            this.c.warning("Invalid Error Environment (key,value) pair: (%s,%s).", str, str2);
            return;
        }
        this.c.info("Put error environment pair <%s, %s>", str, str2);
        Fh fh = this.b;
        synchronized (fh) {
            D8 d8 = fh.c;
            d8.b.b(d8.a, str, str2);
        }
    }

    public final void b(Map<String, String> map) {
        if (lo.a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            a(entry.getKey(), entry.getValue());
        }
    }

    public final void c(String str) {
        if (this.b.f()) {
            return;
        }
        this.h.d.c();
        C0467ob c0467ob = this.i;
        c0467ob.a.removeCallbacks(c0467ob.c, c0467ob.b.b.b.getApiKey());
        this.b.e = true;
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3("", str, 3, 0, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void clearAppEnvironment() {
        String str;
        this.c.info("Clear app environment", new Object[0]);
        C0673wi c0673wi = this.h;
        Fh fh = this.b;
        c0673wi.getClass();
        P5 p5N = M3.n();
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str = fh.f;
        }
        c0673wi.a(new C0647vh(p5N, false, 1, null, new Fh(bf, counterConfiguration, d8, str)));
    }

    public final void d(String str) {
        this.h.d.b();
        C0467ob c0467ob = this.i;
        C0467ob.a(c0467ob.a, c0467ob.b, c0467ob.c);
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3("", str, 6400, 0, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        this.b.e = false;
    }

    @Override // io.appmetrica.analytics.IReporter
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    public String j() {
        return "[BaseReporter]";
    }

    public void k() {
        String str;
        C0521qf c0521qf;
        C0673wi c0673wi = this.h;
        Fh fh = this.b;
        c0673wi.getClass();
        C0620uf c0620uf = fh.d;
        synchronized (fh) {
            str = fh.f;
        }
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(fh.b.getApiKey());
        Set set = AbstractC0664w9.a;
        JSONObject jSONObject = new JSONObject();
        if (c0620uf != null && (c0521qf = c0620uf.a) != null) {
            try {
                jSONObject.put("preloadInfo", c0521qf.c());
            } catch (Throwable unused) {
            }
        }
        String string = jSONObject.toString();
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(string, "", 6144, 0, orCreatePublicLogger);
        m3.c(str);
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void pauseSession() {
        this.c.info("Pause session", new Object[0]);
        c(null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void putAppEnvironmentValue(String str, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            this.c.warning("Invalid App Environment (key,value) pair: (%s,%s).", str, str2);
            return;
        }
        this.c.info("Put app environment: <%s, %s>", str, str2);
        C0673wi c0673wi = this.h;
        Fh fh = this.b;
        c0673wi.getClass();
        P5 p5B = M3.b(str, str2);
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str3 = fh.f;
        }
        c0673wi.a(new C0647vh(p5B, false, 1, null, new Fh(bf, counterConfiguration, d8, str3)));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, false);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        StackTraceElement[] stackTraceElementArrB;
        C0201e0 c0201e0 = new C0201e0(new C0227f0(this, map));
        C0391la c0391la = new C0391la();
        C0536r6 c0536r6 = C0128b4.l().a;
        Thread threadA = c0201e0.a();
        Map mapC = null;
        try {
            stackTraceElementArrB = c0201e0.b();
            if (stackTraceElementArrB == null) {
                try {
                    stackTraceElementArrB = threadA.getStackTrace();
                } catch (SecurityException unused) {
                }
            }
        } catch (SecurityException unused2) {
            stackTraceElementArrB = null;
        }
        C0678wn c0678wn = (C0678wn) c0391la.apply(threadA, stackTraceElementArrB);
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new Bn());
        try {
            mapC = c0201e0.c();
        } catch (SecurityException unused3) {
        }
        if (mapC != null) {
            treeMap.putAll(mapC);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread = (Thread) entry.getKey();
            if (thread != threadA && thread != null) {
                arrayList.add((C0678wn) c0391la.apply(thread, (StackTraceElement[]) entry.getValue()));
            }
        }
        a(new V(c0678wn, arrayList, c0536r6.a()));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        String str;
        this.c.info("E-commerce event received: " + eCommerceEvent.getPublicDescription(), new Object[0]);
        C0673wi c0673wi = this.h;
        Fh fh = this.b;
        c0673wi.getClass();
        for (Di di : eCommerceEvent.toProto()) {
            M3 m3 = new M3(LoggerStorage.getOrCreatePublicLogger(fh.b.getApiKey()));
            EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
            m3.d = 41000;
            m3.b = m3.e(Base64Utils.compressBase64(MessageNano.toByteArray((MessageNano) di.a)));
            m3.g = di.b.getBytesTruncated();
            Bf bf = new Bf(fh.a);
            CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
            D8 d8 = fh.c;
            synchronized (fh) {
                str = fh.f;
            }
            c0673wi.a(new C0647vh(m3, false, 1, null, new Fh(bf, counterConfiguration, d8, str)));
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, Throwable th) {
        Dg dg = new Dg(str, a(th));
        C0673wi c0673wi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.e.fromModel(dg));
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(byteArray, str, 5892, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        this.c.info("Error received: %s", WrapUtils.wrapToTag(str));
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str), new Object[0]);
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3("", str, 1, 0, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportRevenue(Revenue revenue) {
        String str;
        Ni ni = H2.a;
        ni.getClass();
        qo qoVarA = ni.a(revenue);
        if (!qoVarA.a) {
            this.c.warning("Passed revenue is not valid. Reason: " + qoVarA.b, new Object[0]);
            return;
        }
        C0673wi c0673wi = this.h;
        Oi oi = new Oi(revenue, this.c);
        Fh fh = this.b;
        c0673wi.getClass();
        M3 m3A = M3.a(LoggerStorage.getOrCreatePublicLogger(fh.b.getApiKey()), oi);
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str = fh.f;
        }
        c0673wi.a(new C0647vh(m3A, false, 1, null, new Fh(bf, counterConfiguration, d8, str)));
        this.c.info("Revenue received for productID: " + WrapUtils.wrapToTag(revenue.productID) + " of quantity: " + WrapUtils.wrapToTag(revenue.quantity) + " with price (in micros): " + revenue.priceMicros + " " + revenue.currency, new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUnhandledException(Throwable th) {
        Qn qnA = Tn.a(th, new V(null, null, this.j.a()), null, (String) this.k.b.a(), (Boolean) this.k.c.a());
        C0673wi c0673wi = this.h;
        c0673wi.a(c0673wi.a(qnA, this.b));
        this.c.info("Unhandled exception received: " + qnA, new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportUserProfile(UserProfile userProfile) {
        String str;
        Cdo cdo = new Cdo(Cdo.c);
        Iterator<UserProfileUpdate<? extends InterfaceC0225eo>> it = userProfile.getUserProfileUpdates().iterator();
        while (it.hasNext()) {
            InterfaceC0225eo userProfileUpdatePatcher = it.next().getUserProfileUpdatePatcher();
            userProfileUpdatePatcher.a(this.c);
            userProfileUpdatePatcher.a(cdo);
        }
        C0328io c0328io = new C0328io();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cdo.a.size(); i++) {
            SparseArray sparseArray = cdo.a;
            Iterator it2 = ((HashMap) sparseArray.get(sparseArray.keyAt(i))).values().iterator();
            while (it2.hasNext()) {
                arrayList.add((C0251fo) it2.next());
            }
        }
        c0328io.a = (C0251fo[]) arrayList.toArray(new C0251fo[arrayList.size()]);
        qo qoVarA = o.a(c0328io);
        if (!qoVarA.a) {
            this.c.warning("UserInfo wasn't sent because " + qoVarA.b, new Object[0]);
            return;
        }
        C0673wi c0673wi = this.h;
        Fh fh = this.b;
        c0673wi.getClass();
        P5 p5A = M3.a(c0328io);
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str = fh.f;
        }
        c0673wi.a(new C0647vh(p5A, false, 1, null, new Fh(bf, counterConfiguration, d8, str)));
        this.c.info("User profile received", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void resumeSession() {
        d(null);
        this.c.info("Resume session", new Object[0]);
    }

    @Override // io.appmetrica.analytics.IReporter, io.appmetrica.analytics.IModuleReporter
    public final void sendEventsBuffer() {
        this.c.info("Send event buffer", new Object[0]);
        C0673wi c0673wi = this.h;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        M3 m3 = new M3("", "", 256, 0, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setDataSendingEnabled(boolean z) {
        this.b.b.setDataSendingEnabled(z);
        this.c.info("Updated data sending enabled: %s", Boolean.valueOf(z));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void setSessionExtra(String str, byte[] bArr) {
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3("", null, 8193, 0, publicLogger);
        if (bArr == null) {
            bArr = new byte[0];
        }
        m3.p = Collections.singletonMap(str, bArr);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void setUserProfileID(String str) {
        String str2;
        C0673wi c0673wi = this.h;
        Fh fh = this.b;
        c0673wi.getClass();
        M3 m3 = new M3(LoggerStorage.getOrCreatePublicLogger(fh.b.getApiKey()));
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        m3.d = 40962;
        m3.c(str);
        m3.b = m3.e(str);
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str2 = fh.f;
        }
        c0673wi.a(new C0647vh(m3, false, 1, null, new Fh(bf, counterConfiguration, d8, str2)));
        this.c.info("Set user profile ID: " + WrapUtils.wrapToTag(str), new Object[0]);
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        String str;
        C0673wi c0673wi = this.h;
        E e = new E(adRevenue, z, this.m, this.c);
        Fh fh = this.b;
        c0673wi.getClass();
        M3 m3A = M3.a(LoggerStorage.getOrCreatePublicLogger(fh.b.getApiKey()), e);
        Bf bf = new Bf(fh.a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(fh.b);
        D8 d8 = fh.c;
        synchronized (fh) {
            str = fh.f;
        }
        c0673wi.a(new C0647vh(m3A, false, 1, null, new Fh(bf, counterConfiguration, d8, str)));
        this.c.info("AdRevenue Received: AdRevenue{adRevenue=" + adRevenue.adRevenue + ", currency='" + WrapUtils.wrapToTag(adRevenue.currency.getCurrencyCode()) + "', adType=" + WrapUtils.wrapToTag(adRevenue.adType) + ", adNetwork='" + WrapUtils.wrapToTag(adRevenue.adNetwork) + "', adUnitId='" + WrapUtils.wrapToTag(adRevenue.adUnitId) + "', adUnitName='" + WrapUtils.wrapToTag(adRevenue.adUnitName) + "', adPlacementId='" + WrapUtils.wrapToTag(adRevenue.adPlacementId) + "', adPlacementName='" + WrapUtils.wrapToTag(adRevenue.adPlacementName) + "', precision='" + WrapUtils.wrapToTag(adRevenue.precision) + "', payload=" + AbstractC0264gb.b(adRevenue.payload) + ", autoCollected=" + z + "}", new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void b(String str, String str2) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(str2, str, 1, 0, publicLogger);
        m3.l = EnumC0415m9.JS;
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    public final void a(Map<String, String> map) {
        if (lo.a((Map) map)) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            putAppEnvironmentValue(entry.getKey(), entry.getValue());
        }
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, String str2) {
        this.c.info("Event received: " + WrapUtils.wrapToTag(str) + ". With value: " + WrapUtils.wrapToTag(str2), new Object[0]);
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(str2, str, 1, 0, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2) {
        reportError(str, str2, (Throwable) null);
    }

    public final Qn a(Throwable th) {
        Throwable th2;
        StackTraceElement[] stackTrace;
        if (th == null) {
            stackTrace = null;
            th2 = null;
        } else if (th instanceof N1) {
            stackTrace = th.getStackTrace();
            th2 = null;
        } else {
            th2 = th;
            stackTrace = null;
        }
        return Tn.a(th2, new V(null, null, this.j.a()), stackTrace != null ? Arrays.asList(stackTrace) : null, (String) this.k.b.a(), (Boolean) this.k.c.a());
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportError(String str, String str2, Throwable th) {
        C0611u6 c0611u6 = new C0611u6(new Dg(str2, a(th)), str);
        C0673wi c0673wi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.f.fromModel(c0611u6));
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(byteArray, str2, 5896, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        this.c.info("Error received: id: %s, message: %s", WrapUtils.wrapToTag(str), WrapUtils.wrapToTag(str2));
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final void b(String str) {
        C0673wi c0673wi = this.h;
        P5 p5A = P5.a(str);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(p5A, fh), fh, 1, (Map) null);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        Qn qnA = this.l.a(pluginErrorDetails);
        C0673wi c0673wi = this.h;
        Gn gn = qnA.a;
        String str = gn != null ? (String) WrapUtils.getOrDefault(gn.a, "") : "";
        byte[] byteArray = MessageNano.toByteArray(this.d.fromModel(qnA));
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(byteArray, str, 5891, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        this.c.info("Crash from plugin received: %s", WrapUtils.wrapToTag(pluginErrorDetails.getMessage()));
    }

    @Override // io.appmetrica.analytics.impl.Da
    public final boolean b() {
        return this.b.f();
    }

    @Override // io.appmetrica.analytics.IReporter
    public final void reportEvent(String str, Map<String, Object> map) {
        C0673wi c0673wi = this.h;
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        c0673wi.a(new M3("", str, 1, 0, publicLogger), this.b, 1, map);
        PublicLogger publicLogger2 = this.c;
        StringBuilder sb = new StringBuilder("Event received: ");
        sb.append(WrapUtils.wrapToTag(str));
        sb.append(". With value: ");
        sb.append(WrapUtils.wrapToTag(map == null ? null : map.toString()));
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    @Override // io.appmetrica.analytics.impl.Ra, io.appmetrica.analytics.impl.Ua
    public final void a(Qn qn) {
        C0673wi c0673wi = this.h;
        C0647vh c0647vhA = c0673wi.a(qn, this.b);
        Fh fh = c0647vhA.e;
        Pl pl = c0673wi.e;
        if (pl != null) {
            fh.b.setUuid(((Ol) pl).g());
        } else {
            fh.getClass();
        }
        c0673wi.c.b(c0647vhA);
        this.c.info("Unhandled exception received: " + qn, new Object[0]);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        Qn qnA;
        Je je = this.l;
        if (pluginErrorDetails != null) {
            qnA = je.a(pluginErrorDetails);
        } else {
            je.getClass();
            qnA = null;
        }
        Dg dg = new Dg(str, qnA);
        C0673wi c0673wi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.e.fromModel(dg));
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(byteArray, str, 5896, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        this.c.info("Error from plugin received: %s", WrapUtils.wrapToTag(str));
    }

    @Override // io.appmetrica.analytics.IModuleReporter
    public final void reportEvent(ModuleEvent moduleEvent) {
        EnumC0415m9 enumC0415m9;
        if (n.contains(Integer.valueOf(moduleEvent.getType()))) {
            return;
        }
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        String value = moduleEvent.getValue();
        String name = moduleEvent.getName();
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(value, name, 8192, moduleEvent.getType(), publicLogger);
        int i = E8.a[moduleEvent.getCategory().ordinal()];
        if (i == 1) {
            enumC0415m9 = EnumC0415m9.NATIVE;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            enumC0415m9 = EnumC0415m9.SYSTEM;
        }
        m3.l = enumC0415m9;
        m3.c = AbstractC0264gb.b(moduleEvent.getEnvironment());
        if (moduleEvent.getExtras() != null) {
            m3.p = moduleEvent.getExtras();
        }
        this.h.a(m3, this.b, moduleEvent.getServiceDataReporterType(), moduleEvent.getAttributes());
    }

    @Override // io.appmetrica.analytics.impl.Ra, io.appmetrica.analytics.impl.InterfaceC0253g0
    public final void a(V v) {
        C0150c0 c0150c0 = new C0150c0(v, (String) this.k.b.a(), (Boolean) this.k.c.a());
        C0673wi c0673wi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.g.fromModel(c0150c0));
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(byteArray, "", 5968, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        String str = null;
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        PublicLogger publicLogger2 = this.c;
        StringBuilder sb = new StringBuilder("ANR was reported ");
        C0678wn c0678wn = v.a;
        if (c0678wn != null) {
            str = "Thread[name=" + c0678wn.a + ",tid={" + c0678wn.c + ", priority=" + c0678wn.b + ", group=" + c0678wn.d + "}] at " + CollectionsKt.joinToString$default(c0678wn.f, "\n", null, null, 0, null, null, 62, null);
        }
        sb.append(str);
        publicLogger2.info(sb.toString(), new Object[0]);
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        Qn qnA;
        Je je = this.l;
        if (pluginErrorDetails != null) {
            qnA = je.a(pluginErrorDetails);
        } else {
            je.getClass();
            qnA = null;
        }
        C0611u6 c0611u6 = new C0611u6(new Dg(str2, qnA), str);
        C0673wi c0673wi = this.h;
        byte[] byteArray = MessageNano.toByteArray(this.f.fromModel(c0611u6));
        PublicLogger publicLogger = this.c;
        Set set = AbstractC0664w9.a;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        M3 m3 = new M3(byteArray, str2, 5896, publicLogger);
        Fh fh = this.b;
        c0673wi.getClass();
        c0673wi.a(C0673wi.a(m3, fh), fh, 1, (Map) null);
        this.c.info("Error with identifier: %s from plugin received: %s", str, WrapUtils.wrapToTag(str2));
    }
}
