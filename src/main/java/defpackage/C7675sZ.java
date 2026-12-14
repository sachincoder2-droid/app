package defpackage;

import android.content.Context;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: sZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7675sZ implements InterfaceC3035bC2 {
    public final Context a;
    public final C6734p21 b;
    public final BB0 c;
    public final List d = AbstractC6820pM.i("tap_text", "tap_element", "tap_coordinates", "swipe_screen", "scroll_screen", "scroll_to", "go_home", "go_back", "open_recents", "open_app_by_name", "read_screen_elements", "wait_for_screen_text");

    public C7675sZ(C6734p21 c6734p21, Context context) {
        this.a = context;
        this.b = c6734p21;
        this.c = new BB0(context);
    }

    public static JSONObject p() throws JSONException {
        C3775e c3775e = C3775e.a;
        String strF = C3775e.f();
        Context context = MayaApplication.O;
        String strK = C3775e.k(C3775e.l(MayaApplication.O));
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", strF, false);
        if (!AbstractC8011tn2.o(strK)) {
            jSONObjectR.put("_reason", strK);
        }
        return jSONObjectR;
    }

    public static void r(String str, JSONObject jSONObject) throws JSONException {
        HashSet hashSet = AbstractC2112Uh2.a;
        String strD = UH0.d(UH0.a, 0L, 3);
        if (strD == null) {
            strD = UH0.g(3, 0L);
        }
        AbstractC2112Uh2.a(jSONObject, str, strD, WR.i0);
    }

    public static final void y(C9632zr c9632zr, MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        File file = AbstractC3806e6.a;
        Integer numValueOf = c9632zr != null ? Integer.valueOf(c9632zr.d()) : null;
        Integer numValueOf2 = c9632zr != null ? Integer.valueOf(c9632zr.e()) : null;
        mayaAccessibilityService.getClass();
        String strU = MayaAccessibilityService.u(accessibilityNodeInfo);
        if (strU == null) {
            strU = "";
        }
        int iG = mayaAccessibilityService.K().g();
        int iF = mayaAccessibilityService.K().f();
        StringBuilder sb = new StringBuilder("TAP element at=");
        sb.append(numValueOf);
        sb.append(",");
        sb.append(numValueOf2);
        sb.append(" id=");
        NK.i(iG, strU, " screen=", "x", sb);
        sb.append(iF);
        sb.append(" ");
        sb.append(str);
        AbstractC3806e6.c(sb.toString());
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x012a A[PHI: r13
  0x012a: PHI (r13v57 java.lang.Object) = (r13v56 java.lang.Object), (r13v1 java.lang.Object) binds: [B:61:0x0127, B:20:0x0050] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x014c  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x015e A[PHI: r13
  0x015e: PHI (r13v52 java.lang.Object) = (r13v51 java.lang.Object), (r13v1 java.lang.Object) binds: [B:74:0x015b, B:22:0x005e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        YY yy;
        C7675sZ c7675sZ;
        C7675sZ c7675sZ2;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (interfaceC4174fU instanceof YY) {
            yy = (YY) interfaceC4174fU;
            int i = yy.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                yy.V = i - Integer.MIN_VALUE;
            } else {
                yy = new YY(this, interfaceC4174fU);
            }
        } else {
            yy = new YY(this, interfaceC4174fU);
        }
        YY yy2 = yy;
        Object objL = yy2.T;
        XU xu = XU.O;
        switch (yy2.V) {
            case 0:
                Gg3.i(objL);
                int iHashCode = str.hashCode();
                BB0 bb0 = this.c;
                switch (iHashCode) {
                    case -1384075583:
                        if (str.equals("read_screen_elements")) {
                            yy2.V = 13;
                            objL = l(yy2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -506164151:
                        if (str.equals("tap_text")) {
                            String string = jSONObject.getString("text");
                            boolean zOptBoolean = jSONObject.optBoolean("confirmed", false);
                            yy2.V = 1;
                            objL = v(yy2, string, zOptBoolean);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -263718049:
                        if (str.equals("tap_coordinates")) {
                            double d = jSONObject.getDouble("x");
                            double d2 = jSONObject.getDouble("y");
                            String strOptString = jSONObject.optString("space", "device");
                            int iOptInt = jSONObject.optInt("image_width", 0);
                            int iOptInt2 = jSONObject.optInt("image_height", 0);
                            yy2.V = 3;
                            objL = t(d, d2, strOptString, iOptInt, iOptInt2, yy2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 192184798:
                        if (str.equals("go_back")) {
                            WR wr = WR.g0;
                            yy2.V = 10;
                            objL = i(wr, yy2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 192377302:
                        if (str.equals("go_home")) {
                            WR wr2 = WR.f0;
                            yy2.V = 9;
                            objL = i(wr2, yy2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 249049696:
                        if (str.equals("tap_element")) {
                            int iOptInt3 = jSONObject.optInt("id", -1);
                            boolean zOptBoolean2 = jSONObject.optBoolean("confirmed", false);
                            yy2.V = 2;
                            objL = u(iOptInt3, yy2, zOptBoolean2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 417791277:
                        if (str.equals("scroll_to")) {
                            String strOptString2 = jSONObject.optString("text");
                            String strOptString3 = jSONObject.optString("direction", "down");
                            int iOptInt4 = jSONObject.optInt("max_scrolls", 15);
                            yy2.V = 8;
                            objL = o(iOptInt4, yy2, strOptString2, strOptString3);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 576243985:
                        if (str.equals("swipe_screen")) {
                            String string2 = jSONObject.getString("direction");
                            yy2.R = this;
                            yy2.S = jSONObject;
                            yy2.V = 4;
                            objL = bb0.t(str, string2, yy2);
                            if (objL == xu) {
                                return xu;
                            }
                            c7675sZ = this;
                            jSONObject2 = (JSONObject) objL;
                            if (jSONObject2 == null) {
                                return jSONObject2;
                            }
                            String string3 = jSONObject.getString("direction");
                            yy2.R = null;
                            yy2.S = null;
                            yy2.V = 5;
                            objL = c7675sZ.s(string3, yy2);
                            if (objL == xu) {
                                return xu;
                            }
                            return objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 594675230:
                        if (str.equals("scroll_screen")) {
                            String string4 = jSONObject.getString("direction");
                            yy2.R = this;
                            yy2.S = jSONObject;
                            yy2.V = 6;
                            objL = bb0.t(str, string4, yy2);
                            if (objL == xu) {
                                return xu;
                            }
                            c7675sZ2 = this;
                            jSONObject3 = (JSONObject) objL;
                            if (jSONObject3 == null) {
                                return jSONObject3;
                            }
                            String string5 = jSONObject.getString("direction");
                            String strOptString4 = jSONObject.optString("amount", "page");
                            yy2.R = null;
                            yy2.S = null;
                            yy2.V = 7;
                            objL = c7675sZ2.n(string5, strOptString4, yy2);
                            if (objL == xu) {
                                return xu;
                            }
                            return objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1191445472:
                        if (str.equals("wait_for_screen_text")) {
                            String strOptString5 = jSONObject.optString("text");
                            String strOptString6 = jSONObject.optString("mode", "appear");
                            int iOptInt5 = jSONObject.optInt("timeout_seconds", 120);
                            yy2.V = 14;
                            objL = z(iOptInt5, yy2, strOptString5, strOptString6);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1531714272:
                        if (str.equals("open_app_by_name")) {
                            String string6 = jSONObject.getString("name");
                            yy2.V = 12;
                            objL = j(string6, yy2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1569220739:
                        if (str.equals("open_recents")) {
                            WR wr3 = WR.h0;
                            yy2.V = 11;
                            objL = i(wr3, yy2);
                            return objL == xu ? xu : objL;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                Gg3.i(objL);
            case 2:
                Gg3.i(objL);
            case 3:
                Gg3.i(objL);
            case 4:
                jSONObject = yy2.S;
                c7675sZ = yy2.R;
                Gg3.i(objL);
                jSONObject2 = (JSONObject) objL;
                if (jSONObject2 == null) {
                    return jSONObject2;
                }
                String string7 = jSONObject.getString("direction");
                yy2.R = null;
                yy2.S = null;
                yy2.V = 5;
                objL = c7675sZ.s(string7, yy2);
                if (objL == xu) {
                    return xu;
                }
                return objL;
            case 5:
                Gg3.i(objL);
                return objL;
            case 6:
                jSONObject = yy2.S;
                c7675sZ2 = yy2.R;
                Gg3.i(objL);
                jSONObject3 = (JSONObject) objL;
                if (jSONObject3 == null) {
                    return jSONObject3;
                }
                String string8 = jSONObject.getString("direction");
                String strOptString7 = jSONObject.optString("amount", "page");
                yy2.R = null;
                yy2.S = null;
                yy2.V = 7;
                objL = c7675sZ2.n(string8, strOptString7, yy2);
                if (objL == xu) {
                    return xu;
                }
                return objL;
            case 7:
                Gg3.i(objL);
                return objL;
            case 8:
                Gg3.i(objL);
            case 9:
                Gg3.i(objL);
            case 10:
                Gg3.i(objL);
            case 11:
                Gg3.i(objL);
            case 12:
                Gg3.i(objL);
            case TYPE_UINT32_VALUE:
                Gg3.i(objL);
            case TYPE_ENUM_VALUE:
                Gg3.i(objL);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("tap_text"), C7854tC2.a("tap_element"), C7854tC2.a("tap_coordinates"), C7854tC2.a("swipe_screen"), C7854tC2.a("scroll_screen"), C7854tC2.a("scroll_to"), C7854tC2.a("go_home"), C7854tC2.a("go_back"), C7854tC2.a("open_recents"), C7854tC2.a("open_app_by_name"), C7854tC2.a("wait_for_screen_text"), C7854tC2.a("read_screen_elements"));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0086  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(MayaAccessibilityService mayaAccessibilityService, String str, InterfaceC4174fU interfaceC4174fU) {
        VY vy;
        C7675sZ c7675sZ;
        boolean z;
        TY ty;
        C1018Ju c1018Ju;
        if (interfaceC4174fU instanceof VY) {
            vy = (VY) interfaceC4174fU;
            int i = vy.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                vy.X = i - Integer.MIN_VALUE;
            } else {
                vy = new VY(this, interfaceC4174fU);
            }
        } else {
            vy = new VY(this, interfaceC4174fU);
        }
        VY vy2 = vy;
        Object objE = vy2.V;
        XU xu = XU.O;
        int i2 = vy2.X;
        if (i2 != 0) {
            if (i2 == 1) {
                str = vy2.T;
                mayaAccessibilityService = vy2.S;
                c7675sZ = vy2.R;
                Gg3.i(objE);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z = vy2.U;
                Gg3.i(objE);
            }
            ty = objE instanceof TY ? (TY) objE : null;
            if (ty != null || (c1018Ju = ty.a) == null) {
                return "";
            }
            return AbstractC1258Mc0.j("\nScreen badal gayi. Nayi screen ki list, naye #id ke saath", z ? "" : " (screen abhi bhi badal rahi thi — kuch missing ho to read_screen_elements)", ":\n", c1018Ju.a());
        }
        Gg3.i(objE);
        vy2.R = this;
        vy2.S = mayaAccessibilityService;
        vy2.T = str;
        vy2.X = 1;
        objE = e(mayaAccessibilityService, 1200L, vy2);
        if (objE == xu) {
            return xu;
        }
        c7675sZ = this;
        boolean zBooleanValue = ((Boolean) objE).booleanValue();
        if (mayaAccessibilityService.L().equals(str)) {
            return "";
        }
        vy2.R = null;
        vy2.S = null;
        vy2.T = null;
        vy2.U = zBooleanValue;
        vy2.X = 2;
        Object objF = c7675sZ.f(mayaAccessibilityService, 20, true, false, vy2);
        if (objF == xu) {
            return xu;
        }
        objE = objF;
        z = zBooleanValue;
        if (objE instanceof TY) {
        }
        if (ty != null) {
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0096 -> B:36:0x0099). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object e(com.getmaya.android.automation.MayaAccessibilityService r10, long r11, defpackage.InterfaceC4174fU r13) {
        /*
            r9 = this;
            boolean r0 = r13 instanceof defpackage.WY
            if (r0 == 0) goto L13
            r0 = r13
            WY r0 = (defpackage.WY) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            WY r0 = new WY
            r0.<init>(r9, r13)
        L18:
            java.lang.Object r13 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 250(0xfa, double:1.235E-321)
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L42
            if (r2 == r6) goto L3a
            if (r2 != r5) goto L32
            long r10 = r0.T
            java.lang.String r12 = r0.S
            com.getmaya.android.automation.MayaAccessibilityService r2 = r0.R
            defpackage.Gg3.i(r13)
            goto L99
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            long r10 = r0.T
            com.getmaya.android.automation.MayaAccessibilityService r12 = r0.R
            defpackage.Gg3.i(r13)
            goto L4c
        L42:
            defpackage.Gg3.i(r13)
            long r7 = java.lang.System.currentTimeMillis()
            long r7 = r7 + r11
            r12 = r10
            r10 = r7
        L4c:
            long r7 = java.lang.System.currentTimeMillis()
            int r13 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r13 >= 0) goto L7c
            java.lang.String r13 = r12.J()
            java.lang.String r2 = r12.k()
            if (r13 == 0) goto L7c
            if (r2 == 0) goto L7c
            boolean r2 = r13.equals(r2)
            if (r2 != 0) goto L7c
            java.lang.String r2 = "inputmethod"
            boolean r13 = defpackage.AbstractC5868ln2.x(r13, r2, r6)
            if (r13 == 0) goto L6f
            goto L7c
        L6f:
            r0.R = r12
            r0.T = r10
            r0.W = r6
            java.lang.Object r13 = defpackage.R03.b(r3, r0)
            if (r13 != r1) goto L4c
            return r1
        L7c:
            java.lang.String r13 = r12.L()
            r2 = r12
        L81:
            r12 = r13
            long r7 = java.lang.System.currentTimeMillis()
            int r13 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r13 >= 0) goto La6
            r0.R = r2
            r0.S = r12
            r0.T = r10
            r0.W = r5
            java.lang.Object r13 = defpackage.R03.b(r3, r0)
            if (r13 != r1) goto L99
            return r1
        L99:
            java.lang.String r13 = r2.L()
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L81
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        La6:
            java.lang.String r10 = r2.J()
            if (r10 == 0) goto Lb8
            java.lang.String r11 = r2.k()
            boolean r10 = r10.equals(r11)
            if (r10 == 0) goto Lb7
            goto Lb8
        Lb7:
            r6 = 0
        Lb8:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r6)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7675sZ.e(com.getmaya.android.automation.MayaAccessibilityService, long, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:107:0x02ec A[Catch: all -> 0x0309, LOOP:13: B:105:0x02e6->B:107:0x02ec, LOOP_END, TryCatch #0 {all -> 0x0309, blocks: (B:104:0x02c8, B:105:0x02e6, B:107:0x02ec, B:110:0x030c), top: B:207:0x02c8 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x031f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0341  */
    /* JADX WARN: Code duplicated, block: B:125:0x0367  */
    /* JADX WARN: Code duplicated, block: B:131:0x0399  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:137:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:140:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:143:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:148:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:155:0x0402  */
    /* JADX WARN: Code duplicated, block: B:174:0x046e  */
    /* JADX WARN: Code duplicated, block: B:176:0x048d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0490  */
    /* JADX WARN: Code duplicated, block: B:179:0x0494  */
    /* JADX WARN: Code duplicated, block: B:180:0x0497  */
    /* JADX WARN: Code duplicated, block: B:182:0x049b  */
    /* JADX WARN: Code duplicated, block: B:183:0x049e  */
    /* JADX WARN: Code duplicated, block: B:186:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:189:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:191:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:196:0x04f7  */
    /* JADX WARN: Code duplicated, block: B:199:0x0506  */
    /* JADX WARN: Code duplicated, block: B:201:0x050d  */
    /* JADX WARN: Code duplicated, block: B:207:0x02c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x01f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0234 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0331 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x0319 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0393 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0512 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x008e  */
    /* JADX WARN: Code duplicated, block: B:27:0x009e  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00af  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x010a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0113 A[LOOP:1: B:40:0x0103->B:44:0x0113, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x0131  */
    /* JADX WARN: Code duplicated, block: B:51:0x0134  */
    /* JADX WARN: Code duplicated, block: B:54:0x0149 A[LOOP:2: B:52:0x0143->B:54:0x0149, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:68:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f8 A[Catch: all -> 0x01ff, TryCatch #1 {all -> 0x01ff, blocks: (B:71:0x01f4, B:73:0x01f8, B:83:0x0211, B:84:0x0220, B:86:0x0226, B:88:0x0234, B:89:0x0240, B:90:0x0248, B:92:0x024e, B:93:0x026b, B:94:0x027c, B:96:0x0282, B:97:0x02b8, B:80:0x0208), top: B:209:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0202  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0226 A[Catch: all -> 0x01ff, TryCatch #1 {all -> 0x01ff, blocks: (B:71:0x01f4, B:73:0x01f8, B:83:0x0211, B:84:0x0220, B:86:0x0226, B:88:0x0234, B:89:0x0240, B:90:0x0248, B:92:0x024e, B:93:0x026b, B:94:0x027c, B:96:0x0282, B:97:0x02b8, B:80:0x0208), top: B:209:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x024e A[Catch: all -> 0x01ff, LOOP:5: B:90:0x0248->B:92:0x024e, LOOP_END, TryCatch #1 {all -> 0x01ff, blocks: (B:71:0x01f4, B:73:0x01f8, B:83:0x0211, B:84:0x0220, B:86:0x0226, B:88:0x0234, B:89:0x0240, B:90:0x0248, B:92:0x024e, B:93:0x026b, B:94:0x027c, B:96:0x0282, B:97:0x02b8, B:80:0x0208), top: B:209:0x01f4 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0282 A[Catch: all -> 0x01ff, LOOP:6: B:94:0x027c->B:96:0x0282, LOOP_END, TryCatch #1 {all -> 0x01ff, blocks: (B:71:0x01f4, B:73:0x01f8, B:83:0x0211, B:84:0x0220, B:86:0x0226, B:88:0x0234, B:89:0x0240, B:90:0x0248, B:92:0x024e, B:93:0x026b, B:94:0x027c, B:96:0x0282, B:97:0x02b8, B:80:0x0208), top: B:209:0x01f4 }] */
    public final Object f(MayaAccessibilityService mayaAccessibilityService, int i, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        XY xy;
        int i2;
        boolean z3;
        C7675sZ c7675sZ;
        boolean zBooleanValue;
        Object objE;
        C9632zr c9632zrK;
        HashSet hashSet;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        int i3;
        ArrayList arrayList3;
        Iterator it2;
        ArrayList<XZ1> arrayList4;
        ArrayList<C2493Xz> arrayList5;
        String strJ;
        LinkedHashMap linkedHashMap;
        SZ1 sz1;
        int i4;
        HashMap map;
        LinkedHashMap linkedHashMap2;
        Set setKeySet;
        ArrayList arrayList6;
        Iterator it3;
        Object next;
        int iE;
        Object next2;
        int iE2;
        C2493Xz c2493Xz;
        C2493Xz c2493Xz2;
        C2493Xz c2493Xz3;
        ArrayList arrayList7;
        StringBuilder sb;
        String str;
        String str2;
        Integer num;
        String strJ2;
        SZ1 sz2;
        Integer numValueOf;
        int i5;
        LinkedHashMap linkedHashMap3;
        Iterator it4;
        SZ1 sz3;
        C8208uY0 c8208uY0;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i6;
        Object next3;
        C2493Xz c2493Xz4;
        String str3;
        StringBuilder sbC;
        MayaAccessibilityService mayaAccessibilityService2 = mayaAccessibilityService;
        if (interfaceC4174fU instanceof XY) {
            xy = (XY) interfaceC4174fU;
            int i7 = xy.X;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                xy.X = i7 - Integer.MIN_VALUE;
            } else {
                xy = new XY(this, interfaceC4174fU);
            }
        } else {
            xy = new XY(this, interfaceC4174fU);
        }
        Object obj = xy.V;
        XU xu = XU.O;
        int i8 = xy.X;
        if (i8 == 0) {
            Gg3.i(obj);
            if (z2) {
                xy.R = this;
                xy.S = mayaAccessibilityService2;
                i2 = i;
                xy.T = i2;
                z3 = z;
                xy.U = z3;
                xy.X = 1;
                objE = e(mayaAccessibilityService2, 2500L, xy);
                if (objE == xu) {
                    return xu;
                }
                c7675sZ = this;
            } else {
                i2 = i;
                z3 = z;
                c7675sZ = this;
                zBooleanValue = true;
            }
            c9632zrK = mayaAccessibilityService2.K();
            ArrayList arrayListB = mayaAccessibilityService2.b();
            hashSet = new HashSet();
            arrayList = new ArrayList();
            it = arrayListB.iterator();
            while (it.hasNext()) {
                next3 = it.next();
                c2493Xz4 = ((C8208uY0) next3).b;
                c7675sZ.getClass();
                if (c2493Xz4.g) {
                    str3 = "input";
                } else if (c2493Xz4.i) {
                    str3 = "switch";
                } else if (c2493Xz4.f) {
                    str3 = "button";
                } else {
                    str3 = "icon";
                }
                String strC = c2493Xz4.c();
                String str4 = c2493Xz4.d;
                int iD = c2493Xz4.e.d();
                int iE3 = c2493Xz4.e.e();
                Iterator it5 = it;
                sbC = AbstractC2868ab2.c(str3, "|", strC, "|", str4);
                sbC.append("|");
                sbC.append(iD);
                sbC.append(",");
                sbC.append(iE3);
                if (hashSet.add(sbC.toString())) {
                    arrayList.add(next3);
                }
                it = it5;
            }
            arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            i3 = 0;
            for (Object obj2 : arrayList) {
                i6 = i3 + 1;
                if (i3 >= 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C8208uY0 c8208uY1 = (C8208uY0) obj2;
                arrayList2.add(new C8208uY0(c8208uY1.a, C2493Xz.a(c8208uY1.b, i3)));
                i3 = i6;
            }
            if (arrayList2.isEmpty()) {
                return SY.a;
            }
            arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
            it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((C8208uY0) it2.next()).b);
            }
            List<C2493Xz> listK0 = AbstractC6552oM.k0(AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList3, new C4861i22(new C4861i22(new G30(c9632zrK, 10), 3), 4)), i2), B52.b(C2248Vp2.Z, C2248Vp2.a0));
            arrayList4 = new ArrayList(listK0.size());
            arrayList5 = new ArrayList(listK0.size());
            for (C2493Xz c2493Xz5 : listK0) {
                c8208uY0 = (C8208uY0) AbstractC6552oM.L(c2493Xz5.a, arrayList2);
                if (c8208uY0 == null && (accessibilityNodeInfo = c8208uY0.a) != null) {
                    C2493Xz c2493XzA = C2493Xz.a(c2493Xz5, arrayList5.size() + 1);
                    arrayList5.add(c2493XzA);
                    arrayList4.add(new XZ1(c2493XzA.a, accessibilityNodeInfo, c2493XzA.e, c2493XzA.c(), YZ1.a(accessibilityNodeInfo)));
                }
            }
            if (arrayList5.isEmpty()) {
                return SY.b;
            }
            if (z3) {
                LinkedHashMap linkedHashMap4 = YZ1.a;
                strJ2 = mayaAccessibilityService2.J();
                synchronized (YZ1.a) {
                    try {
                        sz2 = YZ1.c;
                        if (sz2 != null) {
                            numValueOf = Integer.valueOf(sz2.a);
                        } else {
                            numValueOf = null;
                        }
                        i5 = 100;
                        if (numValueOf != null && numValueOf.intValue() == 100) {
                            i5 = 200;
                        }
                        HashMap map2 = YZ1.b;
                        linkedHashMap3 = new LinkedHashMap();
                        for (Map.Entry entry : map2.entrySet()) {
                            if (((SZ1) entry.getValue()) != sz2) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        it4 = linkedHashMap3.keySet().iterator();
                        while (it4.hasNext()) {
                            int iIntValue = ((Number) it4.next()).intValue();
                            YZ1.a.remove(Integer.valueOf(iIntValue));
                            YZ1.b.remove(Integer.valueOf(iIntValue));
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        sz3 = new SZ1(jCurrentTimeMillis, i5, strJ2);
                        YZ1.d = jCurrentTimeMillis;
                        YZ1.c = sz3;
                        for (XZ1 xz1 : arrayList4) {
                            int i9 = xz1.a + i5;
                            YZ1.a.put(Integer.valueOf(i9), new XZ1(i9, xz1.b, xz1.c, xz1.d, xz1.e));
                            YZ1.b.put(Integer.valueOf(i9), sz3);
                        }
                        LinkedHashMap linkedHashMap5 = YZ1.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                i4 = i5;
            } else {
                LinkedHashMap linkedHashMap6 = YZ1.a;
                strJ = mayaAccessibilityService2.J();
                linkedHashMap = YZ1.a;
                synchronized (linkedHashMap) {
                    try {
                        linkedHashMap.clear();
                        YZ1.b.clear();
                        YZ1.d = System.currentTimeMillis();
                        sz1 = new SZ1(System.currentTimeMillis(), 0, strJ);
                        YZ1.c = sz1;
                        for (XZ1 xz2 : arrayList4) {
                            YZ1.a.put(Integer.valueOf(xz2.a), xz2);
                            YZ1.b.put(Integer.valueOf(xz2.a), sz1);
                        }
                        LinkedHashMap linkedHashMap7 = YZ1.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                i4 = 0;
            }
            map = new HashMap();
            for (C2493Xz c2493Xz6 : arrayList5) {
                if (!c2493Xz6.c().equals("(no label)")) {
                    String strC2 = c2493Xz6.c();
                    num = (Integer) map.get(c2493Xz6.c());
                    if (num == null) {
                        num = 0;
                    }
                    map.put(strC2, Integer.valueOf(num.intValue() + 1));
                }
            }
            linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : map.entrySet()) {
                if (((Number) entry2.getValue()).intValue() > 1) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            setKeySet = linkedHashMap2.keySet();
            arrayList6 = new ArrayList();
            for (Object obj3 : arrayList5) {
                if (((C2493Xz) obj3).g) {
                    arrayList6.add(obj3);
                }
            }
            it3 = arrayList6.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    iE = ((C2493Xz) next).e.e();
                    do {
                        next2 = it3.next();
                        iE2 = ((C2493Xz) next2).e.e();
                        if (iE < iE2) {
                            next = next2;
                            iE = iE2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            c2493Xz = (C2493Xz) next;
            if (c2493Xz == null && !c2493Xz.c().equals("(no label)")) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj4 : arrayList5) {
                    c2493Xz3 = (C2493Xz) obj4;
                    if (c2493Xz3 == c2493Xz && !c2493Xz3.g && c2493Xz3.c().equals("(no label)") && c2493Xz3.d == null) {
                        C9632zr c9632zr = c2493Xz3.e;
                        int iE4 = c9632zr.e();
                        C9632zr c9632zr2 = c2493Xz.e;
                        if (iE4 >= c9632zr2.b && c9632zr.e() <= c9632zr2.d + 300 && c9632zr.d() > c9632zr2.d()) {
                            arrayList8.add(obj4);
                        }
                    }
                }
                c2493Xz2 = (C2493Xz) AbstractC6552oM.X(arrayList8, B52.b(C2248Vp2.X, C2248Vp2.Y));
            } else {
                c2493Xz2 = null;
            }
            arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
            for (C2493Xz c2493Xz7 : arrayList5) {
                sb = new StringBuilder("#");
                sb.append(c2493Xz7.a + i4);
                sb.append(" [");
                c7675sZ.getClass();
                if (c2493Xz7.g) {
                    str = "input";
                } else if (c2493Xz7.i) {
                    str = "switch";
                } else if (c2493Xz7.f) {
                    str = "button";
                } else {
                    str = "icon";
                }
                sb.append(str);
                sb.append("] \"");
                sb.append(c2493Xz7.c());
                sb.append('\"');
                if (c2493Xz7.d != null) {
                    sb.append(" #");
                    sb.append(c2493Xz7.d);
                }
                sb.append(" at (");
                sb.append(c2493Xz7.e.d());
                sb.append(", ");
                sb.append(c2493Xz7.e.e());
                sb.append(')');
                if (c2493Xz7.i) {
                    if (c2493Xz7.j) {
                        str2 = "  [currently ON]";
                    } else {
                        str2 = "  [currently OFF]";
                    }
                    sb.append(str2);
                }
                if (!c2493Xz7.h) {
                    sb.append("  (disabled)");
                }
                if (setKeySet.contains(c2493Xz7.c())) {
                    sb.append("  (label repeats — tap it by #N, not by name)");
                }
                if (c2493Xz7 == c2493Xz2) {
                    sb.append("  ← probably the SEND button");
                }
                arrayList7.add(sb.toString());
            }
            int size = arrayList2.size();
            C1018Ju c1018Ju = new C1018Ju();
            c1018Ju.c = arrayList7;
            c1018Ju.a = size;
            c1018Ju.b = zBooleanValue;
            return new TY(c1018Ju);
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z4 = xy.U;
        int i10 = xy.T;
        MayaAccessibilityService mayaAccessibilityService3 = xy.S;
        C7675sZ c7675sZ2 = xy.R;
        Gg3.i(obj);
        z3 = z4;
        mayaAccessibilityService2 = mayaAccessibilityService3;
        objE = obj;
        i2 = i10;
        c7675sZ = c7675sZ2;
        zBooleanValue = ((Boolean) objE).booleanValue();
        c9632zrK = mayaAccessibilityService2.K();
        ArrayList arrayListB2 = mayaAccessibilityService2.b();
        hashSet = new HashSet();
        arrayList = new ArrayList();
        it = arrayListB2.iterator();
        while (it.hasNext()) {
            next3 = it.next();
            c2493Xz4 = ((C8208uY0) next3).b;
            c7675sZ.getClass();
            if (c2493Xz4.g) {
                str3 = "input";
            } else if (c2493Xz4.i) {
                str3 = "switch";
            } else if (c2493Xz4.f) {
                str3 = "button";
            } else {
                str3 = "icon";
            }
            String strC3 = c2493Xz4.c();
            String str5 = c2493Xz4.d;
            int iD2 = c2493Xz4.e.d();
            int iE5 = c2493Xz4.e.e();
            Iterator it6 = it;
            sbC = AbstractC2868ab2.c(str3, "|", strC3, "|", str5);
            sbC.append("|");
            sbC.append(iD2);
            sbC.append(",");
            sbC.append(iE5);
            if (hashSet.add(sbC.toString())) {
                arrayList.add(next3);
            }
            it = it6;
        }
        arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        i3 = 0;
        while (r3.hasNext()) {
            i6 = i3 + 1;
            if (i3 >= 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C8208uY0 c8208uY2 = (C8208uY0) obj2;
            arrayList2.add(new C8208uY0(c8208uY2.a, C2493Xz.a(c8208uY2.b, i3)));
            i3 = i6;
        }
        if (arrayList2.isEmpty()) {
            return SY.a;
        }
        arrayList3 = new ArrayList(AbstractC7088qM.r(arrayList2, 10));
        it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((C8208uY0) it2.next()).b);
        }
        List<C2493Xz> listK1 = AbstractC6552oM.k0(AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList3, new C4861i22(new C4861i22(new G30(c9632zrK, 10), 3), 4)), i2), B52.b(C2248Vp2.Z, C2248Vp2.a0));
        arrayList4 = new ArrayList(listK1.size());
        arrayList5 = new ArrayList(listK1.size());
        while (r2.hasNext()) {
            c8208uY0 = (C8208uY0) AbstractC6552oM.L(c2493Xz5.a, arrayList2);
            if (c8208uY0 == null) {
            }
        }
        if (arrayList5.isEmpty()) {
            return SY.b;
        }
        if (z3) {
            LinkedHashMap linkedHashMap8 = YZ1.a;
            strJ2 = mayaAccessibilityService2.J();
            synchronized (YZ1.a) {
                sz2 = YZ1.c;
                if (sz2 != null) {
                    numValueOf = Integer.valueOf(sz2.a);
                } else {
                    numValueOf = null;
                }
                i5 = 100;
                if (numValueOf != null) {
                    i5 = 200;
                }
                HashMap map3 = YZ1.b;
                linkedHashMap3 = new LinkedHashMap();
                while (r9.hasNext()) {
                    if (((SZ1) entry.getValue()) != sz2) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                it4 = linkedHashMap3.keySet().iterator();
                while (it4.hasNext()) {
                    int iIntValue2 = ((Number) it4.next()).intValue();
                    YZ1.a.remove(Integer.valueOf(iIntValue2));
                    YZ1.b.remove(Integer.valueOf(iIntValue2));
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                sz3 = new SZ1(jCurrentTimeMillis2, i5, strJ2);
                YZ1.d = jCurrentTimeMillis2;
                YZ1.c = sz3;
                while (r0.hasNext()) {
                    int i11 = xz1.a + i5;
                    YZ1.a.put(Integer.valueOf(i11), new XZ1(i11, xz1.b, xz1.c, xz1.d, xz1.e));
                    YZ1.b.put(Integer.valueOf(i11), sz3);
                }
                LinkedHashMap linkedHashMap9 = YZ1.a;
                i4 = i5;
            }
        } else {
            LinkedHashMap linkedHashMap10 = YZ1.a;
            strJ = mayaAccessibilityService2.J();
            linkedHashMap = YZ1.a;
            synchronized (linkedHashMap) {
                linkedHashMap.clear();
                YZ1.b.clear();
                YZ1.d = System.currentTimeMillis();
                sz1 = new SZ1(System.currentTimeMillis(), 0, strJ);
                YZ1.c = sz1;
                while (r0.hasNext()) {
                    YZ1.a.put(Integer.valueOf(xz2.a), xz2);
                    YZ1.b.put(Integer.valueOf(xz2.a), sz1);
                }
                LinkedHashMap linkedHashMap11 = YZ1.a;
                i4 = 0;
            }
        }
        map = new HashMap();
        while (r2.hasNext()) {
            if (!c2493Xz6.c().equals("(no label)")) {
                String strC4 = c2493Xz6.c();
                num = (Integer) map.get(c2493Xz6.c());
                if (num == null) {
                    num = 0;
                }
                map.put(strC4, Integer.valueOf(num.intValue() + 1));
            }
        }
        linkedHashMap2 = new LinkedHashMap();
        while (r0.hasNext()) {
            if (((Number) entry2.getValue()).intValue() > 1) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        setKeySet = linkedHashMap2.keySet();
        arrayList6 = new ArrayList();
        while (r3.hasNext()) {
            if (((C2493Xz) obj3).g) {
                arrayList6.add(obj3);
            }
        }
        it3 = arrayList6.iterator();
        if (it3.hasNext()) {
            next = null;
        } else {
            next = it3.next();
            if (it3.hasNext()) {
                iE = ((C2493Xz) next).e.e();
                do {
                    next2 = it3.next();
                    iE2 = ((C2493Xz) next2).e.e();
                    if (iE < iE2) {
                        next = next2;
                        iE = iE2;
                    }
                } while (it3.hasNext());
            }
        }
        c2493Xz = (C2493Xz) next;
        if (c2493Xz == null) {
            c2493Xz2 = null;
        } else {
            ArrayList arrayList9 = new ArrayList();
            while (r9.hasNext()) {
                c2493Xz3 = (C2493Xz) obj4;
                if (c2493Xz3 == c2493Xz) {
                }
            }
            c2493Xz2 = (C2493Xz) AbstractC6552oM.X(arrayList9, B52.b(C2248Vp2.X, C2248Vp2.Y));
        }
        arrayList7 = new ArrayList(AbstractC7088qM.r(arrayList5, 10));
        while (r3.hasNext()) {
            sb = new StringBuilder("#");
            sb.append(c2493Xz7.a + i4);
            sb.append(" [");
            c7675sZ.getClass();
            if (c2493Xz7.g) {
                str = "input";
            } else if (c2493Xz7.i) {
                str = "switch";
            } else if (c2493Xz7.f) {
                str = "button";
            } else {
                str = "icon";
            }
            sb.append(str);
            sb.append("] \"");
            sb.append(c2493Xz7.c());
            sb.append('\"');
            if (c2493Xz7.d != null) {
                sb.append(" #");
                sb.append(c2493Xz7.d);
            }
            sb.append(" at (");
            sb.append(c2493Xz7.e.d());
            sb.append(", ");
            sb.append(c2493Xz7.e.e());
            sb.append(')');
            if (c2493Xz7.i) {
                if (c2493Xz7.j) {
                    str2 = "  [currently ON]";
                } else {
                    str2 = "  [currently OFF]";
                }
                sb.append(str2);
            }
            if (!c2493Xz7.h) {
                sb.append("  (disabled)");
            }
            if (setKeySet.contains(c2493Xz7.c())) {
                sb.append("  (label repeats — tap it by #N, not by name)");
            }
            if (c2493Xz7 == c2493Xz2) {
                sb.append("  ← probably the SEND button");
            }
            arrayList7.add(sb.toString());
        }
        int size2 = arrayList2.size();
        C1018Ju c1018Ju2 = new C1018Ju();
        c1018Ju2.c = arrayList7;
        c1018Ju2.a = size2;
        c1018Ju2.b = zBooleanValue;
        return new TY(c1018Ju2);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU, MayaAccessibilityService mayaAccessibilityService, String str, String str2, boolean z) {
        ZY zy;
        boolean z2;
        String strConcat;
        K42 k42;
        String str3;
        F42 f42;
        String str4;
        String str5;
        K42 k43;
        if (interfaceC4174fU instanceof ZY) {
            zy = (ZY) interfaceC4174fU;
            int i = zy.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zy.Y = i - Integer.MIN_VALUE;
            } else {
                zy = new ZY(this, interfaceC4174fU);
            }
        } else {
            zy = new ZY(this, interfaceC4174fU);
        }
        Object obj = zy.W;
        XU xu = XU.O;
        int i2 = zy.Y;
        if (i2 == 0) {
            Gg3.i(obj);
            String strJ = mayaAccessibilityService.J();
            if (strJ == null) {
                return null;
            }
            List list = C5037ih0.a;
            if (!C5037ih0.n.contains(strJ)) {
                return null;
            }
            C8476vY0 c8476vY0F = mayaAccessibilityService.F();
            if (C5037ih0.a(str)) {
                z2 = !AbstractC6642og3.h(AbstractC6642og3.g(str), C5037ih0.l) ? true : !AbstractC6642og3.a(AbstractC6642og3.g(c8476vY0F.a), C5037ih0.m);
            } else {
                z2 = false;
            }
            if (!z2) {
                return null;
            }
            strConcat = "browser-final|".concat(strJ);
            k42 = K42.a;
            if (z) {
                String string = AbstractC5868ln2.s0(str).toString();
                zy.R = str;
                zy.S = strJ;
                zy.T = strConcat;
                zy.U = k42;
                zy.V = z;
                zy.Y = 1;
                Enum enumC = K42.a.c(strConcat, string, str2, 1500L, (24 & 16) != 0, zy);
                if (enumC == xu) {
                    return xu;
                }
                str4 = str;
                str5 = strConcat;
                k43 = k42;
                str3 = strJ;
                obj = enumC;
            } else {
                str3 = strJ;
                f42 = null;
            }
            if (f42 == F42.O) {
                return null;
            }
            if (f42 != F42.Q) {
                K42.o(k42, strConcat, AbstractC5868ln2.s0(str).toString(), false, 12);
            }
            File file = AbstractC3806e6.a;
            StringBuilder sbN = AbstractC0094Ax.n("TAP final held label=", AbstractC0094Ax.g(str, 30), " pkg=", str3, " confirmed=");
            sbN.append(z);
            AbstractC3806e6.c(sbN.toString());
            String string2 = AbstractC5868ln2.s0(str).toString();
            if (f42 == F42.P) {
                f42 = F42.R;
            }
            k42.getClass();
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("CONFIRM_REQUIRED — '", string2, "' aakhri button hai (form jayega / paisa lag sakta hai), abhi NAHI dabaya. User ko ek line me batao kya bhara hai aur poochho \"dabaa dun?\". Haan ke baad wahi tap dobara confirmed=true ke saath.", K42.l(f42)), true);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = zy.V;
        k43 = zy.U;
        str5 = zy.T;
        str3 = zy.S;
        str4 = zy.R;
        Gg3.i(obj);
        f42 = (F42) obj;
        k42 = k43;
        strConcat = str5;
        str = str4;
        if (f42 == F42.O) {
            return null;
        }
        if (f42 != F42.Q) {
            K42.o(k42, strConcat, AbstractC5868ln2.s0(str).toString(), false, 12);
        }
        File file2 = AbstractC3806e6.a;
        StringBuilder sbN2 = AbstractC0094Ax.n("TAP final held label=", AbstractC0094Ax.g(str, 30), " pkg=", str3, " confirmed=");
        sbN2.append(z);
        AbstractC3806e6.c(sbN2.toString());
        String string3 = AbstractC5868ln2.s0(str).toString();
        if (f42 == F42.P) {
            f42 = F42.R;
        }
        k42.getClass();
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("CONFIRM_REQUIRED — '", string3, "' aakhri button hai (form jayega / paisa lag sakta hai), abhi NAHI dabaya. User ko ek line me batao kya bhara hai aur poochho \"dabaa dun?\". Haan ke baad wahi tap dobara confirmed=true ke saath.", K42.l(f42)), true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(MayaAccessibilityService mayaAccessibilityService, int i, boolean z, InterfaceC4174fU interfaceC4174fU) {
        C2856aZ c2856aZ;
        C1018Ju c1018Ju;
        if (interfaceC4174fU instanceof C2856aZ) {
            c2856aZ = (C2856aZ) interfaceC4174fU;
            int i2 = c2856aZ.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2856aZ.T = i2 - Integer.MIN_VALUE;
            } else {
                c2856aZ = new C2856aZ(this, interfaceC4174fU);
            }
        } else {
            c2856aZ = new C2856aZ(this, interfaceC4174fU);
        }
        C2856aZ c2856aZ2 = c2856aZ;
        Object objF = c2856aZ2.R;
        Object obj = XU.O;
        int i3 = c2856aZ2.T;
        if (i3 == 0) {
            Gg3.i(objF);
            c2856aZ2.T = 1;
            objF = f(mayaAccessibilityService, i, true, z, c2856aZ2);
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
        }
        TY ty = objF instanceof TY ? (TY) objF : null;
        return (ty == null || (c1018Ju = ty.a) == null) ? " read_screen_elements phir se call karo aur naya #id use karo." : AbstractC1329Mu.h("\nScreen ki NAYI list neeche hai (naye #id; purane wale ab nahi chalenge) — inhi me se tap_element(id=N) karo, dobara padhne ki zarurat nahi:\n", c1018Ju.a());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3124bZ c3124bZ;
        C7675sZ c7675sZ;
        if (interfaceC4174fU instanceof C3124bZ) {
            c3124bZ = (C3124bZ) interfaceC4174fU;
            int i = c3124bZ.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3124bZ.V = i - Integer.MIN_VALUE;
            } else {
                c3124bZ = new C3124bZ(this, interfaceC4174fU);
            }
        } else {
            c3124bZ = new C3124bZ(this, interfaceC4174fU);
        }
        Object objA = c3124bZ.T;
        XU xu = XU.O;
        int i2 = c3124bZ.V;
        if (i2 == 0) {
            Gg3.i(objA);
            c3124bZ.R = this;
            c3124bZ.S = interfaceC0139Bi0;
            c3124bZ.V = 1;
            objA = C3775e.a.a(2500L, c3124bZ);
            if (objA == xu) {
                return xu;
            }
            c7675sZ = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0139Bi0 = c3124bZ.S;
            c7675sZ = c3124bZ.R;
            Gg3.i(objA);
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            c7675sZ.getClass();
            return p();
        }
        YZ1.b();
        if (((Boolean) interfaceC0139Bi0.k(mayaAccessibilityService)).booleanValue()) {
            return AbstractC0094Ax.r("success", "message", "Done.", true);
        }
        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Phone ne ye navigation (home/back/recents) nahi li — kuch NAHI hua.", false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "error");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0264  */
    /* JADX WARN: Code duplicated, block: B:106:0x0268  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:40:0x011c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x011d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:45:0x012b  */
    /* JADX WARN: Code duplicated, block: B:47:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0135  */
    /* JADX WARN: Code duplicated, block: B:53:0x013b  */
    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x0146  */
    /* JADX WARN: Code duplicated, block: B:59:0x0149  */
    /* JADX WARN: Code duplicated, block: B:62:0x0162 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0163  */
    /* JADX WARN: Code duplicated, block: B:66:0x016f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x017b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0184  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x020e  */
    /* JADX WARN: Code duplicated, block: B:95:0x021a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0247  */
    /* JADX WARN: Code duplicated, block: B:99:0x024b  */
    /* JADX WARN: Instruction removed from duplicated block: B:91:0x01f1, please report this as an issue */
    public final Object j(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3391cZ c3391cZ;
        long jCurrentTimeMillis;
        C7675sZ c7675sZ;
        long j;
        C7675sZ c7675sZ2;
        C6102mg c6102mg;
        AbstractC1901Sh abstractC1901Sh;
        JSONObject jSONObjectR;
        int i;
        Object objC;
        String str2;
        AbstractC1901Sh abstractC1901Sh2;
        C7675sZ c7675sZ3;
        AbstractC2525Yh abstractC2525Yh;
        boolean z;
        C2421Xh c2421Xh;
        C0854If c0854If;
        C2421Xh c2421Xh2;
        String strD;
        String str3;
        Object objA;
        String str4;
        C0854If c0854If2;
        String str5;
        String str6;
        C0854If c0854If3;
        String str7;
        MayaAccessibilityService mayaAccessibilityService;
        String strK;
        String str8;
        String str9;
        C7675sZ c7675sZ4;
        String str10;
        String str11 = str;
        if (interfaceC4174fU instanceof C3391cZ) {
            c3391cZ = (C3391cZ) interfaceC4174fU;
            int i2 = c3391cZ.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3391cZ.Z = i2 - Integer.MIN_VALUE;
            } else {
                c3391cZ = new C3391cZ(this, interfaceC4174fU);
            }
        } else {
            c3391cZ = new C3391cZ(this, interfaceC4174fU);
        }
        Object objX = c3391cZ.X;
        XU xu = XU.O;
        int i3 = c3391cZ.Z;
        String str12 = "";
        String str13 = "success";
        String str14 = "message";
        if (i3 != 0) {
            if (i3 == 1) {
                jCurrentTimeMillis = c3391cZ.W;
                str11 = c3391cZ.S;
                c7675sZ = c3391cZ.R;
                Gg3.i(objX);
            } else {
                if (i3 == 2) {
                    str12 = "";
                    long j2 = c3391cZ.W;
                    C6102mg c6102mg2 = (C6102mg) c3391cZ.T;
                    String str15 = c3391cZ.S;
                    C7675sZ c7675sZ5 = c3391cZ.R;
                    Gg3.i(objX);
                    j = j2;
                    c7675sZ2 = c7675sZ5;
                    c6102mg = c6102mg2;
                    str11 = str15;
                    abstractC1901Sh = (AbstractC1901Sh) objX;
                    if (abstractC1901Sh instanceof C1589Ph) {
                        String str16 = ((C1589Ph) abstractC1901Sh).a.a;
                        c3391cZ.R = c7675sZ2;
                        c3391cZ.S = str11;
                        c3391cZ.T = abstractC1901Sh;
                        c3391cZ.Z = 3;
                        i = 4;
                        objC = c6102mg.c(str11, str16, j, c3391cZ);
                        if (objC == xu) {
                            return xu;
                        }
                        str2 = str11;
                        abstractC1901Sh2 = abstractC1901Sh;
                        objX = objC;
                        c7675sZ3 = c7675sZ2;
                        abstractC2525Yh = (AbstractC2525Yh) objX;
                        z = abstractC2525Yh instanceof C2421Xh;
                        if (z) {
                            c2421Xh = (C2421Xh) abstractC2525Yh;
                        } else {
                            c2421Xh = null;
                        }
                        if (c2421Xh != null) {
                            c0854If = ((C1589Ph) abstractC1901Sh2).a;
                        } else {
                            c0854If = ((C1589Ph) abstractC1901Sh2).a;
                        }
                        if (z) {
                            c2421Xh2 = (C2421Xh) abstractC2525Yh;
                        } else {
                            c2421Xh2 = null;
                        }
                        if (c2421Xh2 != null) {
                            strD = AbstractC2629Zh.d(c2421Xh2, str2);
                        } else {
                            strD = null;
                        }
                        if (strD == null) {
                            strD = str12;
                        }
                        str3 = c0854If.a;
                        c3391cZ.R = c7675sZ3;
                        c3391cZ.S = str2;
                        c3391cZ.T = c0854If;
                        c3391cZ.U = strD;
                        c3391cZ.V = str3;
                        c3391cZ.Z = i;
                        c7675sZ3.getClass();
                        objA = C3775e.a.a(2500L, c3391cZ);
                        if (objA == xu) {
                            return xu;
                        }
                        str4 = str2;
                        c0854If2 = c0854If;
                        str5 = str3;
                        str6 = strD;
                        objX = objA;
                        str7 = str4;
                        mayaAccessibilityService = (MayaAccessibilityService) objX;
                        if (mayaAccessibilityService != null) {
                            strK = mayaAccessibilityService.k();
                        } else {
                            strK = null;
                        }
                        if (AbstractC2894ag3.b(strK, str5)) {
                            String strK2 = AbstractC7055qD2.k(str6, c0854If2.b, " pehle se hi khula hai — isi screen pe kaam karo, dobara khol nahi raha.", str5.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : str12);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(str13, true);
                            jSONObject.put(str14, strK2);
                            c7675sZ3.getClass();
                            r(str5, jSONObject);
                            return jSONObject;
                        }
                        str8 = str14;
                        str9 = str13;
                        String str17 = c0854If2.b;
                        c3391cZ.R = c7675sZ3;
                        c3391cZ.S = str6;
                        c3391cZ.T = str5;
                        c3391cZ.U = null;
                        c3391cZ.V = null;
                        c3391cZ.Z = 5;
                        objX = c7675sZ3.k(str17, str5, str7, c3391cZ);
                        if (objX == xu) {
                            return xu;
                        }
                        c7675sZ4 = c7675sZ3;
                    } else if (abstractC1901Sh instanceof C1485Oh) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", str11, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), str11, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
                        if (!AbstractC8011tn2.o("ambiguous")) {
                            jSONObjectR.put("_reason", "ambiguous");
                        }
                    } else {
                        if (abstractC1901Sh instanceof C1797Rh) {
                            throw new C6288nN();
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(str11, ((C1797Rh) abstractC1901Sh).a), false);
                        if (!AbstractC8011tn2.o("not_found")) {
                            jSONObjectR.put("_reason", "not_found");
                        }
                    }
                    return jSONObjectR;
                }
                if (i3 == 3) {
                    abstractC1901Sh2 = (AbstractC1901Sh) c3391cZ.T;
                    String str18 = c3391cZ.S;
                    c7675sZ3 = c3391cZ.R;
                    Gg3.i(objX);
                    str2 = str18;
                    str12 = "";
                    i = 4;
                    abstractC2525Yh = (AbstractC2525Yh) objX;
                    z = abstractC2525Yh instanceof C2421Xh;
                    if (z) {
                        c2421Xh = (C2421Xh) abstractC2525Yh;
                    } else {
                        c2421Xh = null;
                    }
                    if (c2421Xh != null || (c0854If3 = c2421Xh.a) == null) {
                        c0854If = ((C1589Ph) abstractC1901Sh2).a;
                    } else {
                        c0854If = c0854If3;
                    }
                    if (z) {
                        c2421Xh2 = (C2421Xh) abstractC2525Yh;
                    } else {
                        c2421Xh2 = null;
                    }
                    if (c2421Xh2 != null) {
                        strD = AbstractC2629Zh.d(c2421Xh2, str2);
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = str12;
                    }
                    str3 = c0854If.a;
                    c3391cZ.R = c7675sZ3;
                    c3391cZ.S = str2;
                    c3391cZ.T = c0854If;
                    c3391cZ.U = strD;
                    c3391cZ.V = str3;
                    c3391cZ.Z = i;
                    c7675sZ3.getClass();
                    objA = C3775e.a.a(2500L, c3391cZ);
                    if (objA == xu) {
                        return xu;
                    }
                    str4 = str2;
                    c0854If2 = c0854If;
                    str5 = str3;
                    str6 = strD;
                    objX = objA;
                    str7 = str4;
                    mayaAccessibilityService = (MayaAccessibilityService) objX;
                    if (mayaAccessibilityService != null) {
                        strK = mayaAccessibilityService.k();
                    } else {
                        strK = null;
                    }
                    if (AbstractC2894ag3.b(strK, str5)) {
                        String strK3 = AbstractC7055qD2.k(str6, c0854If2.b, " pehle se hi khula hai — isi screen pe kaam karo, dobara khol nahi raha.", str5.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : str12);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(str13, true);
                        jSONObject2.put(str14, strK3);
                        c7675sZ3.getClass();
                        r(str5, jSONObject2);
                        return jSONObject2;
                    }
                    str8 = str14;
                    str9 = str13;
                    String str19 = c0854If2.b;
                    c3391cZ.R = c7675sZ3;
                    c3391cZ.S = str6;
                    c3391cZ.T = str5;
                    c3391cZ.U = null;
                    c3391cZ.V = null;
                    c3391cZ.Z = 5;
                    objX = c7675sZ3.k(str19, str5, str7, c3391cZ);
                    if (objX == xu) {
                        return xu;
                    }
                    c7675sZ4 = c7675sZ3;
                } else if (i3 == 4) {
                    str5 = c3391cZ.V;
                    str6 = c3391cZ.U;
                    C0854If c0854If4 = (C0854If) c3391cZ.T;
                    String str20 = c3391cZ.S;
                    C7675sZ c7675sZ6 = c3391cZ.R;
                    Gg3.i(objX);
                    str14 = "message";
                    str13 = "success";
                    str12 = "";
                    str4 = str20;
                    c0854If2 = c0854If4;
                    c7675sZ3 = c7675sZ6;
                    str7 = str4;
                    mayaAccessibilityService = (MayaAccessibilityService) objX;
                    if (mayaAccessibilityService != null) {
                        strK = mayaAccessibilityService.k();
                    } else {
                        strK = null;
                    }
                    if (AbstractC2894ag3.b(strK, str5)) {
                        String strK4 = AbstractC7055qD2.k(str6, c0854If2.b, " pehle se hi khula hai — isi screen pe kaam karo, dobara khol nahi raha.", str5.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : str12);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put(str13, true);
                        jSONObject3.put(str14, strK4);
                        c7675sZ3.getClass();
                        r(str5, jSONObject3);
                        return jSONObject3;
                    }
                    str8 = str14;
                    str9 = str13;
                    String str110 = c0854If2.b;
                    c3391cZ.R = c7675sZ3;
                    c3391cZ.S = str6;
                    c3391cZ.T = str5;
                    c3391cZ.U = null;
                    c3391cZ.V = null;
                    c3391cZ.Z = 5;
                    objX = c7675sZ3.k(str110, str5, str7, c3391cZ);
                    if (objX == xu) {
                        return xu;
                    }
                    c7675sZ4 = c7675sZ3;
                } else {
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) c3391cZ.T;
                    str6 = c3391cZ.S;
                    c7675sZ4 = c3391cZ.R;
                    Gg3.i(objX);
                    str12 = "";
                    str8 = "message";
                    str9 = "success";
                }
            }
            jSONObjectR = (JSONObject) objX;
            str10 = str5.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : str12;
            if (str10.length() > 0 && jSONObjectR.optBoolean(str9)) {
                jSONObjectR.put(str8, jSONObjectR.optString(str8) + str10);
            }
            if (str6.length() > 0) {
                jSONObjectR.put(str8, str6 + jSONObjectR.optString(str8));
            }
            c7675sZ4.getClass();
            r(str5, jSONObjectR);
            return jSONObjectR;
        }
        Gg3.i(objX);
        jCurrentTimeMillis = System.currentTimeMillis();
        C8770wd3 c8770wd3 = UG.c;
        c3391cZ.R = this;
        c3391cZ.S = str11;
        c3391cZ.W = jCurrentTimeMillis;
        c3391cZ.Z = 1;
        objX = c8770wd3.x(c3391cZ, this.a, str11);
        if (objX == xu) {
            return xu;
        }
        c7675sZ = this;
        String str21 = (String) objX;
        if (str21 != null) {
            return AbstractC0094Ax.r("success", "message", str21, true);
        }
        YZ1.b();
        C6102mg c6102mgH = C6102mg.m.H(c7675sZ.a);
        c3391cZ.R = c7675sZ;
        c3391cZ.S = str11;
        c3391cZ.T = c6102mgH;
        c3391cZ.W = jCurrentTimeMillis;
        c3391cZ.Z = 2;
        Object objG = c6102mgH.g(str11, c3391cZ);
        if (objG == xu) {
            return xu;
        }
        j = jCurrentTimeMillis;
        c7675sZ2 = c7675sZ;
        c6102mg = c6102mgH;
        objX = objG;
        abstractC1901Sh = (AbstractC1901Sh) objX;
        if (abstractC1901Sh instanceof C1589Ph) {
            String str111 = ((C1589Ph) abstractC1901Sh).a.a;
            c3391cZ.R = c7675sZ2;
            c3391cZ.S = str11;
            c3391cZ.T = abstractC1901Sh;
            c3391cZ.Z = 3;
            i = 4;
            objC = c6102mg.c(str11, str111, j, c3391cZ);
            if (objC == xu) {
                return xu;
            }
            str2 = str11;
            abstractC1901Sh2 = abstractC1901Sh;
            objX = objC;
            c7675sZ3 = c7675sZ2;
            abstractC2525Yh = (AbstractC2525Yh) objX;
            z = abstractC2525Yh instanceof C2421Xh;
            if (z) {
                c2421Xh = (C2421Xh) abstractC2525Yh;
            } else {
                c2421Xh = null;
            }
            if (c2421Xh != null) {
                c0854If = ((C1589Ph) abstractC1901Sh2).a;
            } else {
                c0854If = ((C1589Ph) abstractC1901Sh2).a;
            }
            if (z) {
                c2421Xh2 = (C2421Xh) abstractC2525Yh;
            } else {
                c2421Xh2 = null;
            }
            if (c2421Xh2 != null) {
                strD = AbstractC2629Zh.d(c2421Xh2, str2);
            } else {
                strD = null;
            }
            if (strD == null) {
                strD = str12;
            }
            str3 = c0854If.a;
            c3391cZ.R = c7675sZ3;
            c3391cZ.S = str2;
            c3391cZ.T = c0854If;
            c3391cZ.U = strD;
            c3391cZ.V = str3;
            c3391cZ.Z = i;
            c7675sZ3.getClass();
            objA = C3775e.a.a(2500L, c3391cZ);
            if (objA == xu) {
                return xu;
            }
            str4 = str2;
            c0854If2 = c0854If;
            str5 = str3;
            str6 = strD;
            objX = objA;
            str7 = str4;
            mayaAccessibilityService = (MayaAccessibilityService) objX;
            if (mayaAccessibilityService != null) {
                strK = mayaAccessibilityService.k();
            } else {
                strK = null;
            }
            if (AbstractC2894ag3.b(strK, str5)) {
                String strK5 = AbstractC7055qD2.k(str6, c0854If2.b, " pehle se hi khula hai — isi screen pe kaam karo, dobara khol nahi raha.", str5.equals("com.android.vending") ? " Agar user ko koi app INSTALL ya download karna hai to yahan khud search/type/tap MAT karo: run_tool(tool=\"install_app\", args_json='{\"name\": \"<app ka naam>\"}') ek hi call me sahi app dhoondh ke Install dabata hai aur phone pe check karta hai." : str12);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put(str13, true);
                jSONObject4.put(str14, strK5);
                c7675sZ3.getClass();
                r(str5, jSONObject4);
                return jSONObject4;
            }
            str8 = str14;
            str9 = str13;
            String str112 = c0854If2.b;
            c3391cZ.R = c7675sZ3;
            c3391cZ.S = str6;
            c3391cZ.T = str5;
            c3391cZ.U = null;
            c3391cZ.V = null;
            c3391cZ.Z = 5;
            objX = c7675sZ3.k(str112, str5, str7, c3391cZ);
            if (objX == xu) {
                return xu;
            }
            c7675sZ4 = c7675sZ3;
            jSONObjectR = (JSONObject) objX;
            if (str5.equals("com.android.vending")) {
            }
            if (str10.length() > 0) {
                jSONObjectR.put(str8, jSONObjectR.optString(str8) + str10);
            }
            if (str6.length() > 0) {
                jSONObjectR.put(str8, str6 + jSONObjectR.optString(str8));
            }
            c7675sZ4.getClass();
            r(str5, jSONObjectR);
        } else if (abstractC1901Sh instanceof C1485Oh) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", str11, "' pe ek se zyada app fit ho rahe hain: ", AbstractC6552oM.Q(((C1485Oh) abstractC1901Sh).a, ", ", null, null, C3673dc.d0, 30), ". User se pucho ki kaunsa wala chahiye. Jawab milte hi remember_app_name(spoken_name=\""), str11, "\", app=\"<jo unhone chuna>\") chalao — phir se poochna nahi padega — aur uske baad app khol do."), false);
            if (!AbstractC8011tn2.o("ambiguous")) {
                jSONObjectR.put("_reason", "ambiguous");
            }
        } else {
            if (abstractC1901Sh instanceof C1797Rh) {
                throw new C6288nN();
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC4743hb3.c(str11, ((C1797Rh) abstractC1901Sh).a), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put("_reason", "not_found");
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        C3659dZ c3659dZ;
        if (interfaceC4174fU instanceof C3659dZ) {
            c3659dZ = (C3659dZ) interfaceC4174fU;
            int i = c3659dZ.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3659dZ.U = i - Integer.MIN_VALUE;
            } else {
                c3659dZ = new C3659dZ(this, interfaceC4174fU);
            }
        } else {
            c3659dZ = new C3659dZ(this, interfaceC4174fU);
        }
        Object objE = c3659dZ.S;
        XU xu = XU.O;
        int i2 = c3659dZ.U;
        if (i2 == 0) {
            Gg3.i(objE);
            C0130Bg c0130Bg = C0130Bg.a;
            c3659dZ.R = str;
            c3659dZ.U = 1;
            objE = c0130Bg.e(this.a, str2, str3, c3659dZ);
            if (objE == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c3659dZ.R;
            Gg3.i(objE);
        }
        return Xa3.g((AbstractC9049xg) objE, str);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0205  */
    /* JADX WARN: Code duplicated, block: B:104:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0170 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0086  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x011d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a  */
    /* JADX WARN: Code duplicated, block: B:68:0x012e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0136  */
    /* JADX WARN: Code duplicated, block: B:73:0x014f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x0157  */
    /* JADX WARN: Code duplicated, block: B:79:0x0165  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x0196  */
    /* JADX WARN: Code duplicated, block: B:93:0x019b  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dc  */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x0157, please report this as an issue */
    public final Object l(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3926eZ c3926eZ;
        C7675sZ c7675sZ;
        MayaAccessibilityService mayaAccessibilityService;
        C7675sZ c7675sZ2;
        UY uy;
        String strF;
        C1018Ju c1018Ju;
        String str;
        String strJ;
        Object nu1;
        String str2;
        JSONObject jSONObject;
        int iY;
        JSONObject jSONObjectR;
        String strJ2;
        Object nu2;
        String str3;
        boolean zA;
        String strConcat;
        String str4;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof C3926eZ) {
            c3926eZ = (C3926eZ) interfaceC4174fU;
            int i = c3926eZ.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3926eZ.V = i - Integer.MIN_VALUE;
            } else {
                c3926eZ = new C3926eZ(this, interfaceC4174fU);
            }
        } else {
            c3926eZ = new C3926eZ(this, interfaceC4174fU);
        }
        C3926eZ c3926eZ2 = c3926eZ;
        Object objA = c3926eZ2.T;
        XU xu = XU.O;
        int i2 = c3926eZ2.V;
        if (i2 != 0) {
            if (i2 == 1) {
                C7675sZ c7675sZ3 = c3926eZ2.R;
                Gg3.i(objA);
                c7675sZ = c7675sZ3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mayaAccessibilityService = c3926eZ2.S;
                c7675sZ2 = c3926eZ2.R;
                Gg3.i(objA);
            }
            uy = (UY) objA;
            strF = null;
            str3 = null;
            if (AbstractC2894ag3.b(uy, SY.a)) {
                YZ1.b();
                iY = MayaAccessibilityService.Y(mayaAccessibilityService);
                if (1 > iY && iY < 4) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Is screen pe tap ya type karne layak koi button/field nahi mila (game, video, camera ya aisa app jo apne buttons ke naam nahi batata). Kuch tap NAHI hua. Screen dekhni ho to start_screen_share se dekho; user ke liye ek line: \"Is screen pe mujhe koi button nahi dikh raha, screen share kar do to dekh ke bataungi.\"", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR;
                }
                strJ2 = mayaAccessibilityService.J();
                if (strJ2 != null) {
                    try {
                        nu2 = c7675sZ2.a.getPackageManager().getApplicationLabel(c7675sZ2.a.getPackageManager().getApplicationInfo(strJ2, 0)).toString();
                    } catch (Throwable th) {
                        nu2 = new NU1(th);
                    }
                    str3 = (String) (nu2 instanceof NU1 ? null : nu2);
                }
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("SCREEN elements opaque tree=" + iY + " pkg=" + strJ2);
                zA = mayaAccessibilityService.s().a();
                if (str3 != null || (strConcat = str3.concat(" ka ")) == null) {
                    strConcat = "Is app ka ";
                }
                if (zA) {
                    str4 = "(3) likhna ho to field pe tap karke keyboard khulne do, phir type_text - wo keyboard wale field me seedha likh deti hai. ";
                } else {
                    str4 = "(3) is phone pe chhupe field me type nahi hota: likhna ho to write_clipboard se text copy karo aur user se field pe Paste karwao. ";
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.i(strConcat, iY, "ye page apne buttons/fields accessibility ko nahi dikhata (poori tree me sirf ", " node), isliye yahan koi #id nahi milega - read_screen_elements dobara karna bekaar hai. Kuch tap NAHI hua. ", AbstractC6079mb1.e("Kaam phir bhi hota hai: (1) screen DEKHO - screen share chalu ho to uska taaza frame, warna start_screen_share; (2) jo button/field dikhe us pe tap_coordinates(x, y, space='image'); ", str4, "User ko 'kuch nahi dikh raha' ya 'button nahi mila' MAT bolo.")), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            if (AbstractC2894ag3.b(uy, SY.b)) {
                YZ1.b();
                jSONObject = new JSONObject();
                jSONObject.put("success", false);
                jSONObject.put("message", "Screen padh nahi paayi — padhte-padhte screen badal gayi. Ek second ruk ke read_screen_elements dobara karo.");
                if (!AbstractC8011tn2.o("error")) {
                    jSONObject.put("_reason", "error");
                }
                return jSONObject;
            }
            if (uy instanceof TY) {
                throw new C6288nN();
            }
            c1018Ju = ((TY) uy).a;
            C9632zr c9632zrK = mayaAccessibilityService.K();
            if (c1018Ju.b) {
                str = "";
            } else {
                str = "WARNING: the screen was still changing when this was read, so it may describe the PREVIOUS screen. If what you expected isn't listed, call read_screen_elements again before tapping anything.\n";
            }
            strJ = mayaAccessibilityService.J();
            if (strJ != null) {
                try {
                    nu1 = c7675sZ2.a.getPackageManager().getApplicationLabel(c7675sZ2.a.getPackageManager().getApplicationInfo(strJ, 0)).toString();
                } catch (Throwable th2) {
                    nu1 = new NU1(th2);
                }
                str2 = (String) (nu1 instanceof NU1 ? null : nu1);
                if (str2 == null) {
                    str2 = strJ;
                }
                strF = AbstractC6079mb1.f("App in front: ", str2, " (", strJ, "). ");
            }
            if (strF == null) {
                strF = "";
            }
            int iG = c9632zrK.g();
            int iF = c9632zrK.f();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(strF);
            sb.append("Screen ");
            sb.append(iG);
            sb.append("x");
            String strL = AbstractC3708dj.l(sb, iF, "px. Tap any of these with tap_element(id=N) — that is exact. Actionable elements:");
            List list = (List) c1018Ju.c;
            int size = list.size();
            int i3 = c1018Ju.a;
            return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(strL, "\n", AbstractC6552oM.Q((List) c1018Ju.c, "\n", null, null, null, 62), size < i3 ? AbstractC1329Mu.g("\n(", i3 - list.size(), " less useful elements not shown — scroll or ask again if what you need is missing.)") : ""), true);
        }
        Gg3.i(objA);
        c3926eZ2.R = this;
        c3926eZ2.V = 1;
        objA = C3775e.a.a(2500L, c3926eZ2);
        if (objA == xu) {
            return xu;
        }
        c7675sZ = this;
        MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService2 == null) {
            c7675sZ.getClass();
            return p();
        }
        c3926eZ2.R = c7675sZ;
        c3926eZ2.S = mayaAccessibilityService2;
        c3926eZ2.V = 2;
        Object objF = c7675sZ.f(mayaAccessibilityService2, 60, false, true, c3926eZ2);
        if (objF == xu) {
            return xu;
        }
        mayaAccessibilityService = mayaAccessibilityService2;
        objA = objF;
        c7675sZ2 = c7675sZ;
        uy = (UY) objA;
        strF = null;
        str3 = null;
        if (AbstractC2894ag3.b(uy, SY.a)) {
            YZ1.b();
            iY = MayaAccessibilityService.Y(mayaAccessibilityService);
            if (1 > iY && iY < 4) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Is screen pe tap ya type karne layak koi button/field nahi mila (game, video, camera ya aisa app jo apne buttons ke naam nahi batata). Kuch tap NAHI hua. Screen dekhni ho to start_screen_share se dekho; user ke liye ek line: \"Is screen pe mujhe koi button nahi dikh raha, screen share kar do to dekh ke bataungi.\"", false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            strJ2 = mayaAccessibilityService.J();
            if (strJ2 != null) {
                nu2 = c7675sZ2.a.getPackageManager().getApplicationLabel(c7675sZ2.a.getPackageManager().getApplicationInfo(strJ2, 0)).toString();
                str3 = (String) (nu2 instanceof NU1 ? null : nu2);
            }
            File file2 = AbstractC3806e6.a;
            AbstractC3806e6.c("SCREEN elements opaque tree=" + iY + " pkg=" + strJ2);
            zA = mayaAccessibilityService.s().a();
            if (str3 != null) {
                strConcat = "Is app ka ";
            } else {
                strConcat = "Is app ka ";
            }
            if (zA) {
                str4 = "(3) likhna ho to field pe tap karke keyboard khulne do, phir type_text - wo keyboard wale field me seedha likh deti hai. ";
            } else {
                str4 = "(3) is phone pe chhupe field me type nahi hota: likhna ho to write_clipboard se text copy karo aur user se field pe Paste karwao. ";
            }
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.i(strConcat, iY, "ye page apne buttons/fields accessibility ko nahi dikhata (poori tree me sirf ", " node), isliye yahan koi #id nahi milega - read_screen_elements dobara karna bekaar hai. Kuch tap NAHI hua. ", AbstractC6079mb1.e("Kaam phir bhi hota hai: (1) screen DEKHO - screen share chalu ho to uska taaza frame, warna start_screen_share; (2) jo button/field dikhe us pe tap_coordinates(x, y, space='image'); ", str4, "User ko 'kuch nahi dikh raha' ya 'button nahi mila' MAT bolo.")), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        if (AbstractC2894ag3.b(uy, SY.b)) {
            YZ1.b();
            jSONObject = new JSONObject();
            jSONObject.put("success", false);
            jSONObject.put("message", "Screen padh nahi paayi — padhte-padhte screen badal gayi. Ek second ruk ke read_screen_elements dobara karo.");
            if (!AbstractC8011tn2.o("error")) {
                jSONObject.put("_reason", "error");
            }
            return jSONObject;
        }
        if (uy instanceof TY) {
            throw new C6288nN();
        }
        c1018Ju = ((TY) uy).a;
        C9632zr c9632zrK2 = mayaAccessibilityService.K();
        if (c1018Ju.b) {
            str = "";
        } else {
            str = "WARNING: the screen was still changing when this was read, so it may describe the PREVIOUS screen. If what you expected isn't listed, call read_screen_elements again before tapping anything.\n";
        }
        strJ = mayaAccessibilityService.J();
        if (strJ != null) {
            nu1 = c7675sZ2.a.getPackageManager().getApplicationLabel(c7675sZ2.a.getPackageManager().getApplicationInfo(strJ, 0)).toString();
            str2 = (String) (nu1 instanceof NU1 ? null : nu1);
            if (str2 == null) {
                str2 = strJ;
            }
            strF = AbstractC6079mb1.f("App in front: ", str2, " (", strJ, "). ");
        }
        if (strF == null) {
            strF = "";
        }
        int iG2 = c9632zrK2.g();
        int iF2 = c9632zrK2.f();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(strF);
        sb2.append("Screen ");
        sb2.append(iG2);
        sb2.append("x");
        String strL2 = AbstractC3708dj.l(sb2, iF2, "px. Tap any of these with tap_element(id=N) — that is exact. Actionable elements:");
        List list2 = (List) c1018Ju.c;
        int size2 = list2.size();
        int i4 = c1018Ju.a;
        return AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(strL2, "\n", AbstractC6552oM.Q((List) c1018Ju.c, "\n", null, null, null, 62), size2 < i4 ? AbstractC1329Mu.g("\n(", i4 - list2.size(), " less useful elements not shown — scroll or ask again if what you need is missing.)") : ""), true);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x0124  */
    /* JADX WARN: Code duplicated, block: B:58:0x0128  */
    /* JADX WARN: Code duplicated, block: B:60:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x0154  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.getmaya.android.automation.MayaAccessibilityService] */
    public final Object m(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4462gZ c4462gZ;
        String str2;
        Object objA;
        C7675sZ c7675sZ;
        ?? r3;
        String str3;
        int iC;
        String str4;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof C4462gZ) {
            c4462gZ = (C4462gZ) interfaceC4174fU;
            int i = c4462gZ.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4462gZ.W = i - Integer.MIN_VALUE;
            } else {
                c4462gZ = new C4462gZ(this, interfaceC4174fU);
            }
        } else {
            c4462gZ = new C4462gZ(this, interfaceC4174fU);
        }
        Object obj = c4462gZ.U;
        XU xu = XU.O;
        int i2 = c4462gZ.W;
        if (i2 != 0) {
            if (i2 == 1) {
                String str5 = c4462gZ.S;
                c7675sZ = (C7675sZ) c4462gZ.R;
                Gg3.i(obj);
                objA = obj;
                str2 = str5;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = c4462gZ.T;
                str3 = (String) c4462gZ.R;
                Gg3.i(obj);
                r3 = i3;
            }
            C8744wY0 c8744wY0 = (C8744wY0) obj;
            File file = AbstractC3806e6.a;
            StringBuilder sbN = AbstractC0094Ax.n("SCREEN scroll dir=", str3, " target=", c8744wY0.c, " how=");
            sbN.append(c8744wY0.b);
            sbN.append(" move=");
            int i4 = c8744wY0.a;
            sbN.append(AbstractC7896tN0.o(i4));
            AbstractC3806e6.c(sbN.toString());
            iC = AbstractC0094Ax.C(i4);
            if (iC != 0) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Scrolled ", str3, " — the screen now shows different content. Read it again before acting."), true);
            }
            if (iC != 1) {
                if (iC == 2) {
                    throw new C6288nN();
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Scrolled ", str3, " but nothing on screen moved — this is probably the end of the list, or this screen does not scroll that way. Do not keep scrolling; read the screen again."), false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "nothing_to_do");
                return jSONObjectR2;
            }
            if (r3 != 0) {
                str4 = "end";
            } else {
                str4 = "start";
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Cannot scroll ", str3, " any further: this list is already at its ", str4, ". What you are looking for is not further "), str3, " here."), false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "nothing_to_do");
            return jSONObjectR;
        }
        Gg3.i(obj);
        c4462gZ.R = this;
        str2 = str;
        c4462gZ.S = str2;
        c4462gZ.W = 1;
        objA = C3775e.a.a(2500L, c4462gZ);
        if (objA == xu) {
            return xu;
        }
        c7675sZ = this;
        ?? r4 = (MayaAccessibilityService) objA;
        if (r4 == 0) {
            c7675sZ.getClass();
            return p();
        }
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        boolean z = lowerCase.equals("left") || lowerCase.equals("right");
        ?? r15 = (lowerCase.equals("down") || lowerCase.equals("right")) ? 1 : 0;
        if (!AbstractC6820pM.i("up", "down", "left", "right").contains(lowerCase)) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Direction must be up, down, left or right.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        c4462gZ.R = lowerCase;
        c4462gZ.S = null;
        c4462gZ.T = r15;
        c4462gZ.W = 2;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.V;
        Object objO = r4.O(r15, z, null, c4462gZ);
        if (objO == xu) {
            return xu;
        }
        r3 = r15;
        str3 = lowerCase;
        obj = objO;
        C8744wY0 c8744wY1 = (C8744wY0) obj;
        File file2 = AbstractC3806e6.a;
        StringBuilder sbN2 = AbstractC0094Ax.n("SCREEN scroll dir=", str3, " target=", c8744wY1.c, " how=");
        sbN2.append(c8744wY1.b);
        sbN2.append(" move=");
        int i5 = c8744wY1.a;
        sbN2.append(AbstractC7896tN0.o(i5));
        AbstractC3806e6.c(sbN2.toString());
        iC = AbstractC0094Ax.C(i5);
        if (iC != 0) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Scrolled ", str3, " — the screen now shows different content. Read it again before acting."), true);
        }
        if (iC != 1) {
            if (iC == 2) {
                throw new C6288nN();
            }
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Scrolled ", str3, " but nothing on screen moved — this is probably the end of the list, or this screen does not scroll that way. Do not keep scrolling; read the screen again."), false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "nothing_to_do");
            return jSONObjectR2;
        }
        if (r3 != 0) {
            str4 = "end";
        } else {
            str4 = "start";
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Cannot scroll ", str3, " any further: this list is already at its ", str4, ". What you are looking for is not further "), str3, " here."), false);
        if (AbstractC8011tn2.o("nothing_to_do")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "nothing_to_do");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:102:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:105:0x0206  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:92:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:97:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:98:0x01da  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:10:0x0036, B:22:0x0094], limit reached: 128 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [int] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.getmaya.android.automation.MayaAccessibilityService, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.getmaya.android.automation.MayaAccessibilityService] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x01f8 -> B:103:0x01ff). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(java.lang.String r21, java.lang.String r22, defpackage.InterfaceC4174fU r23) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 705
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7675sZ.n(java.lang.String, java.lang.String, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:103:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:105:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:62:0x018d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:78:0x0217  */
    /* JADX WARN: Code duplicated, block: B:79:0x021a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0239  */
    /* JADX WARN: Code duplicated, block: B:84:0x023f  */
    /* JADX WARN: Code duplicated, block: B:86:0x025a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0260  */
    /* JADX WARN: Code duplicated, block: B:89:0x0263  */
    /* JADX WARN: Code duplicated, block: B:94:0x0283  */
    /* JADX WARN: Code duplicated, block: B:96:0x0289  */
    /* JADX WARN: Code duplicated, block: B:98:0x02af A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x02b0  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x023f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01f1 -> B:74:0x01f8). Please report as a decompilation issue!!! */
    public final Object o(int i, InterfaceC4174fU interfaceC4174fU, String str, String str2) throws JSONException {
        C4730hZ c4730hZ;
        String str3;
        Object objA;
        C7675sZ c7675sZ;
        String str4;
        int i2;
        MayaAccessibilityService mayaAccessibilityService;
        String string;
        String lowerCase;
        int i3;
        String strD;
        String lowerCase2;
        int i4;
        C7675sZ c7675sZ2;
        String str5;
        int i5;
        String str6;
        boolean zX;
        String str7;
        ArrayList arrayListZ;
        TY ty;
        Object objF;
        int i6;
        List list;
        String str8;
        String strH;
        JSONObject jSONObjectR;
        int i7;
        String str9;
        String str10;
        String str11;
        MayaAccessibilityService mayaAccessibilityService2;
        int i8;
        String str12;
        int i9;
        String str13;
        TY ty2;
        C1018Ju c1018Ju;
        String strH2;
        if (interfaceC4174fU instanceof C4730hZ) {
            c4730hZ = (C4730hZ) interfaceC4174fU;
            int i10 = c4730hZ.b0;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4730hZ.b0 = i10 - Integer.MIN_VALUE;
            } else {
                c4730hZ = new C4730hZ(this, interfaceC4174fU);
            }
        } else {
            c4730hZ = new C4730hZ(this, interfaceC4174fU);
        }
        Object obj = c4730hZ.Z;
        XU xu = XU.O;
        int i11 = c4730hZ.b0;
        String str14 = "_reason";
        if (i11 != 0) {
            if (i11 == 1) {
                i2 = c4730hZ.X;
                str4 = c4730hZ.T;
                String str15 = (String) c4730hZ.S;
                c7675sZ = (C7675sZ) c4730hZ.R;
                Gg3.i(obj);
                objA = obj;
                str3 = str15;
            } else if (i11 == 2) {
                int i12 = c4730hZ.Y;
                int i13 = c4730hZ.X;
                String str16 = c4730hZ.W;
                String str17 = c4730hZ.V;
                String str18 = c4730hZ.U;
                str9 = c4730hZ.T;
                MayaAccessibilityService mayaAccessibilityService3 = (MayaAccessibilityService) c4730hZ.S;
                C7675sZ c7675sZ3 = (C7675sZ) c4730hZ.R;
                Gg3.i(obj);
                str12 = str18;
                str5 = "_reason";
                str10 = str16;
                str11 = str17;
                c7675sZ = c7675sZ3;
                i8 = i12;
                i7 = i13;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                i5 = i8 + 1;
                i9 = ((C8744wY0) obj).a;
                if (i9 != 1) {
                    lowerCase2 = AbstractC7896tN0.n(i9).toLowerCase(Locale.ROOT);
                    strD = str11;
                    c7675sZ2 = c7675sZ;
                    mayaAccessibilityService = mayaAccessibilityService2;
                    lowerCase = str12;
                    str6 = str9;
                } else {
                    c4730hZ.R = c7675sZ;
                    c4730hZ.S = mayaAccessibilityService2;
                    c4730hZ.T = str9;
                    c4730hZ.U = str12;
                    c4730hZ.V = str11;
                    c4730hZ.W = str10;
                    c4730hZ.X = i7;
                    c4730hZ.Y = i5;
                    c4730hZ.b0 = 3;
                    str13 = str12;
                    if (c7675sZ.e(mayaAccessibilityService2, 700L, c4730hZ) == xu) {
                        return xu;
                    }
                    string = str9;
                    i4 = i5;
                    i3 = i7;
                    lowerCase2 = str10;
                    strD = str11;
                    mayaAccessibilityService = mayaAccessibilityService2;
                    lowerCase = str13;
                    str14 = str5;
                    str5 = str14;
                    if (AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false)) {
                    }
                    c7675sZ2 = c7675sZ;
                    i5 = i4;
                    str6 = string;
                }
                zX = AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false);
                File file = AbstractC3806e6.a;
                if (zX) {
                    str7 = "found";
                } else {
                    str7 = lowerCase2;
                }
                StringBuilder sbL = AbstractC1329Mu.l("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
                sbL.append(zX);
                sbL.append(" end=");
                sbL.append(str7);
                AbstractC3806e6.c(sbL.toString());
                if (!zX) {
                    if (AbstractC2894ag3.b(lowerCase2, "limit")) {
                        strH = i5 + " baar scroll kiya, '" + str6 + "' nahi dikha (list abhi aur hai). Aur dhoondhna ho to dobara bolo.";
                    } else {
                        if (AbstractC2894ag3.b(lowerCase, "down")) {
                            str8 = "end";
                        } else {
                            str8 = "start";
                        }
                        strH = NK.h(AbstractC1329Mu.l("List ke ", i5, str8, " tak scroll kiya (", " baar) — '"), str6, "' is screen pe kahin nahi hai.");
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strH, false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put(str5, "not_found");
                    }
                    return jSONObjectR;
                }
                arrayListZ = mayaAccessibilityService.z(str6);
                c4730hZ.R = str6;
                c4730hZ.S = arrayListZ;
                ty = null;
                c4730hZ.T = null;
                c4730hZ.U = null;
                c4730hZ.V = null;
                c4730hZ.W = null;
                c4730hZ.X = i5;
                c4730hZ.b0 = 4;
                objF = c7675sZ2.f(mayaAccessibilityService, 20, true, false, c4730hZ);
                if (objF == xu) {
                    return xu;
                }
                i6 = i5;
                list = arrayListZ;
                obj = objF;
            } else if (i11 == 3) {
                int i14 = c4730hZ.Y;
                int i15 = c4730hZ.X;
                String str19 = c4730hZ.W;
                String str20 = c4730hZ.V;
                String str21 = c4730hZ.U;
                String str22 = c4730hZ.T;
                MayaAccessibilityService mayaAccessibilityService4 = (MayaAccessibilityService) c4730hZ.S;
                C7675sZ c7675sZ4 = (C7675sZ) c4730hZ.R;
                Gg3.i(obj);
                string = str22;
                str5 = "_reason";
                c7675sZ = c7675sZ4;
                i3 = i15;
                lowerCase2 = str19;
                strD = str20;
                mayaAccessibilityService = mayaAccessibilityService4;
                lowerCase = str21;
                i4 = i14;
                str14 = str5;
                str5 = str14;
                if (!AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false) || i4 >= i3) {
                    c7675sZ2 = c7675sZ;
                    i5 = i4;
                    str6 = string;
                } else {
                    boolean zB = AbstractC2894ag3.b(lowerCase, "down");
                    c4730hZ.R = c7675sZ;
                    c4730hZ.S = mayaAccessibilityService;
                    c4730hZ.T = string;
                    c4730hZ.U = lowerCase;
                    c4730hZ.V = strD;
                    c4730hZ.W = lowerCase2;
                    c4730hZ.X = i3;
                    c4730hZ.Y = i4;
                    c4730hZ.b0 = 2;
                    String str23 = string;
                    Object objO = mayaAccessibilityService.O(zB, false, null, c4730hZ);
                    if (objO == xu) {
                        return xu;
                    }
                    obj = objO;
                    str12 = lowerCase;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    str11 = strD;
                    str10 = lowerCase2;
                    i7 = i3;
                    i8 = i4;
                    str9 = str23;
                    i5 = i8 + 1;
                    i9 = ((C8744wY0) obj).a;
                    if (i9 != 1) {
                        lowerCase2 = AbstractC7896tN0.n(i9).toLowerCase(Locale.ROOT);
                        strD = str11;
                        c7675sZ2 = c7675sZ;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        lowerCase = str12;
                        str6 = str9;
                    } else {
                        c4730hZ.R = c7675sZ;
                        c4730hZ.S = mayaAccessibilityService2;
                        c4730hZ.T = str9;
                        c4730hZ.U = str12;
                        c4730hZ.V = str11;
                        c4730hZ.W = str10;
                        c4730hZ.X = i7;
                        c4730hZ.Y = i5;
                        c4730hZ.b0 = 3;
                        str13 = str12;
                        if (c7675sZ.e(mayaAccessibilityService2, 700L, c4730hZ) == xu) {
                            return xu;
                        }
                        string = str9;
                        i4 = i5;
                        i3 = i7;
                        lowerCase2 = str10;
                        strD = str11;
                        mayaAccessibilityService = mayaAccessibilityService2;
                        lowerCase = str13;
                        str14 = str5;
                        str5 = str14;
                        if (AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false)) {
                        }
                        c7675sZ2 = c7675sZ;
                        i5 = i4;
                        str6 = string;
                    }
                }
                zX = AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false);
                File file2 = AbstractC3806e6.a;
                if (zX) {
                    str7 = "found";
                } else {
                    str7 = lowerCase2;
                }
                StringBuilder sbL2 = AbstractC1329Mu.l("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
                sbL2.append(zX);
                sbL2.append(" end=");
                sbL2.append(str7);
                AbstractC3806e6.c(sbL2.toString());
                if (!zX) {
                    if (AbstractC2894ag3.b(lowerCase2, "limit")) {
                        strH = i5 + " baar scroll kiya, '" + str6 + "' nahi dikha (list abhi aur hai). Aur dhoondhna ho to dobara bolo.";
                    } else {
                        if (AbstractC2894ag3.b(lowerCase, "down")) {
                            str8 = "end";
                        } else {
                            str8 = "start";
                        }
                        strH = NK.h(AbstractC1329Mu.l("List ke ", i5, str8, " tak scroll kiya (", " baar) — '"), str6, "' is screen pe kahin nahi hai.");
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strH, false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR.put(str5, "not_found");
                    }
                    return jSONObjectR;
                }
                arrayListZ = mayaAccessibilityService.z(str6);
                c4730hZ.R = str6;
                c4730hZ.S = arrayListZ;
                ty = null;
                c4730hZ.T = null;
                c4730hZ.U = null;
                c4730hZ.V = null;
                c4730hZ.W = null;
                c4730hZ.X = i5;
                c4730hZ.b0 = 4;
                objF = c7675sZ2.f(mayaAccessibilityService, 20, true, false, c4730hZ);
                if (objF == xu) {
                    return xu;
                }
                i6 = i5;
                list = arrayListZ;
                obj = objF;
            } else {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i6 = c4730hZ.X;
                list = (List) c4730hZ.S;
                str6 = (String) c4730hZ.R;
                Gg3.i(obj);
                ty = null;
            }
            if (obj instanceof TY) {
                ty2 = (TY) obj;
            } else {
                ty2 = ty;
            }
            if (ty2 != null) {
                c1018Ju = ty2.a;
            } else {
                c1018Ju = ty;
            }
            if ((!list.isEmpty()) || c1018Ju == 0) {
                strH2 = "";
            } else {
                strH2 = AbstractC1329Mu.h("\nYe ab screen pe hai; tap karna ho to is list ka #id use karo:\n", c1018Ju.a());
            }
            StringBuilder sbL3 = AbstractC1329Mu.l("'", i6, str6, "' screen pe aa gaya (", " scroll).");
            sbL3.append(strH2);
            return AbstractC0094Ax.r("success", "message", sbL3.toString(), true);
        }
        Gg3.i(obj);
        c4730hZ.R = this;
        str3 = str;
        c4730hZ.S = str3;
        c4730hZ.T = str2;
        c4730hZ.X = i;
        c4730hZ.b0 = 1;
        objA = C3775e.a.a(2500L, c4730hZ);
        if (objA == xu) {
            return xu;
        }
        c7675sZ = this;
        str4 = str2;
        i2 = i;
        mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            c7675sZ.getClass();
            return p();
        }
        string = AbstractC5868ln2.s0(str3).toString();
        if (string.length() == 0) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "scroll_to ko text chahiye: kya dhoondhna hai?", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        lowerCase = AbstractC5868ln2.s0(str4).toString().toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            lowerCase = "down";
        }
        if (!lowerCase.equals("down") && !lowerCase.equals("up")) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "direction down ya up ho.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        BB0 bb0 = c7675sZ.c;
        bb0.getClass();
        C3775e c3775e = C3775e.a;
        MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
        MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.V;
        C8441vP1 c8441vP1R = mayaAccessibilityService6 != null ? bb0.r(mayaAccessibilityService6) : null;
        if (c8441vP1R != null && AbstractC4635hB0.g(AbstractC4635hB0.j(c8441vP1R))) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Ye reel hai — yahan scroll karne se agli video aati hai, list aage nahi badhti. scroll_to nahi chalaya.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR4.put("_reason", "nothing_to_do");
            }
            return jSONObjectR4;
        }
        i3 = AbstractC9316yf3.i(i2, 1, 30);
        strD = AbstractC7837t83.d(string);
        lowerCase2 = "limit";
        i4 = 0;
        str5 = str14;
        if (AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false)) {
        }
        c7675sZ2 = c7675sZ;
        i5 = i4;
        str6 = string;
        zX = AbstractC5868ln2.x(AbstractC7837t83.d(mayaAccessibilityService.F().a), strD, false);
        File file3 = AbstractC3806e6.a;
        if (zX) {
            str7 = "found";
        } else {
            str7 = lowerCase2;
        }
        StringBuilder sbL4 = AbstractC1329Mu.l("SCREEN scroll_to dir=", i5, lowerCase, " scrolls=", " found=");
        sbL4.append(zX);
        sbL4.append(" end=");
        sbL4.append(str7);
        AbstractC3806e6.c(sbL4.toString());
        if (!zX) {
            if (AbstractC2894ag3.b(lowerCase2, "limit")) {
                strH = i5 + " baar scroll kiya, '" + str6 + "' nahi dikha (list abhi aur hai). Aur dhoondhna ho to dobara bolo.";
            } else {
                if (AbstractC2894ag3.b(lowerCase, "down")) {
                    str8 = "end";
                } else {
                    str8 = "start";
                }
                strH = NK.h(AbstractC1329Mu.l("List ke ", i5, str8, " tak scroll kiya (", " baar) — '"), str6, "' is screen pe kahin nahi hai.");
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", strH, false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put(str5, "not_found");
            }
            return jSONObjectR;
        }
        arrayListZ = mayaAccessibilityService.z(str6);
        c4730hZ.R = str6;
        c4730hZ.S = arrayListZ;
        ty = null;
        c4730hZ.T = null;
        c4730hZ.U = null;
        c4730hZ.V = null;
        c4730hZ.W = null;
        c4730hZ.X = i5;
        c4730hZ.b0 = 4;
        objF = c7675sZ2.f(mayaAccessibilityService, 20, true, false, c4730hZ);
        if (objF == xu) {
            return xu;
        }
        i6 = i5;
        list = arrayListZ;
        obj = objF;
        if (obj instanceof TY) {
            ty2 = (TY) obj;
        } else {
            ty2 = ty;
        }
        if (ty2 != null) {
            c1018Ju = ty2.a;
        } else {
            c1018Ju = ty;
        }
        if (!list.isEmpty()) {
            strH2 = "";
        } else {
            strH2 = "";
        }
        StringBuilder sbL5 = AbstractC1329Mu.l("'", i6, str6, "' screen pe aa gaya (", " scroll).");
        sbL5.append(strH2);
        return AbstractC0094Ax.r("success", "message", sbL5.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0090 -> B:27:0x0092). Please report as a decompilation issue!!! */
    public final Serializable q(long j, int i, int i2, int i3, int i4, InterfaceC4174fU interfaceC4174fU) {
        C4998iZ c4998iZ;
        C6734p21 c6734p21;
        C4998iZ c4998iZ2;
        long j2;
        long j3;
        int i5;
        int i6;
        int i7;
        int i8;
        C7675sZ c7675sZ;
        byte[] bArr;
        int i9;
        int i10;
        C0597Fs2 c0597Fs2;
        String strE;
        Serializable nu1;
        Boolean bool;
        long j4;
        C7675sZ c7675sZ2;
        long j5;
        if (interfaceC4174fU instanceof C4998iZ) {
            c4998iZ = (C4998iZ) interfaceC4174fU;
            int i11 = c4998iZ.b0;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4998iZ.b0 = i11 - Integer.MIN_VALUE;
            } else {
                c4998iZ = new C4998iZ(this, interfaceC4174fU);
            }
        } else {
            c4998iZ = new C4998iZ(this, interfaceC4174fU);
        }
        Object obj = c4998iZ.Z;
        XU xu = XU.O;
        int i12 = c4998iZ.b0;
        int i13 = 1;
        if (i12 == 0) {
            Gg3.i(obj);
            C6734p21 c6734p22 = this.b;
            if (c6734p22 == null) {
                return Boolean.FALSE;
            }
            c6734p21 = c6734p22;
            c4998iZ2 = c4998iZ;
            j2 = j + 250;
            j3 = 0;
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
            c7675sZ = this;
            if (C8711wQ.n <= j2 || j3 >= 2500) {
                if (C8711wQ.n <= j2 && (bArr = C8711wQ.m) != null) {
                    i9 = C8711wQ.j;
                    i10 = C8711wQ.k;
                    float f = i5;
                    float f2 = i6;
                    if (i9 <= 0 && i10 > 0 && i7 > 0 && i8 > 0) {
                        double d = i9;
                        double d2 = i7;
                        double d3 = i10;
                        double d4 = i8;
                        double dMin = Math.min(d / d2, d3 / d4);
                        double d5 = d - (d2 * dMin);
                        double d6 = 2;
                        c0597Fs2 = new C0597Fs2((int) ((((double) f) * dMin) + (d5 / d6)), (int) ((((double) f2) * dMin) + ((d3 - (d4 * dMin)) / d6)));
                    }
                    if (c0597Fs2 != null || (strE = AbstractC1329Mu.e(c0597Fs2.a, c0597Fs2.b, " (picture point ", ",", ")")) == null) {
                        strE = "";
                    }
                    try {
                        nu1 = Boolean.valueOf(c6734p21.c(NK.h(AbstractC1329Mu.k(i9, i10, "Screen just after your tap (picture ", "x", "). The RED RING with a dot marks where the tap landed"), strE, "."), bArr));
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    bool = Boolean.FALSE;
                    if (nu1 instanceof NU1) {
                        return bool;
                    }
                    return nu1;
                }
                return Boolean.FALSE;
            }
            c4998iZ2.R = c7675sZ;
            c4998iZ2.S = c6734p21;
            c4998iZ2.T = i5;
            c4998iZ2.U = i6;
            c4998iZ2.V = i7;
            c4998iZ2.W = i8;
            c4998iZ2.X = j2;
            c4998iZ2.Y = j3;
            c4998iZ2.b0 = i13;
            j4 = 100;
            if (R03.b(100L, c4998iZ2) == xu) {
                return xu;
            }
            c7675sZ2 = c7675sZ;
            j5 = j3;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j5 = c4998iZ.Y;
            long j6 = c4998iZ.X;
            int i14 = c4998iZ.W;
            int i15 = c4998iZ.V;
            int i16 = c4998iZ.U;
            int i17 = c4998iZ.T;
            c6734p21 = c4998iZ.S;
            C7675sZ c7675sZ3 = c4998iZ.R;
            Gg3.i(obj);
            c4998iZ2 = c4998iZ;
            c7675sZ2 = c7675sZ3;
            i6 = i16;
            i5 = i17;
            j4 = 100;
            i8 = i14;
            i7 = i15;
            j2 = j6;
        }
        j3 = j5 + j4;
        c7675sZ = c7675sZ2;
        i13 = 1;
        if (C8711wQ.n <= j2) {
        }
        if (C8711wQ.n <= j2) {
            return Boolean.FALSE;
        }
        i9 = C8711wQ.j;
        i10 = C8711wQ.k;
        float f3 = i5;
        float f4 = i6;
        c0597Fs2 = i9 <= 0 ? null : null;
        if (c0597Fs2 != null) {
            strE = "";
        } else {
            strE = "";
        }
        nu1 = Boolean.valueOf(c6734p21.c(NK.h(AbstractC1329Mu.k(i9, i10, "Screen just after your tap (picture ", "x", "). The RED RING with a dot marks where the tap landed"), strE, "."), bArr));
        bool = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            return bool;
        }
        return nu1;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x0123  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object s(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5264jZ c5264jZ;
        String str2;
        Object objA;
        C7675sZ c7675sZ;
        String str3;
        boolean zS;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        if (interfaceC4174fU instanceof C5264jZ) {
            c5264jZ = (C5264jZ) interfaceC4174fU;
            int i = c5264jZ.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5264jZ.V = i - Integer.MIN_VALUE;
            } else {
                c5264jZ = new C5264jZ(this, interfaceC4174fU);
            }
        } else {
            c5264jZ = new C5264jZ(this, interfaceC4174fU);
        }
        Object obj = c5264jZ.T;
        XU xu = XU.O;
        int i2 = c5264jZ.V;
        if (i2 == 0) {
            Gg3.i(obj);
            c5264jZ.R = this;
            str2 = str;
            c5264jZ.S = str2;
            c5264jZ.V = 1;
            objA = C3775e.a.a(2500L, c5264jZ);
            if (objA == xu) {
                return xu;
            }
            c7675sZ = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = c5264jZ.S;
            C7675sZ c7675sZ2 = c5264jZ.R;
            Gg3.i(obj);
            objA = obj;
            str2 = str4;
            c7675sZ = c7675sZ2;
        }
        MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) objA;
        if (mayaAccessibilityService == null) {
            c7675sZ.getClass();
            return p();
        }
        C9632zr c9632zrK = mayaAccessibilityService.K();
        float fG = c9632zrK.g() / 2.0f;
        float f = c9632zrK.f() / 2.0f;
        float fG2 = c9632zrK.g() * 0.35f;
        float f2 = c9632zrK.f() * 0.35f;
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        int iHashCode = lowerCase.hashCode();
        if (iHashCode == 3739) {
            str3 = "success";
            if (lowerCase.equals("up")) {
                zS = mayaAccessibilityService.S(fG, f + f2, fG, f - f2, 300L);
                if (zS) {
                    return AbstractC0094Ax.r(str3, "message", AbstractC6079mb1.e("Swiped ", str2, "."), true);
                }
                jSONObjectR = AbstractC0094Ax.r(str3, "message", "Swipe gesture phone ne nahi li — swipe NAHI hua.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "error");
                return jSONObjectR;
            }
            jSONObjectR2 = AbstractC0094Ax.r(str3, "message", "Direction must be up, down, left or right.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        if (iHashCode == 3089570) {
            str3 = "success";
            if (lowerCase.equals("down")) {
                zS = mayaAccessibilityService.S(fG, f - f2, fG, f + f2, 300L);
                if (zS) {
                    return AbstractC0094Ax.r(str3, "message", AbstractC6079mb1.e("Swiped ", str2, "."), true);
                }
                jSONObjectR = AbstractC0094Ax.r(str3, "message", "Swipe gesture phone ne nahi li — swipe NAHI hua.", false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "error");
                return jSONObjectR;
            }
            jSONObjectR2 = AbstractC0094Ax.r(str3, "message", "Direction must be up, down, left or right.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        if (iHashCode != 3317767) {
            if (iHashCode != 108511772 || !lowerCase.equals("right")) {
                str3 = "success";
                jSONObjectR2 = AbstractC0094Ax.r(str3, "message", "Direction must be up, down, left or right.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            zS = mayaAccessibilityService.S(fG - fG2, f, fG + fG2, f, 300L);
            str3 = "success";
            if (zS) {
                return AbstractC0094Ax.r(str3, "message", AbstractC6079mb1.e("Swiped ", str2, "."), true);
            }
            jSONObjectR = AbstractC0094Ax.r(str3, "message", "Swipe gesture phone ne nahi li — swipe NAHI hua.", false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "error");
            return jSONObjectR;
        }
        if (!lowerCase.equals("left")) {
            str3 = "success";
            jSONObjectR2 = AbstractC0094Ax.r(str3, "message", "Direction must be up, down, left or right.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR2.put("_reason", "needs_input");
            }
            return jSONObjectR2;
        }
        boolean zS2 = mayaAccessibilityService.S(fG + fG2, f, fG - fG2, f, 300L);
        str3 = "success";
        zS = zS2;
        if (zS) {
            return AbstractC0094Ax.r(str3, "message", AbstractC6079mb1.e("Swiped ", str2, "."), true);
        }
        jSONObjectR = AbstractC0094Ax.r(str3, "message", "Swipe gesture phone ne nahi li — swipe NAHI hua.", false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "error");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x033a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0340  */
    /* JADX WARN: Code duplicated, block: B:114:0x0345  */
    /* JADX WARN: Code duplicated, block: B:124:0x036c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0374  */
    /* JADX WARN: Code duplicated, block: B:131:0x037b  */
    /* JADX WARN: Code duplicated, block: B:132:0x037e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0384  */
    /* JADX WARN: Code duplicated, block: B:135:0x0387  */
    /* JADX WARN: Code duplicated, block: B:138:0x039d  */
    /* JADX WARN: Code duplicated, block: B:141:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:158:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:160:0x04e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:161:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:163:0x0503  */
    /* JADX WARN: Code duplicated, block: B:166:0x050d  */
    /* JADX WARN: Code duplicated, block: B:167:0x052d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0545  */
    /* JADX WARN: Code duplicated, block: B:171:0x054c  */
    /* JADX WARN: Code duplicated, block: B:174:0x0552  */
    /* JADX WARN: Code duplicated, block: B:175:0x0554  */
    /* JADX WARN: Code duplicated, block: B:177:0x0557  */
    /* JADX WARN: Code duplicated, block: B:179:0x0560  */
    /* JADX WARN: Code duplicated, block: B:182:0x05b9  */
    /* JADX WARN: Code duplicated, block: B:184:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:189:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:190:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:193:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:194:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:197:0x0606  */
    /* JADX WARN: Code duplicated, block: B:198:0x060c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x060e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object t(double d, double d2, String str, int i, int i2, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5532kZ c5532kZ;
        double d3;
        int i3;
        C7675sZ c7675sZ;
        int i4;
        String str2;
        double d4;
        String str3;
        String str4;
        String str5;
        String str6;
        double d5;
        double d6;
        C0701Gs2 c0701Gs2;
        String str7;
        String strL;
        String str8;
        Object next;
        CharSequence contentDescription;
        String string;
        double d7;
        String strP0;
        String str9;
        String str10;
        C9632zr c9632zrE;
        StringBuilder sb;
        String string2;
        C7675sZ c7675sZ2;
        C5532kZ c5532kZ2;
        C9632zr c9632zr;
        String str11;
        XU xu;
        MayaAccessibilityService mayaAccessibilityService;
        String str12;
        long j;
        String str13;
        boolean z;
        String str14;
        int i5;
        double d8;
        double d9;
        int i6;
        String str15;
        int i7;
        C0701Gs2 c0701Gs3;
        int i8;
        double d10;
        double d11;
        int i9;
        boolean z2;
        String str16;
        double d12;
        int i10;
        boolean zBooleanValue;
        C9632zr c9632zr2;
        Serializable serializableQ;
        XU xu2;
        int i11;
        int i12;
        int i13;
        double d13;
        int i14;
        double d14;
        boolean z3;
        int i15;
        C9632zr c9632zr3;
        String str17;
        String str18;
        String string3;
        int i16;
        boolean z4;
        String str19;
        boolean z5;
        int i17;
        int i18;
        StringBuilder sb2;
        String str20;
        String str21;
        if (interfaceC4174fU instanceof C5532kZ) {
            c5532kZ = (C5532kZ) interfaceC4174fU;
            int i19 = c5532kZ.j0;
            if ((i19 & Integer.MIN_VALUE) != 0) {
                c5532kZ.j0 = i19 - Integer.MIN_VALUE;
            } else {
                c5532kZ = new C5532kZ(this, interfaceC4174fU);
            }
        } else {
            c5532kZ = new C5532kZ(this, interfaceC4174fU);
        }
        Object obj = c5532kZ.h0;
        XU xu3 = XU.O;
        int i20 = c5532kZ.j0;
        if (i20 != 0) {
            if (i20 == 1) {
                int i21 = c5532kZ.a0;
                i4 = c5532kZ.Z;
                d3 = c5532kZ.Y;
                d4 = c5532kZ.X;
                str2 = (String) c5532kZ.S;
                i3 = i21;
                c7675sZ = (C7675sZ) c5532kZ.R;
                Gg3.i(obj);
            } else {
                if (i20 == 2) {
                    long j2 = c5532kZ.g0;
                    int i22 = c5532kZ.c0;
                    int i23 = c5532kZ.b0;
                    int i24 = c5532kZ.a0;
                    int i25 = c5532kZ.Z;
                    boolean z6 = c5532kZ.e0;
                    double d15 = c5532kZ.Y;
                    double d16 = c5532kZ.X;
                    String str22 = c5532kZ.W;
                    String str23 = c5532kZ.V;
                    C0701Gs2 c0701Gs4 = c5532kZ.U;
                    C9632zr c9632zr4 = (C9632zr) c5532kZ.T;
                    mayaAccessibilityService = (MayaAccessibilityService) c5532kZ.S;
                    C7675sZ c7675sZ3 = (C7675sZ) c5532kZ.R;
                    Gg3.i(obj);
                    xu = xu3;
                    str12 = ", ";
                    i8 = i23;
                    str13 = ",";
                    str11 = "success";
                    str8 = "x";
                    i6 = i24;
                    c0701Gs3 = c0701Gs4;
                    c9632zr = c9632zr4;
                    str14 = str22;
                    c5532kZ2 = c5532kZ;
                    c7675sZ2 = c7675sZ3;
                    str15 = "message";
                    z = z6;
                    d8 = d15;
                    strL = str23;
                    d9 = d16;
                    i7 = i22;
                    i5 = i25;
                    j = j2;
                    i9 = !mayaAccessibilityService.L().equals(strL) ? 1 : 0;
                    z2 = C8711wQ.l;
                    if (z2) {
                        int iG = c9632zr.g();
                        int iF = c9632zr.f();
                        c5532kZ2.R = c9632zr;
                        c5532kZ2.S = c0701Gs3;
                        c5532kZ2.T = str14;
                        c9632zr2 = c9632zr;
                        c5532kZ2.U = null;
                        c5532kZ2.V = null;
                        c5532kZ2.W = null;
                        c5532kZ2.X = d9;
                        c5532kZ2.Y = d8;
                        c5532kZ2.e0 = z;
                        c5532kZ2.Z = i5;
                        c5532kZ2.a0 = i6;
                        c5532kZ2.b0 = i8;
                        c5532kZ2.c0 = i7;
                        c5532kZ2.d0 = i9;
                        c5532kZ2.f0 = z2;
                        c5532kZ2.j0 = 3;
                        serializableQ = c7675sZ2.q(j, i8, i7, iG, iF, c5532kZ2);
                        xu2 = xu;
                        if (serializableQ == xu2) {
                            return xu2;
                        }
                        i11 = i8;
                        i12 = i5;
                        obj = serializableQ;
                        i13 = i9;
                        d13 = d9;
                        i14 = i7;
                        d14 = d8;
                        z3 = z;
                        i15 = i6;
                        c9632zr3 = c9632zr2;
                    } else {
                        str16 = str14;
                        d12 = d9;
                        i10 = i9;
                        zBooleanValue = false;
                    }
                    if (z) {
                        int i26 = (int) d12;
                        int i27 = (int) d8;
                        str17 = str13;
                        StringBuilder sbK = AbstractC1329Mu.k(i26, i27, "image ", str17, " of ");
                        sbK.append(i5);
                        str18 = str8;
                        sbK.append(str18);
                        sbK.append(i6);
                        string3 = sbK.toString();
                    } else {
                        str17 = str13;
                        str18 = str8;
                        string3 = "device";
                    }
                    File file = AbstractC3806e6.a;
                    int iG2 = c9632zr.g();
                    int iF2 = c9632zr.f();
                    if (str16 == null) {
                        str16 = "(none)";
                    }
                    i16 = i10;
                    if (i10 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z2) {
                        str19 = "on";
                    } else {
                        str19 = "off";
                    }
                    z5 = z2;
                    i17 = i6;
                    String str24 = str19;
                    i18 = i5;
                    StringBuilder sbL = AbstractC1329Mu.l("TAP coords space=", i8, string3, " at=", str17);
                    AbstractC0094Ax.x(sbL, i7, " screen=", iG2, str18);
                    AbstractC0094Ax.s(iF2, " under=", str16, " changed=", sbL);
                    sbL.append(z4);
                    sbL.append(" ring=");
                    sbL.append(str24);
                    sbL.append(" frame=");
                    sbL.append(zBooleanValue);
                    AbstractC3806e6.c(sbL.toString());
                    int iG3 = c9632zr.g();
                    int iF3 = c9632zr.f();
                    StringBuilder sbK2 = AbstractC1329Mu.k(i8, i7, "Tapped screen pixel (", str12, ") of ");
                    sbK2.append(iG3);
                    sbK2.append(str18);
                    sbK2.append(iF3);
                    sb2 = new StringBuilder(sbK2.toString());
                    if (z) {
                        StringBuilder sbK3 = AbstractC1329Mu.k((int) d12, (int) d8, " (your picture point ", str17, " of ");
                        sbK3.append(i18);
                        sbK3.append(str18);
                        sbK3.append(i17);
                        sbK3.append(")");
                        sb2.append(sbK3.toString());
                    }
                    if (z && !c0701Gs3.c) {
                        sb2.append(" — that point was in the picture's black border, so the nearest screen edge was tapped");
                    }
                    sb2.append(". Under that point: ");
                    if (str16 == 0) {
                        str20 = "nothing the accessibility tree lists (a drawn control, or empty space)";
                    } else {
                        str20 = str16;
                    }
                    sb2.append(str20);
                    if (i16 != 0) {
                        str21 = ". The screen changed.";
                    } else {
                        str21 = ". The screen did NOT change — the tap may have missed.";
                    }
                    sb2.append(str21);
                    if (zBooleanValue) {
                        sb2.append(" The screen right after the tap is attached: the RED RING with a dot is exactly where the tap landed. If it is not on the target, tap_coordinates again with space='image' and x,y corrected in that picture.");
                    } else if (!z5) {
                        sb2.append(" For a control the accessibility tree does not list, ask the user to share the screen: then every tap is ringed and you see where it landed.");
                    }
                    return AbstractC0094Ax.r(str11, str15, sb2.toString(), true);
                }
                if (i20 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z7 = c5532kZ.f0;
                int i28 = c5532kZ.d0;
                i14 = c5532kZ.c0;
                i11 = c5532kZ.b0;
                i15 = c5532kZ.a0;
                int i29 = c5532kZ.Z;
                z3 = c5532kZ.e0;
                d14 = c5532kZ.Y;
                double d17 = c5532kZ.X;
                String str25 = (String) c5532kZ.T;
                C0701Gs2 c0701Gs5 = (C0701Gs2) c5532kZ.S;
                c9632zr3 = (C9632zr) c5532kZ.R;
                Gg3.i(obj);
                i13 = i28;
                str12 = ", ";
                str13 = ",";
                str15 = "message";
                str11 = "success";
                str8 = "x";
                i12 = i29;
                z2 = z7;
                str14 = str25;
                c0701Gs3 = c0701Gs5;
                d13 = d17;
            }
            i6 = i15;
            double d18 = d13;
            i10 = i13;
            zBooleanValue = ((Boolean) obj).booleanValue();
            c9632zr = c9632zr3;
            i8 = i11;
            z = z3;
            d8 = d14;
            i7 = i14;
            str16 = str14;
            i5 = i12;
            d12 = d18;
            if (z) {
                int i210 = (int) d12;
                int i211 = (int) d8;
                str17 = str13;
                StringBuilder sbK4 = AbstractC1329Mu.k(i210, i211, "image ", str17, " of ");
                sbK4.append(i5);
                str18 = str8;
                sbK4.append(str18);
                sbK4.append(i6);
                string3 = sbK4.toString();
            } else {
                str17 = str13;
                str18 = str8;
                string3 = "device";
            }
            File file2 = AbstractC3806e6.a;
            int iG4 = c9632zr.g();
            int iF4 = c9632zr.f();
            if (str16 == null) {
                str16 = "(none)";
            }
            i16 = i10;
            if (i10 != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z2) {
                str19 = "on";
            } else {
                str19 = "off";
            }
            z5 = z2;
            i17 = i6;
            String str26 = str19;
            i18 = i5;
            StringBuilder sbL2 = AbstractC1329Mu.l("TAP coords space=", i8, string3, " at=", str17);
            AbstractC0094Ax.x(sbL2, i7, " screen=", iG4, str18);
            AbstractC0094Ax.s(iF4, " under=", str16, " changed=", sbL2);
            sbL2.append(z4);
            sbL2.append(" ring=");
            sbL2.append(str26);
            sbL2.append(" frame=");
            sbL2.append(zBooleanValue);
            AbstractC3806e6.c(sbL2.toString());
            int iG5 = c9632zr.g();
            int iF5 = c9632zr.f();
            StringBuilder sbK5 = AbstractC1329Mu.k(i8, i7, "Tapped screen pixel (", str12, ") of ");
            sbK5.append(iG5);
            sbK5.append(str18);
            sbK5.append(iF5);
            sb2 = new StringBuilder(sbK5.toString());
            if (z) {
                StringBuilder sbK6 = AbstractC1329Mu.k((int) d12, (int) d8, " (your picture point ", str17, " of ");
                sbK6.append(i18);
                sbK6.append(str18);
                sbK6.append(i17);
                sbK6.append(")");
                sb2.append(sbK6.toString());
            }
            if (z) {
                sb2.append(" — that point was in the picture's black border, so the nearest screen edge was tapped");
            }
            sb2.append(". Under that point: ");
            if (str16 == 0) {
                str20 = "nothing the accessibility tree lists (a drawn control, or empty space)";
            } else {
                str20 = str16;
            }
            sb2.append(str20);
            if (i16 != 0) {
                str21 = ". The screen changed.";
            } else {
                str21 = ". The screen did NOT change — the tap may have missed.";
            }
            sb2.append(str21);
            if (zBooleanValue) {
                sb2.append(" The screen right after the tap is attached: the RED RING with a dot is exactly where the tap landed. If it is not on the target, tap_coordinates again with space='image' and x,y corrected in that picture.");
            } else if (!z5) {
                sb2.append(" For a control the accessibility tree does not list, ask the user to share the screen: then every tap is ringed and you see where it landed.");
            }
            return AbstractC0094Ax.r(str11, str15, sb2.toString(), true);
        }
        Gg3.i(obj);
        c5532kZ.R = this;
        c5532kZ.S = str;
        c5532kZ.X = d;
        d3 = d2;
        c5532kZ.Y = d3;
        c5532kZ.Z = i;
        c5532kZ.a0 = i2;
        c5532kZ.j0 = 1;
        Object objA = C3775e.a.a(2500L, c5532kZ);
        if (objA == xu3) {
            return xu3;
        }
        i3 = i2;
        c7675sZ = this;
        i4 = i;
        str2 = str;
        obj = objA;
        d4 = d;
        MayaAccessibilityService mayaAccessibilityService2 = (MayaAccessibilityService) obj;
        if (mayaAccessibilityService2 == null) {
            c7675sZ.getClass();
            return p();
        }
        C9632zr c9632zrK = mayaAccessibilityService2.K();
        boolean zN = AbstractC8011tn2.n(str2, "image");
        int i30 = C8711wQ.j;
        int i31 = C8711wQ.k;
        if (zN && i4 > 0 && i3 > 0) {
            i30 = i4;
        }
        int i32 = (!zN || i4 <= 0 || i3 <= 0) ? i31 : i3;
        C7675sZ c7675sZ4 = c7675sZ;
        if (zN) {
            int iG6 = c9632zrK.g();
            int iF6 = c9632zrK.f();
            if (i30 <= 0 || i32 <= 0 || iG6 <= 0 || iF6 <= 0) {
                d10 = d3;
                d11 = d4;
                c0701Gs2 = null;
            } else {
                double d19 = i30;
                double d20 = iG6;
                double d21 = i32;
                d10 = d3;
                double d22 = iF6;
                d11 = d4;
                double dMin = Math.min(d19 / d20, d21 / d22);
                double d23 = 2;
                double d24 = (d11 - ((d19 - (d20 * dMin)) / d23)) / dMin;
                double d25 = (d10 - ((d21 - (d22 * dMin)) / d23)) / dMin;
                c0701Gs2 = new C0701Gs2((float) AbstractC9316yf3.g(d24, 0.0d, d20 - 1.0d), (float) AbstractC9316yf3.g(d25, 0.0d, d22 - 1.0d), d24 >= 0.0d && d25 >= 0.0d && d24 < d20 && d25 < d22);
            }
            if (c0701Gs2 == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.e(c9632zrK.g(), c9632zrK.f(), "space='image' ke liye tasveer ka size chahiye: screen share band hai aur image_width/image_height nahi diye. Screen share chalu karwao (start_screen_share), ya device pixels me do: screen ", "x", " px hai."), false);
                if (!AbstractC8011tn2.o(r2)) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            }
            str5 = r4;
            str3 = r9;
            str6 = r10;
            str4 = r11;
            str7 = ", ";
            d5 = d10;
            d6 = d11;
        } else {
            mayaAccessibilityService2 = mayaAccessibilityService2;
            i30 = i30;
            str3 = "message";
            str4 = "x";
            double d26 = d3;
            double d27 = d4;
            str5 = "_reason";
            str6 = "success";
            int iG7 = c9632zrK.g();
            int iF7 = c9632zrK.f();
            if (d27 < 0.0d || d26 < 0.0d || d27 >= iG7 || d26 >= iF7) {
                d5 = d26;
                d6 = d27;
                c0701Gs2 = null;
            } else {
                d6 = d27;
                d5 = d26;
                c0701Gs2 = new C0701Gs2((float) d6, (float) d5, true);
            }
            if (c0701Gs2 == null) {
                int iG8 = c9632zrK.g();
                int iF8 = c9632zrK.f();
                StringBuilder sbK7 = AbstractC1329Mu.k((int) d6, (int) d5, "(", ", ", ") screen ke bahar hai: screen ");
                sbK7.append(iG8);
                sbK7.append(str4);
                sbK7.append(iF8);
                sbK7.append(" px hai (device pixels). Tasveer se padha tha to space='image' do.");
                JSONObject jSONObjectR2 = AbstractC0094Ax.r(str6, str3, sbK7.toString(), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR2.put(str5, "not_found");
                }
                return jSONObjectR2;
            }
            str7 = ", ";
        }
        int i33 = (int) c0701Gs2.a;
        int i34 = (int) c0701Gs2.b;
        strL = mayaAccessibilityService2.L();
        str8 = str4;
        MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService2;
        Iterator it = mayaAccessibilityService3.i(new C9548zY0(mayaAccessibilityService2, i33, i34, mayaAccessibilityService2.K().c())).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                C9632zr c9632zrE2 = MayaAccessibilityService.e((AccessibilityNodeInfo) next);
                long jC = c9632zrE2 != null ? c9632zrE2.c() : Long.MAX_VALUE;
                while (true) {
                    Object next2 = it.next();
                    C9632zr c9632zrE3 = MayaAccessibilityService.e((AccessibilityNodeInfo) next2);
                    long jC2 = c9632zrE3 != null ? c9632zrE3.c() : Long.MAX_VALUE;
                    if (jC > jC2) {
                        next = next2;
                        jC = jC2;
                    }
                    if (!it.hasNext()) {
                        break;
                    }
                    c9632zrK = c9632zrK;
                    i33 = i33;
                }
            }
        } else {
            next = null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) next;
        if (accessibilityNodeInfo == null) {
            d7 = d5;
            string2 = null;
        } else {
            CharSequence text = accessibilityNodeInfo.getText();
            if (text == null || (string = text.toString()) == null) {
                contentDescription = accessibilityNodeInfo.getContentDescription();
                if (contentDescription != null) {
                    string = contentDescription.toString();
                } else {
                    string = null;
                }
            } else {
                if (!(!AbstractC8011tn2.o(string))) {
                    string = null;
                }
                if (string == null) {
                    contentDescription = accessibilityNodeInfo.getContentDescription();
                    if (contentDescription != null) {
                        string = contentDescription.toString();
                    } else {
                        string = null;
                    }
                }
            }
            if (string != null) {
                d7 = d5;
                String string4 = AbstractC5868ln2.s0(string.replace('\n', ' ')).toString();
                strP0 = string4 != null ? AbstractC5868ln2.p0(40, string4) : null;
                if (strP0 == null) {
                    strP0 = "";
                }
                String strU = MayaAccessibilityService.u(accessibilityNodeInfo);
                str9 = strU != null ? strU : "";
                if (accessibilityNodeInfo.isEditable()) {
                    str10 = "field";
                } else if (accessibilityNodeInfo.isClickable()) {
                    str10 = "button";
                } else {
                    str10 = "element";
                }
                c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
                sb = new StringBuilder();
                sb.append(str10);
                if (strP0.length() > 0) {
                    sb.append(" \"");
                    sb.append(strP0);
                    sb.append('\"');
                }
                if (str9.length() > 0) {
                    sb.append(" #");
                    sb.append(str9);
                }
                if (c9632zrE != null) {
                    sb.append(" [");
                    sb.append(c9632zrE.a);
                    sb.append(',');
                    sb.append(c9632zrE.b);
                    sb.append('-');
                    sb.append(c9632zrE.c);
                    sb.append(',');
                    sb.append(c9632zrE.d);
                    sb.append(']');
                }
                string2 = sb.toString();
            } else {
                d7 = d5;
            }
            if (strP0 == null) {
                strP0 = "";
            }
            String strU2 = MayaAccessibilityService.u(accessibilityNodeInfo);
            if (strU2 != null) {
            }
            if (accessibilityNodeInfo.isEditable()) {
                str10 = "field";
            } else if (accessibilityNodeInfo.isClickable()) {
                str10 = "button";
            } else {
                str10 = "element";
            }
            c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
            sb = new StringBuilder();
            sb.append(str10);
            if (strP0.length() > 0) {
                sb.append(" \"");
                sb.append(strP0);
                sb.append('\"');
            }
            if (str9.length() > 0) {
                sb.append(" #");
                sb.append(str9);
            }
            if (c9632zrE != null) {
                sb.append(" [");
                sb.append(c9632zrE.a);
                sb.append(',');
                sb.append(c9632zrE.b);
                sb.append('-');
                sb.append(c9632zrE.c);
                sb.append(',');
                sb.append(c9632zrE.d);
                sb.append(']');
            }
            string2 = sb.toString();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!mayaAccessibilityService3.T(c0701Gs2.a, c0701Gs2.b)) {
            File file3 = AbstractC3806e6.a;
            AbstractC3806e6.c("TAP coords at=" + i33 + "," + i34 + " dispatched=false");
            JSONObject jSONObjectR3 = AbstractC0094Ax.r(str6, str3, AbstractC1329Mu.e(i33, i34, "Tap gesture phone ne nahi li — (", str7, ") pe tap NAHI hua."), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR3.put(str5, "error");
            }
            return jSONObjectR3;
        }
        c7675sZ2 = c7675sZ4;
        c5532kZ2 = c5532kZ;
        c5532kZ2.R = c7675sZ2;
        c5532kZ2.S = mayaAccessibilityService3;
        c5532kZ2.T = c9632zrK;
        c5532kZ2.U = c0701Gs2;
        c5532kZ2.V = strL;
        c5532kZ2.W = string2;
        C0701Gs2 c0701Gs6 = c0701Gs2;
        String str27 = string2;
        c5532kZ2.X = d6;
        c5532kZ2.Y = d7;
        c5532kZ2.e0 = zN;
        C9632zr c9632zr5 = c9632zrK;
        c5532kZ2.Z = i30;
        c5532kZ2.a0 = i32;
        c5532kZ2.b0 = i33;
        c5532kZ2.c0 = i34;
        c5532kZ2.g0 = jCurrentTimeMillis;
        c5532kZ2.j0 = 2;
        int i35 = i33;
        if (c7675sZ2.e(mayaAccessibilityService3, 1200L, c5532kZ2) == xu3) {
            return xu3;
        }
        c9632zr = c9632zr5;
        str11 = str6;
        xu = xu3;
        mayaAccessibilityService = mayaAccessibilityService3;
        str12 = str7;
        j = jCurrentTimeMillis;
        str13 = ",";
        z = zN;
        str14 = str27;
        i5 = i30;
        d8 = d7;
        d9 = d6;
        i6 = i32;
        str15 = str3;
        i7 = i34;
        c0701Gs3 = c0701Gs6;
        i8 = i35;
        i9 = !mayaAccessibilityService.L().equals(strL) ? 1 : 0;
        z2 = C8711wQ.l;
        if (z2) {
            int iG9 = c9632zr.g();
            int iF9 = c9632zr.f();
            c5532kZ2.R = c9632zr;
            c5532kZ2.S = c0701Gs3;
            c5532kZ2.T = str14;
            c9632zr2 = c9632zr;
            c5532kZ2.U = null;
            c5532kZ2.V = null;
            c5532kZ2.W = null;
            c5532kZ2.X = d9;
            c5532kZ2.Y = d8;
            c5532kZ2.e0 = z;
            c5532kZ2.Z = i5;
            c5532kZ2.a0 = i6;
            c5532kZ2.b0 = i8;
            c5532kZ2.c0 = i7;
            c5532kZ2.d0 = i9;
            c5532kZ2.f0 = z2;
            c5532kZ2.j0 = 3;
            serializableQ = c7675sZ2.q(j, i8, i7, iG9, iF9, c5532kZ2);
            xu2 = xu;
            if (serializableQ == xu2) {
                return xu2;
            }
            i11 = i8;
            i12 = i5;
            obj = serializableQ;
            i13 = i9;
            d13 = d9;
            i14 = i7;
            d14 = d8;
            z3 = z;
            i15 = i6;
            c9632zr3 = c9632zr2;
            i6 = i15;
            double d110 = d13;
            i10 = i13;
            zBooleanValue = ((Boolean) obj).booleanValue();
            c9632zr = c9632zr3;
            i8 = i11;
            z = z3;
            d8 = d14;
            i7 = i14;
            str16 = str14;
            i5 = i12;
            d12 = d110;
        } else {
            str16 = str14;
            d12 = d9;
            i10 = i9;
            zBooleanValue = false;
        }
        if (z) {
            int i212 = (int) d12;
            int i213 = (int) d8;
            str17 = str13;
            StringBuilder sbK8 = AbstractC1329Mu.k(i212, i213, "image ", str17, " of ");
            sbK8.append(i5);
            str18 = str8;
            sbK8.append(str18);
            sbK8.append(i6);
            string3 = sbK8.toString();
        } else {
            str17 = str13;
            str18 = str8;
            string3 = "device";
        }
        File file4 = AbstractC3806e6.a;
        int iG10 = c9632zr.g();
        int iF10 = c9632zr.f();
        if (str16 == null) {
            str16 = "(none)";
        }
        i16 = i10;
        if (i10 != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (z2) {
            str19 = "on";
        } else {
            str19 = "off";
        }
        z5 = z2;
        i17 = i6;
        String str28 = str19;
        i18 = i5;
        StringBuilder sbL3 = AbstractC1329Mu.l("TAP coords space=", i8, string3, " at=", str17);
        AbstractC0094Ax.x(sbL3, i7, " screen=", iG10, str18);
        AbstractC0094Ax.s(iF10, " under=", str16, " changed=", sbL3);
        sbL3.append(z4);
        sbL3.append(" ring=");
        sbL3.append(str28);
        sbL3.append(" frame=");
        sbL3.append(zBooleanValue);
        AbstractC3806e6.c(sbL3.toString());
        int iG11 = c9632zr.g();
        int iF11 = c9632zr.f();
        StringBuilder sbK9 = AbstractC1329Mu.k(i8, i7, "Tapped screen pixel (", str12, ") of ");
        sbK9.append(iG11);
        sbK9.append(str18);
        sbK9.append(iF11);
        sb2 = new StringBuilder(sbK9.toString());
        if (z) {
            StringBuilder sbK10 = AbstractC1329Mu.k((int) d12, (int) d8, " (your picture point ", str17, " of ");
            sbK10.append(i18);
            sbK10.append(str18);
            sbK10.append(i17);
            sbK10.append(")");
            sb2.append(sbK10.toString());
        }
        if (z) {
            sb2.append(" — that point was in the picture's black border, so the nearest screen edge was tapped");
        }
        sb2.append(". Under that point: ");
        if (str16 == 0) {
            str20 = "nothing the accessibility tree lists (a drawn control, or empty space)";
        } else {
            str20 = str16;
        }
        sb2.append(str20);
        if (i16 != 0) {
            str21 = ". The screen changed.";
        } else {
            str21 = ". The screen did NOT change — the tap may have missed.";
        }
        sb2.append(str21);
        if (zBooleanValue) {
            sb2.append(" The screen right after the tap is attached: the RED RING with a dot is exactly where the tap landed. If it is not on the target, tap_coordinates again with space='image' and x,y corrected in that picture.");
        } else if (!z5) {
            sb2.append(" For a control the accessibility tree does not list, ask the user to share the screen: then every tap is ringed and you see where it landed.");
        }
        return AbstractC0094Ax.r(str11, str15, sb2.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0239  */
    /* JADX WARN: Code duplicated, block: B:107:0x0248  */
    /* JADX WARN: Code duplicated, block: B:108:0x025b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0275  */
    /* JADX WARN: Code duplicated, block: B:116:0x028c  */
    /* JADX WARN: Code duplicated, block: B:117:0x029f  */
    /* JADX WARN: Code duplicated, block: B:119:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:120:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:127:0x0305  */
    /* JADX WARN: Code duplicated, block: B:129:0x030d  */
    /* JADX WARN: Code duplicated, block: B:130:0x031b  */
    /* JADX WARN: Code duplicated, block: B:133:0x032c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0343 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0344  */
    /* JADX WARN: Code duplicated, block: B:138:0x034c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0366  */
    /* JADX WARN: Code duplicated, block: B:142:0x036c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0381 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:145:0x0382  */
    /* JADX WARN: Code duplicated, block: B:147:0x038a  */
    /* JADX WARN: Code duplicated, block: B:150:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:152:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:154:0x03cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:155:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:158:0x03db A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:159:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:161:0x03ef A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:164:0x0412 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:165:0x0413 A[PHI: r0
  0x0413: PHI (r0v30 java.lang.Object) = (r0v29 java.lang.Object), (r0v1 java.lang.Object) binds: [B:163:0x0410, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:166:0x0414  */
    /* JADX WARN: Code duplicated, block: B:171:0x00fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x00cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x0178 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0282 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:27:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e2 A[Catch: all -> 0x041a, TryCatch #1 {, blocks: (B:35:0x00cc, B:37:0x00e2, B:41:0x00f0), top: B:173:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f0 A[Catch: all -> 0x041a, TRY_LEAVE, TryCatch #1 {, blocks: (B:35:0x00cc, B:37:0x00e2, B:41:0x00f0), top: B:173:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x0127  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:65:0x0139  */
    /* JADX WARN: Code duplicated, block: B:66:0x013c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:72:0x0176 A[LOOP:1: B:68:0x0162->B:72:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x017c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:96:0x0205  */
    /* JADX WARN: Code duplicated, block: B:98:0x021b  */
    /* JADX WARN: Code duplicated, block: B:99:0x021d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object u(int i, InterfaceC4174fU interfaceC4174fU, boolean z) throws JSONException {
        C5800lZ c5800lZ;
        int i2;
        Object objA;
        C7675sZ c7675sZ;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService;
        LinkedHashMap linkedHashMap;
        Object obj;
        SZ1 sz1;
        String str;
        long jCurrentTimeMillis;
        boolean zRefresh;
        XZ1 xz1;
        String strA;
        C9632zr c9632zrE;
        WZ1 tz1;
        WZ1 vz1;
        XZ1 xz2;
        List listD0;
        String str2;
        byte b;
        ArrayList arrayList;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C9632zr c9632zrE2;
        C7675sZ c7675sZ2;
        Object objG;
        C7675sZ c7675sZ3;
        int i3;
        MayaAccessibilityService mayaAccessibilityService2;
        WZ1 wz1;
        C7854tC2 c7854tC2;
        String str3;
        Object objH;
        int i4;
        C7854tC2 c7854tC3;
        C7854tC2 c7854tC4;
        String str4;
        Object objH2;
        int i5;
        C7854tC2 c7854tC5;
        List listJ0;
        long j;
        byte b2;
        ArrayList arrayList2;
        Iterator it;
        int i6;
        int i7;
        String strQ;
        int iIntValue;
        String strH;
        String str5;
        JSONObject jSONObjectR;
        JSONObject jSONObject;
        if (interfaceC4174fU instanceof C5800lZ) {
            c5800lZ = (C5800lZ) interfaceC4174fU;
            int i8 = c5800lZ.Y;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c5800lZ.Y = i8 - Integer.MIN_VALUE;
            } else {
                c5800lZ = new C5800lZ(this, interfaceC4174fU);
            }
        } else {
            c5800lZ = new C5800lZ(this, interfaceC4174fU);
        }
        Object objX = c5800lZ.W;
        XU xu = XU.O;
        switch (c5800lZ.Y) {
            case 0:
                Gg3.i(objX);
                c5800lZ.R = this;
                i2 = i;
                c5800lZ.U = i2;
                c5800lZ.V = z;
                c5800lZ.Y = 1;
                objA = C3775e.a.a(2500L, c5800lZ);
                if (objA == xu) {
                    return xu;
                }
                c7675sZ = this;
                z2 = z;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    c7675sZ.getClass();
                    return p();
                }
                if (i2 <= 0) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "tap_element ko ek #id number chahiye — kuch tap NAHI hua. read_screen_elements se lo.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                linkedHashMap = YZ1.a;
                synchronized (linkedHashMap) {
                    obj = linkedHashMap.get(Integer.valueOf(i2));
                    sz1 = (SZ1) YZ1.b.get(Integer.valueOf(i2));
                    if (sz1 != null) {
                        str = sz1.b;
                    } else {
                        str = null;
                    }
                    if (sz1 == null) {
                        jCurrentTimeMillis = Long.MAX_VALUE;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - sz1.c;
                    }
                }
                if (obj == null) {
                    if (jCurrentTimeMillis > 90000) {
                        vz1 = new VZ1(AbstractC2951au1.f(jCurrentTimeMillis / ((long) 1000), "The element list is ", "s old — screens change; re-read it."));
                    } else {
                        String strJ = mayaAccessibilityService.J();
                        if (str != null || strJ == null || str.equals(strJ)) {
                            try {
                                zRefresh = ((XZ1) obj).b.refresh();
                            } catch (Exception unused) {
                                zRefresh = false;
                            }
                            if (zRefresh) {
                                xz1 = (XZ1) obj;
                                strA = MayaAccessibilityService.A(xz1.b);
                                if (strA.equals(xz1.d)) {
                                    c9632zrE = MayaAccessibilityService.e(xz1.b);
                                    if (c9632zrE == null) {
                                        vz1 = new VZ1(AbstractC1329Mu.g("Element #", i2, " has no on-screen bounds any more."));
                                    } else {
                                        tz1 = new TZ1(xz1.b, xz1.d, c9632zrE);
                                    }
                                } else {
                                    tz1 = new VZ1(NK.h(AbstractC0094Ax.k("Element #", i2, " was \"", xz1.d, "\" but now reads \""), strA, "\" — the screen changed. Re-read the element list."));
                                }
                            } else {
                                xz2 = (XZ1) obj;
                                listD0 = AbstractC5868ln2.d0(xz2.e, new char[]{'|'}, 0, 6);
                                if (listD0.size() < 4) {
                                    b = false;
                                } else {
                                    str2 = (String) listD0.get(0);
                                    String str6 = (String) listD0.get(2);
                                    String str7 = (String) listD0.get(3);
                                    if (!AbstractC2894ag3.b(str2, "-") && AbstractC2894ag3.b(str6, "-") && AbstractC2894ag3.b(str7, "-")) {
                                        b = false;
                                    } else {
                                        b = true;
                                    }
                                }
                                if (b == true) {
                                    ArrayList arrayListI = mayaAccessibilityService.i(new BY0(xz2.e, false ? 1 : 0));
                                    arrayList = new ArrayList();
                                    for (Object obj2 : arrayListI) {
                                        if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                                            arrayList.add(obj2);
                                        }
                                    }
                                    if (arrayList.size() != 1) {
                                        vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") is no longer on screen."));
                                    } else {
                                        accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.I(arrayList);
                                        c9632zrE2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                                        if (c9632zrE2 == null) {
                                            vz1 = new VZ1(AbstractC1329Mu.g("Element #", i2, " has no on-screen bounds any more."));
                                        } else if (c9632zrE2.h(xz2.c)) {
                                            vz1 = new TZ1(accessibilityNodeInfo, xz2.d, c9632zrE2);
                                        } else {
                                            vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") moved — re-read the element list."));
                                        }
                                    }
                                } else {
                                    vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") is no longer on screen."));
                                }
                            }
                        } else {
                            tz1 = new VZ1("The element list was read in " + ((Object) str) + " but the screen is now " + strJ + ".");
                        }
                        vz1 = tz1;
                    }
                    break;
                } else {
                    synchronized (linkedHashMap) {
                        listJ0 = AbstractC6552oM.j0(linkedHashMap.keySet());
                        j = YZ1.d;
                        if (j > 0 || YZ1.e < j) {
                            b2 = false;
                        } else {
                            b2 = true;
                        }
                    }
                    if (listJ0.isEmpty()) {
                        if (b2 == true) {
                            str5 = "The element list you read is gone: the screen changed after it (a tap, back or an app opening). Call read_screen_elements again to see the screen as it is now, then tap from that list.";
                        } else {
                            str5 = "No element list has been read yet — call read_screen_elements first.";
                        }
                        vz1 = new UZ1(str5);
                    } else {
                        if (listJ0.isEmpty()) {
                            strQ = "";
                        } else {
                            List listJ1 = AbstractC6552oM.j0(listJ0);
                            arrayList2 = new ArrayList();
                            int iIntValue2 = ((Number) listJ1.get(0)).intValue();
                            it = AbstractC6552oM.d0(Integer.MIN_VALUE, AbstractC6552oM.D(listJ1, 1)).iterator();
                            i6 = iIntValue2;
                            while (true) {
                                i7 = i6;
                                while (true) {
                                    if (it.hasNext()) {
                                        iIntValue = ((Number) it.next()).intValue();
                                        if (iIntValue == i6 + 1) {
                                            i6 = iIntValue;
                                        } else {
                                            if (i7 == i6) {
                                                strH = AbstractC6494o8.j("#", i7);
                                            } else {
                                                strH = AbstractC1258Mc0.h(i7, i6, "#", "-#");
                                            }
                                            arrayList2.add(strH);
                                            i6 = iIntValue;
                                        }
                                    } else {
                                        strQ = AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62);
                                    }
                                }
                            }
                        }
                        tz1 = new UZ1(AbstractC0094Ax.h("No element #", i2, " on this screen. Valid: ", strQ, "."));
                        vz1 = tz1;
                    }
                }
                if (vz1 instanceof UZ1) {
                    c7854tC4 = C7854tC2.a;
                    str4 = ((UZ1) vz1).a;
                    c5800lZ.R = c7854tC4;
                    c5800lZ.S = str4;
                    c5800lZ.U = 0;
                    c5800lZ.Y = 2;
                    objH2 = c7675sZ.h(mayaAccessibilityService, 30, true, c5800lZ);
                    if (objH2 == xu) {
                        return xu;
                    }
                    i5 = 0;
                    c7854tC5 = c7854tC4;
                    objX = objH2;
                    boolean z3 = i5 != 0;
                    String str8 = str4 + objX;
                    c7854tC5.getClass();
                    return C7854tC2.b(str8, "not_found", z3);
                }
                c7675sZ2 = c7675sZ;
                if (vz1 instanceof VZ1) {
                    c7854tC2 = C7854tC2.a;
                    str3 = ((VZ1) vz1).a;
                    c5800lZ.R = c7854tC2;
                    c5800lZ.S = str3;
                    c5800lZ.U = 0;
                    c5800lZ.Y = 3;
                    objH = c7675sZ2.h(mayaAccessibilityService, 30, true, c5800lZ);
                    if (objH == xu) {
                        return xu;
                    }
                    i4 = 0;
                    c7854tC3 = c7854tC2;
                    objX = objH;
                    boolean z4 = i4 != 0;
                    String str9 = str3 + " Galat jagah tap karne se accha hai ki dobara dekh loon — kuch tap NAHI hua." + objX;
                    c7854tC3.getClass();
                    return C7854tC2.b(str9, "not_found", z4);
                }
                if (vz1 instanceof TZ1) {
                    throw new C6288nN();
                }
                String str10 = ((TZ1) vz1).b;
                c5800lZ.R = c7675sZ2;
                c5800lZ.S = mayaAccessibilityService;
                c5800lZ.T = vz1;
                c5800lZ.U = i2;
                c5800lZ.Y = 4;
                objG = c7675sZ2.g(c5800lZ, mayaAccessibilityService, str10, "tap_element", z2);
                if (objG == xu) {
                    return xu;
                }
                c7675sZ3 = c7675sZ2;
                i3 = i2;
                objX = objG;
                WZ1 wz2 = vz1;
                mayaAccessibilityService2 = mayaAccessibilityService;
                wz1 = wz2;
                jSONObject = (JSONObject) objX;
                if (jSONObject != null) {
                    return jSONObject;
                }
                c5800lZ.R = c7675sZ3;
                c5800lZ.S = mayaAccessibilityService2;
                c5800lZ.T = wz1;
                c5800lZ.U = i3;
                c5800lZ.Y = 5;
                if (R03.b(150L, c5800lZ) == xu) {
                    return xu;
                }
                MayaAccessibilityService mayaAccessibilityService3 = mayaAccessibilityService2;
                TZ1 tz2 = (TZ1) wz1;
                AccessibilityNodeInfo accessibilityNodeInfo2 = tz2.a;
                String strH2 = AbstractC0094Ax.h("#", i3, " (\"", tz2.b, "\")");
                c5800lZ.R = null;
                c5800lZ.S = null;
                c5800lZ.T = null;
                c5800lZ.Y = 6;
                objX = c7675sZ3.x(mayaAccessibilityService3, accessibilityNodeInfo2, strH2, null, c5800lZ);
                if (objX == xu) {
                    return xu;
                }
                return objX;
            case 1:
                boolean z5 = c5800lZ.V;
                int i9 = c5800lZ.U;
                C7675sZ c7675sZ4 = (C7675sZ) c5800lZ.R;
                Gg3.i(objX);
                z2 = z5;
                c7675sZ = c7675sZ4;
                objA = objX;
                i2 = i9;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    c7675sZ.getClass();
                    return p();
                }
                if (i2 <= 0) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "tap_element ko ek #id number chahiye — kuch tap NAHI hua. read_screen_elements se lo.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                linkedHashMap = YZ1.a;
                synchronized (linkedHashMap) {
                    obj = linkedHashMap.get(Integer.valueOf(i2));
                    sz1 = (SZ1) YZ1.b.get(Integer.valueOf(i2));
                    if (sz1 != null) {
                        str = sz1.b;
                    } else {
                        str = null;
                    }
                    if (sz1 == null) {
                        jCurrentTimeMillis = Long.MAX_VALUE;
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis() - sz1.c;
                    }
                    if (obj == null) {
                        if (jCurrentTimeMillis > 90000) {
                            vz1 = new VZ1(AbstractC2951au1.f(jCurrentTimeMillis / ((long) 1000), "The element list is ", "s old — screens change; re-read it."));
                        } else {
                            String strJ2 = mayaAccessibilityService.J();
                            if (str != null) {
                                zRefresh = ((XZ1) obj).b.refresh();
                                if (zRefresh) {
                                    xz2 = (XZ1) obj;
                                    listD0 = AbstractC5868ln2.d0(xz2.e, new char[]{'|'}, 0, 6);
                                    if (listD0.size() < 4) {
                                        b = false;
                                    } else {
                                        str2 = (String) listD0.get(0);
                                        String str11 = (String) listD0.get(2);
                                        String str12 = (String) listD0.get(3);
                                        if (!AbstractC2894ag3.b(str2, "-")) {
                                        }
                                        b = true;
                                    }
                                    if (b == true) {
                                        vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") is no longer on screen."));
                                    } else {
                                        ArrayList arrayListI2 = mayaAccessibilityService.i(new BY0(xz2.e, false ? 1 : 0));
                                        arrayList = new ArrayList();
                                        while (r5.hasNext()) {
                                            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                                                arrayList.add(obj2);
                                            }
                                        }
                                        if (arrayList.size() != 1) {
                                            vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") is no longer on screen."));
                                        } else {
                                            accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.I(arrayList);
                                            c9632zrE2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                                            if (c9632zrE2 == null) {
                                                vz1 = new VZ1(AbstractC1329Mu.g("Element #", i2, " has no on-screen bounds any more."));
                                            } else if (c9632zrE2.h(xz2.c)) {
                                                vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") moved — re-read the element list."));
                                            } else {
                                                vz1 = new TZ1(accessibilityNodeInfo, xz2.d, c9632zrE2);
                                            }
                                        }
                                    }
                                } else {
                                    xz1 = (XZ1) obj;
                                    strA = MayaAccessibilityService.A(xz1.b);
                                    if (strA.equals(xz1.d)) {
                                        tz1 = new VZ1(NK.h(AbstractC0094Ax.k("Element #", i2, " was \"", xz1.d, "\" but now reads \""), strA, "\" — the screen changed. Re-read the element list."));
                                    } else {
                                        c9632zrE = MayaAccessibilityService.e(xz1.b);
                                        if (c9632zrE == null) {
                                            vz1 = new VZ1(AbstractC1329Mu.g("Element #", i2, " has no on-screen bounds any more."));
                                        } else {
                                            tz1 = new TZ1(xz1.b, xz1.d, c9632zrE);
                                        }
                                    }
                                    vz1 = tz1;
                                }
                            } else {
                                zRefresh = ((XZ1) obj).b.refresh();
                                if (zRefresh) {
                                    xz2 = (XZ1) obj;
                                    listD0 = AbstractC5868ln2.d0(xz2.e, new char[]{'|'}, 0, 6);
                                    if (listD0.size() < 4) {
                                        b = false;
                                    } else {
                                        str2 = (String) listD0.get(0);
                                        String str13 = (String) listD0.get(2);
                                        String str14 = (String) listD0.get(3);
                                        if (!AbstractC2894ag3.b(str2, "-")) {
                                        }
                                        b = true;
                                    }
                                    if (b == true) {
                                        vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") is no longer on screen."));
                                    } else {
                                        ArrayList arrayListI3 = mayaAccessibilityService.i(new BY0(xz2.e, false ? 1 : 0));
                                        arrayList = new ArrayList();
                                        while (r5.hasNext()) {
                                            if (mayaAccessibilityService.y((AccessibilityNodeInfo) obj2)) {
                                                arrayList.add(obj2);
                                            }
                                        }
                                        if (arrayList.size() != 1) {
                                            vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") is no longer on screen."));
                                        } else {
                                            accessibilityNodeInfo = (AccessibilityNodeInfo) AbstractC6552oM.I(arrayList);
                                            c9632zrE2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                                            if (c9632zrE2 == null) {
                                                vz1 = new VZ1(AbstractC1329Mu.g("Element #", i2, " has no on-screen bounds any more."));
                                            } else if (c9632zrE2.h(xz2.c)) {
                                                vz1 = new VZ1(AbstractC0094Ax.h("Element #", i2, " (\"", xz2.d, "\") moved — re-read the element list."));
                                            } else {
                                                vz1 = new TZ1(accessibilityNodeInfo, xz2.d, c9632zrE2);
                                            }
                                        }
                                    }
                                } else {
                                    xz1 = (XZ1) obj;
                                    strA = MayaAccessibilityService.A(xz1.b);
                                    if (strA.equals(xz1.d)) {
                                        tz1 = new VZ1(NK.h(AbstractC0094Ax.k("Element #", i2, " was \"", xz1.d, "\" but now reads \""), strA, "\" — the screen changed. Re-read the element list."));
                                    } else {
                                        c9632zrE = MayaAccessibilityService.e(xz1.b);
                                        if (c9632zrE == null) {
                                            vz1 = new VZ1(AbstractC1329Mu.g("Element #", i2, " has no on-screen bounds any more."));
                                        } else {
                                            tz1 = new TZ1(xz1.b, xz1.d, c9632zrE);
                                        }
                                    }
                                    vz1 = tz1;
                                }
                            }
                        }
                        break;
                    } else {
                        synchronized (linkedHashMap) {
                            listJ0 = AbstractC6552oM.j0(linkedHashMap.keySet());
                            j = YZ1.d;
                            if (j > 0) {
                                b2 = false;
                            } else {
                                b2 = false;
                            }
                            if (listJ0.isEmpty()) {
                                if (b2 == true) {
                                    str5 = "The element list you read is gone: the screen changed after it (a tap, back or an app opening). Call read_screen_elements again to see the screen as it is now, then tap from that list.";
                                } else {
                                    str5 = "No element list has been read yet — call read_screen_elements first.";
                                }
                                vz1 = new UZ1(str5);
                            } else {
                                if (listJ0.isEmpty()) {
                                    strQ = "";
                                } else {
                                    List listJ2 = AbstractC6552oM.j0(listJ0);
                                    arrayList2 = new ArrayList();
                                    int iIntValue3 = ((Number) listJ2.get(0)).intValue();
                                    it = AbstractC6552oM.d0(Integer.MIN_VALUE, AbstractC6552oM.D(listJ2, 1)).iterator();
                                    i6 = iIntValue3;
                                    while (true) {
                                        i7 = i6;
                                        while (true) {
                                            if (it.hasNext()) {
                                                iIntValue = ((Number) it.next()).intValue();
                                                if (iIntValue == i6 + 1) {
                                                    i6 = iIntValue;
                                                } else {
                                                    if (i7 == i6) {
                                                        strH = AbstractC6494o8.j("#", i7);
                                                    } else {
                                                        strH = AbstractC1258Mc0.h(i7, i6, "#", "-#");
                                                    }
                                                    arrayList2.add(strH);
                                                    i6 = iIntValue;
                                                }
                                            } else {
                                                strQ = AbstractC6552oM.Q(arrayList2, ", ", null, null, null, 62);
                                            }
                                        }
                                    }
                                }
                                tz1 = new UZ1(AbstractC0094Ax.h("No element #", i2, " on this screen. Valid: ", strQ, "."));
                                vz1 = tz1;
                            }
                        }
                    }
                    if (vz1 instanceof UZ1) {
                        c7854tC4 = C7854tC2.a;
                        str4 = ((UZ1) vz1).a;
                        c5800lZ.R = c7854tC4;
                        c5800lZ.S = str4;
                        c5800lZ.U = 0;
                        c5800lZ.Y = 2;
                        objH2 = c7675sZ.h(mayaAccessibilityService, 30, true, c5800lZ);
                        if (objH2 == xu) {
                            return xu;
                        }
                        i5 = 0;
                        c7854tC5 = c7854tC4;
                        objX = objH2;
                        if (i5 != 0) {
                        }
                        String str15 = str4 + objX;
                        c7854tC5.getClass();
                        return C7854tC2.b(str15, "not_found", z3);
                    }
                    c7675sZ2 = c7675sZ;
                    if (vz1 instanceof VZ1) {
                        c7854tC2 = C7854tC2.a;
                        str3 = ((VZ1) vz1).a;
                        c5800lZ.R = c7854tC2;
                        c5800lZ.S = str3;
                        c5800lZ.U = 0;
                        c5800lZ.Y = 3;
                        objH = c7675sZ2.h(mayaAccessibilityService, 30, true, c5800lZ);
                        if (objH == xu) {
                            return xu;
                        }
                        i4 = 0;
                        c7854tC3 = c7854tC2;
                        objX = objH;
                        if (i4 != 0) {
                        }
                        String str16 = str3 + " Galat jagah tap karne se accha hai ki dobara dekh loon — kuch tap NAHI hua." + objX;
                        c7854tC3.getClass();
                        return C7854tC2.b(str16, "not_found", z4);
                    }
                    if (vz1 instanceof TZ1) {
                        throw new C6288nN();
                    }
                    String str17 = ((TZ1) vz1).b;
                    c5800lZ.R = c7675sZ2;
                    c5800lZ.S = mayaAccessibilityService;
                    c5800lZ.T = vz1;
                    c5800lZ.U = i2;
                    c5800lZ.Y = 4;
                    objG = c7675sZ2.g(c5800lZ, mayaAccessibilityService, str17, "tap_element", z2);
                    if (objG == xu) {
                        return xu;
                    }
                    c7675sZ3 = c7675sZ2;
                    i3 = i2;
                    objX = objG;
                    WZ1 wz3 = vz1;
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    wz1 = wz3;
                    jSONObject = (JSONObject) objX;
                    if (jSONObject != null) {
                        return jSONObject;
                    }
                    c5800lZ.R = c7675sZ3;
                    c5800lZ.S = mayaAccessibilityService2;
                    c5800lZ.T = wz1;
                    c5800lZ.U = i3;
                    c5800lZ.Y = 5;
                    if (R03.b(150L, c5800lZ) == xu) {
                        return xu;
                    }
                    MayaAccessibilityService mayaAccessibilityService4 = mayaAccessibilityService2;
                    TZ1 tz3 = (TZ1) wz1;
                    AccessibilityNodeInfo accessibilityNodeInfo3 = tz3.a;
                    String strH3 = AbstractC0094Ax.h("#", i3, " (\"", tz3.b, "\")");
                    c5800lZ.R = null;
                    c5800lZ.S = null;
                    c5800lZ.T = null;
                    c5800lZ.Y = 6;
                    objX = c7675sZ3.x(mayaAccessibilityService4, accessibilityNodeInfo3, strH3, null, c5800lZ);
                    if (objX == xu) {
                        return xu;
                    }
                    return objX;
                }
            case 2:
                i5 = c5800lZ.U;
                str4 = (String) c5800lZ.S;
                c7854tC5 = (C7854tC2) c5800lZ.R;
                Gg3.i(objX);
                if (i5 != 0) {
                }
                String str18 = str4 + objX;
                c7854tC5.getClass();
                return C7854tC2.b(str18, "not_found", z3);
            case 3:
                i4 = c5800lZ.U;
                str3 = (String) c5800lZ.S;
                c7854tC3 = (C7854tC2) c5800lZ.R;
                Gg3.i(objX);
                if (i4 != 0) {
                }
                String str19 = str3 + " Galat jagah tap karne se accha hai ki dobara dekh loon — kuch tap NAHI hua." + objX;
                c7854tC3.getClass();
                return C7854tC2.b(str19, "not_found", z4);
            case 4:
                i3 = c5800lZ.U;
                wz1 = c5800lZ.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) c5800lZ.S;
                c7675sZ3 = (C7675sZ) c5800lZ.R;
                Gg3.i(objX);
                jSONObject = (JSONObject) objX;
                if (jSONObject != null) {
                    return jSONObject;
                }
                c5800lZ.R = c7675sZ3;
                c5800lZ.S = mayaAccessibilityService2;
                c5800lZ.T = wz1;
                c5800lZ.U = i3;
                c5800lZ.Y = 5;
                if (R03.b(150L, c5800lZ) == xu) {
                    return xu;
                }
                MayaAccessibilityService mayaAccessibilityService5 = mayaAccessibilityService2;
                TZ1 tz4 = (TZ1) wz1;
                AccessibilityNodeInfo accessibilityNodeInfo4 = tz4.a;
                String strH4 = AbstractC0094Ax.h("#", i3, " (\"", tz4.b, "\")");
                c5800lZ.R = null;
                c5800lZ.S = null;
                c5800lZ.T = null;
                c5800lZ.Y = 6;
                objX = c7675sZ3.x(mayaAccessibilityService5, accessibilityNodeInfo4, strH4, null, c5800lZ);
                if (objX == xu) {
                    return xu;
                }
                return objX;
            case 5:
                i3 = c5800lZ.U;
                wz1 = c5800lZ.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) c5800lZ.S;
                c7675sZ3 = (C7675sZ) c5800lZ.R;
                Gg3.i(objX);
                MayaAccessibilityService mayaAccessibilityService6 = mayaAccessibilityService2;
                TZ1 tz5 = (TZ1) wz1;
                AccessibilityNodeInfo accessibilityNodeInfo5 = tz5.a;
                String strH5 = AbstractC0094Ax.h("#", i3, " (\"", tz5.b, "\")");
                c5800lZ.R = null;
                c5800lZ.S = null;
                c5800lZ.T = null;
                c5800lZ.Y = 6;
                objX = c7675sZ3.x(mayaAccessibilityService6, accessibilityNodeInfo5, strH5, null, c5800lZ);
                if (objX == xu) {
                    return xu;
                }
                return objX;
            case 6:
                Gg3.i(objX);
                return objX;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:28:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00f6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:39:0x0101  */
    /* JADX WARN: Code duplicated, block: B:41:0x0110 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x0111 A[PHI: r1
  0x0111: PHI (r1v28 java.lang.Object) = (r1v26 java.lang.Object), (r1v1 java.lang.Object) binds: [B:40:0x010e, B:14:0x004d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127 A[LOOP:0: B:44:0x0121->B:46:0x0127, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:50:0x013f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0152  */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:60:0x016e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x01c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:72:0x01e4 A[PHI: r1
  0x01e4: PHI (r1v32 java.lang.Object) = (r1v30 java.lang.Object), (r1v1 java.lang.Object) binds: [B:70:0x01e1, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object v(InterfaceC4174fU interfaceC4174fU, String str, boolean z) throws JSONException {
        C6068mZ c6068mZ;
        String str2;
        Object objA;
        C7675sZ c7675sZ;
        boolean z2;
        MayaAccessibilityService mayaAccessibilityService;
        C7675sZ c7675sZ2;
        Object objG;
        String str3;
        C7675sZ c7675sZ3;
        MayaAccessibilityService mayaAccessibilityService2;
        JSONObject jSONObject;
        String str4;
        C7675sZ c7675sZ4;
        MayaAccessibilityService mayaAccessibilityService3;
        Object objB0;
        MayaAccessibilityService mayaAccessibilityService4;
        String str5;
        C7675sZ c7675sZ5;
        List list;
        ArrayList arrayList;
        Iterator it;
        List listE;
        MZ1 mz1;
        MZ1 mz2;
        C2493Xz c2493Xz;
        C2493Xz c2493Xz2;
        boolean z3;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C7675sZ c7675sZ6;
        JSONObject jSONObjectR;
        int i = 1;
        if (interfaceC4174fU instanceof C6068mZ) {
            c6068mZ = (C6068mZ) interfaceC4174fU;
            int i2 = c6068mZ.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6068mZ.Y = i2 - Integer.MIN_VALUE;
            } else {
                c6068mZ = new C6068mZ(this, interfaceC4174fU);
            }
        } else {
            c6068mZ = new C6068mZ(this, interfaceC4174fU);
        }
        Object objW = c6068mZ.W;
        XU xu = XU.O;
        switch (c6068mZ.Y) {
            case 0:
                Gg3.i(objW);
                c6068mZ.R = this;
                str2 = str;
                c6068mZ.S = str2;
                c6068mZ.V = z;
                c6068mZ.Y = 1;
                objA = C3775e.a.a(2500L, c6068mZ);
                if (objA == xu) {
                    return xu;
                }
                c7675sZ = this;
                z2 = z;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    c7675sZ.getClass();
                    return p();
                }
                c6068mZ.R = c7675sZ;
                c6068mZ.S = str2;
                c6068mZ.T = mayaAccessibilityService;
                c6068mZ.Y = 2;
                c7675sZ2 = c7675sZ;
                objG = c7675sZ.g(c6068mZ, mayaAccessibilityService, str2, "tap_text", z2);
                if (objG == xu) {
                    return xu;
                }
                str3 = str2;
                objW = objG;
                c7675sZ3 = c7675sZ2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                jSONObject = (JSONObject) objW;
                if (jSONObject != null) {
                    return jSONObject;
                }
                C6336nZ c6336nZ = new C6336nZ(mayaAccessibilityService2, str3, 0);
                c6068mZ.R = c7675sZ3;
                c6068mZ.S = str3;
                c6068mZ.T = mayaAccessibilityService2;
                c6068mZ.Y = 3;
                MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                str4 = str3;
                c7675sZ4 = c7675sZ3;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                objB0 = mayaAccessibilityService2.b0(3000L, 250L, c6336nZ, c6068mZ);
                if (objB0 == xu) {
                    return xu;
                }
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str5 = str4;
                c7675sZ5 = c7675sZ4;
                list = (List) objB0;
                if (list == null) {
                    c6068mZ.R = r11;
                    c6068mZ.S = r11;
                    c6068mZ.T = 0;
                    c6068mZ.Y = 4;
                    objW = c7675sZ5.w(mayaAccessibilityService4, str5, c6068mZ);
                    if (objW == xu) {
                        return xu;
                    }
                    return objW;
                }
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C8208uY0) it.next()).b);
                }
                listE = AbstractC7837t83.e(str5, arrayList);
                if (listE.size() < 2) {
                    z3 = false;
                } else {
                    mz1 = (MZ1) listE.get(0);
                    mz2 = (MZ1) listE.get(1);
                    if (mz1.b != mz2.b) {
                        z3 = false;
                    } else {
                        c2493Xz = mz1.a;
                        if (c2493Xz.b()) {
                            c2493Xz2 = mz2.a;
                            if (c2493Xz2.b()) {
                                z3 = !c2493Xz.e.h(c2493Xz2.e);
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (z3) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC1329Mu.l("'", listE.size(), str5, "' matches ", " different things on screen ("), AbstractC6552oM.Q(AbstractC6552oM.l0(listE, 3), "; ", null, null, WR.j0, 30), ") — I won't guess which. Call read_screen_elements and tap the right one with tap_element(id=N)."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR.put("_reason", "ambiguous");
                    }
                    return jSONObjectR;
                }
                accessibilityNodeInfo = ((C8208uY0) AbstractC6552oM.I(list)).a;
                c6068mZ.R = c7675sZ5;
                c6068mZ.S = str5;
                c6068mZ.T = mayaAccessibilityService4;
                c6068mZ.U = accessibilityNodeInfo;
                c6068mZ.Y = 5;
                if (R03.b(150L, c6068mZ) == xu) {
                    return xu;
                }
                c7675sZ6 = c7675sZ5;
                String strE = AbstractC6079mb1.e("'", str5, "'");
                C2401Xc c2401Xc = new C2401Xc(mayaAccessibilityService4, str5, null, i);
                c6068mZ.R = null;
                c6068mZ.S = null;
                c6068mZ.T = null;
                c6068mZ.U = null;
                c6068mZ.Y = 6;
                objW = c7675sZ6.x(mayaAccessibilityService4, accessibilityNodeInfo, strE, c2401Xc, c6068mZ);
                if (objW == xu) {
                    return xu;
                }
                return objW;
            case 1:
                boolean z4 = c6068mZ.V;
                String str6 = c6068mZ.S;
                C7675sZ c7675sZ7 = c6068mZ.R;
                Gg3.i(objW);
                z2 = z4;
                c7675sZ = c7675sZ7;
                objA = objW;
                str2 = str6;
                mayaAccessibilityService = (MayaAccessibilityService) objA;
                if (mayaAccessibilityService == null) {
                    c7675sZ.getClass();
                    return p();
                }
                c6068mZ.R = c7675sZ;
                c6068mZ.S = str2;
                c6068mZ.T = mayaAccessibilityService;
                c6068mZ.Y = 2;
                c7675sZ2 = c7675sZ;
                objG = c7675sZ.g(c6068mZ, mayaAccessibilityService, str2, "tap_text", z2);
                if (objG == xu) {
                    return xu;
                }
                str3 = str2;
                objW = objG;
                c7675sZ3 = c7675sZ2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                jSONObject = (JSONObject) objW;
                if (jSONObject != null) {
                    return jSONObject;
                }
                C6336nZ c6336nZ2 = new C6336nZ(mayaAccessibilityService2, str3, 0);
                c6068mZ.R = c7675sZ3;
                c6068mZ.S = str3;
                c6068mZ.T = mayaAccessibilityService2;
                c6068mZ.Y = 3;
                MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.V;
                str4 = str3;
                c7675sZ4 = c7675sZ3;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                objB0 = mayaAccessibilityService2.b0(3000L, 250L, c6336nZ2, c6068mZ);
                if (objB0 == xu) {
                    return xu;
                }
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str5 = str4;
                c7675sZ5 = c7675sZ4;
                list = (List) objB0;
                if (list == null) {
                    c6068mZ.R = r11;
                    c6068mZ.S = r11;
                    c6068mZ.T = 0;
                    c6068mZ.Y = 4;
                    objW = c7675sZ5.w(mayaAccessibilityService4, str5, c6068mZ);
                    if (objW == xu) {
                        return xu;
                    }
                    return objW;
                }
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C8208uY0) it.next()).b);
                }
                listE = AbstractC7837t83.e(str5, arrayList);
                if (listE.size() < 2) {
                    z3 = false;
                } else {
                    mz1 = (MZ1) listE.get(0);
                    mz2 = (MZ1) listE.get(1);
                    if (mz1.b != mz2.b) {
                        z3 = false;
                    } else {
                        c2493Xz = mz1.a;
                        if (c2493Xz.b()) {
                            c2493Xz2 = mz2.a;
                            if (c2493Xz2.b()) {
                                z3 = false;
                            } else {
                                z3 = !c2493Xz.e.h(c2493Xz2.e);
                            }
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (z3) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC1329Mu.l("'", listE.size(), str5, "' matches ", " different things on screen ("), AbstractC6552oM.Q(AbstractC6552oM.l0(listE, 3), "; ", null, null, WR.j0, 30), ") — I won't guess which. Call read_screen_elements and tap the right one with tap_element(id=N)."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR.put("_reason", "ambiguous");
                    }
                    return jSONObjectR;
                }
                accessibilityNodeInfo = ((C8208uY0) AbstractC6552oM.I(list)).a;
                c6068mZ.R = c7675sZ5;
                c6068mZ.S = str5;
                c6068mZ.T = mayaAccessibilityService4;
                c6068mZ.U = accessibilityNodeInfo;
                c6068mZ.Y = 5;
                if (R03.b(150L, c6068mZ) == xu) {
                    return xu;
                }
                c7675sZ6 = c7675sZ5;
                String strE2 = AbstractC6079mb1.e("'", str5, "'");
                C2401Xc c2401Xc2 = new C2401Xc(mayaAccessibilityService4, str5, null, i);
                c6068mZ.R = null;
                c6068mZ.S = null;
                c6068mZ.T = null;
                c6068mZ.U = null;
                c6068mZ.Y = 6;
                objW = c7675sZ6.x(mayaAccessibilityService4, accessibilityNodeInfo, strE2, c2401Xc2, c6068mZ);
                if (objW == xu) {
                    return xu;
                }
                return objW;
            case 2:
                MayaAccessibilityService mayaAccessibilityService7 = c6068mZ.T;
                String str7 = c6068mZ.S;
                C7675sZ c7675sZ8 = c6068mZ.R;
                Gg3.i(objW);
                mayaAccessibilityService2 = mayaAccessibilityService7;
                str3 = str7;
                c7675sZ3 = c7675sZ8;
                jSONObject = (JSONObject) objW;
                if (jSONObject != null) {
                    return jSONObject;
                }
                C6336nZ c6336nZ3 = new C6336nZ(mayaAccessibilityService2, str3, 0);
                c6068mZ.R = c7675sZ3;
                c6068mZ.S = str3;
                c6068mZ.T = mayaAccessibilityService2;
                c6068mZ.Y = 3;
                MayaAccessibilityService mayaAccessibilityService8 = MayaAccessibilityService.V;
                str4 = str3;
                c7675sZ4 = c7675sZ3;
                mayaAccessibilityService3 = mayaAccessibilityService2;
                objB0 = mayaAccessibilityService2.b0(3000L, 250L, c6336nZ3, c6068mZ);
                if (objB0 == xu) {
                    return xu;
                }
                mayaAccessibilityService4 = mayaAccessibilityService3;
                str5 = str4;
                c7675sZ5 = c7675sZ4;
                list = (List) objB0;
                if (list == null) {
                    c6068mZ.R = r11;
                    c6068mZ.S = r11;
                    c6068mZ.T = 0;
                    c6068mZ.Y = 4;
                    objW = c7675sZ5.w(mayaAccessibilityService4, str5, c6068mZ);
                    if (objW == xu) {
                        return xu;
                    }
                    return objW;
                }
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C8208uY0) it.next()).b);
                }
                listE = AbstractC7837t83.e(str5, arrayList);
                if (listE.size() < 2) {
                    z3 = false;
                } else {
                    mz1 = (MZ1) listE.get(0);
                    mz2 = (MZ1) listE.get(1);
                    if (mz1.b != mz2.b) {
                        z3 = false;
                    } else {
                        c2493Xz = mz1.a;
                        if (c2493Xz.b()) {
                            c2493Xz2 = mz2.a;
                            if (c2493Xz2.b()) {
                                z3 = false;
                            } else {
                                z3 = !c2493Xz.e.h(c2493Xz2.e);
                            }
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (z3) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC1329Mu.l("'", listE.size(), str5, "' matches ", " different things on screen ("), AbstractC6552oM.Q(AbstractC6552oM.l0(listE, 3), "; ", null, null, WR.j0, 30), ") — I won't guess which. Call read_screen_elements and tap the right one with tap_element(id=N)."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR.put("_reason", "ambiguous");
                    }
                    return jSONObjectR;
                }
                accessibilityNodeInfo = ((C8208uY0) AbstractC6552oM.I(list)).a;
                c6068mZ.R = c7675sZ5;
                c6068mZ.S = str5;
                c6068mZ.T = mayaAccessibilityService4;
                c6068mZ.U = accessibilityNodeInfo;
                c6068mZ.Y = 5;
                if (R03.b(150L, c6068mZ) == xu) {
                    return xu;
                }
                c7675sZ6 = c7675sZ5;
                String strE3 = AbstractC6079mb1.e("'", str5, "'");
                C2401Xc c2401Xc3 = new C2401Xc(mayaAccessibilityService4, str5, null, i);
                c6068mZ.R = null;
                c6068mZ.S = null;
                c6068mZ.T = null;
                c6068mZ.U = null;
                c6068mZ.Y = 6;
                objW = c7675sZ6.x(mayaAccessibilityService4, accessibilityNodeInfo, strE3, c2401Xc3, c6068mZ);
                if (objW == xu) {
                    return xu;
                }
                return objW;
            case 3:
                MayaAccessibilityService mayaAccessibilityService9 = c6068mZ.T;
                String str8 = c6068mZ.S;
                C7675sZ c7675sZ9 = c6068mZ.R;
                Gg3.i(objW);
                c7675sZ5 = c7675sZ9;
                str5 = str8;
                mayaAccessibilityService4 = mayaAccessibilityService9;
                objB0 = objW;
                list = (List) objB0;
                if (list == null) {
                    c6068mZ.R = r11;
                    c6068mZ.S = r11;
                    c6068mZ.T = 0;
                    c6068mZ.Y = 4;
                    objW = c7675sZ5.w(mayaAccessibilityService4, str5, c6068mZ);
                    if (objW == xu) {
                        return xu;
                    }
                    return objW;
                }
                arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C8208uY0) it.next()).b);
                }
                listE = AbstractC7837t83.e(str5, arrayList);
                if (listE.size() < 2) {
                    z3 = false;
                } else {
                    mz1 = (MZ1) listE.get(0);
                    mz2 = (MZ1) listE.get(1);
                    if (mz1.b != mz2.b) {
                        z3 = false;
                    } else {
                        c2493Xz = mz1.a;
                        if (c2493Xz.b()) {
                            c2493Xz2 = mz2.a;
                            if (c2493Xz2.b()) {
                                z3 = false;
                            } else {
                                z3 = !c2493Xz.e.h(c2493Xz2.e);
                            }
                        } else {
                            z3 = false;
                        }
                    }
                }
                if (z3) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(AbstractC1329Mu.l("'", listE.size(), str5, "' matches ", " different things on screen ("), AbstractC6552oM.Q(AbstractC6552oM.l0(listE, 3), "; ", null, null, WR.j0, 30), ") — I won't guess which. Call read_screen_elements and tap the right one with tap_element(id=N)."), false);
                    if (!AbstractC8011tn2.o("ambiguous")) {
                        jSONObjectR.put("_reason", "ambiguous");
                    }
                    return jSONObjectR;
                }
                accessibilityNodeInfo = ((C8208uY0) AbstractC6552oM.I(list)).a;
                c6068mZ.R = c7675sZ5;
                c6068mZ.S = str5;
                c6068mZ.T = mayaAccessibilityService4;
                c6068mZ.U = accessibilityNodeInfo;
                c6068mZ.Y = 5;
                if (R03.b(150L, c6068mZ) == xu) {
                    return xu;
                }
                c7675sZ6 = c7675sZ5;
                String strE4 = AbstractC6079mb1.e("'", str5, "'");
                C2401Xc c2401Xc4 = new C2401Xc(mayaAccessibilityService4, str5, null, i);
                c6068mZ.R = null;
                c6068mZ.S = null;
                c6068mZ.T = null;
                c6068mZ.U = null;
                c6068mZ.Y = 6;
                objW = c7675sZ6.x(mayaAccessibilityService4, accessibilityNodeInfo, strE4, c2401Xc4, c6068mZ);
                if (objW == xu) {
                    return xu;
                }
                return objW;
            case 4:
                Gg3.i(objW);
                return objW;
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo2 = c6068mZ.U;
                MayaAccessibilityService mayaAccessibilityService10 = c6068mZ.T;
                String str9 = c6068mZ.S;
                C7675sZ c7675sZ10 = c6068mZ.R;
                Gg3.i(objW);
                accessibilityNodeInfo = accessibilityNodeInfo2;
                mayaAccessibilityService4 = mayaAccessibilityService10;
                c7675sZ6 = c7675sZ10;
                str5 = str9;
                String strE5 = AbstractC6079mb1.e("'", str5, "'");
                C2401Xc c2401Xc5 = new C2401Xc(mayaAccessibilityService4, str5, null, i);
                c6068mZ.R = null;
                c6068mZ.S = null;
                c6068mZ.T = null;
                c6068mZ.U = null;
                c6068mZ.Y = 6;
                objW = c7675sZ6.x(mayaAccessibilityService4, accessibilityNodeInfo, strE5, c2401Xc5, c6068mZ);
                if (objW == xu) {
                    return xu;
                }
                return objW;
            case 6:
                Gg3.i(objW);
                return objW;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:61:0x014a A[PHI: r8 r9 r11 r12
  0x014a: PHI (r8v5 XU) = (r8v4 XU), (r8v4 XU), (r8v4 XU), (r8v4 XU), (r8v7 XU) binds: [B:53:0x0129, B:55:0x0131, B:57:0x0135, B:60:0x0148, B:218:0x014a] A[DONT_GENERATE, DONT_INLINE]
  0x014a: PHI (r9v9 java.util.Iterator) = 
  (r9v7 java.util.Iterator)
  (r9v7 java.util.Iterator)
  (r9v7 java.util.Iterator)
  (r9v7 java.util.Iterator)
  (r9v11 java.util.Iterator)
 binds: [B:53:0x0129, B:55:0x0131, B:57:0x0135, B:60:0x0148, B:218:0x014a] A[DONT_GENERATE, DONT_INLINE]
  0x014a: PHI (r11v5 java.lang.String) = 
  (r11v4 java.lang.String)
  (r11v4 java.lang.String)
  (r11v4 java.lang.String)
  (r11v4 java.lang.String)
  (r11v7 java.lang.String)
 binds: [B:53:0x0129, B:55:0x0131, B:57:0x0135, B:60:0x0148, B:218:0x014a] A[DONT_GENERATE, DONT_INLINE]
  0x014a: PHI (r12v4 java.lang.String) = 
  (r12v3 java.lang.String)
  (r12v3 java.lang.String)
  (r12v3 java.lang.String)
  (r12v3 java.lang.String)
  (r12v6 java.lang.String)
 binds: [B:53:0x0129, B:55:0x0131, B:57:0x0135, B:60:0x0148, B:218:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public final Object w(MayaAccessibilityService mayaAccessibilityService, String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6604oZ c6604oZ;
        XU xu;
        List list;
        Iterator it;
        String str2;
        int i;
        C2493Xz c2493XzB;
        ArrayList arrayList;
        double dMax;
        ArrayList arrayList2;
        XU xu2;
        C7675sZ c7675sZ;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C2493Xz c2493XzF;
        String str3 = str;
        int i2 = 0;
        if (interfaceC4174fU instanceof C6604oZ) {
            c6604oZ = (C6604oZ) interfaceC4174fU;
            int i3 = c6604oZ.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6604oZ.Y = i3 - Integer.MIN_VALUE;
            } else {
                c6604oZ = new C6604oZ(this, interfaceC4174fU);
            }
        } else {
            c6604oZ = new C6604oZ(this, interfaceC4174fU);
        }
        C6604oZ c6604oZ2 = c6604oZ;
        Object objX = c6604oZ2.W;
        XU xu3 = XU.O;
        int i4 = c6604oZ2.Y;
        if (i4 != 0) {
            if (i4 == 1) {
                AccessibilityNodeInfo accessibilityNodeInfo2 = c6604oZ2.V;
                C2493Xz c2493Xz = c6604oZ2.U;
                String str4 = c6604oZ2.T;
                MayaAccessibilityService mayaAccessibilityService3 = c6604oZ2.S;
                C7675sZ c7675sZ2 = c6604oZ2.R;
                Gg3.i(objX);
                accessibilityNodeInfo = accessibilityNodeInfo2;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                c7675sZ = c7675sZ2;
                xu2 = xu3;
                c2493XzB = c2493Xz;
                str3 = str4;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objX);
            }
        }
        Gg3.i(objX);
        mayaAccessibilityService.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (AccessibilityNodeInfo accessibilityNodeInfo3 : mayaAccessibilityService.i(new C5705lB0(mayaAccessibilityService, 2))) {
            if (mayaAccessibilityService.y(accessibilityNodeInfo3) && (c2493XzF = mayaAccessibilityService.f(accessibilityNodeInfo3, arrayList3.size())) != null) {
                arrayList3.add(new C8208uY0(accessibilityNodeInfo3, c2493XzF));
            }
        }
        Set set = GH0.a;
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((C8208uY0) it2.next()).b);
        }
        String strC = GH0.c(str);
        if (strC.length() == 0) {
            list = Q50.O;
            xu = xu3;
        } else {
            String str5 = " ";
            String strE = AbstractC6079mb1.e(" ", strC, " ");
            List listD0 = AbstractC5868ln2.d0(strC, new char[]{' '}, 0, 6);
            boolean zIsEmpty = listD0.isEmpty();
            Set set2 = GH0.a;
            if (!zIsEmpty) {
                Iterator it3 = listD0.iterator();
                int i5 = 0;
                while (it3.hasNext()) {
                    if ((!set2.contains((String) it3.next())) && (i5 = i5 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
                i2 = i5;
            }
            if (i2 < 1) {
                i2 = 1;
            }
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                C2493Xz c2493Xz2 = (C2493Xz) next;
                if (!c2493Xz2.i && !c2493Xz2.e.i() && c2493Xz2.h) {
                    List listI = AbstractC6820pM.i(c2493Xz2.b, c2493Xz2.c);
                    if (listI.isEmpty()) {
                        xu3 = xu3;
                        it = it4;
                        str2 = strC;
                        str5 = str5;
                        break;
                        break;
                    }
                    Iterator it5 = listI.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            xu3 = xu3;
                            it = it4;
                            str2 = strC;
                            str5 = str5;
                            break;
                            break;
                        }
                        String strC2 = GH0.c((String) it5.next());
                        Iterator it6 = it5;
                        it = it4;
                        if (strC2.length() < 2 || strC2.equals(strC)) {
                            str2 = strC;
                        } else {
                            str2 = strC;
                            List listD1 = AbstractC5868ln2.d0(strC2, new char[]{' '}, 0, 6);
                            if (!listD1.isEmpty()) {
                                Iterator it7 = listD1.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        if (!set2.contains((String) it7.next())) {
                                            if (AbstractC6494o8.q(str5, strC2, str5, strE, false)) {
                                                if (listD1.isEmpty()) {
                                                    i = 0;
                                                } else {
                                                    Iterator it8 = listD1.iterator();
                                                    i = 0;
                                                    while (it8.hasNext()) {
                                                        if ((!set2.contains((String) it8.next())) && (i = i + 1) < 0) {
                                                            AbstractC6820pM.p();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                                xu3 = xu3;
                                                if (((double) i) / ((double) i2) >= 0.4d) {
                                                    arrayList5.add(next);
                                                    break;
                                                }
                                            }
                                            it5 = it6;
                                            it4 = it;
                                            strC = str2;
                                            str5 = str5;
                                            xu3 = xu3;
                                        }
                                    }
                                }
                            }
                        }
                        str5 = str5;
                        it5 = it6;
                        it4 = it;
                        strC = str2;
                        str5 = str5;
                        xu3 = xu3;
                    }
                } else {
                    xu3 = xu3;
                    it = it4;
                    str2 = strC;
                    str5 = str5;
                    break;
                }
                it4 = it;
                strC = str2;
                str5 = str5;
                xu3 = xu3;
            }
            xu = xu3;
            list = arrayList5;
        }
        c2493XzB = GH0.b(list);
        if (c2493XzB != null) {
            C8208uY0 c8208uY0 = (C8208uY0) AbstractC6552oM.L(c2493XzB.a, arrayList3);
            AccessibilityNodeInfo accessibilityNodeInfo4 = c8208uY0 != null ? c8208uY0.a : null;
            if (accessibilityNodeInfo4 != null) {
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("SCREEN tap_text contained n=" + list.size());
                c6604oZ2.R = this;
                c6604oZ2.S = mayaAccessibilityService;
                c6604oZ2.T = str3;
                c6604oZ2.U = c2493XzB;
                c6604oZ2.V = accessibilityNodeInfo4;
                c6604oZ2.Y = 1;
                xu2 = xu;
                if (R03.b(150L, c6604oZ2) == xu2) {
                    return xu2;
                }
                c7675sZ = this;
                mayaAccessibilityService2 = mayaAccessibilityService;
                accessibilityNodeInfo = accessibilityNodeInfo4;
            }
        }
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
        Iterator it9 = arrayList3.iterator();
        while (it9.hasNext()) {
            arrayList6.add(((C8208uY0) it9.next()).b.c());
        }
        String strC3 = GH0.c(str);
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        Iterator it10 = arrayList6.iterator();
        int i6 = 0;
        while (it10.hasNext()) {
            Object next2 = it10.next();
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            String string = AbstractC5868ln2.s0((String) next2).toString();
            if (string.length() == 0 || string.equals("(no label)")) {
                it10 = it10;
                hashSet = hashSet;
                arrayList2 = arrayList7;
            } else {
                String strC4 = GH0.c(string);
                if (strC4.length() != 0 && hashSet.add(strC4)) {
                    if (strC3.length() == 0 || strC4.length() == 0) {
                        arrayList = arrayList7;
                        dMax = 0.0d;
                    } else if (strC3.equals(strC4)) {
                        dMax = 1.0d;
                        arrayList = arrayList7;
                    } else {
                        double dA = GH0.a(strC3, strC4);
                        List listD2 = AbstractC5868ln2.d0(strC3, new char[]{' '}, 0, 6);
                        List listD3 = AbstractC5868ln2.d0(strC4, new char[]{' '}, 0, 6);
                        Iterator it11 = listD2.iterator();
                        double d = 0.0d;
                        while (it11.hasNext()) {
                            String str6 = (String) it11.next();
                            Iterator it12 = listD3.iterator();
                            if (!it12.hasNext()) {
                                throw new NoSuchElementException();
                            }
                            Iterator it13 = it11;
                            double dA2 = GH0.a(str6, (String) it12.next());
                            while (it12.hasNext()) {
                                dA2 = Math.max(dA2, GH0.a(str6, (String) it12.next()));
                                arrayList7 = arrayList7;
                                listD3 = listD3;
                            }
                            d += dA2;
                            it11 = it13;
                        }
                        arrayList = arrayList7;
                        dMax = Math.max(dA, Math.max(0.95d * (d / ((double) listD2.size())), (AbstractC5868ln2.x(strC4, strC3, false) || AbstractC5868ln2.x(strC3, strC4, false)) ? ((((double) Math.min(strC3.length(), strC4.length())) * 0.4d) / ((double) Math.max(strC3.length(), strC4.length()))) + 0.6d : 0.0d));
                    }
                    arrayList2 = arrayList;
                    arrayList2.add(new C7866tF2(string, Double.valueOf(dMax), Integer.valueOf(i6)));
                } else {
                    it10 = it10;
                    hashSet = hashSet;
                    arrayList2 = arrayList7;
                }
            }
            it10 = it10;
            arrayList7 = arrayList2;
            i6 = i7;
            hashSet = hashSet;
        }
        List listL0 = AbstractC6552oM.l0(AbstractC6552oM.k0(arrayList7, new C0002Aa(new C6793pF0(1), 10)), 6);
        ArrayList arrayList8 = new ArrayList(AbstractC7088qM.r(listL0, 10));
        Iterator it14 = listL0.iterator();
        while (it14.hasNext()) {
            String strReplace = ((String) ((C7866tF2) it14.next()).O).replace('\n', ' ');
            if (strReplace.length() > 60) {
                strReplace = AbstractC3708dj.j(AbstractC5868ln2.u0(AbstractC5868ln2.p0(57, strReplace)).toString(), "...");
            }
            arrayList8.add(strReplace);
        }
        File file2 = AbstractC3806e6.a;
        int size = arrayList3.size();
        int size2 = list.size();
        int size3 = arrayList8.size();
        StringBuilder sbK = AbstractC1329Mu.k(size, size2, "SCREEN tap_text miss labels=", " contained=", " suggested=");
        sbK.append(size3);
        AbstractC3806e6.c(sbK.toString());
        if (arrayList8.isEmpty()) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Screen pe '", str, "' naam ka kuch nahi mila, aur is screen pe koi label hi nahi dikh raha (screen badal rahi hai, ya ye app labels nahi deta). read_screen_elements se list lo aur tap_element(id=N) use karo."), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR.put("_reason", "not_found");
            }
            return jSONObjectR;
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Screen pe '", str, "' naam ka kuch nahi mila. Abhi screen pe sabse milte-julte labels: ", AbstractC6552oM.Q(arrayList8, ", ", null, null, WR.k0, 30), ". Inme se sahi wala ho to tap_text me wahi label EXACT likho; nahi to read_screen_elements karke tap_element(id=N) use karo."), false);
        if (!AbstractC8011tn2.o("not_found")) {
            jSONObjectR2.put("_reason", "not_found");
        }
        return jSONObjectR2;
        String strC5 = c2493XzB.c();
        String strH = NK.h(AbstractC0094Ax.n("'", strC5, "' (asked: '", str3, "'; '"), strC5, "' is the only thing on screen inside that)");
        c6604oZ2.R = null;
        c6604oZ2.S = null;
        c6604oZ2.T = null;
        c6604oZ2.U = null;
        c6604oZ2.V = null;
        c6604oZ2.Y = 2;
        objX = c7675sZ.x(mayaAccessibilityService2, accessibilityNodeInfo, strH, null, c6604oZ2);
        return objX == xu2 ? xu2 : objX;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x010a  */
    /* JADX WARN: Code duplicated, block: B:28:0x0129 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x012a  */
    /* JADX WARN: Code duplicated, block: B:32:0x012f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0149  */
    /* JADX WARN: Code duplicated, block: B:43:0x0170 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x0171  */
    /* JADX WARN: Code duplicated, block: B:47:0x0191 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x0192  */
    /* JADX WARN: Code duplicated, block: B:51:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01e1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x0200  */
    /* JADX WARN: Code duplicated, block: B:66:0x0206  */
    /* JADX WARN: Code duplicated, block: B:70:0x022b  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object x(MayaAccessibilityService mayaAccessibilityService, AccessibilityNodeInfo accessibilityNodeInfo, String str, C2401Xc c2401Xc, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6872pZ c6872pZ;
        String strL;
        String str2;
        C7675sZ c7675sZ;
        Object obj;
        MayaAccessibilityService mayaAccessibilityService2;
        C9632zr c9632zr;
        InterfaceC0139Bi0 interfaceC0139Bi0;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        String str3;
        MayaAccessibilityService mayaAccessibilityService3;
        String str4;
        C7675sZ c7675sZ2;
        String str5;
        int i;
        Object objK;
        String str6;
        C7675sZ c7675sZ3;
        AccessibilityNodeInfo accessibilityNodeInfo3;
        AccessibilityNodeInfo accessibilityNodeInfo4;
        JSONObject jSONObjectR;
        Object obj2;
        String str7;
        String str8;
        int i2;
        boolean z;
        AccessibilityNodeInfo accessibilityNodeInfo5 = accessibilityNodeInfo;
        if (interfaceC4174fU instanceof C6872pZ) {
            c6872pZ = (C6872pZ) interfaceC4174fU;
            int i3 = c6872pZ.b0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c6872pZ.b0 = i3 - Integer.MIN_VALUE;
            } else {
                c6872pZ = new C6872pZ(this, interfaceC4174fU);
            }
        } else {
            c6872pZ = new C6872pZ(this, interfaceC4174fU);
        }
        Object objD = c6872pZ.Z;
        XU xu = XU.O;
        int i4 = c6872pZ.b0;
        C7854tC2 c7854tC2 = C7854tC2.a;
        String str9 = ".";
        switch (i4) {
            case 0:
                Gg3.i(objD);
                strL = mayaAccessibilityService.L();
                C9632zr c9632zrE = MayaAccessibilityService.e(accessibilityNodeInfo);
                c6872pZ.R = this;
                c6872pZ.S = mayaAccessibilityService;
                c6872pZ.T = accessibilityNodeInfo5;
                str2 = str;
                c6872pZ.U = str2;
                c6872pZ.V = c2401Xc;
                c6872pZ.W = strL;
                c6872pZ.X = c9632zrE;
                c6872pZ.b0 = 1;
                Object objU = mayaAccessibilityService.U(accessibilityNodeInfo5, 900L, c6872pZ);
                if (objU == xu) {
                    return xu;
                }
                c7675sZ = this;
                obj = objU;
                mayaAccessibilityService2 = mayaAccessibilityService;
                c9632zr = c9632zrE;
                interfaceC0139Bi0 = c2401Xc;
                if (((Boolean) obj).booleanValue()) {
                    y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=true");
                    c6872pZ.R = c7854tC2;
                    c6872pZ.S = str2;
                    c6872pZ.T = null;
                    c6872pZ.U = null;
                    c6872pZ.V = null;
                    c6872pZ.W = null;
                    c6872pZ.X = null;
                    c6872pZ.Y = 1;
                    c6872pZ.b0 = 2;
                    objD = c7675sZ.d(mayaAccessibilityService2, strL, c6872pZ);
                    if (objD == xu) {
                        return xu;
                    }
                    str5 = str2;
                    i = 1;
                    return C7854tC2.c(c7854tC2, i != 0, "Tapped " + str5 + "." + objD);
                }
                if (interfaceC0139Bi0 != null) {
                    mayaAccessibilityService2.getClass();
                    if (accessibilityNodeInfo5 != null || !accessibilityNodeInfo5.isCheckable()) {
                        c6872pZ.R = c7675sZ;
                        c6872pZ.S = mayaAccessibilityService2;
                        c6872pZ.T = accessibilityNodeInfo5;
                        c6872pZ.U = str2;
                        c6872pZ.V = interfaceC0139Bi0;
                        c6872pZ.W = strL;
                        c6872pZ.X = c9632zr;
                        c6872pZ.b0 = 3;
                        if (R03.b(350L, c6872pZ) == xu) {
                            return xu;
                        }
                        C7675sZ c7675sZ4 = c7675sZ;
                        accessibilityNodeInfo2 = accessibilityNodeInfo5;
                        str3 = strL;
                        mayaAccessibilityService3 = mayaAccessibilityService2;
                        str4 = str2;
                        c7675sZ2 = c7675sZ4;
                        c6872pZ.R = c7675sZ2;
                        c6872pZ.S = mayaAccessibilityService3;
                        c6872pZ.T = accessibilityNodeInfo2;
                        c6872pZ.U = str4;
                        c6872pZ.V = str3;
                        c6872pZ.W = c9632zr;
                        c6872pZ.X = null;
                        c6872pZ.b0 = 4;
                        objK = interfaceC0139Bi0.k(c6872pZ);
                        if (objK == xu) {
                            return xu;
                        }
                        String str10 = str4;
                        mayaAccessibilityService2 = mayaAccessibilityService3;
                        objD = objK;
                        str6 = str10;
                        AccessibilityNodeInfo accessibilityNodeInfo6 = accessibilityNodeInfo2;
                        c7675sZ3 = c7675sZ2;
                        accessibilityNodeInfo3 = accessibilityNodeInfo6;
                        accessibilityNodeInfo4 = (AccessibilityNodeInfo) objD;
                        if (accessibilityNodeInfo4 != null) {
                            c6872pZ.R = c7675sZ3;
                            c6872pZ.S = mayaAccessibilityService2;
                            c6872pZ.T = accessibilityNodeInfo3;
                            c6872pZ.U = str6;
                            c6872pZ.V = str3;
                            c6872pZ.W = c9632zr;
                            c6872pZ.b0 = 5;
                            MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.V;
                            objD = mayaAccessibilityService2.U(accessibilityNodeInfo4, 900L, c6872pZ);
                            if (objD == xu) {
                                return xu;
                            }
                            obj2 = objD;
                            str7 = str3;
                            str8 = str6;
                            if (!((Boolean) obj2).booleanValue()) {
                                y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo3, "changed=true retry=1");
                                c6872pZ.R = c7854tC2;
                                c6872pZ.S = str8;
                                c6872pZ.T = null;
                                c6872pZ.U = null;
                                c6872pZ.V = null;
                                c6872pZ.W = null;
                                c6872pZ.Y = 1;
                                c6872pZ.b0 = 6;
                                objD = c7675sZ3.d(mayaAccessibilityService2, str7, c6872pZ);
                                if (objD == xu) {
                                    return xu;
                                }
                                i2 = 1;
                                if (i2 != 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                return C7854tC2.c(c7854tC2, z, "Tapped " + str8 + str9 + objD);
                            }
                            AccessibilityNodeInfo accessibilityNodeInfo7 = accessibilityNodeInfo3;
                            str2 = str8;
                            accessibilityNodeInfo5 = accessibilityNodeInfo7;
                        } else {
                            accessibilityNodeInfo5 = accessibilityNodeInfo3;
                            str2 = str6;
                        }
                    }
                }
                y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=false");
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Tapped "), str2, " but nothing visibly changed — it may not have registered. Verify with read_screen_elements before assuming it's done."), true);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR.put("_reason", "unverified");
                }
                return jSONObjectR;
            case 1:
                c9632zr = c6872pZ.X;
                String str11 = (String) c6872pZ.W;
                interfaceC0139Bi0 = (InterfaceC0139Bi0) c6872pZ.V;
                str2 = c6872pZ.U;
                AccessibilityNodeInfo accessibilityNodeInfo8 = c6872pZ.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) c6872pZ.S;
                c7675sZ = (C7675sZ) c6872pZ.R;
                Gg3.i(objD);
                obj = objD;
                strL = str11;
                accessibilityNodeInfo5 = accessibilityNodeInfo8;
                if (((Boolean) obj).booleanValue()) {
                    y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=true");
                    c6872pZ.R = c7854tC2;
                    c6872pZ.S = str2;
                    c6872pZ.T = null;
                    c6872pZ.U = null;
                    c6872pZ.V = null;
                    c6872pZ.W = null;
                    c6872pZ.X = null;
                    c6872pZ.Y = 1;
                    c6872pZ.b0 = 2;
                    objD = c7675sZ.d(mayaAccessibilityService2, strL, c6872pZ);
                    if (objD == xu) {
                        return xu;
                    }
                    str5 = str2;
                    i = 1;
                    if (i != 0) {
                    }
                    return C7854tC2.c(c7854tC2, i != 0, "Tapped " + str5 + "." + objD);
                }
                if (interfaceC0139Bi0 != null) {
                    mayaAccessibilityService2.getClass();
                    if (accessibilityNodeInfo5 != null) {
                    }
                    c6872pZ.R = c7675sZ;
                    c6872pZ.S = mayaAccessibilityService2;
                    c6872pZ.T = accessibilityNodeInfo5;
                    c6872pZ.U = str2;
                    c6872pZ.V = interfaceC0139Bi0;
                    c6872pZ.W = strL;
                    c6872pZ.X = c9632zr;
                    c6872pZ.b0 = 3;
                    if (R03.b(350L, c6872pZ) == xu) {
                        return xu;
                    }
                    C7675sZ c7675sZ5 = c7675sZ;
                    accessibilityNodeInfo2 = accessibilityNodeInfo5;
                    str3 = strL;
                    mayaAccessibilityService3 = mayaAccessibilityService2;
                    str4 = str2;
                    c7675sZ2 = c7675sZ5;
                    c6872pZ.R = c7675sZ2;
                    c6872pZ.S = mayaAccessibilityService3;
                    c6872pZ.T = accessibilityNodeInfo2;
                    c6872pZ.U = str4;
                    c6872pZ.V = str3;
                    c6872pZ.W = c9632zr;
                    c6872pZ.X = null;
                    c6872pZ.b0 = 4;
                    objK = interfaceC0139Bi0.k(c6872pZ);
                    if (objK == xu) {
                        return xu;
                    }
                    String str12 = str4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    objD = objK;
                    str6 = str12;
                    AccessibilityNodeInfo accessibilityNodeInfo9 = accessibilityNodeInfo2;
                    c7675sZ3 = c7675sZ2;
                    accessibilityNodeInfo3 = accessibilityNodeInfo9;
                    accessibilityNodeInfo4 = (AccessibilityNodeInfo) objD;
                    if (accessibilityNodeInfo4 != null) {
                        c6872pZ.R = c7675sZ3;
                        c6872pZ.S = mayaAccessibilityService2;
                        c6872pZ.T = accessibilityNodeInfo3;
                        c6872pZ.U = str6;
                        c6872pZ.V = str3;
                        c6872pZ.W = c9632zr;
                        c6872pZ.b0 = 5;
                        MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.V;
                        objD = mayaAccessibilityService2.U(accessibilityNodeInfo4, 900L, c6872pZ);
                        if (objD == xu) {
                            return xu;
                        }
                        obj2 = objD;
                        str7 = str3;
                        str8 = str6;
                        if (!((Boolean) obj2).booleanValue()) {
                            y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo3, "changed=true retry=1");
                            c6872pZ.R = c7854tC2;
                            c6872pZ.S = str8;
                            c6872pZ.T = null;
                            c6872pZ.U = null;
                            c6872pZ.V = null;
                            c6872pZ.W = null;
                            c6872pZ.Y = 1;
                            c6872pZ.b0 = 6;
                            objD = c7675sZ3.d(mayaAccessibilityService2, str7, c6872pZ);
                            if (objD == xu) {
                                return xu;
                            }
                            i2 = 1;
                            if (i2 != 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return C7854tC2.c(c7854tC2, z, "Tapped " + str8 + str9 + objD);
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo10 = accessibilityNodeInfo3;
                        str2 = str8;
                        accessibilityNodeInfo5 = accessibilityNodeInfo10;
                    } else {
                        accessibilityNodeInfo5 = accessibilityNodeInfo3;
                        str2 = str6;
                    }
                    break;
                }
                y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=false");
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Tapped "), str2, " but nothing visibly changed — it may not have registered. Verify with read_screen_elements before assuming it's done."), true);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR.put("_reason", "unverified");
                }
                return jSONObjectR;
            case 2:
                i = c6872pZ.Y;
                str5 = (String) c6872pZ.S;
                c7854tC2 = (C7854tC2) c6872pZ.R;
                Gg3.i(objD);
                if (i != 0) {
                }
                return C7854tC2.c(c7854tC2, i != 0, "Tapped " + str5 + "." + objD);
            case 3:
                c9632zr = c6872pZ.X;
                str3 = (String) c6872pZ.W;
                interfaceC0139Bi0 = (InterfaceC0139Bi0) c6872pZ.V;
                str4 = c6872pZ.U;
                accessibilityNodeInfo2 = c6872pZ.T;
                MayaAccessibilityService mayaAccessibilityService6 = (MayaAccessibilityService) c6872pZ.S;
                c7675sZ2 = (C7675sZ) c6872pZ.R;
                Gg3.i(objD);
                mayaAccessibilityService3 = mayaAccessibilityService6;
                c6872pZ.R = c7675sZ2;
                c6872pZ.S = mayaAccessibilityService3;
                c6872pZ.T = accessibilityNodeInfo2;
                c6872pZ.U = str4;
                c6872pZ.V = str3;
                c6872pZ.W = c9632zr;
                c6872pZ.X = null;
                c6872pZ.b0 = 4;
                objK = interfaceC0139Bi0.k(c6872pZ);
                if (objK == xu) {
                    return xu;
                }
                String str13 = str4;
                mayaAccessibilityService2 = mayaAccessibilityService3;
                objD = objK;
                str6 = str13;
                AccessibilityNodeInfo accessibilityNodeInfo11 = accessibilityNodeInfo2;
                c7675sZ3 = c7675sZ2;
                accessibilityNodeInfo3 = accessibilityNodeInfo11;
                accessibilityNodeInfo4 = (AccessibilityNodeInfo) objD;
                if (accessibilityNodeInfo4 != null) {
                    c6872pZ.R = c7675sZ3;
                    c6872pZ.S = mayaAccessibilityService2;
                    c6872pZ.T = accessibilityNodeInfo3;
                    c6872pZ.U = str6;
                    c6872pZ.V = str3;
                    c6872pZ.W = c9632zr;
                    c6872pZ.b0 = 5;
                    MayaAccessibilityService mayaAccessibilityService7 = MayaAccessibilityService.V;
                    objD = mayaAccessibilityService2.U(accessibilityNodeInfo4, 900L, c6872pZ);
                    if (objD == xu) {
                        return xu;
                    }
                    obj2 = objD;
                    str7 = str3;
                    str8 = str6;
                    if (!((Boolean) obj2).booleanValue()) {
                        y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo3, "changed=true retry=1");
                        c6872pZ.R = c7854tC2;
                        c6872pZ.S = str8;
                        c6872pZ.T = null;
                        c6872pZ.U = null;
                        c6872pZ.V = null;
                        c6872pZ.W = null;
                        c6872pZ.Y = 1;
                        c6872pZ.b0 = 6;
                        objD = c7675sZ3.d(mayaAccessibilityService2, str7, c6872pZ);
                        if (objD == xu) {
                            return xu;
                        }
                        i2 = 1;
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return C7854tC2.c(c7854tC2, z, "Tapped " + str8 + str9 + objD);
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo12 = accessibilityNodeInfo3;
                    str2 = str8;
                    accessibilityNodeInfo5 = accessibilityNodeInfo12;
                } else {
                    accessibilityNodeInfo5 = accessibilityNodeInfo3;
                    str2 = str6;
                }
                y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=false");
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Tapped "), str2, " but nothing visibly changed — it may not have registered. Verify with read_screen_elements before assuming it's done."), true);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR.put("_reason", "unverified");
                }
                return jSONObjectR;
            case 4:
                c9632zr = (C9632zr) c6872pZ.W;
                str3 = (String) c6872pZ.V;
                str6 = c6872pZ.U;
                AccessibilityNodeInfo accessibilityNodeInfo13 = c6872pZ.T;
                mayaAccessibilityService2 = (MayaAccessibilityService) c6872pZ.S;
                c7675sZ3 = (C7675sZ) c6872pZ.R;
                Gg3.i(objD);
                accessibilityNodeInfo3 = accessibilityNodeInfo13;
                str9 = ".";
                accessibilityNodeInfo4 = (AccessibilityNodeInfo) objD;
                if (accessibilityNodeInfo4 != null) {
                    c6872pZ.R = c7675sZ3;
                    c6872pZ.S = mayaAccessibilityService2;
                    c6872pZ.T = accessibilityNodeInfo3;
                    c6872pZ.U = str6;
                    c6872pZ.V = str3;
                    c6872pZ.W = c9632zr;
                    c6872pZ.b0 = 5;
                    MayaAccessibilityService mayaAccessibilityService8 = MayaAccessibilityService.V;
                    objD = mayaAccessibilityService2.U(accessibilityNodeInfo4, 900L, c6872pZ);
                    if (objD == xu) {
                        return xu;
                    }
                    obj2 = objD;
                    str7 = str3;
                    str8 = str6;
                    if (!((Boolean) obj2).booleanValue()) {
                        y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo3, "changed=true retry=1");
                        c6872pZ.R = c7854tC2;
                        c6872pZ.S = str8;
                        c6872pZ.T = null;
                        c6872pZ.U = null;
                        c6872pZ.V = null;
                        c6872pZ.W = null;
                        c6872pZ.Y = 1;
                        c6872pZ.b0 = 6;
                        objD = c7675sZ3.d(mayaAccessibilityService2, str7, c6872pZ);
                        if (objD == xu) {
                            return xu;
                        }
                        i2 = 1;
                        if (i2 != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        return C7854tC2.c(c7854tC2, z, "Tapped " + str8 + str9 + objD);
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo14 = accessibilityNodeInfo3;
                    str2 = str8;
                    accessibilityNodeInfo5 = accessibilityNodeInfo14;
                } else {
                    accessibilityNodeInfo5 = accessibilityNodeInfo3;
                    str2 = str6;
                }
                y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=false");
                jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Tapped "), str2, " but nothing visibly changed — it may not have registered. Verify with read_screen_elements before assuming it's done."), true);
                if (!AbstractC8011tn2.o("unverified")) {
                    jSONObjectR.put("_reason", "unverified");
                }
                return jSONObjectR;
            case 5:
                c9632zr = (C9632zr) c6872pZ.W;
                str3 = (String) c6872pZ.V;
                str6 = c6872pZ.U;
                accessibilityNodeInfo3 = c6872pZ.T;
                MayaAccessibilityService mayaAccessibilityService9 = (MayaAccessibilityService) c6872pZ.S;
                C7675sZ c7675sZ6 = (C7675sZ) c6872pZ.R;
                Gg3.i(objD);
                mayaAccessibilityService2 = mayaAccessibilityService9;
                c7675sZ3 = c7675sZ6;
                str9 = ".";
                obj2 = objD;
                str7 = str3;
                str8 = str6;
                if (!((Boolean) obj2).booleanValue()) {
                    AccessibilityNodeInfo accessibilityNodeInfo15 = accessibilityNodeInfo3;
                    str2 = str8;
                    accessibilityNodeInfo5 = accessibilityNodeInfo15;
                    y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo5, "changed=false");
                    jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Tapped "), str2, " but nothing visibly changed — it may not have registered. Verify with read_screen_elements before assuming it's done."), true);
                    if (!AbstractC8011tn2.o("unverified")) {
                        jSONObjectR.put("_reason", "unverified");
                    }
                    return jSONObjectR;
                }
                y(c9632zr, mayaAccessibilityService2, accessibilityNodeInfo3, "changed=true retry=1");
                c6872pZ.R = c7854tC2;
                c6872pZ.S = str8;
                c6872pZ.T = null;
                c6872pZ.U = null;
                c6872pZ.V = null;
                c6872pZ.W = null;
                c6872pZ.Y = 1;
                c6872pZ.b0 = 6;
                objD = c7675sZ3.d(mayaAccessibilityService2, str7, c6872pZ);
                if (objD == xu) {
                    return xu;
                }
                i2 = 1;
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return C7854tC2.c(c7854tC2, z, "Tapped " + str8 + str9 + objD);
            case 6:
                i2 = c6872pZ.Y;
                str8 = (String) c6872pZ.S;
                c7854tC2 = (C7854tC2) c6872pZ.R;
                Gg3.i(objD);
                str9 = ".";
                if (i2 != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return C7854tC2.c(c7854tC2, z, "Tapped " + str8 + str9 + objD);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:40:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x010b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0111 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x011c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x0121  */
    /* JADX WARN: Code duplicated, block: B:55:0x0126  */
    /* JADX WARN: Code duplicated, block: B:57:0x012c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0133  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x013d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x0146  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x014e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x019d  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x01c8  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:86:0x01c8 -> B:87:0x01ca). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object z(int r24, defpackage.InterfaceC4174fU r25, java.lang.String r26, java.lang.String r27) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7675sZ.z(int, fU, java.lang.String, java.lang.String):java.lang.Object");
    }
}
