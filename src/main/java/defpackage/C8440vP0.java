package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: vP0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8440vP0 {
    public volatile boolean c;
    public boolean d;
    public String e;
    public final Object a = new Object();
    public final long b = System.currentTimeMillis();
    public List f = Q50.O;

    public final void a(final InterfaceC0035Ai0 interfaceC0035Ai0) {
        final int i = 1;
        final int i2 = 0;
        synchronized (this.a) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((ScheduledFuture) it.next()).cancel(false);
            }
        }
        C3208br2 c3208br2 = AP0.d;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) c3208br2.getValue();
        Runnable runnable = new Runnable(this) { // from class: uP0
            public final /* synthetic */ C8440vP0 P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                switch (i2) {
                    case 0:
                        C8440vP0 c8440vP0 = this.P;
                        InterfaceC0035Ai0 interfaceC0035Ai1 = interfaceC0035Ai0;
                        synchronized (c8440vP0.a) {
                            if (c8440vP0.d || c8440vP0.c || c8440vP0.e != null) {
                                z = false;
                            } else {
                                c8440vP0.e = "first byte";
                                z = true;
                            }
                        }
                        if (z) {
                            try {
                                interfaceC0035Ai1.a();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        return;
                    default:
                        C8440vP0 c8440vP1 = this.P;
                        InterfaceC0035Ai0 interfaceC0035Ai2 = interfaceC0035Ai0;
                        synchronized (c8440vP1.a) {
                            if (c8440vP1.d || c8440vP1.e != null) {
                                z2 = false;
                            } else {
                                c8440vP1.e = "total";
                                z2 = true;
                            }
                        }
                        if (z2) {
                            try {
                                interfaceC0035Ai2.a();
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        }
                        return;
                }
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ScheduledFuture<?> scheduledFutureSchedule = scheduledThreadPoolExecutor.schedule(runnable, 60000L, timeUnit);
        ScheduledFuture<?> scheduledFutureSchedule2 = ((ScheduledThreadPoolExecutor) c3208br2.getValue()).schedule(new Runnable(this) { // from class: uP0
            public final /* synthetic */ C8440vP0 P;

            {
                this.P = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                switch (i) {
                    case 0:
                        C8440vP0 c8440vP0 = this.P;
                        InterfaceC0035Ai0 interfaceC0035Ai1 = interfaceC0035Ai0;
                        synchronized (c8440vP0.a) {
                            if (c8440vP0.d || c8440vP0.c || c8440vP0.e != null) {
                                z = false;
                            } else {
                                c8440vP0.e = "first byte";
                                z = true;
                            }
                        }
                        if (z) {
                            try {
                                interfaceC0035Ai1.a();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        return;
                    default:
                        C8440vP0 c8440vP1 = this.P;
                        InterfaceC0035Ai0 interfaceC0035Ai2 = interfaceC0035Ai0;
                        synchronized (c8440vP1.a) {
                            if (c8440vP1.d || c8440vP1.e != null) {
                                z2 = false;
                            } else {
                                c8440vP1.e = "total";
                                z2 = true;
                            }
                        }
                        if (z2) {
                            try {
                                interfaceC0035Ai2.a();
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        }
                        return;
                }
            }
        }, 300000L, timeUnit);
        synchronized (this.a) {
            this.f = AbstractC6820pM.i(scheduledFutureSchedule, scheduledFutureSchedule2);
        }
    }

    public final void b() {
        synchronized (this.a) {
            this.d = true;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((ScheduledFuture) it.next()).cancel(false);
            }
        }
    }
}
