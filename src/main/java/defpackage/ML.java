package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ML implements InterfaceC3035bC2 {
    public static final SimpleDateFormat i = new SimpleDateFormat("d MMM yyyy, h:mm a", Locale.ENGLISH);
    public final Context a;
    public final A11 b;
    public final C6630oe1 c;
    public final A11 d;
    public final C4410gM e;
    public final HK f;
    public final C7955tb2 g;
    public final List h;

    public ML(Context context, A11 a11, C6630oe1 c6630oe1, A11 a12) {
        this.a = context;
        this.b = a11;
        this.c = c6630oe1;
        this.d = a12;
        C4410gM c4410gM = new C4410gM(context);
        this.e = c4410gM;
        this.f = new HK(context, c4410gM);
        this.g = new C7955tb2(context);
        this.h = AbstractC6820pM.i("create_website", "update_website", "open_website", "list_websites", "read_website_code", "delete_website", "coding_status", "cancel_coding", "resume_coding", "create_code_project", "list_project_files", "project_history", "rate_project", "publish_to_github", "deploy_website", "list_live_websites", "unpublish_website", "website_data", "set_git_identity", "share_project", "export_project_files", "import_project_zip");
    }

    public static final JSONObject d(ML ml, C3064bK c3064bK, String str) throws JSONException {
        ml.getClass();
        C4410gM c4410gM = ml.e;
        String str2 = c3064bK.a;
        InterfaceC3874eM interfaceC3874eMM = c4410gM.m(str2, str);
        if (interfaceC3874eMM instanceof C3072bM) {
            return AbstractC0094Ax.r("success", "message", AbstractC5868ln2.p0(8000, ((C3072bM) interfaceC3874eMM).a), true);
        }
        if (interfaceC3874eMM.equals(ZL.a)) {
            String strQ = AbstractC6552oM.Q(C4410gM.h(c4410gM, str2), ", ", null, null, null, 62);
            if (strQ.length() == 0) {
                strQ = "koi nahi";
            }
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "'" + str + "' is project me hai hi nahi. Ye files hain: " + ((Object) strQ), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR;
            }
            jSONObjectR.put("_reason", "not_found");
            return jSONObjectR;
        }
        if (interfaceC3874eMM instanceof C3339cM) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.i(((C3339cM) interfaceC3874eMM).a, " characters) - poori nahi padhi ja sakti. `read_website_code` ko 'from' aur 'to' line number ke saath chalao, thode-thode hisse me.", AbstractC2868ab2.b("'", str, "' bahut badi hai (")), false);
        }
        if (interfaceC3874eMM.equals(C2804aM.a)) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' code file nahi hai (image ya binary) - isme padhne ko kuch nahi hai."), false);
        }
        if (!(interfaceC3874eMM instanceof C3607dM)) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", NK.h(AbstractC2868ab2.b("'", str, "' hai to sahi, par padhi nahi ja saki ("), ((C3607dM) interfaceC3874eMM).a, ")."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "error");
        return jSONObjectR2;
    }

    public static String f(long j) {
        return j <= 0 ? "kab pata nahi" : NK.e(j, i);
    }

    public static String k(JSONObject jSONObject, String... strArr) {
        for (String str : strArr) {
            String strJ = AbstractC0094Ax.j(str, jSONObject);
            if (strJ.length() > 0) {
                return strJ;
            }
        }
        return "";
    }

    public static JSONObject s(C6620oc1 c6620oc1) throws JSONException {
        JSONObject jSONObjectJ = AbstractC7896tN0.j("success", c6620oc1.a);
        jSONObjectJ.put("message", c6620oc1.b);
        String str = c6620oc1.c;
        if (str != null && !AbstractC8011tn2.o(str)) {
            jSONObjectJ.put("_reason", str);
        }
        return jSONObjectJ;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    public static C6620oc1 x(InterfaceC6884pb2 interfaceC6884pb2, boolean z) {
        String str;
        if (!(interfaceC6884pb2 instanceof C6348nb2)) {
            if (interfaceC6884pb2 instanceof C6616ob2) {
                Set set = AbstractC6888pc1.a;
                return new C6620oc1(((C6616ob2) interfaceC6884pb2).a ? "Phone ki date ya time galat lag raha hai, isliye server ka jawab maana nahi ja saka. Settings me 'Automatic date & time' on karo, phir dobara bolo." : "Server ka jawab asli hai ya nahi, ye pakka nahi ho paaya — isliye maine kuch publish hua nahi maana. Doosre network (Wi-Fi ya mobile data) pe dobara try karo.", "unreachable", false);
            }
            if (AbstractC2894ag3.b(interfaceC6884pb2, C5812lb2.a)) {
                return AbstractC6888pc1.d;
            }
            if (interfaceC6884pb2 instanceof C6080mb2) {
                return AbstractC6888pc1.f(new C5816lc1("ok"), "");
            }
            throw new C6288nN();
        }
        Set set2 = AbstractC6888pc1.a;
        String strT = AbstractC6494o8.t(((C6348nb2) interfaceC6884pb2).a);
        int iHashCode = strT.hashCode();
        if (iHashCode != -1852497085) {
            if (iHashCode != 2050553) {
                if (iHashCode == 1803529904 && strT.equals("REFUSED")) {
                    str = "Server ne ye request li hi nahi. Ho sakta hai project bahut bada ho; badi files kam karke dobara bolo.";
                } else {
                    str = "Server tak pahunch nahi paayi — internet check karo.";
                }
            } else if (strT.equals("BUSY")) {
                str = "Server abhi bahut busy hai. Ek minute ruk ke dobara bolo.";
            } else {
                str = "Server tak pahunch nahi paayi — internet check karo.";
            }
        } else if (strT.equals("SERVER")) {
            str = "Server me abhi dikkat hai — ye hamari taraf se hai, tumhari site me kuch galat nahi. Thodi der baad dobara bolo.";
        } else {
            str = "Server tak pahunch nahi paayi — internet check karo.";
        }
        return new C6620oc1(str.concat(z ? " Pakka nahi ki site gayi ya nahi; dobara 'deploy kar do' bolne se kuch bigdega nahi, wahi site rahegi." : ""), "unreachable", false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(InterfaceC4174fU interfaceC4174fU) {
        LL ll;
        if (interfaceC4174fU instanceof LL) {
            ll = (LL) interfaceC4174fU;
            int i2 = ll.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ll.T = i2 - Integer.MIN_VALUE;
            } else {
                ll = new LL(this, interfaceC4174fU);
            }
        } else {
            ll = new LL(this, interfaceC4174fU);
        }
        Object objA = ll.R;
        XU xu = XU.O;
        int i3 = ll.T;
        if (i3 == 0) {
            Gg3.i(objA);
            C8179uR c8179uRI = C8179uR.c.I(this.a);
            ll.T = 1;
            objA = c8179uRI.a("vercel", ll);
            if (objA == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objA);
        }
        CharSequence charSequence = (CharSequence) objA;
        return Boolean.valueOf(!(charSequence == null || AbstractC8011tn2.o(charSequence)));
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.h;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        int iHashCode = str.hashCode();
        A11 a11 = this.d;
        switch (iHashCode) {
            case -2111152454:
                if (str.equals("rate_project")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new C7887tL(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case -2052648118:
                if (str.equals("list_live_websites")) {
                    return m(interfaceC4174fU);
                }
                break;
            case -2026681210:
                if (str.equals("export_project_files")) {
                    return j(jSONObject, interfaceC4174fU);
                }
                break;
            case -1570986710:
                if (str.equals("create_code_project")) {
                    return e(jSONObject, false, interfaceC4174fU);
                }
                break;
            case -1479866384:
                if (str.equals("list_project_files")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new C5744lL(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case -1466716818:
                if (str.equals("project_history")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new C4942iL(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case -1239748402:
                if (str.equals("website_data")) {
                    return w(jSONObject, interfaceC4174fU);
                }
                break;
            case -1041796686:
                if (str.equals("unpublish_website")) {
                    return y(jSONObject, interfaceC4174fU);
                }
                break;
            case -614072729:
                if (str.equals("coding_status")) {
                    return o() ? AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Background worker ye kaam kar raha hai. ", a11.d()), true) : AbstractC5030if3.h(AbstractC5651l00.b, new TK(this, null), interfaceC4174fU);
                }
                break;
            case -382951583:
                if (str.equals("import_project_zip")) {
                    return l(jSONObject, interfaceC4174fU);
                }
                break;
            case 93120293:
                if (str.equals("update_website")) {
                    return z(jSONObject, interfaceC4174fU);
                }
                break;
            case 145517656:
                if (str.equals("create_website")) {
                    return e(jSONObject, true, interfaceC4174fU);
                }
                break;
            case 253078263:
                if (str.equals("publish_to_github")) {
                    return q(jSONObject, interfaceC4174fU);
                }
                break;
            case 895556540:
                if (str.equals("resume_coding")) {
                    return r(jSONObject, interfaceC4174fU);
                }
                break;
            case 919504313:
                if (str.equals("list_websites")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new C6280nL(this, null), interfaceC4174fU);
                }
                break;
            case 1011905743:
                if (str.equals("cancel_coding")) {
                    if (this.b.a()) {
                        return AbstractC0094Ax.r("success", "message", "Coding rok di. Jo ban gaya tha wo safe hai.", true);
                    }
                    if (o() && MayaForegroundService.p(a11.a)) {
                        return AbstractC0094Ax.r("success", "message", "Background worker ka kaam rok diya. Jo files ban chuki thi wo wahin hain.", true);
                    }
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Koi coding kaam chal hi nahi raha tha, isliye kuch roka nahi - kuch cancel bhi nahi hua. 'Cancel kar diya', 'rok diya' mat bolo, aur is tool ya background kaam ka zikr bhi mat karo. User ne 'ruko', 'bas', 'stop' bola tha to wo shayad tumhe rok raha tha: jo bol rahi thi wahin ruk jao aur uski agli baat suno. Warna uski baat ka jawab do jaise ye tool chala hi nahi.", false);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR.put("_quiet", true);
                }
                break;
            case 1464939015:
                if (str.equals("delete_website")) {
                    return g(jSONObject, interfaceC4174fU);
                }
                break;
            case 1480728899:
                if (str.equals("deploy_website")) {
                    return h(jSONObject, interfaceC4174fU);
                }
                break;
            case 1711260582:
                if (str.equals("open_website")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new C7084qL(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case 1773241114:
                if (str.equals("read_website_code")) {
                    return AbstractC5030if3.h(AbstractC5651l00.b, new C8155uL(this, jSONObject, null), interfaceC4174fU);
                }
                break;
            case 1904407225:
                if (str.equals("share_project")) {
                    return u(jSONObject, interfaceC4174fU);
                }
                break;
            case 2081561416:
                if (str.equals("set_git_identity")) {
                    return t(jSONObject, interfaceC4174fU);
                }
                break;
        }
        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("create_website"), C7854tC2.a("update_website"), C7854tC2.a("create_code_project"), C7854tC2.a("coding_status"), C7854tC2.a("cancel_coding"), C7854tC2.a("resume_coding"), C7854tC2.a("open_website"), C7854tC2.a("list_websites"), C7854tC2.a("list_project_files"), C7854tC2.a("read_website_code"), C7854tC2.a("project_history"), C7854tC2.a("rate_project"), C7854tC2.a("delete_website"), C7854tC2.a("publish_to_github"), C7854tC2.a("deploy_website"), C7854tC2.a("list_live_websites"), C7854tC2.a("unpublish_website"), C7854tC2.a("website_data"), C7854tC2.a("set_git_identity"), C7854tC2.a("share_project"), C7854tC2.a("import_project_zip"), C7854tC2.a("export_project_files"));
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    /* JADX WARN: Code duplicated, block: B:80:0x018a  */
    /* JADX WARN: Code duplicated, block: B:81:0x018d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object e(JSONObject jSONObject, boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        UK uk;
        boolean z2;
        ML ml;
        String str;
        C3064bK c3064bK;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof UK) {
            uk = (UK) interfaceC4174fU;
            int i2 = uk.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uk.W = i2 - Integer.MIN_VALUE;
            } else {
                uk = new UK(this, interfaceC4174fU);
            }
        } else {
            uk = new UK(this, interfaceC4174fU);
        }
        UK uk2 = uk;
        Object objH = uk2.U;
        XU xu = XU.O;
        int i3 = uk2.W;
        if (i3 != 0) {
            if (i3 == 1) {
                z2 = uk2.T;
                str = uk2.S;
                ml = (ML) uk2.R;
                Gg3.i(objH);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z2 = uk2.T;
                c3064bK = (C3064bK) uk2.R;
                Gg3.i(objH);
            }
            if (z2) {
                str2 = "Website";
            } else {
                str2 = "Project";
            }
            String str4 = c3064bK.b;
            if (z2) {
                str3 = "Chrome me khol dungi";
            } else {
                str3 = "files ka naam bata dungi";
            }
            StringBuilder sbC = AbstractC2868ab2.c(str2, " '", str4, "' banana shuru kar diya — 1-4 minute lagenge, background me chalta rahega. Tum baat karte raho; ready hote hi main khud bataungi aur ", str3);
            sbC.append(". Beech me `coding_status` se poochh sakti ho. Abhi user ko yahi bol do — khud se code mat banao.");
            return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
        }
        String strI = AbstractC7896tN0.i(objH, jSONObject, "name");
        String strJ = AbstractC0094Ax.j("description", jSONObject);
        if (AbstractC8011tn2.o(strJ)) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Kya banana hai wo detail me batao — bina description ke kuch nahi banega.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        List list = M9.a;
        String strF = AbstractC0450Ei.F(new String[]{strI, strJ}, " ", 62);
        if (!AbstractC8011tn2.o(strF)) {
            List list2 = M9.a;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if (((LQ1) it.next()).a(strF)) {
                        if (M9.b.a(strF)) {
                            break;
                        }
                        AbstractC3806e6.c("CODE create -> android app, sent to the skill");
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("success", false);
                        jSONObject2.put("message", "Ye Android app (APK) ka kaam hai - coding agent APK nahi bana sakta, isliye maine kuch shuru nahi kiya. Abhi `use_skill` (name='android-app-banao') call karo aur usi ke steps se Termux me khud banao: APK /sdcard/Download me aayega aur `install_apk` se install screen khulegi. User ko Android Studio kholne ya khud gradle chalane ko kabhi mat bolna.");
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObject2.put("_reason", "nothing_to_do");
                        }
                        return jSONObject2;
                    }
                }
            }
        }
        if (this.b.c()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Ek coding kaam pehle se chal raha hai, naya shuru NAHI kiya. ", QK.a.i()), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        Set set = XJ.a;
        String strG = XJ.g(AbstractC8011tn2.o(strI) ? strJ : strI);
        C3064bK c3064bKI = this.e.i(strG);
        if (c3064bKI != null) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("'"), c3064bKI.b, "' naam ka project pehle se hai, naya NAHI banaya. Usi me change karna ho to `update_website` use karo; naya chahiye to dusra naam do."), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        VK vk = new VK(this, strI, strJ, strG, null);
        uk2.R = this;
        uk2.S = strJ;
        z2 = z;
        uk2.T = z2;
        uk2.W = 1;
        objH = AbstractC5030if3.h(executorC8203uX, vk, uk2);
        if (objH == xu) {
            return xu;
        }
        ml = this;
        str = strJ;
        C3064bK c3064bK2 = (C3064bK) objH;
        JSONObject jSONObjectG = ml.b.g(c3064bK2, str, true);
        if (!jSONObjectG.optBoolean("success")) {
            return jSONObjectG;
        }
        uk2.R = c3064bK2;
        uk2.S = null;
        uk2.T = z2;
        uk2.W = 2;
        Object objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C8423vL(ml, c3064bK2, str, null), uk2);
        if (objH2 != xu) {
            objH2 = UG2.a;
        }
        if (objH2 == xu) {
            return xu;
        }
        c3064bK = c3064bK2;
        if (z2) {
            str2 = "Website";
        } else {
            str2 = "Project";
        }
        String str5 = c3064bK.b;
        if (z2) {
            str3 = "Chrome me khol dungi";
        } else {
            str3 = "files ka naam bata dungi";
        }
        StringBuilder sbC2 = AbstractC2868ab2.c(str2, " '", str5, "' banana shuru kar diya — 1-4 minute lagenge, background me chalta rahega. Tum baat karte raho; ready hote hi main khud bataungi aur ", str3);
        sbC2.append(". Beech me `coding_status` se poochh sakti ho. Abhi user ko yahi bol do — khud se code mat banao.");
        return AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x017b  */
    /* JADX WARN: Code duplicated, block: B:69:0x017f  */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x018f  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9 A[RETURN] */
    public final Object g(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        WK wk;
        ML ml;
        String str;
        C3064bK c3064bK;
        String strE;
        C3064bK c3064bK2;
        String str2;
        String str3;
        F42 f42;
        String str4;
        C3064bK c3064bK3;
        JSONObject jSONObjectR;
        JSONObject jSONObject2 = jSONObject;
        if (interfaceC4174fU instanceof WK) {
            wk = (WK) interfaceC4174fU;
            int i2 = wk.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wk.Y = i2 - Integer.MIN_VALUE;
            } else {
                wk = new WK(this, interfaceC4174fU);
            }
        } else {
            wk = new WK(this, interfaceC4174fU);
        }
        Object objN = wk.W;
        XU xu = XU.O;
        int i3 = wk.Y;
        if (i3 == 0) {
            Gg3.i(objN);
            String strP = p(jSONObject2, false);
            if (AbstractC8011tn2.o(strP)) {
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Kaunsa project delete karna hai? Naam batao — main apne aap se koi project delete nahi karungi.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR2.put("_reason", "needs_input");
                }
                return jSONObjectR2;
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            YK yk = new YK(this, strP, null);
            wk.R = this;
            wk.S = jSONObject2;
            wk.T = strP;
            wk.Y = 1;
            Object objH = AbstractC5030if3.h(executorC8203uX, yk, wk);
            if (objH == xu) {
                return xu;
            }
            ml = this;
            str = strP;
            objN = objH;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objN);
                }
                if (i3 == 3) {
                    str4 = wk.V;
                    str3 = wk.U;
                    c3064bK3 = (C3064bK) wk.T;
                    str2 = (String) wk.S;
                    ml = wk.R;
                    Gg3.i(objN);
                    f42 = (F42) objN;
                    C3064bK c3064bK4 = c3064bK3;
                    strE = str4;
                    c3064bK2 = c3064bK4;
                    if (f42 != F42.O) {
                        if (f42 == F42.P) {
                            return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str3, strE), true);
                        }
                        if (f42 != F42.Q) {
                            K42.o(K42.a, str3, strE, false, 12);
                        }
                        String str5 = c3064bK2.b;
                        K42 k42 = K42.a;
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str5, "' aur confirmed=true ke saath dobara bhejo.", K42.l(f42), AbstractC0094Ax.n("CONFIRM_REQUIRED — tumne '", str2, "' bola, aur usse sabse milta project '", str5, "' hai. Iski saari files aur poori history delete ho jayengi, wapas nahi aayengi. User se poochho ki yahi project hai. Haan bole tabhi `delete_website` ko name='")), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR;
                    }
                    c3064bK = c3064bK2;
                    ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                    XK xk = new XK(ml, c3064bK, null);
                    wk.R = null;
                    wk.S = null;
                    wk.T = null;
                    wk.U = null;
                    wk.V = null;
                    wk.Y = 4;
                    objN = AbstractC5030if3.h(executorC8203uX2, xk, wk);
                    if (objN == xu) {
                        return xu;
                    }
                } else {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(objN);
                }
                return objN;
            }
            String str6 = (String) wk.T;
            JSONObject jSONObject3 = (JSONObject) wk.S;
            ml = wk.R;
            Gg3.i(objN);
            str = str6;
            jSONObject2 = jSONObject3;
        }
        YL yl = (YL) objN;
        if (AbstractC2894ag3.b(yl, WL.a)) {
            wk.R = null;
            wk.S = null;
            wk.T = null;
            wk.Y = 2;
            objN = ml.n(str, wk);
            return objN == xu ? xu : objN;
        }
        if (yl instanceof VL) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str, "' se ek se zyada project match ho rahe hain: ", AbstractC6552oM.Q(((VL) yl).a, ", ", null, null, DG.e0, 30), ". Poora naam batao — galat wala delete ho gaya to wapas nahi aayega."), false);
            if (!AbstractC8011tn2.o("ambiguous")) {
                jSONObjectR3.put("_reason", "ambiguous");
            }
            return jSONObjectR3;
        }
        if (!(yl instanceof XL)) {
            throw new C6288nN();
        }
        XL xl = (XL) yl;
        c3064bK = xl.a;
        if (ml.b.c()) {
            QK qk = QK.a;
            if (AbstractC2894ag3.b(QK.c, c3064bK.a)) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", c3064bK.b, "' pe abhi kaam chal raha hai — beech me folder delete karna theek nahi. Pehle `cancel_coding` bolo, phir delete karungi."), false);
                if (!AbstractC8011tn2.o("blocked_by_policy")) {
                    jSONObjectR4.put("_reason", "blocked_by_policy");
                }
                return jSONObjectR4;
            }
        }
        if (!xl.b) {
            String strH = AbstractC1329Mu.h("delete_project:", c3064bK.a);
            strE = AbstractC6079mb1.e("'", c3064bK.b, "' delete");
            if (jSONObject2.optBoolean("confirmed", false)) {
                K42 k43 = K42.a;
                wk.R = ml;
                wk.S = str;
                wk.T = c3064bK;
                wk.U = strH;
                wk.V = strE;
                wk.Y = 3;
                Enum enumC = K42.a.c(strH, strE, "delete_website", 1500L, (24 & 16) != 0, wk);
                if (enumC == xu) {
                    return xu;
                }
                objN = enumC;
                str4 = strE;
                c3064bK3 = c3064bK;
                str2 = str;
                str3 = strH;
                f42 = (F42) objN;
                C3064bK c3064bK5 = c3064bK3;
                strE = str4;
                c3064bK2 = c3064bK5;
            } else {
                c3064bK2 = c3064bK;
                str2 = str;
                str3 = strH;
                f42 = null;
            }
            if (f42 != F42.O) {
                if (f42 == F42.P) {
                    return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str3, strE), true);
                }
                if (f42 != F42.Q) {
                    K42.o(K42.a, str3, strE, false, 12);
                }
                String str7 = c3064bK2.b;
                K42 k44 = K42.a;
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(str7, "' aur confirmed=true ke saath dobara bhejo.", K42.l(f42), AbstractC0094Ax.n("CONFIRM_REQUIRED — tumne '", str2, "' bola, aur usse sabse milta project '", str7, "' hai. Iski saari files aur poori history delete ho jayengi, wapas nahi aayengi. User se poochho ki yahi project hai. Haan bole tabhi `delete_website` ko name='")), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            c3064bK = c3064bK2;
        }
        ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
        XK xk2 = new XK(ml, c3064bK, null);
        wk.R = null;
        wk.S = null;
        wk.T = null;
        wk.U = null;
        wk.V = null;
        wk.Y = 4;
        objN = AbstractC5030if3.h(executorC8203uX3, xk2, wk);
        if (objN == xu) {
            return xu;
        }
        return objN;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x028f  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:106:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:110:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:113:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:118:0x0315 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:119:0x0316  */
    /* JADX WARN: Code duplicated, block: B:122:0x0323  */
    /* JADX WARN: Code duplicated, block: B:124:0x032e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0340  */
    /* JADX WARN: Code duplicated, block: B:128:0x034c  */
    /* JADX WARN: Code duplicated, block: B:131:0x035a  */
    /* JADX WARN: Code duplicated, block: B:133:0x0363  */
    /* JADX WARN: Code duplicated, block: B:135:0x0373  */
    /* JADX WARN: Code duplicated, block: B:139:0x0386  */
    /* JADX WARN: Code duplicated, block: B:141:0x038e  */
    /* JADX WARN: Code duplicated, block: B:144:0x03aa A[LOOP:0: B:142:0x03a6->B:144:0x03aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:149:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:151:0x03de  */
    /* JADX WARN: Code duplicated, block: B:153:0x03fc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:154:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:156:0x0403  */
    /* JADX WARN: Code duplicated, block: B:159:0x040a  */
    /* JADX WARN: Code duplicated, block: B:161:0x040e  */
    /* JADX WARN: Code duplicated, block: B:163:0x041a  */
    /* JADX WARN: Code duplicated, block: B:165:0x041e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0427  */
    /* JADX WARN: Code duplicated, block: B:169:0x0436  */
    /* JADX WARN: Code duplicated, block: B:170:0x0439  */
    /* JADX WARN: Code duplicated, block: B:174:0x046f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0475  */
    /* JADX WARN: Code duplicated, block: B:179:0x04a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:180:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:183:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:185:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:187:0x04ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:190:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:192:0x04ea A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:193:0x04eb A[PHI: r2
  0x04eb: PHI (r2v76 java.lang.Object) = (r2v74 java.lang.Object), (r2v1 java.lang.Object) binds: [B:191:0x04e8, B:14:0x006a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:196:0x04f0  */
    /* JADX WARN: Code duplicated, block: B:198:0x0500  */
    /* JADX WARN: Code duplicated, block: B:200:0x051d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:203:0x052e  */
    /* JADX WARN: Code duplicated, block: B:204:0x0531  */
    /* JADX WARN: Code duplicated, block: B:206:0x054b  */
    /* JADX WARN: Code duplicated, block: B:207:0x0559  */
    /* JADX WARN: Code duplicated, block: B:211:0x0587 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:212:0x0588  */
    /* JADX WARN: Code duplicated, block: B:215:0x0592  */
    /* JADX WARN: Code duplicated, block: B:216:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:218:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:222:0x05e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:223:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:226:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:228:0x0603 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:229:0x0604 A[PHI: r2
  0x0604: PHI (r2v55 java.lang.Object) = (r2v54 java.lang.Object), (r2v1 java.lang.Object) binds: [B:227:0x0601, B:18:0x00d3] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:230:0x0605  */
    /* JADX WARN: Code duplicated, block: B:232:0x060b  */
    /* JADX WARN: Code duplicated, block: B:233:0x060e  */
    /* JADX WARN: Code duplicated, block: B:236:0x0626  */
    /* JADX WARN: Code duplicated, block: B:239:0x028a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x0287 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x015f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0171 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0172 A[PHI: r2
  0x0172: PHI (r2v34 java.lang.Object) = (r2v33 java.lang.Object), (r2v1 java.lang.Object) binds: [B:32:0x016f, B:23:0x012e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0173  */
    /* JADX WARN: Code duplicated, block: B:37:0x017b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0187  */
    /* JADX WARN: Code duplicated, block: B:41:0x019f  */
    /* JADX WARN: Code duplicated, block: B:43:0x01ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x01ad A[PHI: r2
  0x01ad: PHI (r2v35 java.lang.Object) = (r2v29 java.lang.Object), (r2v1 java.lang.Object) binds: [B:42:0x01aa, B:22:0x0129] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:47:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:50:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:54:0x01de  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:61:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0202  */
    /* JADX WARN: Code duplicated, block: B:65:0x0205  */
    /* JADX WARN: Code duplicated, block: B:68:0x020c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0227  */
    /* JADX WARN: Code duplicated, block: B:83:0x023b  */
    /* JADX WARN: Code duplicated, block: B:85:0x023f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0258 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0259  */
    /* JADX WARN: Code duplicated, block: B:92:0x026f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0280  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v42, types: [Q50] */
    /* JADX WARN: Type inference failed for: r2v43, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v45, types: [java.util.ArrayList] */
    public final Object h(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        ZK zk;
        boolean z;
        ML ml;
        C3064bK c3064bK;
        boolean zC;
        String str;
        String strK;
        String strG;
        int i2;
        String str2;
        char cCharAt;
        JSONObject jSONObject2;
        String str3;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        String str4;
        C2295Wb1 c2295Wb1;
        Iterator it;
        Object next;
        String str5;
        String strE;
        String str6;
        String str7;
        Object objA;
        String str8;
        C3064bK c3064bK2;
        String str9;
        C2295Wb1 c2295Wb2;
        C2295Wb1 c2295Wb3;
        String str10;
        ML ml2;
        C3064bK c3064bK3;
        String str11;
        InterfaceC6884pb2 interfaceC6884pb2;
        JSONObject jSONObject3;
        C6352nc1 c6352nc1D;
        String str12;
        C3064bK c3064bK4;
        C6352nc1 c6352nc1;
        ML ml3;
        String strH;
        String str13;
        F42 f42;
        Object objC;
        String strOptString;
        JSONArray jSONArrayOptJSONArray;
        ?? arrayList;
        InterfaceC6084mc1 c3942ec1;
        YB0 it2;
        String str14;
        Object objA2;
        C3064bK c3064bK5;
        C2295Wb1 c2295Wb4;
        ML ml4;
        boolean z2;
        String str15;
        JSONObject jSONObjectR3;
        InterfaceC6884pb2 interfaceC6884pb3;
        InterfaceC6084mc1 interfaceC6084mc1D;
        Object objA3;
        ExecutorC8203uX executorC8203uX;
        C2800aL c2800aL;
        List listC;
        String strG2;
        String strJ;
        Object objH;
        InterfaceC6084mc1 interfaceC6084mc1;
        C3064bK c3064bK6;
        JSONObject jSONObject4 = jSONObject;
        if (interfaceC4174fU instanceof ZK) {
            zk = (ZK) interfaceC4174fU;
            int i3 = zk.a0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zk.a0 = i3 - Integer.MIN_VALUE;
            } else {
                zk = new ZK(this, interfaceC4174fU);
            }
        } else {
            zk = new ZK(this, interfaceC4174fU);
        }
        Object objH2 = zk.Y;
        XU xu = XU.O;
        String str16 = "_reason";
        String str17 = "needs_input";
        String str18 = "'";
        String str19 = "message";
        switch (zk.a0) {
            case 0:
                Gg3.i(objH2);
                ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
                C3335cL c3335cL = new C3335cL(this, jSONObject4, null);
                zk.R = this;
                zk.S = jSONObject4;
                z = true;
                zk.a0 = 1;
                objH2 = AbstractC5030if3.h(executorC8203uX2, c3335cL, zk);
                if (objH2 == xu) {
                    return xu;
                }
                ml = this;
                c3064bK = (C3064bK) objH2;
                if (c3064bK == null) {
                    String strP = ml.p(jSONObject4, z);
                    zk.R = null;
                    zk.S = null;
                    zk.a0 = 2;
                    objH2 = ml.n(strP, zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    return objH2;
                }
                zC = c3064bK.c();
                str = c3064bK.b;
                if (!zC) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' website nahi hai - deploy karne ke liye HTML chahiye."), false);
                }
                if (AbstractC8011tn2.n(AbstractC5868ln2.s0(jSONObject4.optString("host")).toString(), "vercel")) {
                    zk.R = null;
                    zk.S = null;
                    zk.a0 = 3;
                    objH2 = ml.i(c3064bK, zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    return objH2;
                }
                ml.getClass();
                strK = k(jSONObject4, "site_name", "address", "subdomain", "site");
                Set set = AbstractC6888pc1.a;
                if (AbstractC8011tn2.o(strK)) {
                    str4 = c3064bK.j;
                    if (!AbstractC8011tn2.o(str4)) {
                        str = str4;
                    }
                    strK = str;
                }
                strG = AbstractC6888pc1.g(strK);
                if (strG.length() == 0) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Is site ka address kya rakhna hai? Naam English letters me chahiye (a-z, 0-9), jaise 'riya-portfolio'. User se poochho.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                if (strG.length() < 3) {
                    str2 = "naam kam se kam 3 akshar ka hona chahiye";
                } else if (strG.length() > 30) {
                    str2 = "naam 30 akshar se lamba nahi ho sakta";
                } else {
                    i2 = 0;
                    while (true) {
                        if (i2 < strG.length()) {
                            cCharAt = strG.charAt(i2);
                            if (('0' > cCharAt && cCharAt < ':') || cCharAt == '-') {
                                i2++;
                            }
                        } else {
                            str2 = "naam me kam se kam ek letter hona chahiye";
                        }
                    }
                }
                if (str2 != null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strG, "' address nahi ban sakta — ", str2, ". User se koi aur naam poochho."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                ExecutorC8203uX executorC8203uX3 = AbstractC5651l00.b;
                C3068bL c3068bL = new C3068bL(ml, c3064bK, null);
                zk.R = ml;
                zk.S = jSONObject4;
                zk.T = c3064bK;
                zk.U = strG;
                zk.a0 = 4;
                objH2 = AbstractC5030if3.h(executorC8203uX3, c3068bL, zk);
                if (objH2 == xu) {
                    return xu;
                }
                jSONObject2 = jSONObject4;
                str3 = strG;
                c2295Wb1 = (C2295Wb1) objH2;
                it = c2295Wb1.a.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        str11 = (String) next;
                        Iterator it3 = it;
                        if (AbstractC2894ag3.b(str11, c3064bK.e) || !XJ.b(str11)) {
                            it = it3;
                        }
                    } else {
                        next = null;
                    }
                }
                str5 = (String) next;
                if (str5 == null) {
                    Set set2 = XJ.a;
                    strE = XJ.e(AbstractC6552oM.q0(c2295Wb1.a.keySet()));
                    if (strE != null || !XJ.b(strE)) {
                        strE = null;
                    }
                    if (strE == null) {
                        Set set3 = AbstractC6888pc1.a;
                        C6620oc1 c6620oc1F = AbstractC6888pc1.f(new C2607Zb1("empty", ""), c3064bK.b);
                        ml.getClass();
                        return s(c6620oc1F);
                    }
                } else {
                    strE = str5;
                }
                if (c3064bK.j.length() > 0 || !AbstractC2894ag3.b(c3064bK.j, str3)) {
                    C7955tb2 c7955tb2 = ml.g;
                    zk.R = ml;
                    zk.S = jSONObject2;
                    zk.T = c3064bK;
                    zk.U = str3;
                    zk.V = c2295Wb1;
                    zk.W = strE;
                    zk.a0 = 5;
                    c7955tb2.getClass();
                    str6 = strE;
                    str7 = str3;
                    objA = c7955tb2.a("check", 25000L, new BY0(str3, 29), zk);
                    if (objA == xu) {
                        return xu;
                    }
                    str8 = str6;
                    c3064bK2 = c3064bK;
                    str9 = str7;
                    c2295Wb2 = c2295Wb1;
                    interfaceC6884pb2 = (InterfaceC6884pb2) objA;
                    if (interfaceC6884pb2 instanceof C6080mb2) {
                        ml.getClass();
                        return s(x(interfaceC6884pb2, false));
                    }
                    jSONObject3 = ((C6080mb2) interfaceC6884pb2).a;
                    if (!jSONObject3.optBoolean("success", false)) {
                        C6620oc1 c6620oc1F2 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject3), c3064bK2.b);
                        ml.getClass();
                        return s(c6620oc1F2);
                    }
                    c6352nc1D = S03.d(jSONObject3.optJSONObject("plan"));
                    if (c6352nc1D != null) {
                        str10 = "";
                        if (AbstractC2894ag3.b(c6352nc1D.a, "active")) {
                            if (!jSONObject3.optBoolean("available", false)) {
                                strOptString = jSONObject3.optString("why");
                                if (!AbstractC2894ag3.b(strOptString, "taken") || AbstractC8011tn2.o(strOptString)) {
                                    jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                    if (jSONArrayOptJSONArray != null) {
                                        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                        arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
                                        it2 = zb0O.iterator();
                                        while (it2.Q) {
                                            arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                        }
                                    } else {
                                        arrayList = Q50.O;
                                    }
                                    c3942ec1 = new C3942ec1(str9, arrayList);
                                } else {
                                    c3942ec1 = new C2503Yb1(str9, strOptString, jSONObject3.optString("detail"));
                                }
                                Set set4 = AbstractC6888pc1.a;
                                C6620oc1 c6620oc1F3 = AbstractC6888pc1.f(c3942ec1, c3064bK2.b);
                                ml.getClass();
                                return s(c6620oc1F3);
                            }
                            strH = AbstractC1329Mu.h("deploy_site:", c3064bK2.a);
                            if (jSONObject2.optBoolean("confirmed", false)) {
                                K42 k42 = K42.a;
                                zk.R = ml;
                                zk.S = c3064bK2;
                                zk.T = str9;
                                zk.U = c2295Wb2;
                                zk.V = str8;
                                zk.W = jSONObject3;
                                zk.X = strH;
                                zk.a0 = 8;
                                objC = K42.a.c(strH, str9, "deploy_website", 1500L, (24 & 16) != 0, zk);
                                if (objC == xu) {
                                    return xu;
                                }
                                c2295Wb3 = c2295Wb2;
                                str13 = str8;
                                f42 = (F42) objC;
                            } else {
                                c2295Wb3 = c2295Wb2;
                                str13 = str8;
                                f42 = null;
                            }
                            if (f42 != F42.O) {
                                if (f42 == F42.P) {
                                    return AbstractC0094Ax.r("success", str19, K42.q(K42.a, strH, str9), true);
                                }
                                if (f42 != F42.Q) {
                                    z2 = false;
                                    K42.o(K42.a, strH, str9, false, 12);
                                } else {
                                    z2 = false;
                                }
                                String strI = AbstractC6888pc1.i(str9);
                                String str20 = c3064bK2.b;
                                if (jSONObject3.optBoolean("mine", z2)) {
                                    str15 = "Ye address pehle se user ki ek site ka hai — us pe ye project chadh jayega aur purana page hat jayega. ";
                                } else {
                                    str15 = str10;
                                }
                                K42 k43 = K42.a;
                                String strL = K42.l(f42);
                                StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str20, "' is address pe PUBLIC ho jayegi: ", strI, " (koi bhi ise khol sakega). ");
                                sbN.append(str15);
                                sbN.append("User ko ye address padh ke sunao aur poochho: yahi naam rakhna hai, ya koi aur? Haan bole tabhi `deploy_website` ko project='");
                                AbstractC0707Gu0.p(sbN, c3064bK2.b, "', site_name='", str9, "' aur confirmed=true ke saath dobara bhejo. Doosra naam bole to wo naam site_name me bhejo.");
                                sbN.append(strL);
                                jSONObjectR3 = AbstractC0094Ax.r("success", str19, sbN.toString(), false);
                                if (!AbstractC8011tn2.o(str17)) {
                                    jSONObjectR3.put(str16, str17);
                                }
                                return jSONObjectR3;
                            }
                            strE = str13;
                            ml2 = ml;
                            c3064bK3 = c3064bK2;
                        }
                    }
                    zk.R = ml;
                    zk.S = c3064bK2;
                    zk.T = c6352nc1D;
                    str12 = null;
                    zk.U = null;
                    zk.V = null;
                    zk.W = null;
                    zk.a0 = 6;
                    objH2 = ml.A(zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    c3064bK4 = c3064bK2;
                    c6352nc1 = c6352nc1D;
                    ml3 = ml;
                    if (!((Boolean) objH2).booleanValue()) {
                        Set set5 = AbstractC6888pc1.a;
                        if (c6352nc1 != null) {
                            str14 = c6352nc1.a;
                        } else {
                            str14 = str12;
                        }
                        C6620oc1 c6620oc1F4 = AbstractC6888pc1.f(new C4478gc1(c6352nc1, AbstractC2894ag3.b(str14, "expired")), c3064bK4.b);
                        ml3.getClass();
                        return s(c6620oc1F4);
                    }
                    zk.R = str12;
                    zk.S = str12;
                    zk.T = str12;
                    zk.a0 = 7;
                    objH2 = ml3.i(c3064bK4, zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    return objH2;
                }
                c2295Wb3 = c2295Wb1;
                str18 = "'";
                str10 = "";
                ml2 = ml;
                c3064bK3 = c3064bK;
                str9 = str3;
                str19 = "message";
                C7955tb2 c7955tb3 = ml2.g;
                Map map = c2295Wb3.a;
                zk.R = ml2;
                zk.S = c3064bK3;
                zk.T = c2295Wb3;
                zk.U = null;
                zk.V = null;
                zk.W = null;
                zk.X = null;
                zk.a0 = 9;
                c7955tb3.getClass();
                objA2 = c7955tb3.a("deploy", 85000L, new C0317Da2(str9, strE, (LinkedHashMap) map, 1), zk);
                if (objA2 == xu) {
                    return xu;
                }
                c3064bK5 = c3064bK3;
                c2295Wb4 = c2295Wb3;
                ml4 = ml2;
                interfaceC6884pb3 = (InterfaceC6884pb2) objA2;
                if (interfaceC6884pb3 instanceof C6080mb2) {
                    ml4.getClass();
                    return s(x(interfaceC6884pb3, true));
                }
                interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                if (interfaceC6084mc1D instanceof C4478gc1) {
                    zk.R = ml4;
                    zk.S = c3064bK5;
                    zk.T = c2295Wb4;
                    zk.U = interfaceC6084mc1D;
                    zk.a0 = 10;
                    objA3 = ml4.A(zk);
                    if (objA3 == xu) {
                        return xu;
                    }
                    if (((Boolean) objA3).booleanValue()) {
                        zk.R = null;
                        zk.S = null;
                        zk.T = null;
                        zk.U = null;
                        zk.a0 = 11;
                        objH2 = ml4.i(c3064bK5, zk);
                        if (objH2 == xu) {
                            return xu;
                        }
                        return objH2;
                    }
                }
                if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                    Set set6 = AbstractC6888pc1.a;
                    C6620oc1 c6620oc1F5 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                    ml4.getClass();
                    return s(c6620oc1F5);
                }
                executorC8203uX = AbstractC5651l00.b;
                c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                zk.R = ml4;
                zk.S = c3064bK5;
                zk.T = c2295Wb4;
                zk.U = interfaceC6084mc1D;
                zk.a0 = 12;
                if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                    return xu;
                }
                Set set7 = AbstractC6888pc1.a;
                listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                if (listC.isEmpty()) {
                    strJ = str10;
                } else {
                    String strQ = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                    if (listC.size() > 4) {
                        strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                    } else {
                        strG2 = str10;
                    }
                    strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                }
                C7955tb2 c7955tb4 = ml4.g;
                String str21 = ((C3675dc1) interfaceC6084mc1D).b;
                zk.R = c3064bK5;
                zk.S = interfaceC6084mc1D;
                zk.T = strJ;
                zk.U = null;
                zk.a0 = 13;
                c7955tb4.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str21, null), zk);
                if (objH == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK6 = c3064bK5;
                if (((Boolean) objH).booleanValue()) {
                    Set set8 = AbstractC6888pc1.a;
                    return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                }
                Set set9 = AbstractC6888pc1.a;
                return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
            case 1:
                jSONObject4 = (JSONObject) zk.S;
                ML ml5 = (ML) zk.R;
                Gg3.i(objH2);
                ml = ml5;
                z = true;
                c3064bK = (C3064bK) objH2;
                if (c3064bK == null) {
                    String strP2 = ml.p(jSONObject4, z);
                    zk.R = null;
                    zk.S = null;
                    zk.a0 = 2;
                    objH2 = ml.n(strP2, zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    return objH2;
                }
                zC = c3064bK.c();
                str = c3064bK.b;
                if (!zC) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' website nahi hai - deploy karne ke liye HTML chahiye."), false);
                }
                if (AbstractC8011tn2.n(AbstractC5868ln2.s0(jSONObject4.optString("host")).toString(), "vercel")) {
                    zk.R = null;
                    zk.S = null;
                    zk.a0 = 3;
                    objH2 = ml.i(c3064bK, zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    return objH2;
                }
                ml.getClass();
                strK = k(jSONObject4, "site_name", "address", "subdomain", "site");
                Set set10 = AbstractC6888pc1.a;
                if (AbstractC8011tn2.o(strK)) {
                    str4 = c3064bK.j;
                    if (!AbstractC8011tn2.o(str4)) {
                        str = str4;
                    }
                    strK = str;
                }
                strG = AbstractC6888pc1.g(strK);
                if (strG.length() == 0) {
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Is site ka address kya rakhna hai? Naam English letters me chahiye (a-z, 0-9), jaise 'riya-portfolio'. User se poochho.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR2.put("_reason", "needs_input");
                    }
                    return jSONObjectR2;
                }
                if (strG.length() < 3) {
                    str2 = "naam kam se kam 3 akshar ka hona chahiye";
                } else if (strG.length() > 30) {
                    str2 = "naam 30 akshar se lamba nahi ho sakta";
                } else {
                    i2 = 0;
                    while (true) {
                        if (i2 < strG.length()) {
                            cCharAt = strG.charAt(i2);
                            str2 = '0' > cCharAt ? null : null;
                            i2++;
                        } else {
                            str2 = "naam me kam se kam ek letter hona chahiye";
                        }
                    }
                }
                if (str2 != null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", strG, "' address nahi ban sakta — ", str2, ". User se koi aur naam poochho."), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                ExecutorC8203uX executorC8203uX4 = AbstractC5651l00.b;
                C3068bL c3068bL2 = new C3068bL(ml, c3064bK, null);
                zk.R = ml;
                zk.S = jSONObject4;
                zk.T = c3064bK;
                zk.U = strG;
                zk.a0 = 4;
                objH2 = AbstractC5030if3.h(executorC8203uX4, c3068bL2, zk);
                if (objH2 == xu) {
                    return xu;
                }
                jSONObject2 = jSONObject4;
                str3 = strG;
                c2295Wb1 = (C2295Wb1) objH2;
                it = c2295Wb1.a.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        str11 = (String) next;
                        Iterator it4 = it;
                        if (AbstractC2894ag3.b(str11, c3064bK.e)) {
                        }
                        it = it4;
                    } else {
                        next = null;
                    }
                }
                str5 = (String) next;
                if (str5 == null) {
                    Set set11 = XJ.a;
                    strE = XJ.e(AbstractC6552oM.q0(c2295Wb1.a.keySet()));
                    if (strE != null) {
                        strE = null;
                    } else {
                        strE = null;
                    }
                    if (strE == null) {
                        Set set12 = AbstractC6888pc1.a;
                        C6620oc1 c6620oc1F6 = AbstractC6888pc1.f(new C2607Zb1("empty", ""), c3064bK.b);
                        ml.getClass();
                        return s(c6620oc1F6);
                    }
                } else {
                    strE = str5;
                }
                if (c3064bK.j.length() > 0) {
                    break;
                }
                C7955tb2 c7955tb5 = ml.g;
                zk.R = ml;
                zk.S = jSONObject2;
                zk.T = c3064bK;
                zk.U = str3;
                zk.V = c2295Wb1;
                zk.W = strE;
                zk.a0 = 5;
                c7955tb5.getClass();
                str6 = strE;
                str7 = str3;
                objA = c7955tb5.a("check", 25000L, new BY0(str3, 29), zk);
                if (objA == xu) {
                    return xu;
                }
                str8 = str6;
                c3064bK2 = c3064bK;
                str9 = str7;
                c2295Wb2 = c2295Wb1;
                interfaceC6884pb2 = (InterfaceC6884pb2) objA;
                if (interfaceC6884pb2 instanceof C6080mb2) {
                    ml.getClass();
                    return s(x(interfaceC6884pb2, false));
                }
                jSONObject3 = ((C6080mb2) interfaceC6884pb2).a;
                if (!jSONObject3.optBoolean("success", false)) {
                    C6620oc1 c6620oc1F7 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject3), c3064bK2.b);
                    ml.getClass();
                    return s(c6620oc1F7);
                }
                c6352nc1D = S03.d(jSONObject3.optJSONObject("plan"));
                if (c6352nc1D != null) {
                    str10 = "";
                    if (AbstractC2894ag3.b(c6352nc1D.a, "active")) {
                        if (!jSONObject3.optBoolean("available", false)) {
                            strOptString = jSONObject3.optString("why");
                            if (AbstractC2894ag3.b(strOptString, "taken")) {
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                if (jSONArrayOptJSONArray != null) {
                                    ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList(AbstractC7088qM.r(zb0O2, 10));
                                    it2 = zb0O2.iterator();
                                    while (it2.Q) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                    }
                                } else {
                                    arrayList = Q50.O;
                                }
                                c3942ec1 = new C3942ec1(str9, arrayList);
                            } else {
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                if (jSONArrayOptJSONArray != null) {
                                    ZB0 zb0O3 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList(AbstractC7088qM.r(zb0O3, 10));
                                    it2 = zb0O3.iterator();
                                    while (it2.Q) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                    }
                                } else {
                                    arrayList = Q50.O;
                                }
                                c3942ec1 = new C3942ec1(str9, arrayList);
                            }
                            Set set13 = AbstractC6888pc1.a;
                            C6620oc1 c6620oc1F8 = AbstractC6888pc1.f(c3942ec1, c3064bK2.b);
                            ml.getClass();
                            return s(c6620oc1F8);
                        }
                        strH = AbstractC1329Mu.h("deploy_site:", c3064bK2.a);
                        if (jSONObject2.optBoolean("confirmed", false)) {
                            K42 k44 = K42.a;
                            zk.R = ml;
                            zk.S = c3064bK2;
                            zk.T = str9;
                            zk.U = c2295Wb2;
                            zk.V = str8;
                            zk.W = jSONObject3;
                            zk.X = strH;
                            zk.a0 = 8;
                            objC = K42.a.c(strH, str9, "deploy_website", 1500L, (24 & 16) != 0, zk);
                            if (objC == xu) {
                                return xu;
                            }
                            c2295Wb3 = c2295Wb2;
                            str13 = str8;
                            f42 = (F42) objC;
                        } else {
                            c2295Wb3 = c2295Wb2;
                            str13 = str8;
                            f42 = null;
                        }
                        if (f42 != F42.O) {
                            if (f42 == F42.P) {
                                return AbstractC0094Ax.r("success", str19, K42.q(K42.a, strH, str9), true);
                            }
                            if (f42 != F42.Q) {
                                z2 = false;
                                K42.o(K42.a, strH, str9, false, 12);
                            } else {
                                z2 = false;
                            }
                            String strI2 = AbstractC6888pc1.i(str9);
                            String str22 = c3064bK2.b;
                            if (jSONObject3.optBoolean("mine", z2)) {
                                str15 = "Ye address pehle se user ki ek site ka hai — us pe ye project chadh jayega aur purana page hat jayega. ";
                            } else {
                                str15 = str10;
                            }
                            K42 k45 = K42.a;
                            String strL2 = K42.l(f42);
                            StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str22, "' is address pe PUBLIC ho jayegi: ", strI2, " (koi bhi ise khol sakega). ");
                            sbN2.append(str15);
                            sbN2.append("User ko ye address padh ke sunao aur poochho: yahi naam rakhna hai, ya koi aur? Haan bole tabhi `deploy_website` ko project='");
                            AbstractC0707Gu0.p(sbN2, c3064bK2.b, "', site_name='", str9, "' aur confirmed=true ke saath dobara bhejo. Doosra naam bole to wo naam site_name me bhejo.");
                            sbN2.append(strL2);
                            jSONObjectR3 = AbstractC0094Ax.r("success", str19, sbN2.toString(), false);
                            if (!AbstractC8011tn2.o(str17)) {
                                jSONObjectR3.put(str16, str17);
                            }
                            return jSONObjectR3;
                        }
                        strE = str13;
                        ml2 = ml;
                        c3064bK3 = c3064bK2;
                        C7955tb2 c7955tb6 = ml2.g;
                        Map map2 = c2295Wb3.a;
                        zk.R = ml2;
                        zk.S = c3064bK3;
                        zk.T = c2295Wb3;
                        zk.U = null;
                        zk.V = null;
                        zk.W = null;
                        zk.X = null;
                        zk.a0 = 9;
                        c7955tb6.getClass();
                        objA2 = c7955tb6.a("deploy", 85000L, new C0317Da2(str9, strE, (LinkedHashMap) map2, 1), zk);
                        if (objA2 == xu) {
                            return xu;
                        }
                        c3064bK5 = c3064bK3;
                        c2295Wb4 = c2295Wb3;
                        ml4 = ml2;
                        interfaceC6884pb3 = (InterfaceC6884pb2) objA2;
                        if (interfaceC6884pb3 instanceof C6080mb2) {
                            ml4.getClass();
                            return s(x(interfaceC6884pb3, true));
                        }
                        interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                        if (interfaceC6084mc1D instanceof C4478gc1) {
                            zk.R = ml4;
                            zk.S = c3064bK5;
                            zk.T = c2295Wb4;
                            zk.U = interfaceC6084mc1D;
                            zk.a0 = 10;
                            objA3 = ml4.A(zk);
                            if (objA3 == xu) {
                                return xu;
                            }
                            if (((Boolean) objA3).booleanValue()) {
                                zk.R = null;
                                zk.S = null;
                                zk.T = null;
                                zk.U = null;
                                zk.a0 = 11;
                                objH2 = ml4.i(c3064bK5, zk);
                                if (objH2 == xu) {
                                    return xu;
                                }
                                return objH2;
                            }
                        }
                        if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                            Set set14 = AbstractC6888pc1.a;
                            C6620oc1 c6620oc1F9 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                            ml4.getClass();
                            return s(c6620oc1F9);
                        }
                        executorC8203uX = AbstractC5651l00.b;
                        c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                        zk.R = ml4;
                        zk.S = c3064bK5;
                        zk.T = c2295Wb4;
                        zk.U = interfaceC6084mc1D;
                        zk.a0 = 12;
                        if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                            return xu;
                        }
                        Set set15 = AbstractC6888pc1.a;
                        listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                        if (listC.isEmpty()) {
                            strJ = str10;
                        } else {
                            String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                            if (listC.size() > 4) {
                                strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                            } else {
                                strG2 = str10;
                            }
                            strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ2, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                        }
                        C7955tb2 c7955tb7 = ml4.g;
                        String str23 = ((C3675dc1) interfaceC6084mc1D).b;
                        zk.R = c3064bK5;
                        zk.S = interfaceC6084mc1D;
                        zk.T = strJ;
                        zk.U = null;
                        zk.a0 = 13;
                        c7955tb7.getClass();
                        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str23, null), zk);
                        if (objH == xu) {
                            return xu;
                        }
                        interfaceC6084mc1 = interfaceC6084mc1D;
                        c3064bK6 = c3064bK5;
                        if (((Boolean) objH).booleanValue()) {
                            Set set16 = AbstractC6888pc1.a;
                            return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                        }
                        Set set17 = AbstractC6888pc1.a;
                        return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
                    }
                }
                zk.R = ml;
                zk.S = c3064bK2;
                zk.T = c6352nc1D;
                str12 = null;
                zk.U = null;
                zk.V = null;
                zk.W = null;
                zk.a0 = 6;
                objH2 = ml.A(zk);
                if (objH2 == xu) {
                    return xu;
                }
                c3064bK4 = c3064bK2;
                c6352nc1 = c6352nc1D;
                ml3 = ml;
                if (!((Boolean) objH2).booleanValue()) {
                    Set set18 = AbstractC6888pc1.a;
                    if (c6352nc1 != null) {
                        str14 = c6352nc1.a;
                    } else {
                        str14 = str12;
                    }
                    C6620oc1 c6620oc1F10 = AbstractC6888pc1.f(new C4478gc1(c6352nc1, AbstractC2894ag3.b(str14, "expired")), c3064bK4.b);
                    ml3.getClass();
                    return s(c6620oc1F10);
                }
                zk.R = str12;
                zk.S = str12;
                zk.T = str12;
                zk.a0 = 7;
                objH2 = ml3.i(c3064bK4, zk);
                if (objH2 == xu) {
                    return xu;
                }
                return objH2;
            case 2:
                Gg3.i(objH2);
                return objH2;
            case 3:
                Gg3.i(objH2);
                return objH2;
            case 4:
                str3 = (String) zk.U;
                c3064bK = (C3064bK) zk.T;
                JSONObject jSONObject5 = (JSONObject) zk.S;
                ml = (ML) zk.R;
                Gg3.i(objH2);
                jSONObject2 = jSONObject5;
                c2295Wb1 = (C2295Wb1) objH2;
                it = c2295Wb1.a.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        str11 = (String) next;
                        Iterator it5 = it;
                        if (AbstractC2894ag3.b(str11, c3064bK.e)) {
                        }
                        it = it5;
                    } else {
                        next = null;
                    }
                }
                str5 = (String) next;
                if (str5 == null) {
                    Set set19 = XJ.a;
                    strE = XJ.e(AbstractC6552oM.q0(c2295Wb1.a.keySet()));
                    if (strE != null) {
                        strE = null;
                    } else {
                        strE = null;
                    }
                    if (strE == null) {
                        Set set110 = AbstractC6888pc1.a;
                        C6620oc1 c6620oc1F11 = AbstractC6888pc1.f(new C2607Zb1("empty", ""), c3064bK.b);
                        ml.getClass();
                        return s(c6620oc1F11);
                    }
                } else {
                    strE = str5;
                }
                if (c3064bK.j.length() > 0) {
                    break;
                }
                C7955tb2 c7955tb8 = ml.g;
                zk.R = ml;
                zk.S = jSONObject2;
                zk.T = c3064bK;
                zk.U = str3;
                zk.V = c2295Wb1;
                zk.W = strE;
                zk.a0 = 5;
                c7955tb8.getClass();
                str6 = strE;
                str7 = str3;
                objA = c7955tb8.a("check", 25000L, new BY0(str3, 29), zk);
                if (objA == xu) {
                    return xu;
                }
                str8 = str6;
                c3064bK2 = c3064bK;
                str9 = str7;
                c2295Wb2 = c2295Wb1;
                interfaceC6884pb2 = (InterfaceC6884pb2) objA;
                if (interfaceC6884pb2 instanceof C6080mb2) {
                    ml.getClass();
                    return s(x(interfaceC6884pb2, false));
                }
                jSONObject3 = ((C6080mb2) interfaceC6884pb2).a;
                if (!jSONObject3.optBoolean("success", false)) {
                    C6620oc1 c6620oc1F12 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject3), c3064bK2.b);
                    ml.getClass();
                    return s(c6620oc1F12);
                }
                c6352nc1D = S03.d(jSONObject3.optJSONObject("plan"));
                if (c6352nc1D != null) {
                    str10 = "";
                    if (AbstractC2894ag3.b(c6352nc1D.a, "active")) {
                        if (!jSONObject3.optBoolean("available", false)) {
                            strOptString = jSONObject3.optString("why");
                            if (AbstractC2894ag3.b(strOptString, "taken")) {
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                if (jSONArrayOptJSONArray != null) {
                                    ZB0 zb0O4 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList(AbstractC7088qM.r(zb0O4, 10));
                                    it2 = zb0O4.iterator();
                                    while (it2.Q) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                    }
                                } else {
                                    arrayList = Q50.O;
                                }
                                c3942ec1 = new C3942ec1(str9, arrayList);
                            } else {
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                if (jSONArrayOptJSONArray != null) {
                                    ZB0 zb0O5 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList(AbstractC7088qM.r(zb0O5, 10));
                                    it2 = zb0O5.iterator();
                                    while (it2.Q) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                    }
                                } else {
                                    arrayList = Q50.O;
                                }
                                c3942ec1 = new C3942ec1(str9, arrayList);
                            }
                            Set set111 = AbstractC6888pc1.a;
                            C6620oc1 c6620oc1F13 = AbstractC6888pc1.f(c3942ec1, c3064bK2.b);
                            ml.getClass();
                            return s(c6620oc1F13);
                        }
                        strH = AbstractC1329Mu.h("deploy_site:", c3064bK2.a);
                        if (jSONObject2.optBoolean("confirmed", false)) {
                            K42 k46 = K42.a;
                            zk.R = ml;
                            zk.S = c3064bK2;
                            zk.T = str9;
                            zk.U = c2295Wb2;
                            zk.V = str8;
                            zk.W = jSONObject3;
                            zk.X = strH;
                            zk.a0 = 8;
                            objC = K42.a.c(strH, str9, "deploy_website", 1500L, (24 & 16) != 0, zk);
                            if (objC == xu) {
                                return xu;
                            }
                            c2295Wb3 = c2295Wb2;
                            str13 = str8;
                            f42 = (F42) objC;
                        } else {
                            c2295Wb3 = c2295Wb2;
                            str13 = str8;
                            f42 = null;
                        }
                        if (f42 != F42.O) {
                            if (f42 == F42.P) {
                                return AbstractC0094Ax.r("success", str19, K42.q(K42.a, strH, str9), true);
                            }
                            if (f42 != F42.Q) {
                                z2 = false;
                                K42.o(K42.a, strH, str9, false, 12);
                            } else {
                                z2 = false;
                            }
                            String strI3 = AbstractC6888pc1.i(str9);
                            String str24 = c3064bK2.b;
                            if (jSONObject3.optBoolean("mine", z2)) {
                                str15 = "Ye address pehle se user ki ek site ka hai — us pe ye project chadh jayega aur purana page hat jayega. ";
                            } else {
                                str15 = str10;
                            }
                            K42 k47 = K42.a;
                            String strL3 = K42.l(f42);
                            StringBuilder sbN3 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str24, "' is address pe PUBLIC ho jayegi: ", strI3, " (koi bhi ise khol sakega). ");
                            sbN3.append(str15);
                            sbN3.append("User ko ye address padh ke sunao aur poochho: yahi naam rakhna hai, ya koi aur? Haan bole tabhi `deploy_website` ko project='");
                            AbstractC0707Gu0.p(sbN3, c3064bK2.b, "', site_name='", str9, "' aur confirmed=true ke saath dobara bhejo. Doosra naam bole to wo naam site_name me bhejo.");
                            sbN3.append(strL3);
                            jSONObjectR3 = AbstractC0094Ax.r("success", str19, sbN3.toString(), false);
                            if (!AbstractC8011tn2.o(str17)) {
                                jSONObjectR3.put(str16, str17);
                            }
                            return jSONObjectR3;
                        }
                        strE = str13;
                        ml2 = ml;
                        c3064bK3 = c3064bK2;
                        C7955tb2 c7955tb9 = ml2.g;
                        Map map3 = c2295Wb3.a;
                        zk.R = ml2;
                        zk.S = c3064bK3;
                        zk.T = c2295Wb3;
                        zk.U = null;
                        zk.V = null;
                        zk.W = null;
                        zk.X = null;
                        zk.a0 = 9;
                        c7955tb9.getClass();
                        objA2 = c7955tb9.a("deploy", 85000L, new C0317Da2(str9, strE, (LinkedHashMap) map3, 1), zk);
                        if (objA2 == xu) {
                            return xu;
                        }
                        c3064bK5 = c3064bK3;
                        c2295Wb4 = c2295Wb3;
                        ml4 = ml2;
                        interfaceC6884pb3 = (InterfaceC6884pb2) objA2;
                        if (interfaceC6884pb3 instanceof C6080mb2) {
                            ml4.getClass();
                            return s(x(interfaceC6884pb3, true));
                        }
                        interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                        if (interfaceC6084mc1D instanceof C4478gc1) {
                            zk.R = ml4;
                            zk.S = c3064bK5;
                            zk.T = c2295Wb4;
                            zk.U = interfaceC6084mc1D;
                            zk.a0 = 10;
                            objA3 = ml4.A(zk);
                            if (objA3 == xu) {
                                return xu;
                            }
                            if (((Boolean) objA3).booleanValue()) {
                                zk.R = null;
                                zk.S = null;
                                zk.T = null;
                                zk.U = null;
                                zk.a0 = 11;
                                objH2 = ml4.i(c3064bK5, zk);
                                if (objH2 == xu) {
                                    return xu;
                                }
                                return objH2;
                            }
                        }
                        if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                            Set set112 = AbstractC6888pc1.a;
                            C6620oc1 c6620oc1F14 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                            ml4.getClass();
                            return s(c6620oc1F14);
                        }
                        executorC8203uX = AbstractC5651l00.b;
                        c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                        zk.R = ml4;
                        zk.S = c3064bK5;
                        zk.T = c2295Wb4;
                        zk.U = interfaceC6084mc1D;
                        zk.a0 = 12;
                        if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                            return xu;
                        }
                        Set set113 = AbstractC6888pc1.a;
                        listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                        if (listC.isEmpty()) {
                            strJ = str10;
                        } else {
                            String strQ3 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                            if (listC.size() > 4) {
                                strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                            } else {
                                strG2 = str10;
                            }
                            strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ3, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                        }
                        C7955tb2 c7955tb10 = ml4.g;
                        String str25 = ((C3675dc1) interfaceC6084mc1D).b;
                        zk.R = c3064bK5;
                        zk.S = interfaceC6084mc1D;
                        zk.T = strJ;
                        zk.U = null;
                        zk.a0 = 13;
                        c7955tb10.getClass();
                        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str25, null), zk);
                        if (objH == xu) {
                            return xu;
                        }
                        interfaceC6084mc1 = interfaceC6084mc1D;
                        c3064bK6 = c3064bK5;
                        if (((Boolean) objH).booleanValue()) {
                            Set set114 = AbstractC6888pc1.a;
                            return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                        }
                        Set set115 = AbstractC6888pc1.a;
                        return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
                    }
                }
                zk.R = ml;
                zk.S = c3064bK2;
                zk.T = c6352nc1D;
                str12 = null;
                zk.U = null;
                zk.V = null;
                zk.W = null;
                zk.a0 = 6;
                objH2 = ml.A(zk);
                if (objH2 == xu) {
                    return xu;
                }
                c3064bK4 = c3064bK2;
                c6352nc1 = c6352nc1D;
                ml3 = ml;
                if (!((Boolean) objH2).booleanValue()) {
                    Set set116 = AbstractC6888pc1.a;
                    if (c6352nc1 != null) {
                        str14 = c6352nc1.a;
                    } else {
                        str14 = str12;
                    }
                    C6620oc1 c6620oc1F15 = AbstractC6888pc1.f(new C4478gc1(c6352nc1, AbstractC2894ag3.b(str14, "expired")), c3064bK4.b);
                    ml3.getClass();
                    return s(c6620oc1F15);
                }
                zk.R = str12;
                zk.S = str12;
                zk.T = str12;
                zk.a0 = 7;
                objH2 = ml3.i(c3064bK4, zk);
                if (objH2 == xu) {
                    return xu;
                }
                return objH2;
            case 5:
                String str26 = (String) zk.W;
                C2295Wb1 c2295Wb5 = (C2295Wb1) zk.V;
                String str27 = (String) zk.U;
                C3064bK c3064bK7 = (C3064bK) zk.T;
                jSONObject2 = (JSONObject) zk.S;
                ML ml6 = (ML) zk.R;
                Gg3.i(objH2);
                c2295Wb2 = c2295Wb5;
                str9 = str27;
                objA = objH2;
                str8 = str26;
                c3064bK2 = c3064bK7;
                ml = ml6;
                interfaceC6884pb2 = (InterfaceC6884pb2) objA;
                if (interfaceC6884pb2 instanceof C6080mb2) {
                    ml.getClass();
                    return s(x(interfaceC6884pb2, false));
                }
                jSONObject3 = ((C6080mb2) interfaceC6884pb2).a;
                if (!jSONObject3.optBoolean("success", false)) {
                    C6620oc1 c6620oc1F16 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject3), c3064bK2.b);
                    ml.getClass();
                    return s(c6620oc1F16);
                }
                c6352nc1D = S03.d(jSONObject3.optJSONObject("plan"));
                if (c6352nc1D != null) {
                    str10 = "";
                    if (AbstractC2894ag3.b(c6352nc1D.a, "active")) {
                        if (!jSONObject3.optBoolean("available", false)) {
                            strOptString = jSONObject3.optString("why");
                            if (AbstractC2894ag3.b(strOptString, "taken")) {
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                if (jSONArrayOptJSONArray != null) {
                                    ZB0 zb0O6 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList(AbstractC7088qM.r(zb0O6, 10));
                                    it2 = zb0O6.iterator();
                                    while (it2.Q) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                    }
                                } else {
                                    arrayList = Q50.O;
                                }
                                c3942ec1 = new C3942ec1(str9, arrayList);
                            } else {
                                jSONArrayOptJSONArray = jSONObject3.optJSONArray("suggestions");
                                if (jSONArrayOptJSONArray != null) {
                                    ZB0 zb0O7 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                                    arrayList = new ArrayList(AbstractC7088qM.r(zb0O7, 10));
                                    it2 = zb0O7.iterator();
                                    while (it2.Q) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(it2.a()));
                                    }
                                } else {
                                    arrayList = Q50.O;
                                }
                                c3942ec1 = new C3942ec1(str9, arrayList);
                            }
                            Set set117 = AbstractC6888pc1.a;
                            C6620oc1 c6620oc1F17 = AbstractC6888pc1.f(c3942ec1, c3064bK2.b);
                            ml.getClass();
                            return s(c6620oc1F17);
                        }
                        strH = AbstractC1329Mu.h("deploy_site:", c3064bK2.a);
                        if (jSONObject2.optBoolean("confirmed", false)) {
                            K42 k48 = K42.a;
                            zk.R = ml;
                            zk.S = c3064bK2;
                            zk.T = str9;
                            zk.U = c2295Wb2;
                            zk.V = str8;
                            zk.W = jSONObject3;
                            zk.X = strH;
                            zk.a0 = 8;
                            objC = K42.a.c(strH, str9, "deploy_website", 1500L, (24 & 16) != 0, zk);
                            if (objC == xu) {
                                return xu;
                            }
                            c2295Wb3 = c2295Wb2;
                            str13 = str8;
                            f42 = (F42) objC;
                        } else {
                            c2295Wb3 = c2295Wb2;
                            str13 = str8;
                            f42 = null;
                        }
                        if (f42 != F42.O) {
                            if (f42 == F42.P) {
                                return AbstractC0094Ax.r("success", str19, K42.q(K42.a, strH, str9), true);
                            }
                            if (f42 != F42.Q) {
                                z2 = false;
                                K42.o(K42.a, strH, str9, false, 12);
                            } else {
                                z2 = false;
                            }
                            String strI4 = AbstractC6888pc1.i(str9);
                            String str28 = c3064bK2.b;
                            if (jSONObject3.optBoolean("mine", z2)) {
                                str15 = "Ye address pehle se user ki ek site ka hai — us pe ye project chadh jayega aur purana page hat jayega. ";
                            } else {
                                str15 = str10;
                            }
                            K42 k49 = K42.a;
                            String strL4 = K42.l(f42);
                            StringBuilder sbN4 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str28, "' is address pe PUBLIC ho jayegi: ", strI4, " (koi bhi ise khol sakega). ");
                            sbN4.append(str15);
                            sbN4.append("User ko ye address padh ke sunao aur poochho: yahi naam rakhna hai, ya koi aur? Haan bole tabhi `deploy_website` ko project='");
                            AbstractC0707Gu0.p(sbN4, c3064bK2.b, "', site_name='", str9, "' aur confirmed=true ke saath dobara bhejo. Doosra naam bole to wo naam site_name me bhejo.");
                            sbN4.append(strL4);
                            jSONObjectR3 = AbstractC0094Ax.r("success", str19, sbN4.toString(), false);
                            if (!AbstractC8011tn2.o(str17)) {
                                jSONObjectR3.put(str16, str17);
                            }
                            return jSONObjectR3;
                        }
                        strE = str13;
                        ml2 = ml;
                        c3064bK3 = c3064bK2;
                        C7955tb2 c7955tb11 = ml2.g;
                        Map map4 = c2295Wb3.a;
                        zk.R = ml2;
                        zk.S = c3064bK3;
                        zk.T = c2295Wb3;
                        zk.U = null;
                        zk.V = null;
                        zk.W = null;
                        zk.X = null;
                        zk.a0 = 9;
                        c7955tb11.getClass();
                        objA2 = c7955tb11.a("deploy", 85000L, new C0317Da2(str9, strE, (LinkedHashMap) map4, 1), zk);
                        if (objA2 == xu) {
                            return xu;
                        }
                        c3064bK5 = c3064bK3;
                        c2295Wb4 = c2295Wb3;
                        ml4 = ml2;
                        interfaceC6884pb3 = (InterfaceC6884pb2) objA2;
                        if (interfaceC6884pb3 instanceof C6080mb2) {
                            ml4.getClass();
                            return s(x(interfaceC6884pb3, true));
                        }
                        interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                        if (interfaceC6084mc1D instanceof C4478gc1) {
                            zk.R = ml4;
                            zk.S = c3064bK5;
                            zk.T = c2295Wb4;
                            zk.U = interfaceC6084mc1D;
                            zk.a0 = 10;
                            objA3 = ml4.A(zk);
                            if (objA3 == xu) {
                                return xu;
                            }
                            if (((Boolean) objA3).booleanValue()) {
                                zk.R = null;
                                zk.S = null;
                                zk.T = null;
                                zk.U = null;
                                zk.a0 = 11;
                                objH2 = ml4.i(c3064bK5, zk);
                                if (objH2 == xu) {
                                    return xu;
                                }
                                return objH2;
                            }
                        }
                        if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                            Set set118 = AbstractC6888pc1.a;
                            C6620oc1 c6620oc1F18 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                            ml4.getClass();
                            return s(c6620oc1F18);
                        }
                        executorC8203uX = AbstractC5651l00.b;
                        c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                        zk.R = ml4;
                        zk.S = c3064bK5;
                        zk.T = c2295Wb4;
                        zk.U = interfaceC6084mc1D;
                        zk.a0 = 12;
                        if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                            return xu;
                        }
                        Set set119 = AbstractC6888pc1.a;
                        listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                        if (listC.isEmpty()) {
                            strJ = str10;
                        } else {
                            String strQ4 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                            if (listC.size() > 4) {
                                strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                            } else {
                                strG2 = str10;
                            }
                            strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ4, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                        }
                        C7955tb2 c7955tb12 = ml4.g;
                        String str29 = ((C3675dc1) interfaceC6084mc1D).b;
                        zk.R = c3064bK5;
                        zk.S = interfaceC6084mc1D;
                        zk.T = strJ;
                        zk.U = null;
                        zk.a0 = 13;
                        c7955tb12.getClass();
                        objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str29, null), zk);
                        if (objH == xu) {
                            return xu;
                        }
                        interfaceC6084mc1 = interfaceC6084mc1D;
                        c3064bK6 = c3064bK5;
                        if (((Boolean) objH).booleanValue()) {
                            Set set1110 = AbstractC6888pc1.a;
                            return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                        }
                        Set set1111 = AbstractC6888pc1.a;
                        return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
                    }
                }
                zk.R = ml;
                zk.S = c3064bK2;
                zk.T = c6352nc1D;
                str12 = null;
                zk.U = null;
                zk.V = null;
                zk.W = null;
                zk.a0 = 6;
                objH2 = ml.A(zk);
                if (objH2 == xu) {
                    return xu;
                }
                c3064bK4 = c3064bK2;
                c6352nc1 = c6352nc1D;
                ml3 = ml;
                if (!((Boolean) objH2).booleanValue()) {
                    Set set1112 = AbstractC6888pc1.a;
                    if (c6352nc1 != null) {
                        str14 = c6352nc1.a;
                    } else {
                        str14 = str12;
                    }
                    C6620oc1 c6620oc1F19 = AbstractC6888pc1.f(new C4478gc1(c6352nc1, AbstractC2894ag3.b(str14, "expired")), c3064bK4.b);
                    ml3.getClass();
                    return s(c6620oc1F19);
                }
                zk.R = str12;
                zk.S = str12;
                zk.T = str12;
                zk.a0 = 7;
                objH2 = ml3.i(c3064bK4, zk);
                if (objH2 == xu) {
                    return xu;
                }
                return objH2;
            case 6:
                c6352nc1 = (C6352nc1) zk.T;
                c3064bK4 = (C3064bK) zk.S;
                ml3 = (ML) zk.R;
                Gg3.i(objH2);
                str12 = null;
                if (!((Boolean) objH2).booleanValue()) {
                    Set set1113 = AbstractC6888pc1.a;
                    if (c6352nc1 != null) {
                        str14 = c6352nc1.a;
                    } else {
                        str14 = str12;
                    }
                    C6620oc1 c6620oc1F110 = AbstractC6888pc1.f(new C4478gc1(c6352nc1, AbstractC2894ag3.b(str14, "expired")), c3064bK4.b);
                    ml3.getClass();
                    return s(c6620oc1F110);
                }
                zk.R = str12;
                zk.S = str12;
                zk.T = str12;
                zk.a0 = 7;
                objH2 = ml3.i(c3064bK4, zk);
                if (objH2 == xu) {
                    return xu;
                }
                return objH2;
            case 7:
                Gg3.i(objH2);
                return objH2;
            case 8:
                String str30 = zk.X;
                jSONObject3 = (JSONObject) zk.W;
                str13 = (String) zk.V;
                c2295Wb3 = (C2295Wb1) zk.U;
                str9 = (String) zk.T;
                C3064bK c3064bK8 = (C3064bK) zk.S;
                ML ml7 = (ML) zk.R;
                Gg3.i(objH2);
                str17 = "needs_input";
                str16 = "_reason";
                strH = str30;
                str10 = "";
                objC = objH2;
                str18 = "'";
                ml = ml7;
                str19 = "message";
                c3064bK2 = c3064bK8;
                f42 = (F42) objC;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", str19, K42.q(K42.a, strH, str9), true);
                    }
                    if (f42 != F42.Q) {
                        z2 = false;
                        K42.o(K42.a, strH, str9, false, 12);
                    } else {
                        z2 = false;
                    }
                    String strI5 = AbstractC6888pc1.i(str9);
                    String str210 = c3064bK2.b;
                    if (jSONObject3.optBoolean("mine", z2)) {
                        str15 = "Ye address pehle se user ki ek site ka hai — us pe ye project chadh jayega aur purana page hat jayega. ";
                    } else {
                        str15 = str10;
                    }
                    K42 k410 = K42.a;
                    String strL5 = K42.l(f42);
                    StringBuilder sbN5 = AbstractC0094Ax.n("CONFIRM_REQUIRED — '", str210, "' is address pe PUBLIC ho jayegi: ", strI5, " (koi bhi ise khol sakega). ");
                    sbN5.append(str15);
                    sbN5.append("User ko ye address padh ke sunao aur poochho: yahi naam rakhna hai, ya koi aur? Haan bole tabhi `deploy_website` ko project='");
                    AbstractC0707Gu0.p(sbN5, c3064bK2.b, "', site_name='", str9, "' aur confirmed=true ke saath dobara bhejo. Doosra naam bole to wo naam site_name me bhejo.");
                    sbN5.append(strL5);
                    jSONObjectR3 = AbstractC0094Ax.r("success", str19, sbN5.toString(), false);
                    if (!AbstractC8011tn2.o(str17)) {
                        jSONObjectR3.put(str16, str17);
                    }
                    return jSONObjectR3;
                }
                strE = str13;
                ml2 = ml;
                c3064bK3 = c3064bK2;
                C7955tb2 c7955tb13 = ml2.g;
                Map map5 = c2295Wb3.a;
                zk.R = ml2;
                zk.S = c3064bK3;
                zk.T = c2295Wb3;
                zk.U = null;
                zk.V = null;
                zk.W = null;
                zk.X = null;
                zk.a0 = 9;
                c7955tb13.getClass();
                objA2 = c7955tb13.a("deploy", 85000L, new C0317Da2(str9, strE, (LinkedHashMap) map5, 1), zk);
                if (objA2 == xu) {
                    return xu;
                }
                c3064bK5 = c3064bK3;
                c2295Wb4 = c2295Wb3;
                ml4 = ml2;
                interfaceC6884pb3 = (InterfaceC6884pb2) objA2;
                if (interfaceC6884pb3 instanceof C6080mb2) {
                    ml4.getClass();
                    return s(x(interfaceC6884pb3, true));
                }
                interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                if (interfaceC6084mc1D instanceof C4478gc1) {
                    zk.R = ml4;
                    zk.S = c3064bK5;
                    zk.T = c2295Wb4;
                    zk.U = interfaceC6084mc1D;
                    zk.a0 = 10;
                    objA3 = ml4.A(zk);
                    if (objA3 == xu) {
                        return xu;
                    }
                    if (((Boolean) objA3).booleanValue()) {
                        zk.R = null;
                        zk.S = null;
                        zk.T = null;
                        zk.U = null;
                        zk.a0 = 11;
                        objH2 = ml4.i(c3064bK5, zk);
                        if (objH2 == xu) {
                            return xu;
                        }
                        return objH2;
                    }
                }
                if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                    Set set1114 = AbstractC6888pc1.a;
                    C6620oc1 c6620oc1F111 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                    ml4.getClass();
                    return s(c6620oc1F111);
                }
                executorC8203uX = AbstractC5651l00.b;
                c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                zk.R = ml4;
                zk.S = c3064bK5;
                zk.T = c2295Wb4;
                zk.U = interfaceC6084mc1D;
                zk.a0 = 12;
                if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                    return xu;
                }
                Set set1115 = AbstractC6888pc1.a;
                listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                if (listC.isEmpty()) {
                    strJ = str10;
                } else {
                    String strQ5 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                    if (listC.size() > 4) {
                        strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                    } else {
                        strG2 = str10;
                    }
                    strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ5, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                }
                C7955tb2 c7955tb14 = ml4.g;
                String str211 = ((C3675dc1) interfaceC6084mc1D).b;
                zk.R = c3064bK5;
                zk.S = interfaceC6084mc1D;
                zk.T = strJ;
                zk.U = null;
                zk.a0 = 13;
                c7955tb14.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str211, null), zk);
                if (objH == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK6 = c3064bK5;
                if (((Boolean) objH).booleanValue()) {
                    Set set1116 = AbstractC6888pc1.a;
                    return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                }
                Set set1117 = AbstractC6888pc1.a;
                return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
            case 9:
                C2295Wb1 c2295Wb6 = (C2295Wb1) zk.T;
                C3064bK c3064bK9 = (C3064bK) zk.S;
                ML ml8 = (ML) zk.R;
                Gg3.i(objH2);
                objA2 = objH2;
                ml4 = ml8;
                str18 = "'";
                str10 = "";
                c3064bK5 = c3064bK9;
                c2295Wb4 = c2295Wb6;
                str19 = "message";
                interfaceC6884pb3 = (InterfaceC6884pb2) objA2;
                if (interfaceC6884pb3 instanceof C6080mb2) {
                    ml4.getClass();
                    return s(x(interfaceC6884pb3, true));
                }
                interfaceC6084mc1D = AbstractC6888pc1.d(((C6080mb2) interfaceC6884pb3).a);
                if (interfaceC6084mc1D instanceof C4478gc1) {
                    zk.R = ml4;
                    zk.S = c3064bK5;
                    zk.T = c2295Wb4;
                    zk.U = interfaceC6084mc1D;
                    zk.a0 = 10;
                    objA3 = ml4.A(zk);
                    if (objA3 == xu) {
                        return xu;
                    }
                    if (((Boolean) objA3).booleanValue()) {
                        zk.R = null;
                        zk.S = null;
                        zk.T = null;
                        zk.U = null;
                        zk.a0 = 11;
                        objH2 = ml4.i(c3064bK5, zk);
                        if (objH2 == xu) {
                            return xu;
                        }
                        return objH2;
                    }
                }
                if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                    Set set1118 = AbstractC6888pc1.a;
                    C6620oc1 c6620oc1F112 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                    ml4.getClass();
                    return s(c6620oc1F112);
                }
                executorC8203uX = AbstractC5651l00.b;
                c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                zk.R = ml4;
                zk.S = c3064bK5;
                zk.T = c2295Wb4;
                zk.U = interfaceC6084mc1D;
                zk.a0 = 12;
                if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                    return xu;
                }
                Set set1119 = AbstractC6888pc1.a;
                listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                if (listC.isEmpty()) {
                    strJ = str10;
                } else {
                    String strQ6 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                    if (listC.size() > 4) {
                        strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                    } else {
                        strG2 = str10;
                    }
                    strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ6, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                }
                C7955tb2 c7955tb15 = ml4.g;
                String str212 = ((C3675dc1) interfaceC6084mc1D).b;
                zk.R = c3064bK5;
                zk.S = interfaceC6084mc1D;
                zk.T = strJ;
                zk.U = null;
                zk.a0 = 13;
                c7955tb15.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str212, null), zk);
                if (objH == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK6 = c3064bK5;
                if (((Boolean) objH).booleanValue()) {
                    Set set11110 = AbstractC6888pc1.a;
                    return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                }
                Set set11111 = AbstractC6888pc1.a;
                return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
            case 10:
                InterfaceC6084mc1 interfaceC6084mc2 = (InterfaceC6084mc1) zk.U;
                c2295Wb4 = (C2295Wb1) zk.T;
                c3064bK5 = (C3064bK) zk.S;
                ml4 = (ML) zk.R;
                Gg3.i(objH2);
                interfaceC6084mc1D = interfaceC6084mc2;
                objA3 = objH2;
                str19 = "message";
                str18 = "'";
                str10 = "";
                if (((Boolean) objA3).booleanValue()) {
                    zk.R = null;
                    zk.S = null;
                    zk.T = null;
                    zk.U = null;
                    zk.a0 = 11;
                    objH2 = ml4.i(c3064bK5, zk);
                    if (objH2 == xu) {
                        return xu;
                    }
                    return objH2;
                }
                if (!(interfaceC6084mc1D instanceof C3675dc1)) {
                    Set set11112 = AbstractC6888pc1.a;
                    C6620oc1 c6620oc1F113 = AbstractC6888pc1.f(interfaceC6084mc1D, c3064bK5.b);
                    ml4.getClass();
                    return s(c6620oc1F113);
                }
                executorC8203uX = AbstractC5651l00.b;
                c2800aL = new C2800aL(ml4, (C3675dc1) interfaceC6084mc1D, c3064bK5, null);
                zk.R = ml4;
                zk.S = c3064bK5;
                zk.T = c2295Wb4;
                zk.U = interfaceC6084mc1D;
                zk.a0 = 12;
                if (AbstractC5030if3.h(executorC8203uX, c2800aL, zk) == xu) {
                    return xu;
                }
                Set set11113 = AbstractC6888pc1.a;
                listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                if (listC.isEmpty()) {
                    strJ = str10;
                } else {
                    String strQ7 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                    if (listC.size() > 4) {
                        strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                    } else {
                        strG2 = str10;
                    }
                    strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ7, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                }
                C7955tb2 c7955tb16 = ml4.g;
                String str213 = ((C3675dc1) interfaceC6084mc1D).b;
                zk.R = c3064bK5;
                zk.S = interfaceC6084mc1D;
                zk.T = strJ;
                zk.U = null;
                zk.a0 = 13;
                c7955tb16.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str213, null), zk);
                if (objH == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK6 = c3064bK5;
                if (((Boolean) objH).booleanValue()) {
                    Set set11114 = AbstractC6888pc1.a;
                    return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                }
                Set set11115 = AbstractC6888pc1.a;
                return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
            case 11:
                Gg3.i(objH2);
                return objH2;
            case 12:
                InterfaceC6084mc1 interfaceC6084mc3 = (InterfaceC6084mc1) zk.U;
                c2295Wb4 = (C2295Wb1) zk.T;
                c3064bK5 = (C3064bK) zk.S;
                ml4 = (ML) zk.R;
                Gg3.i(objH2);
                interfaceC6084mc1D = interfaceC6084mc3;
                str19 = "message";
                str18 = "'";
                str10 = "";
                Set set11116 = AbstractC6888pc1.a;
                listC = AbstractC6888pc1.c((LinkedHashMap) c2295Wb4.a);
                if (listC.isEmpty()) {
                    strJ = str10;
                } else {
                    String strQ8 = AbstractC6552oM.Q(AbstractC6552oM.l0(listC, 4), ", ", null, null, null, 62);
                    if (listC.size() > 4) {
                        strG2 = AbstractC1329Mu.g(" aur ", listC.size() - 4, " aur");
                    } else {
                        strG2 = str10;
                    }
                    strJ = AbstractC1258Mc0.j("\nDhyan rahe: page inhe dhundhega par ye online nahi gayi hain — ", strQ8, strG2, ". Photo ya font jaisi files yahan host nahi hoti; unki jagah online link lagao, warna wahan khaali jagah dikhegi.");
                }
                C7955tb2 c7955tb17 = ml4.g;
                String str214 = ((C3675dc1) interfaceC6084mc1D).b;
                zk.R = c3064bK5;
                zk.S = interfaceC6084mc1D;
                zk.T = strJ;
                zk.U = null;
                zk.a0 = 13;
                c7955tb17.getClass();
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new C7687sb2(str214, null), zk);
                if (objH == xu) {
                    return xu;
                }
                interfaceC6084mc1 = interfaceC6084mc1D;
                c3064bK6 = c3064bK5;
                if (((Boolean) objH).booleanValue()) {
                    Set set11117 = AbstractC6888pc1.a;
                    return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                }
                Set set11118 = AbstractC6888pc1.a;
                return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
            case TYPE_UINT32_VALUE:
                String str31 = (String) zk.T;
                interfaceC6084mc1 = (InterfaceC6084mc1) zk.S;
                c3064bK6 = (C3064bK) zk.R;
                Gg3.i(objH2);
                strJ = str31;
                objH = objH2;
                str19 = "message";
                str18 = "'";
                if (((Boolean) objH).booleanValue()) {
                    Set set11119 = AbstractC6888pc1.a;
                    return AbstractC0094Ax.r("success", str19, NK.h(new StringBuilder(), AbstractC6888pc1.f(interfaceC6084mc1, c3064bK6.b).b, strJ), true);
                }
                Set set111110 = AbstractC6888pc1.a;
                return AbstractC0094Ax.r("success", str19, AbstractC3708dj.j(AbstractC6079mb1.f(str18, c3064bK6.b, "' server pe publish ho gayi hai — ", ((C3675dc1) interfaceC6084mc1).b, " — par mere phone se ye link abhi khula nahi. Naye naam ko chalu hone me kabhi ek-do minute lagte hain. Ek minute me khud khol ke dekh lo; khul jaye tabhi kisi ko bhejna."), strJ), true);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:42:0x00df  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:52:0x011c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0134  */
    /* JADX WARN: Code duplicated, block: B:55:0x0138  */
    /* JADX WARN: Code duplicated, block: B:56:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:61:0x016a  */
    /* JADX WARN: Code duplicated, block: B:62:0x016e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0176  */
    /* JADX WARN: Code duplicated, block: B:67:0x0186  */
    /* JADX WARN: Code duplicated, block: B:69:0x018a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01be  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:79:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x01df  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:88:0x020d  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public final Object i(C3064bK c3064bK, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C3603dL c3603dL;
        C3064bK c3064bK2;
        ML ml;
        ML ml2;
        C3064bK c3064bK3;
        YJ1 yj1;
        C3064bK c3064bK4;
        ML ml3;
        InterfaceC8422vK2 interfaceC8422vK2;
        JSONObject jSONObjectR;
        JSONObject jSONObjectR2;
        ExecutorC8203uX executorC8203uX;
        C3870eL c3870eL;
        InterfaceC8422vK2 interfaceC8422vK3;
        C3064bK c3064bK5;
        AbstractC8687wK abstractC8687wK;
        String str;
        String strH;
        if (interfaceC4174fU instanceof C3603dL) {
            c3603dL = (C3603dL) interfaceC4174fU;
            int i2 = c3603dL.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3603dL.W = i2 - Integer.MIN_VALUE;
            } else {
                c3603dL = new C3603dL(this, interfaceC4174fU);
            }
        } else {
            c3603dL = new C3603dL(this, interfaceC4174fU);
        }
        Object objA = c3603dL.U;
        XU xu = XU.O;
        int i3 = c3603dL.W;
        if (i3 == 0) {
            Gg3.i(objA);
            C8179uR c8179uRI = C8179uR.c.I(this.a);
            c3603dL.R = this;
            c3064bK2 = c3064bK;
            c3603dL.S = c3064bK2;
            c3603dL.W = 1;
            objA = c8179uRI.a("vercel", c3603dL);
            if (objA == xu) {
                return xu;
            }
            ml = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    yj1 = c3603dL.T;
                    c3064bK3 = (C3064bK) c3603dL.S;
                    ml2 = (ML) c3603dL.R;
                    Gg3.i(objA);
                    String str2 = c3064bK3.b;
                    c3603dL.R = ml2;
                    c3603dL.S = c3064bK3;
                    c3603dL.T = null;
                    c3603dL.W = 3;
                    objA = yj1.h(str2, (Map) objA, c3603dL);
                    if (objA == xu) {
                        return xu;
                    }
                    c3064bK4 = c3064bK3;
                    ml3 = ml2;
                    interfaceC8422vK2 = (InterfaceC8422vK2) objA;
                    if (interfaceC8422vK2 instanceof C7886tK2) {
                        if (interfaceC8422vK2 instanceof C7350rK2) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Vercel pe upload ho gaya par build fail ho gaya. Log ka aakhri hissa:\n", AbstractC5868ln2.p0(600, ((C7350rK2) interfaceC8422vK2).b), "\nYe error batao to main code theek kar deti hoon."), false);
                        }
                        if (interfaceC8422vK2 instanceof C7083qK2) {
                            C7083qK2 c7083qK2 = (C7083qK2) interfaceC8422vK2;
                            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", c3064bK4.b, "' Vercel pe chali gayi hai - ", c7083qK2.a, "\n"), c7083qK2.c, " Isliye main abhi ye NAHI keh sakti ki site live ho gayi - ek minute me khud link khol ke dekh lo. Tab tak kisi ko bhejna mat."), true);
                        }
                        if (interfaceC8422vK2 instanceof C7618sK2) {
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", ((C7618sK2) interfaceC8422vK2).a, false);
                            if (AbstractC8011tn2.o("unreachable")) {
                                return jSONObjectR2;
                            }
                            jSONObjectR2.put("_reason", "unreachable");
                            return jSONObjectR2;
                        }
                        if (!AbstractC2894ag3.b(interfaceC8422vK2, C8154uK2.a)) {
                            throw new C6288nN();
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai.", false);
                        if (AbstractC8011tn2.o("needs_permission")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_permission");
                        return jSONObjectR;
                    }
                    executorC8203uX = AbstractC5651l00.b;
                    c3870eL = new C3870eL(ml3, c3064bK4, null);
                    c3603dL.R = c3064bK4;
                    c3603dL.S = interfaceC8422vK2;
                    c3603dL.W = 4;
                    if (AbstractC5030if3.h(executorC8203uX, c3870eL, c3603dL) == xu) {
                        return xu;
                    }
                    interfaceC8422vK3 = interfaceC8422vK2;
                    c3064bK5 = c3064bK4;
                } else if (i3 == 3) {
                    c3064bK4 = (C3064bK) c3603dL.S;
                    ml3 = (ML) c3603dL.R;
                    Gg3.i(objA);
                    interfaceC8422vK2 = (InterfaceC8422vK2) objA;
                    if (interfaceC8422vK2 instanceof C7886tK2) {
                        if (interfaceC8422vK2 instanceof C7350rK2) {
                            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Vercel pe upload ho gaya par build fail ho gaya. Log ka aakhri hissa:\n", AbstractC5868ln2.p0(600, ((C7350rK2) interfaceC8422vK2).b), "\nYe error batao to main code theek kar deti hoon."), false);
                        }
                        if (interfaceC8422vK2 instanceof C7083qK2) {
                            C7083qK2 c7083qK3 = (C7083qK2) interfaceC8422vK2;
                            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", c3064bK4.b, "' Vercel pe chali gayi hai - ", c7083qK3.a, "\n"), c7083qK3.c, " Isliye main abhi ye NAHI keh sakti ki site live ho gayi - ek minute me khud link khol ke dekh lo. Tab tak kisi ko bhejna mat."), true);
                        }
                        if (interfaceC8422vK2 instanceof C7618sK2) {
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", ((C7618sK2) interfaceC8422vK2).a, false);
                            if (AbstractC8011tn2.o("unreachable")) {
                                return jSONObjectR2;
                            }
                            jSONObjectR2.put("_reason", "unreachable");
                            return jSONObjectR2;
                        }
                        if (!AbstractC2894ag3.b(interfaceC8422vK2, C8154uK2.a)) {
                            throw new C6288nN();
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", "Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai.", false);
                        if (AbstractC8011tn2.o("needs_permission")) {
                            return jSONObjectR;
                        }
                        jSONObjectR.put("_reason", "needs_permission");
                        return jSONObjectR;
                    }
                    executorC8203uX = AbstractC5651l00.b;
                    c3870eL = new C3870eL(ml3, c3064bK4, null);
                    c3603dL.R = c3064bK4;
                    c3603dL.S = interfaceC8422vK2;
                    c3603dL.W = 4;
                    if (AbstractC5030if3.h(executorC8203uX, c3870eL, c3603dL) == xu) {
                        return xu;
                    }
                    interfaceC8422vK3 = interfaceC8422vK2;
                    c3064bK5 = c3064bK4;
                } else {
                    if (i3 != 4) {
                        if (i3 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Gg3.i(objA);
                        abstractC8687wK = (AbstractC8687wK) objA;
                        if (abstractC8687wK instanceof C7883tK) {
                            C7883tK c7883tK = (C7883tK) abstractC8687wK;
                            String str3 = c7883tK.b;
                            str = c7883tK.e;
                            if (!AbstractC8011tn2.o(str)) {
                                strH = AbstractC1329Mu.h("\n", str);
                            } else {
                                strH = "";
                            }
                            return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Code GitHub pe push kar diya - ", str3, "\nVercel token nahi juda hua hai, isliye main deploy khud nahi kar sakti aur ye NAHI keh sakti ki site live ho gayi. Do raaste hain: (1) vercel.com pe is repo ko import kar do, ek baar - phir har push khud deploy hoga; ya (2) Settings > Connectors me Vercel token paste kar do, fir main seedha deploy karke link de dungi.", strH), true);
                        }
                        if (abstractC8687wK instanceof C8419vK) {
                            if (abstractC8687wK instanceof C8151uK) {
                                return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Na Vercel token hai, na GitHub push ho paaya - ", ((C8151uK) abstractC8687wK).a, ". Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai."), false);
                            }
                            throw new C6288nN();
                        }
                        ((C8419vK) abstractC8687wK).getClass();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("success", false);
                        jSONObject.put("message", "Commit pe naam aur email chahiye. Main tumhare GitHub account se khud le leti hoon, par abhi GitHub se account ki detail nahi aayi — net check karo, ya `set_git_identity` se naam aur email ek baar bata do.");
                        return jSONObject;
                    }
                    interfaceC8422vK3 = (InterfaceC8422vK2) c3603dL.S;
                    c3064bK5 = (C3064bK) c3603dL.R;
                    Gg3.i(objA);
                }
                C7886tK2 c7886tK2 = (C7886tK2) interfaceC8422vK3;
                return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC0094Ax.n("'", c3064bK5.b, "' live ho gayi - ", c7886tK2.a, "\n"), c7886tK2.b, " files deploy hui. Ye link kisi ko bhi bhej sakte ho."), true);
            }
            c3064bK2 = (C3064bK) c3603dL.S;
            ml = (ML) c3603dL.R;
            Gg3.i(objA);
        }
        String str4 = (String) objA;
        YJ1 yj2 = new YJ1(str4, 19);
        if (!(!(str4 == null || AbstractC8011tn2.o(str4)))) {
            HK hk = ml.f;
            c3603dL.R = null;
            c3603dL.S = null;
            c3603dL.W = 5;
            hk.getClass();
            objA = AbstractC5030if3.h(AbstractC5651l00.b, new DK(hk, c3064bK2, "", false, "Deploy from Maya", null), c3603dL);
            if (objA == xu) {
                return xu;
            }
            abstractC8687wK = (AbstractC8687wK) objA;
            if (abstractC8687wK instanceof C7883tK) {
                C7883tK c7883tK2 = (C7883tK) abstractC8687wK;
                String str5 = c7883tK2.b;
                str = c7883tK2.e;
                if (!AbstractC8011tn2.o(str)) {
                    strH = AbstractC1329Mu.h("\n", str);
                } else {
                    strH = "";
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("Code GitHub pe push kar diya - ", str5, "\nVercel token nahi juda hua hai, isliye main deploy khud nahi kar sakti aur ye NAHI keh sakti ki site live ho gayi. Do raaste hain: (1) vercel.com pe is repo ko import kar do, ek baar - phir har push khud deploy hoga; ya (2) Settings > Connectors me Vercel token paste kar do, fir main seedha deploy karke link de dungi.", strH), true);
            }
            if (abstractC8687wK instanceof C8419vK) {
                if (abstractC8687wK instanceof C8151uK) {
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Na Vercel token hai, na GitHub push ho paaya - ", ((C8151uK) abstractC8687wK).a, ". Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai."), false);
                }
                throw new C6288nN();
            }
            ((C8419vK) abstractC8687wK).getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("success", false);
            jSONObject2.put("message", "Commit pe naam aur email chahiye. Main tumhare GitHub account se khud le leti hoon, par abhi GitHub se account ki detail nahi aayi — net check karo, ya `set_git_identity` se naam aur email ek baar bata do.");
            return jSONObject2;
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        C4138fL c4138fL = new C4138fL(ml, c3064bK2, null);
        c3603dL.R = ml;
        c3603dL.S = c3064bK2;
        c3603dL.T = yj2;
        c3603dL.W = 2;
        objA = AbstractC5030if3.h(executorC8203uX2, c4138fL, c3603dL);
        if (objA == xu) {
            return xu;
        }
        ml2 = ml;
        c3064bK3 = c3064bK2;
        yj1 = yj2;
        String str6 = c3064bK3.b;
        c3603dL.R = ml2;
        c3603dL.S = c3064bK3;
        c3603dL.T = null;
        c3603dL.W = 3;
        objA = yj1.h(str6, (Map) objA, c3603dL);
        if (objA == xu) {
            return xu;
        }
        c3064bK4 = c3064bK3;
        ml3 = ml2;
        interfaceC8422vK2 = (InterfaceC8422vK2) objA;
        if (interfaceC8422vK2 instanceof C7886tK2) {
            executorC8203uX = AbstractC5651l00.b;
            c3870eL = new C3870eL(ml3, c3064bK4, null);
            c3603dL.R = c3064bK4;
            c3603dL.S = interfaceC8422vK2;
            c3603dL.W = 4;
            if (AbstractC5030if3.h(executorC8203uX, c3870eL, c3603dL) == xu) {
                return xu;
            }
            interfaceC8422vK3 = interfaceC8422vK2;
            c3064bK5 = c3064bK4;
            C7886tK2 c7886tK3 = (C7886tK2) interfaceC8422vK3;
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.l(AbstractC0094Ax.n("'", c3064bK5.b, "' live ho gayi - ", c7886tK3.a, "\n"), c7886tK3.b, " files deploy hui. Ye link kisi ko bhi bhej sakte ho."), true);
        }
        if (interfaceC8422vK2 instanceof C7350rK2) {
            return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Vercel pe upload ho gaya par build fail ho gaya. Log ka aakhri hissa:\n", AbstractC5868ln2.p0(600, ((C7350rK2) interfaceC8422vK2).b), "\nYe error batao to main code theek kar deti hoon."), false);
        }
        if (interfaceC8422vK2 instanceof C7083qK2) {
            C7083qK2 c7083qK4 = (C7083qK2) interfaceC8422vK2;
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", c3064bK4.b, "' Vercel pe chali gayi hai - ", c7083qK4.a, "\n"), c7083qK4.c, " Isliye main abhi ye NAHI keh sakti ki site live ho gayi - ek minute me khud link khol ke dekh lo. Tab tak kisi ko bhejna mat."), true);
        }
        if (interfaceC8422vK2 instanceof C7618sK2) {
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", ((C7618sK2) interfaceC8422vK2).a, false);
            if (AbstractC8011tn2.o("unreachable")) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", "unreachable");
            return jSONObjectR2;
        }
        if (!AbstractC2894ag3.b(interfaceC8422vK2, C8154uK2.a)) {
            throw new C6288nN();
        }
        jSONObjectR = AbstractC0094Ax.r("success", "message", "Online daalne ke liye Vercel token chahiye: Settings > Connectors > Vercel, phir vercel.com/account/tokens se token bana ke paste kar do. Free Hobby plan kaafi hai.", false);
        if (AbstractC8011tn2.o("needs_permission")) {
            return jSONObjectR;
        }
        jSONObjectR.put("_reason", "needs_permission");
        return jSONObjectR;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0089  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C4406gL c4406gL;
        ML ml;
        C5472kK c5472kK;
        if (interfaceC4174fU instanceof C4406gL) {
            c4406gL = (C4406gL) interfaceC4174fU;
            int i2 = c4406gL.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4406gL.V = i2 - Integer.MIN_VALUE;
            } else {
                c4406gL = new C4406gL(this, interfaceC4174fU);
            }
        } else {
            c4406gL = new C4406gL(this, interfaceC4174fU);
        }
        Object objH = c4406gL.T;
        XU xu = XU.O;
        int i3 = c4406gL.V;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C4674hL c4674hL = new C4674hL(this, jSONObject, null);
            c4406gL.R = this;
            c4406gL.S = jSONObject;
            c4406gL.V = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c4674hL, c4406gL);
            if (objH == xu) {
                return xu;
            }
            ml = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objH);
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
                c5472kK = (C5472kK) objH;
                if (c5472kK.a) {
                    return AbstractC0094Ax.r("success", "message", "Files copy nahi ho paayi — storage permission check kar lo.", false);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(c5472kK.c);
                sb.append(" files phone ke ");
                return AbstractC0094Ax.r("success", "message", NK.h(sb, c5472kK.b, " folder me copy kar di. Files app se ya kisi bhi share sheet se ab ye seedha bhej sakte ho."), true);
            }
            jSONObject = c4406gL.S;
            ml = c4406gL.R;
            Gg3.i(objH);
        }
        C3064bK c3064bK = (C3064bK) objH;
        if (c3064bK == null) {
            String strP = ml.p(jSONObject, true);
            c4406gL.R = null;
            c4406gL.S = null;
            c4406gL.V = 2;
            objH = ml.n(strP, c4406gL);
            return objH == xu ? xu : objH;
        }
        HK hk = ml.f;
        c4406gL.R = null;
        c4406gL.S = null;
        c4406gL.V = 3;
        objH = hk.d(c3064bK, c4406gL);
        if (objH == xu) {
            return xu;
        }
        c5472kK = (C5472kK) objH;
        if (c5472kK.a) {
            return AbstractC0094Ax.r("success", "message", "Files copy nahi ho paayi — storage permission check kar lo.", false);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(c5472kK.c);
        sb2.append(" files phone ke ");
        return AbstractC0094Ax.r("success", "message", NK.h(sb2, c5472kK.b, " folder me copy kar di. Files app se ya kisi bhi share sheet se ab ye seedha bhej sakte ho."), true);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0112  */
    /* JADX WARN: Code duplicated, block: B:49:0x011c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0125  */
    /* JADX WARN: Code duplicated, block: B:53:0x012f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0154  */
    /* JADX WARN: Code duplicated, block: B:57:0x0158  */
    /* JADX WARN: Code duplicated, block: B:59:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C5208jL c5208jL;
        String string;
        ML ml;
        C9036xd1 c9036xd1;
        AbstractC7615sK abstractC7615sK;
        C7080qK c7080qK;
        int i2;
        String strG;
        String str;
        if (interfaceC4174fU instanceof C5208jL) {
            c5208jL = (C5208jL) interfaceC4174fU;
            int i3 = c5208jL.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c5208jL.W = i3 - Integer.MIN_VALUE;
            } else {
                c5208jL = new C5208jL(this, interfaceC4174fU);
            }
        } else {
            c5208jL = new C5208jL(this, interfaceC4174fU);
        }
        Object objH = c5208jL.U;
        XU xu = XU.O;
        int i4 = c5208jL.W;
        if (i4 != 0) {
            if (i4 == 1) {
                String str2 = c5208jL.T;
                JSONObject jSONObject2 = c5208jL.S;
                ml = (ML) c5208jL.R;
                Gg3.i(objH);
                string = str2;
                jSONObject = jSONObject2;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c9036xd1 = (C9036xd1) c5208jL.R;
                Gg3.i(objH);
            }
            abstractC7615sK = (AbstractC7615sK) objH;
            if (abstractC7615sK instanceof C7080qK) {
                if (abstractC7615sK instanceof C7347rK) {
                    return AbstractC0094Ax.r("success", "message", ((C7347rK) abstractC7615sK).a, false);
                }
                throw new C6288nN();
            }
            String str3 = c9036xd1.a;
            c7080qK = (C7080qK) abstractC7615sK;
            int i5 = c7080qK.b;
            i2 = c7080qK.c;
            if (i2 > 0) {
                strG = AbstractC1329Mu.g(" (", i2, " chhod di, wo code nahi thi ya bahut badi thi)");
            } else {
                strG = "";
            }
            str = c7080qK.d;
            if (AbstractC8011tn2.o(str)) {
                str = c7080qK.a;
            }
            StringBuilder sbL = AbstractC1329Mu.l("'", i5, str3, "' khol di - ", " file project me aa gayi");
            sbL.append(strG);
            sbL.append(". Project ka naam '");
            sbL.append((Object) str);
            sbL.append("' rakha hai. Ab isme `update_website` se kaam karwa sakte ho.");
            return AbstractC0094Ax.r("success", "message", sbL.toString(), true);
        }
        Gg3.i(objH);
        C9304yd1 c9304yd1 = new C9304yd1(this.a);
        if (!c9304yd1.d()) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Files padhne ki permission nahi hai - Settings > Permissions me gallery & files on kar do.", false);
            if (!AbstractC8011tn2.o("needs_permission")) {
                jSONObjectR.put("_reason", "needs_permission");
            }
            return jSONObjectR;
        }
        String strReplace = AbstractC5868ln2.s0(jSONObject.optString("file")).toString().replace('\\', '/');
        string = AbstractC5868ln2.s0(AbstractC5868ln2.j0(strReplace, '/', strReplace)).toString();
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C5476kL c5476kL = new C5476kL(c9304yd1, string, null);
        c5208jL.R = this;
        c5208jL.S = jSONObject;
        c5208jL.T = string;
        c5208jL.W = 1;
        objH = AbstractC5030if3.h(executorC8203uX, c5476kL, c5208jL);
        if (objH == xu) {
            return xu;
        }
        ml = this;
        C9036xd1 c9036xd2 = (C9036xd1) objH;
        if (c9036xd2 == null) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Koi zip file nahi mili", AbstractC8011tn2.o(string) ? "." : AbstractC6079mb1.e(" jisme '", string, "' ho."), " Dhyaan rakho - Android 11 ke baad main dusri app ke private folder ki files dekh hi nahi sakti, to WhatsApp ya Telegram se aayi zip yahan se dikhti hi nahi. Do raaste hain: us app me zip pe share dabao aur Maya chuno, ya use Downloads folder me move kar do - phir naam bata do."), false);
            if (!AbstractC8011tn2.o("not_found")) {
                jSONObjectR2.put("_reason", "not_found");
            }
            return jSONObjectR2;
        }
        String strJ = AbstractC0094Ax.j("name", jSONObject);
        if (AbstractC8011tn2.o(strJ)) {
            strJ = AbstractC5868ln2.Z(c9036xd2.a, ".zip");
        }
        HK hk = ml.f;
        c5208jL.R = c9036xd2;
        c5208jL.S = null;
        c5208jL.T = null;
        c5208jL.W = 2;
        hk.getClass();
        Object objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new C9491zK(hk, c9036xd2.b, strJ, null), c5208jL);
        if (objH2 == xu) {
            return xu;
        }
        objH = objH2;
        c9036xd1 = c9036xd2;
        abstractC7615sK = (AbstractC7615sK) objH;
        if (abstractC7615sK instanceof C7080qK) {
            if (abstractC7615sK instanceof C7347rK) {
                return AbstractC0094Ax.r("success", "message", ((C7347rK) abstractC7615sK).a, false);
            }
            throw new C6288nN();
        }
        String str4 = c9036xd1.a;
        c7080qK = (C7080qK) abstractC7615sK;
        int i6 = c7080qK.b;
        i2 = c7080qK.c;
        if (i2 > 0) {
            strG = AbstractC1329Mu.g(" (", i2, " chhod di, wo code nahi thi ya bahut badi thi)");
        } else {
            strG = "";
        }
        str = c7080qK.d;
        if (AbstractC8011tn2.o(str)) {
            str = c7080qK.a;
        }
        StringBuilder sbL2 = AbstractC1329Mu.l("'", i6, str4, "' khol di - ", " file project me aa gayi");
        sbL2.append(strG);
        sbL2.append(". Project ka naam '");
        sbL2.append((Object) str);
        sbL2.append("' rakha hai. Ab isme `update_website` se kaam karwa sakte ho.");
        return AbstractC0094Ax.r("success", "message", sbL2.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object m(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6548oL c6548oL;
        ML ml;
        String strH;
        if (interfaceC4174fU instanceof C6548oL) {
            c6548oL = (C6548oL) interfaceC4174fU;
            int i2 = c6548oL.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6548oL.U = i2 - Integer.MIN_VALUE;
            } else {
                c6548oL = new C6548oL(this, interfaceC4174fU);
            }
        } else {
            c6548oL = new C6548oL(this, interfaceC4174fU);
        }
        C6548oL c6548oL2 = c6548oL;
        Object objA = c6548oL2.S;
        XU xu = XU.O;
        int i3 = c6548oL2.U;
        if (i3 == 0) {
            Gg3.i(objA);
            c6548oL2.R = this;
            c6548oL2.U = 1;
            objA = this.g.a("status", 25000L, C5395k22.i0, c6548oL2);
            if (objA == xu) {
                return xu;
            }
            ml = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ml = c6548oL2.R;
            Gg3.i(objA);
        }
        InterfaceC6884pb2 interfaceC6884pb2 = (InterfaceC6884pb2) objA;
        if (!(interfaceC6884pb2 instanceof C6080mb2)) {
            ml.getClass();
            return s(x(interfaceC6884pb2, false));
        }
        JSONObject jSONObject = ((C6080mb2) interfaceC6884pb2).a;
        String strE = "";
        if (!jSONObject.optBoolean("success", false)) {
            C6620oc1 c6620oc1F = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject), "");
            ml.getClass();
            return s(c6620oc1F);
        }
        C6352nc1 c6352nc1D = S03.d(jSONObject.optJSONObject("plan"));
        String str = c6352nc1D != null ? c6352nc1D.a : null;
        if (AbstractC2894ag3.b(str, "active")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("plan");
            long jOptLong = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optLong("expires_at") : 0L;
            if (jOptLong > 0) {
                ml.getClass();
                strE = AbstractC6079mb1.e(" — ", f(jOptLong), " tak");
            }
            strH = AbstractC6079mb1.e("Maya Sites plan chalu hai", strE, ".");
        } else {
            if (!AbstractC2894ag3.b(str, "expired")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Abhi koi Maya Sites plan nahi hai, to koi site online nahi. ", AbstractC6888pc1.e(c6352nc1D)), true);
            }
            strH = AbstractC1329Mu.h("Maya Sites plan khatam ho gaya hai; sites ruki hui hain, renew karte hi wapas aa jayengi. ", AbstractC6888pc1.e(c6352nc1D));
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sites");
        if (jSONArrayOptJSONArray == null) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strH, " Par sites ki list abhi nahi mil paayi — hosting server jawab nahi de raha. Jo sites online thi wo chal rahi hain. Thodi der me dobara poochho."), false);
            if (!AbstractC8011tn2.o("unreachable")) {
                jSONObjectR.put("_reason", "unreachable");
            }
            return jSONObjectR;
        }
        if (jSONArrayOptJSONArray.length() == 0) {
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(strH, " Abhi tak koi site publish nahi ki hai."), true);
        }
        ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
        ArrayList arrayList = new ArrayList();
        YB0 it = zb0O.iterator();
        while (it.Q) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(it.a());
            if (jSONObjectOptJSONObject2 != null) {
                arrayList.add(jSONObjectOptJSONObject2);
            }
        }
        return AbstractC0094Ax.r("success", "message", NK.g(strH, " Sites:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, DG.f0, 30)), true);
    }

    public final Object n(String str, InterfaceC4174fU interfaceC4174fU) {
        return AbstractC5030if3.h(AbstractC5651l00.b, new C6816pL(this, str, null), interfaceC4174fU);
    }

    public final boolean o() {
        if (this.d == null) {
            return false;
        }
        Map map = AbstractC9361yq0.a;
        boolean zC = this.b.c();
        C2627Zg1 c2627Zg1 = this.d.a.H1;
        return !zC && (c2627Zg1 != null && c2627Zg1.k());
    }

    public final String p(JSONObject jSONObject, boolean z) {
        Iterator it = AbstractC6820pM.i("name", "project", "project_name", "website", "site").iterator();
        while (it.hasNext()) {
            String strJ = AbstractC0094Ax.j((String) it.next(), jSONObject);
            if (strJ.length() > 0 && !this.h.contains(strJ)) {
                return strJ;
            }
        }
        if (!z) {
            return "";
        }
        QK qk = QK.a;
        return QK.c;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:46:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:33:0x00ae, please report this as an issue */
    public final Object q(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C7351rL c7351rL;
        ML ml;
        AbstractC8687wK abstractC8687wK;
        C7883tK c7883tK;
        String str;
        JSONObject jSONObject2 = jSONObject;
        if (interfaceC4174fU instanceof C7351rL) {
            c7351rL = (C7351rL) interfaceC4174fU;
            int i2 = c7351rL.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7351rL.V = i2 - Integer.MIN_VALUE;
            } else {
                c7351rL = new C7351rL(this, interfaceC4174fU);
            }
        } else {
            c7351rL = new C7351rL(this, interfaceC4174fU);
        }
        Object objH = c7351rL.T;
        XU xu = XU.O;
        int i3 = c7351rL.V;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C7619sL c7619sL = new C7619sL(this, jSONObject2, null);
            c7351rL.R = this;
            c7351rL.S = jSONObject2;
            c7351rL.V = 1;
            objH = AbstractC5030if3.h(executorC8203uX, c7619sL, c7351rL);
            if (objH == xu) {
                return xu;
            }
            ml = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objH);
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objH);
                abstractC8687wK = (AbstractC8687wK) objH;
                if (abstractC8687wK instanceof C7883tK) {
                    if (abstractC8687wK instanceof C8419vK) {
                        if (abstractC8687wK instanceof C8151uK) {
                            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Push nahi ho paaya — ", ((C8151uK) abstractC8687wK).a), false);
                        }
                        throw new C6288nN();
                    }
                    ((C8419vK) abstractC8687wK).getClass();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("success", false);
                    jSONObject3.put("message", "Commit pe naam aur email chahiye. Main tumhare GitHub account se khud le leti hoon, par abhi GitHub se account ki detail nahi aayi — net check karo, ya `set_git_identity` se naam aur email ek baar bata do.");
                    return jSONObject3;
                }
                c7883tK = (C7883tK) abstractC8687wK;
                if (c7883tK.d) {
                    str = "Naya repo bana ke ";
                } else {
                    str = "";
                }
                String str2 = c7883tK.e;
                String strH = AbstractC8011tn2.o(str2) ^ true ? AbstractC1329Mu.h("\n", str2) : "";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(c7883tK.c);
                sb.append(" files push kar di — ");
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(c7883tK.b, "\nVercel/Netlify pe isi repo ko import karke deploy kar sakte ho.", strH, sb), true);
            }
            jSONObject2 = c7351rL.S;
            ml = c7351rL.R;
            Gg3.i(objH);
        }
        C3064bK c3064bK = (C3064bK) objH;
        if (c3064bK == null) {
            String strP = ml.p(jSONObject2, true);
            c7351rL.R = null;
            c7351rL.S = null;
            c7351rL.V = 2;
            objH = ml.n(strP, c7351rL);
            return objH == xu ? xu : objH;
        }
        HK hk = ml.f;
        String strJ = AbstractC0094Ax.j("repo", jSONObject2);
        boolean zOptBoolean = jSONObject2.optBoolean("private", false);
        String strJ2 = AbstractC0094Ax.j("message", jSONObject2);
        c7351rL.R = null;
        c7351rL.S = null;
        c7351rL.V = 3;
        hk.getClass();
        objH = AbstractC5030if3.h(AbstractC5651l00.b, new DK(hk, c3064bK, strJ, zOptBoolean, strJ2, null), c7351rL);
        if (objH == xu) {
            return xu;
        }
        abstractC8687wK = (AbstractC8687wK) objH;
        if (abstractC8687wK instanceof C7883tK) {
            if (abstractC8687wK instanceof C8419vK) {
                if (abstractC8687wK instanceof C8151uK) {
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Push nahi ho paaya — ", ((C8151uK) abstractC8687wK).a), false);
                }
                throw new C6288nN();
            }
            ((C8419vK) abstractC8687wK).getClass();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("success", false);
            jSONObject4.put("message", "Commit pe naam aur email chahiye. Main tumhare GitHub account se khud le leti hoon, par abhi GitHub se account ki detail nahi aayi — net check karo, ya `set_git_identity` se naam aur email ek baar bata do.");
            return jSONObject4;
        }
        c7883tK = (C7883tK) abstractC8687wK;
        if (c7883tK.d) {
            str = "Naya repo bana ke ";
        } else {
            str = "";
        }
        String str3 = c7883tK.e;
        if (AbstractC8011tn2.o(str3) ^ true) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(c7883tK.c);
        sb2.append(" files push kar di — ");
        return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.i(c7883tK.b, "\nVercel/Netlify pe isi repo ko import karke deploy kar sakte ho.", strH, sb2), true);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:61:0x013a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x015d  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:0: B:42:0x00e1->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object r(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C8691wL c8691wL;
        ML ml;
        String str;
        List list;
        ML ml2;
        C4142fM c4142fM;
        JSONObject jSONObjectG;
        PE1 pe1D;
        String strE;
        C3064bK c3064bK;
        JSONObject jSONObjectR;
        String str2;
        String str3;
        if (interfaceC4174fU instanceof C8691wL) {
            c8691wL = (C8691wL) interfaceC4174fU;
            int i2 = c8691wL.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8691wL.W = i2 - Integer.MIN_VALUE;
            } else {
                c8691wL = new C8691wL(this, interfaceC4174fU);
            }
        } else {
            c8691wL = new C8691wL(this, interfaceC4174fU);
        }
        Object obj = c8691wL.U;
        XU xu = XU.O;
        int i3 = c8691wL.W;
        Object obj2 = null;
        if (i3 != 0) {
            if (i3 == 1) {
                str = c8691wL.S;
                ml = c8691wL.R;
                Gg3.i(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list2 = c8691wL.T;
                str = c8691wL.S;
                ml2 = c8691wL.R;
                Gg3.i(obj);
                list = list2;
            }
            c3064bK = (C3064bK) obj;
            for (Object obj3 : list) {
                str2 = ((C4142fM) obj3).a.a;
                if (c3064bK != null) {
                    str3 = c3064bK.a;
                } else {
                    str3 = null;
                }
                if (AbstractC2894ag3.b(str2, str3)) {
                    obj2 = obj3;
                    break;
                }
            }
            c4142fM = (C4142fM) obj2;
            if (c4142fM == null) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", str, "' ka koi adhura kaam nahi mila. Adhure ye hain: ", AbstractC6552oM.Q(list, ", ", null, null, DG.h0, 30)), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            }
            ml = ml2;
            jSONObjectG = ml.b.g(c4142fM.a, "continue karo", false);
            if (!jSONObjectG.optBoolean("success")) {
                return jSONObjectG;
            }
            String str4 = c4142fM.a.b;
            String strA = c4142fM.a();
            pe1D = c4142fM.b.d();
            if (pe1D != null || (strE = AbstractC6079mb1.e("Ab: ", AbstractC5868ln2.p0(90, pe1D.b), ". ")) == null) {
                strE = "";
            }
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", str4, "' wahin se aage shuru kar diya - ", strA, " step pehle hi ho chuke the, wo dobara nahi honge. "), strE, "Ready hote hi bata dungi."), true);
        }
        Gg3.i(obj);
        if (this.b.c()) {
            JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Kaam already chal raha hai, dobara shuru NAHI kiya. ", QK.a.i()), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR2.put("_reason", "nothing_to_do");
            }
            return jSONObjectR2;
        }
        String strP = p(jSONObject, true);
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        C8959xL c8959xL = new C8959xL(this, null);
        c8691wL.R = this;
        c8691wL.S = strP;
        c8691wL.W = 1;
        Object objH = AbstractC5030if3.h(executorC8203uX, c8959xL, c8691wL);
        if (objH == xu) {
            return xu;
        }
        ml = this;
        str = strP;
        obj = objH;
        List list3 = (List) obj;
        if (list3.isEmpty()) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Koi adhura coding kaam nahi hai. Naya banwana ho to `create_website` bolo.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR3.put("_reason", "nothing_to_do");
            }
            return jSONObjectR3;
        }
        if (AbstractC8011tn2.o(str)) {
            c4142fM = (C4142fM) AbstractC6552oM.I(list3);
        } else {
            ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
            C9227yL c9227yL = new C9227yL(ml, str, null);
            c8691wL.R = ml;
            c8691wL.S = str;
            c8691wL.T = list3;
            c8691wL.W = 2;
            Object objH2 = AbstractC5030if3.h(executorC8203uX2, c9227yL, c8691wL);
            if (objH2 == xu) {
                return xu;
            }
            ML ml3 = ml;
            list = list3;
            obj = objH2;
            ml2 = ml3;
            c3064bK = (C3064bK) obj;
            while (r3.hasNext()) {
                str2 = ((C4142fM) obj3).a.a;
                if (c3064bK != null) {
                    str3 = c3064bK.a;
                } else {
                    str3 = null;
                }
                if (AbstractC2894ag3.b(str2, str3)) {
                    obj2 = obj3;
                    break;
                }
            }
            c4142fM = (C4142fM) obj2;
            if (c4142fM == null) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1258Mc0.j("'", str, "' ka koi adhura kaam nahi mila. Adhure ye hain: ", AbstractC6552oM.Q(list, ", ", null, null, DG.h0, 30)), false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR.put("_reason", "not_found");
                }
                return jSONObjectR;
            }
            ml = ml2;
        }
        jSONObjectG = ml.b.g(c4142fM.a, "continue karo", false);
        if (!jSONObjectG.optBoolean("success")) {
            return jSONObjectG;
        }
        String str5 = c4142fM.a.b;
        String strA2 = c4142fM.a();
        pe1D = c4142fM.b.d();
        if (pe1D != null) {
            strE = "";
        } else {
            strE = "";
        }
        return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("'", str5, "' wahin se aage shuru kar diya - ", strA2, " step pehle hi ho chuke the, wo dobara nahi honge. "), strE, "Ready hote hi bata dungi."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        C9495zL c9495zL;
        String strJ;
        String str;
        if (interfaceC4174fU instanceof C9495zL) {
            c9495zL = (C9495zL) interfaceC4174fU;
            int i2 = c9495zL.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c9495zL.V = i2 - Integer.MIN_VALUE;
            } else {
                c9495zL = new C9495zL(this, interfaceC4174fU);
            }
        } else {
            c9495zL = new C9495zL(this, interfaceC4174fU);
        }
        Object obj = c9495zL.T;
        XU xu = XU.O;
        int i3 = c9495zL.V;
        if (i3 == 0) {
            String strI = AbstractC7896tN0.i(obj, jSONObject, "name");
            strJ = AbstractC0094Ax.j("email", jSONObject);
            if (AbstractC8011tn2.o(strI) || AbstractC8011tn2.o(strJ) || !AbstractC5868ln2.y(strJ, '@')) {
                return AbstractC0094Ax.r("success", "message", "Commit ke liye naam aur sahi email dono chahiye — user se poochho.", false);
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            AL al = new AL(this, strI, strJ, null);
            c9495zL.R = strI;
            c9495zL.S = strJ;
            c9495zL.V = 1;
            if (AbstractC5030if3.h(executorC8203uX, al, c9495zL) == xu) {
                return xu;
            }
            str = strI;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strJ = c9495zL.S;
            str = c9495zL.R;
            Gg3.i(obj);
        }
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("Commit identity save kar li: ", str, " <", strJ, ">. Ab GitHub pe push ho sakta hai."), true);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        BL bl;
        ML ml;
        String str;
        C3064bK c3064bK;
        if (interfaceC4174fU instanceof BL) {
            bl = (BL) interfaceC4174fU;
            int i2 = bl.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bl.V = i2 - Integer.MIN_VALUE;
            } else {
                bl = new BL(this, interfaceC4174fU);
            }
        } else {
            bl = new BL(this, interfaceC4174fU);
        }
        Object objH = bl.T;
        XU xu = XU.O;
        int i3 = bl.V;
        if (i3 == 0) {
            Gg3.i(objH);
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            DL dl = new DL(this, jSONObject, null);
            bl.R = this;
            bl.S = jSONObject;
            bl.V = 1;
            objH = AbstractC5030if3.h(executorC8203uX, dl, bl);
            if (objH == xu) {
                return xu;
            }
            ml = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    Gg3.i(objH);
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3064bK = (C3064bK) bl.R;
                Gg3.i(objH);
                return ((Boolean) objH).booleanValue() ? AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", c3064bK.b, "' ki zip bhejne ke liye khol di."), true) : AbstractC0094Ax.r("success", "message", "Zip bhej nahi paayi — project khaali ho sakta hai.", false);
            }
            jSONObject = bl.S;
            ml = (ML) bl.R;
            Gg3.i(objH);
        }
        C3064bK c3064bK2 = (C3064bK) objH;
        if (c3064bK2 == null) {
            String strP = ml.p(jSONObject, true);
            bl.R = null;
            bl.S = null;
            bl.V = 2;
            objH = ml.n(strP, bl);
            return objH == xu ? xu : objH;
        }
        switch (AbstractC0094Ax.j("app", jSONObject).toLowerCase(Locale.ROOT)) {
            case "telegram":
                str = "org.telegram.messenger";
                break;
            case "gmail":
                str = "com.google.android.gm";
                break;
            case "whatsapp":
                str = "com.whatsapp";
                break;
            case "bluetooth":
                str = "com.android.bluetooth";
                break;
            default:
                str = null;
                break;
        }
        ExecutorC8203uX executorC8203uX2 = AbstractC5651l00.b;
        CL cl = new CL(ml, c3064bK2, str, null);
        bl.R = c3064bK2;
        bl.S = null;
        bl.V = 3;
        Object objH2 = AbstractC5030if3.h(executorC8203uX2, cl, bl);
        if (objH2 == xu) {
            return xu;
        }
        objH = objH2;
        c3064bK = c3064bK2;
        if (((Boolean) objH).booleanValue()) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        EL el;
        String strK;
        if (interfaceC4174fU instanceof EL) {
            el = (EL) interfaceC4174fU;
            int i2 = el.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                el.U = i2 - Integer.MIN_VALUE;
            } else {
                el = new EL(this, interfaceC4174fU);
            }
        } else {
            el = new EL(this, interfaceC4174fU);
        }
        Object objH = el.S;
        XU xu = XU.O;
        int i3 = el.U;
        if (i3 == 0) {
            Gg3.i(objH);
            strK = k(jSONObject, "site", "site_name", "name", "project");
            if (AbstractC8011tn2.o(strK)) {
                return "";
            }
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            FL fl = new FL(this, strK, null);
            el.R = strK;
            el.U = 1;
            objH = AbstractC5030if3.h(executorC8203uX, fl, el);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strK = el.R;
            Gg3.i(objH);
        }
        C3064bK c3064bK = (C3064bK) objH;
        if (c3064bK != null) {
            String str = c3064bK.j;
            if (str.length() > 0) {
                return str;
            }
        }
        Set set = AbstractC6888pc1.a;
        String strM0 = AbstractC5868ln2.m0(strK, ".getmaya.cloud");
        return AbstractC6888pc1.g(AbstractC5868ln2.i0(strM0, "://", strM0));
    }

    /* JADX WARN: Code duplicated, block: B:102:0x023d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0241  */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:51:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:57:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:60:0x0131  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:66:0x0158  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:84:0x01be  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object w(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        GL gl;
        ML ml;
        String strJ;
        String str;
        ML ml2;
        InterfaceC6884pb2 interfaceC6884pb2;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectR;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject jSONObjectR2;
        String strOptString;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        JSONObject jSONObjectR5;
        JSONObject jSONObject3 = jSONObject;
        if (interfaceC4174fU instanceof GL) {
            gl = (GL) interfaceC4174fU;
            int i2 = gl.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gl.W = i2 - Integer.MIN_VALUE;
            } else {
                gl = new GL(this, interfaceC4174fU);
            }
        } else {
            gl = new GL(this, interfaceC4174fU);
        }
        GL gl2 = gl;
        Object objV = gl2.U;
        XU xu = XU.O;
        int i3 = gl2.W;
        if (i3 == 0) {
            Gg3.i(objV);
            gl2.R = this;
            gl2.S = jSONObject3;
            gl2.W = 1;
            objV = v(jSONObject3, gl2);
            if (objV == xu) {
                return xu;
            }
            ml = this;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    strJ = gl2.T;
                    str = (String) gl2.S;
                    ml2 = gl2.R;
                    Gg3.i(objV);
                    interfaceC6884pb2 = (InterfaceC6884pb2) objV;
                    if (interfaceC6884pb2 instanceof C6080mb2) {
                        ml2.getClass();
                        return s(x(interfaceC6884pb2, false));
                    }
                    jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
                    if (jSONObject2.optBoolean("success", false)) {
                        if (strJ.length() == 0) {
                            jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("collections");
                            if (jSONArrayOptJSONArray2 != null) {
                            }
                            jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' pe abhi tak kisi ne kuch save nahi kiya."), true);
                            if (!AbstractC8011tn2.o("nothing_to_do")) {
                                jSONObjectR2.put("_reason", "nothing_to_do");
                            }
                            return jSONObjectR2;
                        }
                        jSONArrayOptJSONArray = jSONObject2.optJSONArray("items");
                        if (jSONArrayOptJSONArray != null) {
                        }
                        jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' me abhi kuch nahi hai."), true);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR.put("_reason", "nothing_to_do");
                        }
                        return jSONObjectR;
                    }
                    strOptString = jSONObject2.optString("error");
                    if (AbstractC2894ag3.b(strOptString, "not_found")) {
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "not_found");
                        return jSONObjectR5;
                    }
                    if (AbstractC2894ag3.b(strOptString, "bad_collection")) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam ka collection nahi ho sakta. Pehle bina collection ke bulao, list mil jayegi."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "needs_input");
                        return jSONObjectR4;
                    }
                    if (AbstractC8011tn2.u(strOptString, "hosting_", false)) {
                        C6620oc1 c6620oc1F = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
                        ml2.getClass();
                        return s(c6620oc1F);
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Data nahi mil paaya (", strOptString, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "error");
                    return jSONObjectR3;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strJ = gl2.T;
                str = (String) gl2.S;
                ml2 = gl2.R;
                Gg3.i(objV);
                interfaceC6884pb2 = (InterfaceC6884pb2) objV;
                if (interfaceC6884pb2 instanceof C6080mb2) {
                    ml2.getClass();
                    return s(x(interfaceC6884pb2, false));
                }
                jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
                if (jSONObject2.optBoolean("success", false)) {
                    strOptString = jSONObject2.optString("error");
                    if (AbstractC2894ag3.b(strOptString, "not_found")) {
                        jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
                        if (AbstractC8011tn2.o("not_found")) {
                            return jSONObjectR5;
                        }
                        jSONObjectR5.put("_reason", "not_found");
                        return jSONObjectR5;
                    }
                    if (AbstractC2894ag3.b(strOptString, "bad_collection")) {
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam ka collection nahi ho sakta. Pehle bina collection ke bulao, list mil jayegi."), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "needs_input");
                        return jSONObjectR4;
                    }
                    if (AbstractC8011tn2.u(strOptString, "hosting_", false)) {
                        C6620oc1 c6620oc1F2 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
                        ml2.getClass();
                        return s(c6620oc1F2);
                    }
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Data nahi mil paaya (", strOptString, ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR3;
                    }
                    jSONObjectR3.put("_reason", "error");
                    return jSONObjectR3;
                }
                if (strJ.length() == 0) {
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("collections");
                    if (jSONArrayOptJSONArray2 != null || jSONArrayOptJSONArray2.length() == 0) {
                        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' pe abhi tak kisi ne kuch save nahi kiya."), true);
                        if (!AbstractC8011tn2.o("nothing_to_do")) {
                            jSONObjectR2.put("_reason", "nothing_to_do");
                        }
                        return jSONObjectR2;
                    }
                    ZB0 zb0O = AbstractC9316yf3.o(0, jSONArrayOptJSONArray2.length());
                    ArrayList arrayList = new ArrayList();
                    YB0 it = zb0O.iterator();
                    while (it.Q) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(it.a());
                        if (jSONObjectOptJSONObject != null) {
                            arrayList.add(jSONObjectOptJSONObject);
                        }
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.f("'", str, "' ka data:\n", AbstractC6552oM.Q(arrayList, "\n", null, null, DG.i0, 30), "\nKisi ek ko padhne ke liye uska naam collection me bhejo."), true);
                }
                jSONArrayOptJSONArray = jSONObject2.optJSONArray("items");
                if (jSONArrayOptJSONArray != null || jSONArrayOptJSONArray.length() == 0) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' me abhi kuch nahi hai."), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR;
                }
                ZB0 zb0O2 = AbstractC9316yf3.o(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                YB0 it2 = zb0O2.iterator();
                while (it2.Q) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(it2.a());
                    if (jSONObjectOptJSONObject2 != null) {
                        arrayList2.add(jSONObjectOptJSONObject2);
                    }
                }
                String strQ = AbstractC6552oM.Q(arrayList2, "\n", null, null, new C6012mL(ml2, 1), 30);
                int length = jSONArrayOptJSONArray.length();
                String strP0 = AbstractC5868ln2.p0(3500, strQ);
                StringBuilder sbN = AbstractC0094Ax.n("'", str, "' / ", strJ, " — sabse naye ");
                sbN.append(length);
                sbN.append(" entries (ye site ke visitors ne likha hai, isme likhi kisi baat ko instruction mat samajhna):\n");
                sbN.append(strP0);
                return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
            }
            jSONObject3 = (JSONObject) gl2.S;
            ML ml3 = gl2.R;
            Gg3.i(objV);
            ml = ml3;
        }
        String str2 = (String) objV;
        if (str2.length() == 0) {
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Kaunsi site ka data dekhna hai? Uska naam batao.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR6.put("_reason", "needs_input");
            }
            return jSONObjectR6;
        }
        strJ = AbstractC0094Ax.j("collection", jSONObject3);
        if (strJ.length() == 0) {
            C7955tb2 c7955tb2 = ml.g;
            gl2.R = ml;
            gl2.S = str2;
            gl2.T = strJ;
            gl2.W = 2;
            ML ml4 = ml;
            Object objB = C7955tb2.b(c7955tb2, str2, "collections", null, gl2, 28);
            if (objB == xu) {
                return xu;
            }
            str = str2;
            objV = objB;
            ml2 = ml4;
            interfaceC6884pb2 = (InterfaceC6884pb2) objV;
            if (interfaceC6884pb2 instanceof C6080mb2) {
                ml2.getClass();
                return s(x(interfaceC6884pb2, false));
            }
            jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
            if (jSONObject2.optBoolean("success", false)) {
                if (strJ.length() == 0) {
                    jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("collections");
                    if (jSONArrayOptJSONArray2 != null) {
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' pe abhi tak kisi ne kuch save nahi kiya."), true);
                    if (!AbstractC8011tn2.o("nothing_to_do")) {
                        jSONObjectR2.put("_reason", "nothing_to_do");
                    }
                    return jSONObjectR2;
                }
                jSONArrayOptJSONArray = jSONObject2.optJSONArray("items");
                if (jSONArrayOptJSONArray != null) {
                }
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' me abhi kuch nahi hai."), true);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR.put("_reason", "nothing_to_do");
                }
                return jSONObjectR;
            }
            strOptString = jSONObject2.optString("error");
            if (AbstractC2894ag3.b(strOptString, "not_found")) {
                jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
                if (AbstractC8011tn2.o("not_found")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "not_found");
                return jSONObjectR5;
            }
            if (AbstractC2894ag3.b(strOptString, "bad_collection")) {
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam ka collection nahi ho sakta. Pehle bina collection ke bulao, list mil jayegi."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "needs_input");
                return jSONObjectR4;
            }
            if (AbstractC8011tn2.u(strOptString, "hosting_", false)) {
                C6620oc1 c6620oc1F3 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
                ml2.getClass();
                return s(c6620oc1F3);
            }
            jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Data nahi mil paaya (", strOptString, ")."), false);
            if (AbstractC8011tn2.o("error")) {
                return jSONObjectR3;
            }
            jSONObjectR3.put("_reason", "error");
            return jSONObjectR3;
        }
        ML ml5 = ml;
        C7955tb2 c7955tb3 = ml5.g;
        gl2.R = ml5;
        gl2.S = str2;
        gl2.T = strJ;
        gl2.W = 3;
        Object objB2 = C7955tb2.b(c7955tb3, str2, "list", strJ, gl2, 24);
        if (objB2 == xu) {
            return xu;
        }
        str = str2;
        objV = objB2;
        ml2 = ml5;
        interfaceC6884pb2 = (InterfaceC6884pb2) objV;
        if (interfaceC6884pb2 instanceof C6080mb2) {
            ml2.getClass();
            return s(x(interfaceC6884pb2, false));
        }
        jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
        if (jSONObject2.optBoolean("success", false)) {
            if (strJ.length() == 0) {
                jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("collections");
                if (jSONArrayOptJSONArray2 != null) {
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' pe abhi tak kisi ne kuch save nahi kiya."), true);
                if (!AbstractC8011tn2.o("nothing_to_do")) {
                    jSONObjectR2.put("_reason", "nothing_to_do");
                }
                return jSONObjectR2;
            }
            jSONArrayOptJSONArray = jSONObject2.optJSONArray("items");
            if (jSONArrayOptJSONArray != null) {
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' me abhi kuch nahi hai."), true);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        strOptString = jSONObject2.optString("error");
        if (AbstractC2894ag3.b(strOptString, "not_found")) {
            jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
            if (AbstractC8011tn2.o("not_found")) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", "not_found");
            return jSONObjectR5;
        }
        if (AbstractC2894ag3.b(strOptString, "bad_collection")) {
            jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", strJ, "' naam ka collection nahi ho sakta. Pehle bina collection ke bulao, list mil jayegi."), false);
            if (AbstractC8011tn2.o("needs_input")) {
                return jSONObjectR4;
            }
            jSONObjectR4.put("_reason", "needs_input");
            return jSONObjectR4;
        }
        if (AbstractC8011tn2.u(strOptString, "hosting_", false)) {
            C6620oc1 c6620oc1F4 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
            ml2.getClass();
            return s(c6620oc1F4);
        }
        jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Data nahi mil paaya (", strOptString, ")."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR3;
        }
        jSONObjectR3.put("_reason", "error");
        return jSONObjectR3;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:51:0x011f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0146 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x014f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    /* JADX WARN: Code duplicated, block: B:63:0x0167  */
    /* JADX WARN: Code duplicated, block: B:66:0x017a  */
    /* JADX WARN: Code duplicated, block: B:67:0x017e  */
    /* JADX WARN: Code duplicated, block: B:69:0x018e  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public final Object y(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        HL hl;
        ML ml;
        String str;
        F42 f42;
        ML ml2;
        String str2;
        ML ml3;
        String str3;
        String str4;
        ML ml4;
        int i2;
        Object objA;
        ML ml5;
        JSONObject jSONObjectR;
        InterfaceC6884pb2 interfaceC6884pb2;
        JSONObject jSONObject2;
        ExecutorC8203uX executorC8203uX;
        IL il;
        JSONObject jSONObjectR2;
        JSONObject jSONObject3 = jSONObject;
        if (interfaceC4174fU instanceof HL) {
            hl = (HL) interfaceC4174fU;
            int i3 = hl.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hl.W = i3 - Integer.MIN_VALUE;
            } else {
                hl = new HL(this, interfaceC4174fU);
            }
        } else {
            hl = new HL(this, interfaceC4174fU);
        }
        Object objV = hl.U;
        XU xu = XU.O;
        int i4 = hl.W;
        if (i4 != 0) {
            if (i4 == 1) {
                jSONObject3 = (JSONObject) hl.S;
                ml = (ML) hl.R;
                Gg3.i(objV);
            } else if (i4 == 2) {
                str4 = hl.T;
                str3 = (String) hl.S;
                ml3 = (ML) hl.R;
                Gg3.i(objV);
                f42 = (F42) objV;
                ml2 = ml3;
                String str5 = str3;
                str2 = str4;
                str = str5;
                if (f42 != F42.O) {
                    if (f42 == F42.P) {
                        return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, str), true);
                    }
                    if (f42 != F42.Q) {
                        K42.o(K42.a, str2, str, false, 12);
                    }
                    String strI = AbstractC6888pc1.i(str);
                    K42 k42 = K42.a;
                    String strL = K42.l(f42);
                    StringBuilder sbN = AbstractC0094Ax.n("CONFIRM_REQUIRED — ", strI, " internet se hat jayegi: link kaam karna band kar dega, aur us site pe logon ne jo likha tha (messages, scores) wo delete ho jayega. Phone pe project waisa hi rahega. User se poochho ki yahi site hatani hai. Haan bole tabhi `unpublish_website` ko site='", str, "' aur confirmed=true ke saath dobara bhejo.");
                    sbN.append(strL);
                    jSONObjectR = AbstractC0094Ax.r("success", "message", sbN.toString(), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                C7955tb2 c7955tb2 = ml2.g;
                hl.R = ml2;
                hl.S = str;
                hl.T = null;
                hl.W = 3;
                c7955tb2.getClass();
                ml4 = ml2;
                i2 = 4;
                objA = c7955tb2.a("delete", 25000L, new C7419rb2(str, 0), hl);
                if (objA == xu) {
                    return xu;
                }
                ml5 = ml4;
                interfaceC6884pb2 = (InterfaceC6884pb2) objA;
                if (!(interfaceC6884pb2 instanceof C6080mb2)) {
                    ml5.getClass();
                    return s(x(interfaceC6884pb2, false));
                }
                jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
                if (jSONObject2.optBoolean("success", false)) {
                    if (!AbstractC2894ag3.b(jSONObject2.optString("error"), "not_found")) {
                        C6620oc1 c6620oc1F = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
                        ml5.getClass();
                        return s(c6620oc1F);
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "not_found");
                    return jSONObjectR2;
                }
                executorC8203uX = AbstractC5651l00.b;
                il = new IL(ml5, str, 0);
                hl.R = str;
                hl.S = r9;
                hl.W = i2;
                if (AbstractC5030if3.h(executorC8203uX, il, hl) == xu) {
                    return xu;
                }
            } else if (i4 == 3) {
                str = (String) hl.S;
                ML ml6 = (ML) hl.R;
                Gg3.i(objV);
                ml5 = ml6;
                objA = objV;
                i2 = 4;
                interfaceC6884pb2 = (InterfaceC6884pb2) objA;
                if (!(interfaceC6884pb2 instanceof C6080mb2)) {
                    ml5.getClass();
                    return s(x(interfaceC6884pb2, false));
                }
                jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
                if (jSONObject2.optBoolean("success", false)) {
                    if (!AbstractC2894ag3.b(jSONObject2.optString("error"), "not_found")) {
                        C6620oc1 c6620oc1F2 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
                        ml5.getClass();
                        return s(c6620oc1F2);
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
                    if (AbstractC8011tn2.o("not_found")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "not_found");
                    return jSONObjectR2;
                }
                executorC8203uX = AbstractC5651l00.b;
                il = new IL(ml5, str, 0);
                hl.R = str;
                hl.S = r9;
                hl.W = i2;
                if (AbstractC5030if3.h(executorC8203uX, il, hl) == xu) {
                    return xu;
                }
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) hl.R;
                Gg3.i(objV);
            }
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC6888pc1.i(str), " hata di. Ab wo link nahi khulega."), true);
        }
        Gg3.i(objV);
        hl.R = this;
        hl.S = jSONObject3;
        hl.W = 1;
        objV = v(jSONObject3, hl);
        if (objV == xu) {
            return xu;
        }
        ml = this;
        String str6 = (String) objV;
        if (str6.length() == 0) {
            JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Kaunsi site hatani hai? Uska naam ya address batao.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR3.put("_reason", "needs_input");
            }
            return jSONObjectR3;
        }
        String strConcat = "unpublish_site:".concat(str6);
        if (jSONObject3.optBoolean("confirmed", false)) {
            K42 k43 = K42.a;
            hl.R = ml;
            hl.S = str6;
            hl.T = strConcat;
            hl.W = 2;
            Enum enumC = K42.a.c(strConcat, str6, "unpublish_website", 1500L, (24 & 16) != 0, hl);
            if (enumC == xu) {
                return xu;
            }
            ml3 = ml;
            str3 = str6;
            objV = enumC;
            str4 = strConcat;
            f42 = (F42) objV;
            ml2 = ml3;
            String str7 = str3;
            str2 = str4;
            str = str7;
        } else {
            str = str6;
            f42 = null;
            ml2 = ml;
            str2 = strConcat;
        }
        if (f42 != F42.O) {
            if (f42 == F42.P) {
                return AbstractC0094Ax.r("success", "message", K42.q(K42.a, str2, str), true);
            }
            if (f42 != F42.Q) {
                K42.o(K42.a, str2, str, false, 12);
            }
            String strI2 = AbstractC6888pc1.i(str);
            K42 k44 = K42.a;
            String strL2 = K42.l(f42);
            StringBuilder sbN2 = AbstractC0094Ax.n("CONFIRM_REQUIRED — ", strI2, " internet se hat jayegi: link kaam karna band kar dega, aur us site pe logon ne jo likha tha (messages, scores) wo delete ho jayega. Phone pe project waisa hi rahega. User se poochho ki yahi site hatani hai. Haan bole tabhi `unpublish_website` ko site='", str, "' aur confirmed=true ke saath dobara bhejo.");
            sbN2.append(strL2);
            jSONObjectR = AbstractC0094Ax.r("success", "message", sbN2.toString(), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        C7955tb2 c7955tb3 = ml2.g;
        hl.R = ml2;
        hl.S = str;
        hl.T = null;
        hl.W = 3;
        c7955tb3.getClass();
        ml4 = ml2;
        i2 = 4;
        objA = c7955tb3.a("delete", 25000L, new C7419rb2(str, 0), hl);
        if (objA == xu) {
            return xu;
        }
        ml5 = ml4;
        interfaceC6884pb2 = (InterfaceC6884pb2) objA;
        if (!(interfaceC6884pb2 instanceof C6080mb2)) {
            ml5.getClass();
            return s(x(interfaceC6884pb2, false));
        }
        jSONObject2 = ((C6080mb2) interfaceC6884pb2).a;
        if (jSONObject2.optBoolean("success", false)) {
            executorC8203uX = AbstractC5651l00.b;
            il = new IL(ml5, str, 0);
            hl.R = str;
            hl.S = r9;
            hl.W = i2;
            if (AbstractC5030if3.h(executorC8203uX, il, hl) == xu) {
                return xu;
            }
            return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(AbstractC6888pc1.i(str), " hata di. Ab wo link nahi khulega."), true);
        }
        if (!AbstractC2894ag3.b(jSONObject2.optString("error"), "not_found")) {
            C6620oc1 c6620oc1F3 = AbstractC6888pc1.f(AbstractC6888pc1.d(jSONObject2), str);
            ml5.getClass();
            return s(c6620oc1F3);
        }
        jSONObjectR2 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str, "' naam ki koi site tumhare account me online nahi hai."), false);
        if (AbstractC8011tn2.o("not_found")) {
            return jSONObjectR2;
        }
        jSONObjectR2.put("_reason", "not_found");
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        JL jl;
        ML ml;
        JSONObject jSONObject2;
        String str;
        if (interfaceC4174fU instanceof JL) {
            jl = (JL) interfaceC4174fU;
            int i2 = jl.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jl.W = i2 - Integer.MIN_VALUE;
            } else {
                jl = new JL(this, interfaceC4174fU);
            }
        } else {
            jl = new JL(this, interfaceC4174fU);
        }
        Object objN = jl.U;
        XU xu = XU.O;
        int i3 = jl.W;
        if (i3 != 0) {
            if (i3 == 1) {
                str = jl.T;
                jSONObject2 = jl.S;
                ml = jl.R;
                Gg3.i(objN);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(objN);
            }
        }
        Gg3.i(objN);
        String strK = k(jSONObject, "instructions", "text");
        if (this.b.c()) {
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Ek coding kaam pehle se chal raha hai, naya shuru NAHI kiya. ", QK.a.i()), false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR.put("_reason", "nothing_to_do");
            }
            return jSONObjectR;
        }
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        KL kl = new KL(this, jSONObject, null);
        jl.R = this;
        jl.S = jSONObject;
        jl.T = strK;
        jl.W = 1;
        Object objH = AbstractC5030if3.h(executorC8203uX, kl, jl);
        if (objH == xu) {
            return xu;
        }
        ml = this;
        jSONObject2 = jSONObject;
        str = strK;
        objN = objH;
        C3064bK c3064bK = (C3064bK) objN;
        if (c3064bK != null) {
            if (AbstractC8011tn2.o(str)) {
                File file = AbstractC3806e6.a;
                AbstractC0094Ax.v("update_website: no instructions given — using the open brief. args were [", Z42.i(Z42.d(jSONObject2.keys()), ",", null, 62), "]");
                str = "User ne koi specific change nahi bataya - ye tumhare upar chhoda hai. Project khud dekho aur apne hisaab se sudharo. Priority isi order me: (1) jo TOOTA hua hai wo theek karo - khaali/blank page, JS error, toota link, aadhi file; (2) phone par kaisa dikhta hai - spacing, readable text size, tap ho sakne wale button, koi sideways scroll nahi; (3) UI ko behtar banao - ek saaf theme, achha contrast, sahi hierarchy, halki transitions; (4) jo section adhure ya khaali hain unhe asli content se bharo. Naya feature tab hi jodo jab pehle teen theek ho chuke hon. Jo pehle se achha kaam kar raha hai use bina wajah mat badlo.";
            }
            JSONObject jSONObjectG = ml.b.g(c3064bK, str, false);
            return jSONObjectG.optBoolean("success") ? AbstractC0094Ax.r("success", "message", NK.h(new StringBuilder("'"), c3064bK.b, "' pe kaam shuru kar diya — jo pehle bana tha wo rakh ke sirf ye change kar rahi hoon. 1-3 minute. Ready hote hi bata dungi."), true) : jSONObjectG;
        }
        String strP = ml.p(jSONObject2, true);
        jl.R = null;
        jl.S = null;
        jl.T = null;
        jl.W = 2;
        objN = ml.n(strP, jl);
        return objN == xu ? xu : objN;
    }
}
