package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: f13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4053f13 {
    public static final char[] a = {'/', '\\', '?', '#', '@'};

    public static String a(String str, boolean z) {
        String strP0;
        String str2;
        String str3;
        if (z) {
            strP0 = AbstractC5868ln2.p0(60, str);
            str2 = "User ki baat me pareshani jaisa kuch tha (suna: \"";
            str3 = "\"), par SOS bhejne ko nahi kaha. ";
        } else {
            strP0 = AbstractC5868ln2.p0(60, str);
            str2 = "User ki baat (suna: \"";
            str3 = "\") se pakka nahi ki SOS chahiye. ";
        }
        return AbstractC6079mb1.e("SOS NAHI bheja (abhi tak). ", AbstractC6079mb1.e(str2, strP0, str3), "Unse ek baar seedha poocho - 'SOS bhejun?' - aur unke 'haan' ke BAAD hi sos_alert dobara call karo. Jab tak bheja na ho, 'bhej rahi hoon' ya 'bhej diya' mat bolna.");
    }

    public static String b(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return null;
        }
        for (int i = 0; i < string.length(); i++) {
            if (Qg3.j(string.charAt(i))) {
                return null;
            }
        }
        char[] cArr = a;
        for (int i2 = 0; i2 < 5; i2++) {
            if (AbstractC5868ln2.K(string, cArr[i2], 0, false, 6) >= 0) {
                return null;
            }
        }
        if (!AbstractC8011tn2.u(string, "[", false)) {
            if (AbstractC5868ln2.K(string, '%', 0, false, 6) >= 0) {
                return null;
            }
            int length = string.length();
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (string.charAt(i4) == ':') {
                    i3++;
                }
            }
            return i3 >= 2 ? AbstractC6079mb1.e("http://[", string, "]") : "http://".concat(string);
        }
        int iK = AbstractC5868ln2.K(string, ']', 0, false, 6);
        if (iK < 1) {
            return null;
        }
        String strSubstring = string.substring(1, iK);
        String strSubstring2 = string.substring(iK + 1);
        if (strSubstring.length() == 0 || AbstractC5868ln2.K(strSubstring, '%', 0, false, 6) >= 0) {
            return null;
        }
        if (strSubstring2.length() <= 0 || AbstractC8011tn2.u(strSubstring2, ":", false)) {
            return AbstractC1258Mc0.j("http://[", strSubstring, "]", strSubstring2);
        }
        return null;
    }

    public static EnumC0714Gw c(String str) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return EnumC0714Gw.Q;
        }
        Map map = AbstractC6392nk2.a;
        String string2 = AbstractC5868ln2.s0(string).toString();
        String str2 = string2 != null ? string2 : "";
        if (str2.length() != 0) {
            String strE = AbstractC6079mb1.e(" ", AbstractC6392nk2.m(AbstractC6392nk2.i(str2)), " ");
            for (C5911ly1 c5911ly1 : AbstractC6392nk2.i0) {
                strE = AbstractC8011tn2.r(strE, (String) c5911ly1.O, (String) c5911ly1.P, false);
            }
            List listD0 = AbstractC5868ln2.d0(strE, new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listD0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                List list = AbstractC6392nk2.e0;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC5868ln2.x((CharSequence) arrayList.get(i), (String) it.next(), false)) {
                            for (int iMax = Math.max(0, i - 6); iMax < i; iMax++) {
                                String str3 = (String) arrayList.get(iMax);
                                if (AbstractC6392nk2.g0.contains(str3) || (i - iMax <= 3 && AbstractC6392nk2.f0.contains(str3))) {
                                    Iterable iterableO = AbstractC9316yf3.o(iMax + 1, i);
                                    if (!(iterableO instanceof Collection) || !((Collection) iterableO).isEmpty()) {
                                        YB0 it2 = iterableO.iterator();
                                        while (it2.Q) {
                                            int iA = it2.a();
                                            List list2 = AbstractC6392nk2.h0;
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it3 = list2.iterator();
                                                while (it3.hasNext()) {
                                                    if (AbstractC8011tn2.u((String) arrayList.get(iA), (String) it3.next(), false)) {
                                                        return EnumC0714Gw.P;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        }
                    }
                }
            }
        }
        return AbstractC0818Hw.a(string).a;
    }

    public static JSONObject d(int i, String str) throws JSONException {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", a(str, true), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        if (iC == 1) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", a(str, false), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "needs_input");
            return jSONObjectR2;
        }
        if (iC != 2) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("SOS NAHI bheja, aur kuch bhi chalu nahi hua: user ki baat me madad ya khatre jaisa kuch nahi tha (suna: \"", AbstractC5868ln2.p0(60, str), "\") - ye tool galti se chala. SOS, emergency ya madad ka zikr BILKUL mat karo: 'SOS bhej rahi hoon', 'ghabrao mat', 'tum theek ho na?' jaisa kuch nahi. User ki baat ka normal jawab do; wo baat tumse nahi thi (TV, koi aur) to chup raho."), false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR3.put("_reason", "needs_input");
        }
        return jSONObjectR3.put("_quiet", true);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x0143  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0188 A[LOOP:4: B:59:0x012a->B:71:0x0188, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:3: B:23:0x0094->B:96:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static C1991Td1 e(ArrayList arrayList, int i, long j, C2650Zm0 c2650Zm0) {
        String str;
        String strConcat;
        int length;
        Iterator it;
        boolean z;
        C3952ee1 c3952ee1;
        String str2;
        String str3;
        String str4;
        boolean zIsEmpty = arrayList.isEmpty();
        Q50 q50 = Q50.O;
        if (zIsEmpty) {
            return new C1991Td1("", q50);
        }
        List listD = AbstractC5927m13.d(arrayList, i, j);
        List<String> list = AbstractC9041xe1.a;
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
        for (String str5 : list) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listD) {
                if (AbstractC2894ag3.b(((C3952ee1) obj).f, str5)) {
                    arrayList3.add(obj);
                }
            }
            arrayList2.add(new C5911ly1(str5, arrayList3));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!((Collection) ((C5911ly1) obj2).P).isEmpty()) {
                arrayList4.add(obj2);
            }
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList5 = new ArrayList(listD.size());
        Iterator it2 = arrayList4.iterator();
        while (true) {
            if (it2.hasNext()) {
                C5911ly1 c5911ly1 = (C5911ly1) it2.next();
                String str6 = (String) c5911ly1.O;
                List list2 = (List) c5911ly1.P;
                List list3 = AbstractC9041xe1.a;
                switch (str6.hashCode()) {
                    case -1459831589:
                        if (str6.equals("preference")) {
                            str = "Preferences";
                        }
                        strConcat = str.concat(":");
                        if (strConcat.length() + sb.length() + 2 <= 2400) {
                            length = sb.length();
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(strConcat);
                            sb.append('\n');
                            it = list2.iterator();
                            z = false;
                            while (true) {
                                if (it.hasNext()) {
                                    c3952ee1 = (C3952ee1) it.next();
                                    str2 = c3952ee1.e;
                                    if (AbstractC2894ag3.b(str2, "pc")) {
                                        str3 = "PC · ";
                                    } else if (AbstractC2894ag3.b(str2, "android")) {
                                        str3 = "Phone · ";
                                    } else {
                                        str3 = "";
                                    }
                                    str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                                    if (str4.length() + sb.length() + 1 <= 2400) {
                                        sb.append(str4);
                                        sb.append('\n');
                                        arrayList5.add(c3952ee1);
                                        z = true;
                                    }
                                } else if (!z) {
                                    sb.setLength(length);
                                }
                            }
                        }
                        break;
                    case -1335157162:
                        if (str6.equals("device")) {
                            str = "Devices & home";
                        }
                        strConcat = str.concat(":");
                        if (strConcat.length() + sb.length() + 2 <= 2400) {
                            length = sb.length();
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(strConcat);
                            sb.append('\n');
                            it = list2.iterator();
                            z = false;
                            while (true) {
                                if (it.hasNext()) {
                                    c3952ee1 = (C3952ee1) it.next();
                                    str2 = c3952ee1.e;
                                    if (AbstractC2894ag3.b(str2, "pc")) {
                                        str3 = "PC · ";
                                    } else if (AbstractC2894ag3.b(str2, "android")) {
                                        str3 = "Phone · ";
                                    } else {
                                        str3 = "";
                                    }
                                    str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                                    if (str4.length() + sb.length() + 1 <= 2400) {
                                        sb.append(str4);
                                        sb.append('\n');
                                        arrayList5.add(c3952ee1);
                                        z = true;
                                    }
                                } else if (!z) {
                                    sb.setLength(length);
                                }
                            }
                        }
                        break;
                    case -697920873:
                        if (str6.equals("schedule")) {
                            str = "Routine";
                        }
                        strConcat = str.concat(":");
                        if (strConcat.length() + sb.length() + 2 <= 2400) {
                            length = sb.length();
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(strConcat);
                            sb.append('\n');
                            it = list2.iterator();
                            z = false;
                            while (true) {
                                if (it.hasNext()) {
                                    c3952ee1 = (C3952ee1) it.next();
                                    str2 = c3952ee1.e;
                                    if (AbstractC2894ag3.b(str2, "pc")) {
                                        str3 = "PC · ";
                                    } else if (AbstractC2894ag3.b(str2, "android")) {
                                        str3 = "Phone · ";
                                    } else {
                                        str3 = "";
                                    }
                                    str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                                    if (str4.length() + sb.length() + 1 <= 2400) {
                                        sb.append(str4);
                                        sb.append('\n');
                                        arrayList5.add(c3952ee1);
                                        z = true;
                                    }
                                } else if (!z) {
                                    sb.setLength(length);
                                }
                            }
                        }
                        break;
                    case -309310695:
                        if (str6.equals("project")) {
                            str = "Projects";
                        }
                        strConcat = str.concat(":");
                        if (strConcat.length() + sb.length() + 2 <= 2400) {
                            length = sb.length();
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(strConcat);
                            sb.append('\n');
                            it = list2.iterator();
                            z = false;
                            while (true) {
                                if (it.hasNext()) {
                                    c3952ee1 = (C3952ee1) it.next();
                                    str2 = c3952ee1.e;
                                    if (AbstractC2894ag3.b(str2, "pc")) {
                                        str3 = "PC · ";
                                    } else if (AbstractC2894ag3.b(str2, "android")) {
                                        str3 = "Phone · ";
                                    } else {
                                        str3 = "";
                                    }
                                    str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                                    if (str4.length() + sb.length() + 1 <= 2400) {
                                        sb.append(str4);
                                        sb.append('\n');
                                        arrayList5.add(c3952ee1);
                                        z = true;
                                    }
                                } else if (!z) {
                                    sb.setLength(length);
                                }
                            }
                        }
                        break;
                    case -261851592:
                        if (str6.equals("relationship")) {
                            str = "People";
                        }
                        strConcat = str.concat(":");
                        if (strConcat.length() + sb.length() + 2 <= 2400) {
                            length = sb.length();
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(strConcat);
                            sb.append('\n');
                            it = list2.iterator();
                            z = false;
                            while (true) {
                                if (it.hasNext()) {
                                    c3952ee1 = (C3952ee1) it.next();
                                    str2 = c3952ee1.e;
                                    if (AbstractC2894ag3.b(str2, "pc")) {
                                        str3 = "PC · ";
                                    } else if (AbstractC2894ag3.b(str2, "android")) {
                                        str3 = "Phone · ";
                                    } else {
                                        str3 = "";
                                    }
                                    str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                                    if (str4.length() + sb.length() + 1 <= 2400) {
                                        sb.append(str4);
                                        sb.append('\n');
                                        arrayList5.add(c3952ee1);
                                        z = true;
                                    }
                                } else if (!z) {
                                    sb.setLength(length);
                                }
                            }
                        }
                        break;
                    case -135761730:
                        if (str6.equals("identity")) {
                            str = "About you";
                        }
                        strConcat = str.concat(":");
                        if (strConcat.length() + sb.length() + 2 <= 2400) {
                            length = sb.length();
                            if (sb.length() > 0) {
                                sb.append('\n');
                            }
                            sb.append(strConcat);
                            sb.append('\n');
                            it = list2.iterator();
                            z = false;
                            while (true) {
                                if (it.hasNext()) {
                                    c3952ee1 = (C3952ee1) it.next();
                                    str2 = c3952ee1.e;
                                    if (AbstractC2894ag3.b(str2, "pc")) {
                                        str3 = "PC · ";
                                    } else if (AbstractC2894ag3.b(str2, "android")) {
                                        str3 = "Phone · ";
                                    } else {
                                        str3 = "";
                                    }
                                    str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                                    if (str4.length() + sb.length() + 1 <= 2400) {
                                        sb.append(str4);
                                        sb.append('\n');
                                        arrayList5.add(c3952ee1);
                                        z = true;
                                    }
                                } else if (!z) {
                                    sb.setLength(length);
                                }
                            }
                        }
                        break;
                }
                str = "Other";
                strConcat = str.concat(":");
                if (strConcat.length() + sb.length() + 2 <= 2400) {
                    length = sb.length();
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(strConcat);
                    sb.append('\n');
                    it = list2.iterator();
                    z = false;
                    while (true) {
                        if (it.hasNext()) {
                            c3952ee1 = (C3952ee1) it.next();
                            str2 = c3952ee1.e;
                            if (AbstractC2894ag3.b(str2, "pc")) {
                                str3 = "PC · ";
                            } else if (AbstractC2894ag3.b(str2, "android")) {
                                str3 = "Phone · ";
                            } else {
                                str3 = "";
                            }
                            str4 = "- " + c3952ee1.b + " (" + str3 + c2650Zm0.k(Long.valueOf(c3952ee1.d)) + ")";
                            if (str4.length() + sb.length() + 1 <= 2400) {
                                sb.append(str4);
                                sb.append('\n');
                                arrayList5.add(c3952ee1);
                                z = true;
                            }
                        } else if (!z) {
                            sb.setLength(length);
                        }
                    }
                }
            }
            return new C1991Td1(AbstractC5868ln2.v0(sb.toString(), '\n'), arrayList5);
        }
        if (arrayList5.isEmpty()) {
            return new C1991Td1("", q50);
        }
        return new C1991Td1(AbstractC5868ln2.v0(sb.toString(), '\n'), arrayList5);
    }
}
