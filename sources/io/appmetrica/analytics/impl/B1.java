package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.executors.BlockingExecutor;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashServiceConfig;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class B1 implements A1, InterfaceC0555s0 {
    public boolean a;
    public final Context b;
    public final InterfaceC0731z1 c;
    public final C0102a4 d;
    public final J1 e;
    public Sg f;
    public final C0211ea g;
    public final C0255g2 h;
    public final C1 i;
    public final C0193dh j;

    public B1(Context context, InterfaceC0731z1 interfaceC0731z1) {
        this(context, interfaceC0731z1, new C0181d5(context));
    }

    public final void a() {
        this.e.c(new I1() { // from class: io.appmetrica.analytics.impl.B1$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.impl.I1
            public final void a(Intent intent) {
                this.f$0.d(intent);
            }
        });
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void b(Intent intent) {
        this.e.d(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if (!"io.appmetrica.analytics.IAppMetricaService".equals(action) || encodedAuthority == null || data == null || !Objects.equals(data.getPath(), "/client")) {
                return;
            }
            int i = Integer.parseInt(data.getQueryParameter("pid"));
            this.d.a(encodedAuthority, Integer.valueOf(i), data.getQueryParameter("psid"));
            this.h.a(i);
        }
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void c(Intent intent) {
        J1 j1 = this.e;
        if (intent == null) {
            j1.getClass();
            return;
        }
        j1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            j1.a.a(action, Integer.valueOf(J1.a(intent)));
        }
        for (Map.Entry entry : j1.b.entrySet()) {
            I1 i1 = (I1) entry.getKey();
            if (((H1) entry.getValue()).a(intent)) {
                i1.a(intent);
            }
        }
    }

    public final void d(Intent intent) {
        C0441na.I.v().a(AbstractC0264gb.e(intent.getStringExtra("screen_size")));
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void onConfigurationChanged(Configuration configuration) {
        C0441na.I.v().a(configuration);
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void onCreate() {
        if (this.a) {
            C0441na.I.v().a(this.b.getResources().getConfiguration());
        } else {
            this.g.b(this.b);
            C0441na c0441na = C0441na.I;
            synchronized (c0441na) {
                c0441na.B.initAsync();
                c0441na.u.a(c0441na.a);
                c0441na.u.a(new C0354jo(c0441na.B));
                NetworkServiceLocator.init(c0441na.a, new C0232f5(new C0499pi(c0441na.h()), new C0486p5(c0441na.a)));
                c0441na.l().a(c0441na.q);
                c0441na.E();
            }
            Wj.a.e();
            C0301hm c0301hm = C0441na.I.u;
            c0301hm.b();
            C0249fm c0249fmB = c0301hm.b();
            C0700xk c0700xkP = C0441na.I.p();
            c0700xkP.a(new C0170ck(new C0111ad(this.e)), c0249fmB);
            c0301hm.a(c0700xkP);
            ((Al) C0441na.I.z()).getClass();
            a();
            C0441na.I.m().init();
            C0441na.I.c().init();
            C1 c1 = this.i;
            Context context = this.b;
            C0102a4 c0102a4 = this.d;
            c1.getClass();
            this.f = new Sg(context, c0102a4);
            Context context2 = this.b;
            AbstractC0606u1.a.b(context2);
            AppMetrica.getReporter(context2, "20799a27-fa80-4b36-b2db-0f8141f24180");
            Context context3 = this.b;
            Sg sg = this.f;
            Od odR = C0441na.k().r();
            IHandlerExecutor iHandlerExecutorD = C0441na.k().w().d();
            C0259g6 c0259g6 = new C0259g6(context3, sg, EnumC0135bb.EVENT_TYPE_PREV_SESSION_EXCEPTION_UNHANDLED_FROM_FILE, new X(), new BlockingExecutor(), "previous");
            C0259g6 c0259g62 = new C0259g6(context3, sg, EnumC0135bb.EVENT_TYPE_EXCEPTION_UNHANDLED_FROM_FILE, new C0417mb(), iHandlerExecutorD, "actual");
            File crashesDirectory = FileUtils.getCrashesDirectory(context3);
            if (crashesDirectory != null) {
                FileObserverC0207e6 fileObserverC0207e6 = new FileObserverC0207e6(crashesDirectory, c0259g62, new C0108aa());
                iHandlerExecutorD.execute(new Uf(crashesDirectory, c0259g6));
                if (!crashesDirectory.exists()) {
                    crashesDirectory.mkdir();
                } else if (!crashesDirectory.isDirectory() && crashesDirectory.delete()) {
                    crashesDirectory.mkdir();
                }
                fileObserverC0207e6.startWatching();
                C0441na.I.E.storeReference(fileObserverC0207e6);
            }
            odR.getClass();
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context3);
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                odR.a.init(context3, new NativeCrashServiceConfig(absolutePath));
                List<NativeCrash> allCrashes = odR.a.getAllCrashes();
                if (!allCrashes.isEmpty()) {
                    Jd jdB = odR.b.b(context3, sg);
                    Iterator<T> it = allCrashes.iterator();
                    while (it.hasNext()) {
                        jdB.newCrash((NativeCrash) it.next());
                    }
                }
                odR.a.setDefaultCrashHandler(odR.b.a(context3, sg));
            }
            new I5(CollectionsKt.listOf(new Yg())).run();
            this.a = true;
        }
        C0441na.I.l().a();
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void onDestroy() {
        Fb fbL = C0441na.I.l();
        synchronized (fbL) {
            Iterator it = fbL.c.iterator();
            while (it.hasNext()) {
                ((InterfaceC0401lk) it.next()).onDestroy();
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void pauseUserSession(Bundle bundle) {
        Bf bf;
        bundle.setClassLoader(Bf.class.getClassLoader());
        String str = Bf.c;
        try {
            bf = (Bf) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            bf = null;
        }
        Integer asInteger = bf != null ? bf.a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.h.b(asInteger.intValue());
        }
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void reportData(int i, Bundle bundle) {
        this.j.getClass();
        List listEmptyList = (List) C0441na.I.v.a.get(Integer.valueOf(i));
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return;
        }
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            ((InterfaceC0196dk) it.next()).reportData(i, bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void resumeUserSession(Bundle bundle) {
        Bf bf;
        bundle.setClassLoader(Bf.class.getClassLoader());
        String str = Bf.c;
        try {
            bf = (Bf) bundle.getParcelable("PROCESS_CFG_OBJ");
        } catch (Throwable unused) {
            bf = null;
        }
        Integer asInteger = bf != null ? bf.a.getAsInteger("PROCESS_CFG_PROCESS_ID") : null;
        if (asInteger != null) {
            this.h.c(asInteger.intValue());
        }
    }

    public B1(Context context, InterfaceC0731z1 interfaceC0731z1, C0181d5 c0181d5) {
        this(context, interfaceC0731z1, new C0102a4(context, c0181d5), new J1(), C0211ea.d, C0441na.k().e(), new C1());
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void a(Intent intent) {
        J1 j1 = this.e;
        if (intent == null) {
            j1.getClass();
            return;
        }
        j1.getClass();
        String action = intent.getAction();
        if (!TextUtils.isEmpty(action)) {
            j1.a.a(action, Integer.valueOf(J1.a(intent)));
        }
        for (Map.Entry entry : j1.b.entrySet()) {
            I1 i1 = (I1) entry.getKey();
            if (((H1) entry.getValue()).a(intent)) {
                i1.a(intent);
            }
        }
    }

    public B1(Context context, InterfaceC0731z1 interfaceC0731z1, C0102a4 c0102a4, J1 j1, C0211ea c0211ea, C0255g2 c0255g2, C1 c1) {
        this.a = false;
        this.b = context;
        this.c = interfaceC0731z1;
        this.d = c0102a4;
        this.e = j1;
        this.g = c0211ea;
        this.h = c0255g2;
        this.i = c1;
        this.j = new C0193dh();
    }

    public final void a(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        P5.b(bundle);
        Sg sg = this.f;
        if (sg != null) {
            sg.a(P5.b(bundle), bundle);
        }
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void a(Intent intent, int i) {
        ((C0605u0) this.c).a.stopSelf(i);
    }

    @Override // io.appmetrica.analytics.impl.A1
    public final void a(Intent intent, int i, int i2) {
        ((C0605u0) this.c).a.stopSelf(i2);
    }
}
