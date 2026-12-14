package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Trace;
import android.util.Base64;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Qd0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1678Qd0 {
    public static final Object j = new Object();
    public static final C0242Ci k = new C0242Ci(0);
    public final Context a;
    public final String b;
    public final C3149be0 c;
    public final IN d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final C3061bJ0 g;
    public final LM1 h;
    public final CopyOnWriteArrayList i;

    public C1678Qd0(Context context, String str, C3149be0 c3149be0) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        new CopyOnWriteArrayList();
        this.a = context;
        Je3.e(str);
        this.b = str;
        this.c = c3149be0;
        C7736sm c7736sm = AbstractC1782Rd0.O;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayListW = new NY(6, context, new LS1(ComponentDiscoveryService.class)).w();
        Trace.endSection();
        Trace.beginSection("Runtime");
        EnumC8674wG2 enumC8674wG2 = EnumC8674wG2.O;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(arrayListW);
        arrayList.add(new DN(new FirebaseCommonRegistrar(), 1));
        arrayList.add(new DN(new ExecutorsRegistrar(), 1));
        arrayList2.add(C7092qN.c(context, Context.class, new Class[0]));
        arrayList2.add(C7092qN.c(this, C1678Qd0.class, new Class[0]));
        arrayList2.add(C7092qN.c(c3149be0, C3149be0.class, new Class[0]));
        Ki3 ki3 = new Ki3(23, (byte) 0);
        if (WI2.a(context) && AbstractC1782Rd0.P.get()) {
            arrayList2.add(C7092qN.c(c7736sm, C7736sm.class, new Class[0]));
        }
        IN in = new IN(enumC8674wG2, arrayList, arrayList2, ki3);
        this.d = in;
        Trace.endSection();
        this.g = new C3061bJ0(new HN(2, this, context));
        this.h = in.f(C7399rX.class);
        C1366Nd0 c1366Nd0 = new C1366Nd0(this);
        a();
        if (atomicBoolean.get()) {
            ComponentCallbacks2C7476ro.S.O.get();
        }
        copyOnWriteArrayList.add(c1366Nd0);
        Trace.endSection();
    }

    public static C1678Qd0 b() {
        C1678Qd0 c1678Qd0;
        synchronized (j) {
            try {
                c1678Qd0 = (C1678Qd0) k.get("[DEFAULT]");
                if (c1678Qd0 == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + Ze3.c() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((C7399rX) c1678Qd0.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1678Qd0;
    }

    public static void e(Context context, C3149be0 c3149be0) {
        C1678Qd0 c1678Qd0;
        AtomicReference atomicReference = C1470Od0.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = C1470Od0.a;
            if (atomicReference2.get() == null) {
                C1470Od0 c1470Od0 = new C1470Od0();
                do {
                    if (atomicReference2.compareAndSet(null, c1470Od0)) {
                        ComponentCallbacks2C7476ro.a(application);
                        ComponentCallbacks2C7476ro componentCallbacks2C7476ro = ComponentCallbacks2C7476ro.S;
                        componentCallbacks2C7476ro.getClass();
                        synchronized (componentCallbacks2C7476ro) {
                            componentCallbacks2C7476ro.Q.add(c1470Od0);
                        }
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (j) {
            C0242Ci c0242Ci = k;
            Je3.j("FirebaseApp name [DEFAULT] already exists!", !c0242Ci.containsKey("[DEFAULT]"));
            Je3.i(context, "Application context cannot be null.");
            c1678Qd0 = new C1678Qd0(context, "[DEFAULT]", c3149be0);
            c0242Ci.put("[DEFAULT]", c1678Qd0);
        }
        c1678Qd0.d();
    }

    public final void a() {
        Je3.j("FirebaseApp was deleted", !this.f.get());
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void d() {
        Context context = this.a;
        if (!(!WI2.a(context))) {
            a();
            a();
            this.d.j("[DEFAULT]".equals(this.b));
            ((C7399rX) this.h.get()).b();
            return;
        }
        a();
        AtomicReference atomicReference = C1574Pd0.b;
        if (atomicReference.get() == null) {
            C1574Pd0 c1574Pd0 = new C1574Pd0(context);
            while (!atomicReference.compareAndSet(null, c1574Pd0)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(c1574Pd0, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1678Qd0)) {
            return false;
        }
        C1678Qd0 c1678Qd0 = (C1678Qd0) obj;
        c1678Qd0.a();
        return this.b.equals(c1678Qd0.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        RA0 ra0 = new RA0(this);
        ra0.k(this.b, "name");
        ra0.k(this.c, "options");
        return ra0.toString();
    }
}
