package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Ph0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1590Ph0 {
    public static C2020Tk2 d;
    public static final C2544Yl2 f;
    public static final C2544Yl2 g;
    public static final C1590Ph0 a = new C1590Ph0();
    public static final C3639dU b = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));
    public static final Object c = new Object();
    public static volatile String e = "";

    static {
        C2544Yl2 c2544Yl2A = U63.a(0);
        f = c2544Yl2A;
        g = c2544Yl2A;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:104:0x030b  */
    /* JADX WARN: Code duplicated, block: B:106:0x030e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0325  */
    /* JADX WARN: Code duplicated, block: B:110:0x032a  */
    /* JADX WARN: Code duplicated, block: B:111:0x032c  */
    /* JADX WARN: Code duplicated, block: B:113:0x032f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0332  */
    /* JADX WARN: Code duplicated, block: B:116:0x0335  */
    /* JADX WARN: Code duplicated, block: B:122:0x034c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0358  */
    /* JADX WARN: Code duplicated, block: B:127:0x035a  */
    /* JADX WARN: Code duplicated, block: B:130:0x0361  */
    /* JADX WARN: Code duplicated, block: B:133:0x0373  */
    /* JADX WARN: Code duplicated, block: B:135:0x0376  */
    /* JADX WARN: Code duplicated, block: B:136:0x0378  */
    /* JADX WARN: Code duplicated, block: B:139:0x0385  */
    /* JADX WARN: Code duplicated, block: B:140:0x0387 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0389  */
    /* JADX WARN: Code duplicated, block: B:142:0x038b  */
    /* JADX WARN: Code duplicated, block: B:143:0x038d  */
    /* JADX WARN: Code duplicated, block: B:146:0x0393 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:147:0x0395  */
    /* JADX WARN: Code duplicated, block: B:148:0x0397  */
    /* JADX WARN: Code duplicated, block: B:151:0x039c  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:174:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:178:0x03da  */
    /* JADX WARN: Code duplicated, block: B:182:0x03ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0409  */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0122  */
    /* JADX WARN: Code duplicated, block: B:31:0x012f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0158  */
    /* JADX WARN: Code duplicated, block: B:45:0x0173  */
    /* JADX WARN: Code duplicated, block: B:48:0x018f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x0193  */
    /* JADX WARN: Code duplicated, block: B:51:0x0195  */
    /* JADX WARN: Code duplicated, block: B:52:0x0197  */
    /* JADX WARN: Code duplicated, block: B:55:0x019d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x019f  */
    /* JADX WARN: Code duplicated, block: B:57:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x01de  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x0203  */
    /* JADX WARN: Code duplicated, block: B:71:0x0205  */
    /* JADX WARN: Code duplicated, block: B:74:0x021c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:90:0x0282  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b1  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x030e, please report this as an issue */
    public static final Object a(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        C0863Ih0 c0863Ih0;
        Context context2;
        C1590Ph0 c1590Ph0;
        String str2;
        WM0 wm0V;
        Object objQ;
        Context context3;
        C1590Ph0 c1590Ph1;
        XM0 xm0;
        int i;
        GB2 gb2;
        int i2;
        Object objD;
        C1590Ph0 c1590Ph2;
        GB2 gb3;
        String str3;
        C4205fb1 c4205fb1;
        boolean zD;
        int i3;
        boolean z;
        int i4;
        C4205fb1 c4205fb2;
        Context context4;
        int i5;
        GB2 gb4;
        boolean z2;
        C1590Ph0 c1590Ph3;
        C1071Kh0 c1071Kh0;
        C1590Ph0 c1590Ph4;
        Context context5;
        C1590Ph0 c1590Ph5;
        C4205fb1 c4205fb3;
        boolean z3;
        int i6;
        int i7;
        C0447Eh0 c0447Eh0C;
        long jCurrentTimeMillis;
        EnumC3872eL1 enumC3872eL1;
        UG2 ug2;
        int i8;
        int i9;
        C0447Eh0 c0447Eh0;
        C4205fb1 c4205fb4;
        C1590Ph0 c1590Ph6;
        String str4;
        Context context6;
        SharedPreferences sharedPreferences;
        boolean z4;
        String str5;
        C1590Ph0 c1590Ph7;
        Context context7;
        String str6;
        SharedPreferences sharedPreferences2;
        int i10;
        C2129Um c2129Um;
        C2544Yl2 c2544Yl2;
        Object value;
        C3724dn c3724dn;
        boolean z5;
        int i11;
        boolean z6;
        boolean z7;
        String str7;
        C0863Ih0 c0863Ih1;
        XU xu;
        boolean z8;
        boolean z9;
        boolean z10;
        int i12;
        int i13;
        C1694Qh0 c1694Qh0;
        C0863Ih0 c0863Ih2;
        XU xu2;
        long usableSpace;
        int i14;
        C1590Ph0 c1590Ph8 = a;
        if (interfaceC4174fU instanceof C0863Ih0) {
            c0863Ih0 = (C0863Ih0) interfaceC4174fU;
            int i15 = c0863Ih0.e0;
            if ((i15 & Integer.MIN_VALUE) != 0) {
                c0863Ih0.e0 = i15 - Integer.MIN_VALUE;
            } else {
                c0863Ih0 = new C0863Ih0(interfaceC4174fU);
            }
        } else {
            c0863Ih0 = new C0863Ih0(interfaceC4174fU);
        }
        Object objQ2 = c0863Ih0.d0;
        XU xu3 = XU.O;
        int i16 = c0863Ih0.e0;
        EnumC5004ia1 enumC5004ia1 = EnumC5004ia1.P;
        EnumC3872eL1 enumC3872eL2 = EnumC3872eL1.Q;
        UG2 ug3 = UG2.a;
        switch (i16) {
            case 0:
                Gg3.i(objQ2);
                c0863Ih0.R = c1590Ph8;
                context2 = context;
                c0863Ih0.S = context2;
                c0863Ih0.T = str;
                c0863Ih0.e0 = 1;
                if (R03.b(4000L, c0863Ih0) == xu3) {
                    return xu3;
                }
                c1590Ph0 = c1590Ph8;
                str2 = str;
                wm0V = WM0.w.v(context2);
                C1278Mh0 c1278Mh0 = new C1278Mh0(wm0V, null);
                c0863Ih0.R = c1590Ph0;
                c0863Ih0.S = context2;
                c0863Ih0.T = str2;
                c0863Ih0.U = wm0V;
                c0863Ih0.e0 = 2;
                objQ = AbstractC6885pb3.q(20000L, c1278Mh0, c0863Ih0);
                if (objQ == xu3) {
                    return xu3;
                }
                C1590Ph0 c1590Ph9 = c1590Ph0;
                context3 = context2;
                objQ2 = objQ;
                c1590Ph1 = c1590Ph9;
                xm0 = (XM0) objQ2;
                if (xm0 != null && (xm0 == XM0.P || xm0 == XM0.R)) {
                    C1486Oh0 c1486Oh0 = new C1486Oh0(wm0V, null);
                    c0863Ih0.R = c1590Ph1;
                    c0863Ih0.S = context3;
                    c0863Ih0.T = str2;
                    c0863Ih0.U = null;
                    i = 3;
                    c0863Ih0.e0 = 3;
                    objQ2 = AbstractC6885pb3.q(1500L, c1486Oh0, c0863Ih0);
                    if (objQ2 == xu3) {
                        return xu3;
                    }
                    gb2 = (GB2) objQ2;
                    if (gb2 != null) {
                        S72 s72D = S72.g.d(context3);
                        c0863Ih0.R = c1590Ph1;
                        c0863Ih0.S = context3;
                        c0863Ih0.T = str2;
                        c0863Ih0.U = gb2;
                        i2 = 4;
                        c0863Ih0.e0 = 4;
                        objD = AbstractC7301r83.d(s72D.f, c0863Ih0);
                        if (objD == xu3) {
                            return xu3;
                        }
                        c1590Ph2 = c1590Ph1;
                        gb3 = gb2;
                        objQ2 = objD;
                        str3 = str2;
                        c4205fb1 = (C4205fb1) objQ2;
                        zD = AbstractC6384ni3.d(context3);
                        i3 = !Ke3.c(context3).b() ? 1 : 0;
                        z = c4205fb1.T;
                        if (CC2.a(gb3, enumC3872eL2)) {
                            i4 = 2;
                        } else if (z) {
                            i4 = i;
                        } else if (!zD && !c4205fb1.X) {
                            i4 = i2;
                        } else if (i3 != 0) {
                            i4 = 5;
                        } else {
                            i4 = 0;
                        }
                        if (i4 != 0) {
                            if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                                c1071Kh0 = new C1071Kh0(2, null);
                                c0863Ih0.R = c1590Ph2;
                                c0863Ih0.S = context3;
                                c0863Ih0.T = str3;
                                c0863Ih0.U = gb3;
                                c0863Ih0.V = c4205fb1;
                                c0863Ih0.Z = zD;
                                c0863Ih0.a0 = i3;
                                c0863Ih0.e0 = 5;
                                c1590Ph4 = c1590Ph2;
                                if (AbstractC6885pb3.q(30000L, c1071Kh0, c0863Ih0) == xu3) {
                                    return xu3;
                                }
                                context5 = context3;
                                c1590Ph5 = c1590Ph4;
                                c4205fb3 = c4205fb1;
                                z3 = zD;
                                i6 = i3;
                                gb4 = gb3;
                                context4 = context5;
                                z2 = z3;
                                C4205fb1 c4205fb5 = c4205fb3;
                                i5 = i6;
                                c1590Ph3 = c1590Ph5;
                                c4205fb2 = c4205fb5;
                            } else {
                                C1590Ph0 c1590Ph10 = c1590Ph2;
                                c4205fb2 = c4205fb1;
                                context4 = context3;
                                i5 = i3;
                                gb4 = gb3;
                                z2 = zD;
                                c1590Ph3 = c1590Ph10;
                            }
                            if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                                i7 = 1;
                            } else {
                                i7 = 0;
                            }
                            c1590Ph3.getClass();
                            c0447Eh0C = c(context4);
                            SharedPreferences sharedPreferences3 = context4.getSharedPreferences("maya_free_character", 0);
                            Context context8 = context4;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (i7 == 0 || !c0447Eh0C.a) {
                                enumC3872eL1 = enumC3872eL2;
                                ug2 = ug3;
                            } else {
                                enumC3872eL1 = enumC3872eL2;
                                str5 = "catalog_at";
                                ug2 = ug3;
                                long j = sharedPreferences3.getLong(str5, 0L);
                                if (j <= 0 || jCurrentTimeMillis < j || jCurrentTimeMillis - j >= 21600000) {
                                    C3456cn c3456cn = C3456cn.a;
                                    c0863Ih0.R = c1590Ph3;
                                    c0863Ih0.S = context8;
                                    c0863Ih0.T = str3;
                                    c0863Ih0.U = gb4;
                                    c0863Ih0.V = c4205fb2;
                                    c0863Ih0.W = c0447Eh0C;
                                    c0863Ih0.X = sharedPreferences3;
                                    c0863Ih0.Z = z2;
                                    c0863Ih0.a0 = i5;
                                    c0863Ih0.b0 = i7;
                                    c0863Ih0.c0 = jCurrentTimeMillis;
                                    c0863Ih0.e0 = 6;
                                    int i17 = i7;
                                    C1590Ph0 c1590Ph11 = c1590Ph3;
                                    objQ2 = AbstractC5030if3.h(AbstractC5651l00.b, new C3189bn(context8, null), c0863Ih0);
                                    if (objQ2 == xu3) {
                                        return xu3;
                                    }
                                    c1590Ph7 = c1590Ph11;
                                    context7 = context8;
                                    str6 = str3;
                                    sharedPreferences2 = sharedPreferences3;
                                    i10 = i17;
                                    if (!(objQ2 instanceof C2337Wm)) {
                                        sharedPreferences2.edit().putLong(str5, jCurrentTimeMillis).apply();
                                        do {
                                            c2544Yl2 = f;
                                            value = c2544Yl2.getValue();
                                        } while (!c2544Yl2.h(value, new Integer(((Number) value).intValue() + 1)));
                                    }
                                    i9 = i5;
                                    c0447Eh0 = c0447Eh0C;
                                    c4205fb4 = c4205fb2;
                                    c1590Ph6 = c1590Ph7;
                                    i8 = i10;
                                    str4 = str6;
                                    z4 = z2;
                                    sharedPreferences = sharedPreferences2;
                                    context6 = context7;
                                    c2129Um = C2129Um.a;
                                    C3456cn c3456cn2 = C3456cn.a;
                                    c0863Ih0.R = c1590Ph6;
                                    c0863Ih0.S = context6;
                                    c0863Ih0.T = str4;
                                    c0863Ih0.U = gb4;
                                    c0863Ih0.V = c4205fb4;
                                    c0863Ih0.W = c0447Eh0;
                                    c0863Ih0.X = sharedPreferences;
                                    c0863Ih0.Y = c2129Um;
                                    c0863Ih0.Z = z4;
                                    c0863Ih0.a0 = i9;
                                    c0863Ih0.b0 = i8;
                                    c0863Ih0.e0 = 7;
                                    objQ2 = c3456cn2.a(context6, c0863Ih0);
                                    if (objQ2 == xu3) {
                                        return xu3;
                                    }
                                    c2129Um.getClass();
                                    c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                                    if (c3724dn == null && AbstractC7740sn.e(AbstractC7740sn.d(context6, c3724dn))) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (c3724dn != null) {
                                        i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                                    } else {
                                        i11 = 0;
                                    }
                                    z6 = c4205fb4.T;
                                    if (i9 != 0) {
                                        z7 = true;
                                    } else {
                                        z7 = false;
                                    }
                                    if (c3724dn != null) {
                                        str7 = c3724dn.a;
                                    } else {
                                        str7 = null;
                                    }
                                    if (c3724dn != null) {
                                        c1590Ph6.getClass();
                                        try {
                                            usableSpace = context6.getFilesDir().getUsableSpace();
                                            break;
                                        } catch (Throwable unused) {
                                            usableSpace = 0;
                                        }
                                        i14 = c3724dn.k;
                                        xu = xu3;
                                        c0863Ih1 = c0863Ih0;
                                        if (i14 < 1) {
                                            i14 = 1;
                                        }
                                        if (usableSpace < ((long) i14) * 2097152) {
                                            z8 = false;
                                        }
                                        if (c3724dn == null && ((Set) C7205qn.d.getValue()).contains(c3724dn.a)) {
                                            z9 = true;
                                        } else {
                                            z9 = false;
                                        }
                                        if (i8 != 0) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        boolean z11 = c0447Eh0.a;
                                        if (CC2.a(gb4, enumC3872eL1)) {
                                            i12 = 2;
                                        } else if (z6) {
                                            i12 = 3;
                                        } else if (!z4 && !c4205fb4.X) {
                                            i12 = 4;
                                        } else if (z7) {
                                            i12 = 5;
                                        } else {
                                            i12 = 0;
                                        }
                                        if (i12 != 0) {
                                            c1694Qh0 = new C1694Qh0(false, i12);
                                        } else {
                                            if (str7 != null || AbstractC8011tn2.o(str7)) {
                                                i13 = 6;
                                            } else if (z5) {
                                                i13 = 7;
                                            } else if (i11 >= 1) {
                                                i13 = 8;
                                            } else if (!z8) {
                                                i13 = 9;
                                            } else if (z9) {
                                                i13 = 10;
                                            } else if (z10) {
                                                i13 = 11;
                                            } else if (z11) {
                                                i13 = c0447Eh0.b ? 13 : 1;
                                            } else {
                                                i13 = 12;
                                            }
                                            c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                                        }
                                        c1590Ph6.getClass();
                                        d(context6, c1694Qh0, c3724dn);
                                        if (c1694Qh0.a && c3724dn != null) {
                                            c0863Ih2 = c0863Ih1;
                                            c0863Ih2.R = null;
                                            c0863Ih2.S = null;
                                            c0863Ih2.T = null;
                                            c0863Ih2.U = null;
                                            c0863Ih2.V = null;
                                            c0863Ih2.W = null;
                                            c0863Ih2.X = null;
                                            c0863Ih2.Y = null;
                                            c0863Ih2.e0 = 8;
                                            xu2 = xu;
                                            if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                                return xu2;
                                            }
                                        }
                                        return ug2;
                                    }
                                    c0863Ih1 = c0863Ih0;
                                    xu = xu3;
                                    z8 = true;
                                    if (c3724dn == null) {
                                        z9 = false;
                                    } else {
                                        z9 = false;
                                    }
                                    if (i8 != 0) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    boolean z12 = c0447Eh0.a;
                                    if (CC2.a(gb4, enumC3872eL1)) {
                                        i12 = 2;
                                    } else if (z6) {
                                        i12 = 3;
                                    } else if (!z4) {
                                        if (z7) {
                                            i12 = 5;
                                        } else {
                                            i12 = 0;
                                        }
                                    } else if (z7) {
                                        i12 = 5;
                                    } else {
                                        i12 = 0;
                                    }
                                    if (i12 != 0) {
                                        c1694Qh0 = new C1694Qh0(false, i12);
                                    } else {
                                        if (str7 != null) {
                                            i13 = 6;
                                        } else {
                                            i13 = 6;
                                        }
                                        c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                                    }
                                    c1590Ph6.getClass();
                                    d(context6, c1694Qh0, c3724dn);
                                    if (c1694Qh0.a) {
                                        c0863Ih2 = c0863Ih1;
                                        c0863Ih2.R = null;
                                        c0863Ih2.S = null;
                                        c0863Ih2.T = null;
                                        c0863Ih2.U = null;
                                        c0863Ih2.V = null;
                                        c0863Ih2.W = null;
                                        c0863Ih2.X = null;
                                        c0863Ih2.Y = null;
                                        c0863Ih2.e0 = 8;
                                        xu2 = xu;
                                        if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                            return xu2;
                                        }
                                    }
                                    return ug2;
                                }
                            }
                            i8 = i7;
                            i9 = i5;
                            c0447Eh0 = c0447Eh0C;
                            c4205fb4 = c4205fb2;
                            c1590Ph6 = c1590Ph3;
                            str4 = str3;
                            context6 = context8;
                            boolean z13 = z2;
                            sharedPreferences = sharedPreferences3;
                            z4 = z13;
                            c2129Um = C2129Um.a;
                            C3456cn c3456cn3 = C3456cn.a;
                            c0863Ih0.R = c1590Ph6;
                            c0863Ih0.S = context6;
                            c0863Ih0.T = str4;
                            c0863Ih0.U = gb4;
                            c0863Ih0.V = c4205fb4;
                            c0863Ih0.W = c0447Eh0;
                            c0863Ih0.X = sharedPreferences;
                            c0863Ih0.Y = c2129Um;
                            c0863Ih0.Z = z4;
                            c0863Ih0.a0 = i9;
                            c0863Ih0.b0 = i8;
                            c0863Ih0.e0 = 7;
                            objQ2 = c3456cn3.a(context6, c0863Ih0);
                            if (objQ2 == xu3) {
                                return xu3;
                            }
                            c2129Um.getClass();
                            c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                            if (c3724dn == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (c3724dn != null) {
                                i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                            } else {
                                i11 = 0;
                            }
                            z6 = c4205fb4.T;
                            if (i9 != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (c3724dn != null) {
                                str7 = c3724dn.a;
                            } else {
                                str7 = null;
                            }
                            if (c3724dn != null) {
                                c1590Ph6.getClass();
                                usableSpace = context6.getFilesDir().getUsableSpace();
                                i14 = c3724dn.k;
                                xu = xu3;
                                c0863Ih1 = c0863Ih0;
                                if (i14 < 1) {
                                    i14 = 1;
                                }
                                if (usableSpace < ((long) i14) * 2097152) {
                                    z8 = false;
                                }
                                if (c3724dn == null) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (i8 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                boolean z14 = c0447Eh0.a;
                                if (CC2.a(gb4, enumC3872eL1)) {
                                    i12 = 2;
                                } else if (z6) {
                                    i12 = 3;
                                } else if (!z4) {
                                    if (z7) {
                                        i12 = 5;
                                    } else {
                                        i12 = 0;
                                    }
                                } else if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 != 0) {
                                    c1694Qh0 = new C1694Qh0(false, i12);
                                } else {
                                    if (str7 != null) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                    }
                                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                                }
                                c1590Ph6.getClass();
                                d(context6, c1694Qh0, c3724dn);
                                if (c1694Qh0.a) {
                                    c0863Ih2 = c0863Ih1;
                                    c0863Ih2.R = null;
                                    c0863Ih2.S = null;
                                    c0863Ih2.T = null;
                                    c0863Ih2.U = null;
                                    c0863Ih2.V = null;
                                    c0863Ih2.W = null;
                                    c0863Ih2.X = null;
                                    c0863Ih2.Y = null;
                                    c0863Ih2.e0 = 8;
                                    xu2 = xu;
                                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                        return xu2;
                                    }
                                }
                                return ug2;
                            }
                            c0863Ih1 = c0863Ih0;
                            xu = xu3;
                            z8 = true;
                            if (c3724dn == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (i8 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            boolean z15 = c0447Eh0.a;
                            if (CC2.a(gb4, enumC3872eL1)) {
                                i12 = 2;
                            } else if (z6) {
                                i12 = 3;
                            } else if (!z4) {
                                if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                            } else if (z7) {
                                i12 = 5;
                            } else {
                                i12 = 0;
                            }
                            if (i12 != 0) {
                                c1694Qh0 = new C1694Qh0(false, i12);
                            } else {
                                if (str7 != null) {
                                    i13 = 6;
                                } else {
                                    i13 = 6;
                                }
                                c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                            }
                            c1590Ph6.getClass();
                            d(context6, c1694Qh0, c3724dn);
                            if (c1694Qh0.a) {
                                c0863Ih2 = c0863Ih1;
                                c0863Ih2.R = null;
                                c0863Ih2.S = null;
                                c0863Ih2.T = null;
                                c0863Ih2.U = null;
                                c0863Ih2.V = null;
                                c0863Ih2.W = null;
                                c0863Ih2.X = null;
                                c0863Ih2.Y = null;
                                c0863Ih2.e0 = 8;
                                xu2 = xu;
                                if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                    return xu2;
                                }
                            }
                            return ug2;
                        }
                        d(context3, new C1694Qh0(false, i4), null);
                    }
                }
                return ug3;
            case 1:
                str2 = c0863Ih0.T;
                Context context9 = c0863Ih0.S;
                c1590Ph0 = c0863Ih0.R;
                Gg3.i(objQ2);
                context2 = context9;
                wm0V = WM0.w.v(context2);
                C1278Mh0 c1278Mh1 = new C1278Mh0(wm0V, null);
                c0863Ih0.R = c1590Ph0;
                c0863Ih0.S = context2;
                c0863Ih0.T = str2;
                c0863Ih0.U = wm0V;
                c0863Ih0.e0 = 2;
                objQ = AbstractC6885pb3.q(20000L, c1278Mh1, c0863Ih0);
                if (objQ == xu3) {
                    return xu3;
                }
                C1590Ph0 c1590Ph12 = c1590Ph0;
                context3 = context2;
                objQ2 = objQ;
                c1590Ph1 = c1590Ph12;
                xm0 = (XM0) objQ2;
                if (xm0 != null) {
                    C1486Oh0 c1486Oh1 = new C1486Oh0(wm0V, null);
                    c0863Ih0.R = c1590Ph1;
                    c0863Ih0.S = context3;
                    c0863Ih0.T = str2;
                    c0863Ih0.U = null;
                    i = 3;
                    c0863Ih0.e0 = 3;
                    objQ2 = AbstractC6885pb3.q(1500L, c1486Oh1, c0863Ih0);
                    if (objQ2 == xu3) {
                        return xu3;
                    }
                    gb2 = (GB2) objQ2;
                    if (gb2 != null) {
                        S72 s72D2 = S72.g.d(context3);
                        c0863Ih0.R = c1590Ph1;
                        c0863Ih0.S = context3;
                        c0863Ih0.T = str2;
                        c0863Ih0.U = gb2;
                        i2 = 4;
                        c0863Ih0.e0 = 4;
                        objD = AbstractC7301r83.d(s72D2.f, c0863Ih0);
                        if (objD == xu3) {
                            return xu3;
                        }
                        c1590Ph2 = c1590Ph1;
                        gb3 = gb2;
                        objQ2 = objD;
                        str3 = str2;
                        c4205fb1 = (C4205fb1) objQ2;
                        zD = AbstractC6384ni3.d(context3);
                        i3 = !Ke3.c(context3).b() ? 1 : 0;
                        z = c4205fb1.T;
                        if (CC2.a(gb3, enumC3872eL2)) {
                            i4 = 2;
                        } else if (z) {
                            i4 = i;
                        } else if (!zD) {
                            if (i3 != 0) {
                                i4 = 5;
                            } else {
                                i4 = 0;
                            }
                        } else if (i3 != 0) {
                            i4 = 5;
                        } else {
                            i4 = 0;
                        }
                        if (i4 != 0) {
                            if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                                c1071Kh0 = new C1071Kh0(2, null);
                                c0863Ih0.R = c1590Ph2;
                                c0863Ih0.S = context3;
                                c0863Ih0.T = str3;
                                c0863Ih0.U = gb3;
                                c0863Ih0.V = c4205fb1;
                                c0863Ih0.Z = zD;
                                c0863Ih0.a0 = i3;
                                c0863Ih0.e0 = 5;
                                c1590Ph4 = c1590Ph2;
                                if (AbstractC6885pb3.q(30000L, c1071Kh0, c0863Ih0) == xu3) {
                                    return xu3;
                                }
                                context5 = context3;
                                c1590Ph5 = c1590Ph4;
                                c4205fb3 = c4205fb1;
                                z3 = zD;
                                i6 = i3;
                                gb4 = gb3;
                                context4 = context5;
                                z2 = z3;
                                C4205fb1 c4205fb6 = c4205fb3;
                                i5 = i6;
                                c1590Ph3 = c1590Ph5;
                                c4205fb2 = c4205fb6;
                            } else {
                                C1590Ph0 c1590Ph13 = c1590Ph2;
                                c4205fb2 = c4205fb1;
                                context4 = context3;
                                i5 = i3;
                                gb4 = gb3;
                                z2 = zD;
                                c1590Ph3 = c1590Ph13;
                            }
                            if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                                i7 = 1;
                            } else {
                                i7 = 0;
                            }
                            c1590Ph3.getClass();
                            c0447Eh0C = c(context4);
                            SharedPreferences sharedPreferences4 = context4.getSharedPreferences("maya_free_character", 0);
                            Context context10 = context4;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (i7 == 0) {
                                enumC3872eL1 = enumC3872eL2;
                                ug2 = ug3;
                            } else {
                                enumC3872eL1 = enumC3872eL2;
                                ug2 = ug3;
                            }
                            i8 = i7;
                            i9 = i5;
                            c0447Eh0 = c0447Eh0C;
                            c4205fb4 = c4205fb2;
                            c1590Ph6 = c1590Ph3;
                            str4 = str3;
                            context6 = context10;
                            boolean z16 = z2;
                            sharedPreferences = sharedPreferences4;
                            z4 = z16;
                            c2129Um = C2129Um.a;
                            C3456cn c3456cn4 = C3456cn.a;
                            c0863Ih0.R = c1590Ph6;
                            c0863Ih0.S = context6;
                            c0863Ih0.T = str4;
                            c0863Ih0.U = gb4;
                            c0863Ih0.V = c4205fb4;
                            c0863Ih0.W = c0447Eh0;
                            c0863Ih0.X = sharedPreferences;
                            c0863Ih0.Y = c2129Um;
                            c0863Ih0.Z = z4;
                            c0863Ih0.a0 = i9;
                            c0863Ih0.b0 = i8;
                            c0863Ih0.e0 = 7;
                            objQ2 = c3456cn4.a(context6, c0863Ih0);
                            if (objQ2 == xu3) {
                                return xu3;
                            }
                            c2129Um.getClass();
                            c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                            if (c3724dn == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (c3724dn != null) {
                                i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                            } else {
                                i11 = 0;
                            }
                            z6 = c4205fb4.T;
                            if (i9 != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (c3724dn != null) {
                                str7 = c3724dn.a;
                            } else {
                                str7 = null;
                            }
                            if (c3724dn != null) {
                                c1590Ph6.getClass();
                                usableSpace = context6.getFilesDir().getUsableSpace();
                                i14 = c3724dn.k;
                                xu = xu3;
                                c0863Ih1 = c0863Ih0;
                                if (i14 < 1) {
                                    i14 = 1;
                                }
                                if (usableSpace < ((long) i14) * 2097152) {
                                    z8 = false;
                                }
                                if (c3724dn == null) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (i8 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                boolean z17 = c0447Eh0.a;
                                if (CC2.a(gb4, enumC3872eL1)) {
                                    i12 = 2;
                                } else if (z6) {
                                    i12 = 3;
                                } else if (!z4) {
                                    if (z7) {
                                        i12 = 5;
                                    } else {
                                        i12 = 0;
                                    }
                                } else if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 != 0) {
                                    c1694Qh0 = new C1694Qh0(false, i12);
                                } else {
                                    if (str7 != null) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                    }
                                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                                }
                                c1590Ph6.getClass();
                                d(context6, c1694Qh0, c3724dn);
                                if (c1694Qh0.a) {
                                    c0863Ih2 = c0863Ih1;
                                    c0863Ih2.R = null;
                                    c0863Ih2.S = null;
                                    c0863Ih2.T = null;
                                    c0863Ih2.U = null;
                                    c0863Ih2.V = null;
                                    c0863Ih2.W = null;
                                    c0863Ih2.X = null;
                                    c0863Ih2.Y = null;
                                    c0863Ih2.e0 = 8;
                                    xu2 = xu;
                                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                        return xu2;
                                    }
                                }
                                return ug2;
                            }
                            c0863Ih1 = c0863Ih0;
                            xu = xu3;
                            z8 = true;
                            if (c3724dn == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (i8 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            boolean z18 = c0447Eh0.a;
                            if (CC2.a(gb4, enumC3872eL1)) {
                                i12 = 2;
                            } else if (z6) {
                                i12 = 3;
                            } else if (!z4) {
                                if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                            } else if (z7) {
                                i12 = 5;
                            } else {
                                i12 = 0;
                            }
                            if (i12 != 0) {
                                c1694Qh0 = new C1694Qh0(false, i12);
                            } else {
                                if (str7 != null) {
                                    i13 = 6;
                                } else {
                                    i13 = 6;
                                }
                                c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                            }
                            c1590Ph6.getClass();
                            d(context6, c1694Qh0, c3724dn);
                            if (c1694Qh0.a) {
                                c0863Ih2 = c0863Ih1;
                                c0863Ih2.R = null;
                                c0863Ih2.S = null;
                                c0863Ih2.T = null;
                                c0863Ih2.U = null;
                                c0863Ih2.V = null;
                                c0863Ih2.W = null;
                                c0863Ih2.X = null;
                                c0863Ih2.Y = null;
                                c0863Ih2.e0 = 8;
                                xu2 = xu;
                                if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                    return xu2;
                                }
                            }
                            return ug2;
                        }
                        d(context3, new C1694Qh0(false, i4), null);
                    }
                }
                return ug3;
            case 2:
                WM0 wm0 = (WM0) c0863Ih0.U;
                String str8 = c0863Ih0.T;
                context3 = c0863Ih0.S;
                c1590Ph1 = c0863Ih0.R;
                Gg3.i(objQ2);
                wm0V = wm0;
                str2 = str8;
                xm0 = (XM0) objQ2;
                if (xm0 != null) {
                    C1486Oh0 c1486Oh2 = new C1486Oh0(wm0V, null);
                    c0863Ih0.R = c1590Ph1;
                    c0863Ih0.S = context3;
                    c0863Ih0.T = str2;
                    c0863Ih0.U = null;
                    i = 3;
                    c0863Ih0.e0 = 3;
                    objQ2 = AbstractC6885pb3.q(1500L, c1486Oh2, c0863Ih0);
                    if (objQ2 == xu3) {
                        return xu3;
                    }
                    gb2 = (GB2) objQ2;
                    if (gb2 != null) {
                        S72 s72D3 = S72.g.d(context3);
                        c0863Ih0.R = c1590Ph1;
                        c0863Ih0.S = context3;
                        c0863Ih0.T = str2;
                        c0863Ih0.U = gb2;
                        i2 = 4;
                        c0863Ih0.e0 = 4;
                        objD = AbstractC7301r83.d(s72D3.f, c0863Ih0);
                        if (objD == xu3) {
                            return xu3;
                        }
                        c1590Ph2 = c1590Ph1;
                        gb3 = gb2;
                        objQ2 = objD;
                        str3 = str2;
                        c4205fb1 = (C4205fb1) objQ2;
                        zD = AbstractC6384ni3.d(context3);
                        i3 = !Ke3.c(context3).b() ? 1 : 0;
                        z = c4205fb1.T;
                        if (CC2.a(gb3, enumC3872eL2)) {
                            i4 = 2;
                        } else if (z) {
                            i4 = i;
                        } else if (!zD) {
                            if (i3 != 0) {
                                i4 = 5;
                            } else {
                                i4 = 0;
                            }
                        } else if (i3 != 0) {
                            i4 = 5;
                        } else {
                            i4 = 0;
                        }
                        if (i4 != 0) {
                            if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                                c1071Kh0 = new C1071Kh0(2, null);
                                c0863Ih0.R = c1590Ph2;
                                c0863Ih0.S = context3;
                                c0863Ih0.T = str3;
                                c0863Ih0.U = gb3;
                                c0863Ih0.V = c4205fb1;
                                c0863Ih0.Z = zD;
                                c0863Ih0.a0 = i3;
                                c0863Ih0.e0 = 5;
                                c1590Ph4 = c1590Ph2;
                                if (AbstractC6885pb3.q(30000L, c1071Kh0, c0863Ih0) == xu3) {
                                    return xu3;
                                }
                                context5 = context3;
                                c1590Ph5 = c1590Ph4;
                                c4205fb3 = c4205fb1;
                                z3 = zD;
                                i6 = i3;
                                gb4 = gb3;
                                context4 = context5;
                                z2 = z3;
                                C4205fb1 c4205fb7 = c4205fb3;
                                i5 = i6;
                                c1590Ph3 = c1590Ph5;
                                c4205fb2 = c4205fb7;
                            } else {
                                C1590Ph0 c1590Ph14 = c1590Ph2;
                                c4205fb2 = c4205fb1;
                                context4 = context3;
                                i5 = i3;
                                gb4 = gb3;
                                z2 = zD;
                                c1590Ph3 = c1590Ph14;
                            }
                            if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                                i7 = 1;
                            } else {
                                i7 = 0;
                            }
                            c1590Ph3.getClass();
                            c0447Eh0C = c(context4);
                            SharedPreferences sharedPreferences5 = context4.getSharedPreferences("maya_free_character", 0);
                            Context context11 = context4;
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (i7 == 0) {
                                enumC3872eL1 = enumC3872eL2;
                                ug2 = ug3;
                            } else {
                                enumC3872eL1 = enumC3872eL2;
                                ug2 = ug3;
                            }
                            i8 = i7;
                            i9 = i5;
                            c0447Eh0 = c0447Eh0C;
                            c4205fb4 = c4205fb2;
                            c1590Ph6 = c1590Ph3;
                            str4 = str3;
                            context6 = context11;
                            boolean z19 = z2;
                            sharedPreferences = sharedPreferences5;
                            z4 = z19;
                            c2129Um = C2129Um.a;
                            C3456cn c3456cn5 = C3456cn.a;
                            c0863Ih0.R = c1590Ph6;
                            c0863Ih0.S = context6;
                            c0863Ih0.T = str4;
                            c0863Ih0.U = gb4;
                            c0863Ih0.V = c4205fb4;
                            c0863Ih0.W = c0447Eh0;
                            c0863Ih0.X = sharedPreferences;
                            c0863Ih0.Y = c2129Um;
                            c0863Ih0.Z = z4;
                            c0863Ih0.a0 = i9;
                            c0863Ih0.b0 = i8;
                            c0863Ih0.e0 = 7;
                            objQ2 = c3456cn5.a(context6, c0863Ih0);
                            if (objQ2 == xu3) {
                                return xu3;
                            }
                            c2129Um.getClass();
                            c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                            if (c3724dn == null) {
                                z5 = false;
                            } else {
                                z5 = false;
                            }
                            if (c3724dn != null) {
                                i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                            } else {
                                i11 = 0;
                            }
                            z6 = c4205fb4.T;
                            if (i9 != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (c3724dn != null) {
                                str7 = c3724dn.a;
                            } else {
                                str7 = null;
                            }
                            if (c3724dn != null) {
                                c1590Ph6.getClass();
                                usableSpace = context6.getFilesDir().getUsableSpace();
                                i14 = c3724dn.k;
                                xu = xu3;
                                c0863Ih1 = c0863Ih0;
                                if (i14 < 1) {
                                    i14 = 1;
                                }
                                if (usableSpace < ((long) i14) * 2097152) {
                                    z8 = false;
                                }
                                if (c3724dn == null) {
                                    z9 = false;
                                } else {
                                    z9 = false;
                                }
                                if (i8 != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                boolean z110 = c0447Eh0.a;
                                if (CC2.a(gb4, enumC3872eL1)) {
                                    i12 = 2;
                                } else if (z6) {
                                    i12 = 3;
                                } else if (!z4) {
                                    if (z7) {
                                        i12 = 5;
                                    } else {
                                        i12 = 0;
                                    }
                                } else if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                                if (i12 != 0) {
                                    c1694Qh0 = new C1694Qh0(false, i12);
                                } else {
                                    if (str7 != null) {
                                        i13 = 6;
                                    } else {
                                        i13 = 6;
                                    }
                                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                                }
                                c1590Ph6.getClass();
                                d(context6, c1694Qh0, c3724dn);
                                if (c1694Qh0.a) {
                                    c0863Ih2 = c0863Ih1;
                                    c0863Ih2.R = null;
                                    c0863Ih2.S = null;
                                    c0863Ih2.T = null;
                                    c0863Ih2.U = null;
                                    c0863Ih2.V = null;
                                    c0863Ih2.W = null;
                                    c0863Ih2.X = null;
                                    c0863Ih2.Y = null;
                                    c0863Ih2.e0 = 8;
                                    xu2 = xu;
                                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                        return xu2;
                                    }
                                }
                                return ug2;
                            }
                            c0863Ih1 = c0863Ih0;
                            xu = xu3;
                            z8 = true;
                            if (c3724dn == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (i8 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            boolean z111 = c0447Eh0.a;
                            if (CC2.a(gb4, enumC3872eL1)) {
                                i12 = 2;
                            } else if (z6) {
                                i12 = 3;
                            } else if (!z4) {
                                if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                            } else if (z7) {
                                i12 = 5;
                            } else {
                                i12 = 0;
                            }
                            if (i12 != 0) {
                                c1694Qh0 = new C1694Qh0(false, i12);
                            } else {
                                if (str7 != null) {
                                    i13 = 6;
                                } else {
                                    i13 = 6;
                                }
                                c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                            }
                            c1590Ph6.getClass();
                            d(context6, c1694Qh0, c3724dn);
                            if (c1694Qh0.a) {
                                c0863Ih2 = c0863Ih1;
                                c0863Ih2.R = null;
                                c0863Ih2.S = null;
                                c0863Ih2.T = null;
                                c0863Ih2.U = null;
                                c0863Ih2.V = null;
                                c0863Ih2.W = null;
                                c0863Ih2.X = null;
                                c0863Ih2.Y = null;
                                c0863Ih2.e0 = 8;
                                xu2 = xu;
                                if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                    return xu2;
                                }
                            }
                            return ug2;
                        }
                        d(context3, new C1694Qh0(false, i4), null);
                    }
                }
                return ug3;
            case 3:
                str2 = c0863Ih0.T;
                Context context12 = c0863Ih0.S;
                C1590Ph0 c1590Ph15 = c0863Ih0.R;
                Gg3.i(objQ2);
                c1590Ph1 = c1590Ph15;
                context3 = context12;
                i = 3;
                gb2 = (GB2) objQ2;
                if (gb2 != null) {
                    S72 s72D4 = S72.g.d(context3);
                    c0863Ih0.R = c1590Ph1;
                    c0863Ih0.S = context3;
                    c0863Ih0.T = str2;
                    c0863Ih0.U = gb2;
                    i2 = 4;
                    c0863Ih0.e0 = 4;
                    objD = AbstractC7301r83.d(s72D4.f, c0863Ih0);
                    if (objD == xu3) {
                        return xu3;
                    }
                    c1590Ph2 = c1590Ph1;
                    gb3 = gb2;
                    objQ2 = objD;
                    str3 = str2;
                    c4205fb1 = (C4205fb1) objQ2;
                    zD = AbstractC6384ni3.d(context3);
                    i3 = !Ke3.c(context3).b() ? 1 : 0;
                    z = c4205fb1.T;
                    if (CC2.a(gb3, enumC3872eL2)) {
                        i4 = 2;
                    } else if (z) {
                        i4 = i;
                    } else if (!zD) {
                        if (i3 != 0) {
                            i4 = 5;
                        } else {
                            i4 = 0;
                        }
                    } else if (i3 != 0) {
                        i4 = 5;
                    } else {
                        i4 = 0;
                    }
                    if (i4 != 0) {
                        if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                            c1071Kh0 = new C1071Kh0(2, null);
                            c0863Ih0.R = c1590Ph2;
                            c0863Ih0.S = context3;
                            c0863Ih0.T = str3;
                            c0863Ih0.U = gb3;
                            c0863Ih0.V = c4205fb1;
                            c0863Ih0.Z = zD;
                            c0863Ih0.a0 = i3;
                            c0863Ih0.e0 = 5;
                            c1590Ph4 = c1590Ph2;
                            if (AbstractC6885pb3.q(30000L, c1071Kh0, c0863Ih0) == xu3) {
                                return xu3;
                            }
                            context5 = context3;
                            c1590Ph5 = c1590Ph4;
                            c4205fb3 = c4205fb1;
                            z3 = zD;
                            i6 = i3;
                            gb4 = gb3;
                            context4 = context5;
                            z2 = z3;
                            C4205fb1 c4205fb8 = c4205fb3;
                            i5 = i6;
                            c1590Ph3 = c1590Ph5;
                            c4205fb2 = c4205fb8;
                        } else {
                            C1590Ph0 c1590Ph16 = c1590Ph2;
                            c4205fb2 = c4205fb1;
                            context4 = context3;
                            i5 = i3;
                            gb4 = gb3;
                            z2 = zD;
                            c1590Ph3 = c1590Ph16;
                        }
                        if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                            i7 = 1;
                        } else {
                            i7 = 0;
                        }
                        c1590Ph3.getClass();
                        c0447Eh0C = c(context4);
                        SharedPreferences sharedPreferences6 = context4.getSharedPreferences("maya_free_character", 0);
                        Context context13 = context4;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (i7 == 0) {
                            enumC3872eL1 = enumC3872eL2;
                            ug2 = ug3;
                        } else {
                            enumC3872eL1 = enumC3872eL2;
                            ug2 = ug3;
                        }
                        i8 = i7;
                        i9 = i5;
                        c0447Eh0 = c0447Eh0C;
                        c4205fb4 = c4205fb2;
                        c1590Ph6 = c1590Ph3;
                        str4 = str3;
                        context6 = context13;
                        boolean z112 = z2;
                        sharedPreferences = sharedPreferences6;
                        z4 = z112;
                        c2129Um = C2129Um.a;
                        C3456cn c3456cn6 = C3456cn.a;
                        c0863Ih0.R = c1590Ph6;
                        c0863Ih0.S = context6;
                        c0863Ih0.T = str4;
                        c0863Ih0.U = gb4;
                        c0863Ih0.V = c4205fb4;
                        c0863Ih0.W = c0447Eh0;
                        c0863Ih0.X = sharedPreferences;
                        c0863Ih0.Y = c2129Um;
                        c0863Ih0.Z = z4;
                        c0863Ih0.a0 = i9;
                        c0863Ih0.b0 = i8;
                        c0863Ih0.e0 = 7;
                        objQ2 = c3456cn6.a(context6, c0863Ih0);
                        if (objQ2 == xu3) {
                            return xu3;
                        }
                        c2129Um.getClass();
                        c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                        if (c3724dn == null) {
                            z5 = false;
                        } else {
                            z5 = false;
                        }
                        if (c3724dn != null) {
                            i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                        } else {
                            i11 = 0;
                        }
                        z6 = c4205fb4.T;
                        if (i9 != 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (c3724dn != null) {
                            str7 = c3724dn.a;
                        } else {
                            str7 = null;
                        }
                        if (c3724dn != null) {
                            c1590Ph6.getClass();
                            usableSpace = context6.getFilesDir().getUsableSpace();
                            i14 = c3724dn.k;
                            xu = xu3;
                            c0863Ih1 = c0863Ih0;
                            if (i14 < 1) {
                                i14 = 1;
                            }
                            if (usableSpace < ((long) i14) * 2097152) {
                                z8 = false;
                            }
                            if (c3724dn == null) {
                                z9 = false;
                            } else {
                                z9 = false;
                            }
                            if (i8 != 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            boolean z113 = c0447Eh0.a;
                            if (CC2.a(gb4, enumC3872eL1)) {
                                i12 = 2;
                            } else if (z6) {
                                i12 = 3;
                            } else if (!z4) {
                                if (z7) {
                                    i12 = 5;
                                } else {
                                    i12 = 0;
                                }
                            } else if (z7) {
                                i12 = 5;
                            } else {
                                i12 = 0;
                            }
                            if (i12 != 0) {
                                c1694Qh0 = new C1694Qh0(false, i12);
                            } else {
                                if (str7 != null) {
                                    i13 = 6;
                                } else {
                                    i13 = 6;
                                }
                                c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                            }
                            c1590Ph6.getClass();
                            d(context6, c1694Qh0, c3724dn);
                            if (c1694Qh0.a) {
                                c0863Ih2 = c0863Ih1;
                                c0863Ih2.R = null;
                                c0863Ih2.S = null;
                                c0863Ih2.T = null;
                                c0863Ih2.U = null;
                                c0863Ih2.V = null;
                                c0863Ih2.W = null;
                                c0863Ih2.X = null;
                                c0863Ih2.Y = null;
                                c0863Ih2.e0 = 8;
                                xu2 = xu;
                                if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                    return xu2;
                                }
                            }
                            return ug2;
                        }
                        c0863Ih1 = c0863Ih0;
                        xu = xu3;
                        z8 = true;
                        if (c3724dn == null) {
                            z9 = false;
                        } else {
                            z9 = false;
                        }
                        if (i8 != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean z114 = c0447Eh0.a;
                        if (CC2.a(gb4, enumC3872eL1)) {
                            i12 = 2;
                        } else if (z6) {
                            i12 = 3;
                        } else if (!z4) {
                            if (z7) {
                                i12 = 5;
                            } else {
                                i12 = 0;
                            }
                        } else if (z7) {
                            i12 = 5;
                        } else {
                            i12 = 0;
                        }
                        if (i12 != 0) {
                            c1694Qh0 = new C1694Qh0(false, i12);
                        } else {
                            if (str7 != null) {
                                i13 = 6;
                            } else {
                                i13 = 6;
                            }
                            c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                        }
                        c1590Ph6.getClass();
                        d(context6, c1694Qh0, c3724dn);
                        if (c1694Qh0.a) {
                            c0863Ih2 = c0863Ih1;
                            c0863Ih2.R = null;
                            c0863Ih2.S = null;
                            c0863Ih2.T = null;
                            c0863Ih2.U = null;
                            c0863Ih2.V = null;
                            c0863Ih2.W = null;
                            c0863Ih2.X = null;
                            c0863Ih2.Y = null;
                            c0863Ih2.e0 = 8;
                            xu2 = xu;
                            if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                                return xu2;
                            }
                        }
                        return ug2;
                    }
                    d(context3, new C1694Qh0(false, i4), null);
                }
                return ug3;
            case 4:
                GB2 gb5 = (GB2) c0863Ih0.U;
                String str9 = c0863Ih0.T;
                context3 = c0863Ih0.S;
                C1590Ph0 c1590Ph17 = c0863Ih0.R;
                Gg3.i(objQ2);
                str3 = str9;
                c1590Ph2 = c1590Ph17;
                i = 3;
                i2 = 4;
                gb3 = gb5;
                c4205fb1 = (C4205fb1) objQ2;
                zD = AbstractC6384ni3.d(context3);
                i3 = !Ke3.c(context3).b() ? 1 : 0;
                z = c4205fb1.T;
                if (CC2.a(gb3, enumC3872eL2)) {
                    i4 = 2;
                } else if (z) {
                    i4 = i;
                } else if (!zD) {
                    if (i3 != 0) {
                        i4 = 5;
                    } else {
                        i4 = 0;
                    }
                } else if (i3 != 0) {
                    i4 = 5;
                } else {
                    i4 = 0;
                }
                if (i4 != 0) {
                    d(context3, new C1694Qh0(false, i4), null);
                    return ug3;
                }
                if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                    c1071Kh0 = new C1071Kh0(2, null);
                    c0863Ih0.R = c1590Ph2;
                    c0863Ih0.S = context3;
                    c0863Ih0.T = str3;
                    c0863Ih0.U = gb3;
                    c0863Ih0.V = c4205fb1;
                    c0863Ih0.Z = zD;
                    c0863Ih0.a0 = i3;
                    c0863Ih0.e0 = 5;
                    c1590Ph4 = c1590Ph2;
                    if (AbstractC6885pb3.q(30000L, c1071Kh0, c0863Ih0) == xu3) {
                        return xu3;
                    }
                    context5 = context3;
                    c1590Ph5 = c1590Ph4;
                    c4205fb3 = c4205fb1;
                    z3 = zD;
                    i6 = i3;
                    gb4 = gb3;
                    context4 = context5;
                    z2 = z3;
                    C4205fb1 c4205fb9 = c4205fb3;
                    i5 = i6;
                    c1590Ph3 = c1590Ph5;
                    c4205fb2 = c4205fb9;
                } else {
                    C1590Ph0 c1590Ph18 = c1590Ph2;
                    c4205fb2 = c4205fb1;
                    context4 = context3;
                    i5 = i3;
                    gb4 = gb3;
                    z2 = zD;
                    c1590Ph3 = c1590Ph18;
                }
                if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                    i7 = 1;
                } else {
                    i7 = 0;
                }
                c1590Ph3.getClass();
                c0447Eh0C = c(context4);
                SharedPreferences sharedPreferences7 = context4.getSharedPreferences("maya_free_character", 0);
                Context context14 = context4;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (i7 == 0) {
                    enumC3872eL1 = enumC3872eL2;
                    ug2 = ug3;
                } else {
                    enumC3872eL1 = enumC3872eL2;
                    ug2 = ug3;
                }
                i8 = i7;
                i9 = i5;
                c0447Eh0 = c0447Eh0C;
                c4205fb4 = c4205fb2;
                c1590Ph6 = c1590Ph3;
                str4 = str3;
                context6 = context14;
                boolean z115 = z2;
                sharedPreferences = sharedPreferences7;
                z4 = z115;
                c2129Um = C2129Um.a;
                C3456cn c3456cn7 = C3456cn.a;
                c0863Ih0.R = c1590Ph6;
                c0863Ih0.S = context6;
                c0863Ih0.T = str4;
                c0863Ih0.U = gb4;
                c0863Ih0.V = c4205fb4;
                c0863Ih0.W = c0447Eh0;
                c0863Ih0.X = sharedPreferences;
                c0863Ih0.Y = c2129Um;
                c0863Ih0.Z = z4;
                c0863Ih0.a0 = i9;
                c0863Ih0.b0 = i8;
                c0863Ih0.e0 = 7;
                objQ2 = c3456cn7.a(context6, c0863Ih0);
                if (objQ2 == xu3) {
                    return xu3;
                }
                c2129Um.getClass();
                c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                if (c3724dn == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (c3724dn != null) {
                    i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                } else {
                    i11 = 0;
                }
                z6 = c4205fb4.T;
                if (i9 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c3724dn != null) {
                    str7 = c3724dn.a;
                } else {
                    str7 = null;
                }
                if (c3724dn != null) {
                    c1590Ph6.getClass();
                    usableSpace = context6.getFilesDir().getUsableSpace();
                    i14 = c3724dn.k;
                    xu = xu3;
                    c0863Ih1 = c0863Ih0;
                    if (i14 < 1) {
                        i14 = 1;
                    }
                    if (usableSpace < ((long) i14) * 2097152) {
                        z8 = false;
                    }
                    if (c3724dn == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (i8 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z116 = c0447Eh0.a;
                    if (CC2.a(gb4, enumC3872eL1)) {
                        i12 = 2;
                    } else if (z6) {
                        i12 = 3;
                    } else if (!z4) {
                        if (z7) {
                            i12 = 5;
                        } else {
                            i12 = 0;
                        }
                    } else if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                    if (i12 != 0) {
                        c1694Qh0 = new C1694Qh0(false, i12);
                    } else {
                        if (str7 != null) {
                            i13 = 6;
                        } else {
                            i13 = 6;
                        }
                        c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                    }
                    c1590Ph6.getClass();
                    d(context6, c1694Qh0, c3724dn);
                    if (c1694Qh0.a) {
                        c0863Ih2 = c0863Ih1;
                        c0863Ih2.R = null;
                        c0863Ih2.S = null;
                        c0863Ih2.T = null;
                        c0863Ih2.U = null;
                        c0863Ih2.V = null;
                        c0863Ih2.W = null;
                        c0863Ih2.X = null;
                        c0863Ih2.Y = null;
                        c0863Ih2.e0 = 8;
                        xu2 = xu;
                        if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                            return xu2;
                        }
                    }
                    return ug2;
                }
                c0863Ih1 = c0863Ih0;
                xu = xu3;
                z8 = true;
                if (c3724dn == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (i8 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z117 = c0447Eh0.a;
                if (CC2.a(gb4, enumC3872eL1)) {
                    i12 = 2;
                } else if (z6) {
                    i12 = 3;
                } else if (!z4) {
                    if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                } else if (z7) {
                    i12 = 5;
                } else {
                    i12 = 0;
                }
                if (i12 != 0) {
                    c1694Qh0 = new C1694Qh0(false, i12);
                } else {
                    if (str7 != null) {
                        i13 = 6;
                    } else {
                        i13 = 6;
                    }
                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                }
                c1590Ph6.getClass();
                d(context6, c1694Qh0, c3724dn);
                if (c1694Qh0.a) {
                    c0863Ih2 = c0863Ih1;
                    c0863Ih2.R = null;
                    c0863Ih2.S = null;
                    c0863Ih2.T = null;
                    c0863Ih2.U = null;
                    c0863Ih2.V = null;
                    c0863Ih2.W = null;
                    c0863Ih2.X = null;
                    c0863Ih2.Y = null;
                    c0863Ih2.e0 = 8;
                    xu2 = xu;
                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                        return xu2;
                    }
                }
                return ug2;
            case 5:
                i6 = c0863Ih0.a0;
                boolean z20 = c0863Ih0.Z;
                c4205fb3 = c0863Ih0.V;
                gb3 = (GB2) c0863Ih0.U;
                str3 = c0863Ih0.T;
                context5 = c0863Ih0.S;
                c1590Ph5 = c0863Ih0.R;
                Gg3.i(objQ2);
                z3 = z20;
                gb4 = gb3;
                context4 = context5;
                z2 = z3;
                C4205fb1 c4205fb10 = c4205fb3;
                i5 = i6;
                c1590Ph3 = c1590Ph5;
                c4205fb2 = c4205fb10;
                if (MayaForegroundService.i6.O.getValue() == enumC5004ia1) {
                    i7 = 1;
                } else {
                    i7 = 0;
                }
                c1590Ph3.getClass();
                c0447Eh0C = c(context4);
                SharedPreferences sharedPreferences8 = context4.getSharedPreferences("maya_free_character", 0);
                Context context15 = context4;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (i7 == 0) {
                    enumC3872eL1 = enumC3872eL2;
                    ug2 = ug3;
                } else {
                    enumC3872eL1 = enumC3872eL2;
                    ug2 = ug3;
                }
                i8 = i7;
                i9 = i5;
                c0447Eh0 = c0447Eh0C;
                c4205fb4 = c4205fb2;
                c1590Ph6 = c1590Ph3;
                str4 = str3;
                context6 = context15;
                boolean z118 = z2;
                sharedPreferences = sharedPreferences8;
                z4 = z118;
                c2129Um = C2129Um.a;
                C3456cn c3456cn8 = C3456cn.a;
                c0863Ih0.R = c1590Ph6;
                c0863Ih0.S = context6;
                c0863Ih0.T = str4;
                c0863Ih0.U = gb4;
                c0863Ih0.V = c4205fb4;
                c0863Ih0.W = c0447Eh0;
                c0863Ih0.X = sharedPreferences;
                c0863Ih0.Y = c2129Um;
                c0863Ih0.Z = z4;
                c0863Ih0.a0 = i9;
                c0863Ih0.b0 = i8;
                c0863Ih0.e0 = 7;
                objQ2 = c3456cn8.a(context6, c0863Ih0);
                if (objQ2 == xu3) {
                    return xu3;
                }
                c2129Um.getClass();
                c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                if (c3724dn == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (c3724dn != null) {
                    i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                } else {
                    i11 = 0;
                }
                z6 = c4205fb4.T;
                if (i9 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c3724dn != null) {
                    str7 = c3724dn.a;
                } else {
                    str7 = null;
                }
                if (c3724dn != null) {
                    c1590Ph6.getClass();
                    usableSpace = context6.getFilesDir().getUsableSpace();
                    i14 = c3724dn.k;
                    xu = xu3;
                    c0863Ih1 = c0863Ih0;
                    if (i14 < 1) {
                        i14 = 1;
                    }
                    if (usableSpace < ((long) i14) * 2097152) {
                        z8 = false;
                    }
                    if (c3724dn == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (i8 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z119 = c0447Eh0.a;
                    if (CC2.a(gb4, enumC3872eL1)) {
                        i12 = 2;
                    } else if (z6) {
                        i12 = 3;
                    } else if (!z4) {
                        if (z7) {
                            i12 = 5;
                        } else {
                            i12 = 0;
                        }
                    } else if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                    if (i12 != 0) {
                        c1694Qh0 = new C1694Qh0(false, i12);
                    } else {
                        if (str7 != null) {
                            i13 = 6;
                        } else {
                            i13 = 6;
                        }
                        c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                    }
                    c1590Ph6.getClass();
                    d(context6, c1694Qh0, c3724dn);
                    if (c1694Qh0.a) {
                        c0863Ih2 = c0863Ih1;
                        c0863Ih2.R = null;
                        c0863Ih2.S = null;
                        c0863Ih2.T = null;
                        c0863Ih2.U = null;
                        c0863Ih2.V = null;
                        c0863Ih2.W = null;
                        c0863Ih2.X = null;
                        c0863Ih2.Y = null;
                        c0863Ih2.e0 = 8;
                        xu2 = xu;
                        if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                            return xu2;
                        }
                    }
                    return ug2;
                }
                c0863Ih1 = c0863Ih0;
                xu = xu3;
                z8 = true;
                if (c3724dn == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (i8 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1110 = c0447Eh0.a;
                if (CC2.a(gb4, enumC3872eL1)) {
                    i12 = 2;
                } else if (z6) {
                    i12 = 3;
                } else if (!z4) {
                    if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                } else if (z7) {
                    i12 = 5;
                } else {
                    i12 = 0;
                }
                if (i12 != 0) {
                    c1694Qh0 = new C1694Qh0(false, i12);
                } else {
                    if (str7 != null) {
                        i13 = 6;
                    } else {
                        i13 = 6;
                    }
                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                }
                c1590Ph6.getClass();
                d(context6, c1694Qh0, c3724dn);
                if (c1694Qh0.a) {
                    c0863Ih2 = c0863Ih1;
                    c0863Ih2.R = null;
                    c0863Ih2.S = null;
                    c0863Ih2.T = null;
                    c0863Ih2.U = null;
                    c0863Ih2.V = null;
                    c0863Ih2.W = null;
                    c0863Ih2.X = null;
                    c0863Ih2.Y = null;
                    c0863Ih2.e0 = 8;
                    xu2 = xu;
                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                        return xu2;
                    }
                }
                return ug2;
            case 6:
                long j2 = c0863Ih0.c0;
                int i18 = c0863Ih0.b0;
                i5 = c0863Ih0.a0;
                z2 = c0863Ih0.Z;
                sharedPreferences2 = c0863Ih0.X;
                c0447Eh0C = c0863Ih0.W;
                c4205fb2 = c0863Ih0.V;
                gb4 = (GB2) c0863Ih0.U;
                String str10 = c0863Ih0.T;
                Context context16 = c0863Ih0.S;
                c1590Ph7 = c0863Ih0.R;
                Gg3.i(objQ2);
                enumC3872eL1 = enumC3872eL2;
                str6 = str10;
                i10 = i18;
                str5 = "catalog_at";
                ug2 = ug3;
                context7 = context16;
                jCurrentTimeMillis = j2;
                if (!(objQ2 instanceof C2337Wm)) {
                    sharedPreferences2.edit().putLong(str5, jCurrentTimeMillis).apply();
                    do {
                        c2544Yl2 = f;
                        value = c2544Yl2.getValue();
                    } while (!c2544Yl2.h(value, new Integer(((Number) value).intValue() + 1)));
                }
                i9 = i5;
                c0447Eh0 = c0447Eh0C;
                c4205fb4 = c4205fb2;
                c1590Ph6 = c1590Ph7;
                i8 = i10;
                str4 = str6;
                z4 = z2;
                sharedPreferences = sharedPreferences2;
                context6 = context7;
                c2129Um = C2129Um.a;
                C3456cn c3456cn9 = C3456cn.a;
                c0863Ih0.R = c1590Ph6;
                c0863Ih0.S = context6;
                c0863Ih0.T = str4;
                c0863Ih0.U = gb4;
                c0863Ih0.V = c4205fb4;
                c0863Ih0.W = c0447Eh0;
                c0863Ih0.X = sharedPreferences;
                c0863Ih0.Y = c2129Um;
                c0863Ih0.Z = z4;
                c0863Ih0.a0 = i9;
                c0863Ih0.b0 = i8;
                c0863Ih0.e0 = 7;
                objQ2 = c3456cn9.a(context6, c0863Ih0);
                if (objQ2 == xu3) {
                    return xu3;
                }
                c2129Um.getClass();
                c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                if (c3724dn == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (c3724dn != null) {
                    i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                } else {
                    i11 = 0;
                }
                z6 = c4205fb4.T;
                if (i9 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c3724dn != null) {
                    str7 = c3724dn.a;
                } else {
                    str7 = null;
                }
                if (c3724dn != null) {
                    c1590Ph6.getClass();
                    usableSpace = context6.getFilesDir().getUsableSpace();
                    i14 = c3724dn.k;
                    xu = xu3;
                    c0863Ih1 = c0863Ih0;
                    if (i14 < 1) {
                        i14 = 1;
                    }
                    if (usableSpace < ((long) i14) * 2097152) {
                        z8 = false;
                    }
                    if (c3724dn == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (i8 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1111 = c0447Eh0.a;
                    if (CC2.a(gb4, enumC3872eL1)) {
                        i12 = 2;
                    } else if (z6) {
                        i12 = 3;
                    } else if (!z4) {
                        if (z7) {
                            i12 = 5;
                        } else {
                            i12 = 0;
                        }
                    } else if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                    if (i12 != 0) {
                        c1694Qh0 = new C1694Qh0(false, i12);
                    } else {
                        if (str7 != null) {
                            i13 = 6;
                        } else {
                            i13 = 6;
                        }
                        c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                    }
                    c1590Ph6.getClass();
                    d(context6, c1694Qh0, c3724dn);
                    if (c1694Qh0.a) {
                        c0863Ih2 = c0863Ih1;
                        c0863Ih2.R = null;
                        c0863Ih2.S = null;
                        c0863Ih2.T = null;
                        c0863Ih2.U = null;
                        c0863Ih2.V = null;
                        c0863Ih2.W = null;
                        c0863Ih2.X = null;
                        c0863Ih2.Y = null;
                        c0863Ih2.e0 = 8;
                        xu2 = xu;
                        if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                            return xu2;
                        }
                    }
                    return ug2;
                }
                c0863Ih1 = c0863Ih0;
                xu = xu3;
                z8 = true;
                if (c3724dn == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (i8 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1112 = c0447Eh0.a;
                if (CC2.a(gb4, enumC3872eL1)) {
                    i12 = 2;
                } else if (z6) {
                    i12 = 3;
                } else if (!z4) {
                    if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                } else if (z7) {
                    i12 = 5;
                } else {
                    i12 = 0;
                }
                if (i12 != 0) {
                    c1694Qh0 = new C1694Qh0(false, i12);
                } else {
                    if (str7 != null) {
                        i13 = 6;
                    } else {
                        i13 = 6;
                    }
                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                }
                c1590Ph6.getClass();
                d(context6, c1694Qh0, c3724dn);
                if (c1694Qh0.a) {
                    c0863Ih2 = c0863Ih1;
                    c0863Ih2.R = null;
                    c0863Ih2.S = null;
                    c0863Ih2.T = null;
                    c0863Ih2.U = null;
                    c0863Ih2.V = null;
                    c0863Ih2.W = null;
                    c0863Ih2.X = null;
                    c0863Ih2.Y = null;
                    c0863Ih2.e0 = 8;
                    xu2 = xu;
                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                        return xu2;
                    }
                }
                return ug2;
            case 7:
                i8 = c0863Ih0.b0;
                i9 = c0863Ih0.a0;
                z4 = c0863Ih0.Z;
                c2129Um = c0863Ih0.Y;
                sharedPreferences = c0863Ih0.X;
                c0447Eh0 = c0863Ih0.W;
                c4205fb4 = c0863Ih0.V;
                gb4 = (GB2) c0863Ih0.U;
                str4 = c0863Ih0.T;
                context6 = c0863Ih0.S;
                c1590Ph6 = c0863Ih0.R;
                Gg3.i(objQ2);
                enumC3872eL1 = enumC3872eL2;
                ug2 = ug3;
                c2129Um.getClass();
                c3724dn = (C3724dn) AbstractC6552oM.K(C2129Um.b(str4, (List) objQ2));
                if (c3724dn == null) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (c3724dn != null) {
                    i11 = sharedPreferences.getInt("tries_" + c3724dn.a, 0);
                } else {
                    i11 = 0;
                }
                z6 = c4205fb4.T;
                if (i9 != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (c3724dn != null) {
                    str7 = c3724dn.a;
                } else {
                    str7 = null;
                }
                if (c3724dn != null) {
                    c1590Ph6.getClass();
                    usableSpace = context6.getFilesDir().getUsableSpace();
                    i14 = c3724dn.k;
                    xu = xu3;
                    c0863Ih1 = c0863Ih0;
                    if (i14 < 1) {
                        i14 = 1;
                    }
                    if (usableSpace < ((long) i14) * 2097152) {
                        z8 = false;
                    }
                    if (c3724dn == null) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (i8 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean z1113 = c0447Eh0.a;
                    if (CC2.a(gb4, enumC3872eL1)) {
                        i12 = 2;
                    } else if (z6) {
                        i12 = 3;
                    } else if (!z4) {
                        if (z7) {
                            i12 = 5;
                        } else {
                            i12 = 0;
                        }
                    } else if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                    if (i12 != 0) {
                        c1694Qh0 = new C1694Qh0(false, i12);
                    } else {
                        if (str7 != null) {
                            i13 = 6;
                        } else {
                            i13 = 6;
                        }
                        c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                    }
                    c1590Ph6.getClass();
                    d(context6, c1694Qh0, c3724dn);
                    if (c1694Qh0.a) {
                        c0863Ih2 = c0863Ih1;
                        c0863Ih2.R = null;
                        c0863Ih2.S = null;
                        c0863Ih2.T = null;
                        c0863Ih2.U = null;
                        c0863Ih2.V = null;
                        c0863Ih2.W = null;
                        c0863Ih2.X = null;
                        c0863Ih2.Y = null;
                        c0863Ih2.e0 = 8;
                        xu2 = xu;
                        if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                            return xu2;
                        }
                    }
                    return ug2;
                }
                c0863Ih1 = c0863Ih0;
                xu = xu3;
                z8 = true;
                if (c3724dn == null) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                if (i8 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean z1114 = c0447Eh0.a;
                if (CC2.a(gb4, enumC3872eL1)) {
                    i12 = 2;
                } else if (z6) {
                    i12 = 3;
                } else if (!z4) {
                    if (z7) {
                        i12 = 5;
                    } else {
                        i12 = 0;
                    }
                } else if (z7) {
                    i12 = 5;
                } else {
                    i12 = 0;
                }
                if (i12 != 0) {
                    c1694Qh0 = new C1694Qh0(false, i12);
                } else {
                    if (str7 != null) {
                        i13 = 6;
                    } else {
                        i13 = 6;
                    }
                    c1694Qh0 = new C1694Qh0(i13 == 1, i13);
                }
                c1590Ph6.getClass();
                d(context6, c1694Qh0, c3724dn);
                if (c1694Qh0.a) {
                    c0863Ih2 = c0863Ih1;
                    c0863Ih2.R = null;
                    c0863Ih2.S = null;
                    c0863Ih2.T = null;
                    c0863Ih2.U = null;
                    c0863Ih2.V = null;
                    c0863Ih2.W = null;
                    c0863Ih2.X = null;
                    c0863Ih2.Y = null;
                    c0863Ih2.e0 = 8;
                    xu2 = xu;
                    if (c1590Ph6.b(context6, c3724dn, i11, c0863Ih2) == xu2) {
                        return xu2;
                    }
                }
                return ug2;
            case 8:
                Gg3.i(objQ2);
                ug2 = ug3;
                return ug2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public static C0447Eh0 c(Context context) {
        Network activeNetwork;
        try {
            Object systemService = context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            }
            if (connectivityManager != null && networkCapabilities != null) {
                return new C0447Eh0(networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16), !(networkCapabilities.hasCapability(11) && !connectivityManager.isActiveNetworkMetered()));
            }
            return new C0447Eh0(false, true);
        } catch (Throwable unused) {
            return new C0447Eh0(false, true);
        }
    }

    public static void d(Context context, C1694Qh0 c1694Qh0, C3724dn c3724dn) {
        String str;
        String str2;
        boolean z = c1694Qh0.a;
        String str3 = z ? "fetch" : "skip";
        switch (c1694Qh0.b) {
            case 1:
                str = "first_try_unmetered";
                break;
            case 2:
                str = "not_free";
                break;
            case 3:
                str = "orb_chosen";
                break;
            case 4:
                str = "low_ram";
                break;
            case 5:
                str = "battery_saver";
                break;
            case 6:
                str = "no_free_character";
                break;
            case 7:
                str = "already_installed";
                break;
            case 8:
                str = "already_tried";
                break;
            case 9:
                str = "low_storage";
                break;
            case 10:
                str = "download_in_progress";
                break;
            case 11:
                str = "session_starting";
                break;
            case 12:
                str = "offline";
                break;
            case TYPE_UINT32_VALUE:
                str = "metered";
                break;
            default:
                throw null;
        }
        if (c3724dn == null || (str2 = c3724dn.a) == null) {
            str2 = "-";
        }
        StringBuilder sbN = AbstractC0094Ax.n("decided=", str3, " why=", str, " char=");
        sbN.append(str2);
        String string = sbN.toString();
        String str4 = string + " day=" + (System.currentTimeMillis() / 86400000);
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_free_character", 0);
        String str5 = "";
        if (z || !AbstractC2894ag3.b(sharedPreferences.getString("last_said", ""), str4)) {
            sharedPreferences.edit().putString("last_said", str4).apply();
            if (c3724dn != null) {
                str5 = " mb=" + c3724dn.k;
            }
            e("AVATAR free fetch " + string + str5);
        }
    }

    public static void e(String str) {
        try {
            AbstractC3806e6.c(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0257  */
    /* JADX WARN: Code duplicated, block: B:105:0x025e  */
    /* JADX WARN: Code duplicated, block: B:114:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:122:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0291 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01cc A[Catch: all -> 0x01ab, TRY_ENTER, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01d9 A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e6 A[Catch: all -> 0x01ab, TRY_LEAVE, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ec A[Catch: all -> 0x01ab, TRY_ENTER, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f3 A[Catch: all -> 0x01ab, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01f7 A[Catch: all -> 0x01ab, TRY_LEAVE, TryCatch #6 {all -> 0x01ab, blocks: (B:60:0x01a8, B:78:0x01cc, B:79:0x01d9, B:81:0x01dd, B:82:0x01e6, B:85:0x01ec, B:86:0x01f3, B:88:0x01f7), top: B:138:0x01a8 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x022a  */
    /* JADX WARN: Code duplicated, block: B:99:0x024e  */
    public final Object b(Context context, C3724dn c3724dn, int i, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C0759Hh0 c0759Hh0;
        C5766lQ1 c5766lQ1;
        C1590Ph0 c1590Ph0;
        boolean z;
        C1590Ph0 c1590Ph1;
        boolean z2;
        InterfaceC9080xn interfaceC9080xn;
        Object value;
        InterfaceC9080xn interfaceC9080xn2;
        C2544Yl2 c2544Yl2;
        Object value2;
        String str;
        int size;
        C2544Yl2 c2544Yl3;
        Object value3;
        String str2;
        Context context2 = context;
        C3724dn c3724dn2 = c3724dn;
        if (interfaceC4174fU instanceof C0759Hh0) {
            c0759Hh0 = (C0759Hh0) interfaceC4174fU;
            int i2 = c0759Hh0.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0759Hh0.Y = i2 - Integer.MIN_VALUE;
            } else {
                c0759Hh0 = new C0759Hh0(this, interfaceC4174fU);
            }
        } else {
            c0759Hh0 = new C0759Hh0(this, interfaceC4174fU);
        }
        Object objH = c0759Hh0.W;
        XU xu = XU.O;
        int i3 = c0759Hh0.Y;
        UG2 ug2 = UG2.a;
        if (i3 == 0) {
            Gg3.i(objH);
            C7205qn c7205qn = C7205qn.a;
            if (!C7205qn.b(c3724dn2.a)) {
                d(context2, new C1694Qh0(false, 10), c3724dn2);
                return ug2;
            }
            c5766lQ1 = new C5766lQ1();
            c5766lQ1.O = "cancelled";
            try {
                C0759Hh0 c0759Hh1 = c0759Hh0;
                boolean zCommit = context2.getSharedPreferences("maya_free_character", 0).edit().putInt("tries_" + c3724dn2.a, i + 1).putLong("tried_at_" + c3724dn2.a, System.currentTimeMillis()).commit();
                if (zCommit) {
                    try {
                        C3208br2 c3208br2 = C0054An.a;
                        C6742p4 c6742p4 = new C6742p4(context2, 5);
                        c1590Ph1 = this;
                        try {
                            try {
                                c0759Hh1.R = c1590Ph1;
                                c0759Hh1.S = context2;
                                c0759Hh1.T = c3724dn2;
                                c0759Hh1.U = c5766lQ1;
                                try {
                                    c0759Hh1.V = zCommit;
                                    c0759Hh1.Y = 1;
                                    z2 = zCommit;
                                    interfaceC9080xn = null;
                                    try {
                                        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C9348yn(context2, c3724dn2, c6742p4, null), c0759Hh1);
                                        if (objH == xu) {
                                            return xu;
                                        }
                                        z = z2;
                                        c1590Ph0 = c1590Ph1;
                                        interfaceC9080xn2 = (InterfaceC9080xn) objH;
                                        if (interfaceC9080xn2 == null) {
                                            c5766lQ1.O = "stopped_metered";
                                            size = AbstractC7740sn.d(context2, c3724dn2).size();
                                        } else if (interfaceC9080xn2 instanceof C8276un) {
                                            c5766lQ1.O = "done";
                                            size = ((C8276un) interfaceC9080xn2).a;
                                        } else if (interfaceC9080xn2 instanceof C8812wn) {
                                            c5766lQ1.O = "failed";
                                            size = ((C8812wn) interfaceC9080xn2).b;
                                        } else {
                                            if (interfaceC9080xn2 instanceof C8544vn) {
                                                c5766lQ1.O = "failed";
                                            }
                                            size = 0;
                                        }
                                        if (z) {
                                            c1590Ph0.getClass();
                                            context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
                                        }
                                        C7205qn c7205qn2 = C7205qn.a;
                                        C7205qn.a(c3724dn2.a);
                                        if (z) {
                                            c2544Yl3 = f;
                                            do {
                                                value3 = c2544Yl3.getValue();
                                            } while (!c2544Yl3.h(value3, new Integer(((Number) value3).intValue() + 1)));
                                            str2 = e;
                                            if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled")) {
                                                str2 = null;
                                            } else {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                            }
                                            String str3 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=" + size + (str2 != null ? " why=".concat(str2) : "");
                                            c1590Ph0.getClass();
                                            e(str3);
                                        }
                                        return ug2;
                                    } catch (C0551Fh0 unused) {
                                        z = z2;
                                        c1590Ph0 = c1590Ph1;
                                        interfaceC9080xn2 = interfaceC9080xn;
                                        if (interfaceC9080xn2 == null) {
                                            c5766lQ1.O = "stopped_metered";
                                            size = AbstractC7740sn.d(context2, c3724dn2).size();
                                        } else if (interfaceC9080xn2 instanceof C8276un) {
                                            c5766lQ1.O = "done";
                                            size = ((C8276un) interfaceC9080xn2).a;
                                        } else if (interfaceC9080xn2 instanceof C8812wn) {
                                            c5766lQ1.O = "failed";
                                            size = ((C8812wn) interfaceC9080xn2).b;
                                        } else {
                                            if (interfaceC9080xn2 instanceof C8544vn) {
                                                c5766lQ1.O = "failed";
                                            }
                                            size = 0;
                                        }
                                        if (z) {
                                            c1590Ph0.getClass();
                                            context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
                                        }
                                        C7205qn c7205qn3 = C7205qn.a;
                                        C7205qn.a(c3724dn2.a);
                                        if (z) {
                                            c2544Yl3 = f;
                                            do {
                                                value3 = c2544Yl3.getValue();
                                            } while (!c2544Yl3.h(value3, new Integer(((Number) value3).intValue() + 1)));
                                            str2 = e;
                                            if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled")) {
                                                str2 = null;
                                            } else {
                                                str2 = null;
                                            }
                                            if (str2 != null) {
                                            }
                                            String str4 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=" + size + (str2 != null ? " why=".concat(str2) : "");
                                            c1590Ph0.getClass();
                                            e(str4);
                                        }
                                        return ug2;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = z2;
                                        c1590Ph0 = c1590Ph1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    z2 = zCommit;
                                    z = z2;
                                    c1590Ph0 = c1590Ph1;
                                    if (z) {
                                        try {
                                            c1590Ph0.getClass();
                                            context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    C7205qn c7205qn4 = C7205qn.a;
                                    C7205qn.a(c3724dn2.a);
                                    if (z) {
                                        throw th;
                                    }
                                    c2544Yl2 = f;
                                    do {
                                        value2 = c2544Yl2.getValue();
                                    } while (!c2544Yl2.h(value2, new Integer(((Number) value2).intValue() + 1)));
                                    str = e;
                                    if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled")) {
                                        str = null;
                                    } else {
                                        str = null;
                                    }
                                    String str5 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=0" + (str != null ? " why=".concat(str) : "");
                                    c1590Ph0.getClass();
                                    e(str5);
                                    throw th;
                                }
                            } catch (C0551Fh0 unused3) {
                                z2 = zCommit;
                                interfaceC9080xn = null;
                                z = z2;
                                c1590Ph0 = c1590Ph1;
                                interfaceC9080xn2 = interfaceC9080xn;
                                if (interfaceC9080xn2 == null) {
                                    c5766lQ1.O = "stopped_metered";
                                    size = AbstractC7740sn.d(context2, c3724dn2).size();
                                } else if (interfaceC9080xn2 instanceof C8276un) {
                                    c5766lQ1.O = "done";
                                    size = ((C8276un) interfaceC9080xn2).a;
                                } else if (interfaceC9080xn2 instanceof C8812wn) {
                                    c5766lQ1.O = "failed";
                                    size = ((C8812wn) interfaceC9080xn2).b;
                                } else {
                                    if (interfaceC9080xn2 instanceof C8544vn) {
                                        c5766lQ1.O = "failed";
                                    }
                                    size = 0;
                                }
                                if (z) {
                                    c1590Ph0.getClass();
                                    context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
                                }
                                C7205qn c7205qn5 = C7205qn.a;
                                C7205qn.a(c3724dn2.a);
                                if (z) {
                                    c2544Yl3 = f;
                                    do {
                                        value3 = c2544Yl3.getValue();
                                    } while (!c2544Yl3.h(value3, new Integer(((Number) value3).intValue() + 1)));
                                    str2 = e;
                                    if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled")) {
                                        str2 = null;
                                    } else {
                                        str2 = null;
                                    }
                                    if (str2 != null) {
                                    }
                                    String str6 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=" + size + (str2 != null ? " why=".concat(str2) : "");
                                    c1590Ph0.getClass();
                                    e(str6);
                                }
                                return ug2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (C0551Fh0 unused4) {
                        c1590Ph1 = this;
                    } catch (Throwable th4) {
                        th = th4;
                        c1590Ph1 = this;
                    }
                } else {
                    try {
                        e("AVATAR free fetch aborted why=attempt_not_saved char=" + c3724dn2.a);
                        if (zCommit) {
                            try {
                                context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
                            } catch (Throwable unused5) {
                            }
                        }
                        C7205qn c7205qn6 = C7205qn.a;
                        C7205qn.a(c3724dn2.a);
                        if (zCommit) {
                            C2544Yl2 c2544Yl4 = f;
                            do {
                                value = c2544Yl4.getValue();
                            } while (!c2544Yl4.h(value, new Integer(((Number) value).intValue() + 1)));
                            String str7 = e;
                            if (!AbstractC2894ag3.b(c5766lQ1.O, "cancelled") || !(!AbstractC8011tn2.o(str7))) {
                                str7 = null;
                            }
                            e("AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=0" + (str7 != null ? " why=".concat(str7) : ""));
                        }
                        return ug2;
                    } catch (Throwable th5) {
                        th = th5;
                        c1590Ph0 = this;
                        z = zCommit;
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                c1590Ph0 = this;
                z = false;
            }
            if (z) {
                c1590Ph0.getClass();
                context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
            }
            C7205qn c7205qn7 = C7205qn.a;
            C7205qn.a(c3724dn2.a);
            if (z) {
                throw th;
            }
            c2544Yl2 = f;
            do {
                value2 = c2544Yl2.getValue();
            } while (!c2544Yl2.h(value2, new Integer(((Number) value2).intValue() + 1)));
            str = e;
            if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled") || !(!AbstractC8011tn2.o(str))) {
                str = null;
            }
            if (str != null) {
            }
            String str8 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=0" + (str != null ? " why=".concat(str) : "");
            c1590Ph0.getClass();
            e(str8);
            throw th;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z3 = c0759Hh0.V;
        C5766lQ1 c5766lQ2 = c0759Hh0.U;
        C3724dn c3724dn3 = c0759Hh0.T;
        Context context3 = c0759Hh0.S;
        C1590Ph0 c1590Ph2 = c0759Hh0.R;
        try {
            Gg3.i(objH);
            z = z3;
            c5766lQ1 = c5766lQ2;
            c3724dn2 = c3724dn3;
            context2 = context3;
            c1590Ph0 = c1590Ph2;
            interfaceC9080xn = null;
            try {
                try {
                    interfaceC9080xn2 = (InterfaceC9080xn) objH;
                } catch (C0551Fh0 unused6) {
                    interfaceC9080xn2 = interfaceC9080xn;
                }
                if (interfaceC9080xn2 == null) {
                    c5766lQ1.O = "stopped_metered";
                    size = AbstractC7740sn.d(context2, c3724dn2).size();
                } else if (interfaceC9080xn2 instanceof C8276un) {
                    c5766lQ1.O = "done";
                    size = ((C8276un) interfaceC9080xn2).a;
                } else if (interfaceC9080xn2 instanceof C8812wn) {
                    c5766lQ1.O = "failed";
                    size = ((C8812wn) interfaceC9080xn2).b;
                } else {
                    if (interfaceC9080xn2 instanceof C8544vn) {
                        c5766lQ1.O = "failed";
                    }
                    size = 0;
                }
                if (z) {
                    try {
                        c1590Ph0.getClass();
                        context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
                    } catch (Throwable unused7) {
                    }
                }
                C7205qn c7205qn8 = C7205qn.a;
                C7205qn.a(c3724dn2.a);
                if (z) {
                    c2544Yl3 = f;
                    do {
                        value3 = c2544Yl3.getValue();
                    } while (!c2544Yl3.h(value3, new Integer(((Number) value3).intValue() + 1)));
                    str2 = e;
                    if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled") || !(!AbstractC8011tn2.o(str2))) {
                        str2 = null;
                    }
                    String str9 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=" + size + (str2 != null ? " why=".concat(str2) : "");
                    c1590Ph0.getClass();
                    e(str9);
                }
                return ug2;
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (C0551Fh0 unused8) {
            z = z3;
            c5766lQ1 = c5766lQ2;
            c3724dn2 = c3724dn3;
            context2 = context3;
            c1590Ph0 = c1590Ph2;
            interfaceC9080xn = null;
            interfaceC9080xn2 = interfaceC9080xn;
            if (interfaceC9080xn2 == null) {
                c5766lQ1.O = "stopped_metered";
                size = AbstractC7740sn.d(context2, c3724dn2).size();
            } else if (interfaceC9080xn2 instanceof C8276un) {
                c5766lQ1.O = "done";
                size = ((C8276un) interfaceC9080xn2).a;
            } else if (interfaceC9080xn2 instanceof C8812wn) {
                c5766lQ1.O = "failed";
                size = ((C8812wn) interfaceC9080xn2).b;
            } else {
                if (interfaceC9080xn2 instanceof C8544vn) {
                    c5766lQ1.O = "failed";
                }
                size = 0;
            }
            if (z) {
                c1590Ph0.getClass();
                context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c3724dn2.a, (String) c5766lQ1.O).apply();
            }
            C7205qn c7205qn9 = C7205qn.a;
            C7205qn.a(c3724dn2.a);
            if (z) {
                c2544Yl3 = f;
                do {
                    value3 = c2544Yl3.getValue();
                } while (!c2544Yl3.h(value3, new Integer(((Number) value3).intValue() + 1)));
                str2 = e;
                if (AbstractC2894ag3.b(c5766lQ1.O, "cancelled")) {
                    str2 = null;
                } else {
                    str2 = null;
                }
                if (str2 != null) {
                }
                String str10 = "AVATAR free fetch result=" + c5766lQ1.O + " char=" + c3724dn2.a + " installed=" + size + (str2 != null ? " why=".concat(str2) : "");
                c1590Ph0.getClass();
                e(str10);
            }
            return ug2;
        } catch (Throwable th8) {
            th = th8;
            z = z3;
            c5766lQ1 = c5766lQ2;
            c3724dn2 = c3724dn3;
            context2 = context3;
            c1590Ph0 = c1590Ph2;
        }
    }
}
