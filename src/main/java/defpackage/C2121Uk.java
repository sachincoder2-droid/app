package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2121Uk extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ String S;
    public final /* synthetic */ C2329Wk T;
    public final /* synthetic */ JSONObject U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2121Uk(String str, C2329Wk c2329Wk, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = str;
        this.T = c2329Wk;
        this.U = jSONObject;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2121Uk) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2121Uk(this.S, this.T, this.U, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException {
        List listV;
        String strP0;
        String strE;
        Gg3.i(obj);
        String str = this.S;
        int iHashCode = str.hashCode();
        JSONObject jSONObject = this.U;
        C2329Wk c2329Wk = this.T;
        boolean z = false;
        if (iHashCode != -206598346) {
            if (iHashCode != 395500471) {
                if (iHashCode == 1708628779 && str.equals("set_whatsapp_autoreply")) {
                    c2329Wk.getClass();
                    ArrayList arrayList = new ArrayList();
                    boolean zHas = jSONObject.has("enabled");
                    C2017Tk c2017Tk = c2329Wk.b;
                    if (zHas) {
                        boolean zOptBoolean = jSONObject.optBoolean("enabled");
                        if (zOptBoolean && !c2017Tk.f() && !c2017Tk.a.getBoolean("setup_done", false)) {
                            return AbstractC0094Ax.r("success", "message", "Auto-reply pehli baar Settings se hi on hota hai — Settings → Messages & WhatsApp. Wahan likha hai ki main tumhare naam se logon ko khud reply karungi, aur wo ek baar padh lena chahiye. Uske baad 'auto reply on kar do' bol ke kabhi bhi chalu-band kar sakte ho.", false);
                        }
                        AbstractC6494o8.p(c2017Tk.a, "enabled", zOptBoolean);
                        arrayList.add(zOptBoolean ? "auto-reply ON" : "auto-reply OFF");
                    }
                    String strJ = AbstractC0094Ax.j("instructions", jSONObject);
                    if (strJ.length() > 0) {
                        if (jSONObject.optBoolean("append", false) && (!AbstractC8011tn2.o(c2017Tk.h()))) {
                            c2017Tk.n(c2017Tk.h() + "\n" + strJ);
                            arrayList.add("ek aur rule add kiya");
                        } else {
                            c2017Tk.n(strJ);
                            arrayList.add("reply ka style update kiya");
                        }
                    }
                    String strJ2 = AbstractC0094Ax.j("away_message", jSONObject);
                    if (strJ2.length() > 0) {
                        c2017Tk.a.edit().putString("fallback", AbstractC5868ln2.p0(300, AbstractC5868ln2.s0(strJ2).toString())).apply();
                        arrayList.add("offline wala message set kiya");
                    }
                    if (jSONObject.has("only_when_asleep")) {
                        boolean zOptBoolean2 = jSONObject.optBoolean("only_when_asleep", true);
                        AbstractC6494o8.p(c2017Tk.a, "only_asleep", zOptBoolean2);
                        arrayList.add(zOptBoolean2 ? "sirf sote waqt reply karungi" : "jaagte waqt bhi reply karungi");
                    }
                    if (jSONObject.has("signature")) {
                        return AbstractC0094Ax.r("success", "message", "Auto-reply wali line na main badal sakti hoon na hata sakti hoon — usi se saamne wale ko pata chalta hai ki jawab apne aap gaya hai. Baaki reply ka matter, style ya away message badalna ho to bata do, kar dungi.", false);
                    }
                    if (arrayList.isEmpty()) {
                        return AbstractC0094Ax.r("success", "message", "Kya badalna hai ye samajh nahi aaya — on/off karna hai, ya reply ka style?", false);
                    }
                    if (c2017Tk.f()) {
                        strE = AbstractC6079mb1.e("Abhi ON hai — ", c2017Tk.a.getBoolean("only_asleep", true) ? "jab main so rahi hoon ya band hoon" : "hamesha", " WhatsApp messages ka jawab main de dungi, groups ko chhod ke.");
                    } else {
                        strE = "Abhi OFF hai — koi auto-reply nahi jayega.";
                    }
                    StringBuilder sbC = AbstractC2868ab2.c(AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ". ", strE, " Reply ka style abhi ye hai: \"", c2017Tk.e());
                    sbC.append("\"");
                    return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
                }
            } else if (str.equals("get_whatsapp_autoreply")) {
                C2017Tk c2017Tk2 = c2329Wk.b;
                boolean zF = c2017Tk2.f();
                List listL0 = AbstractC6552oM.l0(c2017Tk2.i(), 6);
                String strQ = listL0.isEmpty() ? "Abhi tak kuch nahi bheja." : AbstractC6552oM.Q(listL0, "\n", null, null, new C2225Vk(new SimpleDateFormat("HH:mm", Locale.getDefault()), 0), 30);
                C3348cO0 c3348cO0 = new C3348cO0();
                c3348cO0.add(c2017Tk2.a.getBoolean("only_asleep", true) ? "sirf sote/band hone pe" : "hamesha");
                c3348cO0.add("groups nahi");
                if (!C2017Tk.d(c2017Tk2.a.getString("allow", null)).isEmpty()) {
                    c3348cO0.add("sirf: ".concat(AbstractC6552oM.Q(C2017Tk.d(c2017Tk2.a.getString("allow", null)), ", ", null, null, null, 62)));
                }
                if (!c2017Tk2.a().isEmpty()) {
                    c3348cO0.add("chhod ke: ".concat(AbstractC6552oM.Q(c2017Tk2.a(), ", ", null, null, null, 62)));
                }
                String strQ2 = AbstractC6552oM.Q(AbstractC6820pM.c(c3348cO0), ", ", null, null, null, 62);
                String str2 = zF ? "ON" : "OFF";
                c2017Tk2.m();
                int i = c2017Tk2.a.getInt("total_today", 0);
                String strE2 = c2017Tk2.e();
                String strG = c2017Tk2.g();
                StringBuilder sbN = AbstractC0094Ax.n("WhatsApp auto-reply: ", str2, " (", strQ2, "). Aaj ");
                AbstractC0094Ax.s(i, " reply gaye.\nStyle: \"", strE2, "\"\nNet na ho ya model jawab na de to ye default message jata hai: \"", sbN);
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(strG, "\"\nPichhle jawab:\n", strQ, sbN), true);
            }
        } else if (str.equals("support_summary")) {
            C2017Tk c2017Tk3 = c2329Wk.b;
            if (!c2017Tk3.a.getBoolean("support_granted", false)) {
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Customer support mode is phone pe available nahi hai, isliye uska koi summary nahi hai.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "nothing_to_do");
                return jSONObjectR;
            }
            double dOptDouble = jSONObject.optDouble("hours", 24.0d);
            int i2 = AbstractC9316yf3.i(Double.isNaN(dOptDouble) ? 24 : (int) dOptDouble, 1, 72);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C8819wo2 c8819wo2P = C8819wo2.f.p(c2329Wk.a);
            synchronized (c8819wo2P.d) {
                c8819wo2P.d();
                listV = C7057qE0.v((ArrayList) c8819wo2P.e, jCurrentTimeMillis);
            }
            C2244Vo2 c2244Vo2B = R63.b(i2, jCurrentTimeMillis, listV);
            String str3 = c2017Tk3.a.getBoolean("support_enabled", false) ? "" : "Customer support mode abhi band hai - Settings me Messages & WhatsApp se on hota hai. ";
            if (c2244Vo2B.c == 0 && c2244Vo2B.g == 0 && c2244Vo2B.h == 0 && c2244Vo2B.i == 0) {
                z = true;
            }
            int i3 = c2244Vo2B.a;
            if (z) {
                strP0 = AbstractC1329Mu.g("Pichhle ", i3, " ghante me customer support me kuch nahi hua - na koi jawab gaya, na koi ruka.");
            } else {
                StringBuilder sb = new StringBuilder();
                int i4 = c2244Vo2B.c;
                if (i4 == 0) {
                    AbstractC9355yo2.n("Pichhle ", i3, " ghante me customer support se koi jawab nahi gaya.", sb);
                } else {
                    int i5 = c2244Vo2B.b;
                    StringBuilder sbK = AbstractC0094Ax.k("Pichhle ", i3, " ghante me ", i5 == 1 ? "1 insaan" : AbstractC0094Ax.e(i5, " logon"), " ko ");
                    sbK.append(i4);
                    sbK.append(" jawab ");
                    sb.append(sbK.toString());
                    sb.append(i4 == 1 ? "gaya" : "gaye");
                    if (!c2244Vo2B.d.isEmpty()) {
                        sb.append(" (");
                        sb.append(AbstractC6552oM.Q(c2244Vo2B.d, ", ", null, null, C0653Gg2.p0, 30));
                        sb.append(")");
                    }
                    sb.append(".");
                }
                StringBuilder sb2 = new StringBuilder();
                int i6 = c2244Vo2B.i;
                if (i6 > 0) {
                    AbstractC9355yo2.n(" ", i6, " baar jawab likha gaya par bheja nahi ja saka (WhatsApp ka notification hat chuka tha).", sb2);
                }
                int i7 = c2244Vo2B.h;
                if (i7 > 0) {
                    AbstractC9355yo2.n(" ", i7, " baar jawab gaya hi nahi kyunki support ka setup us waqt ready nahi tha.", sb2);
                }
                int i8 = c2244Vo2B.g;
                if (i8 > 0) {
                    AbstractC9355yo2.n(" ", i8, " baar message personal laga, wahan kuch nahi bheja.", sb2);
                }
                int length = 1498 - sb2.length();
                List list = c2244Vo2B.e;
                if (!list.isEmpty()) {
                    int size = list.size();
                    AbstractC2951au1.i("\n", size == 1 ? "1 insaan" : AbstractC0094Ax.e(size, " logon"), " ko tumhe khud dekhna hai:", sb);
                    R63.c(sb, c2244Vo2B.e, length, jCurrentTimeMillis, true);
                } else if (i4 > 0) {
                    sb.append(" Kisi ko tumhe khud dekhne ki zaroorat nahi lagi.");
                }
                if ((!c2244Vo2B.f.isEmpty()) && sb.length() + 120 < length) {
                    sb.append("\nJinka kaam ho gaya:");
                    R63.c(sb, c2244Vo2B.f, length, jCurrentTimeMillis, false);
                }
                if (sb2.length() > 0) {
                    sb.append("\n");
                    sb.append(AbstractC5868ln2.s0(sb2.toString()).toString());
                }
                strP0 = AbstractC5868ln2.p0(1500, sb.toString());
            }
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(str3, strP0), true);
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }
}
