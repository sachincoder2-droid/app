package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: iY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4994iY implements InterfaceC3035bC2 {
    public static volatile C4246fj2 e;
    public final /* synthetic */ int a;
    public final List b;
    public final Object c;
    public final Object d;

    public C4994iY(C2240Vn2 c2240Vn2, S12 s12) {
        this.a = 2;
        this.c = c2240Vn2;
        this.d = s12;
        this.b = AbstractC6820pM.i("translate_text", "get_news");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x006d, code lost:
    
        if (defpackage.C1200Ln1.f(r11, null).a == 3) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final int h(defpackage.C0661Gi2 r8, defpackage.C4246fj2 r9, defpackage.UH0 r10, java.lang.String r11, long r12) {
        /*
            r0 = 0
            r10 = 3
            java.lang.String r2 = defpackage.C0675Gm0.S(r10, r0)
            r3 = 0
            r4 = 1
            no r5 = defpackage.C1799Rh1.a0     // Catch: java.lang.Throwable -> L17
            if (r5 == 0) goto L15
            boolean r5 = r5.a()     // Catch: java.lang.Throwable -> L17
            if (r5 != r4) goto L15
            r5 = r4
            goto L19
        L15:
            r5 = r3
            goto L19
        L17:
            r5 = move-exception
            goto L1e
        L19:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch: java.lang.Throwable -> L17
            goto L24
        L1e:
            NU1 r6 = new NU1
            r6.<init>(r5)
            r5 = r6
        L24:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            boolean r7 = r5 instanceof defpackage.NU1
            if (r7 == 0) goto L2b
            r5 = r6
        L2b:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r9 == 0) goto L3f
            fJ2 r6 = defpackage.C4133fJ2.a
            long r6 = r9.d
            boolean r9 = defpackage.C4133fJ2.b(r6)
            if (r9 == 0) goto L3f
            r9 = r4
            goto L40
        L3f:
            r9 = r3
        L40:
            long r6 = defpackage.C0675Gm0.W
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4d
            long r0 = defpackage.UH0.c
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 < 0) goto L4d
            r3 = r4
        L4d:
            r0 = 0
            r1 = 6
            if (r8 != 0) goto L73
            r8 = 2
            if (r3 == 0) goto L63
            boolean r9 = defpackage.AbstractC6392nk2.c(r2)
            if (r9 != 0) goto L5b
            goto L63
        L5b:
            java.util.List r9 = defpackage.AbstractC6392nk2.f
            int r9 = defpackage.AbstractC6392nk2.r(r11, r9)
            if (r9 == r4) goto L65
        L63:
            r10 = r8
            goto Laa
        L65:
            if (r5 != 0) goto L71
            Jn1 r8 = defpackage.C1200Ln1.f(r11, r0)
            int r8 = r8.a
            if (r8 != r10) goto L71
        L6f:
            r10 = r1
            goto Laa
        L71:
            r10 = r4
            goto Laa
        L73:
            long r6 = r8.b
            long r12 = r12 - r6
            r6 = 60000(0xea60, double:2.9644E-319)
            int r12 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r12 <= 0) goto L7e
            goto Laa
        L7e:
            java.lang.String r12 = r8.a
            boolean r12 = defpackage.AbstractC2894ag3.b(r11, r12)
            if (r12 == 0) goto L8a
            if (r9 != 0) goto L8a
            r10 = 4
            goto Laa
        L8a:
            java.util.List r9 = defpackage.AbstractC6392nk2.f
            int r9 = defpackage.AbstractC6392nk2.r(r11, r9)
            if (r9 == r4) goto L94
            r10 = 5
            goto Laa
        L94:
            if (r5 != 0) goto L9f
            Jn1 r9 = defpackage.C1200Ln1.f(r11, r0)
            int r9 = r9.a
            if (r9 != r10) goto L9f
            goto L6f
        L9f:
            boolean r8 = r8.c
            if (r8 != 0) goto L71
            boolean r8 = defpackage.AbstractC6392nk2.c(r2)
            if (r8 != 0) goto L71
            r10 = 7
        Laa:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4994iY.h(Gi2, fj2, UH0, java.lang.String, long):int");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        int size;
        switch (this.a) {
            case 0:
                if (!AbstractC2894ag3.b(str, "delegate_task")) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                }
                String string = jSONObject.getString("task");
                String string2 = AbstractC5868ln2.s0(jSONObject.optString("context", "")).toString();
                C2546Ym0 c2546Ym0 = new C2546Ym0((String) this.c);
                C2055Tt1 c2055Tt1 = new C2055Tt1((String) this.d);
                if (!c2546Ym0.i() && !c2055Tt1.i()) {
                    return AbstractC0094Ax.r("success", "message", "Sub-agent ke liye Groq ya OpenRouter API key Settings > Advanced me daalni padegi — abhi koi set nahi hai.", false);
                }
                if (!AbstractC8011tn2.o(string2)) {
                    string = NK.g(string, "\n\nContext:\n", string2);
                }
                return AbstractC5030if3.h(AbstractC5651l00.b, new C4726hY(c2546Ym0, string, c2055Tt1, null), interfaceC4174fU);
            case 1:
                boolean zB = AbstractC2894ag3.b(str, "list_event_triggers");
                V70 v70 = (V70) this.d;
                if (zB) {
                    if (!v70.c()) {
                        return AbstractC0094Ax.r("success", "message", "Event announcements abhi poori tarah band hain. User bole to set_event_trigger se 'sab' on kar do.", true);
                    }
                    ArrayList arrayListB = v70.b();
                    if (arrayListB.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", "Abhi koi bhi event announcement on nahi hai.", true);
                    }
                    C5954m70 c5954m70 = D70.o0;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : c5954m70) {
                        if (!arrayListB.contains((D70) obj)) {
                            arrayList.add(obj);
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye events main khud bata deti hoon: ", AbstractC6552oM.Q(arrayListB, ", ", null, null, C5120j10.r0, 30), arrayList.isEmpty() ? "." : AbstractC6079mb1.e(". Band hain: ", AbstractC6552oM.Q(arrayList, ", ", null, null, C5120j10.s0, 30), ".")), true);
                }
                if (!AbstractC2894ag3.b(str, "set_event_trigger")) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
                }
                String strJ = AbstractC0094Ax.j("event", jSONObject);
                boolean zOptBoolean = jSONObject.optBoolean("on", true);
                int iOptInt = jSONObject.has("level") ? jSONObject.optInt("level", -1) : -1;
                if (strJ.length() == 0) {
                    return AbstractC0094Ax.r("success", "message", "Kaunsa event? User ke shabd me batao — jaise 'charging' ya 'battery'.", false);
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.c;
                if (iOptInt > 0 && zOptBoolean) {
                    D70.T.getClass();
                    List<D70> listB = Rg3.B(strJ);
                    if (!listB.isEmpty()) {
                        for (D70 d70 : listB) {
                            D70 d71 = D70.X;
                            if (d70 == d71 || d70 == D70.Y) {
                                v70.a.edit().putInt("_battery_low_pct", AbstractC9316yf3.i(iOptInt, 11, 95)).apply();
                                if (!v70.c()) {
                                    v70.d(true);
                                }
                                v70.a.edit().putBoolean(d71.O, true).apply();
                                interfaceC0035Ai0.a();
                                int iA = v70.a();
                                return AbstractC0094Ax.r("success", "message", AbstractC0094Ax.h("Theek hai — battery ", iA, "% tak girte hi bata dungi", iA != iOptInt ? AbstractC1329Mu.e(iOptInt, iA, " (", "% ho nahi sakta, ", "% rakha)") : "", ". User ko chhota sa confirm bol do."), true);
                            }
                        }
                    }
                }
                D70.T.getClass();
                List listB2 = Rg3.B(strJ);
                if (listB2.isEmpty()) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' jaisa koi event trigger nahi hai — ye main abhi khud se bata NAHI sakti. User ko seedha sach bolo, jhootha promise mat karo. list_event_triggers se dekh sakte ho kya-kya bata sakti hoon."), false);
                }
                if (listB2.size() == D70.o0.d()) {
                    v70.d(zOptBoolean);
                } else if (zOptBoolean && !v70.c()) {
                    v70.d(true);
                }
                SharedPreferences.Editor editorEdit = v70.a.edit();
                Iterator it = listB2.iterator();
                while (it.hasNext()) {
                    editorEdit.putBoolean(((D70) it.next()).O, zOptBoolean);
                }
                editorEdit.apply();
                interfaceC0035Ai0.a();
                String strQ = AbstractC6552oM.Q(listB2, ", ", null, null, C5120j10.t0, 30);
                return AbstractC0094Ax.r("success", "message", zOptBoolean ? AbstractC6079mb1.e("Theek hai — ab main ye bataya karungi: ", strQ, ". User ko chhota sa confirm bol do.") : AbstractC6079mb1.e("Ho gaya — ab main ye nahi bataungi: ", strQ, ". User ko chhota sa confirm bol do."), true);
            case 2:
                if (AbstractC2894ag3.b(str, "translate_text")) {
                    return i(AbstractC0094Ax.j("text", jSONObject), AbstractC5868ln2.s0(jSONObject.optString("to_language")).toString(), interfaceC4174fU);
                }
                return AbstractC2894ag3.b(str, "get_news") ? e(AbstractC5868ln2.s0(jSONObject.optString("topic")).toString(), interfaceC4174fU) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            case 3:
                return AbstractC5030if3.h(AbstractC5651l00.b, new DS1(str, this, jSONObject, null), interfaceC4174fU);
            default:
                switch (str.hashCode()) {
                    case -1000560774:
                        if (str.equals("add_favorite")) {
                            return d(jSONObject, interfaceC4174fU);
                        }
                        break;
                    case -75646541:
                        if (str.equals("set_country_code")) {
                            return f(jSONObject.optString("country"), interfaceC4174fU);
                        }
                        break;
                    case 275963060:
                        if (str.equals("sos_alert")) {
                            return g(jSONObject.optBoolean("silent", false), interfaceC4174fU);
                        }
                        break;
                    case 1184196598:
                        if (str.equals("list_favorites")) {
                            List listA = C6887pc0.e.F((Context) this.c).a();
                            if (listA.isEmpty()) {
                                return AbstractC0094Ax.r("success", "message", "Abhi koi favorite/SOS contact save nahi hai.", true);
                            }
                            List listL0 = AbstractC6552oM.l0(listA, 30);
                            String strQ2 = AbstractC6552oM.Q(listL0, "\n", null, null, C0653Gg2.b0, 30);
                            int size2 = listA.size() - listL0.size();
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Favorites:\n", strQ2, size2 > 0 ? AbstractC1329Mu.e(size2, listA.size(), "\n…aur ", " aur (total ", ").") : ""), true);
                        }
                        break;
                    case 1248941815:
                        if (str.equals("remove_favorite")) {
                            String strOptString = jSONObject.optString("name");
                            if (AbstractC8011tn2.o(strOptString)) {
                                return AbstractC0094Ax.r("success", "message", "Kis favorite ko hataun? Naam batao.", false);
                            }
                            C6887pc0 c6887pc0F = C6887pc0.e.F((Context) this.c);
                            synchronized (c6887pc0F.b) {
                                try {
                                    List listC = c6887pc0F.c();
                                    int size3 = listC.size();
                                    C5911ly1 c5911ly1 = (C5911ly1) AbstractC6552oM.K(Z93.j(strOptString, AbstractC6552oM.q0(listC), 0.55f, Z80.g0));
                                    C5013ic0 c5013ic0 = c5911ly1 != null ? (C5013ic0) c5911ly1.O : null;
                                    if (c5013ic0 != null) {
                                        AbstractC8159uM.w(listC, new I(c5013ic0, 25), true);
                                    } else {
                                        AbstractC8159uM.w(listC, new C1562Pa0(1, c6887pc0F, strOptString), true);
                                    }
                                    c6887pc0F.f(listC);
                                    size = size3 - listC.size();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return size > 0 ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString, "' ko favorites se hata diya."), true) : AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strOptString, "' naam ka koi favorite nahi mila."), false);
                        }
                        break;
                    case 1888964178:
                        if (str.equals("cancel_sos")) {
                            return AbstractC0094Ax.r("success", "message", ((C1908Si2) this.d).e() ? "SOS cancel kar diya — sab rok diya. 😮\u200d💨" : "Abhi koi SOS chalu nahi tha.", true);
                        }
                        break;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        switch (this.a) {
            case 0:
                return Collections.singletonList(C7854tC2.a("delegate_task"));
            case 1:
                return AbstractC6820pM.i(C7854tC2.a("list_event_triggers"), C7854tC2.a("set_event_trigger"));
            case 2:
                return AbstractC6820pM.i(C7854tC2.a("translate_text"), C7854tC2.a("get_news"));
            case 3:
                return AbstractC6820pM.i(C7854tC2.a("add_reminder"), C7854tC2.a("list_reminders"), C7854tC2.a("complete_reminder"));
            default:
                return AbstractC6820pM.i(C7854tC2.a("sos_alert"), C7854tC2.a("cancel_sos"), C7854tC2.a("add_favorite"), C7854tC2.a("remove_favorite"), C7854tC2.a("list_favorites"), C7854tC2.a("set_country_code"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object d(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4514gj2 c4514gj2;
        String str;
        if (interfaceC4174fU instanceof C4514gj2) {
            c4514gj2 = (C4514gj2) interfaceC4174fU;
            int i = c4514gj2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4514gj2.U = i - Integer.MIN_VALUE;
            } else {
                c4514gj2 = new C4514gj2(this, interfaceC4174fU);
            }
        } else {
            c4514gj2 = new C4514gj2(this, interfaceC4174fU);
        }
        Object objH = c4514gj2.S;
        XU xu = XU.O;
        int i2 = c4514gj2.U;
        if (i2 == 0) {
            String strI = AbstractC7896tN0.i(objH, jSONObject, "name");
            String strJ = AbstractC0094Ax.j("number", jSONObject);
            if (AbstractC8011tn2.o(strI)) {
                return AbstractC0094Ax.r("success", "message", "Kis ka naam favorite me daalun? Naam batao.", false);
            }
            boolean z = !AbstractC8011tn2.o(strJ);
            Context context = (Context) this.c;
            if (!z) {
                KS ksL = AbstractC6652oi3.l(context, strI);
                if (ksL instanceof HS) {
                    strJ = ((HS) ksL).a.b;
                } else {
                    if (ksL instanceof GS) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strI, "' naam ke ek se zyada contact hain — kaunsa? ", AbstractC6552oM.Q(((GS) ksL).a, "; ", null, null, C0653Gg2.Z, 30), ". Poora naam ya number batao."), false);
                    }
                    if (!ksL.equals(JS.a)) {
                        if (ksL.equals(IS.a)) {
                            return AbstractC0094Ax.r("success", "message", "Contacts padhne ki permission nahi hai — Settings → Permissions me Contacts allow kar do, fir naam se hi favorite add ho jayega.", false);
                        }
                        throw new C6288nN();
                    }
                    ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
                    C4782hj2 c4782hj2 = new C4782hj2(this, strI, null);
                    c4514gj2.R = strI;
                    c4514gj2.U = 1;
                    objH = AbstractC5030if3.h(executorC8203uX, c4782hj2, c4514gj2);
                    if (objH == xu) {
                        return xu;
                    }
                    str = strI;
                }
            }
            String string = AbstractC5868ln2.s0(strJ).toString();
            StringBuilder sb = new StringBuilder();
            int length = string.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = string.charAt(i3);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            String strConcat = string2.length() != 0 ? AbstractC8011tn2.u(string, "+", false) ? "+".concat(string2) : string2 : "";
            if (strConcat.length() == 0) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' me koi number nahi mila, isliye favorite save NAHI kiya. Number digits me bolo (jaise 98765 43210), ya sirf naam batao to contacts se le lungi."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            C5013ic0 c5013ic0H = C6887pc0.e.F(context).h(strI, strConcat, jSONObject.optInt("priority", 5), jSONObject.optBoolean("is_sos", true), jSONObject.optBoolean("sms", true), jSONObject.optBoolean("whatsapp", true), jSONObject.optBoolean("call", true));
            String str2 = c5013ic0H.e ? "SOS/emergency contact" : "normal favorite";
            StringBuilder sb2 = new StringBuilder("'");
            sb2.append(c5013ic0H.b);
            sb2.append("' (");
            AbstractC0707Gu0.p(sb2, c5013ic0H.c, ") save ho gaya — ", str2, ", priority ");
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(sb2, c5013ic0H.d, "."), true);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str = c4514gj2.R;
        Gg3.i(objH);
        List list = (List) objH;
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Contacts me '", str, "' naam ka koi number nahi mila.", list.isEmpty() ? "" : AbstractC6079mb1.e(" Milte-julte saved naam: ", AbstractC6552oM.Q(list, "; ", null, null, C0653Gg2.a0, 30), ". User se poochho inme se koi hai kya; haan bole to usi naam se dobara bulao."), " Warna number bol do, ya contact ka poora naam batao."), false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(String str, InterfaceC4174fU interfaceC4174fU) {
        RH0 rh0;
        if (interfaceC4174fU instanceof RH0) {
            rh0 = (RH0) interfaceC4174fU;
            int i = rh0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                rh0.U = i - Integer.MIN_VALUE;
            } else {
                rh0 = new RH0(this, interfaceC4174fU);
            }
        } else {
            rh0 = new RH0(this, interfaceC4174fU);
        }
        Object objA = rh0.S;
        XU xu = XU.O;
        int i2 = rh0.U;
        if (i2 == 0) {
            Gg3.i(objA);
            String strConcat = AbstractC8011tn2.o(str) ? "top news headlines today" : str.concat(" latest news");
            rh0.R = str;
            rh0.U = 1;
            objA = ((S12) this.d).a(strConcat, 6, rh0);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = rh0.R;
            Gg3.i(objA);
        }
        List list = (List) objA;
        if (list.isEmpty()) {
            return AbstractC0094Ax.r("success", "message", "Abhi news nahi mil paayi — internet check karo.", false);
        }
        return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Latest headlines", AbstractC8011tn2.o(str) ? "" : AbstractC6079mb1.e(" on '", str, "'"), " (summarise in your own words, don't read URLs aloud):\n", AbstractC6552oM.Q(list, "\n• ", "• ", null, C7872tH0.U, 28)), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public Object f(String str, InterfaceC4174fU interfaceC4174fU) {
        C5049ij2 c5049ij2;
        Object next;
        String str2;
        String str3;
        String str4;
        C4714hV c4714hV;
        if (interfaceC4174fU instanceof C5049ij2) {
            c5049ij2 = (C5049ij2) interfaceC4174fU;
            int i = c5049ij2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5049ij2.U = i - Integer.MIN_VALUE;
            } else {
                c5049ij2 = new C5049ij2(this, interfaceC4174fU);
            }
        } else {
            c5049ij2 = new C5049ij2(this, interfaceC4174fU);
        }
        Object obj = c5049ij2.S;
        XU xu = XU.O;
        int i2 = c5049ij2.U;
        if (i2 == 0) {
            Gg3.i(obj);
            String string = AbstractC5868ln2.s0(str).toString();
            if (AbstractC8011tn2.o(string)) {
                return AbstractC0094Ax.r("success", "message", "Kaunsa country/code set karun?", false);
            }
            StringBuilder sb = new StringBuilder();
            int length = string.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = string.charAt(i3);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            String string2 = sb.toString();
            S72.g.getClass();
            Iterator it = S72.R0.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                c4714hV = (C4714hV) next;
                if (string2.length() > 0 && AbstractC2894ag3.b(c4714hV.a, string2)) {
                    break;
                }
            } while (!AbstractC5868ln2.x(c4714hV.b, string, true));
            C4714hV c4714hV2 = (C4714hV) next;
            if (c4714hV2 == null || (str4 = c4714hV2.a) == null) {
                FU0 fu0 = AbstractC4982iV.a;
                List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(string)), new char[]{' '}, 0, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listD0) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.isEmpty()) {
                    str2 = null;
                } else {
                    HashSet hashSet = new HashSet();
                    int i4 = 0;
                    while (i4 < arrayList.size()) {
                        int i5 = i4 + 1;
                        String str5 = i5 < arrayList.size() ? (String) AbstractC4982iV.b.get(arrayList.get(i4) + " " + arrayList.get(i5)) : null;
                        if (str5 != null) {
                            hashSet.add(str5);
                            i4 += 2;
                        } else {
                            String str6 = (String) AbstractC4982iV.a.get(arrayList.get(i4));
                            if (str6 != null) {
                                hashSet.add(str6);
                            }
                            i4 = i5;
                        }
                    }
                    str2 = (String) AbstractC6552oM.h0(hashSet);
                }
                if (str2 != null) {
                    str3 = str2;
                } else {
                    if (string2.length() == 0) {
                        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", string, "' pehchaan nahi paayi. Country ka naam (jaise Nepal, Bangladesh) ya code (977, 880) batao."), false);
                    }
                    str3 = string2;
                }
            } else {
                str3 = str4;
            }
            C3809e62 c3809e62 = S72.g;
            S72 s72D = c3809e62.d((Context) this.c);
            c5049ij2.R = str3;
            c5049ij2.U = 1;
            if (Ue3.b(C3809e62.a(c3809e62, s72D.a), new X62(str3, null), c5049ij2) == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = c5049ij2.R;
            Gg3.i(obj);
        }
        S72.g.getClass();
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Default country code ", C3809e62.c(str3), " set kar diya. Ab bina code wale number isi hisaab se WhatsApp/message pe jayenge."), true);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b4 A[PHI: r18
  0x00b4: PHI (r18v2 long) = (r18v1 long), (r18v3 long) binds: [B:40:0x00d2, B:32:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ee -> B:46:0x00f2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object g(boolean r39, defpackage.InterfaceC4174fU r40) {
        /*
            Method dump skipped, instruction units count: 1150
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4994iY.g(boolean, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object i(String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        SH0 sh0;
        if (interfaceC4174fU instanceof SH0) {
            sh0 = (SH0) interfaceC4174fU;
            int i = sh0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                sh0.U = i - Integer.MIN_VALUE;
            } else {
                sh0 = new SH0(this, interfaceC4174fU);
            }
        } else {
            sh0 = new SH0(this, interfaceC4174fU);
        }
        Object objQ = sh0.S;
        XU xu = XU.O;
        int i2 = sh0.U;
        if (i2 == 0) {
            Gg3.i(objQ);
            if (AbstractC8011tn2.o(str)) {
                return AbstractC0094Ax.r("success", "message", "Translate kya karna hai? Text to do.", false);
            }
            if (AbstractC8011tn2.o(str2)) {
                return AbstractC0094Ax.r("success", "message", "Kis language me translate karun?", false);
            }
            C2240Vn2 c2240Vn2 = (C2240Vn2) this.c;
            if (!c2240Vn2.l()) {
                return AbstractC0094Ax.r("success", "message", "Translate ke liye sub-agent brain chahiye — Settings me Gemini key daal do.", false);
            }
            String strJ = AbstractC1258Mc0.j("Translate into ", str2, ":\n\n", str);
            sh0.R = str2;
            sh0.U = 1;
            objQ = C2240Vn2.q(c2240Vn2, "You are a translator. Output ONLY the translation — no preamble, no explanation, no quotes, no transliteration unless asked. Preserve tone, formatting and line breaks. Keep proper nouns as they are.", strJ, sh0);
            if (objQ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = sh0.R;
            Gg3.i(objQ);
        }
        String str3 = (String) objQ;
        String string = str3 != null ? AbstractC5868ln2.s0(str3).toString() : null;
        return (string == null || AbstractC8011tn2.o(string)) ? AbstractC0094Ax.r("success", "message", "Translate nahi ho paaya, dobara try karo.", false) : AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Translation (", str2, "): ", string), true);
    }

    public C4994iY(String str, String str2) {
        this.a = 0;
        this.c = str;
        this.d = str2;
        this.b = Collections.singletonList("delegate_task");
    }

    public C4994iY(Context context) {
        this.a = 3;
        this.c = context;
        this.d = MH1.h.i(context);
        this.b = AbstractC6820pM.i("add_reminder", "list_reminders", "complete_reminder");
    }

    public C4994iY(Context context, C8103u81 c8103u81) {
        this.a = 1;
        this.c = c8103u81;
        this.d = V70.b.r(context);
        this.b = AbstractC6820pM.i("list_event_triggers", "set_event_trigger");
    }

    public C4994iY(Context context, C1908Si2 c1908Si2) {
        this.a = 4;
        this.c = context;
        this.d = c1908Si2;
        this.b = AbstractC6820pM.i("sos_alert", "cancel_sos", "add_favorite", "remove_favorite", "list_favorites", "set_country_code");
    }
}
