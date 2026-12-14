package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class UG implements InterfaceC3035bC2 {
    public static final C8770wd3 c = new C8770wd3(22);
    public static final Set d = B52.i("chess", "chess board", "chessboard", "chess game", "shatranj", "shatranj board", "chess with maya");
    public static final List e = AbstractC6820pM.i("chess_move", "chess_status");
    public final Context a;
    public final List b = AbstractC6820pM.i("chess_start", "chess_move", "chess_status", "chess_hint", "chess_undo", "chess_resign", "chess_set_level", "chess_analyze", "chess_lesson");

    public UG(Context context) {
        this.a = context;
    }

    public static String e(boolean z) {
        return (z ? "Chess board Boss ke saamne screen pe khula hai (isi app ke andar). " : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein, bina dekhe bhi bol ke khel sakte hain. ").concat("Chess ke liye koi doosri app KABHI mat kholna; board saamne lana ho to chess_status.");
    }

    public static ArrayList f() {
        UH0 uh0 = UH0.a;
        ArrayList arrayListC0 = AbstractC6552oM.c0(AbstractC0450Ei.A(new String[]{UH0.d(uh0, 30000L, 2), UH0.g(2, 30000L)}), UH0.b(3, 0L));
        if (arrayListC0.isEmpty()) {
            return null;
        }
        return arrayListC0;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x01b7 A[PHI: r1
  0x01b7: PHI (r1v72 java.lang.Object) = (r1v52 java.lang.Object), (r1v1 java.lang.Object) binds: [B:103:0x01b4, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:106:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x01d3 A[PHI: r1
  0x01d3: PHI (r1v75 java.lang.Object) = (r1v47 java.lang.Object), (r1v1 java.lang.Object) binds: [B:110:0x01d0, B:14:0x0037] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x01ef A[PHI: r1
  0x01ef: PHI (r1v76 java.lang.Object) = (r1v42 java.lang.Object), (r1v1 java.lang.Object) binds: [B:117:0x01ec, B:13:0x0032] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:120:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:125:0x0209 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:126:0x020a A[PHI: r1
  0x020a: PHI (r1v71 java.lang.Object) = (r1v37 java.lang.Object), (r1v1 java.lang.Object) binds: [B:124:0x0207, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x020b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0211  */
    /* JADX WARN: Code duplicated, block: B:131:0x021d  */
    /* JADX WARN: Code duplicated, block: B:133:0x022d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:134:0x022e A[PHI: r1
  0x022e: PHI (r1v74 java.lang.Object) = (r1v32 java.lang.Object), (r1v1 java.lang.Object) binds: [B:132:0x022b, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x0097  */
    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:39:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x0100  */
    /* JADX WARN: Code duplicated, block: B:58:0x0104  */
    /* JADX WARN: Code duplicated, block: B:60:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0120  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0127  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:74:0x013a  */
    /* JADX WARN: Code duplicated, block: B:76:0x014b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x014c A[PHI: r1
  0x014c: PHI (r1v77 java.lang.Object) = (r1v68 java.lang.Object), (r1v1 java.lang.Object) binds: [B:75:0x0149, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:78:0x014d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0166 A[PHI: r1
  0x0166: PHI (r1v69 java.lang.Object) = (r1v63 java.lang.Object), (r1v1 java.lang.Object) binds: [B:82:0x0163, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0167  */
    /* JADX WARN: Code duplicated, block: B:88:0x0170  */
    /* JADX WARN: Code duplicated, block: B:90:0x017f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0180 A[PHI: r1
  0x0180: PHI (r1v73 java.lang.Object) = (r1v60 java.lang.Object), (r1v1 java.lang.Object) binds: [B:89:0x017d, B:16:0x0041] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x0181  */
    /* JADX WARN: Code duplicated, block: B:95:0x018b  */
    /* JADX WARN: Code duplicated, block: B:97:0x019b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x019c A[PHI: r1
  0x019c: PHI (r1v70 java.lang.Object) = (r1v57 java.lang.Object), (r1v1 java.lang.Object) binds: [B:96:0x0199, B:19:0x0050] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        KG kg;
        String str2;
        JSONObject jSONObject2;
        UG ug;
        C3315cG c3315cG;
        String str3;
        String strC;
        int iHashCode;
        JSONObject jSONObjectR;
        JSONObject jSONObject3;
        C8201uW1 c8201uW1;
        if (interfaceC4174fU instanceof KG) {
            kg = (KG) interfaceC4174fU;
            int i = kg.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                kg.W = i - Integer.MIN_VALUE;
            } else {
                kg = new KG(this, interfaceC4174fU);
            }
        } else {
            kg = new KG(this, interfaceC4174fU);
        }
        Object objJ = kg.U;
        XU xu = XU.O;
        switch (kg.W) {
            case 0:
                Gg3.i(objJ);
                C9203yF c9203yF = C9203yF.a;
                kg.R = this;
                str2 = str;
                kg.S = str2;
                jSONObject2 = jSONObject;
                kg.T = jSONObject2;
                kg.W = 1;
                if (c9203yF.f(this.a, kg) == xu) {
                    return xu;
                }
                ug = this;
                XF xf = XF.a;
                if (XF.c()) {
                    c3315cG = (C3315cG) XF.j.getValue();
                    if (c3315cG != null || (c8201uW1 = c3315cG.f) == null) {
                        str3 = null;
                    } else {
                        str3 = c8201uW1.b;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    strC = AbstractC5040ih3.c(str3);
                    iHashCode = str2.hashCode();
                    if (iHashCode != -2043162481) {
                        if (iHashCode != 1025903299) {
                            if (iHashCode != 1736560227 && str2.equals("chess_start")) {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ", strC, " ke saath chess game chal rahi hai. Nayi game ke liye pehle ye khatam ho (ya Boss screen se resign karein). Is game ki chaal chess_move se."), false);
                                if (!AbstractC8011tn2.o("nothing_to_do")) {
                                    jSONObjectR.put("_reason", "nothing_to_do");
                                }
                            } else {
                                jSONObjectR = null;
                            }
                        } else if (str2.equals("chess_undo")) {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Dost ke saath game me chaal wapas nahi hoti: jo chal di so chal di.", false);
                            if (!AbstractC8011tn2.o("nothing_to_do")) {
                                jSONObjectR.put("_reason", "nothing_to_do");
                            }
                        } else {
                            jSONObjectR = null;
                        }
                    } else if (str2.equals("chess_resign")) {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strC.concat(" ke saath game chal rahi hai: resign Boss khud screen ke Resign button se karein (wahan poochha jayega). Awaaz se resign nahi hota."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                    } else {
                        jSONObjectR = null;
                    }
                    jSONObject3 = jSONObjectR;
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 != null) {
                    return jSONObject3;
                }
                switch (str2.hashCode()) {
                    case -2043162481:
                        if (str2.equals("chess_resign")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 7;
                            objJ = ug.j(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case -2001205743:
                        if (str2.equals("chess_status")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 4;
                            objJ = ug.m(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case -875042035:
                        if (str2.equals("chess_analyze")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 9;
                            objJ = ug.d(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case -778728728:
                        if (str2.equals("chess_set_level")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 8;
                            objJ = ug.k(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1025511526:
                        if (str2.equals("chess_hint")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 5;
                            objJ = ug.g(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1025666480:
                        if (str2.equals("chess_move")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 3;
                            objJ = ug.i(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1025903299:
                        if (str2.equals("chess_undo")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 6;
                            objJ = ug.o(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1736560227:
                        if (str2.equals("chess_start")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 2;
                            objJ = ug.l(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 2080039767:
                        if (str2.equals("chess_lesson")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 10;
                            objJ = ug.h(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                }
            case 1:
                JSONObject jSONObject4 = kg.T;
                String str4 = kg.S;
                ug = kg.R;
                Gg3.i(objJ);
                jSONObject2 = jSONObject4;
                str2 = str4;
                XF xf2 = XF.a;
                if (XF.c()) {
                    jSONObject3 = null;
                } else {
                    c3315cG = (C3315cG) XF.j.getValue();
                    if (c3315cG != null) {
                        str3 = null;
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    strC = AbstractC5040ih3.c(str3);
                    iHashCode = str2.hashCode();
                    if (iHashCode != -2043162481) {
                        if (iHashCode != 1025903299) {
                            if (iHashCode != 1736560227) {
                                jSONObjectR = null;
                            } else {
                                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ", strC, " ke saath chess game chal rahi hai. Nayi game ke liye pehle ye khatam ho (ya Boss screen se resign karein). Is game ki chaal chess_move se."), false);
                                if (!AbstractC8011tn2.o("nothing_to_do")) {
                                    jSONObjectR.put("_reason", "nothing_to_do");
                                }
                            }
                        } else if (str2.equals("chess_undo")) {
                            jSONObjectR = null;
                        } else {
                            jSONObjectR = AbstractC0094Ax.r("success", "message", "Dost ke saath game me chaal wapas nahi hoti: jo chal di so chal di.", false);
                            if (!AbstractC8011tn2.o("nothing_to_do")) {
                                jSONObjectR.put("_reason", "nothing_to_do");
                            }
                        }
                    } else if (str2.equals("chess_resign")) {
                        jSONObjectR = null;
                    } else {
                        jSONObjectR = AbstractC0094Ax.r("success", "message", strC.concat(" ke saath game chal rahi hai: resign Boss khud screen ke Resign button se karein (wahan poochha jayega). Awaaz se resign nahi hota."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                    }
                    jSONObject3 = jSONObjectR;
                }
                if (jSONObject3 != null) {
                    return jSONObject3;
                }
                switch (str2.hashCode()) {
                    case -2043162481:
                        if (str2.equals("chess_resign")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 7;
                            objJ = ug.j(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case -2001205743:
                        if (str2.equals("chess_status")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 4;
                            objJ = ug.m(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case -875042035:
                        if (str2.equals("chess_analyze")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 9;
                            objJ = ug.d(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case -778728728:
                        if (str2.equals("chess_set_level")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 8;
                            objJ = ug.k(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1025511526:
                        if (str2.equals("chess_hint")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 5;
                            objJ = ug.g(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1025666480:
                        if (str2.equals("chess_move")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 3;
                            objJ = ug.i(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1025903299:
                        if (str2.equals("chess_undo")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 6;
                            objJ = ug.o(kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 1736560227:
                        if (str2.equals("chess_start")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 2;
                            objJ = ug.l(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    case 2080039767:
                        if (str2.equals("chess_lesson")) {
                            kg.R = null;
                            kg.S = null;
                            kg.T = null;
                            kg.W = 10;
                            objJ = ug.h(jSONObject2, kg);
                            if (objJ == xu) {
                                return xu;
                            }
                            return objJ;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str2), false);
                }
            case 2:
                Gg3.i(objJ);
                return objJ;
            case 3:
                Gg3.i(objJ);
                return objJ;
            case 4:
                Gg3.i(objJ);
                return objJ;
            case 5:
                Gg3.i(objJ);
                return objJ;
            case 6:
                Gg3.i(objJ);
                return objJ;
            case 7:
                Gg3.i(objJ);
                return objJ;
            case 8:
                Gg3.i(objJ);
                return objJ;
            case 9:
                Gg3.i(objJ);
                return objJ;
            case 10:
                Gg3.i(objJ);
                return objJ;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        List list = this.b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C7854tC2.a((String) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        JG jg;
        UG ug;
        String str;
        int i = 1;
        if (interfaceC4174fU instanceof JG) {
            jg = (JG) interfaceC4174fU;
            int i2 = jg.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jg.U = i2 - Integer.MIN_VALUE;
            } else {
                jg = new JG(this, interfaceC4174fU);
            }
        } else {
            jg = new JG(this, interfaceC4174fU);
        }
        Object objC = jg.S;
        Object obj = XU.O;
        int i3 = jg.U;
        if (i3 == 0) {
            Gg3.i(objC);
            C9203yF c9203yF = C9203yF.a;
            jg.R = this;
            jg.U = 1;
            objC = c9203yF.c(jg);
            if (objC == obj) {
                return obj;
            }
            ug = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ug = jg.R;
            Gg3.i(objC);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objC;
        if (c5911ly1 == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Analyse karne ko koi game nahi hai.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        C4625h9 c4625h9 = (C4625h9) c5911ly1.O;
        int iIntValue = ((Number) c5911ly1.P).intValue();
        int[] iArr = c4625h9.d[iIntValue];
        StringBuilder sb = new StringBuilder("ANALYSIS (engine ki, sach): ");
        C7592sE0 c7592sE0 = EnumC4245fj1.O;
        AbstractC9355yo2.n("Boss ki chaalein — best/achhi ", iArr[0] + iArr[1], ", ", sb);
        int i4 = 2;
        int i5 = iArr[2];
        int i6 = iArr[3];
        int i7 = iArr[4];
        StringBuilder sbK = AbstractC1329Mu.k(i5, i6, "kamzor ", ", galti ", ", blunder ");
        sbK.append(i7);
        sbK.append(". ");
        sb.append(sbK.toString());
        AbstractC9355yo2.n("Average nuksaan ", c4625h9.c[iIntValue], " centipawn. ", sb);
        List list = c4625h9.b;
        if (list.isEmpty()) {
            sb.append("Koi bada turning point nahi. ");
        } else {
            sb.append("Turning points: ");
            int i8 = 0;
            for (Object obj2 : list) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                C4781hj1 c4781hj1 = (C4781hj1) obj2;
                String str2 = c4781hj1.b == iIntValue ? "Boss" : "tum";
                int i10 = (c4781hj1.a / i4) + i;
                ug.getClass();
                int iOrdinal = c4781hj1.d.ordinal();
                if (iOrdinal == 0) {
                    str = "best";
                } else if (iOrdinal == i) {
                    str = "achhi";
                } else if (iOrdinal == 2) {
                    str = "kamzor";
                } else if (iOrdinal == 3) {
                    str = "galti";
                } else {
                    if (iOrdinal != 4) {
                        throw new C6288nN();
                    }
                    str = "blunder";
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append(i9);
                sb2.append(") chaal ");
                sb2.append(i10);
                sb2.append(", ");
                sb2.append(str2);
                sb2.append(" ne ");
                AbstractC0707Gu0.p(sb2, c4781hj1.c, " chala (", str, "), behtar tha ");
                sb2.append(c4781hj1.f);
                sb2.append(". ");
                sb.append(sb2.toString());
                i8 = i9;
                i = 1;
                i4 = 2;
            }
        }
        if (!c4625h9.e) {
            sb.append("(Analysis beech me ruk gayi.) ");
        }
        sb.append("Screen pe poori list hai. Teen points simple bhasha me samjhao.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x009c  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        LG lg;
        int iIntValue;
        String str;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof LG) {
            lg = (LG) interfaceC4174fU;
            int i = lg.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                lg.T = i - Integer.MIN_VALUE;
            } else {
                lg = new LG(this, interfaceC4174fU);
            }
        } else {
            lg = new LG(this, interfaceC4174fU);
        }
        Object objF = lg.R;
        XU xu = XU.O;
        int i2 = lg.T;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objF);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objF);
            }
            C5911ly1 c5911ly1 = (C5911ly1) objF;
            iIntValue = ((Number) c5911ly1.O).intValue();
            AI ai = (AI) c5911ly1.P;
            if (iIntValue == 0 && ai != null) {
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("HINT (engine ki sabse achhi chaal, CHALI NAHI gayi): ", AbstractC5843lh3.g(ai), ". Board pe teer se dikha di. Boss ko seedha jawab mat do agar wo seekh rahe hain: pehle ishaara do (kaunsa mohra, kis cheez pe nazar), phir chaahen to chaal."), true);
            }
            if (((PE) C9203yF.e.O.getValue()).b) {
                str = "Abhi Boss ki baari nahi, hint nahi.";
            } else {
                str = "Koi game nahi chal rahi.";
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", str, false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        Gg3.i(objF);
        C8289uq0 c8289uq0 = C8289uq0.l0;
        lg.T = 1;
        XF xf = XF.a;
        if (XF.c()) {
            objF = c8289uq0.F(lg);
            if (objF != xu) {
                objF = (JSONObject) objF;
            }
        } else {
            objF = null;
        }
        if (objF == xu) {
            return xu;
        }
        JSONObject jSONObject = (JSONObject) objF;
        if (jSONObject != null) {
            return jSONObject;
        }
        C9203yF c9203yF = C9203yF.a;
        lg.T = 2;
        objF = c9203yF.h(lg);
        if (objF == xu) {
            return xu;
        }
        C5911ly1 c5911ly2 = (C5911ly1) objF;
        iIntValue = ((Number) c5911ly2.O).intValue();
        AI ai2 = (AI) c5911ly2.P;
        if (iIntValue == 0) {
        }
        if (((PE) C9203yF.e.O.getValue()).b) {
            str = "Koi game nahi chal rahi.";
        } else {
            str = "Abhi Boss ki baari nahi, hint nahi.";
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", str, false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR.put("_reason", "nothing_to_do");
        }
        return jSONObjectR;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:107:0x0208  */
    /* JADX WARN: Code duplicated, block: B:123:0x024d  */
    /* JADX WARN: Code duplicated, block: B:126:0x025d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0261  */
    /* JADX WARN: Code duplicated, block: B:130:0x0277  */
    /* JADX WARN: Code duplicated, block: B:131:0x027a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0285  */
    /* JADX WARN: Code duplicated, block: B:136:0x028e  */
    /* JADX WARN: Code duplicated, block: B:138:0x0291  */
    /* JADX WARN: Code duplicated, block: B:140:0x0295  */
    /* JADX WARN: Code duplicated, block: B:141:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:147:0x02af  */
    /* JADX WARN: Code duplicated, block: B:149:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:156:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:164:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:166:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:174:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x016d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0184 A[PHI: r2
  0x0184: PHI (r2v44 java.lang.Object) = (r2v42 java.lang.Object), (r2v1 java.lang.Object) binds: [B:80:0x0181, B:14:0x0046] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f7, code lost:
    
        if (r2.equals("answer") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        if (r2.equals("start") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b2, code lost:
    
        if (r2.equals("close") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c9, code lost:
    
        if (r2.equals("stop") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00cd, code lost:
    
        r1 = defpackage.C9203yF.a;
        r3.U = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d6, code lost:
    
        if (r1.e(r3) != r4) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e8, code lost:
    
        if (r2.equals("show") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f2, code lost:
    
        if (r2.equals("open") == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
    
        r1 = defpackage.C9203yF.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f8, code lost:
    
        if (r6 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fa, code lost:
    
        r2 = defpackage.MI.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0100, code lost:
    
        if (defpackage.MI.f(r6) == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0103, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0104, code lost:
    
        r3.R = r22;
        r3.U = 1;
        r1 = defpackage.C9203yF.t(r1, r6, null, r3, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x010f, code lost:
    
        if (r1 != r4) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0111, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0112, code lost:
    
        r2 = r1;
        r1 = r22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(org.json.JSONObject r23, defpackage.InterfaceC4174fU r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.UG.h(org.json.JSONObject, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:96:0x01ea  */
    public final Object i(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        NG ng;
        String string;
        UG ug;
        UG ug2;
        OE oe;
        int i;
        int i2;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        AbstractC7731sk2 abstractC7731sk2;
        JSONObject jSONObjectR4;
        UG ug3;
        int i3;
        String str;
        C7854tC2 c7854tC2;
        if (interfaceC4174fU instanceof NG) {
            ng = (NG) interfaceC4174fU;
            int i4 = ng.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ng.X = i4 - Integer.MIN_VALUE;
            } else {
                ng = new NG(this, interfaceC4174fU);
            }
        } else {
            ng = new NG(this, interfaceC4174fU);
        }
        Object objI = ng.V;
        XU xu = XU.O;
        int i5 = ng.X;
        if (i5 != 0) {
            if (i5 == 1) {
                string = ng.S;
                ug = (UG) ng.R;
                Gg3.i(objI);
            } else if (i5 == 2) {
                ug2 = (UG) ng.R;
                Gg3.i(objI);
                oe = (OE) objI;
                i = oe.a;
                if (i == 0) {
                    i2 = -1;
                } else {
                    i2 = IG.a[AbstractC0094Ax.C(i)];
                }
                if (i2 != 1) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi game nahi chal rahi. chess_start se shuru karo.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR;
                }
                if (i2 != 2) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Game khatam ho chuki hai. Nayi game ke liye chess_start. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR2.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR2;
                }
                if (i2 != 3) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Abhi Boss ki baari nahi hai (engine soch raha hai ya chal chuka). chess_status dekho.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR3.put("_reason", "needs_input");
                    }
                    return jSONObjectR3;
                }
                if (i2 != 4 || i2 == 5) {
                    abstractC7731sk2 = oe.b;
                    if (abstractC7731sk2 == null) {
                        abstractC7731sk2 = C7196qk2.a;
                    }
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC5843lh3.j(abstractC7731sk2), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR4.put("_reason", "needs_input");
                    }
                    return jSONObjectR4;
                }
                C7854tC2 c7854tC3 = C7854tC2.a;
                ug2.getClass();
                StringBuilder sb = new StringBuilder();
                AI ai = oe.d;
                if (ai != null) {
                    AbstractC2951au1.i("Boss ki chaal chal di: ", AbstractC5843lh3.g(ai), ". ", sb);
                }
                LE le = oe.l;
                if (le != null) {
                    sb.append(AbstractC5843lh3.d(le));
                    sb.append(' ');
                }
                AI ai2 = oe.f;
                if (ai2 != null) {
                    AbstractC2951au1.i("Tumhari jawabi chaal (engine ne chuni, board pe chal di gayi hai): ", AbstractC5843lh3.g(ai2), ". ", sb);
                }
                sb.append(AbstractC5843lh3.k(oe.i, oe.g, oe.h, oe.k, oe.j));
                sb.append(' ');
                ME me = oe.m;
                if (me != null) {
                    sb.append(AbstractC5843lh3.i(me.d, me.e));
                    sb.append(" Analysis chahiye to chess_analyze. ");
                }
                if (me == null && le == null) {
                    sb.append("JAWAB BAHUT CHHOTA rakho: bas apni chaal, ek chhoti line, 8-10 shabd (jaise 'maine ghoda f6 pe rakha'). Boss ki chaal mat dohrao, salah, taareef, taana ya sawaal mat jodo: wo agli chaal bolne ka intezaar kar rahe hain. Sirf check, checkmate ya mohra kaatne pe ek baat aur bol sakti ho. Ye niyam sirf chaal ke jawab ka hai: Boss kuch poochhen, samjhane ko kahen ya baat karna chahen to khul ke poora jawab do. ");
                }
                sb.append("Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
                String string2 = sb.toString();
                ng.R = c7854tC3;
                ng.S = string2;
                ng.T = ug2;
                ng.U = 1;
                ng.X = 3;
                Object objY = c.Y(ug2.a, 1, ng);
                if (objY == xu) {
                    return xu;
                }
                ug3 = ug2;
                i3 = 1;
                str = string2;
                objI = objY;
                c7854tC2 = c7854tC3;
            } else {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = ng.U;
                ug3 = ng.T;
                str = ng.S;
                c7854tC2 = (C7854tC2) ng.R;
                Gg3.i(objI);
            }
            boolean z = i3 != 0;
            boolean zBooleanValue = ((Boolean) objI).booleanValue();
            ug3.getClass();
            return C7854tC2.c(c7854tC2, z, str + " " + e(zBooleanValue));
        }
        Gg3.i(objI);
        String strOptString = jSONObject.optString("move");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = jSONObject.optString("text");
        }
        string = AbstractC5868ln2.s0(strOptString).toString();
        if (string.length() == 0) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Boss ki chaal ka text chahiye (jo unhone bola).", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR5.put("_reason", "needs_input");
            }
            return jSONObjectR5;
        }
        C8289uq0 c8289uq0 = C8289uq0.l0;
        ng.R = this;
        ng.S = string;
        ng.X = 1;
        objI = c8289uq0.i(ng, this.a, string);
        if (objI == xu) {
            return xu;
        }
        ug = this;
        JSONObject jSONObject2 = (JSONObject) objI;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        ug.getClass();
        C7051qC2 c7051qC2 = C7051qC2.a;
        C7051qC2.a(e);
        C9203yF c9203yF = C9203yF.a;
        ng.R = ug;
        ng.S = null;
        ng.X = 2;
        objI = c9203yF.H(string, ng);
        if (objI == xu) {
            return xu;
        }
        ug2 = ug;
        oe = (OE) objI;
        i = oe.a;
        if (i == 0) {
            i2 = -1;
        } else {
            i2 = IG.a[AbstractC0094Ax.C(i)];
        }
        if (i2 != 1) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Abhi koi game nahi chal rahi. chess_start se shuru karo.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        if (i2 != 2) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Game khatam ho chuki hai. Nayi game ke liye chess_start. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        if (i2 != 3) {
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Abhi Boss ki baari nahi hai (engine soch raha hai ya chal chuka). chess_status dekho.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        if (i2 != 4) {
        }
        abstractC7731sk2 = oe.b;
        if (abstractC7731sk2 == null) {
            abstractC7731sk2 = C7196qk2.a;
        }
        jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC5843lh3.j(abstractC7731sk2), false);
        if (!AbstractC8011tn2.o("needs_input")) {
            jSONObjectR4.put("_reason", "needs_input");
        }
        return jSONObjectR4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        OG og;
        if (interfaceC4174fU instanceof OG) {
            og = (OG) interfaceC4174fU;
            int i = og.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                og.T = i - Integer.MIN_VALUE;
            } else {
                og = new OG(this, interfaceC4174fU);
            }
        } else {
            og = new OG(this, interfaceC4174fU);
        }
        Object objA = og.R;
        XU xu = XU.O;
        int i2 = og.T;
        if (i2 == 0) {
            Gg3.i(objA);
            C9203yF c9203yF = C9203yF.a;
            og.T = 1;
            objA = c9203yF.A(og);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        OE oe = (OE) objA;
        int i3 = oe.a;
        int i4 = i3 == 0 ? -1 : IG.a[AbstractC0094Ax.C(i3)];
        if (i4 == 1) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Koi game nahi chal rahi.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "nothing_to_do");
            return jSONObjectR;
        }
        if (i4 == 2) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Game pehle hi khatam ho chuki.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "nothing_to_do");
            return jSONObjectR2;
        }
        String str = "";
        ME me = oe.m;
        if (me != null) {
            int i5 = me.e;
            int i6 = me.d;
            int i7 = i5 - i6;
            String str2 = i7 >= 0 ? "+" : "";
            StringBuilder sbK = AbstractC1329Mu.k(i6, i5, "Boss ki rating ", " se ", " (");
            sbK.append(str2);
            sbK.append(i7);
            sbK.append(").");
            String string = sbK.toString();
            if (string != null) {
                str = string;
            }
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Boss ne resign kiya, tum jeet gayi. ", str, " Pyaar se lo, aur poochho analysis chahiye ya nayi game."), true);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        PG pg;
        Boolean bool;
        Integer num;
        Boolean bool2;
        Integer num2;
        boolean z;
        C5850lj0 c5850lj0;
        if (interfaceC4174fU instanceof PG) {
            pg = (PG) interfaceC4174fU;
            int i = pg.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                pg.W = i - Integer.MIN_VALUE;
            } else {
                pg = new PG(this, interfaceC4174fU);
            }
        } else {
            pg = new PG(this, interfaceC4174fU);
        }
        Object obj = pg.U;
        XU xu = XU.O;
        int i2 = pg.W;
        if (i2 == 0) {
            Gg3.i(obj);
            String lowerCase = AbstractC5868ln2.s0(jSONObject.optString("mode", jSONObject.optString("rating_mode"))).toString().toLowerCase(Locale.ROOT);
            if (lowerCase.equals("auto")) {
                bool = Boolean.TRUE;
            } else {
                bool = lowerCase.equals("manual") ? Boolean.FALSE : null;
            }
            if (jSONObject.has("rating")) {
                Double d2 = new Double(jSONObject.optDouble("rating"));
                if (!(!Double.isNaN(d2.doubleValue()))) {
                    d2 = null;
                }
                if (d2 != null) {
                    num = new Integer((int) d2.doubleValue());
                } else {
                    num = null;
                }
            } else {
                num = null;
            }
            Boolean boolValueOf = jSONObject.has("coach") ? Boolean.valueOf(jSONObject.optBoolean("coach")) : null;
            boolean z2 = false;
            if (bool == null && num == null && boolValueOf == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya badalna hai: mode (auto/manual), rating (200-2000) ya coach (on/off)?", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            List list = AbstractC6553oM0.a;
            C6285nM0 c6285nM0A = AbstractC6553oM0.a(f());
            if (!c6285nM0A.b) {
                bool = null;
            }
            Integer num3 = c6285nM0A.a ? num : null;
            if (bool == null && num3 == null && boolValueOf == null) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Boss ne rating ka number nahi bola, isliye kuch nahi badla. Unse poochho kitni rating chahiye (200 se 2000), khud mat chuno.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            PX1 px1 = C9203yF.i.b;
            if (px1 != null && (c5850lj0 = C9203yF.j) != null) {
                ArrayList arrayList = c5850lj0.c;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((VI1) it.next()).e == px1.c) {
                            z2 = true;
                            break;
                        }
                    }
                }
            }
            C9203yF c9203yF = C9203yF.a;
            pg.R = bool;
            pg.S = num3;
            pg.T = z2;
            pg.W = 1;
            Object objC = c9203yF.C(bool, num3, boolValueOf, pg);
            if (objC == xu) {
                return xu;
            }
            bool2 = bool;
            num2 = num3;
            obj = objC;
            z = z2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = pg.T;
            num2 = pg.S;
            bool2 = pg.R;
            Gg3.i(obj);
        }
        C9471zF c9471zF = (C9471zF) obj;
        boolean z3 = c9471zF.c;
        List list2 = O60.k;
        int i3 = c9471zF.a;
        String strG = c9471zF.c ? AbstractC1329Mu.g("AUTO (Boss ki rating ", i3, " pe)") : AbstractC6494o8.j("MANUAL ", F63.d(z3 ? i3 : c9471zF.d));
        String str = c9471zF.e ? "ON" : "OFF";
        String str2 = (!z || (bool2 == null && num2 == null)) ? "Abhi se laagu." : "Rating wala badlaav agli game se lagega (is game me Boss chal chuke hain).";
        StringBuilder sbN = AbstractC0094Ax.n("Set: ", strG, ", coach ", str, ". ");
        sbN.append(str2);
        return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0207  */
    /* JADX WARN: Code duplicated, block: B:103:0x020a  */
    /* JADX WARN: Code duplicated, block: B:107:0x023b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0259 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:111:0x025a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0286 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x0287  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:65:0x0170  */
    /* JADX WARN: Code duplicated, block: B:68:0x0180  */
    /* JADX WARN: Code duplicated, block: B:69:0x0182  */
    /* JADX WARN: Code duplicated, block: B:72:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:99:0x01fd  */
    public final Object l(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        QG qg;
        Integer num;
        Boolean bool;
        String str;
        Integer num2;
        Boolean boolValueOf;
        C6285nM0 c6285nM0A;
        Boolean bool2;
        PE pe;
        String str2;
        String str3;
        String str4;
        int i;
        Object objQ;
        UG ug;
        UG ug2;
        PE pe2;
        int i2;
        String str5;
        String str6;
        OE oe;
        PE pe3;
        Object objY;
        OE oe2;
        PE pe4;
        if (interfaceC4174fU instanceof QG) {
            qg = (QG) interfaceC4174fU;
            int i3 = qg.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qg.X = i3 - Integer.MIN_VALUE;
            } else {
                qg = new QG(this, interfaceC4174fU);
            }
        } else {
            qg = new QG(this, interfaceC4174fU);
        }
        Object objY2 = qg.V;
        XU xu = XU.O;
        int i4 = qg.X;
        C8770wd3 c8770wd3 = c;
        String str7 = "message";
        String str8 = "success";
        String str9 = "). ";
        String str10 = " rating pe khel rahi ho (";
        if (i4 == 0) {
            Gg3.i(objY2);
            String string = AbstractC5868ln2.s0(jSONObject.optString("colour", jSONObject.optString("color"))).toString();
            Locale locale = Locale.ROOT;
            switch (string.toLowerCase(locale)) {
                case "b":
                    num = new Integer(1);
                    break;
                case "w":
                    num = new Integer(0);
                    break;
                case "kala":
                case "black":
                case "kaala":
                    num = new Integer(1);
                    break;
                case "safed":
                case "white":
                    num = new Integer(0);
                    break;
                default:
                    num = null;
                    break;
            }
            String lowerCase = AbstractC5868ln2.s0(jSONObject.optString("rating_mode")).toString().toLowerCase(locale);
            if (lowerCase.equals("auto")) {
                bool = Boolean.TRUE;
            } else {
                bool = lowerCase.equals("manual") ? Boolean.FALSE : null;
            }
            if (jSONObject.has("rating")) {
                str = " hain, tum ";
                Double d2 = new Double(jSONObject.optDouble("rating"));
                if (!(!Double.isNaN(d2.doubleValue()))) {
                    d2 = null;
                }
                if (d2 != null) {
                    num2 = new Integer((int) d2.doubleValue());
                }
                if (jSONObject.has("coach")) {
                    boolValueOf = Boolean.valueOf(jSONObject.optBoolean("coach"));
                } else {
                    boolValueOf = null;
                }
                List list = AbstractC6553oM0.a;
                c6285nM0A = AbstractC6553oM0.a(f());
                if (c6285nM0A.b) {
                    bool2 = bool;
                } else {
                    bool2 = null;
                }
                Integer num3 = c6285nM0A.a ? num2 : null;
                int i5 = (!(num2 == null && num3 == null) && (bool == null || bool2 != null)) ? 0 : 1;
                C9203yF c9203yF = C9203yF.a;
                pe = (PE) C9203yF.e.O.getValue();
                str2 = "kaala";
                if (pe.b || AbstractC1258Mc0.b(pe.h)) {
                    str3 = "safed";
                } else {
                    str3 = "safed";
                    if (pe.g.size() <= 2 && num3 == null && bool2 == null && num == null && C9203yF.B != 0 && System.currentTimeMillis() - C9203yF.B <= 90000) {
                        C7051qC2 c7051qC2 = C7051qC2.a;
                        C7051qC2.a(e);
                        qg.R = this;
                        qg.S = pe;
                        qg.X = 1;
                        objY2 = c8770wd3.Y(this.a, 1, qg);
                        if (objY2 == xu) {
                            return xu;
                        }
                        ug2 = this;
                        pe2 = pe;
                        boolean zBooleanValue = ((Boolean) objY2).booleanValue();
                        i2 = pe2.e;
                        if (i2 == 0) {
                            str5 = str3;
                        } else {
                            str5 = str2;
                        }
                        int i6 = pe2.f;
                        if (pe2.p.c) {
                            str6 = "AUTO";
                        } else {
                            str6 = "MANUAL, Boss ne khud set ki";
                        }
                        String strK = AbstractC5843lh3.k(pe2.j, pe2.h, pe2.i, i2, pe2.d);
                        ug2.getClass();
                        String strE = e(zBooleanValue);
                        StringBuilder sbL = AbstractC1329Mu.l("Boss ne abhi khud board se nayi game lagayi hai, wahi chal rahi hai; doosri mat lagao. Boss ", i6, str5, str, " rating pe khel rahi ho (");
                        AbstractC0707Gu0.p(sbL, str6, "). ", strK, " ");
                        return AbstractC0094Ax.r("success", "message", NK.h(sbL, strE, "Boss jo chaal bole wahi chess_move me bhejo. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
                    }
                }
                String str11 = str;
                qg.R = this;
                qg.U = i5;
                qg.X = 2;
                Integer num4 = num;
                str4 = str11;
                i = i5;
                objQ = c9203yF.q(num4, bool2, num3, boolValueOf, false, qg);
                if (objQ == xu) {
                    return xu;
                }
                ug = this;
                oe = (OE) objQ;
                ug.getClass();
                C7051qC2 c7051qC3 = C7051qC2.a;
                C7051qC2.a(e);
                pe3 = (PE) C9203yF.e.O.getValue();
                qg.R = ug;
                qg.S = oe;
                qg.T = pe3;
                qg.U = i;
                qg.X = 3;
                objY = c8770wd3.Y(ug.a, 1, qg);
                if (objY == xu) {
                    return xu;
                }
                oe2 = oe;
                pe4 = pe3;
            } else {
                str = " hain, tum ";
            }
            num2 = null;
            if (jSONObject.has("coach")) {
                boolValueOf = Boolean.valueOf(jSONObject.optBoolean("coach"));
            } else {
                boolValueOf = null;
            }
            List list2 = AbstractC6553oM0.a;
            c6285nM0A = AbstractC6553oM0.a(f());
            if (c6285nM0A.b) {
                bool2 = bool;
            } else {
                bool2 = null;
            }
            if (c6285nM0A.a) {
            }
            if (num2 == null) {
            }
            C9203yF c9203yF2 = C9203yF.a;
            pe = (PE) C9203yF.e.O.getValue();
            str2 = "kaala";
            if (pe.b) {
                str3 = "safed";
            } else {
                str3 = "safed";
            }
            String str12 = str;
            qg.R = this;
            qg.U = i5;
            qg.X = 2;
            Integer num5 = num;
            str4 = str12;
            i = i5;
            objQ = c9203yF2.q(num5, bool2, num3, boolValueOf, false, qg);
            if (objQ == xu) {
                return xu;
            }
            ug = this;
            oe = (OE) objQ;
            ug.getClass();
            C7051qC2 c7051qC4 = C7051qC2.a;
            C7051qC2.a(e);
            pe3 = (PE) C9203yF.e.O.getValue();
            qg.R = ug;
            qg.S = oe;
            qg.T = pe3;
            qg.U = i;
            qg.X = 3;
            objY = c8770wd3.Y(ug.a, 1, qg);
            if (objY == xu) {
                return xu;
            }
            oe2 = oe;
            pe4 = pe3;
        } else {
            if (i4 == 1) {
                pe2 = (PE) qg.S;
                ug2 = qg.R;
                Gg3.i(objY2);
                str = " hain, tum ";
                str2 = "kaala";
                str3 = "safed";
                boolean zBooleanValue2 = ((Boolean) objY2).booleanValue();
                i2 = pe2.e;
                if (i2 == 0) {
                    str5 = str3;
                } else {
                    str5 = str2;
                }
                int i7 = pe2.f;
                if (pe2.p.c) {
                    str6 = "AUTO";
                } else {
                    str6 = "MANUAL, Boss ne khud set ki";
                }
                String strK2 = AbstractC5843lh3.k(pe2.j, pe2.h, pe2.i, i2, pe2.d);
                ug2.getClass();
                String strE2 = e(zBooleanValue2);
                StringBuilder sbL2 = AbstractC1329Mu.l("Boss ne abhi khud board se nayi game lagayi hai, wahi chal rahi hai; doosri mat lagao. Boss ", i7, str5, str, " rating pe khel rahi ho (");
                AbstractC0707Gu0.p(sbL2, str6, "). ", strK2, " ");
                return AbstractC0094Ax.r("success", "message", NK.h(sbL2, strE2, "Boss jo chaal bole wahi chess_move me bhejo. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
            }
            if (i4 == 2) {
                int i8 = qg.U;
                ug = qg.R;
                Gg3.i(objY2);
                str2 = "kaala";
                str3 = "safed";
                i = i8;
                objQ = objY2;
                str4 = " hain, tum ";
                oe = (OE) objQ;
                ug.getClass();
                C7051qC2 c7051qC5 = C7051qC2.a;
                C7051qC2.a(e);
                pe3 = (PE) C9203yF.e.O.getValue();
                qg.R = ug;
                qg.S = oe;
                qg.T = pe3;
                qg.U = i;
                qg.X = 3;
                objY = c8770wd3.Y(ug.a, 1, qg);
                if (objY == xu) {
                    return xu;
                }
                oe2 = oe;
                pe4 = pe3;
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i9 = qg.U;
                pe4 = qg.T;
                OE oe3 = (OE) qg.S;
                UG ug3 = qg.R;
                Gg3.i(objY2);
                str10 = " rating pe khel rahi ho (";
                str9 = "). ";
                str2 = "kaala";
                str3 = "safed";
                i = i9;
                str8 = "success";
                str7 = "message";
                objY = objY2;
                str4 = " hain, tum ";
                oe2 = oe3;
                ug = ug3;
            }
        }
        boolean zBooleanValue3 = ((Boolean) objY).booleanValue();
        StringBuilder sb = new StringBuilder();
        int i10 = oe2.k;
        sb.append(AbstractC6079mb1.f("Nayi game shuru. Boss ", i10 == 0 ? str3 : str2, str4, (i10 ^ 1) == 0 ? str3 : str2, ". "));
        int i11 = pe4.f;
        C9471zF c9471zF = pe4.p;
        sb.append(AbstractC0094Ax.h("Tum ", i11, str10, c9471zF.c ? AbstractC6494o8.j("AUTO: Boss ki rating ", c9471zF.a) : "MANUAL", str9));
        if (i != 0) {
            sb.append("Rating wahi rahi jo pehle se set thi: Boss ne koi number nahi bola. Rating khud KABHI mat chuno; Boss ko sach batao ki tum kis rating pe khel rahi ho, aur badalni ho to unse number poochho. ");
        }
        if (pe4.p.e) {
            sb.append("Coach mode ON. ");
        }
        AI ai = oe2.f;
        if (ai != null) {
            AbstractC2951au1.i("Tumhari pehli chaal (engine ne chuni, board pe chal di): ", AbstractC5843lh3.g(ai), ". ", sb);
        }
        sb.append(AbstractC5843lh3.k(oe2.i, oe2.g, oe2.h, oe2.k, oe2.j));
        sb.append(' ');
        ug.getClass();
        sb.append(e(zBooleanValue3));
        sb.append("Boss jo chaal bole wahi chess_move me bhejo, apni chaal kabhi khud mat bolna.");
        return AbstractC0094Ax.r(str8, str7, sb.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:50:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0110  */
    /* JADX WARN: Code duplicated, block: B:54:0x0118  */
    /* JADX WARN: Code duplicated, block: B:55:0x011b  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0163  */
    /* JADX WARN: Code duplicated, block: B:64:0x0167  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a9 A[LOOP:0: B:67:0x019b->B:71:0x01a9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x01db  */
    /* JADX WARN: Code duplicated, block: B:77:0x01de  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d0 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00cb, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x01a9, please report this as an issue */
    public final Object m(InterfaceC4174fU interfaceC4174fU) {
        RG rg;
        UG ug;
        PE pe;
        C9471zF c9471zF;
        StringBuilder sb;
        boolean z;
        int i;
        Object objY;
        UG ug2;
        StringBuilder sb2;
        StringBuilder sb3;
        PE pe2;
        String str;
        String str2;
        int i2;
        String str3;
        ArrayList arrayList;
        int i3;
        String strQ;
        int i4;
        ME me;
        NE ne;
        int i5;
        String str4;
        if (interfaceC4174fU instanceof RG) {
            rg = (RG) interfaceC4174fU;
            int i6 = rg.Y;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                rg.Y = i6 - Integer.MIN_VALUE;
            } else {
                rg = new RG(this, interfaceC4174fU);
            }
        } else {
            rg = new RG(this, interfaceC4174fU);
        }
        Object objJ = rg.W;
        XU xu = XU.O;
        int i7 = rg.Y;
        if (i7 != 0) {
            if (i7 == 1) {
                ug = (UG) rg.R;
                Gg3.i(objJ);
            } else {
                if (i7 == 2) {
                    ug = (UG) rg.R;
                    Gg3.i(objJ);
                    pe = (PE) objJ;
                    c9471zF = pe.p;
                    sb = new StringBuilder();
                    z = pe.b;
                    if (!z || pe.s != null) {
                        if (z) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        rg.R = pe;
                        rg.S = c9471zF;
                        rg.T = sb;
                        rg.U = sb;
                        rg.V = ug;
                        rg.Y = 3;
                        objY = c.Y(ug.a, i, rg);
                        if (objY == xu) {
                            return xu;
                        }
                        ug2 = ug;
                        sb2 = sb;
                        sb3 = sb2;
                        pe2 = pe;
                        objJ = objY;
                    }
                    int i8 = c9471zF.a;
                    if (c9471zF.c) {
                        str = "AUTO";
                    } else {
                        str = "MANUAL " + c9471zF.d;
                    }
                    if (c9471zF.e) {
                        str2 = "ON";
                    } else {
                        str2 = "OFF";
                    }
                    StringBuilder sbH = AbstractC6079mb1.h("Boss ki rating ", i8, " (");
                    AbstractC0094Ax.s(c9471zF.b, " games). Level: ", str, ". Coach ", sbH);
                    sbH.append(str2);
                    sbH.append(". ");
                    sb.append(sbH.toString());
                    if (!pe.b) {
                        me = pe.o;
                        if (me != null) {
                            int i9 = me.e;
                            int i10 = me.d;
                            i5 = i9 - i10;
                            if (i5 >= 0) {
                                str4 = "+";
                            } else {
                                str4 = "";
                            }
                            StringBuilder sbK = AbstractC1329Mu.k(i10, i9, "Boss ki rating ", " se ", " (");
                            sbK.append(str4);
                            sbK.append(i5);
                            sbK.append(").");
                            sb.append(AbstractC1329Mu.j(new StringBuilder("Pichhli game: "), me.f, ", ", sbK.toString(), " "));
                        }
                        sb.append("Abhi koi game nahi chal rahi.");
                        ne = pe.s;
                        if (ne != null) {
                            AbstractC2951au1.i(" Lesson khula hai: ", ne.a.a, ".", sb);
                        }
                        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
                    }
                    i2 = pe.e;
                    if (i2 == 0) {
                        str3 = "safed";
                    } else {
                        str3 = "kaala";
                    }
                    StringBuilder sbB = AbstractC2868ab2.b("Boss ", str3, ", tum ");
                    sbB.append(pe.f);
                    sbB.append(" rating pe. Chaalein: ");
                    sb.append(sbB.toString());
                    ArrayList arrayListU0 = AbstractC6552oM.u0(pe.g, 2, 2, true);
                    arrayList = new ArrayList(AbstractC7088qM.r(arrayListU0, 10));
                    i3 = 0;
                    for (Object obj : arrayListU0) {
                        i4 = i3 + 1;
                        if (i3 < 0) {
                            AbstractC6820pM.q();
                            throw null;
                        }
                        arrayList.add(i4 + ". " + AbstractC6552oM.Q((List) obj, " ", null, null, DG.S, 30));
                        i3 = i4;
                    }
                    if (arrayList.isEmpty()) {
                        strQ = "abhi koi nahi";
                    } else {
                        strQ = AbstractC6552oM.Q(AbstractC6552oM.m0(6, arrayList), " ", null, null, null, 62);
                    }
                    sb.append(strQ);
                    sb.append(". ");
                    sb.append(AbstractC5843lh3.k(pe.j, pe.h, pe.i, i2, pe.d));
                    sb.append(' ');
                    sb.append(AbstractC5843lh3.f(pe.c));
                    sb.append(" Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
                    return AbstractC0094Ax.r("success", "message", sb.toString(), true);
                }
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ug2 = rg.V;
                sb2 = rg.U;
                sb3 = rg.T;
                c9471zF = rg.S;
                pe2 = (PE) rg.R;
                Gg3.i(objJ);
            }
            boolean zBooleanValue = ((Boolean) objJ).booleanValue();
            ug2.getClass();
            sb2.append(e(zBooleanValue));
            pe = pe2;
            sb = sb3;
            int i11 = c9471zF.a;
            if (c9471zF.c) {
                str = "AUTO";
            } else {
                str = "MANUAL " + c9471zF.d;
            }
            if (c9471zF.e) {
                str2 = "ON";
            } else {
                str2 = "OFF";
            }
            StringBuilder sbH2 = AbstractC6079mb1.h("Boss ki rating ", i11, " (");
            AbstractC0094Ax.s(c9471zF.b, " games). Level: ", str, ". Coach ", sbH2);
            sbH2.append(str2);
            sbH2.append(". ");
            sb.append(sbH2.toString());
            if (!pe.b) {
                me = pe.o;
                if (me != null) {
                    int i12 = me.e;
                    int i13 = me.d;
                    i5 = i12 - i13;
                    if (i5 >= 0) {
                        str4 = "+";
                    } else {
                        str4 = "";
                    }
                    StringBuilder sbK2 = AbstractC1329Mu.k(i13, i12, "Boss ki rating ", " se ", " (");
                    sbK2.append(str4);
                    sbK2.append(i5);
                    sbK2.append(").");
                    sb.append(AbstractC1329Mu.j(new StringBuilder("Pichhli game: "), me.f, ", ", sbK2.toString(), " "));
                }
                sb.append("Abhi koi game nahi chal rahi.");
                ne = pe.s;
                if (ne != null) {
                    AbstractC2951au1.i(" Lesson khula hai: ", ne.a.a, ".", sb);
                }
                return AbstractC0094Ax.r("success", "message", sb.toString(), true);
            }
            i2 = pe.e;
            if (i2 == 0) {
                str3 = "safed";
            } else {
                str3 = "kaala";
            }
            StringBuilder sbB2 = AbstractC2868ab2.b("Boss ", str3, ", tum ");
            sbB2.append(pe.f);
            sbB2.append(" rating pe. Chaalein: ");
            sb.append(sbB2.toString());
            ArrayList arrayListU1 = AbstractC6552oM.u0(pe.g, 2, 2, true);
            arrayList = new ArrayList(AbstractC7088qM.r(arrayListU1, 10));
            i3 = 0;
            while (r6.hasNext()) {
                i4 = i3 + 1;
                if (i3 < 0) {
                    AbstractC6820pM.q();
                    throw null;
                }
                arrayList.add(i4 + ". " + AbstractC6552oM.Q((List) obj, " ", null, null, DG.S, 30));
                i3 = i4;
            }
            if (arrayList.isEmpty()) {
                strQ = "abhi koi nahi";
            } else {
                strQ = AbstractC6552oM.Q(AbstractC6552oM.m0(6, arrayList), " ", null, null, null, 62);
            }
            sb.append(strQ);
            sb.append(". ");
            sb.append(AbstractC5843lh3.k(pe.j, pe.h, pe.i, i2, pe.d));
            sb.append(' ');
            sb.append(AbstractC5843lh3.f(pe.c));
            sb.append(" Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
            return AbstractC0094Ax.r("success", "message", sb.toString(), true);
        }
        Gg3.i(objJ);
        C8289uq0 c8289uq0 = C8289uq0.l0;
        rg.R = this;
        rg.Y = 1;
        objJ = c8289uq0.j(this.a, rg);
        if (objJ == xu) {
            return xu;
        }
        ug = this;
        JSONObject jSONObject = (JSONObject) objJ;
        if (jSONObject != null) {
            return jSONObject;
        }
        C9203yF c9203yF = C9203yF.a;
        rg.R = ug;
        rg.Y = 2;
        objJ = c9203yF.D(rg);
        if (objJ == xu) {
            return xu;
        }
        pe = (PE) objJ;
        c9471zF = pe.p;
        sb = new StringBuilder();
        z = pe.b;
        if (!z) {
        }
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        rg.R = pe;
        rg.S = c9471zF;
        rg.T = sb;
        rg.U = sb;
        rg.V = ug;
        rg.Y = 3;
        objY = c.Y(ug.a, i, rg);
        if (objY == xu) {
            return xu;
        }
        ug2 = ug;
        sb2 = sb;
        sb3 = sb2;
        pe2 = pe;
        objJ = objY;
        boolean zBooleanValue2 = ((Boolean) objJ).booleanValue();
        ug2.getClass();
        sb2.append(e(zBooleanValue2));
        pe = pe2;
        sb = sb3;
        int i14 = c9471zF.a;
        if (c9471zF.c) {
            str = "AUTO";
        } else {
            str = "MANUAL " + c9471zF.d;
        }
        if (c9471zF.e) {
            str2 = "ON";
        } else {
            str2 = "OFF";
        }
        StringBuilder sbH3 = AbstractC6079mb1.h("Boss ki rating ", i14, " (");
        AbstractC0094Ax.s(c9471zF.b, " games). Level: ", str, ". Coach ", sbH3);
        sbH3.append(str2);
        sbH3.append(". ");
        sb.append(sbH3.toString());
        if (!pe.b) {
            me = pe.o;
            if (me != null) {
                int i15 = me.e;
                int i16 = me.d;
                i5 = i15 - i16;
                if (i5 >= 0) {
                    str4 = "+";
                } else {
                    str4 = "";
                }
                StringBuilder sbK3 = AbstractC1329Mu.k(i16, i15, "Boss ki rating ", " se ", " (");
                sbK3.append(str4);
                sbK3.append(i5);
                sbK3.append(").");
                sb.append(AbstractC1329Mu.j(new StringBuilder("Pichhli game: "), me.f, ", ", sbK3.toString(), " "));
            }
            sb.append("Abhi koi game nahi chal rahi.");
            ne = pe.s;
            if (ne != null) {
                AbstractC2951au1.i(" Lesson khula hai: ", ne.a.a, ".", sb);
            }
            return AbstractC0094Ax.r("success", "message", sb.toString(), true);
        }
        i2 = pe.e;
        if (i2 == 0) {
            str3 = "safed";
        } else {
            str3 = "kaala";
        }
        StringBuilder sbB3 = AbstractC2868ab2.b("Boss ", str3, ", tum ");
        sbB3.append(pe.f);
        sbB3.append(" rating pe. Chaalein: ");
        sb.append(sbB3.toString());
        ArrayList arrayListU2 = AbstractC6552oM.u0(pe.g, 2, 2, true);
        arrayList = new ArrayList(AbstractC7088qM.r(arrayListU2, 10));
        i3 = 0;
        while (r6.hasNext()) {
            i4 = i3 + 1;
            if (i3 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            arrayList.add(i4 + ". " + AbstractC6552oM.Q((List) obj, " ", null, null, DG.S, 30));
            i3 = i4;
        }
        if (arrayList.isEmpty()) {
            strQ = "abhi koi nahi";
        } else {
            strQ = AbstractC6552oM.Q(AbstractC6552oM.m0(6, arrayList), " ", null, null, null, 62);
        }
        sb.append(strQ);
        sb.append(". ");
        sb.append(AbstractC5843lh3.k(pe.j, pe.h, pe.i, i2, pe.d));
        sb.append(' ');
        sb.append(AbstractC5843lh3.f(pe.c));
        sb.append(" Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object n(DI di, String str, InterfaceC4174fU interfaceC4174fU) {
        SG sg;
        DI di2;
        Object objY;
        String str2;
        String string;
        String strK;
        int[] iArr;
        List listQ0;
        String strG;
        int[] iArr2;
        if (interfaceC4174fU instanceof SG) {
            sg = (SG) interfaceC4174fU;
            int i = sg.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                sg.V = i - Integer.MIN_VALUE;
            } else {
                sg = new SG(this, interfaceC4174fU);
            }
        } else {
            sg = new SG(this, interfaceC4174fU);
        }
        Object obj = sg.T;
        XU xu = XU.O;
        int i2 = sg.V;
        if (i2 == 0) {
            Gg3.i(obj);
            di2 = di;
            sg.R = di2;
            sg.S = str;
            sg.V = 1;
            objY = c.Y(this.a, 2, sg);
            if (objY == xu) {
                return xu;
            }
            str2 = str;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = sg.S;
            DI di3 = sg.R;
            Gg3.i(obj);
            objY = obj;
            di2 = di3;
        }
        boolean zBooleanValue = ((Boolean) objY).booleanValue();
        List list = MI.a;
        BI biG = MI.g(di2.a);
        List list2 = biG.c;
        int iIndexOf = list2.indexOf(di2) + 1;
        C3302cC2 c3302cC2 = C3302cC2.a;
        String strC = C3302cC2.c("chessLessons", new C5911ly1[0]);
        String str3 = di2.a;
        if (strC != null && !AbstractC8011tn2.o(strC)) {
            HE2 he2R = AbstractC5868ln2.R(strC);
            Iterator it = he2R.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    String str4 = (String) he2R.b.k(it.next());
                    int iK = AbstractC5868ln2.K(str4, '|', 0, false, 6);
                    if (iK > 0 && AbstractC2894ag3.b(AbstractC5868ln2.s0(str4.substring(0, iK)).toString(), str3)) {
                        string = AbstractC5868ln2.s0(str4.substring(iK + 1)).toString();
                        if (!AbstractC8011tn2.o(string)) {
                            break;
                        }
                        break;
                    }
                }
                string = null;
                break;
            }
        }
        string = null;
        break;
        int size = list2.size();
        StringBuilder sbI = AbstractC6079mb1.i(str2, " Lesson '");
        NK.i(iIndexOf, biG.a, "', step ", "/", sbI);
        sbI.append(size);
        sbI.append(" (");
        sbI.append(str3);
        sbI.append("). ");
        StringBuilder sb = new StringBuilder(sbI.toString());
        sb.append("Board pe position lag gayi. ");
        OJ1 oj1A = AbstractC7163qd3.a(di2.b);
        AbstractC9058xh3 abstractC9058xh3 = di2.c;
        if (abstractC9058xh3 instanceof II) {
            int i3 = ((II) abstractC9058xh3).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((char) ((i3 & 7) + 97));
            sb2.append((char) ((i3 >> 3) + 49));
            strK = AbstractC6079mb1.e("Boss ko ", sb2.toString(), " ghar pe tap karna hai (ya uska naam bolna hai).");
        } else {
            String strH = "mohra";
            if (abstractC9058xh3 instanceof FI) {
                FI fi = (FI) abstractC9058xh3;
                int i4 = fi.b;
                StringBuilder sb3 = new StringBuilder();
                sb3.append((char) ((i4 & 7) + 97));
                sb3.append((char) ((i4 >> 3) + 49));
                String string2 = sb3.toString();
                if (oj1A != null && (iArr2 = oj1A.a) != null) {
                    strH = AbstractC5843lh3.h(iArr2[fi.b] & 7);
                }
                strK = AbstractC6079mb1.f("Boss ko ", string2, " wala ", strH, " koi bhi sahi ghar pe chalana hai.");
            } else if (abstractC9058xh3 instanceof GI) {
                GI gi = (GI) abstractC9058xh3;
                if (oj1A == null) {
                    listQ0 = AbstractC6552oM.q0(gi.b);
                } else {
                    Set set = gi.b;
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        int i5 = oj1A.i((String) it2.next());
                        Integer numValueOf = Integer.valueOf(i5);
                        if (i5 == 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            int iIntValue = numValueOf.intValue();
                            List list3 = MI.a;
                            strG = AbstractC5843lh3.g(MI.c(oj1A, iIntValue));
                        } else {
                            strG = null;
                        }
                        if (strG != null) {
                            arrayList.add(strG);
                        }
                    }
                    listQ0 = arrayList;
                }
                strK = AbstractC6079mb1.e("Sahi jawab (Boss ko mat batana, sirf ishaara dena): ", AbstractC6552oM.Q(listQ0, " ya ", null, null, null, 62), ".");
            } else if (AbstractC2894ag3.b(abstractC9058xh3, EI.b)) {
                strK = "Boss ko aisi chaal chalni hai jisse kaale raja ko check lage.";
            } else if (AbstractC2894ag3.b(abstractC9058xh3, EI.c)) {
                strK = "Boss ko ek chaal me checkmate karna hai (stalemate nahi).";
            } else {
                if (!(abstractC9058xh3 instanceof HI)) {
                    throw new C6288nN();
                }
                HI hi = (HI) abstractC9058xh3;
                int i6 = hi.b;
                StringBuilder sb4 = new StringBuilder();
                sb4.append((char) ((i6 & 7) + 97));
                sb4.append((char) ((i6 >> 3) + 49));
                String string3 = sb4.toString();
                if (oj1A != null && (iArr = oj1A.a) != null) {
                    strH = AbstractC5843lh3.h(iArr[hi.b] & 7);
                }
                strK = AbstractC7055qD2.k(string3, " wala ", strH, " khatre me hai: Boss ko use aise ghar pe le jaana hai jahan koi use kaat na sake.");
            }
        }
        AbstractC2951au1.i("KAAM (app check karega): ", strK, " ", sb);
        if (string != null) {
            AbstractC2951au1.i("Samjhane ke notes: ", string, " ", sb);
        } else {
            sb.append("(Lesson notes abhi nahi mile: kaam ko apne andaaz me simple samjhao.) ");
        }
        return AbstractC0094Ax.r("success", "message", NK.h(sb, zBooleanValue ? "Board screen pe dikh raha hai. " : "Board dekhne ke liye menu me 'Chess with Maya' > Lessons. ", "Apne andaaz me 2-3 chhoti lines me samjhao, phir Boss se karne ko bolo. Jo wo bolein wo chess_lesson action=check answer me bhejo; sahi/galat khud mat decide karna."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        TG tg;
        String str;
        if (interfaceC4174fU instanceof TG) {
            tg = (TG) interfaceC4174fU;
            int i = tg.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                tg.T = i - Integer.MIN_VALUE;
            } else {
                tg = new TG(this, interfaceC4174fU);
            }
        } else {
            tg = new TG(this, interfaceC4174fU);
        }
        Object objF = tg.R;
        XU xu = XU.O;
        int i2 = tg.T;
        if (i2 == 0) {
            Gg3.i(objF);
            C9203yF c9203yF = C9203yF.a;
            tg.T = 1;
            objF = c9203yF.F(tg);
            if (objF == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objF);
        }
        int i3 = ((OE) objF).a;
        int i4 = i3 == 0 ? -1 : IG.a[AbstractC0094Ax.C(i3)];
        if (i4 == 1) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Koi game nahi chal rahi.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "nothing_to_do");
            return jSONObjectR;
        }
        if (i4 == 2) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Game khatam ho chuki, ab chaal wapas nahi hogi (rating lag chuki). Nayi game kar lo.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "nothing_to_do");
            return jSONObjectR2;
        }
        if (i4 == 5) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Wapas lene ko Boss ki koi chaal hi nahi hai.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "nothing_to_do");
            return jSONObjectR3;
        }
        if (i4 == 6) {
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Rating wali game me chaal wapas nahi hoti: jo chal di so chal di. Chaal wapas sirf coach mode me hoti hai (chess_set_level coach=true), jo seekhne ke liye hai.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "nothing_to_do");
            return jSONObjectR4;
        }
        PE pe = (PE) C9203yF.e.O.getValue();
        VI1 vi1 = (VI1) AbstractC6552oM.S(pe.g);
        if (vi1 == null || (str = vi1.b) == null) {
            str = "kuch nahi (shuruaat)";
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Boss ki pichhli chaal (aur tumhari jawabi chaal) wapas le li. Board pe aakhri chaal ab: ", str, ". ", AbstractC5843lh3.k(pe.j, pe.h, pe.i, pe.e, pe.d), " Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana."), true);
    }
}
