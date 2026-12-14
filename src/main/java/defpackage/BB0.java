package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BB0 {
    public static final AtomicInteger b = new AtomicInteger(0);
    public static final C0772Hk1 c = AbstractC9162y53.a();
    public static final C8791wi d = new C8791wi();
    public final Context a;

    public BB0(Context context) {
        this.a = context;
    }

    public static ArrayList B(MayaAccessibilityService mayaAccessibilityService, String str) {
        List list = AbstractC4635hB0.a;
        List listN = mayaAccessibilityService.n("com.instagram.android:id/".concat(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final AccessibilityNodeInfo a(BB0 bb0, MayaAccessibilityService mayaAccessibilityService) {
        C9632zr c9632zrE;
        Object next;
        String string;
        bb0.getClass();
        Iterator it = B(mayaAccessibilityService, "control_option_text").iterator();
        Object obj = null;
        boolean z = false;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                break;
            }
            Object next2 = it.next();
            CharSequence text = ((AccessibilityNodeInfo) next2).getText();
            if (AbstractC2894ag3.b((text == null || (string = text.toString()) == null) ? null : AbstractC5868ln2.s0(string).toString(), "Auto scroll")) {
                if (!z) {
                    z = true;
                    obj = next2;
                }
            }
            obj = null;
            break;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo == null || (c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo)) == null) {
            return null;
        }
        ArrayList arrayListB = B(mayaAccessibilityService, "row_menu_item_switch");
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListB, 10));
        Iterator it2 = arrayListB.iterator();
        while (it2.hasNext()) {
            C9632zr c9632zrE2 = MayaAccessibilityService.e((AccessibilityNodeInfo) it2.next());
            if (c9632zrE2 == null) {
                c9632zrE2 = new C9632zr(0, 0, 0, 0);
            }
            arrayList.add(c9632zrE2);
        }
        List list = AbstractC4635hB0.a;
        C2494Xz0 c2494Xz0V0 = AbstractC6552oM.v0(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = c2494Xz0V0.iterator();
        while (true) {
            B30 b30 = (B30) it3;
            if (!b30.P.hasNext()) {
                break;
            }
            Object next3 = b30.next();
            C9632zr c9632zr = (C9632zr) ((C2390Wz0) next3).b;
            int i = c9632zr.b;
            int iE = c9632zrE.e();
            if (i <= iE && iE <= c9632zr.d) {
                arrayList2.add(next3);
            }
        }
        Iterator it4 = arrayList2.iterator();
        if (it4.hasNext()) {
            next = it4.next();
            if (it4.hasNext()) {
                int iAbs = Math.abs(((C9632zr) ((C2390Wz0) next).b).e() - c9632zrE.e());
                do {
                    Object next4 = it4.next();
                    int iAbs2 = Math.abs(((C9632zr) ((C2390Wz0) next4).b).e() - c9632zrE.e());
                    if (iAbs > iAbs2) {
                        next = next4;
                        iAbs = iAbs2;
                    }
                } while (it4.hasNext());
            }
        } else {
            next = null;
        }
        C2390Wz0 c2390Wz0 = (C2390Wz0) next;
        Integer numValueOf = c2390Wz0 != null ? Integer.valueOf(c2390Wz0.a) : null;
        if (numValueOf != null) {
            return (AccessibilityNodeInfo) arrayListB.get(numValueOf.intValue());
        }
        return null;
    }

    public static String e(C8441vP1 c8441vP1) {
        String strE;
        String strB = AbstractC4635hB0.b(c8441vP1);
        return (strB == null || (strE = AbstractC6079mb1.e(" (", strB, " ki)")) == null) ? "" : strE;
    }

    public static List l(MayaAccessibilityService mayaAccessibilityService) {
        C9632zr c9632zrE;
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(B(mayaAccessibilityService, "sticky_header_list"));
        Q50 q50 = Q50.O;
        if (accessibilityNodeInfo == null || (c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo)) == null) {
            return q50;
        }
        ArrayList arrayListI = mayaAccessibilityService.i(new C8116uB0(mayaAccessibilityService, c9632zrE, 0));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(arrayListI, 10));
        Iterator it = arrayListI.iterator();
        while (it.hasNext()) {
            CharSequence text = ((AccessibilityNodeInfo) it.next()).getText();
            arrayList.add(text != null ? text.toString() : null);
        }
        return arrayList;
    }

    public static JSONObject m(int i) throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", (AbstractC4903iB0.a[AbstractC0094Ax.C(i)] == 3 ? "Abhi screen pe Instagram reel nahi chal rahi." : "Instagram khula hai par koi reel nahi chal rahi.").concat(" Pehle instagram_reels(action='open') se Reels kholo."), false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR.put("_reason", "nothing_to_do");
        }
        return jSONObjectR;
    }

    public static JSONObject p(C8441vP1 c8441vP1) {
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Instagram Reels khul gayi", q(c8441vP1), "."), true);
    }

    public static String q(C8441vP1 c8441vP1) {
        String strE;
        String strB = AbstractC4635hB0.b(c8441vP1);
        return (strB == null || (strE = AbstractC6079mb1.e(" — abhi ", strB, " ki reel chal rahi hai")) == null) ? "" : strE;
    }

    public static final AccessibilityNodeInfo s(BB0 bb0, MayaAccessibilityService mayaAccessibilityService, C9632zr c9632zr, String str) {
        Object next;
        bb0.getClass();
        Iterator it = B(mayaAccessibilityService, str).iterator();
        while (it.hasNext()) {
            next = it.next();
            C9632zr c9632zrE = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
            if (c9632zr == null || c9632zrE == null || c9632zr.b(c9632zrE.d(), c9632zrE.e())) {
                return (AccessibilityNodeInfo) next;
            }
        }
        next = null;
        return (AccessibilityNodeInfo) next;
    }

    public static JSONObject u() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", C3775e.f(), false);
        if (!AbstractC8011tn2.o("needs_permission")) {
            jSONObjectR.put("_reason", "needs_permission");
        }
        return jSONObjectR;
    }

    public static JSONObject w() throws JSONException {
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Reel ke upar comments khule hain aur band nahi hue, isliye kuch nahi kiya.", false);
        if (!AbstractC8011tn2.o("error")) {
            jSONObjectR.put("_reason", "error");
        }
        return jSONObjectR;
    }

    public static EnumC9245yP1 y(EnumC9245yP1 enumC9245yP1) {
        List list = AbstractC4635hB0.a;
        String strD = UH0.d(UH0.a, 0L, 3);
        EnumC9245yP1 enumC9245yP2 = null;
        String string = strD != null ? AbstractC5868ln2.s0(strD).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() != 0) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            int length = string.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = string.charAt(i);
                int type = Character.getType(cCharAt);
                if (Character.isLetterOrDigit(cCharAt) || type == 6 || type == 8) {
                    sb.append(Character.toLowerCase(cCharAt));
                } else if (sb.length() > 0) {
                    AbstractC3708dj.q(sb, arrayList, 0);
                }
            }
            if (sb.length() > 0) {
                arrayList.add(sb.toString());
            }
            String strQ = AbstractC6552oM.Q(arrayList, "", null, null, null, 62);
            boolean zL = AbstractC4635hB0.l(arrayList, strQ, AbstractC4635hB0.b, AbstractC4635hB0.c);
            boolean zL2 = AbstractC4635hB0.l(arrayList, strQ, AbstractC4635hB0.d, AbstractC4635hB0.e);
            if (zL && !zL2) {
                enumC9245yP2 = EnumC9245yP1.O;
            } else if (zL2 && !zL) {
                enumC9245yP2 = EnumC9245yP1.P;
            }
        }
        return enumC9245yP2 == null ? enumC9245yP1 : enumC9245yP2;
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0270  */
    /* JADX WARN: Code duplicated, block: B:122:0x0294  */
    /* JADX WARN: Code duplicated, block: B:124:0x0297  */
    /* JADX WARN: Code duplicated, block: B:125:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:127:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02da  */
    /* JADX WARN: Code duplicated, block: B:136:0x02f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:140:0x0305  */
    /* JADX WARN: Code duplicated, block: B:142:0x0341  */
    /* JADX WARN: Code duplicated, block: B:144:0x0344  */
    /* JADX WARN: Code duplicated, block: B:146:0x0348  */
    /* JADX WARN: Code duplicated, block: B:147:0x034a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:148:0x034c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0352  */
    /* JADX WARN: Code duplicated, block: B:151:0x0354 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x0356  */
    /* JADX WARN: Code duplicated, block: B:153:0x0358  */
    /* JADX WARN: Code duplicated, block: B:154:0x035a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x036a  */
    /* JADX WARN: Code duplicated, block: B:160:0x036d  */
    /* JADX WARN: Code duplicated, block: B:162:0x0370  */
    /* JADX WARN: Code duplicated, block: B:164:0x0373  */
    /* JADX WARN: Code duplicated, block: B:165:0x0385  */
    /* JADX WARN: Code duplicated, block: B:167:0x038b  */
    /* JADX WARN: Code duplicated, block: B:170:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:171:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:175:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:176:0x03b8 A[Catch: all -> 0x03d1, TryCatch #1 {, blocks: (B:173:0x03b0, B:177:0x03bc, B:176:0x03b8), top: B:227:0x03b0 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:189:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:191:0x03f9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x040f A[Catch: all -> 0x0413, TRY_LEAVE, TryCatch #2 {, blocks: (B:195:0x03ff, B:196:0x0407, B:198:0x040f), top: B:229:0x03ff }] */
    /* JADX WARN: Code duplicated, block: B:208:0x042f  */
    /* JADX WARN: Code duplicated, block: B:210:0x045f  */
    /* JADX WARN: Code duplicated, block: B:212:0x047a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:218:0x048d  */
    /* JADX WARN: Code duplicated, block: B:227:0x03b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0415 A[EDGE_INSN: B:231:0x0415->B:202:0x0415 BREAK  A[LOOP:0: B:196:0x0407->B:232:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x0478 -> B:213:0x047b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x048d -> B:217:0x048b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object A(defpackage.EnumC9245yP1 r25, defpackage.InterfaceC4174fU r26) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BB0.A(yP1, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0033, B:33:0x007f, B:35:0x0087, B:37:0x00b1, B:39:0x00b7, B:41:0x00c1), top: B:53:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0033, B:33:0x007f, B:35:0x0087, B:37:0x00b1, B:39:0x00b7, B:41:0x00c1), top: B:53:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00c1, please report this as an issue */
    public final Object b(boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C5169jB0 c5169jB0;
        BB0 bb0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        InterfaceC0460Ek1 interfaceC0460Ek2;
        BB0 bb1;
        JSONObject jSONObject;
        C4428gQ1 c4428gQ1;
        if (interfaceC4174fU instanceof C5169jB0) {
            c5169jB0 = (C5169jB0) interfaceC4174fU;
            int i = c5169jB0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5169jB0.X = i - Integer.MIN_VALUE;
            } else {
                c5169jB0 = new C5169jB0(this, interfaceC4174fU);
            }
        } else {
            c5169jB0 = new C5169jB0(this, interfaceC4174fU);
        }
        Object obj = c5169jB0.V;
        XU xu = XU.O;
        int i2 = c5169jB0.X;
        AtomicInteger atomicInteger = b;
        try {
            try {
                if (i2 == 0) {
                    Gg3.i(obj);
                    atomicInteger.incrementAndGet();
                    C0772Hk1 c0772Hk1 = c;
                    c5169jB0.R = this;
                    c5169jB0.S = c0772Hk1;
                    c5169jB0.T = z;
                    c5169jB0.U = z2;
                    c5169jB0.X = 1;
                    if (c0772Hk1.d(c5169jB0, null) == xu) {
                        return xu;
                    }
                    bb0 = this;
                    interfaceC0460Ek1 = c0772Hk1;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z = c5169jB0.T;
                        interfaceC0460Ek2 = c5169jB0.S;
                        bb1 = c5169jB0.R;
                        try {
                            Gg3.i(obj);
                            interfaceC0460Ek2 = interfaceC0460Ek2;
                            jSONObject = (JSONObject) obj;
                            if (jSONObject.optBoolean("success")) {
                                bb1.a.getSharedPreferences("maya_reels", 0).edit().putBoolean("auto_scroll", z).putLong("auto_scroll_checked_day", C4428gQ1.e(C4428gQ1.a)).putBoolean("auto_scroll_default_off_v1", true).apply();
                            }
                            if (z && jSONObject.optBoolean("success")) {
                                c4428gQ1 = C4428gQ1.a;
                                if (C4428gQ1.d(bb1.a)) {
                                    c4428gQ1.h(bb1.a);
                                    jSONObject.put("message", jSONObject.optString("message") + " Ad wali reels main turant skip karti rahungi.");
                                }
                            }
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            atomicInteger.decrementAndGet();
                            return jSONObject;
                        } catch (Throwable th) {
                            th = th;
                            ((C0772Hk1) interfaceC0460Ek2).f(null);
                            throw th;
                        }
                    }
                    z2 = c5169jB0.U;
                    z = c5169jB0.T;
                    InterfaceC0460Ek1 interfaceC0460Ek3 = c5169jB0.S;
                    bb0 = c5169jB0.R;
                    Gg3.i(obj);
                    interfaceC0460Ek1 = interfaceC0460Ek3;
                }
                c5169jB0.R = bb0;
                c5169jB0.S = interfaceC0460Ek1;
                c5169jB0.T = z;
                c5169jB0.X = 2;
                Object objC = bb0.c(z, z2, c5169jB0);
                if (objC == xu) {
                    return xu;
                }
                bb1 = bb0;
                InterfaceC0460Ek1 interfaceC0460Ek4 = interfaceC0460Ek1;
                obj = objC;
                interfaceC0460Ek2 = interfaceC0460Ek4;
                jSONObject = (JSONObject) obj;
                if (jSONObject.optBoolean("success")) {
                    bb1.a.getSharedPreferences("maya_reels", 0).edit().putBoolean("auto_scroll", z).putLong("auto_scroll_checked_day", C4428gQ1.e(C4428gQ1.a)).putBoolean("auto_scroll_default_off_v1", true).apply();
                }
                if (z) {
                    c4428gQ1 = C4428gQ1.a;
                    if (C4428gQ1.d(bb1.a)) {
                        c4428gQ1.h(bb1.a);
                        jSONObject.put("message", jSONObject.optString("message") + " Ad wali reels main turant skip karti rahungi.");
                    }
                }
                ((C0772Hk1) interfaceC0460Ek2).f(null);
                atomicInteger.decrementAndGet();
                return jSONObject;
            } catch (Throwable th2) {
                th = th2;
                interfaceC0460Ek2 = interfaceC0460Ek1;
                ((C0772Hk1) interfaceC0460Ek2).f(null);
                throw th;
            }
        } catch (Throwable th3) {
            atomicInteger.decrementAndGet();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:106:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:109:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:111:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:114:0x0324  */
    /* JADX WARN: Code duplicated, block: B:116:0x033f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0341  */
    /* JADX WARN: Code duplicated, block: B:118:0x0344  */
    /* JADX WARN: Code duplicated, block: B:122:0x0352  */
    /* JADX WARN: Code duplicated, block: B:124:0x0356  */
    /* JADX WARN: Code duplicated, block: B:125:0x035a  */
    /* JADX WARN: Code duplicated, block: B:128:0x0360  */
    /* JADX WARN: Code duplicated, block: B:129:0x0363  */
    /* JADX WARN: Code duplicated, block: B:132:0x0371  */
    /* JADX WARN: Code duplicated, block: B:134:0x0381 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:0x0390  */
    /* JADX WARN: Code duplicated, block: B:140:0x0396  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:146:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:152:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:156:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:159:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:161:0x0407  */
    /* JADX WARN: Code duplicated, block: B:162:0x0409  */
    /* JADX WARN: Code duplicated, block: B:163:0x040b  */
    /* JADX WARN: Code duplicated, block: B:166:0x0413  */
    /* JADX WARN: Code duplicated, block: B:168:0x0416  */
    /* JADX WARN: Code duplicated, block: B:170:0x041c  */
    /* JADX WARN: Code duplicated, block: B:172:0x042d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x043c  */
    /* JADX WARN: Code duplicated, block: B:178:0x0440  */
    /* JADX WARN: Code duplicated, block: B:180:0x0464 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:182:0x0467  */
    /* JADX WARN: Code duplicated, block: B:183:0x0469  */
    /* JADX WARN: Code duplicated, block: B:186:0x049c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:187:0x049d  */
    /* JADX WARN: Code duplicated, block: B:189:0x04a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:193:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:196:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:198:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:200:0x04e7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:204:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:206:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:208:0x050d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:209:0x050e  */
    /* JADX WARN: Code duplicated, block: B:211:0x0511  */
    /* JADX WARN: Code duplicated, block: B:212:0x0514  */
    /* JADX WARN: Code duplicated, block: B:216:0x0528  */
    /* JADX WARN: Code duplicated, block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x016a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0172  */
    /* JADX WARN: Code duplicated, block: B:36:0x017f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0190 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0191  */
    /* JADX WARN: Code duplicated, block: B:42:0x019b  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:48:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d4 A[PHI: r1 r3 r7 r8
  0x01d4: PHI (r1v13 boolean) = (r1v8 boolean), (r1v17 boolean) binds: [B:47:0x01b4, B:55:0x01d3] A[DONT_GENERATE, DONT_INLINE]
  0x01d4: PHI (r3v6 boolean) = (r3v3 boolean), (r3v8 boolean) binds: [B:47:0x01b4, B:55:0x01d3] A[DONT_GENERATE, DONT_INLINE]
  0x01d4: PHI (r7v9 com.getmaya.android.automation.MayaAccessibilityService) = 
  (r7v5 com.getmaya.android.automation.MayaAccessibilityService)
  (r7v10 com.getmaya.android.automation.MayaAccessibilityService)
 binds: [B:47:0x01b4, B:55:0x01d3] A[DONT_GENERATE, DONT_INLINE]
  0x01d4: PHI (r8v7 BB0) = (r8v3 BB0), (r8v9 BB0) binds: [B:47:0x01b4, B:55:0x01d3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x01db  */
    /* JADX WARN: Code duplicated, block: B:60:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:63:0x0203  */
    /* JADX WARN: Code duplicated, block: B:65:0x0207  */
    /* JADX WARN: Code duplicated, block: B:67:0x0210  */
    /* JADX WARN: Code duplicated, block: B:70:0x021e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0222  */
    /* JADX WARN: Code duplicated, block: B:74:0x024c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x024d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0258  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x026f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0270  */
    /* JADX WARN: Code duplicated, block: B:84:0x0280  */
    /* JADX WARN: Code duplicated, block: B:87:0x028d  */
    /* JADX WARN: Code duplicated, block: B:88:0x028f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0294 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x0324, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v49 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r8v39, types: [java.lang.StringBuilder] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x02b7 -> B:99:0x02bf). Please report as a decompilation issue!!! */
    public final Object c(boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5437kB0 c5437kB0;
        boolean z3;
        boolean z4;
        Object objA;
        BB0 bb0;
        MayaAccessibilityService mayaAccessibilityService;
        C8441vP1 c8441vP1R;
        C8441vP1 c8441vP1R2;
        Object objF;
        boolean z5;
        Object objO;
        boolean z6;
        boolean z7;
        BB0 bb1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        boolean z8;
        int i;
        JSONObject jSONObject;
        int i2;
        String str;
        String str2;
        boolean zF;
        boolean z9;
        boolean z10;
        BB0 bb2;
        boolean z11;
        int i3;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String strG;
        String str3;
        BB0 bb3;
        MayaAccessibilityService mayaAccessibilityService2;
        boolean z12;
        ?? r3;
        int i4;
        String str4;
        JSONObject jSONObjectR;
        MayaAccessibilityService mayaAccessibilityService3;
        ?? r7;
        boolean z13;
        int i5;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        Object objF2;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        Object objB0;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        boolean zOptBoolean;
        boolean z14;
        int i6;
        String str5;
        boolean z15;
        JSONObject jSONObjectR4;
        JSONObject jSONObjectR5;
        AccessibilityNodeInfo accessibilityNodeInfo5;
        String str6;
        boolean zIsCheckable;
        Boolean boolValueOf;
        int i7;
        int iC;
        String str7;
        JSONObject jSONObjectR6;
        JSONObject jSONObjectR7;
        String str8;
        JSONObject jSONObjectR8;
        JSONObject jSONObjectR9;
        ?? r1;
        String str9;
        boolean z16;
        ?? r4;
        JSONObject jSONObjectR10;
        String str10;
        if (interfaceC4174fU instanceof C5437kB0) {
            c5437kB0 = (C5437kB0) interfaceC4174fU;
            int i8 = c5437kB0.c0;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c5437kB0.c0 = i8 - Integer.MIN_VALUE;
            } else {
                c5437kB0 = new C5437kB0(this, interfaceC4174fU);
            }
        } else {
            c5437kB0 = new C5437kB0(this, interfaceC4174fU);
        }
        Object objB1 = c5437kB0.a0;
        XU xu = XU.O;
        String str11 = " tries=";
        String str12 = "error";
        switch (c5437kB0.c0) {
            case 0:
                Gg3.i(objB1);
                C3775e c3775e = C3775e.a;
                c5437kB0.R = this;
                z3 = z;
                c5437kB0.V = z3;
                z4 = z2;
                c5437kB0.W = z4;
                c5437kB0.c0 = 1;
                objA = C3775e.a.a(2500L, c5437kB0);
                if (objA == xu) {
                    return xu;
                }
                bb0 = this;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    bb0.getClass();
                    return u();
                }
                c8441vP1R = bb0.r(mayaAccessibilityService);
                if (AbstractC4635hB0.j(c8441vP1R) == 3) {
                    c5437kB0.R = bb0;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.V = z3;
                    c5437kB0.W = z4;
                    c5437kB0.c0 = 2;
                    objF = bb0.f(mayaAccessibilityService, c5437kB0);
                    if (objF == xu) {
                        return xu;
                    }
                    z5 = z3;
                    objB1 = objF;
                    if (!((Boolean) objB1).booleanValue()) {
                        bb0.getClass();
                        return w();
                    }
                    z3 = z5;
                    c8441vP1R2 = bb0.r(mayaAccessibilityService);
                } else {
                    c8441vP1R2 = c8441vP1R;
                }
                if (AbstractC4635hB0.g(AbstractC4635hB0.j(c8441vP1R2))) {
                    z7 = z4;
                    bb1 = bb0;
                    accessibilityNodeInfo = null;
                    z8 = z3;
                    i = 0;
                } else {
                    c5437kB0.R = bb0;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.V = z3;
                    c5437kB0.W = z4;
                    c5437kB0.c0 = 3;
                    objO = bb0.o(c5437kB0);
                    if (objO == xu) {
                        return xu;
                    }
                    z6 = z3;
                    objB1 = objO;
                    jSONObject = (JSONObject) objB1;
                    if (!jSONObject.optBoolean("success")) {
                        return jSONObject;
                    }
                    z3 = z6;
                    z7 = z4;
                    bb1 = bb0;
                    accessibilityNodeInfo = null;
                    z8 = z3;
                    i = 0;
                }
                if (accessibilityNodeInfo == null) {
                    List list = AbstractC4635hB0.a;
                    zF = AbstractC4635hB0.f(bb1.r(mayaAccessibilityService));
                    str = str11;
                    accessibilityNodeInfo4 = (AccessibilityNodeInfo) AbstractC6552oM.i0(B(mayaAccessibilityService, "clips_ufi_more_button_component"));
                    if (accessibilityNodeInfo4 == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR3.put("_reason", "not_found");
                        }
                        return jSONObjectR3;
                    }
                    YZ1.b();
                    if (!mayaAccessibilityService.h(accessibilityNodeInfo4)) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                        if (!AbstractC8011tn2.o(str12)) {
                            jSONObjectR2.put("_reason", str12);
                        }
                        return jSONObjectR2;
                    }
                    str2 = str12;
                    C2413Xf c2413Xf = new C2413Xf(mayaAccessibilityService, 1);
                    c5437kB0.R = bb1;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.T = null;
                    c5437kB0.V = z8;
                    c5437kB0.W = z7;
                    c5437kB0.Y = i;
                    c5437kB0.X = zF;
                    c5437kB0.c0 = 4;
                    objB0 = mayaAccessibilityService.b0(4000L, 250L, c2413Xf, c5437kB0);
                    if (objB0 == xu) {
                        return xu;
                    }
                    boolean z17 = z8;
                    z10 = z7;
                    i2 = i;
                    objB1 = objB0;
                    z9 = z17;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                    if (accessibilityNodeInfo3 == null) {
                        c5437kB0.R = bb1;
                        c5437kB0.S = mayaAccessibilityService;
                        c5437kB0.T = accessibilityNodeInfo3;
                        c5437kB0.V = z9;
                        c5437kB0.W = z10;
                        c5437kB0.Y = i2;
                        c5437kB0.X = zF;
                        c5437kB0.c0 = 5;
                        objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                        if (objF2 == xu) {
                            return xu;
                        }
                        i3 = i2;
                        bb2 = bb1;
                        z11 = zF;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        objB1 = objF2;
                        boolean zBooleanValue = ((Boolean) objB1).booleanValue();
                        if (z11) {
                            r3 = 1;
                        } else {
                            List list2 = AbstractC4635hB0.a;
                            if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                                r3 = 1;
                            } else {
                                r3 = 0;
                            }
                        }
                        List list3 = AbstractC4635hB0.a;
                        if (z10 || r3 == 0 || !zBooleanValue || i3 >= 2) {
                            File file = AbstractC3806e6.a;
                            i4 = i3 + 1;
                            StringBuilder sbD = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                            sbD.append(i4);
                            sbD.append(" gave_up skip=true");
                            AbstractC3806e6.c(sbD.toString());
                            if (i3 > 0) {
                                str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                            } else if (r3 != 0) {
                                str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                            } else {
                                str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                            }
                            jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                            if (!AbstractC8011tn2.o("not_found")) {
                                jSONObjectR.put("_reason", "not_found");
                            }
                            return jSONObjectR;
                        }
                        EnumC9245yP1 enumC9245yP1 = EnumC9245yP1.O;
                        c5437kB0.R = bb2;
                        c5437kB0.S = mayaAccessibilityService;
                        c5437kB0.T = accessibilityNodeInfo2;
                        c5437kB0.V = z9;
                        c5437kB0.W = z10;
                        c5437kB0.Y = i3;
                        c5437kB0.Z = r3;
                        AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo2;
                        c5437kB0.c0 = 6;
                        objB1 = bb2.A(enumC9245yP1, c5437kB0);
                        if (objB1 == xu) {
                            return xu;
                        }
                        accessibilityNodeInfo = accessibilityNodeInfo6;
                        mayaAccessibilityService3 = mayaAccessibilityService;
                        r7 = r3;
                        bb1 = bb2;
                        z13 = z10;
                        i5 = i3;
                        zOptBoolean = ((JSONObject) objB1).optBoolean("success");
                        File file2 = AbstractC3806e6.a;
                        if (r7 != 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        i6 = i5 + 1;
                        str5 = str;
                        StringBuilder sbD2 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str5, z14, z13);
                        sbD2.append(i6);
                        z15 = z13;
                        sbD2.append(" -> next moved=");
                        sbD2.append(zOptBoolean);
                        AbstractC3806e6.c(sbD2.toString());
                        if (!zOptBoolean) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Is reel ke ⋯ menu me Playback option nahi mila (ye ad reel hai), aur agli reel pe bhi nahi ja payi. Agli reel pe dobara bolo.", false);
                            if (!AbstractC8011tn2.o("not_found")) {
                                jSONObjectR4.put("_reason", "not_found");
                            }
                            return jSONObjectR4;
                        }
                        i = i6;
                        z8 = z9;
                        str11 = str5;
                        mayaAccessibilityService = mayaAccessibilityService3;
                        z7 = z15;
                        str12 = str2;
                        if (accessibilityNodeInfo == null) {
                            List list4 = AbstractC4635hB0.a;
                            zF = AbstractC4635hB0.f(bb1.r(mayaAccessibilityService));
                            str = str11;
                            accessibilityNodeInfo4 = (AccessibilityNodeInfo) AbstractC6552oM.i0(B(mayaAccessibilityService, "clips_ufi_more_button_component"));
                            if (accessibilityNodeInfo4 == null) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR3.put("_reason", "not_found");
                                }
                                return jSONObjectR3;
                            }
                            YZ1.b();
                            if (!mayaAccessibilityService.h(accessibilityNodeInfo4)) {
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                                if (!AbstractC8011tn2.o(str12)) {
                                    jSONObjectR2.put("_reason", str12);
                                }
                                return jSONObjectR2;
                            }
                            str2 = str12;
                            C2413Xf c2413Xf2 = new C2413Xf(mayaAccessibilityService, 1);
                            c5437kB0.R = bb1;
                            c5437kB0.S = mayaAccessibilityService;
                            c5437kB0.T = null;
                            c5437kB0.V = z8;
                            c5437kB0.W = z7;
                            c5437kB0.Y = i;
                            c5437kB0.X = zF;
                            c5437kB0.c0 = 4;
                            objB0 = mayaAccessibilityService.b0(4000L, 250L, c2413Xf2, c5437kB0);
                            if (objB0 == xu) {
                                return xu;
                            }
                            boolean z18 = z8;
                            z10 = z7;
                            i2 = i;
                            objB1 = objB0;
                            z9 = z18;
                            accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                            if (accessibilityNodeInfo3 == null) {
                                c5437kB0.R = bb1;
                                c5437kB0.S = mayaAccessibilityService;
                                c5437kB0.T = accessibilityNodeInfo3;
                                c5437kB0.V = z9;
                                c5437kB0.W = z10;
                                c5437kB0.Y = i2;
                                c5437kB0.X = zF;
                                c5437kB0.c0 = 5;
                                objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                                if (objF2 == xu) {
                                    return xu;
                                }
                                i3 = i2;
                                bb2 = bb1;
                                z11 = zF;
                                accessibilityNodeInfo2 = accessibilityNodeInfo3;
                                objB1 = objF2;
                                boolean zBooleanValue2 = ((Boolean) objB1).booleanValue();
                                if (z11) {
                                    List list5 = AbstractC4635hB0.a;
                                    if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                                        r3 = 1;
                                    } else {
                                        r3 = 0;
                                    }
                                } else {
                                    r3 = 1;
                                }
                                List list6 = AbstractC4635hB0.a;
                                if (z10) {
                                }
                                File file3 = AbstractC3806e6.a;
                                i4 = i3 + 1;
                                StringBuilder sbD3 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                                sbD3.append(i4);
                                sbD3.append(" gave_up skip=true");
                                AbstractC3806e6.c(sbD3.toString());
                                if (i3 > 0) {
                                    str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                                } else if (r3 != 0) {
                                    str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                                } else {
                                    str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                                }
                                jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                                if (!AbstractC8011tn2.o("not_found")) {
                                    jSONObjectR.put("_reason", "not_found");
                                }
                                return jSONObjectR;
                            }
                            accessibilityNodeInfo = accessibilityNodeInfo3;
                            z8 = z9;
                            i = i2;
                        } else {
                            str2 = str12;
                        }
                    } else {
                        accessibilityNodeInfo = accessibilityNodeInfo3;
                        z8 = z9;
                        i = i2;
                    }
                } else {
                    str2 = str12;
                }
                List list7 = AbstractC4635hB0.a;
                if (i == 0) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" (Pehle ", i, " ad reel aage badhani padi - ad ke ⋯ menu me Playback option nahi hota.)");
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 7;
                    if (bb1.f(mayaAccessibilityService, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR5.put("_reason", str2);
                    }
                    return jSONObjectR5;
                }
                str3 = str2;
                C5973mB0 c5973mB0 = new C5973mB0(bb1, mayaAccessibilityService, 0);
                c5437kB0.R = bb1;
                c5437kB0.S = mayaAccessibilityService;
                c5437kB0.T = strG;
                c5437kB0.V = z8;
                c5437kB0.c0 = 8;
                objB1 = mayaAccessibilityService.b0(4000L, 250L, c5973mB0, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                bb3 = bb1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z12 = z8;
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list8 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file4 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file5 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 1:
                z4 = c5437kB0.W;
                boolean z19 = c5437kB0.V;
                BB0 bb4 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                bb0 = bb4;
                objA = objB1;
                z3 = z19;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    bb0.getClass();
                    return u();
                }
                c8441vP1R = bb0.r(mayaAccessibilityService);
                if (AbstractC4635hB0.j(c8441vP1R) == 3) {
                    c5437kB0.R = bb0;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.V = z3;
                    c5437kB0.W = z4;
                    c5437kB0.c0 = 2;
                    objF = bb0.f(mayaAccessibilityService, c5437kB0);
                    if (objF == xu) {
                        return xu;
                    }
                    z5 = z3;
                    objB1 = objF;
                    if (!((Boolean) objB1).booleanValue()) {
                        bb0.getClass();
                        return w();
                    }
                    z3 = z5;
                    c8441vP1R2 = bb0.r(mayaAccessibilityService);
                } else {
                    c8441vP1R2 = c8441vP1R;
                }
                if (AbstractC4635hB0.g(AbstractC4635hB0.j(c8441vP1R2))) {
                    c5437kB0.R = bb0;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.V = z3;
                    c5437kB0.W = z4;
                    c5437kB0.c0 = 3;
                    objO = bb0.o(c5437kB0);
                    if (objO == xu) {
                        return xu;
                    }
                    z6 = z3;
                    objB1 = objO;
                    jSONObject = (JSONObject) objB1;
                    if (!jSONObject.optBoolean("success")) {
                        return jSONObject;
                    }
                    z3 = z6;
                    z7 = z4;
                    bb1 = bb0;
                    accessibilityNodeInfo = null;
                    z8 = z3;
                    i = 0;
                } else {
                    z7 = z4;
                    bb1 = bb0;
                    accessibilityNodeInfo = null;
                    z8 = z3;
                    i = 0;
                }
                if (accessibilityNodeInfo == null) {
                    List list9 = AbstractC4635hB0.a;
                    zF = AbstractC4635hB0.f(bb1.r(mayaAccessibilityService));
                    str = str11;
                    accessibilityNodeInfo4 = (AccessibilityNodeInfo) AbstractC6552oM.i0(B(mayaAccessibilityService, "clips_ufi_more_button_component"));
                    if (accessibilityNodeInfo4 == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR3.put("_reason", "not_found");
                        }
                        return jSONObjectR3;
                    }
                    YZ1.b();
                    if (!mayaAccessibilityService.h(accessibilityNodeInfo4)) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                        if (!AbstractC8011tn2.o(str12)) {
                            jSONObjectR2.put("_reason", str12);
                        }
                        return jSONObjectR2;
                    }
                    str2 = str12;
                    C2413Xf c2413Xf3 = new C2413Xf(mayaAccessibilityService, 1);
                    c5437kB0.R = bb1;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.T = null;
                    c5437kB0.V = z8;
                    c5437kB0.W = z7;
                    c5437kB0.Y = i;
                    c5437kB0.X = zF;
                    c5437kB0.c0 = 4;
                    objB0 = mayaAccessibilityService.b0(4000L, 250L, c2413Xf3, c5437kB0);
                    if (objB0 == xu) {
                        return xu;
                    }
                    boolean z110 = z8;
                    z10 = z7;
                    i2 = i;
                    objB1 = objB0;
                    z9 = z110;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                    if (accessibilityNodeInfo3 == null) {
                        c5437kB0.R = bb1;
                        c5437kB0.S = mayaAccessibilityService;
                        c5437kB0.T = accessibilityNodeInfo3;
                        c5437kB0.V = z9;
                        c5437kB0.W = z10;
                        c5437kB0.Y = i2;
                        c5437kB0.X = zF;
                        c5437kB0.c0 = 5;
                        objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                        if (objF2 == xu) {
                            return xu;
                        }
                        i3 = i2;
                        bb2 = bb1;
                        z11 = zF;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        objB1 = objF2;
                        boolean zBooleanValue3 = ((Boolean) objB1).booleanValue();
                        if (z11) {
                            List list10 = AbstractC4635hB0.a;
                            if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                                r3 = 1;
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 1;
                        }
                        List list11 = AbstractC4635hB0.a;
                        if (z10) {
                        }
                        File file6 = AbstractC3806e6.a;
                        i4 = i3 + 1;
                        StringBuilder sbD4 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                        sbD4.append(i4);
                        sbD4.append(" gave_up skip=true");
                        AbstractC3806e6.c(sbD4.toString());
                        if (i3 > 0) {
                            str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                        } else if (r3 != 0) {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                        } else {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                        return jSONObjectR;
                    }
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    z8 = z9;
                    i = i2;
                } else {
                    str2 = str12;
                }
                List list12 = AbstractC4635hB0.a;
                if (i == 0) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" (Pehle ", i, " ad reel aage badhani padi - ad ke ⋯ menu me Playback option nahi hota.)");
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 7;
                    if (bb1.f(mayaAccessibilityService, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR5.put("_reason", str2);
                    }
                    return jSONObjectR5;
                }
                str3 = str2;
                C5973mB0 c5973mB1 = new C5973mB0(bb1, mayaAccessibilityService, 0);
                c5437kB0.R = bb1;
                c5437kB0.S = mayaAccessibilityService;
                c5437kB0.T = strG;
                c5437kB0.V = z8;
                c5437kB0.c0 = 8;
                objB1 = mayaAccessibilityService.b0(4000L, 250L, c5973mB1, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                bb3 = bb1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z12 = z8;
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list13 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file7 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu2 = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu2, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file8 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 2:
                z4 = c5437kB0.W;
                z5 = c5437kB0.V;
                mayaAccessibilityService = (MayaAccessibilityService) c5437kB0.S;
                bb0 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                if (!((Boolean) objB1).booleanValue()) {
                    bb0.getClass();
                    return w();
                }
                z3 = z5;
                c8441vP1R2 = bb0.r(mayaAccessibilityService);
                if (AbstractC4635hB0.g(AbstractC4635hB0.j(c8441vP1R2))) {
                    c5437kB0.R = bb0;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.V = z3;
                    c5437kB0.W = z4;
                    c5437kB0.c0 = 3;
                    objO = bb0.o(c5437kB0);
                    if (objO == xu) {
                        return xu;
                    }
                    z6 = z3;
                    objB1 = objO;
                    jSONObject = (JSONObject) objB1;
                    if (!jSONObject.optBoolean("success")) {
                        return jSONObject;
                    }
                    z3 = z6;
                    z7 = z4;
                    bb1 = bb0;
                    accessibilityNodeInfo = null;
                    z8 = z3;
                    i = 0;
                } else {
                    z7 = z4;
                    bb1 = bb0;
                    accessibilityNodeInfo = null;
                    z8 = z3;
                    i = 0;
                }
                if (accessibilityNodeInfo == null) {
                    List list14 = AbstractC4635hB0.a;
                    zF = AbstractC4635hB0.f(bb1.r(mayaAccessibilityService));
                    str = str11;
                    accessibilityNodeInfo4 = (AccessibilityNodeInfo) AbstractC6552oM.i0(B(mayaAccessibilityService, "clips_ufi_more_button_component"));
                    if (accessibilityNodeInfo4 == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR3.put("_reason", "not_found");
                        }
                        return jSONObjectR3;
                    }
                    YZ1.b();
                    if (!mayaAccessibilityService.h(accessibilityNodeInfo4)) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                        if (!AbstractC8011tn2.o(str12)) {
                            jSONObjectR2.put("_reason", str12);
                        }
                        return jSONObjectR2;
                    }
                    str2 = str12;
                    C2413Xf c2413Xf4 = new C2413Xf(mayaAccessibilityService, 1);
                    c5437kB0.R = bb1;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.T = null;
                    c5437kB0.V = z8;
                    c5437kB0.W = z7;
                    c5437kB0.Y = i;
                    c5437kB0.X = zF;
                    c5437kB0.c0 = 4;
                    objB0 = mayaAccessibilityService.b0(4000L, 250L, c2413Xf4, c5437kB0);
                    if (objB0 == xu) {
                        return xu;
                    }
                    boolean z111 = z8;
                    z10 = z7;
                    i2 = i;
                    objB1 = objB0;
                    z9 = z111;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                    if (accessibilityNodeInfo3 == null) {
                        c5437kB0.R = bb1;
                        c5437kB0.S = mayaAccessibilityService;
                        c5437kB0.T = accessibilityNodeInfo3;
                        c5437kB0.V = z9;
                        c5437kB0.W = z10;
                        c5437kB0.Y = i2;
                        c5437kB0.X = zF;
                        c5437kB0.c0 = 5;
                        objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                        if (objF2 == xu) {
                            return xu;
                        }
                        i3 = i2;
                        bb2 = bb1;
                        z11 = zF;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        objB1 = objF2;
                        boolean zBooleanValue4 = ((Boolean) objB1).booleanValue();
                        if (z11) {
                            List list15 = AbstractC4635hB0.a;
                            if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                                r3 = 1;
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 1;
                        }
                        List list16 = AbstractC4635hB0.a;
                        if (z10) {
                        }
                        File file9 = AbstractC3806e6.a;
                        i4 = i3 + 1;
                        StringBuilder sbD5 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                        sbD5.append(i4);
                        sbD5.append(" gave_up skip=true");
                        AbstractC3806e6.c(sbD5.toString());
                        if (i3 > 0) {
                            str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                        } else if (r3 != 0) {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                        } else {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                        return jSONObjectR;
                    }
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    z8 = z9;
                    i = i2;
                } else {
                    str2 = str12;
                }
                List list17 = AbstractC4635hB0.a;
                if (i == 0) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" (Pehle ", i, " ad reel aage badhani padi - ad ke ⋯ menu me Playback option nahi hota.)");
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 7;
                    if (bb1.f(mayaAccessibilityService, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR5.put("_reason", str2);
                    }
                    return jSONObjectR5;
                }
                str3 = str2;
                C5973mB0 c5973mB2 = new C5973mB0(bb1, mayaAccessibilityService, 0);
                c5437kB0.R = bb1;
                c5437kB0.S = mayaAccessibilityService;
                c5437kB0.T = strG;
                c5437kB0.V = z8;
                c5437kB0.c0 = 8;
                objB1 = mayaAccessibilityService.b0(4000L, 250L, c5973mB2, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                bb3 = bb1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z12 = z8;
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list18 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file10 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu3 = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu3, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file11 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 3:
                z4 = c5437kB0.W;
                z6 = c5437kB0.V;
                mayaAccessibilityService = (MayaAccessibilityService) c5437kB0.S;
                bb0 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                jSONObject = (JSONObject) objB1;
                if (!jSONObject.optBoolean("success")) {
                    return jSONObject;
                }
                z3 = z6;
                z7 = z4;
                bb1 = bb0;
                accessibilityNodeInfo = null;
                z8 = z3;
                i = 0;
                if (accessibilityNodeInfo == null) {
                    List list19 = AbstractC4635hB0.a;
                    zF = AbstractC4635hB0.f(bb1.r(mayaAccessibilityService));
                    str = str11;
                    accessibilityNodeInfo4 = (AccessibilityNodeInfo) AbstractC6552oM.i0(B(mayaAccessibilityService, "clips_ufi_more_button_component"));
                    if (accessibilityNodeInfo4 == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR3.put("_reason", "not_found");
                        }
                        return jSONObjectR3;
                    }
                    YZ1.b();
                    if (!mayaAccessibilityService.h(accessibilityNodeInfo4)) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                        if (!AbstractC8011tn2.o(str12)) {
                            jSONObjectR2.put("_reason", str12);
                        }
                        return jSONObjectR2;
                    }
                    str2 = str12;
                    C2413Xf c2413Xf5 = new C2413Xf(mayaAccessibilityService, 1);
                    c5437kB0.R = bb1;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.T = null;
                    c5437kB0.V = z8;
                    c5437kB0.W = z7;
                    c5437kB0.Y = i;
                    c5437kB0.X = zF;
                    c5437kB0.c0 = 4;
                    objB0 = mayaAccessibilityService.b0(4000L, 250L, c2413Xf5, c5437kB0);
                    if (objB0 == xu) {
                        return xu;
                    }
                    boolean z112 = z8;
                    z10 = z7;
                    i2 = i;
                    objB1 = objB0;
                    z9 = z112;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                    if (accessibilityNodeInfo3 == null) {
                        c5437kB0.R = bb1;
                        c5437kB0.S = mayaAccessibilityService;
                        c5437kB0.T = accessibilityNodeInfo3;
                        c5437kB0.V = z9;
                        c5437kB0.W = z10;
                        c5437kB0.Y = i2;
                        c5437kB0.X = zF;
                        c5437kB0.c0 = 5;
                        objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                        if (objF2 == xu) {
                            return xu;
                        }
                        i3 = i2;
                        bb2 = bb1;
                        z11 = zF;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        objB1 = objF2;
                        boolean zBooleanValue5 = ((Boolean) objB1).booleanValue();
                        if (z11) {
                            List list110 = AbstractC4635hB0.a;
                            if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                                r3 = 1;
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 1;
                        }
                        List list111 = AbstractC4635hB0.a;
                        if (z10) {
                        }
                        File file12 = AbstractC3806e6.a;
                        i4 = i3 + 1;
                        StringBuilder sbD6 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                        sbD6.append(i4);
                        sbD6.append(" gave_up skip=true");
                        AbstractC3806e6.c(sbD6.toString());
                        if (i3 > 0) {
                            str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                        } else if (r3 != 0) {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                        } else {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                        return jSONObjectR;
                    }
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    z8 = z9;
                    i = i2;
                } else {
                    str2 = str12;
                }
                List list112 = AbstractC4635hB0.a;
                if (i == 0) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" (Pehle ", i, " ad reel aage badhani padi - ad ke ⋯ menu me Playback option nahi hota.)");
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 7;
                    if (bb1.f(mayaAccessibilityService, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR5.put("_reason", str2);
                    }
                    return jSONObjectR5;
                }
                str3 = str2;
                C5973mB0 c5973mB3 = new C5973mB0(bb1, mayaAccessibilityService, 0);
                c5437kB0.R = bb1;
                c5437kB0.S = mayaAccessibilityService;
                c5437kB0.T = strG;
                c5437kB0.V = z8;
                c5437kB0.c0 = 8;
                objB1 = mayaAccessibilityService.b0(4000L, 250L, c5973mB3, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                bb3 = bb1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z12 = z8;
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list113 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file13 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu4 = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu4, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file14 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 4:
                boolean z20 = c5437kB0.X;
                int i9 = c5437kB0.Y;
                boolean z21 = c5437kB0.W;
                boolean z22 = c5437kB0.V;
                MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c5437kB0.S;
                bb1 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                i2 = i9;
                str = " tries=";
                str2 = "error";
                zF = z20;
                z9 = z22;
                z10 = z21;
                mayaAccessibilityService = mayaAccessibilityService4;
                accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo3 == null) {
                    c5437kB0.R = bb1;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.T = accessibilityNodeInfo3;
                    c5437kB0.V = z9;
                    c5437kB0.W = z10;
                    c5437kB0.Y = i2;
                    c5437kB0.X = zF;
                    c5437kB0.c0 = 5;
                    objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                    if (objF2 == xu) {
                        return xu;
                    }
                    i3 = i2;
                    bb2 = bb1;
                    z11 = zF;
                    accessibilityNodeInfo2 = accessibilityNodeInfo3;
                    objB1 = objF2;
                    boolean zBooleanValue6 = ((Boolean) objB1).booleanValue();
                    if (z11) {
                        List list114 = AbstractC4635hB0.a;
                        if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                            r3 = 1;
                        } else {
                            r3 = 0;
                        }
                    } else {
                        r3 = 1;
                    }
                    List list115 = AbstractC4635hB0.a;
                    if (z10) {
                    }
                    File file15 = AbstractC3806e6.a;
                    i4 = i3 + 1;
                    StringBuilder sbD7 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                    sbD7.append(i4);
                    sbD7.append(" gave_up skip=true");
                    AbstractC3806e6.c(sbD7.toString());
                    if (i3 > 0) {
                        str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                    } else if (r3 != 0) {
                        str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                    } else {
                        str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put("_reason", "not_found");
                    }
                    return jSONObjectR;
                }
                accessibilityNodeInfo = accessibilityNodeInfo3;
                z8 = z9;
                i = i2;
                List list116 = AbstractC4635hB0.a;
                if (i == 0) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" (Pehle ", i, " ad reel aage badhani padi - ad ke ⋯ menu me Playback option nahi hota.)");
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 7;
                    if (bb1.f(mayaAccessibilityService, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR5.put("_reason", str2);
                    }
                    return jSONObjectR5;
                }
                str3 = str2;
                C5973mB0 c5973mB4 = new C5973mB0(bb1, mayaAccessibilityService, 0);
                c5437kB0.R = bb1;
                c5437kB0.S = mayaAccessibilityService;
                c5437kB0.T = strG;
                c5437kB0.V = z8;
                c5437kB0.c0 = 8;
                objB1 = mayaAccessibilityService.b0(4000L, 250L, c5973mB4, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                bb3 = bb1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z12 = z8;
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list117 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file16 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu5 = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu5, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file17 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 5:
                boolean z23 = c5437kB0.X;
                int i10 = c5437kB0.Y;
                boolean z24 = c5437kB0.W;
                boolean z25 = c5437kB0.V;
                AccessibilityNodeInfo accessibilityNodeInfo7 = (AccessibilityNodeInfo) c5437kB0.T;
                MayaAccessibilityService mayaAccessibilityService5 = (MayaAccessibilityService) c5437kB0.S;
                BB0 bb5 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                bb2 = bb5;
                str = " tries=";
                str2 = "error";
                z11 = z23;
                i3 = i10;
                z9 = z25;
                accessibilityNodeInfo2 = accessibilityNodeInfo7;
                z10 = z24;
                mayaAccessibilityService = mayaAccessibilityService5;
                boolean zBooleanValue7 = ((Boolean) objB1).booleanValue();
                if (z11) {
                    List list118 = AbstractC4635hB0.a;
                    if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                        r3 = 1;
                    } else {
                        r3 = 0;
                    }
                } else {
                    r3 = 1;
                }
                List list119 = AbstractC4635hB0.a;
                if (z10) {
                }
                File file18 = AbstractC3806e6.a;
                i4 = i3 + 1;
                StringBuilder sbD8 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                sbD8.append(i4);
                sbD8.append(" gave_up skip=true");
                AbstractC3806e6.c(sbD8.toString());
                if (i3 > 0) {
                    str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                } else if (r3 != 0) {
                    str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                } else {
                    str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            case 6:
                int i11 = c5437kB0.Z;
                i5 = c5437kB0.Y;
                boolean z26 = c5437kB0.W;
                boolean z27 = c5437kB0.V;
                AccessibilityNodeInfo accessibilityNodeInfo8 = (AccessibilityNodeInfo) c5437kB0.T;
                mayaAccessibilityService3 = (MayaAccessibilityService) c5437kB0.S;
                bb1 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                z13 = z26;
                str = " tries=";
                str2 = "error";
                z9 = z27;
                accessibilityNodeInfo = accessibilityNodeInfo8;
                r7 = i11;
                zOptBoolean = ((JSONObject) objB1).optBoolean("success");
                File file19 = AbstractC3806e6.a;
                if (r7 != 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                i6 = i5 + 1;
                str5 = str;
                StringBuilder sbD9 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str5, z14, z13);
                sbD9.append(i6);
                z15 = z13;
                sbD9.append(" -> next moved=");
                sbD9.append(zOptBoolean);
                AbstractC3806e6.c(sbD9.toString());
                if (!zOptBoolean) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Is reel ke ⋯ menu me Playback option nahi mila (ye ad reel hai), aur agli reel pe bhi nahi ja payi. Agli reel pe dobara bolo.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR4.put("_reason", "not_found");
                    }
                    return jSONObjectR4;
                }
                i = i6;
                z8 = z9;
                str11 = str5;
                mayaAccessibilityService = mayaAccessibilityService3;
                z7 = z15;
                str12 = str2;
                if (accessibilityNodeInfo == null) {
                    List list120 = AbstractC4635hB0.a;
                    zF = AbstractC4635hB0.f(bb1.r(mayaAccessibilityService));
                    str = str11;
                    accessibilityNodeInfo4 = (AccessibilityNodeInfo) AbstractC6552oM.i0(B(mayaAccessibilityService, "clips_ufi_more_button_component"));
                    if (accessibilityNodeInfo4 == null) {
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ (More) button nahi mila, isliye Auto scroll nahi chhed payi.", false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR3.put("_reason", "not_found");
                        }
                        return jSONObjectR3;
                    }
                    YZ1.b();
                    if (!mayaAccessibilityService.h(accessibilityNodeInfo4)) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Reel ka ⋯ menu khul nahi paya.", false);
                        if (!AbstractC8011tn2.o(str12)) {
                            jSONObjectR2.put("_reason", str12);
                        }
                        return jSONObjectR2;
                    }
                    str2 = str12;
                    C2413Xf c2413Xf6 = new C2413Xf(mayaAccessibilityService, 1);
                    c5437kB0.R = bb1;
                    c5437kB0.S = mayaAccessibilityService;
                    c5437kB0.T = null;
                    c5437kB0.V = z8;
                    c5437kB0.W = z7;
                    c5437kB0.Y = i;
                    c5437kB0.X = zF;
                    c5437kB0.c0 = 4;
                    objB0 = mayaAccessibilityService.b0(4000L, 250L, c2413Xf6, c5437kB0);
                    if (objB0 == xu) {
                        return xu;
                    }
                    boolean z113 = z8;
                    z10 = z7;
                    i2 = i;
                    objB1 = objB0;
                    z9 = z113;
                    accessibilityNodeInfo3 = (AccessibilityNodeInfo) objB1;
                    if (accessibilityNodeInfo3 == null) {
                        c5437kB0.R = bb1;
                        c5437kB0.S = mayaAccessibilityService;
                        c5437kB0.T = accessibilityNodeInfo3;
                        c5437kB0.V = z9;
                        c5437kB0.W = z10;
                        c5437kB0.Y = i2;
                        c5437kB0.X = zF;
                        c5437kB0.c0 = 5;
                        objF2 = bb1.f(mayaAccessibilityService, c5437kB0);
                        if (objF2 == xu) {
                            return xu;
                        }
                        i3 = i2;
                        bb2 = bb1;
                        z11 = zF;
                        accessibilityNodeInfo2 = accessibilityNodeInfo3;
                        objB1 = objF2;
                        boolean zBooleanValue8 = ((Boolean) objB1).booleanValue();
                        if (z11) {
                            List list1110 = AbstractC4635hB0.a;
                            if (AbstractC4635hB0.f(bb2.r(mayaAccessibilityService))) {
                                r3 = 1;
                            } else {
                                r3 = 0;
                            }
                        } else {
                            r3 = 1;
                        }
                        List list1111 = AbstractC4635hB0.a;
                        if (z10) {
                        }
                        File file110 = AbstractC3806e6.a;
                        i4 = i3 + 1;
                        StringBuilder sbD10 = AbstractC2868ab2.d("REELS auto scroll no_playback ad=", " asked=", str, r3, z10);
                        sbD10.append(i4);
                        sbD10.append(" gave_up skip=true");
                        AbstractC3806e6.c(sbD10.toString());
                        if (i3 > 0) {
                            str4 = i4 + " reels ke ⋯ menu me Playback option nahi mila (pehli " + i3 + " ad reels thi), isliye Auto scroll nahi chhed payi. Thodi der baad dobara bolo.";
                        } else if (r3 != 0) {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — ye ad reel hai, ad pe ye option nahi hota. Agli reel pe dobara bolo.";
                        } else {
                            str4 = "Is reel ke ⋯ menu me Playback option nahi mila — shayad is Instagram version me ye option yahan nahi hai. Kuch nahi badla.";
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", str4, false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                        return jSONObjectR;
                    }
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    z8 = z9;
                    i = i2;
                } else {
                    str2 = str12;
                }
                List list1112 = AbstractC4635hB0.a;
                if (i == 0) {
                    strG = "";
                } else {
                    strG = AbstractC1329Mu.g(" (Pehle ", i, " ad reel aage badhani padi - ad ke ⋯ menu me Playback option nahi hota.)");
                }
                if (!mayaAccessibilityService.h(accessibilityNodeInfo)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 7;
                    if (bb1.f(mayaAccessibilityService, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str2)) {
                        jSONObjectR5.put("_reason", str2);
                    }
                    return jSONObjectR5;
                }
                str3 = str2;
                C5973mB0 c5973mB5 = new C5973mB0(bb1, mayaAccessibilityService, 0);
                c5437kB0.R = bb1;
                c5437kB0.S = mayaAccessibilityService;
                c5437kB0.T = strG;
                c5437kB0.V = z8;
                c5437kB0.c0 = 8;
                objB1 = mayaAccessibilityService.b0(4000L, 250L, c5973mB5, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                bb3 = bb1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                z12 = z8;
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list1113 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file111 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu6 = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu6, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file112 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 7:
                Gg3.i(objB1);
                str2 = "error";
                jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Playback option dab nahi paya.", false);
                if (!AbstractC8011tn2.o(str2)) {
                    jSONObjectR5.put("_reason", str2);
                }
                return jSONObjectR5;
            case 8:
                boolean z28 = c5437kB0.V;
                String str13 = (String) c5437kB0.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) c5437kB0.S;
                bb3 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                z12 = z28;
                strG = str13;
                str3 = "error";
                accessibilityNodeInfo5 = (AccessibilityNodeInfo) objB1;
                if (accessibilityNodeInfo5 == null) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 9;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR6.put("_reason", "not_found");
                    }
                    return jSONObjectR6;
                }
                if (z12) {
                    str6 = "ON";
                } else {
                    str6 = "OFF";
                }
                List list1114 = AbstractC4635hB0.a;
                zIsCheckable = accessibilityNodeInfo5.isCheckable();
                boolValueOf = Boolean.valueOf(accessibilityNodeInfo5.isChecked());
                if (!zIsCheckable) {
                    i7 = 3;
                } else if (boolValueOf.equals(Boolean.valueOf(z12))) {
                    i7 = 2;
                } else {
                    i7 = 1;
                }
                iC = AbstractC0094Ax.C(i7);
                if (iC == 1) {
                    c5437kB0.R = strG;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.V = z12;
                    c5437kB0.c0 = 11;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    str7 = strG;
                    if (z12) {
                        str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                    } else {
                        str8 = "Auto scroll pehle se OFF hai.";
                    }
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR8.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR8;
                }
                if (iC == 2) {
                    File file113 = AbstractC3806e6.a;
                    AbstractC6079mb1.k("REELS auto scroll switch unreadable: checkable=", accessibilityNodeInfo5.isCheckable());
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 10;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR7.put("_reason", str3);
                    }
                    return jSONObjectR7;
                }
                if (!mayaAccessibilityService2.h(accessibilityNodeInfo5)) {
                    c5437kB0.R = null;
                    c5437kB0.S = null;
                    c5437kB0.T = null;
                    c5437kB0.c0 = 12;
                    if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                        return xu;
                    }
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                    if (!AbstractC8011tn2.o(str3)) {
                        jSONObjectR9.put("_reason", str3);
                    }
                    return jSONObjectR9;
                }
                EU eu7 = new EU(bb3, mayaAccessibilityService2, z12, 3);
                c5437kB0.R = bb3;
                c5437kB0.S = mayaAccessibilityService2;
                c5437kB0.T = strG;
                c5437kB0.U = str6;
                c5437kB0.V = z12;
                c5437kB0.c0 = 13;
                objB1 = mayaAccessibilityService2.b0(2500L, 250L, eu7, c5437kB0);
                if (objB1 == xu) {
                    return xu;
                }
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file114 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case 9:
                Gg3.i(objB1);
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Playback me Auto scroll option nahi mila — shayad is Instagram version me nahi hai. Kuch nahi badla.", false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR6.put("_reason", "not_found");
                }
                return jSONObjectR6;
            case 10:
                Gg3.i(objB1);
                str3 = "error";
                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch padh nahi paayi, isliye nahi dabaya.", false);
                if (!AbstractC8011tn2.o(str3)) {
                    jSONObjectR7.put("_reason", str3);
                }
                return jSONObjectR7;
            case 11:
                z12 = c5437kB0.V;
                str7 = (String) c5437kB0.R;
                Gg3.i(objB1);
                if (z12) {
                    str8 = "Auto scroll pehle se ON hai — reel khatam hote hi Instagram khud agli laga dega.";
                } else {
                    str8 = "Auto scroll pehle se OFF hai.";
                }
                jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str8, str7), true);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR8.put("_reason", "nothing_to_do");
                }
                return jSONObjectR8;
            case 12:
                Gg3.i(objB1);
                str3 = "error";
                jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Auto scroll ka switch dab nahi paya.", false);
                if (!AbstractC8011tn2.o(str3)) {
                    jSONObjectR9.put("_reason", str3);
                }
                return jSONObjectR9;
            case TYPE_UINT32_VALUE:
                z12 = c5437kB0.V;
                str6 = c5437kB0.U;
                String str14 = (String) c5437kB0.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) c5437kB0.S;
                bb3 = (BB0) c5437kB0.R;
                Gg3.i(objB1);
                strG = str14;
                str3 = "error";
                if (objB1 != null) {
                    r1 = 1;
                } else {
                    r1 = 0;
                }
                File file115 = AbstractC3806e6.a;
                AbstractC3806e6.c("REELS auto scroll -> " + str6 + " confirmed=" + r1);
                c5437kB0.R = strG;
                c5437kB0.S = str6;
                c5437kB0.T = null;
                c5437kB0.U = null;
                c5437kB0.V = z12;
                c5437kB0.Y = r1;
                c5437kB0.c0 = 14;
                if (bb3.f(mayaAccessibilityService2, c5437kB0) == xu) {
                    return xu;
                }
                str9 = strG;
                z16 = z12;
                r4 = r1;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            case TYPE_ENUM_VALUE:
                int i12 = c5437kB0.Y;
                z16 = c5437kB0.V;
                str6 = (String) c5437kB0.S;
                str9 = (String) c5437kB0.R;
                Gg3.i(objB1);
                str3 = "error";
                r4 = i12;
                if (r4 != 0) {
                    if (z16) {
                        str10 = "Auto scroll ON kar diya — ab har reel khatam hote hi Instagram khud agli reel laga dega. Band karna ho to bolo.";
                    } else {
                        str10 = "Auto scroll OFF kar diya — ab reel apne aap nahi badlegi.";
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str10, str9), true);
                }
                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Auto scroll ka switch dabaya par ", str6, " hua ya nahi, confirm nahi ho paya. Dobara mat dabana — ulta ho jayega. User se kaho reel ke ⋯ → Playback me dekh le."), false);
                if (AbstractC8011tn2.o(str3)) {
                    return jSONObjectR10;
                }
                jSONObjectR10.put("_reason", str3);
                return jSONObjectR10;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, C8441vP1 c8441vP1, InterfaceC4174fU interfaceC4174fU) {
        C6241nB0 c6241nB0;
        long jCurrentTimeMillis;
        BB0 bb0;
        boolean z;
        if (interfaceC4174fU instanceof C6241nB0) {
            c6241nB0 = (C6241nB0) interfaceC4174fU;
            int i = c6241nB0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6241nB0.X = i - Integer.MIN_VALUE;
            } else {
                c6241nB0 = new C6241nB0(this, interfaceC4174fU);
            }
        } else {
            c6241nB0 = new C6241nB0(this, interfaceC4174fU);
        }
        Object obj = c6241nB0.V;
        XU xu = XU.O;
        int i2 = c6241nB0.X;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + 3000;
            bb0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j = c6241nB0.U;
            C8441vP1 c8441vP2 = c6241nB0.T;
            MayaAccessibilityService mayaAccessibilityService2 = c6241nB0.S;
            BB0 bb1 = c6241nB0.R;
            Gg3.i(obj);
            bb0 = bb1;
            c8441vP1 = c8441vP2;
            mayaAccessibilityService = mayaAccessibilityService2;
            jCurrentTimeMillis = j;
        }
        do {
            C8441vP1 c8441vP1R = bb0.r(mayaAccessibilityService);
            if (c8441vP1R.i <= 1) {
                List list = AbstractC4635hB0.a;
                String str = c8441vP1.e;
                String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
                if (string == null) {
                    string = "";
                }
                String str2 = c8441vP1R.e;
                String string2 = str2 != null ? AbstractC5868ln2.s0(str2).toString() : null;
                String str3 = string2 != null ? string2 : "";
                if (string.length() == 0 || str3.length() == 0 || (string.equals(str3) && !AbstractC4635hB0.c(c8441vP1.f, c8441vP1R.f) && !AbstractC4635hB0.c(c8441vP1.g, c8441vP1R.g) && !AbstractC4635hB0.c(c8441vP1.h, c8441vP1R.h))) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            if (z && AbstractC4635hB0.d(c8441vP1R)) {
                return c8441vP1R;
            }
            if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                if (z) {
                    return c8441vP1R;
                }
                return null;
            }
            c6241nB0.R = bb0;
            c6241nB0.S = mayaAccessibilityService;
            c6241nB0.T = c8441vP1;
            c6241nB0.U = jCurrentTimeMillis;
            c6241nB0.X = 1;
        } while (R03.b(250L, c6241nB0) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0066 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0067 -> B:20:0x006a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(com.getmaya.android.automation.MayaAccessibilityService r14, defpackage.InterfaceC4174fU r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.C6509oB0
            if (r0 == 0) goto L13
            r0 = r15
            oB0 r0 = (defpackage.C6509oB0) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            oB0 r0 = new oB0
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            int r14 = r0.U
            int r2 = r0.T
            com.getmaya.android.automation.MayaAccessibilityService r4 = r0.S
            BB0 r5 = r0.R
            defpackage.Gg3.i(r15)
            r11 = r5
            goto L6a
        L30:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L38:
            defpackage.Gg3.i(r15)
            r15 = 3
            r2 = 0
            r11 = r13
            r12 = r15
            r15 = r14
            r14 = r2
            r2 = r12
        L42:
            if (r14 >= r2) goto L7e
            defpackage.YZ1.b()
            r15.performGlobalAction(r3)
            mB0 r9 = new mB0
            r4 = 2
            r9.<init>(r11, r15, r4)
            r0.R = r11
            r0.S = r15
            r0.T = r2
            r0.U = r14
            r0.X = r3
            r5 = 1500(0x5dc, double:7.41E-321)
            r7 = 250(0xfa, double:1.235E-321)
            r4 = r15
            r10 = r0
            java.lang.Object r4 = r4.b0(r5, r7, r9, r10)
            if (r4 != r1) goto L67
            return r1
        L67:
            r12 = r4
            r4 = r15
            r15 = r12
        L6a:
            vP1 r15 = (defpackage.C8441vP1) r15
            if (r15 == 0) goto L7b
            int r14 = defpackage.AbstractC4635hB0.j(r15)
            boolean r14 = defpackage.AbstractC4635hB0.g(r14)
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            return r14
        L7b:
            int r14 = r14 + r3
            r15 = r4
            goto L42
        L7e:
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BB0.f(com.getmaya.android.automation.MayaAccessibilityService, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, InterfaceC4174fU interfaceC4174fU) {
        C6777pB0 c6777pB0;
        C0772Hk1 c0772Hk1;
        BB0 bb0;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof C6777pB0) {
            c6777pB0 = (C6777pB0) interfaceC4174fU;
            int i = c6777pB0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6777pB0.W = i - Integer.MIN_VALUE;
            } else {
                c6777pB0 = new C6777pB0(this, interfaceC4174fU);
            }
        } else {
            c6777pB0 = new C6777pB0(this, interfaceC4174fU);
        }
        Object obj = c6777pB0.U;
        XU xu = XU.O;
        int i2 = c6777pB0.W;
        AtomicInteger atomicInteger = b;
        try {
            try {
                if (i2 == 0) {
                    Gg3.i(obj);
                    atomicInteger.incrementAndGet();
                    c0772Hk1 = c;
                    c6777pB0.R = this;
                    c6777pB0.S = str;
                    c6777pB0.T = c0772Hk1;
                    c6777pB0.W = 1;
                    if (c0772Hk1.d(c6777pB0, null) == xu) {
                        return xu;
                    }
                    bb0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0460Ek1 = (InterfaceC0460Ek1) c6777pB0.R;
                        try {
                            Gg3.i(obj);
                            JSONObject jSONObject = (JSONObject) obj;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            atomicInteger.decrementAndGet();
                            return jSONObject;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            throw th;
                        }
                    }
                    C0772Hk1 c0772Hk2 = c6777pB0.T;
                    String str2 = c6777pB0.S;
                    bb0 = (BB0) c6777pB0.R;
                    Gg3.i(obj);
                    c0772Hk1 = c0772Hk2;
                    str = str2;
                }
                c6777pB0.R = c0772Hk1;
                c6777pB0.S = null;
                c6777pB0.T = null;
                c6777pB0.W = 2;
                Object objH = bb0.h(str, c6777pB0);
                if (objH == xu) {
                    return xu;
                }
                C0772Hk1 c0772Hk3 = c0772Hk1;
                obj = objH;
                interfaceC0460Ek1 = c0772Hk3;
                JSONObject jSONObject2 = (JSONObject) obj;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                atomicInteger.decrementAndGet();
                return jSONObject2;
            } catch (Throwable th3) {
                C0772Hk1 c0772Hk4 = c0772Hk1;
                th = th3;
                interfaceC0460Ek1 = c0772Hk4;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                throw th;
            }
        } catch (Throwable th4) {
            atomicInteger.decrementAndGet();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:161:0x0407 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x0419  */
    /* JADX WARN: Code duplicated, block: B:167:0x0424  */
    /* JADX WARN: Code duplicated, block: B:170:0x0431  */
    /* JADX WARN: Code duplicated, block: B:171:0x0436  */
    /* JADX WARN: Code duplicated, block: B:173:0x0446  */
    /* JADX WARN: Code duplicated, block: B:176:0x0450  */
    /* JADX WARN: Code duplicated, block: B:179:0x0455  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:160:0x0405 -> B:162:0x0408). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.lang.String r27, defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 1298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BB0.h(java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(MayaAccessibilityService mayaAccessibilityService, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C7312rB0 c7312rB0;
        if (interfaceC4174fU instanceof C7312rB0) {
            c7312rB0 = (C7312rB0) interfaceC4174fU;
            int i = c7312rB0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7312rB0.U = i - Integer.MIN_VALUE;
            } else {
                c7312rB0 = new C7312rB0(this, interfaceC4174fU);
            }
        } else {
            c7312rB0 = new C7312rB0(this, interfaceC4174fU);
        }
        Object obj = c7312rB0.S;
        Object obj2 = XU.O;
        int i2 = c7312rB0.U;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            JSONObject jSONObject2 = c7312rB0.R;
            Gg3.i(obj);
            return jSONObject2;
        }
        Gg3.i(obj);
        List list = AbstractC4635hB0.a;
        if (AbstractC4635hB0.j(r(mayaAccessibilityService)) != 3) {
            return jSONObject;
        }
        c7312rB0.R = jSONObject;
        c7312rB0.U = 1;
        return f(mayaAccessibilityService, c7312rB0) == obj2 ? obj2 : jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(boolean z, InterfaceC4174fU interfaceC4174fU) {
        C7580sB0 c7580sB0;
        C0772Hk1 c0772Hk1;
        BB0 bb0;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof C7580sB0) {
            c7580sB0 = (C7580sB0) interfaceC4174fU;
            int i = c7580sB0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7580sB0.W = i - Integer.MIN_VALUE;
            } else {
                c7580sB0 = new C7580sB0(this, interfaceC4174fU);
            }
        } else {
            c7580sB0 = new C7580sB0(this, interfaceC4174fU);
        }
        Object obj = c7580sB0.U;
        XU xu = XU.O;
        int i2 = c7580sB0.W;
        AtomicInteger atomicInteger = b;
        try {
            try {
                if (i2 == 0) {
                    Gg3.i(obj);
                    atomicInteger.incrementAndGet();
                    c0772Hk1 = c;
                    c7580sB0.R = this;
                    c7580sB0.S = c0772Hk1;
                    c7580sB0.T = z;
                    c7580sB0.W = 1;
                    if (c0772Hk1.d(c7580sB0, null) == xu) {
                        return xu;
                    }
                    bb0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0460Ek1 = (InterfaceC0460Ek1) c7580sB0.R;
                        try {
                            Gg3.i(obj);
                            JSONObject jSONObject = (JSONObject) obj;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            atomicInteger.decrementAndGet();
                            return jSONObject;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            throw th;
                        }
                    }
                    z = c7580sB0.T;
                    C0772Hk1 c0772Hk2 = c7580sB0.S;
                    bb0 = (BB0) c7580sB0.R;
                    Gg3.i(obj);
                    c0772Hk1 = c0772Hk2;
                }
                c7580sB0.R = c0772Hk1;
                c7580sB0.S = null;
                c7580sB0.W = 2;
                Object objK = bb0.k(z, c7580sB0);
                if (objK == xu) {
                    return xu;
                }
                C0772Hk1 c0772Hk3 = c0772Hk1;
                obj = objK;
                interfaceC0460Ek1 = c0772Hk3;
                JSONObject jSONObject2 = (JSONObject) obj;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                atomicInteger.decrementAndGet();
                return jSONObject2;
            } catch (Throwable th3) {
                C0772Hk1 c0772Hk4 = c0772Hk1;
                th = th3;
                interfaceC0460Ek1 = c0772Hk4;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                throw th;
            }
        } catch (Throwable th4) {
            atomicInteger.decrementAndGet();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:117:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:119:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:123:0x0207  */
    /* JADX WARN: Code duplicated, block: B:125:0x020a  */
    /* JADX WARN: Code duplicated, block: B:127:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x020f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0212  */
    /* JADX WARN: Code duplicated, block: B:133:0x0228  */
    /* JADX WARN: Code duplicated, block: B:134:0x022c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0232  */
    /* JADX WARN: Code duplicated, block: B:139:0x0240  */
    /* JADX WARN: Code duplicated, block: B:140:0x0244  */
    /* JADX WARN: Code duplicated, block: B:142:0x0248  */
    /* JADX WARN: Code duplicated, block: B:144:0x0250  */
    /* JADX WARN: Code duplicated, block: B:147:0x0258  */
    /* JADX WARN: Code duplicated, block: B:150:0x0266  */
    /* JADX WARN: Code duplicated, block: B:152:0x026a  */
    /* JADX WARN: Code duplicated, block: B:154:0x026e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0276  */
    /* JADX WARN: Code duplicated, block: B:160:0x028a  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:56:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0117  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0121  */
    /* JADX WARN: Code duplicated, block: B:62:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x012f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0141  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:80:0x016a  */
    /* JADX WARN: Code duplicated, block: B:82:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0187  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:91:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:88:0x01a1 -> B:89:0x01a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(boolean r20, defpackage.InterfaceC4174fU r21) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BB0.k(boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(InterfaceC4174fU interfaceC4174fU) {
        C8384vB0 c8384vB0;
        C0772Hk1 c0772Hk1;
        BB0 bb0;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        Throwable th;
        if (interfaceC4174fU instanceof C8384vB0) {
            c8384vB0 = (C8384vB0) interfaceC4174fU;
            int i = c8384vB0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8384vB0.V = i - Integer.MIN_VALUE;
            } else {
                c8384vB0 = new C8384vB0(this, interfaceC4174fU);
            }
        } else {
            c8384vB0 = new C8384vB0(this, interfaceC4174fU);
        }
        Object obj = c8384vB0.T;
        XU xu = XU.O;
        int i2 = c8384vB0.V;
        AtomicInteger atomicInteger = b;
        try {
            try {
                if (i2 == 0) {
                    Gg3.i(obj);
                    atomicInteger.incrementAndGet();
                    c0772Hk1 = c;
                    c8384vB0.R = this;
                    c8384vB0.S = c0772Hk1;
                    c8384vB0.V = 1;
                    if (c0772Hk1.d(c8384vB0, null) == xu) {
                        return xu;
                    }
                    bb0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0460Ek1 = (InterfaceC0460Ek1) c8384vB0.R;
                        try {
                            Gg3.i(obj);
                            JSONObject jSONObject = (JSONObject) obj;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            atomicInteger.decrementAndGet();
                            return jSONObject;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            throw th;
                        }
                    }
                    C0772Hk1 c0772Hk2 = c8384vB0.S;
                    bb0 = (BB0) c8384vB0.R;
                    Gg3.i(obj);
                    c0772Hk1 = c0772Hk2;
                }
                c8384vB0.R = c0772Hk1;
                c8384vB0.S = null;
                c8384vB0.V = 2;
                Object objO = bb0.o(c8384vB0);
                if (objO == xu) {
                    return xu;
                }
                interfaceC0460Ek1 = c0772Hk1;
                obj = objO;
                JSONObject jSONObject2 = (JSONObject) obj;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                atomicInteger.decrementAndGet();
                return jSONObject2;
            } catch (Throwable th3) {
                interfaceC0460Ek1 = c0772Hk1;
                th = th3;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                throw th;
            }
        } catch (Throwable th4) {
            atomicInteger.decrementAndGet();
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:54:0x013e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0145  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x01db  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x0207  */
    /* JADX WARN: Code duplicated, block: B:89:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x021a  */
    /* JADX WARN: Code duplicated, block: B:94:0x021e  */
    /* JADX WARN: Code duplicated, block: B:98:0x022c  */
    public final Object o(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8652wB0 c8652wB0;
        BB0 bb0;
        BB0 bb1;
        MayaAccessibilityService mayaAccessibilityService;
        MayaAccessibilityService mayaAccessibilityService2;
        BB0 bb2;
        Context context;
        String str;
        BB0 bb3;
        MayaAccessibilityService mayaAccessibilityService3;
        BB0 bb4;
        MayaAccessibilityService mayaAccessibilityService4;
        BB0 bb5;
        C8441vP1 c8441vP1;
        MayaAccessibilityService mayaAccessibilityService5;
        BB0 bb6;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object objB0;
        MayaAccessibilityService mayaAccessibilityService6;
        String str2;
        JSONObject jSONObjectR;
        C8441vP1 c8441vP2;
        if (interfaceC4174fU instanceof C8652wB0) {
            c8652wB0 = (C8652wB0) interfaceC4174fU;
            int i = c8652wB0.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8652wB0.V = i - Integer.MIN_VALUE;
            } else {
                c8652wB0 = new C8652wB0(this, interfaceC4174fU);
            }
        } else {
            c8652wB0 = new C8652wB0(this, interfaceC4174fU);
        }
        Object objA = c8652wB0.T;
        XU xu = XU.O;
        int i2 = c8652wB0.V;
        String str3 = "message";
        String str4 = "com.instagram.android";
        if (i2 != 0) {
            if (i2 == 1) {
                bb0 = c8652wB0.R;
                Gg3.i(objA);
            } else if (i2 == 2) {
                mayaAccessibilityService = c8652wB0.S;
                bb1 = c8652wB0.R;
                Gg3.i(objA);
                if (((Boolean) objA).booleanValue()) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Comments band kar diye — Reels chal rahi hain", q(bb1.r(mayaAccessibilityService)), "."), true);
                }
                mayaAccessibilityService2 = mayaAccessibilityService;
                bb2 = bb1;
                YZ1.b();
                bb2.getClass();
                context = bb2.a;
                try {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://reels_home")).setPackage("com.instagram.android").addFlags(268435456));
                    c8652wB0.R = bb2;
                    c8652wB0.S = mayaAccessibilityService2;
                    c8652wB0.V = 3;
                    bb4 = bb2;
                    objA = mayaAccessibilityService2.b0(15000L, 250L, new C5973mB0(bb2, mayaAccessibilityService2, 1), c8652wB0);
                    if (objA == xu) {
                        return xu;
                    }
                    mayaAccessibilityService4 = mayaAccessibilityService2;
                    bb5 = bb4;
                    c8441vP1 = (C8441vP1) objA;
                    if (c8441vP1 != null) {
                        bb5.getClass();
                        return p(c8441vP1);
                    }
                    AbstractC3806e6.c("REELS deep link did not reach the Reels tab in 15000ms");
                    mayaAccessibilityService5 = mayaAccessibilityService4;
                    bb6 = bb5;
                    str = "success";
                    if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                        bb6.getClass();
                        accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(B(mayaAccessibilityService5, "clips_tab"));
                    } else {
                        accessibilityNodeInfo = null;
                    }
                    if (accessibilityNodeInfo != null) {
                        c8652wB0.R = bb6;
                        c8652wB0.S = mayaAccessibilityService5;
                        c8652wB0.V = 5;
                        bb6.getClass();
                        objB0 = mayaAccessibilityService5.b0(5000L, 250L, new C5973mB0(bb6, mayaAccessibilityService5, 1), c8652wB0);
                        if (objB0 == xu) {
                            return xu;
                        }
                        mayaAccessibilityService6 = mayaAccessibilityService5;
                        objA = objB0;
                    }
                    if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                        str2 = "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de.";
                    } else {
                        str2 = "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.";
                    }
                    jSONObjectR = AbstractC0094Ax.r(str, str3, str2, false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                } catch (Exception e) {
                    str4 = "com.instagram.android";
                    BB0 bb7 = bb2;
                    str3 = "message";
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("REELS deep link failed: " + e.getMessage());
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str4);
                    if (launchIntentForPackage == null) {
                        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", str3, "Instagram khul nahi paya.", false);
                        if (!AbstractC8011tn2.o("error")) {
                            jSONObjectR2.put("_reason", "error");
                        }
                        return jSONObjectR2;
                    }
                    context.startActivity(launchIntentForPackage.addFlags(268435456));
                    C5973mB0 c5973mB0 = new C5973mB0(bb7, mayaAccessibilityService2, 5);
                    c8652wB0.R = bb7;
                    c8652wB0.S = mayaAccessibilityService2;
                    c8652wB0.V = 4;
                    MayaAccessibilityService mayaAccessibilityService7 = mayaAccessibilityService2;
                    MayaAccessibilityService mayaAccessibilityService8 = mayaAccessibilityService2;
                    str = "success";
                    if (mayaAccessibilityService7.b0(15000L, 250L, c5973mB0, c8652wB0) == xu) {
                        return xu;
                    }
                    bb3 = bb7;
                    mayaAccessibilityService3 = mayaAccessibilityService8;
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    bb6 = bb3;
                }
            } else {
                if (i2 == 3) {
                    mayaAccessibilityService4 = c8652wB0.S;
                    bb5 = c8652wB0.R;
                    Gg3.i(objA);
                    c8441vP1 = (C8441vP1) objA;
                    if (c8441vP1 != null) {
                        bb5.getClass();
                        return p(c8441vP1);
                    }
                    AbstractC3806e6.c("REELS deep link did not reach the Reels tab in 15000ms");
                    mayaAccessibilityService5 = mayaAccessibilityService4;
                    bb6 = bb5;
                    str = "success";
                    if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                        bb6.getClass();
                        accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(B(mayaAccessibilityService5, "clips_tab"));
                    } else {
                        accessibilityNodeInfo = null;
                    }
                    if (accessibilityNodeInfo != null) {
                        c8652wB0.R = bb6;
                        c8652wB0.S = mayaAccessibilityService5;
                        c8652wB0.V = 5;
                        bb6.getClass();
                        objB0 = mayaAccessibilityService5.b0(5000L, 250L, new C5973mB0(bb6, mayaAccessibilityService5, 1), c8652wB0);
                        if (objB0 == xu) {
                            return xu;
                        }
                        mayaAccessibilityService6 = mayaAccessibilityService5;
                        objA = objB0;
                    }
                    if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                        str2 = "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de.";
                    } else {
                        str2 = "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.";
                    }
                    jSONObjectR = AbstractC0094Ax.r(str, str3, str2, false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                }
                if (i2 == 4) {
                    mayaAccessibilityService3 = c8652wB0.S;
                    bb3 = c8652wB0.R;
                    Gg3.i(objA);
                    str4 = "com.instagram.android";
                    str = "success";
                    str3 = "message";
                    mayaAccessibilityService5 = mayaAccessibilityService3;
                    bb6 = bb3;
                    if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                        bb6.getClass();
                        accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(B(mayaAccessibilityService5, "clips_tab"));
                    } else {
                        accessibilityNodeInfo = null;
                    }
                    if (accessibilityNodeInfo != null && mayaAccessibilityService5.h(accessibilityNodeInfo)) {
                        c8652wB0.R = bb6;
                        c8652wB0.S = mayaAccessibilityService5;
                        c8652wB0.V = 5;
                        bb6.getClass();
                        objB0 = mayaAccessibilityService5.b0(5000L, 250L, new C5973mB0(bb6, mayaAccessibilityService5, 1), c8652wB0);
                        if (objB0 == xu) {
                            return xu;
                        }
                        mayaAccessibilityService6 = mayaAccessibilityService5;
                        objA = objB0;
                    }
                    if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                        str2 = "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de.";
                    } else {
                        str2 = "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.";
                    }
                    jSONObjectR = AbstractC0094Ax.r(str, str3, str2, false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR.put("_reason", "error");
                    }
                    return jSONObjectR;
                }
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                MayaAccessibilityService mayaAccessibilityService9 = c8652wB0.S;
                BB0 bb8 = c8652wB0.R;
                Gg3.i(objA);
                mayaAccessibilityService6 = mayaAccessibilityService9;
                bb6 = bb8;
                str4 = "com.instagram.android";
                str = "success";
                str3 = "message";
            }
            c8441vP2 = (C8441vP1) objA;
            if (c8441vP2 != null) {
                bb6.getClass();
                return p(c8441vP2);
            }
            mayaAccessibilityService5 = mayaAccessibilityService6;
            if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                str2 = "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de.";
            } else {
                str2 = "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.";
            }
            jSONObjectR = AbstractC0094Ax.r(str, str3, str2, false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        }
        Gg3.i(objA);
        C3775e c3775e = C3775e.a;
        c8652wB0.R = this;
        c8652wB0.V = 1;
        objA = C3775e.a.a(2500L, c8652wB0);
        if (objA == xu) {
            return xu;
        }
        bb0 = this;
        MayaAccessibilityService mayaAccessibilityService10 = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService10 == null) {
            bb0.getClass();
            return u();
        }
        bb0.getClass();
        try {
            bb0.a.getPackageManager().getPackageInfo("com.instagram.android", 0);
            C8441vP1 c8441vP1R = bb0.r(mayaAccessibilityService10);
            int iC = AbstractC0094Ax.C(AbstractC4635hB0.j(c8441vP1R));
            if (iC == 2) {
                if (c8441vP1R.c) {
                    c8652wB0.R = bb0;
                    c8652wB0.S = mayaAccessibilityService10;
                    c8652wB0.V = 2;
                    Object objF = bb0.f(mayaAccessibilityService10, c8652wB0);
                    if (objF == xu) {
                        return xu;
                    }
                    bb1 = bb0;
                    mayaAccessibilityService = mayaAccessibilityService10;
                    objA = objF;
                    if (((Boolean) objA).booleanValue()) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Comments band kar diye — Reels chal rahi hain", q(bb1.r(mayaAccessibilityService)), "."), true);
                    }
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    bb2 = bb1;
                }
                YZ1.b();
                bb2.getClass();
                context = bb2.a;
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://reels_home")).setPackage("com.instagram.android").addFlags(268435456));
                c8652wB0.R = bb2;
                c8652wB0.S = mayaAccessibilityService2;
                c8652wB0.V = 3;
                bb4 = bb2;
                objA = mayaAccessibilityService2.b0(15000L, 250L, new C5973mB0(bb2, mayaAccessibilityService2, 1), c8652wB0);
                if (objA == xu) {
                    return xu;
                }
                mayaAccessibilityService4 = mayaAccessibilityService2;
                bb5 = bb4;
                c8441vP1 = (C8441vP1) objA;
                if (c8441vP1 != null) {
                    bb5.getClass();
                    return p(c8441vP1);
                }
                AbstractC3806e6.c("REELS deep link did not reach the Reels tab in 15000ms");
                mayaAccessibilityService5 = mayaAccessibilityService4;
                bb6 = bb5;
                str = "success";
                if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                    bb6.getClass();
                    accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(B(mayaAccessibilityService5, "clips_tab"));
                } else {
                    accessibilityNodeInfo = null;
                }
                if (accessibilityNodeInfo != null) {
                    c8652wB0.R = bb6;
                    c8652wB0.S = mayaAccessibilityService5;
                    c8652wB0.V = 5;
                    bb6.getClass();
                    objB0 = mayaAccessibilityService5.b0(5000L, 250L, new C5973mB0(bb6, mayaAccessibilityService5, 1), c8652wB0);
                    if (objB0 == xu) {
                        return xu;
                    }
                    mayaAccessibilityService6 = mayaAccessibilityService5;
                    objA = objB0;
                    c8441vP2 = (C8441vP1) objA;
                    if (c8441vP2 != null) {
                        bb6.getClass();
                        return p(c8441vP2);
                    }
                    mayaAccessibilityService5 = mayaAccessibilityService6;
                }
                if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                    str2 = "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de.";
                } else {
                    str2 = "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.";
                }
                jSONObjectR = AbstractC0094Ax.r(str, str3, str2, false);
                if (!AbstractC8011tn2.o("error")) {
                    jSONObjectR.put("_reason", "error");
                }
                return jSONObjectR;
            }
            if (iC == 3) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Reels pehle se khuli hain", q(c8441vP1R), ". Dobara nahi khola."), true);
            }
            mayaAccessibilityService2 = mayaAccessibilityService10;
            bb2 = bb0;
            YZ1.b();
            bb2.getClass();
            context = bb2.a;
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("instagram://reels_home")).setPackage("com.instagram.android").addFlags(268435456));
            c8652wB0.R = bb2;
            c8652wB0.S = mayaAccessibilityService2;
            c8652wB0.V = 3;
            bb4 = bb2;
            objA = mayaAccessibilityService2.b0(15000L, 250L, new C5973mB0(bb2, mayaAccessibilityService2, 1), c8652wB0);
            if (objA == xu) {
                return xu;
            }
            mayaAccessibilityService4 = mayaAccessibilityService2;
            bb5 = bb4;
            c8441vP1 = (C8441vP1) objA;
            if (c8441vP1 != null) {
                bb5.getClass();
                return p(c8441vP1);
            }
            AbstractC3806e6.c("REELS deep link did not reach the Reels tab in 15000ms");
            mayaAccessibilityService5 = mayaAccessibilityService4;
            bb6 = bb5;
            str = "success";
            if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                bb6.getClass();
                accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.K(B(mayaAccessibilityService5, "clips_tab"));
            } else {
                accessibilityNodeInfo = null;
            }
            if (accessibilityNodeInfo != null) {
                c8652wB0.R = bb6;
                c8652wB0.S = mayaAccessibilityService5;
                c8652wB0.V = 5;
                bb6.getClass();
                objB0 = mayaAccessibilityService5.b0(5000L, 250L, new C5973mB0(bb6, mayaAccessibilityService5, 1), c8652wB0);
                if (objB0 == xu) {
                    return xu;
                }
                mayaAccessibilityService6 = mayaAccessibilityService5;
                objA = objB0;
                c8441vP2 = (C8441vP1) objA;
                if (c8441vP2 != null) {
                    bb6.getClass();
                    return p(c8441vP2);
                }
                mayaAccessibilityService5 = mayaAccessibilityService6;
            }
            if (AbstractC2894ag3.b(mayaAccessibilityService5.k(), str4)) {
                str2 = "Instagram khula hai par Reels tab nahi aaya — shayad koi aur screen upar khuli hai. User se kaho neeche Reels wala button daba de.";
            } else {
                str2 = "Instagram Reels khul nahi payi. Internet ya phone slow ho sakta hai — thodi der me dobara try karo.";
            }
            jSONObjectR = AbstractC0094Ax.r(str, str3, str2, false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR.put("_reason", "error");
            }
            return jSONObjectR;
        } catch (Exception unused) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Is phone me Instagram install nahi hai.", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR3.put("_reason", "not_found");
            }
            return jSONObjectR3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113  */
    /* JADX WARN: Code duplicated, block: B:69:0x012f  */
    public final C8441vP1 r(MayaAccessibilityService mayaAccessibilityService) {
        Object next;
        boolean z;
        boolean z2;
        String string;
        String string2;
        String string3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        CharSequence text;
        boolean z3;
        C9632zr c9632zrE;
        String string4;
        boolean z4;
        CharSequence contentDescription;
        CharSequence contentDescription2;
        CharSequence contentDescription3;
        C9632zr c9632zrK = mayaAccessibilityService.K();
        Iterator it = B(mayaAccessibilityService, "clips_media_component").iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                C9632zr c9632zrE2 = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                long jC = c9632zrE2 != null ? c9632zrE2.a(c9632zrK).c() : 0L;
                do {
                    Object next2 = it.next();
                    C9632zr c9632zrE3 = MayaAccessibilityService.e((AccessibilityNodeInfo) next2);
                    long jC2 = c9632zrE3 != null ? c9632zrE3.a(c9632zrK).c() : 0L;
                    if (jC < jC2) {
                        next = next2;
                        jC = jC2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) next;
        C9632zr c9632zrE4 = MayaAccessibilityService.e(accessibilityNodeInfo2);
        ArrayList arrayListB = B(mayaAccessibilityService, "like_button");
        AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) AbstractC6552oM.i0(arrayListB);
        String strK = mayaAccessibilityService.k();
        boolean z5 = !B(mayaAccessibilityService, "clips_viewer_view_pager").isEmpty();
        ArrayList arrayListB2 = B(mayaAccessibilityService, "clips_tab");
        if (!arrayListB2.isEmpty()) {
            Iterator it2 = arrayListB2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                if (((AccessibilityNodeInfo) it2.next()).isSelected()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        List list = AbstractC4635hB0.a;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z2 = false;
                    break;
                }
                if (!B(mayaAccessibilityService, (String) it3.next()).isEmpty()) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        String string5 = (accessibilityNodeInfo2 == null || (contentDescription3 = accessibilityNodeInfo2.getContentDescription()) == null) ? null : contentDescription3.toString();
        AccessibilityNodeInfo accessibilityNodeInfoS = s(this, mayaAccessibilityService, c9632zrE4, "clips_author_username");
        if (accessibilityNodeInfoS == null) {
            string = null;
        } else {
            CharSequence text2 = accessibilityNodeInfoS.getText();
            if (text2 == null) {
                text2 = accessibilityNodeInfoS.getContentDescription();
            }
            if (text2 != null) {
                string = text2.toString();
            } else {
                string = null;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfoS2 = s(this, mayaAccessibilityService, c9632zrE4, "like_count");
        if (accessibilityNodeInfoS2 == null) {
            string2 = null;
        } else {
            CharSequence text3 = accessibilityNodeInfoS2.getText();
            if (text3 == null) {
                text3 = accessibilityNodeInfoS2.getContentDescription();
            }
            if (text3 != null) {
                string2 = text3.toString();
            } else {
                string2 = null;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfoS3 = s(this, mayaAccessibilityService, c9632zrE4, "comment_count");
        if (accessibilityNodeInfoS3 == null) {
            string3 = null;
        } else {
            CharSequence text4 = accessibilityNodeInfoS3.getText();
            if (text4 == null) {
                text4 = accessibilityNodeInfoS3.getContentDescription();
            }
            if (text4 != null) {
                string3 = text4.toString();
            } else {
                string3 = null;
            }
        }
        int size = arrayListB.size();
        Boolean boolValueOf = accessibilityNodeInfo3 != null ? Boolean.valueOf(accessibilityNodeInfo3.isSelected()) : null;
        String string6 = (accessibilityNodeInfo3 == null || (contentDescription2 = accessibilityNodeInfo3.getContentDescription()) == null) ? null : contentDescription2.toString();
        AccessibilityNodeInfo accessibilityNodeInfoS4 = s(this, mayaAccessibilityService, c9632zrE4, "clips_video_container");
        String string7 = (accessibilityNodeInfoS4 == null || (contentDescription = accessibilityNodeInfoS4.getContentDescription()) == null) ? null : contentDescription.toString();
        C9632zr c9632zrE5 = MayaAccessibilityService.e(s(this, mayaAccessibilityService, c9632zrE4, "clips_ufi_component"));
        if (c9632zrE5 == null) {
            z4 = false;
        } else {
            List listM = mayaAccessibilityService.m("Ad");
            if (!listM.isEmpty()) {
                Iterator it4 = listM.iterator();
                do {
                    if (!it4.hasNext()) {
                        z3 = false;
                        break;
                    }
                    accessibilityNodeInfo = (AccessibilityNodeInfo) it4.next();
                    text = accessibilityNodeInfo.getText();
                    if (text == null) {
                        text = accessibilityNodeInfo.getContentDescription();
                    }
                    z3 = true;
                } while (!((AbstractC2894ag3.b((text == null || (string4 = text.toString()) == null) ? null : AbstractC5868ln2.s0(string4).toString(), "Ad") && mayaAccessibilityService.y(accessibilityNodeInfo) && (c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo)) != null) ? c9632zrE5.b(c9632zrE.d(), c9632zrE.e()) : false));
            } else {
                z3 = false;
                break;
            }
            z4 = z3;
        }
        return new C8441vP1(strK, z5, z, z2, string5, string, string2, string3, size, boolValueOf, string6, string7, z4);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0013  */
    public final Object t(String str, String str2, YY yy) {
        EnumC9245yP1 enumC9245yP1;
        List list = AbstractC4635hB0.a;
        if (str.equals("scroll_screen") || str.equals("swipe_screen")) {
            String lowerCase = AbstractC5868ln2.s0(str2).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.equals("up")) {
                enumC9245yP1 = EnumC9245yP1.O;
            } else if (lowerCase.equals("down")) {
                enumC9245yP1 = EnumC9245yP1.P;
            } else {
                enumC9245yP1 = null;
            }
        } else {
            enumC9245yP1 = null;
        }
        if (enumC9245yP1 == null) {
            return null;
        }
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
        if (mayaAccessibilityService2 == null || !AbstractC2894ag3.b(mayaAccessibilityService2.k(), "com.instagram.android") || !AbstractC4635hB0.g(AbstractC4635hB0.j(r(mayaAccessibilityService2)))) {
            return null;
        }
        EnumC9245yP1 enumC9245yP1Y = y(enumC9245yP1);
        File file = AbstractC3806e6.a;
        String str3 = enumC9245yP1Y != enumC9245yP1 ? " (by the words said)" : "";
        StringBuilder sbN = AbstractC0094Ax.n("REELS ", str, "(", str2, ") routed to ");
        sbN.append(enumC9245yP1Y);
        sbN.append(str3);
        AbstractC3806e6.c(sbN.toString());
        return z(enumC9245yP1Y, yy);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(MayaAccessibilityService mayaAccessibilityService, InterfaceC4174fU interfaceC4174fU) {
        C8920xB0 c8920xB0;
        long jCurrentTimeMillis;
        C8441vP1 c8441vP1;
        BB0 bb0;
        if (interfaceC4174fU instanceof C8920xB0) {
            c8920xB0 = (C8920xB0) interfaceC4174fU;
            int i = c8920xB0.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8920xB0.X = i - Integer.MIN_VALUE;
            } else {
                c8920xB0 = new C8920xB0(this, interfaceC4174fU);
            }
        } else {
            c8920xB0 = new C8920xB0(this, interfaceC4174fU);
        }
        Object obj = c8920xB0.V;
        XU xu = XU.O;
        int i2 = c8920xB0.X;
        if (i2 == 0) {
            Gg3.i(obj);
            jCurrentTimeMillis = System.currentTimeMillis() + 1500;
            c8441vP1 = null;
            bb0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jCurrentTimeMillis = c8920xB0.U;
            C8441vP1 c8441vP2 = c8920xB0.T;
            MayaAccessibilityService mayaAccessibilityService2 = c8920xB0.S;
            bb0 = c8920xB0.R;
            Gg3.i(obj);
            c8441vP1 = c8441vP2;
            mayaAccessibilityService = mayaAccessibilityService2;
        }
        do {
            C8441vP1 c8441vP1R = bb0.r(mayaAccessibilityService);
            if (c8441vP1R.i <= 1 && AbstractC4635hB0.e(c8441vP1R) != null) {
                if (AbstractC4635hB0.d(c8441vP1R)) {
                    return c8441vP1R;
                }
                c8441vP1 = c8441vP1R;
            }
            if (System.currentTimeMillis() >= jCurrentTimeMillis) {
                return c8441vP1;
            }
            c8920xB0.R = bb0;
            c8920xB0.S = mayaAccessibilityService;
            c8920xB0.T = c8441vP1;
            c8920xB0.U = jCurrentTimeMillis;
            c8920xB0.X = 1;
        } while (R03.b(250L, c8920xB0) != xu);
        return xu;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object x(LinkedHashSet linkedHashSet, InterfaceC4174fU interfaceC4174fU) {
        C9188yB0 c9188yB0;
        C8441vP1 c8441vP1;
        String strA;
        if (interfaceC4174fU instanceof C9188yB0) {
            c9188yB0 = (C9188yB0) interfaceC4174fU;
            int i = c9188yB0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9188yB0.U = i - Integer.MIN_VALUE;
            } else {
                c9188yB0 = new C9188yB0(this, interfaceC4174fU);
            }
        } else {
            c9188yB0 = new C9188yB0(this, interfaceC4174fU);
        }
        Object objA = c9188yB0.S;
        Object obj = XU.O;
        int i2 = c9188yB0.U;
        try {
            if (i2 == 0) {
                Gg3.i(objA);
                C0772Hk1 c0772Hk1 = c;
                if (!c0772Hk1.e(null)) {
                    return null;
                }
                AtomicInteger atomicInteger = b;
                atomicInteger.incrementAndGet();
                C3775e c3775e = C3775e.a;
                MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.V;
                if (mayaAccessibilityService2 == null) {
                    atomicInteger.decrementAndGet();
                    c0772Hk1.f(null);
                    return null;
                }
                C8441vP1 c8441vP1R = r(mayaAccessibilityService2);
                boolean z = false;
                if (AbstractC4635hB0.g(AbstractC4635hB0.j(c8441vP1R)) && AbstractC4635hB0.f(c8441vP1R) && (strA = AbstractC4635hB0.a(c8441vP1R)) != null) {
                    z = !linkedHashSet.contains(strA);
                }
                if (!z) {
                    atomicInteger.decrementAndGet();
                    c0772Hk1.f(null);
                    return null;
                }
                String strA2 = AbstractC4635hB0.a(c8441vP1R);
                if (strA2 != null) {
                    linkedHashSet.add(strA2);
                }
                EnumC9245yP1 enumC9245yP1 = EnumC9245yP1.O;
                c9188yB0.R = c8441vP1R;
                c9188yB0.U = 1;
                objA = A(enumC9245yP1, c9188yB0);
                if (objA == obj) {
                    return obj;
                }
                c8441vP1 = c8441vP1R;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8441vP1 = c9188yB0.R;
                Gg3.i(objA);
            }
            JSONObject jSONObject = (JSONObject) objA;
            File file = AbstractC3806e6.a;
            String str = c8441vP1.l;
            String strP0 = str != null ? AbstractC5868ln2.p0(60, str) : null;
            AbstractC3806e6.c("REELS ad skipped '" + strP0 + "' label=" + c8441vP1.m + " ok=" + jSONObject.optBoolean("success") + " " + AbstractC5868ln2.p0(80, jSONObject.optString("message")));
            b.decrementAndGet();
            c.f(null);
            return jSONObject;
        } catch (Throwable th) {
            b.decrementAndGet();
            c.f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(EnumC9245yP1 enumC9245yP1, InterfaceC4174fU interfaceC4174fU) {
        C9456zB0 c9456zB0;
        C0772Hk1 c0772Hk1;
        BB0 bb0;
        Throwable th;
        InterfaceC0460Ek1 interfaceC0460Ek1;
        if (interfaceC4174fU instanceof C9456zB0) {
            c9456zB0 = (C9456zB0) interfaceC4174fU;
            int i = c9456zB0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9456zB0.W = i - Integer.MIN_VALUE;
            } else {
                c9456zB0 = new C9456zB0(this, interfaceC4174fU);
            }
        } else {
            c9456zB0 = new C9456zB0(this, interfaceC4174fU);
        }
        Object obj = c9456zB0.U;
        XU xu = XU.O;
        int i2 = c9456zB0.W;
        AtomicInteger atomicInteger = b;
        try {
            try {
                if (i2 == 0) {
                    Gg3.i(obj);
                    atomicInteger.incrementAndGet();
                    c0772Hk1 = c;
                    c9456zB0.R = this;
                    c9456zB0.S = enumC9245yP1;
                    c9456zB0.T = c0772Hk1;
                    c9456zB0.W = 1;
                    if (c0772Hk1.d(c9456zB0, null) == xu) {
                        return xu;
                    }
                    bb0 = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC0460Ek1 = (InterfaceC0460Ek1) c9456zB0.R;
                        try {
                            Gg3.i(obj);
                            JSONObject jSONObject = (JSONObject) obj;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            atomicInteger.decrementAndGet();
                            return jSONObject;
                        } catch (Throwable th2) {
                            th = th2;
                            ((C0772Hk1) interfaceC0460Ek1).f(null);
                            throw th;
                        }
                    }
                    C0772Hk1 c0772Hk2 = c9456zB0.T;
                    EnumC9245yP1 enumC9245yP2 = c9456zB0.S;
                    bb0 = (BB0) c9456zB0.R;
                    Gg3.i(obj);
                    c0772Hk1 = c0772Hk2;
                    enumC9245yP1 = enumC9245yP2;
                }
                c9456zB0.R = c0772Hk1;
                c9456zB0.S = null;
                c9456zB0.T = null;
                c9456zB0.W = 2;
                Object objA = bb0.A(enumC9245yP1, c9456zB0);
                if (objA == xu) {
                    return xu;
                }
                C0772Hk1 c0772Hk3 = c0772Hk1;
                obj = objA;
                interfaceC0460Ek1 = c0772Hk3;
                JSONObject jSONObject2 = (JSONObject) obj;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                atomicInteger.decrementAndGet();
                return jSONObject2;
            } catch (Throwable th3) {
                C0772Hk1 c0772Hk4 = c0772Hk1;
                th = th3;
                interfaceC0460Ek1 = c0772Hk4;
                ((C0772Hk1) interfaceC0460Ek1).f(null);
                throw th;
            }
        } catch (Throwable th4) {
            atomicInteger.decrementAndGet();
            throw th4;
        }
    }
}
