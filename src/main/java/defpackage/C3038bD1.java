package defpackage;

import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.SmsManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: bD1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3038bD1 implements InterfaceC3035bC2 {
    public static final Set c = B52.i(MB0.O, MB0.P, MB0.Q);
    public static final Set d = B52.i(EnumC1693Qh.O, EnumC1693Qh.P, EnumC1693Qh.Q, EnumC1693Qh.R);
    public static final AtomicInteger e = new AtomicInteger(0);
    public final Context a;
    public final List b = AbstractC6820pM.i("make_call", "set_call_sim", "send_sms", "find_contact", "open_app", "open_url", "browser_search", "install_app", "uninstall_app", "set_wallpaper", "storage_status", "licence_status", "check_maya_update");

    public C3038bD1(Context context) {
        this.a = context;
    }

    public static final List r(MayaAccessibilityService mayaAccessibilityService, int i) {
        Integer num;
        String string;
        ArrayList arrayListI = mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 3));
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListI.iterator();
        while (true) {
            num = null;
            c7609sI1 = null;
            c7609sI1 = null;
            c7609sI1 = null;
            C7609sI1 c7609sI1 = null;
            if (!it.hasNext()) {
                break;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null) {
                text = accessibilityNodeInfo.getContentDescription();
            }
            if (text != null && (string = text.toString()) != null) {
                int i2 = 0;
                AccessibilityNodeInfo parent = accessibilityNodeInfo;
                while (parent != null && !parent.isClickable() && i2 < 3) {
                    parent = parent.getParent();
                    i2++;
                }
                if (i2 <= 1 || AbstractC8145uI1.a(string) != EnumC7877tI1.T) {
                    if (parent != null) {
                        if (!parent.isClickable()) {
                            parent = null;
                        }
                        if (parent != null) {
                            accessibilityNodeInfo = parent;
                        }
                    }
                    C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
                    if (c9632zrE != null) {
                        c7609sI1 = new C7609sI1(c9632zrE.a, c9632zrE.b, c9632zrE.c, c9632zrE.d, string);
                    }
                }
            }
            if (c7609sI1 != null) {
                arrayList.add(c7609sI1);
            }
        }
        LQ1 lq1 = AbstractC8145uI1.a;
        ArrayList<C7609sI1> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C7609sI1 c7609sI2 = (C7609sI1) obj;
            if (c7609sI2.d - c7609sI2.b >= i * 0.3f) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (C7609sI1 c7609sI3 : arrayList2) {
            LQ1 lq2 = AbstractC8145uI1.a;
            EnumC7877tI1 enumC7877tI1A = AbstractC8145uI1.a(c7609sI3.a);
            C7341rI1 c7341rI1 = enumC7877tI1A != null ? new C7341rI1(enumC7877tI1A, c7609sI3) : null;
            if (c7341rI1 != null) {
                arrayList3.add(c7341rI1);
            }
        }
        Iterator it2 = arrayList3.iterator();
        if (it2.hasNext()) {
            Integer numValueOf = Integer.valueOf(((C7341rI1) it2.next()).b.c);
            loop4: while (true) {
                num = numValueOf;
                do {
                    if (!it2.hasNext()) {
                        break loop4;
                    }
                    numValueOf = Integer.valueOf(((C7341rI1) it2.next()).b.c);
                } while (num.compareTo(numValueOf) <= 0);
            }
        }
        if (num == null) {
            return Q50.O;
        }
        int iIntValue = num.intValue();
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            C7609sI1 c7609sI4 = ((C7341rI1) it3.next()).b;
            int i3 = c7609sI4.c;
            if (i3 == iIntValue) {
                int i4 = c7609sI4.e - i3;
                int i5 = i4 >= 1 ? i4 : 1;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (((C7341rI1) obj2).b.c - iIntValue < i5) {
                        arrayList4.add(obj2);
                    }
                }
                return AbstractC6552oM.k0(arrayList4, new C9086xo1(12));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object s(long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        QC1 qc1;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof QC1) {
            qc1 = (QC1) interfaceC4174fU;
            int i = qc1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                qc1.U = i - Integer.MIN_VALUE;
            } else {
                qc1 = new QC1(interfaceC4174fU);
            }
        } else {
            qc1 = new QC1(interfaceC4174fU);
        }
        Object obj = qc1.T;
        XU xu = XU.O;
        int i2 = qc1.U;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = qc1.S;
            interfaceC0035Ai0 = qc1.R;
            Gg3.i(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            Object objA = interfaceC0035Ai0.a();
            if (objA != null) {
                return objA;
            }
            qc1.R = interfaceC0035Ai0;
            qc1.S = jCurrentTimeMillis;
            qc1.U = 1;
            if (R03.b(300L, qc1) == xu) {
                return xu;
            }
        }
        return null;
    }

    public static void y(String str, JSONObject jSONObject) throws JSONException {
        if (str.length() > 0) {
            jSONObject.put("message", str + jSONObject.optString("message"));
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0260  */
    /* JADX WARN: Code duplicated, block: B:130:0x0280  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ec  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        String strConcat;
        String str2;
        String strB;
        Integer num;
        int iHashCode = str.hashCode();
        String str3 = "";
        Context context = this.a;
        String strF = null;
        switch (iHashCode) {
            case -1957282400:
                if (str.equals("licence_status")) {
                    WM0 wm0V = WM0.w.v(context);
                    XM0 xm0 = (XM0) wm0V.g.getValue();
                    GB2 gb2U = wm0V.u();
                    SE1 se1 = (SE1) C8933xE1.c.O.getValue();
                    long jLongValue = ((Number) MayaForegroundService.p7.O.getValue()).longValue();
                    Bb3 bb3 = se1.a;
                    ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
                    XM0 xm1 = XM0.Q;
                    boolean z = xm0 == xm1;
                    switch (xm0.ordinal()) {
                        case 0:
                            strConcat = "Licence abhi check ho raha hai - server ka jawab aana baaki hai, thodi der me phir pucho.";
                            break;
                        case 1:
                            strConcat = "Is phone pe koi licence activate nahi hai - free plan chal raha hai.";
                            break;
                        case 2:
                            int i = gb2U == null ? -1 : AbstractC7089qM0.a[gb2U.ordinal()];
                            if (i == -1) {
                                str2 = "paid - Pro Max hai ya nahi, ye server ne is session me abhi nahi bataya.";
                            } else if (i == 1) {
                                str2 = "Pro Max.";
                            } else if (i != 2) {
                                if (i != 3) {
                                    throw new C6288nN();
                                }
                                str2 = "paid - Pro Max hai ya nahi, ye server ne is session me abhi nahi bataya.";
                            } else {
                                str2 = "Licensed (paid).";
                            }
                            strConcat = "Licence active hai, server se verified. Plan: ".concat(str2);
                            break;
                        case 3:
                            strConcat = "Licence key saved hai par server ne is phone ke liye use nahi maana (locked), isliye free plan chal raha hai. Wajah activate screen pe likhi hai.";
                            break;
                        case 4:
                            strConcat = "Licence server tak abhi pahunch nahi pa rahi aur offline chhoot khatam ho gayi - internet chalu karke app ek baar kholo.";
                            break;
                        case 5:
                            strConcat = "Is licence ya phone pe rok (suspended) lagi hai - support se baat karni hogi.";
                            break;
                        case 6:
                            strConcat = "Ye app version purana ho gaya hai - pehle update chahiye, Upgrade screen pe Update dabao.";
                            break;
                        default:
                            throw new C6288nN();
                    }
                    ArrayList arrayListK = AbstractC6820pM.k(strConcat);
                    if (z) {
                        arrayListK.add("Licence ki expiry date ye phone nahi rakhta.");
                    }
                    AE1 ae1 = AE1.f;
                    if (z || !bb3.equals(ae1)) {
                        if (bb3.equals(ae1)) {
                            strB = "Agentic plan is session me abhi check nahi hua, isliye uska haal pata nahi.";
                        } else if (bb3.equals(AE1.c)) {
                            StringBuilder sb = new StringBuilder();
                            OE1 oe1 = se1.b;
                            sb.append((oe1 == null || !oe1.f) ? "Agentic plan active hai" : "Agentic ka free trial chal raha hai");
                            if (oe1 != null) {
                                long j = oe1.a;
                                if (j > 0) {
                                    sb.append(", ");
                                    sb.append(Instant.ofEpochMilli(j).atZone(zoneIdSystemDefault).format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH)));
                                    sb.append(" tak");
                                }
                            }
                            if (oe1 != null) {
                                sb.append(". Aaj ka budget ");
                                sb.append((int) oe1.b);
                                sb.append("% use hua");
                            }
                            sb.append(".");
                            strB = sb.toString();
                        } else {
                            strB = AbstractC9469zE1.b(bb3, zoneIdSystemDefault);
                            if (strB == null) {
                                strB = "Agentic plan ka haal abhi pata nahi.";
                            }
                        }
                        arrayListK.add(strB);
                    }
                    if (xm0 != xm1) {
                        strF = jLongValue > 0 ? AbstractC2951au1.f((jLongValue + 59999) / 60000, "Aaj ke free minute: lagbhag ", " minute bache hain.") : jLongValue == 0 ? "Aaj ke free minute khatam ho gaye - kal phir milenge." : "Aaj ke free minute kitne bache hain, ye abhi pata nahi chal raha.";
                    }
                    if (strF != null) {
                        arrayListK.add(strF);
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6552oM.Q(arrayListK, " ", null, null, null, 62), true);
                }
                break;
            case -1531301275:
                if (str.equals("set_wallpaper")) {
                    String strOptString = jSONObject.optString("path");
                    String strJ = AbstractC0094Ax.j("target", jSONObject);
                    String lowerCase = strJ != null ? strJ.toLowerCase(Locale.ROOT) : null;
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                    switch (lowerCase.hashCode()) {
                        case -887328209:
                            if (!lowerCase.equals("system")) {
                                num = null;
                            } else {
                                num = 1;
                            }
                            break;
                        case -459977471:
                            num = !lowerCase.equals("lock screen") ? null : 2;
                            break;
                        case -328742195:
                            if (!lowerCase.equals("home screen")) {
                                num = null;
                            } else {
                                num = 1;
                            }
                            break;
                        case 0:
                            if (!lowerCase.equals("")) {
                                num = null;
                            } else {
                                num = 1;
                            }
                            break;
                        case 96673:
                            num = !lowerCase.equals("all") ? null : 3;
                            break;
                        case 3029889:
                            if (!lowerCase.equals("both")) {
                                num = null;
                            }
                            break;
                        case 3089292:
                            if (!lowerCase.equals("dono")) {
                                num = null;
                            }
                            break;
                        case 3208415:
                            if (!lowerCase.equals("home")) {
                                num = null;
                            } else {
                                num = 1;
                            }
                            break;
                        case 3327275:
                            if (!lowerCase.equals("lock")) {
                                num = null;
                            }
                            break;
                        case 3343801:
                            if (!lowerCase.equals("main")) {
                                num = null;
                            } else {
                                num = 1;
                            }
                            break;
                        case 1308803061:
                            if (!lowerCase.equals("home and lock")) {
                                num = null;
                            }
                            break;
                        case 1792850263:
                            if (!lowerCase.equals("lockscreen")) {
                                num = null;
                            }
                            break;
                        case 1797083659:
                            if (!lowerCase.equals("homescreen")) {
                                num = null;
                            } else {
                                num = 1;
                            }
                            break;
                        case 2069952087:
                            if (!lowerCase.equals("home+lock")) {
                                num = null;
                            }
                            break;
                        case 2070875608:
                            if (!lowerCase.equals("home,lock")) {
                                num = null;
                            }
                            break;
                        default:
                            num = null;
                            break;
                    }
                    if (num == null) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "target 'home', 'lock' ya 'both' hona chahiye.", false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_input");
                        return jSONObjectR;
                    }
                    int iIntValue = num.intValue();
                    String string = AbstractC5868ln2.s0(strOptString).toString();
                    if (string.length() == 0) {
                        C6178my0 c6178my0A = C6446ny0.a.a();
                        String str4 = c6178my0A != null ? c6178my0A.a : null;
                        if (str4 != null) {
                            str3 = str4;
                        }
                    } else {
                        str3 = string;
                    }
                    if (str3.length() != 0) {
                        return AbstractC5030if3.h(AbstractC5651l00.b, new VC1(this, str3, iIntValue, iIntValue != 1 ? iIntValue != 2 ? "home aur lock screen dono" : "lock screen" : "home screen", null), interfaceC4174fU);
                    }
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Wallpaper ke liye koi picture nahi hai: is session me maine koi picture nahi banayi aur path bhi nahi diya. Pehle generate_image se portrait picture banao (ya user se photo ka path lo), phir set_wallpaper chalao. Kuch set NAHI hua.", false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "needs_input");
                    return jSONObjectR2;
                }
                break;
            case -903481446:
                if (str.equals("find_contact")) {
                    String string2 = jSONObject.getString("name");
                    if (!AbstractC6652oi3.g(context)) {
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Contacts ki permission band hai, isliye contact dhoondh NAHI paayi (Maya app ki Settings → Advanced → Permissions → 'Contacts' → Allow karo).", false);
                        if (AbstractC8011tn2.o("needs_permission")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "needs_permission");
                        return jSONObjectR3;
                    }
                    if (Pattern.compile("\\+?\\d{3,15}").matcher(AbstractC2951au1.g("[\\s\\-()]", string2, "")).matches()) {
                        String strJ2 = AbstractC6652oi3.j(context, string2);
                        if (strJ2 != null) {
                            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(string2, " contacts me '", strJ2, "' naam se saved hai."), true);
                        }
                        JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", string2.concat(" contacts me saved nahi hai (kisi naam se nahi mila)."), false);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "not_found");
                        return jSONObjectR4;
                    }
                    ArrayList arrayListA = AbstractC6652oi3.a(context);
                    List listJ = Z93.j(string2, arrayListA, 0.55f, C3836eC1.V);
                    boolean zIsEmpty = listJ.isEmpty();
                    Q50 q50 = Q50.O;
                    if (zIsEmpty) {
                        String strC = AbstractC8535vk2.c(string2);
                        List listJ2 = strC != null ? Z93.j(strC, arrayListA, 0.55f, C3836eC1.W) : null;
                        listJ = listJ2 == null ? q50 : listJ2;
                    }
                    if (!listJ.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Contacts matching '", string2, "' (best first):\n", AbstractC6552oM.Q(AbstractC6552oM.l0(listJ, 8), "\n", null, null, C3836eC1.U, 30)), true);
                    }
                    JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC5813lb3.f(string2, q50), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put("_reason", "not_found");
                    return jSONObjectR5;
                }
                break;
            case -850404810:
                if (str.equals("storage_status")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new YC1(this, null), interfaceC4174fU);
                }
                break;
            case -805334716:
                if (str.equals("uninstall_app")) {
                    String strOptString2 = jSONObject.optString("name");
                    if (AbstractC8011tn2.o(strOptString2)) {
                        strOptString2 = jSONObject.optString("app");
                    }
                    return z(strOptString2, interfaceC4174fU);
                }
                break;
            case -546354509:
                if (str.equals("set_call_sim")) {
                    return v(jSONObject.optString("sim"), interfaceC4174fU);
                }
                break;
            case -504325460:
                if (str.equals("open_app")) {
                    String strOptString3 = jSONObject.optString("app");
                    if (AbstractC8011tn2.o(strOptString3)) {
                        strOptString3 = jSONObject.optString("name");
                    }
                    return o(strOptString3, jSONObject.optString("package_name"), interfaceC4174fU);
                }
                break;
            case -504306182:
                if (str.equals("open_url")) {
                    String string3 = jSONObject.getString("url");
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(string3)).addFlags(268435456));
                    return AbstractC0094Ax.r("success", "message", "Opened ".concat(string3), true);
                }
                break;
            case 38247957:
                if (str.equals("check_maya_update")) {
                    return f(interfaceC4174fU);
                }
                break;
            case 591649439:
                if (str.equals("browser_search")) {
                    return d(jSONObject.optString("query"), jSONObject.optString("app"), interfaceC4174fU);
                }
                break;
            case 1247787042:
                if (str.equals("send_sms")) {
                    String strOptString4 = jSONObject.optString("name_or_number");
                    if (AbstractC8011tn2.o(strOptString4)) {
                        strOptString4 = jSONObject.optString("number");
                    }
                    return u(strOptString4, jSONObject.getString("message"), interfaceC4174fU);
                }
                break;
            case 1265807887:
                if (str.equals("make_call")) {
                    String strOptString5 = jSONObject.optString("name_or_number");
                    if (AbstractC8011tn2.o(strOptString5)) {
                        strOptString5 = jSONObject.optString("number");
                    }
                    return m(strOptString5, jSONObject.has("speaker") ? Boolean.valueOf(jSONObject.optBoolean("speaker", true)) : null, interfaceC4174fU);
                }
                break;
            case 2143848829:
                if (str.equals("install_app")) {
                    String strOptString6 = jSONObject.optString("name");
                    if (AbstractC8011tn2.o(strOptString6)) {
                        strOptString6 = jSONObject.optString("app");
                    }
                    return i(strOptString6, interfaceC4174fU);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("make_call"), C7854tC2.a("set_call_sim"), C7854tC2.a("send_sms"), C7854tC2.a("find_contact"), C7854tC2.a("open_app"), C7854tC2.a("open_url"), C7854tC2.a("browser_search"), C7854tC2.a("install_app"), C7854tC2.a("uninstall_app"), C7854tC2.a("set_wallpaper"), C7854tC2.a("storage_status"), C7854tC2.a("licence_status"), C7854tC2.a("check_maya_update"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8657wC1 c8657wC1;
        String string;
        List listI;
        if (interfaceC4174fU instanceof C8657wC1) {
            c8657wC1 = (C8657wC1) interfaceC4174fU;
            int i = c8657wC1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8657wC1.V = i - Integer.MIN_VALUE;
            } else {
                c8657wC1 = new C8657wC1(this, interfaceC4174fU);
            }
        } else {
            c8657wC1 = new C8657wC1(this, interfaceC4174fU);
        }
        Object objK = c8657wC1.T;
        Object obj = XU.O;
        int i2 = c8657wC1.V;
        if (i2 == 0) {
            Gg3.i(objK);
            string = AbstractC5868ln2.s0(str).toString();
            if (string.length() == 0) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya search karna hai? Batao.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://www.google.com/search?q=" + Uri.encode(string)));
            String lowerCase = AbstractC5868ln2.s0(str2).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.equals("chrome")) {
                listI = AbstractC6820pM.i(new Intent(intent).setPackage("com.android.chrome"), new Intent(intent));
            } else {
                listI = lowerCase.equals("google") ? AbstractC6820pM.i(new Intent("android.intent.action.WEB_SEARCH").putExtra("query", string).setPackage("com.google.android.googlequicksearchbox"), new Intent(intent)) : Collections.singletonList(new Intent(intent));
            }
            c8657wC1.R = str2;
            c8657wC1.S = string;
            c8657wC1.V = 1;
            objK = k(listI, c8657wC1);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            string = c8657wC1.S;
            str2 = c8657wC1.R;
            Gg3.i(objK);
        }
        EnumC7050qC1 enumC7050qC1 = (EnumC7050qC1) objK;
        File file = AbstractC3806e6.a;
        if (AbstractC8011tn2.o(str2)) {
            str2 = "default";
        }
        AbstractC3806e6.c("BROWSER search app=" + ((Object) str2) + " chars=" + string.length() + " -> " + enumC7050qC1);
        int iOrdinal = enumC7050qC1.ordinal();
        if (iOrdinal == 0) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", string, "\" ke results screen pe khul gaye."), true);
        }
        if (iOrdinal == 1) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Search kholne ko bheja, par screen pe browser aata nahi dikha (Android ne background se kholna rok diya ho sakta hai). User se kaho screen dekh le.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "error");
            return jSONObjectR2;
        }
        if (iOrdinal != 2) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is phone pe koi browser nahi khula.", false);
        if (AbstractC8011tn2.o("not_found")) {
            return jSONObjectR3;
        }
        jSONObjectR3.put("_reason", "not_found");
        return jSONObjectR3;
    }

    public final List e() {
        Q50 q50 = Q50.O;
        try {
            TelecomManager telecomManager = (TelecomManager) this.a.getSystemService(TelecomManager.class);
            List<PhoneAccountHandle> callCapablePhoneAccounts = telecomManager != null ? telecomManager.getCallCapablePhoneAccounts() : null;
            return callCapablePhoneAccounts == null ? q50 : callCapablePhoneAccounts;
        } catch (SecurityException unused) {
            return q50;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:50:0x00df  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0101  */
    /* JADX WARN: Code duplicated, block: B:62:0x0112  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:65:0x0124  */
    /* JADX WARN: Code duplicated, block: B:66:0x0126  */
    /* JADX WARN: Code duplicated, block: B:69:0x0130  */
    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x0167  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x016d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0170  */
    /* JADX WARN: Code duplicated, block: B:86:0x018f  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x0120, please report this as an issue */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8925xC1 c8925xC1;
        String str;
        C3038bD1 c3038bD1;
        Object nu1;
        C8682wI2 c8682wI2;
        String str2;
        C4665hI2 c4665hI2;
        I10 i10;
        boolean zB;
        int i;
        boolean z;
        C4933iI2 c4933iI2;
        String str3;
        String strValueOf;
        int iC;
        String str4;
        C5911ly1 c5911ly1;
        String str5;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C8925xC1) {
            c8925xC1 = (C8925xC1) interfaceC4174fU;
            int i2 = c8925xC1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8925xC1.V = i2 - Integer.MIN_VALUE;
            } else {
                c8925xC1 = new C8925xC1(this, interfaceC4174fU);
            }
        } else {
            c8925xC1 = new C8925xC1(this, interfaceC4174fU);
        }
        Object objJ = c8925xC1.T;
        XU xu = XU.O;
        int i3 = c8925xC1.V;
        if (i3 != 0) {
            if (i3 == 1) {
                str = (String) c8925xC1.S;
                c3038bD1 = (C3038bD1) c8925xC1.R;
                try {
                    Gg3.i(objJ);
                } catch (Throwable th) {
                    th = th;
                    nu1 = new NU1(th);
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8682wI2 = (C8682wI2) c8925xC1.S;
                str2 = (String) c8925xC1.R;
                Gg3.i(objJ);
            }
            c4665hI2 = (C4665hI2) objJ;
            i10 = (I10) c8682wI2.f.getValue();
            if (i10 instanceof G10) {
                i = 3;
            } else {
                if (i10 instanceof C10) {
                    zB = true;
                } else {
                    zB = AbstractC2894ag3.b(i10, H10.a);
                }
                if (zB) {
                    i = 2;
                } else {
                    i = 1;
                }
            }
            z = c8682wI2.k;
            if (c4665hI2 != null) {
                c4933iI2 = new C4933iI2(c4665hI2.b, c4665hI2.a, c4665hI2.f);
            } else {
                c4933iI2 = null;
            }
            if (c4933iI2 == null) {
                if (z) {
                    str3 = "";
                } else {
                    str3 = "Server se abhi taaza jawab nahi aaya, par pehle ki jaankari se: ";
                }
                strValueOf = c4933iI2.a;
                if (AbstractC8011tn2.o(strValueOf)) {
                    strValueOf = String.valueOf(c4933iI2.b);
                }
                String str6 = c4933iI2.c ? " Ye zaroori update hai." : "";
                StringBuilder sb = new StringBuilder();
                sb.append(str3);
                sb.append("Naya version aaya hai: ");
                sb.append((Object) strValueOf);
                sb.append(" (abhi ");
                sb.append(str2);
                String strH = NK.h(sb, " hai).", str6);
                iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    str4 = " Upgrade screen pe Update dabao.";
                } else if (iC != 1) {
                    str4 = " Background me download ho raha hai; ho jaane pe notification aayega, tab Install dabana.";
                } else {
                    if (iC == 2) {
                        throw new C6288nN();
                    }
                    str4 = " Download ho chuka hai - notification ya Upgrade screen pe Install dabao.";
                }
                c5911ly1 = new C5911ly1(Boolean.TRUE, NK.g(strH, str4, " Main khud install nahi karti - Install ka button user hi dabata hai."));
            } else if (z) {
                c5911ly1 = new C5911ly1(Boolean.TRUE, AbstractC6079mb1.e("Maya latest version pe hai: ", str2, ". Koi naya update nahi hai."));
            } else {
                c5911ly1 = new C5911ly1(Boolean.FALSE, AbstractC6079mb1.e("Update server se abhi jawab nahi mila (internet?) - naya version hai ya nahi, abhi pata nahi. Abhi ka version ", str2, " hai."));
            }
            boolean zBooleanValue = ((Boolean) c5911ly1.O).booleanValue();
            String str7 = (String) c5911ly1.P;
            str5 = zBooleanValue ? null : "unreachable";
            jSONObjectR = AbstractC0094Ax.r("success", "message", str7, zBooleanValue);
            if (str5 != null && !AbstractC8011tn2.o(str5)) {
                jSONObjectR.put("_reason", str5);
            }
            return jSONObjectR;
        }
        Gg3.i(objJ);
        str = "5.2.73 (262)";
        try {
            WM0 wm0V = WM0.w.v(this.a);
            c8925xC1.R = this;
            c8925xC1.S = "5.2.73 (262)";
            c8925xC1.V = 1;
            objJ = wm0V.b.j(c8925xC1);
            if (objJ == xu) {
                return xu;
            }
            c3038bD1 = this;
        } catch (Throwable th2) {
            th = th2;
            c3038bD1 = this;
            nu1 = new NU1(th);
        }
        nu1 = Boolean.valueOf(!AbstractC8011tn2.o((CharSequence) objJ));
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        if (!((Boolean) nu1).booleanValue()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Update ka check licence key ke saath hota hai, aur is phone pe key activate nahi hai - isliye check nahi kar sakti. Abhi ka version ", str, " hai."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        C8682wI2 c8682wI2K = C8682wI2.m.k(c3038bD1.a);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C9193yC1 c9193yC1 = new C9193yC1(c8682wI2K, null);
        c8925xC1.R = str;
        c8925xC1.S = c8682wI2K;
        c8925xC1.V = 2;
        Object objH = AbstractC5030if3.h(executorC8203uX, c9193yC1, c8925xC1);
        if (objH == xu) {
            return xu;
        }
        c8682wI2 = c8682wI2K;
        objJ = objH;
        str2 = str;
        c4665hI2 = (C4665hI2) objJ;
        i10 = (I10) c8682wI2.f.getValue();
        if (i10 instanceof G10) {
            i = 3;
        } else {
            if (i10 instanceof C10) {
                zB = true;
            } else {
                zB = AbstractC2894ag3.b(i10, H10.a);
            }
            if (zB) {
                i = 2;
            } else {
                i = 1;
            }
        }
        z = c8682wI2.k;
        if (c4665hI2 != null) {
            c4933iI2 = new C4933iI2(c4665hI2.b, c4665hI2.a, c4665hI2.f);
        } else {
            c4933iI2 = null;
        }
        if (c4933iI2 == null) {
            if (z) {
                str3 = "";
            } else {
                str3 = "Server se abhi taaza jawab nahi aaya, par pehle ki jaankari se: ";
            }
            strValueOf = c4933iI2.a;
            if (AbstractC8011tn2.o(strValueOf)) {
                strValueOf = String.valueOf(c4933iI2.b);
            }
            if (c4933iI2.c) {
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append("Naya version aaya hai: ");
            sb2.append((Object) strValueOf);
            sb2.append(" (abhi ");
            sb2.append(str2);
            String strH2 = NK.h(sb2, " hai).", str6);
            iC = AbstractC0094Ax.C(i);
            if (iC != 0) {
                str4 = " Upgrade screen pe Update dabao.";
            } else if (iC != 1) {
                str4 = " Background me download ho raha hai; ho jaane pe notification aayega, tab Install dabana.";
            } else {
                if (iC == 2) {
                    throw new C6288nN();
                }
                str4 = " Download ho chuka hai - notification ya Upgrade screen pe Install dabao.";
            }
            c5911ly1 = new C5911ly1(Boolean.TRUE, NK.g(strH2, str4, " Main khud install nahi karti - Install ka button user hi dabata hai."));
        } else if (z) {
            c5911ly1 = new C5911ly1(Boolean.TRUE, AbstractC6079mb1.e("Maya latest version pe hai: ", str2, ". Koi naya update nahi hai."));
        } else {
            c5911ly1 = new C5911ly1(Boolean.FALSE, AbstractC6079mb1.e("Update server se abhi jawab nahi mila (internet?) - naya version hai ya nahi, abhi pata nahi. Abhi ka version ", str2, " hai."));
        }
        boolean zBooleanValue2 = ((Boolean) c5911ly1.O).booleanValue();
        String str8 = (String) c5911ly1.P;
        if (zBooleanValue2) {
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", str8, zBooleanValue2);
        if (str5 != null) {
            jSONObjectR.put("_reason", str5);
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x010a A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #3 {all -> 0x003b, blocks: (B:13:0x0036, B:39:0x0106, B:41:0x010a), top: B:63:0x0036 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object g(SmsManager smsManager, String str, ArrayList arrayList, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9461zC1 c9461zC1;
        String str2;
        C3038bD1 c3038bD1;
        SmsManager smsManager2;
        ArrayList arrayList2;
        Context context;
        BC1 bc1;
        Object obj;
        if (interfaceC4174fU instanceof C9461zC1) {
            c9461zC1 = (C9461zC1) interfaceC4174fU;
            int i = c9461zC1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9461zC1.X = i - Integer.MIN_VALUE;
            } else {
                c9461zC1 = new C9461zC1(this, interfaceC4174fU);
            }
        } else {
            c9461zC1 = new C9461zC1(this, interfaceC4174fU);
        }
        Object obj2 = c9461zC1.V;
        XU xu = XU.O;
        int i2 = c9461zC1.X;
        if (i2 == 0) {
            Gg3.i(obj2);
            P42 p42 = P42.a;
            c9461zC1.R = this;
            c9461zC1.S = smsManager;
            c9461zC1.T = str;
            c9461zC1.U = arrayList;
            c9461zC1.X = 1;
            Object objH = P42.a.h("sms", str, System.currentTimeMillis(), c9461zC1);
            if (objH == xu) {
                return xu;
            }
            str2 = str;
            c3038bD1 = this;
            smsManager2 = smsManager;
            arrayList2 = arrayList;
            obj2 = objH;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bc1 = (BC1) c9461zC1.T;
                context = (Context) c9461zC1.S;
                try {
                    Gg3.i(obj2);
                    obj = (AbstractC8121uC1) obj2;
                    if (obj == null) {
                        obj = C7585sC1.c;
                    }
                    try {
                        context.unregisterReceiver(bc1);
                    } catch (Throwable unused) {
                    }
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    try {
                        context.unregisterReceiver(bc1);
                    } catch (Throwable unused2) {
                    }
                    throw th;
                }
            }
            ArrayList arrayList3 = c9461zC1.U;
            String str3 = (String) c9461zC1.T;
            SmsManager smsManager3 = (SmsManager) c9461zC1.S;
            C3038bD1 c3038bD2 = c9461zC1.R;
            Gg3.i(obj2);
            arrayList2 = arrayList3;
            str2 = str3;
            c3038bD1 = c3038bD2;
            smsManager2 = smsManager3;
        }
        if (!((Boolean) obj2).booleanValue()) {
            return C7585sC1.b;
        }
        Context applicationContext = c3038bD1.a.getApplicationContext();
        String strJ = AbstractC6494o8.j("com.getmaya.android.SMS_SENT.", e.incrementAndGet());
        C4682hN c4682hNA = Th3.a();
        BC1 bc2 = new BC1(c4682hNA, new AtomicInteger(arrayList2.size()));
        try {
            AbstractC4986iW.l(applicationContext, bc2, new IntentFilter(strJ));
            ArrayList arrayList4 = new ArrayList(arrayList2.size());
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                arrayList4.add(PendingIntent.getBroadcast(applicationContext, i3, new Intent(strJ).setPackage(applicationContext.getPackageName()).putExtra("part", i3), 201326592));
            }
            smsManager2.sendMultipartTextMessage(str2, null, arrayList2, arrayList4, null);
            try {
                AC1 ac1 = new AC1(c4682hNA, null);
                c9461zC1.R = c3038bD1;
                c9461zC1.S = applicationContext;
                c9461zC1.T = bc2;
                c9461zC1.U = null;
                c9461zC1.X = 2;
                Object objQ = AbstractC6885pb3.q(15000L, ac1, c9461zC1);
                if (objQ == xu) {
                    return xu;
                }
                context = applicationContext;
                bc1 = bc2;
                obj2 = objQ;
                obj = (AbstractC8121uC1) obj2;
                if (obj == null) {
                    obj = C7585sC1.c;
                }
                context.unregisterReceiver(bc1);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                context = applicationContext;
                bc1 = bc2;
                context.unregisterReceiver(bc1);
                throw th;
            }
        } catch (Exception e2) {
            try {
                applicationContext.unregisterReceiver(bc2);
            } catch (Throwable unused3) {
            }
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getSimpleName();
            }
            return new C7853tC1(message);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable h(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        CC1 cc1;
        if (interfaceC4174fU instanceof CC1) {
            cc1 = (CC1) interfaceC4174fU;
            int i = cc1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                cc1.U = i - Integer.MIN_VALUE;
            } else {
                cc1 = new CC1(this, interfaceC4174fU);
            }
        } else {
            cc1 = new CC1(this, interfaceC4174fU);
        }
        CC1 cc2 = cc1;
        Object objC = cc2.S;
        XU xu = XU.O;
        int i2 = cc2.U;
        if (i2 == 0) {
            Gg3.i(objC);
            C6102mg c6102mgH = C6102mg.m.H(this.a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            cc2.R = str;
            cc2.U = 1;
            objC = c6102mgH.c(str, str2, jCurrentTimeMillis, cc2);
            if (objC == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cc2.R;
            Gg3.i(objC);
        }
        AbstractC2525Yh abstractC2525Yh = (AbstractC2525Yh) objC;
        if (!(abstractC2525Yh instanceof C2421Xh)) {
            return new C5911ly1(null, "");
        }
        C2421Xh c2421Xh = (C2421Xh) abstractC2525Yh;
        return new C5911ly1(c2421Xh.a.a, AbstractC2629Zh.d(c2421Xh, str));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException, UnsupportedEncodingException {
        DC1 dc1;
        String strA;
        C3038bD1 c3038bD1;
        String lowerCase;
        String strE;
        PB0 pb0;
        PB0 pb1;
        PB0 pb2;
        String strE2;
        if (interfaceC4174fU instanceof DC1) {
            dc1 = (DC1) interfaceC4174fU;
            int i = dc1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                dc1.V = i - Integer.MIN_VALUE;
            } else {
                dc1 = new DC1(this, interfaceC4174fU);
            }
        } else {
            dc1 = new DC1(this, interfaceC4174fU);
        }
        Object objJ = dc1.T;
        XU xu = XU.O;
        int i2 = dc1.V;
        if (i2 == 0) {
            Gg3.i(objJ);
            if (AbstractC8011tn2.o(str)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa app install karna hai? Naam batao.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            strA = AbstractC0781Hm2.a(str);
            dc1.R = this;
            dc1.S = strA;
            dc1.V = 1;
            objJ = j(strA, dc1);
            if (objJ == xu) {
                return xu;
            }
            c3038bD1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strA = dc1.S;
            c3038bD1 = dc1.R;
            Gg3.i(objJ);
        }
        OB0 ob0 = (OB0) objJ;
        File file = AbstractC3806e6.a;
        boolean z = ob0 instanceof NB0;
        if (z) {
            lowerCase = "your_tap why=".concat(((NB0) ob0).a.name().toLowerCase(Locale.ROOT));
        } else if (ob0 instanceof LB0) {
            LB0 lb0 = (LB0) ob0;
            lowerCase = "pressed downloading=" + lb0.a + " open=" + lb0.b;
        } else {
            lowerCase = ob0.getClass().getSimpleName().toLowerCase(Locale.ROOT);
        }
        PU1.f("STORE outcome=", lowerCase);
        if (z) {
            if (c.contains(((NB0) ob0).a)) {
                C3775e c3775e = C3775e.a;
                strE = C3775e.e(c3038bD1.a);
            } else {
                strE = "";
            }
        } else {
            strE = "";
        }
        if (ob0 instanceof IB0) {
            pb0 = new PB0(NK.h(new StringBuilder("'"), ((IB0) ob0).a, "' install ho gaya - phone ki app list me aa gaya hai (check kiya). Kholna ho to open_app_by_name."), null, true);
        } else if (ob0 instanceof GB0) {
            GB0 gb0 = (GB0) ob0;
            pb0 = new PB0(AbstractC1329Mu.j(new StringBuilder("'"), gb0.a, "' is phone pe pehle se installed hai - install karne ki zarurat nahi.", gb0.b ? " Iska update aaya hua hai (Play Store pe Update dikh raha hai)." : "", " Kholna ho to open_app_by_name."), "nothing_to_do", true);
        } else {
            if (ob0 instanceof LB0) {
                LB0 lb1 = (LB0) ob0;
                if (lb1.b) {
                    strE2 = AbstractC6079mb1.e("'", strA, "' ka Install daba diya aur Play Store ab Open dikha raha hai, par phone ki app list me ye abhi nahi dikha - 'ho gaya' pakka mat bolo, user se kaho ek baar dekh le.");
                } else {
                    strE2 = lb1.a ? AbstractC6079mb1.e("'", strA, "' ka Install daba diya, download chal raha hai - phone pe abhi tak install NAHI hua. User ko yahi bolo. Thodi der baad wo pooche to install_app dobara chalao, tab pakka bataungi. 'Install ho gaya' mat bolna.") : AbstractC6079mb1.e("'", strA, "' ka Install daba diya, par Play Store ne abhi tak confirm nahi kiya - user screen dekh le (koi sawaal, sign-in ya account ka page to nahi aaya?). 'Install ho gaya' mat bolna.");
                }
                pb1 = new PB0(strE2, "unverified", true);
            } else {
                if (ob0 instanceof HB0) {
                    pb1 = new PB0(AbstractC1329Mu.j(AbstractC0094Ax.n("CONFIRM_REQUIRED - Play Store me '", strA, "' ", ((HB0) ob0).a ? "khol diya" : "kholne ko bheja", ", Install abhi NAHI dabaya: user ke shabdon me install/download ya is app ka naam nahi tha. User se chhota sa poochho \""), strA, " install kar dun?\" aur uske 'haan' ke baad install_app (name='", strA, "') dobara chalao - tab main khud Install daba ke phone pe check karungi. 'Install ho gaya' mat bolna."), "unverified", true);
                } else {
                    if (z) {
                        NB0 nb0 = (NB0) ob0;
                        int iOrdinal = nb0.a.ordinal();
                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                            String str2 = nb0.b ? "khol diya" : "kholne ko bheja";
                            if (AbstractC8011tn2.o(strE)) {
                                strE = "Accessibility service nahi chal rahi.";
                            }
                            StringBuilder sbN = AbstractC0094Ax.n("Play Store me '", strA, "' ", str2, ", par Install main khud nahi daba sakti: ");
                            sbN.append((Object) strE);
                            sbN.append(" Tab tak user khud Install dabaye. 'Install ho gaya' mat bolna.");
                            pb2 = new PB0(sbN.toString(), "needs_permission", false);
                        } else if (iOrdinal == 3) {
                            pb2 = new PB0(AbstractC6079mb1.e("Play Store me '", strA, "' kholne ko bheja, par wo screen pe saamne aata nahi dikha (phone lock, ya Android ne background se kholna roka) - maine kuch nahi dabaya. User screen dekhe; Play Store khula ho to wahin Install dabaye. 'Install ho gaya' mat bolna."), "unverified", true);
                        } else if (iOrdinal == 4) {
                            pb2 = new PB0(AbstractC6079mb1.e("Play Store me '", strA, "' ka page khula hai, par mujhe uska apna Install button pakka nahi dikha (sign-in, 'is device ke liye nahi', ya naya layout ho sakta hai) - maine kuch nahi dabaya. User screen dekh ke bataye ya khud Install dabaye. 'Install ho gaya' mat bolna."), "unverified", true);
                        } else {
                            if (iOrdinal != 5) {
                                throw new C6288nN();
                            }
                            pb2 = new PB0(AbstractC6079mb1.e("Play Store me '", strA, "' ka page khula hai aur Install dikh raha hai, par mera dabana laga nahi - user khud Install dabaye. 'Install ho gaya' mat bolna."), "unverified", true);
                        }
                    } else if (ob0.equals(JB0.a)) {
                        pb2 = new PB0(AbstractC6079mb1.e("Play Store ki list me '", strA, "' naam ka app nahi dikha - naam galat suna ho sakta hai, ya ye app Play Store pe hai hi nahi. Maine kuch install NAHI kiya. Search ki list screen pe khuli hai: user se sahi naam pucho (ya wo list me dekh ke bataye), phir us naam se install_app dobara."), "not_found", false);
                    } else if (ob0 instanceof KB0) {
                        pb1 = new PB0(NK.h(AbstractC2868ab2.b("'", strA, "' paid app hai ("), ((KB0) ob0).a, ") - kharidna user khud kare. Maine kuch nahi dabaya."), "blocked_by_policy", false);
                    } else {
                        if (!ob0.equals(JB0.b)) {
                            throw new C6288nN();
                        }
                        pb0 = new PB0("Is phone pe Play Store ya browser nahi khul paya.", "blocked_by_os", false);
                    }
                    pb0 = pb2;
                }
            }
            pb0 = pb1;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", pb0.a);
        jSONObject.put("message", pb0.b);
        String str3 = pb0.c;
        if (str3 != null && !AbstractC8011tn2.o(str3)) {
            jSONObject.put("_reason", str3);
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:31:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x012c  */
    /* JADX WARN: Code duplicated, block: B:36:0x012f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0133  */
    /* JADX WARN: Code duplicated, block: B:39:0x0135  */
    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0140  */
    /* JADX WARN: Code duplicated, block: B:45:0x0152  */
    /* JADX WARN: Code duplicated, block: B:48:0x015e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0175 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x020f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x0214  */
    /* JADX WARN: Code duplicated, block: B:76:0x0224  */
    /* JADX WARN: Code duplicated, block: B:78:0x0227  */
    /* JADX WARN: Code duplicated, block: B:79:0x022a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x022d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0231  */
    /* JADX WARN: Code duplicated, block: B:83:0x0234  */
    /* JADX WARN: Code duplicated, block: B:86:0x0239 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:87:0x023b  */
    /* JADX WARN: Code duplicated, block: B:88:0x023e  */
    /* JADX WARN: Code duplicated, block: B:91:0x024c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x024d A[PHI: r2
  0x024d: PHI (r2v43 java.lang.Object) = (r2v41 java.lang.Object), (r2v1 java.lang.Object) binds: [B:90:0x024a, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Type inference failed for: r14v5, types: [bD1, java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    public final Object j(String str, InterfaceC4174fU interfaceC4174fU) throws UnsupportedEncodingException {
        EC1 ec1;
        long jCurrentTimeMillis;
        C3038bD1 c3038bD1;
        AbstractC1901Sh abstractC1901Sh;
        C1589Ph c1589Ph;
        C3038bD1 c3038bD2;
        String str2;
        EnumC7050qC1 enumC7050qC1;
        int i;
        QB0 qb0;
        Long lValueOf;
        String str3;
        C3038bD1 c3038bD3;
        FC1 fc1;
        BY0 by0;
        boolean z;
        QB0 qb1;
        String str4;
        C3038bD1 c3038bD4;
        EB0 eb0F;
        long j;
        boolean z2;
        ?? r14;
        MayaAccessibilityService mayaAccessibilityService;
        boolean z3;
        int iOrdinal;
        MB0 mb0;
        boolean z4;
        String str5 = str;
        if (interfaceC4174fU instanceof EC1) {
            ec1 = (EC1) interfaceC4174fU;
            int i2 = ec1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ec1.X = i2 - Integer.MIN_VALUE;
            } else {
                ec1 = new EC1(this, interfaceC4174fU);
            }
        } else {
            ec1 = new EC1(this, interfaceC4174fU);
        }
        Object objG = ec1.V;
        XU xu = XU.O;
        switch (ec1.X) {
            case 0:
                Gg3.i(objG);
                jCurrentTimeMillis = System.currentTimeMillis();
                C6102mg c6102mgH = C6102mg.m.H(this.a);
                ec1.R = this;
                ec1.S = str5;
                ec1.T = jCurrentTimeMillis;
                ec1.X = 1;
                objG = c6102mgH.g(str5, ec1);
                if (objG == xu) {
                    return xu;
                }
                c3038bD1 = this;
                abstractC1901Sh = (AbstractC1901Sh) objG;
                if (abstractC1901Sh instanceof C1589Ph) {
                    c1589Ph = (C1589Ph) abstractC1901Sh;
                    if (d.contains(c1589Ph.b)) {
                        return new GB0(c1589Ph.a.b, false);
                    }
                }
                Uri uri = Uri.parse("market://search?q=" + URLEncoder.encode(AbstractC5868ln2.s0(str5).toString(), "UTF-8") + "&c=apps");
                List listI = AbstractC6820pM.i(new Intent("android.intent.action.VIEW", uri).setPackage("com.android.vending"), new Intent("android.intent.action.VIEW", uri), new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=" + URLEncoder.encode(AbstractC5868ln2.s0(str5).toString(), "UTF-8") + "&c=apps")));
                ec1.R = c3038bD1;
                ec1.S = str5;
                ec1.T = jCurrentTimeMillis;
                ec1.X = 2;
                objG = c3038bD1.k(listI, ec1);
                if (objG == xu) {
                    return xu;
                }
                c3038bD2 = c3038bD1;
                str2 = str5;
                enumC7050qC1 = (EnumC7050qC1) objG;
                if (enumC7050qC1 == EnumC7050qC1.Q) {
                    return JB0.b;
                }
                if (enumC7050qC1 == EnumC7050qC1.O) {
                    i = 1;
                } else {
                    i = 0;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                qb0 = C8770wd3.V;
                if (qb0 == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(qb0.b);
                    if (AbstractC2894ag3.b(qb0.a, AbstractC0781Hm2.c(str2)) || jCurrentTimeMillis2 - qb0.c > 180000) {
                        lValueOf = null;
                    }
                }
                if (lValueOf != null) {
                    long jLongValue = lValueOf.longValue();
                    ec1.R = c3038bD2;
                    ec1.S = str2;
                    ec1.T = jCurrentTimeMillis;
                    ec1.U = i;
                    ec1.X = 3;
                    objG = Rg3.y(jLongValue, ec1, "install_app");
                    if (objG == xu) {
                        return xu;
                    }
                    ((Boolean) objG).getClass();
                }
                str3 = str2;
                c3038bD3 = c3038bD2;
                fc1 = new FC1(0, null, str3);
                by0 = new BY0(str3, 14);
                ec1.R = c3038bD3;
                ec1.S = str3;
                ec1.U = i;
                ec1.X = 4;
                z = true;
                qb1 = null;
                if (Ki3.e0.O("install_app", jCurrentTimeMillis, fc1, by0, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, ec1) == xu) {
                    return xu;
                }
                str4 = str3;
                c3038bD4 = c3038bD3;
                String strD = UH0.d(UH0.a, 0L, 3);
                List list = FB0.a;
                eb0F = FB0.f(strD, str4, UH0.b(3, 0L));
                j = C4133fJ2.b.get();
                if (eb0F == EB0.P) {
                    if (C8770wd3.N(j, str4) || FB0.d(strD)) {
                        C8770wd3.V = new QB0(j, System.currentTimeMillis(), AbstractC0781Hm2.c(str4));
                        AbstractC3806e6.c("STORE install not asked in the user's words - store opened, asking first");
                        if (i != 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        return new HB0(z2);
                    }
                    AbstractC3806e6.c("STORE install confirmed by the user's answer");
                }
                C8770wd3.V = qb1;
                C3775e c3775e = C3775e.a;
                ec1.R = c3038bD4;
                ec1.S = str4;
                ec1.U = i;
                ec1.X = 5;
                objG = C3775e.a.a(2500L, ec1);
                r14 = qb1;
                if (objG == xu) {
                    return xu;
                }
                mayaAccessibilityService = (MayaAccessibilityService) objG;
                if (mayaAccessibilityService == null) {
                    if (i != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ec1.R = r14;
                    ec1.S = r14;
                    ec1.X = 6;
                    objG = c3038bD4.q(mayaAccessibilityService, str4, z3, ec1);
                    if (objG == xu) {
                        return xu;
                    }
                    return objG;
                }
                C3775e c3775e2 = C3775e.a;
                iOrdinal = C3775e.l(c3038bD4.a).ordinal();
                if (iOrdinal != 2) {
                    mb0 = MB0.P;
                } else if (iOrdinal != 3) {
                    mb0 = MB0.Q;
                } else {
                    mb0 = MB0.O;
                }
                if (i != 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                return new NB0(mb0, z4);
            case 1:
                jCurrentTimeMillis = ec1.T;
                str5 = ec1.S;
                c3038bD1 = ec1.R;
                Gg3.i(objG);
                abstractC1901Sh = (AbstractC1901Sh) objG;
                if (abstractC1901Sh instanceof C1589Ph) {
                    c1589Ph = (C1589Ph) abstractC1901Sh;
                    if (d.contains(c1589Ph.b)) {
                        return new GB0(c1589Ph.a.b, false);
                    }
                }
                Uri uri2 = Uri.parse("market://search?q=" + URLEncoder.encode(AbstractC5868ln2.s0(str5).toString(), "UTF-8") + "&c=apps");
                List listI2 = AbstractC6820pM.i(new Intent("android.intent.action.VIEW", uri2).setPackage("com.android.vending"), new Intent("android.intent.action.VIEW", uri2), new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/search?q=" + URLEncoder.encode(AbstractC5868ln2.s0(str5).toString(), "UTF-8") + "&c=apps")));
                ec1.R = c3038bD1;
                ec1.S = str5;
                ec1.T = jCurrentTimeMillis;
                ec1.X = 2;
                objG = c3038bD1.k(listI2, ec1);
                if (objG == xu) {
                    return xu;
                }
                c3038bD2 = c3038bD1;
                str2 = str5;
                enumC7050qC1 = (EnumC7050qC1) objG;
                if (enumC7050qC1 == EnumC7050qC1.Q) {
                    return JB0.b;
                }
                if (enumC7050qC1 == EnumC7050qC1.O) {
                    i = 1;
                } else {
                    i = 0;
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                qb0 = C8770wd3.V;
                if (qb0 == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(qb0.b);
                    if (AbstractC2894ag3.b(qb0.a, AbstractC0781Hm2.c(str2))) {
                        lValueOf = null;
                    } else {
                        lValueOf = null;
                    }
                }
                if (lValueOf != null) {
                    long jLongValue2 = lValueOf.longValue();
                    ec1.R = c3038bD2;
                    ec1.S = str2;
                    ec1.T = jCurrentTimeMillis;
                    ec1.U = i;
                    ec1.X = 3;
                    objG = Rg3.y(jLongValue2, ec1, "install_app");
                    if (objG == xu) {
                        return xu;
                    }
                    ((Boolean) objG).getClass();
                }
                str3 = str2;
                c3038bD3 = c3038bD2;
                fc1 = new FC1(0, null, str3);
                by0 = new BY0(str3, 14);
                ec1.R = c3038bD3;
                ec1.S = str3;
                ec1.U = i;
                ec1.X = 4;
                z = true;
                qb1 = null;
                if (Ki3.e0.O("install_app", jCurrentTimeMillis, fc1, by0, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, ec1) == xu) {
                    return xu;
                }
                str4 = str3;
                c3038bD4 = c3038bD3;
                String strD2 = UH0.d(UH0.a, 0L, 3);
                List list2 = FB0.a;
                eb0F = FB0.f(strD2, str4, UH0.b(3, 0L));
                j = C4133fJ2.b.get();
                if (eb0F == EB0.P) {
                    if (C8770wd3.N(j, str4)) {
                        break;
                    }
                    C8770wd3.V = new QB0(j, System.currentTimeMillis(), AbstractC0781Hm2.c(str4));
                    AbstractC3806e6.c("STORE install not asked in the user's words - store opened, asking first");
                    if (i != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    return new HB0(z2);
                }
                C8770wd3.V = qb1;
                C3775e c3775e3 = C3775e.a;
                ec1.R = c3038bD4;
                ec1.S = str4;
                ec1.U = i;
                ec1.X = 5;
                objG = C3775e.a.a(2500L, ec1);
                r14 = qb1;
                if (objG == xu) {
                    return xu;
                }
                mayaAccessibilityService = (MayaAccessibilityService) objG;
                if (mayaAccessibilityService == null) {
                    if (i != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ec1.R = r14;
                    ec1.S = r14;
                    ec1.X = 6;
                    objG = c3038bD4.q(mayaAccessibilityService, str4, z3, ec1);
                    if (objG == xu) {
                        return xu;
                    }
                    return objG;
                }
                C3775e c3775e4 = C3775e.a;
                iOrdinal = C3775e.l(c3038bD4.a).ordinal();
                if (iOrdinal != 2) {
                    mb0 = MB0.P;
                } else if (iOrdinal != 3) {
                    mb0 = MB0.Q;
                } else {
                    mb0 = MB0.O;
                }
                if (i != 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                return new NB0(mb0, z4);
            case 2:
                jCurrentTimeMillis = ec1.T;
                str5 = ec1.S;
                c3038bD1 = ec1.R;
                Gg3.i(objG);
                c3038bD2 = c3038bD1;
                str2 = str5;
                enumC7050qC1 = (EnumC7050qC1) objG;
                if (enumC7050qC1 == EnumC7050qC1.Q) {
                    return JB0.b;
                }
                if (enumC7050qC1 == EnumC7050qC1.O) {
                    i = 1;
                } else {
                    i = 0;
                }
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                qb0 = C8770wd3.V;
                if (qb0 == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(qb0.b);
                    if (AbstractC2894ag3.b(qb0.a, AbstractC0781Hm2.c(str2))) {
                        lValueOf = null;
                    } else {
                        lValueOf = null;
                    }
                }
                if (lValueOf != null) {
                    long jLongValue3 = lValueOf.longValue();
                    ec1.R = c3038bD2;
                    ec1.S = str2;
                    ec1.T = jCurrentTimeMillis;
                    ec1.U = i;
                    ec1.X = 3;
                    objG = Rg3.y(jLongValue3, ec1, "install_app");
                    if (objG == xu) {
                        return xu;
                    }
                    ((Boolean) objG).getClass();
                }
                str3 = str2;
                c3038bD3 = c3038bD2;
                fc1 = new FC1(0, null, str3);
                by0 = new BY0(str3, 14);
                ec1.R = c3038bD3;
                ec1.S = str3;
                ec1.U = i;
                ec1.X = 4;
                z = true;
                qb1 = null;
                if (Ki3.e0.O("install_app", jCurrentTimeMillis, fc1, by0, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, ec1) == xu) {
                    return xu;
                }
                str4 = str3;
                c3038bD4 = c3038bD3;
                String strD3 = UH0.d(UH0.a, 0L, 3);
                List list3 = FB0.a;
                eb0F = FB0.f(strD3, str4, UH0.b(3, 0L));
                j = C4133fJ2.b.get();
                if (eb0F == EB0.P) {
                    if (C8770wd3.N(j, str4)) {
                        break;
                    }
                    C8770wd3.V = new QB0(j, System.currentTimeMillis(), AbstractC0781Hm2.c(str4));
                    AbstractC3806e6.c("STORE install not asked in the user's words - store opened, asking first");
                    if (i != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    return new HB0(z2);
                }
                C8770wd3.V = qb1;
                C3775e c3775e5 = C3775e.a;
                ec1.R = c3038bD4;
                ec1.S = str4;
                ec1.U = i;
                ec1.X = 5;
                objG = C3775e.a.a(2500L, ec1);
                r14 = qb1;
                if (objG == xu) {
                    return xu;
                }
                mayaAccessibilityService = (MayaAccessibilityService) objG;
                if (mayaAccessibilityService == null) {
                    if (i != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ec1.R = r14;
                    ec1.S = r14;
                    ec1.X = 6;
                    objG = c3038bD4.q(mayaAccessibilityService, str4, z3, ec1);
                    if (objG == xu) {
                        return xu;
                    }
                    return objG;
                }
                C3775e c3775e6 = C3775e.a;
                iOrdinal = C3775e.l(c3038bD4.a).ordinal();
                if (iOrdinal != 2) {
                    mb0 = MB0.P;
                } else if (iOrdinal != 3) {
                    mb0 = MB0.Q;
                } else {
                    mb0 = MB0.O;
                }
                if (i != 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                return new NB0(mb0, z4);
            case 3:
                i = ec1.U;
                jCurrentTimeMillis = ec1.T;
                str2 = ec1.S;
                c3038bD2 = ec1.R;
                Gg3.i(objG);
                ((Boolean) objG).getClass();
                str3 = str2;
                c3038bD3 = c3038bD2;
                fc1 = new FC1(0, null, str3);
                by0 = new BY0(str3, 14);
                ec1.R = c3038bD3;
                ec1.S = str3;
                ec1.U = i;
                ec1.X = 4;
                z = true;
                qb1 = null;
                if (Ki3.e0.O("install_app", jCurrentTimeMillis, fc1, by0, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, ec1) == xu) {
                    return xu;
                }
                str4 = str3;
                c3038bD4 = c3038bD3;
                String strD4 = UH0.d(UH0.a, 0L, 3);
                List list4 = FB0.a;
                eb0F = FB0.f(strD4, str4, UH0.b(3, 0L));
                j = C4133fJ2.b.get();
                if (eb0F == EB0.P) {
                    if (C8770wd3.N(j, str4)) {
                        break;
                    }
                    C8770wd3.V = new QB0(j, System.currentTimeMillis(), AbstractC0781Hm2.c(str4));
                    AbstractC3806e6.c("STORE install not asked in the user's words - store opened, asking first");
                    if (i != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    return new HB0(z2);
                }
                C8770wd3.V = qb1;
                C3775e c3775e7 = C3775e.a;
                ec1.R = c3038bD4;
                ec1.S = str4;
                ec1.U = i;
                ec1.X = 5;
                objG = C3775e.a.a(2500L, ec1);
                r14 = qb1;
                if (objG == xu) {
                    return xu;
                }
                mayaAccessibilityService = (MayaAccessibilityService) objG;
                if (mayaAccessibilityService == null) {
                    if (i != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ec1.R = r14;
                    ec1.S = r14;
                    ec1.X = 6;
                    objG = c3038bD4.q(mayaAccessibilityService, str4, z3, ec1);
                    if (objG == xu) {
                        return xu;
                    }
                    return objG;
                }
                C3775e c3775e8 = C3775e.a;
                iOrdinal = C3775e.l(c3038bD4.a).ordinal();
                if (iOrdinal != 2) {
                    mb0 = MB0.P;
                } else if (iOrdinal != 3) {
                    mb0 = MB0.Q;
                } else {
                    mb0 = MB0.O;
                }
                if (i != 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                return new NB0(mb0, z4);
            case 4:
                i = ec1.U;
                str4 = ec1.S;
                c3038bD4 = ec1.R;
                Gg3.i(objG);
                z = true;
                qb1 = null;
                String strD5 = UH0.d(UH0.a, 0L, 3);
                List list5 = FB0.a;
                eb0F = FB0.f(strD5, str4, UH0.b(3, 0L));
                j = C4133fJ2.b.get();
                if (eb0F == EB0.P) {
                    if (C8770wd3.N(j, str4)) {
                        break;
                    }
                    C8770wd3.V = new QB0(j, System.currentTimeMillis(), AbstractC0781Hm2.c(str4));
                    AbstractC3806e6.c("STORE install not asked in the user's words - store opened, asking first");
                    if (i != 0) {
                        z2 = z;
                    } else {
                        z2 = false;
                    }
                    return new HB0(z2);
                }
                C8770wd3.V = qb1;
                C3775e c3775e9 = C3775e.a;
                ec1.R = c3038bD4;
                ec1.S = str4;
                ec1.U = i;
                ec1.X = 5;
                objG = C3775e.a.a(2500L, ec1);
                r14 = qb1;
                if (objG == xu) {
                    return xu;
                }
                mayaAccessibilityService = (MayaAccessibilityService) objG;
                if (mayaAccessibilityService == null) {
                    if (i != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ec1.R = r14;
                    ec1.S = r14;
                    ec1.X = 6;
                    objG = c3038bD4.q(mayaAccessibilityService, str4, z3, ec1);
                    if (objG == xu) {
                        return xu;
                    }
                    return objG;
                }
                C3775e c3775e10 = C3775e.a;
                iOrdinal = C3775e.l(c3038bD4.a).ordinal();
                if (iOrdinal != 2) {
                    mb0 = MB0.P;
                } else if (iOrdinal != 3) {
                    mb0 = MB0.Q;
                } else {
                    mb0 = MB0.O;
                }
                if (i != 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                return new NB0(mb0, z4);
            case 5:
                i = ec1.U;
                str4 = ec1.S;
                c3038bD4 = ec1.R;
                Gg3.i(objG);
                z = true;
                r14 = 0;
                mayaAccessibilityService = (MayaAccessibilityService) objG;
                if (mayaAccessibilityService == null) {
                    if (i != 0) {
                        z3 = z;
                    } else {
                        z3 = false;
                    }
                    ec1.R = r14;
                    ec1.S = r14;
                    ec1.X = 6;
                    objG = c3038bD4.q(mayaAccessibilityService, str4, z3, ec1);
                    if (objG == xu) {
                        return xu;
                    }
                    return objG;
                }
                C3775e c3775e11 = C3775e.a;
                iOrdinal = C3775e.l(c3038bD4.a).ordinal();
                if (iOrdinal != 2) {
                    mb0 = MB0.P;
                } else if (iOrdinal != 3) {
                    mb0 = MB0.Q;
                } else {
                    mb0 = MB0.O;
                }
                if (i != 0) {
                    z4 = z;
                } else {
                    z4 = false;
                }
                return new NB0(mb0, z4);
            case 6:
                Gg3.i(objG);
                return objG;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum k(List list, InterfaceC4174fU interfaceC4174fU) {
        GC1 gc1;
        MayaAccessibilityService mayaAccessibilityService;
        long jElapsedRealtime;
        String str;
        if (interfaceC4174fU instanceof GC1) {
            gc1 = (GC1) interfaceC4174fU;
            int i = gc1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                gc1.W = i - Integer.MIN_VALUE;
            } else {
                gc1 = new GC1(this, interfaceC4174fU);
            }
        } else {
            gc1 = new GC1(this, interfaceC4174fU);
        }
        Object obj = gc1.U;
        XU xu = XU.O;
        int i2 = gc1.W;
        EnumC7050qC1 enumC7050qC1 = EnumC7050qC1.P;
        if (i2 == 0) {
            Gg3.i(obj);
            C3775e c3775e = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
            MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.V;
            String strK = mayaAccessibilityService3 != null ? mayaAccessibilityService3.k() : null;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        try {
                            this.a.startActivity(((Intent) it.next()).addFlags(268435456));
                            C3775e c3775e2 = C3775e.a;
                            MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
                            mayaAccessibilityService = MayaAccessibilityService.V;
                            if (mayaAccessibilityService != null) {
                                jElapsedRealtime = SystemClock.elapsedRealtime() + 3000;
                                str = strK;
                                break;
                            }
                            return enumC7050qC1;
                        } catch (ActivityNotFoundException | SecurityException unused) {
                        }
                    }
                }
            }
            return EnumC7050qC1.Q;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jElapsedRealtime = gc1.T;
        mayaAccessibilityService = gc1.S;
        str = gc1.R;
        Gg3.i(obj);
        while (SystemClock.elapsedRealtime() < jElapsedRealtime) {
            String strK2 = mayaAccessibilityService.k();
            if (strK2 != null && !strK2.equals(str)) {
                return EnumC7050qC1.O;
            }
            gc1.R = str;
            gc1.S = mayaAccessibilityService;
            gc1.T = jElapsedRealtime;
            gc1.W = 1;
            if (R03.b(150L, gc1) == xu) {
                return xu;
            }
        }
        return enumC7050qC1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        HC1 hc1;
        String string;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof HC1) {
            hc1 = (HC1) interfaceC4174fU;
            int i = hc1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                hc1.V = i - Integer.MIN_VALUE;
            } else {
                hc1 = new HC1(this, interfaceC4174fU);
            }
        } else {
            hc1 = new HC1(this, interfaceC4174fU);
        }
        Object objE = hc1.T;
        XU xu = XU.O;
        int i2 = hc1.V;
        if (i2 == 0) {
            Gg3.i(objE);
            Context context = this.a;
            if (context.getPackageManager().getLaunchIntentForPackage(str) == null) {
                return null;
            }
            try {
                string = context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0)).toString();
            } catch (Exception unused) {
                string = str;
            }
            C0130Bg c0130Bg = C0130Bg.a;
            hc1.R = str;
            hc1.S = string;
            hc1.V = 1;
            objE = c0130Bg.e(context, str, string, hc1);
            if (objE == xu) {
                return xu;
            }
            str2 = str;
            str3 = string;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = hc1.S;
            str2 = hc1.R;
            Gg3.i(objE);
        }
        JSONObject jSONObjectG = Xa3.g((AbstractC9049xg) objE, str3);
        String str4 = str2.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : "";
        if (str4.length() > 0 && jSONObjectG.optBoolean("success")) {
            jSONObjectG.put("message", jSONObjectG.optString("message") + str4);
        }
        HashSet hashSet = AbstractC2112Uh2.a;
        String strD = UH0.d(UH0.a, 0L, 3);
        if (strD == null) {
            strD = UH0.g(3, 0L);
        }
        AbstractC2112Uh2.a(jSONObjectG, str2, strD, C3836eC1.X);
        return jSONObjectG;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0274 A[PHI: r13 r23
  0x0274: PHI (r13v8 java.lang.String) = (r13v7 java.lang.String), (r13v9 java.lang.String), (r13v7 java.lang.String) binds: [B:80:0x0209, B:147:0x0274, B:84:0x0217] A[DONT_GENERATE, DONT_INLINE]
  0x0274: PHI (r23v2 bD1) = (r23v1 bD1), (r23v5 bD1), (r23v6 bD1) binds: [B:80:0x0209, B:147:0x0274, B:84:0x0217] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:109:0x0282  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02df  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:128:0x0303  */
    /* JADX WARN: Code duplicated, block: B:130:0x030b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0328 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:135:0x0329  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0269 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x026c A[EDGE_INSN: B:164:0x026c->B:102:0x026c BREAK  A[LOOP:2: B:86:0x021d->B:100:0x0262], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0188  */
    /* JADX WARN: Code duplicated, block: B:58:0x0198  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0219 A[Catch: SecurityException -> 0x0274, TryCatch #1 {SecurityException -> 0x0274, blocks: (B:76:0x01f7, B:82:0x0210, B:85:0x0219, B:86:0x021d, B:88:0x0223), top: B:150:0x01f7 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0223 A[Catch: SecurityException -> 0x0274, TRY_LEAVE, TryCatch #1 {SecurityException -> 0x0274, blocks: (B:76:0x01f7, B:82:0x0210, B:85:0x0219, B:86:0x021d, B:88:0x0223), top: B:150:0x01f7 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0241 A[Catch: SecurityException -> 0x0272, TryCatch #0 {SecurityException -> 0x0272, blocks: (B:90:0x0237, B:92:0x0241, B:94:0x0247, B:97:0x0250, B:102:0x026c), top: B:148:0x0237 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x024d  */
    /* JADX WARN: Instruction removed from duplicated block: B:109:0x0282, please report this as an issue */
    public final Object m(String str, Boolean bool, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        JC1 jc1;
        Boolean bool2;
        Object objT;
        C3038bD1 c3038bD1;
        String str2;
        String str3;
        String str4;
        C5766lQ1 c5766lQ1;
        String str5;
        C3038bD1 c3038bD2;
        String str6;
        Intent intent;
        Boolean bool3;
        Boolean bool4;
        C5766lQ1 c5766lQ2;
        C3038bD1 c3038bD3;
        StringBuilder sb;
        int length;
        int i;
        String str7;
        String str8;
        C3038bD1 c3038bD4;
        char cCharAt;
        int iIntValue;
        List listE;
        C3038bD1 c3038bD5;
        String str9;
        PhoneAccountHandle phoneAccountHandle;
        SubscriptionManager subscriptionManager;
        SubscriptionInfo subscriptionInfo;
        Iterator it;
        Object next;
        PhoneAccountHandle phoneAccountHandle2;
        Iterator it2;
        String iccId;
        List<SubscriptionInfo> activeSubscriptionInfoList;
        Object next2;
        JSONObject jSONObjectR;
        String str10;
        String str11;
        String str12 = str;
        if (interfaceC4174fU instanceof JC1) {
            jc1 = (JC1) interfaceC4174fU;
            int i2 = jc1.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jc1.Z = i2 - Integer.MIN_VALUE;
            } else {
                jc1 = new JC1(this, interfaceC4174fU);
            }
        } else {
            jc1 = new JC1(this, interfaceC4174fU);
        }
        Object objH = jc1.X;
        XU xu = XU.O;
        int i3 = jc1.Z;
        if (i3 == 0) {
            Gg3.i(objH);
            if (AbstractC8011tn2.o(str)) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "No name or number given.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            KC1 kc1 = new KC1(this, 0);
            jc1.R = this;
            jc1.S = str12;
            bool2 = bool;
            jc1.T = bool2;
            jc1.Z = 1;
            objT = t(str12, kc1, jc1);
            if (objT == xu) {
                return xu;
            }
            c3038bD1 = this;
        } else if (i3 == 1) {
            Boolean bool5 = (Boolean) jc1.T;
            String str13 = (String) jc1.S;
            c3038bD1 = (C3038bD1) jc1.R;
            Gg3.i(objH);
            bool2 = bool5;
            str12 = str13;
            objT = objH;
        } else {
            if (i3 == 2) {
                C5766lQ1 c5766lQ3 = jc1.W;
                intent = jc1.V;
                str3 = jc1.U;
                str2 = (String) jc1.T;
                bool4 = (Boolean) jc1.S;
                c3038bD3 = (C3038bD1) jc1.R;
                Gg3.i(objH);
                c5766lQ2 = c5766lQ3;
                str4 = "_reason";
                iIntValue = ((Number) objH).intValue();
                if (iIntValue == 0) {
                    FU0 fu0 = AbstractC0213Ca2.a;
                    String strA = AbstractC0213Ca2.a(c3038bD3.w());
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("This phone has TWO SIMs and no SIM is chosen for calls yet, so the call would get stuck on a SIM-selection dialog. Ask the user (cutely) whether to call from SIM 1 or SIM 2", strA.length() > 0 ? AbstractC6079mb1.e(" (", strA, ")") : "", ", then save their answer with set_call_sim (the slot number, or the SIM's name as they said it) and call make_call again. Their choice will be remembered for all future calls."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put(str4, "needs_input");
                    }
                    return jSONObjectR;
                }
                str5 = str4;
                listE = c3038bD3.e();
                Boolean bool6 = bool4;
                if (listE.size() < 2) {
                    phoneAccountHandle = (PhoneAccountHandle) AbstractC6552oM.K(listE);
                    c3038bD5 = c3038bD3;
                    str9 = str3;
                } else {
                    try {
                        subscriptionManager = (SubscriptionManager) c3038bD3.a.getSystemService(SubscriptionManager.class);
                        if (subscriptionManager != null || (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) == null) {
                            c3038bD5 = c3038bD3;
                            subscriptionInfo = null;
                        } else {
                            Iterator it3 = activeSubscriptionInfoList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    c3038bD5 = c3038bD3;
                                    next2 = null;
                                    break;
                                }
                                next2 = it3.next();
                                c3038bD5 = c3038bD3;
                                try {
                                    Iterator it4 = it3;
                                    if (((SubscriptionInfo) next2).getSimSlotIndex() == iIntValue - 1) {
                                        break;
                                    }
                                    c3038bD3 = c3038bD5;
                                    it3 = it4;
                                } catch (SecurityException unused) {
                                }
                            }
                            subscriptionInfo = (SubscriptionInfo) next2;
                        }
                        if (subscriptionInfo != null) {
                            it = listE.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    str9 = str3;
                                    next = null;
                                    break;
                                }
                                next = it.next();
                                phoneAccountHandle2 = (PhoneAccountHandle) next;
                                it2 = it;
                                str9 = str3;
                                try {
                                    if (AbstractC2894ag3.b(phoneAccountHandle2.getId(), String.valueOf(subscriptionInfo.getSubscriptionId()))) {
                                        break;
                                    }
                                    iccId = subscriptionInfo.getIccId();
                                    if (iccId == null && !AbstractC8011tn2.o(iccId)) {
                                        if (AbstractC5868ln2.x(phoneAccountHandle2.getId(), subscriptionInfo.getIccId(), false)) {
                                            break;
                                        }
                                    }
                                    subscriptionInfo = subscriptionInfo;
                                    it = it2;
                                    str3 = str9;
                                } catch (SecurityException unused2) {
                                }
                            }
                            phoneAccountHandle = (PhoneAccountHandle) next;
                            if (phoneAccountHandle == null) {
                            }
                        } else {
                            str9 = str3;
                        }
                    } catch (SecurityException unused3) {
                        c3038bD5 = c3038bD3;
                    }
                    phoneAccountHandle = (PhoneAccountHandle) AbstractC6552oM.L(iIntValue - 1, listE);
                }
                if (phoneAccountHandle != null) {
                    intent.putExtra("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
                    c5766lQ2.O = " from SIM " + iIntValue;
                }
                c5766lQ1 = c5766lQ2;
                str6 = str2;
                str3 = str9;
                bool3 = bool6;
                c3038bD2 = c3038bD5;
                Set set = AbstractC3837eC2.a;
                sb = new StringBuilder();
                length = str6.length();
                i = 0;
                while (i < length) {
                    int i4 = length;
                    cCharAt = str6.charAt(i);
                    String str14 = str5;
                    if ('0' > cCharAt && cCharAt < ':') {
                        sb.append(cCharAt);
                    }
                    i++;
                    length = i4;
                    str5 = str14;
                }
                str7 = str5;
                if (!AbstractC3837eC2.c.contains(sb.toString())) {
                    P42 p42 = P42.a;
                    jc1.R = c3038bD2;
                    jc1.S = bool3;
                    jc1.T = str6;
                    jc1.U = str3;
                    jc1.V = intent;
                    jc1.W = c5766lQ1;
                    jc1.Z = 3;
                    objH = P42.a.h("phone_call", str6, System.currentTimeMillis(), jc1);
                    if (objH == xu) {
                        return xu;
                    }
                    str8 = str3;
                    c3038bD4 = c3038bD2;
                    if (!((Boolean) objH).booleanValue()) {
                        return AbstractC0094Ax.r("success", "message", "Call NAHI lagaya - dial se pehle hi rok diya, kuch dial nahi hua.", false);
                    }
                    c3038bD2 = c3038bD4;
                    str3 = str8;
                }
                c3038bD2.a.startActivity(intent);
                jc1.R = str6;
                jc1.S = str3;
                jc1.T = c5766lQ1;
                jc1.U = null;
                jc1.V = null;
                jc1.W = null;
                jc1.Z = 5;
                objH = c3038bD2.x(bool3, jc1);
                if (objH == xu) {
                    return xu;
                }
                str10 = str6;
                str11 = str3;
                Object obj = c5766lQ1.O;
                StringBuilder sbN = AbstractC0094Ax.n("Calling ", str11, " (", str10, ")");
                sbN.append(obj);
                sbN.append(". If a SIM-selection dialog still appears, pick one with tap_text.");
                sbN.append((String) objH);
                return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
            }
            if (i3 != 3) {
                if (i3 == 4) {
                    Gg3.i(objH);
                    str7 = "_reason";
                    JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Call NAHI laga: 'Phone calls' ki permission band hai (Maya app ki Settings → Advanced → Permissions → 'Phone calls' → Allow karo), phir dobara bolein.", false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR3.put(str7, "needs_permission");
                    }
                    return jSONObjectR3;
                }
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5766lQ1 = (C5766lQ1) jc1.T;
                str11 = (String) jc1.S;
                str10 = (String) jc1.R;
                Gg3.i(objH);
                Object obj2 = c5766lQ1.O;
                StringBuilder sbN2 = AbstractC0094Ax.n("Calling ", str11, " (", str10, ")");
                sbN2.append(obj2);
                sbN2.append(". If a SIM-selection dialog still appears, pick one with tap_text.");
                sbN2.append((String) objH);
                return AbstractC0094Ax.r("success", "message", sbN2.toString(), true);
            }
            c5766lQ1 = jc1.W;
            intent = jc1.V;
            str8 = jc1.U;
            str6 = (String) jc1.T;
            bool3 = (Boolean) jc1.S;
            c3038bD4 = (C3038bD1) jc1.R;
            Gg3.i(objH);
            str7 = "_reason";
            if (!((Boolean) objH).booleanValue()) {
                return AbstractC0094Ax.r("success", "message", "Call NAHI lagaya - dial se pehle hi rok diya, kuch dial nahi hua.", false);
            }
            c3038bD2 = c3038bD4;
            str3 = str8;
            try {
                c3038bD2.a.startActivity(intent);
                jc1.R = str6;
                jc1.S = str3;
                jc1.T = c5766lQ1;
                jc1.U = null;
                jc1.V = null;
                jc1.W = null;
                jc1.Z = 5;
                objH = c3038bD2.x(bool3, jc1);
                if (objH == xu) {
                    return xu;
                }
                str10 = str6;
                str11 = str3;
                Object obj3 = c5766lQ1.O;
                StringBuilder sbN3 = AbstractC0094Ax.n("Calling ", str11, " (", str10, ")");
                sbN3.append(obj3);
                sbN3.append(". If a SIM-selection dialog still appears, pick one with tap_text.");
                sbN3.append((String) objH);
                return AbstractC0094Ax.r("success", "message", sbN3.toString(), true);
            } catch (SecurityException unused4) {
                P42 p43 = P42.a;
                jc1.R = null;
                jc1.S = null;
                jc1.T = null;
                jc1.U = null;
                jc1.V = null;
                jc1.W = null;
                jc1.Z = 4;
                P42.l(jc1);
                if (UG2.a == xu) {
                    return xu;
                }
            }
        }
        C7866tF2 c7866tF2 = (C7866tF2) objT;
        str2 = (String) c7866tF2.O;
        str3 = (String) c7866tF2.P;
        String str15 = (String) c7866tF2.Q;
        if (str2 == null) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", str3, false);
            if (str15 != null && !AbstractC8011tn2.o(str15)) {
                jSONObjectR4.put("_reason", str15);
            }
            return jSONObjectR4;
        }
        if (AbstractC8011tn2.o(str3)) {
            str3 = str12;
        }
        str4 = "_reason";
        Intent intentAddFlags = new Intent("android.intent.action.CALL", Uri.parse("tel:" + Uri.encode(str2))).addFlags(268435456);
        c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = "";
        if (c3038bD1.e().size() > 1) {
            C3809e62 c3809e62 = S72.g;
            S72 s72D = c3809e62.d(c3038bD1.a);
            jc1.R = c3038bD1;
            jc1.S = bool2;
            jc1.T = str2;
            jc1.U = str3;
            jc1.V = intentAddFlags;
            jc1.W = c5766lQ1;
            jc1.Z = 2;
            Object objD = AbstractC7301r83.d(new C7555s6(((InterfaceC6324nW) C3809e62.a(c3809e62, s72D.a).P).d(), 15), jc1);
            if (objD == xu) {
                return xu;
            }
            bool4 = bool2;
            objH = objD;
            c5766lQ2 = c5766lQ1;
            c3038bD3 = c3038bD1;
            intent = intentAddFlags;
            iIntValue = ((Number) objH).intValue();
            if (iIntValue == 0) {
                FU0 fu1 = AbstractC0213Ca2.a;
                String strA2 = AbstractC0213Ca2.a(c3038bD3.w());
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("This phone has TWO SIMs and no SIM is chosen for calls yet, so the call would get stuck on a SIM-selection dialog. Ask the user (cutely) whether to call from SIM 1 or SIM 2", strA2.length() > 0 ? AbstractC6079mb1.e(" (", strA2, ")") : "", ", then save their answer with set_call_sim (the slot number, or the SIM's name as they said it) and call make_call again. Their choice will be remembered for all future calls."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put(str4, "needs_input");
                }
                return jSONObjectR;
            }
            str5 = str4;
            listE = c3038bD3.e();
            Boolean bool7 = bool4;
            if (listE.size() < 2) {
                phoneAccountHandle = (PhoneAccountHandle) AbstractC6552oM.K(listE);
                c3038bD5 = c3038bD3;
                str9 = str3;
            } else {
                subscriptionManager = (SubscriptionManager) c3038bD3.a.getSystemService(SubscriptionManager.class);
                if (subscriptionManager != null) {
                }
                c3038bD5 = c3038bD3;
                subscriptionInfo = null;
                if (subscriptionInfo != null) {
                    it = listE.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            str9 = str3;
                            next = null;
                            break;
                        }
                        next = it.next();
                        phoneAccountHandle2 = (PhoneAccountHandle) next;
                        it2 = it;
                        str9 = str3;
                        if (AbstractC2894ag3.b(phoneAccountHandle2.getId(), String.valueOf(subscriptionInfo.getSubscriptionId()))) {
                            break;
                            break;
                        }
                        iccId = subscriptionInfo.getIccId();
                        if (iccId == null) {
                        }
                        subscriptionInfo = subscriptionInfo;
                        it = it2;
                        str3 = str9;
                    }
                    phoneAccountHandle = (PhoneAccountHandle) next;
                    if (phoneAccountHandle == null) {
                    }
                } else {
                    str9 = str3;
                }
                phoneAccountHandle = (PhoneAccountHandle) AbstractC6552oM.L(iIntValue - 1, listE);
            }
            if (phoneAccountHandle != null) {
                intent.putExtra("android.telecom.extra.PHONE_ACCOUNT_HANDLE", phoneAccountHandle);
                c5766lQ2.O = " from SIM " + iIntValue;
            }
            c5766lQ1 = c5766lQ2;
            str6 = str2;
            str3 = str9;
            bool3 = bool7;
            c3038bD2 = c3038bD5;
        } else {
            str5 = str4;
            c3038bD2 = c3038bD1;
            str6 = str2;
            intent = intentAddFlags;
            bool3 = bool2;
        }
        Set set2 = AbstractC3837eC2.a;
        sb = new StringBuilder();
        length = str6.length();
        i = 0;
        while (i < length) {
            int i5 = length;
            cCharAt = str6.charAt(i);
            String str16 = str5;
            if ('0' > cCharAt) {
            }
            i++;
            length = i5;
            str5 = str16;
        }
        str7 = str5;
        if (!AbstractC3837eC2.c.contains(sb.toString())) {
            P42 p44 = P42.a;
            jc1.R = c3038bD2;
            jc1.S = bool3;
            jc1.T = str6;
            jc1.U = str3;
            jc1.V = intent;
            jc1.W = c5766lQ1;
            jc1.Z = 3;
            objH = P42.a.h("phone_call", str6, System.currentTimeMillis(), jc1);
            if (objH == xu) {
                return xu;
            }
            str8 = str3;
            c3038bD4 = c3038bD2;
            if (!((Boolean) objH).booleanValue()) {
                return AbstractC0094Ax.r("success", "message", "Call NAHI lagaya - dial se pehle hi rok diya, kuch dial nahi hua.", false);
            }
            c3038bD2 = c3038bD4;
            str3 = str8;
        }
        c3038bD2.a.startActivity(intent);
        jc1.R = str6;
        jc1.S = str3;
        jc1.T = c5766lQ1;
        jc1.U = null;
        jc1.V = null;
        jc1.W = null;
        jc1.Z = 5;
        objH = c3038bD2.x(bool3, jc1);
        if (objH == xu) {
            return xu;
        }
        str10 = str6;
        str11 = str3;
        Object obj4 = c5766lQ1.O;
        StringBuilder sbN4 = AbstractC0094Ax.n("Calling ", str11, " (", str10, ")");
        sbN4.append(obj4);
        sbN4.append(". If a SIM-selection dialog still appears, pick one with tap_text.");
        sbN4.append((String) objH);
        return AbstractC0094Ax.r("success", "message", sbN4.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(Set set, String str, InterfaceC4174fU interfaceC4174fU) {
        LC1 lc1;
        C3038bD1 c3038bD1;
        if (interfaceC4174fU instanceof LC1) {
            lc1 = (LC1) interfaceC4174fU;
            int i = lc1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                lc1.W = i - Integer.MIN_VALUE;
            } else {
                lc1 = new LC1(this, interfaceC4174fU);
            }
        } else {
            lc1 = new LC1(this, interfaceC4174fU);
        }
        Object objH = lc1.U;
        XU xu = XU.O;
        int i2 = lc1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str = lc1.T;
                set = lc1.S;
                c3038bD1 = lc1.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
        }
        Gg3.i(objH);
        if (set.isEmpty()) {
            return null;
        }
        lc1.R = this;
        lc1.S = set;
        lc1.T = str;
        lc1.W = 1;
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new IC1(this, null), lc1);
        if (objH == xu) {
            return xu;
        }
        c3038bD1 = this;
        Set setE = B52.e((Set) objH, set);
        if (setE.isEmpty()) {
            return null;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        MC1 mc1 = new MC1(c3038bD1, setE, str, null);
        lc1.R = null;
        lc1.S = null;
        lc1.T = null;
        lc1.W = 2;
        objH = AbstractC5030if3.h(executorC8203uX, mc1, lc1);
        return objH == xu ? xu : objH;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00be  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:48:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:59:0x0134  */
    /* JADX WARN: Code duplicated, block: B:61:0x0138  */
    /* JADX WARN: Code duplicated, block: B:63:0x0152 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:69:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x016f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0180  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0197  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x019f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x020f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0213  */
    public final Object o(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        NC1 nc1;
        String str3;
        C3038bD1 c3038bD1;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Object objL;
        String str9;
        String string;
        C3038bD1 c3038bD2;
        JSONObject jSONObjectR;
        JSONObject jSONObject;
        AbstractC1901Sh abstractC1901Sh;
        JSONObject jSONObjectR2;
        Serializable serializableH;
        AbstractC1901Sh abstractC1901Sh2;
        String str10;
        String str11;
        Object objL2;
        AbstractC1901Sh abstractC1901Sh3;
        String str12;
        C3038bD1 c3038bD3;
        String str13 = str;
        if (interfaceC4174fU instanceof NC1) {
            nc1 = (NC1) interfaceC4174fU;
            int i = nc1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                nc1.X = i - Integer.MIN_VALUE;
            } else {
                nc1 = new NC1(this, interfaceC4174fU);
            }
        } else {
            nc1 = new NC1(this, interfaceC4174fU);
        }
        Object objX = nc1.V;
        XU xu = XU.O;
        switch (nc1.X) {
            case 0:
                Gg3.i(objX);
                if (AbstractC8011tn2.o(str2)) {
                    C8770wd3 c8770wd3 = UG.c;
                    nc1.R = this;
                    nc1.S = str13;
                    str3 = str2;
                    nc1.T = str3;
                    nc1.X = 1;
                    objX = c8770wd3.x(nc1, this.a, str13);
                    if (objX == xu) {
                        return xu;
                    }
                    c3038bD1 = this;
                    str6 = (String) objX;
                    if (str6 != null) {
                        return AbstractC0094Ax.r("success", "message", str6, true);
                    }
                } else {
                    str3 = str2;
                    c3038bD1 = this;
                }
                if (!AbstractC8011tn2.o(str3)) {
                    if (AbstractC8011tn2.o(str13)) {
                        str4 = str3;
                    } else {
                        str4 = str13;
                    }
                    String string2 = AbstractC5868ln2.s0(str3).toString();
                    nc1.R = c3038bD1;
                    nc1.S = str13;
                    nc1.T = str3;
                    nc1.X = 2;
                    objX = c3038bD1.h(str4, string2, nc1);
                    if (objX == xu) {
                        return xu;
                    }
                    str5 = str13;
                    C5911ly1 c5911ly1 = (C5911ly1) objX;
                    str7 = (String) c5911ly1.O;
                    str8 = (String) c5911ly1.P;
                    if (str7 == null) {
                        str7 = str3;
                    }
                    nc1.R = c3038bD1;
                    nc1.S = str5;
                    nc1.T = str3;
                    nc1.U = str8;
                    nc1.X = 3;
                    objL = c3038bD1.l(str7, nc1);
                    if (objL == xu) {
                        return xu;
                    }
                    objX = objL;
                    str9 = str8;
                    jSONObject = (JSONObject) objX;
                    if (jSONObject != null) {
                        c3038bD1.getClass();
                        y(str9, jSONObject);
                        return jSONObject;
                    }
                    str13 = str5;
                }
                if (AbstractC8011tn2.o(str13)) {
                    str13 = str3;
                }
                string = AbstractC5868ln2.s0(str13).toString();
                if (AbstractC8011tn2.o(string)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa app kholu? Naam batao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                C6102mg c6102mgH = C6102mg.m.H(c3038bD1.a);
                nc1.R = c3038bD1;
                nc1.S = string;
                nc1.T = null;
                nc1.U = null;
                nc1.X = 4;
                objX = c6102mgH.g(string, nc1);
                if (objX == xu) {
                    return xu;
                }
                c3038bD2 = c3038bD1;
                abstractC1901Sh = (AbstractC1901Sh) objX;
                if (abstractC1901Sh instanceof C1589Ph) {
                    String str14 = ((C1589Ph) abstractC1901Sh).a.a;
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh;
                    nc1.X = 5;
                    serializableH = c3038bD2.h(string, str14, nc1);
                    if (serializableH == xu) {
                        return xu;
                    }
                    objX = serializableH;
                    abstractC1901Sh2 = abstractC1901Sh;
                    C5911ly1 c5911ly2 = (C5911ly1) objX;
                    str10 = (String) c5911ly2.O;
                    str11 = (String) c5911ly2.P;
                    if (str10 == null) {
                        str10 = ((C1589Ph) abstractC1901Sh2).a.a;
                    }
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh2;
                    nc1.T = str11;
                    nc1.X = 6;
                    objL2 = c3038bD2.l(str10, nc1);
                    if (objL2 == xu) {
                        return xu;
                    }
                    abstractC1901Sh3 = abstractC1901Sh2;
                    str12 = str11;
                    objX = objL2;
                    c3038bD3 = c3038bD2;
                    jSONObjectR2 = (JSONObject) objX;
                    if (jSONObjectR2 != null) {
                        c3038bD3.getClass();
                        y(str12, jSONObjectR2);
                    } else {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR2.put("_reason", "blocked_by_os");
                        }
                    }
                } else if (abstractC1901Sh instanceof C1485Oh) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), string, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR2.put("_reason", "ambiguous");
                    }
                } else {
                    if (!(abstractC1901Sh instanceof C1797Rh)) {
                        throw new C6288nN();
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(string, ((C1797Rh) abstractC1901Sh).a), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                }
                return jSONObjectR2;
            case 1:
                String str15 = nc1.T;
                String str16 = (String) nc1.S;
                c3038bD1 = nc1.R;
                Gg3.i(objX);
                str3 = str15;
                str13 = str16;
                str6 = (String) objX;
                if (str6 != null) {
                    return AbstractC0094Ax.r("success", "message", str6, true);
                }
                if (!AbstractC8011tn2.o(str3)) {
                    if (AbstractC8011tn2.o(str13)) {
                        str4 = str3;
                    } else {
                        str4 = str13;
                    }
                    String string3 = AbstractC5868ln2.s0(str3).toString();
                    nc1.R = c3038bD1;
                    nc1.S = str13;
                    nc1.T = str3;
                    nc1.X = 2;
                    objX = c3038bD1.h(str4, string3, nc1);
                    if (objX == xu) {
                        return xu;
                    }
                    str5 = str13;
                    C5911ly1 c5911ly3 = (C5911ly1) objX;
                    str7 = (String) c5911ly3.O;
                    str8 = (String) c5911ly3.P;
                    if (str7 == null) {
                        str7 = str3;
                    }
                    nc1.R = c3038bD1;
                    nc1.S = str5;
                    nc1.T = str3;
                    nc1.U = str8;
                    nc1.X = 3;
                    objL = c3038bD1.l(str7, nc1);
                    if (objL == xu) {
                        return xu;
                    }
                    objX = objL;
                    str9 = str8;
                    jSONObject = (JSONObject) objX;
                    if (jSONObject != null) {
                        c3038bD1.getClass();
                        y(str9, jSONObject);
                        return jSONObject;
                    }
                    str13 = str5;
                }
                if (AbstractC8011tn2.o(str13)) {
                    str13 = str3;
                }
                string = AbstractC5868ln2.s0(str13).toString();
                if (AbstractC8011tn2.o(string)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa app kholu? Naam batao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                C6102mg c6102mgH2 = C6102mg.m.H(c3038bD1.a);
                nc1.R = c3038bD1;
                nc1.S = string;
                nc1.T = null;
                nc1.U = null;
                nc1.X = 4;
                objX = c6102mgH2.g(string, nc1);
                if (objX == xu) {
                    return xu;
                }
                c3038bD2 = c3038bD1;
                abstractC1901Sh = (AbstractC1901Sh) objX;
                if (abstractC1901Sh instanceof C1589Ph) {
                    String str17 = ((C1589Ph) abstractC1901Sh).a.a;
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh;
                    nc1.X = 5;
                    serializableH = c3038bD2.h(string, str17, nc1);
                    if (serializableH == xu) {
                        return xu;
                    }
                    objX = serializableH;
                    abstractC1901Sh2 = abstractC1901Sh;
                    C5911ly1 c5911ly4 = (C5911ly1) objX;
                    str10 = (String) c5911ly4.O;
                    str11 = (String) c5911ly4.P;
                    if (str10 == null) {
                        str10 = ((C1589Ph) abstractC1901Sh2).a.a;
                    }
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh2;
                    nc1.T = str11;
                    nc1.X = 6;
                    objL2 = c3038bD2.l(str10, nc1);
                    if (objL2 == xu) {
                        return xu;
                    }
                    abstractC1901Sh3 = abstractC1901Sh2;
                    str12 = str11;
                    objX = objL2;
                    c3038bD3 = c3038bD2;
                    jSONObjectR2 = (JSONObject) objX;
                    if (jSONObjectR2 != null) {
                        c3038bD3.getClass();
                        y(str12, jSONObjectR2);
                    } else {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR2.put("_reason", "blocked_by_os");
                        }
                    }
                } else if (abstractC1901Sh instanceof C1485Oh) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), string, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR2.put("_reason", "ambiguous");
                    }
                } else {
                    if (!(abstractC1901Sh instanceof C1797Rh)) {
                        throw new C6288nN();
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(string, ((C1797Rh) abstractC1901Sh).a), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                }
                return jSONObjectR2;
            case 2:
                String str18 = nc1.T;
                String str19 = (String) nc1.S;
                C3038bD1 c3038bD4 = nc1.R;
                Gg3.i(objX);
                c3038bD1 = c3038bD4;
                str5 = str19;
                str3 = str18;
                C5911ly1 c5911ly5 = (C5911ly1) objX;
                str7 = (String) c5911ly5.O;
                str8 = (String) c5911ly5.P;
                if (str7 == null) {
                    str7 = str3;
                }
                nc1.R = c3038bD1;
                nc1.S = str5;
                nc1.T = str3;
                nc1.U = str8;
                nc1.X = 3;
                objL = c3038bD1.l(str7, nc1);
                if (objL == xu) {
                    return xu;
                }
                objX = objL;
                str9 = str8;
                jSONObject = (JSONObject) objX;
                if (jSONObject != null) {
                    c3038bD1.getClass();
                    y(str9, jSONObject);
                    return jSONObject;
                }
                str13 = str5;
                if (AbstractC8011tn2.o(str13)) {
                    str13 = str3;
                }
                string = AbstractC5868ln2.s0(str13).toString();
                if (AbstractC8011tn2.o(string)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa app kholu? Naam batao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                C6102mg c6102mgH3 = C6102mg.m.H(c3038bD1.a);
                nc1.R = c3038bD1;
                nc1.S = string;
                nc1.T = null;
                nc1.U = null;
                nc1.X = 4;
                objX = c6102mgH3.g(string, nc1);
                if (objX == xu) {
                    return xu;
                }
                c3038bD2 = c3038bD1;
                abstractC1901Sh = (AbstractC1901Sh) objX;
                if (abstractC1901Sh instanceof C1589Ph) {
                    String str110 = ((C1589Ph) abstractC1901Sh).a.a;
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh;
                    nc1.X = 5;
                    serializableH = c3038bD2.h(string, str110, nc1);
                    if (serializableH == xu) {
                        return xu;
                    }
                    objX = serializableH;
                    abstractC1901Sh2 = abstractC1901Sh;
                    C5911ly1 c5911ly6 = (C5911ly1) objX;
                    str10 = (String) c5911ly6.O;
                    str11 = (String) c5911ly6.P;
                    if (str10 == null) {
                        str10 = ((C1589Ph) abstractC1901Sh2).a.a;
                    }
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh2;
                    nc1.T = str11;
                    nc1.X = 6;
                    objL2 = c3038bD2.l(str10, nc1);
                    if (objL2 == xu) {
                        return xu;
                    }
                    abstractC1901Sh3 = abstractC1901Sh2;
                    str12 = str11;
                    objX = objL2;
                    c3038bD3 = c3038bD2;
                    jSONObjectR2 = (JSONObject) objX;
                    if (jSONObjectR2 != null) {
                        c3038bD3.getClass();
                        y(str12, jSONObjectR2);
                    } else {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR2.put("_reason", "blocked_by_os");
                        }
                    }
                } else if (abstractC1901Sh instanceof C1485Oh) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), string, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR2.put("_reason", "ambiguous");
                    }
                } else {
                    if (!(abstractC1901Sh instanceof C1797Rh)) {
                        throw new C6288nN();
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(string, ((C1797Rh) abstractC1901Sh).a), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                }
                return jSONObjectR2;
            case 3:
                str9 = nc1.U;
                str3 = nc1.T;
                str5 = (String) nc1.S;
                c3038bD1 = nc1.R;
                Gg3.i(objX);
                jSONObject = (JSONObject) objX;
                if (jSONObject != null) {
                    c3038bD1.getClass();
                    y(str9, jSONObject);
                    return jSONObject;
                }
                str13 = str5;
                if (AbstractC8011tn2.o(str13)) {
                    str13 = str3;
                }
                string = AbstractC5868ln2.s0(str13).toString();
                if (AbstractC8011tn2.o(string)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa app kholu? Naam batao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                C6102mg c6102mgH4 = C6102mg.m.H(c3038bD1.a);
                nc1.R = c3038bD1;
                nc1.S = string;
                nc1.T = null;
                nc1.U = null;
                nc1.X = 4;
                objX = c6102mgH4.g(string, nc1);
                if (objX == xu) {
                    return xu;
                }
                c3038bD2 = c3038bD1;
                abstractC1901Sh = (AbstractC1901Sh) objX;
                if (abstractC1901Sh instanceof C1589Ph) {
                    String str111 = ((C1589Ph) abstractC1901Sh).a.a;
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh;
                    nc1.X = 5;
                    serializableH = c3038bD2.h(string, str111, nc1);
                    if (serializableH == xu) {
                        return xu;
                    }
                    objX = serializableH;
                    abstractC1901Sh2 = abstractC1901Sh;
                    C5911ly1 c5911ly7 = (C5911ly1) objX;
                    str10 = (String) c5911ly7.O;
                    str11 = (String) c5911ly7.P;
                    if (str10 == null) {
                        str10 = ((C1589Ph) abstractC1901Sh2).a.a;
                    }
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh2;
                    nc1.T = str11;
                    nc1.X = 6;
                    objL2 = c3038bD2.l(str10, nc1);
                    if (objL2 == xu) {
                        return xu;
                    }
                    abstractC1901Sh3 = abstractC1901Sh2;
                    str12 = str11;
                    objX = objL2;
                    c3038bD3 = c3038bD2;
                    jSONObjectR2 = (JSONObject) objX;
                    if (jSONObjectR2 != null) {
                        c3038bD3.getClass();
                        y(str12, jSONObjectR2);
                    } else {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR2.put("_reason", "blocked_by_os");
                        }
                    }
                } else if (abstractC1901Sh instanceof C1485Oh) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), string, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR2.put("_reason", "ambiguous");
                    }
                } else {
                    if (!(abstractC1901Sh instanceof C1797Rh)) {
                        throw new C6288nN();
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(string, ((C1797Rh) abstractC1901Sh).a), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                }
                return jSONObjectR2;
            case 4:
                string = (String) nc1.S;
                c3038bD2 = nc1.R;
                Gg3.i(objX);
                abstractC1901Sh = (AbstractC1901Sh) objX;
                if (abstractC1901Sh instanceof C1589Ph) {
                    String str112 = ((C1589Ph) abstractC1901Sh).a.a;
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh;
                    nc1.X = 5;
                    serializableH = c3038bD2.h(string, str112, nc1);
                    if (serializableH == xu) {
                        return xu;
                    }
                    objX = serializableH;
                    abstractC1901Sh2 = abstractC1901Sh;
                    C5911ly1 c5911ly8 = (C5911ly1) objX;
                    str10 = (String) c5911ly8.O;
                    str11 = (String) c5911ly8.P;
                    if (str10 == null) {
                        str10 = ((C1589Ph) abstractC1901Sh2).a.a;
                    }
                    nc1.R = c3038bD2;
                    nc1.S = abstractC1901Sh2;
                    nc1.T = str11;
                    nc1.X = 6;
                    objL2 = c3038bD2.l(str10, nc1);
                    if (objL2 == xu) {
                        return xu;
                    }
                    abstractC1901Sh3 = abstractC1901Sh2;
                    str12 = str11;
                    objX = objL2;
                    c3038bD3 = c3038bD2;
                    jSONObjectR2 = (JSONObject) objX;
                    if (jSONObjectR2 != null) {
                        c3038bD3.getClass();
                        y(str12, jSONObjectR2);
                    } else {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR2.put("_reason", "blocked_by_os");
                        }
                    }
                } else if (abstractC1901Sh instanceof C1485Oh) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), string, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR2.put("_reason", "ambiguous");
                    }
                } else {
                    if (!(abstractC1901Sh instanceof C1797Rh)) {
                        throw new C6288nN();
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(string, ((C1797Rh) abstractC1901Sh).a), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                }
                return jSONObjectR2;
            case 5:
                abstractC1901Sh2 = (AbstractC1901Sh) nc1.S;
                c3038bD2 = nc1.R;
                Gg3.i(objX);
                C5911ly1 c5911ly9 = (C5911ly1) objX;
                str10 = (String) c5911ly9.O;
                str11 = (String) c5911ly9.P;
                if (str10 == null) {
                    str10 = ((C1589Ph) abstractC1901Sh2).a.a;
                }
                nc1.R = c3038bD2;
                nc1.S = abstractC1901Sh2;
                nc1.T = str11;
                nc1.X = 6;
                objL2 = c3038bD2.l(str10, nc1);
                if (objL2 == xu) {
                    return xu;
                }
                abstractC1901Sh3 = abstractC1901Sh2;
                str12 = str11;
                objX = objL2;
                c3038bD3 = c3038bD2;
                jSONObjectR2 = (JSONObject) objX;
                if (jSONObjectR2 != null) {
                    c3038bD3.getClass();
                    y(str12, jSONObjectR2);
                } else {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR2.put("_reason", "blocked_by_os");
                    }
                }
                return jSONObjectR2;
            case 6:
                str12 = nc1.T;
                abstractC1901Sh3 = (AbstractC1901Sh) nc1.S;
                c3038bD3 = nc1.R;
                Gg3.i(objX);
                jSONObjectR2 = (JSONObject) objX;
                if (jSONObjectR2 != null) {
                    c3038bD3.getClass();
                    y(str12, jSONObjectR2);
                } else {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", ((C1589Ph) abstractC1901Sh3).a.b, "' phone pe hai, par iska kholne wala icon/raasta nahi hai, isliye khola NAHI. User ko bolo wo app khud khol le."), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR2.put("_reason", "blocked_by_os");
                    }
                }
                return jSONObjectR2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final InputStream p(String str) {
        InputStream fileInputStream;
        try {
            if (AbstractC8011tn2.u(str, "content://", false)) {
                fileInputStream = this.a.getContentResolver().openInputStream(Uri.parse(str));
            } else {
                File file = new File(AbstractC5868ln2.X("file://", str));
                if (!file.canRead()) {
                    file = null;
                }
                if (file == null) {
                    return null;
                }
                fileInputStream = new FileInputStream(file);
            }
            return fileInputStream;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ea A[LOOP:0: B:103:0x02d1->B:108:0x02ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x02ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x02e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:133:0x036f -> B:134:0x037a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:108:0x02ea
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object q(com.getmaya.android.automation.MayaAccessibilityService r34, java.lang.String r35, boolean r36, defpackage.InterfaceC4174fU r37) {
        /*
            Method dump skipped, instruction units count: 1034
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3038bD1.q(com.getmaya.android.automation.MayaAccessibilityService, java.lang.String, boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable t(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) {
        RC1 rc1;
        C7866tF2 c7866tF2;
        C5013ic0 c5013ic0;
        if (interfaceC4174fU instanceof RC1) {
            rc1 = (RC1) interfaceC4174fU;
            int i = rc1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                rc1.U = i - Integer.MIN_VALUE;
            } else {
                rc1 = new RC1(this, interfaceC4174fU);
            }
        } else {
            rc1 = new RC1(this, interfaceC4174fU);
        }
        Object objH = rc1.S;
        XU xu = XU.O;
        int i2 = rc1.U;
        if (i2 == 0) {
            Gg3.i(objH);
            if (Pattern.compile("\\+?\\d{3,15}").matcher(Pattern.compile("[\\s\\-()]").matcher(str).replaceAll("")).matches()) {
                return new C7866tF2(str, "", null);
            }
            if (interfaceC0139Bi0 != null && (c5013ic0 = (C5013ic0) interfaceC0139Bi0.k(str)) != null) {
                return new C7866tF2(c5013ic0.c, c5013ic0.b, null);
            }
            KS ksL = AbstractC6652oi3.l(this.a, str);
            if (ksL instanceof IS) {
                return new C7866tF2(null, "Contacts ki permission band hai, isliye contact dhoondh NAHI paayi (Maya app ki Settings → Advanced → Permissions → 'Contacts' → Allow karo). Tab tak number seedha bol sakte ho.", "needs_permission");
            }
            if (ksL instanceof JS) {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                SC1 sc1 = new SC1(this, str, null);
                rc1.R = str;
                rc1.U = 1;
                objH = AbstractC5030if3.h(executorC8203uX, sc1, rc1);
                if (objH == xu) {
                    return xu;
                }
            } else {
                if (!(ksL instanceof GS)) {
                    if (!(ksL instanceof HS)) {
                        throw new C6288nN();
                    }
                    FS fs = ((HS) ksL).a;
                    return new C7866tF2(fs.b, fs.a, null);
                }
                GS gs = (GS) ksL;
                String strQ = AbstractC6552oM.Q(gs.a, "; ", null, null, C3836eC1.Z, 30);
                List list = gs.a;
                c7866tF2 = new C7866tF2(null, list.size() == 1 ? NK.h(AbstractC0094Ax.n("The nearest saved contact to '", str, "' is ", strQ, ", and it is not certain that is who was meant. Ask the user whether to use '"), ((FS) list.get(0)).a, "', then call again with that exact name or number.") : AbstractC6079mb1.f("Multiple similar contacts match '", str, "': ", strQ, ". Ask the user which one, then call again with that exact name or number."), "ambiguous");
            }
            return c7866tF2;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = rc1.R;
        Gg3.i(objH);
        c7866tF2 = new C7866tF2(null, AbstractC5813lb3.f(str, (List) objH), "not_found");
        return c7866tF2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:101:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:104:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x0168  */
    /* JADX WARN: Code duplicated, block: B:77:0x016e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x017a  */
    /* JADX WARN: Code duplicated, block: B:83:0x017d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0180  */
    /* JADX WARN: Code duplicated, block: B:87:0x018c  */
    /* JADX WARN: Code duplicated, block: B:88:0x018f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0192  */
    /* JADX WARN: Code duplicated, block: B:90:0x0195  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ab  */
    public final Object u(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        TC1 tc1;
        String string;
        Object objT;
        C3038bD1 c3038bD1;
        ArrayList<String> arrayListA;
        C3038bD1 c3038bD2;
        String str3;
        String str4;
        String str5;
        AbstractC8121uC1 abstractC8121uC1;
        JSONObject jSONObjectR;
        int i;
        String strI;
        JSONObject jSONObjectR2;
        String str6 = str;
        if (interfaceC4174fU instanceof TC1) {
            tc1 = (TC1) interfaceC4174fU;
            int i2 = tc1.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tc1.X = i2 - Integer.MIN_VALUE;
            } else {
                tc1 = new TC1(this, interfaceC4174fU);
            }
        } else {
            tc1 = new TC1(this, interfaceC4174fU);
        }
        Object obj = tc1.V;
        XU xu = XU.O;
        int i3 = tc1.X;
        if (i3 != 0) {
            if (i3 == 1) {
                String str7 = tc1.T;
                String str8 = tc1.S;
                c3038bD1 = tc1.R;
                Gg3.i(obj);
                string = str7;
                str6 = str8;
                objT = obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str5 = tc1.U;
                str4 = tc1.T;
                str3 = tc1.S;
                c3038bD2 = tc1.R;
                Gg3.i(obj);
            }
            abstractC8121uC1 = (AbstractC8121uC1) obj;
            if (AbstractC2894ag3.b(abstractC8121uC1, C7585sC1.a)) {
                return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("SMS bhej diya ", str4, " (", str3, ") ko"), str5, "."), true);
            }
            if (abstractC8121uC1 instanceof C7317rC1) {
                if (abstractC8121uC1 instanceof C7853tC1) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("SMS bhej nahi payi (", str4, "): ", ((C7853tC1) abstractC8121uC1).a, " — bheja NAHI gaya."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR;
                    }
                    jSONObjectR.put("_reason", "error");
                    return jSONObjectR;
                }
                if (AbstractC2894ag3.b(abstractC8121uC1, C7585sC1.c)) {
                    return AbstractC0094Ax.r("success", "message", "SMS radio ko de diya par 15 second me sent-report nahi aaya — ho sakta hai chala gaya ho. Dobara MAT bhejna; Messages app me ek baar dekh lo.", false);
                }
                if (AbstractC2894ag3.b(abstractC8121uC1, C7585sC1.b)) {
                    return AbstractC0094Ax.r("success", "message", "User ke kehne pe rok diya — SMS bheja NAHI gaya.", false);
                }
                throw new C6288nN();
            }
            i = ((C7317rC1) abstractC8121uC1).a;
            c3038bD2.getClass();
            if (i != 2) {
                strI = "SMS nahi gaya — phone ka network/radio band hai (airplane mode?). On karke bolo.";
            } else if (i != 3) {
                strI = "SMS nahi gaya — phone ne message banane se mana kar diya (null PDU).";
            } else if (i != 4) {
                strI = "SMS nahi gaya — abhi network service nahi mil rahi. Signal aane pe dobara bolo.";
            } else if (i != 5) {
                strI = AbstractC0094Ax.i("SMS ", str4, " ko nahi gaya — carrier ne mana kar diya (code ", i, "). Bheja NAHI gaya.");
            } else {
                strI = "SMS nahi gaya — phone ne bahut saare SMS ki wajah se rok diya. Thodi der baad.";
            }
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", strI, false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "error");
            return jSONObjectR2;
        }
        Gg3.i(obj);
        if (AbstractC8011tn2.o(str)) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "No name or number given.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        string = AbstractC5868ln2.s0(str2).toString();
        if (string.length() == 0) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message khali hai — kya bhejna hai?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        KC1 kc1 = new KC1(this, 1);
        tc1.R = this;
        tc1.S = str6;
        tc1.T = string;
        tc1.X = 1;
        objT = t(str6, kc1, tc1);
        if (objT == xu) {
            return xu;
        }
        c3038bD1 = this;
        C7866tF2 c7866tF2 = (C7866tF2) objT;
        String str9 = (String) c7866tF2.O;
        String str10 = (String) c7866tF2.P;
        String str11 = (String) c7866tF2.Q;
        if (str9 == null) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", str10, false);
            if (str11 != null && !AbstractC8011tn2.o(str11)) {
                jSONObjectR5.put("_reason", str11);
            }
            return jSONObjectR5;
        }
        if (AbstractC8011tn2.o(str10)) {
            str10 = str6;
        }
        SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) c3038bD1.a.getSystemService(SmsManager.class) : SmsManager.getDefault();
        if (smsManager == null) {
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Is phone pe SMS service nahi mili.", false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR6.put("_reason", "blocked_by_os");
            }
            return jSONObjectR6;
        }
        try {
            arrayListA = smsManager.divideMessage(string);
            if (!(!arrayListA.isEmpty())) {
                arrayListA = null;
            }
            if (arrayListA == null) {
                arrayListA = AbstractC6820pM.a(string);
            }
        } catch (Exception unused) {
            arrayListA = AbstractC6820pM.a(string);
        }
        String strG = arrayListA.size() > 1 ? AbstractC1329Mu.g(" (", arrayListA.size(), " parts me gaya)") : "";
        tc1.R = c3038bD1;
        tc1.S = str9;
        tc1.T = str10;
        tc1.U = strG;
        tc1.X = 2;
        Object objG = c3038bD1.g(smsManager, str9, arrayListA, tc1);
        if (objG == xu) {
            return xu;
        }
        c3038bD2 = c3038bD1;
        str3 = str9;
        str4 = str10;
        String str12 = strG;
        obj = objG;
        str5 = str12;
        abstractC8121uC1 = (AbstractC8121uC1) obj;
        if (AbstractC2894ag3.b(abstractC8121uC1, C7585sC1.a)) {
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("SMS bhej diya ", str4, " (", str3, ") ko"), str5, "."), true);
        }
        if (abstractC8121uC1 instanceof C7317rC1) {
            if (abstractC8121uC1 instanceof C7853tC1) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("SMS bhej nahi payi (", str4, "): ", ((C7853tC1) abstractC8121uC1).a, " — bheja NAHI gaya."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "error");
                return jSONObjectR;
            }
            if (AbstractC2894ag3.b(abstractC8121uC1, C7585sC1.c)) {
                return AbstractC0094Ax.r("success", "message", "SMS radio ko de diya par 15 second me sent-report nahi aaya — ho sakta hai chala gaya ho. Dobara MAT bhejna; Messages app me ek baar dekh lo.", false);
            }
            if (AbstractC2894ag3.b(abstractC8121uC1, C7585sC1.b)) {
                return AbstractC0094Ax.r("success", "message", "User ke kehne pe rok diya — SMS bheja NAHI gaya.", false);
            }
            throw new C6288nN();
        }
        i = ((C7317rC1) abstractC8121uC1).a;
        c3038bD2.getClass();
        if (i != 2) {
            strI = "SMS nahi gaya — phone ka network/radio band hai (airplane mode?). On karke bolo.";
        } else if (i != 3) {
            strI = "SMS nahi gaya — phone ne message banane se mana kar diya (null PDU).";
        } else if (i != 4) {
            strI = "SMS nahi gaya — abhi network service nahi mil rahi. Signal aane pe dobara bolo.";
        } else if (i != 5) {
            strI = AbstractC0094Ax.i("SMS ", str4, " ko nahi gaya — carrier ne mana kar diya (code ", i, "). Bheja NAHI gaya.");
        } else {
            strI = "SMS nahi gaya — phone ne bahut saare SMS ki wajah se rok diya. Thodi der baad.";
        }
        jSONObjectR2 = AbstractC0094Ax.r("success", "message", strI, false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "error");
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x020b  */
    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:104:0x0236 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x0237  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f1  */
    public final Object v(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        UC1 uc1;
        FU0 fu0;
        String str2;
        boolean z;
        boolean z2;
        Integer numValueOf;
        String str3;
        int i;
        C3809e62 c3809e62;
        S72 s72D;
        int iIntValue;
        String strE;
        List list;
        Integer num;
        String strA;
        String strE2;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof UC1) {
            uc1 = (UC1) interfaceC4174fU;
            int i2 = uc1.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uc1.V = i2 - Integer.MIN_VALUE;
            } else {
                uc1 = new UC1(this, interfaceC4174fU);
            }
        } else {
            uc1 = new UC1(this, interfaceC4174fU);
        }
        Object obj = uc1.T;
        XU xu = XU.O;
        int i3 = uc1.V;
        String str4 = "";
        if (i3 == 0) {
            Gg3.i(obj);
            List listW = w();
            FU0 fu1 = AbstractC0213Ca2.a;
            StringBuilder sb = new StringBuilder();
            int length = str.length();
            for (int i4 = 0; i4 < length; i4++) {
                char cCharAt = str.charAt(i4);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            Set setR0 = AbstractC5868ln2.r0(sb.toString());
            if (!setR0.contains('1') || setR0.contains('2')) {
                if (!setR0.contains('2') || setR0.contains('1')) {
                    ArrayList arrayListB = AbstractC0213Ca2.b(str);
                    if (arrayListB.isEmpty()) {
                        str2 = "";
                    } else {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = arrayListB.iterator();
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            fu0 = AbstractC0213Ca2.a;
                            if (!zHasNext) {
                                break;
                            }
                            String str5 = (String) fu0.get((String) it.next());
                            if (str5 != null) {
                                arrayList.add(str5);
                            }
                        }
                        Set setT0 = AbstractC6552oM.t0(arrayList);
                        if (setT0.size() == 1) {
                            String str6 = (String) AbstractC6552oM.H(setT0);
                            ZB0 zb0E = AbstractC6820pM.e(listW);
                            ArrayList arrayList2 = new ArrayList();
                            YB0 it2 = zb0E.iterator();
                            while (it2.Q) {
                                Object next = it2.next();
                                String str7 = (String) listW.get(((Number) next).intValue());
                                if (str7 != null) {
                                    ArrayList arrayListB2 = AbstractC0213Ca2.b(str7);
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it3 = arrayListB2.iterator();
                                    while (it3.hasNext()) {
                                        Iterator it4 = it3;
                                        String str8 = (String) fu0.get((String) it3.next());
                                        if (str8 != null) {
                                            arrayList3.add(str8);
                                        }
                                        it3 = it4;
                                    }
                                    str3 = (String) AbstractC6552oM.h0(AbstractC6552oM.t0(arrayList3));
                                } else {
                                    str3 = null;
                                }
                                if (AbstractC2894ag3.b(str3, str6)) {
                                    arrayList2.add(next);
                                }
                                str4 = str4;
                            }
                            str2 = str4;
                            if (arrayList2.size() == 1) {
                                numValueOf = Integer.valueOf(((Number) arrayList2.get(0)).intValue() + 1);
                            }
                        } else {
                            str2 = "";
                            if (setT0.size() <= 1) {
                                if (arrayListB.isEmpty()) {
                                    z = false;
                                    break;
                                }
                                Iterator it5 = arrayListB.iterator();
                                while (true) {
                                    if (!it5.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    if (AbstractC0213Ca2.b.contains((String) it5.next())) {
                                        z = true;
                                        break;
                                    }
                                }
                                if (arrayListB.isEmpty()) {
                                    z2 = false;
                                    break;
                                }
                                Iterator it6 = arrayListB.iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        z2 = false;
                                        break;
                                    }
                                    if (AbstractC0213Ca2.c.contains((String) it6.next())) {
                                        z2 = true;
                                        break;
                                    }
                                }
                                if (z && !z2) {
                                    numValueOf = 1;
                                } else if (z2 && !z) {
                                    numValueOf = 2;
                                }
                            }
                        }
                    }
                    numValueOf = null;
                } else {
                    i = 2;
                }
                if (numValueOf == null) {
                    strA = AbstractC0213Ca2.a(listW);
                    if (strA.length() > 0) {
                        strE2 = AbstractC6079mb1.e(" (", strA, ")");
                    } else {
                        strE2 = str2;
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("SIM '", str, "' se pakka nahi pata chala kaunsi SIM", strE2, ". User se poochho SIM 1 ya SIM 2, phir set_call_sim '1' ya '2' ke saath bulao."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                c3809e62 = S72.g;
                s72D = c3809e62.d(this.a);
                iIntValue = numValueOf.intValue();
                uc1.R = listW;
                uc1.S = numValueOf;
                uc1.V = 1;
                strE = null;
                if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new B72(iIntValue, null), uc1) == xu) {
                    return xu;
                }
                list = listW;
                num = numValueOf;
            } else {
                i = 1;
            }
            numValueOf = i;
            str2 = "";
            if (numValueOf == null) {
                strA = AbstractC0213Ca2.a(listW);
                if (strA.length() > 0) {
                    strE2 = AbstractC6079mb1.e(" (", strA, ")");
                } else {
                    strE2 = str2;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("SIM '", str, "' se pakka nahi pata chala kaunsi SIM", strE2, ". User se poochho SIM 1 ya SIM 2, phir set_call_sim '1' ya '2' ke saath bulao."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            c3809e62 = S72.g;
            s72D = c3809e62.d(this.a);
            iIntValue = numValueOf.intValue();
            uc1.R = listW;
            uc1.S = numValueOf;
            uc1.V = 1;
            strE = null;
            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new B72(iIntValue, null), uc1) == xu) {
                return xu;
            }
            list = listW;
            num = numValueOf;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = uc1.S;
            list = (List) uc1.R;
            Gg3.i(obj);
            str2 = "";
            strE = null;
        }
        String str9 = (String) AbstractC6552oM.L(num.intValue() - 1, list);
        if (str9 != null) {
            if (!(!AbstractC8011tn2.o(str9))) {
                str9 = strE;
            }
            if (str9 != null) {
                strE = AbstractC6079mb1.e(" (", str9, ")");
            }
        }
        return AbstractC0094Ax.r("success", "message", "Done — all calls will now go from SIM " + num + (strE == null ? str2 : strE) + ". I'll remember this until the user asks to switch.", true);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0077 A[Catch: SecurityException | RuntimeException -> 0x0094, TryCatch #0 {SecurityException | RuntimeException -> 0x0094, blocks: (B:3:0x0002, B:5:0x000f, B:9:0x0018, B:12:0x0020, B:13:0x0036, B:15:0x003c, B:16:0x0047, B:18:0x004d, B:22:0x005c, B:24:0x0060, B:26:0x0066, B:28:0x006c, B:38:0x0085, B:40:0x008f, B:33:0x0077, B:35:0x007d), top: B:45:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x007d A[Catch: SecurityException | RuntimeException -> 0x0094, TryCatch #0 {SecurityException | RuntimeException -> 0x0094, blocks: (B:3:0x0002, B:5:0x000f, B:9:0x0018, B:12:0x0020, B:13:0x0036, B:15:0x003c, B:16:0x0047, B:18:0x004d, B:22:0x005c, B:24:0x0060, B:26:0x0066, B:28:0x006c, B:38:0x0085, B:40:0x008f, B:33:0x0077, B:35:0x007d), top: B:45:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    public final List w() {
        Object next;
        String string;
        CharSequence displayName;
        String string2;
        Q50 q50 = Q50.O;
        try {
            SubscriptionManager subscriptionManager = (SubscriptionManager) this.a.getSystemService(SubscriptionManager.class);
            List<SubscriptionInfo> activeSubscriptionInfoList = subscriptionManager != null ? subscriptionManager.getActiveSubscriptionInfoList() : null;
            if (activeSubscriptionInfoList == null) {
                activeSubscriptionInfoList = q50;
            }
            if (activeSubscriptionInfoList.isEmpty()) {
                return q50;
            }
            ZB0 zb0 = new ZB0(0, 1, 1);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0, 10));
            Iterator it = zb0.iterator();
            while (it.hasNext()) {
                int iA = ((TB0) it).a();
                Iterator<T> it2 = activeSubscriptionInfoList.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (((SubscriptionInfo) next).getSimSlotIndex() != iA);
                SubscriptionInfo subscriptionInfo = (SubscriptionInfo) next;
                if (subscriptionInfo == null) {
                    string = null;
                } else {
                    CharSequence carrierName = subscriptionInfo.getCarrierName();
                    if (carrierName == null || (string2 = carrierName.toString()) == null) {
                        displayName = subscriptionInfo.getDisplayName();
                        if (displayName != null) {
                            string2 = displayName.toString();
                        } else {
                            string2 = null;
                        }
                    } else {
                        if (!(!AbstractC8011tn2.o(string2))) {
                            string2 = null;
                        }
                        if (string2 == null) {
                            displayName = subscriptionInfo.getDisplayName();
                            if (displayName != null) {
                                string2 = displayName.toString();
                            } else {
                                string2 = null;
                            }
                        }
                    }
                    if (string2 != null) {
                        string = AbstractC5868ln2.s0(string2).toString();
                    } else {
                        string = null;
                    }
                }
                arrayList.add(string);
            }
            return arrayList;
        } catch (SecurityException | RuntimeException unused) {
            return q50;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(Boolean bool, InterfaceC4174fU interfaceC4174fU) {
        WC1 wc1;
        String str;
        if (interfaceC4174fU instanceof WC1) {
            wc1 = (WC1) interfaceC4174fU;
            int i = wc1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                wc1.T = i - Integer.MIN_VALUE;
            } else {
                wc1 = new WC1(this, interfaceC4174fU);
            }
        } else {
            wc1 = new WC1(this, interfaceC4174fU);
        }
        Object objQ = wc1.R;
        XU xu = XU.O;
        int i2 = wc1.T;
        MZ mz = null;
        try {
            if (i2 == 0) {
                Gg3.i(objQ);
                QA0 qa0 = new QA0(bool, 27);
                C0402Dw c0402Dw = C0402Dw.a;
                Context context = this.a;
                EnumC0714Gw enumC0714Gw = (EnumC0714Gw) qa0.a();
                Context applicationContext = context.getApplicationContext();
                M m = C0402Dw.c;
                if (m != null) {
                    m.g(null);
                }
                WX wxC = AbstractC5030if3.c(C0402Dw.b, null, new C9116xw(applicationContext, enumC0714Gw, qa0, null), 3);
                C0402Dw.c = wxC;
                XC1 xc1 = new XC1(wxC, null);
                wc1.T = 1;
                objQ = AbstractC6885pb3.q(9000L, xc1, wc1);
                if (objQ == xu) {
                    return xu;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objQ);
            }
            mz = (MZ) objQ;
        } catch (CancellationException unused) {
            AbstractC7981tg3.g(wc1.P);
        }
        if (mz instanceof LZ) {
            return " Call loudspeaker pe hai (phone ne khud confirm kiya).";
        }
        if (mz instanceof KZ) {
            KZ kz = (KZ) mz;
            boolean z = kz.a;
            if (z && kz.b) {
                str = " Speaker button dabane ke liye Maya ko 'Notification access' aur 'Accessibility' chahiye, dono off hain.";
            } else if (z) {
                str = " Speaker button dabane ke liye Maya ko 'Notification access' chahiye, wo off hai.";
            } else {
                str = kz.b ? " Call screen ka Speaker button dabane ke liye Maya ko 'Accessibility' chahiye, wo off hai." : "";
            }
            return AbstractC6079mb1.e(" Loudspeaker on NAHI hua - phone ne speaker pe nahi jaane diya, call earpiece pe hai.", str, " 'Speaker pe hai' mat bolna.");
        }
        if (!(mz instanceof JZ)) {
            if (AbstractC2894ag3.b(mz, IZ.a)) {
                return " Speaker on karte waqt gadbad hui; phone ne confirm nahi kiya ki speaker on hai.";
            }
            if (mz == null) {
                return " Phone ne abhi confirm nahi kiya ki call loudspeaker pe hai - 'speaker pe hai' mat bolna.";
            }
            throw new C6288nN();
        }
        int iC = AbstractC0094Ax.C(((JZ) mz).a);
        if (iC == 0) {
            return " Boss ne speaker ke liye mana kiya tha, isliye call earpiece pe hi hai.";
        }
        if (iC == 1) {
            return " Call earpiece pe hai: Settings me 'Maya call lagaye to loudspeaker' band hai.";
        }
        if (iC == 2) {
            return " Earphones / Bluetooth (headset ya car) jude hain, isliye call unhi pe hai, loudspeaker pe nahi daali.";
        }
        if (iC == 3) {
            return " Call abhi connect hoti nahi dikhi, isliye speaker nahi chheda.";
        }
        if (iC == 4) {
            return " Call speaker pe jaane se pehle hi khatam ho gayi.";
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:108:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:112:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:115:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:119:0x032a  */
    /* JADX WARN: Code duplicated, block: B:121:0x032e  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:33:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x012b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0137  */
    /* JADX WARN: Code duplicated, block: B:40:0x014f  */
    /* JADX WARN: Code duplicated, block: B:43:0x015a  */
    /* JADX WARN: Code duplicated, block: B:45:0x016c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0179  */
    /* JADX WARN: Code duplicated, block: B:50:0x017d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0192 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x0222 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0223  */
    /* JADX WARN: Code duplicated, block: B:77:0x0232  */
    /* JADX WARN: Code duplicated, block: B:79:0x0235  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0238  */
    /* JADX WARN: Code duplicated, block: B:83:0x024b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x024c  */
    /* JADX WARN: Code duplicated, block: B:87:0x025a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0270  */
    /* JADX WARN: Code duplicated, block: B:91:0x0274  */
    /* JADX WARN: Code duplicated, block: B:92:0x0282  */
    /* JADX WARN: Code duplicated, block: B:94:0x0288  */
    /* JADX WARN: Code duplicated, block: B:97:0x029f  */
    /* JADX WARN: Code duplicated, block: B:98:0x02a3  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01f6, please report this as an issue */
    public final Object z(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        ZC1 zc1;
        long jCurrentTimeMillis;
        String string;
        String str2;
        C3038bD1 c3038bD1;
        AbstractC1901Sh abstractC1901Sh;
        String str3;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        C0854If c0854If;
        String str4;
        C3038bD1 c3038bD2;
        Object objO;
        C0854If c0854If2;
        C3038bD1 c3038bD3;
        String str5;
        Intent intent;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        String str6;
        boolean zBooleanValue;
        Intent intent2;
        String str7;
        C0854If c0854If3;
        Intent intent3;
        C3038bD1 c3038bD4;
        C0854If c0854If4;
        JSONObject jSONObjectR5;
        int iOrdinal;
        JSONObject jSONObjectR6;
        JSONObject jSONObjectR7;
        C0854If c0854If5;
        JSONObject jSONObjectR8;
        if (interfaceC4174fU instanceof ZC1) {
            zc1 = (ZC1) interfaceC4174fU;
            int i = zc1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                zc1.X = i - Integer.MIN_VALUE;
            } else {
                zc1 = new ZC1(this, interfaceC4174fU);
            }
        } else {
            zc1 = new ZC1(this, interfaceC4174fU);
        }
        Object objG = zc1.V;
        XU xu = XU.O;
        int i2 = zc1.X;
        EnumC7050qC1 enumC7050qC1 = EnumC7050qC1.Q;
        switch (i2) {
            case 0:
                Gg3.i(objG);
                jCurrentTimeMillis = System.currentTimeMillis();
                string = AbstractC5868ln2.s0(str).toString();
                if (AbstractC8011tn2.o(string)) {
                    JSONObject jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Kaunsa app hatana hai? Naam batao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR9.put("_reason", "needs_input");
                    }
                    return jSONObjectR9;
                }
                C6102mg c6102mgH = C6102mg.m.H(this.a);
                zc1.R = this;
                zc1.S = string;
                zc1.U = jCurrentTimeMillis;
                zc1.X = 1;
                objG = c6102mgH.g(string, zc1);
                if (objG == xu) {
                    return xu;
                }
                str2 = "'";
                c3038bD1 = this;
                abstractC1901Sh = (AbstractC1901Sh) objG;
                if (abstractC1901Sh instanceof C1589Ph) {
                    str3 = str2;
                    if (abstractC1901Sh instanceof C1485Oh) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f(str3, string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3836eC1.b0, 30), ". User se pucho kaunsa hatana hai, phir uska poora naam de ke dobara chalao."), false);
                        if (!AbstractC8011tn2.o("ambiguous")) {
                            jSONObjectR2.put("_reason", "ambiguous");
                        }
                        return jSONObjectR2;
                    }
                    if (abstractC1901Sh instanceof C1797Rh) {
                        throw new C6288nN();
                    }
                    C1797Rh c1797Rh = (C1797Rh) abstractC1901Sh;
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Is phone pe '", string, "' naam ka koi app nahi mila, to hatane ko kuch nahi hai.", c1797Rh.a.isEmpty() ? "" : AbstractC6079mb1.e(" Milte-julte: ", AbstractC6552oM.Q(c1797Rh.a, ", ", null, null, C3836eC1.c0, 30), " - user se pucho inme se koi hai kya.")), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                c0854If = ((C1589Ph) abstractC1901Sh).a;
                C2401Xc c2401Xc = new C2401Xc(string, c0854If, null, 3);
                C3836eC1 c3836eC1 = C3836eC1.a0;
                zc1.R = c3038bD1;
                zc1.S = c0854If;
                zc1.X = 2;
                str4 = str2;
                c3038bD2 = c3038bD1;
                objO = Ki3.e0.O("uninstall_app", jCurrentTimeMillis, c2401Xc, c3836eC1, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, zc1);
                if (objO == xu) {
                    return xu;
                }
                c0854If2 = c0854If;
                c3038bD3 = c3038bD2;
                if (((RG2) objO) == RG2.P) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("User ki baat me '", c0854If2.b, "' ya uninstall/hatane ka zikr nahi tha, isliye kuch nahi kiya. Agar user ne sach me ye app hatane ko kaha tha to unse naam le ke ek baar phir bolne ko kaho."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR4.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR4.put("_words_gate", true);
                }
                str5 = r5;
                if (AbstractC2894ag3.b(c0854If2.a, c3038bD3.a.getPackageName())) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", str5, "Main khud ko uninstall nahi karti. User chahe to Settings > Apps > Maya se hata sakte hain.", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR3.put(str6, "blocked_by_policy");
                    }
                    return jSONObjectR3;
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                intent = null;
                C2770aD1 c2770aD1 = new C2770aD1(c3038bD3, c0854If2, null);
                zc1.R = c3038bD3;
                zc1.S = c0854If2;
                zc1.X = 3;
                objG = AbstractC5030if3.h(executorC8203uX, c2770aD1, zc1);
                if (objG == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) objG).booleanValue();
                intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + c0854If2.a));
                if (zBooleanValue) {
                    List listSingletonList = Collections.singletonList(intent2);
                    zc1.R = c0854If2;
                    zc1.S = intent;
                    zc1.X = 4;
                    objG = c3038bD3.k(listSingletonList, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If4 = c0854If2;
                    jSONObjectR5 = AbstractC0094Ax.r("success", str5, AbstractC1258Mc0.j(str4, c0854If4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC7050qC1) objG) != enumC7050qC1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR5.put(str6, "blocked_by_os");
                    }
                    return jSONObjectR5;
                }
                str7 = str4;
                if (AbstractC4986iW.d(c3038bD3.a, "android.permission.REQUEST_DELETE_PACKAGES") == 0) {
                    List listSingletonList2 = Collections.singletonList(new Intent("android.intent.action.DELETE", Uri.parse("package:" + c0854If2.a)));
                    zc1.R = c3038bD3;
                    zc1.S = c0854If2;
                    zc1.T = intent2;
                    zc1.X = 5;
                    objG = c3038bD3.k(listSingletonList2, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If3 = c0854If2;
                    intent3 = intent2;
                    c3038bD4 = c3038bD3;
                    intent2 = intent3;
                    c0854If2 = c0854If3;
                    c3038bD3 = c3038bD4;
                    enumC7050qC1 = (EnumC7050qC1) objG;
                }
                iOrdinal = enumC7050qC1.ordinal();
                if (iOrdinal == 0) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ka uninstall dialog khul gaya. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("staged")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str6, "staged");
                    return jSONObjectR6;
                }
                if (iOrdinal == 1) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ke uninstall dialog ka command bhej diya, par screen pe aaya ya nahi ye confirm nahi hua. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str6, "unverified");
                    return jSONObjectR7;
                }
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                List listSingletonList3 = Collections.singletonList(intent2);
                zc1.R = c0854If2;
                zc1.S = intent;
                zc1.T = intent;
                zc1.X = 6;
                objG = c3038bD3.k(listSingletonList3, zc1);
                if (objG == xu) {
                    return xu;
                }
                c0854If5 = c0854If2;
                if (AbstractC8389vC1.a[((EnumC7050qC1) objG).ordinal()] == 3) {
                    return AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If5.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e("Uninstall screen nahi khul payi. User Settings > Apps > '", c0854If5.b, "' > Uninstall se hata sakte hain."), false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str6, "blocked_by_os");
                return jSONObjectR8;
            case 1:
                jCurrentTimeMillis = zc1.U;
                string = (String) zc1.S;
                C3038bD1 c3038bD5 = (C3038bD1) zc1.R;
                Gg3.i(objG);
                str2 = "'";
                c3038bD1 = c3038bD5;
                abstractC1901Sh = (AbstractC1901Sh) objG;
                if (abstractC1901Sh instanceof C1589Ph) {
                    str3 = str2;
                    if (abstractC1901Sh instanceof C1485Oh) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f(str3, string, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3836eC1.b0, 30), ". User se pucho kaunsa hatana hai, phir uska poora naam de ke dobara chalao."), false);
                        if (!AbstractC8011tn2.o("ambiguous")) {
                            jSONObjectR2.put("_reason", "ambiguous");
                        }
                        return jSONObjectR2;
                    }
                    if (abstractC1901Sh instanceof C1797Rh) {
                        throw new C6288nN();
                    }
                    C1797Rh c1797Rh2 = (C1797Rh) abstractC1901Sh;
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Is phone pe '", string, "' naam ka koi app nahi mila, to hatane ko kuch nahi hai.", c1797Rh2.a.isEmpty() ? "" : AbstractC6079mb1.e(" Milte-julte: ", AbstractC6552oM.Q(c1797Rh2.a, ", ", null, null, C3836eC1.c0, 30), " - user se pucho inme se koi hai kya.")), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                c0854If = ((C1589Ph) abstractC1901Sh).a;
                C2401Xc c2401Xc2 = new C2401Xc(string, c0854If, null, 3);
                C3836eC1 c3836eC2 = C3836eC1.a0;
                zc1.R = c3038bD1;
                zc1.S = c0854If;
                zc1.X = 2;
                str4 = str2;
                c3038bD2 = c3038bD1;
                objO = Ki3.e0.O("uninstall_app", jCurrentTimeMillis, c2401Xc2, c3836eC2, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, zc1);
                if (objO == xu) {
                    return xu;
                }
                c0854If2 = c0854If;
                c3038bD3 = c3038bD2;
                if (((RG2) objO) == RG2.P) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("User ki baat me '", c0854If2.b, "' ya uninstall/hatane ka zikr nahi tha, isliye kuch nahi kiya. Agar user ne sach me ye app hatane ko kaha tha to unse naam le ke ek baar phir bolne ko kaho."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR4.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR4.put("_words_gate", true);
                }
                str5 = r5;
                if (AbstractC2894ag3.b(c0854If2.a, c3038bD3.a.getPackageName())) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", str5, "Main khud ko uninstall nahi karti. User chahe to Settings > Apps > Maya se hata sakte hain.", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR3.put(str6, "blocked_by_policy");
                    }
                    return jSONObjectR3;
                }
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                intent = null;
                C2770aD1 c2770aD2 = new C2770aD1(c3038bD3, c0854If2, null);
                zc1.R = c3038bD3;
                zc1.S = c0854If2;
                zc1.X = 3;
                objG = AbstractC5030if3.h(executorC8203uX2, c2770aD2, zc1);
                if (objG == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) objG).booleanValue();
                intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + c0854If2.a));
                if (zBooleanValue) {
                    List listSingletonList4 = Collections.singletonList(intent2);
                    zc1.R = c0854If2;
                    zc1.S = intent;
                    zc1.X = 4;
                    objG = c3038bD3.k(listSingletonList4, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If4 = c0854If2;
                    jSONObjectR5 = AbstractC0094Ax.r("success", str5, AbstractC1258Mc0.j(str4, c0854If4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC7050qC1) objG) != enumC7050qC1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR5.put(str6, "blocked_by_os");
                    }
                    return jSONObjectR5;
                }
                str7 = str4;
                if (AbstractC4986iW.d(c3038bD3.a, "android.permission.REQUEST_DELETE_PACKAGES") == 0) {
                    List listSingletonList5 = Collections.singletonList(new Intent("android.intent.action.DELETE", Uri.parse("package:" + c0854If2.a)));
                    zc1.R = c3038bD3;
                    zc1.S = c0854If2;
                    zc1.T = intent2;
                    zc1.X = 5;
                    objG = c3038bD3.k(listSingletonList5, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If3 = c0854If2;
                    intent3 = intent2;
                    c3038bD4 = c3038bD3;
                    intent2 = intent3;
                    c0854If2 = c0854If3;
                    c3038bD3 = c3038bD4;
                    enumC7050qC1 = (EnumC7050qC1) objG;
                }
                iOrdinal = enumC7050qC1.ordinal();
                if (iOrdinal == 0) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ka uninstall dialog khul gaya. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("staged")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str6, "staged");
                    return jSONObjectR6;
                }
                if (iOrdinal == 1) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ke uninstall dialog ka command bhej diya, par screen pe aaya ya nahi ye confirm nahi hua. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str6, "unverified");
                    return jSONObjectR7;
                }
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                List listSingletonList6 = Collections.singletonList(intent2);
                zc1.R = c0854If2;
                zc1.S = intent;
                zc1.T = intent;
                zc1.X = 6;
                objG = c3038bD3.k(listSingletonList6, zc1);
                if (objG == xu) {
                    return xu;
                }
                c0854If5 = c0854If2;
                if (AbstractC8389vC1.a[((EnumC7050qC1) objG).ordinal()] == 3) {
                    return AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If5.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e("Uninstall screen nahi khul payi. User Settings > Apps > '", c0854If5.b, "' > Uninstall se hata sakte hain."), false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str6, "blocked_by_os");
                return jSONObjectR8;
            case 2:
                C0854If c0854If6 = (C0854If) zc1.S;
                c3038bD3 = (C3038bD1) zc1.R;
                Gg3.i(objG);
                str4 = "'";
                c0854If2 = c0854If6;
                objO = objG;
                if (((RG2) objO) == RG2.P) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("User ki baat me '", c0854If2.b, "' ya uninstall/hatane ka zikr nahi tha, isliye kuch nahi kiya. Agar user ne sach me ye app hatane ko kaha tha to unse naam le ke ek baar phir bolne ko kaho."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR4.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR4.put("_words_gate", true);
                }
                str5 = r5;
                if (AbstractC2894ag3.b(c0854If2.a, c3038bD3.a.getPackageName())) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", str5, "Main khud ko uninstall nahi karti. User chahe to Settings > Apps > Maya se hata sakte hain.", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR3.put(str6, "blocked_by_policy");
                    }
                    return jSONObjectR3;
                }
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                intent = null;
                C2770aD1 c2770aD3 = new C2770aD1(c3038bD3, c0854If2, null);
                zc1.R = c3038bD3;
                zc1.S = c0854If2;
                zc1.X = 3;
                objG = AbstractC5030if3.h(executorC8203uX3, c2770aD3, zc1);
                if (objG == xu) {
                    return xu;
                }
                zBooleanValue = ((Boolean) objG).booleanValue();
                intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + c0854If2.a));
                if (zBooleanValue) {
                    List listSingletonList7 = Collections.singletonList(intent2);
                    zc1.R = c0854If2;
                    zc1.S = intent;
                    zc1.X = 4;
                    objG = c3038bD3.k(listSingletonList7, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If4 = c0854If2;
                    jSONObjectR5 = AbstractC0094Ax.r("success", str5, AbstractC1258Mc0.j(str4, c0854If4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC7050qC1) objG) != enumC7050qC1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR5.put(str6, "blocked_by_os");
                    }
                    return jSONObjectR5;
                }
                str7 = str4;
                if (AbstractC4986iW.d(c3038bD3.a, "android.permission.REQUEST_DELETE_PACKAGES") == 0) {
                    List listSingletonList8 = Collections.singletonList(new Intent("android.intent.action.DELETE", Uri.parse("package:" + c0854If2.a)));
                    zc1.R = c3038bD3;
                    zc1.S = c0854If2;
                    zc1.T = intent2;
                    zc1.X = 5;
                    objG = c3038bD3.k(listSingletonList8, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If3 = c0854If2;
                    intent3 = intent2;
                    c3038bD4 = c3038bD3;
                    intent2 = intent3;
                    c0854If2 = c0854If3;
                    c3038bD3 = c3038bD4;
                    enumC7050qC1 = (EnumC7050qC1) objG;
                }
                iOrdinal = enumC7050qC1.ordinal();
                if (iOrdinal == 0) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ka uninstall dialog khul gaya. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("staged")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str6, "staged");
                    return jSONObjectR6;
                }
                if (iOrdinal == 1) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ke uninstall dialog ka command bhej diya, par screen pe aaya ya nahi ye confirm nahi hua. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str6, "unverified");
                    return jSONObjectR7;
                }
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                List listSingletonList9 = Collections.singletonList(intent2);
                zc1.R = c0854If2;
                zc1.S = intent;
                zc1.T = intent;
                zc1.X = 6;
                objG = c3038bD3.k(listSingletonList9, zc1);
                if (objG == xu) {
                    return xu;
                }
                c0854If5 = c0854If2;
                if (AbstractC8389vC1.a[((EnumC7050qC1) objG).ordinal()] == 3) {
                    return AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If5.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e("Uninstall screen nahi khul payi. User Settings > Apps > '", c0854If5.b, "' > Uninstall se hata sakte hain."), false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str6, "blocked_by_os");
                return jSONObjectR8;
            case 3:
                C0854If c0854If7 = (C0854If) zc1.S;
                c3038bD3 = (C3038bD1) zc1.R;
                Gg3.i(objG);
                str6 = "_reason";
                str4 = "'";
                intent = null;
                c0854If2 = c0854If7;
                str5 = "message";
                zBooleanValue = ((Boolean) objG).booleanValue();
                intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + c0854If2.a));
                if (zBooleanValue) {
                    List listSingletonList10 = Collections.singletonList(intent2);
                    zc1.R = c0854If2;
                    zc1.S = intent;
                    zc1.X = 4;
                    objG = c3038bD3.k(listSingletonList10, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If4 = c0854If2;
                    jSONObjectR5 = AbstractC0094Ax.r("success", str5, AbstractC1258Mc0.j(str4, c0854If4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC7050qC1) objG) != enumC7050qC1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                    if (!AbstractC8011tn2.o("blocked_by_os")) {
                        jSONObjectR5.put(str6, "blocked_by_os");
                    }
                    return jSONObjectR5;
                }
                str7 = str4;
                if (AbstractC4986iW.d(c3038bD3.a, "android.permission.REQUEST_DELETE_PACKAGES") == 0) {
                    List listSingletonList11 = Collections.singletonList(new Intent("android.intent.action.DELETE", Uri.parse("package:" + c0854If2.a)));
                    zc1.R = c3038bD3;
                    zc1.S = c0854If2;
                    zc1.T = intent2;
                    zc1.X = 5;
                    objG = c3038bD3.k(listSingletonList11, zc1);
                    if (objG == xu) {
                        return xu;
                    }
                    c0854If3 = c0854If2;
                    intent3 = intent2;
                    c3038bD4 = c3038bD3;
                    intent2 = intent3;
                    c0854If2 = c0854If3;
                    c3038bD3 = c3038bD4;
                    enumC7050qC1 = (EnumC7050qC1) objG;
                }
                iOrdinal = enumC7050qC1.ordinal();
                if (iOrdinal == 0) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ka uninstall dialog khul gaya. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("staged")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str6, "staged");
                    return jSONObjectR6;
                }
                if (iOrdinal == 1) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ke uninstall dialog ka command bhej diya, par screen pe aaya ya nahi ye confirm nahi hua. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str6, "unverified");
                    return jSONObjectR7;
                }
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                List listSingletonList12 = Collections.singletonList(intent2);
                zc1.R = c0854If2;
                zc1.S = intent;
                zc1.T = intent;
                zc1.X = 6;
                objG = c3038bD3.k(listSingletonList12, zc1);
                if (objG == xu) {
                    return xu;
                }
                c0854If5 = c0854If2;
                if (AbstractC8389vC1.a[((EnumC7050qC1) objG).ordinal()] == 3) {
                    return AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If5.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e("Uninstall screen nahi khul payi. User Settings > Apps > '", c0854If5.b, "' > Uninstall se hata sakte hain."), false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str6, "blocked_by_os");
                return jSONObjectR8;
            case 4:
                c0854If4 = (C0854If) zc1.R;
                Gg3.i(objG);
                str6 = "_reason";
                str5 = "message";
                str4 = "'";
                jSONObjectR5 = AbstractC0094Ax.r("success", str5, AbstractC1258Mc0.j(str4, c0854If4.b, "' phone ka system app hai - ise uninstall nahi kiya ja sakta, sirf band (Disable) ho sakta hai.", ((EnumC7050qC1) objG) != enumC7050qC1 ? " Uski App info screen khol di hai; user chahe to wahan Disable dabaye." : ""), false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR5.put(str6, "blocked_by_os");
                }
                return jSONObjectR5;
            case 5:
                intent3 = zc1.T;
                c0854If3 = (C0854If) zc1.S;
                c3038bD4 = (C3038bD1) zc1.R;
                Gg3.i(objG);
                str6 = "_reason";
                str5 = "message";
                str7 = "'";
                intent = null;
                intent2 = intent3;
                c0854If2 = c0854If3;
                c3038bD3 = c3038bD4;
                enumC7050qC1 = (EnumC7050qC1) objG;
                iOrdinal = enumC7050qC1.ordinal();
                if (iOrdinal == 0) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ka uninstall dialog khul gaya. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("staged")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str6, "staged");
                    return jSONObjectR6;
                }
                if (iOrdinal == 1) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If2.b, "' ke uninstall dialog ka command bhej diya, par screen pe aaya ya nahi ye confirm nahi hua. Wahan user OK/Uninstall dabayega tabhi hatega - abhi tak HATA NAHI hai, isliye 'hat gaya' mat bolna."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str6, "unverified");
                    return jSONObjectR7;
                }
                if (iOrdinal != 2) {
                    throw new C6288nN();
                }
                List listSingletonList13 = Collections.singletonList(intent2);
                zc1.R = c0854If2;
                zc1.S = intent;
                zc1.T = intent;
                zc1.X = 6;
                objG = c3038bD3.k(listSingletonList13, zc1);
                if (objG == xu) {
                    return xu;
                }
                c0854If5 = c0854If2;
                if (AbstractC8389vC1.a[((EnumC7050qC1) objG).ordinal()] == 3) {
                    return AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If5.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e("Uninstall screen nahi khul payi. User Settings > Apps > '", c0854If5.b, "' > Uninstall se hata sakte hain."), false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str6, "blocked_by_os");
                return jSONObjectR8;
            case 6:
                c0854If5 = (C0854If) zc1.R;
                Gg3.i(objG);
                str6 = "_reason";
                str5 = "message";
                str7 = "'";
                if (AbstractC8389vC1.a[((EnumC7050qC1) objG).ordinal()] == 3) {
                    return AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e(str7, c0854If5.b, "' ki App info screen khol di - wahan 'Uninstall' dabao, phir OK. Abhi tak kuch HATA NAHI hai."), true);
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", str5, AbstractC6079mb1.e("Uninstall screen nahi khul payi. User Settings > Apps > '", c0854If5.b, "' > Uninstall se hata sakte hain."), false);
                if (AbstractC8011tn2.o("blocked_by_os")) {
                    return jSONObjectR8;
                }
                jSONObjectR8.put(str6, "blocked_by_os");
                return jSONObjectR8;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
