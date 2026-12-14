package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.SystemClock;
import java.io.File;
import java.io.Serializable;
import java.net.Inet4Address;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.SocketFactory;

/* JADX INFO: renamed from: Ie2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0853Ie2 {
    public static final C7057qE0 I = new C7057qE0(12);
    public static final LQ1 J = new LQ1("[^\\p{L}\\p{M}\\p{N}]+");
    public static volatile C0853Ie2 K;
    public final ZN1 A;
    public final C0772Hk1 B;
    public volatile long C;
    public volatile Map D;
    public volatile C2020Tk2 E;
    public volatile SD0 F;
    public volatile String G;
    public volatile InterfaceC0139Bi0 H;
    public final Context a;
    public final MH1 b;
    public final C9633zr0 c;
    public final C3639dU d;
    public final C2544Yl2 e;
    public final ZN1 f;
    public final C2544Yl2 g;
    public final ZN1 h;
    public final C2544Yl2 i;
    public final ZN1 j;
    public C4253fl1 k;
    public volatile ConcurrentHashMap.KeySetView l;
    public final Object m;
    public final ConcurrentHashMap n;
    public final ConcurrentHashMap o;
    public final ConcurrentHashMap p;
    public final ConcurrentHashMap.KeySetView q;
    public final ConcurrentHashMap r;
    public final ConcurrentHashMap s;
    public final ConcurrentHashMap t;
    public final ConcurrentHashMap u;
    public final ConcurrentHashMap v;
    public final ConcurrentHashMap w;
    public volatile long x;
    public final ConcurrentHashMap y;
    public final C2544Yl2 z;

    public C0853Ie2(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        C7324rE0 c7324rE0 = MH1.j;
        MH1 mh1 = MH1.k;
        if (mh1 == null) {
            synchronized (c7324rE0) {
                mh1 = MH1.k;
                if (mh1 == null) {
                    mh1 = new MH1(applicationContext.getApplicationContext(), 2);
                    MH1.k = mh1;
                }
            }
        }
        this.b = mh1;
        this.c = new C9633zr0();
        this.d = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
        C2544Yl2 c2544Yl2A = U63.a(Boolean.FALSE);
        this.e = c2544Yl2A;
        this.f = new ZN1(c2544Yl2A);
        Q50 q50 = Q50.O;
        C2544Yl2 c2544Yl2A2 = U63.a(q50);
        this.g = c2544Yl2A2;
        this.h = new ZN1(c2544Yl2A2);
        C2544Yl2 c2544Yl2A3 = U63.a(q50);
        this.i = c2544Yl2A3;
        this.j = new ZN1(c2544Yl2A3);
        this.m = new Object();
        this.n = new ConcurrentHashMap();
        this.o = new ConcurrentHashMap();
        this.p = new ConcurrentHashMap();
        this.q = ConcurrentHashMap.newKeySet();
        this.r = new ConcurrentHashMap();
        this.s = new ConcurrentHashMap();
        this.t = new ConcurrentHashMap();
        this.u = new ConcurrentHashMap();
        this.v = new ConcurrentHashMap();
        this.w = new ConcurrentHashMap();
        this.y = new ConcurrentHashMap();
        R50 r50 = R50.O;
        C2544Yl2 c2544Yl2A4 = U63.a(r50);
        this.z = c2544Yl2A4;
        this.A = new ZN1(c2544Yl2A4);
        this.B = AbstractC9162y53.a();
        this.D = r50;
        this.G = "";
        I();
        try {
            Object systemService = applicationContext.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null) {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), new C8747wZ(this, 6));
            }
        } catch (Exception e) {
            e.getMessage();
        }
        this.c.b = new C7304r91(this, 1);
        t().b = new C5554kd2(this, 0);
        t().c = new C5822ld2(this, 0);
        u().r = new C7304r91(this, 2);
        u().s = new C5554kd2(this, 1);
        u().t = new C5554kd2(this, 2);
        u().u = new C5822ld2(this, 1);
    }

    public static void N(C0853Ie2 c0853Ie2) {
        if (((Boolean) c0853Ie2.e.getValue()).booleanValue()) {
            return;
        }
        C2544Yl2 c2544Yl2 = c0853Ie2.e;
        Boolean bool = Boolean.TRUE;
        c2544Yl2.getClass();
        c2544Yl2.j(null, bool);
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        c0853Ie2.l = keySetViewNewKeySet;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C4253fl1 c4253fl1 = new C4253fl1(c0853Ie2.a);
        c0853Ie2.k = c4253fl1;
        c4253fl1.e(new C5822ld2(c0853Ie2, 2), new LI0(c0853Ie2, keySetViewNewKeySet, jElapsedRealtime, 1));
        AbstractC5030if3.f(c0853Ie2.d, null, 0, new C9578ze2(c0853Ie2, keySetViewNewKeySet, null), 3);
        AbstractC5030if3.f(c0853Ie2.d, null, 0, new C0021Ae2(7000L, null, c0853Ie2), 3);
    }

    public static Set Q(String str) {
        List listH = J.h(0, str.toLowerCase(Locale.ROOT));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 1) {
                arrayList.add(obj);
            }
        }
        return AbstractC6552oM.t0(arrayList);
    }

    public static C5911ly1 R(String str) {
        Integer numJ;
        int iP = AbstractC5868ln2.P(str, '#', 0, 6);
        if (iP > 0 && (numJ = AbstractC7743sn2.j(10, str.substring(iP + 1))) != null) {
            return new C5911ly1(str.substring(0, iP), numJ);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public static final Object b(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, int i, String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C1680Qd2 c1680Qd2;
        C0121Bd2 c0121Bd2;
        Object objX;
        C5286jd2 c5286jd3;
        C0853Ie2 c0853Ie3;
        int i2;
        String str2;
        InterfaceC4539gq interfaceC4539gq;
        InterfaceC0329Dd2 c0121Bd3;
        c0853Ie2.getClass();
        if (interfaceC4174fU instanceof C1680Qd2) {
            c1680Qd2 = (C1680Qd2) interfaceC4174fU;
            int i3 = c1680Qd2.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1680Qd2.X = i3 - Integer.MIN_VALUE;
            } else {
                c1680Qd2 = new C1680Qd2(c0853Ie2, interfaceC4174fU);
            }
        } else {
            c1680Qd2 = new C1680Qd2(c0853Ie2, interfaceC4174fU);
        }
        C1680Qd2 c1680Qd3 = c1680Qd2;
        Object objG = c1680Qd3.V;
        XU xu = XU.O;
        int i4 = c1680Qd3.X;
        if (i4 == 0) {
            Gg3.i(objG);
            c0853Ie2.z(c5286jd2.a, c5286jd2.h, true);
            c0853Ie2.G();
            c0121Bd2 = new C0121Bd2(c5286jd2.b(), EnumC1161Ld2.X, null);
            C5286jd2 c5286jd2E = c0853Ie2.b.e(c5286jd2.a);
            if (c5286jd2E != null) {
                c1680Qd3.R = c0853Ie2;
                c1680Qd3.S = str;
                c1680Qd3.T = c0121Bd2;
                c1680Qd3.U = i;
                c1680Qd3.X = 1;
                objX = c0853Ie2.x(c5286jd2E, c1680Qd3);
                if (objX == xu) {
                    return xu;
                }
            }
            return c0121Bd2;
        }
        if (i4 == 1) {
            i = c1680Qd3.U;
            C0121Bd2 c0121Bd4 = (C0121Bd2) c1680Qd3.T;
            str = c1680Qd3.S;
            C0853Ie2 c0853Ie4 = c1680Qd3.R;
            Gg3.i(objG);
            c0121Bd2 = c0121Bd4;
            c0853Ie2 = c0853Ie4;
            objX = objG;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = c1680Qd3.U;
            c5286jd3 = (C5286jd2) c1680Qd3.T;
            str2 = c1680Qd3.S;
            c0853Ie3 = c1680Qd3.R;
            Gg3.i(objG);
        }
        interfaceC4539gq = (InterfaceC4539gq) objG;
        if (interfaceC4539gq instanceof C4271fq) {
            c0121Bd3 = c0853Ie3.l(c5286jd3, i2, str2, ((C4271fq) interfaceC4539gq).a);
        } else {
            if (interfaceC4539gq instanceof C4003eq) {
                throw new C6288nN();
            }
            c0121Bd3 = new C0121Bd2(c5286jd3.b(), EnumC1161Ld2.Q, null);
        }
        return c0121Bd3;
        c5286jd3 = (C5286jd2) objX;
        if (c5286jd3 != null) {
            c0853Ie2.getClass();
            String strO = o(c5286jd3);
            if (strO != null) {
                C0378Dq c0378DqT = c0853Ie2.t();
                c1680Qd3.R = c0853Ie2;
                c1680Qd3.S = str;
                c1680Qd3.T = c5286jd3;
                c1680Qd3.U = i;
                c1680Qd3.X = 2;
                objG = c0378DqT.g(strO, c5286jd3.h, i, str, c1680Qd3);
                if (objG == xu) {
                    return xu;
                }
                String str3 = str;
                c0853Ie3 = c0853Ie2;
                i2 = i;
                str2 = str3;
                interfaceC4539gq = (InterfaceC4539gq) objG;
                if (interfaceC4539gq instanceof C4271fq) {
                    c0121Bd3 = c0853Ie3.l(c5286jd3, i2, str2, ((C4271fq) interfaceC4539gq).a);
                } else {
                    if (interfaceC4539gq instanceof C4003eq) {
                        throw new C6288nN();
                    }
                    c0121Bd3 = new C0121Bd2(c5286jd3.b(), EnumC1161Ld2.Q, null);
                }
                return c0121Bd3;
            }
        }
        return c0121Bd2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object c(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) {
        C2096Ud2 c2096Ud2;
        long jCurrentTimeMillis;
        String str;
        String lowerCase;
        ConcurrentHashMap concurrentHashMap;
        Long l;
        long jElapsedRealtime;
        C0853Ie2 c0853Ie3 = c0853Ie2;
        C5286jd2 c5286jd3 = c5286jd2;
        c0853Ie2.getClass();
        if (interfaceC4174fU instanceof C2096Ud2) {
            c2096Ud2 = (C2096Ud2) interfaceC4174fU;
            int i = c2096Ud2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2096Ud2.W = i - Integer.MIN_VALUE;
            } else {
                c2096Ud2 = new C2096Ud2(c0853Ie3, interfaceC4174fU);
            }
        } else {
            c2096Ud2 = new C2096Ud2(c0853Ie3, interfaceC4174fU);
        }
        Object objH = c2096Ud2.U;
        XU xu = XU.O;
        int i2 = c2096Ud2.W;
        UG2 ug2 = UG2.a;
        boolean z = true;
        if (i2 == 0) {
            Gg3.i(objH);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (c5286jd2.d() != 4) {
                Boolean bool = c5286jd3.n;
                if (bool == null) {
                    Locale locale = Locale.ROOT;
                    str = c5286jd3.a;
                    lowerCase = str.toLowerCase(locale);
                    concurrentHashMap = c0853Ie3.w;
                    l = (Long) concurrentHashMap.get(lowerCase);
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if ((l != null || jElapsedRealtime - l.longValue() >= 600000) && c0853Ie2.w()) {
                        concurrentHashMap.put(lowerCase, new Long(jElapsedRealtime));
                        C1526Or0 c1526Or0U = c0853Ie2.u();
                        c2096Ud2.R = c0853Ie3;
                        c2096Ud2.S = c5286jd3;
                        c2096Ud2.T = jCurrentTimeMillis;
                        c2096Ud2.W = 1;
                        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0695Gr0(str, c1526Or0U, null), c2096Ud2);
                        if (objH == xu) {
                            return xu;
                        }
                    }
                } else {
                    boolean zBooleanValue = bool.booleanValue();
                    long j = c5286jd3.o;
                    if (!zBooleanValue ? jCurrentTimeMillis - j >= 21600000 : jCurrentTimeMillis - j >= 604800000) {
                        Locale locale2 = Locale.ROOT;
                        str = c5286jd3.a;
                        lowerCase = str.toLowerCase(locale2);
                        concurrentHashMap = c0853Ie3.w;
                        l = (Long) concurrentHashMap.get(lowerCase);
                        jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (l != null) {
                            concurrentHashMap.put(lowerCase, new Long(jElapsedRealtime));
                            C1526Or0 c1526Or0U2 = c0853Ie2.u();
                            c2096Ud2.R = c0853Ie3;
                            c2096Ud2.S = c5286jd3;
                            c2096Ud2.T = jCurrentTimeMillis;
                            c2096Ud2.W = 1;
                            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0695Gr0(str, c1526Or0U2, null), c2096Ud2);
                            if (objH == xu) {
                                return xu;
                            }
                        } else {
                            concurrentHashMap.put(lowerCase, new Long(jElapsedRealtime));
                            C1526Or0 c1526Or0U3 = c0853Ie2.u();
                            c2096Ud2.R = c0853Ie3;
                            c2096Ud2.S = c5286jd3;
                            c2096Ud2.T = jCurrentTimeMillis;
                            c2096Ud2.W = 1;
                            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0695Gr0(str, c1526Or0U3, null), c2096Ud2);
                            if (objH == xu) {
                                return xu;
                            }
                        }
                    }
                }
            }
            return ug2;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long j2 = c2096Ud2.T;
        C5286jd2 c5286jd4 = c2096Ud2.S;
        C0853Ie2 c0853Ie4 = c2096Ud2.R;
        Gg3.i(objH);
        jCurrentTimeMillis = j2;
        c0853Ie3 = c0853Ie4;
        c5286jd3 = c5286jd4;
        InterfaceC0287Ct0 interfaceC0287Ct0 = (InterfaceC0287Ct0) objH;
        if (AbstractC2894ag3.b(interfaceC0287Ct0, C0183Bt0.a)) {
            c0853Ie3.b.g(new C2200Vd2(jCurrentTimeMillis, z), c5286jd3.a);
            if (!Boolean.valueOf(z).equals(c5286jd3.n)) {
                c0853Ie3.I();
            }
        } else if (AbstractC2894ag3.b(interfaceC0287Ct0, C9641zt0.a)) {
            z = false;
            c0853Ie3.b.g(new C2200Vd2(jCurrentTimeMillis, z), c5286jd3.a);
            if (!Boolean.valueOf(z).equals(c5286jd3.n)) {
                c0853Ie3.I();
            }
        } else if (!AbstractC2894ag3.b(interfaceC0287Ct0, C0079At0.a)) {
            throw new C6288nN();
        }
        return ug2;
    }

    public static final InterfaceC9305yd2 d(C0853Ie2 c0853Ie2, InterfaceC1846Rt0 interfaceC1846Rt0) {
        c0853Ie2.getClass();
        boolean z = interfaceC1846Rt0 instanceof C1430Nt0;
        C7429rd2 c7429rd2 = C7429rd2.a;
        if (z) {
            return c7429rd2;
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C1638Pt0.a)) {
            return C8501vd2.a;
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C1326Mt0.a)) {
            return C6626od2.a;
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C1742Qt0.a)) {
            return C9037xd2.a;
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C1015Jt0.a)) {
            return C6894pd2.a;
        }
        if (interfaceC1846Rt0 instanceof C1119Kt0) {
            return new C7162qd2(((C1119Kt0) interfaceC1846Rt0).a);
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C1222Lt0.a)) {
            return c7429rd2;
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C0911It0.a)) {
            return C6090md2.a;
        }
        if (AbstractC2894ag3.b(interfaceC1846Rt0, C1534Ot0.a)) {
            return C8233ud2.a;
        }
        throw new C6288nN();
    }

    public static final C0121Bd2 e(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2) {
        C0121Bd2 c0121Bd2;
        c0853Ie2.getClass();
        int iC = AbstractC0094Ax.C(c5286jd2.d());
        if (iC == 0) {
            return null;
        }
        if (iC == 1) {
            c0121Bd2 = new C0121Bd2(c5286jd2.b(), c5286jd2.k ? EnumC1161Ld2.X : EnumC1161Ld2.W, null);
        } else {
            if (iC != 2) {
                if (iC == 3) {
                    return null;
                }
                throw new C6288nN();
            }
            c0121Bd2 = new C0121Bd2(c5286jd2.b(), EnumC1161Ld2.Y, null);
        }
        return c0121Bd2;
    }

    public static final C0121Bd2 f(C0853Ie2 c0853Ie2, C5286jd2 c5286jd2) {
        c0853Ie2.getClass();
        c0853Ie2.z(c5286jd2.a, c5286jd2.h, false);
        c0853Ie2.G();
        return new C0121Bd2(c5286jd2.b(), EnumC1161Ld2.W, null);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x012b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:0x013b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0165  */
    /* JADX WARN: Code duplicated, block: B:69:0x0173  */
    /* JADX WARN: Code duplicated, block: B:71:0x017d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0189  */
    /* JADX WARN: Code duplicated, block: B:76:0x0199 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x019b  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ec, code lost:
    
        if (r2 != null) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object g(defpackage.C0853Ie2 r17, defpackage.C5286jd2 r18, boolean r19, defpackage.InterfaceC4174fU r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0853Ie2.g(Ie2, jd2, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(C0853Ie2 c0853Ie2, String str, int i, InterfaceC4174fU interfaceC4174fU) {
        C9310ye2 c9310ye2;
        if (interfaceC4174fU instanceof C9310ye2) {
            c9310ye2 = (C9310ye2) interfaceC4174fU;
            int i2 = c9310ye2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9310ye2.W = i2 - Integer.MIN_VALUE;
            } else {
                c9310ye2 = new C9310ye2(c0853Ie2, interfaceC4174fU);
            }
        } else {
            c9310ye2 = new C9310ye2(c0853Ie2, interfaceC4174fU);
        }
        Object objH = c9310ye2.U;
        XU xu = XU.O;
        int i3 = c9310ye2.W;
        UG2 ug2 = UG2.a;
        if (i3 != 0) {
            if (i3 == 1) {
                i = c9310ye2.T;
                str = c9310ye2.S;
                c0853Ie2 = c9310ye2.R;
                Gg3.i(objH);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
            return ug2;
        }
        Gg3.i(objH);
        c9310ye2.R = c0853Ie2;
        c9310ye2.S = str;
        c9310ye2.T = i;
        c9310ye2.W = 1;
        C0432Ed1 c0432Ed1 = C9633zr0.d;
        C9633zr0 c9633zr0 = c0853Ie2.c;
        c9633zr0.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8561vr0(c9633zr0, str, "", null), c9310ye2);
        if (objH == xu) {
            return xu;
        }
        C1630Pr0 c1630Pr0 = (C1630Pr0) objH;
        if (c1630Pr0 != null) {
            c9310ye2.R = null;
            c9310ye2.S = null;
            c9310ye2.W = 2;
            if (c0853Ie2.s(str, i, c1630Pr0, c9310ye2) == xu) {
                return xu;
            }
        }
        return ug2;
    }

    public static final C7697sd2 i(C0853Ie2 c0853Ie2, C4045f00 c4045f00, String str, boolean z) {
        String str2;
        String str3;
        C2544Yl2 c2544Yl2;
        Object value;
        ArrayList arrayList;
        String str4;
        String str5;
        String str6;
        String str7;
        List list;
        c0853Ie2.getClass();
        C1630Pr0 c1630Pr0 = c4045f00.a;
        String str8 = c1630Pr0.a;
        MH1 mh1 = c0853Ie2.b;
        C5286jd2 c5286jd2E = mh1.e(str8);
        List list2 = c1630Pr0.e;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list2, 10));
        Iterator it = list2.iterator();
        while (true) {
            Object obj = null;
            c5020id2 = null;
            C5020id2 c5020id2 = null;
            if (!it.hasNext()) {
                break;
            }
            C2458Xq0 c2458Xq0 = (C2458Xq0) it.next();
            if (c5286jd2E != null && (list = c5286jd2E.m) != null) {
                for (Object obj2 : list) {
                    if (((C5020id2) obj2).b == c2458Xq0.a) {
                        obj = obj2;
                        break;
                    }
                }
                c5020id2 = (C5020id2) obj;
            }
            int i = c2458Xq0.a;
            String str9 = (c5020id2 == null || (str7 = c5020id2.d) == null) ? "" : str7;
            String str10 = (c5020id2 == null || (str6 = c5020id2.e) == null) ? "" : str6;
            String str11 = c2458Xq0.e;
            if (AbstractC8011tn2.o(str11) && (c5020id2 == null || (str11 = c5020id2.f) == null)) {
                str11 = "off";
            }
            arrayList2.add(new C5020id2(i, c1630Pr0.a, c2458Xq0.b, str9, str10, str11, c5020id2 != null ? c5020id2.g : false));
        }
        String str12 = (c5286jd2E == null || (str5 = c5286jd2E.c) == null) ? "" : str5;
        String str13 = (c5286jd2E == null || (str4 = c5286jd2E.d) == null) ? "" : str4;
        if (AbstractC8011tn2.o(str)) {
            str2 = c5286jd2E != null ? c5286jd2E.h : null;
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = str;
        }
        boolean z2 = ((AbstractC8011tn2.o(str) ^ true) || c5286jd2E == null) ? false : c5286jd2E.i;
        B01 b01 = B01.a;
        String strA = B01.a(c1630Pr0.j);
        if (strA == null) {
            String str14 = c5286jd2E != null ? c5286jd2E.l : null;
            str3 = str14 == null ? "" : str14;
        } else {
            str3 = strA;
        }
        C5286jd2 c5286jd2 = new C5286jd2(c1630Pr0.a, c1630Pr0.b, str12, str13, c4045f00.b, c1630Pr0.c, c1630Pr0.d, str2, z2, c1630Pr0.g, z, str3, arrayList2, 24576);
        mh1.k(c5286jd2);
        String str15 = c1630Pr0.a;
        c0853Ie2.E(str15, true);
        c0853Ie2.I();
        c0853Ie2.u().i();
        do {
            c2544Yl2 = c0853Ie2.g;
            value = c2544Yl2.getValue();
            List<C4045f00> list3 = (List) value;
            arrayList = new ArrayList(AbstractC7088qM.r(list3, 10));
            for (C4045f00 c4045f00A : list3) {
                if (AbstractC8011tn2.n(c4045f00A.a.a, str15)) {
                    c4045f00A = C4045f00.a(c4045f00A, true);
                }
                arrayList.add(c4045f00A);
            }
        } while (!c2544Yl2.h(value, arrayList));
        return new C7697sd2(c5286jd2, c5286jd2E == null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0180  */
    /* JADX WARN: Code duplicated, block: B:101:0x0181  */
    /* JADX WARN: Code duplicated, block: B:105:0x0191 A[Catch: all -> 0x003e, LOOP:0: B:103:0x018b->B:105:0x0191, LOOP_END, TryCatch #2 {all -> 0x003e, blocks: (B:14:0x0039, B:98:0x0174, B:102:0x0182, B:103:0x018b, B:105:0x0191, B:106:0x01b0, B:107:0x01b8, B:109:0x01be, B:111:0x01d8, B:112:0x01e4, B:21:0x004d, B:94:0x015d), top: B:122:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01be A[Catch: all -> 0x003e, TryCatch #2 {all -> 0x003e, blocks: (B:14:0x0039, B:98:0x0174, B:102:0x0182, B:103:0x018b, B:105:0x0191, B:106:0x01b0, B:107:0x01b8, B:109:0x01be, B:111:0x01d8, B:112:0x01e4, B:21:0x004d, B:94:0x015d), top: B:122:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0171  */
    /* JADX WARN: Code duplicated, block: B:97:0x0173  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [Ie2] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [Ie2] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [Ie2] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [Ie2] */
    /* JADX WARN: Type inference failed for: r4v6 */
    public static final Serializable j(long j, InterfaceC4174fU interfaceC4174fU, C0853Ie2 c0853Ie2) throws Throwable {
        C0333De2 c0333De2;
        long j2;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        ?? r1;
        Object nu1;
        String hostAddress;
        Integer numF;
        ?? r4;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        List<LinkAddress> linkAddresses;
        Object next;
        Object obj;
        ?? r2;
        Object obj2;
        ?? r5;
        int iF;
        LinkedHashMap linkedHashMap;
        String str;
        C5911ly1 c5911ly1;
        ?? r3 = c0853Ie2;
        c0853Ie2.getClass();
        if (interfaceC4174fU instanceof C0333De2) {
            c0333De2 = (C0333De2) interfaceC4174fU;
            int i = c0333De2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0333De2.W = i - Integer.MIN_VALUE;
            } else {
                c0333De2 = new C0333De2(r3, interfaceC4174fU);
            }
        } else {
            c0333De2 = new C0333De2(r3, interfaceC4174fU);
        }
        Object objH = c0333De2.U;
        XU xu = XU.O;
        int i2 = c0333De2.W;
        int i3 = 16;
        try {
            try {
                if (i2 == 0) {
                    Gg3.i(objH);
                    C0772Hk1 c0772Hk1 = r3.B;
                    c0333De2.R = r3;
                    c0333De2.S = c0772Hk1;
                    j2 = j;
                    c0333De2.T = j2;
                    c0333De2.W = 1;
                    obj2 = xu;
                    if (c0772Hk1.d(c0333De2, null) != xu) {
                        interfaceC0460Ek1 = c0772Hk1;
                        r1 = r3;
                    }
                    return (Serializable) obj2;
                }
                if (i2 == 1) {
                    j2 = c0333De2.T;
                    InterfaceC0460Ek1 interfaceC0460Ek3 = c0333De2.S;
                    C0853Ie2 c0853Ie3 = c0333De2.R;
                    Gg3.i(objH);
                    interfaceC0460Ek1 = interfaceC0460Ek3;
                    r1 = c0853Ie3;
                } else {
                    if (i2 == 2) {
                        InterfaceC0460Ek1 interfaceC0460Ek4 = c0333De2.S;
                        C0853Ie2 c0853Ie4 = c0333De2.R;
                        Gg3.i(objH);
                        interfaceC0460Ek2 = interfaceC0460Ek4;
                        r4 = c0853Ie4;
                        C0541Fe2 c0541Fe2 = new C0541Fe2((List) objH, r4, null);
                        c0333De2.R = r4;
                        c0333De2.S = interfaceC0460Ek2;
                        c0333De2.W = 3;
                        objH = AbstractC8746wY2.h(c0541Fe2, c0333De2);
                        if (objH == xu) {
                            obj2 = xu;
                        } else {
                            r2 = r4;
                            r3 = interfaceC0460Ek2;
                        }
                        return (Serializable) obj2;
                    }
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0460Ek1 interfaceC0460Ek5 = c0333De2.S;
                    C0853Ie2 c0853Ie5 = c0333De2.R;
                    Gg3.i(objH);
                    r3 = interfaceC0460Ek5;
                    r2 = c0853Ie5;
                }
                List<C5911ly1> list = (List) objH;
                iF = PU0.f(AbstractC7088qM.r(list, 10));
                if (iF < 16) {
                    i3 = iF;
                }
                linkedHashMap = new LinkedHashMap(i3);
                for (C5911ly1 c5911ly2 : list) {
                    String str2 = (String) c5911ly2.O;
                    C1630Pr0 c1630Pr0 = (C1630Pr0) c5911ly2.P;
                    linkedHashMap.put(c1630Pr0.a.toLowerCase(Locale.ROOT), new C5911ly1(str2, c1630Pr0));
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    str = (String) entry.getKey();
                    c5911ly1 = (C5911ly1) entry.getValue();
                    if (r2.b.e(str) != null) {
                        r2.a(str, (String) c5911ly1.O, (C1630Pr0) c5911ly1.P);
                    }
                }
                r2.D = linkedHashMap;
                r2.C = SystemClock.elapsedRealtime();
                r5 = r3;
                obj = linkedHashMap;
                ((C0772Hk1) r5).f(null);
                obj2 = obj;
                return (Serializable) obj2;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (r1.C == 0 || jElapsedRealtime - r1.C >= j2) {
                    Network networkT = r1.T(true);
                    R50 r50 = R50.O;
                    if (networkT != null) {
                        Object systemService = r1.a.getSystemService("connectivity");
                        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
                        if (connectivityManager != null) {
                            try {
                                LinkProperties linkProperties = connectivityManager.getLinkProperties(networkT);
                                if (linkProperties == null || (linkAddresses = linkProperties.getLinkAddresses()) == null) {
                                    nu1 = null;
                                } else {
                                    Iterator it = linkAddresses.iterator();
                                    do {
                                        if (!it.hasNext()) {
                                            next = null;
                                            break;
                                        }
                                        next = it.next();
                                    } while (!(((LinkAddress) next).getAddress() instanceof Inet4Address));
                                    nu1 = (LinkAddress) next;
                                }
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            LinkAddress linkAddress = (LinkAddress) nu1;
                            if (linkAddress != null && (hostAddress = linkAddress.getAddress().getHostAddress()) != null && (numF = Ig3.f(hostAddress)) != null) {
                                int iIntValue = numF.intValue();
                                int i4 = (iIntValue >>> 24) & 255;
                                int i5 = (iIntValue >>> 16) & 255;
                                if (i4 == 10 || ((i4 == 172 && 16 <= i5 && i5 < 32) || (i4 == 192 && i5 == 168))) {
                                    List listC = Ig3.c(linkAddress.getPrefixLength(), hostAddress);
                                    Network networkT2 = r1.T(false);
                                    SocketFactory socketFactory = networkT2 != null ? networkT2.getSocketFactory() : null;
                                    c0333De2.R = r1;
                                    c0333De2.S = interfaceC0460Ek1;
                                    c0333De2.W = 2;
                                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new KH0(48, listC, 80, 400, socketFactory, null), c0333De2);
                                    obj2 = xu;
                                    if (objH != xu) {
                                        InterfaceC0460Ek1 interfaceC0460Ek6 = interfaceC0460Ek1;
                                        r4 = r1;
                                        interfaceC0460Ek2 = interfaceC0460Ek6;
                                        C0541Fe2 c0541Fe3 = new C0541Fe2((List) objH, r4, null);
                                        c0333De2.R = r4;
                                        c0333De2.S = interfaceC0460Ek2;
                                        c0333De2.W = 3;
                                        objH = AbstractC8746wY2.h(c0541Fe3, c0333De2);
                                        if (objH == xu) {
                                            obj2 = xu;
                                        } else {
                                            r2 = r4;
                                            r3 = interfaceC0460Ek2;
                                            List<C5911ly1> list2 = (List) objH;
                                            iF = PU0.f(AbstractC7088qM.r(list2, 10));
                                            if (iF < 16) {
                                                i3 = iF;
                                            }
                                            linkedHashMap = new LinkedHashMap(i3);
                                            while (r0.hasNext()) {
                                                String str3 = (String) c5911ly2.O;
                                                C1630Pr0 c1630Pr1 = (C1630Pr0) c5911ly2.P;
                                                linkedHashMap.put(c1630Pr1.a.toLowerCase(Locale.ROOT), new C5911ly1(str3, c1630Pr1));
                                            }
                                            while (r0.hasNext()) {
                                                str = (String) entry.getKey();
                                                c5911ly1 = (C5911ly1) entry.getValue();
                                                if (r2.b.e(str) != null) {
                                                    r2.a(str, (String) c5911ly1.O, (C1630Pr0) c5911ly1.P);
                                                }
                                            }
                                            r2.D = linkedHashMap;
                                            r2.C = SystemClock.elapsedRealtime();
                                            r5 = r3;
                                            obj = linkedHashMap;
                                        }
                                    }
                                }
                                return (Serializable) obj2;
                            }
                        }
                    }
                    obj = r50;
                    r5 = interfaceC0460Ek1;
                } else {
                    obj = r1.D;
                    r5 = interfaceC0460Ek1;
                }
                ((C0772Hk1) r5).f(null);
                obj2 = obj;
                return (Serializable) obj2;
            } catch (Throwable th2) {
                th = th2;
                r3 = interfaceC0460Ek1;
                ((C0772Hk1) r3).f(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static String n(C5286jd2 c5286jd2) {
        String upperCase;
        B01 b01 = B01.a;
        String strA = B01.a(c5286jd2.l);
        if (strA != null) {
            return strA;
        }
        String string = AbstractC5868ln2.s0(c5286jd2.a).toString();
        if (B01.n.e(string)) {
            List listD0 = AbstractC5868ln2.d0(string, new char[]{':'}, 0, 6);
            String str = (String) listD0.get(5);
            Qg3.g(16);
            int i = (Integer.parseInt(str, 16) + 2) & 255;
            List listL0 = AbstractC6552oM.l0(listD0, 5);
            Locale locale = Locale.ROOT;
            upperCase = AbstractC6552oM.Q(AbstractC6552oM.d0(String.format(locale, "%02X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1)), listL0), ":", null, null, null, 62).toUpperCase(locale);
        } else {
            upperCase = null;
        }
        return upperCase;
    }

    public static String o(C5286jd2 c5286jd2) {
        if (c5286jd2.c()) {
            return n(c5286jd2);
        }
        return null;
    }

    public final String A(String str) {
        List list;
        Object next;
        String str2;
        C5911ly1 c5911ly1R = R(str);
        if (c5911ly1R == null) {
            return str;
        }
        String str3 = (String) c5911ly1R.O;
        int iIntValue = ((Number) c5911ly1R.P).intValue();
        C5286jd2 c5286jd2E = this.b.e(str3);
        if (c5286jd2E == null || (list = c5286jd2E.m) == null) {
            return str;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((C5020id2) next).b != iIntValue);
        C5020id2 c5020id2 = (C5020id2) next;
        if (c5020id2 == null || (str2 = c5020id2.d) == null) {
            return str;
        }
        String str4 = AbstractC8011tn2.o(str2) ? null : str2;
        return str4 == null ? str : str4;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x009f  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4489ge2 c4489ge2;
        C0853Ie2 c0853Ie2;
        String str2;
        C5286jd2 c5286jd2;
        String str3;
        C0853Ie2 c0853Ie3;
        InterfaceC6686or0 interfaceC6686or0;
        if (interfaceC4174fU instanceof C4489ge2) {
            c4489ge2 = (C4489ge2) interfaceC4174fU;
            int i = c4489ge2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4489ge2.W = i - Integer.MIN_VALUE;
            } else {
                c4489ge2 = new C4489ge2(this, interfaceC4174fU);
            }
        } else {
            c4489ge2 = new C4489ge2(this, interfaceC4174fU);
        }
        Object objH = c4489ge2.U;
        XU xu = XU.O;
        int i2 = c4489ge2.W;
        C6150mr0 c6150mr0 = C6150mr0.a;
        if (i2 != 0) {
            if (i2 == 1) {
                c5286jd2 = c4489ge2.T;
                str2 = c4489ge2.S;
                c0853Ie2 = c4489ge2.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5286jd2 = c4489ge2.T;
                str3 = c4489ge2.S;
                c0853Ie3 = c4489ge2.R;
                Gg3.i(objH);
            }
            interfaceC6686or0 = (InterfaceC6686or0) objH;
            if (interfaceC6686or0 == null) {
                c0853Ie2 = c0853Ie3;
                str2 = str3;
                str3 = str2;
                interfaceC6686or0 = c6150mr0;
                c0853Ie3 = c0853Ie2;
            }
            if (interfaceC6686or0 instanceof C6418nr0) {
                c0853Ie3.E(str3, true);
                Map map = ((C6418nr0) interfaceC6686or0).a;
                c0853Ie3.k(str3, map);
                return map;
            }
            if (interfaceC6686or0.equals(C5882lr0.a)) {
                c0853Ie3.z(str3, c5286jd2.h, false);
                return null;
            }
            if (interfaceC6686or0.equals(c6150mr0)) {
                throw new C6288nN();
            }
            if (!AbstractC8011tn2.o(c5286jd2.e)) {
                return null;
            }
            c0853Ie3.E(str3, false);
            c0853Ie3.G();
            return null;
        }
        Gg3.i(objH);
        C5286jd2 c5286jd2E = this.b.e(str);
        if (c5286jd2E == null || !F()) {
            return null;
        }
        int iD = c5286jd2E.d();
        if (iD != 1 && iD != 4) {
            return null;
        }
        c4489ge2.R = this;
        c4489ge2.S = str;
        c4489ge2.T = c5286jd2E;
        c4489ge2.W = 1;
        Object objM = M(c5286jd2E, c4489ge2);
        if (objM == xu) {
            return xu;
        }
        c0853Ie2 = this;
        str2 = str;
        c5286jd2 = c5286jd2E;
        objH = objM;
        String str4 = (String) objH;
        if (str4 != null) {
            C9633zr0 c9633zr0 = c0853Ie2.c;
            String str5 = c5286jd2.h;
            c4489ge2.R = c0853Ie2;
            c4489ge2.S = str2;
            c4489ge2.T = c5286jd2;
            c4489ge2.W = 2;
            c9633zr0.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C9365yr0(c9633zr0, str4, str5, null), c4489ge2);
            if (objH == xu) {
                return xu;
            }
            str3 = str2;
            c0853Ie3 = c0853Ie2;
            interfaceC6686or0 = (InterfaceC6686or0) objH;
            if (interfaceC6686or0 == null) {
                c0853Ie2 = c0853Ie3;
                str2 = str3;
                str3 = str2;
                interfaceC6686or0 = c6150mr0;
                c0853Ie3 = c0853Ie2;
            }
        } else {
            str3 = str2;
            interfaceC6686or0 = c6150mr0;
            c0853Ie3 = c0853Ie2;
        }
        if (interfaceC6686or0 instanceof C6418nr0) {
            c0853Ie3.E(str3, true);
            Map map2 = ((C6418nr0) interfaceC6686or0).a;
            c0853Ie3.k(str3, map2);
            return map2;
        }
        if (interfaceC6686or0.equals(C5882lr0.a)) {
            c0853Ie3.z(str3, c5286jd2.h, false);
            return null;
        }
        if (interfaceC6686or0.equals(c6150mr0)) {
            throw new C6288nN();
        }
        if (!AbstractC8011tn2.o(c5286jd2.e)) {
            return null;
        }
        c0853Ie3.E(str3, false);
        c0853Ie3.G();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(ArrayList arrayList, long j, InterfaceC4174fU interfaceC4174fU) {
        C4757he2 c4757he2;
        if (interfaceC4174fU instanceof C4757he2) {
            c4757he2 = (C4757he2) interfaceC4174fU;
            int i = c4757he2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4757he2.T = i - Integer.MIN_VALUE;
            } else {
                c4757he2 = new C4757he2(this, interfaceC4174fU);
            }
        } else {
            c4757he2 = new C4757he2(this, interfaceC4174fU);
        }
        Object objH = c4757he2.R;
        XU xu = XU.O;
        int i2 = c4757he2.T;
        if (i2 == 0) {
            Gg3.i(objH);
            if (arrayList.isEmpty() || !F()) {
                return R50.O;
            }
            C5559ke2 c5559ke2 = new C5559ke2(arrayList, j, this, null);
            c4757he2.T = 1;
            objH = AbstractC8746wY2.h(c5559ke2, c4757he2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objH);
        }
        ArrayList arrayList2 = new ArrayList();
        for (C5911ly1 c5911ly1 : (List) objH) {
            String str = (String) c5911ly1.O;
            Map map = (Map) c5911ly1.P;
            C5911ly1 c5911ly2 = map != null ? new C5911ly1(str, map) : null;
            if (c5911ly2 != null) {
                arrayList2.add(c5911ly2);
            }
        }
        return PU0.k(arrayList2);
    }

    public final void D(C5286jd2 c5286jd2, EnumC3468cq enumC3468cq, boolean z) {
        String lowerCase = c5286jd2.a.toLowerCase(Locale.ROOT);
        int iOrdinal = enumC3468cq.ordinal();
        String str = c5286jd2.h;
        String str2 = c5286jd2.a;
        switch (iOrdinal) {
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.s.put(lowerCase, Long.valueOf(jElapsedRealtime));
                if (z) {
                    this.t.put(lowerCase, Long.valueOf(jElapsedRealtime));
                }
                break;
            case 6:
                z(str2, str, false);
                break;
            case 7:
                z(str2, str, true);
                break;
        }
    }

    public final void E(String str, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = this.o;
        ConcurrentHashMap concurrentHashMap2 = this.n;
        if (z) {
            concurrentHashMap2.put(lowerCase, Long.valueOf(jElapsedRealtime));
            concurrentHashMap.remove(lowerCase);
        } else {
            concurrentHashMap2.remove(lowerCase);
            concurrentHashMap.put(lowerCase, Long.valueOf(jElapsedRealtime));
        }
    }

    public final boolean F() {
        return T(true) != null;
    }

    public final void G() {
        EnumC1057Kd2 enumC1057Kd2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Network networkT = T(true);
        boolean z = networkT != null;
        long networkHandle = networkT != null ? networkT.getNetworkHandle() : 0L;
        if (networkHandle != this.x) {
            this.x = networkHandle;
            this.n.clear();
            this.o.clear();
            this.C = 0L;
        }
        C2544Yl2 c2544Yl2 = this.z;
        List listB = this.b.b();
        int iF = PU0.f(AbstractC7088qM.r(listB, 10));
        if (iF < 16) {
            iF = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iF);
        Iterator it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                c2544Yl2.getClass();
                c2544Yl2.j(null, linkedHashMap);
                return;
            }
            C5286jd2 c5286jd2 = (C5286jd2) it.next();
            String lowerCase = c5286jd2.a.toLowerCase(Locale.ROOT);
            Long l = (Long) this.n.get(lowerCase);
            boolean z2 = z && l != null && jElapsedRealtime - l.longValue() < 180000;
            String strO = o(c5286jd2);
            boolean z3 = strO != null && t().d(strO);
            Boolean bool = c5286jd2.c() ? (Boolean) this.p.get(lowerCase) : null;
            if (z2) {
                enumC1057Kd2 = EnumC1057Kd2.O;
            } else if (z3) {
                enumC1057Kd2 = EnumC1057Kd2.P;
            } else if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
                enumC1057Kd2 = EnumC1057Kd2.Q;
            } else {
                enumC1057Kd2 = (AbstractC2894ag3.b(bool, Boolean.FALSE) || (z && this.o.containsKey(lowerCase))) ? EnumC1057Kd2.R : EnumC1057Kd2.S;
            }
            linkedHashMap.put(lowerCase, enumC1057Kd2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) {
        C6363ne2 c6363ne2;
        C0853Ie2 c0853Ie2;
        if (interfaceC4174fU instanceof C6363ne2) {
            c6363ne2 = (C6363ne2) interfaceC4174fU;
            int i = c6363ne2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6363ne2.V = i - Integer.MIN_VALUE;
            } else {
                c6363ne2 = new C6363ne2(this, interfaceC4174fU);
            }
        } else {
            c6363ne2 = new C6363ne2(this, interfaceC4174fU);
        }
        Object objH = c6363ne2.T;
        XU xu = XU.O;
        int i2 = c6363ne2.V;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(objH);
            if (!c5286jd2.c()) {
                return ug2;
            }
            ConcurrentHashMap concurrentHashMap = this.r;
            Locale locale = Locale.ROOT;
            String str = c5286jd2.a;
            concurrentHashMap.put(str.toLowerCase(locale), new Long(SystemClock.elapsedRealtime()));
            C1526Or0 c1526Or0U = u();
            c6363ne2.R = this;
            c6363ne2.S = c5286jd2;
            c6363ne2.V = 1;
            objH = c1526Or0U.h(str, c5286jd2.h, c6363ne2);
            if (objH == xu) {
                return xu;
            }
            c0853Ie2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5286jd2 = c6363ne2.S;
            c0853Ie2 = c6363ne2.R;
            Gg3.i(objH);
        }
        InterfaceC2574Yt0 interfaceC2574Yt0 = (InterfaceC2574Yt0) objH;
        if (interfaceC2574Yt0 instanceof C2470Xt0) {
            c0853Ie2.k(c5286jd2.a, ((C2470Xt0) interfaceC2574Yt0).a);
        } else if (AbstractC2894ag3.b(interfaceC2574Yt0, C2262Vt0.a)) {
            c0853Ie2.z(c5286jd2.a, c5286jd2.h, false);
        } else {
            AbstractC2894ag3.b(interfaceC2574Yt0, C2366Wt0.a);
        }
        return ug2;
    }

    public final void I() {
        synchronized (this.m) {
            C2544Yl2 c2544Yl2 = this.i;
            List listB = this.b.b();
            c2544Yl2.getClass();
            c2544Yl2.j(null, listB);
        }
        G();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7702se2 c7702se2;
        C0853Ie2 c0853Ie2;
        if (interfaceC4174fU instanceof C7702se2) {
            c7702se2 = (C7702se2) interfaceC4174fU;
            int i = c7702se2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7702se2.V = i - Integer.MIN_VALUE;
            } else {
                c7702se2 = new C7702se2(this, interfaceC4174fU);
            }
        } else {
            c7702se2 = new C7702se2(this, interfaceC4174fU);
        }
        Object objL = c7702se2.T;
        XU xu = XU.O;
        int i2 = c7702se2.V;
        if (i2 == 0) {
            Gg3.i(objL);
            String str = c5286jd2.a;
            c7702se2.R = this;
            c7702se2.S = c5286jd2;
            c7702se2.V = 1;
            objL = L(str, 6500L, c7702se2);
            if (objL == xu) {
                return xu;
            }
            c0853Ie2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5286jd2 = c7702se2.S;
            c0853Ie2 = c7702se2.R;
            Gg3.i(objL);
        }
        String str2 = (String) objL;
        if (str2 == null) {
            return null;
        }
        c0853Ie2.b.g(new C7419rb2(str2, 3), c5286jd2.a);
        c0853Ie2.E(c5286jd2.a, true);
        c0853Ie2.G();
        return str2;
    }

    public final boolean K(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = this.y;
        Long l = (Long) concurrentHashMap.get(str);
        if (l != null && jElapsedRealtime - l.longValue() < 60000) {
            return false;
        }
        concurrentHashMap.put(str, Long.valueOf(jElapsedRealtime));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L(String str, long j, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C7970te2 c7970te2;
        C2020Tk2 c2020Tk2F;
        C4253fl1 c4253fl1;
        if (interfaceC4174fU instanceof C7970te2) {
            c7970te2 = (C7970te2) interfaceC4174fU;
            int i = c7970te2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7970te2.V = i - Integer.MIN_VALUE;
            } else {
                c7970te2 = new C7970te2(this, interfaceC4174fU);
            }
        } else {
            c7970te2 = new C7970te2(this, interfaceC4174fU);
        }
        Object objQ = c7970te2.T;
        XU xu = XU.O;
        int i2 = c7970te2.V;
        if (i2 == 0) {
            Gg3.i(objQ);
            C4682hN c4682hNA = Th3.a();
            C4253fl1 c4253fl2 = new C4253fl1(this.a);
            c4253fl2.e(new C0317Da2(this, str, c4682hNA, 4), new C4956iO1(c4682hNA, 14));
            c2020Tk2F = AbstractC5030if3.f(this.d, null, 0, new C8774we2(str, c4682hNA, this, null), 3);
            try {
                C8506ve2 c8506ve2 = new C8506ve2(c4682hNA, null);
                c7970te2.R = c4253fl2;
                c7970te2.S = c2020Tk2F;
                c7970te2.V = 1;
                objQ = AbstractC6885pb3.q(j, c8506ve2, c7970te2);
                if (objQ == xu) {
                    return xu;
                }
                c4253fl1 = c4253fl2;
            } catch (Throwable th) {
                th = th;
                c4253fl1 = c4253fl2;
                c4253fl1.f();
                c2020Tk2F.g(null);
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2020Tk2F = c7970te2.S;
            c4253fl1 = c7970te2.R;
            try {
                Gg3.i(objQ);
            } catch (Throwable th2) {
                th = th2;
                c4253fl1.f();
                c2020Tk2F.g(null);
                throw th;
            }
        }
        String str2 = (String) objQ;
        c4253fl1.f();
        c2020Tk2F.g(null);
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9042xe2 c9042xe2;
        C0853Ie2 c0853Ie2;
        if (interfaceC4174fU instanceof C9042xe2) {
            c9042xe2 = (C9042xe2) interfaceC4174fU;
            int i = c9042xe2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9042xe2.V = i - Integer.MIN_VALUE;
            } else {
                c9042xe2 = new C9042xe2(this, interfaceC4174fU);
            }
        } else {
            c9042xe2 = new C9042xe2(this, interfaceC4174fU);
        }
        Object objR = c9042xe2.T;
        XU xu = XU.O;
        int i2 = c9042xe2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c5286jd2 = c9042xe2.S;
                c0853Ie2 = c9042xe2.R;
                Gg3.i(objR);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objR);
            }
            return objR;
        }
        Gg3.i(objR);
        c9042xe2.R = this;
        c9042xe2.S = c5286jd2;
        c9042xe2.V = 1;
        objR = r(c5286jd2, c9042xe2);
        if (objR == xu) {
            return xu;
        }
        c0853Ie2 = this;
        objR = (String) objR;
        if (objR == null) {
            c9042xe2.R = null;
            c9042xe2.S = null;
            c9042xe2.V = 2;
            objR = c0853Ie2.J(c5286jd2, c9042xe2);
            if (objR == xu) {
                return xu;
            }
        }
        return objR;
    }

    public final void O(String str, List list, boolean z) {
        C2020Tk2 c2020Tk2 = this.E;
        if (c2020Tk2 != null) {
            this.E = null;
            c2020Tk2.c();
            this.G = "";
            this.F = c2020Tk2;
            c2020Tk2.g(null);
        }
        this.G = str;
        this.E = AbstractC5030if3.f(this.d, null, 0, new C0229Ce2(list, this, str, z, null), 3);
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("HOME pattern start steps=" + list.size());
    }

    public final void P(Boolean bool, String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        this.b.g(new C5891lt1(20, str2, bool), str);
        this.s.remove(lowerCase);
        this.t.remove(lowerCase);
        I();
        u().i();
    }

    public final C3348cO0 S() {
        C3348cO0 c3348cO0 = new C3348cO0();
        for (C5286jd2 c5286jd2 : this.b.b()) {
            for (C5020id2 c5020id2 : c5286jd2.m) {
                if (c5020id2.g) {
                    String str = c5020id2.d;
                    if (!AbstractC8011tn2.o(str)) {
                        List listI = AbstractC6820pM.i(str, c5020id2.e, c5286jd2.d, c5286jd2.b());
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listI) {
                            if (!AbstractC8011tn2.o((String) obj)) {
                                arrayList.add(obj);
                            }
                        }
                        c3348cO0.add(new C2562Yq0(c5286jd2.a + "#" + c5020id2.b, str, AbstractC6552oM.Q(arrayList, " ", null, null, null, 62)));
                    }
                }
            }
        }
        return AbstractC6820pM.c(c3348cO0);
    }

    public final Network T(boolean z) {
        try {
            Object systemService = this.a.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return null;
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork != null) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    if (z) {
                        return activeNetwork;
                    }
                    return null;
                }
            }
            for (Network network : connectivityManager.getAllNetworks()) {
                NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(network);
                if (networkCapabilities2 != null && networkCapabilities2.hasTransport(1)) {
                    return network;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a(String str, String str2, C1630Pr0 c1630Pr0) {
        this.b.g(new C5891lt1(19, c1630Pr0, str2), str);
        E(str, true);
        I();
    }

    public final void k(String str, Map map) {
        if (map.isEmpty()) {
            return;
        }
        this.b.g(new C7823t6(map, 3), str);
        I();
    }

    public final InterfaceC0329Dd2 l(C5286jd2 c5286jd2, int i, String str, A01 a01) {
        String lowerCase = c5286jd2.a.toLowerCase(Locale.ROOT);
        this.s.remove(lowerCase);
        this.t.remove(lowerCase);
        k(c5286jd2.a, a01.a(8));
        String str2 = a01.b(i) ? "on" : "off";
        if ((!AbstractC2894ag3.b(str, "on") && !AbstractC2894ag3.b(str, "off")) || str2.equals(str)) {
            return p(c5286jd2, i, str2);
        }
        G();
        return new C0121Bd2(c5286jd2.b(), EnumC1161Ld2.T, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(C5286jd2 c5286jd2, String str, InterfaceC4174fU interfaceC4174fU) {
        C1576Pd2 c1576Pd2;
        C0853Ie2 c0853Ie2;
        C5286jd2 c5286jd3;
        String str2;
        if (interfaceC4174fU instanceof C1576Pd2) {
            c1576Pd2 = (C1576Pd2) interfaceC4174fU;
            int i = c1576Pd2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1576Pd2.W = i - Integer.MIN_VALUE;
            } else {
                c1576Pd2 = new C1576Pd2(this, interfaceC4174fU);
            }
        } else {
            c1576Pd2 = new C1576Pd2(this, interfaceC4174fU);
        }
        Object obj = c1576Pd2.U;
        XU xu = XU.O;
        int i2 = c1576Pd2.W;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            String lowerCase = c5286jd2.a.toLowerCase(Locale.ROOT);
            Long l = (Long) this.s.get(lowerCase);
            if ((l != null && SystemClock.elapsedRealtime() - l.longValue() < 45000) || t().e(false) != null) {
                return ug2;
            }
            C0378Dq c0378DqT = t();
            C2037Tp c2037Tp = new C2037Tp(c5286jd2.h);
            c1576Pd2.R = this;
            c1576Pd2.S = c5286jd2;
            c1576Pd2.T = lowerCase;
            c1576Pd2.W = 1;
            Object objC = c0378DqT.c(str, c2037Tp, c1576Pd2);
            if (objC == xu) {
                return xu;
            }
            c0853Ie2 = this;
            c5286jd3 = c5286jd2;
            str2 = lowerCase;
            obj = objC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = c1576Pd2.T;
            c5286jd3 = c1576Pd2.S;
            c0853Ie2 = c1576Pd2.R;
            Gg3.i(obj);
        }
        InterfaceC4539gq interfaceC4539gq = (InterfaceC4539gq) obj;
        if (interfaceC4539gq instanceof C4271fq) {
            c0853Ie2.s.remove(str2);
            c0853Ie2.k(c5286jd3.a, ((C4271fq) interfaceC4539gq).a.a(8));
        } else if (interfaceC4539gq instanceof C4003eq) {
            c0853Ie2.D(c5286jd3, ((C4003eq) interfaceC4539gq).a, false);
        }
        return ug2;
    }

    public final C0225Cd2 p(C5286jd2 c5286jd2, int i, String str) {
        String str2 = c5286jd2.a;
        this.b.g(new C9209yG1(i, str, 4), str2);
        I();
        return new C0225Cd2(c5286jd2, i, str);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) {
        C1784Rd2 c1784Rd2;
        if (interfaceC4174fU instanceof C1784Rd2) {
            c1784Rd2 = (C1784Rd2) interfaceC4174fU;
            int i = c1784Rd2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1784Rd2.U = i - Integer.MIN_VALUE;
            } else {
                c1784Rd2 = new C1784Rd2(this, interfaceC4174fU);
            }
        } else {
            c1784Rd2 = new C1784Rd2(this, interfaceC4174fU);
        }
        Object objH = c1784Rd2.S;
        XU xu = XU.O;
        int i2 = c1784Rd2.U;
        if (i2 == 0) {
            Gg3.i(objH);
            if (AbstractC8011tn2.o(c5286jd2.e)) {
                return null;
            }
            c1784Rd2.R = c5286jd2;
            c1784Rd2.U = 1;
            C9633zr0 c9633zr0 = this.c;
            c9633zr0.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8561vr0(c9633zr0, c5286jd2.e, c5286jd2.h, null), c1784Rd2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5286jd2 = c1784Rd2.R;
            Gg3.i(objH);
        }
        C1630Pr0 c1630Pr0 = (C1630Pr0) objH;
        if (c1630Pr0 == null) {
            return null;
        }
        if (AbstractC8011tn2.n(c1630Pr0.a, c5286jd2.a)) {
            return c1630Pr0;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) {
        C1888Sd2 c1888Sd2;
        if (interfaceC4174fU instanceof C1888Sd2) {
            c1888Sd2 = (C1888Sd2) interfaceC4174fU;
            int i = c1888Sd2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1888Sd2.U = i - Integer.MIN_VALUE;
            } else {
                c1888Sd2 = new C1888Sd2(this, interfaceC4174fU);
            }
        } else {
            c1888Sd2 = new C1888Sd2(this, interfaceC4174fU);
        }
        Object objQ = c1888Sd2.S;
        Object obj = XU.O;
        int i2 = c1888Sd2.U;
        if (i2 == 0) {
            Gg3.i(objQ);
            c1888Sd2.R = c5286jd2;
            c1888Sd2.U = 1;
            objQ = q(c5286jd2, c1888Sd2);
            if (objQ == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5286jd2 = c1888Sd2.R;
            Gg3.i(objQ);
        }
        if (((C1630Pr0) objQ) != null) {
            return c5286jd2.e;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object s(String str, int i, C1630Pr0 c1630Pr0, InterfaceC4174fU interfaceC4174fU) {
        C3151be2 c3151be2;
        C5286jd2 c5286jd2E;
        C0853Ie2 c0853Ie2;
        C0853Ie2 c0853Ie3;
        Object objH;
        String str2;
        C1630Pr0 c1630Pr1;
        C5286jd2 c5286jd2;
        C1630Pr0 c1630Pr2;
        String str3;
        C0853Ie2 c0853Ie4;
        Object value;
        ArrayList arrayList;
        if (interfaceC4174fU instanceof C3151be2) {
            c3151be2 = (C3151be2) interfaceC4174fU;
            int i2 = c3151be2.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3151be2.Z = i2 - Integer.MIN_VALUE;
            } else {
                c3151be2 = new C3151be2(this, interfaceC4174fU);
            }
        } else {
            c3151be2 = new C3151be2(this, interfaceC4174fU);
        }
        C3151be2 c3151be3 = c3151be2;
        Object obj = c3151be3.X;
        XU xu = XU.O;
        int i3 = c3151be3.Z;
        if (i3 == 0) {
            Gg3.i(obj);
            ConcurrentHashMap.KeySetView keySetView = this.l;
            if (keySetView != null) {
                keySetView.add(c1630Pr0.a.toLowerCase(Locale.ROOT));
            }
            c5286jd2E = this.b.e(c1630Pr0.a);
            if (c5286jd2E != null) {
                a(c1630Pr0.a, str, c1630Pr0);
                String str4 = c5286jd2E.h;
                if (AbstractC8011tn2.o(str4) || c1630Pr0.g < 3) {
                    String str5 = c1630Pr0.a;
                    c3151be3.R = this;
                    c3151be3.S = str;
                    c3151be3.T = c1630Pr0;
                    c3151be3.U = c5286jd2E;
                    c3151be3.W = i;
                    c3151be3.Z = 1;
                    if (v(str5, str, c1630Pr0, "", c3151be3) == xu) {
                        return xu;
                    }
                    c0853Ie3 = this;
                    c0853Ie2 = c0853Ie3;
                } else {
                    C9633zr0 c9633zr0 = this.c;
                    c3151be3.R = this;
                    c3151be3.S = str;
                    c3151be3.T = c1630Pr0;
                    c3151be3.U = c5286jd2E;
                    c3151be3.V = str4;
                    c3151be3.W = i;
                    c3151be3.Z = 2;
                    c9633zr0.getClass();
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8561vr0(c9633zr0, str, str4, null), c3151be3);
                    if (objH == xu) {
                        return xu;
                    }
                    c0853Ie2 = this;
                    str2 = str4;
                    c1630Pr1 = c1630Pr0;
                    c5286jd2 = c5286jd2E;
                    c1630Pr2 = (C1630Pr0) objH;
                    if (c1630Pr2 != null) {
                        c0853Ie2.a(c1630Pr1.a, str, c1630Pr2);
                        str3 = c1630Pr1.a;
                        c3151be3.R = c0853Ie2;
                        c3151be3.S = str;
                        c3151be3.T = c1630Pr1;
                        c3151be3.U = c5286jd2;
                        c3151be3.V = null;
                        c3151be3.W = i;
                        c3151be3.Z = 3;
                        if (c0853Ie2.v(str3, str, c1630Pr2, str2, c3151be3) == xu) {
                            return xu;
                        }
                        c0853Ie4 = c0853Ie2;
                        c0853Ie2 = c0853Ie4;
                    }
                    C1630Pr0 c1630Pr3 = c1630Pr1;
                    c5286jd2E = c5286jd2;
                    c1630Pr0 = c1630Pr3;
                }
            } else {
                c0853Ie2 = this;
            }
        } else if (i3 != 1) {
            if (i3 == 2) {
                i = c3151be3.W;
                String str6 = c3151be3.V;
                c5286jd2 = c3151be3.U;
                C1630Pr0 c1630Pr4 = c3151be3.T;
                String str7 = c3151be3.S;
                C0853Ie2 c0853Ie5 = c3151be3.R;
                Gg3.i(obj);
                c0853Ie2 = c0853Ie5;
                str2 = str6;
                str = str7;
                objH = obj;
                c1630Pr1 = c1630Pr4;
                c1630Pr2 = (C1630Pr0) objH;
                if (c1630Pr2 != null && AbstractC8011tn2.n(c1630Pr2.a, c1630Pr1.a)) {
                    c0853Ie2.a(c1630Pr1.a, str, c1630Pr2);
                    str3 = c1630Pr1.a;
                    c3151be3.R = c0853Ie2;
                    c3151be3.S = str;
                    c3151be3.T = c1630Pr1;
                    c3151be3.U = c5286jd2;
                    c3151be3.V = null;
                    c3151be3.W = i;
                    c3151be3.Z = 3;
                    if (c0853Ie2.v(str3, str, c1630Pr2, str2, c3151be3) == xu) {
                        return xu;
                    }
                    c0853Ie4 = c0853Ie2;
                }
                C1630Pr0 c1630Pr5 = c1630Pr1;
                c5286jd2E = c5286jd2;
                c1630Pr0 = c1630Pr5;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i4 = c3151be3.W;
                C5286jd2 c5286jd3 = c3151be3.U;
                C1630Pr0 c1630Pr6 = c3151be3.T;
                String str8 = c3151be3.S;
                c0853Ie4 = c3151be3.R;
                Gg3.i(obj);
                c1630Pr1 = c1630Pr6;
                c5286jd2 = c5286jd3;
                i = i4;
                str = str8;
            }
            c0853Ie2 = c0853Ie4;
            C1630Pr0 c1630Pr7 = c1630Pr1;
            c5286jd2E = c5286jd2;
            c1630Pr0 = c1630Pr7;
        } else {
            i = c3151be3.W;
            C5286jd2 c5286jd4 = c3151be3.U;
            c1630Pr0 = c3151be3.T;
            String str9 = c3151be3.S;
            c0853Ie3 = c3151be3.R;
            Gg3.i(obj);
            c5286jd2E = c5286jd4;
            str = str9;
            c0853Ie2 = c0853Ie3;
        }
        C4045f00 c4045f00 = new C4045f00(c1630Pr0, str, i, c5286jd2E != null);
        C2544Yl2 c2544Yl2 = c0853Ie2.g;
        do {
            value = c2544Yl2.getValue();
            arrayList = new ArrayList();
            for (Object obj2 : (List) value) {
                if (!AbstractC8011tn2.n(((C4045f00) obj2).a.a, c1630Pr0.a)) {
                    arrayList.add(obj2);
                }
            }
        } while (!c2544Yl2.h(value, AbstractC6552oM.d0(c4045f00, arrayList)));
        return UG2.a;
    }

    public final C0378Dq t() {
        return C0378Dq.g.v(this.a);
    }

    public final C1526Or0 u() {
        H53 h53 = C1526Or0.v;
        Context context = this.a;
        C1526Or0 c1526Or0 = C1526Or0.x;
        if (c1526Or0 == null) {
            synchronized (h53) {
                c1526Or0 = C1526Or0.x;
                if (c1526Or0 == null) {
                    c1526Or0 = new C1526Or0(context.getApplicationContext());
                    C1526Or0.x = c1526Or0;
                }
            }
        }
        return c1526Or0;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public final Object v(String str, String str2, C1630Pr0 c1630Pr0, String str3, InterfaceC4174fU interfaceC4174fU) {
        C3418ce2 c3418ce2;
        C5286jd2 c5286jd2E;
        C0853Ie2 c0853Ie2;
        Object objH;
        String str4 = str;
        C1630Pr0 c1630Pr1 = c1630Pr0;
        String str5 = str3;
        if (interfaceC4174fU instanceof C3418ce2) {
            c3418ce2 = (C3418ce2) interfaceC4174fU;
            int i = c3418ce2.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3418ce2.Y = i - Integer.MIN_VALUE;
            } else {
                c3418ce2 = new C3418ce2(this, interfaceC4174fU);
            }
        } else {
            c3418ce2 = new C3418ce2(this, interfaceC4174fU);
        }
        Object obj = c3418ce2.W;
        XU xu = XU.O;
        int i2 = c3418ce2.Y;
        UG2 ug2 = UG2.a;
        if (i2 == 0) {
            Gg3.i(obj);
            if (c1630Pr1.g < 3 || (c5286jd2E = this.b.e(str4)) == null) {
                return ug2;
            }
            String str6 = c5286jd2E.h;
            if (!AbstractC2894ag3.b(str5, str6)) {
                return ug2;
            }
            boolean z = !AbstractC8011tn2.o(str6);
            boolean z2 = c1630Pr1.h;
            if (z && c1630Pr1.i) {
                if (c5286jd2E.i) {
                    P(Boolean.valueOf(z2), str4, str6);
                }
                return ug2;
            }
            if (z2) {
                String lowerCase = str4.toLowerCase(Locale.ROOT);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                ConcurrentHashMap concurrentHashMap = this.u;
                Long l = (Long) concurrentHashMap.get(lowerCase);
                if (l == null || jElapsedRealtime - l.longValue() >= 60000) {
                    concurrentHashMap.put(lowerCase, new Long(jElapsedRealtime));
                    c3418ce2.R = this;
                    c3418ce2.S = str4;
                    c3418ce2.T = c1630Pr1;
                    c3418ce2.U = str5;
                    c3418ce2.V = c5286jd2E;
                    c3418ce2.Y = 1;
                    C9633zr0 c9633zr0 = this.c;
                    c9633zr0.getClass();
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C8829wr0(c9633zr0, str2, "admin", null), c3418ce2);
                    if (objH == xu) {
                        return xu;
                    }
                    c0853Ie2 = this;
                }
                if (!AbstractC8011tn2.o(c5286jd2E.h)) {
                    c0853Ie2.z(str4, str5, c1630Pr1.h);
                }
                return ug2;
            }
            c0853Ie2 = this;
            if (!AbstractC8011tn2.o(c5286jd2E.h)) {
                c0853Ie2.z(str4, str5, c1630Pr1.h);
            }
            return ug2;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C5286jd2 c5286jd2 = c3418ce2.V;
        String str7 = c3418ce2.U;
        C1630Pr0 c1630Pr2 = c3418ce2.T;
        String str8 = c3418ce2.S;
        C0853Ie2 c0853Ie3 = c3418ce2.R;
        Gg3.i(obj);
        c5286jd2E = c5286jd2;
        str4 = str8;
        c0853Ie2 = c0853Ie3;
        objH = obj;
        str5 = str7;
        c1630Pr1 = c1630Pr2;
        InterfaceC5614kr0 interfaceC5614kr0 = (InterfaceC5614kr0) objH;
        if (interfaceC5614kr0 instanceof C5079ir0) {
            C5079ir0 c5079ir0 = (C5079ir0) interfaceC5614kr0;
            c0853Ie2.P(Boolean.valueOf(c5079ir0.b), str4, c5079ir0.a);
            return ug2;
        }
        if (!AbstractC8011tn2.o(c5286jd2E.h)) {
            c0853Ie2.z(str4, str5, c1630Pr1.h);
        }
        return ug2;
    }

    public final boolean w() {
        Network activeNetwork;
        try {
            Object systemService = this.a.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            }
            return networkCapabilities != null && networkCapabilities.hasCapability(12);
        } catch (Exception unused) {
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(C5286jd2 c5286jd2, InterfaceC4174fU interfaceC4174fU) {
        C3953ee2 c3953ee2;
        String strN;
        C0853Ie2 c0853Ie2;
        if (interfaceC4174fU instanceof C3953ee2) {
            c3953ee2 = (C3953ee2) interfaceC4174fU;
            int i = c3953ee2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3953ee2.V = i - Integer.MIN_VALUE;
            } else {
                c3953ee2 = new C3953ee2(this, interfaceC4174fU);
            }
        } else {
            c3953ee2 = new C3953ee2(this, interfaceC4174fU);
        }
        Object objC = c3953ee2.T;
        XU xu = XU.O;
        int i2 = c3953ee2.V;
        if (i2 == 0) {
            Gg3.i(objC);
            if (!c5286jd2.i || !c5286jd2.k || (strN = n(c5286jd2)) == null || t().e(false) != null) {
                return null;
            }
            C2141Up c2141Up = new C2141Up("admin", true);
            C0378Dq c0378DqT = t();
            c3953ee2.R = this;
            c3953ee2.S = c5286jd2;
            c3953ee2.V = 1;
            objC = c0378DqT.c(strN, c2141Up, c3953ee2);
            if (objC == xu) {
                return xu;
            }
            c0853Ie2 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5286jd2 = c3953ee2.S;
            c0853Ie2 = c3953ee2.R;
            Gg3.i(objC);
        }
        InterfaceC4539gq interfaceC4539gq = (InterfaceC4539gq) objC;
        if (!(interfaceC4539gq instanceof C4271fq)) {
            if (!(interfaceC4539gq instanceof C4003eq)) {
                throw new C6288nN();
            }
            if (((C4003eq) interfaceC4539gq).a != EnumC3468cq.Y) {
                return null;
            }
            c0853Ie2.b.g(C5395k22.m0, c5286jd2.a);
            c0853Ie2.I();
            return null;
        }
        C4271fq c4271fq = (C4271fq) interfaceC4539gq;
        C9403z01 c9403z01 = c4271fq.b;
        if (c9403z01 != null) {
            if (!AbstractC8011tn2.n(c9403z01.a, c5286jd2.a)) {
                return null;
            }
        }
        String str = c5286jd2.a;
        A01 a01 = c4271fq.a;
        c0853Ie2.P(Boolean.valueOf(a01.c), str, c4271fq.c);
        LinkedHashMap linkedHashMapA = a01.a(8);
        String str2 = c5286jd2.a;
        c0853Ie2.k(str2, linkedHashMapA);
        return c0853Ie2.b.e(str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(String str, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C4221fe2 c4221fe2;
        C5286jd2 c5286jd2E;
        C0853Ie2 c0853Ie2;
        if (interfaceC4174fU instanceof C4221fe2) {
            c4221fe2 = (C4221fe2) interfaceC4174fU;
            int i = c4221fe2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4221fe2.V = i - Integer.MIN_VALUE;
            } else {
                c4221fe2 = new C4221fe2(this, interfaceC4174fU);
            }
        } else {
            c4221fe2 = new C4221fe2(this, interfaceC4174fU);
        }
        Object objM = c4221fe2.T;
        XU xu = XU.O;
        int i2 = c4221fe2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c5286jd2E = c4221fe2.S;
                c0853Ie2 = c4221fe2.R;
                Gg3.i(objM);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objM);
            }
        }
        Gg3.i(objM);
        c5286jd2E = this.b.e(str);
        if (c5286jd2E == null) {
            return Boolean.FALSE;
        }
        int iD = c5286jd2E.d();
        if (iD != 1 && iD != 4) {
            return Boolean.FALSE;
        }
        c4221fe2.R = this;
        c4221fe2.S = c5286jd2E;
        c4221fe2.V = 1;
        objM = M(c5286jd2E, c4221fe2);
        if (objM == xu) {
            return xu;
        }
        c0853Ie2 = this;
        String str2 = (String) objM;
        if (str2 == null) {
            return Boolean.FALSE;
        }
        C9633zr0 c9633zr0 = c0853Ie2.c;
        String str3 = c5286jd2E.h;
        c4221fe2.R = null;
        c4221fe2.S = null;
        c4221fe2.V = 2;
        c9633zr0.getClass();
        objM = AbstractC5030if3.h(AbstractC5651l00.b, new C8293ur0(c9633zr0, str2, str3, null), c4221fe2);
        return objM == xu ? xu : objM;
    }

    public final void z(String str, String str2, boolean z) {
        C8824wq c8824wq;
        MH1 mh1 = this.b;
        C5286jd2 c5286jd2E = mh1.e(str);
        if (c5286jd2E == null) {
            return;
        }
        String str3 = c5286jd2E.h;
        if (AbstractC8011tn2.o(str3)) {
            return;
        }
        if (str2 == null || str2.equals(str3)) {
            if (c5286jd2E.i) {
                if (c5286jd2E.k != z) {
                    mh1.g(new UH(z, 3), str);
                    I();
                    return;
                }
                return;
            }
            String strO = o(c5286jd2E);
            if (strO != null) {
                C0378Dq c0378DqT = t();
                String strA = B01.a(strO);
                if (strA != null && (c8824wq = (C8824wq) c0378DqT.e.get(strA)) != null) {
                    c8824wq.c();
                }
            }
            mh1.g(new UH(z, 4), str);
            this.p.remove(str.toLowerCase(Locale.ROOT));
            I();
            u().i();
        }
    }
}
