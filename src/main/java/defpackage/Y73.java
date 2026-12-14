package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y73 {
    public static final void a(String str, DV0 dv0, String str2, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, String str3, String str4, List list, String str5, C7639sQ c7639sQ, int i) {
        c7639sQ.d0(2126628425);
        if ((i & 14) == 0) {
            c7639sQ.g(str);
        }
        if ((i & 112) == 0) {
            c7639sQ.i(dv0);
        }
        if ((i & 896) == 0) {
            c7639sQ.g(str2);
        }
        if ((i & 7168) == 0) {
            c7639sQ.i(interfaceC0035Ai0);
        }
        if ((57344 & i) == 0) {
            c7639sQ.i(interfaceC0035Ai1);
        }
        if ((458752 & i) == 0) {
            c7639sQ.g(str3);
        }
        if ((3670016 & i) == 0) {
            c7639sQ.g(str4);
        }
        if ((234881024 & i) == 0) {
            c7639sQ.g(str5);
        }
        if (AbstractC8011tn2.o(str)) {
            BO1 bo1V = c7639sQ.v();
            if (bo1V != null) {
                bo1V.d = new D0(str, dv0, str2, interfaceC0035Ai0, interfaceC0035Ai1, str3, str4, list, str5, i, 0);
                return;
            }
            return;
        }
        Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
        C4506gi c4506gi = C4506gi.a;
        F91 f91C = C4506gi.c();
        c4506gi.a();
        long j = C4506gi.c().o;
        c4506gi.a();
        long jL = Qh3.l(f91C.t ? 0.18f : 0.13f, C4506gi.c().h, j);
        c4506gi.a();
        Z93.a(C7792t.T, new WZ(1, false, false, false), ZF2.m(1874494418, c7639sQ, new G0(0.82f * ((Configuration) c7639sQ.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp, RW1.b(C4506gi.b().P * 24), jL, j, f91C, str, str4, interfaceC0035Ai0, interfaceC0035Ai1, str5, str2, str3, list, dv0, context)), c7639sQ, 438, 0);
        BO1 bo1V2 = c7639sQ.v();
        if (bo1V2 != null) {
            bo1V2.d = new D0(str, dv0, str2, interfaceC0035Ai0, interfaceC0035Ai1, str3, str4, list, str5, i, 1);
        }
    }

    public static String b(InterfaceC2043Tq1 interfaceC2043Tq1) {
        if (interfaceC2043Tq1 instanceof C1731Qq1) {
            return ((C1731Qq1) interfaceC2043Tq1).b;
        }
        if (!AbstractC2894ag3.b(interfaceC2043Tq1, C1939Sq1.a)) {
            if (interfaceC2043Tq1 instanceof C1835Rq1) {
                return ((C1835Rq1) interfaceC2043Tq1).a;
            }
            if (!(interfaceC2043Tq1 instanceof C1419Nq1)) {
                if (interfaceC2043Tq1 instanceof C1523Oq1) {
                    return ((C1523Oq1) interfaceC2043Tq1).a;
                }
                if (interfaceC2043Tq1 instanceof C1627Pq1) {
                    return ((C1627Pq1) interfaceC2043Tq1).a;
                }
                if (interfaceC2043Tq1 instanceof C1315Mq1) {
                    return ((C1315Mq1) interfaceC2043Tq1).a;
                }
                throw new C6288nN();
            }
        }
        return "";
    }

    public static String c(InterfaceC2043Tq1 interfaceC2043Tq1) {
        if (interfaceC2043Tq1 instanceof C1731Qq1) {
            return "not_on_this_phone/".concat(AbstractC6079mb1.m(((C1731Qq1) interfaceC2043Tq1).a).toLowerCase(Locale.ROOT));
        }
        if (AbstractC2894ag3.b(interfaceC2043Tq1, C1939Sq1.a)) {
            return "pack_missing";
        }
        if (interfaceC2043Tq1 instanceof C1835Rq1) {
            return "pack_broken";
        }
        if (interfaceC2043Tq1 instanceof C1419Nq1) {
            return "key_".concat(((C1419Nq1) interfaceC2043Tq1).a.name().toLowerCase(Locale.ROOT));
        }
        if (interfaceC2043Tq1 instanceof C1523Oq1) {
            return "key_wrong";
        }
        if (interfaceC2043Tq1 instanceof C1627Pq1) {
            return "load_failed";
        }
        if (interfaceC2043Tq1 instanceof C1315Mq1) {
            return "engine_failed";
        }
        throw new C6288nN();
    }

    public static final C0947Jc0 d(File file) {
        int length;
        List list;
        int iK;
        String path = file.getPath();
        char c = File.separatorChar;
        int iK2 = AbstractC5868ln2.K(path, c, 0, false, 4);
        if (iK2 == 0) {
            if (path.length() <= 1 || path.charAt(1) != c || (iK = AbstractC5868ln2.K(path, c, 2, false, 4)) < 0) {
                length = 1;
            } else {
                int iK3 = AbstractC5868ln2.K(path, c, iK + 1, false, 4);
                length = iK3 >= 0 ? iK3 + 1 : path.length();
            }
        } else if (iK2 <= 0 || path.charAt(iK2 - 1) != ':') {
            length = (iK2 == -1 && AbstractC5868ln2.C(path, ':')) ? path.length() : 0;
        } else {
            length = iK2 + 1;
        }
        String strSubstring = path.substring(0, length);
        String strSubstring2 = path.substring(length);
        if (strSubstring2.length() == 0) {
            list = Q50.O;
        } else {
            List listD0 = AbstractC5868ln2.d0(strSubstring2, new char[]{c}, 0, 6);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
            Iterator it = listD0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new C0947Jc0(new File(strSubstring), list);
    }

    public static C7095qN2 e(InterfaceC2043Tq1 interfaceC2043Tq1) {
        String string = AbstractC5868ln2.s0(interfaceC2043Tq1.b() + " " + AbstractC5868ln2.p0(100, interfaceC2043Tq1.c())).toString();
        if (interfaceC2043Tq1 instanceof C1731Qq1) {
            return new C7095qN2(1800000L, 5, string);
        }
        if (interfaceC2043Tq1.equals(C1939Sq1.a) ? true : interfaceC2043Tq1 instanceof C1835Rq1) {
            return new C7095qN2(300000L, 5, string);
        }
        if (!(interfaceC2043Tq1 instanceof C1419Nq1)) {
            if (interfaceC2043Tq1 instanceof C1523Oq1) {
                return new C7095qN2(1800000L, 1, string);
            }
            if (interfaceC2043Tq1 instanceof C1627Pq1) {
                return new C7095qN2(300000L, 6, string);
            }
            if (interfaceC2043Tq1 instanceof C1315Mq1) {
                return new C7095qN2(60000L, 6, string);
            }
            throw new C6288nN();
        }
        int iOrdinal = ((C1419Nq1) interfaceC2043Tq1).a.ordinal();
        if (iOrdinal == 0) {
            return new C7095qN2(60000L, 7, string);
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return new C7095qN2(1800000L, 1, string);
        }
        if (iOrdinal == 3 || iOrdinal == 4) {
            return new C7095qN2(60000L, 7, string);
        }
        throw new C6288nN();
    }
}
