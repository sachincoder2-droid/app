package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: zz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9664zz implements InterfaceC3035bC2 {
    public static final Set c = B52.i("close", "stop", "off", "band", "exit", "shut");
    public final C5930m21 a;
    public final List b = AbstractC6820pM.i("take_photo", "record_video", "stop_video_recording", "look_through_camera");

    public C9664zz(C5930m21 c5930m21) {
        this.a = c5930m21;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:115:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:63:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0143 A[PHI: r3
  0x0143: PHI (r3v36 java.lang.Object) = (r3v32 java.lang.Object), (r3v1 java.lang.Object) binds: [B:68:0x0140, B:16:0x004a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:98:0x01d0  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8860wz c8860wz;
        String lowerCase;
        C9664zz c9664zz;
        C8592vz c8592vz;
        JSONObject jSONObject2;
        String str2;
        JSONObject jSONObjectJ;
        String str3;
        C8592vz c8592vz2;
        JSONObject jSONObjectJ2;
        String str4;
        if (interfaceC4174fU instanceof C8860wz) {
            c8860wz = (C8860wz) interfaceC4174fU;
            int i = c8860wz.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8860wz.V = i - Integer.MIN_VALUE;
            } else {
                c8860wz = new C8860wz(this, interfaceC4174fU);
            }
        } else {
            c8860wz = new C8860wz(this, interfaceC4174fU);
        }
        Object objD = c8860wz.T;
        XU xu = XU.O;
        switch (c8860wz.V) {
            case 0:
                Gg3.i(objD);
                int iHashCode = str.hashCode();
                C5930m21 c5930m21 = this.a;
                switch (iHashCode) {
                    case -2106940659:
                        if (str.equals("record_video")) {
                            String strOptString = jSONObject.optString("camera", "back");
                            int iOptInt = jSONObject.optInt("seconds", 0);
                            c8860wz.V = 3;
                            objD = d(iOptInt, c8860wz, strOptString);
                            return objD == xu ? xu : objD;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -1549126785:
                        if (str.equals("look_through_camera")) {
                            String strJ = AbstractC0094Ax.j("action", jSONObject);
                            Locale locale = Locale.ROOT;
                            boolean zContains = c.contains(strJ.toLowerCase(locale));
                            String lowerCase2 = AbstractC5868ln2.s0(jSONObject.optString("purpose")).toString().toLowerCase(locale);
                            boolean z = AbstractC8011tn2.u(lowerCase2, "face", false) || lowerCase2.equals("recognise") || lowerCase2.equals("recognize");
                            String lowerCase3 = AbstractC5868ln2.s0(jSONObject.optString("camera")).toString().toLowerCase(locale);
                            if (AbstractC8011tn2.o(lowerCase3)) {
                                lowerCase3 = z ? "front" : "back";
                            }
                            if (!zContains) {
                                c8860wz.V = 6;
                                objD = c5930m21.d(c8860wz, lowerCase3, z);
                                if (objD == xu) {
                                    return xu;
                                }
                                c8592vz2 = (C8592vz) objD;
                                jSONObjectJ2 = AbstractC7896tN0.j("success", c8592vz2.a);
                                jSONObjectJ2.put("message", c8592vz2.b);
                                str4 = c8592vz2.c;
                                if (str4 != null) {
                                    return jSONObjectJ2;
                                }
                                return jSONObjectJ2;
                            }
                            c8860wz.V = 5;
                            objD = c5930m21.c(c8860wz);
                            if (objD == xu) {
                                return xu;
                            }
                            c8592vz2 = (C8592vz) objD;
                            jSONObjectJ2 = AbstractC7896tN0.j("success", c8592vz2.a);
                            jSONObjectJ2.put("message", c8592vz2.b);
                            str4 = c8592vz2.c;
                            if (str4 != null || AbstractC8011tn2.o(str4)) {
                                return jSONObjectJ2;
                            }
                            jSONObjectJ2.put("_reason", str4);
                            return jSONObjectJ2;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -778038150:
                        if (str.equals("take_photo")) {
                            String strOptString2 = jSONObject.optString("camera", "back");
                            Locale locale2 = Locale.ROOT;
                            lowerCase = strOptString2.toLowerCase(locale2);
                            if (AbstractC8011tn2.o(lowerCase)) {
                                lowerCase = "back";
                            }
                            if (lowerCase.equals("front")) {
                                LQ1 lq1 = T32.a;
                                String strD = UH0.d(UH0.a, 0L, 3);
                                if (strD != null && !AbstractC8011tn2.o(strD)) {
                                    List listH = T32.a.h(0, strD.toLowerCase(locale2));
                                    if (!listH.isEmpty()) {
                                        Iterator it = listH.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (T32.b.contains((String) it.next())) {
                                                    c8860wz.R = this;
                                                    c8860wz.S = lowerCase;
                                                    c8860wz.V = 1;
                                                    objD = c5930m21.r(c8860wz);
                                                    if (objD == xu) {
                                                        return xu;
                                                    }
                                                    c9664zz = this;
                                                    c8592vz = (C8592vz) objD;
                                                    if (c8592vz == null) {
                                                        c8860wz.R = null;
                                                        c8860wz.S = null;
                                                        c8860wz.V = 2;
                                                        objD = c9664zz.e(lowerCase, c8860wz);
                                                        if (objD == xu) {
                                                            return xu;
                                                        }
                                                        return objD;
                                                    }
                                                    jSONObject2 = new JSONObject();
                                                    jSONObject2.put("success", c8592vz.a);
                                                    jSONObject2.put("message", c8592vz.b);
                                                    str2 = c8592vz.c;
                                                    if (str2 != null || AbstractC8011tn2.o(str2)) {
                                                        return jSONObject2;
                                                    }
                                                    jSONObject2.put("_reason", str2);
                                                    return jSONObject2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            c9664zz = this;
                            c8592vz = null;
                            if (c8592vz == null) {
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("success", c8592vz.a);
                                jSONObject2.put("message", c8592vz.b);
                                str2 = c8592vz.c;
                                if (str2 != null) {
                                    return jSONObject2;
                                }
                                return jSONObject2;
                            }
                            c8860wz.R = null;
                            c8860wz.S = null;
                            c8860wz.V = 2;
                            objD = c9664zz.e(lowerCase, c8860wz);
                            if (objD == xu) {
                                return xu;
                            }
                            return objD;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 782076144:
                        if (str.equals("stop_video_recording")) {
                            c8860wz.V = 4;
                            objD = c5930m21.u(c8860wz);
                            if (objD == xu) {
                                return xu;
                            }
                            C8592vz c8592vz3 = (C8592vz) objD;
                            jSONObjectJ = AbstractC7896tN0.j("success", c8592vz3.a);
                            jSONObjectJ.put("message", c8592vz3.b);
                            str3 = c8592vz3.c;
                            if (str3 == null && !AbstractC8011tn2.o(str3)) {
                                jSONObjectJ.put("_reason", str3);
                                return jSONObjectJ;
                            }
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                lowerCase = c8860wz.S;
                c9664zz = c8860wz.R;
                Gg3.i(objD);
                c8592vz = (C8592vz) objD;
                if (c8592vz == null) {
                    jSONObject2 = new JSONObject();
                    jSONObject2.put("success", c8592vz.a);
                    jSONObject2.put("message", c8592vz.b);
                    str2 = c8592vz.c;
                    if (str2 != null) {
                        return jSONObject2;
                    }
                    return jSONObject2;
                }
                c8860wz.R = null;
                c8860wz.S = null;
                c8860wz.V = 2;
                objD = c9664zz.e(lowerCase, c8860wz);
                if (objD == xu) {
                    return xu;
                }
                return objD;
            case 2:
                Gg3.i(objD);
                return objD;
            case 3:
                Gg3.i(objD);
            case 4:
                Gg3.i(objD);
                C8592vz c8592vz4 = (C8592vz) objD;
                jSONObjectJ = AbstractC7896tN0.j("success", c8592vz4.a);
                jSONObjectJ.put("message", c8592vz4.b);
                str3 = c8592vz4.c;
                return str3 == null ? jSONObjectJ : jSONObjectJ;
            case 5:
                Gg3.i(objD);
                c8592vz2 = (C8592vz) objD;
                jSONObjectJ2 = AbstractC7896tN0.j("success", c8592vz2.a);
                jSONObjectJ2.put("message", c8592vz2.b);
                str4 = c8592vz2.c;
                if (str4 != null) {
                    return jSONObjectJ2;
                }
                return jSONObjectJ2;
            case 6:
                Gg3.i(objD);
                c8592vz2 = (C8592vz) objD;
                jSONObjectJ2 = AbstractC7896tN0.j("success", c8592vz2.a);
                jSONObjectJ2.put("message", c8592vz2.b);
                str4 = c8592vz2.c;
                if (str4 != null) {
                    return jSONObjectJ2;
                }
                return jSONObjectJ2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("take_photo"), C7854tC2.a("record_video"), C7854tC2.a("stop_video_recording"), C7854tC2.a("look_through_camera"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(int i, InterfaceC4174fU interfaceC4174fU, String str) throws JSONException {
        C9128xz c9128xz;
        C8592vz c8592vz;
        if (interfaceC4174fU instanceof C9128xz) {
            c9128xz = (C9128xz) interfaceC4174fU;
            int i2 = c9128xz.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9128xz.T = i2 - Integer.MIN_VALUE;
            } else {
                c9128xz = new C9128xz(this, interfaceC4174fU);
            }
        } else {
            c9128xz = new C9128xz(this, interfaceC4174fU);
        }
        Object objO = c9128xz.R;
        XU xu = XU.O;
        int i3 = c9128xz.T;
        if (i3 == 0) {
            Gg3.i(objO);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            if (AbstractC8011tn2.o(lowerCase)) {
                lowerCase = "back";
            }
            C5930m21 c5930m21 = this.a;
            if (i <= 0) {
                c9128xz.T = 1;
                objO = c5930m21.s(lowerCase, c9128xz);
                if (objO == xu) {
                    return xu;
                }
                c8592vz = (C8592vz) objO;
            } else {
                c9128xz.T = 2;
                objO = c5930m21.o(i, c9128xz, lowerCase);
                if (objO == xu) {
                    return xu;
                }
                c8592vz = (C8592vz) objO;
            }
        } else if (i3 == 1) {
            Gg3.i(objO);
            c8592vz = (C8592vz) objO;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objO);
            c8592vz = (C8592vz) objO;
        }
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", c8592vz.a);
        jSONObjectJ.put("message", c8592vz.b);
        String str2 = c8592vz.c;
        if (str2 != null && !AbstractC8011tn2.o(str2)) {
            jSONObjectJ.put("_reason", str2);
        }
        return jSONObjectJ;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C9396yz c9396yz;
        C9664zz c9664zz;
        C8592vz c8592vz;
        Object objV;
        C8592vz c8592vz2;
        JSONObject jSONObjectJ;
        String str2;
        if (interfaceC4174fU instanceof C9396yz) {
            c9396yz = (C9396yz) interfaceC4174fU;
            int i = c9396yz.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c9396yz.U = i - Integer.MIN_VALUE;
            } else {
                c9396yz = new C9396yz(this, interfaceC4174fU);
            }
        } else {
            c9396yz = new C9396yz(this, interfaceC4174fU);
        }
        Object objV2 = c9396yz.S;
        XU xu = XU.O;
        int i2 = c9396yz.U;
        boolean z = true;
        if (i2 == 0) {
            Gg3.i(objV2);
            String lowerCase = str.toLowerCase(Locale.ROOT);
            if (AbstractC8011tn2.o(lowerCase)) {
                lowerCase = "back";
            }
            boolean zEquals = lowerCase.equals("both");
            C5930m21 c5930m21 = this.a;
            if (!zEquals) {
                c9396yz.U = 3;
                objV2 = c5930m21.v(lowerCase, c9396yz);
                if (objV2 == xu) {
                    return xu;
                }
                C8592vz c8592vz3 = (C8592vz) objV2;
                jSONObjectJ = AbstractC7896tN0.j("success", c8592vz3.a);
                jSONObjectJ.put("message", c8592vz3.b);
                str2 = c8592vz3.c;
                if (str2 != null) {
                    jSONObjectJ.put("_reason", str2);
                }
                return jSONObjectJ;
            }
            c9396yz.R = this;
            c9396yz.U = 1;
            objV2 = c5930m21.v("back", c9396yz);
            if (objV2 == xu) {
                return xu;
            }
            c9664zz = this;
            c8592vz = (C8592vz) objV2;
            C5930m21 c5930m22 = c9664zz.a;
            c9396yz.R = c8592vz;
            c9396yz.U = 2;
            objV = c5930m22.v("front", c9396yz);
            if (objV == xu) {
                return xu;
            }
            objV2 = objV;
            c8592vz2 = c8592vz;
        } else if (i2 == 1) {
            c9664zz = (C9664zz) c9396yz.R;
            Gg3.i(objV2);
            c8592vz = (C8592vz) objV2;
            C5930m21 c5930m23 = c9664zz.a;
            c9396yz.R = c8592vz;
            c9396yz.U = 2;
            objV = c5930m23.v("front", c9396yz);
            if (objV == xu) {
                return xu;
            }
            objV2 = objV;
            c8592vz2 = c8592vz;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objV2);
                C8592vz c8592vz4 = (C8592vz) objV2;
                jSONObjectJ = AbstractC7896tN0.j("success", c8592vz4.a);
                jSONObjectJ.put("message", c8592vz4.b);
                str2 = c8592vz4.c;
                if (str2 != null && !AbstractC8011tn2.o(str2)) {
                    jSONObjectJ.put("_reason", str2);
                }
                return jSONObjectJ;
            }
            c8592vz2 = (C8592vz) c9396yz.R;
            Gg3.i(objV2);
        }
        C8592vz c8592vz5 = (C8592vz) objV2;
        if (!c8592vz2.a && !c8592vz5.a) {
            z = false;
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(c8592vz2.b, "\n", c8592vz5.b, new StringBuilder()), z);
    }
}
