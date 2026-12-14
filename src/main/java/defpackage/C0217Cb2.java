package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Cb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0217Cb2 {
    public static final C0217Cb2 a = new C0217Cb2();
    public static final C2544Yl2 b = U63.a(C8491vb2.a);
    public static final C3639dU c = AbstractC8746wY2.d(AbstractC1743Qt1.b(F63.b(), AbstractC5651l00.b));

    /* JADX WARN: Code duplicated, block: B:100:0x029b  */
    /* JADX WARN: Code duplicated, block: B:102:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:113:0x030f  */
    /* JADX WARN: Code duplicated, block: B:116:0x031b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0326  */
    /* JADX WARN: Code duplicated, block: B:122:0x032e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0332  */
    /* JADX WARN: Code duplicated, block: B:127:0x037f  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0180  */
    /* JADX WARN: Code duplicated, block: B:58:0x018c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0196  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0241  */
    /* JADX WARN: Code duplicated, block: B:92:0x0252  */
    /* JADX WARN: Code duplicated, block: B:97:0x028e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [Q50] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    public static final Object a(C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU, Context context, String str) throws JSONException {
        C9563zb2 c9563zb2;
        Object objH;
        C4410gM c4410gM;
        C7955tb2 c7955tb2;
        String str2;
        C2295Wb1 c2295Wb1;
        Object next;
        String str3;
        String str4;
        C7955tb2 c7955tb3;
        C3064bK c3064bK2;
        C2295Wb1 c2295Wb2;
        String str5;
        C4410gM c4410gM2;
        C3064bK c3064bK3;
        String str6;
        String str7;
        C7955tb2 c7955tb4;
        C4410gM c4410gM3;
        Object objA;
        String str8;
        C3064bK c3064bK4;
        C4410gM c4410gM4;
        InterfaceC6884pb2 interfaceC6884pb2;
        JSONObject jSONObject;
        C6352nc1 c6352nc1D;
        ?? arrayList;
        InterfaceC6084mc1 c3942ec1;
        InterfaceC6884pb2 interfaceC6884pb3;
        InterfaceC6084mc1 interfaceC6084mc1D;
        ExecutorC8203uX executorC8203uX;
        C0009Ab2 c0009Ab2;
        InterfaceC6084mc1 interfaceC6084mc1;
        C3064bK c3064bK5;
        C7955tb2 c7955tb5;
        C3136bb2 c3136bb2D;
        Object objH2;
        C2295Wb1 c2295Wb3;
        C3136bb2 c3136bb2;
        C3064bK c3064bK6;
        boolean zBooleanValue;
        List listC;
        StringBuilder sb;
        String str9;
        C3064bK c3064bK7 = c3064bK;
        int i = 1;
        if (interfaceC4174fU instanceof C9563zb2) {
            c9563zb2 = (C9563zb2) interfaceC4174fU;
            int i2 = c9563zb2.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9563zb2.Y = i2 - Integer.MIN_VALUE;
            } else {
                c9563zb2 = new C9563zb2(interfaceC4174fU);
            }
        } else {
            c9563zb2 = new C9563zb2(interfaceC4174fU);
        }
        Object obj = c9563zb2.X;
        XU xu = XU.O;
        int i3 = c9563zb2.Y;
        if (i3 != 0) {
            if (i3 == 1) {
                C7955tb2 c7955tb6 = (C7955tb2) c9563zb2.U;
                C4410gM c4410gM5 = (C4410gM) c9563zb2.T;
                String str10 = (String) c9563zb2.S;
                C3064bK c3064bK8 = c9563zb2.R;
                Gg3.i(obj);
                c7955tb2 = c7955tb6;
                c3064bK7 = c3064bK8;
                c4410gM = c4410gM5;
                objH = obj;
                str2 = str10;
            } else if (i3 == 2) {
                str7 = c9563zb2.W;
                c2295Wb1 = c9563zb2.V;
                c7955tb4 = (C7955tb2) c9563zb2.U;
                c4410gM3 = (C4410gM) c9563zb2.T;
                str6 = (String) c9563zb2.S;
                c3064bK3 = c9563zb2.R;
                Gg3.i(obj);
                interfaceC6884pb2 = (InterfaceC6884pb2) obj;
                if (interfaceC6884pb2 instanceof C6080mb2) {
                    return c(c3064bK3, str6, interfaceC6884pb2, false);
                }
                jSONObject = ((C6080mb2) interfaceC6884pb2).a;
                if (!jSONObject.optBoolean("success", false)) {
                    return b(c3064bK3, str6, AbstractC6888pc1.d(jSONObject));
                }
                c6352nc1D = S03.d(jSONObject.optJSONObject("plan"));
                if (c6352nc1D != null || !AbstractC2894ag3.b(c6352nc1D.a, "active")) {
                    return b(c3064bK3, str6, new C4478gc1(c6352nc1D, AbstractC2894ag3.b(c6352nc1D != null ? c6352nc1D.a : null, "expired")));
                }
                if (!jSONObject.optBoolean("available", false)) {
                    String strOptString = jSONObject.optString("why");
                    if (AbstractC2894ag3.b(strOptString, "taken") || AbstractC8011tn2.o(strOptString)) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("suggestions");
                        if (jSONArrayOptJSONArray != null) {
                            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                            YB0 it = zb0O.iterator();
                            while (it.Q) {
                                arrayList2.add(jSONArrayOptJSONArray.optString(it.a()));
                            }
                            arrayList = new ArrayList();
                            for (Object obj2 : arrayList2) {
                                if (!AbstractC8011tn2.o((String) obj2)) {
                                    arrayList.add(obj2);
                                }
                            }
                        } else {
                            arrayList = Q50.O;
                        }
                        c3942ec1 = new C3942ec1(str6, arrayList);
                    } else {
                        c3942ec1 = new C2503Yb1(str6, strOptString, jSONObject.optString("detail"));
                    }
                    return b(c3064bK3, str6, c3942ec1);
                }
                c7955tb3 = c7955tb4;
                c4410gM2 = c4410gM3;
                c3064bK2 = c3064bK3;
                str4 = str7;
                c2295Wb2 = c2295Wb1;
                str5 = str6;
                Map map = c2295Wb2.a;
                c9563zb2.R = c3064bK2;
                c9563zb2.S = str5;
                c9563zb2.T = c4410gM2;
                c9563zb2.U = c7955tb3;
                c9563zb2.V = c2295Wb2;
                c9563zb2.W = null;
                c9563zb2.Y = 3;
                c7955tb3.getClass();
                objA = c7955tb3.a("deploy", 85000L, new C0317Da2(str5, str4, (LinkedHashMap) map, i), c9563zb2);
                if (objA == xu) {
                    return xu;
                }
                str8 = str5;
                c3064bK4 = c3064bK2;
                c4410gM4 = c4410gM2;
                obj = objA;
                interfaceC6884pb3 = (InterfaceC6884pb2) obj;
                if (!(interfaceC6884pb3 instanceof C6080mb2)) {
                    return c(c3064bK4, str8, interfaceC6884pb3, true);
                }
                interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                    return b(c3064bK4, str8, interfaceC6084mc1D);
                }
                executorC8203uX = AbstractC5651l00.b;
                c0009Ab2 = new C0009Ab2(c4410gM4, interfaceC6084mc1D, c3064bK4, null);
                c9563zb2.R = c3064bK4;
                c9563zb2.S = c7955tb3;
                c9563zb2.T = c2295Wb2;
                c9563zb2.U = interfaceC6084mc1D;
                c9563zb2.V = null;
                c9563zb2.Y = 4;
                if (AbstractC5030if3.h(executorC8203uX, c0009Ab2, c9563zb2) == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK5 = c3064bK4;
                c7955tb5 = c7955tb3;
                LQ1 lq1 = C5544kb2.a;
                c3136bb2D = C5544kb2.d(interfaceC6084mc1);
                c9563zb2.R = c3064bK5;
                c9563zb2.S = c2295Wb2;
                c9563zb2.T = interfaceC6084mc1;
                c9563zb2.U = c3136bb2D;
                c9563zb2.Y = 5;
                c7955tb5.getClass();
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(((C3675dc1) interfaceC6084mc1).b, null), c9563zb2);
                if (objH2 == xu) {
                    return xu;
                }
                c2295Wb3 = c2295Wb2;
                c3136bb2 = c3136bb2D;
                obj = objH2;
                c3064bK6 = c3064bK5;
            } else if (i3 == 3) {
                c2295Wb2 = c9563zb2.V;
                C7955tb2 c7955tb7 = (C7955tb2) c9563zb2.U;
                c4410gM4 = (C4410gM) c9563zb2.T;
                str8 = (String) c9563zb2.S;
                c3064bK4 = c9563zb2.R;
                Gg3.i(obj);
                c7955tb3 = c7955tb7;
                interfaceC6884pb3 = (InterfaceC6884pb2) obj;
                if (!(interfaceC6884pb3 instanceof C6080mb2)) {
                    return c(c3064bK4, str8, interfaceC6884pb3, true);
                }
                interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                    return b(c3064bK4, str8, interfaceC6084mc1D);
                }
                executorC8203uX = AbstractC5651l00.b;
                c0009Ab2 = new C0009Ab2(c4410gM4, interfaceC6084mc1D, c3064bK4, null);
                c9563zb2.R = c3064bK4;
                c9563zb2.S = c7955tb3;
                c9563zb2.T = c2295Wb2;
                c9563zb2.U = interfaceC6084mc1D;
                c9563zb2.V = null;
                c9563zb2.Y = 4;
                if (AbstractC5030if3.h(executorC8203uX, c0009Ab2, c9563zb2) == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK5 = c3064bK4;
                c7955tb5 = c7955tb3;
                LQ1 lq2 = C5544kb2.a;
                c3136bb2D = C5544kb2.d(interfaceC6084mc1);
                c9563zb2.R = c3064bK5;
                c9563zb2.S = c2295Wb2;
                c9563zb2.T = interfaceC6084mc1;
                c9563zb2.U = c3136bb2D;
                c9563zb2.Y = 5;
                c7955tb5.getClass();
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(((C3675dc1) interfaceC6084mc1).b, null), c9563zb2);
                if (objH2 == xu) {
                    return xu;
                }
                c2295Wb3 = c2295Wb2;
                c3136bb2 = c3136bb2D;
                obj = objH2;
                c3064bK6 = c3064bK5;
            } else if (i3 == 4) {
                InterfaceC6084mc1 interfaceC6084mc2 = (InterfaceC6084mc1) c9563zb2.U;
                C2295Wb1 c2295Wb4 = (C2295Wb1) c9563zb2.T;
                c7955tb5 = (C7955tb2) c9563zb2.S;
                c3064bK5 = c9563zb2.R;
                Gg3.i(obj);
                interfaceC6084mc1 = interfaceC6084mc2;
                c2295Wb2 = c2295Wb4;
                LQ1 lq3 = C5544kb2.a;
                c3136bb2D = C5544kb2.d(interfaceC6084mc1);
                c9563zb2.R = c3064bK5;
                c9563zb2.S = c2295Wb2;
                c9563zb2.T = interfaceC6084mc1;
                c9563zb2.U = c3136bb2D;
                c9563zb2.Y = 5;
                c7955tb5.getClass();
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(((C3675dc1) interfaceC6084mc1).b, null), c9563zb2);
                if (objH2 == xu) {
                    return xu;
                }
                c2295Wb3 = c2295Wb2;
                c3136bb2 = c3136bb2D;
                obj = objH2;
                c3064bK6 = c3064bK5;
            } else {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3136bb2 = (C3136bb2) c9563zb2.U;
                interfaceC6084mc1 = (InterfaceC6084mc1) c9563zb2.T;
                c2295Wb3 = (C2295Wb1) c9563zb2.S;
                c3064bK6 = c9563zb2.R;
                Gg3.i(obj);
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            Set set = AbstractC6888pc1.a;
            listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb3.a);
            sb = new StringBuilder();
            if (!zBooleanValue) {
                sb.append(" It was published, but this phone could not open it yet; a new address can take a minute.");
            }
            if (!listC.isEmpty()) {
                int size = listC.size();
                String str11 = listC.size() != 1 ? "s" : "";
                if (listC.size() == 1) {
                    str9 = "is";
                } else {
                    str9 = "are";
                }
                sb.append(AbstractC1329Mu.j(AbstractC0094Ax.k(" The page links to ", size, " file", str11, " that "), str9, " not in the project: ", AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 3), ", ", null, null, null, 62), "."));
            }
            C3675dc1 c3675dc1 = (C3675dc1) interfaceC6084mc1;
            return new C8223ub2(c3064bK6.b, c3675dc1.a, new C3136bb2(c3136bb2.d, c3136bb2.b, AbstractC3708dj.j(c3136bb2.c, sb.toString()), c3136bb2.a), c3675dc1.b);
        }
        Gg3.i(obj);
        C4410gM c4410gM6 = new C4410gM(context);
        C7955tb2 c7955tb8 = new C7955tb2(context);
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C0113Bb2 c0113Bb2 = new C0113Bb2(c4410gM6, c3064bK7, null);
        c9563zb2.R = c3064bK7;
        c9563zb2.S = str;
        c9563zb2.T = c4410gM6;
        c9563zb2.U = c7955tb8;
        c9563zb2.Y = 1;
        objH = AbstractC5030if3.h(executorC8203uX2, c0113Bb2, c9563zb2);
        if (objH == xu) {
            return xu;
        }
        c4410gM = c4410gM6;
        c7955tb2 = c7955tb8;
        str2 = str;
        c2295Wb1 = (C2295Wb1) objH;
        Iterator it2 = c2295Wb1.a.keySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            String str12 = (String) next;
            if (AbstractC2894ag3.b(str12, c3064bK7.e) && XJ.b(str12)) {
                break;
            }
        }
        String str13 = (String) next;
        if (str13 == null) {
            Set set2 = XJ.a;
            String strE = XJ.e(AbstractC6552oM.q0(c2295Wb1.a.keySet()));
            if (strE == null || !XJ.b(strE)) {
                strE = null;
            }
            if (strE == null) {
                return b(c3064bK7, str2, new C2607Zb1("empty", ""));
            }
            str3 = strE;
        } else {
            str3 = str13;
        }
        if (!AbstractC2894ag3.b(c3064bK7.j, str2)) {
            c9563zb2.R = c3064bK7;
            c9563zb2.S = str2;
            c9563zb2.T = c4410gM;
            c9563zb2.U = c7955tb2;
            c9563zb2.V = c2295Wb1;
            c9563zb2.W = str3;
            c9563zb2.Y = 2;
            c7955tb2.getClass();
            C4410gM c4410gM7 = c4410gM;
            C7955tb2 c7955tb9 = c7955tb2;
            Object objA2 = c7955tb2.a("check", 25000L, new BY0(str2, 29), c9563zb2);
            if (objA2 == xu) {
                return xu;
            }
            c3064bK3 = c3064bK7;
            str6 = str2;
            obj = objA2;
            str7 = str3;
            c7955tb4 = c7955tb9;
            c4410gM3 = c4410gM7;
            interfaceC6884pb2 = (InterfaceC6884pb2) obj;
            if (interfaceC6884pb2 instanceof C6080mb2) {
                return c(c3064bK3, str6, interfaceC6884pb2, false);
            }
            jSONObject = ((C6080mb2) interfaceC6884pb2).a;
            if (!jSONObject.optBoolean("success", false)) {
                return b(c3064bK3, str6, AbstractC6888pc1.d(jSONObject));
            }
            c6352nc1D = S03.d(jSONObject.optJSONObject("plan"));
            if (c6352nc1D != null) {
            }
            return b(c3064bK3, str6, new C4478gc1(c6352nc1D, AbstractC2894ag3.b(c6352nc1D != null ? c6352nc1D.a : null, "expired")));
        }
        str4 = str3;
        c7955tb3 = c7955tb2;
        c3064bK2 = c3064bK7;
        c2295Wb2 = c2295Wb1;
        str5 = str2;
        c4410gM2 = c4410gM;
        Map map2 = c2295Wb2.a;
        c9563zb2.R = c3064bK2;
        c9563zb2.S = str5;
        c9563zb2.T = c4410gM2;
        c9563zb2.U = c7955tb3;
        c9563zb2.V = c2295Wb2;
        c9563zb2.W = null;
        c9563zb2.Y = 3;
        c7955tb3.getClass();
        objA = c7955tb3.a("deploy", 85000L, new C0317Da2(str5, str4, (LinkedHashMap) map2, i), c9563zb2);
        if (objA == xu) {
            return xu;
        }
        str8 = str5;
        c3064bK4 = c3064bK2;
        c4410gM4 = c4410gM2;
        obj = objA;
        interfaceC6884pb3 = (InterfaceC6884pb2) obj;
        if (!(interfaceC6884pb3 instanceof C6080mb2)) {
            return c(c3064bK4, str8, interfaceC6884pb3, true);
        }
        interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
        if (!(interfaceC6084mc1D instanceof C3675dc1)) {
            return b(c3064bK4, str8, interfaceC6084mc1D);
        }
        executorC8203uX = AbstractC5651l00.b;
        c0009Ab2 = new C0009Ab2(c4410gM4, interfaceC6084mc1D, c3064bK4, null);
        c9563zb2.R = c3064bK4;
        c9563zb2.S = c7955tb3;
        c9563zb2.T = c2295Wb2;
        c9563zb2.U = interfaceC6084mc1D;
        c9563zb2.V = null;
        c9563zb2.Y = 4;
        if (AbstractC5030if3.h(executorC8203uX, c0009Ab2, c9563zb2) == xu) {
            return xu;
        }
        interfaceC6084mc1 = interfaceC6084mc1D;
        c3064bK5 = c3064bK4;
        c7955tb5 = c7955tb3;
        LQ1 lq4 = C5544kb2.a;
        c3136bb2D = C5544kb2.d(interfaceC6084mc1);
        c9563zb2.R = c3064bK5;
        c9563zb2.S = c2295Wb2;
        c9563zb2.T = interfaceC6084mc1;
        c9563zb2.U = c3136bb2D;
        c9563zb2.Y = 5;
        c7955tb5.getClass();
        objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(((C3675dc1) interfaceC6084mc1).b, null), c9563zb2);
        if (objH2 == xu) {
            return xu;
        }
        c2295Wb3 = c2295Wb2;
        c3136bb2 = c3136bb2D;
        obj = objH2;
        c3064bK6 = c3064bK5;
        zBooleanValue = ((Boolean) obj).booleanValue();
        Set set3 = AbstractC6888pc1.a;
        listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb3.a);
        sb = new StringBuilder();
        if (!zBooleanValue) {
            sb.append(" It was published, but this phone could not open it yet; a new address can take a minute.");
        }
        if (!listC.isEmpty()) {
            int size2 = listC.size();
            if (listC.size() != 1) {
            }
            if (listC.size() == 1) {
                str9 = "is";
            } else {
                str9 = "are";
            }
            sb.append(AbstractC1329Mu.j(AbstractC0094Ax.k(" The page links to ", size2, " file", str11, " that "), str9, " not in the project: ", AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 3), ", ", null, null, null, 62), "."));
        }
        C3675dc1 c3675dc2 = (C3675dc1) interfaceC6084mc1;
        return new C8223ub2(c3064bK6.b, c3675dc2.a, new C3136bb2(c3136bb2.d, c3136bb2.b, AbstractC3708dj.j(c3136bb2.c, sb.toString()), c3136bb2.a), c3675dc2.b);
    }

    public static final C8223ub2 b(C3064bK c3064bK, String str, InterfaceC6084mc1 interfaceC6084mc1) {
        String str2 = c3064bK.b;
        LQ1 lq1 = C5544kb2.a;
        return new C8223ub2(str2, str, C5544kb2.d(interfaceC6084mc1));
    }

    public static final C8223ub2 c(C3064bK c3064bK, String str, InterfaceC6884pb2 interfaceC6884pb2, boolean z) {
        String strA;
        String str2 = c3064bK.b;
        if (interfaceC6884pb2 instanceof C6348nb2) {
            LQ1 lq1 = C5544kb2.a;
            strA = C5544kb2.a(AbstractC6494o8.t(((C6348nb2) interfaceC6884pb2).a), z);
        } else if (interfaceC6884pb2 instanceof C6616ob2) {
            LQ1 lq2 = C5544kb2.a;
            strA = ((C6616ob2) interfaceC6884pb2).a ? "The answer could not be trusted because this phone's date or time is wrong. Set the time to automatic and try again." : "Something answered that could not prove it was Maya's server. Try another network.";
        } else if (AbstractC2894ag3.b(interfaceC6884pb2, C5812lb2.a)) {
            strA = "There is no licence key on this phone.";
        } else {
            if (!(interfaceC6884pb2 instanceof C6080mb2)) {
                throw new C6288nN();
            }
            strA = "The server answered with nothing usable.";
        }
        return new C8223ub2(str2, str, new C3136bb2(3, "No answer", strA, false));
    }
}
