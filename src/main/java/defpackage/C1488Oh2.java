package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Oh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1488Oh2 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("instagram", "facebook");
    public final C3208br2 c = new C3208br2(new C4956iO1(this, 17));

    public C1488Oh2(Context context) {
        this.a = context;
    }

    public static AccessibilityNodeInfo d(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object nu1;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        Object next;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            if (rootInActiveWindow == null || (listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId(str)) == null) {
                nu1 = null;
            } else {
                Iterator<T> it = listFindAccessibilityNodeInfosByViewId.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!mayaAccessibilityService.y((AccessibilityNodeInfo) next));
                nu1 = (AccessibilityNodeInfo) next;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (AccessibilityNodeInfo) (nu1 instanceof NU1 ? null : nu1);
    }

    public static void t(String str, String str2, V03 v03) {
        String strI;
        String str3;
        StringBuilder sb;
        String str4;
        if (!(v03 instanceof C4504gh2)) {
            if (v03 instanceof C4772hh2) {
                C4772hh2 c4772hh2 = (C4772hh2) v03;
                String str5 = c4772hh2.e;
                str3 = str5 != null ? str5 : "said";
                sb = new StringBuilder("reels=");
                str4 = c4772hh2.d;
            } else if (v03 instanceof C4236fh2) {
                strI = "ask";
            } else {
                if (!(v03 instanceof C5039ih2)) {
                    throw new C6288nN();
                }
                strI = "route";
            }
            File file = AbstractC3806e6.a;
            AbstractC0094Ax.z(AbstractC0094Ax.n("SOCIAL plan tool=", str, " action=\"", AbstractC5868ln2.p0(24, str2), "\" "), strI, " infer=true");
        }
        C4504gh2 c4504gh2 = (C4504gh2) v03;
        String str6 = c4504gh2.h;
        str3 = str6 != null ? str6 : "said";
        sb = new StringBuilder("do=");
        str4 = c4504gh2.d;
        strI = AbstractC1329Mu.i(str4, " from=", str3, sb);
        File file2 = AbstractC3806e6.a;
        AbstractC0094Ax.z(AbstractC0094Ax.n("SOCIAL plan tool=", str, " action=\"", AbstractC5868ln2.p0(24, str2), "\" "), strI, " infer=true");
    }

    public static AccessibilityNodeInfo u(MayaAccessibilityService mayaAccessibilityService, String str) {
        Object nu1;
        int iF = mayaAccessibilityService.K().f() / 2;
        Object next = null;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            nu1 = rootInActiveWindow != null ? rootInActiveWindow.findAccessibilityNodeInfosByViewId(str) : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        List list = (List) nu1;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                C9632zr c9632zrE = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                int iAbs = c9632zrE != null ? Math.abs(((c9632zrE.b + c9632zrE.d) / 2) - iF) : Integer.MAX_VALUE;
                do {
                    Object next2 = it.next();
                    C9632zr c9632zrE2 = MayaAccessibilityService.e((AccessibilityNodeInfo) next2);
                    int iAbs2 = c9632zrE2 != null ? Math.abs(((c9632zrE2.b + c9632zrE2.d) / 2) - iF) : Integer.MAX_VALUE;
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
        }
        return (AccessibilityNodeInfo) next;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:176:0x042e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0451  */
    /* JADX WARN: Code duplicated, block: B:185:0x047c A[LOOP:3: B:183:0x0476->B:185:0x047c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:188:0x0495  */
    /* JADX WARN: Code duplicated, block: B:189:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:190:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:242:0x019b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0183 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0463 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x044b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0178  */
    /* JADX WARN: Code duplicated, block: B:56:0x0189  */
    /* JADX WARN: Code duplicated, block: B:62:0x01b4 A[LOOP:1: B:60:0x01ae->B:62:0x01b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x01db  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x020c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0212  */
    /* JADX WARN: Code duplicated, block: B:76:0x0224  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        V03 c5039ih2;
        JSONObject jSONObjectR;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        List listC;
        V03 c4236fh2;
        String str2;
        JSONObject jSONObjectJ;
        if (!AbstractC2894ag3.b(str, "instagram")) {
            if (!AbstractC2894ag3.b(str, "facebook")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            }
            String strOptString = jSONObject.optString("action");
            Map map = C5306jh2.a;
            String strT0 = AbstractC5868ln2.t0(C5306jh2.e.g(AbstractC5868ln2.s0(strOptString).toString().toLowerCase(Locale.ROOT), "_"), '_');
            Map map2 = C5306jh2.c;
            Set set = C5306jh2.j;
            String str3 = (String) map2.get(strT0);
            if (str3 != null) {
                c5039ih2 = new C4504gh2(14, str3, null, null, null, set.contains(strT0) ? null : AbstractC1329Mu.h("alias:", strT0));
            } else if (strT0.length() == 0) {
                c5039ih2 = new C4236fh2("action batao: open_reels, next ya like.");
            } else if (C5306jh2.e(strT0)) {
                c5039ih2 = new C5039ih2("Ye (unlike / delete / remove) facebook tool ka kaam nahi - iska like ulta kaam karta hai, use mat chalana. User ne yahi maanga ho to read_screen_elements se screen padho aur tap_element se wahi button dabao jo user ne kaha.");
            } else if (C5306jh2.d.contains(strT0) || AbstractC5868ln2.x(strT0, "messag", false) || AbstractC5868ln2.x(strT0, "messenger", false)) {
                c5039ih2 = new C5039ih2("Facebook ke messages Messenger app me hote hain, aur unka alag tool nahi hai: open_app_by_name(name='Messenger'), phir read_screen_elements se screen padho aur tap_element / type_text se chat kholo aur likho. WhatsApp ka koi tool yahan mat lagao.");
            } else if (!C5306jh2.b(strT0)) {
                switch (strT0) {
                    case "launch":
                    case "open_app":
                    case "open":
                    case "start":
                        c5039ih2 = new C5039ih2("Facebook kholne ke liye open_app_by_name(name='Facebook'); ye tool app ke andar reels/next/like ke liye hai.");
                        break;
                    default:
                        List listI = AbstractC6820pM.i(new C5911ly1("reel", "open_reels"), new C5911ly1("next", "next"));
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listI) {
                            if (AbstractC5868ln2.x(strT0, (String) ((C5911ly1) obj).O, false)) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add((String) ((C5911ly1) it2.next()).P);
                        }
                        List listC2 = AbstractC6552oM.C(arrayList4);
                        if (listC2.size() == 1) {
                            c5039ih2 = new C4504gh2(14, (String) AbstractC6552oM.g0(listC2), null, null, null, "contains:".concat(strT0));
                        } else {
                            c5039ih2 = new C4236fh2("action batao: open_reels, next ya like.");
                        }
                        break;
                }
            } else {
                c5039ih2 = new C5039ih2("Ye tool likes/followers/views/insights PADHTA nahi - like mat chalana. Facebook me wo screen kholo (read_screen_elements -> tap_element), phir read_screen_elements se number padh ke batao.");
            }
            t("facebook", strOptString, c5039ih2);
            if (c5039ih2 instanceof C4236fh2) {
                jSONObjectR = AbstractC7896tN0.j("success", false);
                jSONObjectR.put("message", ((C4236fh2) c5039ih2).d);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
            } else if (c5039ih2 instanceof C5039ih2) {
                jSONObjectR = AbstractC7896tN0.j("success", false);
                jSONObjectR.put("message", ((C5039ih2) c5039ih2).d);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
            } else {
                if (!(c5039ih2 instanceof C4772hh2)) {
                    if (!(c5039ih2 instanceof C4504gh2)) {
                        throw new C6288nN();
                    }
                    String str4 = ((C4504gh2) c5039ih2).d;
                    int iHashCode = str4.hashCode();
                    if (iHashCode != 3321751) {
                        if (iHashCode != 3377907) {
                            if (iHashCode == 689902436 && str4.equals("open_reels")) {
                                return g(interfaceC4174fU);
                            }
                        } else if (str4.equals("next")) {
                            return f(interfaceC4174fU);
                        }
                    } else if (str4.equals("like")) {
                        return e(interfaceC4174fU);
                    }
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "action batao: open_reels, next ya like.", false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "needs_input");
                    return jSONObjectR2;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "action batao: open_reels, next ya like.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
            }
            return jSONObjectR;
        }
        String strOptString2 = jSONObject.optString("action");
        Map map3 = C5306jh2.a;
        String strOptString3 = jSONObject.optString("username");
        String strOptString4 = jSONObject.optString("query");
        String strOptString5 = jSONObject.optString("text");
        String strT1 = AbstractC5868ln2.t0(C5306jh2.e.g(AbstractC5868ln2.s0(strOptString2).toString().toLowerCase(Locale.ROOT), "_"), '_');
        String string = AbstractC5868ln2.s0(strOptString3).toString();
        String string2 = AbstractC5868ln2.s0(strOptString4).toString();
        String string3 = AbstractC5868ln2.s0(strOptString5).toString();
        Map map4 = C5306jh2.a;
        Set set2 = C5306jh2.h;
        String str5 = (String) map4.get(strT1);
        if (str5 == null) {
            String str6 = (String) C5306jh2.b.get(strT1);
            if (str6 != null) {
                c4236fh2 = new C4772hh2(str6, AbstractC1329Mu.h("alias:", strT1));
            } else if (strT1.length() != 0) {
                if (C5306jh2.e(strT1)) {
                    c4236fh2 = new C5039ih2("Ye (unfollow / unlike / delete / remove) is tool ka kaam nahi - iske follow/like/message/comment ulta kaam karte hain, inhe mat chalana. User ne yahi maanga ho to us cheez ki screen kholo (profile: action open_profile), phir read_screen_elements se padho aur tap_element se wahi button dabao jo user ne kaha.");
                } else if (!C5306jh2.b(strT1)) {
                    switch (strT1.hashCode()) {
                        case -1109843021:
                            if (!strT1.equals("launch")) {
                                arrayList = new ArrayList();
                                for (Object obj2 : C5306jh2.i) {
                                    if (AbstractC5868ln2.x(strT1, (String) ((C5911ly1) obj2).O, false)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((String) ((C5911ly1) it.next()).P);
                                }
                                listC = AbstractC6552oM.C(arrayList2);
                                if (listC.size() == 1) {
                                    str2 = (String) AbstractC6552oM.g0(listC);
                                    if (AbstractC2894ag3.b(str2, "reels")) {
                                        c4236fh2 = new C4772hh2("open", "contains:".concat(strT1));
                                    } else {
                                        c4236fh2 = C5306jh2.f(str2, string, string2, string3, "contains:".concat(strT1));
                                    }
                                } else {
                                    c4236fh2 = new C4236fh2("action batao: open_profile, search_user, follow, message, like ya comment.");
                                }
                            } else if (string.length() > 0) {
                                c4236fh2 = new C4504gh2("open_profile", string, string2, string3, "open+username");
                            } else if (string2.length() > 0) {
                                c4236fh2 = new C4504gh2("search_user", string, string2, string3, "open+query");
                            } else {
                                c4236fh2 = new C5039ih2("Instagram kholne ke liye open_app_by_name(name='Instagram'); ye tool app ke andar ke kaam ke liye hai.");
                            }
                            break;
                        case -504325460:
                            if (!strT1.equals("open_app")) {
                                arrayList = new ArrayList();
                                while (r10.hasNext()) {
                                    if (AbstractC5868ln2.x(strT1, (String) ((C5911ly1) obj2).O, false)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((String) ((C5911ly1) it.next()).P);
                                }
                                listC = AbstractC6552oM.C(arrayList2);
                                if (listC.size() == 1) {
                                    str2 = (String) AbstractC6552oM.g0(listC);
                                    if (AbstractC2894ag3.b(str2, "reels")) {
                                        c4236fh2 = new C4772hh2("open", "contains:".concat(strT1));
                                    } else {
                                        c4236fh2 = C5306jh2.f(str2, string, string2, string3, "contains:".concat(strT1));
                                    }
                                } else {
                                    c4236fh2 = new C4236fh2("action batao: open_profile, search_user, follow, message, like ya comment.");
                                }
                            } else if (string.length() > 0) {
                                c4236fh2 = new C4504gh2("open_profile", string, string2, string3, "open+username");
                            } else if (string2.length() > 0) {
                                c4236fh2 = new C4504gh2("search_user", string, string2, string3, "open+query");
                            } else {
                                c4236fh2 = new C5039ih2("Instagram kholne ke liye open_app_by_name(name='Instagram'); ye tool app ke andar ke kaam ke liye hai.");
                            }
                            break;
                        case 3417674:
                            if (!strT1.equals("open")) {
                                arrayList = new ArrayList();
                                while (r10.hasNext()) {
                                    if (AbstractC5868ln2.x(strT1, (String) ((C5911ly1) obj2).O, false)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((String) ((C5911ly1) it.next()).P);
                                }
                                listC = AbstractC6552oM.C(arrayList2);
                                if (listC.size() == 1) {
                                    str2 = (String) AbstractC6552oM.g0(listC);
                                    if (AbstractC2894ag3.b(str2, "reels")) {
                                        c4236fh2 = new C4772hh2("open", "contains:".concat(strT1));
                                    } else {
                                        c4236fh2 = C5306jh2.f(str2, string, string2, string3, "contains:".concat(strT1));
                                    }
                                } else {
                                    c4236fh2 = new C4236fh2("action batao: open_profile, search_user, follow, message, like ya comment.");
                                }
                            } else if (string.length() > 0) {
                                c4236fh2 = new C4504gh2("open_profile", string, string2, string3, "open+username");
                            } else if (string2.length() > 0) {
                                c4236fh2 = new C4504gh2("search_user", string, string2, string3, "open+query");
                            } else {
                                c4236fh2 = new C5039ih2("Instagram kholne ke liye open_app_by_name(name='Instagram'); ye tool app ke andar ke kaam ke liye hai.");
                            }
                            break;
                        case 109757538:
                            if (!strT1.equals("start")) {
                                arrayList = new ArrayList();
                                while (r10.hasNext()) {
                                    if (AbstractC5868ln2.x(strT1, (String) ((C5911ly1) obj2).O, false)) {
                                        arrayList.add(obj2);
                                    }
                                }
                                arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                                it = arrayList.iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((String) ((C5911ly1) it.next()).P);
                                }
                                listC = AbstractC6552oM.C(arrayList2);
                                if (listC.size() == 1) {
                                    str2 = (String) AbstractC6552oM.g0(listC);
                                    if (AbstractC2894ag3.b(str2, "reels")) {
                                        c4236fh2 = new C4772hh2("open", "contains:".concat(strT1));
                                    } else {
                                        c4236fh2 = C5306jh2.f(str2, string, string2, string3, "contains:".concat(strT1));
                                    }
                                } else {
                                    c4236fh2 = new C4236fh2("action batao: open_profile, search_user, follow, message, like ya comment.");
                                }
                            } else if (string.length() > 0) {
                                c4236fh2 = new C4504gh2("open_profile", string, string2, string3, "open+username");
                            } else if (string2.length() > 0) {
                                c4236fh2 = new C4504gh2("search_user", string, string2, string3, "open+query");
                            } else {
                                c4236fh2 = new C5039ih2("Instagram kholne ke liye open_app_by_name(name='Instagram'); ye tool app ke andar ke kaam ke liye hai.");
                            }
                            break;
                        default:
                            arrayList = new ArrayList();
                            while (r10.hasNext()) {
                                if (AbstractC5868ln2.x(strT1, (String) ((C5911ly1) obj2).O, false)) {
                                    arrayList.add(obj2);
                                }
                            }
                            arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                            it = arrayList.iterator();
                            while (it.hasNext()) {
                                arrayList2.add((String) ((C5911ly1) it.next()).P);
                            }
                            listC = AbstractC6552oM.C(arrayList2);
                            if (listC.size() == 1) {
                                str2 = (String) AbstractC6552oM.g0(listC);
                                if (AbstractC2894ag3.b(str2, "reels")) {
                                    c4236fh2 = new C4772hh2("open", "contains:".concat(strT1));
                                } else {
                                    c4236fh2 = C5306jh2.f(str2, string, string2, string3, "contains:".concat(strT1));
                                }
                            } else {
                                c4236fh2 = new C4236fh2("action batao: open_profile, search_user, follow, message, like ya comment.");
                            }
                            break;
                    }
                } else {
                    c4236fh2 = new C5039ih2("Ye tool followers/likes/views/messages PADHTA nahi - follow/like/message/comment mat chalana, wo kisi aur tak pahunchte hain. Kisi aur ki profile ke number: action open_profile (username), phir read_screen_elements se padho. User ka apna account: Instagram me neeche Profile tab kholo, phir read_screen_elements se padh ke batao. Inbox: Instagram me DM icon kholo aur screen padho.");
                }
            } else if (string.length() > 0 && string3.length() > 0) {
                c4236fh2 = new C4504gh2("message", string, string2, string3, "username+text");
            } else if (string.length() > 0) {
                c4236fh2 = new C4504gh2("open_profile", string, string2, string3, "username");
            } else if (string2.length() <= 0 || string3.length() != 0) {
                c4236fh2 = string3.length() > 0 ? new C4236fh2("Ye text kis liye hai - kisi ki post pe comment (action=comment) ya kisi ko message (action=message, username ke saath)? User se poochho.") : new C4236fh2("action batao: open_profile, search_user, follow, message, like ya comment.");
            } else {
                c4236fh2 = new C4504gh2("search_user", string, string2, string3, "query");
            }
        } else {
            c4236fh2 = C5306jh2.f(str5, string, string2, string3, set2.contains(strT1) ? null : AbstractC1329Mu.h("alias:", strT1));
        }
        t("instagram", strOptString2, c4236fh2);
        if (c4236fh2 instanceof C4236fh2) {
            jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", ((C4236fh2) c4236fh2).d);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectJ.put("_reason", "needs_input");
            }
        } else {
            if (!(c4236fh2 instanceof C5039ih2)) {
                if (c4236fh2 instanceof C4772hh2) {
                    return h(((C4772hh2) c4236fh2).d, jSONObject.optString("text"), interfaceC4174fU);
                }
                if (!(c4236fh2 instanceof C4504gh2)) {
                    throw new C6288nN();
                }
                C4504gh2 c4504gh2 = (C4504gh2) c4236fh2;
                String str7 = c4504gh2.d;
                int iHashCode2 = str7.hashCode();
                String str8 = c4504gh2.g;
                String str9 = c4504gh2.e;
                switch (iHashCode2) {
                    case -1268958287:
                        if (str7.equals("follow")) {
                            return AbstractC8011tn2.o(str9) ^ true ? q(str9, new C5724lG(this, null, 8), interfaceC4174fU) : j(interfaceC4174fU);
                        }
                        break;
                    case -539195390:
                        if (str7.equals("search_user")) {
                            return n(c4504gh2.f, interfaceC4174fU);
                        }
                        break;
                    case 3321751:
                        if (str7.equals("like")) {
                            return k(interfaceC4174fU);
                        }
                        break;
                    case 177499316:
                        if (str7.equals("open_profile")) {
                            return m(str9, interfaceC4174fU);
                        }
                        break;
                    case 950398559:
                        if (str7.equals("comment")) {
                            return i(str8, interfaceC4174fU);
                        }
                        break;
                    case 954925063:
                        if (str7.equals("message")) {
                            return ((AbstractC8011tn2.o(str9) ^ true) && (AbstractC8011tn2.o(str8) ^ true)) ? q(str9, new C4883i7(this, c4236fh2, null, 9), interfaceC4174fU) : l(str8, interfaceC4174fU);
                        }
                        break;
                }
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "action batao: open_profile, search_user, follow, message, like ya comment.", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "needs_input");
                return jSONObjectR3;
            }
            jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", ((C5039ih2) c4236fh2).d);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectJ.put("_reason", "not_found");
            }
        }
        return jSONObjectJ;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("instagram"), C7854tC2.a("facebook"));
    }

    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: zr
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: zr
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v8 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r15v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r15v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: com.getmaya.android.automation.MayaAccessibilityService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v1 ??, new type: com.getmaya.android.automation.MayaAccessibilityService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v2 ??, new type: com.getmaya.android.automation.MayaAccessibilityService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v4 ??, new type: com.getmaya.android.automation.MayaAccessibilityService
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r5v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v11 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v3 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v4 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v5 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r7v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v6 ??, new type: int
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public final java.lang.Object e(defpackage.InterfaceC4174fU r19) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C1488Oh2.e(fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C9593zh2 c9593zh2;
        C8744wY0 c8744wY0;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C9593zh2) {
            c9593zh2 = (C9593zh2) interfaceC4174fU;
            int i = c9593zh2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9593zh2.T = i - Integer.MIN_VALUE;
            } else {
                c9593zh2 = new C9593zh2(this, interfaceC4174fU);
            }
        } else {
            c9593zh2 = new C9593zh2(this, interfaceC4174fU);
        }
        Object objS = c9593zh2.R;
        Object obj = XU.O;
        int i2 = c9593zh2.T;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objS);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objS);
            }
            c8744wY0 = (C8744wY0) objS;
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("FB next move=".concat(AbstractC7896tN0.o(c8744wY0.a)));
            if (c8744wY0.a == 1) {
                return AbstractC0094Ax.r("success", "message", "Agla dikha diya.", true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Aage nahi badha - feed ka end ya screen atki hui hai.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "nothing_to_do");
            return jSONObjectR;
        }
        Gg3.i(objS);
        c9593zh2.T = 1;
        objS = s("com.facebook.katana", "Facebook", "feed", C0653Gg2.T, c9593zh2);
        if (objS == obj) {
            return obj;
        }
        C8789wh2 c8789wh2 = (C8789wh2) objS;
        JSONObject jSONObject = c8789wh2.c;
        if (jSONObject != null) {
            return jSONObject;
        }
        c9593zh2.T = 2;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        objS = c8789wh2.a.O(true, false, null, c9593zh2);
        if (objS == obj) {
            return obj;
        }
        c8744wY0 = (C8744wY0) objS;
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("FB next move=".concat(AbstractC7896tN0.o(c8744wY0.a)));
        if (c8744wY0.a == 1) {
            return AbstractC0094Ax.r("success", "message", "Agla dikha diya.", true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Aage nahi badha - feed ka end ya screen atki hui hai.", false);
        if (AbstractC8011tn2.o("nothing_to_do")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "nothing_to_do");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0033Ah2 c0033Ah2;
        if (interfaceC4174fU instanceof C0033Ah2) {
            c0033Ah2 = (C0033Ah2) interfaceC4174fU;
            int i = c0033Ah2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0033Ah2.T = i - Integer.MIN_VALUE;
            } else {
                c0033Ah2 = new C0033Ah2(this, interfaceC4174fU);
            }
        } else {
            c0033Ah2 = new C0033Ah2(this, interfaceC4174fU);
        }
        Object objS = c0033Ah2.R;
        Object obj = XU.O;
        int i2 = c0033Ah2.T;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objS);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objS);
            }
            return AbstractC0094Ax.r("success", "message", "Facebook Reels khol diye.", true);
        }
        Gg3.i(objS);
        InterfaceC0139Bi0 interfaceC0139Bi0 = C0653Gg2.U;
        c0033Ah2.T = 1;
        objS = s("com.facebook.katana", "Facebook", "Reels tab", interfaceC0139Bi0, c0033Ah2);
        if (objS == obj) {
            return obj;
        }
        C8789wh2 c8789wh2 = (C8789wh2) objS;
        JSONObject jSONObject = c8789wh2.c;
        if (jSONObject != null) {
            return jSONObject;
        }
        c8789wh2.a.h((AccessibilityNodeInfo) c8789wh2.b);
        c0033Ah2.T = 2;
        if (R03.b(600L, c0033Ah2) == obj) {
            return obj;
        }
        return AbstractC0094Ax.r("success", "message", "Facebook Reels khol diye.", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, String str2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0137Bh2 c0137Bh2;
        if (interfaceC4174fU instanceof C0137Bh2) {
            c0137Bh2 = (C0137Bh2) interfaceC4174fU;
            int i = c0137Bh2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0137Bh2.T = i - Integer.MIN_VALUE;
            } else {
                c0137Bh2 = new C0137Bh2(this, interfaceC4174fU);
            }
        } else {
            c0137Bh2 = new C0137Bh2(this, interfaceC4174fU);
        }
        Object objB = c0137Bh2.R;
        XU xu = XU.O;
        int i2 = c0137Bh2.T;
        if (i2 == 0) {
            Gg3.i(objB);
            JSONObject jSONObjectPut = new JSONObject().put("action", str);
            if (!AbstractC8011tn2.o(str2)) {
                jSONObjectPut.put("text", str2);
            }
            CB0 cb0 = (CB0) this.c.getValue();
            c0137Bh2.T = 1;
            objB = cb0.b("instagram_reels", jSONObjectPut, c0137Bh2);
            if (objB == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objB);
        }
        JSONObject jSONObject = (JSONObject) objB;
        jSONObject.put("message", "(Reels ka kaam instagram_reels tool karta hai - wahi chalaya.) " + jSONObject.optString("message"));
        return objB;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x011d  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x015e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0162  */
    /* JADX WARN: Code duplicated, block: B:75:0x017b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x017c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0186  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:84:0x0197  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1  */
    public final Object i(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0241Ch2 c0241Ch2;
        String str2;
        Object objA;
        C1488Oh2 c1488Oh2;
        MayaAccessibilityService mayaAccessibilityService;
        String strConcat;
        AccessibilityNodeInfo accessibilityNodeInfoD;
        String str3;
        Object objR;
        String str4;
        MayaAccessibilityService mayaAccessibilityService2;
        JSONObject jSONObjectR;
        MayaAccessibilityService mayaAccessibilityService3;
        Object objR2;
        MayaAccessibilityService mayaAccessibilityService4;
        String str5;
        String str6;
        JSONObject jSONObjectR2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        JSONObject jSONObjectR3;
        Boolean bool;
        boolean z;
        JSONObject jSONObjectR4;
        int i = 0;
        if (interfaceC4174fU instanceof C0241Ch2) {
            c0241Ch2 = (C0241Ch2) interfaceC4174fU;
            int i2 = c0241Ch2.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0241Ch2.X = i2 - Integer.MIN_VALUE;
            } else {
                c0241Ch2 = new C0241Ch2(this, interfaceC4174fU);
            }
        } else {
            c0241Ch2 = new C0241Ch2(this, interfaceC4174fU);
        }
        Object objR3 = c0241Ch2.V;
        XU xu = XU.O;
        int i3 = c0241Ch2.X;
        if (i3 != 0) {
            if (i3 == 1) {
                String str7 = c0241Ch2.S;
                C1488Oh2 c1488Oh3 = c0241Ch2.R;
                Gg3.i(objR3);
                c1488Oh2 = c1488Oh3;
                objA = objR3;
                str2 = str7;
            } else if (i3 == 2) {
                strConcat = c0241Ch2.U;
                mayaAccessibilityService = c0241Ch2.T;
                str3 = c0241Ch2.S;
                c1488Oh2 = c0241Ch2.R;
                Gg3.i(objR3);
                accessibilityNodeInfoD = (AccessibilityNodeInfo) objR3;
                if (accessibilityNodeInfoD == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Comments khule par likhne ka box nahi mila.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                str2 = str3;
                AccessibilityNodeInfo accessibilityNodeInfo2 = accessibilityNodeInfoD;
                c0241Ch2.R = c1488Oh2;
                c0241Ch2.S = str2;
                c0241Ch2.T = mayaAccessibilityService;
                c0241Ch2.U = strConcat;
                c0241Ch2.X = 3;
                objR = mayaAccessibilityService.R(accessibilityNodeInfo2, str2, c0241Ch2);
                if (objR == xu) {
                    return xu;
                }
                str4 = str2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                objR3 = objR;
                if (!((Boolean) objR3).booleanValue()) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Comment box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                C0449Eh2 c0449Eh2 = new C0449Eh2(c1488Oh2, mayaAccessibilityService2, i);
                c0241Ch2.R = c1488Oh2;
                c0241Ch2.S = str4;
                c0241Ch2.T = mayaAccessibilityService2;
                c0241Ch2.U = strConcat;
                c0241Ch2.X = 4;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                objR2 = c1488Oh2.r(4000L, c0449Eh2, c0241Ch2);
                if (objR2 == xu) {
                    return xu;
                }
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str5 = strConcat;
                str6 = str4;
                objR3 = objR2;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR3;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Comment likh diya par Post ka button nahi mila - post NAHI hua.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR3.put("_reason", "not_found");
                    }
                    return jSONObjectR3;
                }
                mayaAccessibilityService4.h(accessibilityNodeInfo);
                C1591Ph1 c1591Ph1 = new C1591Ph1(c1488Oh2, mayaAccessibilityService4, str5, str6, 13);
                c0241Ch2.R = null;
                c0241Ch2.S = null;
                c0241Ch2.T = null;
                c0241Ch2.U = null;
                c0241Ch2.X = 5;
                objR3 = c1488Oh2.r(4000L, c1591Ph1, c0241Ch2);
                if (objR3 == xu) {
                    return xu;
                }
            } else if (i3 == 3) {
                strConcat = c0241Ch2.U;
                mayaAccessibilityService2 = c0241Ch2.T;
                str4 = c0241Ch2.S;
                C1488Oh2 c1488Oh4 = c0241Ch2.R;
                Gg3.i(objR3);
                c1488Oh2 = c1488Oh4;
                if (!((Boolean) objR3).booleanValue()) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Comment box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                C0449Eh2 c0449Eh3 = new C0449Eh2(c1488Oh2, mayaAccessibilityService2, i);
                c0241Ch2.R = c1488Oh2;
                c0241Ch2.S = str4;
                c0241Ch2.T = mayaAccessibilityService2;
                c0241Ch2.U = strConcat;
                c0241Ch2.X = 4;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                objR2 = c1488Oh2.r(4000L, c0449Eh3, c0241Ch2);
                if (objR2 == xu) {
                    return xu;
                }
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str5 = strConcat;
                str6 = str4;
                objR3 = objR2;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR3;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Comment likh diya par Post ka button nahi mila - post NAHI hua.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR3.put("_reason", "not_found");
                    }
                    return jSONObjectR3;
                }
                mayaAccessibilityService4.h(accessibilityNodeInfo);
                C1591Ph1 c1591Ph2 = new C1591Ph1(c1488Oh2, mayaAccessibilityService4, str5, str6, 13);
                c0241Ch2.R = null;
                c0241Ch2.S = null;
                c0241Ch2.T = null;
                c0241Ch2.U = null;
                c0241Ch2.X = 5;
                objR3 = c1488Oh2.r(4000L, c1591Ph2, c0241Ch2);
                if (objR3 == xu) {
                    return xu;
                }
            } else if (i3 == 4) {
                String str8 = c0241Ch2.U;
                mayaAccessibilityService4 = c0241Ch2.T;
                String str9 = c0241Ch2.S;
                c1488Oh2 = c0241Ch2.R;
                Gg3.i(objR3);
                str5 = str8;
                str6 = str9;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR3;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Comment likh diya par Post ka button nahi mila - post NAHI hua.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR3.put("_reason", "not_found");
                    }
                    return jSONObjectR3;
                }
                mayaAccessibilityService4.h(accessibilityNodeInfo);
                C1591Ph1 c1591Ph3 = new C1591Ph1(c1488Oh2, mayaAccessibilityService4, str5, str6, 13);
                c0241Ch2.R = null;
                c0241Ch2.S = null;
                c0241Ch2.T = null;
                c0241Ch2.U = null;
                c0241Ch2.X = 5;
                objR3 = c1488Oh2.r(4000L, c1591Ph3, c0241Ch2);
                if (objR3 == xu) {
                    return xu;
                }
            } else {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objR3);
            }
            bool = (Boolean) objR3;
            File file = AbstractC3806e6.a;
            if (bool != null) {
                z = true;
            } else {
                z = false;
            }
            AbstractC6079mb1.k("IG comment posted=", z);
            if (bool != null) {
                return AbstractC0094Ax.r("success", "message", "Comment post kar diya.", true);
            }
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Post dabaya par comment box khaali nahi hua - confirm nahi. Dekh lo.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "error");
            return jSONObjectR4;
        }
        Gg3.i(objR3);
        if (AbstractC8011tn2.o(str)) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Comment me kya likhna hai?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR5.put("_reason", "needs_input");
            }
            return jSONObjectR5;
        }
        c0241Ch2.R = this;
        str2 = str;
        c0241Ch2.S = str2;
        c0241Ch2.X = 1;
        objA = C3775e.a.a(2500L, c0241Ch2);
        if (objA == xu) {
            return xu;
        }
        c1488Oh2 = this;
        mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR6.put("_reason", "needs_permission");
            }
            return jSONObjectR6;
        }
        strConcat = "com.instagram.android:id/".concat("layout_comment_thread_edittext_multiline");
        c1488Oh2.getClass();
        accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat);
        if (accessibilityNodeInfoD == null) {
            AccessibilityNodeInfo accessibilityNodeInfoU = u(mayaAccessibilityService, "com.instagram.android:id/".concat("row_feed_button_comment"));
            if (accessibilityNodeInfoU == null) {
                JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Screen pe kisi post ka Comment button nahi hai (reel ho to instagram_reels).", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR7.put("_reason", "nothing_to_do");
                }
                return jSONObjectR7;
            }
            mayaAccessibilityService.h(accessibilityNodeInfoU);
            C0345Dh2 c0345Dh2 = new C0345Dh2(c1488Oh2, mayaAccessibilityService, strConcat, i);
            c0241Ch2.R = c1488Oh2;
            c0241Ch2.S = str2;
            c0241Ch2.T = mayaAccessibilityService;
            c0241Ch2.U = strConcat;
            c0241Ch2.X = 2;
            str3 = str2;
            objR3 = c1488Oh2.r(7000L, c0345Dh2, c0241Ch2);
            if (objR3 == xu) {
                return xu;
            }
            accessibilityNodeInfoD = (AccessibilityNodeInfo) objR3;
            if (accessibilityNodeInfoD == null) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Comments khule par likhne ka box nahi mila.", false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            }
            str2 = str3;
        }
        AccessibilityNodeInfo accessibilityNodeInfo3 = accessibilityNodeInfoD;
        c0241Ch2.R = c1488Oh2;
        c0241Ch2.S = str2;
        c0241Ch2.T = mayaAccessibilityService;
        c0241Ch2.U = strConcat;
        c0241Ch2.X = 3;
        objR = mayaAccessibilityService.R(accessibilityNodeInfo3, str2, c0241Ch2);
        if (objR == xu) {
            return xu;
        }
        str4 = str2;
        mayaAccessibilityService2 = mayaAccessibilityService;
        objR3 = objR;
        if (!((Boolean) objR3).booleanValue()) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Comment box me likh nahi paayi.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        C0449Eh2 c0449Eh4 = new C0449Eh2(c1488Oh2, mayaAccessibilityService2, i);
        c0241Ch2.R = c1488Oh2;
        c0241Ch2.S = str4;
        c0241Ch2.T = mayaAccessibilityService2;
        c0241Ch2.U = strConcat;
        c0241Ch2.X = 4;
        mayaAccessibilityService3 = mayaAccessibilityService2;
        objR2 = c1488Oh2.r(4000L, c0449Eh4, c0241Ch2);
        if (objR2 == xu) {
            return xu;
        }
        mayaAccessibilityService4 = mayaAccessibilityService3;
        str5 = strConcat;
        str6 = str4;
        objR3 = objR2;
        accessibilityNodeInfo = (AccessibilityNodeInfo) objR3;
        if (accessibilityNodeInfo == null) {
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Comment likh diya par Post ka button nahi mila - post NAHI hua.", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR3.put("_reason", "not_found");
            }
            return jSONObjectR3;
        }
        mayaAccessibilityService4.h(accessibilityNodeInfo);
        C1591Ph1 c1591Ph4 = new C1591Ph1(c1488Oh2, mayaAccessibilityService4, str5, str6, 13);
        c0241Ch2.R = null;
        c0241Ch2.S = null;
        c0241Ch2.T = null;
        c0241Ch2.U = null;
        c0241Ch2.X = 5;
        objR3 = c1488Oh2.r(4000L, c1591Ph4, c0241Ch2);
        if (objR3 == xu) {
            return xu;
        }
        bool = (Boolean) objR3;
        File file2 = AbstractC3806e6.a;
        if (bool != null) {
            z = true;
        } else {
            z = false;
        }
        AbstractC6079mb1.k("IG comment posted=", z);
        if (bool != null) {
            return AbstractC0094Ax.r("success", "message", "Comment post kar diya.", true);
        }
        jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Post dabaya par comment box khaali nahi hua - confirm nahi. Dekh lo.", false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR4;
        }
        jSONObjectR4.put("_reason", "error");
        return jSONObjectR4;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x0117  */
    /* JADX WARN: Code duplicated, block: B:72:0x0119  */
    /* JADX WARN: Code duplicated, block: B:74:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0125  */
    /* JADX WARN: Code duplicated, block: B:78:0x0134  */
    /* JADX WARN: Code duplicated, block: B:79:0x0138  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code duplicated, block: B:80:0x013f  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    public final Object j(InterfaceC4174fU interfaceC4174fU) {
        C0553Fh2 c0553Fh2;
        C1488Oh2 c1488Oh2;
        DB0 db0;
        DB0 db1;
        int i;
        JSONObject jSONObjectR;
        String strName;
        int i2 = 1;
        if (interfaceC4174fU instanceof C0553Fh2) {
            c0553Fh2 = (C0553Fh2) interfaceC4174fU;
            int i3 = c0553Fh2.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0553Fh2.U = i3 - Integer.MIN_VALUE;
            } else {
                c0553Fh2 = new C0553Fh2(this, interfaceC4174fU);
            }
        } else {
            c0553Fh2 = new C0553Fh2(this, interfaceC4174fU);
        }
        Object objA = c0553Fh2.S;
        XU xu = XU.O;
        int i4 = c0553Fh2.U;
        String lowerCase = null;
        if (i4 != 0) {
            if (i4 == 1) {
                c1488Oh2 = c0553Fh2.R;
                Gg3.i(objA);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
            db1 = (DB0) objA;
            File file = AbstractC3806e6.a;
            if (db1 != null && (strName = db1.name()) != null) {
                lowerCase = strName.toLowerCase(Locale.ROOT);
            }
            PU1.f("IG follow result=", lowerCase);
            if (db1 == null) {
                i = -1;
            } else {
                i = AbstractC9057xh2.a[db1.ordinal()];
            }
            if (i != 1) {
                return AbstractC0094Ax.r("success", "message", "Follow kar diya.", true);
            }
            if (i != 2) {
                return AbstractC0094Ax.r("success", "message", "Private account hai - follow request bhej di.", true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Follow dabaya par screen pe 'Following' nahi aaya - dekh lo.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "error");
            return jSONObjectR;
        }
        Gg3.i(objA);
        c0553Fh2.R = this;
        c0553Fh2.U = 1;
        objA = C3775e.a.a(2500L, c0553Fh2);
        if (objA == xu) {
            return xu;
        }
        c1488Oh2 = this;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR2.put("_reason", "needs_permission");
            }
            return jSONObjectR2;
        }
        String strConcat = "com.instagram.android:id/".concat("profile_header_follow_button");
        c1488Oh2.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat);
        if (accessibilityNodeInfoD == null) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Screen pe kisi profile ka Follow button nahi hai - pehle profile kholo.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR3.put("_reason", "nothing_to_do");
            }
            return jSONObjectR3;
        }
        CharSequence text = accessibilityNodeInfoD.getText();
        String string = text != null ? text.toString() : null;
        if (string == null) {
            string = "";
        }
        switch (AbstractC5868ln2.s0(string).toString().toLowerCase(Locale.ROOT)) {
            case "follow":
                db0 = DB0.O;
                break;
            case "requested":
                db0 = DB0.Q;
                break;
            case "following":
                db0 = DB0.P;
                break;
            case "follow back":
                db0 = DB0.O;
                break;
            default:
                db0 = DB0.R;
                break;
        }
        int iOrdinal = db0.ordinal();
        if (iOrdinal == 1) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Ise pehle se follow kar rahe ho.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR4.put("_reason", "nothing_to_do");
            }
            return jSONObjectR4;
        }
        if (iOrdinal == 2) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Follow request pehle se bheji hui hai.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR5.put("_reason", "nothing_to_do");
            }
            return jSONObjectR5;
        }
        mayaAccessibilityService.h(accessibilityNodeInfoD);
        C0449Eh2 c0449Eh2 = new C0449Eh2(c1488Oh2, mayaAccessibilityService, i2);
        c0553Fh2.R = null;
        c0553Fh2.U = 2;
        objA = c1488Oh2.r(4000L, c0449Eh2, c0553Fh2);
        if (objA == xu) {
            return xu;
        }
        db1 = (DB0) objA;
        File file2 = AbstractC3806e6.a;
        if (db1 != null) {
            lowerCase = strName.toLowerCase(Locale.ROOT);
        }
        PU1.f("IG follow result=", lowerCase);
        if (db1 == null) {
            i = -1;
        } else {
            i = AbstractC9057xh2.a[db1.ordinal()];
        }
        if (i != 1) {
            return AbstractC0094Ax.r("success", "message", "Follow kar diya.", true);
        }
        if (i != 2) {
            return AbstractC0094Ax.r("success", "message", "Private account hai - follow request bhej di.", true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Follow dabaya par screen pe 'Following' nahi aaya - dekh lo.", false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "error");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0139  */
    /* JADX WARN: Code duplicated, block: B:71:0x0140  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object k(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0657Gh2 c0657Gh2;
        C1488Oh2 c1488Oh2;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C0657Gh2) {
            c0657Gh2 = (C0657Gh2) interfaceC4174fU;
            int i = c0657Gh2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0657Gh2.U = i - Integer.MIN_VALUE;
            } else {
                c0657Gh2 = new C0657Gh2(this, interfaceC4174fU);
            }
        } else {
            c0657Gh2 = new C0657Gh2(this, interfaceC4174fU);
        }
        Object objA = c0657Gh2.S;
        XU xu = XU.O;
        int i2 = c0657Gh2.U;
        if (i2 != 0) {
            if (i2 == 1) {
                c1488Oh2 = c0657Gh2.R;
                Gg3.i(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objA);
            }
            bool2 = (Boolean) objA;
            File file = AbstractC3806e6.a;
            bool3 = Boolean.TRUE;
            AbstractC3806e6.c("IG like done=" + AbstractC2894ag3.b(bool2, bool3));
            if (AbstractC2894ag3.b(bool2, bool3)) {
                return AbstractC0094Ax.r("success", "message", "Post like kar diya.", true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Like daba diya, par 'Liked' confirm nahi hua - dekh lo.", true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unverified");
            return jSONObjectR;
        }
        Gg3.i(objA);
        c0657Gh2.R = this;
        c0657Gh2.U = 1;
        objA = C3775e.a.a(2500L, c0657Gh2);
        if (objA == xu) {
            return xu;
        }
        c1488Oh2 = this;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR2.put("_reason", "needs_permission");
            }
            return jSONObjectR2;
        }
        String strConcat = "com.instagram.android:id/".concat("row_feed_button_like");
        c1488Oh2.getClass();
        AccessibilityNodeInfo accessibilityNodeInfoU = u(mayaAccessibilityService, strConcat);
        if (accessibilityNodeInfoU == null) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Screen pe kisi post ka Like button nahi hai (reel ho to instagram_reels).", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR3.put("_reason", "nothing_to_do");
            }
            return jSONObjectR3;
        }
        CharSequence contentDescription = accessibilityNodeInfoU.getContentDescription();
        String string = contentDescription != null ? contentDescription.toString() : null;
        if (string == null) {
            string = "";
        }
        String lowerCase = AbstractC5868ln2.s0(string).toString().toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -840447568) {
            if (iHashCode != 3321751) {
                if (iHashCode == 102974381 && lowerCase.equals("liked")) {
                    bool = Boolean.TRUE;
                }
            } else if (lowerCase.equals("like")) {
                bool = Boolean.FALSE;
            }
            bool = null;
        } else if (lowerCase.equals("unlike")) {
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        if (AbstractC2894ag3.b(bool, Boolean.TRUE)) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Ye post pehle se like hai.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR4.put("_reason", "nothing_to_do");
            }
            return jSONObjectR4;
        }
        C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfoU);
        mayaAccessibilityService.h(accessibilityNodeInfoU);
        C0761Hh2 c0761Hh2 = new C0761Hh2(mayaAccessibilityService, strConcat, c9632zrE, c1488Oh2);
        c0657Gh2.R = null;
        c0657Gh2.U = 2;
        objA = c1488Oh2.r(4000L, c0761Hh2, c0657Gh2);
        if (objA == xu) {
            return xu;
        }
        bool2 = (Boolean) objA;
        File file2 = AbstractC3806e6.a;
        bool3 = Boolean.TRUE;
        AbstractC3806e6.c("IG like done=" + AbstractC2894ag3.b(bool2, bool3));
        if (AbstractC2894ag3.b(bool2, bool3)) {
            return AbstractC0094Ax.r("success", "message", "Post like kar diya.", true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Like daba diya, par 'Liked' confirm nahi hua - dekh lo.", true);
        if (AbstractC8011tn2.o("unverified")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "unverified");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:101:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x010d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x010e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:67:0x013d  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0157  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0177 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x018d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0192  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:96:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c6  */
    public final Object l(String str, InterfaceC4174fU interfaceC4174fU) {
        C0865Ih2 c0865Ih2;
        String str2;
        Object objA;
        C1488Oh2 c1488Oh2;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfoD;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfoD2;
        JSONObject jSONObjectR;
        CharSequence contentDescription;
        String string;
        Object objR;
        String str3;
        JSONObject jSONObjectR2;
        C1488Oh2 c1488Oh3;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        AccessibilityNodeInfo accessibilityNodeInfo;
        JSONObject jSONObjectR5;
        Boolean bool;
        boolean z;
        JSONObject jSONObjectR6;
        int i = 2;
        if (interfaceC4174fU instanceof C0865Ih2) {
            c0865Ih2 = (C0865Ih2) interfaceC4174fU;
            int i2 = c0865Ih2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0865Ih2.W = i2 - Integer.MIN_VALUE;
            } else {
                c0865Ih2 = new C0865Ih2(this, interfaceC4174fU);
            }
        } else {
            c0865Ih2 = new C0865Ih2(this, interfaceC4174fU);
        }
        Object objR2 = c0865Ih2.U;
        XU xu = XU.O;
        switch (c0865Ih2.W) {
            case 0:
                Gg3.i(objR2);
                if (AbstractC8011tn2.o(str)) {
                    JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Message me kya likhna hai?", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR7.put("_reason", "needs_input");
                    }
                    return jSONObjectR7;
                }
                c0865Ih2.R = this;
                str2 = str;
                c0865Ih2.S = str2;
                c0865Ih2.W = 1;
                objA = C3775e.a.a(2500L, c0865Ih2);
                if (objA == xu) {
                    return xu;
                }
                c1488Oh2 = this;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR2.put("_reason", "needs_permission");
                    }
                    return jSONObjectR2;
                }
                String strConcat = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                c1488Oh2.getClass();
                accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat);
                if (accessibilityNodeInfoD == null) {
                    accessibilityNodeInfoD2 = d(mayaAccessibilityService, "com.instagram.android:id/".concat("button_container"));
                    if (accessibilityNodeInfoD2 != null) {
                        contentDescription = accessibilityNodeInfoD2.getContentDescription();
                        if (contentDescription != null) {
                            string = contentDescription.toString();
                        } else {
                            string = null;
                        }
                        if (!AbstractC8011tn2.n(string, "Message")) {
                            accessibilityNodeInfoD2 = null;
                        }
                        if (accessibilityNodeInfoD2 != null) {
                            mayaAccessibilityService.h(accessibilityNodeInfoD2);
                            C0449Eh2 c0449Eh2 = new C0449Eh2(c1488Oh2, mayaAccessibilityService, i);
                            c0865Ih2.R = c1488Oh2;
                            c0865Ih2.S = str2;
                            c0865Ih2.T = mayaAccessibilityService;
                            c0865Ih2.W = 2;
                            objR = c1488Oh2.r(7000L, c0449Eh2, c0865Ih2);
                            if (objR == xu) {
                                return xu;
                            }
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            str3 = str2;
                            objR2 = objR;
                            accessibilityNodeInfoD = (AccessibilityNodeInfo) objR2;
                            if (accessibilityNodeInfoD == null) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "DM nahi khula.", false);
                                if (!AbstractC8011tn2.o("error")) {
                                    jSONObjectR3.put("_reason", "error");
                                }
                                return jSONObjectR3;
                            }
                            str2 = str3;
                        }
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Screen pe na DM khula hai na kisi profile ka Message button - pehle profile kholo.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                c1488Oh3 = c1488Oh2;
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.T = null;
                c0865Ih2.W = 3;
                objR2 = mayaAccessibilityService2.R(accessibilityNodeInfoD, str2, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                if (!((Boolean) objR2).booleanValue()) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR4.put("_reason", "error");
                    }
                    return jSONObjectR4;
                }
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 4;
                if (R03.b(600L, c0865Ih2) == xu) {
                    return xu;
                }
                C2413Xf c2413Xf = new C2413Xf(mayaAccessibilityService2, 6);
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 5;
                objR2 = c1488Oh3.r(4000L, c2413Xf, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR5.put("_reason", "not_found");
                    }
                    return jSONObjectR5;
                }
                mayaAccessibilityService2.h(accessibilityNodeInfo);
                C0449Eh2 c0449Eh3 = new C0449Eh2(c1488Oh3, mayaAccessibilityService2, 3);
                c0865Ih2.R = null;
                c0865Ih2.S = null;
                c0865Ih2.W = 6;
                objR2 = c1488Oh3.r(4000L, c0449Eh3, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                bool = (Boolean) objR2;
                File file = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            case 1:
                String str4 = (String) c0865Ih2.S;
                c1488Oh2 = c0865Ih2.R;
                Gg3.i(objR2);
                objA = objR2;
                str2 = str4;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR2.put("_reason", "needs_permission");
                    }
                    return jSONObjectR2;
                }
                String strConcat2 = "com.instagram.android:id/".concat("row_thread_composer_edittext");
                c1488Oh2.getClass();
                accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat2);
                if (accessibilityNodeInfoD == null) {
                    accessibilityNodeInfoD2 = d(mayaAccessibilityService, "com.instagram.android:id/".concat("button_container"));
                    if (accessibilityNodeInfoD2 != null) {
                        contentDescription = accessibilityNodeInfoD2.getContentDescription();
                        if (contentDescription != null) {
                            string = contentDescription.toString();
                        } else {
                            string = null;
                        }
                        if (!AbstractC8011tn2.n(string, "Message")) {
                            accessibilityNodeInfoD2 = null;
                        }
                        if (accessibilityNodeInfoD2 != null) {
                            mayaAccessibilityService.h(accessibilityNodeInfoD2);
                            C0449Eh2 c0449Eh4 = new C0449Eh2(c1488Oh2, mayaAccessibilityService, i);
                            c0865Ih2.R = c1488Oh2;
                            c0865Ih2.S = str2;
                            c0865Ih2.T = mayaAccessibilityService;
                            c0865Ih2.W = 2;
                            objR = c1488Oh2.r(7000L, c0449Eh4, c0865Ih2);
                            if (objR == xu) {
                                return xu;
                            }
                            mayaAccessibilityService2 = mayaAccessibilityService;
                            str3 = str2;
                            objR2 = objR;
                            accessibilityNodeInfoD = (AccessibilityNodeInfo) objR2;
                            if (accessibilityNodeInfoD == null) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "DM nahi khula.", false);
                                if (!AbstractC8011tn2.o("error")) {
                                    jSONObjectR3.put("_reason", "error");
                                }
                                return jSONObjectR3;
                            }
                            str2 = str3;
                        }
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Screen pe na DM khula hai na kisi profile ka Message button - pehle profile kholo.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                c1488Oh3 = c1488Oh2;
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.T = null;
                c0865Ih2.W = 3;
                objR2 = mayaAccessibilityService2.R(accessibilityNodeInfoD, str2, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                if (!((Boolean) objR2).booleanValue()) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR4.put("_reason", "error");
                    }
                    return jSONObjectR4;
                }
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 4;
                if (R03.b(600L, c0865Ih2) == xu) {
                    return xu;
                }
                C2413Xf c2413Xf2 = new C2413Xf(mayaAccessibilityService2, 6);
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 5;
                objR2 = c1488Oh3.r(4000L, c2413Xf2, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR5.put("_reason", "not_found");
                    }
                    return jSONObjectR5;
                }
                mayaAccessibilityService2.h(accessibilityNodeInfo);
                C0449Eh2 c0449Eh5 = new C0449Eh2(c1488Oh3, mayaAccessibilityService2, 3);
                c0865Ih2.R = null;
                c0865Ih2.S = null;
                c0865Ih2.W = 6;
                objR2 = c1488Oh3.r(4000L, c0449Eh5, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                bool = (Boolean) objR2;
                File file2 = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            case 2:
                mayaAccessibilityService2 = c0865Ih2.T;
                str3 = (String) c0865Ih2.S;
                c1488Oh2 = c0865Ih2.R;
                Gg3.i(objR2);
                accessibilityNodeInfoD = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfoD == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "DM nahi khula.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                str2 = str3;
                c1488Oh3 = c1488Oh2;
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.T = null;
                c0865Ih2.W = 3;
                objR2 = mayaAccessibilityService2.R(accessibilityNodeInfoD, str2, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                if (!((Boolean) objR2).booleanValue()) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR4.put("_reason", "error");
                    }
                    return jSONObjectR4;
                }
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 4;
                if (R03.b(600L, c0865Ih2) == xu) {
                    return xu;
                }
                C2413Xf c2413Xf3 = new C2413Xf(mayaAccessibilityService2, 6);
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 5;
                objR2 = c1488Oh3.r(4000L, c2413Xf3, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR5.put("_reason", "not_found");
                    }
                    return jSONObjectR5;
                }
                mayaAccessibilityService2.h(accessibilityNodeInfo);
                C0449Eh2 c0449Eh6 = new C0449Eh2(c1488Oh3, mayaAccessibilityService2, 3);
                c0865Ih2.R = null;
                c0865Ih2.S = null;
                c0865Ih2.W = 6;
                objR2 = c1488Oh3.r(4000L, c0449Eh6, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                bool = (Boolean) objR2;
                File file3 = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            case 3:
                mayaAccessibilityService2 = (MayaAccessibilityService) c0865Ih2.S;
                c1488Oh3 = c0865Ih2.R;
                Gg3.i(objR2);
                if (!((Boolean) objR2).booleanValue()) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR4.put("_reason", "error");
                    }
                    return jSONObjectR4;
                }
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 4;
                if (R03.b(600L, c0865Ih2) == xu) {
                    return xu;
                }
                C2413Xf c2413Xf4 = new C2413Xf(mayaAccessibilityService2, 6);
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 5;
                objR2 = c1488Oh3.r(4000L, c2413Xf4, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR5.put("_reason", "not_found");
                    }
                    return jSONObjectR5;
                }
                mayaAccessibilityService2.h(accessibilityNodeInfo);
                C0449Eh2 c0449Eh7 = new C0449Eh2(c1488Oh3, mayaAccessibilityService2, 3);
                c0865Ih2.R = null;
                c0865Ih2.S = null;
                c0865Ih2.W = 6;
                objR2 = c1488Oh3.r(4000L, c0449Eh7, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                bool = (Boolean) objR2;
                File file4 = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            case 4:
                mayaAccessibilityService2 = (MayaAccessibilityService) c0865Ih2.S;
                c1488Oh3 = c0865Ih2.R;
                Gg3.i(objR2);
                C2413Xf c2413Xf5 = new C2413Xf(mayaAccessibilityService2, 6);
                c0865Ih2.R = c1488Oh3;
                c0865Ih2.S = mayaAccessibilityService2;
                c0865Ih2.W = 5;
                objR2 = c1488Oh3.r(4000L, c2413Xf5, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR5.put("_reason", "not_found");
                    }
                    return jSONObjectR5;
                }
                mayaAccessibilityService2.h(accessibilityNodeInfo);
                C0449Eh2 c0449Eh8 = new C0449Eh2(c1488Oh3, mayaAccessibilityService2, 3);
                c0865Ih2.R = null;
                c0865Ih2.S = null;
                c0865Ih2.W = 6;
                objR2 = c1488Oh3.r(4000L, c0449Eh8, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                bool = (Boolean) objR2;
                File file5 = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            case 5:
                mayaAccessibilityService2 = (MayaAccessibilityService) c0865Ih2.S;
                c1488Oh3 = c0865Ih2.R;
                Gg3.i(objR2);
                accessibilityNodeInfo = (AccessibilityNodeInfo) objR2;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Message likh diya par Send ka button nahi mila - bheja NAHI. User Send daba de.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR5.put("_reason", "not_found");
                    }
                    return jSONObjectR5;
                }
                mayaAccessibilityService2.h(accessibilityNodeInfo);
                C0449Eh2 c0449Eh9 = new C0449Eh2(c1488Oh3, mayaAccessibilityService2, 3);
                c0865Ih2.R = null;
                c0865Ih2.S = null;
                c0865Ih2.W = 6;
                objR2 = c1488Oh3.r(4000L, c0449Eh9, c0865Ih2);
                if (objR2 == xu) {
                    return xu;
                }
                bool = (Boolean) objR2;
                File file6 = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            case 6:
                Gg3.i(objR2);
                bool = (Boolean) objR2;
                File file7 = AbstractC3806e6.a;
                if (bool != null) {
                    z = true;
                } else {
                    z = false;
                }
                AbstractC6079mb1.k("IG dm sent=", z);
                if (bool != null) {
                    return AbstractC0094Ax.r("success", "message", "Instagram pe message bhej diya.", true);
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Send dabaya par message box khaali nahi hua - bheja gaya ya nahi, confirm nahi. Screen dekh lo.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x011b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0120  */
    /* JADX WARN: Code duplicated, block: B:61:0x0158  */
    /* JADX WARN: Code duplicated, block: B:63:0x015b  */
    /* JADX WARN: Code duplicated, block: B:66:0x016d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0171  */
    /* JADX WARN: Code duplicated, block: B:70:0x018d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object m(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0969Jh2 c0969Jh2;
        C1488Oh2 c1488Oh2;
        String str2;
        MayaAccessibilityService mayaAccessibilityService;
        Object nu1;
        String str3;
        String str4;
        C1488Oh2 c1488Oh3;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z;
        boolean zB;
        EnumC3968eh2 enumC3968eh2;
        int iC;
        int iC2;
        JSONObject jSONObjectR;
        int i = 1;
        if (interfaceC4174fU instanceof C0969Jh2) {
            c0969Jh2 = (C0969Jh2) interfaceC4174fU;
            int i2 = c0969Jh2.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0969Jh2.W = i2 - Integer.MIN_VALUE;
            } else {
                c0969Jh2 = new C0969Jh2(this, interfaceC4174fU);
            }
        } else {
            c0969Jh2 = new C0969Jh2(this, interfaceC4174fU);
        }
        Object objR = c0969Jh2.U;
        XU xu = XU.O;
        int i3 = c0969Jh2.W;
        if (i3 != 0) {
            if (i3 == 1) {
                str2 = c0969Jh2.S;
                c1488Oh2 = c0969Jh2.R;
                Gg3.i(objR);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mayaAccessibilityService2 = c0969Jh2.T;
                str4 = c0969Jh2.S;
                c1488Oh3 = c0969Jh2.R;
                Gg3.i(objR);
            }
            str3 = (String) objR;
            mayaAccessibilityService = mayaAccessibilityService2;
            c1488Oh2 = c1488Oh3;
            str2 = str4;
            File file = AbstractC3806e6.a;
            if (str3 != null) {
                z = true;
            } else {
                z = false;
            }
            AbstractC6079mb1.k("IG profile open found=", z);
            if (str3 != null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("@", str2, " ki profile khol di."), true);
            }
            zB = AbstractC2894ag3.b(mayaAccessibilityService.k(), "com.instagram.android");
            Map map = C5306jh2.a;
            boolean zO = c1488Oh2.o("com.instagram.android");
            if (zB) {
                enumC3968eh2 = EnumC3968eh2.P;
            } else {
                enumC3968eh2 = EnumC3968eh2.Q;
            }
            iC = C5306jh2.c(true, zO, enumC3968eh2, false);
            AbstractC3806e6.c("SOCIAL state app=Instagram launch=deeplink front=" + zB + " state=" + AbstractC2868ab2.f(iC).toLowerCase(Locale.ROOT) + " want=\"profile\"");
            iC2 = AbstractC0094Ax.C(iC);
            if (iC2 != 1) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, "Instagram", null, null, c1488Oh2.p("com.instagram.android"), 12), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
            } else if (iC2 != 2) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("@", str2, " ki profile nahi khuli - username sahi hai? (search_user se dhoondh lo)"), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
            } else {
                jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, "Instagram", null, null, null, 28), false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR.put("_reason", "blocked_by_os");
                }
            }
            return jSONObjectR;
        }
        Gg3.i(objR);
        String strD = Jf3.d(str);
        if (strD == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Username chahiye (jaise natgeo). Naam se dhoondhna ho to instagram(action=search_user).", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        c0969Jh2.R = this;
        c0969Jh2.S = strD;
        c0969Jh2.W = 1;
        Object objA = C3775e.a.a(2500L, c0969Jh2);
        if (objA == xu) {
            return xu;
        }
        c1488Oh2 = this;
        str2 = strD;
        objR = objA;
        mayaAccessibilityService = (MayaAccessibilityService) objR;
        if (mayaAccessibilityService == null) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR3.put("_reason", "needs_permission");
            }
            return jSONObjectR3;
        }
        try {
            c1488Oh2.a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://user?username=" + str2)).setPackage("com.instagram.android").addFlags(268435456));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(nu1 instanceof NU1)) {
            C0345Dh2 c0345Dh2 = new C0345Dh2(c1488Oh2, mayaAccessibilityService, str2, i);
            c0969Jh2.R = c1488Oh2;
            c0969Jh2.S = str2;
            c0969Jh2.T = mayaAccessibilityService;
            c0969Jh2.W = 2;
            objR = c1488Oh2.r(7000L, c0345Dh2, c0969Jh2);
            if (objR == xu) {
                return xu;
            }
            str4 = str2;
            c1488Oh3 = c1488Oh2;
            mayaAccessibilityService2 = mayaAccessibilityService;
            str3 = (String) objR;
            mayaAccessibilityService = mayaAccessibilityService2;
            c1488Oh2 = c1488Oh3;
            str2 = str4;
        } else {
            str3 = null;
        }
        File file2 = AbstractC3806e6.a;
        if (str3 != null) {
            z = true;
        } else {
            z = false;
        }
        AbstractC6079mb1.k("IG profile open found=", z);
        if (str3 != null) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("@", str2, " ki profile khol di."), true);
        }
        zB = AbstractC2894ag3.b(mayaAccessibilityService.k(), "com.instagram.android");
        Map map2 = C5306jh2.a;
        boolean zO2 = c1488Oh2.o("com.instagram.android");
        if (zB) {
            enumC3968eh2 = EnumC3968eh2.P;
        } else {
            enumC3968eh2 = EnumC3968eh2.Q;
        }
        iC = C5306jh2.c(true, zO2, enumC3968eh2, false);
        AbstractC3806e6.c("SOCIAL state app=Instagram launch=deeplink front=" + zB + " state=" + AbstractC2868ab2.f(iC).toLowerCase(Locale.ROOT) + " want=\"profile\"");
        iC2 = AbstractC0094Ax.C(iC);
        if (iC2 != 1) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, "Instagram", null, null, c1488Oh2.p("com.instagram.android"), 12), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put("_reason", "not_found");
            }
        } else if (iC2 != 2) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("@", str2, " ki profile nahi khuli - username sahi hai? (search_user se dhoondh lo)"), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put("_reason", "not_found");
            }
        } else {
            jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, "Instagram", null, null, null, 28), false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR.put("_reason", "blocked_by_os");
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0112  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:58:0x014a  */
    /* JADX WARN: Code duplicated, block: B:61:0x015c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0165  */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    /* JADX WARN: Code duplicated, block: B:69:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x0192  */
    /* JADX WARN: Code duplicated, block: B:75:0x0197  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:80:0x01af  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01eb A[LOOP:0: B:81:0x01dc->B:85:0x01eb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX WARN: Code duplicated, block: B:91:0x021b A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x01af, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x01eb, please report this as an issue */
    public final Object n(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1073Kh2 c1073Kh2;
        String str2;
        C1488Oh2 c1488Oh2;
        String str3;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfo;
        JSONObject jSONObjectR;
        AccessibilityNodeInfo accessibilityNodeInfoD;
        Object objR;
        String str4;
        JSONObject jSONObjectR2;
        List list;
        ArrayList arrayList;
        int i;
        int i2;
        JSONObject jSONObjectR3;
        int i3 = 4;
        int i4 = 2;
        if (interfaceC4174fU instanceof C1073Kh2) {
            c1073Kh2 = (C1073Kh2) interfaceC4174fU;
            int i5 = c1073Kh2.W;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c1073Kh2.W = i5 - Integer.MIN_VALUE;
            } else {
                c1073Kh2 = new C1073Kh2(this, interfaceC4174fU);
            }
        } else {
            c1073Kh2 = new C1073Kh2(this, interfaceC4174fU);
        }
        C1073Kh2 c1073Kh3 = c1073Kh2;
        Object objS = c1073Kh3.U;
        XU xu = XU.O;
        int i6 = c1073Kh3.W;
        String str5 = "_reason";
        String str6 = "message";
        if (i6 != 0) {
            if (i6 == 1) {
                str2 = c1073Kh3.S;
                C1488Oh2 c1488Oh3 = (C1488Oh2) c1073Kh3.R;
                Gg3.i(objS);
                c1488Oh2 = c1488Oh3;
            } else if (i6 == 2) {
                mayaAccessibilityService = c1073Kh3.T;
                String str7 = c1073Kh3.S;
                C1488Oh2 c1488Oh4 = (C1488Oh2) c1073Kh3.R;
                Gg3.i(objS);
                str6 = "message";
                str5 = "_reason";
                str3 = str7;
                c1488Oh2 = c1488Oh4;
                accessibilityNodeInfo = (AccessibilityNodeInfo) objS;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", str6, "Instagram ka search box nahi mila.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put(str5, "not_found");
                    }
                    return jSONObjectR;
                }
                str5 = str5;
                mayaAccessibilityService.h(accessibilityNodeInfo);
                c1073Kh3.R = c1488Oh2;
                c1073Kh3.S = str3;
                c1073Kh3.T = mayaAccessibilityService;
                c1073Kh3.W = 3;
                if (R03.b(600L, c1073Kh3) == xu) {
                    return xu;
                }
                String strConcat = "com.instagram.android:id/".concat("action_bar_search_edit_text");
                c1488Oh2.getClass();
                accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat);
                if (accessibilityNodeInfoD == null) {
                    accessibilityNodeInfoD = mayaAccessibilityService.r();
                } else {
                    if (!accessibilityNodeInfoD.isEditable()) {
                        accessibilityNodeInfoD = null;
                    }
                    if (accessibilityNodeInfoD == null) {
                        accessibilityNodeInfoD = mayaAccessibilityService.r();
                    }
                }
                c1073Kh3.R = c1488Oh2;
                c1073Kh3.S = str3;
                c1073Kh3.T = mayaAccessibilityService;
                c1073Kh3.W = 4;
                objR = mayaAccessibilityService.R(accessibilityNodeInfoD, str3, c1073Kh3);
                if (objR == xu) {
                    return xu;
                }
                if (!((Boolean) objR).booleanValue()) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", str6, "Search box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put(str5, "error");
                    }
                    return jSONObjectR2;
                }
                C2413Xf c2413Xf = new C2413Xf(mayaAccessibilityService, 7);
                c1073Kh3.R = str3;
                c1073Kh3.S = null;
                c1073Kh3.T = null;
                c1073Kh3.W = 5;
                objS = c1488Oh2.r(7000L, c2413Xf, c1073Kh3);
                if (objS == xu) {
                    return xu;
                }
                str4 = str3;
            } else if (i6 == 3) {
                mayaAccessibilityService = c1073Kh3.T;
                str3 = c1073Kh3.S;
                C1488Oh2 c1488Oh5 = (C1488Oh2) c1073Kh3.R;
                Gg3.i(objS);
                str6 = "message";
                c1488Oh2 = c1488Oh5;
                String strConcat2 = "com.instagram.android:id/".concat("action_bar_search_edit_text");
                c1488Oh2.getClass();
                accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat2);
                if (accessibilityNodeInfoD == null) {
                    accessibilityNodeInfoD = mayaAccessibilityService.r();
                } else {
                    if (!accessibilityNodeInfoD.isEditable()) {
                        accessibilityNodeInfoD = null;
                    }
                    if (accessibilityNodeInfoD == null) {
                        accessibilityNodeInfoD = mayaAccessibilityService.r();
                    }
                }
                c1073Kh3.R = c1488Oh2;
                c1073Kh3.S = str3;
                c1073Kh3.T = mayaAccessibilityService;
                c1073Kh3.W = 4;
                objR = mayaAccessibilityService.R(accessibilityNodeInfoD, str3, c1073Kh3);
                if (objR == xu) {
                    return xu;
                }
                if (!((Boolean) objR).booleanValue()) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", str6, "Search box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put(str5, "error");
                    }
                    return jSONObjectR2;
                }
                C2413Xf c2413Xf2 = new C2413Xf(mayaAccessibilityService, 7);
                c1073Kh3.R = str3;
                c1073Kh3.S = null;
                c1073Kh3.T = null;
                c1073Kh3.W = 5;
                objS = c1488Oh2.r(7000L, c2413Xf2, c1073Kh3);
                if (objS == xu) {
                    return xu;
                }
                str4 = str3;
            } else if (i6 == 4) {
                mayaAccessibilityService = c1073Kh3.T;
                str3 = c1073Kh3.S;
                C1488Oh2 c1488Oh6 = (C1488Oh2) c1073Kh3.R;
                Gg3.i(objS);
                str6 = "message";
                c1488Oh2 = c1488Oh6;
                objR = objS;
                if (!((Boolean) objR).booleanValue()) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", str6, "Search box me likh nahi paayi.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put(str5, "error");
                    }
                    return jSONObjectR2;
                }
                C2413Xf c2413Xf3 = new C2413Xf(mayaAccessibilityService, 7);
                c1073Kh3.R = str3;
                c1073Kh3.S = null;
                c1073Kh3.T = null;
                c1073Kh3.W = 5;
                objS = c1488Oh2.r(7000L, c2413Xf3, c1073Kh3);
                if (objS == xu) {
                    return xu;
                }
                str4 = str3;
            } else {
                if (i6 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = (String) c1073Kh3.R;
                Gg3.i(objS);
                str6 = "message";
            }
            list = (List) objS;
            if (list == null) {
                jSONObjectR3 = AbstractC0094Ax.r("success", str6, AbstractC6079mb1.e("'", str4, "' ke liye koi account nahi dikha."), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR3.put(str5, "not_found");
                }
                return jSONObjectR3;
            }
            File file = AbstractC3806e6.a;
            AbstractC3806e6.c("IG search results=" + list.size());
            List listL0 = AbstractC6552oM.l0(list, 6);
            arrayList = new ArrayList(AbstractC7088qM.r(listL0, 10));
            i = 0;
            for (Object obj : listL0) {
                i2 = i + 1;
                if (i >= 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                arrayList.add(i2 + ". @" + ((String) c5911ly1.O) + " (" + ((String) c5911ly1.P) + ")");
                i = i2;
            }
            return AbstractC0094Ax.r("success", str6, AbstractC6079mb1.f("Instagram pe '", str4, "' ke accounts:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), "\nSahi wala chun ke instagram(action=open_profile, username=...)."), true);
        }
        Gg3.i(objS);
        if (AbstractC8011tn2.o(str)) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Kisko dhoondhna hai?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        C2316Wg2 c2316Wg2 = new C2316Wg2(this, i4);
        c1073Kh3.R = this;
        c1073Kh3.S = str;
        c1073Kh3.W = 1;
        objS = s("com.instagram.android", "Instagram", "Search tab", c2316Wg2, c1073Kh3);
        if (objS == xu) {
            return xu;
        }
        str2 = str;
        c1488Oh2 = this;
        C8789wh2 c8789wh2 = (C8789wh2) objS;
        JSONObject jSONObject = c8789wh2.c;
        if (jSONObject != null) {
            return jSONObject;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) c8789wh2.b;
        MayaAccessibilityService mayaAccessibilityService2 = c8789wh2.a;
        mayaAccessibilityService2.h(accessibilityNodeInfo2);
        C0449Eh2 c0449Eh2 = new C0449Eh2(c1488Oh2, mayaAccessibilityService2, i3);
        c1073Kh3.R = c1488Oh2;
        c1073Kh3.S = str2;
        c1073Kh3.T = mayaAccessibilityService2;
        c1073Kh3.W = 2;
        Object objR2 = c1488Oh2.r(7000L, c0449Eh2, c1073Kh3);
        if (objR2 == xu) {
            return xu;
        }
        str3 = str2;
        mayaAccessibilityService = mayaAccessibilityService2;
        objS = objR2;
        accessibilityNodeInfo = (AccessibilityNodeInfo) objS;
        if (accessibilityNodeInfo == null) {
            jSONObjectR = AbstractC0094Ax.r("success", str6, "Instagram ka search box nahi mila.", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put(str5, "not_found");
            }
            return jSONObjectR;
        }
        str5 = str5;
        mayaAccessibilityService.h(accessibilityNodeInfo);
        c1073Kh3.R = c1488Oh2;
        c1073Kh3.S = str3;
        c1073Kh3.T = mayaAccessibilityService;
        c1073Kh3.W = 3;
        if (R03.b(600L, c1073Kh3) == xu) {
            return xu;
        }
        String strConcat3 = "com.instagram.android:id/".concat("action_bar_search_edit_text");
        c1488Oh2.getClass();
        accessibilityNodeInfoD = d(mayaAccessibilityService, strConcat3);
        if (accessibilityNodeInfoD == null) {
            accessibilityNodeInfoD = mayaAccessibilityService.r();
        } else {
            if (!accessibilityNodeInfoD.isEditable()) {
                accessibilityNodeInfoD = null;
            }
            if (accessibilityNodeInfoD == null) {
                accessibilityNodeInfoD = mayaAccessibilityService.r();
            }
        }
        c1073Kh3.R = c1488Oh2;
        c1073Kh3.S = str3;
        c1073Kh3.T = mayaAccessibilityService;
        c1073Kh3.W = 4;
        objR = mayaAccessibilityService.R(accessibilityNodeInfoD, str3, c1073Kh3);
        if (objR == xu) {
            return xu;
        }
        if (!((Boolean) objR).booleanValue()) {
            jSONObjectR2 = AbstractC0094Ax.r("success", str6, "Search box me likh nahi paayi.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put(str5, "error");
            }
            return jSONObjectR2;
        }
        C2413Xf c2413Xf4 = new C2413Xf(mayaAccessibilityService, 7);
        c1073Kh3.R = str3;
        c1073Kh3.S = null;
        c1073Kh3.T = null;
        c1073Kh3.W = 5;
        objS = c1488Oh2.r(7000L, c2413Xf4, c1073Kh3);
        if (objS == xu) {
            return xu;
        }
        str4 = str3;
        list = (List) objS;
        if (list == null) {
            jSONObjectR3 = AbstractC0094Ax.r("success", str6, AbstractC6079mb1.e("'", str4, "' ke liye koi account nahi dikha."), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR3.put(str5, "not_found");
            }
            return jSONObjectR3;
        }
        File file2 = AbstractC3806e6.a;
        AbstractC3806e6.c("IG search results=" + list.size());
        List listL1 = AbstractC6552oM.l0(list, 6);
        arrayList = new ArrayList(AbstractC7088qM.r(listL1, 10));
        i = 0;
        while (r0.hasNext()) {
            i2 = i + 1;
            if (i >= 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C5911ly1 c5911ly2 = (C5911ly1) obj;
            arrayList.add(i2 + ". @" + ((String) c5911ly2.O) + " (" + ((String) c5911ly2.P) + ")");
            i = i2;
        }
        return AbstractC0094Ax.r("success", str6, AbstractC6079mb1.f("Instagram pe '", str4, "' ke accounts:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62), "\nSahi wala chun ke instagram(action=open_profile, username=...)."), true);
    }

    public final boolean o(String str) {
        Object nu1;
        Context context = this.a;
        if (context.getPackageManager().getLaunchIntentForPackage(str) != null) {
            return true;
        }
        try {
            nu1 = context.getPackageManager().getApplicationInfo(str, 0);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (nu1 instanceof NU1) ^ true;
    }

    public final String p(String str) {
        if (AbstractC2894ag3.b(str, "com.instagram.android")) {
            if (o("com.instagram.lite")) {
                return "Instagram Lite";
            }
            return null;
        }
        if (AbstractC2894ag3.b(str, "com.facebook.katana") && o("com.facebook.lite")) {
            return "Facebook Lite";
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(String str, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1177Lh2 c1177Lh2;
        JSONObject jSONObject;
        if (interfaceC4174fU instanceof C1177Lh2) {
            c1177Lh2 = (C1177Lh2) interfaceC4174fU;
            int i = c1177Lh2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1177Lh2.U = i - Integer.MIN_VALUE;
            } else {
                c1177Lh2 = new C1177Lh2(this, interfaceC4174fU);
            }
        } else {
            c1177Lh2 = new C1177Lh2(this, interfaceC4174fU);
        }
        Object objM = c1177Lh2.S;
        Object obj = XU.O;
        int i2 = c1177Lh2.U;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0139Bi0 = (InterfaceC0139Bi0) c1177Lh2.R;
                Gg3.i(objM);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jSONObject = (JSONObject) c1177Lh2.R;
                Gg3.i(objM);
            }
            JSONObject jSONObject2 = (JSONObject) objM;
            jSONObject2.put("message", jSONObject.optString("message") + " " + jSONObject2.optString("message"));
            return objM;
        }
        Gg3.i(objM);
        c1177Lh2.R = interfaceC0139Bi0;
        c1177Lh2.U = 1;
        objM = m(str, c1177Lh2);
        if (objM == obj) {
            return obj;
        }
        jSONObject = (JSONObject) objM;
        if (!jSONObject.optBoolean("success")) {
            return jSONObject;
        }
        c1177Lh2.R = jSONObject;
        c1177Lh2.U = 2;
        objM = interfaceC0139Bi0.k(c1177Lh2);
        if (objM == obj) {
            return obj;
        }
        JSONObject jSONObject3 = (JSONObject) objM;
        jSONObject3.put("message", jSONObject.optString("message") + " " + jSONObject3.optString("message"));
        return objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(long j, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC4174fU interfaceC4174fU) {
        C1280Mh2 c1280Mh2;
        long jCurrentTimeMillis;
        if (interfaceC4174fU instanceof C1280Mh2) {
            c1280Mh2 = (C1280Mh2) interfaceC4174fU;
            int i = c1280Mh2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1280Mh2.V = i - Integer.MIN_VALUE;
            } else {
                c1280Mh2 = new C1280Mh2(this, interfaceC4174fU);
            }
        } else {
            c1280Mh2 = new C1280Mh2(this, interfaceC4174fU);
        }
        Object obj = c1280Mh2.T;
        XU xu = XU.O;
        int i2 = c1280Mh2.V;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + j;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = c1280Mh2.S;
            interfaceC0035Ai0 = c1280Mh2.R;
            Gg3.i(obj);
        }
        while (System.currentTimeMillis() < jCurrentTimeMillis) {
            Object objA = interfaceC0035Ai0.a();
            if (objA != null) {
                return objA;
            }
            c1280Mh2.R = interfaceC0035Ai0;
            c1280Mh2.S = jCurrentTimeMillis;
            c1280Mh2.V = 1;
            if (R03.b(300L, c1280Mh2) == xu) {
                return xu;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x023b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259  */
    /* JADX WARN: Code duplicated, block: B:111:0x0260  */
    /* JADX WARN: Code duplicated, block: B:113:0x0268  */
    /* JADX WARN: Code duplicated, block: B:114:0x0271  */
    /* JADX WARN: Code duplicated, block: B:117:0x0279  */
    /* JADX WARN: Code duplicated, block: B:121:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:134:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x012f  */
    /* JADX WARN: Code duplicated, block: B:41:0x013d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0141  */
    /* JADX WARN: Code duplicated, block: B:45:0x0154  */
    /* JADX WARN: Code duplicated, block: B:47:0x015c  */
    /* JADX WARN: Code duplicated, block: B:48:0x015f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0163  */
    /* JADX WARN: Code duplicated, block: B:52:0x0168  */
    /* JADX WARN: Code duplicated, block: B:55:0x0171  */
    /* JADX WARN: Code duplicated, block: B:56:0x0173  */
    /* JADX WARN: Code duplicated, block: B:58:0x0176 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x019e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x019f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:79:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Code duplicated, block: B:90:0x020d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210  */
    /* JADX WARN: Code duplicated, block: B:94:0x0213  */
    /* JADX WARN: Code duplicated, block: B:96:0x0216  */
    /* JADX WARN: Code duplicated, block: B:98:0x021d  */
    public final Object s(String str, String str2, String str3, InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C1384Nh2 c1384Nh2;
        String str4;
        String str5;
        InterfaceC0139Bi0 interfaceC0139Bi1;
        C1488Oh2 c1488Oh2;
        String str6;
        MayaAccessibilityService mayaAccessibilityService;
        C5766lQ1 c5766lQ1;
        String str7;
        C5766lQ1 c5766lQ2;
        String str8;
        String str9;
        InterfaceC0139Bi0 interfaceC0139Bi2;
        String str10;
        EnumC3968eh2 enumC3968eh2;
        String str11;
        String str12;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        int i2;
        C1488Oh2 c1488Oh3;
        C5766lQ1 c5766lQ3;
        AbstractC9049xg abstractC9049xg;
        EnumC3968eh2 enumC3968eh3;
        boolean z;
        boolean z2;
        boolean z3;
        int iC;
        String lowerCase;
        int iC2;
        String str13;
        JSONObject jSONObjectR;
        String str14;
        String str15;
        AbstractC9049xg abstractC9049xg2;
        String strD;
        Object nu1;
        Object obj;
        String strName;
        if (interfaceC4174fU instanceof C1384Nh2) {
            c1384Nh2 = (C1384Nh2) interfaceC4174fU;
            int i3 = c1384Nh2.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c1384Nh2.b0 = i3 - Integer.MIN_VALUE;
            } else {
                c1384Nh2 = new C1384Nh2(this, interfaceC4174fU);
            }
        } else {
            c1384Nh2 = new C1384Nh2(this, interfaceC4174fU);
        }
        Object objE = c1384Nh2.Z;
        XU xu = XU.O;
        int i4 = c1384Nh2.b0;
        EnumC3968eh2 enumC3968eh4 = EnumC3968eh2.P;
        EnumC3968eh2 enumC3968eh5 = EnumC3968eh2.O;
        String str16 = "needs_permission";
        String str17 = "_reason";
        if (i4 != 0) {
            if (i4 == 1) {
                InterfaceC0139Bi0 interfaceC0139Bi3 = (InterfaceC0139Bi0) c1384Nh2.V;
                str5 = c1384Nh2.U;
                String str18 = c1384Nh2.T;
                str6 = c1384Nh2.S;
                c1488Oh2 = c1384Nh2.R;
                Gg3.i(objE);
                interfaceC0139Bi1 = interfaceC0139Bi3;
                str4 = str18;
            } else if (i4 == 2) {
                C5766lQ1 c5766lQ4 = (C5766lQ1) c1384Nh2.X;
                mayaAccessibilityService = (MayaAccessibilityService) c1384Nh2.W;
                interfaceC0139Bi1 = (InterfaceC0139Bi0) c1384Nh2.V;
                str9 = c1384Nh2.U;
                String str19 = c1384Nh2.T;
                str8 = c1384Nh2.S;
                C1488Oh2 c1488Oh4 = c1384Nh2.R;
                Gg3.i(objE);
                str7 = str19;
                c1488Oh2 = c1488Oh4;
                c5766lQ2 = c5766lQ4;
                abstractC9049xg = (AbstractC9049xg) objE;
                c5766lQ2.O = abstractC9049xg;
                if (!(abstractC9049xg instanceof C7977tg)) {
                    if (abstractC9049xg instanceof C8513vg) {
                        enumC3968eh3 = EnumC3968eh2.Q;
                    } else if (AbstractC2894ag3.b(abstractC9049xg, C8245ug.a)) {
                        enumC3968eh3 = EnumC3968eh2.R;
                    } else {
                        if (abstractC9049xg instanceof C8781wg) {
                            throw new C6288nN();
                        }
                        enumC3968eh2 = null;
                    }
                    MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService;
                    enumC3968eh2 = enumC3968eh3;
                    mayaAccessibilityService = mayaAccessibilityService3;
                    String str20 = str9;
                    str11 = str7;
                    interfaceC0139Bi2 = interfaceC0139Bi1;
                    str10 = str20;
                    String str21 = str8;
                    c5766lQ1 = c5766lQ2;
                    str12 = str21;
                    if (enumC3968eh2 == null) {
                        C3775e c3775e = C3775e.a;
                        MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
                        if (MayaAccessibilityService.V != null) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                    } else {
                        i = 1;
                    }
                    if (enumC3968eh2 != enumC3968eh5 || enumC3968eh2 == enumC3968eh4) {
                        C7038q92 c7038q92 = new C7038q92(4, interfaceC0139Bi2, mayaAccessibilityService);
                        c1384Nh2.R = c1488Oh2;
                        c1384Nh2.S = str12;
                        c1384Nh2.T = str11;
                        c1384Nh2.U = str10;
                        c1384Nh2.V = mayaAccessibilityService;
                        c1384Nh2.W = c5766lQ1;
                        c1384Nh2.X = enumC3968eh2;
                        c1384Nh2.Y = i;
                        c1384Nh2.b0 = 3;
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        objE = c1488Oh2.r(7000L, c7038q92, c1384Nh2);
                        if (objE == xu) {
                            return xu;
                        }
                        i2 = i;
                        c1488Oh3 = c1488Oh2;
                        c5766lQ3 = c5766lQ1;
                    } else {
                        mayaAccessibilityService2 = mayaAccessibilityService;
                        objE = null;
                    }
                    if (objE == null || c1488Oh2.o(str12)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Map map = C5306jh2.a;
                    if (i != 0 || enumC3968eh2 == null) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (objE != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    iC = C5306jh2.c(z2, z, enumC3968eh2, z3);
                    File file = AbstractC3806e6.a;
                    if (enumC3968eh2 != null || (strName = enumC3968eh2.name()) == null) {
                        lowerCase = "unverified";
                    } else {
                        lowerCase = strName.toLowerCase(Locale.ROOT);
                    }
                    String lowerCase2 = AbstractC2868ab2.f(iC).toLowerCase(Locale.ROOT);
                    StringBuilder sbN = AbstractC0094Ax.n("SOCIAL state app=", str11, " launch=", lowerCase, " state=");
                    sbN.append(lowerCase2);
                    sbN.append(" want=\"");
                    sbN.append(str10);
                    sbN.append("\"");
                    AbstractC3806e6.c(sbN.toString());
                    iC2 = AbstractC0094Ax.C(iC);
                    if (iC2 == 0) {
                        str13 = str17;
                        jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
                        if (!AbstractC8011tn2.o(str16)) {
                            jSONObjectR.put(str13, str16);
                        }
                    } else if (iC2 == 1) {
                        str14 = str17;
                        jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, str11, null, null, c1488Oh2.p(str12), 12), false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put(str14, "not_found");
                        }
                    } else if (iC2 == 2) {
                        str15 = str17;
                        abstractC9049xg2 = (AbstractC9049xg) c5766lQ1.O;
                        if (abstractC9049xg2 != null) {
                            strD = Xa3.g(abstractC9049xg2, str11).optString("message");
                        } else {
                            strD = "";
                        }
                        if (AbstractC8011tn2.o(strD)) {
                            strD = C5306jh2.d(iC, str11, null, null, null, 28);
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", ((Object) strD) + " '" + str11 + " install nahi hai' mat bolna.", false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR.put(str15, "blocked_by_os");
                        }
                    } else {
                        if (iC2 != 3) {
                            if (iC2 == 4) {
                                return new C8789wh2(mayaAccessibilityService2, objE, null);
                            }
                            throw new C6288nN();
                        }
                        try {
                            nu1 = AbstractC5868ln2.S(mayaAccessibilityService2.F().a);
                        } catch (Throwable th) {
                            nu1 = new NU1(th);
                        }
                        obj = Q50.O;
                        if (nu1 instanceof NU1) {
                            nu1 = obj;
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, str11, str10, (List) nu1, null, 16), false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put(str17, "not_found");
                        }
                    }
                    return new C8789wh2(mayaAccessibilityService2, null, jSONObjectR);
                }
                enumC3968eh2 = enumC3968eh4;
                String str22 = str9;
                str11 = str7;
                interfaceC0139Bi2 = interfaceC0139Bi1;
                str10 = str22;
                String str23 = str8;
                c5766lQ1 = c5766lQ2;
                str12 = str23;
                if (enumC3968eh2 == null) {
                    C3775e c3775e2 = C3775e.a;
                    MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                    if (MayaAccessibilityService.V != null) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                } else {
                    i = 1;
                }
                if (enumC3968eh2 != enumC3968eh5) {
                }
                C7038q92 c7038q93 = new C7038q92(4, interfaceC0139Bi2, mayaAccessibilityService);
                c1384Nh2.R = c1488Oh2;
                c1384Nh2.S = str12;
                c1384Nh2.T = str11;
                c1384Nh2.U = str10;
                c1384Nh2.V = mayaAccessibilityService;
                c1384Nh2.W = c5766lQ1;
                c1384Nh2.X = enumC3968eh2;
                c1384Nh2.Y = i;
                c1384Nh2.b0 = 3;
                mayaAccessibilityService2 = mayaAccessibilityService;
                objE = c1488Oh2.r(7000L, c7038q93, c1384Nh2);
                if (objE == xu) {
                    return xu;
                }
                i2 = i;
                c1488Oh3 = c1488Oh2;
                c5766lQ3 = c5766lQ1;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = c1384Nh2.Y;
                enumC3968eh2 = (EnumC3968eh2) c1384Nh2.X;
                c5766lQ3 = (C5766lQ1) c1384Nh2.W;
                mayaAccessibilityService2 = (MayaAccessibilityService) c1384Nh2.V;
                str10 = c1384Nh2.U;
                str11 = c1384Nh2.T;
                str12 = c1384Nh2.S;
                c1488Oh3 = c1384Nh2.R;
                Gg3.i(objE);
                str16 = "needs_permission";
                str17 = "_reason";
            }
            c1488Oh2 = c1488Oh3;
            i = i2;
            c5766lQ1 = c5766lQ3;
            if (objE == null) {
                z = true;
            } else {
                z = true;
            }
            Map map2 = C5306jh2.a;
            if (i != 0) {
                z2 = false;
            } else {
                z2 = false;
            }
            if (objE != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            iC = C5306jh2.c(z2, z, enumC3968eh2, z3);
            File file2 = AbstractC3806e6.a;
            if (enumC3968eh2 != null) {
                lowerCase = "unverified";
            } else {
                lowerCase = "unverified";
            }
            String lowerCase3 = AbstractC2868ab2.f(iC).toLowerCase(Locale.ROOT);
            StringBuilder sbN2 = AbstractC0094Ax.n("SOCIAL state app=", str11, " launch=", lowerCase, " state=");
            sbN2.append(lowerCase3);
            sbN2.append(" want=\"");
            sbN2.append(str10);
            sbN2.append("\"");
            AbstractC3806e6.c(sbN2.toString());
            iC2 = AbstractC0094Ax.C(iC);
            if (iC2 == 0) {
                str13 = str17;
                jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
                if (!AbstractC8011tn2.o(str16)) {
                    jSONObjectR.put(str13, str16);
                }
            } else if (iC2 == 1) {
                str14 = str17;
                jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, str11, null, null, c1488Oh2.p(str12), 12), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put(str14, "not_found");
                }
            } else if (iC2 == 2) {
                str15 = str17;
                abstractC9049xg2 = (AbstractC9049xg) c5766lQ1.O;
                if (abstractC9049xg2 != null) {
                    strD = Xa3.g(abstractC9049xg2, str11).optString("message");
                } else {
                    strD = "";
                }
                if (AbstractC8011tn2.o(strD)) {
                    strD = C5306jh2.d(iC, str11, null, null, null, 28);
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", ((Object) strD) + " '" + str11 + " install nahi hai' mat bolna.", false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR.put(str15, "blocked_by_os");
                }
            } else {
                if (iC2 != 3) {
                    if (iC2 == 4) {
                        return new C8789wh2(mayaAccessibilityService2, objE, null);
                    }
                    throw new C6288nN();
                }
                nu1 = AbstractC5868ln2.S(mayaAccessibilityService2.F().a);
                obj = Q50.O;
                if (nu1 instanceof NU1) {
                    nu1 = obj;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, str11, str10, (List) nu1, null, 16), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put(str17, "not_found");
                }
            }
            return new C8789wh2(mayaAccessibilityService2, null, jSONObjectR);
        }
        Gg3.i(objE);
        c1384Nh2.R = this;
        c1384Nh2.S = str;
        str4 = str2;
        c1384Nh2.T = str4;
        str5 = str3;
        c1384Nh2.U = str5;
        interfaceC0139Bi1 = interfaceC0139Bi0;
        c1384Nh2.V = interfaceC0139Bi1;
        c1384Nh2.b0 = 1;
        Object objA = C3775e.a.a(2500L, c1384Nh2);
        if (objA == xu) {
            return xu;
        }
        c1488Oh2 = this;
        str6 = str;
        objE = objA;
        mayaAccessibilityService = (MayaAccessibilityService) objE;
        if (mayaAccessibilityService == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR2.put("_reason", "needs_permission");
            }
            return new C8789wh2(null, null, jSONObjectR2);
        }
        c5766lQ1 = new C5766lQ1();
        if (AbstractC2894ag3.b(mayaAccessibilityService.k(), str6)) {
            str16 = "needs_permission";
            interfaceC0139Bi2 = interfaceC0139Bi1;
            str17 = "_reason";
            str10 = str5;
            enumC3968eh2 = enumC3968eh5;
            String str24 = str6;
            str11 = str4;
            str12 = str24;
        } else {
            C0130Bg c0130Bg = C0130Bg.a;
            Context context = c1488Oh2.a;
            String strJ = AbstractC3708dj.j(str4, " tool");
            c1384Nh2.R = c1488Oh2;
            c1384Nh2.S = str6;
            c1384Nh2.T = str4;
            c1384Nh2.U = str5;
            c1384Nh2.V = interfaceC0139Bi1;
            c1384Nh2.W = mayaAccessibilityService;
            c1384Nh2.X = c5766lQ1;
            c1384Nh2.b0 = 2;
            objE = c0130Bg.e(context, str6, strJ, c1384Nh2);
            if (objE == xu) {
                return xu;
            }
            str7 = str4;
            c5766lQ2 = c5766lQ1;
            str8 = str6;
            str9 = str5;
            mayaAccessibilityService = mayaAccessibilityService;
            abstractC9049xg = (AbstractC9049xg) objE;
            c5766lQ2.O = abstractC9049xg;
            if (!(abstractC9049xg instanceof C7977tg)) {
                enumC3968eh2 = enumC3968eh4;
            } else {
                if (abstractC9049xg instanceof C8513vg) {
                    enumC3968eh3 = EnumC3968eh2.Q;
                } else if (AbstractC2894ag3.b(abstractC9049xg, C8245ug.a)) {
                    enumC3968eh3 = EnumC3968eh2.R;
                } else {
                    if (abstractC9049xg instanceof C8781wg) {
                        throw new C6288nN();
                    }
                    enumC3968eh2 = null;
                }
                MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService;
                enumC3968eh2 = enumC3968eh3;
                mayaAccessibilityService = mayaAccessibilityService6;
                String str25 = str9;
                str11 = str7;
                interfaceC0139Bi2 = interfaceC0139Bi1;
                str10 = str25;
                String str26 = str8;
                c5766lQ1 = c5766lQ2;
                str12 = str26;
            }
            String str27 = str9;
            str11 = str7;
            interfaceC0139Bi2 = interfaceC0139Bi1;
            str10 = str27;
            String str28 = str8;
            c5766lQ1 = c5766lQ2;
            str12 = str28;
        }
        if (enumC3968eh2 == null) {
            C3775e c3775e3 = C3775e.a;
            MayaAccessibilityService mayaAccessibilityService7 = MayaAccessibilityService.V;
            if (MayaAccessibilityService.V != null) {
                i = 1;
            } else {
                i = 0;
            }
        } else {
            i = 1;
        }
        if (enumC3968eh2 != enumC3968eh5) {
        }
        C7038q92 c7038q94 = new C7038q92(4, interfaceC0139Bi2, mayaAccessibilityService);
        c1384Nh2.R = c1488Oh2;
        c1384Nh2.S = str12;
        c1384Nh2.T = str11;
        c1384Nh2.U = str10;
        c1384Nh2.V = mayaAccessibilityService;
        c1384Nh2.W = c5766lQ1;
        c1384Nh2.X = enumC3968eh2;
        c1384Nh2.Y = i;
        c1384Nh2.b0 = 3;
        mayaAccessibilityService2 = mayaAccessibilityService;
        objE = c1488Oh2.r(7000L, c7038q94, c1384Nh2);
        if (objE == xu) {
            return xu;
        }
        i2 = i;
        c1488Oh3 = c1488Oh2;
        c5766lQ3 = c5766lQ1;
        c1488Oh2 = c1488Oh3;
        i = i2;
        c5766lQ1 = c5766lQ3;
        if (objE == null) {
            z = true;
        } else {
            z = true;
        }
        Map map3 = C5306jh2.a;
        if (i != 0) {
            z2 = false;
        } else {
            z2 = false;
        }
        if (objE != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        iC = C5306jh2.c(z2, z, enumC3968eh2, z3);
        File file3 = AbstractC3806e6.a;
        if (enumC3968eh2 != null) {
            lowerCase = "unverified";
        } else {
            lowerCase = "unverified";
        }
        String lowerCase4 = AbstractC2868ab2.f(iC).toLowerCase(Locale.ROOT);
        StringBuilder sbN3 = AbstractC0094Ax.n("SOCIAL state app=", str11, " launch=", lowerCase, " state=");
        sbN3.append(lowerCase4);
        sbN3.append(" want=\"");
        sbN3.append(str10);
        sbN3.append("\"");
        AbstractC3806e6.c(sbN3.toString());
        iC2 = AbstractC0094Ax.C(iC);
        if (iC2 == 0) {
            str13 = str17;
            jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o(str16)) {
                jSONObjectR.put(str13, str16);
            }
        } else if (iC2 == 1) {
            str14 = str17;
            jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, str11, null, null, c1488Oh2.p(str12), 12), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put(str14, "not_found");
            }
        } else if (iC2 == 2) {
            str15 = str17;
            abstractC9049xg2 = (AbstractC9049xg) c5766lQ1.O;
            if (abstractC9049xg2 != null) {
                strD = Xa3.g(abstractC9049xg2, str11).optString("message");
            } else {
                strD = "";
            }
            if (AbstractC8011tn2.o(strD)) {
                strD = C5306jh2.d(iC, str11, null, null, null, 28);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", ((Object) strD) + " '" + str11 + " install nahi hai' mat bolna.", false);
            if (!AbstractC8011tn2.o("blocked_by_os")) {
                jSONObjectR.put(str15, "blocked_by_os");
            }
        } else {
            if (iC2 != 3) {
                if (iC2 == 4) {
                    return new C8789wh2(mayaAccessibilityService2, objE, null);
                }
                throw new C6288nN();
            }
            nu1 = AbstractC5868ln2.S(mayaAccessibilityService2.F().a);
            obj = Q50.O;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", C5306jh2.d(iC, str11, str10, (List) nu1, null, 16), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put(str17, "not_found");
            }
        }
        return new C8789wh2(mayaAccessibilityService2, null, jSONObjectR);
    }
}
