package defpackage;

import android.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class DK extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C8179uR S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ HK V;
    public final /* synthetic */ C3064bK W;
    public final /* synthetic */ String X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DK(HK hk, C3064bK c3064bK, String str, boolean z, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = hk;
        this.W = c3064bK;
        this.X = str;
        this.Y = z;
        this.Z = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((DK) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        DK dk = new DK(this.V, this.W, this.X, this.Y, this.Z, interfaceC4174fU);
        dk.U = obj;
        return dk;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x024f  */
    /* JADX WARN: Code duplicated, block: B:145:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:209:0x0438  */
    /* JADX WARN: Code duplicated, block: B:211:0x047a  */
    /* JADX WARN: Code duplicated, block: B:212:0x047e  */
    /* JADX WARN: Code duplicated, block: B:220:0x0499  */
    /* JADX WARN: Code duplicated, block: B:224:0x049f A[LOOP:0: B:207:0x0432->B:224:0x049f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:229:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:231:0x0505  */
    /* JADX WARN: Code duplicated, block: B:232:0x0508  */
    /* JADX WARN: Code duplicated, block: B:236:0x0518 A[Catch: all -> 0x051d, TRY_LEAVE, TryCatch #6 {all -> 0x051d, blocks: (B:234:0x050b, B:236:0x0518), top: B:318:0x050b }] */
    /* JADX WARN: Code duplicated, block: B:240:0x051f  */
    /* JADX WARN: Code duplicated, block: B:244:0x052c  */
    /* JADX WARN: Code duplicated, block: B:247:0x0531  */
    /* JADX WARN: Code duplicated, block: B:250:0x053a  */
    /* JADX WARN: Code duplicated, block: B:252:0x053d  */
    /* JADX WARN: Code duplicated, block: B:255:0x0554  */
    /* JADX WARN: Code duplicated, block: B:256:0x0558  */
    /* JADX WARN: Code duplicated, block: B:264:0x0573  */
    /* JADX WARN: Code duplicated, block: B:268:0x057c  */
    /* JADX WARN: Code duplicated, block: B:270:0x0591  */
    /* JADX WARN: Code duplicated, block: B:273:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:276:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:277:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:285:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:286:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:290:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:292:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:293:0x061f  */
    /* JADX WARN: Code duplicated, block: B:296:0x064b  */
    /* JADX WARN: Code duplicated, block: B:298:0x065d  */
    /* JADX WARN: Code duplicated, block: B:306:0x05d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:0x055b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x050b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x0481 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00d0  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        Object objA;
        C8179uR c8179uR;
        String str;
        String strI;
        boolean z;
        Object nu1;
        String str2;
        Object nu2;
        Object c5740lK;
        String str3;
        String str4;
        String str5;
        C8537vl0 c8537vl0;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object nu3;
        String str11;
        JSONArray jSONArray;
        String str12;
        String str13;
        LinkedHashMap linkedHashMap;
        String str14;
        String str15;
        JSONObject jSONObjectPut;
        AbstractC4788hl0 abstractC4788hl0G;
        C4520gl0 c4520gl0;
        Object nu4;
        String str16;
        String strH;
        JSONArray jSONArray2;
        AbstractC4788hl0 abstractC4788hl0G2;
        C4520gl0 c4520gl1;
        Object nu5;
        Object obj2;
        JSONObject jSONObject;
        String strOptString;
        String str17;
        AbstractC4788hl0 abstractC4788hl0G3;
        AbstractC4788hl0 abstractC4788hl0C;
        C4520gl0 c4520gl2;
        Object nu6;
        String str18;
        JSONObject jSONObjectOptJSONObject;
        LinkedHashMap linkedHashMap2;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        AbstractC4788hl0 abstractC4788hl0G4;
        C4520gl0 c4520gl3;
        Object nu7;
        String str24;
        String str25;
        Object nu8;
        XU xu = XU.O;
        int i = this.T;
        HK hk = this.V;
        if (i == 0) {
            Gg3.i(obj);
            WU wu = (WU) this.U;
            C8179uR c8179uRI = C8179uR.c.I(hk.a);
            this.U = wu;
            this.S = c8179uRI;
            this.T = 1;
            objA = c8179uRI.a("github", this);
            if (objA == xu) {
                return xu;
            }
            c8179uR = c8179uRI;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8179uR = this.S;
            Gg3.i(obj);
            objA = obj;
        }
        String str26 = (String) objA;
        if (str26 == null) {
            return new C8151uK("GitHub connect nahi hai — Settings → Connectors me GitHub jod do.");
        }
        C8447vR c8447vRB = c8179uR.a.b("github");
        if (c8447vRB == null || (str = c8447vRB.e) == null || !(!AbstractC8011tn2.o(str))) {
            str = null;
        }
        String str27 = str == null ? "" : str;
        C8537vl0 c8537vl1 = new C8537vl0(str26);
        hk.getClass();
        C8179uR c8179uRI2 = C8179uR.c.I(hk.a);
        String strF = c8179uRI2.f("github", "commit_name");
        if (strF == null) {
            strF = "";
        }
        String strF2 = c8179uRI2.f("github", "commit_email");
        if (strF2 == null) {
            strF2 = "";
        }
        C6812pK c6812pK = (AbstractC8011tn2.o(strF) || AbstractC8011tn2.o(strF2)) ? null : new C6812pK(strF, strF2);
        if (c6812pK == null) {
            AbstractC4788hl0 abstractC4788hl0C2 = c8537vl1.c("/user", "application/vnd.github+json");
            C4520gl0 c4520gl4 = abstractC4788hl0C2 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0C2 : null;
            if (c4520gl4 == null || (str25 = c4520gl4.a) == null) {
                c6812pK = null;
            } else {
                try {
                    nu8 = new JSONObject(str25);
                } catch (Throwable th) {
                    nu8 = new NU1(th);
                }
                if (nu8 instanceof NU1) {
                    nu8 = null;
                }
                JSONObject jSONObject2 = (JSONObject) nu8;
                if (jSONObject2 == null) {
                    c6812pK = null;
                } else {
                    String strJ = AbstractC0094Ax.j("login", jSONObject2);
                    if (AbstractC8011tn2.o(strJ)) {
                        c6812pK = null;
                    } else {
                        long jOptLong = jSONObject2.optLong("id");
                        String strJ2 = AbstractC0094Ax.j("email", jSONObject2);
                        if (!AbstractC5868ln2.y(strJ2, '@')) {
                            strJ2 = null;
                        }
                        if (strJ2 == null) {
                            strJ2 = jOptLong > 0 ? jOptLong + "+" + strJ + "@users.noreply.github.com" : strJ.concat("@users.noreply.github.com");
                        }
                        String strJ3 = AbstractC0094Ax.j("name", jSONObject2);
                        if (!AbstractC8011tn2.o(strJ3)) {
                            strJ = strJ3;
                        }
                        c6812pK = new C6812pK(strJ, strJ2);
                    }
                }
            }
            if (c6812pK == null) {
                return new C8419vK();
            }
            String str28 = c6812pK.a;
            String str29 = c6812pK.b;
            hk.i(str28, str29);
            StringBuilder sb = new StringBuilder("Commit ke liye naam-email tumne kabhi set nahi kiya tha, to main tumhare GitHub account se le liya: ");
            sb.append(str28);
            strI = AbstractC1329Mu.i(" <", str29, ">. Badalna ho to `set_git_identity` bol dena.", sb);
        } else {
            strI = "";
        }
        C3064bK c3064bK = this.W;
        String str30 = c3064bK.a;
        C4410gM c4410gM = hk.b;
        LinkedHashMap linkedHashMapS = c4410gM.s(str30);
        if (linkedHashMapS.isEmpty()) {
            return new C8151uK("Project khaali hai, push karne ko kuch nahi.");
        }
        C0432Ed1 c0432Ed1 = C8537vl0.b;
        String str31 = this.X;
        if (AbstractC8011tn2.o(str31)) {
            str31 = c3064bK.a;
        }
        String strG = C0675Gm0.G(str31, str27);
        AbstractC4788hl0 abstractC4788hl0C3 = c8537vl1.c("/repos/" + strG, "application/vnd.github+json");
        String str32 = strI;
        if (abstractC4788hl0C3 instanceof C4520gl0) {
            z = false;
        } else {
            if (abstractC4788hl0C3 instanceof C4252fl0) {
                return new C8151uK("Internet nahi mil raha — push abhi nahi ho payega.");
            }
            JSONObject jSONObjectPut2 = new JSONObject().put("name", AbstractC5868ln2.j0(strG, '/', strG)).put("private", this.Y).put("description", AbstractC5868ln2.p0(300, c3064bK.c)).put("auto_init", false);
            String strL0 = AbstractC5868ln2.l0(strG, '/', strG);
            AbstractC4788hl0 abstractC4788hl0G5 = c8537vl1.g("POST", strL0.equalsIgnoreCase(str27) ? "/user/repos" : AbstractC6079mb1.e("/orgs/", strL0, "/repos"), jSONObjectPut2.toString());
            if (!(abstractC4788hl0G5 instanceof C4520gl0)) {
                return new C8151uK(AbstractC1258Mc0.j("Repo '", strG, "' na mila aur ban bhi nahi paaya — ", HK.b(hk, abstractC4788hl0G5)));
            }
            z = true;
        }
        AbstractC4788hl0 abstractC4788hl0C4 = c8537vl1.c("/repos/" + strG, "application/vnd.github+json");
        C4520gl0 c4520gl5 = abstractC4788hl0C4 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0C4 : null;
        if (c4520gl5 != null) {
            try {
                nu1 = new JSONObject(c4520gl5.a).optString("default_branch");
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            str2 = (String) nu1;
            if (str2 == null) {
                str2 = "main";
            } else {
                if (!(!AbstractC8011tn2.o(str2))) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "main";
                }
            }
        } else {
            str2 = "main";
        }
        String str33 = str2;
        C0432Ed1 c0432Ed2 = C8537vl0.b;
        AbstractC4788hl0 abstractC4788hl0C5 = c8537vl1.c(AbstractC1258Mc0.j("/repos/", strG, "/git/ref/heads/", C0675Gm0.z(str33)), "application/vnd.github+json");
        boolean z2 = abstractC4788hl0C5 instanceof C4520gl0;
        boolean z3 = z;
        C6544oK c6544oK = C6544oK.a;
        C6008mK c6008mK = C6008mK.a;
        if (z2) {
            try {
                JSONObject jSONObjectOptJSONObject2 = new JSONObject(((C4520gl0) abstractC4788hl0C5).a).optJSONObject("object");
                nu2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("sha") : null;
            } catch (Throwable th3) {
                nu2 = new NU1(th3);
            }
            if (nu2 instanceof NU1) {
                nu2 = null;
            }
            String str34 = (String) nu2;
            if (str34 == null) {
                str34 = "";
            }
            if (AbstractC8011tn2.o(str34)) {
                c5740lK = c6544oK;
            } else {
                c5740lK = new C5740lK(str34);
            }
        } else if (abstractC4788hl0C5 instanceof C4252fl0) {
            c5740lK = new C6276nK();
        } else {
            if (!(abstractC4788hl0C5 instanceof C3984el0)) {
                throw new C6288nN();
            }
            if (((C3984el0) abstractC4788hl0C5).a == 409) {
                c5740lK = c6008mK;
            } else {
                c5740lK = c6544oK;
            }
        }
        boolean z4 = c5740lK instanceof C5740lK;
        String str35 = "POST";
        String str36 = "committer";
        String str37 = "'";
        String str38 = "author";
        String str39 = "content";
        String str40 = "message";
        String str41 = c3064bK.b;
        String str42 = c6812pK.b;
        String str43 = c6812pK.a;
        if (!z4) {
            if (!c5740lK.equals(c6544oK)) {
                if (c5740lK instanceof C6276nK) {
                    return new C8151uK("Internet nahi mil raha — push abhi nahi ho payega.");
                }
                if (c5740lK.equals(c6008mK)) {
                    Set set = XJ.a;
                    String strE = XJ.e(AbstractC6552oM.q0(linkedHashMapS.keySet()));
                    if ((strE == null && (strE = (String) AbstractC6552oM.J(linkedHashMapS.keySet())) == null) || (str10 = (String) linkedHashMapS.get(strE)) == null) {
                        str3 = "Maya se: ";
                        str4 = r10;
                        str5 = "sha";
                        c8537vl0 = c8537vl1;
                        str6 = "/repos/";
                        str11 = null;
                        str7 = str43;
                        str8 = strG;
                    } else {
                        str4 = r10;
                        JSONObject jSONObjectA = AbstractC0094Ax.A("name", str43, str4, str42);
                        JSONObject jSONObject3 = new JSONObject();
                        str7 = str43;
                        StringBuilder sb2 = new StringBuilder("Maya se: ");
                        sb2.append(str41);
                        str3 = "Maya se: ";
                        sb2.append(" (pehli commit)");
                        JSONObject jSONObjectPut3 = jSONObject3.put("message", sb2.toString()).put("content", Base64.encodeToString(str10.getBytes(SD.a), 2)).put("branch", str33).put("author", jSONObjectA).put("committer", jSONObjectA);
                        C0432Ed1 c0432Ed3 = C8537vl0.b;
                        str6 = "/repos/";
                        str8 = strG;
                        c8537vl0 = c8537vl1;
                        AbstractC4788hl0 abstractC4788hl0G6 = c8537vl0.g("PUT", AbstractC1258Mc0.j(str6, str8, "/contents/", C0675Gm0.A(strE)), jSONObjectPut3.toString());
                        C4520gl0 c4520gl6 = abstractC4788hl0G6 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0G6 : null;
                        if (c4520gl6 != null) {
                            try {
                                JSONObject jSONObjectOptJSONObject3 = new JSONObject(c4520gl6.a).optJSONObject("commit");
                                if (jSONObjectOptJSONObject3 != null) {
                                    str5 = "sha";
                                    try {
                                        nu3 = jSONObjectOptJSONObject3.optString(str5);
                                    } catch (Throwable th4) {
                                        th = th4;
                                        nu3 = new NU1(th);
                                    }
                                } else {
                                    str5 = "sha";
                                    nu3 = null;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str5 = "sha";
                            }
                            if (nu3 instanceof NU1) {
                                nu3 = null;
                            }
                            str11 = (String) nu3;
                            if (str11 == null || !(!AbstractC8011tn2.o(str11))) {
                            }
                        } else {
                            str5 = "sha";
                        }
                        str11 = null;
                    }
                    if (str11 == null) {
                        return new C8151uK(AbstractC6079mb1.e(str37, str8, "' repo bilkul khaali hai aur GitHub ne isme pehli commit banane se mana kar diya. github.com pe is repo me ek README add kar do (ek click lagta hai), phir main push kar dungi."));
                    }
                }
                jSONArray = new JSONArray();
                for (Map.Entry entry : linkedHashMapS.entrySet()) {
                    linkedHashMap2 = linkedHashMapS;
                    str19 = (String) entry.getKey();
                    String str44 = (String) entry.getValue();
                    str20 = str38;
                    String strE2 = AbstractC6079mb1.e(str6, str8, "/git/blobs");
                    str21 = str40;
                    str22 = str39;
                    String string = new JSONObject().put(str39, str44).put("encoding", "utf-8").toString();
                    str23 = str35;
                    abstractC4788hl0G4 = c8537vl0.g(str23, strE2, string);
                    if (abstractC4788hl0G4 instanceof C4520gl0) {
                        c4520gl3 = (C4520gl0) abstractC4788hl0G4;
                    } else {
                        c4520gl3 = null;
                    }
                    if (c4520gl3 != null) {
                        try {
                            nu7 = new JSONObject(c4520gl3.a).optString(str5);
                        } catch (Throwable th6) {
                            nu7 = new NU1(th6);
                        }
                        if (nu7 instanceof NU1) {
                            nu7 = null;
                        }
                        str24 = (String) nu7;
                        if (str24 != null) {
                            jSONArray.put(AbstractC0094Ax.A("path", str19, "mode", "100644").put("type", "blob").put(str5, str24));
                            str41 = str41;
                            str38 = str20;
                            str40 = str21;
                            linkedHashMapS = linkedHashMap2;
                            str35 = str23;
                            str39 = str22;
                        }
                    }
                    return new C8151uK(AbstractC1258Mc0.j(str37, str19, "' upload nahi hui — ", HK.b(hk, abstractC4788hl0G4)));
                }
                str12 = str38;
                str13 = str40;
                linkedHashMap = linkedHashMapS;
                str14 = str35;
                str15 = str41;
                jSONObjectPut = new JSONObject().put("tree", jSONArray);
                if (str9 != null) {
                    abstractC4788hl0C = c8537vl0.c(AbstractC1258Mc0.j(str6, str8, "/git/commits/", str9), "application/vnd.github+json");
                    if (abstractC4788hl0C instanceof C4520gl0) {
                        c4520gl2 = (C4520gl0) abstractC4788hl0C;
                    } else {
                        c4520gl2 = null;
                    }
                    if (c4520gl2 != null) {
                        try {
                            jSONObjectOptJSONObject = new JSONObject(c4520gl2.a).optJSONObject("tree");
                            if (jSONObjectOptJSONObject != null) {
                                nu6 = jSONObjectOptJSONObject.optString(str5);
                            } else {
                                nu6 = null;
                            }
                        } catch (Throwable th7) {
                            nu6 = new NU1(th7);
                        }
                        if (nu6 instanceof NU1) {
                            nu6 = null;
                        }
                        str18 = (String) nu6;
                        if (str18 != null || !(!AbstractC8011tn2.o(str18))) {
                            str18 = null;
                        }
                    } else {
                        str18 = null;
                    }
                    if (str18 != null) {
                        jSONObjectPut.put("base_tree", str18);
                    }
                }
                abstractC4788hl0G = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/trees"), jSONObjectPut.toString());
                if (abstractC4788hl0G instanceof C4520gl0) {
                    c4520gl0 = (C4520gl0) abstractC4788hl0G;
                } else {
                    c4520gl0 = null;
                }
                if (c4520gl0 != null) {
                    try {
                        nu4 = new JSONObject(c4520gl0.a).optString(str5);
                    } catch (Throwable th8) {
                        nu4 = new NU1(th8);
                    }
                    if (nu4 instanceof NU1) {
                        nu4 = null;
                    }
                    str16 = (String) nu4;
                    if (str16 != null) {
                        JSONObject jSONObjectA2 = AbstractC0094Ax.A("name", str7, str4, str42);
                        JSONObject jSONObject4 = new JSONObject();
                        strH = this.Z;
                        if (AbstractC8011tn2.o(strH)) {
                            strH = AbstractC1329Mu.h(str3, str15);
                        }
                        JSONObject jSONObjectPut4 = jSONObject4.put(str13, strH).put("tree", str16).put(str12, jSONObjectA2).put(str36, jSONObjectA2);
                        jSONArray2 = new JSONArray();
                        if (str9 != null) {
                            jSONArray2.put(str9);
                        }
                        abstractC4788hl0G2 = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/commits"), jSONObjectPut4.put("parents", jSONArray2).toString());
                        if (abstractC4788hl0G2 instanceof C4520gl0) {
                            c4520gl1 = (C4520gl0) abstractC4788hl0G2;
                        } else {
                            c4520gl1 = null;
                        }
                        if (c4520gl1 != null) {
                            try {
                                nu5 = new JSONObject(c4520gl1.a);
                            } catch (Throwable th9) {
                                nu5 = new NU1(th9);
                            }
                            if (nu5 instanceof NU1) {
                                obj2 = null;
                            } else {
                                obj2 = nu5;
                            }
                            jSONObject = (JSONObject) obj2;
                            if (jSONObject != null) {
                                strOptString = jSONObject.optString(str5);
                                if (str9 == null) {
                                    str17 = str33;
                                    abstractC4788hl0G3 = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/refs"), new JSONObject().put("ref", "refs/heads/".concat(str17)).put(str5, strOptString).toString());
                                } else {
                                    str17 = str33;
                                    C0432Ed1 c0432Ed4 = C8537vl0.b;
                                    abstractC4788hl0G3 = c8537vl0.g("PATCH", AbstractC1258Mc0.j(str6, str8, "/git/refs/heads/", C0675Gm0.z(str17)), new JSONObject().put(str5, strOptString).put("force", false).toString());
                                }
                                if (!(abstractC4788hl0G3 instanceof C4520gl0)) {
                                    return new C8151uK(AbstractC1258Mc0.j("Branch '", str17, "' update nahi hui — ", HK.b(hk, abstractC4788hl0G3)));
                                }
                                String strH2 = AbstractC1329Mu.h("https://github.com/", str8);
                                c4410gM.r(C3064bK.a(this.W, null, null, null, System.currentTimeMillis(), str8, strH2, null, null, null, null, 7743));
                                return new C7883tK(str8, strH2, str32, linkedHashMap.size(), z3);
                            }
                        }
                        return new C8151uK(AbstractC1329Mu.h("Commit nahi bana — ", HK.b(hk, abstractC4788hl0G2)));
                    }
                }
                return new C8151uK(AbstractC1329Mu.h("Tree nahi bani — ", HK.b(hk, abstractC4788hl0G)));
            }
            str3 = "Maya se: ";
            str4 = r10;
            str37 = str37;
            str5 = "sha";
            c8537vl0 = c8537vl1;
            str6 = "/repos/";
            str7 = str43;
            str8 = strG;
            str33 = str33;
            str36 = "committer";
            str9 = null;
            jSONArray = new JSONArray();
            while (r24.hasNext()) {
                linkedHashMap2 = linkedHashMapS;
                str19 = (String) entry.getKey();
                String str45 = (String) entry.getValue();
                str20 = str38;
                String strE3 = AbstractC6079mb1.e(str6, str8, "/git/blobs");
                str21 = str40;
                str22 = str39;
                String string2 = new JSONObject().put(str39, str45).put("encoding", "utf-8").toString();
                str23 = str35;
                abstractC4788hl0G4 = c8537vl0.g(str23, strE3, string2);
                if (abstractC4788hl0G4 instanceof C4520gl0) {
                    c4520gl3 = (C4520gl0) abstractC4788hl0G4;
                } else {
                    c4520gl3 = null;
                }
                if (c4520gl3 != null) {
                    nu7 = new JSONObject(c4520gl3.a).optString(str5);
                    if (nu7 instanceof NU1) {
                        nu7 = null;
                    }
                    str24 = (String) nu7;
                    if (str24 != null) {
                        jSONArray.put(AbstractC0094Ax.A("path", str19, "mode", "100644").put("type", "blob").put(str5, str24));
                        str41 = str41;
                        str38 = str20;
                        str40 = str21;
                        linkedHashMapS = linkedHashMap2;
                        str35 = str23;
                        str39 = str22;
                    }
                }
                return new C8151uK(AbstractC1258Mc0.j(str37, str19, "' upload nahi hui — ", HK.b(hk, abstractC4788hl0G4)));
            }
            str12 = str38;
            str13 = str40;
            linkedHashMap = linkedHashMapS;
            str14 = str35;
            str15 = str41;
            jSONObjectPut = new JSONObject().put("tree", jSONArray);
            if (str9 != null) {
                abstractC4788hl0C = c8537vl0.c(AbstractC1258Mc0.j(str6, str8, "/git/commits/", str9), "application/vnd.github+json");
                if (abstractC4788hl0C instanceof C4520gl0) {
                    c4520gl2 = (C4520gl0) abstractC4788hl0C;
                } else {
                    c4520gl2 = null;
                }
                if (c4520gl2 != null) {
                    jSONObjectOptJSONObject = new JSONObject(c4520gl2.a).optJSONObject("tree");
                    if (jSONObjectOptJSONObject != null) {
                        nu6 = jSONObjectOptJSONObject.optString(str5);
                    } else {
                        nu6 = null;
                    }
                    if (nu6 instanceof NU1) {
                        nu6 = null;
                    }
                    str18 = (String) nu6;
                    if (str18 != null) {
                        str18 = null;
                    } else {
                        str18 = null;
                    }
                } else {
                    str18 = null;
                }
                if (str18 != null) {
                    jSONObjectPut.put("base_tree", str18);
                }
            }
            abstractC4788hl0G = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/trees"), jSONObjectPut.toString());
            if (abstractC4788hl0G instanceof C4520gl0) {
                c4520gl0 = (C4520gl0) abstractC4788hl0G;
            } else {
                c4520gl0 = null;
            }
            if (c4520gl0 != null) {
                nu4 = new JSONObject(c4520gl0.a).optString(str5);
                if (nu4 instanceof NU1) {
                    nu4 = null;
                }
                str16 = (String) nu4;
                if (str16 != null) {
                    JSONObject jSONObjectA3 = AbstractC0094Ax.A("name", str7, str4, str42);
                    JSONObject jSONObject5 = new JSONObject();
                    strH = this.Z;
                    if (AbstractC8011tn2.o(strH)) {
                        strH = AbstractC1329Mu.h(str3, str15);
                    }
                    JSONObject jSONObjectPut5 = jSONObject5.put(str13, strH).put("tree", str16).put(str12, jSONObjectA3).put(str36, jSONObjectA3);
                    jSONArray2 = new JSONArray();
                    if (str9 != null) {
                        jSONArray2.put(str9);
                    }
                    abstractC4788hl0G2 = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/commits"), jSONObjectPut5.put("parents", jSONArray2).toString());
                    if (abstractC4788hl0G2 instanceof C4520gl0) {
                        c4520gl1 = (C4520gl0) abstractC4788hl0G2;
                    } else {
                        c4520gl1 = null;
                    }
                    if (c4520gl1 != null) {
                        nu5 = new JSONObject(c4520gl1.a);
                        if (nu5 instanceof NU1) {
                            obj2 = null;
                        } else {
                            obj2 = nu5;
                        }
                        jSONObject = (JSONObject) obj2;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString(str5);
                            if (str9 == null) {
                                str17 = str33;
                                abstractC4788hl0G3 = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/refs"), new JSONObject().put("ref", "refs/heads/".concat(str17)).put(str5, strOptString).toString());
                            } else {
                                str17 = str33;
                                C0432Ed1 c0432Ed5 = C8537vl0.b;
                                abstractC4788hl0G3 = c8537vl0.g("PATCH", AbstractC1258Mc0.j(str6, str8, "/git/refs/heads/", C0675Gm0.z(str17)), new JSONObject().put(str5, strOptString).put("force", false).toString());
                            }
                            if (!(abstractC4788hl0G3 instanceof C4520gl0)) {
                                return new C8151uK(AbstractC1258Mc0.j("Branch '", str17, "' update nahi hui — ", HK.b(hk, abstractC4788hl0G3)));
                            }
                            String strH3 = AbstractC1329Mu.h("https://github.com/", str8);
                            c4410gM.r(C3064bK.a(this.W, null, null, null, System.currentTimeMillis(), str8, strH3, null, null, null, null, 7743));
                            return new C7883tK(str8, strH3, str32, linkedHashMap.size(), z3);
                        }
                    }
                    return new C8151uK(AbstractC1329Mu.h("Commit nahi bana — ", HK.b(hk, abstractC4788hl0G2)));
                }
            }
            return new C8151uK(AbstractC1329Mu.h("Tree nahi bani — ", HK.b(hk, abstractC4788hl0G)));
        }
        str11 = ((C5740lK) c5740lK).a;
        str3 = "Maya se: ";
        str4 = "email";
        str5 = "sha";
        c8537vl0 = c8537vl1;
        str6 = "/repos/";
        str7 = str43;
        str8 = strG;
        str9 = str11;
        jSONArray = new JSONArray();
        while (r24.hasNext()) {
            linkedHashMap2 = linkedHashMapS;
            str19 = (String) entry.getKey();
            String str46 = (String) entry.getValue();
            str20 = str38;
            String strE4 = AbstractC6079mb1.e(str6, str8, "/git/blobs");
            str21 = str40;
            str22 = str39;
            String string3 = new JSONObject().put(str39, str46).put("encoding", "utf-8").toString();
            str23 = str35;
            abstractC4788hl0G4 = c8537vl0.g(str23, strE4, string3);
            if (abstractC4788hl0G4 instanceof C4520gl0) {
                c4520gl3 = (C4520gl0) abstractC4788hl0G4;
            } else {
                c4520gl3 = null;
            }
            if (c4520gl3 != null) {
                nu7 = new JSONObject(c4520gl3.a).optString(str5);
                if (nu7 instanceof NU1) {
                    nu7 = null;
                }
                str24 = (String) nu7;
                if (str24 != null) {
                    jSONArray.put(AbstractC0094Ax.A("path", str19, "mode", "100644").put("type", "blob").put(str5, str24));
                    str41 = str41;
                    str38 = str20;
                    str40 = str21;
                    linkedHashMapS = linkedHashMap2;
                    str35 = str23;
                    str39 = str22;
                }
            }
            return new C8151uK(AbstractC1258Mc0.j(str37, str19, "' upload nahi hui — ", HK.b(hk, abstractC4788hl0G4)));
        }
        str12 = str38;
        str13 = str40;
        linkedHashMap = linkedHashMapS;
        str14 = str35;
        str15 = str41;
        jSONObjectPut = new JSONObject().put("tree", jSONArray);
        if (str9 != null) {
            abstractC4788hl0C = c8537vl0.c(AbstractC1258Mc0.j(str6, str8, "/git/commits/", str9), "application/vnd.github+json");
            if (abstractC4788hl0C instanceof C4520gl0) {
                c4520gl2 = (C4520gl0) abstractC4788hl0C;
            } else {
                c4520gl2 = null;
            }
            if (c4520gl2 != null) {
                jSONObjectOptJSONObject = new JSONObject(c4520gl2.a).optJSONObject("tree");
                if (jSONObjectOptJSONObject != null) {
                    nu6 = jSONObjectOptJSONObject.optString(str5);
                } else {
                    nu6 = null;
                }
                if (nu6 instanceof NU1) {
                    nu6 = null;
                }
                str18 = (String) nu6;
                if (str18 != null) {
                    str18 = null;
                } else {
                    str18 = null;
                }
            } else {
                str18 = null;
            }
            if (str18 != null) {
                jSONObjectPut.put("base_tree", str18);
            }
        }
        abstractC4788hl0G = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/trees"), jSONObjectPut.toString());
        if (abstractC4788hl0G instanceof C4520gl0) {
            c4520gl0 = (C4520gl0) abstractC4788hl0G;
        } else {
            c4520gl0 = null;
        }
        if (c4520gl0 != null) {
            nu4 = new JSONObject(c4520gl0.a).optString(str5);
            if (nu4 instanceof NU1) {
                nu4 = null;
            }
            str16 = (String) nu4;
            if (str16 != null) {
                JSONObject jSONObjectA4 = AbstractC0094Ax.A("name", str7, str4, str42);
                JSONObject jSONObject6 = new JSONObject();
                strH = this.Z;
                if (AbstractC8011tn2.o(strH)) {
                    strH = AbstractC1329Mu.h(str3, str15);
                }
                JSONObject jSONObjectPut6 = jSONObject6.put(str13, strH).put("tree", str16).put(str12, jSONObjectA4).put(str36, jSONObjectA4);
                jSONArray2 = new JSONArray();
                if (str9 != null) {
                    jSONArray2.put(str9);
                }
                abstractC4788hl0G2 = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/commits"), jSONObjectPut6.put("parents", jSONArray2).toString());
                if (abstractC4788hl0G2 instanceof C4520gl0) {
                    c4520gl1 = (C4520gl0) abstractC4788hl0G2;
                } else {
                    c4520gl1 = null;
                }
                if (c4520gl1 != null) {
                    nu5 = new JSONObject(c4520gl1.a);
                    if (nu5 instanceof NU1) {
                        obj2 = null;
                    } else {
                        obj2 = nu5;
                    }
                    jSONObject = (JSONObject) obj2;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString(str5);
                        if (str9 == null) {
                            str17 = str33;
                            abstractC4788hl0G3 = c8537vl0.g(str14, AbstractC6079mb1.e(str6, str8, "/git/refs"), new JSONObject().put("ref", "refs/heads/".concat(str17)).put(str5, strOptString).toString());
                        } else {
                            str17 = str33;
                            C0432Ed1 c0432Ed6 = C8537vl0.b;
                            abstractC4788hl0G3 = c8537vl0.g("PATCH", AbstractC1258Mc0.j(str6, str8, "/git/refs/heads/", C0675Gm0.z(str17)), new JSONObject().put(str5, strOptString).put("force", false).toString());
                        }
                        if (!(abstractC4788hl0G3 instanceof C4520gl0)) {
                            return new C8151uK(AbstractC1258Mc0.j("Branch '", str17, "' update nahi hui — ", HK.b(hk, abstractC4788hl0G3)));
                        }
                        String strH4 = AbstractC1329Mu.h("https://github.com/", str8);
                        c4410gM.r(C3064bK.a(this.W, null, null, null, System.currentTimeMillis(), str8, strH4, null, null, null, null, 7743));
                        return new C7883tK(str8, strH4, str32, linkedHashMap.size(), z3);
                    }
                }
                return new C8151uK(AbstractC1329Mu.h("Commit nahi bana — ", HK.b(hk, abstractC4788hl0G2)));
            }
        }
        return new C8151uK(AbstractC1329Mu.h("Tree nahi bani — ", HK.b(hk, abstractC4788hl0G)));
    }
}
