package defpackage;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: hm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4792hm0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ C5594km0 T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4792hm0(C5594km0 c5594km0, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c5594km0;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4792hm0) r((InterfaceC4174fU) obj2, (C0359Dl0) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4792hm0 c4792hm0 = new C4792hm0(this.T, this.U, interfaceC4174fU);
        c4792hm0.S = obj;
        return c4792hm0;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0249  */
    /* JADX WARN: Code duplicated, block: B:122:0x0292  */
    /* JADX WARN: Code duplicated, block: B:167:0x03cc A[EDGE_INSN: B:167:0x03cc->B:176:0x0416 BREAK  A[LOOP:0: B:53:0x010f->B:211:0x010f]] */
    /* JADX WARN: Code duplicated, block: B:178:0x041c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0428  */
    /* JADX WARN: Code duplicated, block: B:181:0x042d  */
    /* JADX WARN: Code duplicated, block: B:182:0x043a  */
    /* JADX WARN: Code duplicated, block: B:184:0x043e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0444  */
    /* JADX WARN: Code duplicated, block: B:187:0x0447  */
    /* JADX WARN: Code duplicated, block: B:190:0x046c  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        String str;
        Object nu1;
        String str2;
        String str3;
        Ta3 c2438Xl0;
        Ta3 c2438Xl1;
        String str4;
        Object nu2;
        Object nu3;
        Object nu4;
        String str5;
        AbstractC4788hl0 abstractC4788hl0G;
        Object nu5;
        Object nu6;
        String str6;
        String str7;
        Gg3.i(obj);
        C0359Dl0 c0359Dl0 = (C0359Dl0) this.S;
        List list = C5594km0.e;
        C5594km0 c5594km0 = this.T;
        JSONObject jSONObject = this.U;
        String strH = c5594km0.h(jSONObject);
        if (strH == null) {
            return c5594km0.g(jSONObject);
        }
        String str8 = "message";
        String strOptString = jSONObject.optString("message");
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = "Update via Maya";
        }
        C3186bm0 c3186bm0F = c5594km0.f();
        C8537vl0 c8537vl0 = c0359Dl0.a;
        String strOptString2 = jSONObject.optString("branch");
        boolean zOptBoolean = jSONObject.optBoolean("new_branch", false);
        String str9 = "tree";
        C2646Zl0 c2646Zl0L = c3186bm0F.l(strH);
        if (c2646Zl0L == null) {
            c2438Xl1 = new C2438Xl0(AbstractC6079mb1.e("'", strH, "' abhi clone hi nahi hua hai — pehle github_clone_repo bolo."));
        } else {
            if (strOptString2 == null) {
                strOptString2 = c2646Zl0L.b;
            } else {
                if (!(!AbstractC8011tn2.o(strOptString2))) {
                    strOptString2 = null;
                }
                if (strOptString2 == null) {
                    strOptString2 = c2646Zl0L.b;
                }
            }
            String str10 = strOptString2;
            C1087Kl0 c1087Kl0A = c3186bm0F.a(strH);
            if (!c1087Kl0A.d) {
                if (c1087Kl0A.b()) {
                    c2438Xl1 = C2542Yl0.a;
                } else {
                    C0432Ed1 c0432Ed1 = C8537vl0.b;
                    String strJ = AbstractC1258Mc0.j("/repos/", strH, "/git/ref/heads/", C0675Gm0.z(str10));
                    String str11 = "application/vnd.github+json";
                    str = "";
                    String str12 = c2646Zl0L.c;
                    if (zOptBoolean) {
                        str2 = str12;
                    } else {
                        AbstractC4788hl0 abstractC4788hl0C = c8537vl0.c(strJ, "application/vnd.github+json");
                        if (abstractC4788hl0C instanceof C4520gl0) {
                            try {
                                JSONObject jSONObjectOptJSONObject = new JSONObject(((C4520gl0) abstractC4788hl0C).a).optJSONObject("object");
                                nu1 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("sha") : null;
                            } catch (Throwable th) {
                                nu1 = new NU1(th);
                            }
                            if (nu1 instanceof NU1) {
                                nu1 = null;
                            }
                            str2 = (String) nu1;
                            if (str2 == null) {
                                str2 = str;
                            }
                        } else {
                            str3 = "message";
                            if (!(abstractC4788hl0C instanceof C3984el0) || ((C3984el0) abstractC4788hl0C).a != 404) {
                                c2438Xl0 = new C2438Xl0(C3186bm0.e(abstractC4788hl0C, str10));
                                c2438Xl1 = c2438Xl0;
                                break;
                            }
                            c2438Xl1 = new C2438Xl0(AbstractC6079mb1.e("'", str10, "' branch remote pe hai hi nahi. Nayi banani hai to new_branch=true ke saath bolo."));
                        }
                    }
                    if (zOptBoolean || !(!AbstractC8011tn2.o(str2)) || str2.equals(str12)) {
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = AbstractC6552oM.c0(c1087Kl0A.b, c1087Kl0A.a).iterator();
                        while (true) {
                            str10 = str10;
                            zOptBoolean = zOptBoolean;
                            str8 = str8;
                            strOptString = strOptString;
                            str9 = str9;
                            str11 = str11;
                            if (!it.hasNext()) {
                                String str13 = str12;
                                C1087Kl0 c1087Kl0 = c1087Kl0A;
                                Iterator it2 = c1087Kl0.c.iterator();
                                while (it2.hasNext()) {
                                    jSONArray.put(AbstractC0094Ax.A("path", (String) it2.next(), "mode", "100644").put("type", "blob").put("sha", JSONObject.NULL));
                                }
                                AbstractC4788hl0 abstractC4788hl0C2 = c8537vl0.c(AbstractC1258Mc0.j("/repos/", strH, "/git/commits/", str13), str11);
                                C4520gl0 c4520gl0 = abstractC4788hl0C2 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0C2 : null;
                                if (c4520gl0 == null) {
                                    str3 = str8;
                                    c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0C2, "base commit"));
                                    break;
                                }
                                try {
                                    str4 = str9;
                                    try {
                                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(c4520gl0.a).optJSONObject(str4);
                                        nu2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("sha") : null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        nu2 = new NU1(th);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    str4 = str9;
                                }
                                if (nu2 instanceof NU1) {
                                    nu2 = null;
                                }
                                String str14 = (String) nu2;
                                if (str14 != null) {
                                    AbstractC4788hl0 abstractC4788hl0G2 = c8537vl0.g("POST", AbstractC6079mb1.e("/repos/", strH, "/git/trees"), new JSONObject().put("base_tree", str14).put(str4, jSONArray).toString());
                                    C4520gl0 c4520gl1 = abstractC4788hl0G2 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0G2 : null;
                                    if (c4520gl1 == null) {
                                        str3 = str8;
                                        c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0G2, str4));
                                        break;
                                    }
                                    try {
                                        nu3 = new JSONObject(c4520gl1.a).optString("sha");
                                    } catch (Throwable th4) {
                                        nu3 = new NU1(th4);
                                    }
                                    if (nu3 instanceof NU1) {
                                        nu3 = null;
                                    }
                                    String str15 = (String) nu3;
                                    if (str15 != null) {
                                        str3 = str8;
                                        AbstractC4788hl0 abstractC4788hl0G3 = c8537vl0.g("POST", AbstractC6079mb1.e("/repos/", strH, "/git/commits"), AbstractC0094Ax.A(str3, strOptString, str4, str15).put("parents", new JSONArray().put(str13)).toString());
                                        C4520gl0 c4520gl2 = abstractC4788hl0G3 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0G3 : null;
                                        if (c4520gl2 == null) {
                                            c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0G3, "commit"));
                                            break;
                                        }
                                        try {
                                            nu4 = new JSONObject(c4520gl2.a);
                                        } catch (Throwable th5) {
                                            nu4 = new NU1(th5);
                                        }
                                        if (nu4 instanceof NU1) {
                                            nu4 = null;
                                        }
                                        JSONObject jSONObject2 = (JSONObject) nu4;
                                        if (jSONObject2 != null) {
                                            String strOptString3 = jSONObject2.optString("sha");
                                            if (zOptBoolean) {
                                                str5 = str10;
                                                abstractC4788hl0G = c8537vl0.g("POST", AbstractC6079mb1.e("/repos/", strH, "/git/refs"), new JSONObject().put("ref", "refs/heads/".concat(str5)).put("sha", strOptString3).toString());
                                            } else {
                                                str5 = str10;
                                                C0432Ed1 c0432Ed2 = C8537vl0.b;
                                                abstractC4788hl0G = c8537vl0.g("PATCH", AbstractC1258Mc0.j("/repos/", strH, "/git/refs/heads/", C0675Gm0.z(str5)), new JSONObject().put("sha", strOptString3).put("force", false).toString());
                                            }
                                            if (!(abstractC4788hl0G instanceof C4520gl0)) {
                                                c2438Xl0 = new C2438Xl0(C3186bm0.e(abstractC4788hl0G, str5));
                                                c2438Xl1 = c2438Xl0;
                                                break;
                                            }
                                            HashMap map = new HashMap();
                                            for (String str16 : c3186bm0F.m(c2646Zl0L.a).a) {
                                                try {
                                                    nu5 = AbstractC3946ed0.k(new File(c2646Zl0L.f, str16));
                                                } catch (Throwable th6) {
                                                    nu5 = new NU1(th6);
                                                }
                                                if (nu5 instanceof NU1) {
                                                    nu5 = null;
                                                }
                                                byte[] bArr = (byte[]) nu5;
                                                if (bArr != null) {
                                                    Set set = C3186bm0.b;
                                                    if (C9550zY2.h(bArr)) {
                                                        map.put(str16, C9550zY2.j(bArr));
                                                    }
                                                }
                                            }
                                            c3186bm0F.o(new C2646Zl0(c2646Zl0L.a, str5, strOptString3, c2646Zl0L.d, map, c2646Zl0L.f));
                                            String strOptString4 = jSONObject2.optString("html_url");
                                            if (AbstractC8011tn2.o(strOptString4)) {
                                                strOptString4 = AbstractC1258Mc0.j("https://github.com/", strH, "/commit/", strOptString3);
                                            }
                                            c2438Xl1 = new C2334Wl0(strOptString3, c1087Kl0.a(), strOptString4);
                                            break;
                                        }
                                        c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0G3, "commit"));
                                        break;
                                    }
                                    str3 = str8;
                                    c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0G2, str4));
                                    break;
                                }
                                str3 = str8;
                                c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0C2, "base commit"));
                                break;
                            }
                            it = it;
                            String str17 = (String) it.next();
                            String strH2 = c3186bm0F.h(strH, str17);
                            if (strH2 != null) {
                                String str18 = str12;
                                C1087Kl0 c1087Kl1 = c1087Kl0A;
                                AbstractC4788hl0 abstractC4788hl0G4 = c8537vl0.g("POST", AbstractC6079mb1.e("/repos/", strH, "/git/blobs"), AbstractC0094Ax.A("content", strH2, "encoding", "utf-8").toString());
                                C4520gl0 c4520gl3 = abstractC4788hl0G4 instanceof C4520gl0 ? (C4520gl0) abstractC4788hl0G4 : null;
                                if (c4520gl3 != null) {
                                    try {
                                        nu6 = new JSONObject(c4520gl3.a).optString("sha");
                                    } catch (Throwable th7) {
                                        nu6 = new NU1(th7);
                                    }
                                    if (nu6 instanceof NU1) {
                                        nu6 = null;
                                    }
                                    String str19 = (String) nu6;
                                    if (str19 != null) {
                                        JSONObject jSONObjectP = AbstractC0094Ax.p("path", str17);
                                        File fileK = c3186bm0F.k(strH, str17);
                                        jSONArray.put(jSONObjectP.put("mode", (fileK == null || !fileK.canExecute()) ? "100644" : "100755").put("type", "blob").put("sha", str19));
                                        str12 = str18;
                                        c1087Kl0A = c1087Kl1;
                                    }
                                }
                                c2438Xl1 = new C2438Xl0(C3186bm0.e(abstractC4788hl0G4, str17));
                                str3 = str8;
                                break;
                            }
                        }
                    } else {
                        c2438Xl1 = new C2438Xl0(AbstractC6079mb1.e("Jab se maine clone kiya tab se '", str10, "' aage badh gayi hai (kisi aur ne push kiya hai). Main zabardasti push nahi karungi — uska kaam mit jayega. Ya to dobara clone karke changes phir se karao, ya nayi branch pe push karwa lo."));
                        str3 = "message";
                    }
                }
                if (c2438Xl1 instanceof C2542Yl0) {
                    return AbstractC0094Ax.r("success", str3, strH.concat(" me push karne layak koi badlaav hi nahi hai."), false);
                }
                if (c2438Xl1 instanceof C2438Xl0) {
                    JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
                    jSONObjectJ.put(str3, ((C2438Xl0) c2438Xl1).a);
                    return jSONObjectJ;
                }
                if (c2438Xl1 instanceof C2334Wl0) {
                    throw new C6288nN();
                }
                C2334Wl0 c2334Wl0 = (C2334Wl0) c2438Xl1;
                str6 = c2334Wl0.a;
                if (str6 == null) {
                    str7 = str;
                } else {
                    str7 = str6;
                }
                String strP0 = AbstractC5868ln2.p0(7, str7);
                StringBuilder sb = new StringBuilder("Push ho gaya — ");
                AbstractC0094Ax.s(c2334Wl0.c, " file, ek hi commit (", strP0, ").\n", sb);
                sb.append(c2334Wl0.b);
                return AbstractC0094Ax.r("success", str3, sb.toString(), true);
            }
            c2438Xl1 = new C2438Xl0(strH.concat(" me 4000 se zyada files hain — itni me main pakka nahi bata sakti kya badla aur kya delete hua, aur galat push se repo se files mit sakti hain. Isliye push nahi kar rahi. Ye repo laptop se push karo, ya github_edit_file se sirf wo file badlo jo badalni hai."));
        }
        str3 = "message";
        str = "";
        if (c2438Xl1 instanceof C2542Yl0) {
            return AbstractC0094Ax.r("success", str3, strH.concat(" me push karne layak koi badlaav hi nahi hai."), false);
        }
        if (c2438Xl1 instanceof C2438Xl0) {
            JSONObject jSONObjectJ2 = AbstractC7896tN0.j("success", false);
            jSONObjectJ2.put(str3, ((C2438Xl0) c2438Xl1).a);
            return jSONObjectJ2;
        }
        if (c2438Xl1 instanceof C2334Wl0) {
            throw new C6288nN();
        }
        C2334Wl0 c2334Wl1 = (C2334Wl0) c2438Xl1;
        str6 = c2334Wl1.a;
        if (str6 == null) {
            str7 = str;
        } else {
            str7 = str6;
        }
        String strP1 = AbstractC5868ln2.p0(7, str7);
        StringBuilder sb2 = new StringBuilder("Push ho gaya — ");
        AbstractC0094Ax.s(c2334Wl1.c, " file, ek hi commit (", strP1, ").\n", sb2);
        sb2.append(c2334Wl1.b);
        return AbstractC0094Ax.r("success", str3, sb2.toString(), true);
    }
}
