package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: yg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9320yg2 {
    public static final List a = AbstractC6820pM.i("laal", "hari", "peeli", "neeli");

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static String a(int i) {
        Object objJ;
        if (i >= 0) {
            List list = a;
            if (i <= AbstractC6820pM.f(list)) {
                objJ = list.get(i);
            } else {
                objJ = AbstractC6494o8.j("goti ", i + 1);
            }
        } else {
            objJ = AbstractC6494o8.j("goti ", i + 1);
        }
        return (String) objJ;
    }

    public static String b(ArrayList arrayList, C7739sm2 c7739sm2, List list) {
        StringBuilder sb = new StringBuilder("[SAANP SEEDHI]");
        sb.append(" Jab tum baat kar rahe the, " + arrayList.size() + " chaalein hui: ");
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            sb.append(i2 + ") ");
            sb.append((String) obj);
            sb.append(". ");
            i = i2;
        }
        boolean z = c7739sm2.i;
        sb.append(z ? c(c7739sm2.a, list) : g(c7739sm2, list));
        sb.append(' ');
        sb.append(l(c7739sm2.j, list));
        sb.append(' ');
        sb.append(z ? "Jeet ya haar pe dil se ek-do line bolo, aur poochho ek game aur?" : "Ek-do line me game ka haal bolo, sabse mazedaar baat pe; har chaal dohrana nahi. Koi number khud mat banana.");
        return sb.toString();
    }

    public static String c(int i, List list) {
        String strM;
        String str;
        C4325g22 c4325g22 = (C4325g22) AbstractC6552oM.L(i, list);
        int i2 = c4325g22 != null ? c4325g22.a : 0;
        int i3 = i2 == 0 ? -1 : AbstractC9052xg2.a[AbstractC0094Ax.C(i2)];
        if (i3 == -1) {
            return "GAME KHATAM.";
        }
        if (i3 == 1) {
            return "GAME KHATAM: Boss 100 pe pahunche aur JEET gaye!";
        }
        if (i3 == 2) {
            strM = m(i, list);
            str = " 100 pe pahunchi, TUM jeet gayi.";
        } else {
            if (i3 != 3) {
                throw new C6288nN();
            }
            strM = m(i, list);
            str = " 100 pe pahunche aur jeet gaye.";
        }
        return AbstractC6079mb1.e("GAME KHATAM: ", strM, str);
    }

    public static String d(C7739sm2 c7739sm2, C4499gg2 c4499gg2, List list, boolean z) {
        ArrayList arrayListQ = AbstractC6190n03.q(c7739sm2, c4499gg2);
        StringBuilder sb = new StringBuilder("[SAANP SEEDHI] ");
        sb.append(k(c7739sm2, list, z));
        sb.append(". ");
        String strE = e(arrayListQ, c7739sm2, list);
        if (strE.length() <= 0) {
            strE = null;
        }
        if (strE != null) {
            sb.append(strE);
            sb.append(' ');
        }
        boolean z2 = c7739sm2.i;
        if (z2) {
            sb.append(c(c7739sm2.a, list));
            sb.append(' ');
        } else {
            sb.append(g(c7739sm2, list));
            sb.append(' ');
        }
        sb.append(l(c7739sm2.j, list));
        sb.append(' ');
        sb.append(z2 ? "Jeet ya haar pe dil se ek-do line bolo, aur poochho ek game aur?" : "Ek chhoti mazedaar line bolo jaise dost game me bolte hain (saanp pe mazaak, seedhi pe khushi, 100 ke paas wali tension); har chaal pe lambi commentary nahi. Koi number ya ghar khud mat banana.");
        return sb.toString();
    }

    public static String e(ArrayList arrayList, C7739sm2 c7739sm2, List list) {
        String strM = m(c7739sm2.a, list);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.contains(EnumC5846li1.P)) {
            arrayList2.add("bahut bada saanp tha");
        }
        if (arrayList.contains(EnumC5846li1.R)) {
            arrayList2.add("bahut lambi seedhi thi");
        }
        if (arrayList.contains(EnumC5846li1.V)) {
            arrayList2.add(strM + " ab 100 ke bilkul paas (" + (100 - c7739sm2.e) + " ghar baaki)");
        }
        if (arrayList.contains(EnumC5846li1.W)) {
            arrayList2.add(strM + " ab sabse aage");
        }
        if (arrayList.contains(EnumC5846li1.X)) {
            arrayList2.add(strM + " ab sabse aage nahi rahe");
        }
        return arrayList2.isEmpty() ? "" : AbstractC6079mb1.e("Khaas: ", AbstractC6552oM.Q(arrayList2, "; ", null, null, null, 62), ".");
    }

    public static String f(C7739sm2 c7739sm2) {
        String strH;
        String str;
        String str2;
        int i = c7739sm2.c;
        int i2 = c7739sm2.g;
        if (i2 == 3) {
            strH = h(i);
            str = "lagatar teesra 6: niyam se ye chaal bekaar, goti ";
            str2 = " pe hi rahi aur baari khatam";
        } else {
            if (i2 != 2) {
                int i3 = c7739sm2.d;
                int i4 = c7739sm2.e;
                int i5 = c7739sm2.f;
                if (i5 == 2) {
                    return i(i) + " " + i3 + " pe aaye, SEEDHI mili, chadh ke " + i4 + " pe pahunche (+" + (i4 - i3) + ")";
                }
                if (i5 != 3) {
                    return AbstractC0707Gu0.l(i4, i(i), " ", " pe");
                }
                return i(i) + " " + i3 + " pe aaye, SAANP ne kaat liya, " + i4 + " pe gire (-" + (i3 - i4) + ")";
            }
            strH = h(i);
            str = "par 100 se aage nikal jaata, isliye goti ";
            str2 = " pe hi ruki (theek 100 chahiye)";
        }
        return AbstractC6079mb1.e(str, strH, str2);
    }

    public static String g(C7739sm2 c7739sm2, List list) {
        String strM;
        String str;
        String strE = "";
        if (c7739sm2.i) {
            return "";
        }
        int i = c7739sm2.j.c;
        C4325g22 c4325g22 = (C4325g22) AbstractC6552oM.L(i, list);
        int i2 = c4325g22 != null ? c4325g22.a : 0;
        int i3 = i2 == 0 ? -1 : AbstractC9052xg2.a[AbstractC0094Ax.C(i2)];
        if (i3 != -1) {
            if (i3 != 1) {
                if (i3 == 2) {
                    strM = m(i, list);
                    str = " ki baari: app khud phenkega, tum mat bolna ki kya aayega.";
                } else {
                    if (i3 != 3) {
                        throw new C6288nN();
                    }
                    strM = m(i, list);
                    str = " ki baari (apne phone pe phenkenge).";
                }
                strE = AbstractC6079mb1.e("Ab ", strM, str);
            } else {
                strE = "Ab Boss ki baari (dice wo phenkenge, ya bolein to tum unki jagah).";
            }
        }
        return c7739sm2.h ? AbstractC1258Mc0.j("6 aaya, isliye phir se ", m(i, list), " ki baari. ", strE) : strE;
    }

    public static String h(int i) {
        return i == 0 ? "(abhi board pe nahi)" : AbstractC6494o8.j("ghar ", i);
    }

    public static String i(int i) {
        return i == 0 ? "board pe utre," : AbstractC0094Ax.e(i, " se");
    }

    public static String j(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return "dost";
        }
        List listD0 = AbstractC5868ln2.d0(string.toLowerCase(Locale.ROOT), new char[]{' ', '-', '_', '.', ','}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return string;
        }
        for (String str2 : arrayList) {
            if (AbstractC2894ag3.b(str2, "maya") || AbstractC2894ag3.b(str2, "maaya")) {
                return "dost";
            }
        }
        return string;
    }

    public static String k(C7739sm2 c7739sm2, List list, boolean z) {
        String str = z ? " (tumne Boss ki jagah phenka)" : "";
        String str2 = c7739sm2.i ? ", 100 pe pahunch ke JEET" : "";
        return m(c7739sm2.a, list) + str + " ne " + c7739sm2.b + " phenka: " + f(c7739sm2) + str2;
    }

    public static String l(C4499gg2 c4499gg2, List list) {
        Integer num;
        String strQ = AbstractC6552oM.Q(AbstractC9316yf3.o(0, c4499gg2.a), ", ", null, null, new C5891lt1(22, list, c4499gg2), 30);
        List list2 = c4499gg2.b;
        Integer num2 = (Integer) AbstractC6552oM.T(list2);
        if (num2 != null) {
            int iIntValue = num2.intValue();
            ZB0 zb0E = AbstractC6820pM.e(list2);
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0E.iterator();
            while (it.Q) {
                Object next = it.next();
                if (((Number) list2.get(((Number) next).intValue())).intValue() == iIntValue) {
                    arrayList.add(next);
                }
            }
            num = (Integer) AbstractC6552oM.i0(arrayList);
        } else {
            num = null;
        }
        return AbstractC1258Mc0.j("Jagah: ", strQ, ".", (num == null || ((Number) list2.get(num.intValue())).intValue() <= 0) ? "" : AbstractC6079mb1.e(" Sabse aage: ", m(num.intValue(), list), "."));
    }

    public static String m(int i, List list) {
        C4325g22 c4325g22 = (C4325g22) AbstractC6552oM.L(i, list);
        if (c4325g22 == null) {
            return AbstractC6494o8.j("goti ", i + 1);
        }
        int iC = AbstractC0094Ax.C(c4325g22.a);
        if (iC == 0) {
            return "Boss";
        }
        if (iC == 1) {
            return AbstractC6079mb1.e("tumhari ", a(i), " goti");
        }
        if (iC == 2) {
            return j(c4325g22.b);
        }
        throw new C6288nN();
    }
}
