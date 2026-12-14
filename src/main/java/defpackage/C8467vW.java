package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: vW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8467vW implements InterfaceC9576ze0 {
    public static final C8467vW P = new C8467vW(0);
    public static final C8467vW Q = new C8467vW(1);
    public final /* synthetic */ int O;

    public /* synthetic */ C8467vW(int i) {
        this.O = i;
    }

    @Override // defpackage.InterfaceC9576ze0
    public final Object p(Object obj, InterfaceC4174fU interfaceC4174fU) {
        Object nu1;
        Object nu2;
        Object nu3;
        Object nu4;
        Object nu5;
        Object nu6;
        Object nu7;
        Object nu8;
        Object obj2 = null;
        switch (this.O) {
            case 0:
                return UG2.a;
            case 1:
                if (((Boolean) obj).booleanValue()) {
                    GX2 gx2 = GX2.a;
                    Set set = GX2.b;
                    C3775e c3775e = C3775e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                    if (AbstractC6552oM.B(set, mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null)) {
                        gx2.b();
                    }
                } else {
                    synchronized (GX2.a) {
                        C2020Tk2 c2020Tk2 = GX2.d;
                        if (c2020Tk2 != null) {
                            GX2.d = null;
                            c2020Tk2.g(null);
                            AbstractC3806e6.c("YT ad skipper stopped: Maya is off");
                        }
                    }
                }
                return UG2.a;
            case 2:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                FW1 fw1 = (FW1) c5911ly1.O;
                String str = (String) c5911ly1.P;
                C2544Yl2 c2544Yl2 = HB.h;
                if (fw1 != null && AbstractC2894ag3.b(fw1.b, "carrom") && str != null && str.length() != 0) {
                    try {
                        nu1 = Cg3.d(fw1, str);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    obj2 = (C3834eC) (nu1 instanceof NU1 ? null : nu1);
                    break;
                }
                c2544Yl2.i(obj2);
                return UG2.a;
            case 3:
                TF1 tf1 = (TF1) obj;
                UG2 ug2 = UG2.a;
                try {
                    HB.a(tf1);
                    nu2 = ug2;
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                Throwable thA = OU1.a(nu2);
                if (thA != null) {
                    HB hb = HB.a;
                    HB.m("event failed ".concat(thA.getClass().getSimpleName()));
                }
                return ug2;
            case 4:
                C5911ly1 c5911ly2 = (C5911ly1) obj;
                FW1 fw2 = (FW1) c5911ly2.O;
                String str2 = (String) c5911ly2.P;
                C2544Yl2 c2544Yl3 = XF.j;
                if (fw2 != null && AbstractC2894ag3.b(fw2.b, "chess") && str2 != null && str2.length() != 0) {
                    try {
                        nu3 = AbstractC4773hh3.e(fw2, str2);
                    } catch (Throwable th3) {
                        nu3 = new NU1(th3);
                    }
                    obj2 = (C3315cG) (nu3 instanceof NU1 ? null : nu3);
                    break;
                }
                c2544Yl3.i(obj2);
                return UG2.a;
            case 5:
                TF1 tf2 = (TF1) obj;
                UG2 ug3 = UG2.a;
                try {
                    XF.b(tf2);
                    nu4 = ug3;
                } catch (Throwable th4) {
                    nu4 = new NU1(th4);
                }
                Throwable thA2 = OU1.a(nu4);
                if (thA2 != null) {
                    XF xf = XF.a;
                    XF.p("event failed ".concat(thA2.getClass().getSimpleName()));
                }
                return ug3;
            case 6:
                try {
                    XF.a((List) obj);
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 7:
                C5911ly1 c5911ly3 = (C5911ly1) obj;
                FW1 fw3 = (FW1) c5911ly3.O;
                String str3 = (String) c5911ly3.P;
                C2544Yl2 c2544Yl4 = US0.g;
                if (fw3 != null && AbstractC2894ag3.b(fw3.b, "ludo") && str3 != null && str3.length() != 0) {
                    try {
                        nu5 = AbstractC0834Ia.d(fw3, str3);
                    } catch (Throwable th5) {
                        nu5 = new NU1(th5);
                    }
                    obj2 = (C6045mT0) (nu5 instanceof NU1 ? null : nu5);
                    break;
                }
                c2544Yl4.i(obj2);
                return UG2.a;
            case 8:
                TF1 tf3 = (TF1) obj;
                UG2 ug4 = UG2.a;
                try {
                    US0.a(tf3);
                    nu6 = ug4;
                } catch (Throwable th6) {
                    nu6 = new NU1(th6);
                }
                Throwable thA3 = OU1.a(nu6);
                if (thA3 != null) {
                    US0 us0 = US0.a;
                    US0.p("event failed ".concat(thA3.getClass().getSimpleName()));
                }
                return ug4;
            case 9:
                C5911ly1 c5911ly4 = (C5911ly1) obj;
                FW1 fw4 = (FW1) c5911ly4.O;
                String str4 = (String) c5911ly4.P;
                C2544Yl2 c2544Yl5 = C1169Lf2.f;
                if (fw4 != null && AbstractC2894ag3.b(fw4.b, "snakes") && str4 != null && str4.length() != 0) {
                    try {
                        nu7 = AbstractC9137y03.f(fw4, str4);
                    } catch (Throwable th7) {
                        nu7 = new NU1(th7);
                    }
                    obj2 = (C2893ag2) (nu7 instanceof NU1 ? null : nu7);
                    break;
                }
                c2544Yl5.i(obj2);
                return UG2.a;
            default:
                TF1 tf4 = (TF1) obj;
                UG2 ug5 = UG2.a;
                try {
                    C1169Lf2.a(tf4);
                    nu8 = ug5;
                } catch (Throwable th8) {
                    nu8 = new NU1(th8);
                }
                Throwable thA4 = OU1.a(nu8);
                if (thA4 != null) {
                    C1169Lf2 c1169Lf2 = C1169Lf2.a;
                    C1169Lf2.l("event failed ".concat(thA4.getClass().getSimpleName()));
                }
                return ug5;
        }
    }
}
