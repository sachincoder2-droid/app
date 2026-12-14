package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.os.SystemClock;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: cu2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3487cu2 {
    public static final GD0 m = new GD0(14);
    public static final Set n = B52.i(C0181Bs2.b, C0077As2.b, C0285Cs2.b, C5620ks2.b);
    public static volatile C3487cu2 o;
    public final Context a;
    public final C2544Yl2 b;
    public final ZN1 c;
    public final FA d;
    public final C3639dU e;
    public final SecureRandom f;
    public volatile SD0 g;
    public volatile C2020Tk2 h;
    public final AtomicBoolean i;
    public final CopyOnWriteArrayList j;
    public volatile long k;
    public volatile List l;

    public C3487cu2(Context context) {
        this.a = context.getApplicationContext();
        C2544Yl2 c2544Yl2A = U63.a(C7236qu2.a);
        this.b = c2544Yl2A;
        this.c = new ZN1(c2544Yl2A);
        this.d = new FA(1);
        this.e = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        this.f = new SecureRandom();
        this.i = new AtomicBoolean(false);
        this.j = new CopyOnWriteArrayList();
        this.l = Q50.O;
    }

    public static void e(C3487cu2 c3487cu2, AbstractC0493Es2 abstractC0493Es2) {
        if (c3487cu2.i.get()) {
            abstractC0493Es2 = C6156ms2.b;
        }
        c3487cu2.d(new C4558gu2(abstractC0493Es2, 0));
    }

    public final void a(String str) {
        C2056Tt2 c2056Tt2;
        C2056Tt2 c2056Tt3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FA fa = this.d;
        synchronized (fa) {
            c2056Tt2 = (C2056Tt2) fa.c;
            if (c2056Tt2 == null) {
                c2056Tt2 = null;
            } else if (!AbstractC2894ag3.b(c2056Tt2.a, str) || c2056Tt2.f != 1 || jCurrentTimeMillis - c2056Tt2.d >= fa.a) {
                c2056Tt2 = null;
            }
        }
        if (c2056Tt2 != null) {
            AbstractC5030if3.f(this.e, null, 0, new C2576Yt2(this, c2056Tt2, str, null), 3);
            return;
        }
        FA fa2 = this.d;
        synchronized (fa2) {
            fa2.d(jCurrentTimeMillis);
            c2056Tt3 = (C2056Tt2) fa2.c;
        }
        if (c2056Tt3 != null && AbstractC2894ag3.b(c2056Tt3.a, str) && c2056Tt3.f == 2) {
            return;
        }
        AbstractC9172y73.d("recv accept stale");
        if (!((AbstractC8575vu2) this.b.getValue()).a()) {
            C2544Yl2 c2544Yl2 = this.b;
            C6968pu2 c6968pu2 = new C6968pu2(C5085is2.b, 0, 0, 14);
            c2544Yl2.getClass();
            c2544Yl2.j(null, c6968pu2);
        }
        try {
            Object systemService = this.a.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.cancel(62100001);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:15:0x004a->B:37:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(InetAddress inetAddress, int i, InterfaceC4174fU interfaceC4174fU) {
        C2680Zt2 c2680Zt2;
        InetAddress inetAddress2;
        int i2;
        long jElapsedRealtime;
        C3487cu2 c3487cu2;
        if (interfaceC4174fU instanceof C2680Zt2) {
            c2680Zt2 = (C2680Zt2) interfaceC4174fU;
            int i3 = c2680Zt2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c2680Zt2.X = i3 - Integer.MIN_VALUE;
            } else {
                c2680Zt2 = new C2680Zt2(this, interfaceC4174fU);
            }
        } else {
            c2680Zt2 = new C2680Zt2(this, interfaceC4174fU);
        }
        Object obj = c2680Zt2.V;
        XU xu = XU.O;
        int i4 = c2680Zt2.X;
        if (i4 == 0) {
            Gg3.i(obj);
            inetAddress2 = inetAddress;
            i2 = i;
            jElapsedRealtime = SystemClock.elapsedRealtime() + 5000;
            c3487cu2 = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c2680Zt2.U;
            int i5 = c2680Zt2.T;
            InetAddress inetAddress3 = c2680Zt2.S;
            c3487cu2 = c2680Zt2.R;
            Gg3.i(obj);
            inetAddress2 = inetAddress3;
            i2 = i5;
        }
        while (SystemClock.elapsedRealtime() < jElapsedRealtime && !c3487cu2.i.get()) {
            ServerSocket serverSocket = new ServerSocket();
            try {
                try {
                    serverSocket.setReuseAddress(true);
                    serverSocket.bind(new InetSocketAddress(inetAddress2, i2), 1);
                    c3487cu2.j.add(serverSocket);
                    return serverSocket;
                } catch (IOException unused) {
                    serverSocket.close();
                    c2680Zt2.R = c3487cu2;
                    c2680Zt2.S = inetAddress2;
                    c2680Zt2.T = i2;
                    c2680Zt2.U = jElapsedRealtime;
                    c2680Zt2.X = 1;
                    if (R03.b(400L, c2680Zt2) == xu) {
                        return xu;
                    }
                }
            } catch (Throwable unused2) {
                c2680Zt2.R = c3487cu2;
                c2680Zt2.S = inetAddress2;
                c2680Zt2.T = i2;
                c2680Zt2.U = jElapsedRealtime;
                c2680Zt2.X = 1;
                if (R03.b(400L, c2680Zt2) == xu) {
                    return xu;
                }
            }
        }
        return null;
    }

    public final void c() {
        String str;
        AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) this.b.getValue();
        if (abstractC8575vu2 instanceof C7503ru2) {
            f(((C7503ru2) abstractC8575vu2).a);
            return;
        }
        if ((abstractC8575vu2 instanceof C6968pu2) && (str = ((C6968pu2) abstractC8575vu2).d) != null) {
            f(str);
            return;
        }
        this.i.set(true);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            try {
                ((Closeable) it.next()).close();
            } catch (Throwable unused) {
            }
        }
        d(C4290fu2.a);
        SD0 sd0 = this.g;
        if (sd0 != null) {
            sd0.g(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x010c  */
    /* JADX WARN: Code duplicated, block: B:74:0x011a  */
    /* JADX WARN: Code duplicated, block: B:99:0x018e  */
    public final AbstractC8575vu2 d(Y73 y73) {
        Object value;
        AbstractC8575vu2 abstractC8575vu2;
        AbstractC8575vu2 c6700ou2;
        C8039tu2 c8039tu2;
        C8307uu2 c8307uu2;
        AbstractC8575vu2 c6968pu2;
        C2544Yl2 c2544Yl2 = this.b;
        do {
            value = c2544Yl2.getValue();
            abstractC8575vu2 = (AbstractC8575vu2) value;
            boolean z = y73 instanceof C6164mu2;
            c6700ou2 = C7236qu2.a;
            if (!z) {
                if (!(y73 instanceof C5360ju2)) {
                    if (y73 instanceof C5092iu2) {
                        if ((abstractC8575vu2 instanceof C7503ru2) || ((abstractC8575vu2 instanceof C6968pu2) && ((C6968pu2) abstractC8575vu2).d != null)) {
                            C5092iu2 c5092iu2 = (C5092iu2) y73;
                            c6968pu2 = new C6968pu2(c5092iu2.a, 0, c5092iu2.c, c5092iu2.b);
                            c6700ou2 = c6968pu2;
                        } else {
                            c6700ou2 = abstractC8575vu2;
                        }
                    } else if (y73 instanceof C3754du2) {
                        if ((abstractC8575vu2 instanceof C7503ru2) || ((abstractC8575vu2 instanceof C6968pu2) && ((C6968pu2) abstractC8575vu2).d != null)) {
                            c6968pu2 = new C7771su2(((C3754du2) y73).a);
                            c6700ou2 = c6968pu2;
                        } else {
                            c6700ou2 = abstractC8575vu2;
                        }
                    } else if (abstractC8575vu2.c() || abstractC8575vu2.equals(c6700ou2)) {
                        c6700ou2 = abstractC8575vu2;
                    } else if (!y73.equals(C5896lu2.a)) {
                        if (y73.equals(C4290fu2.a)) {
                            if (!(abstractC8575vu2 instanceof C7503ru2)) {
                                C6156ms2 c6156ms2 = C6156ms2.b;
                                c8039tu2 = abstractC8575vu2 instanceof C8039tu2 ? (C8039tu2) abstractC8575vu2 : null;
                                c6700ou2 = new C6968pu2(c6156ms2, c8039tu2 != null ? c8039tu2.e : 0, AbstractC3018b83.c(abstractC8575vu2), 8);
                            }
                        } else if (y73 instanceof C4558gu2) {
                            C4558gu2 c4558gu2 = (C4558gu2) y73;
                            c8039tu2 = abstractC8575vu2 instanceof C8039tu2 ? (C8039tu2) abstractC8575vu2 : null;
                            c6700ou2 = new C6968pu2(c4558gu2.a, Math.max(c4558gu2.b, c8039tu2 != null ? c8039tu2.e : 0), AbstractC3018b83.c(abstractC8575vu2), 8);
                        } else {
                            if (y73 instanceof C6432nu2) {
                                if (abstractC8575vu2 instanceof C7503ru2) {
                                    C7503ru2 c7503ru2 = (C7503ru2) abstractC8575vu2;
                                    if (((C6432nu2) y73).a >= c7503ru2.c) {
                                        c6968pu2 = new C6968pu2(C5085is2.b, 0, c7503ru2.b.b, 8);
                                    } else if (abstractC8575vu2 instanceof C8307uu2) {
                                        c8307uu2 = (C8307uu2) abstractC8575vu2;
                                        if (((C6432nu2) y73).a >= c8307uu2.b) {
                                            c6968pu2 = new C6968pu2(C7228qs2.b, 0, c8307uu2.a.b, 8);
                                        }
                                    }
                                    c6700ou2 = c6968pu2;
                                } else if (abstractC8575vu2 instanceof C8307uu2) {
                                    c8307uu2 = (C8307uu2) abstractC8575vu2;
                                    if (((C6432nu2) y73).a >= c8307uu2.b) {
                                        c6968pu2 = new C6968pu2(C7228qs2.b, 0, c8307uu2.a.b, 8);
                                        c6700ou2 = c6968pu2;
                                    }
                                }
                            } else if (y73 instanceof C4826hu2) {
                                if (abstractC8575vu2 instanceof C7771su2) {
                                    c6700ou2 = new C8307uu2(((C7771su2) abstractC8575vu2).a, ((C4826hu2) y73).a + 45000);
                                }
                            } else if (y73 instanceof C5628ku2) {
                                if ((abstractC8575vu2 instanceof C8307uu2) || (abstractC8575vu2 instanceof C8039tu2)) {
                                    C5628ku2 c5628ku2 = (C5628ku2) y73;
                                    c8039tu2 = abstractC8575vu2 instanceof C8039tu2 ? (C8039tu2) abstractC8575vu2 : null;
                                    c6700ou2 = new C8039tu2(c5628ku2.a, c5628ku2.b, Math.max(c5628ku2.e, c8039tu2 != null ? c8039tu2.e : 0), c5628ku2.c, c5628ku2.d);
                                }
                            } else if ((y73 instanceof C4022eu2) && ((abstractC8575vu2 instanceof C8307uu2) || (abstractC8575vu2 instanceof C8039tu2))) {
                                C4022eu2 c4022eu2 = (C4022eu2) y73;
                                c6700ou2 = new C6700ou2(c4022eu2.b, c4022eu2.a, c4022eu2.c);
                            }
                            c6700ou2 = abstractC8575vu2;
                        }
                    } else if (!(abstractC8575vu2 instanceof C7503ru2)) {
                        c6700ou2 = abstractC8575vu2;
                    }
                } else if (abstractC8575vu2.equals(c6700ou2) || abstractC8575vu2.c() || (abstractC8575vu2 instanceof C7503ru2)) {
                    C5360ju2 c5360ju2 = (C5360ju2) y73;
                    c6968pu2 = new C7503ru2(c5360ju2.a, c5360ju2.b, c5360ju2.c);
                    c6700ou2 = c6968pu2;
                } else {
                    c6700ou2 = abstractC8575vu2;
                }
            }
        } while (!c2544Yl2.h(value, c6700ou2));
        if (abstractC8575vu2 != c6700ou2 && !abstractC8575vu2.equals(c6700ou2)) {
            if (!abstractC8575vu2.b().equals(c6700ou2.b())) {
                AbstractC9172y73.d("recv state " + abstractC8575vu2.b() + "->" + c6700ou2.b());
            }
            if (c6700ou2.c() && !abstractC8575vu2.c()) {
                boolean zA = abstractC8575vu2.a();
                long jElapsedRealtime = this.k > 0 ? SystemClock.elapsedRealtime() - this.k : 0L;
                if (c6700ou2 instanceof C6700ou2) {
                    C6700ou2 c6700ou3 = (C6700ou2) c6700ou2;
                    AbstractC9172y73.d("recv end ok files=" + c6700ou3.a + " bytes=" + c6700ou3.b + " ms=" + jElapsedRealtime);
                    I73.i(this.a, c6700ou2);
                } else if (c6700ou2 instanceof C6968pu2) {
                    C6968pu2 c6968pu3 = (C6968pu2) c6700ou2;
                    String str = c6968pu3.a.a;
                    int i = c6968pu3.b;
                    int i2 = c6968pu3.c;
                    StringBuilder sbL = AbstractC1329Mu.l("recv end fail=", i, str, " saved=", "/");
                    sbL.append(i2);
                    sbL.append(" ms=");
                    sbL.append(jElapsedRealtime);
                    sbL.append(" transfer=");
                    sbL.append(zA ? 1 : 0);
                    AbstractC9172y73.d(sbL.toString());
                    if (zA) {
                        I73.i(this.a, c6700ou2);
                    }
                }
            }
        }
        return c6700ou2;
    }

    public final void f(String str) {
        boolean z;
        FA fa = this.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (fa) {
            C2056Tt2 c2056Tt2 = (C2056Tt2) fa.c;
            if (c2056Tt2 == null || !AbstractC2894ag3.b(c2056Tt2.a, str)) {
                z = false;
            } else {
                z = true;
                if (c2056Tt2.f != 1) {
                    z = false;
                } else {
                    c2056Tt2.f = 3;
                    c2056Tt2.g = jCurrentTimeMillis;
                }
            }
        }
        try {
            Object systemService = this.a.getSystemService("notification");
            NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
            if (notificationManager != null) {
                notificationManager.cancel(62100001);
            }
        } catch (Throwable unused) {
        }
        AbstractC8575vu2 abstractC8575vu2 = (AbstractC8575vu2) this.b.getValue();
        if (z || (((abstractC8575vu2 instanceof C7503ru2) && AbstractC2894ag3.b(((C7503ru2) abstractC8575vu2).a, str)) || ((abstractC8575vu2 instanceof C6968pu2) && AbstractC2894ag3.b(((C6968pu2) abstractC8575vu2).d, str)))) {
            AbstractC9172y73.d("recv rejected");
            if (!(abstractC8575vu2 instanceof C6968pu2)) {
                d(C5896lu2.a);
                return;
            }
            C2544Yl2 c2544Yl2 = this.b;
            C7236qu2 c7236qu2 = C7236qu2.a;
            c2544Yl2.getClass();
            c2544Yl2.j(null, c7236qu2);
        }
    }

    /* JADX WARN: Not initialized variable reg: 18, insn: 0x01ad: MOVE (r8 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:41:0x01a7 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x01bb: MOVE (r8 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:43:0x01b4 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x01ca: MOVE (r8 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:45:0x01c4 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01af: MOVE (r2 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:41:0x01a7 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01bd: MOVE (r2 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:43:0x01b4 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x01cc: MOVE (r2 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:45:0x01c4 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 22761. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object g(defpackage.C2056Tt2 r34, defpackage.InterfaceC4174fU r35) {
        /*
            Method dump skipped, instruction units count: 2276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3487cu2.g(Tt2, fU):java.lang.Object");
    }

    public final boolean h() {
        boolean z;
        if (((AbstractC8575vu2) this.b.getValue()).a()) {
            return true;
        }
        FA fa = this.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (fa) {
            fa.d(jCurrentTimeMillis);
            C2056Tt2 c2056Tt2 = (C2056Tt2) fa.c;
            if (c2056Tt2 == null) {
                z = false;
            } else {
                z = c2056Tt2.f != 3;
            }
        }
        return z;
    }
}
