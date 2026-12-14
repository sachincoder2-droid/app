package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import androidx.core.content.FileProvider;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zX0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9544zX0 implements InterfaceC3035bC2 {
    public static final Map g = PU0.g(new C5911ly1(EnumC4438gT.R, "com.instagram.android"), new C5911ly1(EnumC4438gT.S, "com.facebook.katana"), new C5911ly1(EnumC4438gT.T, "com.linkedin.android"), new C5911ly1(EnumC4438gT.U, "com.twitter.android"), new C5911ly1(EnumC4438gT.V, "com.whatsapp"), new C5911ly1(EnumC4438gT.W, "com.google.android.youtube"));
    public final C6734p21 a;
    public final Context b;
    public final C3208br2 c = new C3208br2(new C6061mX0(this, 0));
    public final C3208br2 d = new C3208br2(new C6061mX0(this, 1));
    public final C3208br2 e = new C3208br2(new C6061mX0(this, 2));
    public final List f = AbstractC6820pM.i("business_profile", "marketing_plan", "create_content", "content_calendar", "publish_content", "marketing_status", "cancel_marketing");

    public C9544zX0(C6734p21 c6734p21, Context context) {
        this.a = c6734p21;
        this.b = context;
    }

    public static JSONObject d(List list) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ek se zyada match hue - user se pucho kaun sa: ".concat(AbstractC6552oM.Q(list, "; ", null, null, C3640dU0.h0, 30)), false);
        if (!AbstractC8011tn2.o("ambiguous")) {
            jSONObjectR.put("_reason", "ambiguous");
        }
        return jSONObjectR;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    public static C5625ku e(C5625ku c5625ku, JSONObject jSONObject, ArrayList arrayList) {
        int i;
        ArrayList<C5911ly1> arrayList2 = new ArrayList(AbstractC6369nf3.g(jSONObject.optString("fields")));
        String strJ = AbstractC0094Ax.j("field", jSONObject);
        if (strJ.length() > 0) {
            arrayList2.add(new C5911ly1(strJ, jSONObject.optString("value")));
        }
        switch (AbstractC0094Ax.j("mode", jSONObject).toLowerCase(Locale.ROOT)) {
            case "append":
                i = 2;
                break;
            case "delete":
            case "remove":
                i = 3;
                break;
            case "add":
            case "jodo":
            case "plus":
                i = 2;
                break;
            case "hatao":
            case "minus":
                i = 3;
                break;
            default:
                i = 1;
                break;
        }
        for (C5911ly1 c5911ly1 : arrayList2) {
            AbstractC6101mf3 abstractC6101mf3A = AbstractC6369nf3.a(c5625ku, (String) c5911ly1.O, (String) c5911ly1.P, i);
            if (abstractC6101mf3A instanceof C4019eu) {
                c5625ku = ((C4019eu) abstractC6101mf3A).a;
            } else if (abstractC6101mf3A instanceof C4823hu) {
                C4823hu c4823hu = (C4823hu) abstractC6101mf3A;
                arrayList.add(AbstractC1329Mu.j(new StringBuilder("'"), c4823hu.a, "' koi field nahi hai (hain: ", AbstractC6552oM.Q(c4823hu.b, ", ", null, null, null, 62), ")."));
            } else if (abstractC6101mf3A instanceof C4287fu) {
                arrayList.add("'" + ((C4287fu) abstractC6101mf3A).a.O + "' ki value khaali thi, wo nahi badla.");
            } else if (abstractC6101mf3A instanceof C4555gu) {
                C4555gu c4555gu = (C4555gu) abstractC6101mf3A;
                arrayList.add(AbstractC1329Mu.j(new StringBuilder("'"), c4555gu.b, "' ", c4555gu.a.O, " me tha hi nahi."));
            }
        }
        return c5625ku;
    }

    public static final void j(StringBuilder sb, String str, String str2) {
        if (!AbstractC8011tn2.o(str2)) {
            sb.append(" | " + str + ": " + str2);
        }
    }

    public static AbstractC6923pj1 p(String str, List list) throws JSONException {
        C4170fT c4170fT = C4170fT.a;
        AbstractC9331yi3 abstractC9331yi3D = C4170fT.d(list, AbstractC5868ln2.s0(str).toString(), System.currentTimeMillis(), TimeZone.getDefault());
        if (abstractC9331yi3D instanceof C3100bT) {
            return new C5525kX0(((C3100bT) abstractC9331yi3D).a);
        }
        if (abstractC9331yi3D instanceof ZS) {
            return new C5793lX0(d(((ZS) abstractC9331yi3D).a));
        }
        if (!abstractC9331yi3D.equals(C2832aT.a)) {
            throw new C6288nN();
        }
        String strE = AbstractC8011tn2.o(str) ? "Kaun sa item? Din, title ya number batao." : AbstractC6079mb1.e("\"", str, "\" calendar me nahi mila.");
        String str2 = AbstractC8011tn2.o(str) ? "needs_input" : "not_found";
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strE, false);
        if (!AbstractC8011tn2.o(str2)) {
            jSONObjectR.put("_reason", str2);
        }
        return new C5793lX0(jSONObjectR);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7400rX0 c7400rX0;
        C9544zX0 c9544zX0;
        if (interfaceC4174fU instanceof C7400rX0) {
            c7400rX0 = (C7400rX0) interfaceC4174fU;
            int i = c7400rX0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7400rX0.U = i - Integer.MIN_VALUE;
            } else {
                c7400rX0 = new C7400rX0(this, interfaceC4174fU);
            }
        } else {
            c7400rX0 = new C7400rX0(this, interfaceC4174fU);
        }
        Object objF = c7400rX0.S;
        XU xu = XU.O;
        int i2 = c7400rX0.U;
        C0715Gw0 c0715Gw0 = HW0.i;
        switch (i2) {
            case 0:
                Gg3.i(objF);
                switch (str.hashCode()) {
                    case -1813565398:
                        if (str.equals("business_profile")) {
                            c7400rX0.U = 1;
                            objF = f(jSONObject, c7400rX0);
                            return objF == xu ? xu : objF;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -818028126:
                        if (str.equals("marketing_plan")) {
                            c7400rX0.U = 2;
                            objF = o(jSONObject, c7400rX0);
                            return objF == xu ? xu : objF;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -626089311:
                        if (str.equals("cancel_marketing")) {
                            C6734p21 c6734p21 = this.a;
                            BW0 bw0 = c6734p21.a.Q1;
                            if (bw0 == null || !bw0.j()) {
                                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi marketing ka kaam chal hi nahi raha.", false);
                                if (AbstractC8011tn2.o("nothing_to_do")) {
                                    return jSONObjectR;
                                }
                                jSONObjectR.put("_reason", "nothing_to_do");
                                return jSONObjectR;
                            }
                            bw0.f();
                            AbstractC5030if3.f(c6734p21.a.O, null, 0, new C9155y41(2, null), 3);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("success", true);
                            jSONObject2.put("message", "Marketing ka kaam rok diya.");
                            return jSONObject2;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -413861559:
                        if (str.equals("publish_content")) {
                            c7400rX0.U = 5;
                            objF = q(jSONObject, c7400rX0);
                            return objF == xu ? xu : objF;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -127287242:
                        if (str.equals("create_content")) {
                            c7400rX0.U = 3;
                            objF = h(jSONObject, c7400rX0);
                            return objF == xu ? xu : objF;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -52728789:
                        if (str.equals("marketing_status")) {
                            HW0 hw0E = c0715Gw0.e(this.b);
                            c7400rX0.R = this;
                            c7400rX0.U = 6;
                            Object objH = AbstractC5030if3.h(AbstractC5651l00.b, new FW0(hw0E, null), c7400rX0);
                            if (objH != xu) {
                                objH = UG2.a;
                            }
                            if (objH == xu) {
                                return xu;
                            }
                            c9544zX0 = this;
                            return AbstractC0094Ax.r("success", "message", c0715Gw0.e(c9544zX0.a.a.getApplicationContext()).e(), true);
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 27127876:
                        if (str.equals("content_calendar")) {
                            c7400rX0.U = 4;
                            objF = g(jSONObject, c7400rX0);
                            return objF == xu ? xu : objF;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                Gg3.i(objF);
            case 2:
                Gg3.i(objF);
            case 3:
                Gg3.i(objF);
            case 4:
                Gg3.i(objF);
            case 5:
                Gg3.i(objF);
            case 6:
                c9544zX0 = c7400rX0.R;
                Gg3.i(objF);
                return AbstractC0094Ax.r("success", "message", c0715Gw0.e(c9544zX0.a.a.getApplicationContext()).e(), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("business_profile"), C7854tC2.a("marketing_plan"), C7854tC2.a("create_content"), C7854tC2.a("content_calendar"), C7854tC2.a("publish_content"), C7854tC2.a("marketing_status"), C7854tC2.a("cancel_marketing"));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:169:0x0468  */
    /* JADX WARN: Code duplicated, block: B:172:0x0475  */
    /* JADX WARN: Code duplicated, block: B:175:0x0482  */
    /* JADX WARN: Code duplicated, block: B:178:0x0490  */
    /* JADX WARN: Code duplicated, block: B:182:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:191:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:211:0x0572  */
    /* JADX WARN: Code duplicated, block: B:225:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0119  */
    /* JADX WARN: Code duplicated, block: B:41:0x0124  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x0137 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x0138  */
    /* JADX WARN: Code duplicated, block: B:49:0x013e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x038d, code lost:
    
        if (r5.equals("switch") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0397, code lost:
    
        if (r5.equals("remove") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x03a1, code lost:
    
        if (r5.equals("delete") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x03a5, code lost:
    
        r3.W = 13;
        r2 = i(r2, r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x03ad, code lost:
    
        if (r2 != r4) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03af, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03b7, code lost:
    
        if (r5.equals("create") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x03bf, code lost:
    
        if (r2.length() != 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x03c1, code lost:
    
        r1 = defpackage.AbstractC0094Ax.r("success", "message", "Business ka naam kya hai?", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x03cb, code lost:
    
        if (defpackage.AbstractC8011tn2.o("needs_input") == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x03ce, code lost:
    
        r1.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x03d1, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x03d2, code lost:
    
        r5 = k();
        r3.R = r24;
        r3.S = r1;
        r3.W = 5;
        r5.getClass();
        r2 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.C7768su(r5, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x03eb, code lost:
    
        if (r2 != r4) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x03ed, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x03ee, code lost:
    
        r5 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x04e6, code lost:
    
        if (r5.equals("activate") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x04ff, code lost:
    
        if (r2.length() != 0) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0501, code lost:
    
        r1 = defpackage.AbstractC0094Ax.r("success", "message", "Kis business pe switch karna hai?", false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x050b, code lost:
    
        if (defpackage.AbstractC8011tn2.o("needs_input") == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x050e, code lost:
    
        r1.put("_reason", "needs_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0511, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0512, code lost:
    
        r1 = k();
        r3.R = r24;
        r3.S = r2;
        r3.W = 10;
        r1.getClass();
        r1 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.C8572vu(r1, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x052c, code lost:
    
        if (r1 != r4) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x052e, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x052f, code lost:
    
        r5 = r24;
        r2 = r1;
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00e8, code lost:
    
        if (r5.equals("show") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0169, code lost:
    
        if (r5.equals("edit") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0174, code lost:
    
        if (r5.equals("use") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x017e, code lost:
    
        if (r5.equals("set") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0188, code lost:
    
        if (r5.equals("new") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0192, code lost:
    
        if (r5.equals("add") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x019a, code lost:
    
        if (r5.equals("") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a2, code lost:
    
        if (r2.length() != 0) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a4, code lost:
    
        r1 = k();
        r3.R = r24;
        r3.W = 1;
        r2 = r1.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b1, code lost:
    
        if (r2 != r4) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b3, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01b4, code lost:
    
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b8, code lost:
    
        r1 = k();
        r3.R = r24;
        r3.W = 2;
        r1.getClass();
        r2 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.C8572vu(r1, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01cf, code lost:
    
        if (r2 != r4) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d1, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02b5, code lost:
    
        if (r5.equals("update") == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02bd, code lost:
    
        if (r2.length() != 0) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02bf, code lost:
    
        r5 = k();
        r3.R = r24;
        r3.S = r1;
        r3.T = r2;
        r3.W = 7;
        r5 = r5.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02d0, code lost:
    
        if (r5 != r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x02d2, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x02d3, code lost:
    
        r8 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x02d7, code lost:
    
        r5 = k();
        r3.R = r24;
        r3.S = r1;
        r3.T = r2;
        r3.W = 8;
        r5.getClass();
        r5 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.C8572vu(r5, null, r2), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x02f3, code lost:
    
        if (r5 != r4) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02f5, code lost:
    
        return r4;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(org.json.JSONObject r25, defpackage.InterfaceC4174fU r26) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1570
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9544zX0.f(org.json.JSONObject, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:103:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:108:0x0311  */
    /* JADX WARN: Code duplicated, block: B:111:0x031b  */
    /* JADX WARN: Code duplicated, block: B:113:0x032b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x032c A[PHI: r1
  0x032c: PHI (r1v39 java.lang.Object) = (r1v15 java.lang.Object), (r1v1 java.lang.Object) binds: [B:112:0x0329, B:15:0x0056] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x032d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0339  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:142:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:148:0x042d  */
    /* JADX WARN: Code duplicated, block: B:150:0x043b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0446  */
    /* JADX WARN: Code duplicated, block: B:157:0x0454 A[LOOP:4: B:156:0x0452->B:157:0x0454, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:162:0x01ac A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x02e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:42:0x0102  */
    /* JADX WARN: Code duplicated, block: B:46:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x012e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x012f A[PHI: r1
  0x012f: PHI (r1v40 java.lang.Object) = (r1v36 java.lang.Object), (r1v1 java.lang.Object) binds: [B:50:0x012c, B:14:0x0051] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0130  */
    /* JADX WARN: Code duplicated, block: B:56:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:0x0142  */
    /* JADX WARN: Code duplicated, block: B:64:0x015d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0170  */
    /* JADX WARN: Code duplicated, block: B:68:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x0196  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:86:0x0203  */
    /* JADX WARN: Code duplicated, block: B:88:0x020f  */
    /* JADX WARN: Code duplicated, block: B:89:0x021b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0242  */
    /* JADX WARN: Code duplicated, block: B:93:0x0246  */
    /* JADX WARN: Code duplicated, block: B:97:0x027f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0294  */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0335, code lost:
    
        if (r7.equals("remove") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0341, code lost:
    
        if (r7.equals("delete") == false) goto L139;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0345, code lost:
    
        r0 = r14.optString("item");
        r5.getClass();
        r0 = p(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0354, code lost:
    
        if ((r0 instanceof defpackage.C5525kX0) == false) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0356, code lost:
    
        r1 = r5.l();
        r0 = ((defpackage.C5525kX0) r0).c;
        r2 = java.util.Collections.singletonList(new java.lang.Long(r0.a));
        r3.R = r5;
        r3.S = r0;
        r6 = null;
        r3.T = null;
        r3.W = 5;
        r1.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0381, code lost:
    
        if (defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.C9259yT(r1, r2, null), r3) != r4) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0383, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0384, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x03ac, code lost:
    
        if ((r0 instanceof defpackage.C5793lX0) == false) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x03b2, code lost:
    
        return ((defpackage.C5793lX0) r0).c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x03b8, code lost:
    
        throw new defpackage.C6288nN();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x03c1, code lost:
    
        if (r7.equals("create") == false) goto L139;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x02cd, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object g(org.json.JSONObject r40, defpackage.InterfaceC4174fU r41) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9544zX0.g(org.json.JSONObject, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0291  */
    /* JADX WARN: Code duplicated, block: B:103:0x0299  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:108:0x02af  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:136:0x030b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0341 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x0342 A[PHI: r1
  0x0342: PHI (r1v43 java.lang.Object) = (r1v23 java.lang.Object), (r1v1 java.lang.Object) binds: [B:138:0x033f, B:14:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0141  */
    /* JADX WARN: Code duplicated, block: B:44:0x0143  */
    /* JADX WARN: Code duplicated, block: B:46:0x014d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:49:0x015b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0161  */
    /* JADX WARN: Code duplicated, block: B:52:0x0165  */
    /* JADX WARN: Code duplicated, block: B:53:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x0185  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01d3 A[PHI: r1
  0x01d3: PHI (r1v42 java.lang.Object) = (r1v41 java.lang.Object), (r1v1 java.lang.Object) binds: [B:67:0x01d0, B:17:0x0045] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:78:0x0203  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x0207  */
    /* JADX WARN: Code duplicated, block: B:82:0x0212  */
    /* JADX WARN: Code duplicated, block: B:84:0x0220  */
    /* JADX WARN: Code duplicated, block: B:87:0x0238  */
    /* JADX WARN: Code duplicated, block: B:89:0x023e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0244  */
    /* JADX WARN: Code duplicated, block: B:94:0x0278  */
    public final Object h(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6865pX0 c6865pX0;
        JSONObject jSONObject2;
        C9544zX0 c9544zX0;
        String strJ;
        C4170fT c4170fT;
        String str;
        EnumC4438gT enumC4438gT;
        String str2;
        int i;
        JSONObject jSONObject3;
        String strP0;
        List list;
        long jCurrentTimeMillis;
        TimeZone timeZone;
        boolean zO;
        C3635dT c3635dT;
        AbstractC9331yi3 abstractC9331yi3D;
        C3100bT c3100bT;
        XS xs;
        Object c3367cT;
        YS ysM;
        int iOrdinal;
        int i2;
        int i3;
        int i4;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        String strJ2;
        C7586sC2 c7586sC2F;
        JSONObject jSONObjectJ;
        String str3;
        JSONObject jSONObjectR3;
        AbstractC9331yi3 abstractC9331yi3;
        JSONObject jSONObjectR4;
        if (interfaceC4174fU instanceof C6865pX0) {
            c6865pX0 = (C6865pX0) interfaceC4174fU;
            int i5 = c6865pX0.b0;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c6865pX0.b0 = i5 - Integer.MIN_VALUE;
            } else {
                c6865pX0 = new C6865pX0(this, interfaceC4174fU);
            }
        } else {
            c6865pX0 = new C6865pX0(this, interfaceC4174fU);
        }
        Object objA = c6865pX0.Z;
        XU xu = XU.O;
        int i6 = c6865pX0.b0;
        if (i6 == 0) {
            Gg3.i(objA);
            C9644zu c9644zuK = k();
            c6865pX0.R = this;
            jSONObject2 = jSONObject;
            c6865pX0.S = jSONObject2;
            c6865pX0.b0 = 1;
            objA = c9644zuK.a(c6865pX0);
            if (objA == xu) {
                return xu;
            }
            c9544zX0 = this;
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 == 3) {
                        Gg3.i(objA);
                        return objA;
                    }
                    if (i6 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objA);
                    return objA;
                }
                i = c6865pX0.Y;
                c4170fT = c6865pX0.X;
                str = c6865pX0.W;
                strJ = c6865pX0.V;
                EnumC4438gT enumC4438gT2 = c6865pX0.U;
                str2 = c6865pX0.T;
                jSONObject3 = c6865pX0.S;
                c9544zX0 = c6865pX0.R;
                Gg3.i(objA);
                enumC4438gT = enumC4438gT2;
                strP0 = strJ;
                list = (List) objA;
                YS.Q.getClass();
                YS ysM2 = C7191qj1.M(str2);
                C4170fT c4170fT2 = C4170fT.a;
                int i7 = i;
                jCurrentTimeMillis = System.currentTimeMillis();
                timeZone = TimeZone.getDefault();
                c4170fT.getClass();
                zO = AbstractC8011tn2.o(str);
                c3635dT = C3635dT.c;
                if (zO) {
                    c3367cT = c3635dT;
                } else {
                    abstractC9331yi3D = C4170fT.d(list, str, jCurrentTimeMillis, timeZone);
                    if (AbstractC8011tn2.o(strP0)) {
                        if (abstractC9331yi3D instanceof C3100bT) {
                            c3100bT = (C3100bT) abstractC9331yi3D;
                        } else {
                            c3100bT = null;
                        }
                        if (c3100bT != null || (xs = c3100bT.a) == null || xs.c() || !(ysM2 == null || ysM2 == xs.c)) {
                            c3367cT = c3635dT;
                        } else {
                            c3367cT = new C3367cT(xs);
                        }
                    } else if (abstractC9331yi3D instanceof C3100bT) {
                        c3367cT = new C3367cT(((C3100bT) abstractC9331yi3D).a);
                    } else {
                        c3367cT = new C3902eT(abstractC9331yi3D);
                    }
                }
                if (c3367cT instanceof C3367cT) {
                    XS xs2 = ((C3367cT) c3367cT).c;
                    DW0 dw0 = new DW0(7, xs2.b(), xs2.d, xs2.c, xs2.m, 0, null, null, xs2.a, 0, 0, null, null, 0, null, 32480);
                    c6865pX0.R = null;
                    c6865pX0.S = null;
                    c6865pX0.T = null;
                    c6865pX0.U = null;
                    c6865pX0.V = null;
                    c6865pX0.W = null;
                    c6865pX0.X = null;
                    c6865pX0.b0 = 3;
                    objA = c9544zX0.r(dw0, c6865pX0);
                    if (objA == xu) {
                        return xu;
                    }
                    return objA;
                }
                if (c3367cT instanceof C3902eT) {
                    abstractC9331yi3 = ((C3902eT) c3367cT).c;
                    if (abstractC9331yi3 instanceof ZS) {
                        List list2 = ((ZS) abstractC9331yi3).a;
                        c9544zX0.getClass();
                        return d(list2);
                    }
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", str, "\" calendar me nahi mila - 'calendar dikhao' se dekh lo, ya topic batao to naya likh du."), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "not_found");
                    return jSONObjectR4;
                }
                c3367cT.equals(c3635dT);
                if (str2.equals("repurpose")) {
                    strJ2 = AbstractC0094Ax.j("source", jSONObject3);
                    if (strJ2.length() < 200) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("Repurpose ke liye poora blog/transcript text chahiye (abhi ", strJ2.length(), " characters mile). User se bolo Chat me paste kare, phir text_arg='source' ke saath bhejo."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3;
                    }
                    if (AbstractC8011tn2.o(strP0)) {
                        strP0 = AbstractC5868ln2.p0(40, strJ2);
                    }
                    c7586sC2F = c9544zX0.a.f(new DW0(5, strP0, enumC4438gT, null, null, 0, null, strJ2, 0L, 0, 0, null, null, 0, null, 32632), true);
                    if (c7586sC2F != null) {
                        return AbstractC0094Ax.r("success", "message", "Repurpose shuru - 5 posts, 3 reels aur 1 carousel bana rahi hoon, ek-do minute me bata dungi.", true);
                    }
                    jSONObjectJ = AbstractC7896tN0.j("success", false);
                    jSONObjectJ.put("message", c7586sC2F.a);
                    str3 = c7586sC2F.b;
                    if (str3 != null && !AbstractC8011tn2.o(str3)) {
                        jSONObjectJ.put("_reason", str3);
                    }
                    return jSONObjectJ;
                }
                ysM = C7191qj1.M(str2);
                if (ysM == null) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kya banana hai - post, reel_script, carousel, story, blog_brief ya repurpose?", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                if (strP0.length() == 0) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Kis topic pe ", ysM.P.toLowerCase(Locale.ROOT), " chahiye?"), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                iOrdinal = ysM.ordinal();
                if (iOrdinal != 1) {
                    i2 = 3;
                } else if (iOrdinal != 2) {
                    i2 = 4;
                } else if (iOrdinal != 4) {
                    i2 = 2;
                } else {
                    i2 = 8;
                }
                if (ysM == YS.S || i7 <= 0) {
                    i3 = 30;
                } else {
                    i3 = i7;
                }
                if (ysM == YS.T || i7 <= 0) {
                    i4 = 6;
                } else {
                    i4 = i7;
                }
                DW0 dw1 = new DW0(i2, strP0, enumC4438gT, ysM, null, 0, null, null, 0L, i3, i4, null, null, 0, null, 31216);
                c6865pX0.R = null;
                c6865pX0.S = null;
                c6865pX0.T = null;
                c6865pX0.U = null;
                c6865pX0.V = null;
                c6865pX0.W = null;
                c6865pX0.X = null;
                c6865pX0.b0 = 4;
                objA = c9544zX0.r(dw1, c6865pX0);
                if (objA == xu) {
                    return xu;
                }
                return objA;
            }
            jSONObject2 = c6865pX0.S;
            C9544zX0 c9544zX1 = c6865pX0.R;
            Gg3.i(objA);
            c9544zX0 = c9544zX1;
        }
        C5625ku c5625ku = (C5625ku) objA;
        if (c5625ku == null) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR5.put("_reason", "needs_input");
            }
            return jSONObjectR5;
        }
        String lowerCase = AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT);
        H53 h53 = EnumC4438gT.Q;
        String strOptString = jSONObject2.optString("platform");
        h53.getClass();
        EnumC4438gT enumC4438gTT = H53.t(strOptString);
        if (enumC4438gTT == null && (enumC4438gTT = H53.t((String) AbstractC6552oM.I(c5625ku.d()))) == null) {
            enumC4438gTT = EnumC4438gT.R;
        }
        strJ = AbstractC0094Ax.j("topic", jSONObject2);
        int iOptInt = jSONObject2.optInt("length", 0);
        String strJ3 = AbstractC0094Ax.j("item", jSONObject2);
        c4170fT = C4170fT.a;
        FT ftL = c9544zX0.l();
        c6865pX0.R = c9544zX0;
        c6865pX0.S = jSONObject2;
        c6865pX0.T = lowerCase;
        c6865pX0.U = enumC4438gTT;
        c6865pX0.V = strJ;
        c6865pX0.W = strJ3;
        c6865pX0.X = c4170fT;
        c6865pX0.Y = iOptInt;
        JSONObject jSONObject4 = jSONObject2;
        c6865pX0.b0 = 2;
        ftL.getClass();
        EnumC4438gT enumC4438gT3 = enumC4438gTT;
        objA = AbstractC5030if3.h(AbstractC5651l00.b, new CT(ftL, c5625ku.a, null), c6865pX0);
        if (objA == xu) {
            return xu;
        }
        str = strJ3;
        enumC4438gT = enumC4438gT3;
        str2 = lowerCase;
        i = iOptInt;
        jSONObject3 = jSONObject4;
        strP0 = strJ;
        list = (List) objA;
        YS.Q.getClass();
        YS ysM3 = C7191qj1.M(str2);
        C4170fT c4170fT3 = C4170fT.a;
        int i8 = i;
        jCurrentTimeMillis = System.currentTimeMillis();
        timeZone = TimeZone.getDefault();
        c4170fT.getClass();
        zO = AbstractC8011tn2.o(str);
        c3635dT = C3635dT.c;
        if (zO) {
            c3367cT = c3635dT;
        } else {
            abstractC9331yi3D = C4170fT.d(list, str, jCurrentTimeMillis, timeZone);
            if (AbstractC8011tn2.o(strP0)) {
                if (abstractC9331yi3D instanceof C3100bT) {
                    c3100bT = (C3100bT) abstractC9331yi3D;
                } else {
                    c3100bT = null;
                }
                if (c3100bT != null) {
                    c3367cT = c3635dT;
                } else {
                    c3367cT = c3635dT;
                }
            } else if (abstractC9331yi3D instanceof C3100bT) {
                c3367cT = new C3367cT(((C3100bT) abstractC9331yi3D).a);
            } else {
                c3367cT = new C3902eT(abstractC9331yi3D);
            }
        }
        if (c3367cT instanceof C3367cT) {
            XS xs3 = ((C3367cT) c3367cT).c;
            DW0 dw2 = new DW0(7, xs3.b(), xs3.d, xs3.c, xs3.m, 0, null, null, xs3.a, 0, 0, null, null, 0, null, 32480);
            c6865pX0.R = null;
            c6865pX0.S = null;
            c6865pX0.T = null;
            c6865pX0.U = null;
            c6865pX0.V = null;
            c6865pX0.W = null;
            c6865pX0.X = null;
            c6865pX0.b0 = 3;
            objA = c9544zX0.r(dw2, c6865pX0);
            if (objA == xu) {
                return xu;
            }
            return objA;
        }
        if (c3367cT instanceof C3902eT) {
            abstractC9331yi3 = ((C3902eT) c3367cT).c;
            if (abstractC9331yi3 instanceof ZS) {
                List list3 = ((ZS) abstractC9331yi3).a;
                c9544zX0.getClass();
                return d(list3);
            }
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", str, "\" calendar me nahi mila - 'calendar dikhao' se dekh lo, ya topic batao to naya likh du."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "not_found");
            return jSONObjectR4;
        }
        c3367cT.equals(c3635dT);
        if (str2.equals("repurpose")) {
            strJ2 = AbstractC0094Ax.j("source", jSONObject3);
            if (strJ2.length() < 200) {
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.g("Repurpose ke liye poora blog/transcript text chahiye (abhi ", strJ2.length(), " characters mile). User se bolo Chat me paste kare, phir text_arg='source' ke saath bhejo."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR3.put("_reason", "needs_input");
                }
                return jSONObjectR3;
            }
            if (AbstractC8011tn2.o(strP0)) {
                strP0 = AbstractC5868ln2.p0(40, strJ2);
            }
            c7586sC2F = c9544zX0.a.f(new DW0(5, strP0, enumC4438gT, null, null, 0, null, strJ2, 0L, 0, 0, null, null, 0, null, 32632), true);
            if (c7586sC2F != null) {
                return AbstractC0094Ax.r("success", "message", "Repurpose shuru - 5 posts, 3 reels aur 1 carousel bana rahi hoon, ek-do minute me bata dungi.", true);
            }
            jSONObjectJ = AbstractC7896tN0.j("success", false);
            jSONObjectJ.put("message", c7586sC2F.a);
            str3 = c7586sC2F.b;
            if (str3 != null) {
                jSONObjectJ.put("_reason", str3);
            }
            return jSONObjectJ;
        }
        ysM = C7191qj1.M(str2);
        if (ysM == null) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kya banana hai - post, reel_script, carousel, story, blog_brief ya repurpose?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        if (strP0.length() == 0) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Kis topic pe ", ysM.P.toLowerCase(Locale.ROOT), " chahiye?"), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        iOrdinal = ysM.ordinal();
        if (iOrdinal != 1) {
            i2 = 3;
        } else if (iOrdinal != 2) {
            i2 = 4;
        } else if (iOrdinal != 4) {
            i2 = 2;
        } else {
            i2 = 8;
        }
        if (ysM == YS.S) {
            i3 = 30;
        } else {
            i3 = 30;
        }
        if (ysM == YS.T) {
            i4 = 6;
        } else {
            i4 = 6;
        }
        DW0 dw3 = new DW0(i2, strP0, enumC4438gT, ysM, null, 0, null, null, 0L, i3, i4, null, null, 0, null, 31216);
        c6865pX0.R = null;
        c6865pX0.S = null;
        c6865pX0.T = null;
        c6865pX0.U = null;
        c6865pX0.V = null;
        c6865pX0.W = null;
        c6865pX0.X = null;
        c6865pX0.b0 = 4;
        objA = c9544zX0.r(dw3, c6865pX0);
        if (objA == xu) {
            return xu;
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:101:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:35:0x0134  */
    /* JADX WARN: Code duplicated, block: B:38:0x0148  */
    /* JADX WARN: Code duplicated, block: B:40:0x014c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0171  */
    /* JADX WARN: Code duplicated, block: B:46:0x0194 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0195  */
    /* JADX WARN: Code duplicated, block: B:50:0x01af  */
    /* JADX WARN: Code duplicated, block: B:60:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x0222  */
    /* JADX WARN: Code duplicated, block: B:72:0x0226  */
    /* JADX WARN: Code duplicated, block: B:74:0x0248 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0249  */
    /* JADX WARN: Code duplicated, block: B:78:0x026a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x028d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0291 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:90:0x02b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:94:0x02db  */
    /* JADX WARN: Code duplicated, block: B:95:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e1 A[RETURN] */
    public final Object i(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7133qX0 c7133qX0;
        JSONObject jSONObject2;
        C9544zX0 c9544zX0;
        C5625ku c5625ku;
        C9544zX0 c9544zX1;
        Object objH;
        C9544zX0 c9544zX2;
        C5625ku c5625ku2;
        JSONObject jSONObjectR;
        int size;
        C9544zX0 c9544zX3;
        C5625ku c5625ku3;
        int i;
        int size2;
        String strD;
        String str2;
        C9544zX0 c9544zX4;
        F42 f42;
        C9644zu c9644zuK;
        long j;
        C5625ku c5625ku4;
        JSONObject jSONObjectR2;
        FT ftL;
        long j2;
        Object objH2;
        Object objH3;
        C9544zX0 c9544zX5;
        Object obj;
        Object objH4;
        Object obj2;
        Context context;
        C5625ku c5625ku5;
        String str3 = str;
        if (interfaceC4174fU instanceof C7133qX0) {
            c7133qX0 = (C7133qX0) interfaceC4174fU;
            int i2 = c7133qX0.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7133qX0.X = i2 - Integer.MIN_VALUE;
            } else {
                c7133qX0 = new C7133qX0(this, interfaceC4174fU);
            }
        } else {
            c7133qX0 = new C7133qX0(this, interfaceC4174fU);
        }
        Object objH5 = c7133qX0.V;
        XU xu = XU.O;
        int i3 = c7133qX0.X;
        C7057qE0 c7057qE0 = C2801aL0.i;
        UG2 ug2 = UG2.a;
        switch (i3) {
            case 0:
                Gg3.i(objH5);
                if (str.length() == 0) {
                    JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Kaun sa business delete karna hai? Naam batao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                    return jSONObjectR3;
                }
                C9644zu c9644zuK2 = k();
                c7133qX0.R = this;
                c7133qX0.S = str3;
                jSONObject2 = jSONObject;
                c7133qX0.T = jSONObject2;
                c7133qX0.X = 1;
                c9644zuK2.getClass();
                objH5 = AbstractC5030if3.h(AbstractC5651l00.b, new C8572vu(c9644zuK2, null, str3), c7133qX0);
                if (objH5 == xu) {
                    return xu;
                }
                c9544zX0 = this;
                c5625ku = (C5625ku) objH5;
                if (c5625ku == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", str3, "\" naam ka business nahi mila."), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                FT ftL2 = c9544zX0.l();
                c7133qX0.R = c9544zX0;
                c7133qX0.S = jSONObject2;
                c7133qX0.T = c5625ku;
                c7133qX0.X = 2;
                ftL2.getClass();
                c9544zX1 = c9544zX0;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new CT(ftL2, c5625ku.a, null), c7133qX0);
                if (objH == xu) {
                    return xu;
                }
                c9544zX2 = c9544zX1;
                c5625ku2 = c5625ku;
                objH5 = objH;
                size = ((List) objH5).size();
                C2801aL0 c2801aL0K = c7057qE0.k(c9544zX2.b);
                long j3 = c5625ku2.a;
                c7133qX0.R = c9544zX2;
                c7133qX0.S = jSONObject2;
                c7133qX0.T = c5625ku2;
                c7133qX0.U = size;
                c7133qX0.X = 3;
                objH5 = c2801aL0K.d(j3, c7133qX0);
                if (objH5 == xu) {
                    return xu;
                }
                c9544zX3 = c9544zX2;
                c5625ku3 = c5625ku2;
                i = size;
                size2 = i + ((List) objH5).size();
                strD = AbstractC6079mb1.d(c5625ku3.a, "delete_business:");
                if (jSONObject2.has("confirmed") || !jSONObject2.optBoolean("confirmed", false)) {
                    str2 = strD;
                    c9544zX4 = c9544zX3;
                    f42 = null;
                } else {
                    K42 k42 = K42.a;
                    c7133qX0.R = c9544zX3;
                    c7133qX0.S = c5625ku3;
                    c7133qX0.T = strD;
                    c7133qX0.U = size2;
                    c7133qX0.X = 4;
                    objH5 = K42.a.c(strD, c5625ku3.b, "business_profile", 1500L, (24 & 16) != 0, c7133qX0);
                    if (objH5 == xu) {
                        return xu;
                    }
                    str2 = strD;
                    f42 = (F42) objH5;
                    c9544zX4 = c9544zX3;
                }
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, c5625ku3.b), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str2, c5625ku3.b, false, 12);
                    }
                    String str4 = c5625ku3.b;
                    K42 k43 = K42.a;
                    String strL = K42.l(f42);
                    StringBuilder sbL = AbstractC1329Mu.l("CONFIRM_REQUIRED - \"", size2, str4, "\" delete karne se uske ", " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.");
                    sbL.append(strL);
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbL.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                c9644zuK = c9544zX4.k();
                j = c5625ku3.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku3;
                c7133qX0.T = null;
                c7133qX0.U = size2;
                c7133qX0.X = 5;
                c9644zuK.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C8036tu(c9644zuK, j, null), c7133qX0) == xu) {
                    return xu;
                }
                c5625ku4 = c5625ku3;
                ftL = c9544zX4.l();
                j2 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 6;
                ftL.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C9527zT(ftL, j2, null), c7133qX0) == xu) {
                    return xu;
                }
                C5991mF2 c5991mF2Y = C5991mF2.g.y(c9544zX4.b);
                long j4 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y, j4, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K2 = c7057qE0.k(c9544zX4.b);
                long j5 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K2, j5, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D = EH0.i.d(c9544zX5.b);
                long j6 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D, j6, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 1:
                JSONObject jSONObject3 = (JSONObject) c7133qX0.T;
                String str5 = (String) c7133qX0.S;
                c9544zX0 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                jSONObject2 = jSONObject3;
                str3 = str5;
                c5625ku = (C5625ku) objH5;
                if (c5625ku == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", str3, "\" naam ka business nahi mila."), false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                FT ftL3 = c9544zX0.l();
                c7133qX0.R = c9544zX0;
                c7133qX0.S = jSONObject2;
                c7133qX0.T = c5625ku;
                c7133qX0.X = 2;
                ftL3.getClass();
                c9544zX1 = c9544zX0;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new CT(ftL3, c5625ku.a, null), c7133qX0);
                if (objH == xu) {
                    return xu;
                }
                c9544zX2 = c9544zX1;
                c5625ku2 = c5625ku;
                objH5 = objH;
                size = ((List) objH5).size();
                C2801aL0 c2801aL0K3 = c7057qE0.k(c9544zX2.b);
                long j7 = c5625ku2.a;
                c7133qX0.R = c9544zX2;
                c7133qX0.S = jSONObject2;
                c7133qX0.T = c5625ku2;
                c7133qX0.U = size;
                c7133qX0.X = 3;
                objH5 = c2801aL0K3.d(j7, c7133qX0);
                if (objH5 == xu) {
                    return xu;
                }
                c9544zX3 = c9544zX2;
                c5625ku3 = c5625ku2;
                i = size;
                size2 = i + ((List) objH5).size();
                strD = AbstractC6079mb1.d(c5625ku3.a, "delete_business:");
                if (jSONObject2.has("confirmed")) {
                    break;
                }
                str2 = strD;
                c9544zX4 = c9544zX3;
                f42 = null;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, c5625ku3.b), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str2, c5625ku3.b, false, 12);
                    }
                    String str6 = c5625ku3.b;
                    K42 k44 = K42.a;
                    String strL2 = K42.l(f42);
                    StringBuilder sbL2 = AbstractC1329Mu.l("CONFIRM_REQUIRED - \"", size2, str6, "\" delete karne se uske ", " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.");
                    sbL2.append(strL2);
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbL2.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                c9644zuK = c9544zX4.k();
                j = c5625ku3.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku3;
                c7133qX0.T = null;
                c7133qX0.U = size2;
                c7133qX0.X = 5;
                c9644zuK.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C8036tu(c9644zuK, j, null), c7133qX0) == xu) {
                    return xu;
                }
                c5625ku4 = c5625ku3;
                ftL = c9544zX4.l();
                j2 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 6;
                ftL.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C9527zT(ftL, j2, null), c7133qX0) == xu) {
                    return xu;
                }
                C5991mF2 c5991mF2Y2 = C5991mF2.g.y(c9544zX4.b);
                long j8 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y2, j8, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K4 = c7057qE0.k(c9544zX4.b);
                long j9 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K4, j9, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D2 = EH0.i.d(c9544zX5.b);
                long j10 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D2, j10, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU2 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 2:
                c5625ku2 = (C5625ku) c7133qX0.T;
                jSONObject2 = (JSONObject) c7133qX0.S;
                c9544zX2 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                size = ((List) objH5).size();
                C2801aL0 c2801aL0K5 = c7057qE0.k(c9544zX2.b);
                long j11 = c5625ku2.a;
                c7133qX0.R = c9544zX2;
                c7133qX0.S = jSONObject2;
                c7133qX0.T = c5625ku2;
                c7133qX0.U = size;
                c7133qX0.X = 3;
                objH5 = c2801aL0K5.d(j11, c7133qX0);
                if (objH5 == xu) {
                    return xu;
                }
                c9544zX3 = c9544zX2;
                c5625ku3 = c5625ku2;
                i = size;
                size2 = i + ((List) objH5).size();
                strD = AbstractC6079mb1.d(c5625ku3.a, "delete_business:");
                if (jSONObject2.has("confirmed")) {
                    break;
                }
                str2 = strD;
                c9544zX4 = c9544zX3;
                f42 = null;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, c5625ku3.b), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str2, c5625ku3.b, false, 12);
                    }
                    String str7 = c5625ku3.b;
                    K42 k45 = K42.a;
                    String strL3 = K42.l(f42);
                    StringBuilder sbL3 = AbstractC1329Mu.l("CONFIRM_REQUIRED - \"", size2, str7, "\" delete karne se uske ", " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.");
                    sbL3.append(strL3);
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbL3.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                c9644zuK = c9544zX4.k();
                j = c5625ku3.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku3;
                c7133qX0.T = null;
                c7133qX0.U = size2;
                c7133qX0.X = 5;
                c9644zuK.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C8036tu(c9644zuK, j, null), c7133qX0) == xu) {
                    return xu;
                }
                c5625ku4 = c5625ku3;
                ftL = c9544zX4.l();
                j2 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 6;
                ftL.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C9527zT(ftL, j2, null), c7133qX0) == xu) {
                    return xu;
                }
                C5991mF2 c5991mF2Y3 = C5991mF2.g.y(c9544zX4.b);
                long j12 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y3, j12, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K6 = c7057qE0.k(c9544zX4.b);
                long j13 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K6, j13, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D3 = EH0.i.d(c9544zX5.b);
                long j14 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D3, j14, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU3 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 3:
                i = c7133qX0.U;
                C5625ku c5625ku6 = (C5625ku) c7133qX0.T;
                JSONObject jSONObject4 = (JSONObject) c7133qX0.S;
                c9544zX3 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                ug2 = ug2;
                c5625ku3 = c5625ku6;
                jSONObject2 = jSONObject4;
                size2 = i + ((List) objH5).size();
                strD = AbstractC6079mb1.d(c5625ku3.a, "delete_business:");
                if (jSONObject2.has("confirmed")) {
                    break;
                }
                str2 = strD;
                c9544zX4 = c9544zX3;
                f42 = null;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, c5625ku3.b), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str2, c5625ku3.b, false, 12);
                    }
                    String str8 = c5625ku3.b;
                    K42 k46 = K42.a;
                    String strL4 = K42.l(f42);
                    StringBuilder sbL4 = AbstractC1329Mu.l("CONFIRM_REQUIRED - \"", size2, str8, "\" delete karne se uske ", " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.");
                    sbL4.append(strL4);
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbL4.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                c9644zuK = c9544zX4.k();
                j = c5625ku3.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku3;
                c7133qX0.T = null;
                c7133qX0.U = size2;
                c7133qX0.X = 5;
                c9644zuK.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C8036tu(c9644zuK, j, null), c7133qX0) == xu) {
                    return xu;
                }
                c5625ku4 = c5625ku3;
                ftL = c9544zX4.l();
                j2 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 6;
                ftL.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C9527zT(ftL, j2, null), c7133qX0) == xu) {
                    return xu;
                }
                C5991mF2 c5991mF2Y4 = C5991mF2.g.y(c9544zX4.b);
                long j15 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y4, j15, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K7 = c7057qE0.k(c9544zX4.b);
                long j16 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K7, j16, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D4 = EH0.i.d(c9544zX5.b);
                long j17 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D4, j17, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU4 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 4:
                size2 = c7133qX0.U;
                str2 = (String) c7133qX0.T;
                c5625ku3 = (C5625ku) c7133qX0.S;
                c9544zX3 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                ug2 = ug2;
                f42 = (F42) objH5;
                c9544zX4 = c9544zX3;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, c5625ku3.b), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str2, c5625ku3.b, false, 12);
                    }
                    String str9 = c5625ku3.b;
                    K42 k47 = K42.a;
                    String strL5 = K42.l(f42);
                    StringBuilder sbL5 = AbstractC1329Mu.l("CONFIRM_REQUIRED - \"", size2, str9, "\" delete karne se uske ", " content items aur leads bhi hamesha ke liye chale jayenge. User se saaf pucho; haan bole tabhi confirmed=true ke saath dobara call karo.");
                    sbL5.append(strL5);
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", sbL5.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                c9644zuK = c9544zX4.k();
                j = c5625ku3.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku3;
                c7133qX0.T = null;
                c7133qX0.U = size2;
                c7133qX0.X = 5;
                c9644zuK.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C8036tu(c9644zuK, j, null), c7133qX0) == xu) {
                    return xu;
                }
                c5625ku4 = c5625ku3;
                ftL = c9544zX4.l();
                j2 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 6;
                ftL.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C9527zT(ftL, j2, null), c7133qX0) == xu) {
                    return xu;
                }
                C5991mF2 c5991mF2Y5 = C5991mF2.g.y(c9544zX4.b);
                long j18 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y5, j18, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K8 = c7057qE0.k(c9544zX4.b);
                long j19 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K8, j19, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D5 = EH0.i.d(c9544zX5.b);
                long j110 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D5, j110, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU5 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 5:
                size2 = c7133qX0.U;
                c5625ku4 = (C5625ku) c7133qX0.S;
                c9544zX4 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                ug2 = ug2;
                ftL = c9544zX4.l();
                j2 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 6;
                ftL.getClass();
                if (AbstractC5030if3.h(AbstractC5651l00.b, new C9527zT(ftL, j2, null), c7133qX0) == xu) {
                    return xu;
                }
                C5991mF2 c5991mF2Y6 = C5991mF2.g.y(c9544zX4.b);
                long j111 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y6, j111, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K9 = c7057qE0.k(c9544zX4.b);
                long j112 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K9, j112, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D6 = EH0.i.d(c9544zX5.b);
                long j113 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D6, j113, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU6 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 6:
                size2 = c7133qX0.U;
                c5625ku4 = (C5625ku) c7133qX0.S;
                c9544zX4 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                ug2 = ug2;
                C5991mF2 c5991mF2Y7 = C5991mF2.g.y(c9544zX4.b);
                long j114 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 7;
                objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C5187jF2(c5991mF2Y7, j114, null), c7133qX0);
                if (objH2 != xu) {
                    objH2 = ug2;
                }
                if (objH2 == xu) {
                    return xu;
                }
                C2801aL0 c2801aL0K10 = c7057qE0.k(c9544zX4.b);
                long j115 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K10, j115, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D7 = EH0.i.d(c9544zX5.b);
                long j116 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D7, j116, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU7 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 7:
                size2 = c7133qX0.U;
                c5625ku4 = (C5625ku) c7133qX0.S;
                c9544zX4 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                ug2 = ug2;
                C2801aL0 c2801aL0K11 = c7057qE0.k(c9544zX4.b);
                long j117 = c5625ku4.a;
                c7133qX0.R = c9544zX4;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 8;
                objH3 = AbstractC5030if3.h(AbstractC5651l00.b, new SK0(c2801aL0K11, j117, null), c7133qX0);
                if (objH3 != xu) {
                    objH3 = ug2;
                }
                if (objH3 == xu) {
                    return xu;
                }
                c9544zX5 = c9544zX4;
                EH0 eh0D8 = EH0.i.d(c9544zX5.b);
                long j118 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D8, j118, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU8 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 8:
                size2 = c7133qX0.U;
                c5625ku4 = (C5625ku) c7133qX0.S;
                c9544zX5 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                ug2 = ug2;
                EH0 eh0D9 = EH0.i.d(c9544zX5.b);
                long j119 = c5625ku4.a;
                c7133qX0.R = c9544zX5;
                c7133qX0.S = c5625ku4;
                c7133qX0.U = size2;
                c7133qX0.X = 9;
                obj = null;
                objH4 = AbstractC5030if3.h(AbstractC5651l00.b, new C9480zH0(eh0D9, j119, null), c7133qX0);
                if (objH4 == xu) {
                    obj2 = objH4;
                } else {
                    obj2 = ug2;
                }
                if (obj2 == xu) {
                    return xu;
                }
                C3639dU c3639dU9 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 9:
                size2 = c7133qX0.U;
                c5625ku4 = (C5625ku) c7133qX0.S;
                c9544zX5 = (C9544zX0) c7133qX0.R;
                Gg3.i(objH5);
                obj = null;
                C3639dU c3639dU10 = MW0.a;
                context = c9544zX5.b;
                c7133qX0.R = c5625ku4;
                c7133qX0.S = obj;
                c7133qX0.U = size2;
                c7133qX0.X = 10;
                if (MW0.c(context, c7133qX0) == xu) {
                    return xu;
                }
                c5625ku5 = c5625ku4;
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            case 10:
                size2 = c7133qX0.U;
                c5625ku5 = (C5625ku) c7133qX0.R;
                Gg3.i(objH5);
                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.i("\"", c5625ku5.b, "\" aur uske ", size2, " items delete ho gaye."), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final C9644zu k() {
        return (C9644zu) this.c.getValue();
    }

    public final FT l() {
        return (FT) this.d.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0108  */
    /* JADX WARN: Code duplicated, block: B:44:0x0145 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x0151  */
    /* JADX WARN: Code duplicated, block: B:51:0x0158  */
    /* JADX WARN: Code duplicated, block: B:54:0x0167  */
    /* JADX WARN: Code duplicated, block: B:59:0x018f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x0190  */
    /* JADX WARN: Code duplicated, block: B:63:0x019e  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01ea A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:71:0x01e4, B:73:0x01ea, B:76:0x01f3), top: B:89:0x01e4 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0210  */
    /* JADX WARN: Code duplicated, block: B:82:0x021b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0220  */
    /* JADX WARN: Code duplicated, block: B:85:0x022d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0161 A[SYNTHETIC] */
    public final Object m(XS xs, String str, InterfaceC4174fU interfaceC4174fU) {
        C7668sX0 c7668sX0;
        List list;
        XS xs2;
        C9544zX0 c9544zX0;
        String str2;
        C5776lT c5776lT;
        Object objA;
        C9544zX0 c9544zX1;
        List list2;
        FT ftL;
        XS xsA;
        ArrayList arrayList;
        Iterator it;
        C9544zX0 c9544zX2;
        XS xs3;
        Uri uriT;
        List list3;
        String str3;
        Intent intent;
        Object nu1;
        boolean z;
        String strE;
        String strK;
        XS xs4 = xs;
        String str4 = str;
        Context context = this.b;
        if (interfaceC4174fU instanceof C7668sX0) {
            c7668sX0 = (C7668sX0) interfaceC4174fU;
            int i = c7668sX0.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7668sX0.Z = i - Integer.MIN_VALUE;
            } else {
                c7668sX0 = new C7668sX0(this, interfaceC4174fU);
            }
        } else {
            c7668sX0 = new C7668sX0(this, interfaceC4174fU);
        }
        Object objH = c7668sX0.X;
        XU xu = XU.O;
        int i2 = c7668sX0.Z;
        if (i2 == 0) {
            Gg3.i(objH);
            try {
                ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Maya content", str4));
            } catch (Throwable unused) {
            }
            list = xs4.t;
            if (xs4.c == YS.T && list.isEmpty()) {
                c5776lT = C5776lT.a;
                C9644zu c9644zuK = k();
                c7668sX0.R = this;
                c7668sX0.S = xs4;
                c7668sX0.T = str4;
                c7668sX0.U = c5776lT;
                c7668sX0.V = context;
                c7668sX0.W = xs4;
                c7668sX0.Z = 1;
                objA = c9644zuK.a(c7668sX0);
                if (objA == xu) {
                    return xu;
                }
                xs2 = xs4;
                c9544zX1 = this;
            } else {
                xs2 = xs4;
                c9544zX0 = this;
                str2 = str4;
            }
            if (xs2.c == YS.S) {
                return AbstractC0094Ax.r("success", "message", "HANDED_OFF - ye reel ka SCRIPT hai, video nahi. Caption aur hashtags clipboard me copy kar diye. Reel shoot karke 'post_to_social' se daal sakte ho. Maine kuch post NAHI kiya; ho jaaye to bolo 'ye post ho gaya'.", true);
            }
            arrayList = new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
                uriT = c9544zX0.t((String) it.next());
                if (uriT != null) {
                    arrayList.add(uriT);
                }
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C7936tX0 c7936tX0 = new C7936tX0(xs2, c9544zX0, null);
            c7668sX0.R = c9544zX0;
            c7668sX0.S = xs2;
            c7668sX0.T = str2;
            c7668sX0.U = arrayList;
            c7668sX0.Z = 4;
            objH = AbstractC5030if3.h(executorC8203uX, c7936tX0, c7668sX0);
            if (objH == xu) {
                return xu;
            }
            c9544zX2 = c9544zX0;
            xs3 = xs2;
            list3 = arrayList;
            str3 = (String) objH;
            if (list3.size() > 1) {
                intent = new Intent("android.intent.action.SEND_MULTIPLE");
                intent.setType("image/*");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(list3));
            } else if (list3.size() == 1) {
                intent = new Intent("android.intent.action.SEND");
                intent.setType("image/*");
                intent.putExtra("android.intent.extra.STREAM", (Parcelable) list3.get(0));
            } else {
                intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
            }
            intent.putExtra("android.intent.extra.TEXT", str2);
            intent.addFlags(1);
            if (str3 != null) {
                intent.setPackage(str3);
            }
            if (intent.getPackage() == null) {
                intent = Intent.createChooser(intent, "Share");
            }
            c9544zX2.b.startActivity(intent.addFlags(268435456));
            nu1 = UG2.a;
            z = !(nu1 instanceof NU1);
            if (list3.size() > 1) {
                strE = AbstractC0094Ax.e(list3.size(), " slides aur caption");
            } else {
                strE = "text";
            }
            if (z) {
                strK = AbstractC7055qD2.k(xs3.d.P, " ka share screen khol diya, ", strE, " ke saath");
            } else {
                strK = "share screen nahi khul payi";
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HANDED_OFF - ", strK, ", aur caption clipboard me copy hai. Post ka button USER ko dabana hai - maine post NAHI kiya. Jab ho jaaye to bolo 'ye post ho gaya', tab Published mark karungi."), true);
        }
        if (i2 == 1) {
            xs4 = c7668sX0.W;
            context = c7668sX0.V;
            C5776lT c5776lT2 = (C5776lT) c7668sX0.U;
            String str5 = c7668sX0.T;
            xs2 = c7668sX0.S;
            c9544zX1 = c7668sX0.R;
            Gg3.i(objH);
            c5776lT = c5776lT2;
            str4 = str5;
            objA = objH;
        } else if (i2 == 2) {
            str2 = c7668sX0.T;
            XS xs5 = c7668sX0.S;
            C9544zX0 c9544zX3 = c7668sX0.R;
            Gg3.i(objH);
            xs2 = xs5;
            c9544zX0 = c9544zX3;
            list2 = ((XS) objH).t;
            if (!list2.isEmpty()) {
                ftL = c9544zX0.l();
                xsA = XS.a(xs2, 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, list2, 524287);
                c7668sX0.R = c9544zX0;
                c7668sX0.S = xs2;
                c7668sX0.T = str2;
                c7668sX0.U = list2;
                c7668sX0.Z = 3;
                if (ftL.h(xsA, c7668sX0) == xu) {
                    return xu;
                }
            }
            list = list2;
            if (xs2.c == YS.S) {
                return AbstractC0094Ax.r("success", "message", "HANDED_OFF - ye reel ka SCRIPT hai, video nahi. Caption aur hashtags clipboard me copy kar diye. Reel shoot karke 'post_to_social' se daal sakte ho. Maine kuch post NAHI kiya; ho jaaye to bolo 'ye post ho gaya'.", true);
            }
            arrayList = new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
                uriT = c9544zX0.t((String) it.next());
                if (uriT != null) {
                    arrayList.add(uriT);
                }
            }
            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
            C7936tX0 c7936tX1 = new C7936tX0(xs2, c9544zX0, null);
            c7668sX0.R = c9544zX0;
            c7668sX0.S = xs2;
            c7668sX0.T = str2;
            c7668sX0.U = arrayList;
            c7668sX0.Z = 4;
            objH = AbstractC5030if3.h(executorC8203uX2, c7936tX1, c7668sX0);
            if (objH == xu) {
                return xu;
            }
            c9544zX2 = c9544zX0;
            xs3 = xs2;
            list3 = arrayList;
        } else if (i2 == 3) {
            List list4 = (List) c7668sX0.U;
            String str6 = c7668sX0.T;
            XS xs6 = c7668sX0.S;
            c9544zX0 = c7668sX0.R;
            Gg3.i(objH);
            xs2 = xs6;
            list2 = list4;
            str2 = str6;
            list = list2;
            if (xs2.c == YS.S) {
                return AbstractC0094Ax.r("success", "message", "HANDED_OFF - ye reel ka SCRIPT hai, video nahi. Caption aur hashtags clipboard me copy kar diye. Reel shoot karke 'post_to_social' se daal sakte ho. Maine kuch post NAHI kiya; ho jaaye to bolo 'ye post ho gaya'.", true);
            }
            arrayList = new ArrayList();
            it = list.iterator();
            while (it.hasNext()) {
                uriT = c9544zX0.t((String) it.next());
                if (uriT != null) {
                    arrayList.add(uriT);
                }
            }
            ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
            C7936tX0 c7936tX2 = new C7936tX0(xs2, c9544zX0, null);
            c7668sX0.R = c9544zX0;
            c7668sX0.S = xs2;
            c7668sX0.T = str2;
            c7668sX0.U = arrayList;
            c7668sX0.Z = 4;
            objH = AbstractC5030if3.h(executorC8203uX3, c7936tX2, c7668sX0);
            if (objH == xu) {
                return xu;
            }
            c9544zX2 = c9544zX0;
            xs3 = xs2;
            list3 = arrayList;
        } else {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list5 = (List) c7668sX0.U;
            String str7 = c7668sX0.T;
            xs3 = c7668sX0.S;
            c9544zX2 = c7668sX0.R;
            Gg3.i(objH);
            list3 = list5;
            str2 = str7;
        }
        str3 = (String) objH;
        if (list3.size() > 1) {
            intent = new Intent("android.intent.action.SEND_MULTIPLE");
            intent.setType("image/*");
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(list3));
        } else if (list3.size() == 1) {
            intent = new Intent("android.intent.action.SEND");
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) list3.get(0));
        } else {
            intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
        }
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.addFlags(1);
        if (str3 != null) {
            intent.setPackage(str3);
        }
        try {
            if (intent.getPackage() == null) {
                intent = Intent.createChooser(intent, "Share");
            }
            c9544zX2.b.startActivity(intent.addFlags(268435456));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        z = !(nu1 instanceof NU1);
        if (list3.size() > 1) {
            strE = AbstractC0094Ax.e(list3.size(), " slides aur caption");
        } else {
            strE = "text";
        }
        if (z) {
            strK = AbstractC7055qD2.k(xs3.d.P, " ka share screen khol diya, ", strE, " ke saath");
        } else {
            strK = "share screen nahi khul payi";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HANDED_OFF - ", strK, ", aur caption clipboard me copy hai. Post ka button USER ko dabana hai - maine post NAHI kiya. Jab ho jaaye to bolo 'ye post ho gaya', tab Published mark karungi."), true);
        C5625ku c5625ku = (C5625ku) objA;
        String str8 = c5625ku != null ? c5625ku.k : null;
        if (str8 == null) {
            str8 = "";
        }
        c7668sX0.R = c9544zX1;
        c7668sX0.S = xs2;
        c7668sX0.T = str4;
        c7668sX0.U = null;
        c7668sX0.V = null;
        c7668sX0.W = null;
        c7668sX0.Z = 2;
        c5776lT.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.a, new C5508kT(xs4, context, str8, null), c7668sX0);
        if (objH == xu) {
            return xu;
        }
        str2 = str4;
        c9544zX0 = c9544zX1;
        list2 = ((XS) objH).t;
        if (!list2.isEmpty()) {
            ftL = c9544zX0.l();
            xsA = XS.a(xs2, 0L, null, null, null, null, null, null, null, null, null, 0L, 0L, 0L, 0L, 0L, list2, 524287);
            c7668sX0.R = c9544zX0;
            c7668sX0.S = xs2;
            c7668sX0.T = str2;
            c7668sX0.U = list2;
            c7668sX0.Z = 3;
            if (ftL.h(xsA, c7668sX0) == xu) {
                return xu;
            }
        }
        list = list2;
        if (xs2.c == YS.S) {
            return AbstractC0094Ax.r("success", "message", "HANDED_OFF - ye reel ka SCRIPT hai, video nahi. Caption aur hashtags clipboard me copy kar diye. Reel shoot karke 'post_to_social' se daal sakte ho. Maine kuch post NAHI kiya; ho jaaye to bolo 'ye post ho gaya'.", true);
        }
        arrayList = new ArrayList();
        it = list.iterator();
        while (it.hasNext()) {
            uriT = c9544zX0.t((String) it.next());
            if (uriT != null) {
                arrayList.add(uriT);
            }
        }
        ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
        C7936tX0 c7936tX3 = new C7936tX0(xs2, c9544zX0, null);
        c7668sX0.R = c9544zX0;
        c7668sX0.S = xs2;
        c7668sX0.T = str2;
        c7668sX0.U = arrayList;
        c7668sX0.Z = 4;
        objH = AbstractC5030if3.h(executorC8203uX4, c7936tX3, c7668sX0);
        if (objH == xu) {
            return xu;
        }
        c9544zX2 = c9544zX0;
        xs3 = xs2;
        list3 = arrayList;
        str3 = (String) objH;
        if (list3.size() > 1) {
            intent = new Intent("android.intent.action.SEND_MULTIPLE");
            intent.setType("image/*");
            intent.putParcelableArrayListExtra("android.intent.extra.STREAM", new ArrayList<>(list3));
        } else if (list3.size() == 1) {
            intent = new Intent("android.intent.action.SEND");
            intent.setType("image/*");
            intent.putExtra("android.intent.extra.STREAM", (Parcelable) list3.get(0));
        } else {
            intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
        }
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.addFlags(1);
        if (str3 != null) {
            intent.setPackage(str3);
        }
        if (intent.getPackage() == null) {
            intent = Intent.createChooser(intent, "Share");
        }
        c9544zX2.b.startActivity(intent.addFlags(268435456));
        nu1 = UG2.a;
        z = !(nu1 instanceof NU1);
        if (list3.size() > 1) {
            strE = AbstractC0094Ax.e(list3.size(), " slides aur caption");
        } else {
            strE = "text";
        }
        if (z) {
            strK = AbstractC7055qD2.k(xs3.d.P, " ka share screen khol diya, ", strE, " ke saath");
        } else {
            strK = "share screen nahi khul payi";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HANDED_OFF - ", strK, ", aur caption clipboard me copy hai. Post ka button USER ko dabana hai - maine post NAHI kiya. Jab ho jaaye to bolo 'ye post ho gaya', tab Published mark karungi."), true);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Comparable n(XS xs, String str, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C8204uX0 c8204uX0;
        C9544zX0 c9544zX0;
        Uri uriT;
        String str2;
        XS xs2;
        String str3;
        if (interfaceC4174fU instanceof C8204uX0) {
            c8204uX0 = (C8204uX0) interfaceC4174fU;
            int i = c8204uX0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8204uX0.V = i - Integer.MIN_VALUE;
            } else {
                c8204uX0 = new C8204uX0(this, interfaceC4174fU);
            }
        } else {
            c8204uX0 = new C8204uX0(this, interfaceC4174fU);
        }
        Object objH = c8204uX0.T;
        XU xu = XU.O;
        int i2 = c8204uX0.V;
        if (i2 != 0) {
            if (i2 == 1) {
                C9544zX0 c9544zX1 = c8204uX0.R;
                Gg3.i(objH);
                c9544zX0 = c9544zX1;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xs2 = c8204uX0.S;
                c9544zX0 = c8204uX0.R;
                Gg3.i(objH);
            }
            str3 = (String) AbstractC6552oM.K(xs2.t);
            if (str3 != null) {
                return c9544zX0.t(str3);
            }
            return null;
        }
        Gg3.i(objH);
        if (AbstractC8011tn2.n(str, "last")) {
            C6178my0 c6178my0A = C6446ny0.a.a();
            if (c6178my0A == null || (str2 = c6178my0A.a) == null) {
                return null;
            }
            return t(str2);
        }
        String str4 = (String) AbstractC6552oM.K(xs.t);
        if (str4 != null && (uriT = t(str4)) != null) {
            return uriT;
        }
        String str5 = c5625ku.k;
        c8204uX0.R = this;
        c8204uX0.V = 1;
        objH = AbstractC5030if3.h(AbstractC5651l00.a, new C5508kT(xs, this.b, str5, null), c8204uX0);
        if (objH == xu) {
            return xu;
        }
        c9544zX0 = this;
        xs2 = (XS) objH;
        if (!xs2.t.isEmpty()) {
            FT ftL = c9544zX0.l();
            c8204uX0.R = c9544zX0;
            c8204uX0.S = xs2;
            c8204uX0.V = 2;
            if (ftL.h(xs2, c8204uX0) == xu) {
                return xu;
            }
        }
        str3 = (String) AbstractC6552oM.K(xs2.t);
        if (str3 != null) {
            return c9544zX0.t(str3);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0108  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object o(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8472vX0 c8472vX0;
        String str;
        C9544zX0 c9544zX0;
        int i;
        JSONObject jSONObject2 = jSONObject;
        if (interfaceC4174fU instanceof C8472vX0) {
            c8472vX0 = (C8472vX0) interfaceC4174fU;
            int i2 = c8472vX0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8472vX0.W = i2 - Integer.MIN_VALUE;
            } else {
                c8472vX0 = new C8472vX0(this, interfaceC4174fU);
            }
        } else {
            c8472vX0 = new C8472vX0(this, interfaceC4174fU);
        }
        Object obj = c8472vX0.U;
        XU xu = XU.O;
        int i3 = c8472vX0.W;
        if (i3 == 0) {
            String strI = AbstractC7896tN0.i(obj, jSONObject2, "goal");
            if (strI.length() == 0) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Plan kis goal ke liye chahiye - leads, sales, followers? Wo batao.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            C9644zu c9644zuK = k();
            c8472vX0.R = this;
            c8472vX0.S = jSONObject2;
            c8472vX0.T = strI;
            c8472vX0.W = 1;
            Object objA = c9644zuK.a(c8472vX0);
            if (objA == xu) {
                return xu;
            }
            str = strI;
            obj = objA;
            c9544zX0 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = c8472vX0.T;
            JSONObject jSONObject3 = c8472vX0.S;
            c9544zX0 = c8472vX0.R;
            Gg3.i(obj);
            str = str2;
            jSONObject2 = jSONObject3;
        }
        if (((C5625ku) obj) == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        switch (AbstractC0094Ax.j("kind", jSONObject2).toLowerCase(Locale.ROOT).replace(' ', '_')) {
            case "landing_page":
                i = 16;
                break;
            case "google_ads":
            case "ads_plan":
            case "meta_ads":
                i = 15;
                break;
            case "landing":
                i = 16;
                break;
            case "ad":
            case "ads":
                i = 15;
                break;
            case "page":
                i = 16;
                break;
            case "paid":
                i = 15;
                break;
            case "website":
                i = 16;
                break;
            default:
                i = 1;
                break;
        }
        C7586sC2 c7586sC2F = c9544zX0.a.f(new DW0(i, str, null, null, null, AbstractC9316yf3.i(jSONObject2.optInt("duration_days", i == 1 ? 30 : 0), 0, 365), AbstractC0094Ax.j("budget", jSONObject2), null, 0L, 0, 0, null, null, 0, null, 32668), jSONObject2.optBoolean("show_on_board", true));
        if (c7586sC2F == null) {
            return AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.e(i).concat(" pe kaam shuru - ek-do minute lagenge, ban jaaye to bata dungi. Tab tak baat karte raho."), true);
        }
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
        jSONObjectJ.put("message", c7586sC2F.a);
        String str3 = c7586sC2F.b;
        if (str3 != null && !AbstractC8011tn2.o(str3)) {
            jSONObjectJ.put("_reason", str3);
        }
        return jSONObjectJ;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:104:0x0208  */
    /* JADX WARN: Code duplicated, block: B:105:0x020a  */
    /* JADX WARN: Code duplicated, block: B:108:0x022f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0230  */
    /* JADX WARN: Code duplicated, block: B:112:0x023b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0250  */
    /* JADX WARN: Code duplicated, block: B:115:0x0254  */
    /* JADX WARN: Code duplicated, block: B:117:0x0257  */
    /* JADX WARN: Code duplicated, block: B:119:0x026a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x026b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0286 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x0287  */
    /* JADX WARN: Code duplicated, block: B:128:0x029a  */
    /* JADX WARN: Code duplicated, block: B:130:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:134:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:139:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:140:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:142:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:148:0x0314  */
    /* JADX WARN: Code duplicated, block: B:150:0x031a  */
    /* JADX WARN: Code duplicated, block: B:152:0x031e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0323  */
    /* JADX WARN: Code duplicated, block: B:158:0x0123 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x011c  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0133  */
    /* JADX WARN: Code duplicated, block: B:52:0x0136  */
    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146  */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:60:0x0158  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:65:0x016d  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01af  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c4 A[PHI: r1
  0x01c4: PHI (r1v29 java.lang.Object) = (r1v16 java.lang.Object), (r1v1 java.lang.Object) binds: [B:84:0x01c1, B:16:0x0071] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x01da A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x01db  */
    /* JADX WARN: Code duplicated, block: B:93:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:96:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f7  */
    public final Object q(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8740wX0 c8740wX0;
        JSONObject jSONObject2;
        C9544zX0 c9544zX0;
        C5625ku c5625ku;
        C9544zX0 c9544zX1;
        Object objH;
        C9544zX0 c9544zX2;
        JSONObject jSONObject3;
        C5625ku c5625ku2;
        JSONObject jSONObjectR;
        List list;
        String strJ;
        AbstractC6923pj1 abstractC6923pj1P;
        XS xs;
        EnumC8723wT enumC8723wT;
        String strA;
        EnumC4438gT enumC4438gT;
        YS ys;
        YS ys2;
        Comparable comparableN;
        String str;
        XS xs2;
        ArrayList arrayList;
        Iterator it;
        int size;
        JSONObject jSONObjectR2;
        XS xs3;
        Iterator it2;
        long j;
        Uri uri;
        EnumC2778aF1 enumC2778aF1;
        int i;
        XS xs4;
        JSONObject jSONObjectR3;
        AbstractC6651oi2 abstractC6651oi2;
        boolean z;
        boolean z2;
        C3973ei2 c3973ei2;
        String string;
        AbstractC0762Hi abstractC0762HiS;
        C8187uT c8187uT;
        AbstractC6651oi2 abstractC6651oi3;
        C9544zX0 c9544zX3;
        Context context;
        AbstractC6651oi2 abstractC6651oi4;
        if (interfaceC4174fU instanceof C8740wX0) {
            c8740wX0 = (C8740wX0) interfaceC4174fU;
            int i2 = c8740wX0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8740wX0.W = i2 - Integer.MIN_VALUE;
            } else {
                c8740wX0 = new C8740wX0(this, interfaceC4174fU);
            }
        } else {
            c8740wX0 = new C8740wX0(this, interfaceC4174fU);
        }
        Object objA = c8740wX0.U;
        XU xu = XU.O;
        switch (c8740wX0.W) {
            case 0:
                Gg3.i(objA);
                C9644zu c9644zuK = k();
                c8740wX0.R = this;
                jSONObject2 = jSONObject;
                c8740wX0.S = jSONObject2;
                c8740wX0.W = 1;
                objA = c9644zuK.a(c8740wX0);
                if (objA == xu) {
                    return xu;
                }
                c9544zX0 = this;
                c5625ku = (C5625ku) objA;
                if (c5625ku == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                FT ftL = c9544zX0.l();
                c8740wX0.R = c9544zX0;
                c8740wX0.S = jSONObject2;
                c8740wX0.T = c5625ku;
                c8740wX0.W = 2;
                ftL.getClass();
                c9544zX1 = c9544zX0;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new CT(ftL, c5625ku.a, null), c8740wX0);
                if (objH == xu) {
                    return xu;
                }
                c9544zX2 = c9544zX1;
                jSONObject3 = jSONObject2;
                c5625ku2 = c5625ku;
                objA = objH;
                list = (List) objA;
                strJ = AbstractC0094Ax.j("item", jSONObject3);
                if (strJ.length() == 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        xs3 = (XS) next;
                        if (xs3.n == EnumC8723wT.U) {
                            it2 = it;
                            j = xs3.o;
                            if (1 > j && j <= jCurrentTimeMillis) {
                                arrayList.add(next);
                            }
                        } else {
                            it2 = it;
                        }
                        it = it2;
                    }
                    size = arrayList.size();
                    if (size == 0) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi koi scheduled item due nahi hai - kaun sa publish karna hai?", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR2.put("_reason", "needs_input");
                        }
                        return jSONObjectR2;
                    }
                    if (size != 1) {
                        c9544zX2.getClass();
                        return d(arrayList);
                    }
                    xs = (XS) arrayList.get(0);
                } else {
                    c9544zX2.getClass();
                    abstractC6923pj1P = p(strJ, list);
                    if (!(abstractC6923pj1P instanceof C5525kX0)) {
                        if (abstractC6923pj1P instanceof C5793lX0) {
                            return ((C5793lX0) abstractC6923pj1P).c;
                        }
                        throw new C6288nN();
                    }
                    xs = ((C5525kX0) abstractC6923pj1P).c;
                }
                enumC8723wT = xs.n;
                if (enumC8723wT == EnumC8723wT.T && enumC8723wT != EnumC8723wT.U) {
                    JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("\"", xs.b(), "\" abhi ", xs.n.P, " hai. Publish sirf approved content hota hai - pehle user ko padh ke sunao aur approve karwao."), false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR4.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR4;
                }
                strA = AbstractC8292ur.a(xs);
                enumC4438gT = xs.d;
                enumC4438gT.getClass();
                if (enumC4438gT != EnumC4438gT.R || enumC4438gT == EnumC4438gT.S) {
                    ys = YS.R;
                    ys2 = xs.c;
                    if (ys2 != ys || ys2 == YS.U) {
                        String strJ2 = AbstractC0094Ax.j("image", jSONObject3);
                        c8740wX0.R = c9544zX2;
                        c8740wX0.S = xs;
                        c8740wX0.T = strA;
                        c8740wX0.W = 4;
                        comparableN = c9544zX2.n(xs, strJ2, c5625ku2, c8740wX0);
                        if (comparableN == xu) {
                            return xu;
                        }
                        str = strA;
                        xs2 = xs;
                        objA = comparableN;
                        uri = (Uri) objA;
                        if (uri == null) {
                            jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                            if (!AbstractC8011tn2.o("error")) {
                                jSONObjectR3.put("_reason", "error");
                            }
                            return jSONObjectR3;
                        }
                        if (xs2.d == EnumC4438gT.S) {
                            enumC2778aF1 = EnumC2778aF1.S;
                        } else {
                            enumC2778aF1 = EnumC2778aF1.R;
                        }
                        if (xs2.c == YS.U) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        C9062xi2 c9062xi2 = (C9062xi2) c9544zX2.e.getValue();
                        List list2 = C3973ei2.j;
                        C3973ei2 c3973ei2D = AbstractC3518d13.d(enumC2778aF1, i);
                        c8740wX0.R = c9544zX2;
                        c8740wX0.S = xs2;
                        c8740wX0.T = null;
                        c8740wX0.W = 5;
                        objA = C9062xi2.e(c9062xi2, uri, c3973ei2D, str, c8740wX0, 8);
                        if (objA == xu) {
                            return xu;
                        }
                        xs4 = xs2;
                        abstractC6651oi2 = (AbstractC6651oi2) objA;
                        abstractC6651oi2.getClass();
                        z = abstractC6651oi2 instanceof C6115mi2;
                        if (!z) {
                            z2 = abstractC6651oi2 instanceof C5847li2;
                            c9544zX2.getClass();
                            c3973ei2 = abstractC6651oi2.a;
                            if (z) {
                                string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                            } else if (z2) {
                                string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                            } else if (abstractC6651oi2 instanceof C5044ii2) {
                                string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                            } else if (abstractC6651oi2 instanceof C5579ki2) {
                                string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                            } else if (abstractC6651oi2 instanceof C6383ni2) {
                                string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                            } else {
                                if (!(abstractC6651oi2 instanceof C5311ji2)) {
                                    throw new C6288nN();
                                }
                                StringBuilder sbI = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                                sbI.append(((C5311ji2) abstractC6651oi2).b);
                                string = sbI.toString();
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                        }
                        C0675Gm0 c0675Gm0 = EnumC8723wT.Q;
                        EnumC8723wT enumC8723wT2 = EnumC8723wT.V;
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        long j2 = xs4.o;
                        c0675Gm0.getClass();
                        abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT2, jCurrentTimeMillis2, j2);
                        if (abstractC0762HiS instanceof C8187uT) {
                            c8187uT = (C8187uT) abstractC0762HiS;
                        } else {
                            c8187uT = null;
                        }
                        if (c8187uT != null) {
                            FT ftL2 = c9544zX2.l();
                            c8740wX0.R = c9544zX2;
                            c8740wX0.S = abstractC6651oi2;
                            c8740wX0.W = 6;
                            objA = ftL2.h(c8187uT.b, c8740wX0);
                            if (objA == xu) {
                                return xu;
                            }
                            abstractC6651oi3 = abstractC6651oi2;
                            c9544zX3 = c9544zX2;
                            ((Boolean) objA).getClass();
                            abstractC6651oi2 = abstractC6651oi3;
                            c9544zX2 = c9544zX3;
                        }
                        C3639dU c3639dU = MW0.a;
                        context = c9544zX2.b;
                        c8740wX0.R = abstractC6651oi2;
                        c8740wX0.S = null;
                        c8740wX0.W = 7;
                        if (MW0.c(context, c8740wX0) == xu) {
                            return xu;
                        }
                        abstractC6651oi4 = abstractC6651oi2;
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                    }
                }
                c8740wX0.R = null;
                c8740wX0.S = null;
                c8740wX0.T = null;
                c8740wX0.W = 3;
                objA = c9544zX2.m(xs, strA, c8740wX0);
                if (objA == xu) {
                    return xu;
                }
                return objA;
            case 1:
                jSONObject2 = (JSONObject) c8740wX0.S;
                c9544zX0 = (C9544zX0) c8740wX0.R;
                Gg3.i(objA);
                c5625ku = (C5625ku) objA;
                if (c5625ku == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai. User se business ka naam, kaam/type, sheher, target audience aur services pucho, phir business_profile(action='new', name=..., fields='type=...; location=...') chalao.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                FT ftL3 = c9544zX0.l();
                c8740wX0.R = c9544zX0;
                c8740wX0.S = jSONObject2;
                c8740wX0.T = c5625ku;
                c8740wX0.W = 2;
                ftL3.getClass();
                c9544zX1 = c9544zX0;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new CT(ftL3, c5625ku.a, null), c8740wX0);
                if (objH == xu) {
                    return xu;
                }
                c9544zX2 = c9544zX1;
                jSONObject3 = jSONObject2;
                c5625ku2 = c5625ku;
                objA = objH;
                list = (List) objA;
                strJ = AbstractC0094Ax.j("item", jSONObject3);
                if (strJ.length() == 0) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        xs3 = (XS) next2;
                        if (xs3.n == EnumC8723wT.U) {
                            it2 = it;
                            j = xs3.o;
                            if (1 > j) {
                            }
                        } else {
                            it2 = it;
                        }
                        it = it2;
                    }
                    size = arrayList.size();
                    if (size == 0) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi koi scheduled item due nahi hai - kaun sa publish karna hai?", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR2.put("_reason", "needs_input");
                        }
                        return jSONObjectR2;
                    }
                    if (size != 1) {
                        c9544zX2.getClass();
                        return d(arrayList);
                    }
                    xs = (XS) arrayList.get(0);
                } else {
                    c9544zX2.getClass();
                    abstractC6923pj1P = p(strJ, list);
                    if (!(abstractC6923pj1P instanceof C5525kX0)) {
                        if (abstractC6923pj1P instanceof C5793lX0) {
                            return ((C5793lX0) abstractC6923pj1P).c;
                        }
                        throw new C6288nN();
                    }
                    xs = ((C5525kX0) abstractC6923pj1P).c;
                }
                enumC8723wT = xs.n;
                if (enumC8723wT == EnumC8723wT.T) {
                    break;
                }
                strA = AbstractC8292ur.a(xs);
                enumC4438gT = xs.d;
                enumC4438gT.getClass();
                if (enumC4438gT != EnumC4438gT.R) {
                    ys = YS.R;
                    ys2 = xs.c;
                    if (ys2 != ys) {
                        break;
                    }
                    String strJ3 = AbstractC0094Ax.j("image", jSONObject3);
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = xs;
                    c8740wX0.T = strA;
                    c8740wX0.W = 4;
                    comparableN = c9544zX2.n(xs, strJ3, c5625ku2, c8740wX0);
                    if (comparableN == xu) {
                        return xu;
                    }
                    str = strA;
                    xs2 = xs;
                    objA = comparableN;
                    uri = (Uri) objA;
                    if (uri == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR3.put("_reason", "error");
                        }
                        return jSONObjectR3;
                    }
                    if (xs2.d == EnumC4438gT.S) {
                        enumC2778aF1 = EnumC2778aF1.S;
                    } else {
                        enumC2778aF1 = EnumC2778aF1.R;
                    }
                    if (xs2.c == YS.U) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    C9062xi2 c9062xi3 = (C9062xi2) c9544zX2.e.getValue();
                    List list3 = C3973ei2.j;
                    C3973ei2 c3973ei2D2 = AbstractC3518d13.d(enumC2778aF1, i);
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = xs2;
                    c8740wX0.T = null;
                    c8740wX0.W = 5;
                    objA = C9062xi2.e(c9062xi3, uri, c3973ei2D2, str, c8740wX0, 8);
                    if (objA == xu) {
                        return xu;
                    }
                    xs4 = xs2;
                    abstractC6651oi2 = (AbstractC6651oi2) objA;
                    abstractC6651oi2.getClass();
                    z = abstractC6651oi2 instanceof C6115mi2;
                    if (!z) {
                        z2 = abstractC6651oi2 instanceof C5847li2;
                        c9544zX2.getClass();
                        c3973ei2 = abstractC6651oi2.a;
                        if (z) {
                            string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                        } else if (z2) {
                            string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                        } else if (abstractC6651oi2 instanceof C5044ii2) {
                            string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                        } else if (abstractC6651oi2 instanceof C5579ki2) {
                            string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                        } else if (abstractC6651oi2 instanceof C6383ni2) {
                            string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                        } else {
                            if (!(abstractC6651oi2 instanceof C5311ji2)) {
                                throw new C6288nN();
                            }
                            StringBuilder sbI2 = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                            sbI2.append(((C5311ji2) abstractC6651oi2).b);
                            string = sbI2.toString();
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                    }
                    C0675Gm0 c0675Gm1 = EnumC8723wT.Q;
                    EnumC8723wT enumC8723wT3 = EnumC8723wT.V;
                    long jCurrentTimeMillis4 = System.currentTimeMillis();
                    long j3 = xs4.o;
                    c0675Gm1.getClass();
                    abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT3, jCurrentTimeMillis4, j3);
                    if (abstractC0762HiS instanceof C8187uT) {
                        c8187uT = (C8187uT) abstractC0762HiS;
                    } else {
                        c8187uT = null;
                    }
                    if (c8187uT != null) {
                        FT ftL4 = c9544zX2.l();
                        c8740wX0.R = c9544zX2;
                        c8740wX0.S = abstractC6651oi2;
                        c8740wX0.W = 6;
                        objA = ftL4.h(c8187uT.b, c8740wX0);
                        if (objA == xu) {
                            return xu;
                        }
                        abstractC6651oi3 = abstractC6651oi2;
                        c9544zX3 = c9544zX2;
                        ((Boolean) objA).getClass();
                        abstractC6651oi2 = abstractC6651oi3;
                        c9544zX2 = c9544zX3;
                    }
                    C3639dU c3639dU2 = MW0.a;
                    context = c9544zX2.b;
                    c8740wX0.R = abstractC6651oi2;
                    c8740wX0.S = null;
                    c8740wX0.W = 7;
                    if (MW0.c(context, c8740wX0) == xu) {
                        return xu;
                    }
                    abstractC6651oi4 = abstractC6651oi2;
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                }
                ys = YS.R;
                ys2 = xs.c;
                if (ys2 != ys) {
                    break;
                }
                String strJ4 = AbstractC0094Ax.j("image", jSONObject3);
                c8740wX0.R = c9544zX2;
                c8740wX0.S = xs;
                c8740wX0.T = strA;
                c8740wX0.W = 4;
                comparableN = c9544zX2.n(xs, strJ4, c5625ku2, c8740wX0);
                if (comparableN == xu) {
                    return xu;
                }
                str = strA;
                xs2 = xs;
                objA = comparableN;
                uri = (Uri) objA;
                if (uri == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (xs2.d == EnumC4438gT.S) {
                    enumC2778aF1 = EnumC2778aF1.S;
                } else {
                    enumC2778aF1 = EnumC2778aF1.R;
                }
                if (xs2.c == YS.U) {
                    i = 1;
                } else {
                    i = 2;
                }
                C9062xi2 c9062xi4 = (C9062xi2) c9544zX2.e.getValue();
                List list4 = C3973ei2.j;
                C3973ei2 c3973ei2D3 = AbstractC3518d13.d(enumC2778aF1, i);
                c8740wX0.R = c9544zX2;
                c8740wX0.S = xs2;
                c8740wX0.T = null;
                c8740wX0.W = 5;
                objA = C9062xi2.e(c9062xi4, uri, c3973ei2D3, str, c8740wX0, 8);
                if (objA == xu) {
                    return xu;
                }
                xs4 = xs2;
                abstractC6651oi2 = (AbstractC6651oi2) objA;
                abstractC6651oi2.getClass();
                z = abstractC6651oi2 instanceof C6115mi2;
                if (!z) {
                    z2 = abstractC6651oi2 instanceof C5847li2;
                    c9544zX2.getClass();
                    c3973ei2 = abstractC6651oi2.a;
                    if (z) {
                        string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                    } else if (z2) {
                        string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                    } else if (abstractC6651oi2 instanceof C5044ii2) {
                        string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                    } else if (abstractC6651oi2 instanceof C5579ki2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                    } else if (abstractC6651oi2 instanceof C6383ni2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                    } else {
                        if (!(abstractC6651oi2 instanceof C5311ji2)) {
                            throw new C6288nN();
                        }
                        StringBuilder sbI3 = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                        sbI3.append(((C5311ji2) abstractC6651oi2).b);
                        string = sbI3.toString();
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                }
                C0675Gm0 c0675Gm2 = EnumC8723wT.Q;
                EnumC8723wT enumC8723wT4 = EnumC8723wT.V;
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                long j4 = xs4.o;
                c0675Gm2.getClass();
                abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT4, jCurrentTimeMillis5, j4);
                if (abstractC0762HiS instanceof C8187uT) {
                    c8187uT = (C8187uT) abstractC0762HiS;
                } else {
                    c8187uT = null;
                }
                if (c8187uT != null) {
                    FT ftL5 = c9544zX2.l();
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = abstractC6651oi2;
                    c8740wX0.W = 6;
                    objA = ftL5.h(c8187uT.b, c8740wX0);
                    if (objA == xu) {
                        return xu;
                    }
                    abstractC6651oi3 = abstractC6651oi2;
                    c9544zX3 = c9544zX2;
                    ((Boolean) objA).getClass();
                    abstractC6651oi2 = abstractC6651oi3;
                    c9544zX2 = c9544zX3;
                }
                C3639dU c3639dU3 = MW0.a;
                context = c9544zX2.b;
                c8740wX0.R = abstractC6651oi2;
                c8740wX0.S = null;
                c8740wX0.W = 7;
                if (MW0.c(context, c8740wX0) == xu) {
                    return xu;
                }
                abstractC6651oi4 = abstractC6651oi2;
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                c8740wX0.R = null;
                c8740wX0.S = null;
                c8740wX0.T = null;
                c8740wX0.W = 3;
                objA = c9544zX2.m(xs, strA, c8740wX0);
                if (objA == xu) {
                    return xu;
                }
                return objA;
            case 2:
                c5625ku2 = (C5625ku) c8740wX0.T;
                jSONObject3 = (JSONObject) c8740wX0.S;
                c9544zX2 = (C9544zX0) c8740wX0.R;
                Gg3.i(objA);
                list = (List) objA;
                strJ = AbstractC0094Ax.j("item", jSONObject3);
                if (strJ.length() == 0) {
                    long jCurrentTimeMillis6 = System.currentTimeMillis();
                    arrayList = new ArrayList();
                    it = list.iterator();
                    while (it.hasNext()) {
                        Object next3 = it.next();
                        xs3 = (XS) next3;
                        if (xs3.n == EnumC8723wT.U) {
                            it2 = it;
                            j = xs3.o;
                            if (1 > j) {
                            }
                        } else {
                            it2 = it;
                        }
                        it = it2;
                    }
                    size = arrayList.size();
                    if (size == 0) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi koi scheduled item due nahi hai - kaun sa publish karna hai?", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR2.put("_reason", "needs_input");
                        }
                        return jSONObjectR2;
                    }
                    if (size != 1) {
                        c9544zX2.getClass();
                        return d(arrayList);
                    }
                    xs = (XS) arrayList.get(0);
                } else {
                    c9544zX2.getClass();
                    abstractC6923pj1P = p(strJ, list);
                    if (!(abstractC6923pj1P instanceof C5525kX0)) {
                        if (abstractC6923pj1P instanceof C5793lX0) {
                            return ((C5793lX0) abstractC6923pj1P).c;
                        }
                        throw new C6288nN();
                    }
                    xs = ((C5525kX0) abstractC6923pj1P).c;
                }
                enumC8723wT = xs.n;
                if (enumC8723wT == EnumC8723wT.T) {
                    break;
                }
                strA = AbstractC8292ur.a(xs);
                enumC4438gT = xs.d;
                enumC4438gT.getClass();
                if (enumC4438gT != EnumC4438gT.R) {
                    ys = YS.R;
                    ys2 = xs.c;
                    if (ys2 != ys) {
                        break;
                    }
                    String strJ5 = AbstractC0094Ax.j("image", jSONObject3);
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = xs;
                    c8740wX0.T = strA;
                    c8740wX0.W = 4;
                    comparableN = c9544zX2.n(xs, strJ5, c5625ku2, c8740wX0);
                    if (comparableN == xu) {
                        return xu;
                    }
                    str = strA;
                    xs2 = xs;
                    objA = comparableN;
                    uri = (Uri) objA;
                    if (uri == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR3.put("_reason", "error");
                        }
                        return jSONObjectR3;
                    }
                    if (xs2.d == EnumC4438gT.S) {
                        enumC2778aF1 = EnumC2778aF1.S;
                    } else {
                        enumC2778aF1 = EnumC2778aF1.R;
                    }
                    if (xs2.c == YS.U) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    C9062xi2 c9062xi5 = (C9062xi2) c9544zX2.e.getValue();
                    List list5 = C3973ei2.j;
                    C3973ei2 c3973ei2D4 = AbstractC3518d13.d(enumC2778aF1, i);
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = xs2;
                    c8740wX0.T = null;
                    c8740wX0.W = 5;
                    objA = C9062xi2.e(c9062xi5, uri, c3973ei2D4, str, c8740wX0, 8);
                    if (objA == xu) {
                        return xu;
                    }
                    xs4 = xs2;
                    abstractC6651oi2 = (AbstractC6651oi2) objA;
                    abstractC6651oi2.getClass();
                    z = abstractC6651oi2 instanceof C6115mi2;
                    if (!z) {
                        z2 = abstractC6651oi2 instanceof C5847li2;
                        c9544zX2.getClass();
                        c3973ei2 = abstractC6651oi2.a;
                        if (z) {
                            string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                        } else if (z2) {
                            string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                        } else if (abstractC6651oi2 instanceof C5044ii2) {
                            string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                        } else if (abstractC6651oi2 instanceof C5579ki2) {
                            string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                        } else if (abstractC6651oi2 instanceof C6383ni2) {
                            string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                        } else {
                            if (!(abstractC6651oi2 instanceof C5311ji2)) {
                                throw new C6288nN();
                            }
                            StringBuilder sbI4 = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                            sbI4.append(((C5311ji2) abstractC6651oi2).b);
                            string = sbI4.toString();
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                    }
                    C0675Gm0 c0675Gm3 = EnumC8723wT.Q;
                    EnumC8723wT enumC8723wT5 = EnumC8723wT.V;
                    long jCurrentTimeMillis7 = System.currentTimeMillis();
                    long j5 = xs4.o;
                    c0675Gm3.getClass();
                    abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT5, jCurrentTimeMillis7, j5);
                    if (abstractC0762HiS instanceof C8187uT) {
                        c8187uT = (C8187uT) abstractC0762HiS;
                    } else {
                        c8187uT = null;
                    }
                    if (c8187uT != null) {
                        FT ftL6 = c9544zX2.l();
                        c8740wX0.R = c9544zX2;
                        c8740wX0.S = abstractC6651oi2;
                        c8740wX0.W = 6;
                        objA = ftL6.h(c8187uT.b, c8740wX0);
                        if (objA == xu) {
                            return xu;
                        }
                        abstractC6651oi3 = abstractC6651oi2;
                        c9544zX3 = c9544zX2;
                        ((Boolean) objA).getClass();
                        abstractC6651oi2 = abstractC6651oi3;
                        c9544zX2 = c9544zX3;
                    }
                    C3639dU c3639dU4 = MW0.a;
                    context = c9544zX2.b;
                    c8740wX0.R = abstractC6651oi2;
                    c8740wX0.S = null;
                    c8740wX0.W = 7;
                    if (MW0.c(context, c8740wX0) == xu) {
                        return xu;
                    }
                    abstractC6651oi4 = abstractC6651oi2;
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                }
                ys = YS.R;
                ys2 = xs.c;
                if (ys2 != ys) {
                    break;
                }
                String strJ6 = AbstractC0094Ax.j("image", jSONObject3);
                c8740wX0.R = c9544zX2;
                c8740wX0.S = xs;
                c8740wX0.T = strA;
                c8740wX0.W = 4;
                comparableN = c9544zX2.n(xs, strJ6, c5625ku2, c8740wX0);
                if (comparableN == xu) {
                    return xu;
                }
                str = strA;
                xs2 = xs;
                objA = comparableN;
                uri = (Uri) objA;
                if (uri == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (xs2.d == EnumC4438gT.S) {
                    enumC2778aF1 = EnumC2778aF1.S;
                } else {
                    enumC2778aF1 = EnumC2778aF1.R;
                }
                if (xs2.c == YS.U) {
                    i = 1;
                } else {
                    i = 2;
                }
                C9062xi2 c9062xi6 = (C9062xi2) c9544zX2.e.getValue();
                List list6 = C3973ei2.j;
                C3973ei2 c3973ei2D5 = AbstractC3518d13.d(enumC2778aF1, i);
                c8740wX0.R = c9544zX2;
                c8740wX0.S = xs2;
                c8740wX0.T = null;
                c8740wX0.W = 5;
                objA = C9062xi2.e(c9062xi6, uri, c3973ei2D5, str, c8740wX0, 8);
                if (objA == xu) {
                    return xu;
                }
                xs4 = xs2;
                abstractC6651oi2 = (AbstractC6651oi2) objA;
                abstractC6651oi2.getClass();
                z = abstractC6651oi2 instanceof C6115mi2;
                if (!z) {
                    z2 = abstractC6651oi2 instanceof C5847li2;
                    c9544zX2.getClass();
                    c3973ei2 = abstractC6651oi2.a;
                    if (z) {
                        string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                    } else if (z2) {
                        string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                    } else if (abstractC6651oi2 instanceof C5044ii2) {
                        string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                    } else if (abstractC6651oi2 instanceof C5579ki2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                    } else if (abstractC6651oi2 instanceof C6383ni2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                    } else {
                        if (!(abstractC6651oi2 instanceof C5311ji2)) {
                            throw new C6288nN();
                        }
                        StringBuilder sbI5 = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                        sbI5.append(((C5311ji2) abstractC6651oi2).b);
                        string = sbI5.toString();
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                }
                C0675Gm0 c0675Gm4 = EnumC8723wT.Q;
                EnumC8723wT enumC8723wT6 = EnumC8723wT.V;
                long jCurrentTimeMillis8 = System.currentTimeMillis();
                long j6 = xs4.o;
                c0675Gm4.getClass();
                abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT6, jCurrentTimeMillis8, j6);
                if (abstractC0762HiS instanceof C8187uT) {
                    c8187uT = (C8187uT) abstractC0762HiS;
                } else {
                    c8187uT = null;
                }
                if (c8187uT != null) {
                    FT ftL7 = c9544zX2.l();
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = abstractC6651oi2;
                    c8740wX0.W = 6;
                    objA = ftL7.h(c8187uT.b, c8740wX0);
                    if (objA == xu) {
                        return xu;
                    }
                    abstractC6651oi3 = abstractC6651oi2;
                    c9544zX3 = c9544zX2;
                    ((Boolean) objA).getClass();
                    abstractC6651oi2 = abstractC6651oi3;
                    c9544zX2 = c9544zX3;
                }
                C3639dU c3639dU5 = MW0.a;
                context = c9544zX2.b;
                c8740wX0.R = abstractC6651oi2;
                c8740wX0.S = null;
                c8740wX0.W = 7;
                if (MW0.c(context, c8740wX0) == xu) {
                    return xu;
                }
                abstractC6651oi4 = abstractC6651oi2;
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
                c8740wX0.R = null;
                c8740wX0.S = null;
                c8740wX0.T = null;
                c8740wX0.W = 3;
                objA = c9544zX2.m(xs, strA, c8740wX0);
                if (objA == xu) {
                    return xu;
                }
                return objA;
            case 3:
                Gg3.i(objA);
                return objA;
            case 4:
                String str2 = (String) c8740wX0.T;
                XS xs5 = (XS) c8740wX0.S;
                C9544zX0 c9544zX4 = (C9544zX0) c8740wX0.R;
                Gg3.i(objA);
                str = str2;
                xs2 = xs5;
                c9544zX2 = c9544zX4;
                uri = (Uri) objA;
                if (uri == null) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is post ki image nahi ban payi/mili - generate_quote_image se bana lo, phir image='last' ke saath bolo.", false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR3.put("_reason", "error");
                    }
                    return jSONObjectR3;
                }
                if (xs2.d == EnumC4438gT.S) {
                    enumC2778aF1 = EnumC2778aF1.S;
                } else {
                    enumC2778aF1 = EnumC2778aF1.R;
                }
                if (xs2.c == YS.U) {
                    i = 1;
                } else {
                    i = 2;
                }
                C9062xi2 c9062xi7 = (C9062xi2) c9544zX2.e.getValue();
                List list7 = C3973ei2.j;
                C3973ei2 c3973ei2D6 = AbstractC3518d13.d(enumC2778aF1, i);
                c8740wX0.R = c9544zX2;
                c8740wX0.S = xs2;
                c8740wX0.T = null;
                c8740wX0.W = 5;
                objA = C9062xi2.e(c9062xi7, uri, c3973ei2D6, str, c8740wX0, 8);
                if (objA == xu) {
                    return xu;
                }
                xs4 = xs2;
                abstractC6651oi2 = (AbstractC6651oi2) objA;
                abstractC6651oi2.getClass();
                z = abstractC6651oi2 instanceof C6115mi2;
                if (!z) {
                    z2 = abstractC6651oi2 instanceof C5847li2;
                    c9544zX2.getClass();
                    c3973ei2 = abstractC6651oi2.a;
                    if (z) {
                        string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                    } else if (z2) {
                        string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                    } else if (abstractC6651oi2 instanceof C5044ii2) {
                        string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                    } else if (abstractC6651oi2 instanceof C5579ki2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                    } else if (abstractC6651oi2 instanceof C6383ni2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                    } else {
                        if (!(abstractC6651oi2 instanceof C5311ji2)) {
                            throw new C6288nN();
                        }
                        StringBuilder sbI6 = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                        sbI6.append(((C5311ji2) abstractC6651oi2).b);
                        string = sbI6.toString();
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                }
                C0675Gm0 c0675Gm5 = EnumC8723wT.Q;
                EnumC8723wT enumC8723wT7 = EnumC8723wT.V;
                long jCurrentTimeMillis9 = System.currentTimeMillis();
                long j7 = xs4.o;
                c0675Gm5.getClass();
                abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT7, jCurrentTimeMillis9, j7);
                if (abstractC0762HiS instanceof C8187uT) {
                    c8187uT = (C8187uT) abstractC0762HiS;
                } else {
                    c8187uT = null;
                }
                if (c8187uT != null) {
                    FT ftL8 = c9544zX2.l();
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = abstractC6651oi2;
                    c8740wX0.W = 6;
                    objA = ftL8.h(c8187uT.b, c8740wX0);
                    if (objA == xu) {
                        return xu;
                    }
                    abstractC6651oi3 = abstractC6651oi2;
                    c9544zX3 = c9544zX2;
                    ((Boolean) objA).getClass();
                    abstractC6651oi2 = abstractC6651oi3;
                    c9544zX2 = c9544zX3;
                }
                C3639dU c3639dU6 = MW0.a;
                context = c9544zX2.b;
                c8740wX0.R = abstractC6651oi2;
                c8740wX0.S = null;
                c8740wX0.W = 7;
                if (MW0.c(context, c8740wX0) == xu) {
                    return xu;
                }
                abstractC6651oi4 = abstractC6651oi2;
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
            case 5:
                xs4 = (XS) c8740wX0.S;
                C9544zX0 c9544zX5 = (C9544zX0) c8740wX0.R;
                Gg3.i(objA);
                c9544zX2 = c9544zX5;
                abstractC6651oi2 = (AbstractC6651oi2) objA;
                abstractC6651oi2.getClass();
                z = abstractC6651oi2 instanceof C6115mi2;
                if (!z) {
                    z2 = abstractC6651oi2 instanceof C5847li2;
                    c9544zX2.getClass();
                    c3973ei2 = abstractC6651oi2.a;
                    if (z) {
                        string = AbstractC3708dj.j(c3973ei2.a(), " pe daal diya.");
                    } else if (z2) {
                        string = NK.h(AbstractC6079mb1.i(c3973ei2.a(), ": "), ((C5847li2) abstractC6651oi2).b, " (maine post NAHI kiya).");
                    } else if (abstractC6651oi2 instanceof C5044ii2) {
                        string = AbstractC3708dj.j(c3973ei2.a.P, " phone me hai hi nahi.");
                    } else if (abstractC6651oi2 instanceof C5579ki2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": app khuli hi nahi - dobara bolo.");
                    } else if (abstractC6651oi2 instanceof C6383ni2) {
                        string = AbstractC3708dj.j(c3973ei2.a(), ": share daba diya par confirm nahi hua - app me khud dekh lo, main dobara nahi dabaungi warna do baar post ho jayega.");
                    } else {
                        if (!(abstractC6651oi2 instanceof C5311ji2)) {
                            throw new C6288nN();
                        }
                        StringBuilder sbI7 = AbstractC6079mb1.i(c3973ei2.a(), ": ");
                        sbI7.append(((C5311ji2) abstractC6651oi2).b);
                        string = sbI7.toString();
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Calendar me status nahi badla."), z2);
                }
                C0675Gm0 c0675Gm6 = EnumC8723wT.Q;
                EnumC8723wT enumC8723wT8 = EnumC8723wT.V;
                long jCurrentTimeMillis10 = System.currentTimeMillis();
                long j8 = xs4.o;
                c0675Gm6.getClass();
                abstractC0762HiS = C0675Gm0.s(xs4, enumC8723wT8, jCurrentTimeMillis10, j8);
                if (abstractC0762HiS instanceof C8187uT) {
                    c8187uT = (C8187uT) abstractC0762HiS;
                } else {
                    c8187uT = null;
                }
                if (c8187uT != null) {
                    FT ftL9 = c9544zX2.l();
                    c8740wX0.R = c9544zX2;
                    c8740wX0.S = abstractC6651oi2;
                    c8740wX0.W = 6;
                    objA = ftL9.h(c8187uT.b, c8740wX0);
                    if (objA == xu) {
                        return xu;
                    }
                    abstractC6651oi3 = abstractC6651oi2;
                    c9544zX3 = c9544zX2;
                    ((Boolean) objA).getClass();
                    abstractC6651oi2 = abstractC6651oi3;
                    c9544zX2 = c9544zX3;
                }
                C3639dU c3639dU7 = MW0.a;
                context = c9544zX2.b;
                c8740wX0.R = abstractC6651oi2;
                c8740wX0.S = null;
                c8740wX0.W = 7;
                if (MW0.c(context, c8740wX0) == xu) {
                    return xu;
                }
                abstractC6651oi4 = abstractC6651oi2;
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
            case 6:
                abstractC6651oi3 = (AbstractC6651oi2) c8740wX0.S;
                c9544zX3 = (C9544zX0) c8740wX0.R;
                Gg3.i(objA);
                ((Boolean) objA).getClass();
                abstractC6651oi2 = abstractC6651oi3;
                c9544zX2 = c9544zX3;
                C3639dU c3639dU8 = MW0.a;
                context = c9544zX2.b;
                c8740wX0.R = abstractC6651oi2;
                c8740wX0.S = null;
                c8740wX0.W = 7;
                if (MW0.c(context, c8740wX0) == xu) {
                    return xu;
                }
                abstractC6651oi4 = abstractC6651oi2;
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
            case 7:
                abstractC6651oi4 = (AbstractC6651oi2) c8740wX0.R;
                Gg3.i(objA);
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(abstractC6651oi4.a.a(), " pe post ho gaya, aur calendar me Published mark kar diya."), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(DW0 dw0, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C9008xX0 c9008xX0;
        C9544zX0 c9544zX0;
        if (interfaceC4174fU instanceof C9008xX0) {
            c9008xX0 = (C9008xX0) interfaceC4174fU;
            int i = c9008xX0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9008xX0.V = i - Integer.MIN_VALUE;
            } else {
                c9008xX0 = new C9008xX0(this, interfaceC4174fU);
            }
        } else {
            c9008xX0 = new C9008xX0(this, interfaceC4174fU);
        }
        Object objD = c9008xX0.T;
        XU xu = XU.O;
        int i2 = c9008xX0.V;
        if (i2 == 0) {
            Gg3.i(objD);
            C6734p21 c6734p21 = this.a;
            C7586sC2 c7586sC2F = c6734p21.f(dw0, true);
            if (c7586sC2F != null) {
                JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
                jSONObjectJ.put("message", c7586sC2F.a);
                String str = c7586sC2F.b;
                if (str != null && !AbstractC8011tn2.o(str)) {
                    jSONObjectJ.put("_reason", str);
                }
                return jSONObjectJ;
            }
            c9008xX0.R = this;
            c9008xX0.S = dw0;
            c9008xX0.V = 1;
            BW0 bw0 = c6734p21.a.Q1;
            objD = bw0 != null ? bw0.d(28000L, c9008xX0) : null;
            if (objD == xu) {
                return xu;
            }
            c9544zX0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dw0 = c9008xX0.S;
            c9544zX0 = c9008xX0.R;
            Gg3.i(objD);
        }
        IW0 iw0 = (IW0) objD;
        if (iw0 != null) {
            String str2 = iw0.d;
            if (iw0.b) {
                return AbstractC0094Ax.r("success", "message", str2, true);
            }
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", str2, false);
            if (AbstractC8011tn2.o("unreachable")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "unreachable");
            return jSONObjectR;
        }
        HW0 hw0E = HW0.i.e(c9544zX0.b);
        if (hw0E.e.O.getValue() == null) {
            JW0 jw0 = (JW0) AbstractC6552oM.K((List) hw0E.g.O.getValue());
            if (AbstractC2894ag3.b(jw0 != null ? jw0.d : null, "cancelled")) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Wo kaam tumne cancel kar diya tha, to ", AbstractC0707Gu0.e(dw0.a).toLowerCase(Locale.ROOT), " nahi bana. Dobara bolo to likh deti hoon."), false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "nothing_to_do");
                return jSONObjectR2;
            }
        }
        return AbstractC0094Ax.r("success", "message", AbstractC0707Gu0.e(dw0.a).concat(" likh rahi hoon, thoda time lag raha hai - ban jaaye to khud bata dungi."), true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:101:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:174:0x032c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:177:0x0340 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:178:0x0341  */
    /* JADX WARN: Code duplicated, block: B:181:0x0357  */
    /* JADX WARN: Code duplicated, block: B:183:0x035a  */
    /* JADX WARN: Code duplicated, block: B:185:0x035d  */
    /* JADX WARN: Code duplicated, block: B:187:0x036d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0374  */
    /* JADX WARN: Code duplicated, block: B:189:0x038f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0399  */
    /* JADX WARN: Code duplicated, block: B:192:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x017c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0188  */
    /* JADX WARN: Code duplicated, block: B:93:0x019d  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9  */
    public final Object s(List list, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C9276yX0 c9276yX0;
        Object next;
        EnumC8723wT enumC8723wT;
        long jLongValue;
        XS xs;
        C9544zX0 c9544zX0;
        C5776lT c5776lT;
        Context context;
        C9544zX0 c9544zX1;
        EnumC8723wT enumC8723wT2;
        FT ftL;
        Context context2;
        C9544zX0 c9544zX2;
        EnumC8723wT enumC8723wT3;
        String strE;
        int iOrdinal;
        List list2;
        boolean z;
        String strG;
        String strK;
        if (interfaceC4174fU instanceof C9276yX0) {
            c9276yX0 = (C9276yX0) interfaceC4174fU;
            int i = c9276yX0.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9276yX0.Y = i - Integer.MIN_VALUE;
            } else {
                c9276yX0 = new C9276yX0(this, interfaceC4174fU);
            }
        } else {
            c9276yX0 = new C9276yX0(this, interfaceC4174fU);
        }
        Object objH = c9276yX0.W;
        XU xu = XU.O;
        int i2 = c9276yX0.Y;
        String str = "";
        if (i2 != 0) {
            if (i2 == 1) {
                xs = c9276yX0.V;
                context = c9276yX0.U;
                C5776lT c5776lT2 = (C5776lT) c9276yX0.T;
                EnumC8723wT enumC8723wT4 = c9276yX0.S;
                C9544zX0 c9544zX3 = c9276yX0.R;
                Gg3.i(objH);
                str = "";
                c5776lT = c5776lT2;
                enumC8723wT = enumC8723wT4;
                c9544zX1 = c9544zX3;
            } else if (i2 == 2) {
                enumC8723wT2 = c9276yX0.S;
                c9544zX0 = c9276yX0.R;
                Gg3.i(objH);
                str = "";
                enumC8723wT = enumC8723wT2;
                xs = (XS) objH;
                ftL = c9544zX0.l();
                c9276yX0.R = c9544zX0;
                c9276yX0.S = enumC8723wT;
                c9276yX0.T = xs;
                c9276yX0.Y = 3;
                if (ftL.h(xs, c9276yX0) == xu) {
                    return xu;
                }
                C3639dU c3639dU = MW0.a;
                context2 = c9544zX0.b;
                c9276yX0.R = c9544zX0;
                c9276yX0.S = enumC8723wT;
                c9276yX0.T = xs;
                c9276yX0.Y = 4;
                if (MW0.c(context2, c9276yX0) == xu) {
                    return xu;
                }
                c9544zX2 = c9544zX0;
                enumC8723wT3 = enumC8723wT;
            } else if (i2 == 3) {
                xs = (XS) c9276yX0.T;
                EnumC8723wT enumC8723wT5 = c9276yX0.S;
                C9544zX0 c9544zX4 = c9276yX0.R;
                Gg3.i(objH);
                enumC8723wT = enumC8723wT5;
                c9544zX0 = c9544zX4;
                str = "";
                C3639dU c3639dU2 = MW0.a;
                context2 = c9544zX0.b;
                c9276yX0.R = c9544zX0;
                c9276yX0.S = enumC8723wT;
                c9276yX0.T = xs;
                c9276yX0.Y = 4;
                if (MW0.c(context2, c9276yX0) == xu) {
                    return xu;
                }
                c9544zX2 = c9544zX0;
                enumC8723wT3 = enumC8723wT;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xs = (XS) c9276yX0.T;
                enumC8723wT3 = c9276yX0.S;
                c9544zX2 = c9276yX0.R;
                Gg3.i(objH);
                str = "";
            }
            c9544zX2.getClass();
            strE = AbstractC6079mb1.e("\"", xs.b(), "\"");
            iOrdinal = enumC8723wT3.ordinal();
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    strK = AbstractC7055qD2.k(strE, " ", new SimpleDateFormat("EEE d MMM, h:mm a", Locale.ENGLISH).format(new Date(xs.o)), " pe schedule hai. Us time main sirf YAAD dilaungi - post tumhare saamne hi hoga, khud nahi.");
                } else if (iOrdinal != 4) {
                    strK = NK.h(AbstractC6079mb1.i(strE, " ab "), enumC8723wT3.P, " me hai.");
                } else {
                    strK = AbstractC3708dj.j(strE, " published mark kar diya.");
                }
                z = true;
            } else {
                list2 = xs.t;
                z = true;
                if (!list2.isEmpty()) {
                    strG = AbstractC1329Mu.g(" ", list2.size(), " image gallery me ban gayi.");
                } else {
                    strG = str;
                }
                strK = AbstractC7055qD2.k(strE, " approve ho gaya.", strG, " Schedule karna ho to time batao, ya bolo 'publish karo'.");
            }
            return AbstractC0094Ax.r("success", "message", strK, z);
        }
        Gg3.i(objH);
        AbstractC6923pj1 abstractC6923pj1P = p(jSONObject.optString("item"), list);
        if (!(abstractC6923pj1P instanceof C5525kX0)) {
            if (abstractC6923pj1P instanceof C5793lX0) {
                return ((C5793lX0) abstractC6923pj1P).c;
            }
            throw new C6288nN();
        }
        C5525kX0 c5525kX0 = (C5525kX0) abstractC6923pj1P;
        C0675Gm0 c0675Gm0 = EnumC8723wT.Q;
        String strOptString = jSONObject.optString("status");
        c0675Gm0.getClass();
        String lowerCase = AbstractC5868ln2.s0(strOptString).toString().toLowerCase(Locale.ROOT);
        Iterator it = EnumC8723wT.X.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((EnumC8723wT) next).O, lowerCase));
        enumC8723wT = (EnumC8723wT) next;
        if (enumC8723wT == null) {
            switch (lowerCase) {
                case "dekhna hai":
                    enumC8723wT = EnumC8723wT.S;
                    break;
                case "drafts":
                    enumC8723wT = EnumC8723wT.R;
                    break;
                case "posted":
                    enumC8723wT = EnumC8723wT.V;
                    break;
                case "kachcha":
                    enumC8723wT = EnumC8723wT.R;
                    break;
                case "approve":
                    enumC8723wT = EnumC8723wT.T;
                    break;
                case "schedule":
                    enumC8723wT = EnumC8723wT.U;
                    break;
                case "in review":
                case "in_review":
                    enumC8723wT = EnumC8723wT.S;
                    break;
                case "planned":
                    enumC8723wT = EnumC8723wT.U;
                    break;
                case "publish":
                    enumC8723wT = EnumC8723wT.V;
                    break;
                case "theek hai":
                case "ok":
                    enumC8723wT = EnumC8723wT.T;
                    break;
                case "wapas draft":
                    enumC8723wT = EnumC8723wT.R;
                    break;
                case "done":
                case "live":
                    enumC8723wT = EnumC8723wT.V;
                    break;
                case "okay":
                case "pass":
                    enumC8723wT = EnumC8723wT.T;
                    break;
                case "check":
                    enumC8723wT = EnumC8723wT.S;
                    break;
                case "final":
                    enumC8723wT = EnumC8723wT.T;
                    break;
                case "post ho gaya":
                case "ho gaya":
                    enumC8723wT = EnumC8723wT.V;
                    break;
                default:
                    enumC8723wT = null;
                    break;
            }
        }
        if (enumC8723wT == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Status kya karna hai - draft, review, approved, scheduled ya published?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strJ = AbstractC0094Ax.j("when", jSONObject);
        int length = strJ.length();
        XS xs2 = c5525kX0.c;
        if (length == 0) {
            jLongValue = xs2.o;
        } else {
            Long lE = C2903ai2.e(jCurrentTimeMillis, 4, strJ);
            if (lE == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", strJ, "\" se time samajh nahi aaya - jaise 'kal subah 9 baje'."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            jLongValue = lE.longValue();
        }
        long j = jLongValue;
        EnumC8723wT.Q.getClass();
        AbstractC0762Hi abstractC0762HiS = C0675Gm0.s(xs2, enumC8723wT, jCurrentTimeMillis, j);
        if (abstractC0762HiS instanceof C8455vT) {
            String strE2 = AbstractC6079mb1.e("\"", xs2.b(), "\"");
            int iC = AbstractC0094Ax.C(((C8455vT) abstractC0762HiS).b);
            if (iC == 0) {
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC6079mb1.i(strE2, " pehle se "), enumC8723wT.P, " hai."), false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "nothing_to_do");
                return jSONObjectR3;
            }
            if (iC == 1) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strE2, " abhi sirf idea hai, content likha nahi gaya. Pehle create_content me item dekar poora likhwao, phir approve hoga."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "needs_input");
                return jSONObjectR4;
            }
            if (iC == 2) {
                JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(strE2, " abhi ", xs2.n.P, " hai - schedule sirf approved content hota hai. User se pucho approve karna hai kya."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "needs_input");
                return jSONObjectR5;
            }
            if (iC == 3) {
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strE2, " kab schedule karna hai? Din aur time pucho."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "needs_input");
                return jSONObjectR6;
            }
            if (iC != 4) {
                throw new C6288nN();
            }
            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Wo time nikal chuka hai - aage ka time pucho.", false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR7;
            }
            jSONObjectR7.put("_reason", "needs_input");
            return jSONObjectR7;
        }
        if (!(abstractC0762HiS instanceof C8187uT)) {
            throw new C6288nN();
        }
        EnumC8723wT enumC8723wT6 = EnumC8723wT.T;
        xs = ((C8187uT) abstractC0762HiS).b;
        if (enumC8723wT == enumC8723wT6 && xs.t.isEmpty()) {
            C5776lT c5776lT3 = C5776lT.a;
            C9644zu c9644zuK = k();
            c9276yX0.R = this;
            c9276yX0.S = enumC8723wT;
            c9276yX0.T = c5776lT3;
            Context context3 = this.b;
            c9276yX0.U = context3;
            c9276yX0.V = xs;
            c9276yX0.Y = 1;
            Object objA = c9644zuK.a(c9276yX0);
            if (objA == xu) {
                return xu;
            }
            c5776lT = c5776lT3;
            objH = objA;
            context = context3;
            c9544zX1 = this;
        } else {
            c9544zX0 = this;
        }
        ftL = c9544zX0.l();
        c9276yX0.R = c9544zX0;
        c9276yX0.S = enumC8723wT;
        c9276yX0.T = xs;
        c9276yX0.Y = 3;
        if (ftL.h(xs, c9276yX0) == xu) {
            return xu;
        }
        C3639dU c3639dU3 = MW0.a;
        context2 = c9544zX0.b;
        c9276yX0.R = c9544zX0;
        c9276yX0.S = enumC8723wT;
        c9276yX0.T = xs;
        c9276yX0.Y = 4;
        if (MW0.c(context2, c9276yX0) == xu) {
            return xu;
        }
        c9544zX2 = c9544zX0;
        enumC8723wT3 = enumC8723wT;
        c9544zX2.getClass();
        strE = AbstractC6079mb1.e("\"", xs.b(), "\"");
        iOrdinal = enumC8723wT3.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                strK = AbstractC7055qD2.k(strE, " ", new SimpleDateFormat("EEE d MMM, h:mm a", Locale.ENGLISH).format(new Date(xs.o)), " pe schedule hai. Us time main sirf YAAD dilaungi - post tumhare saamne hi hoga, khud nahi.");
            } else if (iOrdinal != 4) {
                strK = NK.h(AbstractC6079mb1.i(strE, " ab "), enumC8723wT3.P, " me hai.");
            } else {
                strK = AbstractC3708dj.j(strE, " published mark kar diya.");
            }
            z = true;
        } else {
            list2 = xs.t;
            z = true;
            if (!list2.isEmpty()) {
                strG = AbstractC1329Mu.g(" ", list2.size(), " image gallery me ban gayi.");
            } else {
                strG = str;
            }
            strK = AbstractC7055qD2.k(strE, " approve ho gaya.", strG, " Schedule karna ho to time batao, ya bolo 'publish karo'.");
        }
        return AbstractC0094Ax.r("success", "message", strK, z);
        C5625ku c5625ku = (C5625ku) objH;
        String str2 = c5625ku != null ? c5625ku.k : null;
        if (str2 == null) {
            str2 = str;
        }
        c9276yX0.R = c9544zX1;
        c9276yX0.S = enumC8723wT;
        c9276yX0.T = null;
        c9276yX0.U = null;
        c9276yX0.V = null;
        c9276yX0.Y = 2;
        c5776lT.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.a, new C5508kT(xs, context, str2, null), c9276yX0);
        if (objH == xu) {
            return xu;
        }
        c9544zX0 = c9544zX1;
        enumC8723wT2 = enumC8723wT;
        enumC8723wT = enumC8723wT2;
        xs = (XS) objH;
        ftL = c9544zX0.l();
        c9276yX0.R = c9544zX0;
        c9276yX0.S = enumC8723wT;
        c9276yX0.T = xs;
        c9276yX0.Y = 3;
        if (ftL.h(xs, c9276yX0) == xu) {
            return xu;
        }
        C3639dU c3639dU4 = MW0.a;
        context2 = c9544zX0.b;
        c9276yX0.R = c9544zX0;
        c9276yX0.S = enumC8723wT;
        c9276yX0.T = xs;
        c9276yX0.Y = 4;
        if (MW0.c(context2, c9276yX0) == xu) {
            return xu;
        }
        c9544zX2 = c9544zX0;
        enumC8723wT3 = enumC8723wT;
        c9544zX2.getClass();
        strE = AbstractC6079mb1.e("\"", xs.b(), "\"");
        iOrdinal = enumC8723wT3.ordinal();
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                strK = AbstractC7055qD2.k(strE, " ", new SimpleDateFormat("EEE d MMM, h:mm a", Locale.ENGLISH).format(new Date(xs.o)), " pe schedule hai. Us time main sirf YAAD dilaungi - post tumhare saamne hi hoga, khud nahi.");
            } else if (iOrdinal != 4) {
                strK = NK.h(AbstractC6079mb1.i(strE, " ab "), enumC8723wT3.P, " me hai.");
            } else {
                strK = AbstractC3708dj.j(strE, " published mark kar diya.");
            }
            z = true;
        } else {
            list2 = xs.t;
            z = true;
            if (!list2.isEmpty()) {
                strG = AbstractC1329Mu.g(" ", list2.size(), " image gallery me ban gayi.");
            } else {
                strG = str;
            }
            strK = AbstractC7055qD2.k(strE, " approve ho gaya.", strG, " Schedule karna ho to time batao, ya bolo 'publish karo'.");
        }
        return AbstractC0094Ax.r("success", "message", strK, z);
    }

    public final Uri t(String str) {
        Uri uriD = null;
        try {
            if (AbstractC8011tn2.u(str, "content://", false)) {
                uriD = Uri.parse(str);
            } else if (new File(str).exists()) {
                Context context = this.b;
                uriD = FileProvider.d(context, context.getPackageName() + ".fileprovider", new File(str));
            }
        } catch (Exception unused) {
        }
        return uriD;
    }
}
