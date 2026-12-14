package defpackage;

import android.content.Context;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.io.Closeable;
import java.io.Serializable;
import java.net.InetAddress;

/* JADX INFO: renamed from: wx1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8854wx1 implements Closeable {
    public final HandlerThread O;
    public final WifiP2pManager P;
    public volatile boolean Q;
    public final WifiP2pManager.Channel R;
    public volatile String S;

    public C8854wx1(Context context) {
        Object nu1;
        WifiP2pManager.Channel channelInitialize;
        Context applicationContext = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("tapsend-p2p");
        handlerThread.start();
        this.O = handlerThread;
        Object systemService = applicationContext.getSystemService("wifip2p");
        WifiP2pManager wifiP2pManager = systemService instanceof WifiP2pManager ? (WifiP2pManager) systemService : null;
        this.P = wifiP2pManager;
        if (wifiP2pManager != null) {
            try {
                channelInitialize = wifiP2pManager.initialize(applicationContext, handlerThread.getLooper(), new WifiP2pManager.ChannelListener() { // from class: ax1
                    @Override // android.net.wifi.p2p.WifiP2pManager.ChannelListener
                    public final void onChannelDisconnected() {
                        this.a.Q = true;
                    }
                });
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
        } else {
            channelInitialize = null;
        }
        nu1 = channelInitialize;
        this.R = (WifiP2pManager.Channel) (nu1 instanceof NU1 ? null : nu1);
    }

    public static final long C(InterfaceC0035Ai0 interfaceC0035Ai0) {
        return ((Number) interfaceC0035Ai0.a()).longValue() - SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(InterfaceC4174fU interfaceC4174fU) {
        C7514rx1 c7514rx1;
        C8854wx1 c8854wx1;
        if (interfaceC4174fU instanceof C7514rx1) {
            c7514rx1 = (C7514rx1) interfaceC4174fU;
            int i = c7514rx1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7514rx1.U = i - Integer.MIN_VALUE;
            } else {
                c7514rx1 = new C7514rx1(this, interfaceC4174fU);
            }
        } else {
            c7514rx1 = new C7514rx1(this, interfaceC4174fU);
        }
        Object obj = c7514rx1.S;
        XU xu = XU.O;
        int i2 = c7514rx1.U;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            if (this.P != null && this.R != null) {
                String str = this.S;
                if (str == null) {
                    C1303Mn1 c1303Mn1 = C1303Mn1.P;
                    C8586vx1 c8586vx1 = new C8586vx1(this, null);
                    c7514rx1.U = 1;
                    return AbstractC5030if3.h(c1303Mn1, c8586vx1, c7514rx1) == xu ? xu : ug2;
                }
                C1303Mn1 c1303Mn2 = C1303Mn1.P;
                C8050tx1 c8050tx1 = new C8050tx1(this, str, null);
                c7514rx1.R = this;
                c7514rx1.U = 2;
                if (AbstractC5030if3.h(c1303Mn2, c8050tx1, c7514rx1) == xu) {
                    return xu;
                }
                c8854wx1 = this;
                c8854wx1.S = null;
            }
        } else {
            if (i2 == 1) {
                Gg3.i(obj);
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8854wx1 = c7514rx1.R;
            Gg3.i(obj);
            c8854wx1.S = null;
        }
        return ug2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC4174fU interfaceC4174fU) {
        C4569gx1 c4569gx1;
        WifiP2pManager.Channel channel;
        if (interfaceC4174fU instanceof C4569gx1) {
            c4569gx1 = (C4569gx1) interfaceC4174fU;
            int i = c4569gx1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4569gx1.T = i - Integer.MIN_VALUE;
            } else {
                c4569gx1 = new C4569gx1(this, interfaceC4174fU);
            }
        } else {
            c4569gx1 = new C4569gx1(this, interfaceC4174fU);
        }
        Object objQ = c4569gx1.R;
        XU xu = XU.O;
        int i2 = c4569gx1.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            WifiP2pManager wifiP2pManager = this.P;
            if (wifiP2pManager != null && (channel = this.R) != null) {
                C5103ix1 c5103ix1 = new C5103ix1(interfaceC0659Gi0, wifiP2pManager, channel, null);
                c4569gx1.T = 1;
                objQ = AbstractC6885pb3.q(j, c5103ix1, c4569gx1);
                if (objQ == xu) {
                    return xu;
                }
            }
            return new Integer(1);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(objQ);
        Integer num = (Integer) objQ;
        return new Integer(num != null ? num.intValue() : -1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        WifiP2pManager.Channel channel;
        try {
            if (Build.VERSION.SDK_INT >= 27 && (channel = this.R) != null) {
                channel.close();
            }
        } catch (Throwable unused) {
        }
        try {
            this.O.quitSafely();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00e7 -> B:14:0x003c). Please report as a decompilation issue!!! */
    public final Serializable d(C4282fs2 c4282fs2, long j, InterfaceC4174fU interfaceC4174fU) {
        C5371jx1 c5371jx1;
        C8854wx1 c8854wx1;
        long jElapsedRealtime;
        C4282fs2 c4282fs3;
        C8854wx1 c8854wx2;
        C8854wx1 c8854wx3;
        C4282fs2 c4282fs4;
        C8854wx1 c8854wx4;
        InetAddress inetAddress;
        WifiP2pGroup wifiP2pGroup;
        WifiP2pInfo wifiP2pInfo;
        WifiP2pManager.Channel channel;
        if (interfaceC4174fU instanceof C5371jx1) {
            c5371jx1 = (C5371jx1) interfaceC4174fU;
            int i = c5371jx1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5371jx1.X = i - Integer.MIN_VALUE;
                c8854wx1 = this;
            } else {
                c8854wx1 = this;
                c5371jx1 = new C5371jx1(c8854wx1, interfaceC4174fU);
            }
        } else {
            c8854wx1 = this;
            c5371jx1 = new C5371jx1(c8854wx1, interfaceC4174fU);
        }
        Object objW = c5371jx1.V;
        XU xu = XU.O;
        int i2 = c5371jx1.X;
        if (i2 == 0) {
            Gg3.i(objW);
            jElapsedRealtime = SystemClock.elapsedRealtime() + j;
            c4282fs3 = c4282fs2;
            c8854wx2 = c8854wx1;
            if (SystemClock.elapsedRealtime() >= jElapsedRealtime && !c8854wx2.Q) {
                c5371jx1.R = c8854wx2;
                c5371jx1.S = c4282fs3;
                c5371jx1.U = jElapsedRealtime;
                c5371jx1.X = 1;
                WifiP2pManager wifiP2pManager = c8854wx2.P;
                Object objQ = (wifiP2pManager == null || (channel = c8854wx2.R) == null) ? null : AbstractC6885pb3.q(3000L, new C6175mx1(wifiP2pManager, channel, null), c5371jx1);
                if (objQ == xu) {
                    return xu;
                }
                c8854wx3 = c8854wx2;
                Object obj = objQ;
                c4282fs4 = c4282fs3;
                objW = obj;
                wifiP2pInfo = (WifiP2pInfo) objW;
                if (wifiP2pInfo != null) {
                    inetAddress = wifiP2pInfo.groupOwnerAddress;
                } else {
                    inetAddress = null;
                }
                if (wifiP2pInfo != null) {
                    c5371jx1.R = c8854wx3;
                    c5371jx1.S = c4282fs4;
                    c5371jx1.T = inetAddress;
                    c5371jx1.U = jElapsedRealtime;
                    c5371jx1.X = 2;
                    objW = c8854wx3.w(3000L, c5371jx1);
                    if (objW == xu) {
                        return xu;
                    }
                    wifiP2pGroup = (WifiP2pGroup) objW;
                    if (wifiP2pGroup != null) {
                    }
                    return inetAddress;
                }
                c4282fs3 = c4282fs4;
                c8854wx4 = c8854wx3;
                c5371jx1.R = c8854wx4;
                c5371jx1.S = c4282fs3;
                c5371jx1.T = null;
                c5371jx1.U = jElapsedRealtime;
                c5371jx1.X = 3;
                if (R03.b(400L, c5371jx1) == xu) {
                    return xu;
                }
            }
        } else if (i2 == 1) {
            jElapsedRealtime = c5371jx1.U;
            C4282fs2 c4282fs5 = c5371jx1.S;
            C8854wx1 c8854wx5 = c5371jx1.R;
            Gg3.i(objW);
            c8854wx3 = c8854wx5;
            c4282fs4 = c4282fs5;
            wifiP2pInfo = (WifiP2pInfo) objW;
            if (wifiP2pInfo != null) {
                inetAddress = wifiP2pInfo.groupOwnerAddress;
            } else {
                inetAddress = null;
            }
            if (wifiP2pInfo != null && wifiP2pInfo.groupFormed && wifiP2pInfo.isGroupOwner && inetAddress != null) {
                c5371jx1.R = c8854wx3;
                c5371jx1.S = c4282fs4;
                c5371jx1.T = inetAddress;
                c5371jx1.U = jElapsedRealtime;
                c5371jx1.X = 2;
                objW = c8854wx3.w(3000L, c5371jx1);
                if (objW == xu) {
                    return xu;
                }
                wifiP2pGroup = (WifiP2pGroup) objW;
                if (wifiP2pGroup != null) {
                }
                return inetAddress;
            }
            c4282fs3 = c4282fs4;
            c8854wx4 = c8854wx3;
            c5371jx1.R = c8854wx4;
            c5371jx1.S = c4282fs3;
            c5371jx1.T = null;
            c5371jx1.U = jElapsedRealtime;
            c5371jx1.X = 3;
            if (R03.b(400L, c5371jx1) == xu) {
                return xu;
            }
        } else if (i2 == 2) {
            jElapsedRealtime = c5371jx1.U;
            inetAddress = c5371jx1.T;
            c4282fs4 = c5371jx1.S;
            c8854wx3 = c5371jx1.R;
            Gg3.i(objW);
            wifiP2pGroup = (WifiP2pGroup) objW;
            if (wifiP2pGroup != null || AbstractC2894ag3.b(wifiP2pGroup.getNetworkName(), c4282fs4.a)) {
                return inetAddress;
            }
            c4282fs3 = c4282fs4;
            c8854wx4 = c8854wx3;
            c5371jx1.R = c8854wx4;
            c5371jx1.S = c4282fs3;
            c5371jx1.T = null;
            c5371jx1.U = jElapsedRealtime;
            c5371jx1.X = 3;
            if (R03.b(400L, c5371jx1) == xu) {
                return xu;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jElapsedRealtime = c5371jx1.U;
            C4282fs2 c4282fs6 = c5371jx1.S;
            c8854wx4 = c5371jx1.R;
            Gg3.i(objW);
            c4282fs3 = c4282fs6;
        }
        c8854wx2 = c8854wx4;
        return SystemClock.elapsedRealtime() >= jElapsedRealtime ? null : null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum g(InterfaceC4174fU interfaceC4174fU) {
        C5639kx1 c5639kx1;
        C8854wx1 c8854wx1;
        if (interfaceC4174fU instanceof C5639kx1) {
            c5639kx1 = (C5639kx1) interfaceC4174fU;
            int i = c5639kx1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5639kx1.U = i - Integer.MIN_VALUE;
            } else {
                c5639kx1 = new C5639kx1(this, interfaceC4174fU);
            }
        } else {
            c5639kx1 = new C5639kx1(this, interfaceC4174fU);
        }
        Object objW = c5639kx1.S;
        XU xu = XU.O;
        int i2 = c5639kx1.U;
        if (i2 != 0) {
            if (i2 == 1) {
                c8854wx1 = c5639kx1.R;
                Gg3.i(objW);
            } else if (i2 == 2) {
                Gg3.i(objW);
                AbstractC9172y73.d("p2p stale_group_removed rc=" + ((Number) objW).intValue());
                c5639kx1.U = 3;
                if (R03.b(500L, c5639kx1) == xu) {
                    return xu;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objW);
            }
            return EnumC3231bx1.P;
        }
        Gg3.i(objW);
        c5639kx1.R = this;
        c5639kx1.U = 1;
        objW = w(3000L, c5639kx1);
        if (objW == xu) {
            return xu;
        }
        c8854wx1 = this;
        WifiP2pGroup wifiP2pGroup = (WifiP2pGroup) objW;
        if (wifiP2pGroup == null) {
            return EnumC3231bx1.O;
        }
        LQ1 lq1 = C4282fs2.e;
        String networkName = wifiP2pGroup.getNetworkName();
        if (networkName == null || !C4282fs2.f.e(networkName)) {
            return EnumC3231bx1.Q;
        }
        TP tp = TP.h0;
        c5639kx1.R = null;
        c5639kx1.U = 2;
        objW = c8854wx1.c(5000L, tp, c5639kx1);
        if (objW == xu) {
            return xu;
        }
        AbstractC9172y73.d("p2p stale_group_removed rc=" + ((Number) objW).intValue());
        c5639kx1.U = 3;
        if (R03.b(500L, c5639kx1) == xu) {
            return xu;
        }
        return EnumC3231bx1.P;
    }

    public final Object m(C4282fs2 c4282fs2, C2952au2 c2952au2) {
        Object nu1;
        try {
            nu1 = AbstractC1610Pm0.j().setNetworkName(c4282fs2.a).setPassphrase(c4282fs2.b).enablePersistentMode(false).setGroupOperatingBand(0).build();
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        WifiP2pConfig wifiP2pConfig = (WifiP2pConfig) nu1;
        if (wifiP2pConfig == null) {
            return new Integer(0);
        }
        this.S = c4282fs2.a;
        return c(10000L, new C6443nx1(wifiP2pConfig, 0), c2952au2);
    }

    public final Object w(long j, InterfaceC4174fU interfaceC4174fU) {
        WifiP2pManager.Channel channel;
        WifiP2pManager wifiP2pManager = this.P;
        if (wifiP2pManager == null || (channel = this.R) == null) {
            return null;
        }
        return AbstractC6885pb3.q(j, new C6979px1(wifiP2pManager, channel, null), interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0118  */
    /* JADX WARN: Code duplicated, block: B:36:0x011c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0123  */
    /* JADX WARN: Code duplicated, block: B:40:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x0155  */
    /* JADX WARN: Code duplicated, block: B:50:0x018c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0190  */
    /* JADX WARN: Code duplicated, block: B:54:0x0197  */
    /* JADX WARN: Code duplicated, block: B:57:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:76:0x021b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x0220  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:87:0x0258 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0259  */
    /* JADX WARN: Code duplicated, block: B:90:0x0264  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x02b9 -> B:101:0x02c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:89:0x025e -> B:48:0x0184). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object y(defpackage.C4282fs2 r33, defpackage.C1748Qu2 r34, defpackage.InterfaceC0139Bi0 r35, defpackage.InterfaceC4174fU r36) {
        /*
            Method dump skipped, instruction units count: 744
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8854wx1.y(fs2, Qu2, Bi0, fU):java.lang.Object");
    }
}
