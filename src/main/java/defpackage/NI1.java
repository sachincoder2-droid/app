package defpackage;

import android.content.Context;
import com.getmaya.android.MainActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class NI1 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("play_move_for_me", "play_suggest", "play_invite", "play_answer_invite", "play_friends", "play_message", "play_find_match", "play_cancel_match");

    public NI1(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:104:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01da  */
    /* JADX WARN: Code duplicated, block: B:109:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x0232  */
    /* JADX WARN: Code duplicated, block: B:136:0x023a  */
    /* JADX WARN: Code duplicated, block: B:138:0x024d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:139:0x024e A[PHI: r3
  0x024e: PHI (r3v37 java.lang.Object) = (r3v36 java.lang.Object), (r3v1 java.lang.Object) binds: [B:137:0x024b, B:18:0x005e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:140:0x024f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0260 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:143:0x0261 A[PHI: r3
  0x0261: PHI (r3v38 java.lang.Object) = (r3v35 java.lang.Object), (r3v1 java.lang.Object) binds: [B:141:0x025e, B:17:0x0059] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x0262  */
    /* JADX WARN: Code duplicated, block: B:146:0x0266  */
    /* JADX WARN: Code duplicated, block: B:148:0x027f  */
    /* JADX WARN: Code duplicated, block: B:151:0x0292  */
    /* JADX WARN: Code duplicated, block: B:153:0x029d  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02af  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02cf A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:162:0x02d0 A[PHI: r3
  0x02d0: PHI (r3v39 java.lang.Object) = (r3v33 java.lang.Object), (r3v1 java.lang.Object) binds: [B:160:0x02cd, B:16:0x0054] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:163:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0180 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x0181  */
    /* JADX WARN: Code duplicated, block: B:89:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b2  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        AI1 ai1;
        FW1 fw1;
        C0795Hq0 c0795Hq0;
        NI1 ni1;
        String str2;
        String str3;
        boolean zEquals;
        C0483Eq0 c0483Eq0;
        Object c0691Gq0;
        JSONObject jSONObjectJ;
        C0691Gq0 c0691Gq1;
        JSONObject jSONObject2;
        String str4;
        boolean zU;
        Context context;
        Object objR;
        boolean zB;
        C8289uq0 c8289uq0;
        int iHashCode;
        String str5 = str;
        if (interfaceC4174fU instanceof AI1) {
            ai1 = (AI1) interfaceC4174fU;
            int i = ai1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                ai1.X = i - Integer.MIN_VALUE;
            } else {
                ai1 = new AI1(this, interfaceC4174fU);
            }
        } else {
            ai1 = new AI1(this, interfaceC4174fU);
        }
        Object objK = ai1.V;
        XU xu = XU.O;
        switch (ai1.X) {
            case 0:
                Gg3.i(objK);
                i().P();
                if ((AbstractC2894ag3.b(str5, "play_move_for_me") || AbstractC2894ag3.b(str5, "play_suggest")) && (fw1 = (FW1) i().i.O.getValue()) != null && fw1.c()) {
                    if (fw1.h == GW1.PLAYING) {
                        JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                            jSONObjectR.put("_reason", "blocked_by_policy");
                        }
                        return jSONObjectR;
                    }
                }
                switch (str.hashCode()) {
                    case -1747272196:
                        if (str5.equals("play_message")) {
                            ai1.X = 9;
                            objK = k(jSONObject, ai1);
                            return objK == xu ? xu : objK;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                    case -1095793551:
                        if (!str5.equals("play_move_for_me")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        c0795Hq0 = C0795Hq0.a;
                        ai1.R = this;
                        ai1.S = str5;
                        ai1.T = c0795Hq0;
                        ai1.U = str5;
                        ai1.X = 2;
                        objK = h(ai1);
                        if (objK == xu) {
                            return xu;
                        }
                        ni1 = this;
                        str2 = str5;
                        str3 = (String) objK;
                        c0795Hq0.getClass();
                        zEquals = str5.equals("play_move_for_me");
                        c0483Eq0 = C0483Eq0.a;
                        if (zEquals) {
                            if (str3 == null) {
                                c0691Gq0 = c0483Eq0;
                            } else {
                                iHashCode = str3.hashCode();
                                if (iHashCode != -1367590532) {
                                    if (iHashCode != -898031821) {
                                        if (iHashCode != 3333076 && str3.equals("ludo")) {
                                            c0691Gq0 = new C0691Gq0("ludo_play_for_me", false);
                                        } else {
                                            c0691Gq0 = c0483Eq0;
                                        }
                                    } else if (str3.equals("snakes")) {
                                        c0691Gq0 = new C0691Gq0("snakes_roll", true);
                                    } else {
                                        c0691Gq0 = c0483Eq0;
                                    }
                                } else if (str3.equals("carrom")) {
                                    c0691Gq0 = new C0691Gq0("carrom_play_for_me", false);
                                } else {
                                    c0691Gq0 = c0483Eq0;
                                }
                            }
                        } else if (str5.equals("play_suggest") || str3 == null) {
                            c0691Gq0 = c0483Eq0;
                        } else {
                            int iHashCode2 = str3.hashCode();
                            if (iHashCode2 != -1367590532) {
                                if (iHashCode2 != -898031821) {
                                    if (iHashCode2 == 3333076 && str3.equals("ludo")) {
                                        c0691Gq0 = new C0587Fq0("Ludo me chaal sujhane wala tool nahi hai: dice aane ke baad kaunsi goti chalani hai, ye Boss khud chunein (ludo_move), ya 'tu chal de' bolein to ludo_play_for_me. Koi chaal ya number khud mat banana.");
                                    } else {
                                        c0691Gq0 = c0483Eq0;
                                    }
                                } else if (str3.equals("snakes")) {
                                    c0691Gq0 = new C0587Fq0("Saanp-seedhi me sujhane layak kuch nahi hota: bas dice phenkna hai (snakes_roll). Koi number khud mat banana.");
                                } else {
                                    c0691Gq0 = c0483Eq0;
                                }
                            } else if (str3.equals("carrom")) {
                                c0691Gq0 = new C0691Gq0("carrom_suggest", false);
                            } else {
                                c0691Gq0 = c0483Eq0;
                            }
                        }
                        if (c0691Gq0.equals(c0483Eq0)) {
                            zB = AbstractC2894ag3.b(str2, "play_move_for_me");
                            c8289uq0 = C8289uq0.l0;
                            if (!zB) {
                                ai1.R = null;
                                ai1.S = null;
                                ai1.T = null;
                                ai1.U = null;
                                ai1.X = 4;
                                objK = c8289uq0.F(ai1);
                                if (objK == xu) {
                                    return xu;
                                }
                                return objK;
                            }
                            Context context2 = ni1.a;
                            ai1.R = null;
                            ai1.S = null;
                            ai1.T = null;
                            ai1.U = null;
                            ai1.X = 3;
                            objK = c8289uq0.x(context2, ai1);
                            if (objK == xu) {
                                return xu;
                            }
                            return objK;
                        }
                        if (!(c0691Gq0 instanceof C0691Gq0)) {
                            if (!(c0691Gq0 instanceof C0587Fq0)) {
                                throw new C6288nN();
                            }
                            jSONObjectJ = AbstractC7896tN0.j("success", false);
                            jSONObjectJ.put("message", ((C0587Fq0) c0691Gq0).a);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectJ;
                            }
                            jSONObjectJ.put("_reason", "nothing_to_do");
                            return jSONObjectJ;
                        }
                        c0691Gq1 = (C0691Gq0) c0691Gq0;
                        ai1.R = null;
                        ai1.S = null;
                        ai1.T = null;
                        ai1.U = null;
                        ai1.X = 5;
                        ni1.getClass();
                        jSONObject2 = new JSONObject();
                        if (c0691Gq1.b) {
                            jSONObject2.put("by_maya", true);
                        }
                        str4 = c0691Gq1.a;
                        zU = AbstractC8011tn2.u(str4, "ludo_", false);
                        context = ni1.a;
                        if (zU) {
                            objR = new WT0(context).b(str4, jSONObject2, ai1);
                        } else if (AbstractC8011tn2.u(str4, "carrom_", false)) {
                            objR = new PC(context).b(str4, jSONObject2, ai1);
                        } else if (AbstractC8011tn2.u(str4, "snakes_", false)) {
                            objR = new C8516vg2(context, 0).b(str4, jSONObject2, ai1);
                        } else {
                            objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        }
                        objK = objR;
                        if (objK == xu) {
                            return xu;
                        }
                        return objK;
                    case -716677516:
                        if (!str5.equals("play_invite")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        ai1.X = 6;
                        objK = j(jSONObject, ai1);
                        return objK == xu ? xu : objK;
                    case -270586503:
                        if (!str5.equals("play_suggest")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        c0795Hq0 = C0795Hq0.a;
                        ai1.R = this;
                        ai1.S = str5;
                        ai1.T = c0795Hq0;
                        ai1.U = str5;
                        ai1.X = 2;
                        objK = h(ai1);
                        if (objK == xu) {
                            return xu;
                        }
                        ni1 = this;
                        str2 = str5;
                        str3 = (String) objK;
                        c0795Hq0.getClass();
                        zEquals = str5.equals("play_move_for_me");
                        c0483Eq0 = C0483Eq0.a;
                        if (zEquals) {
                            if (str3 == null) {
                                c0691Gq0 = c0483Eq0;
                            } else {
                                iHashCode = str3.hashCode();
                                if (iHashCode != -1367590532) {
                                    if (iHashCode != -898031821) {
                                        if (iHashCode != 3333076) {
                                            c0691Gq0 = c0483Eq0;
                                        } else {
                                            c0691Gq0 = new C0691Gq0("ludo_play_for_me", false);
                                        }
                                    } else if (str3.equals("snakes")) {
                                        c0691Gq0 = c0483Eq0;
                                    } else {
                                        c0691Gq0 = new C0691Gq0("snakes_roll", true);
                                    }
                                } else if (str3.equals("carrom")) {
                                    c0691Gq0 = c0483Eq0;
                                } else {
                                    c0691Gq0 = new C0691Gq0("carrom_play_for_me", false);
                                }
                            }
                        } else if (str5.equals("play_suggest")) {
                            c0691Gq0 = c0483Eq0;
                        } else {
                            c0691Gq0 = c0483Eq0;
                        }
                        if (c0691Gq0.equals(c0483Eq0)) {
                            zB = AbstractC2894ag3.b(str2, "play_move_for_me");
                            c8289uq0 = C8289uq0.l0;
                            if (!zB) {
                                ai1.R = null;
                                ai1.S = null;
                                ai1.T = null;
                                ai1.U = null;
                                ai1.X = 4;
                                objK = c8289uq0.F(ai1);
                                if (objK == xu) {
                                    return xu;
                                }
                                return objK;
                            }
                            Context context3 = ni1.a;
                            ai1.R = null;
                            ai1.S = null;
                            ai1.T = null;
                            ai1.U = null;
                            ai1.X = 3;
                            objK = c8289uq0.x(context3, ai1);
                            if (objK == xu) {
                                return xu;
                            }
                            return objK;
                        }
                        if (!(c0691Gq0 instanceof C0691Gq0)) {
                            if (!(c0691Gq0 instanceof C0587Fq0)) {
                                throw new C6288nN();
                            }
                            jSONObjectJ = AbstractC7896tN0.j("success", false);
                            jSONObjectJ.put("message", ((C0587Fq0) c0691Gq0).a);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectJ;
                            }
                            jSONObjectJ.put("_reason", "nothing_to_do");
                            return jSONObjectJ;
                        }
                        c0691Gq1 = (C0691Gq0) c0691Gq0;
                        ai1.R = null;
                        ai1.S = null;
                        ai1.T = null;
                        ai1.U = null;
                        ai1.X = 5;
                        ni1.getClass();
                        jSONObject2 = new JSONObject();
                        if (c0691Gq1.b) {
                            jSONObject2.put("by_maya", true);
                        }
                        str4 = c0691Gq1.a;
                        zU = AbstractC8011tn2.u(str4, "ludo_", false);
                        context = ni1.a;
                        if (zU) {
                            objR = new WT0(context).b(str4, jSONObject2, ai1);
                        } else if (AbstractC8011tn2.u(str4, "carrom_", false)) {
                            objR = new PC(context).b(str4, jSONObject2, ai1);
                        } else if (AbstractC8011tn2.u(str4, "snakes_", false)) {
                            objR = new C8516vg2(context, 0).b(str4, jSONObject2, ai1);
                        } else {
                            objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        }
                        objK = objR;
                        if (objK == xu) {
                            return xu;
                        }
                        return objK;
                    case -145111638:
                        if (!str5.equals("play_find_match")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        ai1.X = 1;
                        objK = f(jSONObject, ai1);
                        return objK == xu ? xu : objK;
                    case 80153823:
                        if (!str5.equals("play_answer_invite")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        ai1.X = 7;
                        objK = d(jSONObject, ai1);
                        return objK == xu ? xu : objK;
                    case 992675722:
                        if (!str5.equals("play_friends")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        ai1.X = 8;
                        objK = g(ai1);
                        return objK == xu ? xu : objK;
                    case 1813240555:
                        if (!str5.equals("play_cancel_match")) {
                            return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                        }
                        if (((AbstractC6065mY0) i().o.O.getValue()).a()) {
                            i().k();
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("success", true);
                            jSONObject3.put("message", "Random match ki search band kar di. Kisi se match nahi hua tha.");
                            return jSONObject3;
                        }
                        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Abhi koi random match search chal hi nahi rahi.", false);
                        if (AbstractC8011tn2.o("nothing_to_do")) {
                            return jSONObjectR2;
                        }
                        jSONObjectR2.put("_reason", "nothing_to_do");
                        return jSONObjectR2;
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str5), false);
                }
            case 1:
                Gg3.i(objK);
            case 2:
                str5 = ai1.U;
                c0795Hq0 = ai1.T;
                str2 = ai1.S;
                ni1 = ai1.R;
                Gg3.i(objK);
                str3 = (String) objK;
                c0795Hq0.getClass();
                zEquals = str5.equals("play_move_for_me");
                c0483Eq0 = C0483Eq0.a;
                if (zEquals) {
                    if (str3 == null) {
                        c0691Gq0 = c0483Eq0;
                    } else {
                        iHashCode = str3.hashCode();
                        if (iHashCode != -1367590532) {
                            if (iHashCode != -898031821) {
                                if (iHashCode != 3333076) {
                                    c0691Gq0 = c0483Eq0;
                                } else {
                                    c0691Gq0 = new C0691Gq0("ludo_play_for_me", false);
                                }
                            } else if (str3.equals("snakes")) {
                                c0691Gq0 = c0483Eq0;
                            } else {
                                c0691Gq0 = new C0691Gq0("snakes_roll", true);
                            }
                        } else if (str3.equals("carrom")) {
                            c0691Gq0 = c0483Eq0;
                        } else {
                            c0691Gq0 = new C0691Gq0("carrom_play_for_me", false);
                        }
                    }
                } else if (str5.equals("play_suggest")) {
                    c0691Gq0 = c0483Eq0;
                } else {
                    c0691Gq0 = c0483Eq0;
                }
                if (c0691Gq0.equals(c0483Eq0)) {
                    zB = AbstractC2894ag3.b(str2, "play_move_for_me");
                    c8289uq0 = C8289uq0.l0;
                    if (!zB) {
                        ai1.R = null;
                        ai1.S = null;
                        ai1.T = null;
                        ai1.U = null;
                        ai1.X = 4;
                        objK = c8289uq0.F(ai1);
                        if (objK == xu) {
                            return xu;
                        }
                        return objK;
                    }
                    Context context4 = ni1.a;
                    ai1.R = null;
                    ai1.S = null;
                    ai1.T = null;
                    ai1.U = null;
                    ai1.X = 3;
                    objK = c8289uq0.x(context4, ai1);
                    if (objK == xu) {
                        return xu;
                    }
                    return objK;
                }
                if (!(c0691Gq0 instanceof C0691Gq0)) {
                    if (!(c0691Gq0 instanceof C0587Fq0)) {
                        throw new C6288nN();
                    }
                    jSONObjectJ = AbstractC7896tN0.j("success", false);
                    jSONObjectJ.put("message", ((C0587Fq0) c0691Gq0).a);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObjectJ;
                    }
                    jSONObjectJ.put("_reason", "nothing_to_do");
                    return jSONObjectJ;
                }
                c0691Gq1 = (C0691Gq0) c0691Gq0;
                ai1.R = null;
                ai1.S = null;
                ai1.T = null;
                ai1.U = null;
                ai1.X = 5;
                ni1.getClass();
                jSONObject2 = new JSONObject();
                if (c0691Gq1.b) {
                    jSONObject2.put("by_maya", true);
                }
                str4 = c0691Gq1.a;
                zU = AbstractC8011tn2.u(str4, "ludo_", false);
                context = ni1.a;
                if (zU) {
                    objR = new WT0(context).b(str4, jSONObject2, ai1);
                } else if (AbstractC8011tn2.u(str4, "carrom_", false)) {
                    objR = new PC(context).b(str4, jSONObject2, ai1);
                } else if (AbstractC8011tn2.u(str4, "snakes_", false)) {
                    objR = new C8516vg2(context, 0).b(str4, jSONObject2, ai1);
                } else {
                    objR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                }
                objK = objR;
                if (objK == xu) {
                    return xu;
                }
                return objK;
            case 3:
                Gg3.i(objK);
                return objK;
            case 4:
                Gg3.i(objK);
                return objK;
            case 5:
                Gg3.i(objK);
                return objK;
            case 6:
                Gg3.i(objK);
            case 7:
                Gg3.i(objK);
            case 8:
                Gg3.i(objK);
            case 9:
                Gg3.i(objK);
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:103:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:117:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:126:0x030d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x030e  */
    /* JADX WARN: Code duplicated, block: B:130:0x031d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0337  */
    /* JADX WARN: Code duplicated, block: B:136:0x0346  */
    /* JADX WARN: Code duplicated, block: B:139:0x034e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0367 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:142:0x0368  */
    /* JADX WARN: Code duplicated, block: B:145:0x037c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:146:0x037d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0388  */
    /* JADX WARN: Code duplicated, block: B:151:0x0390  */
    /* JADX WARN: Code duplicated, block: B:152:0x0392  */
    /* JADX WARN: Code duplicated, block: B:155:0x0396  */
    /* JADX WARN: Code duplicated, block: B:158:0x039b  */
    /* JADX WARN: Code duplicated, block: B:159:0x039e  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:165:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x03ee A[PHI: r2
  0x03ee: PHI (r2v43 java.lang.Object) = (r2v30 java.lang.Object), (r2v1 java.lang.Object) binds: [B:171:0x03eb, B:17:0x0086] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:174:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:177:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:179:0x040a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x040b A[PHI: r2
  0x040b: PHI (r2v45 java.lang.Object) = (r2v27 java.lang.Object), (r2v1 java.lang.Object) binds: [B:178:0x0408, B:15:0x007c] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:181:0x040c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0412  */
    /* JADX WARN: Code duplicated, block: B:185:0x0424 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:188:0x042d  */
    /* JADX WARN: Code duplicated, block: B:189:0x0430  */
    /* JADX WARN: Code duplicated, block: B:192:0x043f  */
    /* JADX WARN: Code duplicated, block: B:194:0x0453 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:195:0x0454 A[PHI: r2
  0x0454: PHI (r2v44 java.lang.Object) = (r2v24 java.lang.Object), (r2v1 java.lang.Object) binds: [B:193:0x0451, B:16:0x0081] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:196:0x0455  */
    /* JADX WARN: Code duplicated, block: B:198:0x045f  */
    /* JADX WARN: Code duplicated, block: B:200:0x046b  */
    /* JADX WARN: Code duplicated, block: B:203:0x047e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0487  */
    /* JADX WARN: Code duplicated, block: B:206:0x0494  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:210:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:213:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:214:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:216:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:219:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:220:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:222:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:225:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:226:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:228:0x0500  */
    /* JADX WARN: Code duplicated, block: B:231:0x0513  */
    /* JADX WARN: Code duplicated, block: B:233:0x0517  */
    /* JADX WARN: Code duplicated, block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:88:0x0283 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:89:0x0284  */
    /* JADX WARN: Code duplicated, block: B:92:0x028f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0291  */
    /* JADX WARN: Code duplicated, block: B:96:0x029b  */
    /* JADX WARN: Code duplicated, block: B:99:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v9 java.lang.Object, still in use, count: 2, list:
          (r11v9 java.lang.Object) from 0x01e7: PHI (r11 I:??) = (r11v6 java.lang.Object), (r11v9 java.lang.Object) binds: [B:65:0x01e6, B:242:0x01e7] A[DONT_GENERATE, DONT_INLINE]
          (r11v9 java.lang.Object) from 0x01d5: CHECK_CAST (ED0) (r11v9 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object d(org.json.JSONObject r29, defpackage.InterfaceC4174fU r30) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1370
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.NI1.d(org.json.JSONObject, fU):java.lang.Object");
    }

    public final C5911ly1 e(String str) throws JSONException {
        C5911ly1 c5911ly1;
        String string = AbstractC5868ln2.s0(str).toString();
        List list = ((C5998mH1) i().e.O.getValue()).b;
        if (string.length() == 0) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kis dost ko? Naam batao.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return new C5911ly1(null, jSONObjectR);
        }
        if (list.isEmpty()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Boss ki friend list khaali hai. Games with Maya -> Dost me ID se dost jodo.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return new C5911ly1(null, jSONObjectR2);
        }
        Q93 q93B = T93.b(string, list);
        if (q93B instanceof C4775hi0) {
            return new C5911ly1(((C4775hi0) q93B).a, null);
        }
        if (q93B instanceof C4239fi0) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", string, "' naam ke kai dost hain: ", AbstractC6552oM.Q(((C4239fi0) q93B).a, ", ", null, null, C3836eC1.s0, 30), ". Boss se poochho kaun."), false);
            if (!AbstractC8011tn2.o("ambiguous")) {
                jSONObjectR3.put("_reason", "ambiguous");
            }
            c5911ly1 = new C5911ly1(null, jSONObjectR3);
        } else {
            if (!q93B.equals(C4507gi0.a)) {
                throw new C6288nN();
            }
            JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", string, "' naam ka koi dost list me nahi. Dost: ", AbstractC6552oM.Q(AbstractC6552oM.l0(list, 10), ", ", null, null, C3836eC1.t0, 30), "."), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR4.put("_reason", "not_found");
            }
            c5911ly1 = new C5911ly1(null, jSONObjectR4);
        }
        return c5911ly1;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:103:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01da  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:119:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:121:0x0201  */
    /* JADX WARN: Code duplicated, block: B:123:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0212  */
    /* JADX WARN: Code duplicated, block: B:126:0x0215  */
    /* JADX WARN: Code duplicated, block: B:127:0x0218  */
    /* JADX WARN: Code duplicated, block: B:128:0x021b  */
    /* JADX WARN: Code duplicated, block: B:129:0x021e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0221  */
    /* JADX WARN: Code duplicated, block: B:131:0x0224  */
    /* JADX WARN: Code duplicated, block: B:132:0x0227  */
    /* JADX WARN: Code duplicated, block: B:133:0x022a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0231  */
    /* JADX WARN: Code duplicated, block: B:138:0x0236  */
    /* JADX WARN: Code duplicated, block: B:142:0x0244  */
    /* JADX WARN: Code duplicated, block: B:144:0x0249  */
    /* JADX WARN: Code duplicated, block: B:147:0x0257  */
    /* JADX WARN: Code duplicated, block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x0144 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:87:0x0182  */
    /* JADX WARN: Code duplicated, block: B:91:0x019b  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:95:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b1  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object f(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        BI1 bi1;
        String str;
        NI1 ni1;
        JSONObject jSONObjectR;
        JSONObject jSONObject2;
        AbstractC6065mY0 abstractC6065mY0;
        Object objM;
        AbstractC6065mY0 abstractC6065mY1;
        String str2;
        NI1 ni2;
        AbstractC6065mY0 abstractC6065mY2;
        JSONObject jSONObjectR2;
        C4459gY0 c4459gY0;
        String str3;
        String str4;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        if (interfaceC4174fU instanceof BI1) {
            bi1 = (BI1) interfaceC4174fU;
            int i = bi1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                bi1.W = i - Integer.MIN_VALUE;
            } else {
                bi1 = new BI1(this, interfaceC4174fU);
            }
        } else {
            bi1 = new BI1(this, interfaceC4174fU);
        }
        Object objL = bi1.U;
        XU xu = XU.O;
        int i2 = bi1.W;
        if (i2 != 0) {
            if (i2 == 1) {
                Gg3.i(objL);
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Boss ki ek game pehle se chal rahi hai: nayi search tab hogi jab ye khatam ho. ".concat(((Boolean) objL).booleanValue() ? "Wo game screen pe khol di." : ""), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            if (i2 == 2) {
                str = bi1.S;
                ni1 = bi1.R;
                Gg3.i(objL);
                jSONObject2 = (JSONObject) objL;
                if (jSONObject2 != null) {
                    return jSONObject2;
                }
                abstractC6065mY0 = (AbstractC6065mY0) ni1.i().o.O.getValue();
                bi1.R = ni1;
                bi1.S = str;
                bi1.T = abstractC6065mY0;
                bi1.W = 3;
                objM = ni1.m(str, bi1);
                if (objM == xu) {
                    return xu;
                }
                abstractC6065mY1 = abstractC6065mY0;
                objL = objM;
            } else if (i2 == 3) {
                AbstractC6065mY0 abstractC6065mY3 = bi1.T;
                String str5 = bi1.S;
                NI1 ni3 = bi1.R;
                Gg3.i(objL);
                abstractC6065mY1 = abstractC6065mY3;
                str = str5;
                ni1 = ni3;
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = bi1.S;
                ni2 = bi1.R;
                Gg3.i(objL);
            }
            abstractC6065mY2 = (AbstractC6065mY0) objL;
            if (abstractC6065mY2 == null) {
                abstractC6065mY2 = (AbstractC6065mY0) ni2.i().o.O.getValue();
            }
            ni2.getClass();
            switch (str2.hashCode()) {
                case -1367590532:
                    if (str2.equals("carrom")) {
                        str2 = "Carrom";
                    }
                    break;
                case -898031821:
                    if (str2.equals("snakes")) {
                        str2 = "Saanp-seedhi";
                    }
                    break;
                case 3333076:
                    if (str2.equals("ludo")) {
                        str2 = "Ludo";
                    }
                    break;
                case 94627584:
                    if (str2.equals("chess")) {
                        str2 = "Chess";
                    }
                    break;
            }
            if (abstractC6065mY2 instanceof C5529kY0) {
                return AbstractC0094Ax.r("success", "message", str2.concat(" ke liye random khiladi ki search shuru (screen pe timer chal raha hai). Abhi kisi se match NAHI hua: match milte hi game khud khulegi aur tumhe bataya jayega. 'Match ho gaya' tab tak mat bolna. Is game me tum Boss ki jagah nahi chal sakti."), true);
            }
            if (abstractC6065mY2 instanceof C5261jY0) {
                return AbstractC0094Ax.r("success", "message", str2.concat(" me random khiladi mil gaya: game khul rahi hai. Is game me tum Boss ki jagah nahi chal sakti aur chaal nahi bata sakti."), true);
            }
            if (abstractC6065mY2 instanceof C5797lY0) {
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "2 minute me koi khiladi nahi mila. Screen pe 'Phir try karo' hai, ya Boss tumhare saath khel lein.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "nothing_to_do");
                return jSONObjectR4;
            }
            if (abstractC6065mY2 instanceof C4459gY0) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Match ka page khula, par server ka jawab abhi nahi aaya: search shuru hui ya nahi, pakka nahi. Screen pe dikhega.", false);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "unverified");
                return jSONObjectR2;
            }
            c4459gY0 = (C4459gY0) abstractC6065mY2;
            switch (AbstractC0094Ax.C(c4459gY0.b)) {
                case 0:
                    str3 = "Random match abhi games server pe nahi hai (server ka naya version aana baaki hai). Kuch shuru nahi hua.";
                    break;
                case 1:
                    str3 = "Is game ka random match server abhi nahi karta. Kuch shuru nahi hua.";
                    break;
                case 2:
                    str3 = "Server ke hisaab se Boss ki ek game pehle se chal rahi hai: pehle wo khatam ho.";
                    break;
                case 3:
                    str3 = "Games server se jud nahi paaye: search shuru nahi hui.";
                    break;
                case 4:
                    str3 = "Search bheji par server ka jawab nahi aaya: shuru hui ya nahi, pakka nahi. Screen pe 'Phir try karo' hai.";
                    break;
                case 5:
                    str3 = "Connection toot gaya, isliye search ruk gayi. Screen pe 'Phir try karo' hai.";
                    break;
                case 6:
                    str3 = "Bahut jaldi jaldi search: thodi der baad. Abhi kuch shuru nahi hua.";
                    break;
                case 7:
                    str3 = "Online games licence walon ke liye hain: search nahi hui.";
                    break;
                case 8:
                    str3 = "Server ne search mana ki. Kuch shuru nahi hua.";
                    break;
                default:
                    throw new C6288nN();
            }
            if (c4459gY0.b == 4) {
                str4 = "unreachable";
            } else {
                str4 = "blocked_by_policy";
            }
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", str3, false);
            if (!AbstractC8011tn2.o(str4)) {
                jSONObjectR3.put("_reason", str4);
            }
            return jSONObjectR3;
        }
        String lowerCase = AbstractC7896tN0.i(objL, jSONObject, "game").toLowerCase(Locale.ROOT);
        if (lowerCase.length() == 0) {
            lowerCase = "chess";
        }
        str = lowerCase.equals("shatranj") ? "chess" : AbstractC8784wg2.a(lowerCase) ? "snakes" : lowerCase;
        if (!LH1.b.contains(str)) {
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Random match chess, Ludo, saanp-seedhi aur carrom me hai. Boss se poochho kaunsa.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR5.put("_reason", "needs_input");
            }
            return jSONObjectR5;
        }
        FW1 fw1 = (FW1) i().i.O.getValue();
        if (fw1 != null) {
            XI1 xi1 = ((C5998mH1) i().e.O.getValue()).a;
            String str6 = xi1 != null ? xi1.a : null;
            if (str6 == null) {
                str6 = "";
            }
            if (!fw1.f(str6)) {
                fw1 = null;
            }
            if (fw1 != null) {
                C8289uq0 c8289uq0 = C8289uq0.l0;
                bi1.W = 1;
                objL = c8289uq0.B(this.a, bi1);
                if (objL == xu) {
                    return xu;
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", "Boss ki ek game pehle se chal rahi hai: nayi search tab hogi jab ye khatam ho. ".concat(((Boolean) objL).booleanValue() ? "Wo game screen pe khol di." : ""), false);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
        }
        bi1.R = this;
        bi1.S = str;
        bi1.W = 2;
        objL = l(6000L, bi1);
        if (objL == xu) {
            return xu;
        }
        ni1 = this;
        jSONObject2 = (JSONObject) objL;
        if (jSONObject2 != null) {
            return jSONObject2;
        }
        abstractC6065mY0 = (AbstractC6065mY0) ni1.i().o.O.getValue();
        bi1.R = ni1;
        bi1.S = str;
        bi1.T = abstractC6065mY0;
        bi1.W = 3;
        objM = ni1.m(str, bi1);
        if (objM == xu) {
            return xu;
        }
        abstractC6065mY1 = abstractC6065mY0;
        objL = objM;
        if (!((Boolean) objL).booleanValue()) {
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Search shuru NAHI ki: match ka page screen pe nahi aa paya (phone lock ho sakta hai). Random match sirf page khula ho tab dhundha jaata hai. Boss app khol ke Games -> Random match dabayein.", false);
            if (!AbstractC8011tn2.o("unverified")) {
                jSONObjectR6.put("_reason", "unverified");
            }
            return jSONObjectR6;
        }
        DI1 di1 = new DI1(ni1, abstractC6065mY1, null);
        bi1.R = ni1;
        bi1.S = str;
        bi1.T = null;
        bi1.W = 4;
        objL = AbstractC6885pb3.q(10000L, di1, bi1);
        if (objL == xu) {
            return xu;
        }
        str2 = str;
        ni2 = ni1;
        abstractC6065mY2 = (AbstractC6065mY0) objL;
        if (abstractC6065mY2 == null) {
            abstractC6065mY2 = (AbstractC6065mY0) ni2.i().o.O.getValue();
        }
        ni2.getClass();
        switch (str2.hashCode()) {
            case -1367590532:
                if (str2.equals("carrom")) {
                    str2 = "Carrom";
                }
                break;
            case -898031821:
                if (str2.equals("snakes")) {
                    str2 = "Saanp-seedhi";
                }
                break;
            case 3333076:
                if (str2.equals("ludo")) {
                    str2 = "Ludo";
                }
                break;
            case 94627584:
                if (str2.equals("chess")) {
                    str2 = "Chess";
                }
                break;
        }
        if (abstractC6065mY2 instanceof C5529kY0) {
            return AbstractC0094Ax.r("success", "message", str2.concat(" ke liye random khiladi ki search shuru (screen pe timer chal raha hai). Abhi kisi se match NAHI hua: match milte hi game khud khulegi aur tumhe bataya jayega. 'Match ho gaya' tab tak mat bolna. Is game me tum Boss ki jagah nahi chal sakti."), true);
        }
        if (abstractC6065mY2 instanceof C5261jY0) {
            return AbstractC0094Ax.r("success", "message", str2.concat(" me random khiladi mil gaya: game khul rahi hai. Is game me tum Boss ki jagah nahi chal sakti aur chaal nahi bata sakti."), true);
        }
        if (abstractC6065mY2 instanceof C5797lY0) {
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", "2 minute me koi khiladi nahi mila. Screen pe 'Phir try karo' hai, ya Boss tumhare saath khel lein.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "nothing_to_do");
            return jSONObjectR4;
        }
        if (abstractC6065mY2 instanceof C4459gY0) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Match ka page khula, par server ka jawab abhi nahi aaya: search shuru hui ya nahi, pakka nahi. Screen pe dikhega.", false);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "unverified");
            return jSONObjectR2;
        }
        c4459gY0 = (C4459gY0) abstractC6065mY2;
        switch (AbstractC0094Ax.C(c4459gY0.b)) {
            case 0:
                str3 = "Random match abhi games server pe nahi hai (server ka naya version aana baaki hai). Kuch shuru nahi hua.";
                break;
            case 1:
                str3 = "Is game ka random match server abhi nahi karta. Kuch shuru nahi hua.";
                break;
            case 2:
                str3 = "Server ke hisaab se Boss ki ek game pehle se chal rahi hai: pehle wo khatam ho.";
                break;
            case 3:
                str3 = "Games server se jud nahi paaye: search shuru nahi hui.";
                break;
            case 4:
                str3 = "Search bheji par server ka jawab nahi aaya: shuru hui ya nahi, pakka nahi. Screen pe 'Phir try karo' hai.";
                break;
            case 5:
                str3 = "Connection toot gaya, isliye search ruk gayi. Screen pe 'Phir try karo' hai.";
                break;
            case 6:
                str3 = "Bahut jaldi jaldi search: thodi der baad. Abhi kuch shuru nahi hua.";
                break;
            case 7:
                str3 = "Online games licence walon ke liye hain: search nahi hui.";
                break;
            case 8:
                str3 = "Server ne search mana ki. Kuch shuru nahi hua.";
                break;
            default:
                throw new C6288nN();
        }
        if (c4459gY0.b == 4) {
            str4 = "unreachable";
        } else {
            str4 = "blocked_by_policy";
        }
        jSONObjectR3 = AbstractC0094Ax.r("success", "message", str3, false);
        if (!AbstractC8011tn2.o(str4)) {
            jSONObjectR3.put("_reason", str4);
        }
        return jSONObjectR3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(InterfaceC4174fU interfaceC4174fU) {
        EI1 ei1;
        NI1 ni1;
        String str;
        String strH;
        if (interfaceC4174fU instanceof EI1) {
            ei1 = (EI1) interfaceC4174fU;
            int i = ei1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                ei1.U = i - Integer.MIN_VALUE;
            } else {
                ei1 = new EI1(this, interfaceC4174fU);
            }
        } else {
            ei1 = new EI1(this, interfaceC4174fU);
        }
        Object obj = ei1.S;
        XU xu = XU.O;
        int i2 = ei1.U;
        if (i2 == 0) {
            Gg3.i(obj);
            ei1.R = this;
            ei1.U = 1;
            if (l(3000L, ei1) == xu) {
                return xu;
            }
            ni1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ni1 = ei1.R;
            Gg3.i(obj);
        }
        C5998mH1 c5998mH1 = (C5998mH1) ni1.i().e.O.getValue();
        int i3 = 0;
        boolean z = ((HF1) ni1.i().c.O.getValue()).a == 6;
        if (c5998mH1.b.isEmpty()) {
            XI1 xi1 = c5998mH1.a;
            if (xi1 == null || (strH = NK.h(new StringBuilder("Boss ki apni ID: "), xi1.a, ".")) == null) {
                strH = "";
            }
            return AbstractC0094Ax.r("success", "message", "Boss ki friend list khaali hai. Games with Maya -> Dost me dost ki ID daal ke jodo. ".concat(strH), true);
        }
        StringBuilder sb = new StringBuilder(z ? "Dost (abhi ka haal): " : "Dost (server se abhi jude nahi, ye pichhla haal hai): ");
        for (C3971ei0 c3971ei0 : AbstractC6552oM.l0(AbstractC6552oM.k0(c5998mH1.b, new C9086xo1(13)), 20)) {
            int iOrdinal = c3971ei0.c.ordinal();
            if (iOrdinal == 0) {
                str = "online";
            } else if (iOrdinal == 1) {
                str = "game khel rahe hain";
            } else if (iOrdinal == 2) {
                str = "offline";
            } else {
                if (iOrdinal != 3) {
                    throw new C6288nN();
                }
                str = "pata nahi";
            }
            String str2 = c3971ei0.b;
            if (AbstractC8011tn2.o(str2)) {
                str2 = c3971ei0.a;
            }
            sb.append(((Object) str2) + " (" + str + "); ");
        }
        Iterable iterable = (Iterable) ni1.i().g.O.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            ED0 ed0 = (ED0) obj2;
            if (!ed0.c && !ed0.f.P) {
                arrayList.add(obj2);
            }
        }
        if (!arrayList.isEmpty()) {
            AbstractC2951au1.i("Invite aaya hua hai: ", AbstractC6552oM.Q(arrayList, ", ", null, null, FI1.Q, 30), ". ", sb);
        }
        List list = c5998mH1.c;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if ((!((C5042ii0) it.next()).c) && (i3 = i3 + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        if (i3 > 0) {
            sb.append(i3 + " dosti request baaki. ");
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6494o8.l(sb), true);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x011e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public final Object h(InterfaceC4174fU interfaceC4174fU) {
        GI1 gi1;
        String str;
        String str2;
        NI1 ni1;
        NI1 ni2;
        String str3;
        C4098fB c4098fB;
        Context context;
        C8893x52 c8893x52;
        C8387vC c8387vC;
        C8893x52 c8893x52A;
        if (interfaceC4174fU instanceof GI1) {
            gi1 = (GI1) interfaceC4174fU;
            int i = gi1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                gi1.V = i - Integer.MIN_VALUE;
            } else {
                gi1 = new GI1(this, interfaceC4174fU);
            }
        } else {
            gi1 = new GI1(this, interfaceC4174fU);
        }
        Object obj = gi1.T;
        XU xu = XU.O;
        int i2 = gi1.V;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        str2 = gi1.S;
                        ni1 = (NI1) gi1.R;
                        try {
                            Gg3.i(obj);
                        } catch (Throwable unused) {
                        }
                    } else if (i2 == 2) {
                        str2 = gi1.S;
                        ni2 = (NI1) gi1.R;
                        try {
                            Gg3.i(obj);
                        } catch (Throwable unused2) {
                        }
                        c4098fB = C4098fB.a;
                        context = ni2.a;
                        gi1.R = str2;
                        gi1.S = null;
                        gi1.V = 3;
                        if (c4098fB.b(context, gi1) == xu) {
                            return xu;
                        }
                        str3 = str2;
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str3 = (String) gi1.R;
                        try {
                            Gg3.i(obj);
                        } catch (Throwable unused3) {
                        }
                    }
                    c8893x52 = new C8893x52();
                    if (((C3632dS0) C7916tS0.e.O.getValue()).c) {
                        c8893x52.add("ludo");
                    }
                    if (((C4494gf2) C8511vf2.e.O.getValue()).b) {
                        c8893x52.add("snakes");
                    }
                    c8387vC = ((MA) C4098fB.i.O.getValue()).b;
                    if (c8387vC != null && !c8387vC.b()) {
                        c8893x52.add("carrom");
                    }
                    c8893x52A = B52.a(c8893x52);
                    C0795Hq0 c0795Hq0 = C0795Hq0.a;
                    if (str3 == null && C0795Hq0.b.contains(str3)) {
                        return str3;
                    }
                    if (c8893x52A.d() == 1) {
                        return (String) AbstractC6552oM.f0(c8893x52A);
                    }
                    return null;
                }
                Gg3.i(obj);
                XF xf = XF.a;
                if (XF.c()) {
                    str = "chess";
                } else {
                    US0 us0 = US0.a;
                    if (US0.b()) {
                        str = "ludo";
                    } else {
                        C1169Lf2 c1169Lf2 = C1169Lf2.a;
                        if (C1169Lf2.b()) {
                            str = "snakes";
                        } else {
                            HB hb = HB.a;
                            str = HB.b() ? "carrom" : null;
                        }
                    }
                }
                C7324rE0 c7324rE0 = MainActivity.n0;
                str2 = MainActivity.o0 ? MainActivity.r0 : null;
                if (str != null) {
                    C0795Hq0 c0795Hq1 = C0795Hq0.a;
                    return str;
                }
                try {
                    C7916tS0 c7916tS0 = C7916tS0.a;
                    Context context2 = this.a;
                    gi1.R = this;
                    gi1.S = str2;
                    gi1.V = 1;
                    if (c7916tS0.c(context2, gi1) == xu) {
                        return xu;
                    }
                } catch (Throwable unused4) {
                }
                ni1 = this;
                C8511vf2 c8511vf2 = C8511vf2.a;
                Context context3 = ni1.a;
                gi1.R = ni1;
                gi1.S = str2;
                gi1.V = 2;
                if (c8511vf2.c(context3, gi1) == xu) {
                    return xu;
                }
            } catch (Throwable unused5) {
            }
            c4098fB = C4098fB.a;
            context = ni2.a;
            gi1.R = str2;
            gi1.S = null;
            gi1.V = 3;
            if (c4098fB.b(context, gi1) == xu) {
                return xu;
            }
        } catch (Throwable unused6) {
        }
        ni2 = ni1;
        str3 = str2;
        c8893x52 = new C8893x52();
        if (((C3632dS0) C7916tS0.e.O.getValue()).c) {
            c8893x52.add("ludo");
        }
        if (((C4494gf2) C8511vf2.e.O.getValue()).b) {
            c8893x52.add("snakes");
        }
        c8387vC = ((MA) C4098fB.i.O.getValue()).b;
        if (c8387vC != null) {
            c8893x52.add("carrom");
        }
        c8893x52A = B52.a(c8893x52);
        C0795Hq0 c0795Hq2 = C0795Hq0.a;
        if (str3 == null) {
        }
        if (c8893x52A.d() == 1) {
            return (String) AbstractC6552oM.f0(c8893x52A);
        }
        return null;
    }

    public final C5730lH1 i() {
        return C5730lH1.Y.k(this.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:107:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:108:0x0202  */
    /* JADX WARN: Code duplicated, block: B:110:0x020c  */
    /* JADX WARN: Code duplicated, block: B:113:0x021a  */
    /* JADX WARN: Code duplicated, block: B:116:0x0223  */
    /* JADX WARN: Code duplicated, block: B:119:0x0236  */
    /* JADX WARN: Code duplicated, block: B:120:0x023b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0244  */
    /* JADX WARN: Code duplicated, block: B:126:0x0257  */
    /* JADX WARN: Code duplicated, block: B:127:0x025c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0264  */
    /* JADX WARN: Code duplicated, block: B:132:0x0277  */
    /* JADX WARN: Code duplicated, block: B:133:0x027c  */
    /* JADX WARN: Code duplicated, block: B:138:0x029c  */
    /* JADX WARN: Code duplicated, block: B:139:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:142:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:148:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:149:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:154:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:155:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:160:0x0301  */
    /* JADX WARN: Code duplicated, block: B:162:0x0305  */
    /* JADX WARN: Code duplicated, block: B:169:0x0182 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:85:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x018e  */
    /* JADX WARN: Code duplicated, block: B:88:0x019b  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01be  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object j(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        HI1 hi1;
        String lowerCase;
        Object objL;
        NI1 ni1;
        C3971ei0 c3971ei0;
        String str;
        String str2;
        NI1 ni2;
        SF1 sf1;
        ListIterator listIterator;
        Object objPrevious;
        ED0 ed0;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        String str3;
        JSONObject jSONObjectR4;
        JSONObject jSONObjectR5;
        JSONObject jSONObjectR6;
        JSONObject jSONObjectR7;
        JSONObject jSONObjectR8;
        JSONObject jSONObject2;
        String strU;
        String strT;
        C5911ly1 c5911ly1;
        String str4;
        JSONObject jSONObjectR9;
        Set set;
        String str5;
        ED0 ed1;
        JSONObject jSONObject3 = jSONObject;
        if (interfaceC4174fU instanceof HI1) {
            hi1 = (HI1) interfaceC4174fU;
            int i = hi1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                hi1.X = i - Integer.MIN_VALUE;
            } else {
                hi1 = new HI1(this, interfaceC4174fU);
            }
        } else {
            hi1 = new HI1(this, interfaceC4174fU);
        }
        Object objI = hi1.V;
        XU xu = XU.O;
        int i2 = hi1.X;
        String str6 = "game";
        String str7 = "_reason";
        if (i2 == 0) {
            lowerCase = AbstractC7896tN0.i(objI, jSONObject3, "game").toLowerCase(Locale.ROOT);
            if (lowerCase.length() == 0) {
                lowerCase = "chess";
            }
            if (lowerCase.equals("shatranj")) {
                lowerCase = "chess";
            } else if (AbstractC8784wg2.a(lowerCase)) {
                lowerCase = "snakes";
            }
            if (!LH1.b.contains(lowerCase)) {
                JSONObject jSONObjectR10 = AbstractC0094Ax.r("success", "message", "Dost ke saath abhi chess, Ludo, saanp-seedhi aur carrom hain.", false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR10.put("_reason", "not_found");
                }
                return jSONObjectR10;
            }
            XF xf = XF.a;
            if (!XF.c()) {
                C1169Lf2 c1169Lf2 = C1169Lf2.a;
                if (!C1169Lf2.b()) {
                    US0 us0 = US0.a;
                    if (!US0.b()) {
                        HB hb = HB.a;
                        if (!HB.b()) {
                            hi1.R = this;
                            hi1.S = jSONObject3;
                            hi1.T = lowerCase;
                            hi1.X = 1;
                            objL = l(6000L, hi1);
                            if (objL == xu) {
                                return xu;
                            }
                            ni1 = this;
                        }
                    }
                }
            }
            JSONObject jSONObjectR11 = AbstractC0094Ax.r("success", "message", "Abhi ek game chal rahi hai; nayi bulane se pehle wo khatam ho.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR11.put("_reason", "nothing_to_do");
            }
            return jSONObjectR11;
        }
        if (i2 == 1) {
            String str8 = hi1.T;
            JSONObject jSONObject4 = (JSONObject) hi1.S;
            NI1 ni3 = hi1.R;
            Gg3.i(objI);
            objL = objI;
            lowerCase = str8;
            jSONObject3 = jSONObject4;
            ni1 = ni3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str9 = hi1.U;
            str2 = hi1.T;
            C3971ei0 c3971ei1 = (C3971ei0) hi1.S;
            ni2 = hi1.R;
            Gg3.i(objI);
            str6 = str9;
            c3971ei0 = c3971ei1;
            str7 = "_reason";
            str = null;
        }
        sf1 = (SF1) objI;
        List list = (List) ni2.i().g.O.getValue();
        listIterator = list.listIterator(list.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                ed1 = (ED0) objPrevious;
                if (ed1.c || !AbstractC2894ag3.b(ed1.d.a, c3971ei0.a)) {
                }
            } else {
                objPrevious = str;
            }
        }
        ed0 = (ED0) objPrevious;
        if (sf1 instanceof QF1) {
            if (ed0 != null) {
                XF xf2 = XF.a;
                set = XF.t;
                set.add(ed0.a);
                str5 = ed0.b;
                if (str5 != null) {
                    set.add(str5);
                }
            }
            List list2 = KH1.a;
            jSONObject2 = ((QF1) sf1).a;
            strU = KH1.u("invite", jSONObject2);
            if (strU == null) {
                c5911ly1 = str;
            } else {
                strT = KH1.t(jSONObject2);
                if (strT == null) {
                    strT = "";
                }
                c5911ly1 = new C5911ly1(strU, strT);
            }
            if (c5911ly1 != 0) {
                str = (String) c5911ly1.P;
            }
            str4 = str != null ? str : "";
            GD0 gd0 = HD0.Q;
            if (str4.equals("ringing")) {
                StringBuilder sbC = AbstractC2868ab2.c(str6, " ka invite ", str2, " ke phone pe pahunch gaya: ghanti baj rahi hai (2 minute tak). Unke accept karte hi ", str6);
                sbC.append(" ka board khulega aur tumhe bataya jayega. Abhi 'accept kar liya' mat bolna, sirf itna ki bula liya hai.");
                return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
            }
            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str6, " ka invite server pe hai, par ", str2, " ka phone abhi juda nahi (unka app band ho sakta hai). 2 minute me unka phone judta hai to ghanti bajegi, warna time khatam. Boss ko sach batao: abhi unhe mila NAHI."), true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR9;
            }
            jSONObjectR9.put(str7, "unverified");
            return jSONObjectR9;
        }
        if (sf1 instanceof OF1) {
            if (AbstractC2894ag3.b(sf1, PF1.a)) {
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Games server se connection toot gaya: invite nahi gaya.", false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put(str7, "unreachable");
                return jSONObjectR3;
            }
            if (AbstractC2894ag3.b(sf1, PF1.b)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Invite bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi. Games -> Dost page pe dikhega.", false);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put(str7, "unverified");
                return jSONObjectR2;
            }
            if (sf1 instanceof RF1) {
                throw new C6288nN();
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Invite nahi gaya (", ((RF1) sf1).a, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR;
            }
            jSONObjectR.put(str7, "error");
            return jSONObjectR;
        }
        OF1 of1 = (OF1) sf1;
        str3 = of1.a;
        switch (str3.hashCode()) {
            case -1625724613:
                if (str3.equals("rate_limited")) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Abhi bahut invite bhej diye: thodi der baad. Ye wala nahi gaya.", false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put(str7, "blocked_by_policy");
                    return jSONObjectR5;
                }
                break;
            case -906121128:
                if (str3.equals("already")) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " ko pehle se ek invite gaya hua hai (ya koi game chal rahi hai). Naya nahi bheja."), false);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str7, "nothing_to_do");
                    return jSONObjectR6;
                }
                break;
            case -21437972:
                if (str3.equals("blocked")) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " block hain (ya unhone block kiya), invite nahi gaya."), false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str7, "blocked_by_policy");
                    return jSONObjectR7;
                }
                break;
            case 2112493609:
                if (str3.equals("not_friends")) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " ab Boss ki friend list me nahi hain, invite nahi gaya."), false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put(str7, "blocked_by_policy");
                    return jSONObjectR8;
                }
                break;
        }
        jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Invite nahi gaya ("), of1.a, ")."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR4;
        }
        jSONObjectR4.put(str7, "error");
        return jSONObjectR4;
        JSONObject jSONObject5 = (JSONObject) objL;
        if (jSONObject5 != null) {
            return jSONObject5;
        }
        C5911ly1 c5911ly1E = ni1.e(jSONObject3.optString("friend"));
        c3971ei0 = (C3971ei0) c5911ly1E.O;
        JSONObject jSONObject6 = (JSONObject) c5911ly1E.P;
        if (c3971ei0 == null) {
            return jSONObject6;
        }
        String str10 = c3971ei0.b;
        String strC = AbstractC5040ih3.c(str10);
        switch (lowerCase.hashCode()) {
            case -1367590532:
                if (lowerCase.equals("carrom")) {
                    str6 = "carrom";
                }
                break;
            case -898031821:
                if (lowerCase.equals("snakes")) {
                    str6 = "saanp-seedhi";
                }
                break;
            case 3333076:
                if (lowerCase.equals("ludo")) {
                    str6 = "Ludo";
                }
                break;
            case 94627584:
                if (lowerCase.equals("chess")) {
                    str6 = "chess";
                }
                break;
        }
        C5730lH1 c5730lH1I = ni1.i();
        XI1 xi1 = new XI1(c3971ei0.a, str10);
        hi1.R = ni1;
        hi1.S = c3971ei0;
        hi1.T = strC;
        hi1.U = str6;
        hi1.X = 2;
        str = null;
        objI = c5730lH1I.I(xi1, lowerCase, null, hi1);
        if (objI == xu) {
            return xu;
        }
        str2 = strC;
        ni2 = ni1;
        sf1 = (SF1) objI;
        List list3 = (List) ni2.i().g.O.getValue();
        listIterator = list3.listIterator(list3.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                objPrevious = listIterator.previous();
                ed1 = (ED0) objPrevious;
                if (ed1.c) {
                }
            } else {
                objPrevious = str;
            }
        }
        ed0 = (ED0) objPrevious;
        if (sf1 instanceof QF1) {
            if (ed0 != null) {
                XF xf3 = XF.a;
                set = XF.t;
                set.add(ed0.a);
                str5 = ed0.b;
                if (str5 != null) {
                    set.add(str5);
                }
            }
            List list4 = KH1.a;
            jSONObject2 = ((QF1) sf1).a;
            strU = KH1.u("invite", jSONObject2);
            if (strU == null) {
                c5911ly1 = str;
            } else {
                strT = KH1.t(jSONObject2);
                if (strT == null) {
                    strT = "";
                }
                c5911ly1 = new C5911ly1(strU, strT);
            }
            if (c5911ly1 != 0) {
                str = (String) c5911ly1.P;
            }
            if (str != null) {
            }
            GD0 gd1 = HD0.Q;
            if (str4.equals("ringing")) {
                StringBuilder sbC2 = AbstractC2868ab2.c(str6, " ka invite ", str2, " ke phone pe pahunch gaya: ghanti baj rahi hai (2 minute tak). Unke accept karte hi ", str6);
                sbC2.append(" ka board khulega aur tumhe bataya jayega. Abhi 'accept kar liya' mat bolna, sirf itna ki bula liya hai.");
                return AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
            }
            jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC7055qD2.k(str6, " ka invite server pe hai, par ", str2, " ka phone abhi juda nahi (unka app band ho sakta hai). 2 minute me unka phone judta hai to ghanti bajegi, warna time khatam. Boss ko sach batao: abhi unhe mila NAHI."), true);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR9;
            }
            jSONObjectR9.put(str7, "unverified");
            return jSONObjectR9;
        }
        if (sf1 instanceof OF1) {
            if (AbstractC2894ag3.b(sf1, PF1.a)) {
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Games server se connection toot gaya: invite nahi gaya.", false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put(str7, "unreachable");
                return jSONObjectR3;
            }
            if (AbstractC2894ag3.b(sf1, PF1.b)) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Invite bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi. Games -> Dost page pe dikhega.", false);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put(str7, "unverified");
                return jSONObjectR2;
            }
            if (sf1 instanceof RF1) {
                throw new C6288nN();
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Invite nahi gaya (", ((RF1) sf1).a, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR;
            }
            jSONObjectR.put(str7, "error");
            return jSONObjectR;
        }
        OF1 of2 = (OF1) sf1;
        str3 = of2.a;
        switch (str3.hashCode()) {
            case -1625724613:
                if (str3.equals("rate_limited")) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Abhi bahut invite bhej diye: thodi der baad. Ye wala nahi gaya.", false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put(str7, "blocked_by_policy");
                    return jSONObjectR5;
                }
                break;
            case -906121128:
                if (str3.equals("already")) {
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " ko pehle se ek invite gaya hua hai (ya koi game chal rahi hai). Naya nahi bheja."), false);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put(str7, "nothing_to_do");
                    return jSONObjectR6;
                }
                break;
            case -21437972:
                if (str3.equals("blocked")) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " block hain (ya unhone block kiya), invite nahi gaya."), false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put(str7, "blocked_by_policy");
                    return jSONObjectR7;
                }
                break;
            case 2112493609:
                if (str3.equals("not_friends")) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " ab Boss ki friend list me nahi hain, invite nahi gaya."), false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put(str7, "blocked_by_policy");
                    return jSONObjectR8;
                }
                break;
        }
        jSONObjectR4 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Invite nahi gaya ("), of2.a, ")."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR4;
        }
        jSONObjectR4.put(str7, "error");
        return jSONObjectR4;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0246  */
    /* JADX WARN: Code duplicated, block: B:103:0x024c  */
    /* JADX WARN: Code duplicated, block: B:105:0x0250  */
    /* JADX WARN: Code duplicated, block: B:107:0x025c  */
    /* JADX WARN: Code duplicated, block: B:109:0x027d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0297 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x0298  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:117:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:119:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:121:0x02c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:122:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:127:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x031e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0328  */
    /* JADX WARN: Code duplicated, block: B:145:0x0334  */
    /* JADX WARN: Code duplicated, block: B:148:0x033d  */
    /* JADX WARN: Code duplicated, block: B:151:0x0350  */
    /* JADX WARN: Code duplicated, block: B:152:0x0355  */
    /* JADX WARN: Code duplicated, block: B:155:0x035e  */
    /* JADX WARN: Code duplicated, block: B:158:0x036f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0374  */
    /* JADX WARN: Code duplicated, block: B:162:0x037d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0390  */
    /* JADX WARN: Code duplicated, block: B:166:0x0395  */
    /* JADX WARN: Code duplicated, block: B:171:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:175:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:176:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:178:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:181:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:182:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:184:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:187:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:188:0x0402  */
    /* JADX WARN: Code duplicated, block: B:190:0x0406  */
    /* JADX WARN: Code duplicated, block: B:193:0x041a  */
    /* JADX WARN: Code duplicated, block: B:195:0x041e  */
    /* JADX WARN: Code duplicated, block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0155  */
    /* JADX WARN: Code duplicated, block: B:56:0x015d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0165  */
    /* JADX WARN: Code duplicated, block: B:61:0x017e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0192  */
    /* JADX WARN: Code duplicated, block: B:64:0x0194  */
    /* JADX WARN: Code duplicated, block: B:66:0x019b  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:76:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01da  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:90:0x0213 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x0214  */
    /* JADX WARN: Code duplicated, block: B:93:0x0221  */
    /* JADX WARN: Code duplicated, block: B:96:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0230  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object k(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        II1 ii1;
        String strJ;
        FW1 fw1;
        XU xu;
        CharSequence charSequence;
        int i;
        String str;
        String str2;
        String strC;
        int iB;
        String strH;
        XU xu2;
        String str3;
        String str4;
        FW1 fw2;
        F42 f42;
        NI1 ni1;
        Enum enumC;
        String str5;
        String str6;
        NI1 ni2;
        JSONObject jSONObjectR;
        int i2;
        Object objL;
        int i3;
        String str7;
        String str8;
        String str9;
        JSONObject jSONObjectR2;
        JSONObject jSONObject2;
        C5730lH1 c5730lH1I;
        String str10;
        SF1 sf1;
        boolean z;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        JSONObject jSONObjectR5;
        String str11;
        JSONObject jSONObjectR6;
        JSONObject jSONObjectR7;
        JSONObject jSONObjectR8;
        JSONObject jSONObjectR9;
        JSONObject jSONObjectR10;
        if (interfaceC4174fU instanceof II1) {
            ii1 = (II1) interfaceC4174fU;
            int i4 = ii1.a0;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                ii1.a0 = i4 - Integer.MIN_VALUE;
            } else {
                ii1 = new II1(this, interfaceC4174fU);
            }
        } else {
            ii1 = new II1(this, interfaceC4174fU);
        }
        Object objH = ii1.Y;
        XU xu3 = XU.O;
        int i5 = ii1.a0;
        if (i5 == 0) {
            Gg3.i(objH);
            List list = XD.a;
            strJ = AbstractC0094Ax.j("text", jSONObject);
            if (strJ.length() == 0) {
                JSONObject jSONObjectR11 = AbstractC0094Ax.r("success", "message", "Kya likhna hai? Boss se poochho.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR11.put("_reason", "needs_input");
                }
                return jSONObjectR11;
            }
            boolean zOptBoolean = jSONObject.optBoolean("confirmed", false);
            C5911ly1 c5911ly1E = e(jSONObject.optString("friend"));
            C3971ei0 c3971ei0 = (C3971ei0) c5911ly1E.O;
            JSONObject jSONObject3 = (JSONObject) c5911ly1E.P;
            fw1 = (FW1) i().i.O.getValue();
            XI1 xi1 = ((C5998mH1) i().e.O.getValue()).a;
            String str12 = xi1 != null ? xi1.a : null;
            String strConcat = "";
            if (str12 == null) {
                str12 = "";
            }
            C8201uW1 c8201uW1G = fw1 != null ? fw1.g(str12) : null;
            if (c3971ei0 == null && c8201uW1G != null) {
                charSequence = "needs_input";
                C5998mH1 c5998mH1 = (C5998mH1) i().e.O.getValue();
                xu = xu3;
                String str13 = c8201uW1G.a;
                if (!c5998mH1.d(str13) && (T93.b(jSONObject.optString("friend"), Collections.singletonList(new C3971ei0(str13, c8201uW1G.b))) instanceof C4775hi0)) {
                    i = 1;
                }
                if (c3971ei0 != null && i == 0) {
                    return jSONObject3;
                }
                if (c3971ei0 != null || (str = c3971ei0.a) == null) {
                    str = c8201uW1G.a;
                }
                if (c3971ei0 != null || (str2 = c3971ei0.b) == null) {
                    str2 = c8201uW1G.b;
                }
                strC = AbstractC5040ih3.c(str2);
                if (i != 0) {
                    iB = XD.a(strJ, fw1, false, ((C5998mH1) i().e.O.getValue()).c(str));
                } else if (((C5998mH1) i().e.O.getValue()).c(str)) {
                    iB = 6;
                } else {
                    iB = XD.b(strJ);
                }
                if (iB != 1) {
                    switch (AbstractC0094Ax.C(iB)) {
                        case 0:
                            break;
                        case 1:
                            strConcat = "Kya likhna hai?";
                            break;
                        case 2:
                            strConcat = "Message 500 akshar se lamba hai: chhota karo.";
                            break;
                        case 3:
                            strConcat = "Message me ajeeb characters hain: nahi bheja.";
                            break;
                        case 4:
                            strConcat = strC.concat(" dost nahi hain: message nahi jaata.");
                            break;
                        case 5:
                            strConcat = strC.concat(" block hain: message nahi jaata.");
                            break;
                        case 6:
                            strConcat = strC.concat(" dost nahi hain: game me text ke liye pehle screen se 'chat request' bhejni hogi. Emoji aur quick lines bina request ke chalti hain.");
                            break;
                        case 7:
                            strConcat = strC.concat(" ne chat request ka jawab abhi nahi diya: text tab tak nahi jaata.");
                            break;
                        case 8:
                            strConcat = strC.concat(" ne is game me text chat mana kiya hai.");
                            break;
                        case 9:
                            strConcat = "Koi game room nahi hai.";
                            break;
                        case 10:
                            strConcat = "Ye random group game hai (3-4 anjaan khiladi): isme text nahi jaata, sirf emoji aur quick lines. Message nahi gaya.";
                            break;
                        default:
                            throw new C6288nN();
                    }
                    jSONObjectR = AbstractC0094Ax.r("success", "message", strConcat, false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR;
                }
                strH = AbstractC1329Mu.h("play:", str);
                if (zOptBoolean) {
                    K42 k42 = K42.a;
                    ii1.R = this;
                    ii1.S = strJ;
                    ii1.T = fw1;
                    ii1.U = str;
                    ii1.V = strC;
                    ii1.W = strH;
                    ii1.X = i;
                    ii1.a0 = 1;
                    enumC = K42.a.c(strH, strJ, "play_message", 1500L, (24 & 16) != 0, ii1);
                    xu2 = xu;
                    if (enumC == xu2) {
                        return xu2;
                    }
                    str5 = str;
                    objH = enumC;
                    str6 = strH;
                    ni2 = this;
                } else {
                    xu2 = xu;
                    str3 = str;
                    str4 = strC;
                    fw2 = fw1;
                    f42 = null;
                    ni1 = this;
                }
                if (f42 != F42.O) {
                    if (f42 == F42.Q) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Abhi kuch bheja NAHI: Boss ne 'haan' nahi bola. Message pehle suna diya tha: \"", strJ, "\" -> ", str4, ". Unke saaf 'haan' ke baad hi dobara call karo."), false);
                        if (!AbstractC8011tn2.o(charSequence)) {
                            jSONObjectR2.put("_reason", charSequence);
                        }
                        return jSONObjectR2;
                    }
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strH, strJ), true);
                    }
                    K42.o(K42.a, strH, strJ, true, 4);
                    String strL = K42.l(f42);
                    StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED - abhi kuch bheja NAHI. ", str4, " ko ye message jayega: \"", strJ, "\". Boss ko EK BAAR sunao aur poochho 'bhejun?'. Saaf 'haan' ke baad YAHI tool dobara call karo, same friend aur same text, confirmed=true. 'Nahi' bole to kuch mat karo.");
                    sbN.append(strL);
                    return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
                }
                ii1.R = ni1;
                ii1.S = strJ;
                ii1.T = fw2;
                ii1.U = str3;
                ii1.V = str4;
                ii1.W = strH;
                ii1.X = i;
                ii1.a0 = 2;
                i2 = i;
                objL = ni1.l(6000L, ii1);
                if (objL == xu2) {
                    return xu2;
                }
                i3 = i2;
                str7 = strJ;
                str8 = str3;
                str9 = str4;
                objH = objL;
                jSONObject2 = (JSONObject) objH;
                if (jSONObject2 != null) {
                    K42 k43 = K42.a;
                    K42.n(strH, str7, false);
                    return jSONObject2;
                }
                c5730lH1I = ni1.i();
                ii1.R = str7;
                ii1.S = str9;
                ii1.T = strH;
                ii1.U = null;
                ii1.V = null;
                ii1.W = null;
                ii1.X = i3;
                if (i3 != 0) {
                    ii1.a0 = 3;
                    objH = c5730lH1I.F(fw2.a, str7, ii1);
                    if (objH == xu2) {
                        return xu2;
                    }
                    str10 = str7;
                    sf1 = (SF1) objH;
                    K42 k44 = K42.a;
                    z = sf1 instanceof QF1;
                    K42.n(strH, str10, z);
                    if (z) {
                        boolean zOptBoolean2 = ((QF1) sf1).a.optBoolean("delivered", true);
                        if (i3 == 0) {
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
                    }
                    if (sf1 instanceof OF1) {
                        if (AbstractC2894ag3.b(sf1, PF1.a)) {
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                            if (AbstractC8011tn2.o("unreachable")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put("_reason", "unreachable");
                            return jSONObjectR5;
                        }
                        if (AbstractC2894ag3.b(sf1, PF1.b)) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", "unverified");
                            return jSONObjectR4;
                        }
                        if (sf1 instanceof RF1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "error");
                        return jSONObjectR3;
                    }
                    OF1 of1 = (OF1) sf1;
                    str11 = of1.a;
                    switch (str11.hashCode()) {
                        case -1625724613:
                            if (str11.equals("rate_limited")) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", "blocked_by_policy");
                                return jSONObjectR7;
                            }
                            break;
                        case -21437972:
                            if (str11.equals("blocked")) {
                                jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR8;
                                }
                                jSONObjectR8.put("_reason", "blocked_by_policy");
                                return jSONObjectR8;
                            }
                            break;
                        case 247578960:
                            if (str11.equals("room_closed")) {
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                                if (AbstractC8011tn2.o("nothing_to_do")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "nothing_to_do");
                                return jSONObjectR9;
                            }
                            break;
                        case 2112493609:
                            if (str11.equals("not_friends")) {
                                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR10;
                                }
                                jSONObjectR10.put("_reason", "blocked_by_policy");
                                return jSONObjectR10;
                            }
                            break;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of1.a, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put("_reason", "error");
                    return jSONObjectR6;
                }
                ii1.a0 = 4;
                objH = c5730lH1I.H(str8, str7, ii1);
                if (objH == xu2) {
                    return xu2;
                }
                str10 = str7;
                sf1 = (SF1) objH;
                K42 k45 = K42.a;
                z = sf1 instanceof QF1;
                K42.n(strH, str10, z);
                if (z) {
                    boolean zOptBoolean3 = ((QF1) sf1).a.optBoolean("delivered", true);
                    if (i3 == 0) {
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
                }
                if (sf1 instanceof OF1) {
                    if (AbstractC2894ag3.b(sf1, PF1.a)) {
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("unreachable")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "unreachable");
                        return jSONObjectR5;
                    }
                    if (AbstractC2894ag3.b(sf1, PF1.b)) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                        if (AbstractC8011tn2.o("unverified")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "unverified");
                        return jSONObjectR4;
                    }
                    if (sf1 instanceof RF1) {
                        throw new C6288nN();
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "error");
                    return jSONObjectR3;
                }
                OF1 of2 = (OF1) sf1;
                str11 = of2.a;
                switch (str11.hashCode()) {
                    case -1625724613:
                        if (str11.equals("rate_limited")) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", "blocked_by_policy");
                            return jSONObjectR7;
                        }
                        break;
                    case -21437972:
                        if (str11.equals("blocked")) {
                            jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR8;
                            }
                            jSONObjectR8.put("_reason", "blocked_by_policy");
                            return jSONObjectR8;
                        }
                        break;
                    case 247578960:
                        if (str11.equals("room_closed")) {
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "nothing_to_do");
                            return jSONObjectR9;
                        }
                        break;
                    case 2112493609:
                        if (str11.equals("not_friends")) {
                            jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR10;
                            }
                            jSONObjectR10.put("_reason", "blocked_by_policy");
                            return jSONObjectR10;
                        }
                        break;
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of2.a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            }
            xu = xu3;
            charSequence = "needs_input";
            i = 0;
            if (c3971ei0 != null) {
            }
            if (c3971ei0 != null) {
                str = c8201uW1G.a;
            } else {
                str = c8201uW1G.a;
            }
            if (c3971ei0 != null) {
                str2 = c8201uW1G.b;
            } else {
                str2 = c8201uW1G.b;
            }
            strC = AbstractC5040ih3.c(str2);
            if (i != 0) {
                iB = XD.a(strJ, fw1, false, ((C5998mH1) i().e.O.getValue()).c(str));
            } else if (((C5998mH1) i().e.O.getValue()).c(str)) {
                iB = 6;
            } else {
                iB = XD.b(strJ);
            }
            if (iB != 1) {
                switch (AbstractC0094Ax.C(iB)) {
                    case 0:
                        break;
                    case 1:
                        strConcat = "Kya likhna hai?";
                        break;
                    case 2:
                        strConcat = "Message 500 akshar se lamba hai: chhota karo.";
                        break;
                    case 3:
                        strConcat = "Message me ajeeb characters hain: nahi bheja.";
                        break;
                    case 4:
                        strConcat = strC.concat(" dost nahi hain: message nahi jaata.");
                        break;
                    case 5:
                        strConcat = strC.concat(" block hain: message nahi jaata.");
                        break;
                    case 6:
                        strConcat = strC.concat(" dost nahi hain: game me text ke liye pehle screen se 'chat request' bhejni hogi. Emoji aur quick lines bina request ke chalti hain.");
                        break;
                    case 7:
                        strConcat = strC.concat(" ne chat request ka jawab abhi nahi diya: text tab tak nahi jaata.");
                        break;
                    case 8:
                        strConcat = strC.concat(" ne is game me text chat mana kiya hai.");
                        break;
                    case 9:
                        strConcat = "Koi game room nahi hai.";
                        break;
                    case 10:
                        strConcat = "Ye random group game hai (3-4 anjaan khiladi): isme text nahi jaata, sirf emoji aur quick lines. Message nahi gaya.";
                        break;
                    default:
                        throw new C6288nN();
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", strConcat, false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR;
            }
            strH = AbstractC1329Mu.h("play:", str);
            if (zOptBoolean) {
                K42 k46 = K42.a;
                ii1.R = this;
                ii1.S = strJ;
                ii1.T = fw1;
                ii1.U = str;
                ii1.V = strC;
                ii1.W = strH;
                ii1.X = i;
                ii1.a0 = 1;
                enumC = K42.a.c(strH, strJ, "play_message", 1500L, (24 & 16) != 0, ii1);
                xu2 = xu;
                if (enumC == xu2) {
                    return xu2;
                }
                str5 = str;
                objH = enumC;
                str6 = strH;
                ni2 = this;
            } else {
                xu2 = xu;
                str3 = str;
                str4 = strC;
                fw2 = fw1;
                f42 = null;
                ni1 = this;
            }
            if (f42 != F42.O) {
                if (f42 == F42.Q) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Abhi kuch bheja NAHI: Boss ne 'haan' nahi bola. Message pehle suna diya tha: \"", strJ, "\" -> ", str4, ". Unke saaf 'haan' ke baad hi dobara call karo."), false);
                    if (!AbstractC8011tn2.o(charSequence)) {
                        jSONObjectR2.put("_reason", charSequence);
                    }
                    return jSONObjectR2;
                }
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strH, strJ), true);
                }
                K42.o(K42.a, strH, strJ, true, 4);
                String strL2 = K42.l(f42);
                StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED - abhi kuch bheja NAHI. ", str4, " ko ye message jayega: \"", strJ, "\". Boss ko EK BAAR sunao aur poochho 'bhejun?'. Saaf 'haan' ke baad YAHI tool dobara call karo, same friend aur same text, confirmed=true. 'Nahi' bole to kuch mat karo.");
                sbN2.append(strL2);
                return AbstractC0094Ax.r("success", "message", sbN2.toString(), true);
            }
            ii1.R = ni1;
            ii1.S = strJ;
            ii1.T = fw2;
            ii1.U = str3;
            ii1.V = str4;
            ii1.W = strH;
            ii1.X = i;
            ii1.a0 = 2;
            i2 = i;
            objL = ni1.l(6000L, ii1);
            if (objL == xu2) {
                return xu2;
            }
            i3 = i2;
            str7 = strJ;
            str8 = str3;
            str9 = str4;
            objH = objL;
            jSONObject2 = (JSONObject) objH;
            if (jSONObject2 != null) {
                K42 k47 = K42.a;
                K42.n(strH, str7, false);
                return jSONObject2;
            }
            c5730lH1I = ni1.i();
            ii1.R = str7;
            ii1.S = str9;
            ii1.T = strH;
            ii1.U = null;
            ii1.V = null;
            ii1.W = null;
            ii1.X = i3;
            if (i3 != 0) {
                ii1.a0 = 3;
                objH = c5730lH1I.F(fw2.a, str7, ii1);
                if (objH == xu2) {
                    return xu2;
                }
                str10 = str7;
                sf1 = (SF1) objH;
                K42 k48 = K42.a;
                z = sf1 instanceof QF1;
                K42.n(strH, str10, z);
                if (z) {
                    boolean zOptBoolean4 = ((QF1) sf1).a.optBoolean("delivered", true);
                    if (i3 == 0) {
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
                }
                if (sf1 instanceof OF1) {
                    if (AbstractC2894ag3.b(sf1, PF1.a)) {
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("unreachable")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "unreachable");
                        return jSONObjectR5;
                    }
                    if (AbstractC2894ag3.b(sf1, PF1.b)) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                        if (AbstractC8011tn2.o("unverified")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "unverified");
                        return jSONObjectR4;
                    }
                    if (sf1 instanceof RF1) {
                        throw new C6288nN();
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "error");
                    return jSONObjectR3;
                }
                OF1 of3 = (OF1) sf1;
                str11 = of3.a;
                switch (str11.hashCode()) {
                    case -1625724613:
                        if (str11.equals("rate_limited")) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", "blocked_by_policy");
                            return jSONObjectR7;
                        }
                        break;
                    case -21437972:
                        if (str11.equals("blocked")) {
                            jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR8;
                            }
                            jSONObjectR8.put("_reason", "blocked_by_policy");
                            return jSONObjectR8;
                        }
                        break;
                    case 247578960:
                        if (str11.equals("room_closed")) {
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "nothing_to_do");
                            return jSONObjectR9;
                        }
                        break;
                    case 2112493609:
                        if (str11.equals("not_friends")) {
                            jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR10;
                            }
                            jSONObjectR10.put("_reason", "blocked_by_policy");
                            return jSONObjectR10;
                        }
                        break;
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of3.a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            }
            ii1.a0 = 4;
            objH = c5730lH1I.H(str8, str7, ii1);
            if (objH == xu2) {
                return xu2;
            }
            str10 = str7;
            sf1 = (SF1) objH;
            K42 k49 = K42.a;
            z = sf1 instanceof QF1;
            K42.n(strH, str10, z);
            if (z) {
                boolean zOptBoolean5 = ((QF1) sf1).a.optBoolean("delivered", true);
                if (i3 == 0) {
                }
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
            }
            if (sf1 instanceof OF1) {
                if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                    if (AbstractC8011tn2.o("unreachable")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put("_reason", "unreachable");
                    return jSONObjectR5;
                }
                if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "unverified");
                    return jSONObjectR4;
                }
                if (sf1 instanceof RF1) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "error");
                return jSONObjectR3;
            }
            OF1 of4 = (OF1) sf1;
            str11 = of4.a;
            switch (str11.hashCode()) {
                case -1625724613:
                    if (str11.equals("rate_limited")) {
                        jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR7;
                        }
                        jSONObjectR7.put("_reason", "blocked_by_policy");
                        return jSONObjectR7;
                    }
                    break;
                case -21437972:
                    if (str11.equals("blocked")) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", "blocked_by_policy");
                        return jSONObjectR8;
                    }
                    break;
                case 247578960:
                    if (str11.equals("room_closed")) {
                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("nothing_to_do")) {
                            return jSONObjectR9;
                        }
                        jSONObjectR9.put("_reason", "nothing_to_do");
                        return jSONObjectR9;
                    }
                    break;
                case 2112493609:
                    if (str11.equals("not_friends")) {
                        jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR10;
                        }
                        jSONObjectR10.put("_reason", "blocked_by_policy");
                        return jSONObjectR10;
                    }
                    break;
            }
            jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of4.a, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR6;
            }
            jSONObjectR6.put("_reason", "error");
            return jSONObjectR6;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    i3 = ii1.X;
                    strH = (String) ii1.T;
                    str9 = ii1.S;
                    str10 = (String) ii1.R;
                    Gg3.i(objH);
                    sf1 = (SF1) objH;
                    K42 k410 = K42.a;
                    z = sf1 instanceof QF1;
                    K42.n(strH, str10, z);
                    if (z) {
                        boolean zOptBoolean6 = ((QF1) sf1).a.optBoolean("delivered", true);
                        if (i3 == 0) {
                        }
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
                    }
                    if (sf1 instanceof OF1) {
                        if (AbstractC2894ag3.b(sf1, PF1.a)) {
                            jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                            if (AbstractC8011tn2.o("unreachable")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put("_reason", "unreachable");
                            return jSONObjectR5;
                        }
                        if (AbstractC2894ag3.b(sf1, PF1.b)) {
                            jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                            if (AbstractC8011tn2.o("unverified")) {
                                return jSONObjectR4;
                            }
                            jSONObjectR4.put("_reason", "unverified");
                            return jSONObjectR4;
                        }
                        if (sf1 instanceof RF1) {
                            throw new C6288nN();
                        }
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                        if (AbstractC8011tn2.o("error")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "error");
                        return jSONObjectR3;
                    }
                    OF1 of5 = (OF1) sf1;
                    str11 = of5.a;
                    switch (str11.hashCode()) {
                        case -1625724613:
                            if (str11.equals("rate_limited")) {
                                jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR7;
                                }
                                jSONObjectR7.put("_reason", "blocked_by_policy");
                                return jSONObjectR7;
                            }
                            break;
                        case -21437972:
                            if (str11.equals("blocked")) {
                                jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR8;
                                }
                                jSONObjectR8.put("_reason", "blocked_by_policy");
                                return jSONObjectR8;
                            }
                            break;
                        case 247578960:
                            if (str11.equals("room_closed")) {
                                jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                                if (AbstractC8011tn2.o("nothing_to_do")) {
                                    return jSONObjectR9;
                                }
                                jSONObjectR9.put("_reason", "nothing_to_do");
                                return jSONObjectR9;
                            }
                            break;
                        case 2112493609:
                            if (str11.equals("not_friends")) {
                                jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                                if (AbstractC8011tn2.o("blocked_by_policy")) {
                                    return jSONObjectR10;
                                }
                                jSONObjectR10.put("_reason", "blocked_by_policy");
                                return jSONObjectR10;
                            }
                            break;
                    }
                    jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of5.a, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR6;
                    }
                    jSONObjectR6.put("_reason", "error");
                    return jSONObjectR6;
                }
                if (i5 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3 = ii1.X;
                strH = (String) ii1.T;
                str9 = ii1.S;
                str10 = (String) ii1.R;
                Gg3.i(objH);
                sf1 = (SF1) objH;
                K42 k411 = K42.a;
                z = sf1 instanceof QF1;
                K42.n(strH, str10, z);
                if (z) {
                    boolean zOptBoolean7 = ((QF1) sf1).a.optBoolean("delivered", true);
                    if (i3 == 0 || zOptBoolean7) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
                    }
                    JSONObject jSONObjectR12 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message server pe hai; ", str9, " ka phone abhi juda nahi, app khulte hi unhe milega. Abhi padha nahi gaya."), true);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR12;
                    }
                    jSONObjectR12.put("_reason", "unverified");
                    return jSONObjectR12;
                }
                if (sf1 instanceof OF1) {
                    if (AbstractC2894ag3.b(sf1, PF1.a)) {
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("unreachable")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "unreachable");
                        return jSONObjectR5;
                    }
                    if (AbstractC2894ag3.b(sf1, PF1.b)) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                        if (AbstractC8011tn2.o("unverified")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "unverified");
                        return jSONObjectR4;
                    }
                    if (sf1 instanceof RF1) {
                        throw new C6288nN();
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "error");
                    return jSONObjectR3;
                }
                OF1 of6 = (OF1) sf1;
                str11 = of6.a;
                switch (str11.hashCode()) {
                    case -1625724613:
                        if (str11.equals("rate_limited")) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", "blocked_by_policy");
                            return jSONObjectR7;
                        }
                        break;
                    case -21437972:
                        if (str11.equals("blocked")) {
                            jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR8;
                            }
                            jSONObjectR8.put("_reason", "blocked_by_policy");
                            return jSONObjectR8;
                        }
                        break;
                    case 247578960:
                        if (str11.equals("room_closed")) {
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "nothing_to_do");
                            return jSONObjectR9;
                        }
                        break;
                    case 2112493609:
                        if (str11.equals("not_friends")) {
                            jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR10;
                            }
                            jSONObjectR10.put("_reason", "blocked_by_policy");
                            return jSONObjectR10;
                        }
                        break;
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of6.a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            }
            i3 = ii1.X;
            String str14 = ii1.W;
            String str15 = ii1.V;
            str8 = ii1.U;
            fw2 = (FW1) ii1.T;
            str7 = ii1.S;
            ni1 = (NI1) ii1.R;
            Gg3.i(objH);
            xu2 = xu3;
            strH = str14;
            str9 = str15;
            jSONObject2 = (JSONObject) objH;
            if (jSONObject2 != null) {
                K42 k412 = K42.a;
                K42.n(strH, str7, false);
                return jSONObject2;
            }
            c5730lH1I = ni1.i();
            ii1.R = str7;
            ii1.S = str9;
            ii1.T = strH;
            ii1.U = null;
            ii1.V = null;
            ii1.W = null;
            ii1.X = i3;
            if (i3 != 0) {
                ii1.a0 = 3;
                objH = c5730lH1I.F(fw2.a, str7, ii1);
                if (objH == xu2) {
                    return xu2;
                }
                str10 = str7;
                sf1 = (SF1) objH;
                K42 k413 = K42.a;
                z = sf1 instanceof QF1;
                K42.n(strH, str10, z);
                if (z) {
                    boolean zOptBoolean8 = ((QF1) sf1).a.optBoolean("delivered", true);
                    if (i3 == 0) {
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
                }
                if (sf1 instanceof OF1) {
                    if (AbstractC2894ag3.b(sf1, PF1.a)) {
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("unreachable")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "unreachable");
                        return jSONObjectR5;
                    }
                    if (AbstractC2894ag3.b(sf1, PF1.b)) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                        if (AbstractC8011tn2.o("unverified")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "unverified");
                        return jSONObjectR4;
                    }
                    if (sf1 instanceof RF1) {
                        throw new C6288nN();
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "error");
                    return jSONObjectR3;
                }
                OF1 of7 = (OF1) sf1;
                str11 = of7.a;
                switch (str11.hashCode()) {
                    case -1625724613:
                        if (str11.equals("rate_limited")) {
                            jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", "blocked_by_policy");
                            return jSONObjectR7;
                        }
                        break;
                    case -21437972:
                        if (str11.equals("blocked")) {
                            jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR8;
                            }
                            jSONObjectR8.put("_reason", "blocked_by_policy");
                            return jSONObjectR8;
                        }
                        break;
                    case 247578960:
                        if (str11.equals("room_closed")) {
                            jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                            if (AbstractC8011tn2.o("nothing_to_do")) {
                                return jSONObjectR9;
                            }
                            jSONObjectR9.put("_reason", "nothing_to_do");
                            return jSONObjectR9;
                        }
                        break;
                    case 2112493609:
                        if (str11.equals("not_friends")) {
                            jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                            if (AbstractC8011tn2.o("blocked_by_policy")) {
                                return jSONObjectR10;
                            }
                            jSONObjectR10.put("_reason", "blocked_by_policy");
                            return jSONObjectR10;
                        }
                        break;
                }
                jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of7.a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "error");
                return jSONObjectR6;
            }
            ii1.a0 = 4;
            objH = c5730lH1I.H(str8, str7, ii1);
            if (objH == xu2) {
                return xu2;
            }
            str10 = str7;
            sf1 = (SF1) objH;
            K42 k414 = K42.a;
            z = sf1 instanceof QF1;
            K42.n(strH, str10, z);
            if (z) {
                boolean zOptBoolean9 = ((QF1) sf1).a.optBoolean("delivered", true);
                if (i3 == 0) {
                }
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
            }
            if (sf1 instanceof OF1) {
                if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                    if (AbstractC8011tn2.o("unreachable")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put("_reason", "unreachable");
                    return jSONObjectR5;
                }
                if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "unverified");
                    return jSONObjectR4;
                }
                if (sf1 instanceof RF1) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "error");
                return jSONObjectR3;
            }
            OF1 of8 = (OF1) sf1;
            str11 = of8.a;
            switch (str11.hashCode()) {
                case -1625724613:
                    if (str11.equals("rate_limited")) {
                        jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR7;
                        }
                        jSONObjectR7.put("_reason", "blocked_by_policy");
                        return jSONObjectR7;
                    }
                    break;
                case -21437972:
                    if (str11.equals("blocked")) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", "blocked_by_policy");
                        return jSONObjectR8;
                    }
                    break;
                case 247578960:
                    if (str11.equals("room_closed")) {
                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("nothing_to_do")) {
                            return jSONObjectR9;
                        }
                        jSONObjectR9.put("_reason", "nothing_to_do");
                        return jSONObjectR9;
                    }
                    break;
                case 2112493609:
                    if (str11.equals("not_friends")) {
                        jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR10;
                        }
                        jSONObjectR10.put("_reason", "blocked_by_policy");
                        return jSONObjectR10;
                    }
                    break;
            }
            jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of8.a, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR6;
            }
            jSONObjectR6.put("_reason", "error");
            return jSONObjectR6;
        }
        i = ii1.X;
        str6 = ii1.W;
        strC = ii1.V;
        str5 = ii1.U;
        fw1 = (FW1) ii1.T;
        strJ = ii1.S;
        NI1 ni3 = (NI1) ii1.R;
        Gg3.i(objH);
        charSequence = "needs_input";
        xu2 = xu3;
        ni2 = ni3;
        f42 = (F42) objH;
        str4 = strC;
        ni1 = ni2;
        strH = str6;
        str3 = str5;
        fw2 = fw1;
        if (f42 != F42.O) {
            if (f42 == F42.Q) {
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Abhi kuch bheja NAHI: Boss ne 'haan' nahi bola. Message pehle suna diya tha: \"", strJ, "\" -> ", str4, ". Unke saaf 'haan' ke baad hi dobara call karo."), false);
                if (!AbstractC8011tn2.o(charSequence)) {
                    jSONObjectR2.put("_reason", charSequence);
                }
                return jSONObjectR2;
            }
            if (f42 == F42.P) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, strH, strJ), true);
            }
            K42.o(K42.a, strH, strJ, true, 4);
            String strL3 = K42.l(f42);
            StringBuilder sbN3 = AbstractC0094Ax.n("CONFIRM_REQUIRED - abhi kuch bheja NAHI. ", str4, " ko ye message jayega: \"", strJ, "\". Boss ko EK BAAR sunao aur poochho 'bhejun?'. Saaf 'haan' ke baad YAHI tool dobara call karo, same friend aur same text, confirmed=true. 'Nahi' bole to kuch mat karo.");
            sbN3.append(strL3);
            return AbstractC0094Ax.r("success", "message", sbN3.toString(), true);
        }
        ii1.R = ni1;
        ii1.S = strJ;
        ii1.T = fw2;
        ii1.U = str3;
        ii1.V = str4;
        ii1.W = strH;
        ii1.X = i;
        ii1.a0 = 2;
        i2 = i;
        objL = ni1.l(6000L, ii1);
        if (objL == xu2) {
            return xu2;
        }
        i3 = i2;
        str7 = strJ;
        str8 = str3;
        str9 = str4;
        objH = objL;
        jSONObject2 = (JSONObject) objH;
        if (jSONObject2 != null) {
            K42 k415 = K42.a;
            K42.n(strH, str7, false);
            return jSONObject2;
        }
        c5730lH1I = ni1.i();
        ii1.R = str7;
        ii1.S = str9;
        ii1.T = strH;
        ii1.U = null;
        ii1.V = null;
        ii1.W = null;
        ii1.X = i3;
        if (i3 != 0) {
            ii1.a0 = 3;
            objH = c5730lH1I.F(fw2.a, str7, ii1);
            if (objH == xu2) {
                return xu2;
            }
            str10 = str7;
            sf1 = (SF1) objH;
            K42 k416 = K42.a;
            z = sf1 instanceof QF1;
            K42.n(strH, str10, z);
            if (z) {
                boolean zOptBoolean10 = ((QF1) sf1).a.optBoolean("delivered", true);
                if (i3 == 0) {
                }
                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
            }
            if (sf1 instanceof OF1) {
                if (AbstractC2894ag3.b(sf1, PF1.a)) {
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                    if (AbstractC8011tn2.o("unreachable")) {
                        return jSONObjectR5;
                    }
                    jSONObjectR5.put("_reason", "unreachable");
                    return jSONObjectR5;
                }
                if (AbstractC2894ag3.b(sf1, PF1.b)) {
                    jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                    if (AbstractC8011tn2.o("unverified")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "unverified");
                    return jSONObjectR4;
                }
                if (sf1 instanceof RF1) {
                    throw new C6288nN();
                }
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
                if (AbstractC8011tn2.o("error")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "error");
                return jSONObjectR3;
            }
            OF1 of9 = (OF1) sf1;
            str11 = of9.a;
            switch (str11.hashCode()) {
                case -1625724613:
                    if (str11.equals("rate_limited")) {
                        jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR7;
                        }
                        jSONObjectR7.put("_reason", "blocked_by_policy");
                        return jSONObjectR7;
                    }
                    break;
                case -21437972:
                    if (str11.equals("blocked")) {
                        jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR8;
                        }
                        jSONObjectR8.put("_reason", "blocked_by_policy");
                        return jSONObjectR8;
                    }
                    break;
                case 247578960:
                    if (str11.equals("room_closed")) {
                        jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                        if (AbstractC8011tn2.o("nothing_to_do")) {
                            return jSONObjectR9;
                        }
                        jSONObjectR9.put("_reason", "nothing_to_do");
                        return jSONObjectR9;
                    }
                    break;
                case 2112493609:
                    if (str11.equals("not_friends")) {
                        jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                        if (AbstractC8011tn2.o("blocked_by_policy")) {
                            return jSONObjectR10;
                        }
                        jSONObjectR10.put("_reason", "blocked_by_policy");
                        return jSONObjectR10;
                    }
                    break;
            }
            jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of9.a, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR6;
            }
            jSONObjectR6.put("_reason", "error");
            return jSONObjectR6;
        }
        ii1.a0 = 4;
        objH = c5730lH1I.H(str8, str7, ii1);
        if (objH == xu2) {
            return xu2;
        }
        str10 = str7;
        sf1 = (SF1) objH;
        K42 k417 = K42.a;
        z = sf1 instanceof QF1;
        K42.n(strH, str10, z);
        if (z) {
            boolean zOptBoolean11 = ((QF1) sf1).a.optBoolean("delivered", true);
            if (i3 == 0) {
            }
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message ", str9, " ko pahunch gaya."), true);
        }
        if (sf1 instanceof OF1) {
            if (AbstractC2894ag3.b(sf1, PF1.a)) {
                jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Games server se jud nahi paaye: message nahi gaya.", false);
                if (AbstractC8011tn2.o("unreachable")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "unreachable");
                return jSONObjectR5;
            }
            if (AbstractC2894ag3.b(sf1, PF1.b)) {
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Message bheja par server ka jawab nahi aaya: gaya ya nahi, pakka nahi.", false);
                if (AbstractC8011tn2.o("unverified")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "unverified");
                return jSONObjectR4;
            }
            if (sf1 instanceof RF1) {
                throw new C6288nN();
            }
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Message nahi gaya (", ((RF1) sf1).a, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "error");
            return jSONObjectR3;
        }
        OF1 of10 = (OF1) sf1;
        str11 = of10.a;
        switch (str11.hashCode()) {
            case -1625724613:
                if (str11.equals("rate_limited")) {
                    jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Bahut jaldi jaldi messages: ye nahi gaya, thodi der baad.", false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR7;
                    }
                    jSONObjectR7.put("_reason", "blocked_by_policy");
                    return jSONObjectR7;
                }
                break;
            case -21437972:
                if (str11.equals("blocked")) {
                    jSONObjectR8 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " block hain: message nahi gaya."), false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR8;
                    }
                    jSONObjectR8.put("_reason", "blocked_by_policy");
                    return jSONObjectR8;
                }
                break;
            case 247578960:
                if (str11.equals("room_closed")) {
                    jSONObjectR9 = AbstractC0094Ax.r("success", "message", "Game ka chat band ho chuka: message nahi gaya.", false);
                    if (AbstractC8011tn2.o("nothing_to_do")) {
                        return jSONObjectR9;
                    }
                    jSONObjectR9.put("_reason", "nothing_to_do");
                    return jSONObjectR9;
                }
                break;
            case 2112493609:
                if (str11.equals("not_friends")) {
                    jSONObjectR10 = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str9, " ab dost nahi hain (ya game chat band hai): message nahi gaya."), false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR10;
                    }
                    jSONObjectR10.put("_reason", "blocked_by_policy");
                    return jSONObjectR10;
                }
                break;
        }
        jSONObjectR6 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Message nahi gaya ("), of10.a, ")."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR6;
        }
        jSONObjectR6.put("_reason", "error");
        return jSONObjectR6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(long j, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        JI1 ji1;
        NI1 ni1;
        JSONObject jSONObjectR;
        if (interfaceC4174fU instanceof JI1) {
            ji1 = (JI1) interfaceC4174fU;
            int i = ji1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                ji1.U = i - Integer.MIN_VALUE;
            } else {
                ji1 = new JI1(this, interfaceC4174fU);
            }
        } else {
            ji1 = new JI1(this, interfaceC4174fU);
        }
        Object objQ = ji1.S;
        XU xu = XU.O;
        int i2 = ji1.U;
        if (i2 == 0) {
            Gg3.i(objQ);
            if (((HF1) i().c.O.getValue()).a == 6) {
                return null;
            }
            i().t("voice");
            LI1 li1 = new LI1(this, null);
            ji1.R = this;
            ji1.U = 1;
            objQ = AbstractC6885pb3.q(j, li1, ji1);
            if (objQ == xu) {
                return xu;
            }
            ni1 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ni1 = ji1.R;
            Gg3.i(objQ);
        }
        if (((HF1) objQ) != null) {
            return null;
        }
        HF1 hf1 = (HF1) ni1.i().c.O.getValue();
        int iC = AbstractC0094Ax.C(hf1.a);
        if (iC == 1) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Dost ke saath games licence walon ke liye hain: is phone pe licence active nahi.", false);
            if (!AbstractC8011tn2.o("unlicensed")) {
                jSONObjectR.put("_reason", "unlicensed");
            }
        } else if (iC == 7) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Boss ki games ID abhi doosre phone pe khuli hai, isliye yahan se kuch nahi gaya. Games page pe 'Phir se try karo'.", false);
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObjectR.put("_reason", "blocked_by_policy");
            }
        } else if (iC != 8) {
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Games server se abhi jud nahi paaye: kuch nahi gaya. Internet dekh ke dobara.", false);
            if (!AbstractC8011tn2.o("unreachable")) {
                jSONObjectR.put("_reason", "unreachable");
            }
        } else {
            jSONObjectR = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Games server ne mana kiya ("), hf1.c, "). Kuch nahi gaya."), false);
            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                jSONObjectR.put("_reason", "blocked_by_policy");
            }
        }
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006b  */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0079 -> B:23:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(java.lang.String r9, defpackage.InterfaceC4174fU r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.MI1
            if (r0 == 0) goto L13
            r0 = r10
            MI1 r0 = (defpackage.MI1) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            MI1 r0 = new MI1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r9 = r0.T
            int r2 = r0.S
            rE0 r4 = r0.R
            defpackage.Gg3.i(r10)
            goto L7c
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            defpackage.Gg3.i(r10)
            rE0 r10 = com.getmaya.android.MainActivity.n0
            java.lang.String r2 = "play_match/"
            java.lang.String r9 = r2.concat(r9)
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L4a
            Yl2 r2 = com.getmaya.android.MainActivity.p0
            r2.i(r9)
            goto L62
        L4a:
            android.content.Context r2 = r8.a     // Catch: java.lang.Throwable -> L62
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Throwable -> L62
            android.content.Context r5 = r8.a     // Catch: java.lang.Throwable -> L62
            java.lang.Class<com.getmaya.android.MainActivity> r6 = com.getmaya.android.MainActivity.class
            r4.<init>(r5, r6)     // Catch: java.lang.Throwable -> L62
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r4.addFlags(r5)     // Catch: java.lang.Throwable -> L62
            java.lang.String r5 = "open_route"
            r4.putExtra(r5, r9)     // Catch: java.lang.Throwable -> L62
            r2.startActivity(r4)     // Catch: java.lang.Throwable -> L62
        L62:
            r9 = 30
            r2 = 0
            r4 = r10
            r7 = r2
            r2 = r9
            r9 = r7
        L69:
            if (r9 >= r2) goto L92
            r0.R = r4
            r0.S = r2
            r0.T = r9
            r0.W = r3
            r5 = 100
            java.lang.Object r10 = defpackage.R03.b(r5, r0)
            if (r10 != r1) goto L7c
            return r1
        L7c:
            r4.getClass()
            boolean r10 = com.getmaya.android.MainActivity.o0
            if (r10 == 0) goto L90
            java.lang.String r10 = com.getmaya.android.MainActivity.r0
            java.lang.String r5 = "play_match/{game}"
            boolean r10 = defpackage.AbstractC2894ag3.b(r10, r5)
            if (r10 == 0) goto L90
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        L90:
            int r9 = r9 + r3
            goto L69
        L92:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.NI1.m(java.lang.String, fU):java.lang.Object");
    }
}
