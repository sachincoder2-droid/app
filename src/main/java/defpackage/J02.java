package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class J02 {
    public final WU a;
    public final C2240Vn2 b;
    public final S12 c;
    public final InterfaceC0555Fi0 d;
    public final InterfaceC0035Ai0 e;
    public final InterfaceC0659Gi0 f;
    public final InterfaceC0139Bi0 g;
    public final InterfaceC0139Bi0 h;
    public final InterfaceC0659Gi0 i;
    public C2020Tk2 j;

    public J02(C3639dU c3639dU, C2240Vn2 c2240Vn2, S12 s12, O71 o71, C2986b21 c2986b21, C1682Qe0 c1682Qe0, C11 c11, C11 c12, C8098u71 c8098u71) {
        this.a = c3639dU;
        this.b = c2240Vn2;
        this.c = s12;
        this.d = o71;
        this.e = c2986b21;
        this.f = c1682Qe0;
        this.g = c11;
        this.h = c12;
        this.i = c8098u71;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0216 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0188  */
    /* JADX WARN: Code duplicated, block: B:48:0x018c  */
    /* JADX WARN: Code duplicated, block: B:53:0x01af  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:77:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public static final Object a(J02 j02, C9136y02 c9136y02, InterfaceC4174fU interfaceC4174fU) {
        G02 g02;
        J02 j03;
        String str;
        C9136y02 c9136y03;
        C9404z02 c9404z02;
        String strQ;
        C9136y02 c9136y04;
        String str2;
        C9404z02 c9404z03;
        Object objD;
        String str3;
        J02 j04;
        String str4;
        StringBuilder sb;
        Iterator it;
        String string;
        String str5;
        J02 j05;
        String string2;
        J02 j06 = j02;
        C9136y02 c9136y05 = c9136y02;
        j02.getClass();
        if (interfaceC4174fU instanceof G02) {
            g02 = (G02) interfaceC4174fU;
            int i = g02.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                g02.X = i - Integer.MIN_VALUE;
            } else {
                g02 = new G02(j06, interfaceC4174fU);
            }
        } else {
            g02 = new G02(j06, interfaceC4174fU);
        }
        Object objF = g02.V;
        XU xu = XU.O;
        int i2 = g02.X;
        if (i2 != 0) {
            if (i2 == 1) {
                C9136y02 c9136y06 = (C9136y02) g02.S;
                J02 j07 = g02.R;
                Gg3.i(objF);
                c9136y05 = c9136y06;
                j06 = j07;
            } else {
                if (i2 == 2) {
                    str = (String) g02.U;
                    c9404z02 = (C9404z02) g02.T;
                    c9136y03 = (C9136y02) g02.S;
                    j03 = g02.R;
                    Gg3.i(objF);
                    List list = (List) objF;
                    File file = AbstractC3806e6.a;
                    AbstractC3806e6.c("SCRIPT research: " + list.size() + "/" + c9404z02.c.size() + " answered");
                    strQ = AbstractC6552oM.Q(list, "\n\n", null, null, C7677sZ1.U, 30);
                    c9136y04 = c9136y03;
                    c9404z03 = c9404z02;
                    str2 = str;
                    j06 = j03;
                    if (!AbstractC8746wY2.j(j06.a)) {
                        return UG2.a;
                    }
                    j06.g.k("Script likh rahi hoon…");
                    List list2 = c9404z03.b;
                    g02.R = j06;
                    g02.S = c9136y04;
                    g02.T = str2;
                    g02.U = null;
                    g02.X = 3;
                    objD = j06.d(c9136y04, str2, list2, strQ, g02);
                    if (objD == xu) {
                        return xu;
                    }
                    str3 = (String) objD;
                    if (str3 != null) {
                    }
                    synchronized (C8770wd3.b0) {
                        C8770wd3.h0 = "Script draft nahi ban paaya — sub-agent brain ne jawab nahi diya.";
                        C8770wd3.c0 = "failed";
                        j06.i.i(Boolean.FALSE, str2, null);
                        return UG2.a;
                    }
                }
                if (i2 == 3) {
                    String str6 = (String) g02.T;
                    C9136y02 c9136y07 = (C9136y02) g02.S;
                    J02 j08 = g02.R;
                    Gg3.i(objF);
                    str2 = str6;
                    j06 = j08;
                    objD = objF;
                    c9136y04 = c9136y07;
                    str3 = (String) objD;
                    if (str3 != null || AbstractC8011tn2.o(str3)) {
                        synchronized (C8770wd3.b0) {
                            C8770wd3.h0 = "Script draft nahi ban paaya — sub-agent brain ne jawab nahi diya.";
                            C8770wd3.c0 = "failed";
                        }
                        j06.i.i(Boolean.FALSE, str2, null);
                        return UG2.a;
                    }
                    j06.g.k("Bolne layak bana rahi hoon…");
                    g02.R = j06;
                    g02.S = str2;
                    g02.T = str3;
                    g02.U = j06;
                    g02.X = 4;
                    objF = j06.g(c9136y04, str3, g02);
                    if (objF == xu) {
                        return xu;
                    }
                    j04 = j06;
                    str4 = (String) objF;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    j06.getClass();
                    sb = new StringBuilder(str3.length());
                    it = AbstractC5868ln2.d0(str3, new char[]{'\n'}, 0, 6).iterator();
                    while (it.hasNext()) {
                        string2 = AbstractC5868ln2.u0((String) it.next()).toString();
                        if (!AbstractC8011tn2.u(AbstractC5868ln2.s0(string2).toString(), "```", false)) {
                            sb.append(Pattern.compile("^\\s*[*+]\\s+").matcher(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC2951au1.g("^\\s*#{1,6}\\s*", string2, ""), "**", "", false), "__", "", false), "`", "", false)).replaceAll(""));
                            sb.append('\n');
                        }
                    }
                    string = AbstractC5868ln2.s0(Pattern.compile("\n{3,}").matcher(sb.toString()).replaceAll("\n\n")).toString();
                    synchronized (C8770wd3.b0) {
                        C8770wd3.f0 = string;
                        File file2 = AbstractC3806e6.a;
                        AbstractC3806e6.c("SCRIPT ready: " + string.length() + " chars / ~" + new LQ1("\\s+").h(0, string).size() + " words");
                        j04.g.k("Notes app me likh rahi hoon…");
                        PU1.g("Script ready hai — \"", str2, "\". Ab main notes app me likh rahi hoon, screen pe dekhte raho. Ek line me bata do ki likhna shuru kar diya.", j04.h);
                        InterfaceC0659Gi0 interfaceC0659Gi0 = j04.f;
                        g02.R = j04;
                        g02.S = str2;
                        g02.T = null;
                        g02.U = null;
                        g02.X = 5;
                        objF = interfaceC0659Gi0.i(str2, string, g02);
                        if (objF == xu) {
                            return xu;
                        }
                        str5 = str2;
                        j05 = j04;
                    }
                } else if (i2 == 4) {
                    j06 = (J02) g02.U;
                    String str7 = (String) g02.T;
                    String str8 = (String) g02.S;
                    j04 = g02.R;
                    Gg3.i(objF);
                    str3 = str7;
                    str2 = str8;
                    str4 = (String) objF;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    j06.getClass();
                    sb = new StringBuilder(str3.length());
                    it = AbstractC5868ln2.d0(str3, new char[]{'\n'}, 0, 6).iterator();
                    while (it.hasNext()) {
                        string2 = AbstractC5868ln2.u0((String) it.next()).toString();
                        if (!AbstractC8011tn2.u(AbstractC5868ln2.s0(string2).toString(), "```", false)) {
                            sb.append(Pattern.compile("^\\s*[*+]\\s+").matcher(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC2951au1.g("^\\s*#{1,6}\\s*", string2, ""), "**", "", false), "__", "", false), "`", "", false)).replaceAll(""));
                            sb.append('\n');
                        }
                    }
                    string = AbstractC5868ln2.s0(Pattern.compile("\n{3,}").matcher(sb.toString()).replaceAll("\n\n")).toString();
                    synchronized (C8770wd3.b0) {
                        C8770wd3.f0 = string;
                    }
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("SCRIPT ready: " + string.length() + " chars / ~" + new LQ1("\\s+").h(0, string).size() + " words");
                    j04.g.k("Notes app me likh rahi hoon…");
                    PU1.g("Script ready hai — \"", str2, "\". Ab main notes app me likh rahi hoon, screen pe dekhte raho. Ek line me bata do ki likhna shuru kar diya.", j04.h);
                    InterfaceC0659Gi0 interfaceC0659Gi1 = j04.f;
                    g02.R = j04;
                    g02.S = str2;
                    g02.T = null;
                    g02.U = null;
                    g02.X = 5;
                    objF = interfaceC0659Gi1.i(str2, string, g02);
                    if (objF == xu) {
                        return xu;
                    }
                    str5 = str2;
                    j05 = j04;
                } else {
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str5 = (String) g02.S;
                    j05 = g02.R;
                    Gg3.i(objF);
                }
            }
            C4801ho1 c4801ho1 = (C4801ho1) objF;
            synchronized (C8770wd3.b0) {
                C8770wd3.g0 = c4801ho1;
                C8770wd3.h0 = "";
                C8770wd3.c0 = "done";
            }
            j05.i.i(Boolean.valueOf(c4801ho1.a), str5, c4801ho1);
            return UG2.a;
        }
        Gg3.i(objF);
        File file4 = AbstractC3806e6.a;
        AbstractC0094Ax.z(AbstractC1329Mu.l("==== SCRIPT: ", c9136y05.c, c9136y05.a, " (", " min, "), c9136y05.b, ")");
        j06.g.k("Script ka plan bana rahi hoon…");
        g02.R = j06;
        g02.S = c9136y05;
        g02.X = 1;
        objF = j06.f(c9136y05, g02);
        if (objF == xu) {
            return xu;
        }
        C9404z02 c9404z04 = (C9404z02) objF;
        String strP0 = c9404z04.a;
        if (AbstractC8011tn2.o(strP0)) {
            strP0 = AbstractC5868ln2.p0(70, c9136y05.a);
        }
        synchronized (C8770wd3.b0) {
            if (!AbstractC8011tn2.o(strP0)) {
                C8770wd3.e0 = strP0;
            }
        }
        if (c9404z04.c.isEmpty()) {
            strQ = "";
            c9136y04 = c9136y05;
            str2 = strP0;
            c9404z03 = c9404z04;
        } else {
            j06.g.k(c9404z04.c.size() + " cheezein research kar rahi hoon…");
            List list3 = c9404z04.c;
            g02.R = j06;
            g02.S = c9136y05;
            g02.T = c9404z04;
            g02.U = strP0;
            g02.X = 2;
            Object objG = F63.g(new D02(list3, j06, null), g02);
            if (objG == xu) {
                return xu;
            }
            j03 = j06;
            str = strP0;
            c9136y03 = c9136y05;
            c9404z02 = c9404z04;
            objF = objG;
            List list4 = (List) objF;
            File file5 = AbstractC3806e6.a;
            AbstractC3806e6.c("SCRIPT research: " + list4.size() + "/" + c9404z02.c.size() + " answered");
            strQ = AbstractC6552oM.Q(list4, "\n\n", null, null, C7677sZ1.U, 30);
            c9136y04 = c9136y03;
            c9404z03 = c9404z02;
            str2 = str;
            j06 = j03;
        }
        if (!AbstractC8746wY2.j(j06.a)) {
            return UG2.a;
        }
        j06.g.k("Script likh rahi hoon…");
        List list5 = c9404z03.b;
        g02.R = j06;
        g02.S = c9136y04;
        g02.T = str2;
        g02.U = null;
        g02.X = 3;
        objD = j06.d(c9136y04, str2, list5, strQ, g02);
        if (objD == xu) {
            return xu;
        }
        str3 = (String) objD;
        if (str3 != null) {
        }
        synchronized (C8770wd3.b0) {
            C8770wd3.h0 = "Script draft nahi ban paaya — sub-agent brain ne jawab nahi diya.";
            C8770wd3.c0 = "failed";
            j06.i.i(Boolean.FALSE, str2, null);
            return UG2.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00de  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:52:0x012c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00de -> B:36:0x00e6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(defpackage.J02 r19, java.lang.String r20, defpackage.InterfaceC4174fU r21) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.J02.b(J02, java.lang.String, fU):java.lang.Object");
    }

    public final void c() {
        C2020Tk2 c2020Tk2 = this.j;
        if (c2020Tk2 != null) {
            c2020Tk2.g(null);
        }
        this.j = null;
        synchronized (C8770wd3.b0) {
            try {
                if (C8770wd3.c0.equals("running")) {
                    C8770wd3.c0 = "cancelled";
                }
                C8770wd3.h0 = "";
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(C9136y02 c9136y02, String str, List list, String str2, InterfaceC4174fU interfaceC4174fU) {
        A02 a02;
        String string;
        if (interfaceC4174fU instanceof A02) {
            a02 = (A02) interfaceC4174fU;
            int i = a02.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                a02.T = i - Integer.MIN_VALUE;
            } else {
                a02 = new A02(this, interfaceC4174fU);
            }
        } else {
            a02 = new A02(this, interfaceC4174fU);
        }
        Object objQ = a02.R;
        XU xu = XU.O;
        int i2 = a02.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            String str3 = (String) this.e.a();
            if (str3 == null) {
                str3 = "Structure: [HOOK] (first line is the payoff or the conflict, never a greeting), [PROMISE] with an open loop, 3-5 body sections each with a claim, a proof and a takeaway plus a re-hook every 60-90 seconds, [PAYOFF], one [CTA] after the first real value, [OUTRO] in two lines. Short sentences, one idea per line, spoken language, no markdown, no emoji. Visual cues as [B-ROLL: …] on their own line.";
            } else {
                if (!(!AbstractC8011tn2.o(str3))) {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = "Structure: [HOOK] (first line is the payoff or the conflict, never a greeting), [PROMISE] with an open loop, 3-5 body sections each with a claim, a proof and a takeaway plus a re-hook every 60-90 seconds, [PAYOFF], one [CTA] after the first real value, [OUTRO] in two lines. Short sentences, one idea per line, spoken language, no markdown, no emoji. Visual cues as [B-ROLL: …] on their own line.";
                }
            }
            StringBuilder sbB = AbstractC2868ab2.b("PLAYBOOK — follow this exactly:\n", str3, "\n\n");
            sbB.append(c9136y02.a());
            sbB.append("WORKING TITLE: ");
            sbB.append(str);
            sbB.append('\n');
            if (!list.isEmpty()) {
                sbB.append("\nOUTLINE to follow:\n");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str4 = (String) it.next();
                    sbB.append("- ");
                    sbB.append(str4);
                    sbB.append('\n');
                }
            }
            if (!AbstractC8011tn2.o(str2)) {
                sbB.append("\nRESEARCHED FACTS — use ONLY these for any number, date, price or claim, and do not invent others:\n");
                sbB.append(str2);
                sbB.append('\n');
            }
            sbB.append("\nWrite the full script now. Output ONLY the script text.");
            String string2 = sbB.toString();
            a02.T = 1;
            objQ = C2240Vn2.q(this.b, "You write YouTube scripts that a creator reads out loud to camera. Follow the PLAYBOOK you are given exactly — it is the house style and it wins over your own habits. Hit the word target within 15%. Write in the requested language (Hinglish means Roman-script Hindi mixed with English, the way people actually talk — keep technical terms in English). Output ONLY the script itself: no preamble, no explanation, no markdown formatting, no emoji. Section cues in square brackets on their own line.", string2, a02);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        String str5 = (String) objQ;
        if (str5 == null || (string = AbstractC5868ln2.s0(str5).toString()) == null || AbstractC8011tn2.o(string)) {
            return null;
        }
        return string;
    }

    public final boolean e() {
        C2020Tk2 c2020Tk2 = this.j;
        return c2020Tk2 != null && c2020Tk2.c();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(C9136y02 c9136y02, InterfaceC4174fU interfaceC4174fU) {
        E02 e02;
        JSONObject jSONObject;
        List listL0;
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        String strJ;
        if (interfaceC4174fU instanceof E02) {
            e02 = (E02) interfaceC4174fU;
            int i = e02.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                e02.T = i - Integer.MIN_VALUE;
            } else {
                e02 = new E02(this, interfaceC4174fU);
            }
        } else {
            e02 = new E02(this, interfaceC4174fU);
        }
        Object objQ = e02.R;
        XU xu = XU.O;
        int i2 = e02.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            String strConcat = c9136y02.a().concat("\nPlan this video. Reply with ONLY the JSON object.");
            e02.T = 1;
            objQ = C2240Vn2.q(this.b, "You plan YouTube videos. Given a brief, return a JSON object with EXACTLY these keys:\n  \"title\": a working title under 60 characters\n  \"research\": true ONLY if the video needs facts the writer cannot know — current prices, specs, dates, news, statistics, product comparisons. false for opinion, personal stories, routines, tutorials about well-known things.\n  \"queries\": up to 3 short INDEPENDENT English web searches (empty array when research is false)\n  \"outline\": 4-7 sections in order, each 'LABEL — what it covers'. Start with HOOK and end with OUTRO.\nReply with ONLY the JSON object, no prose, no markdown.", strConcat, e02);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        String str = (String) objQ;
        if (str == null || (strJ = B52.j(str)) == null) {
            jSONObject = null;
        } else {
            int iK = AbstractC5868ln2.K(strJ, '{', 0, false, 6);
            int iP = AbstractC5868ln2.P(strJ, '}', 0, 6);
            if (iK < 0 || iP <= iK) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(strJ.substring(iK, iP + 1));
                } catch (Exception unused) {
                    jSONObject = null;
                }
            }
        }
        List listL1 = Q50.O;
        if (jSONObject == null || (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("outline")) == null) {
            listL0 = listL1;
        } else {
            ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            YB0 it = zb0O.iterator();
            while (it.Q) {
                arrayList.add(jSONArrayOptJSONArray2.optString(it.a()));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!AbstractC8011tn2.o((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            listL0 = AbstractC6552oM.l0(arrayList2, 8);
        }
        if (jSONObject != null && jSONObject.optBoolean("research", false) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("queries")) != null) {
            ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(zb0O2, 10));
            YB0 it2 = zb0O2.iterator();
            while (it2.Q) {
                arrayList3.add(AbstractC5868ln2.s0(jSONArrayOptJSONArray.optString(it2.a())).toString());
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (((String) obj2).length() > 4) {
                    arrayList4.add(obj2);
                }
            }
            listL1 = AbstractC6552oM.l0(arrayList4, 3);
        }
        String strOptString = jSONObject != null ? jSONObject.optString("title") : null;
        if (strOptString == null) {
            strOptString = "";
        }
        return new C9404z02(AbstractC5868ln2.s0(strOptString).toString(), listL0, listL1);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(C9136y02 c9136y02, String str, InterfaceC4174fU interfaceC4174fU) {
        F02 f02;
        String string;
        if (interfaceC4174fU instanceof F02) {
            f02 = (F02) interfaceC4174fU;
            int i = f02.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                f02.T = i - Integer.MIN_VALUE;
            } else {
                f02 = new F02(this, interfaceC4174fU);
            }
        } else {
            f02 = new F02(this, interfaceC4174fU);
        }
        Object objQ = f02.R;
        XU xu = XU.O;
        int i2 = f02.T;
        if (i2 == 0) {
            Gg3.i(objQ);
            String strH = NK.h(AbstractC1329Mu.l("LANGUAGE: ", AbstractC9316yf3.i(c9136y02.c, 1, 30) * 140, c9136y02.e, "\nTARGET: ~", " spoken words\n\nSCRIPT:\n"), str, "\n\nReturn ONLY the cleaned script.");
            f02.T = 1;
            objQ = C2240Vn2.q(this.b, "You are a script editor preparing text to be READ ALOUD on camera. Do not add, remove or change any fact, claim or number. Do not change the language. Only: (1) split any sentence longer than about 20 words, (2) make sure the very first line is the hook and grabs attention in five seconds — no 'hello guys welcome back', (3) strip every markdown marker, emoji and bullet character, (4) write numbers the way they are spoken, (5) keep the square-bracket cues ([HOOK], [PAUSE], [B-ROLL: …]) on their own lines, (6) keep one idea per line. Output ONLY the cleaned script.", strH, f02);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objQ);
        }
        String str2 = (String) objQ;
        if (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null || AbstractC8011tn2.o(string)) {
            return null;
        }
        return string;
    }
}
