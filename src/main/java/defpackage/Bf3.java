package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class Bf3 {
    public static C6986pz0 a;

    public static final void a(boolean z, C2397Xb c2397Xb, VN2 vn2, C5911ly1 c5911ly1, C7639sQ c7639sQ, int i) {
        int i2;
        String str;
        String str2;
        c7639sQ.d0(1250012949);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= c7639sQ.i(c2397Xb) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= c7639sQ.i(vn2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= c7639sQ.g(c5911ly1) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
            List list = c5911ly1 != null ? AbstractC0575Fn0.b : AbstractC0575Fn0.a;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C0159Bn0) it.next()).a);
            }
            c7639sQ.b0(-1727540397);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                if (c5911ly1 == null || (str2 = (String) c5911ly1.O) == null) {
                    str2 = z ? "Owner" : "";
                }
                objQ2 = T03.h(str2, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(-1727537415, c7639sQ, false);
            if (objI == c6536oI) {
                if (c5911ly1 == null || (str = (String) c5911ly1.P) == null) {
                    str = z ? "boss" : "family";
                }
                objI = T03.h(str, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(-1727531471, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = AbstractC1329Mu.b(c5911ly1 != null, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(-1727529595, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = AbstractC7896tN0.f(0, h53, c7639sQ);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(-1727527927, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(-1727526231, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(-1727524474, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h("", h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(-1727522892, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg2 = (C2628Zg2) objI7;
            Object objI8 = AbstractC9355yo2.i(-1727520908, c7639sQ, false);
            if (objI8 == c6536oI) {
                objI8 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg3 = (C2628Zg2) objI8;
            Object objI9 = AbstractC9355yo2.i(-1727511897, c7639sQ, false);
            if (objI9 == c6536oI) {
                objI9 = T03.h(null, h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI9;
            c7639sQ.r(false);
            boolean z2 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue() && b(interfaceC6123mk4) >= arrayList.size();
            c7639sQ.b0(-1727473135);
            boolean z3 = (i2 & 112) == 32;
            Object objQ3 = c7639sQ.Q();
            if (z3 || objQ3 == c6536oI) {
                objQ3 = new C1566Pb0(c2397Xb, interfaceC6123mk5, interfaceC6123mk6, 3);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            C3639dU c3639dU = (C3639dU) wu;
            Q93.a((InterfaceC0035Ai0) objQ3, ZF2.m(1079663053, c7639sQ, new DN2(z2, c2628Zg2, interfaceC6123mk8, interfaceC6123mk6, c3639dU, vn2, cg2H, context, c2628Zg3, interfaceC6123mk7, interfaceC6123mk3, interfaceC6123mk1, c5911ly1, interfaceC6123mk2, interfaceC6123mk5, interfaceC6123mk4, arrayList)), null, ZF2.m(-243515893, c7639sQ, new C2145Uq(c2397Xb, interfaceC6123mk8, interfaceC6123mk6, c3639dU, vn2, cg2H, interfaceC6123mk1, context, c2628Zg2, c2628Zg3, interfaceC6123mk2, interfaceC6123mk7, interfaceC6123mk5)), null, ZF2.m(-1566694839, c7639sQ, new QZ(c5911ly1, c2628Zg2, arrayList, interfaceC6123mk3, interfaceC6123mk4)), ZF2.m(2066682984, c7639sQ, new CS(cg2H, arrayList, z2, c2628Zg2, list, interfaceC6123mk8, interfaceC6123mk3, interfaceC6123mk1, interfaceC6123mk2, interfaceC6123mk4, interfaceC6123mk7)), null, 0L, 0L, 0L, 0L, 0.0f, null, c7639sQ, 1772592, 0, 16276);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C9173y8(z, c2397Xb, vn2, c5911ly1, i, 15);
        }
    }

    public static final int b(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Number) interfaceC6123mk1.getValue()).intValue();
    }

    public static final void c(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(1252087743);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = AbstractC7055qD2.j(A03.k(c7639sQ), c7639sQ);
            }
            WU wu = ((DQ) objQ).O;
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            CG2 cg2H = AbstractC5813lb3.h(c7639sQ);
            c7639sQ.b0(1168237370);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (objQ2 == c6536oI) {
                objQ2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI = AbstractC9355yo2.i(1168239098, c7639sQ, false);
            if (objI == c6536oI) {
                objI = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI;
            Object objI2 = AbstractC9355yo2.i(1168240762, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(1168242610, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h("everyone", h53);
                c7639sQ.l0(objI3);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objI3;
            Object objI4 = AbstractC9355yo2.i(1168245172, c7639sQ, false);
            if (objI4 == c6536oI) {
                objI4 = T03.h(Float.valueOf(0.4f), h53);
                c7639sQ.l0(objI4);
            }
            InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) objI4;
            Object objI5 = AbstractC9355yo2.i(1168247770, c7639sQ, false);
            if (objI5 == c6536oI) {
                objI5 = T03.h(Float.valueOf(0.35f), h53);
                c7639sQ.l0(objI5);
            }
            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) objI5;
            Object objI6 = AbstractC9355yo2.i(1168249658, c7639sQ, false);
            if (objI6 == c6536oI) {
                objI6 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI6);
            }
            InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) objI6;
            Object objI7 = AbstractC9355yo2.i(1168251353, c7639sQ, false);
            if (objI7 == c6536oI) {
                objI7 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg2 = (C2628Zg2) objI7;
            Object objI8 = AbstractC9355yo2.i(1168259665, c7639sQ, false);
            if (objI8 == c6536oI) {
                objI8 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg3 = (C2628Zg2) objI8;
            Object objI9 = AbstractC9355yo2.i(1168262098, c7639sQ, false);
            if (objI9 == c6536oI) {
                objI9 = T03.h(null, h53);
                c7639sQ.l0(objI9);
            }
            InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) objI9;
            Object objI10 = AbstractC9355yo2.i(1168264759, c7639sQ, false);
            if (objI10 == c6536oI) {
                objI10 = T03.h(Float.valueOf(0.0f), h53);
                c7639sQ.l0(objI10);
            }
            InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) objI10;
            Object objI11 = AbstractC9355yo2.i(1168266522, c7639sQ, false);
            if (objI11 == c6536oI) {
                objI11 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI11);
            }
            InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) objI11;
            Object objI12 = AbstractC9355yo2.i(1168270768, c7639sQ, false);
            if (objI12 == c6536oI) {
                objI12 = T03.h(null, h53);
                c7639sQ.l0(objI12);
            }
            InterfaceC6123mk1 interfaceC6123mk11 = (InterfaceC6123mk1) objI12;
            Object objI13 = AbstractC9355yo2.i(1168279290, c7639sQ, false);
            if (objI13 == c6536oI) {
                objI13 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI13);
            }
            InterfaceC6123mk1 interfaceC6123mk12 = (InterfaceC6123mk1) objI13;
            Object objI14 = AbstractC9355yo2.i(1168280983, c7639sQ, false);
            if (objI14 == c6536oI) {
                objI14 = T03.h("", h53);
                c7639sQ.l0(objI14);
            }
            InterfaceC6123mk1 interfaceC6123mk13 = (InterfaceC6123mk1) objI14;
            Object objI15 = AbstractC9355yo2.i(1168282743, c7639sQ, false);
            if (objI15 == c6536oI) {
                objI15 = T03.h("", h53);
                c7639sQ.l0(objI15);
            }
            InterfaceC6123mk1 interfaceC6123mk14 = (InterfaceC6123mk1) objI15;
            Object objI16 = AbstractC9355yo2.i(1168284378, c7639sQ, false);
            if (objI16 == c6536oI) {
                objI16 = T03.h(Boolean.FALSE, h53);
                c7639sQ.l0(objI16);
            }
            InterfaceC6123mk1 interfaceC6123mk15 = (InterfaceC6123mk1) objI16;
            Object objI17 = AbstractC9355yo2.i(1168286019, c7639sQ, false);
            if (objI17 == c6536oI) {
                objI17 = AbstractC3708dj.h(c7639sQ);
            }
            C2628Zg2 c2628Zg4 = (C2628Zg2) objI17;
            c7639sQ.r(false);
            List listSingletonList = Collections.singletonList("owner");
            Boolean bool = (Boolean) interfaceC6123mk2.getValue();
            bool.getClass();
            A03.e(c7639sQ, new HN2(cg2H, interfaceC6123mk2, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk14, null), bool);
            A03.e(c7639sQ, new JN2(cg2H, context, interfaceC6123mk7, interfaceC6123mk13, interfaceC6123mk1, c2628Zg2, c2628Zg3, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk8, interfaceC6123mk9, null), UG2.a);
            AbstractC2904ai3.d(AbstractC5952m63.i(R.string.settings_voice_guardian_title, c7639sQ), "page.guardian", ZF2.m(-1642090847, c7639sQ, new UN2(c2628Zg2, c2628Zg3, c2628Zg4, interfaceC6123mk7, context, cg2H, interfaceC6123mk13, interfaceC6123mk2, interfaceC6123mk12, interfaceC6123mk10, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk14, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk9, interfaceC6123mk8, interfaceC6123mk15, interfaceC6123mk11, (C3639dU) wu, listSingletonList)), c7639sQ, 432);
            if (((Boolean) interfaceC6123mk10.getValue()).booleanValue()) {
                boolean z = true;
                if (!(c2628Zg2 instanceof Collection) || !c2628Zg2.isEmpty()) {
                    ListIterator listIterator = c2628Zg2.listIterator();
                    while (true) {
                        C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                        if (!c2042Tq0.hasNext()) {
                            break;
                        } else if (AbstractC2894ag3.b(((C7866tF2) c2042Tq0.next()).P, "boss")) {
                            z = false;
                            break;
                        }
                    }
                }
                boolean z2 = z;
                a(z2, new C2397Xb(cg2H, interfaceC6123mk10, interfaceC6123mk11, interfaceC6123mk12, interfaceC6123mk13, 24), new VN2(cg2H, interfaceC6123mk10, interfaceC6123mk11, interfaceC6123mk13, interfaceC6123mk12, c2628Zg2, c2628Zg3, interfaceC6123mk2, interfaceC6123mk3, interfaceC6123mk4, interfaceC6123mk5, interfaceC6123mk6, interfaceC6123mk8, interfaceC6123mk9), (C5911ly1) interfaceC6123mk11.getValue(), c7639sQ, 0);
            }
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C6233n91(i, 23);
        }
    }

    public static final void d(InterfaceC6123mk1 interfaceC6123mk1, float f) {
        interfaceC6123mk1.setValue(Float.valueOf(f));
    }

    public static final void e(InterfaceC6123mk1 interfaceC6123mk1, float f) {
        interfaceC6123mk1.setValue(Float.valueOf(f));
    }

    public static final boolean f(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final void g(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final float h(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Number) interfaceC6123mk1.getValue()).floatValue();
    }

    public static final boolean i(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final C1095Kn0 j(InterfaceC6123mk1 interfaceC6123mk1) {
        return (C1095Kn0) interfaceC6123mk1.getValue();
    }

    public static final void k(InterfaceC6123mk1 interfaceC6123mk1, boolean z) {
        interfaceC6123mk1.setValue(Boolean.valueOf(z));
    }

    public static final boolean l(InterfaceC6123mk1 interfaceC6123mk1) {
        return ((Boolean) interfaceC6123mk1.getValue()).booleanValue();
    }

    public static final void m(C2628Zg2 c2628Zg2, C2628Zg2 c2628Zg3, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7) {
        C9238yN2 c9238yN2 = C9238yN2.a;
        if (C9238yN2.F() && !C9238yN2.y()) {
            C9238yN2.o();
            C9238yN2.k0(false);
        }
        interfaceC6123mk1.setValue(Boolean.valueOf(C9238yN2.F()));
        interfaceC6123mk2.setValue(Boolean.valueOf(C9238yN2.o));
        interfaceC6123mk3.setValue(C9238yN2.r);
        d(interfaceC6123mk4, C9238yN2.q);
        interfaceC6123mk5.setValue(Float.valueOf(C9238yN2.A()));
        c2628Zg2.clear();
        c2628Zg2.addAll(C9238yN2.I());
        c2628Zg3.clear();
        List listR0 = C9238yN2.r0();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (!((C8702wN2) obj).f) {
                arrayList.add(obj);
            }
        }
        c2628Zg3.addAll(arrayList);
        C9238yN2 c9238yN3 = C9238yN2.a;
        interfaceC6123mk6.setValue(C9238yN2.z());
        e(interfaceC6123mk7, C9238yN2.M);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    public static final String n(String str, String str2, C7639sQ c7639sQ) {
        Integer numValueOf;
        c7639sQ.b0(143578772);
        int iHashCode = str.hashCode();
        if (iHashCode != -1924109647) {
            if (iHashCode != 104283181) {
                if (iHashCode == 1062292457 && str.equals("rdn2b6s")) {
                    numValueOf = Integer.valueOf(R.string.settings_voice_guardian_model_label_powerful);
                } else {
                    numValueOf = null;
                }
            } else if (str.equals("mvid1")) {
                numValueOf = Integer.valueOf(R.string.settings_voice_guardian_model_mvid1_label);
            } else {
                numValueOf = null;
            }
        } else if (str.equals("ecapa6s")) {
            numValueOf = Integer.valueOf(R.string.settings_voice_guardian_model_label_light);
        } else {
            numValueOf = null;
        }
        String strI = numValueOf != null ? AbstractC5952m63.i(numValueOf.intValue(), c7639sQ) : null;
        if (strI != null) {
            str2 = strI;
        }
        c7639sQ.r(false);
        return str2;
    }

    public static final String o(CG2 cg2, String str) {
        switch (str.hashCode()) {
            case -1281860764:
                return !str.equals("family") ? str : cg2.a(new Object[0], R.string.settings_voice_guardian_role_family);
            case -1266283874:
                return !str.equals("friend") ? str : cg2.a(new Object[0], R.string.settings_voice_guardian_role_friend);
            case -284840886:
                return !str.equals("unknown") ? str : cg2.a(new Object[0], R.string.settings_voice_guardian_role_unknown);
            case -21437972:
                return !str.equals("blocked") ? str : cg2.a(new Object[0], R.string.settings_voice_guardian_role_blocked);
            case 3029869:
                return !str.equals("boss") ? str : cg2.a(new Object[0], R.string.settings_voice_guardian_role_boss);
            case 98708952:
                return !str.equals("guest") ? str : cg2.a(new Object[0], R.string.settings_voice_guardian_role_guest);
            default:
                return str;
        }
    }

    public static String p(Context context) {
        Object nu1;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null) {
                nu1 = "none";
            } else {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                boolean z = false;
                if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                    z = true;
                }
                nu1 = activeNetwork.getNetworkHandle() + ":" + z;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? "none" : nu1);
    }

    public static EnumC0871Ij0 q(Context context) {
        Object nu1;
        Object nu2;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            nu1 = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        NetworkCapabilities networkCapabilities = (NetworkCapabilities) nu1;
        boolean z = networkCapabilities != null;
        boolean z2 = networkCapabilities != null && networkCapabilities.hasCapability(12);
        boolean z3 = networkCapabilities != null && networkCapabilities.hasCapability(16);
        boolean z4 = networkCapabilities != null && networkCapabilities.hasTransport(4);
        if (networkCapabilities == null) {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                nu2 = Boolean.valueOf((activeNetworkInfo != null ? activeNetworkInfo.getDetailedState() : null) == NetworkInfo.DetailedState.BLOCKED);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj = Boolean.FALSE;
            if (nu2 instanceof NU1) {
                nu2 = obj;
            }
            if (((Boolean) nu2).booleanValue()) {
                return EnumC0871Ij0.S;
            }
        }
        if (!z) {
            return EnumC0871Ij0.O;
        }
        if (z2 && z3) {
            return z4 ? EnumC0871Ij0.R : EnumC0871Ij0.Q;
        }
        return EnumC0871Ij0.P;
    }

    public static final void r(String str) {
        throw new IllegalArgumentException(str);
    }
}
