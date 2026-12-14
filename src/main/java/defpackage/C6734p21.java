package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import com.getmaya.android.automation.MayaNotificationListener;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: p21, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6734p21 {
    public final /* synthetic */ MayaForegroundService a;

    public /* synthetic */ C6734p21(MayaForegroundService mayaForegroundService) {
        this.a = mayaForegroundService;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x008c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(Bitmap bitmap, InterfaceC4174fU interfaceC4174fU) {
        K31 k31;
        C6734p21 c6734p21;
        Bitmap bitmap2;
        Context context;
        C6734p21 c6734p22;
        List list;
        if (interfaceC4174fU instanceof K31) {
            k31 = (K31) interfaceC4174fU;
            int i = k31.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                k31.W = i - Integer.MIN_VALUE;
            } else {
                k31 = new K31(this, interfaceC4174fU);
            }
        } else {
            k31 = new K31(this, interfaceC4174fU);
        }
        Object objH = k31.U;
        XU xu = XU.O;
        int i2 = k31.W;
        if (i2 != 0) {
            if (i2 == 1) {
                context = k31.T;
                bitmap2 = k31.S;
                c6734p21 = k31.R;
                Gg3.i(objH);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6734p22 = k31.R;
                Gg3.i(objH);
            }
            list = (List) objH;
            if (list == null) {
                return null;
            }
            MayaForegroundService mayaForegroundService = c6734p22.a;
            GD0 gd0 = MayaForegroundService.T5;
            mayaForegroundService.J2(list);
            return K73.e(list);
        }
        Gg3.i(objH);
        Context applicationContext = this.a.getApplicationContext();
        ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
        L31 l31 = new L31(applicationContext, null);
        k31.R = this;
        k31.S = bitmap;
        k31.T = applicationContext;
        k31.W = 1;
        if (AbstractC5030if3.h(executorC8203uX, l31, k31) == xu) {
            return xu;
        }
        c6734p21 = this;
        bitmap2 = bitmap;
        context = applicationContext;
        C9561zb0 c9561zb0 = C9561zb0.a;
        if (C9561zb0.f() || !AbstractC6078mb0.g(context)) {
            return null;
        }
        AX ax = AbstractC5651l00.a;
        M31 m31 = new M31(context, bitmap2, null);
        k31.R = c6734p21;
        k31.S = null;
        k31.T = null;
        k31.W = 2;
        objH = AbstractC5030if3.h(ax, m31, k31);
        if (objH == xu) {
            return xu;
        }
        c6734p22 = c6734p21;
        list = (List) objH;
        if (list == null) {
            return null;
        }
        MayaForegroundService mayaForegroundService2 = c6734p22.a;
        GD0 gd1 = MayaForegroundService.T5;
        mayaForegroundService2.J2(list);
        return K73.e(list);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0051  */
    public void b() {
        boolean z;
        C3937eb1 c3937eb1;
        if (this.a.x1) {
            MayaForegroundService.F2("go_to_sleep refused — training '" + this.a.y1 + "' still running");
            String strI2 = MayaForegroundService.I2("serviceTrainingAsleep", new C5911ly1("name", this.a.y1));
            if (strI2 == null || (c3937eb1 = this.a.P) == null) {
                return;
            }
            C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            return;
        }
        C3937eb1 c3937eb2 = this.a.P;
        if (c3937eb2 != null) {
            z = c3937eb2.g0();
        }
        this.a.q4 = z ? 60000L : 15000L;
        this.a.p4 = System.currentTimeMillis();
        C3937eb1 c3937eb3 = this.a.P;
        int i = c3937eb3 != null ? c3937eb3.s0().a : 0;
        MayaForegroundService mayaForegroundService = this.a;
        AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C6223n71(z, mayaForegroundService, i, null), 3);
    }

    public boolean c(String str, byte[] bArr) {
        Object nu1;
        try {
            C3937eb1 c3937eb1 = this.a.P;
            if (c3937eb1 != null) {
                GM2 gm2 = c3937eb1.X;
                if (gm2 == null) {
                    gm2 = null;
                }
                nu1 = Boolean.valueOf(gm2.h(str, bArr));
            } else {
                nu1 = null;
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Boolean bool = (Boolean) (nu1 instanceof NU1 ? null : nu1);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public JSONObject d(EnumC5159j9 enumC5159j9, String str, boolean z, boolean z2) throws JSONException {
        String strConcat;
        C5183jE2 c5183jE2 = this.a.L1;
        if (c5183jE2 == null) {
            return AbstractC0094Ax.r("success", "message", "Abhi session ready nahi hai — ek sec baad try karo.", false);
        }
        if (c5183jE2.f()) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Ek analysis pehle se chal rahi hai — dobara start nahi ki. ", WD2.i.s(this.a.getApplicationContext()).h()), false);
        }
        C4176fU1 c4176fU1 = this.a.I1;
        if (c4176fU1 != null && c4176fU1.e()) {
            return AbstractC0094Ax.r("success", "message", "Abhi ek research chal rahi hai — pehle wo khatam hone do, phir analysis chalati hoon.", false);
        }
        BW0 bw0 = this.a.Q1;
        if (bw0 != null && bw0.j()) {
            return AbstractC0094Ax.r("success", "message", "Abhi marketing ka kaam chal raha hai — pehle wo khatam hone do, phir analysis chalati hoon.", false);
        }
        this.a.P1 = z2;
        C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
        C3004b6 c3004b6 = new C3004b6(1, 48, K81.a[enumC5159j9.ordinal()] == 1 ? "Analysis: ".concat(AbstractC5868ln2.p0(40, str)) : enumC5159j9.P, "Market data le rahi hoon…", Q50.O);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c3004b6);
        if (!c5183jE2.f()) {
            if (c5183jE2.b.l()) {
                c5183jE2.j = AbstractC5030if3.f(c5183jE2.a, null, 0, new C4381gE2(enumC5159j9, c5183jE2, str, z, null), 3);
                int iOrdinal = enumC5159j9.ordinal();
                if (iOrdinal == 0) {
                    strConcat = str.concat(" ka analysis shuru kar diya — chart, khabrein, results aur risk sab alag-alag dekh rahi hoon. 2-5 minute lagenge, background me chalega. Tum baat karte raho, done hote hi main khud bata dungi.");
                } else if (iOrdinal == 1) {
                    strConcat = "Watchlist scan shuru — poori list ka data le kar batati hoon kis pe nazar rakhni hai. 1-3 minute lagenge, background me.";
                } else {
                    if (iOrdinal != 2) {
                        throw new C6288nN();
                    }
                    strConcat = "Portfolio review shuru — P&L aur kaun kaisa chal raha hai, sab dekh ke batati hoon. 1-3 minute lagenge, background me.";
                }
                return AbstractC0094Ax.r("success", "message", strConcat, true);
            }
            c5183jE2.i.i(Boolean.FALSE, str, "Analysis ke liye sub-agent brain chahiye — Settings → Sub-agents me Gemini/Groq key daal do.");
        }
        c2544Yl2.i(null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("success", false);
        jSONObject.put("message", "Analysis shuru nahi ho paayi — sub-agent brain (Gemini key ya custom provider) check karo.");
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00df  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:45:0x0114  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(String str, boolean z, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        C6466o21 c6466o21;
        C6734p21 c6734p21;
        String strU;
        C6734p21 c6734p22;
        String str2;
        String str3;
        String strI2;
        String strE;
        if (interfaceC4174fU instanceof C6466o21) {
            c6466o21 = (C6466o21) interfaceC4174fU;
            int i = c6466o21.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6466o21.W = i - Integer.MIN_VALUE;
            } else {
                c6466o21 = new C6466o21(this, interfaceC4174fU);
            }
        } else {
            c6466o21 = new C6466o21(this, interfaceC4174fU);
        }
        Object objH = c6466o21.U;
        XU xu = XU.O;
        int i2 = c6466o21.W;
        if (i2 == 0) {
            Gg3.i(objH);
            C3302cC2 c3302cC2 = C3302cC2.a;
            if (C3302cC2.c("serviceChatDelegation", new C5911ly1[0]) == null) {
                return "Chat handling abhi shuru nahi ho sakti - iske instructions is phone pe nahi aaye. Boss ko sach batao, thodi der baad try karna.";
            }
            this.a.n1 = new C7800t11(str, z, z2);
            GD0 gd0 = MayaForegroundService.T5;
            MayaForegroundService.Z6 = str;
            this.a.o1.clear();
            MayaForegroundService mayaForegroundService = this.a;
            C2020Tk2 c2020Tk2 = mayaForegroundService.p1;
            if (c2020Tk2 != null) {
                c2020Tk2.g(null);
            }
            mayaForegroundService.p1 = AbstractC5030if3.f(mayaForegroundService.O, null, 0, new C7294r71(mayaForegroundService, null), 3);
            InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
            C7324rE0.t(this.a.getApplicationContext());
            List listD = C7324rE0.D(10, str);
            if (!listD.isEmpty()) {
                strU = C7324rE0.u(listD);
                c6734p22 = this;
            } else {
                ((ET2) this.a.t1.getValue()).b = z;
                ET2 et2 = (ET2) this.a.t1.getValue();
                c6466o21.R = this;
                c6466o21.S = str;
                c6466o21.T = z;
                c6466o21.W = 1;
                objH = et2.H(str, c6466o21);
                if (objH == xu) {
                    return xu;
                }
                c6734p21 = this;
            }
            if (z) {
                str2 = " (Business)";
            } else {
                str2 = "";
            }
            if (z) {
                str3 = ", business=true";
            } else {
                str3 = "";
            }
            MayaForegroundService mayaForegroundService2 = c6734p22.a;
            C5911ly1[] c5911ly1Arr = {new C5911ly1("name", str), new C5911ly1("appTag", str2), new C5911ly1("recent", strU), new C5911ly1("bizArg", str3)};
            GD0 gd1 = MayaForegroundService.T5;
            mayaForegroundService2.getClass();
            strI2 = MayaForegroundService.I2("serviceChatDelegation", c5911ly1Arr);
            if (strI2 == null) {
                return "";
            }
            return strI2;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z = c6466o21.T;
        str = c6466o21.S;
        c6734p21 = c6466o21.R;
        Gg3.i(objH);
        TS2 ts2 = (TS2) objH;
        if (ts2 instanceof SS2) {
            strE = ((SS2) ts2).a;
        } else {
            if (!(ts2 instanceof RS2)) {
                throw new C6288nN();
            }
            strE = AbstractC6079mb1.e("(Purani baat nahi padh payi: ", ((RS2) ts2).a, ")");
        }
        String str4 = strE;
        c6734p22 = c6734p21;
        strU = str4;
        if (z) {
            str2 = " (Business)";
        } else {
            str2 = "";
        }
        if (z) {
            str3 = ", business=true";
        } else {
            str3 = "";
        }
        MayaForegroundService mayaForegroundService3 = c6734p22.a;
        C5911ly1[] c5911ly1Arr2 = {new C5911ly1("name", str), new C5911ly1("appTag", str2), new C5911ly1("recent", strU), new C5911ly1("bizArg", str3)};
        GD0 gd2 = MayaForegroundService.T5;
        mayaForegroundService3.getClass();
        strI2 = MayaForegroundService.I2("serviceChatDelegation", c5911ly1Arr2);
        if (strI2 == null) {
            return "";
        }
        return strI2;
    }

    public C7586sC2 f(DW0 dw0, boolean z) {
        C4176fU1 c4176fU1;
        C5183jE2 c5183jE2;
        J02 j02;
        BW0 bw0 = this.a.Q1;
        if (bw0 == null) {
            return new C7586sC2("Abhi session ready nahi hai — ek sec baad try karo.");
        }
        if (bw0.j()) {
            return new C7586sC2(AbstractC1329Mu.h("Marketing ka ek kaam pehle se chal raha hai — dobara start nahi kiya. ", HW0.i.e(this.a.getApplicationContext()).e()), "nothing_to_do");
        }
        if ((!AbstractC0707Gu0.a(dw0.a)) && (((c4176fU1 = this.a.I1) != null && c4176fU1.e()) || (((c5183jE2 = this.a.L1) != null && c5183jE2.f()) || ((j02 = this.a.J1) != null && j02.e())))) {
            return new C7586sC2("Abhi ek lamba kaam (research/analysis/script) chal raha hai — wo khatam ho jaaye phir ye chalati hoon.", "nothing_to_do");
        }
        if (!bw0.b.l()) {
            return new C7586sC2("Iske liye sub-agent brain chahiye — Settings me Gemini key ya custom provider check karo.", "needs_permission");
        }
        this.a.R1 = z;
        C2544Yl2 c2544Yl2 = MayaForegroundService.T6;
        C3004b6 c3004b6 = new C3004b6(1, 48, "Marketing: ".concat(AbstractC5868ln2.p0(44, dw0.a())), "Shuru kar rahi hoon…", Q50.O);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c3004b6);
        synchronized (bw0) {
            try {
                if (bw0.j() || !bw0.b.l()) {
                    c2544Yl2.i(null);
                    return new C7586sC2("Kaam shuru nahi ho paaya — ek baar phir try karo.");
                }
                C4682hN c4682hNA = Th3.a();
                bw0.m = c4682hNA;
                bw0.n.set(AbstractC0707Gu0.a(dw0.a) ? EnumC6325nW0.O : EnumC6325nW0.Q);
                bw0.k = AbstractC5030if3.f(bw0.a, null, 0, new AW0(bw0, dw0, c4682hNA, null), 3);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object g(String str, InterfaceC4174fU interfaceC4174fU) {
        C2743a71 c2743a71;
        if (interfaceC4174fU instanceof C2743a71) {
            c2743a71 = (C2743a71) interfaceC4174fU;
            int i = c2743a71.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2743a71.T = i - Integer.MIN_VALUE;
            } else {
                c2743a71 = new C2743a71(this, interfaceC4174fU);
            }
        } else {
            c2743a71 = new C2743a71(this, interfaceC4174fU);
        }
        Object objS1 = c2743a71.R;
        XU xu = XU.O;
        int i2 = c2743a71.T;
        if (i2 == 0) {
            Gg3.i(objS1);
            if (!(!AbstractC8011tn2.o(C8770wd3.f0))) {
                return AbstractC0094Ax.r("success", "message", "Mere paas abhi koi likha hua script nahi hai. Naya banwana ho to bolo — ya purana Documents me pada hai, wahan se khol lo.", false);
            }
            this.a.K1 = str;
            MayaForegroundService mayaForegroundService = this.a;
            String str2 = C8770wd3.e0;
            String str3 = C8770wd3.f0;
            c2743a71.T = 1;
            objS1 = MayaForegroundService.s1(mayaForegroundService, str2, str3, c2743a71);
            if (objS1 == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objS1);
        }
        C4801ho1 c4801ho1 = (C4801ho1) objS1;
        return c4801ho1.a ? AbstractC0094Ax.r("success", "message", c4801ho1.d, true) : AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Notes me nahi likh paayi — ", c4801ho1.d), false);
    }
}
