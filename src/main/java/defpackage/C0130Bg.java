package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;
import com.getmaya.android.MainActivity;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0130Bg {
    public static final C0130Bg a = new C0130Bg();
    public static final Map b = Collections.singletonMap("com.google.android.apps.bard", Collections.singleton("com.google.android.googlequicksearchbox"));

    public static boolean a(String str, String str2) {
        if (str2 != null) {
            if (!str2.equals(str)) {
                Set set = (Set) b.get(str);
                if (set == null) {
                    set = V50.O;
                }
                if (set.contains(str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static EnumC8012to c(Context context) {
        Object nu1;
        try {
            nu1 = AbstractC8280uo.c(context);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = EnumC8012to.R;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        return (EnumC8012to) nu1;
    }

    public static String d(EnumC8012to enumC8012to) {
        return enumC8012to == EnumC8012to.O ? "" : " bg_start=".concat(enumC8012to.name().toLowerCase(Locale.ROOT));
    }

    public static String h(Context context, Intent intent) {
        Object nu1;
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        if (mayaAccessibilityService2 != null) {
            try {
                mayaAccessibilityService2.startActivity(intent);
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (!(nu1 instanceof NU1)) {
                return "a11y";
            }
        }
        context.startActivity(intent);
        return "service";
    }

    public static void i(String str, String str2, String str3, String str4, long j) {
        File file = AbstractC3806e6.a;
        String strE = AbstractC8011tn2.o(str2) ^ true ? AbstractC6079mb1.e("q=\"", AbstractC5868ln2.p0(30, str2), "\" ") : "";
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder sbN = AbstractC0094Ax.n("APPS open ", strE, "-> ", str, " via=");
        AbstractC0707Gu0.p(sbN, str3, " ", str4, " ms=");
        sbN.append(jCurrentTimeMillis);
        AbstractC3806e6.c(sbN.toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, long j, InterfaceC4174fU interfaceC4174fU) {
        C9317yg c9317yg;
        C0130Bg c0130Bg;
        String str2;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof C9317yg) {
            c9317yg = (C9317yg) interfaceC4174fU;
            int i = c9317yg.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9317yg.W = i - Integer.MIN_VALUE;
            } else {
                c9317yg = new C9317yg(this, interfaceC4174fU);
            }
        } else {
            c9317yg = new C9317yg(this, interfaceC4174fU);
        }
        Object obj = c9317yg.U;
        XU xu = XU.O;
        int i2 = c9317yg.W;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = c9317yg.T;
                str2 = c9317yg.S;
                c0130Bg = c9317yg.R;
                Gg3.i(obj);
            }
            return Boolean.TRUE;
        }
        Gg3.i(obj);
        c0130Bg = this;
        str2 = str;
        jCurrentTimeMillis = System.currentTimeMillis() + j;
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            String strK = mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null;
            c0130Bg.getClass();
            if (a(str2, strK)) {
                c9317yg.R = null;
                c9317yg.S = null;
                c9317yg.W = 1;
                if (R03.b(350L, c9317yg) == xu) {
                    return xu;
                }
                return Boolean.TRUE;
            }
            c9317yg.R = c0130Bg;
            c9317yg.S = str2;
            c9317yg.T = jCurrentTimeMillis;
            c9317yg.W = 2;
            if (R03.b(150L, c9317yg) == xu) {
                return xu;
            }
        }
        return Boolean.FALSE;
    }

    public final Object e(Context context, String str, String str2, AbstractC4710hU abstractC4710hU) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return C8245ug.a;
        }
        launchIntentForPackage.addFlags(270532608);
        return f(context, str, launchIntentForPackage, str2, abstractC4710hU);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0117  */
    /* JADX WARN: Code duplicated, block: B:44:0x011d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0134  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:57:0x0149  */
    /* JADX WARN: Code duplicated, block: B:59:0x0151  */
    /* JADX WARN: Code duplicated, block: B:60:0x0154 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0174  */
    /* JADX WARN: Code duplicated, block: B:67:0x017a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0195  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:83:0x020e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x020f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0238 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0239  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object f(Context context, String str, Intent intent, String str2, InterfaceC4174fU interfaceC4174fU) {
        C9585zg c9585zg;
        long jCurrentTimeMillis;
        boolean z;
        String str3;
        String str4;
        long j;
        Context context2;
        String str5;
        C0130Bg c0130Bg;
        String str6;
        Object obj;
        C0130Bg c0130Bg2;
        String str7;
        String str8;
        String str9;
        long j2;
        Boolean bool;
        Context context3;
        Object obj2;
        boolean z2;
        int i;
        int iC;
        Object nu1;
        Object obj3;
        Boolean bool2;
        String str10;
        MayaAccessibilityService mayaAccessibilityService;
        String str11;
        String str12;
        C0130Bg c0130Bg3;
        Intent intent2;
        long j3;
        String strConcat;
        String str13;
        String str14;
        long j4;
        String str15;
        C0130Bg c0130Bg4;
        String str16 = str;
        Intent intent3 = intent;
        String str17 = str2;
        if (interfaceC4174fU instanceof C9585zg) {
            c9585zg = (C9585zg) interfaceC4174fU;
            int i2 = c9585zg.b0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9585zg.b0 = i2 - Integer.MIN_VALUE;
            } else {
                c9585zg = new C9585zg(this, interfaceC4174fU);
            }
        } else {
            c9585zg = new C9585zg(this, interfaceC4174fU);
        }
        Object objB = c9585zg.Z;
        XU xu = XU.O;
        int i3 = c9585zg.b0;
        if (i3 == 0) {
            Gg3.i(objB);
            jCurrentTimeMillis = System.currentTimeMillis();
            C7324rE0 c7324rE0 = MainActivity.n0;
            z = MainActivity.o0;
            String strH = h(context, intent3);
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            str3 = "NOT_ARRIVED";
            if (MayaAccessibilityService.V == null) {
                if (z) {
                    c9585zg.R = this;
                    c9585zg.S = context;
                    c9585zg.T = str16;
                    c9585zg.U = str17;
                    c9585zg.V = strH;
                    c9585zg.X = jCurrentTimeMillis;
                    c9585zg.Y = z;
                    c9585zg.b0 = 1;
                    Object objG = g(3500L, c9585zg);
                    if (objG == xu) {
                        return xu;
                    }
                    c0130Bg2 = this;
                    obj2 = objG;
                    str9 = strH;
                    context3 = context;
                    z2 = z;
                    bool = (Boolean) obj2;
                    z = z2;
                    str7 = str16;
                    str8 = str17;
                    j2 = jCurrentTimeMillis;
                } else {
                    c0130Bg2 = this;
                    str7 = str16;
                    str8 = str17;
                    str9 = strH;
                    j2 = jCurrentTimeMillis;
                    bool = null;
                    context3 = context;
                }
                c0130Bg2.getClass();
                if (z) {
                    i = 3;
                } else {
                    i = 3;
                }
                iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    i(str7, str8, AbstractC3708dj.j(str9, "+own"), "arrived", j2);
                    return new C7977tg(AbstractC3708dj.j(str9, "+own"));
                }
                if (iC != 1) {
                    EnumC8012to enumC8012toC = c(context3);
                    i(str7, str8, AbstractC3708dj.j(str9, "+own"), AbstractC1329Mu.h(str3, d(enumC8012toC)), j2);
                    return new C8513vg(enumC8012toC);
                }
                if (iC == 2) {
                    throw new C6288nN();
                }
                if (Build.VERSION.SDK_INT < 29) {
                    bool2 = null;
                } else {
                    nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                    if (nu1 instanceof NU1) {
                        obj3 = null;
                    } else {
                        obj3 = nu1;
                    }
                    bool2 = (Boolean) obj3;
                }
                EnumC8012to enumC8012toC2 = c(context3);
                if (AbstractC2894ag3.b(bool2, Boolean.TRUE)) {
                    str10 = "yes";
                } else if (AbstractC2894ag3.b(bool2, Boolean.FALSE)) {
                    str10 = "no";
                } else {
                    if (bool2 == null) {
                        throw new C6288nN();
                    }
                    str10 = "na";
                }
                i(str7, str8, str9, AbstractC6079mb1.e("unverified ovl=", str10, d(enumC8012toC2)), j2);
                return new C8781wg(str9, bool2, enumC8012toC2);
            }
            str4 = str3;
            c9585zg.R = this;
            c9585zg.S = context;
            c9585zg.T = str16;
            c9585zg.U = intent3;
            c9585zg.V = str17;
            c9585zg.W = strH;
            c9585zg.X = jCurrentTimeMillis;
            c9585zg.b0 = 2;
            Object objB2 = b(str16, 3500L, c9585zg);
            if (objB2 == xu) {
                return xu;
            }
            j = jCurrentTimeMillis;
            context2 = context;
            str5 = strH;
            c0130Bg = this;
            str6 = str16;
            obj = objB2;
            if (((Boolean) obj).booleanValue()) {
                c0130Bg.getClass();
                i(str6, str17, str5, "arrived", j);
                return new C7977tg(str5);
            }
            C3775e c3775e2 = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
            mayaAccessibilityService = MayaAccessibilityService.V;
            if (mayaAccessibilityService != null) {
                mayaAccessibilityService.performGlobalAction(2);
            }
            c9585zg.R = c0130Bg;
            c9585zg.S = context2;
            c9585zg.T = str6;
            c9585zg.U = intent3;
            c9585zg.V = str17;
            c9585zg.W = null;
            c9585zg.X = j;
            c9585zg.b0 = 3;
            if (R03.b(500L, c9585zg) == xu) {
                return xu;
            }
            str11 = str17;
            str12 = str6;
            c0130Bg3 = c0130Bg;
            intent2 = intent3;
            j3 = j;
            c0130Bg3.getClass();
            strConcat = h(context2, intent2).concat("+retry");
            c9585zg.R = c0130Bg3;
            c9585zg.S = context2;
            c9585zg.T = str12;
            c9585zg.U = str11;
            c9585zg.V = strConcat;
            c9585zg.X = j3;
            c9585zg.b0 = 4;
            objB = c0130Bg3.b(str12, 4000L, c9585zg);
            if (objB == xu) {
                return xu;
            }
            str13 = str11;
            str14 = str12;
            j4 = j3;
            str15 = strConcat;
            c0130Bg4 = c0130Bg3;
        } else {
            if (i3 == 1) {
                z2 = c9585zg.Y;
                long j5 = c9585zg.X;
                String str18 = c9585zg.V;
                String str19 = (String) c9585zg.U;
                String str20 = c9585zg.T;
                context3 = c9585zg.S;
                C0130Bg c0130Bg5 = c9585zg.R;
                Gg3.i(objB);
                jCurrentTimeMillis = j5;
                str9 = str18;
                str17 = str19;
                str16 = str20;
                str3 = "NOT_ARRIVED";
                c0130Bg2 = c0130Bg5;
                obj2 = objB;
                bool = (Boolean) obj2;
                z = z2;
                str7 = str16;
                str8 = str17;
                j2 = jCurrentTimeMillis;
                c0130Bg2.getClass();
                if (z || bool == null) {
                    i = 3;
                } else {
                    i = bool.booleanValue() ? 2 : 1;
                }
                iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    i(str7, str8, AbstractC3708dj.j(str9, "+own"), "arrived", j2);
                    return new C7977tg(AbstractC3708dj.j(str9, "+own"));
                }
                if (iC != 1) {
                    EnumC8012to enumC8012toC3 = c(context3);
                    i(str7, str8, AbstractC3708dj.j(str9, "+own"), AbstractC1329Mu.h(str3, d(enumC8012toC3)), j2);
                    return new C8513vg(enumC8012toC3);
                }
                if (iC == 2) {
                    throw new C6288nN();
                }
                if (Build.VERSION.SDK_INT < 29) {
                    bool2 = null;
                } else {
                    try {
                        nu1 = Boolean.valueOf(Settings.canDrawOverlays(context3));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        obj3 = null;
                    } else {
                        obj3 = nu1;
                    }
                    bool2 = (Boolean) obj3;
                }
                EnumC8012to enumC8012toC4 = c(context3);
                if (AbstractC2894ag3.b(bool2, Boolean.TRUE)) {
                    str10 = "yes";
                } else if (AbstractC2894ag3.b(bool2, Boolean.FALSE)) {
                    str10 = "no";
                } else {
                    if (bool2 == null) {
                        throw new C6288nN();
                    }
                    str10 = "na";
                }
                i(str7, str8, str9, AbstractC6079mb1.e("unverified ovl=", str10, d(enumC8012toC4)), j2);
                return new C8781wg(str9, bool2, enumC8012toC4);
            }
            if (i3 == 2) {
                long j6 = c9585zg.X;
                str5 = c9585zg.W;
                str17 = c9585zg.V;
                Intent intent4 = (Intent) c9585zg.U;
                str6 = c9585zg.T;
                context2 = c9585zg.S;
                c0130Bg = c9585zg.R;
                Gg3.i(objB);
                obj = objB;
                intent3 = intent4;
                str4 = "NOT_ARRIVED";
                j = j6;
                if (((Boolean) obj).booleanValue()) {
                    c0130Bg.getClass();
                    i(str6, str17, str5, "arrived", j);
                    return new C7977tg(str5);
                }
                C3775e c3775e3 = C3775e.a;
                MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
                mayaAccessibilityService = MayaAccessibilityService.V;
                if (mayaAccessibilityService != null) {
                    mayaAccessibilityService.performGlobalAction(2);
                }
                c9585zg.R = c0130Bg;
                c9585zg.S = context2;
                c9585zg.T = str6;
                c9585zg.U = intent3;
                c9585zg.V = str17;
                c9585zg.W = null;
                c9585zg.X = j;
                c9585zg.b0 = 3;
                if (R03.b(500L, c9585zg) == xu) {
                    return xu;
                }
                str11 = str17;
                str12 = str6;
                c0130Bg3 = c0130Bg;
                intent2 = intent3;
                j3 = j;
                c0130Bg3.getClass();
                strConcat = h(context2, intent2).concat("+retry");
                c9585zg.R = c0130Bg3;
                c9585zg.S = context2;
                c9585zg.T = str12;
                c9585zg.U = str11;
                c9585zg.V = strConcat;
                c9585zg.X = j3;
                c9585zg.b0 = 4;
                objB = c0130Bg3.b(str12, 4000L, c9585zg);
                if (objB == xu) {
                    return xu;
                }
                str13 = str11;
                str14 = str12;
                j4 = j3;
                str15 = strConcat;
                c0130Bg4 = c0130Bg3;
            } else if (i3 == 3) {
                j3 = c9585zg.X;
                str11 = c9585zg.V;
                intent2 = (Intent) c9585zg.U;
                String str21 = c9585zg.T;
                Context context4 = c9585zg.S;
                c0130Bg3 = c9585zg.R;
                Gg3.i(objB);
                str12 = str21;
                context2 = context4;
                str4 = "NOT_ARRIVED";
                c0130Bg3.getClass();
                strConcat = h(context2, intent2).concat("+retry");
                c9585zg.R = c0130Bg3;
                c9585zg.S = context2;
                c9585zg.T = str12;
                c9585zg.U = str11;
                c9585zg.V = strConcat;
                c9585zg.X = j3;
                c9585zg.b0 = 4;
                objB = c0130Bg3.b(str12, 4000L, c9585zg);
                if (objB == xu) {
                    return xu;
                }
                str13 = str11;
                str14 = str12;
                j4 = j3;
                str15 = strConcat;
                c0130Bg4 = c0130Bg3;
            } else {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j7 = c9585zg.X;
                str15 = c9585zg.V;
                String str22 = (String) c9585zg.U;
                String str23 = c9585zg.T;
                Context context5 = c9585zg.S;
                c0130Bg4 = c9585zg.R;
                Gg3.i(objB);
                j4 = j7;
                str13 = str22;
                str14 = str23;
                context2 = context5;
                str4 = "NOT_ARRIVED";
            }
        }
        if (((Boolean) objB).booleanValue()) {
            c0130Bg4.getClass();
            i(str14, str13, str15, "arrived", j4);
            return new C7977tg(str15);
        }
        c0130Bg4.getClass();
        EnumC8012to enumC8012toC5 = c(context2);
        i(str14, str13, str15, AbstractC1329Mu.h(str4, d(enumC8012toC5)), j4);
        return new C8513vg(enumC8012toC5);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(long j, InterfaceC4174fU interfaceC4174fU) {
        C0026Ag c0026Ag;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof C0026Ag) {
            c0026Ag = (C0026Ag) interfaceC4174fU;
            int i = c0026Ag.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0026Ag.U = i - Integer.MIN_VALUE;
            } else {
                c0026Ag = new C0026Ag(this, interfaceC4174fU);
            }
        } else {
            c0026Ag = new C0026Ag(this, interfaceC4174fU);
        }
        Object obj = c0026Ag.S;
        XU xu = XU.O;
        int i2 = c0026Ag.U;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = c0026Ag.R;
                Gg3.i(obj);
            }
            return Boolean.FALSE;
        }
        Gg3.i(obj);
        jCurrentTimeMillis = System.currentTimeMillis() + j;
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            C7324rE0 c7324rE0 = MainActivity.n0;
            if (!MainActivity.o0) {
                c0026Ag.U = 1;
                if (R03.b(350L, c0026Ag) == xu) {
                    return xu;
                }
                return Boolean.FALSE;
            }
            c0026Ag.R = jCurrentTimeMillis;
            c0026Ag.U = 2;
            if (R03.b(150L, c0026Ag) == xu) {
                return xu;
            }
        }
        C7324rE0 c7324rE1 = MainActivity.n0;
        return Boolean.valueOf(MainActivity.o0);
    }
}
