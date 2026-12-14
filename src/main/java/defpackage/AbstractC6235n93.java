package defpackage;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: n93, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6235n93 {
    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1205549288);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C9184yA0 c9184yA0C = AbstractC9048xf3.c(AbstractC9048xf3.h(0, c7639sQ, "pill"), 1.0f, 0.25f, Ea3.d(Ea3.h(700, 0, AbstractC6207n40.d, 2), 2, 4), "pillDot", c7639sQ, 29112, 0);
            String strI = AbstractC5952m63.i(R.string.toolsui_term_pill_desc, c7639sQ);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(c2527Yh1, RW1.a());
            long j = AbstractC8587vx2.a;
            GD0 gd0 = AbstractC5416k63.a;
            InterfaceC3170bi1 interfaceC3170bi1B = a.b(interfaceC3170bi1A, j, gd0);
            long j2 = AbstractC8587vx2.k;
            InterfaceC3170bi1 interfaceC3170bi1E = a.e(C4401gJ2.b(1, C8427vM.b(0.7f, j2), interfaceC3170bi1B, RW1.a()), false, null, new C6058mW1(0), interfaceC0035Ai0, 3);
            c7639sQ.b0(-1495484462);
            boolean zG = c7639sQ.g(strI);
            Object objQ = c7639sQ.Q();
            Object obj = C6300nQ.a;
            if (zG || objQ == obj) {
                objQ = new C7419rb2(strI, 11);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            float f = 8;
            InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(AbstractC5673l42.b(interfaceC3170bi1E, false, (InterfaceC0139Bi0) objQ), 14, f);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
            int i3 = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
            InterfaceC5228jQ.g.getClass();
            InterfaceC0035Ai0 interfaceC0035Ai1 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(interfaceC0035Ai1);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ, i3, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, 9);
            c7639sQ.b0(374984961);
            boolean zG2 = c7639sQ.g(c9184yA0C);
            Object objQ2 = c7639sQ.Q();
            if (zG2 || objQ2 == obj) {
                objQ2 = new C8731wV(c9184yA0C, 7);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC1837Rr.a(a.b(AbstractC7183qh3.a(androidx.compose.ui.graphics.a.a(interfaceC3170bi1L, (InterfaceC0139Bi0) objQ2), RW1.a), j2, gd0), c7639sQ, 0);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, f));
            DA2.b(AbstractC5952m63.i(R.string.toolsui_term_pill, c7639sQ), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ZA2.b(AbstractC8587vx2.D, AbstractC8587vx2.d, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214), c7639sQ, 0, 0, 65534);
            c7639sQ.r(true);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 19, interfaceC0035Ai0);
        }
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }

    public static C4273fq1 c() {
        return (C4273fq1) X7.v.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0212  */
    /* JADX WARN: Code duplicated, block: B:156:0x0220  */
    /* JADX WARN: Code duplicated, block: B:157:0x0221  */
    public static C4025ev1 d(Context context) {
        Object nu1;
        Double dValueOf;
        Double dValueOf2;
        Object nu2;
        Object nu3;
        Object nu4;
        Object nu5;
        Object nu6;
        String networkOperatorName;
        String simOperatorName;
        String simCountryIso;
        Object next;
        String string = null;
        try {
            int iD = AbstractC4986iW.d(context, "android.permission.ACCESS_FINE_LOCATION");
            int iD2 = AbstractC4986iW.d(context, "android.permission.ACCESS_COARSE_LOCATION");
            if (iD == 0 || iD2 == 0) {
                Object systemService = context.getSystemService("location");
                LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
                if (locationManager == null) {
                    nu1 = null;
                } else {
                    List<String> listI = AbstractC6820pM.i("network", "passive", "gps");
                    ArrayList arrayList = new ArrayList();
                    for (String str : listI) {
                        Location lastKnownLocation = locationManager.isProviderEnabled(str) ? locationManager.getLastKnownLocation(str) : null;
                        if (lastKnownLocation != null) {
                            arrayList.add(lastKnownLocation);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            long time = ((Location) next).getTime();
                            do {
                                Object next2 = it.next();
                                long time2 = ((Location) next2).getTime();
                                if (time < time2) {
                                    next = next2;
                                    time = time2;
                                }
                            } while (it.hasNext());
                        }
                    } else {
                        next = null;
                    }
                    nu1 = (Location) next;
                }
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        Location location = (Location) nu1;
        double d = 1.0d;
        if (location != null) {
            double latitude = location.getLatitude();
            double d2 = 1.0d;
            for (int i = 0; i < 2; i++) {
                d2 *= (double) 10;
            }
            dValueOf = Double.valueOf(Math.round(latitude * d2) / d2);
        } else {
            dValueOf = null;
        }
        if (location != null) {
            double longitude = location.getLongitude();
            for (int i2 = 0; i2 < 2; i2++) {
                d *= (double) 10;
            }
            dValueOf2 = Double.valueOf(Math.round(longitude * d) / d);
        } else {
            dValueOf2 = null;
        }
        Long lValueOf = location != null ? Long.valueOf(AbstractC9316yf3.c((System.currentTimeMillis() - location.getTime()) / 1000, 0L)) : null;
        try {
            nu2 = context.getSharedPreferences("maya_ops_place", 0).getString("area", "");
            if (nu2 == null) {
                nu2 = "";
            }
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = "";
        }
        String str2 = (String) nu2;
        try {
            TelephonyManager telephonyManagerE = e(context);
            String lowerCase = (telephonyManagerE == null || (simCountryIso = telephonyManagerE.getSimCountryIso()) == null) ? null : simCountryIso.toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            nu3 = AbstractC5868ln2.p0(4, lowerCase);
        } catch (Throwable th3) {
            nu3 = new NU1(th3);
        }
        if (nu3 instanceof NU1) {
            nu3 = "";
        }
        String str3 = (String) nu3;
        try {
            TelephonyManager telephonyManagerE2 = e(context);
            String string2 = (telephonyManagerE2 == null || (simOperatorName = telephonyManagerE2.getSimOperatorName()) == null) ? null : AbstractC5868ln2.s0(simOperatorName).toString();
            if (string2 == null) {
                string2 = "";
            }
            if (AbstractC8011tn2.o(string2)) {
                TelephonyManager telephonyManagerE3 = e(context);
                if (telephonyManagerE3 != null && (networkOperatorName = telephonyManagerE3.getNetworkOperatorName()) != null) {
                    string = AbstractC5868ln2.s0(networkOperatorName).toString();
                }
                string2 = string == null ? "" : string;
            }
            nu4 = AbstractC5868ln2.p0(32, string2);
        } catch (Throwable th4) {
            nu4 = new NU1(th4);
        }
        if (nu4 instanceof NU1) {
            nu4 = "";
        }
        String str4 = (String) nu4;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            if (connectivityManager == null) {
                nu5 = "";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities == null) {
                    nu5 = "none";
                } else if (networkCapabilities.hasTransport(1)) {
                    nu5 = "wifi";
                } else if (networkCapabilities.hasTransport(3)) {
                    nu5 = "ethernet";
                } else if (networkCapabilities.hasTransport(0)) {
                    Object obj = "cell";
                    try {
                        TelephonyManager telephonyManagerE4 = e(context);
                        if (telephonyManagerE4 != null) {
                            int dataNetworkType = Build.VERSION.SDK_INT >= 30 ? telephonyManagerE4.getDataNetworkType() : telephonyManagerE4.getNetworkType();
                            if (dataNetworkType == 12) {
                                nu6 = "3g";
                                if (!(nu6 instanceof NU1)) {
                                    obj = nu6;
                                }
                                nu5 = (String) obj;
                            } else {
                                if (dataNetworkType == 13) {
                                    nu6 = "4g";
                                } else if (dataNetworkType == 15) {
                                    nu6 = "3g";
                                } else if (dataNetworkType != 20) {
                                    switch (dataNetworkType) {
                                        case 1:
                                        case 2:
                                        case 4:
                                        case 7:
                                            nu6 = "2g";
                                            break;
                                        case 3:
                                        case 5:
                                        case 6:
                                        case 8:
                                        case 9:
                                        case 10:
                                            nu6 = "3g";
                                            break;
                                    }
                                } else {
                                    nu6 = "5g";
                                }
                                if (!(nu6 instanceof NU1)) {
                                    obj = nu6;
                                }
                                nu5 = (String) obj;
                            }
                        }
                        nu6 = "cell";
                    } catch (Throwable th5) {
                        nu6 = new NU1(th5);
                    }
                    if (!(nu6 instanceof NU1)) {
                        obj = nu6;
                    }
                    nu5 = (String) obj;
                } else {
                    nu5 = "other";
                }
            }
        } catch (Throwable th6) {
            nu5 = new NU1(th6);
        }
        return new C4025ev1(dValueOf, dValueOf2, lValueOf, str2, str3, str4, (String) (nu5 instanceof NU1 ? "" : nu5));
    }

    public static TelephonyManager e(Context context) {
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }

    public static String f(int i) {
        if (b(i, 0)) {
            return "Blocking";
        }
        if (b(i, 1)) {
            return "Optional";
        }
        if (b(i, 2)) {
            return "Async";
        }
        return "Invalid(value=" + i + ')';
    }

    public static void g(long j, InterfaceC0139Bi0 interfaceC0139Bi0, String str) {
        C5354jt0 c5354jt0A;
        String strConcat = AbstractC5868ln2.Z(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), '/'), "/chat/completions").concat("/models");
        try {
            C5086it0 c5086it0 = new C5086it0();
            c5086it0.c(null, strConcat);
            c5354jt0A = c5086it0.a();
        } catch (IllegalArgumentException unused) {
            c5354jt0A = null;
        }
        if (c5354jt0A == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = X7.t;
        String str2 = c5354jt0A.d;
        Long l = (Long) concurrentHashMap.get(str2);
        if (l == null) {
            l = 0L;
        }
        if (jCurrentTimeMillis - l.longValue() < Math.max(j, 2000L)) {
            return;
        }
        concurrentHashMap.put(str2, Long.valueOf(jCurrentTimeMillis));
        try {
            C4273fq1 c4273fq1 = (C4273fq1) X7.w.getValue();
            KT1 kt1 = new KT1();
            kt1.a = c5354jt0A;
            kt1.d("HEAD", null);
            c4273fq1.b(kt1.a()).e(new N7(interfaceC0139Bi0, jCurrentTimeMillis, str2));
        } catch (Exception unused2) {
        }
    }
}
