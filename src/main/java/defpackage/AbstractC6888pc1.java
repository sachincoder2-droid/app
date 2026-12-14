package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: pc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6888pc1 {
    public static final Set a = B52.i("html", "htm", "css", "js", "mjs", "json", "txt", "svg", "xml", "md", "csv", "webmanifest", "map");
    public static final LQ1 b;
    public static final LQ1 c;
    public static final C6620oc1 d;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        b = new LQ1("(?:src|href)\\s*=\\s*[\"']([^\"']+)[\"']", mq1);
        c = new LQ1("url\\(\\s*[\"']?([^\"')]+)[\"']?\\s*\\)", mq1);
        d = new C6620oc1("Is phone me licence key nahi hai, isliye website publish nahi ho sakti. Pehle app me licence activate karo.", "unlicensed", false);
    }

    public static C2295Wb1 a(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (a.contains(XJ.a(str))) {
                if (str.length() != 0 && str.length() <= 160) {
                    List listD0 = AbstractC5868ln2.d0(str, new char[]{'/'}, 0, 6);
                    if (listD0.size() <= 6) {
                        if (!listD0.isEmpty()) {
                            Iterator it = listD0.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str3 = (String) it.next();
                                    if (str3.length() > 0 && str3.length() <= 64 && b(str3.charAt(0))) {
                                        int i = 0;
                                        while (true) {
                                            if (i < str3.length()) {
                                                char cCharAt = str3.charAt(i);
                                                if (b(cCharAt) || cCharAt == '.' || cCharAt == '_' || cCharAt == '-') {
                                                    i++;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        linkedHashMap2.put(str, str2);
                    }
                }
                arrayList.add(new C5911ly1(str, "file ke naam me space ya special character hai"));
            } else {
                arrayList.add(new C5911ly1(str, "ye file type website pe nahi chalta"));
            }
        }
        return new C2295Wb1(linkedHashMap2, arrayList);
    }

    public static boolean b(char c2) {
        return ('a' <= c2 && c2 < '{') || ('A' <= c2 && c2 < '[') || ('0' <= c2 && c2 < ':');
    }

    /* JADX WARN: Code duplicated, block: B:104:0x015c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x013a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x0136 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0180  */
    public static List c(LinkedHashMap linkedHashMap) {
        String strL0;
        ArrayList arrayList;
        int iHashCode;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            boolean zEquals = XJ.a(str).equals("css");
            if (XJ.b(str) || zEquals) {
                String strN0 = AbstractC5868ln2.n0(str, '/', "");
                C5557ke0 c5557ke0 = new C5557ke0(Z42.l(new HE2(LQ1.c(b, str2), C9557za1.h0), new HE2(LQ1.c(c, str2), C9557za1.i0)));
                while (c5557ke0.a()) {
                    String string = AbstractC5868ln2.s0((String) c5557ke0.next()).toString();
                    String strQ = null;
                    if (string.length() != 0 && !AbstractC8011tn2.u(string, "#", false) && !AbstractC8011tn2.u(string, "//", false)) {
                        String lowerCase = string.toLowerCase(Locale.ROOT);
                        int iK = AbstractC5868ln2.K(lowerCase, ':', 0, false, 6);
                        if (iK > 0) {
                            String strSubstring = lowerCase.substring(0, iK);
                            int i = 0;
                            while (true) {
                                if (i < strSubstring.length()) {
                                    char cCharAt = strSubstring.charAt(i);
                                    if (('a' <= cCharAt && cCharAt < '{') || cCharAt == '+' || cCharAt == '-') {
                                        i++;
                                    } else if (!AbstractC8011tn2.u(lowerCase, "/_db/", false) && !AbstractC8011tn2.u(lowerCase, "/_maya/", false) && !lowerCase.equals("/report")) {
                                        String strL1 = AbstractC5868ln2.l0(string, '#', string);
                                        strL0 = AbstractC5868ln2.l0(strL1, '?', strL1);
                                        if (strL0.length() != 0) {
                                            arrayList = new ArrayList();
                                            if (!AbstractC8011tn2.u(strL0, "/", false) && strN0.length() > 0) {
                                                arrayList.addAll(AbstractC5868ln2.d0(strN0, new char[]{'/'}, 0, 6));
                                            }
                                            for (String str3 : AbstractC5868ln2.d0(AbstractC5868ln2.x0(strL0, '/'), new char[]{'/'}, 0, 6)) {
                                                iHashCode = str3.hashCode();
                                                if (iHashCode != 0) {
                                                    if (iHashCode != 46) {
                                                        if (iHashCode != 1472 || !str3.equals("..")) {
                                                            arrayList.add(str3);
                                                        } else if (!arrayList.isEmpty()) {
                                                            NK.k(arrayList, 1);
                                                        }
                                                    } else if (str3.equals(".")) {
                                                        arrayList.add(str3);
                                                    }
                                                } else if (!str3.equals("")) {
                                                    arrayList.add(str3);
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                strQ = AbstractC6552oM.Q(arrayList, "/", null, null, null, 62);
                                                if (AbstractC8011tn2.l(strL0, "/", false)) {
                                                    strQ = strQ.concat("/index.html");
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!AbstractC8011tn2.u(lowerCase, "/_db/", false)) {
                            String strL2 = AbstractC5868ln2.l0(string, '#', string);
                            strL0 = AbstractC5868ln2.l0(strL2, '?', strL2);
                            if (strL0.length() != 0) {
                                arrayList = new ArrayList();
                                if (!AbstractC8011tn2.u(strL0, "/", false)) {
                                    arrayList.addAll(AbstractC5868ln2.d0(strN0, new char[]{'/'}, 0, 6));
                                }
                                while (r11.hasNext()) {
                                    iHashCode = str3.hashCode();
                                    if (iHashCode != 0) {
                                        if (iHashCode != 46) {
                                            if (iHashCode != 1472) {
                                                if (!arrayList.isEmpty()) {
                                                    NK.k(arrayList, 1);
                                                }
                                            }
                                            arrayList.add(str3);
                                        } else if (str3.equals(".")) {
                                            arrayList.add(str3);
                                        }
                                    } else if (!str3.equals("")) {
                                        arrayList.add(str3);
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    strQ = AbstractC6552oM.Q(arrayList, "/", null, null, null, 62);
                                    if (AbstractC8011tn2.l(strL0, "/", false)) {
                                        strQ = strQ.concat("/index.html");
                                    }
                                }
                            }
                        }
                    }
                    if (strQ != null && !linkedHashMap.containsKey(strQ)) {
                        linkedHashSet.add(strQ);
                    }
                }
            }
        }
        return AbstractC6552oM.q0(linkedHashSet);
    }

    public static InterfaceC6084mc1 d(JSONObject jSONObject) {
        InterfaceC6084mc1 c5548kc1;
        String strOptString = jSONObject.optString("outcome");
        String strOptString2 = jSONObject.optString("error");
        C6352nc1 c6352nc1D = S03.d(jSONObject.optJSONObject("plan"));
        if (jSONObject.optBoolean("success", false) && AbstractC2894ag3.b(strOptString, "live")) {
            return new C3675dc1(jSONObject.optString("name"), jSONObject.optString("url"), jSONObject.optBoolean("created", false), jSONObject.optBoolean("unchanged", false));
        }
        if (AbstractC2894ag3.b(strOptString2, "plan_required")) {
            return new C4478gc1(c6352nc1D, false);
        }
        if (AbstractC2894ag3.b(strOptString2, "plan_expired") || AbstractC2894ag3.b(strOptString, "plan_expired")) {
            return new C4478gc1(c6352nc1D, true);
        }
        if (AbstractC8011tn2.u(strOptString2, "hosting_", false)) {
            return new C2872ac1(AbstractC5868ln2.X("hosting_", strOptString2));
        }
        if (strOptString2.equals("rate_limited") || AbstractC2894ag3.b(strOptString, "rate_limited")) {
            return C4746hc1.a;
        }
        if (AbstractC2894ag3.b(strOptString, "name_taken")) {
            c5548kc1 = new C3942ec1(jSONObject.optString("name"), h("suggestions", jSONObject));
        } else if (AbstractC2894ag3.b(strOptString, "bad_name")) {
            c5548kc1 = new C2503Yb1(jSONObject.optString("name"), jSONObject.optString("why"), jSONObject.optString("detail"));
        } else if (AbstractC2894ag3.b(strOptString, "rejected")) {
            c5548kc1 = new C5014ic1(jSONObject.optString("category"), jSONObject.optString("tell_user"));
        } else {
            if (AbstractC2894ag3.b(strOptString, "review_unavailable")) {
                return C5280jc1.a;
            }
            if (AbstractC2894ag3.b(strOptString, "limit_reached")) {
                c5548kc1 = new C3407cc1(jSONObject.optInt("max_sites", 0), h("sites", jSONObject));
            } else {
                if (AbstractC2894ag3.b(strOptString, "too_big") || AbstractC2894ag3.b(strOptString, "bad_file") || AbstractC2894ag3.b(strOptString, "empty")) {
                    return new C2607Zb1(strOptString, jSONObject.optString("detail"));
                }
                if (AbstractC2894ag3.b(strOptString, "owner_blocked")) {
                    c5548kc1 = new C4210fc1(jSONObject.optString("detail"));
                } else {
                    if (!AbstractC2894ag3.b(strOptString, "site_suspended")) {
                        if (strOptString.length() > 0) {
                            return new C5816lc1(strOptString);
                        }
                        return strOptString2.length() > 0 ? new C3140bc1(strOptString2) : new C5816lc1("no answer");
                    }
                    c5548kc1 = new C5548kc1(jSONObject.optString("name"), jSONObject.optString("detail"));
                }
            }
        }
        return c5548kc1;
    }

    public static String e(C6352nc1 c6352nc1) {
        if (c6352nc1 == null) {
            return "Plan yahan se milta hai: https://getmaya.online/sites";
        }
        String strQ = AbstractC6552oM.Q(c6352nc1.b, ", ya ", null, null, C9557za1.j0, 30);
        StringBuilder sbI = AbstractC6079mb1.i(strQ.length() > 0 ? AbstractC6079mb1.e("Daam: ", strQ, ". ") : "Daam website pe likha hai. ", "Plan me ");
        sbI.append(c6352nc1.c);
        sbI.append(" websites online rakh sakte ho, har site ke saath ");
        sbI.append(c6352nc1.d);
        sbI.append(" MB ka database. Yahan se lo: ");
        return NK.h(sbI, c6352nc1.e, " (usi Google account se login karna jisse app kharida tha). App me bhi button hai: Code wali screen kholo, 'Online' tab, wahan 'Get Maya Sites' dabao - wahin tumhari saari online sites bhi dikhti hain.");
    }

    /* JADX WARN: Code duplicated, block: B:107:0x025d  */
    public static C6620oc1 f(InterfaceC6084mc1 interfaceC6084mc1, String str) {
        C6620oc1 c6620oc1;
        String strE;
        C6620oc1 c6620oc2;
        String str2;
        String str3;
        String strE2;
        String strH;
        String str4;
        String strF;
        if (interfaceC6084mc1 instanceof C3675dc1) {
            C3675dc1 c3675dc1 = (C3675dc1) interfaceC6084mc1;
            String str5 = c3675dc1.b;
            if (!c3675dc1.d) {
                if (c3675dc1.c) {
                    strF = AbstractC6079mb1.f("'", str, "' ab online hai — ", str5, "\nYe link kisi ko bhi bhej sakte ho.");
                } else {
                    str4 = "' update ho gayi, wahi link ab naya version dikhata hai — ";
                }
                return new C6620oc1(strF, null, true);
            }
            str4 = "' pehle se yahi version dikha rahi hai, kuch badla nahi tha — ";
            strF = AbstractC1258Mc0.j("'", str, str4, str5);
            return new C6620oc1(strF, null, true);
        }
        if (interfaceC6084mc1 instanceof C4478gc1) {
            C4478gc1 c4478gc1 = (C4478gc1) interfaceC6084mc1;
            c6620oc1 = new C6620oc1(NK.g(c4478gc1.b ? "Tumhara Maya Sites plan khatam ho gaya hai, isliye abhi publish nahi ho sakta. Tumhari purani sites delete nahi hui hain, renew karte hi wapas aa jayengi. " : "Website ko online daalne ke liye Maya Sites plan chahiye. ", e(c4478gc1.a), " Plan lene ke baad bas dobara bolo 'deploy kar do'."), "needs_permission", false);
        } else {
            String strE3 = "";
            if (interfaceC6084mc1 instanceof C3942ec1) {
                C3942ec1 c3942ec1 = (C3942ec1) interfaceC6084mc1;
                c6620oc1 = new C6620oc1(AbstractC1329Mu.j(new StringBuilder("'"), c3942ec1.a, "' naam kisi aur ne le rakha hai.", true ^ c3942ec1.b.isEmpty() ? AbstractC6079mb1.e(" Ye naam khaali hain: ", AbstractC6552oM.Q(c3942ec1.b, ", ", null, null, null, 62), ".") : "", " User se poochho kaunsa naam rakhna hai, phir usi naam ke saath dobara bhejo."), "needs_input", false);
            } else if (interfaceC6084mc1 instanceof C2503Yb1) {
                C2503Yb1 c2503Yb1 = (C2503Yb1) interfaceC6084mc1;
                String str6 = c2503Yb1.b;
                if (AbstractC2894ag3.b(str6, "brand")) {
                    strH = NK.h(new StringBuilder("isme kisi asli company ya bank jaisa shabd hai ("), c2503Yb1.c, "), aur aise naam yahan allowed nahi.");
                } else {
                    strH = AbstractC2894ag3.b(str6, "reserved") ? "ye naam system ke liye rakha hua hai." : "naam me sirf a-z, 0-9 aur beech me '-' ho sakta hai, 3 se 30 akshar.";
                }
                c6620oc1 = new C6620oc1(AbstractC1329Mu.j(new StringBuilder("'"), c2503Yb1.a, "' naam nahi rakh sakte — ", strH, " User se koi aur naam poochho."), "needs_input", false);
            } else {
                if (!(interfaceC6084mc1 instanceof C5014ic1)) {
                    if (interfaceC6084mc1.equals(C5280jc1.a)) {
                        c6620oc2 = new C6620oc1("Abhi publish nahi ho paaya: har page online jaane se pehle check hota hai, aur wo check is waqt chal nahi raha. Tumhare page me koi galti nahi nikli — use kisi ne dekha hi nahi. Thodi der baad dobara bolo.", "unreachable", false);
                    } else if (interfaceC6084mc1 instanceof C3407cc1) {
                        C3407cc1 c3407cc1 = (C3407cc1) interfaceC6084mc1;
                        c6620oc1 = new C6620oc1("Plan me " + c3407cc1.a + " websites ki jagah hai aur sab bhari hain" + (true ^ c3407cc1.b.isEmpty() ? ": ".concat(AbstractC6552oM.Q(c3407cc1.b, ", ", null, null, null, 62)) : "") + ". Ya to inme se kisi ek ko hatao, ya isi project ko unme se kisi naam pe daal do.", "needs_input", false);
                    } else if (interfaceC6084mc1 instanceof C2607Zb1) {
                        C2607Zb1 c2607Zb1 = (C2607Zb1) interfaceC6084mc1;
                        String str7 = c2607Zb1.a;
                        boolean zB = AbstractC2894ag3.b(str7, "too_big");
                        String str8 = c2607Zb1.b;
                        if (zB) {
                            str2 = "Site bahut badi hai (";
                            str3 = "). Badi images ya lambi files kam karo, phir deploy bolo.";
                        } else {
                            if (AbstractC2894ag3.b(str7, "empty")) {
                                strE2 = "Is project me online daalne layak koi HTML page nahi mila.";
                            } else {
                                str2 = "Ek file host nahi ho sakti (";
                                str3 = "). Uska naam ya type badlo, phir deploy bolo.";
                            }
                            c6620oc1 = new C6620oc1(strE2, null, false);
                        }
                        strE2 = AbstractC6079mb1.e(str2, str8, str3);
                        c6620oc1 = new C6620oc1(strE2, null, false);
                    } else if (interfaceC6084mc1 instanceof C4210fc1) {
                        String str9 = ((C4210fc1) interfaceC6084mc1).a;
                        c6620oc1 = new C6620oc1(AbstractC6079mb1.e("Is licence se website publish karna band kar diya gaya hai", true ^ AbstractC8011tn2.o(str9) ? " — wajah: ".concat(str9) : "", ". Support se baat karni padegi."), "blocked_by_policy", false);
                    } else if (interfaceC6084mc1 instanceof C5548kc1) {
                        C5548kc1 c5548kc1 = (C5548kc1) interfaceC6084mc1;
                        String str10 = c5548kc1.b;
                        c6620oc1 = new C6620oc1(AbstractC1329Mu.j(new StringBuilder("'"), c5548kc1.a, "' ko host ne band kar rakha hai", true ^ AbstractC8011tn2.o(str10) ? " — wajah: ".concat(str10) : "", ". Dobara deploy karne se wo wapas nahi aayegi; support se baat karni padegi."), "blocked_by_policy", false);
                    } else if (interfaceC6084mc1.equals(C4746hc1.a)) {
                        c6620oc2 = new C6620oc1("Bahut jaldi-jaldi deploy ho gaya. Thodi der ruk ke dobara bolo.", "unreachable", false);
                    } else if (interfaceC6084mc1 instanceof C2872ac1) {
                        c6620oc2 = new C6620oc1("Hosting server abhi jawab nahi de raha. Ye hamari taraf ki dikkat hai, tumhari site me kuch galat nahi — aur jo sites pehle se online hain wo chal rahi hain. Thodi der baad dobara bolo.", "unreachable", false);
                    } else if (interfaceC6084mc1 instanceof C3140bc1) {
                        String str11 = ((C3140bc1) interfaceC6084mc1).a;
                        int iHashCode = str11.hashCode();
                        if (iHashCode != -1661628965) {
                            if (iHashCode != -293117307) {
                                if (iHashCode == 1320085162 && str11.equals("already_activated")) {
                                    strE = "Ye licence key kisi aur phone pe chal rahi hai, isliye is phone se publish nahi ho sakta.";
                                } else {
                                    strE = AbstractC6079mb1.e("Licence check pass nahi hua (", str11, "), isliye publish nahi ho sakta.");
                                }
                            } else if (str11.equals("unbound")) {
                                strE = "Licence is phone se juda nahi hai. App me licence key dobara daal do.";
                            } else {
                                strE = AbstractC6079mb1.e("Licence check pass nahi hua (", str11, "), isliye publish nahi ho sakta.");
                            }
                        } else if (str11.equals("suspended")) {
                            strE = "Ye licence abhi band hai, isliye publish nahi ho sakta.";
                        } else {
                            strE = AbstractC6079mb1.e("Licence check pass nahi hua (", str11, "), isliye publish nahi ho sakta.");
                        }
                        c6620oc1 = new C6620oc1(strE, "unlicensed", false);
                    } else {
                        if (!(interfaceC6084mc1 instanceof C5816lc1)) {
                            throw new C6288nN();
                        }
                        c6620oc1 = new C6620oc1(NK.h(new StringBuilder("Server ne aisa jawab diya jo main samajh nahi paayi ("), ((C5816lc1) interfaceC6084mc1).a, "). Maine kuch publish hua nahi maana. App update karke dobara try karo."), null, false);
                    }
                    return c6620oc2;
                }
                C5014ic1 c5014ic1 = (C5014ic1) interfaceC6084mc1;
                String str12 = c5014ic1.a;
                if ((true ^ AbstractC8011tn2.o(str12)) && !str12.equals("other")) {
                    strE3 = AbstractC6079mb1.e(" (", str12, ")");
                }
                String str13 = c5014ic1.b;
                if (AbstractC8011tn2.o(str13)) {
                    str13 = "Page me kuch aisa hai jo yahan host nahi hota.";
                }
                c6620oc1 = new C6620oc1("Is page ko online daalne se pehle check kiya gaya, aur wo pass nahi hua" + strE3 + ". " + ((Object) str13) + " Kuch bhi publish nahi hua. Wo cheez badal do, phir dobara deploy bolo.", "blocked_by_policy", false);
            }
        }
        return c6620oc1;
    }

    public static String g(String str) {
        StringBuilder sb = new StringBuilder();
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z = true;
        for (int i = 0; i < length; i++) {
            char cCharAt = lowerCase.charAt(i);
            if (('a' <= cCharAt && cCharAt < '{') || ('0' <= cCharAt && cCharAt < ':')) {
                sb.append(cCharAt);
                z = false;
            } else if ((cCharAt == ' ' || cCharAt == '_' || cCharAt == '-' || cCharAt == '.' || cCharAt == '\t') && !z) {
                sb.append('-');
                z = true;
            }
        }
        return AbstractC5868ln2.t0(AbstractC5868ln2.p0(30, sb.toString()), '-');
    }

    public static List h(String str, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return Q50.O;
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            String strOptString = jSONArrayOptJSONArray.optString(it.a());
            if (!(!AbstractC8011tn2.o(strOptString))) {
                strOptString = null;
            }
            if (strOptString != null) {
                arrayList.add(strOptString);
            }
        }
        return arrayList;
    }

    public static String i(String str) {
        return AbstractC6079mb1.e("https://", str, ".getmaya.cloud");
    }
}
