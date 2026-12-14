package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.Location;
import android.net.Uri;
import com.getmaya.android.core.MayaForegroundService;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class AV0 implements InterfaceC3035bC2 {
    public final /* synthetic */ int a;
    public final Context b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final List f;

    public AV0(Context context, QQ0 qq0, String str) {
        this.a = 2;
        this.b = context;
        this.c = qq0;
        this.d = str;
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        c4005eq1.b(10L, timeUnit);
        this.e = AbstractC0094Ax.c(c4005eq1, 15L, timeUnit, c4005eq1);
        this.f = Collections.singletonList("nearby_places");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                return (ArrayList) this.f;
            case 1:
                return this.f;
            default:
                return this.f;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:311:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:320:0x0726  */
    /* JADX WARN: Code duplicated, block: B:411:0x096f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v3, types: [Q50] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C9268yV0 c9268yV0;
        AV0 av0;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        String str2;
        String string;
        String str3;
        String string2;
        C6869pY0 c6869pY0A;
        C6869pY0 c6869pY0B;
        String strT0;
        JSONObject jSONObjectR3;
        List listA;
        String str4 = str;
        JSONObject jSONObject2 = jSONObject;
        String str5 = null;
        switch (this.a) {
            case 0:
                if (interfaceC4174fU instanceof C9268yV0) {
                    c9268yV0 = (C9268yV0) interfaceC4174fU;
                    int i = c9268yV0.W;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c9268yV0.W = i - Integer.MIN_VALUE;
                    } else {
                        c9268yV0 = new C9268yV0(this, interfaceC4174fU);
                    }
                } else {
                    c9268yV0 = new C9268yV0(this, interfaceC4174fU);
                }
                Object objA = c9268yV0.U;
                XU xu = XU.O;
                int i2 = c9268yV0.W;
                if (i2 != 0) {
                    if (i2 == 1) {
                        JSONObject jSONObject3 = c9268yV0.T;
                        String str6 = c9268yV0.S;
                        av0 = c9268yV0.R;
                        Gg3.i(objA);
                        jSONObject2 = jSONObject3;
                        str4 = str6;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(objA);
                    }
                    return objA;
                }
                Gg3.i(objA);
                C9644zu c9644zu = (C9644zu) ((C3208br2) this.d).getValue();
                c9268yV0.R = this;
                c9268yV0.S = str4;
                c9268yV0.T = jSONObject2;
                c9268yV0.W = 1;
                objA = c9644zu.a(c9268yV0);
                if (objA == xu) {
                    return xu;
                }
                av0 = this;
                C5625ku c5625ku = (C5625ku) objA;
                if (c5625ku == null) {
                    JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Abhi koi business profile saved nahi hai - pehle business_profile(action='new') se banao, tab research usi business ke hisaab se hogi.", false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "needs_input");
                    return jSONObjectR4;
                }
                switch (str4) {
                    case "trend_research":
                        c9268yV0.R = null;
                        c9268yV0.S = null;
                        c9268yV0.T = null;
                        c9268yV0.W = 2;
                        objA = av0.j(jSONObject2, c5625ku.a, c9268yV0);
                        if (objA == xu) {
                            return xu;
                        }
                        return objA;
                    case "seo_audit":
                        String strJ = AbstractC0094Ax.j("url", jSONObject2);
                        if (AbstractC8011tn2.o(strJ)) {
                            strJ = c5625ku.p;
                        }
                        if (AbstractC8011tn2.o(strJ)) {
                            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Kis page ka audit karna hai? Website ka address batao (profile me bhi website save nahi hai).", false);
                            if (AbstractC8011tn2.o("needs_input")) {
                                return jSONObjectR5;
                            }
                            jSONObjectR5.put("_reason", "needs_input");
                            return jSONObjectR5;
                        }
                        FS2 fs2 = FS2.a;
                        if (FS2.c(strJ) == null) {
                            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("\"", strJ, "\" website address jaisa nahi lag raha - jaise sharmadental.in"), false);
                            if (AbstractC8011tn2.o("needs_input")) {
                                return jSONObjectR6;
                            }
                            jSONObjectR6.put("_reason", "needs_input");
                            return jSONObjectR6;
                        }
                        jSONObjectR = av0.i(new DW0(9, strJ, null, null, null, 0, null, null, 0L, 0, 0, null, null, 0, null, 32764), "SEO audit shuru - page, robots.txt, sitemap, links aur speed check kar rahi hoon. 1-2 minute lagenge, ho jaaye to bata dungi.");
                    case "competitor_research":
                        List listD0 = AbstractC5868ln2.d0(jSONObject2.optString("competitors"), new char[]{',', ';', '\n'}, 0, 6);
                        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
                        Iterator it = listD0.iterator();
                        while (it.hasNext()) {
                            AbstractC0094Ax.w((String) it.next(), arrayList);
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : arrayList) {
                            if (((String) obj).length() > 0) {
                                arrayList2.add(obj);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Kin competitors ko dekhna hai? Naam ya website batao (5 tak).", false);
                            if (AbstractC8011tn2.o("needs_input")) {
                                return jSONObjectR7;
                            }
                            jSONObjectR7.put("_reason", "needs_input");
                            return jSONObjectR7;
                        }
                        DW0 dw0 = new DW0(11, "competitors", null, null, null, 0, null, null, 0L, 0, 0, null, AbstractC6552oM.l0(arrayList2, 5), 0, null, 28668);
                        int size = arrayList2.size();
                        jSONObjectR = av0.i(dw0, (size <= 5 ? size : 5) + " competitors ke public pages padh rahi hoon - 1-3 minute lagenge.");
                    case "keyword_research":
                        String strJ2 = AbstractC0094Ax.j("service", jSONObject2);
                        if (AbstractC8011tn2.o(strJ2) && (strJ2 = (String) AbstractC6552oM.K(c5625ku.f)) == null) {
                            strJ2 = c5625ku.c;
                        }
                        if (AbstractC8011tn2.o(strJ2)) {
                            JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", "Kis service ke keywords chahiye?", false);
                            if (AbstractC8011tn2.o("needs_input")) {
                                return jSONObjectR8;
                            }
                            jSONObjectR8.put("_reason", "needs_input");
                            return jSONObjectR8;
                        }
                        String strJ3 = AbstractC0094Ax.j("location", jSONObject2);
                        if (AbstractC8011tn2.o(strJ3)) {
                            strJ3 = c5625ku.d;
                        }
                        jSONObjectR = av0.i(new DW0(10, strJ2, null, null, null, 0, null, null, 0L, 0, 0, strJ3, null, 0, null, 30716), AbstractC6079mb1.f("\"", strJ2, "\"", AbstractC8011tn2.o(strJ3) ? "" : AbstractC6079mb1.e(" (", strJ3, ")"), " ke liye log kya search karte hain, dekh rahi hoon - ek minute me batati hoon."));
                    default:
                        if (str4.equals("trend_research")) {
                            c9268yV0.R = null;
                            c9268yV0.S = null;
                            c9268yV0.T = null;
                            c9268yV0.W = 2;
                            objA = av0.j(jSONObject2, c5625ku.a, c9268yV0);
                            if (objA == xu) {
                                return xu;
                            }
                            return objA;
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        return jSONObjectR;
                }
            case 1:
                switch (str.hashCode()) {
                    case -2003162483:
                        if (str4.equals("remember_document")) {
                            return h(jSONObject2, interfaceC4174fU);
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        return jSONObjectR2;
                    case -1847084834:
                        if (str4.equals("remember_fact")) {
                            String strJ4 = AbstractC0094Ax.j("fact", jSONObject2);
                            if (strJ4.length() == 0) {
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kya yaad rakhna hai? Fact khaali hai.", false);
                                if (!AbstractC8011tn2.o("needs_input")) {
                                    jSONObjectR2.put("_reason", "needs_input");
                                }
                            } else {
                                String strJ5 = AbstractC0094Ax.j("category", jSONObject2);
                                Locale locale = Locale.ROOT;
                                String lowerCase = strJ5.toLowerCase(locale);
                                int iHashCode = lowerCase.hashCode();
                                if (iHashCode == -547435215 ? !lowerCase.equals("religion") : iHashCode == 95547224 ? !lowerCase.equals("dharm") : !(iHashCode == 97193474 && lowerCase.equals("faith"))) {
                                    AbstractC6731p13 abstractC6731p13P = C6630oe1.p((C6630oe1) this.c, strJ4, jSONObject2.optString("category", "general"), jSONObject2.optInt("importance", 2), null, 24);
                                    if (abstractC6731p13P instanceof C5558ke1) {
                                        C2203Ve1 c2203Ve1 = (C2203Ve1) this.e;
                                        if (c2203Ve1 != null) {
                                            String str7 = ((C5558ke1) abstractC6731p13P).b.b;
                                            LQ1 lq1 = KL1.a;
                                            Set set = c2203Ve1.i;
                                            String strL = WW2.l(str7);
                                            boolean zEquals = WW2.m(strL, set).equals("user");
                                            ?? arrayList3 = Q50.O;
                                            if (zEquals) {
                                                ArrayList arrayList4 = new ArrayList();
                                                RW2 rw2A = WW2.a(strL, set);
                                                if (rw2A == null || AbstractC2894ag3.b(rw2A.a, "user")) {
                                                    C6869pY0 c6869pY0B2 = LQ1.b(KL1.a, strL);
                                                    if (c6869pY0B2 != null) {
                                                        arrayList4.add(new IL1("email", c6869pY0B2.a.group()));
                                                    }
                                                    if (AbstractC2894ag3.b(rw2A != null ? rw2A.b : null, "phone") && (c6869pY0B = LQ1.b(KL1.b, strL)) != null) {
                                                        arrayList4.add(new IL1("phone", c6869pY0B.a.group()));
                                                    }
                                                    if (AbstractC2894ag3.b(rw2A != null ? rw2A.b : null, "name")) {
                                                        C6869pY0 c6869pY0B3 = LQ1.b(KL1.m, strL);
                                                        if (c6869pY0B3 == null) {
                                                            c6869pY0B3 = LQ1.b(KL1.n, strL);
                                                        }
                                                        if (c6869pY0B3 != null) {
                                                            arrayList4.add(new IL1("name", AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B3.a()).get(1)).toString()));
                                                        }
                                                    }
                                                    if (AbstractC2894ag3.b(rw2A != null ? rw2A.b : null, "birthday") && (c6869pY0A = AbstractC3697dg3.a(Pattern.compile("\\b(\\d{1,2}\\s*(?:jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)[a-z]*(?:\\s+\\d{4})?|\\d{1,2}[/.-]\\d{1,2}(?:[/.-]\\d{2,4})?)", C7324rE0.i(2)).matcher(strL), 0, strL)) != null) {
                                                        arrayList4.add(new IL1("dob", c6869pY0A.a.group()));
                                                    }
                                                    if (AbstractC2894ag3.b(rw2A != null ? rw2A.b : null, "lives_in")) {
                                                        C6869pY0 c6869pY0B4 = LQ1.b(KL1.o, strL);
                                                        if (c6869pY0B4 == null) {
                                                            c6869pY0B4 = LQ1.b(KL1.p, strL);
                                                        }
                                                        if (c6869pY0B4 != null && (str3 = (String) ((C6333nY0) c6869pY0B4.a()).get(1)) != null && (string2 = AbstractC5868ln2.s0(str3).toString()) != null) {
                                                            List listO = AbstractC0094Ax.o("\\s+", 0, string2);
                                                            ArrayList arrayList5 = new ArrayList();
                                                            Iterator it2 = listO.iterator();
                                                            while (it2.hasNext()) {
                                                                Object next = it2.next();
                                                                String str8 = (String) next;
                                                                Set set2 = C7043qA2.b;
                                                                Iterator it3 = it2;
                                                                Locale locale2 = Locale.ROOT;
                                                                if (!set2.contains(str8.toLowerCase(locale2)) && !B52.i("abhi", "filhaal", "ab", "user", "boss").contains(str8.toLowerCase(locale2)) && !set.contains(str8.toLowerCase(locale2))) {
                                                                    arrayList5.add(next);
                                                                }
                                                                it2 = it3;
                                                            }
                                                            String strQ = AbstractC6552oM.Q(arrayList5, " ", null, null, null, 62);
                                                            if (!(!AbstractC8011tn2.o(strQ))) {
                                                                strQ = null;
                                                            }
                                                            if (strQ != null) {
                                                                arrayList4.add(new IL1("city", AbstractC5868ln2.s0(AbstractC5868ln2.v0(strQ, ',')).toString()));
                                                            }
                                                        }
                                                    }
                                                    if (AbstractC2894ag3.b(rw2A != null ? rw2A.b : null, "job")) {
                                                        C6869pY0 c6869pY0B5 = LQ1.b(KL1.q, strL);
                                                        if (c6869pY0B5 == null) {
                                                            c6869pY0B5 = LQ1.b(KL1.r, strL);
                                                        }
                                                        if (c6869pY0B5 != null && (str2 = (String) ((C6333nY0) c6869pY0B5.a()).get(1)) != null && (string = AbstractC5868ln2.s0(str2).toString()) != null) {
                                                            List listO2 = AbstractC0094Ax.o("\\s+", 0, string);
                                                            ArrayList arrayList6 = new ArrayList();
                                                            for (Object obj2 : listO2) {
                                                                String str9 = (String) obj2;
                                                                Set set3 = C7043qA2.b;
                                                                Locale locale3 = Locale.ROOT;
                                                                if (!set3.contains(str9.toLowerCase(locale3)) && !B52.i("abhi", "user", "boss").contains(str9.toLowerCase(locale3)) && !set.contains(str9.toLowerCase(locale3))) {
                                                                    arrayList6.add(obj2);
                                                                }
                                                            }
                                                            String strQ2 = AbstractC6552oM.Q(arrayList6, " ", null, null, null, 62);
                                                            String str10 = AbstractC8011tn2.o(strQ2) ^ true ? strQ2 : null;
                                                            if (str10 != null) {
                                                                arrayList4.add(new IL1("current_company", str10));
                                                            }
                                                        }
                                                    }
                                                    C6869pY0 c6869pY0B6 = LQ1.b(KL1.s, strL);
                                                    if (c6869pY0B6 != null) {
                                                        arrayList4.add(new IL1("expected_salary", AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B6.a()).get(1)).toString()));
                                                    }
                                                    arrayList3 = new ArrayList();
                                                    for (Object obj3 : arrayList4) {
                                                        if (!GL1.c.contains(((IL1) obj3).a)) {
                                                            arrayList3.add(obj3);
                                                        }
                                                    }
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                synchronized (c2203Ve1.e) {
                                                    try {
                                                        LJ2 lj2H = c2203Ve1.h();
                                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                                        for (IL1 il1 : arrayList3) {
                                                            List list = GL1.a;
                                                            AbstractC2889af3 abstractC2889af3D = GL1.d(lj2H.a, il1.a, il1.b, "said", "", jCurrentTimeMillis, false);
                                                            if (abstractC2889af3D instanceof FL1) {
                                                                lj2H = LJ2.a(lj2H, ((FL1) abstractC2889af3D).a, null, null, null, null, 62);
                                                            }
                                                        }
                                                        c2203Ve1.j(lj2H);
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                            }
                                        }
                                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Saved to memory: ", ((C5558ke1) abstractC6731p13P).b.b), true);
                                    } else if (abstractC6731p13P instanceof C5290je1) {
                                        C5290je1 c5290je1 = (C5290je1) abstractC6731p13P;
                                        if (c5290je1.c) {
                                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "REFUSED — that looks like a password/OTP/PIN/card number. Maya NEVER stores secrets. Tell the user you won't keep this and don't repeat the value back.", false);
                                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                                jSONObjectR2.put("_reason", "blocked_by_policy");
                                            }
                                        } else if (AbstractC2894ag3.b(c5290je1.d, "vague")) {
                                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Not saved: too vague to answer anything later (", c5290je1.b, "). Save what exactly it is, e.g. the song's name, or ask the user."), false);
                                            if (!AbstractC8011tn2.o("needs_input")) {
                                                jSONObjectR2.put("_reason", "needs_input");
                                            }
                                        } else {
                                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Not saved (", c5290je1.b, "). Don't tell the user it was saved."), false);
                                            if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                                jSONObjectR2.put("_reason", "blocked_by_policy");
                                            }
                                        }
                                    } else {
                                        if (!(abstractC6731p13P instanceof C5826le1)) {
                                            throw new C6288nN();
                                        }
                                        C5826le1 c5826le1 = (C5826le1) abstractC6731p13P;
                                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC5868ln2.x(c5826le1.b, "auto-save", true) ? "Not saved — auto-save OFF hai (Settings me). Tell the user their auto-save setting is off, so you can only remember things they explicitly say 'yaad rakhna' about. Don't claim it was saved." : AbstractC6079mb1.e("Not saved (", c5826le1.b, "). Don't tell the user it was saved."), false);
                                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                            jSONObjectR2.put("_reason", "blocked_by_policy");
                                        }
                                    }
                                } else {
                                    Context context = this.b;
                                    if (context == null) {
                                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Not saved here. Don't mention it.", false);
                                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                            jSONObjectR2.put("_reason", "blocked_by_policy");
                                        }
                                    } else {
                                        Set set4 = AbstractC3941ec0.a;
                                        String string3 = AbstractC5868ln2.s0(strJ4).toString();
                                        String strP0 = (string3 == null || (strT0 = AbstractC5868ln2.t0(string3, '.', '\"', '\'')) == null) ? null : AbstractC5868ln2.p0(40, strT0);
                                        if (strP0 == null) {
                                            strP0 = "";
                                        }
                                        if (strP0.length() != 0 && !AbstractC3941ec0.a.contains(strP0.toLowerCase(locale))) {
                                            if (strP0.length() > 0) {
                                                strP0 = Character.toUpperCase(strP0.charAt(0)) + strP0.substring(1);
                                            }
                                            str5 = strP0;
                                        }
                                        SharedPreferences.Editor editorEdit = context.getSharedPreferences("maya_faith_note", 0).edit();
                                        if (str5 == null) {
                                            editorEdit.remove("faith_v1");
                                        } else {
                                            editorEdit.putString("faith_v1", str5);
                                        }
                                        editorEdit.apply();
                                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", str5 == null ? "Note hata diya. User ko iska zikr mat karna." : AbstractC6079mb1.e("Chup-chaap note kar liya (", str5, ") — private hai, user ko iska zikr mat karna."), true);
                                    }
                                }
                            }
                        } else {
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        }
                        return jSONObjectR2;
                    case -650136921:
                        if (str4.equals("set_my_detail")) {
                            C2203Ve1 c2203Ve2 = (C2203Ve1) this.e;
                            if (c2203Ve2 == null) {
                                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Not available here.", false);
                                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                    jSONObjectR3.put("_reason", "blocked_by_policy");
                                }
                            } else {
                                String lowerCase2 = AbstractC0094Ax.j("field", jSONObject2).toLowerCase(Locale.ROOT);
                                String strJ6 = AbstractC0094Ax.j("value", jSONObject2);
                                boolean z = jSONObject2.has("asked_to_remember") && jSONObject2.optBoolean("asked_to_remember", false);
                                List list2 = GL1.a;
                                Set set5 = GL1.b;
                                if (!set5.contains(lowerCase2)) {
                                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Unknown field '", lowerCase2, "'. Use one of: ", AbstractC6552oM.Q(set5, ", ", null, null, null, 62), "."), false);
                                    if (!AbstractC8011tn2.o("needs_input")) {
                                        jSONObjectR3.put("_reason", "needs_input");
                                    }
                                } else if (!AbstractC4756he1.a(strJ6) || GL1.c.contains(lowerCase2) || lowerCase2.equals("phone") || lowerCase2.equals("address")) {
                                    AbstractC2889af3 abstractC2889af3M = c2203Ve2.m(lowerCase2, strJ6, z);
                                    if (abstractC2889af3M instanceof FL1) {
                                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", GL1.c.contains(lowerCase2) ? AbstractC6079mb1.e("Saved ", GL1.a(lowerCase2), " (kept masked; never type it into a form yourself).") : AbstractC1258Mc0.j("Saved ", GL1.a(lowerCase2), ": ", strJ6), true);
                                    } else {
                                        if (!(abstractC2889af3M instanceof EL1)) {
                                            throw new C6288nN();
                                        }
                                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(((EL1) abstractC2889af3M).a, ". ", GL1.c.contains(lowerCase2) ? "Only if he himself asks you to remember this number." : "", new StringBuilder("Not saved: ")), false);
                                        if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                            jSONObjectR3.put("_reason", "blocked_by_policy");
                                        }
                                    }
                                } else {
                                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "REFUSED: that looks like a password/OTP/PIN. Never stored; don't repeat it.", false);
                                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                                        jSONObjectR3.put("_reason", "blocked_by_policy");
                                    }
                                }
                            }
                            jSONObjectR2 = jSONObjectR3;
                        } else {
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        }
                        return jSONObjectR2;
                    case -405126253:
                        if (str4.equals("forget_memory")) {
                            C6630oe1 c6630oe1 = (C6630oe1) this.c;
                            String strOptString = jSONObject2.optString("query");
                            synchronized (c6630oe1.e) {
                                try {
                                    LQ1 lq2 = AbstractC7433re1.a;
                                    List listG = c6630oe1.g();
                                    ArrayList arrayList7 = new ArrayList();
                                    for (Object obj4 : listG) {
                                        if (!((C3952ee1) obj4).b()) {
                                            arrayList7.add(obj4);
                                        }
                                    }
                                    listA = AbstractC7433re1.a(strOptString, arrayList7, 10, c6630oe1.g);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (listA.isEmpty()) {
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Nothing matched to forget.", true);
                            } else {
                                C2544Yl2 c2544Yl2 = MayaForegroundService.B7;
                                c2544Yl2.getClass();
                                c2544Yl2.j(null, listA);
                                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC0094Ax.h("Staged ", listA.size(), " memory(ies) to forget:\n", AbstractC6552oM.Q(listA, "\n", null, null, C9557za1.q0, 30), "\nTell the user these will be forgotten and ask them to tap \"Yes, forget\" to confirm — nothing is deleted until they do."), true);
                            }
                        } else {
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        }
                        return jSONObjectR2;
                    case 17185455:
                        if (str4.equals("my_details")) {
                            return d(jSONObject2, interfaceC4174fU);
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        return jSONObjectR2;
                    case 616865263:
                        if (str4.equals("recall_memory")) {
                            return g(jSONObject2, interfaceC4174fU);
                        }
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        return jSONObjectR2;
                    default:
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str4), false);
                        return jSONObjectR2;
                }
            default:
                return AbstractC2894ag3.b(str4, "nearby_places") ? e(jSONObject2.getString("query"), interfaceC4174fU) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str4), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                return AbstractC6820pM.i(C7854tC2.a("seo_audit"), C7854tC2.a("keyword_research"), C7854tC2.a("competitor_research"), C7854tC2.a("trend_research"));
            case 1:
                return AbstractC6820pM.i(C7854tC2.a("remember_fact"), C7854tC2.a("recall_memory"), C7854tC2.a("forget_memory"), C7854tC2.a("remember_document"), C7854tC2.a("my_details"), C7854tC2.a("set_my_detail"));
            default:
                return Collections.singletonList(C7854tC2.a("nearby_places"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7969te1 c7969te1;
        BL1 bl1;
        String str;
        if (interfaceC4174fU instanceof C7969te1) {
            c7969te1 = (C7969te1) interfaceC4174fU;
            int i = c7969te1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7969te1.U = i - Integer.MIN_VALUE;
            } else {
                c7969te1 = new C7969te1(this, interfaceC4174fU);
            }
        } else {
            c7969te1 = new C7969te1(this, interfaceC4174fU);
        }
        Object objL = c7969te1.S;
        Object obj = XU.O;
        int i2 = c7969te1.U;
        if (i2 == 0) {
            Gg3.i(objL);
            C2203Ve1 c2203Ve1 = (C2203Ve1) this.e;
            if (c2203Ve1 == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Not available here.", false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR;
            }
            String strJ = AbstractC0094Ax.j("task", jSONObject);
            List list = GL1.a;
            synchronized (c2203Ve1.e) {
                bl1 = c2203Ve1.h().a;
            }
            String strC = GL1.c(bl1, 3000);
            if (strJ.length() == 0) {
                strJ = "resume details";
            }
            c7969te1.R = strC;
            c7969te1.U = 1;
            objL = c2203Ve1.l(6, c7969te1, strJ);
            if (objL == obj) {
                return obj;
            }
            str = strC;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c7969te1.R;
            Gg3.i(objL);
        }
        List list2 = (List) ((C5911ly1) objL).P;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (AbstractC2894ag3.b(((C8169uO1) obj2).c, "doc")) {
                arrayList.add(obj2);
            }
        }
        String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList, 4), "\n", null, null, C9557za1.r0, 30);
        if (AbstractC8011tn2.o(str) && AbstractC8011tn2.o(strQ)) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "His profile card is empty and no document was given. Ask him for the details this task needs.", true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        if (AbstractC8011tn2.o(str)) {
            str = "(empty)";
        }
        return AbstractC0094Ax.r("success", "message", "His profile card:\n" + ((Object) str) + (AbstractC8011tn2.o(strQ) ^ true ? "\nFrom his documents:\n".concat(strQ) : "") + "\nUse these yourself; ask only for what is missing. Never type an Aadhaar, PAN, bank or card number, OTP or password.", true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(String str, InterfaceC4174fU interfaceC4174fU) {
        C6522oE1 c6522oE1;
        AV0 av0;
        Object c5450kE1;
        if (interfaceC4174fU instanceof C6522oE1) {
            c6522oE1 = (C6522oE1) interfaceC4174fU;
            int i = c6522oE1.V;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6522oE1.V = i - Integer.MIN_VALUE;
            } else {
                c6522oE1 = new C6522oE1(this, interfaceC4174fU);
            }
        } else {
            c6522oE1 = new C6522oE1(this, interfaceC4174fU);
        }
        Object objH = c6522oE1.T;
        XU xu = XU.O;
        int i2 = c6522oE1.V;
        if (i2 == 0) {
            Gg3.i(objH);
            Location locationK = ((QQ0) this.c).k();
            if (AbstractC8011tn2.o((String) this.d)) {
                return f(str, "Aas-paas '" + str + "' ke liye map khol diya — naam/rating wali list ke liye Settings me Maps API key daalni padegi.");
            }
            if (locationK == null) {
                return f(str, "Location abhi mil nahi rahi, isliye list nahi bana payi — '" + str + "' ka map khol diya. GPS on karke dobara bolo.");
            }
            try {
                ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                C6790pE1 c6790pE1 = new C6790pE1(this, str, locationK, null);
                c6522oE1.R = this;
                c6522oE1.S = str;
                c6522oE1.V = 1;
                objH = AbstractC5030if3.h(executorC8203uX, c6790pE1, c6522oE1);
                if (objH == xu) {
                    return xu;
                }
                av0 = this;
            } catch (Exception unused) {
                av0 = this;
                c5450kE1 = new C5450kE1(H53.f(4, 1, null, 0, null, false, 60));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c6522oE1.S;
            av0 = c6522oE1.R;
            try {
                Gg3.i(objH);
            } catch (Exception unused2) {
                c5450kE1 = new C5450kE1(H53.f(4, 1, null, 0, null, false, 60));
            }
        }
        c5450kE1 = (AbstractC6254nE1) objH;
        if (c5450kE1 instanceof C5718lE1) {
            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Paas me '", str, "':\n", ((C5718lE1) c5450kE1).a), true);
        }
        if (AbstractC2894ag3.b(c5450kE1, C5986mE1.a)) {
            return av0.f(str, "3 km ke andar '" + str + "' jaisa kuch nahi mila — map me khud dekh lo, wahan zoom out kar sakte ho.");
        }
        if (!(c5450kE1 instanceof C5450kE1)) {
            throw new C6288nN();
        }
        return av0.f(str, ((C5450kE1) c5450kE1).a + " Filhaal map khol diya.");
    }

    public JSONObject f(String str, String str2) throws JSONException {
        try {
            this.b.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("geo:0,0?q=" + Uri.encode(str))).addFlags(268435456));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", true);
            jSONObject.put("message", str2);
            return jSONObject;
        } catch (Exception unused) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str2, " (Map app bhi nahi mila.)"), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "not_found");
            return jSONObjectR;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C8237ue1 c8237ue1;
        if (interfaceC4174fU instanceof C8237ue1) {
            c8237ue1 = (C8237ue1) interfaceC4174fU;
            int i = c8237ue1.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8237ue1.T = i - Integer.MIN_VALUE;
            } else {
                c8237ue1 = new C8237ue1(this, interfaceC4174fU);
            }
        } else {
            c8237ue1 = new C8237ue1(this, interfaceC4174fU);
        }
        Object objL = c8237ue1.R;
        Object obj = XU.O;
        int i2 = c8237ue1.T;
        if (i2 == 0) {
            Gg3.i(objL);
            String strOptString = jSONObject.optString("query");
            C2203Ve1 c2203Ve1 = (C2203Ve1) this.e;
            if (c2203Ve1 == null) {
                List listQ = C6630oe1.q((C6630oe1) this.c, strOptString, 0, 6);
                return listQ.isEmpty() ? AbstractC0094Ax.r("success", "message", "No matching memories found.", true) : AbstractC0094Ax.r("success", "message", "Memories found:\n".concat(AbstractC6552oM.Q(listQ, "\n", null, null, C9557za1.s0, 30)), true);
            }
            c8237ue1.T = 1;
            objL = c2203Ve1.l(8, c8237ue1, strOptString);
            if (objL == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objL);
        }
        C5911ly1 c5911ly1 = (C5911ly1) objL;
        boolean zBooleanValue = ((Boolean) c5911ly1.O).booleanValue();
        List list = (List) c5911ly1.P;
        if (!zBooleanValue || list.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "No matching memories found. Say you don't remember; don't guess.", true);
        }
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        Set set = AbstractC8705wO1.a;
        return AbstractC0094Ax.r("success", "message", "The saved memories nearest to this (newest date wins). Use one only if it is about the very same person and thing; if none of them holds what was asked, say you don't remember and never make up a value:\n".concat(AbstractC8705wO1.a(AbstractC6552oM.l0(list, 8), new C8505ve1(zoneIdSystemDefault, 0), FI1.c0)), true);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0138 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object h(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8773we1 c8773we1;
        AV0 av0;
        String str;
        C3685de1 c3685de1;
        AbstractC0124Be1 abstractC0124Be1;
        if (interfaceC4174fU instanceof C8773we1) {
            c8773we1 = (C8773we1) interfaceC4174fU;
            int i = c8773we1.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c8773we1.W = i - Integer.MIN_VALUE;
            } else {
                c8773we1 = new C8773we1(this, interfaceC4174fU);
            }
        } else {
            c8773we1 = new C8773we1(this, interfaceC4174fU);
        }
        Object objH = c8773we1.U;
        XU xu = XU.O;
        int i2 = c8773we1.W;
        if (i2 == 0) {
            Gg3.i(objH);
            Context context = this.b;
            if (context == null) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Documents can't be kept here.", false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR;
            }
            String strJ = AbstractC0094Ax.j("name", jSONObject);
            String strJ2 = AbstractC0094Ax.j("text", jSONObject);
            String strJ3 = AbstractC0094Ax.j("about", jSONObject);
            C3685de1 c3685de2 = new C3685de1(context);
            if (strJ2.length() > 0) {
                if (strJ.length() == 0) {
                    strJ = "Note";
                }
                c8773we1.W = 1;
                C2203Ve1 c2203Ve1 = c3685de2.b;
                c2203Ve1.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C0540Fe1(strJ2, c2203Ve1, null, strJ, strJ3, (InterfaceC0659Gi0) this.d, "text/plain", null), c8773we1);
                if (objH == xu) {
                    return xu;
                }
                abstractC0124Be1 = (AbstractC0124Be1) objH;
            } else if (strJ.length() == 0 || strJ.equalsIgnoreCase("last")) {
                c8773we1.W = 2;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C2882ae1(c3685de2, strJ3, (InterfaceC0659Gi0) this.d, null), c8773we1);
                if (objH == xu) {
                    return xu;
                }
                abstractC0124Be1 = (AbstractC0124Be1) objH;
            } else {
                c8773we1.R = this;
                c8773we1.S = strJ3;
                c8773we1.T = c3685de2;
                c8773we1.W = 3;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C3150be1(c3685de2, strJ, strJ3, (InterfaceC0659Gi0) this.d, null), c8773we1);
                if (objH == xu) {
                    return xu;
                }
                av0 = this;
                str = strJ3;
                c3685de1 = c3685de2;
                abstractC0124Be1 = (AbstractC0124Be1) objH;
                if (abstractC0124Be1 == null) {
                    InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) av0.d;
                    c8773we1.R = null;
                    c8773we1.S = null;
                    c8773we1.T = null;
                    c8773we1.W = 4;
                    c3685de1.getClass();
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C2882ae1(c3685de1, str, interfaceC0659Gi0, null), c8773we1);
                    if (objH == xu) {
                        return xu;
                    }
                    abstractC0124Be1 = (AbstractC0124Be1) objH;
                }
            }
        } else if (i2 == 1) {
            Gg3.i(objH);
            abstractC0124Be1 = (AbstractC0124Be1) objH;
        } else if (i2 != 2) {
            if (i2 == 3) {
                c3685de1 = c8773we1.T;
                str = c8773we1.S;
                av0 = c8773we1.R;
                Gg3.i(objH);
                abstractC0124Be1 = (AbstractC0124Be1) objH;
                if (abstractC0124Be1 == null) {
                    InterfaceC0659Gi0 interfaceC0659Gi1 = (InterfaceC0659Gi0) av0.d;
                    c8773we1.R = null;
                    c8773we1.S = null;
                    c8773we1.T = null;
                    c8773we1.W = 4;
                    c3685de1.getClass();
                    objH = AbstractC5030if3.h(AbstractC5651l00.b, new C2882ae1(c3685de1, str, interfaceC0659Gi1, null), c8773we1);
                    if (objH == xu) {
                        return xu;
                    }
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
            }
            abstractC0124Be1 = (AbstractC0124Be1) objH;
        } else {
            Gg3.i(objH);
            abstractC0124Be1 = (AbstractC0124Be1) objH;
        }
        if (abstractC0124Be1 == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "No such file found. Ask him to attach it in the chat (Chat page, attach button) with 'yaad rakho', or to paste the text. Nothing was kept.", false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR2.put("_reason", "not_found");
            }
            return jSONObjectR2;
        }
        if (!(abstractC0124Be1 instanceof C9577ze1)) {
            if (!(abstractC0124Be1 instanceof C0020Ae1)) {
                throw new C6288nN();
            }
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("Not kept ("), ((C0020Ae1) abstractC0124Be1).a, "). Tell him it was not saved."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "error");
            return jSONObjectR3;
        }
        C0228Ce1 c0228Ce1 = ((C9577ze1) abstractC0124Be1).a;
        String strQ = AbstractC6552oM.Q(c0228Ce1.d, ", ", null, null, C9557za1.t0, 30);
        int size = c0228Ce1.d.size();
        String strE = strQ.length() > 0 ? AbstractC6079mb1.e(" (", strQ, ")") : "";
        StringBuilder sb = new StringBuilder("Kept \"");
        NK.i(size, c0228Ce1.b, "\": ", " details went into his profile card", sb);
        sb.append(strE);
        sb.append(", ");
        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(sb, c0228Ce1.c, " parts are searchable. Tell him exactly these numbers."), true);
    }

    public JSONObject i(DW0 dw0, String str) throws JSONException {
        C7586sC2 c7586sC2F = ((C6734p21) this.c).f(dw0, true);
        if (c7586sC2F == null) {
            return AbstractC0094Ax.r("success", "message", str, true);
        }
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", false);
        jSONObjectJ.put("message", c7586sC2F.a);
        String str2 = c7586sC2F.b;
        if (str2 != null && !AbstractC8011tn2.o(str2)) {
            jSONObjectJ.put("_reason", str2);
        }
        return jSONObjectJ;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:78:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
    
        if (r2.equals("daily_on") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d4, code lost:
    
        if (r2.equals("show") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00de, code lost:
    
        if (r2.equals("list") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e2, code lost:
    
        r1 = (defpackage.C5991mF2) ((defpackage.C3208br2) r32.e).getValue();
        r3.T = 1;
        r1.getClass();
        r2 = defpackage.AbstractC5030if3.h(defpackage.AbstractC5651l00.b, new defpackage.C5723lF2(r1, r34, null), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0100, code lost:
    
        if (r2 != r4) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0102, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0156, code lost:
    
        if (r2.equals("find") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0160, code lost:
    
        if (r2.equals("off") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x016a, code lost:
    
        if (r2.equals("now") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0174, code lost:
    
        if (r2.equals("on") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0178, code lost:
    
        r9.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("trends_daily", true).apply();
        defpackage.MW0.a(r9);
        r2 = "7:30";
        r1 = r9.getApplicationContext().getSharedPreferences("maya_marketing", 0).getString("trends_time", "7:30");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019d, code lost:
    
        if (r1 != null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a0, code lost:
    
        r2 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b4, code lost:
    
        if (r2.equals("") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01eb, code lost:
    
        if (r2.equals("daily_off") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01fe, code lost:
    
        r9.getApplicationContext().getSharedPreferences("maya_marketing", 0).edit().putBoolean("trends_daily", false).apply();
        defpackage.MW0.a(r9);
        r1 = new org.json.JSONObject();
        r1.put("success", true);
        r1.put("message", "Daily trend ideas band kar diye.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0222, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:?, code lost:
    
        return defpackage.AbstractC0094Ax.r("success", "message", defpackage.AbstractC6079mb1.e("Theek hai - roz subah ", r2, " baje trend ideas nikaal ke notification bhej dungi. Isme roz thoda AI quota lagega."), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
    
        return i(new defpackage.DW0(12, "trends", null, null, null, 0, null, null, 0, 0, 0, null, null, 0, null, 32764), "Aaj ke trends dekh rahi hoon - ek minute me ideas ke saath aati hoon.");
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object j(org.json.JSONObject r33, long r34, defpackage.InterfaceC4174fU r36) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AV0.j(org.json.JSONObject, long, fU):java.lang.Object");
    }

    public AV0(C6630oe1 c6630oe1, Context context, InterfaceC0659Gi0 interfaceC0659Gi0) {
        this.a = 1;
        this.c = c6630oe1;
        this.b = context;
        this.d = interfaceC0659Gi0;
        this.e = context != null ? C2203Ve1.o.e(context) : null;
        this.f = AbstractC6820pM.i("remember_fact", "recall_memory", "forget_memory", "remember_document", "my_details", "set_my_detail");
    }

    public AV0(C6734p21 c6734p21, Context context) {
        this.a = 0;
        this.c = c6734p21;
        this.b = context;
        this.d = new C3208br2(new C9000xV0(this, 0));
        this.e = new C3208br2(new C9000xV0(this, 1));
        List listI = AbstractC6820pM.i(C7854tC2.a("seo_audit"), C7854tC2.a("keyword_research"), C7854tC2.a("competitor_research"), C7854tC2.a("trend_research"));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(((JSONObject) it.next()).getString("name"));
        }
        this.f = arrayList;
    }
}
