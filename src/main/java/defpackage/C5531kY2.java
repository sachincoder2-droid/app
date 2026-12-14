package defpackage;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: kY2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5531kY2 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("youtube_search_and_play", "youtube_pause_resume", "youtube_next", "youtube_previous", "youtube_open", "youtube");

    public C5531kY2(Context context) {
        this.a = context;
    }

    public static final AccessibilityNodeInfo e(MayaAccessibilityService mayaAccessibilityService) {
        Object nu1;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        Object next;
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            if (rootInActiveWindow == null || (listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/fullscreen_button")) == null) {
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

    public static String i(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        return ((Object) contentDescription) + "|" + accessibilityNodeInfo.isSelected() + "|" + accessibilityNodeInfo.isChecked();
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:120:0x0236  */
    /* JADX WARN: Code duplicated, block: B:121:0x023b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dc  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3123bY2 c3123bY2;
        C5531kY2 c5531kY2;
        Object objF;
        C5531kY2 c5531kY3;
        Intent launchIntentForPackage;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (interfaceC4174fU instanceof C3123bY2) {
            c3123bY2 = (C3123bY2) interfaceC4174fU;
            int i = c3123bY2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3123bY2.U = i - Integer.MIN_VALUE;
            } else {
                c3123bY2 = new C3123bY2(this, interfaceC4174fU);
            }
        } else {
            c3123bY2 = new C3123bY2(this, interfaceC4174fU);
        }
        Object obj5 = c3123bY2.S;
        XU xu = XU.O;
        int i2 = c3123bY2.U;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(obj5);
                obj = obj5;
            }
            if (i2 == 2) {
                c5531kY3 = c3123bY2.R;
                Gg3.i(obj5);
                obj2 = obj5;
                MX2 mx2 = (MX2) obj2;
                return mx2 != null ? Tg3.f("", mx2) : c5531kY3.h(87, "Skipped to next");
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj5);
                obj4 = obj5;
            }
            c5531kY2 = c3123bY2.R;
            Gg3.i(obj5);
            obj3 = obj5;
            MX2 mx3 = (MX2) obj3;
            return mx3 != null ? Tg3.f("", mx3) : c5531kY2.h(88, "Went to previous");
        }
        Gg3.i(obj5);
        int iHashCode = str.hashCode();
        Context context = this.a;
        switch (iHashCode) {
            case -2147444589:
                if (str.equals("youtube_previous")) {
                    XX2 xx2 = XX2.a;
                    c3123bY2.R = this;
                    c3123bY2.U = 3;
                    Object objG = xx2.g(context, -1, c3123bY2);
                    if (objG == xu) {
                        return xu;
                    }
                    c5531kY2 = this;
                    obj3 = objG;
                    MX2 mx4 = (MX2) obj3;
                    if (mx4 != null) {
                    }
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case -1760571854:
                if (str.equals("youtube_pause_resume")) {
                    return h(85, "Toggled play/pause");
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case -991745245:
                if (str.equals("youtube")) {
                    c3123bY2.U = 4;
                    switch (AbstractC0094Ax.j("action", jSONObject).toLowerCase(Locale.ROOT)) {
                        case "full_screen":
                            objF = d(c3123bY2);
                            break;
                        case "search":
                            objF = g(jSONObject.optString("query"), c3123bY2);
                            break;
                        case "play_result":
                            objF = j(jSONObject.optInt("n", 0), c3123bY2);
                            break;
                        case "like":
                            objF = f(c3123bY2);
                            break;
                        case "list":
                            objF = g(jSONObject.optString("query"), c3123bY2);
                            break;
                        case "play":
                            objF = j(jSONObject.optInt("n", 0), c3123bY2);
                            break;
                        case "skip":
                            objF = l(c3123bY2);
                            break;
                        case "fullscreen":
                            objF = d(c3123bY2);
                            break;
                        case "subscribe":
                            objF = m(c3123bY2);
                            break;
                        case "skip_ad":
                            objF = l(c3123bY2);
                            break;
                        default:
                            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "action batao: search, play_result, like, subscribe, skip_ad ya fullscreen.", false);
                            objF = jSONObjectR;
                            if (!AbstractC8011tn2.o("needs_input")) {
                                jSONObjectR.put("_reason", "needs_input");
                                objF = jSONObjectR;
                            }
                            break;
                    }
                    Object obj6 = objF;
                    obj4 = obj6;
                    return obj6 == xu ? xu : obj4;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case -916857801:
                if (str.equals("youtube_search_and_play")) {
                    String string = jSONObject.getString("query");
                    c3123bY2.U = 1;
                    Object objK = k(string, c3123bY2);
                    obj = objK;
                    return objK == xu ? xu : obj;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1921488527:
                if (str.equals("youtube_next")) {
                    XX2 xx3 = XX2.a;
                    c3123bY2.R = this;
                    c3123bY2.U = 2;
                    Object objG2 = xx3.g(context, 1, c3123bY2);
                    if (objG2 == xu) {
                        return xu;
                    }
                    c5531kY3 = this;
                    obj2 = objG2;
                    MX2 mx5 = (MX2) obj2;
                    if (mx5 != null) {
                    }
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1921528294:
                if (str.equals("youtube_open")) {
                    String strOptString = jSONObject.optString("url");
                    if (!AbstractC8011tn2.o(strOptString)) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW", Uri.parse(strOptString));
                        launchIntentForPackage.setPackage("com.google.android.youtube");
                    } else {
                        launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.google.android.youtube");
                        if (launchIntentForPackage == null) {
                            return AbstractC0094Ax.r("success", "message", "YouTube app not found.", false);
                        }
                    }
                    launchIntentForPackage.addFlags(268435456);
                    try {
                        context.startActivity(launchIntentForPackage);
                        String str2 = !AbstractC8011tn2.o(strOptString) ? "Opened " + strOptString + " in YouTube" : "Opened YouTube";
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", true);
                        jSONObject2.put("message", str2);
                        return jSONObject2;
                    } catch (Exception unused) {
                        context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)).addFlags(268435456));
                        return AbstractC0094Ax.r("success", "message", "Opened ".concat(strOptString), true);
                    }
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("youtube_search_and_play"), C7854tC2.a("youtube_pause_resume"), C7854tC2.a("youtube_next"), C7854tC2.a("youtube_previous"), C7854tC2.a("youtube_open"), C7854tC2.a("youtube"));
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:70:0x0113  */
    /* JADX WARN: Code duplicated, block: B:72:0x0117  */
    /* JADX WARN: Code duplicated, block: B:74:0x011d  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x013f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0140  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0157  */
    /* JADX WARN: Code duplicated, block: B:89:0x0168  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3390cY2 c3390cY2;
        C5531kY2 c5531kY2;
        MayaAccessibilityService mayaAccessibilityService;
        AccessibilityNodeInfo accessibilityNodeInfoE;
        Object nu1;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        Object next;
        MayaAccessibilityService mayaAccessibilityService2;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        C9632zr c9632zrK;
        JSONObject jSONObjectR3;
        if (interfaceC4174fU instanceof C3390cY2) {
            c3390cY2 = (C3390cY2) interfaceC4174fU;
            int i = c3390cY2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3390cY2.V = i - Integer.MIN_VALUE;
            } else {
                c3390cY2 = new C3390cY2(this, interfaceC4174fU);
            }
        } else {
            c3390cY2 = new C3390cY2(this, interfaceC4174fU);
        }
        Object objN = c3390cY2.T;
        Object obj = XU.O;
        int i2 = c3390cY2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c5531kY2 = (C5531kY2) c3390cY2.R;
                Gg3.i(objN);
            } else if (i2 == 2) {
                MayaAccessibilityService mayaAccessibilityService3 = c3390cY2.S;
                Gg3.i(objN);
                mayaAccessibilityService = mayaAccessibilityService3;
                accessibilityNodeInfoE = e(mayaAccessibilityService);
                if (accessibilityNodeInfoE == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Full screen ka button nahi dikha.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                    return jSONObjectR2;
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfoE)) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Full screen dab nahi paaya.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                }
                c3390cY2.R = mayaAccessibilityService;
                c3390cY2.S = null;
                c3390cY2.V = 3;
                if (R03.b(900L, c3390cY2) == obj) {
                    return obj;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mayaAccessibilityService2 = (MayaAccessibilityService) c3390cY2.R;
                Gg3.i(objN);
            }
            c9632zrK = mayaAccessibilityService2.K();
            if (c9632zrK.g() > c9632zrK.f()) {
                return AbstractC0094Ax.r("success", "message", "Video full screen kar diya.", true);
            }
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Full screen daba diya, par screen ghoomi nahi - auto-rotate band ho to video waisa hi rahega.", true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "unverified");
            return jSONObjectR3;
        }
        Gg3.i(objN);
        c3390cY2.R = this;
        c3390cY2.V = 1;
        objN = n(c3390cY2);
        if (objN == obj) {
            return obj;
        }
        c5531kY2 = this;
        C5911ly1 c5911ly1 = (C5911ly1) objN;
        mayaAccessibilityService = (MayaAccessibilityService) c5911ly1.O;
        JSONObject jSONObject = (JSONObject) c5911ly1.P;
        if (mayaAccessibilityService == null) {
            return jSONObject;
        }
        C9632zr c9632zrK2 = mayaAccessibilityService.K();
        if (c9632zrK2.g() > c9632zrK2.f()) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Video pehle se full screen hai.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR4.put("_reason", "nothing_to_do");
            }
            return jSONObjectR4;
        }
        accessibilityNodeInfoE = e(mayaAccessibilityService);
        if (accessibilityNodeInfoE == null) {
            try {
                AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
                if (rootInActiveWindow == null || (listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/watch_player")) == null) {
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
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) nu1;
            if (accessibilityNodeInfo == null) {
                JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Video ka player screen pe nahi hai.", false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR5.put("_reason", "not_found");
                }
                return jSONObjectR5;
            }
            mayaAccessibilityService.h(accessibilityNodeInfo);
            c3390cY2.R = c5531kY2;
            c3390cY2.S = mayaAccessibilityService;
            c3390cY2.V = 2;
            if (R03.b(400L, c3390cY2) == obj) {
                return obj;
            }
            accessibilityNodeInfoE = e(mayaAccessibilityService);
        }
        if (accessibilityNodeInfoE == null) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Full screen ka button nahi dikha.", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR2.put("_reason", "not_found");
            }
            return jSONObjectR2;
        }
        if (!mayaAccessibilityService.h(accessibilityNodeInfoE)) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Full screen dab nahi paaya.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        }
        c3390cY2.R = mayaAccessibilityService;
        c3390cY2.S = null;
        c3390cY2.V = 3;
        if (R03.b(900L, c3390cY2) == obj) {
            return obj;
        }
        mayaAccessibilityService2 = mayaAccessibilityService;
        c9632zrK = mayaAccessibilityService2.K();
        if (c9632zrK.g() > c9632zrK.f()) {
            return AbstractC0094Ax.r("success", "message", "Video full screen kar diya.", true);
        }
        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Full screen daba diya, par screen ghoomi nahi - auto-rotate band ho to video waisa hi rahega.", true);
        if (AbstractC8011tn2.o("unverified")) {
            return jSONObjectR3;
        }
        jSONObjectR3.put("_reason", "unverified");
        return jSONObjectR3;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3658dY2 c3658dY2;
        C5531kY2 c5531kY2;
        C5531kY2 c5531kY3;
        String str;
        AccessibilityNodeInfo accessibilityNodeInfo;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C3658dY2) {
            c3658dY2 = (C3658dY2) interfaceC4174fU;
            int i = c3658dY2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3658dY2.W = i - Integer.MIN_VALUE;
            } else {
                c3658dY2 = new C3658dY2(this, interfaceC4174fU);
            }
        } else {
            c3658dY2 = new C3658dY2(this, interfaceC4174fU);
        }
        Object objN = c3658dY2.U;
        Object obj = XU.O;
        int i2 = c3658dY2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                c5531kY2 = c3658dY2.R;
                Gg3.i(objN);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c3658dY2.T;
                accessibilityNodeInfo = c3658dY2.S;
                c5531kY3 = c3658dY2.R;
                Gg3.i(objN);
            }
            try {
                accessibilityNodeInfo.refresh();
            } catch (Throwable unused) {
            }
            File file = AbstractC3806e6.a;
            c5531kY3.getClass();
            AbstractC3806e6.c("YT like changed=" + (!AbstractC2894ag3.b(i(accessibilityNodeInfo), str)));
            if (!AbstractC2894ag3.b(i(accessibilityNodeInfo), str)) {
                return AbstractC0094Ax.r("success", "message", "Video like kar diya.", true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Like daba diya, par screen pe badlaav confirm nahi hua - user ek baar dekh le.", true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unverified");
            return jSONObjectR;
        }
        Gg3.i(objN);
        c3658dY2.R = this;
        c3658dY2.W = 1;
        objN = n(c3658dY2);
        if (objN == obj) {
            return obj;
        }
        c5531kY2 = this;
        C5911ly1 c5911ly1 = (C5911ly1) objN;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) c5911ly1.O;
        JSONObject jSONObject = (JSONObject) c5911ly1.P;
        if (mayaAccessibilityService == null) {
            return jSONObject;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) AbstractC6552oM.K(mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 12)));
        if (accessibilityNodeInfo2 == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Like ka button screen pe nahi dikha - video ka page khula hai? (neeche scroll ho gaya ho to upar lao)", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR2.put("_reason", "not_found");
            }
            return jSONObjectR2;
        }
        if (accessibilityNodeInfo2.isSelected() || accessibilityNodeInfo2.isChecked()) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Ye video pehle se like hai.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR3.put("_reason", "nothing_to_do");
            }
            return jSONObjectR3;
        }
        c5531kY2.getClass();
        String strI = i(accessibilityNodeInfo2);
        if (!mayaAccessibilityService.h(accessibilityNodeInfo2)) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Like dab nahi paaya.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR4.put("_reason", "error");
            }
            return jSONObjectR4;
        }
        c3658dY2.R = c5531kY2;
        c3658dY2.S = accessibilityNodeInfo2;
        c3658dY2.T = strI;
        c3658dY2.W = 2;
        if (R03.b(900L, c3658dY2) == obj) {
            return obj;
        }
        c5531kY3 = c5531kY2;
        str = strI;
        accessibilityNodeInfo = accessibilityNodeInfo2;
        accessibilityNodeInfo.refresh();
        File file2 = AbstractC3806e6.a;
        c5531kY3.getClass();
        AbstractC3806e6.c("YT like changed=" + (!AbstractC2894ag3.b(i(accessibilityNodeInfo), str)));
        if (!AbstractC2894ag3.b(i(accessibilityNodeInfo), str)) {
            return AbstractC0094Ax.r("success", "message", "Video like kar diya.", true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Like daba diya, par screen pe badlaav confirm nahi hua - user ek baar dekh le.", true);
        if (AbstractC8011tn2.o("unverified")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "unverified");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3925eY2 c3925eY2;
        String str2;
        String str3 = str;
        if (interfaceC4174fU instanceof C3925eY2) {
            c3925eY2 = (C3925eY2) interfaceC4174fU;
            int i = c3925eY2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3925eY2.U = i - Integer.MIN_VALUE;
            } else {
                c3925eY2 = new C3925eY2(this, interfaceC4174fU);
            }
        } else {
            c3925eY2 = new C3925eY2(this, interfaceC4174fU);
        }
        Object objC = c3925eY2.S;
        XU xu = XU.O;
        int i2 = c3925eY2.U;
        int i3 = 0;
        if (i2 == 0) {
            Gg3.i(objC);
            if (AbstractC8011tn2.o(str)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "YouTube pe kya dhoondhna hai?", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            XX2 xx2 = XX2.a;
            c3925eY2.R = str3;
            c3925eY2.U = 1;
            objC = xx2.c(str3, c3925eY2);
            if (objC == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = c3925eY2.R;
            Gg3.i(objC);
        }
        List list = (List) objC;
        if (list == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "YouTube ke results nahi mil paaye (network?). youtube_search_and_play se seedha chala sakti ho.", false);
            if (!AbstractC8011tn2.o("unreachable")) {
                jSONObjectR2.put("_reason", "unreachable");
            }
            return jSONObjectR2;
        }
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("YT list n=" + list.size());
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ZX2) it.next()).b);
        }
        List listL0 = AbstractC6552oM.l0(arrayList, 5);
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        for (Object obj : listL0) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String str4 = (String) obj;
            if (str4 == null) {
                str2 = "(naam nahi mila)";
            } else {
                str2 = AbstractC8011tn2.o(str4) ^ true ? str4 : null;
                if (str2 == null) {
                    str2 = "(naam nahi mila)";
                }
            }
            arrayList2.add(i4 + ". " + str2);
            i3 = i4;
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("YouTube pe '", str3, "' ke results (abhi kuch chalaya NAHI):\n", AbstractC6552oM.Q(arrayList2, "\n", null, null, null, 62), "\nUser jo number chune, youtube(action=play_result, n=...) se chalao."), true);
    }

    public final JSONObject h(int i, String str) throws JSONException {
        AudioManager audioManager = (AudioManager) this.a.getSystemService("audio");
        audioManager.dispatchMediaKeyEvent(new KeyEvent(0, i));
        audioManager.dispatchMediaKeyEvent(new KeyEvent(1, i));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", true);
        jSONObject.put("message", str);
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object j(int i, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4193fY2 c4193fY2;
        if (interfaceC4174fU instanceof C4193fY2) {
            c4193fY2 = (C4193fY2) interfaceC4174fU;
            int i2 = c4193fY2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4193fY2.U = i2 - Integer.MIN_VALUE;
            } else {
                c4193fY2 = new C4193fY2(this, interfaceC4174fU);
            }
        } else {
            c4193fY2 = new C4193fY2(this, interfaceC4174fU);
        }
        C4193fY2 c4193fY3 = c4193fY2;
        Object objE = c4193fY3.S;
        XU xu = XU.O;
        int i3 = c4193fY3.U;
        if (i3 == 0) {
            Gg3.i(objE);
            if (i < 1) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kaunsa number chalaun? n = 1, 2, 3...", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            XX2 xx2 = XX2.a;
            Context context = this.a;
            int i4 = i - 1;
            c4193fY3.R = i;
            c4193fY3.U = 1;
            List list = XX2.c;
            if (i4 < 0 || i4 >= list.size() || System.currentTimeMillis() - XX2.e > 10800000) {
                objE = null;
            } else {
                XX2.d = i4;
                XX2.e = System.currentTimeMillis();
                objE = xx2.e(context, (ZX2) list.get(i4), System.currentTimeMillis(), c4193fY3);
            }
            if (objE == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c4193fY3.R;
            Gg3.i(objE);
        }
        MX2 mx2 = (MX2) objE;
        if (mx2 != null) {
            return Tg3.f("", mx2);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("Pichhli list me ", i, " number nahi hai (ya list purani ho gayi) - pehle youtube(action=search)."), false);
        if (!AbstractC8011tn2.o("not_found")) {
            jSONObjectR2.put("_reason", "not_found");
        }
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:69:0x0167 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x016e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0180  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    /* JADX WARN: Code duplicated, block: B:79:0x018b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0198  */
    /* JADX WARN: Code duplicated, block: B:84:0x019c  */
    /* JADX WARN: Code duplicated, block: B:86:0x01aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d9  */
    public final Object k(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4461gY2 c4461gY2;
        C5531kY2 c5531kY2;
        Object nu1;
        String str2;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        JSONObject jSONObjectR;
        AccessibilityNodeInfo accessibilityNodeInfo;
        String str3;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        int iOrdinal;
        String str4 = str;
        Object nu2 = UG2.a;
        if (interfaceC4174fU instanceof C4461gY2) {
            c4461gY2 = (C4461gY2) interfaceC4174fU;
            int i = c4461gY2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4461gY2.V = i - Integer.MIN_VALUE;
            } else {
                c4461gY2 = new C4461gY2(this, interfaceC4174fU);
            }
        } else {
            c4461gY2 = new C4461gY2(this, interfaceC4174fU);
        }
        Object objF = c4461gY2.T;
        XU xu = XU.O;
        int i2 = c4461gY2.V;
        C0675Gm0 c0675Gm0 = C0675Gm0.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                str4 = (String) c4461gY2.S;
                c5531kY2 = (C5531kY2) c4461gY2.R;
                Gg3.i(objF);
            } else if (i2 == 2) {
                String str5 = (String) c4461gY2.R;
                Gg3.i(objF);
                str2 = str5;
                mayaAccessibilityService = (MayaAccessibilityService) objF;
                if (mayaAccessibilityService == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("YouTube pe '", str2, "' ke results khol diye, par video chalu NAHI hua — user ko tap karke chalana hoga. ", C3775e.f()), false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR.put("_reason", "needs_permission");
                    }
                    return jSONObjectR;
                }
                c4461gY2.R = str2;
                c4461gY2.S = mayaAccessibilityService;
                c4461gY2.V = 3;
                if (R03.b(800L, c4461gY2) == xu) {
                    return xu;
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                c4461gY2.R = str2;
                c4461gY2.S = mayaAccessibilityService2;
                c4461gY2.V = 4;
                objF = c0675Gm0.D(mayaAccessibilityService2, c4461gY2);
                if (objF == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objF;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe '", str2, "' ke results khule hain, par koi video khud chalu NAHI kar payi. User se kaho screen pe pasand ka video tap kar le."), false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Results khule hain par video tap nahi hua — chalu NAHI hua.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                c4461gY2.R = str2;
                c4461gY2.S = null;
                c4461gY2.V = 5;
                objF = c0675Gm0.J(mayaAccessibilityService2, c4461gY2);
                if (objF == xu) {
                    return xu;
                }
                str3 = str2;
            } else if (i2 == 3) {
                mayaAccessibilityService2 = (MayaAccessibilityService) c4461gY2.S;
                str2 = (String) c4461gY2.R;
                Gg3.i(objF);
                c4461gY2.R = str2;
                c4461gY2.S = mayaAccessibilityService2;
                c4461gY2.V = 4;
                objF = c0675Gm0.D(mayaAccessibilityService2, c4461gY2);
                if (objF == xu) {
                    return xu;
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) objF;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe '", str2, "' ke results khule hain, par koi video khud chalu NAHI kar payi. User se kaho screen pe pasand ka video tap kar le."), false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Results khule hain par video tap nahi hua — chalu NAHI hua.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                c4461gY2.R = str2;
                c4461gY2.S = null;
                c4461gY2.V = 5;
                objF = c0675Gm0.J(mayaAccessibilityService2, c4461gY2);
                if (objF == xu) {
                    return xu;
                }
                str3 = str2;
            } else if (i2 == 4) {
                mayaAccessibilityService2 = (MayaAccessibilityService) c4461gY2.S;
                str2 = (String) c4461gY2.R;
                Gg3.i(objF);
                accessibilityNodeInfo = (AccessibilityNodeInfo) objF;
                if (accessibilityNodeInfo == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe '", str2, "' ke results khule hain, par koi video khud chalu NAHI kar payi. User se kaho screen pe pasand ka video tap kar le."), false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Results khule hain par video tap nahi hua — chalu NAHI hua.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                c4461gY2.R = str2;
                c4461gY2.S = null;
                c4461gY2.V = 5;
                objF = c0675Gm0.J(mayaAccessibilityService2, c4461gY2);
                if (objF == xu) {
                    return xu;
                }
                str3 = str2;
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) c4461gY2.R;
                Gg3.i(objF);
            }
            iOrdinal = ((EnumC6357nd1) objF).ordinal();
            if (iOrdinal != 0) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str3, "' chalu kar diya."), true);
            }
            if (iOrdinal != 1) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ad aaya tha, skip kar diya — ab '", str3, "' chal raha hai."), true);
            }
            if (iOrdinal == 2) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str3, "' laga diya, par pehle ek ad chal raha hai jo skip nahi hota. Khatam hote hi video shuru ho jayega."), true);
            }
            throw new C6288nN();
        }
        Gg3.i(objF);
        XX2 xx2 = XX2.a;
        c4461gY2.R = this;
        c4461gY2.S = str4;
        c4461gY2.V = 1;
        objF = xx2.f(c4461gY2, this.a, str4);
        if (objF == xu) {
            return xu;
        }
        c5531kY2 = this;
        Object obj = objF;
        String str6 = str4;
        MX2 mx2 = (MX2) obj;
        if (mx2 != null) {
            return Tg3.f(str6, mx2);
        }
        Uri uri = Uri.parse("https://www.youtube.com/results?search_query=" + Uri.encode(str6));
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.setPackage("com.google.android.youtube");
        intent.addFlags(268435456);
        try {
            c5531kY2.a.startActivity(intent);
            nu1 = nu2;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (!(!(nu1 instanceof NU1))) {
            try {
                c5531kY2.a.startActivity(new Intent("android.intent.action.VIEW", uri).addFlags(268435456));
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            if (!(!(nu2 instanceof NU1))) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube khul hi nahi paya (na app, na browser) — '", str6, "' chala NAHI. User ko batao ki YouTube app install/enable karna hoga."), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR4.put("_reason", "not_found");
                }
                return jSONObjectR4;
            }
        }
        C3775e c3775e = C3775e.a;
        c4461gY2.R = str6;
        c4461gY2.S = null;
        c4461gY2.V = 2;
        Object objA = C3775e.a.a(2500L, c4461gY2);
        if (objA == xu) {
            return xu;
        }
        str2 = str6;
        objF = objA;
        mayaAccessibilityService = (MayaAccessibilityService) objF;
        if (mayaAccessibilityService == null) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("YouTube pe '", str2, "' ke results khol diye, par video chalu NAHI hua — user ko tap karke chalana hoga. ", C3775e.f()), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR.put("_reason", "needs_permission");
            }
            return jSONObjectR;
        }
        c4461gY2.R = str2;
        c4461gY2.S = mayaAccessibilityService;
        c4461gY2.V = 3;
        if (R03.b(800L, c4461gY2) == xu) {
            return xu;
        }
        mayaAccessibilityService2 = mayaAccessibilityService;
        c4461gY2.R = str2;
        c4461gY2.S = mayaAccessibilityService2;
        c4461gY2.V = 4;
        objF = c0675Gm0.D(mayaAccessibilityService2, c4461gY2);
        if (objF == xu) {
            return xu;
        }
        accessibilityNodeInfo = (AccessibilityNodeInfo) objF;
        if (accessibilityNodeInfo == null) {
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("YouTube pe '", str2, "' ke results khule hain, par koi video khud chalu NAHI kar payi. User se kaho screen pe pasand ka video tap kar le."), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR3.put("_reason", "error");
            }
            return jSONObjectR3;
        }
        if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Results khule hain par video tap nahi hua — chalu NAHI hua.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        c4461gY2.R = str2;
        c4461gY2.S = null;
        c4461gY2.V = 5;
        objF = c0675Gm0.J(mayaAccessibilityService2, c4461gY2);
        if (objF == xu) {
            return xu;
        }
        str3 = str2;
        iOrdinal = ((EnumC6357nd1) objF).ordinal();
        if (iOrdinal != 0) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str3, "' chalu kar diya."), true);
        }
        if (iOrdinal != 1) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ad aaya tha, skip kar diya — ab '", str3, "' chal raha hai."), true);
        }
        if (iOrdinal == 2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str3, "' laga diya, par pehle ek ad chal raha hai jo skip nahi hota. Khatam hote hi video shuru ho jayega."), true);
        }
        throw new C6288nN();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4729hY2 c4729hY2;
        Object nu1;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        Object next;
        if (interfaceC4174fU instanceof C4729hY2) {
            c4729hY2 = (C4729hY2) interfaceC4174fU;
            int i = c4729hY2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4729hY2.T = i - Integer.MIN_VALUE;
            } else {
                c4729hY2 = new C4729hY2(this, interfaceC4174fU);
            }
        } else {
            c4729hY2 = new C4729hY2(this, interfaceC4174fU);
        }
        Object objN = c4729hY2.R;
        Object obj = XU.O;
        int i2 = c4729hY2.T;
        if (i2 == 0) {
            Gg3.i(objN);
            c4729hY2.getClass();
            c4729hY2.T = 1;
            objN = n(c4729hY2);
            if (objN == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objN);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objN;
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) c5911ly1.O;
        JSONObject jSONObject = (JSONObject) c5911ly1.P;
        if (mayaAccessibilityService == null) {
            return jSONObject;
        }
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService.getRootInActiveWindow();
            if (rootInActiveWindow == null || (listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/skip_ad_button")) == null) {
                nu1 = null;
            } else {
                Iterator<T> it = listFindAccessibilityNodeInfosByViewId.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
                    if (accessibilityNodeInfo.isClickable() && mayaAccessibilityService.y(accessibilityNodeInfo)) {
                        break;
                    }
                }
                nu1 = (AccessibilityNodeInfo) next;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) (nu1 instanceof NU1 ? null : nu1);
        if (accessibilityNodeInfo2 == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi 'Skip ad' ka button nahi hai - ya to ad skip nahi hota, ya 5 second baaki hain.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        if (mayaAccessibilityService.h(accessibilityNodeInfo2)) {
            return AbstractC0094Ax.r("success", "message", "Ad skip kar diya.", true);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Skip dab nahi paaya.", false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "error");
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:133:0x0245  */
    /* JADX WARN: Code duplicated, block: B:136:0x024f  */
    /* JADX WARN: Code duplicated, block: B:138:0x025b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0260  */
    /* JADX WARN: Code duplicated, block: B:141:0x0264  */
    /* JADX WARN: Code duplicated, block: B:149:0x0288  */
    /* JADX WARN: Code duplicated, block: B:152:0x0290  */
    /* JADX WARN: Code duplicated, block: B:155:0x029a  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:160:0x02af  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:172:0x02ff A[EDGE_INSN: B:172:0x02ff->B:173:0x0300 BREAK  A[LOOP:1: B:153:0x0294->B:190:?]] */
    /* JADX WARN: Code duplicated, block: B:175:0x0309  */
    /* JADX WARN: Code duplicated, block: B:176:0x0317  */
    /* JADX WARN: Code duplicated, block: B:179:0x0328  */
    /* JADX WARN: Code duplicated, block: B:183:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x02fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x02ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[LOOP:1: B:153:0x0294->B:190:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:91:0x0172  */
    public final Object m(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4997iY2 c4997iY2;
        C5531kY2 c5531kY2;
        Object nu1;
        Object next;
        String string;
        String str;
        MayaAccessibilityService mayaAccessibilityService;
        String string2;
        String string3;
        String string4;
        boolean z;
        List<AccessibilityNodeInfo> listFindAccessibilityNodeInfosByViewId;
        ArrayList arrayListI;
        Iterator it;
        CharSequence contentDescription;
        String string5;
        boolean z2;
        String string6;
        boolean z3;
        String string7;
        JSONObject jSONObjectR;
        Iterator it2;
        CharSequence contentDescription2;
        String string8;
        String lowerCase;
        if (interfaceC4174fU instanceof C4997iY2) {
            c4997iY2 = (C4997iY2) interfaceC4174fU;
            int i = c4997iY2.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4997iY2.V = i - Integer.MIN_VALUE;
            } else {
                c4997iY2 = new C4997iY2(this, interfaceC4174fU);
            }
        } else {
            c4997iY2 = new C4997iY2(this, interfaceC4174fU);
        }
        Object objN = c4997iY2.T;
        Object obj = XU.O;
        int i2 = c4997iY2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                c5531kY2 = (C5531kY2) c4997iY2.R;
                Gg3.i(objN);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c4997iY2.S;
                mayaAccessibilityService = (MayaAccessibilityService) c4997iY2.R;
                Gg3.i(objN);
            }
            arrayListI = mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 13));
            if (arrayListI.isEmpty()) {
                it2 = arrayListI.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        contentDescription2 = ((AccessibilityNodeInfo) it2.next()).getContentDescription();
                        if (contentDescription2 != null) {
                            string8 = contentDescription2.toString();
                        } else {
                            string8 = null;
                        }
                        if (string8 == null) {
                            string8 = "";
                        }
                        lowerCase = AbstractC5868ln2.s0(string8).toString().toLowerCase(Locale.ROOT);
                        if (!AbstractC8011tn2.u(lowerCase, "unsubscribe from", false) || lowerCase.equals("subscribed") || AbstractC8011tn2.u(lowerCase, "subscribed ", false)) {
                        }
                    } else {
                        if (arrayListI.isEmpty()) {
                            break;
                        }
                        it = arrayListI.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                contentDescription = ((AccessibilityNodeInfo) it.next()).getContentDescription();
                                if (contentDescription != null) {
                                    string5 = contentDescription.toString();
                                } else {
                                    string5 = null;
                                }
                                if (string5 != null) {
                                    z2 = false;
                                    string6 = null;
                                } else {
                                    z2 = false;
                                    string6 = null;
                                }
                                if (AbstractC2894ag3.b(string6, str)) {
                                    z3 = z2;
                                    break;
                                }
                            }
                        }
                    }
                    z3 = true;
                    break;
                }
            }
            if (arrayListI.isEmpty()) {
                it = arrayListI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        z3 = true;
                        break;
                    }
                    contentDescription = ((AccessibilityNodeInfo) it.next()).getContentDescription();
                    if (contentDescription != null) {
                        string5 = contentDescription.toString();
                    } else {
                        string5 = null;
                    }
                    if (string5 != null || (string7 = AbstractC5868ln2.s0(string5).toString()) == null) {
                        z2 = false;
                    } else {
                        if (AbstractC8011tn2.u(string7, "Subscribe to ", true)) {
                            z2 = false;
                            string6 = AbstractC5868ln2.s0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(string7.substring(13)).toString(), '.')).toString();
                            if (string6.length() == 0) {
                            }
                        } else {
                            string6 = null;
                            z2 = false;
                        }
                        if (AbstractC2894ag3.b(string6, str)) {
                            z3 = z2;
                            break;
                        }
                    }
                    string6 = null;
                    if (AbstractC2894ag3.b(string6, str)) {
                        z3 = z2;
                        break;
                    }
                }
            } else {
                z3 = true;
                break;
            }
            File file = AbstractC3806e6.a;
            AbstractC6079mb1.k("YT subscribe done=", z3);
            if (z3) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' subscribe kar diya."), true);
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Subscribe daba diya, par confirm nahi hua - user ek baar dekh le.", true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unverified");
            return jSONObjectR;
        }
        Gg3.i(objN);
        c4997iY2.R = this;
        c4997iY2.V = 1;
        objN = n(c4997iY2);
        if (objN == obj) {
            return obj;
        }
        c5531kY2 = this;
        C5911ly1 c5911ly1 = (C5911ly1) objN;
        MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) c5911ly1.O;
        JSONObject jSONObject = (JSONObject) c5911ly1.P;
        if (mayaAccessibilityService2 == null) {
            return jSONObject;
        }
        c5531kY2.getClass();
        try {
            AccessibilityNodeInfo rootInActiveWindow = mayaAccessibilityService2.getRootInActiveWindow();
            if (rootInActiveWindow != null && (listFindAccessibilityNodeInfosByViewId = rootInActiveWindow.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/watch_player")) != null && !listFindAccessibilityNodeInfosByViewId.isEmpty()) {
                Iterator<T> it3 = listFindAccessibilityNodeInfosByViewId.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z = false;
                        break;
                    }
                    if (mayaAccessibilityService2.y((AccessibilityNodeInfo) it3.next())) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
            nu1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        if (!((Boolean) nu1).booleanValue()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Pehle video kholo - subscribe usi video ke channel ka hoga.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        ArrayList arrayListI2 = mayaAccessibilityService2.i(new C5705lB0(mayaAccessibilityService2, 14));
        if (!arrayListI2.isEmpty()) {
            Iterator it4 = arrayListI2.iterator();
            while (it4.hasNext()) {
                CharSequence contentDescription3 = ((AccessibilityNodeInfo) it4.next()).getContentDescription();
                String string9 = contentDescription3 != null ? contentDescription3.toString() : null;
                if (string9 == null) {
                    string9 = "";
                }
                String lowerCase2 = AbstractC5868ln2.s0(string9).toString().toLowerCase(Locale.ROOT);
                if (AbstractC8011tn2.u(lowerCase2, "unsubscribe from", false) || lowerCase2.equals("subscribed") || AbstractC8011tn2.u(lowerCase2, "subscribed ", false)) {
                    JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Ye channel pehle se subscribed hai.", true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR3.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR3;
                }
            }
        }
        Iterator it5 = arrayListI2.iterator();
        do {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            CharSequence contentDescription4 = ((AccessibilityNodeInfo) next).getContentDescription();
            String string10 = contentDescription4 != null ? contentDescription4.toString() : null;
            if (string10 == null || (string4 = AbstractC5868ln2.s0(string10).toString()) == null || !AbstractC8011tn2.u(string4, "Subscribe to ", true)) {
                string3 = null;
            } else {
                string3 = AbstractC5868ln2.s0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(string4.substring(13)).toString(), '.')).toString();
                if (string3.length() == 0) {
                    string3 = null;
                }
            }
        } while (string3 == null);
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo == null) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Subscribe ka button screen pe nahi dikha.", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR4.put("_reason", "not_found");
            }
            return jSONObjectR4;
        }
        CharSequence contentDescription5 = accessibilityNodeInfo.getContentDescription();
        String string11 = contentDescription5 != null ? contentDescription5.toString() : null;
        if (string11 == null || (string2 = AbstractC5868ln2.s0(string11).toString()) == null || !AbstractC8011tn2.u(string2, "Subscribe to ", true)) {
            string = null;
        } else {
            string = AbstractC5868ln2.s0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(string2.substring(13)).toString(), '.')).toString();
            if (string.length() == 0) {
                string = null;
            }
        }
        if (!mayaAccessibilityService2.h(accessibilityNodeInfo)) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Subscribe dab nahi paaya.", false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR5.put("_reason", "error");
            }
            return jSONObjectR5;
        }
        c4997iY2.R = mayaAccessibilityService2;
        c4997iY2.S = string;
        c4997iY2.V = 2;
        if (R03.b(900L, c4997iY2) == obj) {
            return obj;
        }
        str = string;
        mayaAccessibilityService = mayaAccessibilityService2;
        arrayListI = mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 13));
        if (arrayListI.isEmpty()) {
            it2 = arrayListI.iterator();
            while (true) {
                if (it2.hasNext()) {
                    contentDescription2 = ((AccessibilityNodeInfo) it2.next()).getContentDescription();
                    if (contentDescription2 != null) {
                        string8 = contentDescription2.toString();
                    } else {
                        string8 = null;
                    }
                    if (string8 == null) {
                        string8 = "";
                    }
                    lowerCase = AbstractC5868ln2.s0(string8).toString().toLowerCase(Locale.ROOT);
                    if (!AbstractC8011tn2.u(lowerCase, "unsubscribe from", false)) {
                    }
                } else {
                    if (arrayListI.isEmpty()) {
                        break;
                    }
                    it = arrayListI.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            contentDescription = ((AccessibilityNodeInfo) it.next()).getContentDescription();
                            if (contentDescription != null) {
                                string5 = contentDescription.toString();
                            } else {
                                string5 = null;
                            }
                            if (string5 != null) {
                                z2 = false;
                                string6 = null;
                            } else {
                                z2 = false;
                                string6 = null;
                            }
                            if (AbstractC2894ag3.b(string6, str)) {
                                z3 = z2;
                                break;
                            }
                        }
                    }
                }
                z3 = true;
            }
        } else if (arrayListI.isEmpty()) {
            it = arrayListI.iterator();
            while (true) {
                if (it.hasNext()) {
                    z3 = true;
                    break;
                }
                contentDescription = ((AccessibilityNodeInfo) it.next()).getContentDescription();
                if (contentDescription != null) {
                    string5 = contentDescription.toString();
                } else {
                    string5 = null;
                }
                if (string5 != null) {
                    z2 = false;
                    string6 = null;
                } else {
                    z2 = false;
                    string6 = null;
                }
                if (AbstractC2894ag3.b(string6, str)) {
                    z3 = z2;
                    break;
                }
            }
        } else {
            z3 = true;
            break;
        }
        File file2 = AbstractC3806e6.a;
        AbstractC6079mb1.k("YT subscribe done=", z3);
        if (z3) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' subscribe kar diya."), true);
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Subscribe daba diya, par confirm nahi hua - user ek baar dekh le.", true);
        if (AbstractC8011tn2.o("unverified")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "unverified");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable n(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5263jY2 c5263jY2;
        if (interfaceC4174fU instanceof C5263jY2) {
            c5263jY2 = (C5263jY2) interfaceC4174fU;
            int i = c5263jY2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5263jY2.T = i - Integer.MIN_VALUE;
            } else {
                c5263jY2 = new C5263jY2(this, interfaceC4174fU);
            }
        } else {
            c5263jY2 = new C5263jY2(this, interfaceC4174fU);
        }
        Object objA = c5263jY2.R;
        XU xu = XU.O;
        int i2 = c5263jY2.T;
        if (i2 == 0) {
            Gg3.i(objA);
            C3775e c3775e = C3775e.a;
            c5263jY2.T = 1;
            objA = C3775e.a.a(2500L, c5263jY2);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR.put("_reason", "needs_permission");
            }
            return new C5911ly1(null, jSONObjectR);
        }
        if (AbstractC2894ag3.b(mayaAccessibilityService.k(), "com.google.android.youtube")) {
            return new C5911ly1(mayaAccessibilityService, null);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "YouTube screen pe nahi hai - pehle video kholo.", false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR2.put("_reason", "nothing_to_do");
        }
        return new C5911ly1(null, jSONObjectR2);
    }
}
