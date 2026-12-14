package defpackage;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.R;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: c6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3271c6 implements InterfaceC3035bC2 {
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;

    public C3271c6(C4724hX1 c4724hX1) {
        this.a = 8;
        this.c = c4724hX1;
        this.b = AbstractC6820pM.i("add_rule", "update_rule", "delete_rule", "list_rules");
    }

    public static final String d(C3271c6 c3271c6) {
        c3271c6.getClass();
        UH0 uh0 = UH0.a;
        List list = AbstractC7741sn0.a;
        String strD = UH0.d(uh0, 0L, 3);
        return AbstractC7741sn0.c(UH0.c, UH0.f, strD, UH0.g(3, 0L));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Object g(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        J91 j91 = null;
        J91 j92 = null;
        Object obj = null;
        switch (str.hashCode()) {
            case -1235872806:
                if (str.equals("add_rule")) {
                    String strJ = AbstractC0094Ax.j("rule", jSONObject);
                    if (strJ.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", "Rule khaali hai — user ne jo bola wo ek line me likh ke dobara bhejo.", false);
                    }
                    ((C4724hX1) this.c).a(strJ);
                    return AbstractC0094Ax.r("success", "message", "Rule save ho gaya: \"" + strJ + "\". Ab se isay HAMESHA follow karo — abhi se, is session me bhi. User ko chhota sa confirm bol do.", true);
                }
                break;
            case -1121870576:
                if (str.equals("delete_rule")) {
                    C4724hX1 c4724hX1 = (C4724hX1) this.c;
                    String strJ2 = AbstractC0094Ax.j("find", jSONObject);
                    synchronized (c4724hX1.b) {
                        J91 j91C = c4724hX1.c(strJ2);
                        if (j91C != null) {
                            List listD = c4724hX1.d();
                            AbstractC8159uM.w(listD, new N91(j91C, 1), true);
                            c4724hX1.e(listD);
                            j91 = j91C;
                        }
                    }
                    return j91 == null ? AbstractC0094Ax.r("success", "message", "Aisa koi rule nahi mila — list_rules se check kar lo.", false) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Rule hata diya: \"", j91.b, "\". Ab isay follow mat karo."), true);
                }
                break;
            case -573494094:
                if (str.equals("update_rule")) {
                    String strJ3 = AbstractC0094Ax.j("find", jSONObject);
                    String strJ4 = AbstractC0094Ax.j("rule", jSONObject);
                    if (strJ4.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", "Naya rule text khaali hai.", false);
                    }
                    C4724hX1 c4724hX2 = (C4724hX1) this.c;
                    synchronized (c4724hX2.b) {
                        try {
                            J91 j91C2 = c4724hX2.c(strJ3);
                            if (j91C2 != null) {
                                C4724hX1.f(c4724hX2, j91C2.a, strJ4, null, 4);
                                for (Object obj2 : c4724hX2.d()) {
                                    if (((J91) obj2).a == j91C2.a) {
                                        obj = obj2;
                                        j92 = (J91) obj;
                                    }
                                }
                                j92 = (J91) obj;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return j92 == null ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ3, "' jaisa koi rule nahi mila. list_rules se dekh lo ya user se pooch lo ki kaunsa rule badalna hai."), false) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Rule update ho gaya: \"", j92.b, "\". Naya version abhi se follow karo."), true);
                }
                break;
            case 706801174:
                if (str.equals("list_rules")) {
                    List listB = ((C4724hX1) this.c).b();
                    return listB.isEmpty() ? AbstractC0094Ax.r("success", "message", "User ne abhi tak koi rule set nahi kiya.", true) : AbstractC0094Ax.r("success", "message", "User ke rules:\n".concat(AbstractC6552oM.Q(listB, "\n", null, null, C4456gX1.T, 30)), true);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    private final Object h(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        int iHashCode = str.hashCode();
        if (iHashCode != -504183031) {
            if (iHashCode != 1821009769) {
                if (iHashCode == 2132322295 && str.equals("read_screen_text")) {
                    return r(interfaceC4174fU);
                }
            } else if (str.equals("stop_screen_share")) {
                ((C2942as0) this.c).c();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("message", "Screen sharing stopped.");
                return jSONObject2;
            }
        } else if (str.equals("start_screen_share")) {
            String strB = ((C2942as0) this.c).b(null);
            if (strB == null) {
                return AbstractC0094Ax.r("success", "message", "Screen sharing started — you can now see the screen.", true);
            }
            if (((C2942as0) this.c).a) {
                return e(interfaceC4174fU);
            }
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strB, false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "error");
            return jSONObjectR;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Object i(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        switch (str.hashCode()) {
            case -1205384657:
                if (str.equals("save_script_to_notes")) {
                    C6734p21 c6734p21 = (C6734p21) this.c;
                    String strJ = AbstractC0094Ax.j("notes_app", jSONObject);
                    return c6734p21.g(AbstractC8011tn2.o(strJ) ? null : strJ, interfaceC4174fU);
                }
                break;
            case -88305178:
                if (str.equals("script_status")) {
                    ((C6734p21) this.c).getClass();
                    return AbstractC0094Ax.r("success", "message", C8770wd3.a0(), true);
                }
                break;
            case 640474479:
                if (str.equals("write_video_script")) {
                    String strJ2 = AbstractC0094Ax.j("topic", jSONObject);
                    if (AbstractC8011tn2.o(strJ2)) {
                        return AbstractC0094Ax.r("success", "message", "Video kis topic pe hai, wo to batao 🥺", false);
                    }
                    int iOptInt = jSONObject.optInt("length_minutes", 0);
                    String strJ3 = AbstractC0094Ax.j("audience", jSONObject);
                    if (iOptInt <= 0 || AbstractC8011tn2.o(strJ3)) {
                        return AbstractC0094Ax.r("success", "message", "ASK_FIRST — abhi script mat likho. Pehle user se ek hi line me do cheez poochho: (1) video kitne minute ki chahiye, (2) kiske liye hai / kaisa vibe (funny, serious, beginner-friendly). Jawab mil jaye to write_video_script dobara call karna, dono answers ke saath.", false);
                    }
                    C6734p21 c6734p22 = (C6734p21) this.c;
                    int i = AbstractC9316yf3.i(iOptInt, 1, 30);
                    String strJ4 = AbstractC0094Ax.j("tone", jSONObject);
                    String strJ5 = AbstractC0094Ax.j("language", jSONObject);
                    if (AbstractC8011tn2.o(strJ5)) {
                        strJ5 = "hinglish";
                    }
                    C9136y02 c9136y02 = new C9136y02(i, strJ2, strJ3, strJ4, strJ5, AbstractC0094Ax.j("extra", jSONObject));
                    String strJ6 = AbstractC0094Ax.j("notes_app", jSONObject);
                    if (AbstractC8011tn2.o(strJ6)) {
                        strJ6 = null;
                    }
                    J02 j02 = c6734p22.a.J1;
                    if (j02 == null) {
                        return AbstractC0094Ax.r("success", "message", "Abhi session ready nahi hai — ek sec baad try karo.", false);
                    }
                    if (j02.e()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Ek script pehle se likhi ja rahi hai — dobara start nahi ki. ", C8770wd3.a0()), false);
                    }
                    c6734p22.a.K1 = strJ6;
                    C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
                    C3004b6 c3004b6 = new C3004b6(1, 48, "Script: ".concat(AbstractC5868ln2.p0(48, strJ2)), "Script shuru…", Q50.O);
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, c3004b6);
                    if (j02.e() || !j02.b.l()) {
                        return AbstractC0094Ax.r("success", "message", "Script shuru nahi ho paayi — sub-agent brain (Gemini key ya custom provider) check karo.", false);
                    }
                    synchronized (C8770wd3.b0) {
                        C8770wd3.d0 = c9136y02;
                        C8770wd3.e0 = AbstractC5868ln2.p0(70, strJ2);
                        C8770wd3.f0 = "";
                        C8770wd3.g0 = null;
                        C8770wd3.h0 = "Plan ban raha hai";
                        C8770wd3.c0 = "running";
                    }
                    j02.j = AbstractC5030if3.f(j02.a, null, 0, new H02(j02, c9136y02, null), 3);
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.e(i, AbstractC9316yf3.i(i, 1, 30) * 140, "Script likhna shuru kar diya — ", " minute ki video ke liye (~", " shabd). 1-3 minute lagenge. Tum baat karte raho; jab ready hoga main khud bataungi aur notes app me likhte hue dikhaungi. Abhi user ko yahi bol do — script ka content mat banao khud se."), true);
                }
                break;
            case 1459307056:
                if (str.equals("cancel_script")) {
                    C6734p21 c6734p23 = (C6734p21) this.c;
                    J02 j03 = c6734p23.a.J1;
                    if (j03 == null || !j03.e()) {
                        return AbstractC0094Ax.r("success", "message", "Abhi koi script likhi hi nahi ja rahi.", false);
                    }
                    j03.c();
                    AbstractC5030if3.f(c6734p23.a.O, null, 0, new Z61((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Script likhna rok diya.");
                    return jSONObject2;
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object j(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4067f42 c4067f42;
        C3799e42 c3799e42;
        if (interfaceC4174fU instanceof C4067f42) {
            c4067f42 = (C4067f42) interfaceC4174fU;
            int i = c4067f42.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4067f42.T = i - Integer.MIN_VALUE;
            } else {
                c4067f42 = new C4067f42(this, interfaceC4174fU);
            }
        } else {
            c4067f42 = new C4067f42(this, interfaceC4174fU);
        }
        Object objF = c4067f42.R;
        XU xu = XU.O;
        int i2 = c4067f42.T;
        if (i2 == 0) {
            Gg3.i(objF);
            if (!AbstractC2894ag3.b(str, "take_selfie")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            }
            String strJ = AbstractC0094Ax.j("send_to", jSONObject);
            String strJ2 = AbstractC0094Ax.j("caption", jSONObject);
            boolean zOptBoolean = jSONObject.optBoolean("confirmed", false);
            A11 a11 = (A11) this.c;
            if (zOptBoolean) {
                c4067f42.T = 1;
                objF = a11.e(strJ, strJ2, c4067f42);
                if (objF == xu) {
                    return xu;
                }
                c3799e42 = (C3799e42) objF;
            } else {
                c4067f42.T = 2;
                objF = a11.f(strJ, strJ2, c4067f42);
                if (objF == xu) {
                    return xu;
                }
                c3799e42 = (C3799e42) objF;
            }
        } else if (i2 == 1) {
            Gg3.i(objF);
            c3799e42 = (C3799e42) objF;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
            c3799e42 = (C3799e42) objF;
        }
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", c3799e42.a);
        jSONObjectJ.put("message", c3799e42.b);
        String str2 = c3799e42.c;
        if (str2 != null && !AbstractC8011tn2.o(str2)) {
            jSONObjectJ.put("_reason", str2);
        }
        return jSONObjectJ;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final Object k(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        switch (str.hashCode()) {
            case -1147934027:
                if (str.equals("analysis_status")) {
                    return AbstractC0094Ax.r("success", "message", WD2.i.s(((C6734p21) this.c).a.getApplicationContext()).h(), true);
                }
                break;
            case 108833:
                if (str.equals("review_portfolio")) {
                    return ((C6734p21) this.c).d(EnumC5159j9.S, "portfolio", false, jSONObject.optBoolean("show_on_board", true));
                }
                break;
            case 779288235:
                if (str.equals("scan_watchlist")) {
                    return ((C6734p21) this.c).d(EnumC5159j9.R, "watchlist", false, jSONObject.optBoolean("show_on_board", true));
                }
                break;
            case 1153601123:
                if (str.equals("analyze_stock")) {
                    String strJ = AbstractC0094Ax.j("symbol", jSONObject);
                    return AbstractC8011tn2.o(strJ) ? AbstractC0094Ax.r("success", "message", "Kis stock ka analysis karna hai, wo to batao 🥺", false) : ((C6734p21) this.c).d(EnumC5159j9.Q, strJ, jSONObject.optBoolean("deep", false), jSONObject.optBoolean("show_on_board", true));
                }
                break;
            case 1617878785:
                if (str.equals("cancel_analysis")) {
                    C6734p21 c6734p21 = (C6734p21) this.c;
                    C5183jE2 c5183jE2 = c6734p21.a.L1;
                    if (c5183jE2 == null || !c5183jE2.f()) {
                        return AbstractC0094Ax.r("success", "message", "Abhi koi analysis chal hi nahi rahi.", false);
                    }
                    C2020Tk2 c2020Tk2 = c5183jE2.j;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c5183jE2.j = null;
                    String str2 = c5183jE2.k;
                    if (str2 != null) {
                        c5183jE2.d.e(str2, "cancelled", "User ne cancel kiya.");
                    }
                    c5183jE2.k = null;
                    AbstractC5030if3.f(c6734p21.a.O, null, 0, new L81((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Analysis rok di.");
                    return jSONObject2;
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:101:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:106:0x0206  */
    /* JADX WARN: Code duplicated, block: B:107:0x020a  */
    /* JADX WARN: Code duplicated, block: B:109:0x020e  */
    /* JADX WARN: Code duplicated, block: B:111:0x0217  */
    /* JADX WARN: Code duplicated, block: B:114:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0158 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0159  */
    /* JADX WARN: Code duplicated, block: B:76:0x0161  */
    /* JADX WARN: Code duplicated, block: B:78:0x0167  */
    /* JADX WARN: Code duplicated, block: B:79:0x0169  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0193  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:92:0x01be  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d8  */
    private final Object l(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        WO2 wo2;
        String strJ;
        String strJ2;
        int i;
        C3271c6 c3271c6;
        String str2;
        int i2;
        int i3;
        C3271c6 c3271c7;
        VO2 vo2;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        String str3;
        boolean z;
        StringBuilder sb;
        if (interfaceC4174fU instanceof WO2) {
            wo2 = (WO2) interfaceC4174fU;
            int i4 = wo2.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                wo2.X = i4 - Integer.MIN_VALUE;
            } else {
                wo2 = new WO2(this, interfaceC4174fU);
            }
        } else {
            wo2 = new WO2(this, interfaceC4174fU);
        }
        Object objH0 = wo2.V;
        XU xu = XU.O;
        int i5 = wo2.X;
        QO2 qo2 = QO2.a;
        if (i5 != 0) {
            if (i5 == 1) {
                i2 = wo2.U;
                str2 = wo2.T;
                strJ = wo2.S;
                c3271c6 = wo2.R;
                Gg3.i(objH0);
            } else {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = wo2.U;
                c3271c7 = wo2.R;
                Gg3.i(objH0);
            }
            vo2 = (VO2) objH0;
            if (vo2 instanceof RO2) {
                C5706lB1 c5706lB1 = ((RO2) vo2).a;
                if (i3 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c3271c7.getClass();
                sb = new StringBuilder("CONFIRM_REQUIRED — abhi kuch bheja NAHI hai.\n\nChat: ");
                sb.append(c5706lB1.a);
                sb.append("\nLanguage: ");
                String str4 = c5706lB1.b;
                sb.append(str4);
                sb.append("\nMatlab (ye jayega): ");
                AbstractC0707Gu0.p(sb, c5706lB1.e, "\n\nBoss ko YE sunao — chat ka naam aur upar wala matlab. Asli ", str4, " text mat padhna, usse Boss ko kuch samajh nahi aayega. Poochho \"bhej dun?\". Saaf 'haan' ke baad yahi tool dobara call karo — same text ke saath aur confirmed=true.");
                if (z) {
                    sb.append("\n(confirmed=true aaya, par Boss ne ye exact jawab pehle suna nahi tha — ya to pehli call thi, ya Boss ke shabd badal gaye, ya preview purana ho gaya. Bina sunaye ye message nahi ja sakta, isliye rok diya.)");
                }
                return AbstractC0094Ax.r("success", "message", sb.toString(), true);
            }
            if (vo2 instanceof SO2) {
                SO2 so2 = (SO2) vo2;
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", so2.a, false);
                str3 = so2.b;
                if (str3 != null || AbstractC8011tn2.o(str3)) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", str3);
                return jSONObjectR3;
            }
            if (AbstractC2894ag3.b(vo2, qo2)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Preview ban nahi paaya — dobara bolo ki kya bhejna hai.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "error");
                return jSONObjectR2;
            }
            if (vo2 instanceof TO2) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Bhej diya — '", ((TO2) vo2).a, "' ki chat me."), true);
            }
            if (!(vo2 instanceof UO2)) {
                if (vo2 instanceof PO2) {
                    return AbstractC0094Ax.r("success", "message", ((PO2) vo2).a, true);
                }
                throw new C6288nN();
            }
            C5706lB1 c5706lB2 = ((UO2) vo2).a;
            c3271c7.getClass();
            jSONObjectR = AbstractC0094Ax.r("success", "message", t(c5706lB2), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "needs_input");
            return jSONObjectR;
        }
        Gg3.i(objH0);
        if (!AbstractC2894ag3.b(str, "reply_to_voice_note")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        strJ = AbstractC0094Ax.j("text", jSONObject);
        if (strJ.length() == 0) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Kya bhejna hai? Boss ke apne shabd do — main unhi ko translate karungi.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        strJ2 = AbstractC0094Ax.j("chat", jSONObject);
        if (AbstractC8011tn2.o(strJ2)) {
            strJ2 = null;
        }
        i = (jSONObject.has("confirmed") && jSONObject.optBoolean("confirmed", false)) ? 1 : 0;
        if (i != 0) {
            wo2.R = this;
            wo2.S = strJ;
            wo2.T = strJ2;
            wo2.U = i;
            wo2.X = 1;
            objH0 = MayaForegroundService.H0(wo2, ((A11) this.c).a, strJ);
            if (objH0 == xu) {
                return xu;
            }
            c3271c6 = this;
            int i6 = i;
            str2 = strJ2;
            i2 = i6;
        } else {
            c3271c6 = this;
        }
        A11 a11 = (A11) c3271c6.c;
        wo2.R = c3271c6;
        wo2.S = null;
        wo2.T = null;
        wo2.U = i;
        wo2.X = 2;
        objH0 = MayaForegroundService.n0(a11.a, strJ, strJ2, wo2);
        if (objH0 == xu) {
            return xu;
        }
        i3 = i;
        c3271c7 = c3271c6;
        vo2 = (VO2) objH0;
        if (vo2 instanceof RO2) {
            C5706lB1 c5706lB3 = ((RO2) vo2).a;
            if (i3 != 0) {
                z = true;
            } else {
                z = false;
            }
            c3271c7.getClass();
            sb = new StringBuilder("CONFIRM_REQUIRED — abhi kuch bheja NAHI hai.\n\nChat: ");
            sb.append(c5706lB3.a);
            sb.append("\nLanguage: ");
            String str5 = c5706lB3.b;
            sb.append(str5);
            sb.append("\nMatlab (ye jayega): ");
            AbstractC0707Gu0.p(sb, c5706lB3.e, "\n\nBoss ko YE sunao — chat ka naam aur upar wala matlab. Asli ", str5, " text mat padhna, usse Boss ko kuch samajh nahi aayega. Poochho \"bhej dun?\". Saaf 'haan' ke baad yahi tool dobara call karo — same text ke saath aur confirmed=true.");
            if (z) {
                sb.append("\n(confirmed=true aaya, par Boss ne ye exact jawab pehle suna nahi tha — ya to pehli call thi, ya Boss ke shabd badal gaye, ya preview purana ho gaya. Bina sunaye ye message nahi ja sakta, isliye rok diya.)");
            }
            return AbstractC0094Ax.r("success", "message", sb.toString(), true);
        }
        if (vo2 instanceof SO2) {
            SO2 so3 = (SO2) vo2;
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", so3.a, false);
            str3 = so3.b;
            if (str3 != null) {
                return jSONObjectR3;
            }
            return jSONObjectR3;
        }
        if (AbstractC2894ag3.b(vo2, qo2)) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Preview ban nahi paaya — dobara bolo ki kya bhejna hai.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "error");
            return jSONObjectR2;
        }
        if (vo2 instanceof TO2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Bhej diya — '", ((TO2) vo2).a, "' ki chat me."), true);
        }
        if (!(vo2 instanceof UO2)) {
            if (vo2 instanceof PO2) {
                return AbstractC0094Ax.r("success", "message", ((PO2) vo2).a, true);
            }
            throw new C6288nN();
        }
        C5706lB1 c5706lB4 = ((UO2) vo2).a;
        c3271c7.getClass();
        jSONObjectR = AbstractC0094Ax.r("success", "message", t(c5706lB4), false);
        if (AbstractC8011tn2.o("needs_input")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "needs_input");
        return jSONObjectR;
        VO2 vo3 = (VO2) objH0;
        if (vo3 instanceof TO2) {
            TO2 to2 = (TO2) vo3;
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC2868ab2.b("Bhej diya — '", to2.a, "' ki chat me, "), to2.b, " me. Boss ko chhoti si line me bata do ki chala gaya."), true);
        }
        if (vo3 instanceof SO2) {
            SO2 so4 = (SO2) vo3;
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", so4.a, false);
            String str6 = so4.b;
            if (str6 != null && !AbstractC8011tn2.o(str6)) {
                jSONObjectR5.put("_reason", str6);
            }
            return jSONObjectR5;
        }
        if (vo3 instanceof UO2) {
            C5706lB1 c5706lB5 = ((UO2) vo3).a;
            c3271c6.getClass();
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", t(c5706lB5), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR6.put("_reason", "needs_input");
            }
            return jSONObjectR6;
        }
        if (vo3 instanceof PO2) {
            return AbstractC0094Ax.r("success", "message", ((PO2) vo3).a, true);
        }
        if (!AbstractC2894ag3.b(vo3, qo2)) {
            boolean z2 = vo3 instanceof RO2;
        }
        String str7 = str2;
        i = i2;
        strJ2 = str7;
        A11 a12 = (A11) c3271c6.c;
        wo2.R = c3271c6;
        wo2.S = null;
        wo2.T = null;
        wo2.U = i;
        wo2.X = 2;
        objH0 = MayaForegroundService.n0(a12.a, strJ, strJ2, wo2);
        if (objH0 == xu) {
            return xu;
        }
        i3 = i;
        c3271c7 = c3271c6;
        vo2 = (VO2) objH0;
        if (vo2 instanceof RO2) {
            C5706lB1 c5706lB6 = ((RO2) vo2).a;
            if (i3 != 0) {
                z = true;
            } else {
                z = false;
            }
            c3271c7.getClass();
            sb = new StringBuilder("CONFIRM_REQUIRED — abhi kuch bheja NAHI hai.\n\nChat: ");
            sb.append(c5706lB6.a);
            sb.append("\nLanguage: ");
            String str8 = c5706lB6.b;
            sb.append(str8);
            sb.append("\nMatlab (ye jayega): ");
            AbstractC0707Gu0.p(sb, c5706lB6.e, "\n\nBoss ko YE sunao — chat ka naam aur upar wala matlab. Asli ", str8, " text mat padhna, usse Boss ko kuch samajh nahi aayega. Poochho \"bhej dun?\". Saaf 'haan' ke baad yahi tool dobara call karo — same text ke saath aur confirmed=true.");
            if (z) {
                sb.append("\n(confirmed=true aaya, par Boss ne ye exact jawab pehle suna nahi tha — ya to pehli call thi, ya Boss ke shabd badal gaye, ya preview purana ho gaya. Bina sunaye ye message nahi ja sakta, isliye rok diya.)");
            }
            return AbstractC0094Ax.r("success", "message", sb.toString(), true);
        }
        if (vo2 instanceof SO2) {
            SO2 so5 = (SO2) vo2;
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", so5.a, false);
            str3 = so5.b;
            if (str3 != null) {
                return jSONObjectR3;
            }
            return jSONObjectR3;
        }
        if (AbstractC2894ag3.b(vo2, qo2)) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Preview ban nahi paaya — dobara bolo ki kya bhejna hai.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "error");
            return jSONObjectR2;
        }
        if (vo2 instanceof TO2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Bhej diya — '", ((TO2) vo2).a, "' ki chat me."), true);
        }
        if (!(vo2 instanceof UO2)) {
            if (vo2 instanceof PO2) {
                return AbstractC0094Ax.r("success", "message", ((PO2) vo2).a, true);
            }
            throw new C6288nN();
        }
        C5706lB1 c5706lB7 = ((UO2) vo2).a;
        c3271c7.getClass();
        jSONObjectR = AbstractC0094Ax.r("success", "message", t(c5706lB7), false);
        if (AbstractC8011tn2.o("needs_input")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "needs_input");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object m(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        PS2 ps2;
        if (interfaceC4174fU instanceof PS2) {
            ps2 = (PS2) interfaceC4174fU;
            int i = ps2.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                ps2.T = i - Integer.MIN_VALUE;
            } else {
                ps2 = new PS2(this, interfaceC4174fU);
            }
        } else {
            ps2 = new PS2(this, interfaceC4174fU);
        }
        Object objE = ps2.R;
        XU xu = XU.O;
        int i2 = ps2.T;
        if (i2 == 0) {
            Gg3.i(objE);
            if (!AbstractC2894ag3.b(str, "whatsapp_handle_chat")) {
                if (!AbstractC2894ag3.b(str, "whatsapp_stop_handling")) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                }
                C6734p21 c6734p21 = (C6734p21) this.c;
                C7800t11 c7800t11 = c6734p21.a.n1;
                String str2 = c7800t11 != null ? c7800t11.a : null;
                c6734p21.a.n1 = null;
                GD0 gd0 = MayaForegroundService.T5;
                MayaForegroundService.Z6 = null;
                c6734p21.a.o1.clear();
                MayaForegroundService mayaForegroundService = c6734p21.a;
                C2020Tk2 c2020Tk2 = mayaForegroundService.p1;
                if (c2020Tk2 != null) {
                    c2020Tk2.g(null);
                }
                mayaForegroundService.p1 = null;
                return AbstractC0094Ax.r("success", "message", str2 != null ? AbstractC6079mb1.e("'", str2, "' wali chat ab main handle nahi kar rahi — wapas tumhare haath me 😊.") : "Abhi koi chat main handle nahi kar rahi thi.", true);
            }
            String strJ = AbstractC0094Ax.j("name", jSONObject);
            if (strJ.length() == 0) {
                return AbstractC0094Ax.r("success", "message", "Kis se baat karni hai — naam batao?", false);
            }
            C6734p21 c6734p22 = (C6734p21) this.c;
            boolean zOptBoolean = jSONObject.optBoolean("business", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("is_group", false);
            ps2.T = 1;
            objE = c6734p22.e(strJ, zOptBoolean, zOptBoolean2, ps2);
            if (objE == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objE);
        }
        return AbstractC0094Ax.r("success", "message", (String) objE, true);
    }

    public static JSONObject n(C0111Bb0 c0111Bb0) throws JSONException {
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", c0111Bb0.a);
        jSONObjectJ.put("message", c0111Bb0.b);
        String str = c0111Bb0.c;
        if (str != null && !AbstractC8011tn2.o(str)) {
            jSONObjectJ.put("_reason", str);
        }
        return jSONObjectJ;
    }

    public static String t(C5706lB1 c5706lB1) {
        StringBuilder sbB = AbstractC2868ab2.b("CONFIRM_REQUIRED — abhi kuch bheja NAHI: '", c5706lB1.a, "' ke liye ");
        sbB.append(c5706lB1.b);
        sbB.append(" wala jawab taiyaar hai (matlab: ");
        return NK.h(sbB, c5706lB1.e, "), par Boss ki 'haan' abhi tak nahi aayi. Ye unhe suna chuki ho to dobara mat sunao, bas unke jawab ka intezaar karo; unke saaf 'haan' ke baad hi yahi tool same text ke saath confirmed=true.");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case TYPE_UINT32_VALUE:
                break;
            case TYPE_ENUM_VALUE:
                break;
        }
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:175:0x0420  */
    /* JADX WARN: Code duplicated, block: B:176:0x0433  */
    /* JADX WARN: Code duplicated, block: B:178:0x043d  */
    /* JADX WARN: Code duplicated, block: B:179:0x0454  */
    /* JADX WARN: Code duplicated, block: B:181:0x045c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0489  */
    /* JADX WARN: Code duplicated, block: B:189:0x049f  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:201:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:206:0x050e A[Catch: all -> 0x0524, TryCatch #0 {all -> 0x0524, blocks: (B:203:0x04fd, B:204:0x0508, B:206:0x050e, B:208:0x0520, B:211:0x0527), top: B:636:0x04fd }] */
    /* JADX WARN: Code duplicated, block: B:215:0x0533  */
    /* JADX WARN: Code duplicated, block: B:216:0x0536  */
    /* JADX WARN: Code duplicated, block: B:219:0x054b  */
    /* JADX WARN: Code duplicated, block: B:221:0x054f  */
    /* JADX WARN: Code duplicated, block: B:224:0x055a  */
    /* JADX WARN: Code duplicated, block: B:227:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:239:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:266:0x0685  */
    /* JADX WARN: Code duplicated, block: B:342:0x078a  */
    /* JADX WARN: Code duplicated, block: B:343:0x0791  */
    /* JADX WARN: Code duplicated, block: B:390:0x0860  */
    /* JADX WARN: Code duplicated, block: B:503:0x0aac  */
    /* JADX WARN: Code duplicated, block: B:568:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:570:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:572:0x0c08  */
    /* JADX WARN: Code duplicated, block: B:573:0x0c0a  */
    /* JADX WARN: Code duplicated, block: B:575:0x0c0d  */
    /* JADX WARN: Code duplicated, block: B:577:0x0c15  */
    /* JADX WARN: Code duplicated, block: B:592:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:636:0x04fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:639:0x0520 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:641:0x0508 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C2627Zg1 c2627Zg1;
        boolean zX;
        boolean zP;
        C2736a6 c2736a6;
        C2736a6 c2736a7;
        boolean z;
        String strB;
        String str2;
        C3937eb1 c3937eb1;
        C0215Cb0 c0215Cb0;
        JSONObject jSONObjectR;
        C3271c6 c3271c6;
        C3271c6 c3271c7;
        C3271c6 c3271c8;
        C3271c6 c3271c9;
        C3271c6 c3271c10;
        C3271c6 c3271c11;
        C3271c6 c3271c12;
        C3271c6 c3271c13;
        C3271c6 c3271c14;
        C0111Bb0 c0111Bb0;
        boolean z2;
        boolean z3;
        C0356Dk1 c0356Dk1;
        C3271c6 c3271c15;
        int i;
        JSONObject jSONObjectR2;
        C5978mC1 c5978mC1;
        boolean z4;
        EnumC4104fC1 enumC4104fC1;
        boolean zOptBoolean;
        String str3;
        C3271c6 c3271c16;
        String str4;
        boolean z5;
        String string;
        boolean z6;
        C6734p21 c6734p21;
        MayaForegroundService mayaForegroundService;
        String str5;
        ArrayList arrayList;
        int i2;
        List listM0;
        String strQ;
        String str6;
        String strI2;
        SD0 sd0;
        int i3 = 10;
        switch (this.a) {
            case 0:
                int iHashCode = str.hashCode();
                if (iHashCode != -547558221) {
                    if (iHashCode != -234357404) {
                        if (iHashCode == 65548520 && str.equals("guide_task")) {
                            String strJ = AbstractC0094Ax.j("instruction", jSONObject);
                            if (AbstractC8011tn2.o(strJ)) {
                                return AbstractC0094Ax.r("success", "message", "Kya batana hai wo to bolo.", false);
                            }
                            A11 a11 = (A11) this.c;
                            C2627Zg1 c2627Zg2 = a11.a.H1;
                            if (c2627Zg2 == null) {
                                c2736a6 = a11.a.G1;
                                if (c2736a6 != null) {
                                    if (c2736a6.m()) {
                                        c2736a7 = c2736a6;
                                    } else {
                                        c2736a7 = null;
                                    }
                                    if (c2736a7 != null) {
                                        z = true;
                                        if (!AbstractC8011tn2.o(strJ)) {
                                            c2736a7.k = strJ;
                                        }
                                    }
                                }
                                return AbstractC0094Ax.r("success", "message", "Abhi koi task chal hi nahi raha — guide karne ke liye pehle task start karo.", false);
                            }
                            if (!c2627Zg2.k()) {
                                c2627Zg2 = null;
                            }
                            if (c2627Zg2 == null) {
                                c2736a6 = a11.a.G1;
                                if (c2736a6 != null) {
                                    if (c2736a6.m()) {
                                        c2736a7 = c2736a6;
                                    } else {
                                        c2736a7 = null;
                                    }
                                    if (c2736a7 != null) {
                                        z = true;
                                        if (!AbstractC8011tn2.o(strJ)) {
                                            c2736a7.k = strJ;
                                        }
                                    }
                                }
                                return AbstractC0094Ax.r("success", "message", "Abhi koi task chal hi nahi raha — guide karne ke liye pehle task start karo.", false);
                            }
                            if (!AbstractC8011tn2.o(strJ)) {
                                c2627Zg2.p = strJ;
                            }
                            z = true;
                            return AbstractC0094Ax.r("success", "message", "Theek hai, chal rahe kaam ko wahin bata diya — usi hisaab se aage karegi.", z);
                        }
                    } else if (str.equals("cancel_agent_task")) {
                        A11 a12 = (A11) this.c;
                        C2736a6 c2736a8 = a12.a.G1;
                        if (c2736a8 == null) {
                            zP = MayaForegroundService.p(a12.a);
                        } else {
                            if (!c2736a8.m()) {
                                c2736a8 = null;
                            }
                            if (c2736a8 == null) {
                                zP = MayaForegroundService.p(a12.a);
                            } else {
                                c2736a8.e();
                                AbstractC5030if3.f(a12.a.O, null, 0, new C9408z11((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                                zP = true;
                            }
                        }
                        if (zP) {
                            return AbstractC0094Ax.r("success", "message", "Task cancel kar diya.", true);
                        }
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Koi task chal hi nahi raha tha, isliye kuch roka nahi - kuch cancel bhi nahi hua. 'Cancel kar diya', 'rok diya' mat bolo, aur is tool ya background kaam ka zikr bhi mat karo. User ne 'ruko', 'bas', 'stop' bola tha to wo shayad tumhe rok raha tha: jo bol rahi thi wahin ruk jao aur uski agli baat suno. Warna uski baat ka jawab do jaise ye tool chala hi nahi.", false);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR3.put("_reason", "nothing_to_do");
                        }
                        return jSONObjectR3.put("_quiet", true);
                    }
                } else if (str.equals("run_agent_task")) {
                    String strJ2 = AbstractC0094Ax.j("task", jSONObject);
                    if (AbstractC8011tn2.o(strJ2)) {
                        return AbstractC0094Ax.r("success", "message", "Task khaali hai — bata kya karna hai.", false);
                    }
                    C2736a6 c2736a9 = ((A11) this.c).a.G1;
                    if (c2736a9 != null && c2736a9.m()) {
                        return AbstractC0094Ax.r("success", "message", "Pehle wala task abhi chal raha hai — uske khatam hone do ya cancel karo.", false);
                    }
                    A11 a13 = (A11) this.c;
                    C2736a6 c2736a10 = a13.a.G1;
                    if (c2736a10 != null && ((c2627Zg1 = a13.a.H1) == null || !c2627Zg1.k())) {
                        a13.a.getClass();
                        String str7 = (String) AbstractC6552oM.K(new LQ1("[.,\\n]").h(0, AbstractC5868ln2.s0(strJ2).toString()));
                        String string2 = str7 != null ? AbstractC5868ln2.s0(AbstractC5868ln2.p0(48, str7)).toString() : null;
                        if (string2 == null) {
                            string2 = "";
                        }
                        if (AbstractC8011tn2.o(string2)) {
                            string2 = "Task";
                        }
                        Set set = C2736a6.l;
                        zX = c2736a10.x(string2, strJ2, null, null);
                    } else {
                        zX = false;
                    }
                    return zX ? AbstractC0094Ax.r("success", "message", "Background agent ko task de diya - wo abhi SHURU hua hai, kuch poora nahi hua. Ho jaane ya atakne pe report aayegi; tab tak user ko sirf itna bolo ki kaam shuru kiya hai, 'ho gaya' ya 'upload ho raha hai' jaisa kuch MAT bolo.", true).put("started", true).put("_reason", "started") : AbstractC0094Ax.r("success", "message", "Task shuru nahi ho paya — sub-agent key (Groq/OpenRouter) Settings > Advanced me check karo.", false);
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1:
                if (!AbstractC2894ag3.b(str, "start_commentary")) {
                    if (!AbstractC2894ag3.b(str, "stop_commentary")) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                    }
                    C5930m21 c5930m21 = (C5930m21) this.c;
                    c5930m21.getClass();
                    GD0 gd0 = MayaForegroundService.T5;
                    MayaForegroundService mayaForegroundService2 = c5930m21.a;
                    mayaForegroundService2.L3();
                    mayaForegroundService2.k5.c();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("success", true);
                    jSONObject2.put("message", "Commentary band kar di.");
                    return jSONObject2;
                }
                String strOptString = jSONObject.optString("game", "");
                if (!(!AbstractC8011tn2.o(strOptString))) {
                    strOptString = null;
                }
                C5930m21 c5930m22 = (C5930m21) this.c;
                C8711wQ c8711wQ = c5930m22.a.R;
                if ((c8711wQ == null || !c8711wQ.g()) && (strB = c5930m22.a.k5.b(Float.valueOf(2.0f))) != null) {
                    if (c5930m22.a.k5.a) {
                        c5930m22.a.j1 = true;
                        c5930m22.a.k1 = strOptString;
                    }
                    str2 = strB;
                } else {
                    c5930m22.a.j1 = true;
                    c5930m22.a.k1 = strOptString;
                    String strK1 = c5930m22.a.K1(strOptString);
                    if (strK1 != null && (c3937eb1 = c5930m22.a.P) != null) {
                        C3937eb1.z0(c3937eb1, strK1, false, false, 6);
                    }
                    c5930m22.a.z3();
                    str2 = null;
                }
                return str2 == null ? AbstractC0094Ax.r("success", "message", "Commentary mode ON — ab main screen dekh ke chalti rahungi.", true) : AbstractC0094Ax.r("success", "message", str2, false);
            case 2:
                if (interfaceC4174fU instanceof C0215Cb0) {
                    c0215Cb0 = (C0215Cb0) interfaceC4174fU;
                    int i4 = c0215Cb0.U;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        c0215Cb0.U = i4 - Integer.MIN_VALUE;
                    } else {
                        c0215Cb0 = new C0215Cb0(this, interfaceC4174fU);
                    }
                } else {
                    c0215Cb0 = new C0215Cb0(this, interfaceC4174fU);
                }
                C0215Cb0 c0215Cb1 = c0215Cb0;
                Object objM = c0215Cb1.S;
                XU xu = XU.O;
                switch (c0215Cb1.U) {
                    case 0:
                        Gg3.i(objM);
                        I31 i31 = (I31) this.c;
                        switch (str) {
                            case "who_is_in_photo":
                                String strJ3 = AbstractC0094Ax.j("photo", jSONObject);
                                if (strJ3.length() == 0) {
                                    strJ3 = AbstractC0094Ax.j("path", jSONObject);
                                }
                                c0215Cb1.R = this;
                                c0215Cb1.U = 4;
                                objM = i31.m(strJ3, c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c6 = this;
                                c3271c6.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "share_photo_with_everyone_in_it":
                                String strJ4 = AbstractC0094Ax.j("photos", jSONObject);
                                int iOptInt = jSONObject.optInt("newest", 1);
                                String strJ5 = AbstractC0094Ax.j("caption", jSONObject);
                                boolean zOptBoolean2 = jSONObject.optBoolean("confirmed", false);
                                c0215Cb1.R = this;
                                c0215Cb1.U = 7;
                                objM = ((I31) this.c).j(strJ4, iOptInt, strJ5, zOptBoolean2, c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c7 = this;
                                c3271c7.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "forget_face":
                                String strJ6 = AbstractC0094Ax.j("name", jSONObject);
                                boolean zOptBoolean3 = jSONObject.optBoolean("confirmed", false);
                                c0215Cb1.R = this;
                                c0215Cb1.U = 11;
                                objM = i31.d(c0215Cb1, strJ6, zOptBoolean3);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c8 = this;
                                c3271c8.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "copy_photos_to_folder":
                                String strJ7 = AbstractC0094Ax.j("name", jSONObject);
                                String strJ8 = AbstractC0094Ax.j("folder", jSONObject);
                                c0215Cb1.R = this;
                                c0215Cb1.U = 6;
                                objM = i31.b(strJ7, strJ8, c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c9 = this;
                                c3271c9.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "enroll_face":
                                String strJ9 = AbstractC0094Ax.j("name", jSONObject);
                                String lowerCase = AbstractC0094Ax.j("role", jSONObject).toLowerCase(Locale.ROOT);
                                c0215Cb1.R = this;
                                c0215Cb1.U = 2;
                                objM = i31.c(strJ9, lowerCase, c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c10 = this;
                                c3271c10.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "watchman_mode":
                                String lowerCase2 = AbstractC0094Ax.j("action", jSONObject).toLowerCase(Locale.ROOT);
                                if (AbstractC8011tn2.u(lowerCase2, "stop", false)) {
                                    c0215Cb1.R = this;
                                    c0215Cb1.U = 8;
                                    objM = i31.k(false, false, c0215Cb1);
                                    if (objM == xu) {
                                        return xu;
                                    }
                                    c3271c11 = this;
                                    c0111Bb0 = (C0111Bb0) objM;
                                    c3271c11.getClass();
                                    jSONObjectR = n(c0111Bb0);
                                } else if (AbstractC8011tn2.u(lowerCase2, "who", false) || AbstractC8011tn2.u(lowerCase2, "kaun", false)) {
                                    c0215Cb1.R = this;
                                    c0215Cb1.U = 9;
                                    objM = i31.l(c0215Cb1);
                                    if (objM == xu) {
                                        return xu;
                                    }
                                    c3271c11 = this;
                                    c0111Bb0 = (C0111Bb0) objM;
                                    c3271c11.getClass();
                                    jSONObjectR = n(c0111Bb0);
                                } else {
                                    boolean z7 = jSONObject.has("names") && jSONObject.optBoolean("names");
                                    c0215Cb1.R = this;
                                    c0215Cb1.U = 10;
                                    objM = i31.k(true, z7, c0215Cb1);
                                    if (objM == xu) {
                                        return xu;
                                    }
                                    c3271c11 = this;
                                    c0111Bb0 = (C0111Bb0) objM;
                                    c3271c11.getClass();
                                    jSONObjectR = n(c0111Bb0);
                                }
                            case "photos_of_person":
                                String strJ10 = AbstractC0094Ax.j("name", jSONObject);
                                c0215Cb1.R = this;
                                c0215Cb1.U = 5;
                                objM = i31.i(strJ10, c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c12 = this;
                                c3271c12.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "list_faces":
                                c0215Cb1.R = this;
                                c0215Cb1.U = 3;
                                objM = i31.e(c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c13 = this;
                                c3271c13.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            case "whose_face":
                                String str8 = AbstractC8011tn2.u(AbstractC0094Ax.j("camera", jSONObject).toLowerCase(Locale.ROOT), "back", false) ? "back" : "front";
                                c0215Cb1.R = this;
                                c0215Cb1.U = 1;
                                objM = i31.n(str8, c0215Cb1);
                                if (objM == xu) {
                                    return xu;
                                }
                                c3271c14 = this;
                                c3271c14.getClass();
                                jSONObjectR = n((C0111Bb0) objM);
                            default:
                                jSONObjectR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                        }
                    case 1:
                        c3271c14 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c14.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 2:
                        c3271c10 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c10.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 3:
                        c3271c13 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c13.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 4:
                        c3271c6 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c6.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 5:
                        c3271c12 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c12.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 6:
                        c3271c9 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c9.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 7:
                        c3271c7 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c7.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    case 8:
                        c3271c11 = c0215Cb1.R;
                        Gg3.i(objM);
                        c0111Bb0 = (C0111Bb0) objM;
                        c3271c11.getClass();
                        jSONObjectR = n(c0111Bb0);
                    case 9:
                        c3271c11 = c0215Cb1.R;
                        Gg3.i(objM);
                        c0111Bb0 = (C0111Bb0) objM;
                        c3271c11.getClass();
                        jSONObjectR = n(c0111Bb0);
                    case 10:
                        c3271c11 = c0215Cb1.R;
                        Gg3.i(objM);
                        c0111Bb0 = (C0111Bb0) objM;
                        c3271c11.getClass();
                        jSONObjectR = n(c0111Bb0);
                    case 11:
                        c3271c8 = c0215Cb1.R;
                        Gg3.i(objM);
                        c3271c8.getClass();
                        jSONObjectR = n((C0111Bb0) objM);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            case 3:
                switch (str.hashCode()) {
                    case -368957226:
                        if (str.equals("huntercode_push_github")) {
                            return q(jSONObject, interfaceC4174fU);
                        }
                        break;
                    case -133444132:
                        if (str.equals("huntercode_open")) {
                            return p(jSONObject);
                        }
                        break;
                    case -133309161:
                        if (str.equals("huntercode_task")) {
                            return s(jSONObject, interfaceC4174fU);
                        }
                        break;
                    case 284457977:
                        if (str.equals("huntercode_deploy")) {
                            return f(jSONObject, interfaceC4174fU);
                        }
                        break;
                    case 1237067689:
                        if (str.equals("huntercode_list_projects")) {
                            return o(interfaceC4174fU);
                        }
                        break;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 4:
                int iHashCode2 = str.hashCode();
                A11 a14 = (A11) this.c;
                if (iHashCode2 != -511658491) {
                    if (iHashCode2 != 1431780551) {
                        if (iHashCode2 == 1964910552 && str.equals("run_mission")) {
                            String strJ11 = AbstractC0094Ax.j("task", jSONObject);
                            String strJ12 = AbstractC0094Ax.j("skill", jSONObject);
                            String str9 = AbstractC8011tn2.o(strJ12) ? null : strJ12;
                            if (jSONObject.has("termux")) {
                                z2 = false;
                                if (jSONObject.optBoolean("termux", false)) {
                                    z3 = true;
                                }
                                if (AbstractC8011tn2.o(strJ11)) {
                                    return AbstractC0094Ax.r("success", "message", "Mission khaali hai — pehle batao poora kaam kya hai.", z2);
                                }
                                a14.getClass();
                                GD0 gd1 = MayaForegroundService.T5;
                                return a14.a.F3(strJ11, str9, z3);
                            }
                            z2 = false;
                            z3 = z2;
                            if (AbstractC8011tn2.o(strJ11)) {
                                return AbstractC0094Ax.r("success", "message", "Mission khaali hai — pehle batao poora kaam kya hai.", z2);
                            }
                            a14.getClass();
                            GD0 gd2 = MayaForegroundService.T5;
                            return a14.a.F3(strJ11, str9, z3);
                        }
                    } else if (str.equals("cancel_mission")) {
                        if (MayaForegroundService.p(a14.a)) {
                            return AbstractC0094Ax.r("success", "message", "Mission cancel kar diya.", true);
                        }
                        JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Koi mission chal hi nahi raha tha, isliye kuch roka nahi - kuch cancel bhi nahi hua. 'Cancel kar diya', 'rok diya' mat bolo, aur is tool ya background kaam ka zikr bhi mat karo. User ne 'ruko', 'bas', 'stop' bola tha to wo shayad tumhe rok raha tha: jo bol rahi thi wahin ruk jao aur uski agli baat suno. Warna uski baat ka jawab do jaise ye tool chala hi nahi.", false);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR4.put("_reason", "nothing_to_do");
                        }
                        return jSONObjectR4.put("_quiet", true);
                    }
                } else if (str.equals("mission_status")) {
                    return AbstractC0094Ax.r("success", "message", a14.d(), true);
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 5:
                if (interfaceC4174fU instanceof C0356Dk1) {
                    c0356Dk1 = (C0356Dk1) interfaceC4174fU;
                    int i5 = c0356Dk1.U;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c0356Dk1.U = i5 - Integer.MIN_VALUE;
                    } else {
                        c0356Dk1 = new C0356Dk1(this, interfaceC4174fU);
                    }
                } else {
                    c0356Dk1 = new C0356Dk1(this, interfaceC4174fU);
                }
                C0356Dk1 c0356Dk2 = c0356Dk1;
                Object objO = c0356Dk2.S;
                XU xu2 = XU.O;
                int i6 = c0356Dk2.U;
                if (i6 == 0) {
                    Gg3.i(objO);
                    if (!AbstractC2894ag3.b(str, "mute_mic")) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C8096u7 c8096u7 = new C8096u7(1, 2, null);
                    C1371Ne1 c1371Ne1 = C1371Ne1.k0;
                    c0356Dk2.R = this;
                    c0356Dk2.U = 1;
                    objO = Ki3.e0.O("mute_mic", jCurrentTimeMillis, c8096u7, c1371Ne1, (496 & 16) != 0 ? C8823wp2.l0 : null, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c0356Dk2);
                    if (objO == xu2) {
                        return xu2;
                    }
                    c3271c15 = this;
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c3271c15 = c0356Dk2.R;
                    Gg3.i(objO);
                }
                String str10 = (String) objO;
                if (AbstractC6392nk2.n(str10, AbstractC6392nk2.l0) == 2) {
                    AbstractC3806e6.c("MUTE gate not_asked");
                    if (str10 == null) {
                        str10 = "";
                    }
                    JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Mute nahi kiya - user ne mute ya mic band karne ko nahi kaha tha (suna: \"", AbstractC5868ln2.p0(60, str10), "\"). Is par kuch mat bolo: 'main mute nahi hui', 'main sun rahi hoon' jaisa kuch nahi. User ki baat ka jawab do jaise ye tool chala hi nahi. (Sirf agar tum abhi 'mute ho rahi hoon' bol chuki ho, to ek chhoti line me bas itna kaho ki mic on hai.) User sach me mute ya mic band bole tabhi ye tool call karo."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR5.put("_reason", "needs_input");
                    }
                    return jSONObjectR5.put("_quiet", true).put("_words_gate", true);
                }
                MayaForegroundService mayaForegroundService3 = ((C5930m21) c3271c15.c).a;
                C3937eb1 c3937eb2 = mayaForegroundService3.P;
                if (c3937eb2 == null) {
                    i = 2;
                } else if (mayaForegroundService3.C0 || mayaForegroundService3.e0) {
                    if (mayaForegroundService3.C0) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                } else if (mayaForegroundService3.n2()) {
                    i = 3;
                } else if (mayaForegroundService3.d0) {
                    mayaForegroundService3.C0 = true;
                    C2544Yl2 c2544Yl2 = MayaForegroundService.c7;
                    Boolean bool = Boolean.TRUE;
                    c2544Yl2.getClass();
                    c2544Yl2.j(null, bool);
                    c3937eb2.g0.K0();
                    mayaForegroundService3.V2();
                    mayaForegroundService3.I3();
                    mayaForegroundService3.J3();
                    mayaForegroundService3.Z3(R.string.system_status_muted);
                    AbstractC3806e6.c("MUTE by voice — mic handed to wake listener, session alive");
                    i = 1;
                } else {
                    i = 2;
                }
                int iC = AbstractC0094Ax.C(i);
                if (iC != 0) {
                    String str11 = "Abhi mute karne ko kuch nahi: abhi koi session nahi chal raha, main pehle se nahi sun rahi. 'Hey Maya' bolke bulana.";
                    if (iC == 1) {
                        int iC2 = AbstractC0094Ax.C(i);
                        if (iC2 != 0 && iC2 != 1) {
                            if (iC2 != 2) {
                                throw new C6288nN();
                            }
                            str11 = "Abhi mute NAHI kiya: phone pe call chal rahi hai, us dauraan mic main nahi chhod sakti. Call khatam hone ke baad bolna.";
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", str11, false);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR2.put("_reason", "nothing_to_do");
                        }
                    } else {
                        if (iC != 2) {
                            throw new C6288nN();
                        }
                        int iC3 = AbstractC0094Ax.C(i);
                        if (iC3 != 0 && iC3 != 1) {
                            if (iC3 != 2) {
                                throw new C6288nN();
                            }
                            str11 = "Abhi mute NAHI kiya: phone pe call chal rahi hai, us dauraan mic main nahi chhod sakti. Call khatam hone ke baad bolna.";
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", str11, false);
                        if (!AbstractC8011tn2.o("blocked_by_os")) {
                            jSONObjectR2.put("_reason", "blocked_by_os");
                        }
                    }
                } else {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Ok jaan, main mute ho rahi hoon 🔇 — 'Hey Maya' bolke wapas jaga lena 💕", true);
                }
                return jSONObjectR2;
            case 6:
                if (interfaceC4174fU instanceof C5978mC1) {
                    c5978mC1 = (C5978mC1) interfaceC4174fU;
                    int i7 = c5978mC1.X;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        c5978mC1.X = i7 - Integer.MIN_VALUE;
                    } else {
                        c5978mC1 = new C5978mC1(this, interfaceC4174fU);
                    }
                } else {
                    c5978mC1 = new C5978mC1(this, interfaceC4174fU);
                }
                Object objO2 = c5978mC1.V;
                XU xu3 = XU.O;
                int i8 = c5978mC1.X;
                if (i8 == 0) {
                    Gg3.i(objO2);
                    if (!AbstractC2894ag3.b(str, "switch_persona")) {
                        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    if (AbstractC0899Iq0.b(UH0.d(UH0.a, 0L, 3))) {
                        AbstractC3806e6.c("PERSONA switch refused: the user's words ask for a voice, not a persona");
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("success", false);
                        jSONObject3.put("message", "User ne kisi persona ka naam nahi liya - usne sirf AWAAZ badalne ko kaha. Persona NAHI badla, aur 'Friday ko bulaun?' ya 'Venom ko bulaun?' mat poochho. Isi persona ki awaaz badalne ke liye ABHI: run_tool(tool=\"maya_settings\", args_json='{\"action\":\"set\",\"key\":\"voice\",\"value\":\"next\"}') - value me 'next' (koi doosri awaaz), ya user ka bola hua andaaz ('sweet', 'bhaari', 'soft', 'young'), ya awaaz ka naam. Persona tabhi badlo jab user khud naam le (Friday, Venom, Jarvis, Maya) ya ladke / ladki ki awaaz maange.");
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObject3;
                        }
                        jSONObject3.put("_reason", "needs_input");
                        return jSONObject3;
                    }
                    String strOptString2 = jSONObject.optString("persona");
                    List list = AbstractC4640hC1.a;
                    String lowerCase3 = (strOptString2 == null || (string = AbstractC5868ln2.s0(strOptString2).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
                    if (lowerCase3 == null) {
                        lowerCase3 = "";
                    }
                    if (lowerCase3.length() != 0) {
                        List<UB1> list2 = AbstractC4640hC1.a;
                        Iterator it = list2.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                UB1 ub1 = (UB1) it.next();
                                if (!lowerCase3.equals(ub1.a.O)) {
                                    List list3 = ub1.d;
                                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                        Iterator it2 = list3.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                continue;
                                            } else if (AbstractC2894ag3.b((String) it2.next(), lowerCase3)) {
                                            }
                                        }
                                    }
                                }
                                enumC4104fC1 = ub1.a;
                                z4 = false;
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                for (UB1 ub2 : list2) {
                                    List list4 = ub2.d;
                                    ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(list4, i3));
                                    Iterator it3 = list4.iterator();
                                    while (it3.hasNext()) {
                                        arrayList3.add(new C5911ly1((String) it3.next(), ub2.a));
                                    }
                                    AbstractC8159uM.u(arrayList3, arrayList2);
                                    i3 = 10;
                                }
                                Iterator it4 = AbstractC6552oM.k0(arrayList2, new C9086xo1(9)).iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        C5911ly1 c5911ly1 = (C5911ly1) it4.next();
                                        String str12 = (String) c5911ly1.O;
                                        EnumC4104fC1 enumC4104fC2 = (EnumC4104fC1) c5911ly1.P;
                                        if (!AbstractC8011tn2.o(str12)) {
                                            z4 = false;
                                            if (AbstractC5868ln2.x(lowerCase3, str12, false)) {
                                                enumC4104fC1 = enumC4104fC2;
                                            }
                                        }
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                        }
                        zOptBoolean = jSONObject.optBoolean("confirmed", z4);
                        EnumC4104fC1 enumC4104fC3 = ((C6734p21) this.c).a.a3;
                        Objects.toString(enumC4104fC1);
                        Objects.toString(enumC4104fC3);
                        if (enumC4104fC1 == null) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString2, "' naam ka koi persona nahi hai. Available: Maya, Friday, Venom."), false);
                        }
                        if (enumC4104fC1 == ((C6734p21) this.c).a.a3) {
                            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC4640hC1.a(enumC4104fC1).b, " toh already yahin hai!"), true);
                        }
                        str3 = AbstractC4640hC1.a(enumC4104fC1).b;
                        if (zOptBoolean) {
                            c3271c16 = this;
                        } else {
                            C2401Xc c2401Xc = new C2401Xc(this, enumC4104fC1, null, 2);
                            C3836eC1 c3836eC1 = C3836eC1.R;
                            QA0 qa0 = new QA0(this, 26);
                            c5978mC1.R = this;
                            c5978mC1.S = enumC4104fC1;
                            c5978mC1.T = str3;
                            c5978mC1.U = zOptBoolean;
                            c5978mC1.X = 1;
                            objO2 = Ki3.e0.O("switch_persona", jCurrentTimeMillis2, c2401Xc, c3836eC1, (496 & 16) != 0 ? C8823wp2.l0 : qa0, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c5978mC1);
                            if (objO2 == xu3) {
                                return xu3;
                            }
                            c3271c16 = this;
                            str4 = str3;
                            z5 = zOptBoolean;
                        }
                        z6 = false;
                        boolean z8 = zOptBoolean;
                        str4 = str3;
                        z5 = z8;
                        if (z6) {
                            File file = AbstractC3806e6.a;
                            PU1.f("PERSONA switch on his words persona=", enumC4104fC1.O);
                        }
                        if (z5 && !z6) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("CONFIRM_REQUIRED — abhi switch mat karo. Pehle user se chhota sa poochho \"", str4, " ko bulaun?\" aur uske saaf 'haan' ka intezaar karo. Jab wo confirm kar de, tabhi switch_persona dobara call karo persona='", enumC4104fC1.O, "' aur confirmed=true ke saath."), true);
                        }
                        c6734p21 = (C6734p21) c3271c16.c;
                        EnumC4104fC1 enumC4104fC4 = c6734p21.a.a3;
                        C3937eb1 c3937eb3 = c6734p21.a.P;
                        enumC4104fC1.toString();
                        Objects.toString(enumC4104fC4);
                        if (enumC4104fC1 != c6734p21.a.a3) {
                            mayaForegroundService = c6734p21.a;
                            if (mayaForegroundService.P != null) {
                                String str13 = AbstractC4640hC1.a(enumC4104fC1).b;
                                str5 = AbstractC4640hC1.a(mayaForegroundService.a3).b;
                                synchronized (mayaForegroundService.n3) {
                                    try {
                                        ArrayList arrayList4 = mayaForegroundService.n3;
                                        arrayList = new ArrayList();
                                        for (Object obj : arrayList4) {
                                            if (!AbstractC8011tn2.u(((C3307cE) obj).b, "[", false)) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        i2 = 2;
                                        listM0 = AbstractC6552oM.m0(2, arrayList);
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (listM0.isEmpty()) {
                                    strQ = "halki si baat ho rahi thi";
                                } else {
                                    strQ = AbstractC6552oM.Q(listM0, "; ", null, null, new BY0(str5, i2), 30);
                                }
                                if (AbstractC4640hC1.b(enumC4104fC1)) {
                                    str6 = "servicePersonaFeminine";
                                } else {
                                    str6 = "servicePersonaMasculine";
                                }
                                strI2 = MayaForegroundService.I2(str6, new C5911ly1[0]);
                                if (strI2 == null) {
                                    strI2 = "";
                                }
                                String strI3 = MayaForegroundService.I2("servicePersonaSwitch", new C5911ly1("name", str13), new C5911ly1("genderRule", strI2), new C5911ly1("speaker", str5), new C5911ly1("context", strQ));
                                c6734p21.a.a3 = enumC4104fC1;
                                C2544Yl2 c2544Yl3 = MayaForegroundService.m7;
                                c2544Yl3.getClass();
                                c2544Yl3.j(null, enumC4104fC1);
                                c6734p21.a.b3 = strI3;
                                c6734p21.a.d3 = false;
                                MayaForegroundService mayaForegroundService4 = c6734p21.a;
                                mayaForegroundService4.g2 = 0;
                                sd0 = mayaForegroundService4.f2;
                                if (sd0 != null) {
                                    sd0.g(null);
                                }
                                MayaForegroundService mayaForegroundService5 = c6734p21.a;
                                mayaForegroundService5.f2 = AbstractC5030if3.f(mayaForegroundService5.O, null, 0, new C4880i61(mayaForegroundService5, null), 3);
                            }
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Theek hai, ", str4, " ko bula raha hoon..."), true);
                    }
                    z4 = false;
                    enumC4104fC1 = null;
                    zOptBoolean = jSONObject.optBoolean("confirmed", z4);
                    EnumC4104fC1 enumC4104fC5 = ((C6734p21) this.c).a.a3;
                    Objects.toString(enumC4104fC1);
                    Objects.toString(enumC4104fC5);
                    if (enumC4104fC1 == null) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString2, "' naam ka koi persona nahi hai. Available: Maya, Friday, Venom."), false);
                    }
                    if (enumC4104fC1 == ((C6734p21) this.c).a.a3) {
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC4640hC1.a(enumC4104fC1).b, " toh already yahin hai!"), true);
                    }
                    str3 = AbstractC4640hC1.a(enumC4104fC1).b;
                    if (zOptBoolean) {
                        C2401Xc c2401Xc2 = new C2401Xc(this, enumC4104fC1, null, 2);
                        C3836eC1 c3836eC2 = C3836eC1.R;
                        QA0 qa1 = new QA0(this, 26);
                        c5978mC1.R = this;
                        c5978mC1.S = enumC4104fC1;
                        c5978mC1.T = str3;
                        c5978mC1.U = zOptBoolean;
                        c5978mC1.X = 1;
                        objO2 = Ki3.e0.O("switch_persona", jCurrentTimeMillis2, c2401Xc2, c3836eC2, (496 & 16) != 0 ? C8823wp2.l0 : qa1, C8823wp2.m0, Ki3.f0, 1500L, QF2.W, c5978mC1);
                        if (objO2 == xu3) {
                            return xu3;
                        }
                        c3271c16 = this;
                        str4 = str3;
                        z5 = zOptBoolean;
                    } else {
                        c3271c16 = this;
                    }
                    z6 = false;
                    boolean z9 = zOptBoolean;
                    str4 = str3;
                    z5 = z9;
                    if (z6) {
                        File file2 = AbstractC3806e6.a;
                        PU1.f("PERSONA switch on his words persona=", enumC4104fC1.O);
                    }
                    if (z5) {
                    }
                    c6734p21 = (C6734p21) c3271c16.c;
                    EnumC4104fC1 enumC4104fC6 = c6734p21.a.a3;
                    C3937eb1 c3937eb4 = c6734p21.a.P;
                    enumC4104fC1.toString();
                    Objects.toString(enumC4104fC6);
                    if (enumC4104fC1 != c6734p21.a.a3) {
                        mayaForegroundService = c6734p21.a;
                        if (mayaForegroundService.P != null) {
                            String str14 = AbstractC4640hC1.a(enumC4104fC1).b;
                            str5 = AbstractC4640hC1.a(mayaForegroundService.a3).b;
                            synchronized (mayaForegroundService.n3) {
                                ArrayList arrayList5 = mayaForegroundService.n3;
                                arrayList = new ArrayList();
                                while (r3.hasNext()) {
                                    if (!AbstractC8011tn2.u(((C3307cE) obj).b, "[", false)) {
                                        arrayList.add(obj);
                                    }
                                }
                                i2 = 2;
                                listM0 = AbstractC6552oM.m0(2, arrayList);
                                if (listM0.isEmpty()) {
                                    strQ = "halki si baat ho rahi thi";
                                } else {
                                    strQ = AbstractC6552oM.Q(listM0, "; ", null, null, new BY0(str5, i2), 30);
                                }
                                if (AbstractC4640hC1.b(enumC4104fC1)) {
                                    str6 = "servicePersonaFeminine";
                                } else {
                                    str6 = "servicePersonaMasculine";
                                }
                                strI2 = MayaForegroundService.I2(str6, new C5911ly1[0]);
                                if (strI2 == null) {
                                    strI2 = "";
                                }
                                String strI4 = MayaForegroundService.I2("servicePersonaSwitch", new C5911ly1("name", str14), new C5911ly1("genderRule", strI2), new C5911ly1("speaker", str5), new C5911ly1("context", strQ));
                                c6734p21.a.a3 = enumC4104fC1;
                                C2544Yl2 c2544Yl4 = MayaForegroundService.m7;
                                c2544Yl4.getClass();
                                c2544Yl4.j(null, enumC4104fC1);
                                c6734p21.a.b3 = strI4;
                                c6734p21.a.d3 = false;
                                MayaForegroundService mayaForegroundService6 = c6734p21.a;
                                mayaForegroundService6.g2 = 0;
                                sd0 = mayaForegroundService6.f2;
                                if (sd0 != null) {
                                    sd0.g(null);
                                }
                                MayaForegroundService mayaForegroundService7 = c6734p21.a;
                                mayaForegroundService7.f2 = AbstractC5030if3.f(mayaForegroundService7.O, null, 0, new C4880i61(mayaForegroundService7, null), 3);
                            }
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Theek hai, ", str4, " ko bula raha hoon..."), true);
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z5 = c5978mC1.U;
                str4 = c5978mC1.T;
                enumC4104fC1 = c5978mC1.S;
                c3271c16 = c5978mC1.R;
                Gg3.i(objO2);
                if (((Boolean) objO2).booleanValue()) {
                    z6 = true;
                } else {
                    String str15 = str4;
                    zOptBoolean = z5;
                    str3 = str15;
                    z6 = false;
                    boolean z10 = zOptBoolean;
                    str4 = str3;
                    z5 = z10;
                }
                if (z6) {
                    File file3 = AbstractC3806e6.a;
                    PU1.f("PERSONA switch on his words persona=", enumC4104fC1.O);
                }
                if (z5) {
                }
                c6734p21 = (C6734p21) c3271c16.c;
                EnumC4104fC1 enumC4104fC7 = c6734p21.a.a3;
                C3937eb1 c3937eb5 = c6734p21.a.P;
                enumC4104fC1.toString();
                Objects.toString(enumC4104fC7);
                if (enumC4104fC1 != c6734p21.a.a3) {
                    mayaForegroundService = c6734p21.a;
                    if (mayaForegroundService.P != null) {
                        String str16 = AbstractC4640hC1.a(enumC4104fC1).b;
                        str5 = AbstractC4640hC1.a(mayaForegroundService.a3).b;
                        synchronized (mayaForegroundService.n3) {
                            ArrayList arrayList6 = mayaForegroundService.n3;
                            arrayList = new ArrayList();
                            while (r3.hasNext()) {
                                if (!AbstractC8011tn2.u(((C3307cE) obj).b, "[", false)) {
                                    arrayList.add(obj);
                                }
                            }
                            i2 = 2;
                            listM0 = AbstractC6552oM.m0(2, arrayList);
                            if (listM0.isEmpty()) {
                                strQ = "halki si baat ho rahi thi";
                            } else {
                                strQ = AbstractC6552oM.Q(listM0, "; ", null, null, new BY0(str5, i2), 30);
                            }
                            if (AbstractC4640hC1.b(enumC4104fC1)) {
                                str6 = "servicePersonaFeminine";
                            } else {
                                str6 = "servicePersonaMasculine";
                            }
                            strI2 = MayaForegroundService.I2(str6, new C5911ly1[0]);
                            if (strI2 == null) {
                                strI2 = "";
                            }
                            String strI5 = MayaForegroundService.I2("servicePersonaSwitch", new C5911ly1("name", str16), new C5911ly1("genderRule", strI2), new C5911ly1("speaker", str5), new C5911ly1("context", strQ));
                            c6734p21.a.a3 = enumC4104fC1;
                            C2544Yl2 c2544Yl5 = MayaForegroundService.m7;
                            c2544Yl5.getClass();
                            c2544Yl5.j(null, enumC4104fC1);
                            c6734p21.a.b3 = strI5;
                            c6734p21.a.d3 = false;
                            MayaForegroundService mayaForegroundService8 = c6734p21.a;
                            mayaForegroundService8.g2 = 0;
                            sd0 = mayaForegroundService8.f2;
                            if (sd0 != null) {
                                sd0.g(null);
                            }
                            MayaForegroundService mayaForegroundService9 = c6734p21.a;
                            mayaForegroundService9.f2 = AbstractC5030if3.f(mayaForegroundService9.O, null, 0, new C4880i61(mayaForegroundService9, null), 3);
                        }
                    }
                }
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Theek hai, ", str4, " ko bula raha hoon..."), true);
            case 7:
                int iHashCode3 = str.hashCode();
                if (iHashCode3 != -2003538496) {
                    C7324rE0 c7324rE0 = C4503gh1.k;
                    if (iHashCode3 != -1021591666) {
                        if (iHashCode3 == 2008225558 && str.equals("research_status")) {
                            return AbstractC0094Ax.r("success", "message", c7324rE0.w(((A11) this.c).a.getApplicationContext()).m(), true);
                        }
                    } else if (str.equals("deep_research")) {
                        String strJ13 = AbstractC0094Ax.j("topic", jSONObject);
                        if (AbstractC8011tn2.o(strJ13)) {
                            return AbstractC0094Ax.r("success", "message", "Kis cheez pe research karni hai, wo to batao 🥺", false);
                        }
                        A11 a15 = (A11) this.c;
                        boolean zOptBoolean4 = jSONObject.optBoolean("deep", false);
                        boolean zOptBoolean5 = jSONObject.optBoolean("show_on_board", true);
                        C4176fU1 c4176fU1 = a15.a.I1;
                        if (c4176fU1 == null) {
                            return AbstractC0094Ax.r("success", "message", "Abhi session ready nahi hai — ek sec baad try karo.", false);
                        }
                        if (c4176fU1.e()) {
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Ek research pehle se chal rahi hai — dobara start nahi ki. ", c7324rE0.w(a15.a.getApplicationContext()).m()), false);
                        }
                        BW0 bw0 = a15.a.Q1;
                        if (bw0 != null && bw0.j()) {
                            return AbstractC0094Ax.r("success", "message", "Abhi marketing ka kaam chal raha hai — pehle wo khatam hone do, phir research chalati hoon.", false);
                        }
                        a15.a.O1 = zOptBoolean5;
                        C2544Yl2 c2544Yl6 = MayaForegroundService.T6;
                        C3004b6 c3004b6 = new C3004b6(1, 48, "Research: ".concat(AbstractC5868ln2.p0(48, strJ13)), "Research shuru…", Q50.O);
                        c2544Yl6.getClass();
                        c2544Yl6.j(null, c3004b6);
                        if (!c4176fU1.e()) {
                            if (c4176fU1.b.l()) {
                                c4176fU1.h = AbstractC5030if3.f(c4176fU1.a, null, 0, new C3373cU1(c4176fU1, strJ13, zOptBoolean4, null), 3);
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Research shuru kar di — ", zOptBoolean4 ? "gehri" : "normal", " wali. 3-8 minute lagenge, background me chalti rahegi. Tum baat karte raho, done hote hi main khud bata dungi. Beech me research_status se poochh sakti ho."), true);
                            }
                            c4176fU1.g.i(Boolean.FALSE, strJ13, "Research ke liye sub-agent brain chahiye — Gemini key Settings me daal do.");
                        }
                        return AbstractC0094Ax.r("success", "message", "Research shuru nahi ho paayi — sub-agent brain (Gemini key ya custom provider) check karo.", false);
                    }
                } else if (str.equals("cancel_research")) {
                    A11 a16 = (A11) this.c;
                    C4176fU1 c4176fU2 = a16.a.I1;
                    if (c4176fU2 == null || !c4176fU2.e()) {
                        JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Koi research chal hi nahi raha tha, isliye kuch roka nahi - kuch cancel bhi nahi hua. 'Cancel kar diya', 'rok diya' mat bolo, aur is tool ya background kaam ka zikr bhi mat karo. User ne 'ruko', 'bas', 'stop' bola tha to wo shayad tumhe rok raha tha: jo bol rahi thi wahin ruk jao aur uski agli baat suno. Warna uski baat ka jawab do jaise ye tool chala hi nahi.", false);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR6.put("_reason", "nothing_to_do");
                        }
                        return jSONObjectR6.put("_quiet", true);
                    }
                    C2020Tk2 c2020Tk2 = c4176fU2.h;
                    if (c2020Tk2 != null) {
                        c2020Tk2.g(null);
                    }
                    c4176fU2.h = null;
                    String str17 = c4176fU2.i;
                    if (str17 != null) {
                        c4176fU2.d.d(str17, "cancelled", "User ne cancel kiya.");
                    }
                    c4176fU2.i = null;
                    AbstractC5030if3.f(a16.a.O, null, 0, new A61((C3004b6) MayaForegroundService.T6.getValue(), null), 3);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("success", true);
                    jSONObject4.put("message", "Research rok di.");
                    return jSONObject4;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 8:
                return g(str, jSONObject, interfaceC4174fU);
            case 9:
                return h(str, jSONObject, interfaceC4174fU);
            case 10:
                return i(str, jSONObject, interfaceC4174fU);
            case 11:
                return j(str, jSONObject, interfaceC4174fU);
            case 12:
                return k(str, jSONObject, interfaceC4174fU);
            case TYPE_UINT32_VALUE:
                return l(str, jSONObject, interfaceC4174fU);
            case TYPE_ENUM_VALUE:
                return m(str, jSONObject, interfaceC4174fU);
            default:
                int iHashCode4 = str.hashCode();
                C7057qE0 c7057qE0 = (C7057qE0) this.c;
                switch (iHashCode4) {
                    case -1853497084:
                        if (str.equals("close_whiteboard")) {
                            c7057qE0.getClass();
                            C2544Yl2 c2544Yl7 = MayaForegroundService.e7;
                            Boolean bool2 = Boolean.FALSE;
                            c2544Yl7.getClass();
                            c2544Yl7.j(null, bool2);
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("success", true);
                            jSONObject5.put("message", "Whiteboard band kar diya.");
                            return jSONObject5;
                        }
                        break;
                    case -859372798:
                        if (str.equals("draw_on_whiteboard")) {
                            String strOptString3 = jSONObject.optString("content");
                            if (AbstractC8011tn2.o(strOptString3)) {
                                return AbstractC0094Ax.r("success", "message", "Board pe likhne ke liye content chahiye.", false);
                            }
                            boolean zOptBoolean6 = jSONObject.optBoolean("append", false);
                            c7057qE0.getClass();
                            int iX = C7057qE0.x(strOptString3, zOptBoolean6);
                            return iX > 0 ? AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("Board pe likh diya, par board pe tasveer nahi banti: tasveer wali ", iX, " line nahi bani. User se mat kehna ki board pe tasveer hai. Tasveer chahiye to abhi generate_image call karo."), true) : AbstractC0094Ax.r("success", "message", "Board pe likh diya.", true);
                        }
                        break;
                    case 1571484047:
                        if (str.equals("clear_whiteboard")) {
                            c7057qE0.getClass();
                            C2544Yl2 c2544Yl8 = MayaForegroundService.g7;
                            C8730wU2 c8730wU2 = new C8730wU2();
                            c2544Yl8.getClass();
                            c2544Yl8.j(null, c8730wU2);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("success", true);
                            jSONObject6.put("message", "Board saaf kar diya.");
                            return jSONObject6;
                        }
                        break;
                    case 2141294962:
                        if (str.equals("open_whiteboard")) {
                            c7057qE0.getClass();
                            C2544Yl2 c2544Yl9 = MayaForegroundService.e7;
                            Boolean bool3 = Boolean.TRUE;
                            c2544Yl9.getClass();
                            c2544Yl9.j(null, bool3);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("success", true);
                            jSONObject7.put("message", "Whiteboard khol diya.");
                            return jSONObject7;
                        }
                        break;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                return AbstractC6820pM.i(C7854tC2.a("run_agent_task"), C7854tC2.a("cancel_agent_task"), C7854tC2.a("guide_task"));
            case 1:
                return AbstractC6820pM.i(C7854tC2.a("start_commentary"), C7854tC2.a("stop_commentary"));
            case 2:
                return AbstractC6820pM.i(C7854tC2.a("whose_face"), C7854tC2.a("enroll_face"), C7854tC2.a("who_is_in_photo"), C7854tC2.a("photos_of_person"), C7854tC2.a("copy_photos_to_folder"), C7854tC2.a("share_photo_with_everyone_in_it"), C7854tC2.a("watchman_mode"), C7854tC2.a("list_faces"), C7854tC2.a("forget_face"));
            case 3:
                return AbstractC6820pM.i(C7854tC2.a("huntercode_task"), C7854tC2.a("huntercode_list_projects"), C7854tC2.a("huntercode_open"), C7854tC2.a("huntercode_push_github"), C7854tC2.a("huntercode_deploy"));
            case 4:
                return AbstractC6820pM.i(C7854tC2.a("run_mission"), C7854tC2.a("mission_status"), C7854tC2.a("cancel_mission"));
            case 5:
                return Collections.singletonList(C7854tC2.a("mute_mic"));
            case 6:
                return Collections.singletonList(C7854tC2.a("switch_persona"));
            case 7:
                return AbstractC6820pM.i(C7854tC2.a("deep_research"), C7854tC2.a("research_status"), C7854tC2.a("cancel_research"));
            case 8:
                return AbstractC6820pM.i(C7854tC2.a("add_rule"), C7854tC2.a("update_rule"), C7854tC2.a("delete_rule"), C7854tC2.a("list_rules"));
            case 9:
                return AbstractC6820pM.i(C7854tC2.a("read_screen_text"), C7854tC2.a("start_screen_share"), C7854tC2.a("stop_screen_share"));
            case 10:
                return AbstractC6820pM.i(C7854tC2.a("write_video_script"), C7854tC2.a("script_status"), C7854tC2.a("save_script_to_notes"), C7854tC2.a("cancel_script"));
            case 11:
                return Collections.singletonList(C7854tC2.a("take_selfie"));
            case 12:
                return AbstractC6820pM.i(C7854tC2.a("analyze_stock"), C7854tC2.a("scan_watchlist"), C7854tC2.a("review_portfolio"), C7854tC2.a("analysis_status"), C7854tC2.a("cancel_analysis"));
            case TYPE_UINT32_VALUE:
                return Collections.singletonList(C7854tC2.a("reply_to_voice_note"));
            case TYPE_ENUM_VALUE:
                return AbstractC6820pM.i(C7854tC2.a("whatsapp_handle_chat"), C7854tC2.a("whatsapp_stop_handling"));
            default:
                return AbstractC6820pM.i(C7854tC2.a("open_whiteboard"), C7854tC2.a("close_whiteboard"), C7854tC2.a("draw_on_whiteboard"), C7854tC2.a("clear_whiteboard"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5385k02 c5385k02;
        C3271c6 c3271c6;
        Object nu1;
        Object nu2;
        if (interfaceC4174fU instanceof C5385k02) {
            c5385k02 = (C5385k02) interfaceC4174fU;
            int i = c5385k02.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5385k02.U = i - Integer.MIN_VALUE;
            } else {
                c5385k02 = new C5385k02(this, interfaceC4174fU);
            }
        } else {
            c5385k02 = new C5385k02(this, interfaceC4174fU);
        }
        Object objA = c5385k02.S;
        Object obj = XU.O;
        int i2 = c5385k02.U;
        if (i2 == 0) {
            Gg3.i(objA);
            C5482kM1 c5482kM1 = C5482kM1.a;
            C4956iO1 c4956iO1 = new C4956iO1(this, 5);
            c5385k02.R = this;
            c5385k02.U = 1;
            objA = c5482kM1.a(c4956iO1, C5214jM1.W, c5385k02);
            if (objA == obj) {
                return obj;
            }
            c3271c6 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3271c6 = c5385k02.R;
            Gg3.i(objA);
        }
        EnumC4680hM1 enumC4680hM1 = (EnumC4680hM1) objA;
        File file = AbstractC3806e6.a;
        AbstractC3806e6.c("SCREEN consent verdict=".concat(enumC4680hM1.name().toLowerCase(Locale.ROOT)));
        int iOrdinal = enumC4680hM1.ordinal();
        if (iOrdinal == 0) {
            return AbstractC0094Ax.r("success", "message", C5482kM1.b(enumC4680hM1, ""), true);
        }
        if (iOrdinal == 1) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", C5482kM1.b(enumC4680hM1, ""), false);
            if (AbstractC8011tn2.o("blocked_by_policy")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "blocked_by_policy");
            return jSONObjectR;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", C5482kM1.b(enumC4680hM1, ""), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "error");
                return jSONObjectR2;
            }
            if (iOrdinal != 4) {
                throw new C6288nN();
            }
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", C5482kM1.b(enumC4680hM1, ""), false);
            if (AbstractC8011tn2.o("needs_permission")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "needs_permission");
            return jSONObjectR3;
        }
        C5482kM1 c5482kM2 = C5482kM1.a;
        MayaForegroundService mayaForegroundService = (MayaForegroundService) ((C2942as0) c3271c6.c).b;
        try {
            nu1 = Boolean.valueOf(Settings.canDrawOverlays(mayaForegroundService));
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj2 = Boolean.TRUE;
        if (nu1 instanceof NU1) {
            nu1 = obj2;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        try {
            List list = AbstractC8280uo.a;
            nu2 = AbstractC8280uo.c(mayaForegroundService.getApplicationContext());
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        Object obj3 = EnumC8012to.R;
        if (nu2 instanceof NU1) {
            nu2 = obj3;
        }
        JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", C5482kM1.b(enumC4680hM1, (zBooleanValue ? "" : " Ya phone ki Settings me Maya ko 'Display over other apps' ki permission de do, tab ye dialog background se bhi aa jayega.").concat(AbstractC8280uo.a((EnumC8012to) nu2))), false);
        if (AbstractC8011tn2.o("blocked_by_os")) {
            return jSONObjectR4;
        }
        jSONObjectR4.put("_reason", "blocked_by_os");
        return jSONObjectR4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object f(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8573vu0 c8573vu0;
        String strE;
        if (interfaceC4174fU instanceof C8573vu0) {
            c8573vu0 = (C8573vu0) interfaceC4174fU;
            int i = c8573vu0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8573vu0.T = i - Integer.MIN_VALUE;
            } else {
                c8573vu0 = new C8573vu0(this, interfaceC4174fU);
            }
        } else {
            c8573vu0 = new C8573vu0(this, interfaceC4174fU);
        }
        Object objC = c8573vu0.R;
        XU xu = XU.O;
        int i2 = c8573vu0.T;
        if (i2 == 0) {
            Gg3.i(objC);
            String strOptString = jSONObject.optString("name");
            if (AbstractC8011tn2.o(strOptString)) {
                return AbstractC0094Ax.r("success", "message", "Deploy ke liye project name chahiye.", false);
            }
            c8573vu0.T = 1;
            objC = ((C8305uu0) this.c).c(strOptString, c8573vu0);
            if (objC == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objC);
        }
        C5090iu0 c5090iu0 = (C5090iu0) objC;
        if (!c5090iu0.a) {
            String str = c5090iu0.e;
            if (str == null) {
                str = "Deploy fail ho gaya.";
            }
            return AbstractC0094Ax.r("success", "message", str, false);
        }
        String str2 = c5090iu0.b;
        if (AbstractC8011tn2.o(str2)) {
            str2 = "Deploy ho gaya.";
        }
        String str3 = c5090iu0.d;
        if (str3 == null || (strE = AbstractC6079mb1.e(" (", str3, ")")) == null) {
            strE = "";
        }
        return AbstractC0094Ax.r("success", "message", ((Object) str2) + strE, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object o(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C8841wu0 c8841wu0;
        if (interfaceC4174fU instanceof C8841wu0) {
            c8841wu0 = (C8841wu0) interfaceC4174fU;
            int i = c8841wu0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8841wu0.T = i - Integer.MIN_VALUE;
            } else {
                c8841wu0 = new C8841wu0(this, interfaceC4174fU);
            }
        } else {
            c8841wu0 = new C8841wu0(this, interfaceC4174fU);
        }
        Object objG = c8841wu0.R;
        XU xu = XU.O;
        int i2 = c8841wu0.T;
        if (i2 == 0) {
            Gg3.i(objG);
            C8305uu0 c8305uu0 = (C8305uu0) this.c;
            if (!c8305uu0.f()) {
                return AbstractC0094Ax.r("success", "message", "HunterCode ek optional app hai aur install nahi hai. Maya ke apne projects dekhne hain to `list_websites` bolo.", false);
            }
            c8841wu0.T = 1;
            objG = c8305uu0.g(c8841wu0);
            if (objG == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objG);
        }
        List list = (List) objG;
        return AbstractC0094Ax.r("success", "message", list.isEmpty() ? "Abhi koi HunterCode project nahi hai." : "HunterCode projects: ".concat(AbstractC6552oM.Q(list, ", ", null, null, null, 62)), true);
    }

    public JSONObject p(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("prompt");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = null;
        }
        String strOptString2 = jSONObject.optString("project");
        if (AbstractC8011tn2.o(strOptString2)) {
            strOptString2 = null;
        }
        String strOptString3 = jSONObject.optString("mode");
        if (AbstractC8011tn2.o(strOptString3)) {
            strOptString3 = "agent";
        }
        Context context = ((C8305uu0) this.c).a;
        try {
            Intent intentAddFlags = new Intent("com.huntercode.mobile.action.RUN_TASK").setPackage("com.huntercode.mobile").addFlags(268435456);
            if (strOptString != null) {
                if (!(!AbstractC8011tn2.o(strOptString))) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    intentAddFlags.putExtra("prompt", strOptString);
                }
            }
            if (strOptString2 != null) {
                if (!(!AbstractC8011tn2.o(strOptString2))) {
                    strOptString2 = null;
                }
                if (strOptString2 != null) {
                    intentAddFlags.putExtra("project", strOptString2);
                }
            }
            intentAddFlags.putExtra("mode", strOptString3);
            if (intentAddFlags.resolveActivity(context.getPackageManager()) == null) {
                Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.huntercode.mobile");
                Intent intentAddFlags2 = launchIntentForPackage != null ? launchIntentForPackage.addFlags(268435456) : null;
                if (intentAddFlags2 != null) {
                    context.startActivity(intentAddFlags2);
                }
                return AbstractC0094Ax.r("success", "message", "HunterCode khul nahi payi (optional app hai, shayad install nahi hai). Kaam main khud kar sakti hoon — `create_website` ya `create_code_project` use karo.", false);
            }
            context.startActivity(intentAddFlags);
            return AbstractC0094Ax.r("success", "message", "HunterCode khol diya.", true);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object q(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9109xu0 c9109xu0;
        String strE;
        if (interfaceC4174fU instanceof C9109xu0) {
            c9109xu0 = (C9109xu0) interfaceC4174fU;
            int i = c9109xu0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9109xu0.T = i - Integer.MIN_VALUE;
            } else {
                c9109xu0 = new C9109xu0(this, interfaceC4174fU);
            }
        } else {
            c9109xu0 = new C9109xu0(this, interfaceC4174fU);
        }
        C9109xu0 c9109xu1 = c9109xu0;
        Object objI = c9109xu1.R;
        XU xu = XU.O;
        int i2 = c9109xu1.T;
        if (i2 == 0) {
            Gg3.i(objI);
            String strOptString = jSONObject.optString("owner");
            String strOptString2 = jSONObject.optString("repo");
            if (AbstractC8011tn2.o(strOptString) || AbstractC8011tn2.o(strOptString2)) {
                return AbstractC0094Ax.r("success", "message", "GitHub owner aur repo dono chahiye.", false);
            }
            String strOptString3 = jSONObject.optString("branch");
            if (AbstractC8011tn2.o(strOptString3)) {
                strOptString3 = "main";
            }
            String str = strOptString3;
            String strOptString4 = jSONObject.optString("message");
            if (AbstractC8011tn2.o(strOptString4)) {
                strOptString4 = "Update from Maya";
            }
            String str2 = strOptString4;
            boolean zOptBoolean = jSONObject.has("create_if_missing") ? jSONObject.optBoolean("create_if_missing") : true;
            c9109xu1.T = 1;
            objI = ((C8305uu0) this.c).i(c9109xu1, strOptString, strOptString2, str, str2, zOptBoolean);
            if (objI == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objI);
        }
        C5090iu0 c5090iu0 = (C5090iu0) objI;
        if (!c5090iu0.a) {
            String str3 = c5090iu0.e;
            if (str3 == null) {
                str3 = "Push fail ho gaya.";
            }
            return AbstractC0094Ax.r("success", "message", str3, false);
        }
        String str4 = c5090iu0.b;
        if (AbstractC8011tn2.o(str4)) {
            str4 = "GitHub pe push ho gaya.";
        }
        String str5 = c5090iu0.d;
        if (str5 == null || (strE = AbstractC6079mb1.e(" (", str5, ")")) == null) {
            strE = "";
        }
        return AbstractC0094Ax.r("success", "message", ((Object) str4) + strE, true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object r(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5653l02 c5653l02;
        if (interfaceC4174fU instanceof C5653l02) {
            c5653l02 = (C5653l02) interfaceC4174fU;
            int i = c5653l02.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5653l02.T = i - Integer.MIN_VALUE;
            } else {
                c5653l02 = new C5653l02(this, interfaceC4174fU);
            }
        } else {
            c5653l02 = new C5653l02(this, interfaceC4174fU);
        }
        Object objA = c5653l02.R;
        XU xu = XU.O;
        int i2 = c5653l02.T;
        if (i2 == 0) {
            Gg3.i(objA);
            C3775e c3775e = C3775e.a;
            c5653l02.T = 1;
            objA = C3775e.a.a(2500L, c5653l02);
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
            C3775e c3775e2 = C3775e.a;
            String strF = C3775e.f();
            Context context = MayaApplication.O;
            String strK = C3775e.k(C3775e.l(MayaApplication.O));
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
            if (!AbstractC8011tn2.o(strK)) {
                jSONObjectR.put("_reason", strK);
            }
            return jSONObjectR;
        }
        C8476vY0 c8476vY0F = mayaAccessibilityService.F();
        File file = AbstractC3806e6.a;
        String str = c8476vY0F.a;
        int length = str.length();
        String strJ = mayaAccessibilityService.J();
        StringBuilder sbH = AbstractC6079mb1.h("SCREEN text chars=", length, " shown=");
        sbH.append(c8476vY0F.b);
        sbH.append(" tree=");
        int i3 = c8476vY0F.c;
        sbH.append(i3);
        sbH.append(" pkg=");
        sbH.append(strJ);
        AbstractC3806e6.c(sbH.toString());
        if (AbstractC8011tn2.o(str) && 1 <= i3 && i3 < 4) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.c(i3, "Is screen ka text accessibility se nahi padha ja sakta (poori tree me sirf ", " node) - screen khaali nahi hai, app use chhupata hai. Padhna ho to screen dekho (screen share ka frame / start_screen_share). ", AbstractC6079mb1.e("Kaam phir bhi hota hai: (1) screen DEKHO - screen share chalu ho to uska taaza frame, warna start_screen_share; (2) jo button/field dikhe us pe tap_coordinates(x, y, space='image'); ", mayaAccessibilityService.s().a() ? "(3) likhna ho to field pe tap karke keyboard khulne do, phir type_text - wo keyboard wale field me seedha likh deti hai. " : "(3) is phone pe chhupe field me type nahi hota: likhna ho to write_clipboard se text copy karo aur user se field pe Paste karwao. ", "User ko 'kuch nahi dikh raha' ya 'button nahi mila' MAT bolo.")), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        if (!AbstractC8011tn2.o(str)) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Text currently on screen (only what is visible right now):\n", AbstractC5868ln2.p0(4000, str), str.length() > 4000 ? "\n[Screen pe isse zyada text hai — neeche ka padhne ke liye scroll_screen('down') karke dobara padho.]" : ""), true);
        }
        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is screen pe padhne layak koi text nahi mila (shayad game, video, photo, ya app text ko tasveer ki tarah dikhata hai). Dekhna ho to start_screen_share se dekho.", false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR3.put("_reason", "nothing_to_do");
        }
        return jSONObjectR3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object s(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9377yu0 c9377yu0;
        if (interfaceC4174fU instanceof C9377yu0) {
            c9377yu0 = (C9377yu0) interfaceC4174fU;
            int i = c9377yu0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9377yu0.T = i - Integer.MIN_VALUE;
            } else {
                c9377yu0 = new C9377yu0(this, interfaceC4174fU);
            }
        } else {
            c9377yu0 = new C9377yu0(this, interfaceC4174fU);
        }
        Object objK = c9377yu0.R;
        XU xu = XU.O;
        int i2 = c9377yu0.T;
        if (i2 == 0) {
            Gg3.i(objK);
            String strOptString = jSONObject.optString("prompt");
            if (AbstractC8011tn2.o(strOptString)) {
                return AbstractC0094Ax.r("success", "message", "Coding task ke liye prompt chahiye.", false);
            }
            if (jSONObject.has("watch") ? jSONObject.optBoolean("watch") : true) {
                return p(jSONObject);
            }
            String strOptString2 = jSONObject.optString("project");
            if (AbstractC8011tn2.o(strOptString2)) {
                strOptString2 = null;
            }
            String strOptString3 = jSONObject.optString("mode");
            if (AbstractC8011tn2.o(strOptString3)) {
                strOptString3 = "agent";
            }
            c9377yu0.T = 1;
            objK = ((C8305uu0) this.c).k(strOptString, strOptString2, strOptString3, c9377yu0);
            if (objK == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objK);
        }
        C5090iu0 c5090iu0 = (C5090iu0) objK;
        if (!c5090iu0.a) {
            String str = c5090iu0.e;
            if (str == null) {
                str = "Coding task fail ho gaya.";
            }
            return AbstractC0094Ax.r("success", "message", str, false);
        }
        StringBuilder sb = new StringBuilder();
        String str2 = c5090iu0.c;
        if (!AbstractC8011tn2.o(str2)) {
            sb.append("\n[changes] ".concat(str2));
        }
        String str3 = c5090iu0.d;
        if (str3 != null) {
            sb.append("\n[url] ".concat(str3));
        }
        String string = sb.toString();
        String str4 = c5090iu0.b;
        if (AbstractC8011tn2.o(str4)) {
            str4 = "Ho gaya.";
        }
        return AbstractC0094Ax.r("success", "message", ((Object) str4) + string, true);
    }

    public C3271c6(C7057qE0 c7057qE0) {
        this.a = 15;
        this.c = c7057qE0;
        this.b = AbstractC6820pM.i("open_whiteboard", "close_whiteboard", "draw_on_whiteboard", "clear_whiteboard");
    }

    public C3271c6(C5930m21 c5930m21, byte b) {
        this.a = 5;
        this.c = c5930m21;
        this.b = Collections.singletonList("mute_mic");
    }

    public C3271c6(I31 i31) {
        this.a = 2;
        this.c = i31;
        this.b = AbstractC6820pM.i("whose_face", "enroll_face", "list_faces", "forget_face", "who_is_in_photo", "photos_of_person", "watchman_mode", "copy_photos_to_folder", "share_photo_with_everyone_in_it");
    }

    public C3271c6(C6734p21 c6734p21) {
        this.a = 14;
        this.c = c6734p21;
        this.b = AbstractC6820pM.i("whatsapp_handle_chat", "whatsapp_stop_handling");
    }

    public C3271c6(A11 a11, int i) {
        this.a = 11;
        this.c = a11;
        this.b = Collections.singletonList("take_selfie");
    }

    public C3271c6(C6734p21 c6734p21, byte b) {
        this.a = 6;
        this.c = c6734p21;
        this.b = Collections.singletonList("switch_persona");
    }

    public C3271c6(C5930m21 c5930m21) {
        this.a = 1;
        this.c = c5930m21;
        this.b = AbstractC6820pM.i("start_commentary", "stop_commentary");
    }

    public C3271c6(A11 a11, byte b) {
        this.a = 4;
        this.c = a11;
        this.b = AbstractC6820pM.i("run_mission", "mission_status", "cancel_mission");
    }

    public C3271c6(A11 a11, char c) {
        this.a = 7;
        this.c = a11;
        this.b = AbstractC6820pM.i("deep_research", "research_status", "cancel_research");
    }

    public C3271c6(A11 a11) {
        this.a = 0;
        this.c = a11;
        this.b = AbstractC6820pM.i("run_agent_task", "cancel_agent_task", "guide_task");
    }

    public C3271c6(Context context) {
        this.a = 3;
        this.c = new C8305uu0(context);
        this.b = AbstractC6820pM.i("huntercode_task", "huntercode_list_projects", "huntercode_open", "huntercode_push_github", "huntercode_deploy");
    }

    public C3271c6(C6734p21 c6734p21, int i) {
        this.a = 12;
        this.c = c6734p21;
        this.b = AbstractC6820pM.i("analyze_stock", "scan_watchlist", "review_portfolio", "analysis_status", "cancel_analysis");
    }

    public C3271c6(A11 a11, short s) {
        this.a = 13;
        this.c = a11;
        this.b = Collections.singletonList("reply_to_voice_note");
    }

    public C3271c6(C6734p21 c6734p21, char c) {
        this.a = 10;
        this.c = c6734p21;
        this.b = AbstractC6820pM.i("write_video_script", "script_status", "save_script_to_notes", "cancel_script");
    }

    public C3271c6(C2942as0 c2942as0) {
        this.a = 9;
        this.c = c2942as0;
        this.b = AbstractC6820pM.i("read_screen_text", "start_screen_share", "stop_screen_share");
    }
}
