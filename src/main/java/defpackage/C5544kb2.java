package defpackage;

import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: kb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5544kb2 {
    public static final LQ1 a = new LQ1("\\s+");

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    public static String a(String str, boolean z) {
        String str2;
        int iHashCode = str.hashCode();
        if (iHashCode != -1852497085) {
            if (iHashCode != 2050553) {
                if (iHashCode == 1803529904 && str.equals("REFUSED")) {
                    str2 = "The server would not take the request. The project may be too big.";
                } else {
                    str2 = "Could not reach the server. Check the internet connection.";
                }
            } else if (str.equals("BUSY")) {
                str2 = "The server is very busy. Wait a minute and try again.";
            } else {
                str2 = "Could not reach the server. Check the internet connection.";
            }
        } else if (str.equals("SERVER")) {
            str2 = "Our server has a problem right now. Nothing is wrong on your side.";
        } else {
            str2 = "Could not reach the server. Check the internet connection.";
        }
        return str2.concat(z ? " It is not known whether the site went up; publishing again is safe." : "");
    }

    public static String b(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("error");
        if (AbstractC2894ag3.b(strOptString, "not_found")) {
            return "That site is not online under this licence any more.";
        }
        if (AbstractC2894ag3.b(strOptString, "bad_collection")) {
            return "The server does not accept that as a collection name.";
        }
        if (AbstractC2894ag3.b(strOptString, "bad_cursor")) {
            return "The list moved on while it was open. Close this and open it again.";
        }
        if (AbstractC2894ag3.b(strOptString, "rate_limited")) {
            return "Too many requests in a short time. Wait a few minutes.";
        }
        if (AbstractC8011tn2.u(strOptString, "hosting_", false) || strOptString.equals("suspended") || strOptString.equals("already_activated") || strOptString.equals("unbound")) {
            return d(AbstractC6888pc1.d(jSONObject)).c;
        }
        String strOptString2 = jSONObject.optString("message");
        if (!(!AbstractC8011tn2.o(strOptString2))) {
            strOptString2 = null;
        }
        if (strOptString2 == null) {
            return AbstractC8011tn2.o(strOptString) ^ true ? AbstractC6079mb1.e("The server said \"", strOptString, "\".") : "The server gave no usable answer.";
        }
        return strOptString2;
    }

    public static String c(int i) {
        return i + " entr" + (i == 1 ? "y" : "ies");
    }

    /* JADX WARN: Code duplicated, block: B:133:0x028f  */
    public static C3136bb2 d(InterfaceC6084mc1 interfaceC6084mc1) {
        String strE;
        String str;
        String str2;
        String strE2;
        String strE3;
        String str3;
        String str4;
        if (interfaceC6084mc1 instanceof C3675dc1) {
            C3675dc1 c3675dc1 = (C3675dc1) interfaceC6084mc1;
            boolean z = c3675dc1.c;
            boolean z2 = c3675dc1.d;
            if (z2) {
                str3 = "Already up to date";
            } else {
                str3 = z ? "It is online" : "Updated";
            }
            String str5 = c3675dc1.b;
            if (z2) {
                str4 = "Nothing had changed since the last publish. ";
            } else {
                str4 = z ? "Anyone with this link can open it: " : "The same link now shows the new version: ";
            }
            return new C3136bb2(1, str3, AbstractC1329Mu.h(str4, str5), true);
        }
        String strE4 = "";
        if (interfaceC6084mc1 instanceof C4478gc1) {
            C4478gc1 c4478gc1 = (C4478gc1) interfaceC6084mc1;
            boolean z3 = c4478gc1.b;
            String str6 = z3 ? "Your Maya Sites plan has ended" : "This needs the Maya Sites plan";
            String str7 = z3 ? "Nothing was published. Your sites are paused, not deleted, and come back when you renew. " : "Putting a website online needs the plan. ";
            C6352nc1 c6352nc1 = c4478gc1.a;
            if (c6352nc1 != null) {
                if (!(true ^ c6352nc1.b.isEmpty())) {
                    c6352nc1 = null;
                }
                if (c6352nc1 != null) {
                    String strConcat = AbstractC6552oM.Q(c6352nc1.b, ", ", null, null, C5395k22.h0, 30).concat(".");
                    if (strConcat != null) {
                        strE4 = strConcat;
                    }
                }
            }
            return new C3136bb2(2, str6, str7.concat(strE4), false);
        }
        if (interfaceC6084mc1 instanceof C3942ec1) {
            C3942ec1 c3942ec1 = (C3942ec1) interfaceC6084mc1;
            return new C3136bb2(4, "That address is taken", AbstractC1329Mu.i(c3942ec1.a, ".getmaya.cloud belongs to someone else.", true ^ c3942ec1.b.isEmpty() ? AbstractC6079mb1.e(" Free right now: ", AbstractC6552oM.Q(c3942ec1.b, ", ", null, null, null, 62), ".") : "", new StringBuilder()), false);
        }
        if (interfaceC6084mc1 instanceof C2503Yb1) {
            C2503Yb1 c2503Yb1 = (C2503Yb1) interfaceC6084mc1;
            String str8 = c2503Yb1.b;
            if (AbstractC2894ag3.b(str8, "brand")) {
                String str9 = c2503Yb1.c;
                strE3 = AbstractC6079mb1.e("It contains the name of a real company or bank", true ^ AbstractC8011tn2.o(str9) ? AbstractC6079mb1.e(" (", str9, ")") : "", ". Those are not allowed here.");
            } else {
                strE3 = AbstractC2894ag3.b(str8, "reserved") ? "That name is kept for the system." : "Only a-z, 0-9 and '-' in the middle, 3 to 30 characters.";
            }
            return new C3136bb2(4, "That address cannot be used", strE3, false);
        }
        if (interfaceC6084mc1 instanceof C5014ic1) {
            C5014ic1 c5014ic1 = (C5014ic1) interfaceC6084mc1;
            String str10 = c5014ic1.a;
            if ((true ^ AbstractC8011tn2.o(str10)) && !str10.equals("other")) {
                strE4 = AbstractC6079mb1.e(" (", str10, ")");
            }
            String str11 = c5014ic1.b;
            if (AbstractC8011tn2.o(str11)) {
                str11 = "Something on the page is not hosted here.";
            }
            return new C3136bb2(5, "The page did not pass the check", "Every page is checked before it gets a public address, and this one was refused" + strE4 + ". " + ((Object) str11) + " Nothing was published. Change that part of the page, then publish again.", false);
        }
        if (interfaceC6084mc1.equals(C5280jc1.a)) {
            return new C3136bb2(3, "The check is not running right now", "Every page is checked before it goes online, and the checker did not answer. Nothing is wrong with your page: nobody has looked at it yet. Try again in a few minutes.", false);
        }
        if (interfaceC6084mc1 instanceof C3407cc1) {
            C3407cc1 c3407cc1 = (C3407cc1) interfaceC6084mc1;
            StringBuilder sb = new StringBuilder("All ");
            int i = c3407cc1.a;
            return new C3136bb2(6, AbstractC3708dj.l(sb, i, " places are in use"), AbstractC0094Ax.h("Your plan holds ", i, " websites", true ^ c3407cc1.b.isEmpty() ? ": ".concat(AbstractC6552oM.Q(c3407cc1.b, ", ", null, null, null, 62)) : "", ". Take one offline, or publish this project to one of those addresses."), false);
        }
        if (interfaceC6084mc1 instanceof C2607Zb1) {
            C2607Zb1 c2607Zb1 = (C2607Zb1) interfaceC6084mc1;
            String str12 = c2607Zb1.a;
            boolean zB = AbstractC2894ag3.b(str12, "too_big");
            String str13 = c2607Zb1.b;
            if (!zB) {
                if (AbstractC2894ag3.b(str12, "empty")) {
                    strE2 = "There is no HTML page in this project to put online.";
                } else {
                    strE4 = true ^ AbstractC8011tn2.o(str13) ? AbstractC6079mb1.e(" (", str13, ")") : "";
                    str = "One file cannot be hosted";
                    str2 = ". Change its name or type.";
                }
                return new C3136bb2(5, "This project cannot be published as it is", strE2, false);
            }
            strE4 = true ^ AbstractC8011tn2.o(str13) ? AbstractC6079mb1.e(" (", str13, ")") : "";
            str = "The site is too big";
            str2 = ". Use smaller images or fewer files.";
            strE2 = AbstractC6079mb1.e(str, strE4, str2);
            return new C3136bb2(5, "This project cannot be published as it is", strE2, false);
        }
        if (interfaceC6084mc1 instanceof C4210fc1) {
            String str14 = ((C4210fc1) interfaceC6084mc1).a;
            return new C3136bb2(7, "Publishing is switched off for this licence", AbstractC3708dj.j(true ^ AbstractC8011tn2.o(str14) ? AbstractC6079mb1.e("Reason: ", str14, ". ") : "", "Contact support to have it looked at."), false);
        }
        if (interfaceC6084mc1 instanceof C5548kc1) {
            String str15 = ((C5548kc1) interfaceC6084mc1).b;
            return new C3136bb2(7, "This site was taken down by the host", AbstractC3708dj.j(true ^ AbstractC8011tn2.o(str15) ? AbstractC6079mb1.e("Reason: ", str15, ". ") : "", "Publishing again will not bring it back. Contact support."), false);
        }
        if (interfaceC6084mc1.equals(C4746hc1.a)) {
            return new C3136bb2(3, "Too many tries", "That was a lot of publishing in a short time. Wait a few minutes.", false);
        }
        if (interfaceC6084mc1 instanceof C2872ac1) {
            return new C3136bb2(3, "The hosting server is not answering", "This is on our side, not your site's. Sites that are already online keep working. Try again in a few minutes.", false);
        }
        if (!(interfaceC6084mc1 instanceof C3140bc1)) {
            if (interfaceC6084mc1 instanceof C5816lc1) {
                return new C3136bb2(1, "An answer this version does not know", NK.h(new StringBuilder("The server said \""), ((C5816lc1) interfaceC6084mc1).a, "\". Update the app and try again."), false);
            }
            throw new C6288nN();
        }
        String str16 = ((C3140bc1) interfaceC6084mc1).a;
        int iHashCode = str16.hashCode();
        if (iHashCode != -1661628965) {
            if (iHashCode != -293117307) {
                if (iHashCode == 1320085162 && str16.equals("already_activated")) {
                    strE = "This licence key is in use on another phone.";
                } else {
                    strE = AbstractC6079mb1.e("The licence check did not pass (", str16, ").");
                }
            } else if (str16.equals("unbound")) {
                strE = "The licence is not tied to this phone. Enter the key again in Settings.";
            } else {
                strE = AbstractC6079mb1.e("The licence check did not pass (", str16, ").");
            }
        } else if (str16.equals("suspended")) {
            strE = "This licence is switched off at the moment.";
        } else {
            strE = AbstractC6079mb1.e("The licence check did not pass (", str16, ").");
        }
        return new C3136bb2(8, "The licence was not accepted", strE, false);
    }

    public static long e(double d) {
        if (Double.isNaN(d) || d <= 0.0d) {
            return 0L;
        }
        if (d < 1.0E11d) {
            d *= 1000.0d;
        }
        return (long) d;
    }

    public static String f(int i, Object obj) {
        String strG = a.g(obj == null ? true : obj.equals(JSONObject.NULL) ? "" : obj instanceof String ? (String) obj : obj.toString(), " ");
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < strG.length(); i2++) {
            char cCharAt = strG.charAt(i2);
            if (!Character.isISOControl(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String strL = AbstractC6494o8.l(sb);
        return strL.length() > i ? AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(i, strL)).toString(), "…") : strL;
    }

    public static String g(long j) {
        if (j <= 0) {
            return "0 KB";
        }
        return j < 1048576 ? AbstractC1329Mu.f(Math.max(1L, j / 1024), " KB") : String.format(Locale.US, "%.1f MB", Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
    }
}
