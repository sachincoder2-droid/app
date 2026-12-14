package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: oL0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6549oL0 implements InterfaceC3035bC2 {
    public static final SimpleDateFormat f = new SimpleDateFormat("EEE d MMM", Locale.ENGLISH);
    public static final List g = AbstractC6820pM.i("com.whatsapp", "com.whatsapp.w4b");
    public final C6734p21 a;
    public final Context b;
    public final C3208br2 c = new C3208br2(new C3069bL0(this, 0));
    public final C3208br2 d = new C3208br2(new C3069bL0(this, 1));
    public final ArrayList e;

    public C6549oL0(C6734p21 c6734p21, Context context) {
        this.a = c6734p21;
        this.b = context;
        List listI = AbstractC6820pM.i(C7854tC2.a("manage_leads"), C7854tC2.a("lead_followup"), C7854tC2.a("send_lead_message"), C7854tC2.a("message_template"), C7854tC2.a("draft_review_reply"));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).getString("name"));
        }
        this.e = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022b  */
    /* JADX WARN: Code duplicated, block: B:104:0x0237  */
    /* JADX WARN: Code duplicated, block: B:106:0x023b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    public static JK0 d(JK0 jk0, String str) {
        String str2;
        String strP0;
        StringBuilder sb;
        int length;
        int i;
        char cCharAt;
        JK0 jk0A = jk0;
        for (C5911ly1 c5911ly1 : AbstractC6369nf3.g(str)) {
            String str3 = (String) c5911ly1.O;
            String strP1 = AbstractC5868ln2.p0(160, AbstractC6369nf3.f((String) c5911ly1.P));
            String strReplace = AbstractC5868ln2.s0(str3).toString().toLowerCase(Locale.ROOT).replace('_', ' ');
            switch (strReplace.hashCode()) {
                case -2076650431:
                    str2 = strP1;
                    if (strReplace.equals("timeline")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                    }
                    break;
                case -1378177211:
                    if (strReplace.equals("budget")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, strP1, null, null, null, null, 0L, 0L, 0L, 0L, 0, 130943);
                    }
                    break;
                case -1068855134:
                    if (strReplace.equals("mobile")) {
                        sb = new StringBuilder();
                        length = strP1.length();
                        i = 0;
                        while (i < length) {
                            String str4 = strP1;
                            cCharAt = str4.charAt(i);
                            if (Character.isDigit(cCharAt) || cCharAt == '+') {
                                sb.append(cCharAt);
                            }
                            i++;
                            strP1 = str4;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, null, AbstractC5868ln2.p0(16, sb.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                    }
                    break;
                case -1034364087:
                    if (strReplace.equals("number")) {
                        sb = new StringBuilder();
                        length = strP1.length();
                        i = 0;
                        while (i < length) {
                            String str5 = strP1;
                            cCharAt = str5.charAt(i);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            } else {
                                sb.append(cCharAt);
                            }
                            i++;
                            strP1 = str5;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, null, AbstractC5868ln2.p0(16, sb.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                    }
                    break;
                case -896505829:
                    if (strReplace.equals("source")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, strP1, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131039);
                    }
                    break;
                case -836906175:
                    if (strReplace.equals("urgent")) {
                        str2 = strP1;
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                    }
                    break;
                case -309474065:
                    if (strReplace.equals("product")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, strP1, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                    }
                    break;
                case -174288055:
                    if (strReplace.equals("urgency")) {
                        str2 = strP1;
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                    }
                    break;
                case 105932:
                    if (strReplace.equals("kab")) {
                        str2 = strP1;
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, null, str2, null, null, 0L, 0L, 0L, 0L, 0, 130559);
                    }
                    break;
                case 3002509:
                    if (strReplace.equals("area")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, strP1, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                    }
                    break;
                case 3053931:
                    if (strReplace.equals("city")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, strP1, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                    }
                    break;
                case 3151786:
                    if (strReplace.equals("from")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, strP1, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131039);
                    }
                    break;
                case 3283970:
                    if (strReplace.equals("kaam")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, strP1, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                    }
                    break;
                case 3343799:
                    if (strReplace.equals("mail")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, strP1, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131055);
                    }
                    break;
                case 3373343:
                    if (strReplace.equals("naam")) {
                        strP0 = AbstractC5868ln2.p0(80, strP1);
                        if (AbstractC8011tn2.o(strP0)) {
                            strP0 = jk0A.c;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, strP0, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131067);
                    }
                    break;
                case 3373707:
                    if (strReplace.equals("name")) {
                        strP0 = AbstractC5868ln2.p0(80, strP1);
                        if (AbstractC8011tn2.o(strP0)) {
                            strP0 = jk0A.c;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, strP0, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131067);
                    }
                    break;
                case 3377302:
                    if (strReplace.equals("need")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, strP1, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                    }
                    break;
                case 96619420:
                    if (strReplace.equals("email")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, strP1, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131055);
                    }
                    break;
                case 100885047:
                    if (strReplace.equals("jagah")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, strP1, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                    }
                    break;
                case 106428646:
                    if (strReplace.equals("paisa")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, strP1, null, null, null, null, 0L, 0L, 0L, 0L, 0, 130943);
                    }
                    break;
                case 106642798:
                    if (strReplace.equals("phone")) {
                        sb = new StringBuilder();
                        length = strP1.length();
                        i = 0;
                        while (i < length) {
                            String str6 = strP1;
                            cCharAt = str6.charAt(i);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            } else {
                                sb.append(cCharAt);
                            }
                            i++;
                            strP1 = str6;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, null, AbstractC5868ln2.p0(16, sb.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                    }
                    break;
                case 141134844:
                    if (strReplace.equals("kya chahiye")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, strP1, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                    }
                    break;
                case 363387971:
                    if (strReplace.equals("requirement")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, strP1, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                    }
                    break;
                case 760980627:
                    if (strReplace.equals("kahan se")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, strP1, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131039);
                    }
                    break;
                case 951526432:
                    if (strReplace.equals("contact")) {
                        sb = new StringBuilder();
                        length = strP1.length();
                        i = 0;
                        while (i < length) {
                            String str7 = strP1;
                            cCharAt = str7.charAt(i);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            } else {
                                sb.append(cCharAt);
                            }
                            i++;
                            strP1 = str7;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, null, AbstractC5868ln2.p0(16, sb.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                    }
                    break;
                case 1901043637:
                    if (strReplace.equals("location")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, null, null, strP1, null, null, null, 0L, 0L, 0L, 0L, 0, 130815);
                    }
                    break;
                case 1934780818:
                    if (strReplace.equals("whatsapp")) {
                        sb = new StringBuilder();
                        length = strP1.length();
                        i = 0;
                        while (i < length) {
                            String str8 = strP1;
                            cCharAt = str8.charAt(i);
                            if (Character.isDigit(cCharAt)) {
                                sb.append(cCharAt);
                            } else {
                                sb.append(cCharAt);
                            }
                            i++;
                            strP1 = str8;
                        }
                        jk0A = JK0.a(jk0A, 0L, 0L, null, AbstractC5868ln2.p0(16, sb.toString()), null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131063);
                    }
                    break;
                case 1984153269:
                    if (strReplace.equals("service")) {
                        jk0A = JK0.a(jk0A, 0L, 0L, null, null, null, null, strP1, null, null, null, null, null, 0L, 0L, 0L, 0L, 0, 131007);
                    }
                    break;
            }
        }
        return jk0A;
    }

    public static final void e(StringBuilder sb, String str, String str2) {
        if (!AbstractC8011tn2.o(str2)) {
            sb.append(" | " + str + ": " + str2);
        }
    }

    public static final C1168Lf1 p(List list, String str, JSONObject jSONObject) {
        Object obj;
        Object next;
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C1168Lf1) next).b, str));
        C1168Lf1 c1168Lf1 = (C1168Lf1) next;
        if (c1168Lf1 != null) {
            return c1168Lf1;
        }
        for (Object obj2 : list) {
            if (AbstractC5868ln2.x(((C1168Lf1) obj2).c, AbstractC5868ln2.s0(jSONObject.optString("key")).toString(), true)) {
                obj = obj2;
                break;
            }
        }
        return (C1168Lf1) obj;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.e;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7 A[PHI: r11
  0x00a7: PHI (r11v17 java.lang.Object) = (r11v14 java.lang.Object), (r11v1 java.lang.Object) binds: [B:35:0x00a4, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1 A[PHI: r11
  0x00c1: PHI (r11v20 java.lang.Object) = (r11v13 java.lang.Object), (r11v1 java.lang.Object) binds: [B:42:0x00be, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00db A[PHI: r11
  0x00db: PHI (r11v19 java.lang.Object) = (r11v12 java.lang.Object), (r11v1 java.lang.Object) binds: [B:49:0x00d8, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5 A[PHI: r11
  0x00f5: PHI (r11v21 java.lang.Object) = (r11v11 java.lang.Object), (r11v1 java.lang.Object) binds: [B:56:0x00f2, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x0109  */
    /* JADX WARN: Code duplicated, block: B:65:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x0119 A[PHI: r11
  0x0119: PHI (r11v18 java.lang.Object) = (r11v8 java.lang.Object), (r11v1 java.lang.Object) binds: [B:64:0x0116, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3604dL0 c3604dL0;
        C6549oL0 c6549oL0;
        C5625ku c5625ku;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof C3604dL0) {
            c3604dL0 = (C3604dL0) interfaceC4174fU;
            int i = c3604dL0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3604dL0.W = i - Integer.MIN_VALUE;
            } else {
                c3604dL0 = new C3604dL0(this, interfaceC4174fU);
            }
        } else {
            c3604dL0 = new C3604dL0(this, interfaceC4174fU);
        }
        Object objA = c3604dL0.U;
        XU xu = XU.O;
        switch (c3604dL0.W) {
            case 0:
                Gg3.i(objA);
                C9644zu c9644zu = (C9644zu) this.c.getValue();
                c3604dL0.R = this;
                c3604dL0.S = str;
                c3604dL0.T = jSONObject;
                c3604dL0.W = 1;
                objA = c9644zu.a(c3604dL0);
                if (objA == xu) {
                    return xu;
                }
                c6549oL0 = this;
                c5625ku = (C5625ku) objA;
                if (c5625ku == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai - pehle business_profile(action='new') se banao; leads usi business ke saath jude rehte hain.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                switch (str.hashCode()) {
                    case -1760085105:
                        if (str.equals("lead_followup")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 3;
                            objA = c6549oL0.h(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -1507727071:
                        if (str.equals("draft_review_reply")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 6;
                            objA = c6549oL0.m(jSONObject, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -778354309:
                        if (str.equals("send_lead_message")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 4;
                            objA = c6549oL0.n(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 68621746:
                        if (str.equals("message_template")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 5;
                            objA = c6549oL0.o(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 695463229:
                        if (str.equals("manage_leads")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 2;
                            objA = c6549oL0.l(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                jSONObject = c3604dL0.T;
                str = c3604dL0.S;
                c6549oL0 = c3604dL0.R;
                Gg3.i(objA);
                c5625ku = (C5625ku) objA;
                if (c5625ku == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai - pehle business_profile(action='new') se banao; leads usi business ke saath jude rehte hain.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                switch (str.hashCode()) {
                    case -1760085105:
                        if (str.equals("lead_followup")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 3;
                            objA = c6549oL0.h(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -1507727071:
                        if (str.equals("draft_review_reply")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 6;
                            objA = c6549oL0.m(jSONObject, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -778354309:
                        if (str.equals("send_lead_message")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 4;
                            objA = c6549oL0.n(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 68621746:
                        if (str.equals("message_template")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 5;
                            objA = c6549oL0.o(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 695463229:
                        if (str.equals("manage_leads")) {
                            c3604dL0.R = null;
                            c3604dL0.S = null;
                            c3604dL0.T = null;
                            c3604dL0.W = 2;
                            objA = c6549oL0.l(jSONObject, c5625ku, c3604dL0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 2:
                Gg3.i(objA);
                return objA;
            case 3:
                Gg3.i(objA);
                return objA;
            case 4:
                Gg3.i(objA);
                return objA;
            case 5:
                Gg3.i(objA);
                return objA;
            case 6:
                Gg3.i(objA);
                return objA;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("manage_leads"), C7854tC2.a("lead_followup"), C7854tC2.a("send_lead_message"), C7854tC2.a("message_template"), C7854tC2.a("draft_review_reply"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object f(JK0 jk0, C5625ku c5625ku, String str, InterfaceC4174fU interfaceC4174fU) {
        C3336cL0 c3336cL0;
        C6549oL0 c6549oL0;
        Object next;
        Object next2;
        if (interfaceC4174fU instanceof C3336cL0) {
            c3336cL0 = (C3336cL0) interfaceC4174fU;
            int i = c3336cL0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3336cL0.X = i - Integer.MIN_VALUE;
            } else {
                c3336cL0 = new C3336cL0(this, interfaceC4174fU);
            }
        } else {
            c3336cL0 = new C3336cL0(this, interfaceC4174fU);
        }
        Object objH = c3336cL0.V;
        XU xu = XU.O;
        int i2 = c3336cL0.X;
        if (i2 == 0) {
            Gg3.i(objH);
            C2801aL0 c2801aL0I = i();
            c3336cL0.R = this;
            c3336cL0.S = jk0;
            c3336cL0.T = c5625ku;
            c3336cL0.U = str;
            c3336cL0.X = 1;
            c2801aL0I.getClass();
            objH = AbstractC5030if3.h(AbstractC5651l00.b, new QK0(c2801aL0I, null), c3336cL0);
            if (objH == xu) {
                return xu;
            }
            c6549oL0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3336cL0.U;
            c5625ku = c3336cL0.T;
            jk0 = c3336cL0.S;
            c6549oL0 = c3336cL0.R;
            Gg3.i(objH);
        }
        List list = (List) objH;
        if (AbstractC8011tn2.o(str)) {
            List list2 = C5934m30.a;
            int i3 = jk0.q;
            int size = c6549oL0.i().h.size();
            if (i3 <= 0) {
                str = "acknowledgement";
            } else {
                str = (i3 < size + (-1) || size <= 1) ? "follow_up" : "no_response";
            }
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC8011tn2.n(((C1168Lf1) next).b, str));
        C1168Lf1 c1168Lf1 = (C1168Lf1) next;
        if (c1168Lf1 == null) {
            Iterator it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!AbstractC5868ln2.x(((C1168Lf1) next2).c, str, true));
            c1168Lf1 = (C1168Lf1) next2;
            if (c1168Lf1 == null) {
                return null;
            }
        }
        List list3 = AbstractC1271Mf1.a;
        R50 r50 = R50.O;
        LinkedHashMap linkedHashMapA = AbstractC1271Mf1.a(jk0, c5625ku, r50);
        LQ1 lq1 = AbstractC7653sT1.a;
        return AbstractC7653sT1.b(linkedHashMapA, r50, c1168Lf1.d);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object g(C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3871eL0 c3871eL0;
        C6549oL0 c6549oL0;
        C5625ku c5625ku2;
        String str;
        String str2;
        List list;
        if (interfaceC4174fU instanceof C3871eL0) {
            c3871eL0 = (C3871eL0) interfaceC4174fU;
            int i = c3871eL0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3871eL0.V = i - Integer.MIN_VALUE;
            } else {
                c3871eL0 = new C3871eL0(this, interfaceC4174fU);
            }
        } else {
            c3871eL0 = new C3871eL0(this, interfaceC4174fU);
        }
        Object objD = c3871eL0.T;
        XU xu = XU.O;
        int i2 = c3871eL0.V;
        String str3 = "message";
        String str4 = "success";
        if (i2 != 0) {
            if (i2 == 1) {
                C5625ku c5625ku3 = c3871eL0.S;
                C6549oL0 c6549oL1 = (C6549oL0) c3871eL0.R;
                Gg3.i(objD);
                c5625ku2 = c5625ku3;
                c6549oL0 = c6549oL1;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c3871eL0.R;
                Gg3.i(objD);
                str = "message";
                str2 = "success";
            }
            return AbstractC0094Ax.r(str2, str, list.size() + " leads ki Excel ban gayi: \"" + ((String) objD) + "\" - Documents me hai, wahan se share kar sakte ho. Isme customers ke phone numbers hain, dhyaan se share karna.", true);
        }
        Gg3.i(objD);
        C2801aL0 c2801aL0I = i();
        long j = c5625ku.a;
        c3871eL0.R = this;
        c3871eL0.S = c5625ku;
        c3871eL0.V = 1;
        objD = c2801aL0I.d(j, c3871eL0);
        if (objD == xu) {
            return xu;
        }
        c6549oL0 = this;
        c5625ku2 = c5625ku;
        List list2 = (List) objD;
        if (list2.isEmpty()) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Export karne ko koi lead nahi hai.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        List listSingletonList = Collections.singletonList(AbstractC6820pM.i("Name", "Phone", "Email", "Service", "Budget", "Location", "Urgency", "Source", "Stage", "Score", "Created", "Last contact", "Next follow-up", "Notes"));
        List listK0 = AbstractC6552oM.k0(list2, new C6793pF0(4));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listK0, 10));
        Iterator it = listK0.iterator();
        while (it.hasNext()) {
            JK0 jk0 = (JK0) it.next();
            MK0 mk0B = AbstractC6915ph3.b(jk0, c5625ku2, jCurrentTimeMillis, c6549oL0.j());
            String str5 = jk0.k.P;
            Iterator it2 = it;
            String str6 = str3;
            String strL = AbstractC3708dj.l(AbstractC6079mb1.i(AbstractC0707Gu0.f(mk0B.b), " ("), mk0B.a, ")");
            String str7 = str4;
            String str8 = simpleDateFormat.format(new Date(jk0.m));
            long j2 = jk0.o;
            String strE = j2 > 0 ? NK.e(j2, simpleDateFormat) : "";
            long j3 = jk0.p;
            arrayList.add(AbstractC6820pM.i(jk0.c, jk0.d, jk0.e, jk0.g, jk0.h, jk0.i, jk0.j, jk0.f, str5, strL, str8, strE, j3 > 0 ? NK.e(j3, simpleDateFormat) : "", AbstractC6552oM.Q(jk0.l, " | ", null, null, C7872tH0.e0, 30)));
            it = it2;
            str3 = str6;
            str4 = str7;
            xu = xu;
            list2 = list2;
            c3871eL0 = c3871eL0;
        }
        List list3 = list2;
        C3871eL0 c3871eL1 = c3871eL0;
        XU xu2 = xu;
        str = str3;
        str2 = str4;
        ArrayList arrayListC0 = AbstractC6552oM.c0(arrayList, listSingletonList);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C4139fL0 c4139fL0 = new C4139fL0(c6549oL0, c5625ku2, simpleDateFormat, jCurrentTimeMillis, arrayListC0, null);
        c3871eL1.R = list3;
        c3871eL1.S = null;
        c3871eL1.V = 2;
        Object objH = AbstractC5030if3.h(executorC8203uX, c4139fL0, c3871eL1);
        if (objH == xu2) {
            return xu2;
        }
        list = list3;
        objD = objH;
        return AbstractC0094Ax.r(str2, str, list.size() + " leads ki Excel ban gayi: \"" + ((String) objD) + "\" - Documents me hai, wahan se share kar sakte ho. Isme customers ke phone numbers hain, dhyaan se share karna.", true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x031c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0332  */
    /* JADX WARN: Code duplicated, block: B:111:0x0338  */
    /* JADX WARN: Code duplicated, block: B:113:0x0345  */
    /* JADX WARN: Code duplicated, block: B:114:0x0348  */
    /* JADX WARN: Code duplicated, block: B:117:0x0354  */
    /* JADX WARN: Code duplicated, block: B:118:0x0357  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:165:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:194:0x0558  */
    /* JADX WARN: Code duplicated, block: B:204:0x058c A[LOOP:2: B:202:0x0586->B:204:0x058c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:209:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:215:0x061c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0649  */
    /* JADX WARN: Code duplicated, block: B:224:0x064c  */
    /* JADX WARN: Code duplicated, block: B:227:0x066d  */
    /* JADX WARN: Code duplicated, block: B:229:0x0673  */
    /* JADX WARN: Code duplicated, block: B:231:0x068a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0696  */
    /* JADX WARN: Code duplicated, block: B:237:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:239:0x06fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:240:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:243:0x0712 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:246:0x0727  */
    /* JADX WARN: Code duplicated, block: B:249:0x0735  */
    /* JADX WARN: Code duplicated, block: B:251:0x073b  */
    /* JADX WARN: Code duplicated, block: B:254:0x0746  */
    /* JADX WARN: Code duplicated, block: B:258:0x0757  */
    /* JADX WARN: Code duplicated, block: B:262:0x0765  */
    /* JADX WARN: Code duplicated, block: B:266:0x0699 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0567 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03b8, code lost:
    
        if (r3.equals("sent") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03c8, code lost:
    
        if (r3.equals("done") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x03cc, code lost:
    
        r2 = r2.a;
        r1 = r1.optString("lead");
        r10 = i();
        r8.R = r61;
        r8.S = r1;
        r13 = r28;
        r8.V = r13;
        r20 = "needs_input";
        r8.Z = 4;
        r3 = r10.c(r2, r8, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03ea, code lost:
    
        if (r3 != r9) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03ec, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03ed, code lost:
    
        r10 = r61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0519, code lost:
    
        if (r3.equals("due") == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x051b, code lost:
    
        r7 = "_reason";
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x052b, code lost:
    
        if (r3.equals("") == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x060b, code lost:
    
        if (r3.equals("snooze") == false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0161, code lost:
    
        if (r3.equals("set_drip") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x016a, code lost:
    
        if (r3.equals("sequence") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x016d, code lost:
    
        r2 = defpackage.C5934m30.a;
        r1 = r1.optString("days");
        r2 = new java.util.ArrayList(r1.length());
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x017d, code lost:
    
        r7 = ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0183, code lost:
    
        if (r3 >= r1.length()) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0185, code lost:
    
        r5 = r1.charAt(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x018d, code lost:
    
        if (java.lang.Character.isDigit(r5) == false) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x018f, code lost:
    
        r7 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0190, code lost:
    
        r2.add(java.lang.Character.valueOf(r7));
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x019a, code lost:
    
        r1 = defpackage.AbstractC5868ln2.d0(defpackage.AbstractC6552oM.Q(r2, "", null, null, null, 62), new char[]{' '}, 0, 6);
        r2 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x01c2, code lost:
    
        if (r1.hasNext() == false) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01c4, code lost:
    
        r3 = defpackage.AbstractC7743sn2.j(10, (java.lang.String) r1.next());
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01d0, code lost:
    
        if (r3 == null) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x01d2, code lost:
    
        r2.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x01d6, code lost:
    
        r1 = new java.util.ArrayList();
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01e3, code lost:
    
        if (r2.hasNext() == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01e5, code lost:
    
        r3 = r2.next();
        r5 = ((java.lang.Number) r3).intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01f0, code lost:
    
        if (r5 < 0) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01f4, code lost:
    
        if (r5 >= 91) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01f6, code lost:
    
        r1.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01fa, code lost:
    
        r1 = defpackage.AbstractC6552oM.j0(defpackage.AbstractC6552oM.C(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0208, code lost:
    
        if ((!r1.isEmpty()) == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x020b, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x020c, code lost:
    
        if (r1 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x020e, code lost:
    
        r1 = defpackage.AbstractC6552oM.l0(r1, 8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0215, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0216, code lost:
    
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0218, code lost:
    
        r1 = defpackage.AbstractC0094Ax.r("success", "message", "Sequence ke din batao, jaise '0, 2, 5'.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0223, code lost:
    
        if (defpackage.AbstractC8011tn2.o("needs_input") == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0226, code lost:
    
        r1.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0229, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x022a, code lost:
    
        r2 = i();
        r8.R = r1;
        r8.Z = 10;
        r2.getClass();
        r2 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.YK0(r2, r1, null), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0243, code lost:
    
        if (r2 != r9) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0246, code lost:
    
        r2 = defpackage.UG2.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0248, code lost:
    
        if (r2 != r9) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x024a, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x026c, code lost:
    
        if (r3.equals("write") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x029c, code lost:
    
        if (r3.equals("draft") == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02a0, code lost:
    
        r11 = r2.a;
        r3 = r1.optString("lead");
        r5 = i();
        r8.R = r61;
        r8.S = r1;
        r8.T = r2;
        r8.U = r3;
        r8.Z = 2;
        r5 = r5.c(r11, r8, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02b9, code lost:
    
        if (r5 != r9) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02bb, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02bc, code lost:
    
        r10 = r61;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:209:0x05bb, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(org.json.JSONObject r62, defpackage.C5625ku r63, defpackage.InterfaceC4174fU r64) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6549oL0.h(org.json.JSONObject, ku, fU):java.lang.Object");
    }

    public final C2801aL0 i() {
        return (C2801aL0) this.d.getValue();
    }

    public final LK0 j() {
        AX0 ax0 = BX0.a;
        return BX0.b(this.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object k(C5625ku c5625ku, NK0 nk0, long j, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4675hL0 c4675hL0;
        NK0 nk1;
        long j2;
        C6549oL0 c6549oL0;
        String str;
        C5625ku c5625ku2 = c5625ku;
        if (interfaceC4174fU instanceof C4675hL0) {
            c4675hL0 = (C4675hL0) interfaceC4174fU;
            int i = c4675hL0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4675hL0.X = i - Integer.MIN_VALUE;
            } else {
                c4675hL0 = new C4675hL0(this, interfaceC4174fU);
            }
        } else {
            c4675hL0 = new C4675hL0(this, interfaceC4174fU);
        }
        Object objD = c4675hL0.V;
        XU xu = XU.O;
        int i2 = c4675hL0.X;
        if (i2 == 0) {
            Gg3.i(objD);
            C2801aL0 c2801aL0I = i();
            long j3 = c5625ku2.a;
            c4675hL0.R = this;
            c4675hL0.S = c5625ku2;
            nk1 = nk0;
            c4675hL0.T = nk1;
            j2 = j;
            c4675hL0.U = j2;
            c4675hL0.X = 1;
            objD = c2801aL0I.d(j3, c4675hL0);
            if (objD == xu) {
                return xu;
            }
            c6549oL0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j4 = c4675hL0.U;
            NK0 nk2 = c4675hL0.T;
            C5625ku c5625ku3 = c4675hL0.S;
            c6549oL0 = c4675hL0.R;
            Gg3.i(objD);
            j2 = j4;
            nk1 = nk2;
            c5625ku2 = c5625ku3;
        }
        List list = (List) objD;
        int i3 = 0;
        if (list.isEmpty()) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi lead nahi hai - koi enquiry aayi ho to bolo, add kar dungi.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        C5954m70 c5954m70 = NK0.Y;
        ArrayList arrayList = new ArrayList();
        c5954m70.getClass();
        C2974b0 c2974b0 = new C2974b0(c5954m70, 0);
        while (c2974b0.hasNext()) {
            NK0 nk3 = (NK0) c2974b0.next();
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                int i4 = i3;
                while (it.hasNext()) {
                    if (((JK0) it.next()).k == nk3 && (i4 = i4 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
                i3 = i4;
            }
            Integer num = new Integer(i3);
            if (num.intValue() <= 0) {
                num = null;
            }
            String str2 = num != null ? num.intValue() + " " + nk3.P : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
            i3 = 0;
        }
        ArrayList<JK0> arrayList2 = new ArrayList();
        for (Object obj : list) {
            JK0 jk0 = (JK0) obj;
            if (nk1 != null) {
                if (jk0.k == nk1) {
                    arrayList2.add(obj);
                }
            } else if (!jk0.k.a()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        for (JK0 jk1 : arrayList2) {
            arrayList3.add(new C5911ly1(jk1, AbstractC6915ph3.b(jk1, c5625ku2, j2, c6549oL0.j())));
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList3, new C0002Aa(new C6793pF0(6), 11)), 12);
        if (!listL0.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Pipeline: ", AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ".\n", AbstractC6552oM.Q(listL0, "\n", null, null, new C1873Sa(6, j2), 30), "\nBolte waqt sirf top 3-4 batao, aur jin ka follow-up due hai wo pehle."), true);
        }
        String strQ = AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62);
        if (nk1 == null || (str = nk1.P) == null) {
            str = "Open";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Pipeline: ", strQ, ". ", str, " me abhi koi nahi."), true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:103:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:105:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:110:0x0414  */
    /* JADX WARN: Code duplicated, block: B:112:0x041a  */
    /* JADX WARN: Code duplicated, block: B:114:0x041e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0421  */
    /* JADX WARN: Code duplicated, block: B:118:0x042b  */
    /* JADX WARN: Code duplicated, block: B:119:0x042e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0481 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x0482  */
    /* JADX WARN: Code duplicated, block: B:126:0x0497 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:130:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:132:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:135:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:139:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:143:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:224:0x070a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:225:0x070b  */
    /* JADX WARN: Code duplicated, block: B:228:0x0714  */
    /* JADX WARN: Code duplicated, block: B:230:0x0717  */
    /* JADX WARN: Code duplicated, block: B:233:0x073e  */
    /* JADX WARN: Code duplicated, block: B:235:0x0742  */
    /* JADX WARN: Code duplicated, block: B:237:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:240:0x07be  */
    /* JADX WARN: Code duplicated, block: B:242:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:243:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:247:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:249:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:250:0x07db  */
    /* JADX WARN: Code duplicated, block: B:254:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:256:0x0821  */
    /* JADX WARN: Code duplicated, block: B:259:0x0830  */
    /* JADX WARN: Code duplicated, block: B:263:0x083d  */
    /* JADX WARN: Code duplicated, block: B:267:0x084b  */
    /* JADX WARN: Code duplicated, block: B:275:0x0884 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:276:0x0885  */
    /* JADX WARN: Code duplicated, block: B:279:0x088e  */
    /* JADX WARN: Code duplicated, block: B:281:0x0891  */
    /* JADX WARN: Code duplicated, block: B:284:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:286:0x08b8  */
    /* JADX WARN: Code duplicated, block: B:288:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:298:0x08fd  */
    /* JADX WARN: Code duplicated, block: B:300:0x0901  */
    /* JADX WARN: Code duplicated, block: B:302:0x090f  */
    /* JADX WARN: Code duplicated, block: B:304:0x0913  */
    /* JADX WARN: Code duplicated, block: B:308:0x0954  */
    /* JADX WARN: Code duplicated, block: B:310:0x0958  */
    /* JADX WARN: Code duplicated, block: B:312:0x0979 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:313:0x097a  */
    /* JADX WARN: Code duplicated, block: B:316:0x098d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:318:0x099d  */
    /* JADX WARN: Code duplicated, block: B:321:0x09aa  */
    /* JADX WARN: Code duplicated, block: B:325:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:329:0x09c5  */
    /* JADX WARN: Code duplicated, block: B:336:0x09ee  */
    /* JADX WARN: Code duplicated, block: B:361:0x0ace  */
    /* JADX WARN: Code duplicated, block: B:364:0x0adb  */
    /* JADX WARN: Code duplicated, block: B:367:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:370:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:373:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:374:0x0b0b  */
    /* JADX WARN: Code duplicated, block: B:383:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x025b  */
    /* JADX WARN: Code duplicated, block: B:51:0x025e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0287  */
    /* JADX WARN: Code duplicated, block: B:56:0x028b  */
    /* JADX WARN: Code duplicated, block: B:58:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:61:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:66:0x030f  */
    /* JADX WARN: Code duplicated, block: B:68:0x031f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0330  */
    /* JADX WARN: Code duplicated, block: B:75:0x033f  */
    /* JADX WARN: Code duplicated, block: B:79:0x034d  */
    /* JADX WARN: Code duplicated, block: B:87:0x038c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x038d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0396  */
    /* JADX WARN: Code duplicated, block: B:93:0x0399  */
    /* JADX WARN: Code duplicated, block: B:96:0x03be  */
    /* JADX WARN: Code duplicated, block: B:98:0x03c4  */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x050f, code lost:
    
        if (r4.equals("edit") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0511, code lost:
    
        r8 = r10;
        r15 = r57;
        r14 = r58;
        r12 = r59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x051a, code lost:
    
        r26 = r10;
        r24 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0532, code lost:
    
        if (r4.equals("new") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0535, code lost:
    
        r22 = r22;
        r8 = r10;
        r15 = r57;
        r14 = r58;
        r12 = r59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0556, code lost:
    
        if (r4.equals("add") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0566, code lost:
    
        if (r4.equals("") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x059d, code lost:
    
        if (r4.equals("update") == false) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x05a1, code lost:
    
        r10 = r1.a;
        r4 = r0.optString("lead");
        r8 = i();
        r5.R = r64;
        r5.S = r0;
        r5.T = r1;
        r5.U = r4;
        r5.V = r2;
        r5.Y = 3;
        r8 = r8.c(r10, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x05bc, code lost:
    
        if (r8 != r7) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x05be, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x05bf, code lost:
    
        r11 = r64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x09dd, code lost:
    
        if (r4.equals("create") == false) goto L333;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x09f3, code lost:
    
        r32 = defpackage.AbstractC5868ln2.p0(80, defpackage.AbstractC6369nf3.f(r0.optString("lead")));
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0a05, code lost:
    
        if (r32.length() != 0) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x0a07, code lost:
    
        r0 = defpackage.AbstractC0094Ax.r(r12, r14, "Lead ka naam kya hai?", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x0a12, code lost:
    
        if (defpackage.AbstractC8011tn2.o(r8) == false) goto L342;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0a15, code lost:
    
        r0.put(r15, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0a18, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0a19, code lost:
    
        r0 = d(new defpackage.JK0(r1.a, r32, null, null, null, null, null, 131064), r0.optString(r30));
        r4 = i();
        r5.R = r64;
        r5.S = r1;
        r5.V = r2;
        r5.Y = 1;
        r4.getClass();
        r0 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.PK0(r4, r0, null), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0a55, code lost:
    
        if (r0 != r7) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0a57, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0a58, code lost:
    
        r8 = r64;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(org.json.JSONObject r65, defpackage.C5625ku r66, defpackage.InterfaceC4174fU r67) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 2976
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6549oL0.l(org.json.JSONObject, ku, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x021e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0332  */
    /* JADX WARN: Code duplicated, block: B:168:0x033a  */
    /* JADX WARN: Code duplicated, block: B:170:0x033e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0340  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public final Object m(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5209jL0 c5209jL0;
        String str;
        int i;
        boolean z;
        boolean z2;
        Hg3 zu1;
        String str2;
        String str3;
        JSONObject jSONObjectR;
        boolean z3;
        IW0 iw0;
        boolean z4;
        CharSequence charSequence;
        JSONObject jSONObjectJ;
        IW0 iw1;
        boolean z5;
        String str4;
        if (interfaceC4174fU instanceof C5209jL0) {
            c5209jL0 = (C5209jL0) interfaceC4174fU;
            int i2 = c5209jL0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5209jL0.T = i2 - Integer.MIN_VALUE;
            } else {
                c5209jL0 = new C5209jL0(this, interfaceC4174fU);
            }
        } else {
            c5209jL0 = new C5209jL0(this, interfaceC4174fU);
        }
        Object objD = c5209jL0.R;
        XU xu = XU.O;
        int i3 = c5209jL0.T;
        String str5 = "unreachable";
        if (i3 == 0) {
            String strI = AbstractC7896tN0.i(objD, jSONObject, "review");
            if (strI.length() < 8) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Review ka text do - kya likha hai customer ne?", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            int i4 = AbstractC9316yf3.i(jSONObject.optInt("rating", 0), 0, 5);
            String strJ = AbstractC0094Ax.j("mode", jSONObject);
            Locale locale = Locale.ROOT;
            boolean zU = AbstractC8011tn2.u(strJ.toLowerCase(locale), "theme", false);
            C6734p21 c6734p21 = this.a;
            if (zU) {
                C7586sC2 c7586sC2F = c6734p21.f(new DW0(14, "reviews", null, null, null, 0, null, strI, 0L, 0, 0, null, null, 0, null, 32636), true);
                if (c7586sC2F != null) {
                    JSONObject jSONObjectJ2 = AbstractC7896tN0.j("success", false);
                    jSONObjectJ2.put("message", c7586sC2F.a);
                    String str6 = c7586sC2F.b;
                    if (str6 != null && !AbstractC8011tn2.o(str6)) {
                        jSONObjectJ2.put("_reason", str6);
                    }
                    return jSONObjectJ2;
                }
                c5209jL0.T = 1;
                BW0 bw0 = c6734p21.a.Q1;
                objD = bw0 != null ? bw0.d(28000L, c5209jL0) : null;
                if (objD == xu) {
                    return xu;
                }
                iw0 = (IW0) objD;
                if (iw0 == null) {
                    return AbstractC0094Ax.r("success", "message", "Reviews padh rahi hoon - ho jaaye to bata dungi.", true);
                }
                z4 = iw0.b;
                if (z4) {
                    charSequence = null;
                } else {
                    charSequence = "unreachable";
                }
                jSONObjectJ = AbstractC7896tN0.j("success", z4);
                jSONObjectJ.put("message", iw0.d);
                if (charSequence != null) {
                    jSONObjectJ.put("_reason", charSequence);
                }
                return jSONObjectJ;
            }
            List list = AbstractC3110bV1.a;
            String lowerCase = strI.toLowerCase(locale);
            ArrayList arrayList = new ArrayList(lowerCase.length());
            int i5 = 0;
            while (true) {
                char c = ' ';
                if (i5 >= lowerCase.length()) {
                    break;
                }
                char cCharAt = lowerCase.charAt(i5);
                if (Character.isLetterOrDigit(cCharAt)) {
                    c = cCharAt;
                }
                arrayList.add(Character.valueOf(c));
                i5++;
            }
            List listD0 = AbstractC5868ln2.d0(AbstractC6552oM.Q(arrayList, "", null, null, null, 62), new char[]{' '}, 0, 6);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listD0) {
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            Set setT0 = AbstractC6552oM.t0(arrayList2);
            String strE = AbstractC6079mb1.e(" ", AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62), " ");
            ArrayList arrayList3 = new ArrayList();
            for (C5911ly1 c5911ly1 : AbstractC3110bV1.a) {
                String str7 = (String) c5911ly1.O;
                List list2 = (List) c5911ly1.P;
                String str8 = str5;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    z3 = false;
                    break;
                }
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z3 = false;
                        break;
                    }
                    String str9 = (String) it.next();
                    Iterator it2 = it;
                    if (AbstractC5868ln2.y(str9, ' ') ? AbstractC6494o8.q(" ", str9, " ", strE, false) : setT0.contains(str9)) {
                        z3 = true;
                        break;
                    }
                    it = it2;
                }
                if (z3) {
                    arrayList3.add(str7);
                }
                str5 = str8;
            }
            str = str5;
            if (!arrayList3.isEmpty()) {
                zu1 = new C2842aV1(arrayList3);
            } else {
                if (i4 >= 4) {
                    i = 1;
                } else {
                    i = 3;
                    if (!(1 <= i4 && i4 < 3)) {
                        if (i4 != 3) {
                            Set set = setT0;
                            boolean z6 = set instanceof Collection;
                            if (!z6 || !set.isEmpty()) {
                                Iterator it3 = set.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z = false;
                                        break;
                                    }
                                    if (AbstractC3110bV1.b.contains((String) it3.next())) {
                                        z = true;
                                        break;
                                    }
                                }
                            } else {
                                z = false;
                                break;
                            }
                            if (z) {
                                i = 3;
                            } else {
                                if (!z6 || !set.isEmpty()) {
                                    Iterator it4 = set.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            z2 = false;
                                            break;
                                        }
                                        if (AbstractC3110bV1.c.contains((String) it4.next())) {
                                            z2 = true;
                                            break;
                                        }
                                    }
                                } else {
                                    z2 = false;
                                    break;
                                }
                                if (z2) {
                                    i = 1;
                                } else {
                                    i = 2;
                                }
                            }
                        } else {
                            i = 2;
                        }
                    }
                }
                zu1 = new ZU1(i);
            }
            if (zu1 instanceof C2842aV1) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("ESCALATE - is review ka jawab maine DRAFT NAHI kiya. Wajah: ", AbstractC6552oM.Q(((C2842aV1) zu1).b, ", ", null, null, null, 62), ". Ye marketing ka reply nahi, serious complaint hai - user ko saaf bolo ki ise khud padhein aur sambhal ke jawab dein (zaroorat ho to customer se pehle private me baat karein). Khud se koi reply mat banana."), false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
            } else {
                if (!(zu1 instanceof ZU1)) {
                    throw new C6288nN();
                }
                String strJ2 = AbstractC0094Ax.j("reviewer", jSONObject);
                int i6 = ((ZU1) zu1).b;
                if (i6 == 1) {
                    str2 = null;
                    str3 = "POSITIVE";
                } else if (i6 == 2) {
                    str2 = null;
                    str3 = "NEUTRAL";
                } else {
                    if (i6 != 3) {
                        throw null;
                    }
                    str3 = "NEGATIVE";
                    str2 = null;
                }
                C7586sC2 c7586sC2F2 = c6734p21.f(new DW0(13, strJ2, null, null, null, 0, null, strI, 0L, 0, 0, null, null, i4, str3.toLowerCase(Locale.ROOT), 8060), false);
                if (c7586sC2F2 != null) {
                    JSONObject jSONObjectJ3 = AbstractC7896tN0.j("success", false);
                    jSONObjectJ3.put("message", c7586sC2F2.a);
                    String str10 = c7586sC2F2.b;
                    if (str10 != null && !AbstractC8011tn2.o(str10)) {
                        jSONObjectJ3.put("_reason", str10);
                    }
                    return jSONObjectJ3;
                }
                c5209jL0.T = 2;
                BW0 bw1 = c6734p21.a.Q1;
                objD = bw1 != null ? bw1.d(28000L, c5209jL0) : str2;
                if (objD == xu) {
                    return xu;
                }
                iw1 = (IW0) objD;
                if (iw1 == null) {
                    return AbstractC0094Ax.r("success", "message", "Reply likh rahi hoon - ho jaaye to bata dungi.", true);
                }
                z5 = iw1.b;
                if (z5) {
                    str4 = str2;
                } else {
                    str4 = str;
                }
                jSONObjectR = AbstractC7896tN0.j("success", z5);
                jSONObjectR.put("message", iw1.d);
                if (str4 != null) {
                    jSONObjectR.put("_reason", str4);
                }
            }
        } else {
            if (i3 == 1) {
                Gg3.i(objD);
                iw0 = (IW0) objD;
                if (iw0 == null) {
                    return AbstractC0094Ax.r("success", "message", "Reviews padh rahi hoon - ho jaaye to bata dungi.", true);
                }
                z4 = iw0.b;
                if (z4) {
                    charSequence = null;
                } else {
                    charSequence = "unreachable";
                }
                jSONObjectJ = AbstractC7896tN0.j("success", z4);
                jSONObjectJ.put("message", iw0.d);
                if (charSequence != null && !AbstractC8011tn2.o(charSequence)) {
                    jSONObjectJ.put("_reason", charSequence);
                }
                return jSONObjectJ;
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objD);
            str = "unreachable";
            str2 = null;
            iw1 = (IW0) objD;
            if (iw1 == null) {
                return AbstractC0094Ax.r("success", "message", "Reply likh rahi hoon - ho jaaye to bata dungi.", true);
            }
            z5 = iw1.b;
            if (z5) {
                str4 = str2;
            } else {
                str4 = str;
            }
            jSONObjectR = AbstractC7896tN0.j("success", z5);
            jSONObjectR.put("message", iw1.d);
            if (str4 != null && !AbstractC8011tn2.o(str4)) {
                jSONObjectR.put("_reason", str4);
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025d  */
    /* JADX WARN: Code duplicated, block: B:102:0x0262  */
    /* JADX WARN: Code duplicated, block: B:106:0x026d  */
    /* JADX WARN: Code duplicated, block: B:107:0x026f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0288  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:114:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:120:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:131:0x030e  */
    /* JADX WARN: Code duplicated, block: B:134:0x031c  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x023a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0137  */
    /* JADX WARN: Code duplicated, block: B:52:0x0145  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149  */
    /* JADX WARN: Code duplicated, block: B:56:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x0178  */
    /* JADX WARN: Code duplicated, block: B:61:0x017c  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0205  */
    /* JADX WARN: Code duplicated, block: B:84:0x0212  */
    /* JADX WARN: Code duplicated, block: B:89:0x022b  */
    /* JADX WARN: Code duplicated, block: B:91:0x0237  */
    /* JADX WARN: Code duplicated, block: B:95:0x0249  */
    /* JADX WARN: Code duplicated, block: B:98:0x0253  */
    /* JADX WARN: Code duplicated, block: B:99:0x0255  */
    public final Object n(JSONObject jSONObject, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5477kL0 c5477kL0;
        String strOptString;
        C6549oL0 c6549oL0;
        JK0 jk0;
        String strJ;
        C6549oL0 c6549oL1;
        Object obj;
        JK0 jk1;
        JK0 jk2;
        JSONObject jSONObjectR;
        C7385rT1 c7385rT1;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        String str;
        String str2;
        StringBuilder sb;
        int length;
        int i;
        String string;
        StringBuilder sb2;
        int length2;
        int i2;
        String string2;
        String strJ2;
        C6549oL0 c6549oL2;
        JSONObject jSONObjectR4;
        char cCharAt;
        char cCharAt2;
        String str3;
        Intent intentAddFlags;
        Object nu1;
        boolean z;
        JSONObject jSONObjectR5;
        JSONObject jSONObject2 = jSONObject;
        C5625ku c5625ku2 = c5625ku;
        if (interfaceC4174fU instanceof C5477kL0) {
            c5477kL0 = (C5477kL0) interfaceC4174fU;
            int i3 = c5477kL0.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5477kL0.X = i3 - Integer.MIN_VALUE;
            } else {
                c5477kL0 = new C5477kL0(this, interfaceC4174fU);
            }
        } else {
            c5477kL0 = new C5477kL0(this, interfaceC4174fU);
        }
        Object objC = c5477kL0.V;
        XU xu = XU.O;
        int i4 = c5477kL0.X;
        if (i4 != 0) {
            if (i4 == 1) {
                String str4 = c5477kL0.U;
                c5625ku2 = (C5625ku) c5477kL0.T;
                JSONObject jSONObject3 = (JSONObject) c5477kL0.S;
                c6549oL0 = c5477kL0.R;
                Gg3.i(objC);
                strOptString = str4;
                jSONObject2 = jSONObject3;
            } else if (i4 == 2) {
                jk1 = (JK0) c5477kL0.S;
                c6549oL1 = c5477kL0.R;
                Gg3.i(objC);
                obj = objC;
                c7385rT1 = (C7385rT1) obj;
                if (c7385rT1 == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Draft nahi ban paaya.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (!c7385rT1.b.isEmpty()) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message me ye fields khaali hain: ", AbstractC6552oM.Q(c7385rT1.b, ", ", null, null, null, 62), " - pehle user se pucho."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                String str5 = c7385rT1.a;
                c6549oL0 = c6549oL1;
                jk0 = jk1;
                strJ = str5;
                if (!AbstractC7653sT1.e(strJ).isEmpty()) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message me abhi bhi khaali placeholder hai (", AbstractC6552oM.Q(AbstractC7653sT1.e(strJ), ", ", null, null, null, 62), ") - bhar ke do."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C6013mL0 c6013mL0 = new C6013mL0(c6549oL0, null);
                c5477kL0.R = c6549oL0;
                c5477kL0.S = jk0;
                c5477kL0.T = strJ;
                c5477kL0.U = null;
                c5477kL0.X = 3;
                objC = AbstractC5030if3.h(executorC8203uX, c6013mL0, c5477kL0);
                if (objC == xu) {
                    return xu;
                }
                jk2 = jk0;
                str = (String) objC;
                str2 = jk2.d;
                sb = new StringBuilder();
                length = str2.length();
                i = 0;
                while (i < length) {
                    int i5 = length;
                    cCharAt2 = str2.charAt(i);
                    if (Character.isDigit(cCharAt2)) {
                        sb.append(cCharAt2);
                    }
                    i++;
                    length = i5;
                }
                string = sb.toString();
                if (AbstractC8011tn2.u(string, "00", false)) {
                    string = AbstractC5868ln2.A(2, string);
                }
                if (string.length() == 11) {
                    string = AbstractC5868ln2.A(1, string);
                }
                sb2 = new StringBuilder();
                length2 = str.length();
                i2 = 0;
                while (i2 < length2) {
                    int i6 = length2;
                    cCharAt = str.charAt(i2);
                    if (Character.isDigit(cCharAt)) {
                        sb2.append(cCharAt);
                    }
                    i2++;
                    length2 = i6;
                }
                string2 = sb2.toString();
                if (string2.length() == 0) {
                    string2 = "91";
                }
                if (string.length() < 8) {
                    string = null;
                } else if (string.length() <= 10) {
                    string = string2.concat(string);
                } else if (string.length() > 15) {
                    string = null;
                }
                if (string == null) {
                    strJ2 = null;
                } else {
                    strJ2 = AbstractC1258Mc0.j("https://wa.me/", string, "?text=", AbstractC8011tn2.r(URLEncoder.encode(strJ, "UTF-8"), "+", "%20", false));
                }
                if (strJ2 == null) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("\""), jk2.d, "\" sahi phone number nahi lag raha - number theek karo."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR4.put("_reason", "needs_input");
                    }
                    return jSONObjectR4;
                }
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                C5745lL0 c5745lL0 = new C5745lL0(c6549oL0, null);
                c5477kL0.R = c6549oL0;
                c5477kL0.S = jk2;
                c5477kL0.T = strJ2;
                c5477kL0.X = 4;
                objC = AbstractC5030if3.h(executorC8203uX2, c5745lL0, c5477kL0);
                if (objC == xu) {
                    return xu;
                }
                c6549oL2 = c6549oL0;
            } else if (i4 == 3) {
                strJ = (String) c5477kL0.T;
                jk2 = (JK0) c5477kL0.S;
                C6549oL0 c6549oL3 = c5477kL0.R;
                Gg3.i(objC);
                c6549oL0 = c6549oL3;
                str = (String) objC;
                str2 = jk2.d;
                sb = new StringBuilder();
                length = str2.length();
                i = 0;
                while (i < length) {
                    int i7 = length;
                    cCharAt2 = str2.charAt(i);
                    if (Character.isDigit(cCharAt2)) {
                        sb.append(cCharAt2);
                    }
                    i++;
                    length = i7;
                }
                string = sb.toString();
                if (AbstractC8011tn2.u(string, "00", false)) {
                    string = AbstractC5868ln2.A(2, string);
                }
                if (string.length() == 11 && AbstractC8011tn2.u(string, "0", false)) {
                    string = AbstractC5868ln2.A(1, string);
                }
                sb2 = new StringBuilder();
                length2 = str.length();
                i2 = 0;
                while (i2 < length2) {
                    int i8 = length2;
                    cCharAt = str.charAt(i2);
                    if (Character.isDigit(cCharAt)) {
                        sb2.append(cCharAt);
                    }
                    i2++;
                    length2 = i8;
                }
                string2 = sb2.toString();
                if (string2.length() == 0) {
                    string2 = "91";
                }
                if (string.length() < 8) {
                    string = null;
                } else if (string.length() <= 10) {
                    string = string2.concat(string);
                } else if (string.length() > 15) {
                    string = null;
                }
                if (string == null) {
                    strJ2 = null;
                } else {
                    strJ2 = AbstractC1258Mc0.j("https://wa.me/", string, "?text=", AbstractC8011tn2.r(URLEncoder.encode(strJ, "UTF-8"), "+", "%20", false));
                }
                if (strJ2 == null) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("\""), jk2.d, "\" sahi phone number nahi lag raha - number theek karo."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR4.put("_reason", "needs_input");
                    }
                    return jSONObjectR4;
                }
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                C5745lL0 c5745lL1 = new C5745lL0(c6549oL0, null);
                c5477kL0.R = c6549oL0;
                c5477kL0.S = jk2;
                c5477kL0.T = strJ2;
                c5477kL0.X = 4;
                objC = AbstractC5030if3.h(executorC8203uX3, c5745lL1, c5477kL0);
                if (objC == xu) {
                    return xu;
                }
                c6549oL2 = c6549oL0;
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strJ2 = (String) c5477kL0.T;
                jk2 = (JK0) c5477kL0.S;
                c6549oL2 = c5477kL0.R;
                Gg3.i(objC);
            }
            str3 = (String) objC;
            intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(strJ2)).addFlags(268435456);
            if (str3 != null) {
                intentAddFlags.setPackage(str3);
            }
            try {
                c6549oL2.b.startActivity(intentAddFlags);
                nu1 = UG2.a;
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            z = !(nu1 instanceof NU1);
            if (!z && str3 != null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HANDED_OFF - ", jk2.c, " ki WhatsApp chat khol di, message likha hua hai. SEND USER KO DABANA HAI - maine bheja NAHI. Jab wo bol dein ki bhej diya, tab lead_followup action=done chalana."), true);
            }
            if (z) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HANDED_OFF - is phone pe WhatsApp app nahi mila, to ", jk2.c, " ka link browser me khola hai (WhatsApp Web). Message wahan likha hua aayega, send user khud dabayenge - maine bheja NAHI."), true);
            }
            jSONObjectR5 = AbstractC0094Ax.r("success", "message", "WhatsApp nahi khul paaya - phone me WhatsApp hai kya?", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", "error");
            return jSONObjectR5;
        }
        Gg3.i(objC);
        long j = c5625ku2.a;
        strOptString = jSONObject2.optString("lead");
        C2801aL0 c2801aL0I = i();
        c5477kL0.R = this;
        c5477kL0.S = jSONObject2;
        c5477kL0.T = c5625ku2;
        c5477kL0.U = strOptString;
        c5477kL0.X = 1;
        objC = c2801aL0I.c(j, c5477kL0, strOptString);
        if (objC == xu) {
            return xu;
        }
        c6549oL0 = this;
        List list = (List) objC;
        int size = list.size();
        if (size == 0) {
            String strE = AbstractC8011tn2.o(strOptString) ? "Kaun sa lead? Naam ya number batao." : AbstractC6079mb1.e("\"", strOptString, "\" naam ka lead nahi mila.");
            String str6 = AbstractC8011tn2.o(strOptString) ? "needs_input" : "not_found";
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", strE, false);
            if (!AbstractC8011tn2.o(str6)) {
                jSONObjectR6.put("_reason", str6);
            }
            return jSONObjectR6;
        }
        if (size != 1) {
            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Ek se zyada lead match hue - pucho kaun sa: ".concat(AbstractC6552oM.Q(AbstractC6552oM.l0(list, 6), "; ", null, null, C7872tH0.f0, 30)), false);
            if (!AbstractC8011tn2.o("ambiguous")) {
                jSONObjectR7.put("_reason", "ambiguous");
            }
            return jSONObjectR7;
        }
        jk0 = (JK0) list.get(0);
        if (AbstractC8011tn2.o(jk0.d)) {
            JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder(), jk0.c, " ka phone number saved nahi hai - number pucho aur manage_leads update se daal do."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR8.put("_reason", "needs_input");
            }
            return jSONObjectR8;
        }
        strJ = AbstractC0094Ax.j("text", jSONObject2);
        if (AbstractC8011tn2.o(strJ)) {
            c5477kL0.R = c6549oL0;
            c5477kL0.S = jk0;
            c5477kL0.T = null;
            c5477kL0.U = null;
            c5477kL0.X = 2;
            Object objF = c6549oL0.f(jk0, c5625ku2, "", c5477kL0);
            if (objF == xu) {
                return xu;
            }
            c6549oL1 = c6549oL0;
            obj = objF;
            jk1 = jk0;
            c7385rT1 = (C7385rT1) obj;
            if (c7385rT1 == null) {
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Draft nahi ban paaya.", false);
                if (!AbstractC8011tn2.o("error")) {
                    jSONObjectR3.put("_reason", "error");
                }
                return jSONObjectR3;
            }
            if (!c7385rT1.b.isEmpty()) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message me ye fields khaali hain: ", AbstractC6552oM.Q(c7385rT1.b, ", ", null, null, null, 62), " - pehle user se pucho."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            String str7 = c7385rT1.a;
            c6549oL0 = c6549oL1;
            jk0 = jk1;
            strJ = str7;
        }
        if (!AbstractC7653sT1.e(strJ).isEmpty()) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message me abhi bhi khaali placeholder hai (", AbstractC6552oM.Q(AbstractC7653sT1.e(strJ), ", ", null, null, null, 62), ") - bhar ke do."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
        C6013mL0 c6013mL1 = new C6013mL0(c6549oL0, null);
        c5477kL0.R = c6549oL0;
        c5477kL0.S = jk0;
        c5477kL0.T = strJ;
        c5477kL0.U = null;
        c5477kL0.X = 3;
        objC = AbstractC5030if3.h(executorC8203uX4, c6013mL1, c5477kL0);
        if (objC == xu) {
            return xu;
        }
        jk2 = jk0;
        str = (String) objC;
        str2 = jk2.d;
        sb = new StringBuilder();
        length = str2.length();
        i = 0;
        while (i < length) {
            int i9 = length;
            cCharAt2 = str2.charAt(i);
            if (Character.isDigit(cCharAt2)) {
                sb.append(cCharAt2);
            }
            i++;
            length = i9;
        }
        string = sb.toString();
        if (AbstractC8011tn2.u(string, "00", false)) {
            string = AbstractC5868ln2.A(2, string);
        }
        if (string.length() == 11) {
            string = AbstractC5868ln2.A(1, string);
        }
        sb2 = new StringBuilder();
        length2 = str.length();
        i2 = 0;
        while (i2 < length2) {
            int i10 = length2;
            cCharAt = str.charAt(i2);
            if (Character.isDigit(cCharAt)) {
                sb2.append(cCharAt);
            }
            i2++;
            length2 = i10;
        }
        string2 = sb2.toString();
        if (string2.length() == 0) {
            string2 = "91";
        }
        if (string.length() < 8) {
            string = null;
        } else if (string.length() <= 10) {
            string = string2.concat(string);
        } else if (string.length() > 15) {
            string = null;
        }
        if (string == null) {
            strJ2 = null;
        } else {
            strJ2 = AbstractC1258Mc0.j("https://wa.me/", string, "?text=", AbstractC8011tn2.r(URLEncoder.encode(strJ, "UTF-8"), "+", "%20", false));
        }
        if (strJ2 == null) {
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("\""), jk2.d, "\" sahi phone number nahi lag raha - number theek karo."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR4.put("_reason", "needs_input");
            }
            return jSONObjectR4;
        }
        ExecutorC8203uX executorC8203uX5 = AbstractC5651l00.b;
        C5745lL0 c5745lL2 = new C5745lL0(c6549oL0, null);
        c5477kL0.R = c6549oL0;
        c5477kL0.S = jk2;
        c5477kL0.T = strJ2;
        c5477kL0.X = 4;
        objC = AbstractC5030if3.h(executorC8203uX5, c5745lL2, c5477kL0);
        if (objC == xu) {
            return xu;
        }
        c6549oL2 = c6549oL0;
        str3 = (String) objC;
        intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse(strJ2)).addFlags(268435456);
        if (str3 != null) {
            intentAddFlags.setPackage(str3);
        }
        c6549oL2.b.startActivity(intentAddFlags);
        nu1 = UG2.a;
        z = !(nu1 instanceof NU1);
        if (!z) {
        }
        if (z) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HANDED_OFF - is phone pe WhatsApp app nahi mila, to ", jk2.c, " ka link browser me khola hai (WhatsApp Web). Message wahan likha hua aayega, send user khud dabayenge - maine bheja NAHI."), true);
        }
        jSONObjectR5 = AbstractC0094Ax.r("success", "message", "WhatsApp nahi khul paaya - phone me WhatsApp hai kya?", false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR5;
        }
        jSONObjectR5.put("_reason", "error");
        return jSONObjectR5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:134:0x0379  */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x01be  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:81:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0219  */
    /* JADX WARN: Code duplicated, block: B:97:0x0243  */
    /* JADX WARN: Code duplicated, block: B:98:0x0246  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x027f, code lost:
    
        if (r7.equals("") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x02a7, code lost:
    
        if (r7.equals("update") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x02ab, code lost:
    
        r2 = defpackage.AbstractC0094Ax.j("body", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x02b5, code lost:
    
        if (r0.length() != 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x02be, code lost:
    
        if (r2.length() >= 10) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02c0, code lost:
    
        r0 = defpackage.AbstractC0094Ax.r("success", "message", "Template ka key aur poora text dono chahiye.", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02cb, code lost:
    
        if (defpackage.AbstractC8011tn2.o("needs_input") == false) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02ce, code lost:
    
        r0.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02d1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02d2, code lost:
    
        r21 = r1.i();
        r22 = defpackage.AbstractC5868ln2.p0(40, r0);
        r23 = defpackage.AbstractC5868ln2.p0(60, defpackage.AbstractC5868ln2.s0(r8.optString("key")).toString());
        r24 = defpackage.AbstractC5868ln2.p0(1500, r2);
        r3.R = r2;
        r3.S = null;
        r3.T = null;
        r3.U = null;
        r3.X = 2;
        r21.getClass();
        r0 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.XK0(r21, r22, r23, r24, null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0314, code lost:
    
        if (r0 != r4) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0316, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0317, code lost:
    
        r1 = r2;
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x035c, code lost:
    
        if (r7.equals("remove") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0368, code lost:
    
        if (r7.equals("delete") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x037e, code lost:
    
        r1 = r1.i();
        r3.R = r0;
        r3.S = null;
        r3.T = null;
        r3.U = null;
        r3.X = 3;
        r1.getClass();
        r1 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.TK0(r1, r0, null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x039c, code lost:
    
        if (r1 != r4) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x039e, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x039f, code lost:
    
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:?, code lost:
    
        return defpackage.AbstractC0094Ax.r("success", "message", "Templates: ".concat(defpackage.AbstractC6552oM.Q(r2, "; ", null, null, defpackage.C7872tH0.g0, 30)), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0157, code lost:
    
        if (r7.equals("save") == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r7.equals("list") == false) goto L131;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(org.json.JSONObject r28, defpackage.C5625ku r29, defpackage.InterfaceC4174fU r30) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1094
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6549oL0.o(org.json.JSONObject, ku, fU):java.lang.Object");
    }
}
