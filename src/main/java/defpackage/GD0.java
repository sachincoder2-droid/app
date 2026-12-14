package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import com.getmaya.android.MainActivity;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;
import com.getmaya.android.core.MayaForegroundService;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class GD0 implements InterfaceC4446gV, E92, InterfaceC7659sV, EN, InterfaceC2467Xs1 {
    public final /* synthetic */ int O;

    public /* synthetic */ GD0(int i) {
        this.O = i;
    }

    public static void E(Context context, String str) {
        G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SEND_COMMAND").putExtra("extra_text", str));
    }

    public static void G(Context context, Intent intent) {
        try {
            LT.b(context, intent);
        } catch (Exception e) {
            File file = AbstractC3806e6.a;
            String action = intent.getAction();
            if (action == null) {
                action = "default";
            }
            AbstractC7896tN0.l("SERVICE start refused by OS (", action, "): ", e.getMessage());
        }
    }

    public static boolean H(long j, Context context, String str) {
        Object nu1;
        try {
            LT.b(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.SCHEDULED_TASK").putExtra("scheduled_task_id", j).putExtra("scheduled_task_how", str));
            nu1 = UG2.a;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Throwable thA = OU1.a(nu1);
        if (thA != null) {
            File file = AbstractC3806e6.a;
            AbstractC7896tN0.l("SERVICE start refused by OS (scheduled ", str, "): ", thA.getMessage());
        }
        return !(nu1 instanceof NU1);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0096  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0134  */
    /* JADX WARN: Code duplicated, block: B:64:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0163  */
    /* JADX WARN: Code duplicated, block: B:70:0x0167  */
    /* JADX WARN: Code duplicated, block: B:72:0x0173  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x00fe, please report this as an issue */
    public static final Object c(Context context, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C4587h11 c4587h11;
        WM0 wm0V;
        GD0 gd0;
        String str;
        C1799Rh1 c1799Rh1;
        Context context2;
        Context context3;
        Context context4;
        WM0 wm0;
        GD0 gd1;
        WL0 wl0;
        long j;
        String str2;
        EnumC1798Rh0 enumC1798Rh0;
        SharedPreferences sharedPreferences;
        String string;
        GD0 gd2 = MayaForegroundService.T5;
        if (interfaceC4174fU instanceof C4587h11) {
            c4587h11 = (C4587h11) interfaceC4174fU;
            int i = c4587h11.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4587h11.X = i - Integer.MIN_VALUE;
            } else {
                GD0 gd3 = MayaForegroundService.T5;
                c4587h11 = new C4587h11(interfaceC4174fU);
            }
        } else {
            GD0 gd4 = MayaForegroundService.T5;
            c4587h11 = new C4587h11(interfaceC4174fU);
        }
        Object objC = c4587h11.W;
        XU xu = XU.O;
        int i2 = c4587h11.X;
        boolean z = true;
        if (i2 != 0) {
            if (i2 == 1) {
                context = c4587h11.V;
                c1799Rh1 = c4587h11.U;
                wm0V = c4587h11.T;
                context3 = c4587h11.S;
                gd0 = c4587h11.R;
                Gg3.i(objC);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wm0 = c4587h11.T;
                context4 = c4587h11.S;
                gd1 = c4587h11.R;
                Gg3.i(objC);
            }
            wl0 = (WL0) objC;
            if (!(wl0 instanceof ML0) && !(wl0 instanceof TL0)) {
                z = false;
            }
            if (z) {
                enumC1798Rh0 = ((C9401z0) MayaForegroundService.q7.getValue()).a;
                sharedPreferences = context4.getSharedPreferences("maya_access_block", 0);
                string = sharedPreferences.getString("reason", "");
                if (string != null && string.length() != 0) {
                    sharedPreferences.edit().remove("reason").remove("at").apply();
                }
                MayaForegroundService.w7 = 0L;
                gd1.getClass();
                i();
                if (enumC1798Rh0 != EnumC1798Rh0.O && enumC1798Rh0 != EnumC1798Rh0.P && enumC1798Rh0 != EnumC1798Rh0.Q && enumC1798Rh0 != EnumC1798Rh0.R) {
                    if (MayaForegroundService.h6.h(EnumC5004ia1.S, EnumC5004ia1.O)) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("ACCESS block cleared kind=" + enumC1798Rh0 + " -> readout reset");
                    }
                    C7324rE0 c7324rE0 = MainActivity.n0;
                    if (MainActivity.o0 && wm0.g.getValue() == XM0.Q && AbstractC4986iW.d(context4, "android.permission.RECORD_AUDIO") == 0) {
                        l(context4, false);
                    }
                }
            } else if (wl0 instanceof NL0) {
                str2 = ((NL0) wl0).a;
                SharedPreferences.Editor editorEdit = context4.getSharedPreferences("maya_access_block", 0).edit();
                if (AbstractC8011tn2.o(str2)) {
                    str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                }
                editorEdit.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
                gd1.getClass();
                u(context4, wl0);
            } else {
                if (wl0 instanceof PL0) {
                    j = ((PL0) wl0).a;
                    gd1.getClass();
                    if (j > 0) {
                        MayaForegroundService.w7 = j;
                    }
                }
                gd1.getClass();
                u(context4, wl0);
            }
            return UG2.a;
        }
        Gg3.i(objC);
        wm0V = WM0.w.v(context);
        C1799Rh1 c1799Rh2 = C1799Rh1.U;
        if (wm0V.s()) {
            c4587h11.R = gd2;
            c4587h11.S = context;
            c4587h11.T = wm0V;
            c4587h11.U = c1799Rh2;
            c4587h11.V = context;
            c4587h11.X = 1;
            Object objQ = wm0V.q(c4587h11);
            if (objQ == xu) {
                return xu;
            }
            gd0 = gd2;
            c1799Rh1 = c1799Rh2;
            objC = objQ;
            context3 = context;
        } else {
            gd0 = gd2;
            str = "";
            c1799Rh1 = c1799Rh2;
            context2 = context;
        }
        c4587h11.R = gd0;
        c4587h11.S = context;
        c4587h11.T = wm0V;
        c4587h11.U = null;
        c4587h11.V = null;
        c4587h11.X = 2;
        objC = c1799Rh1.c(c4587h11, context2, str);
        if (objC == xu) {
            return xu;
        }
        context4 = context;
        wm0 = wm0V;
        gd1 = gd0;
        wl0 = (WL0) objC;
        if (!(wl0 instanceof ML0)) {
            z = false;
        }
        if (z) {
            enumC1798Rh0 = ((C9401z0) MayaForegroundService.q7.getValue()).a;
            sharedPreferences = context4.getSharedPreferences("maya_access_block", 0);
            string = sharedPreferences.getString("reason", "");
            if (string != null) {
                sharedPreferences.edit().remove("reason").remove("at").apply();
            }
            MayaForegroundService.w7 = 0L;
            gd1.getClass();
            i();
            if (enumC1798Rh0 != EnumC1798Rh0.O) {
                if (MayaForegroundService.h6.h(EnumC5004ia1.S, EnumC5004ia1.O)) {
                    File file2 = AbstractC3806e6.a;
                    AbstractC3806e6.c("ACCESS block cleared kind=" + enumC1798Rh0 + " -> readout reset");
                }
                C7324rE0 c7324rE1 = MainActivity.n0;
                if (MainActivity.o0) {
                    l(context4, false);
                }
            }
        } else if (wl0 instanceof NL0) {
            str2 = ((NL0) wl0).a;
            SharedPreferences.Editor editorEdit2 = context4.getSharedPreferences("maya_access_block", 0).edit();
            if (AbstractC8011tn2.o(str2)) {
                str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
            }
            editorEdit2.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
            gd1.getClass();
            u(context4, wl0);
        } else {
            if (wl0 instanceof PL0) {
                j = ((PL0) wl0).a;
                gd1.getClass();
                if (j > 0) {
                    MayaForegroundService.w7 = j;
                }
            }
            gd1.getClass();
            u(context4, wl0);
        }
        return UG2.a;
        String str3 = (String) objC;
        context2 = context;
        context = context3;
        str = str3;
        c4587h11.R = gd0;
        c4587h11.S = context;
        c4587h11.T = wm0V;
        c4587h11.U = null;
        c4587h11.V = null;
        c4587h11.X = 2;
        objC = c1799Rh1.c(c4587h11, context2, str);
        if (objC == xu) {
            return xu;
        }
        context4 = context;
        wm0 = wm0V;
        gd1 = gd0;
        wl0 = (WL0) objC;
        if (!(wl0 instanceof ML0)) {
            z = false;
        }
        if (z) {
            enumC1798Rh0 = ((C9401z0) MayaForegroundService.q7.getValue()).a;
            sharedPreferences = context4.getSharedPreferences("maya_access_block", 0);
            string = sharedPreferences.getString("reason", "");
            if (string != null) {
                sharedPreferences.edit().remove("reason").remove("at").apply();
            }
            MayaForegroundService.w7 = 0L;
            gd1.getClass();
            i();
            if (enumC1798Rh0 != EnumC1798Rh0.O) {
                if (MayaForegroundService.h6.h(EnumC5004ia1.S, EnumC5004ia1.O)) {
                    File file3 = AbstractC3806e6.a;
                    AbstractC3806e6.c("ACCESS block cleared kind=" + enumC1798Rh0 + " -> readout reset");
                }
                C7324rE0 c7324rE2 = MainActivity.n0;
                if (MainActivity.o0) {
                    l(context4, false);
                }
            }
        } else if (wl0 instanceof NL0) {
            str2 = ((NL0) wl0).a;
            SharedPreferences.Editor editorEdit3 = context4.getSharedPreferences("maya_access_block", 0).edit();
            if (AbstractC8011tn2.o(str2)) {
                str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
            }
            editorEdit3.putString("reason", str2).putLong("at", System.currentTimeMillis()).apply();
            gd1.getClass();
            u(context4, wl0);
        } else {
            if (wl0 instanceof PL0) {
                j = ((PL0) wl0).a;
                gd1.getClass();
                if (j > 0) {
                    MayaForegroundService.w7 = j;
                }
            }
            gd1.getClass();
            u(context4, wl0);
        }
        return UG2.a;
    }

    public static void e(Context context) {
        try {
            context.startService(new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.APPLY_LIVE_PROFILE"));
        } catch (Throwable unused) {
        }
    }

    public static void f(String str) {
        if (AbstractC8011tn2.o(str)) {
            return;
        }
        if (!AbstractC8011tn2.o(str)) {
            MayaForegroundService.k7 = str;
            MayaForegroundService.l7 = System.currentTimeMillis();
        }
        List listE0 = AbstractC5868ln2.e0((CharSequence) MayaForegroundService.i7.getValue(), new String[]{"  ·  "});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE0) {
            if (true ^ AbstractC8011tn2.o((String) obj)) {
                arrayList.add(obj);
            }
        }
        String str2 = (String) AbstractC6552oM.K(arrayList);
        if (str2 == null) {
            str2 = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
        }
        for (Object obj2 : AbstractC6552oM.D(arrayList, 1)) {
            String str3 = (String) obj2;
            if (!AbstractC5868ln2.y(str3, (char) 176) && !AbstractC8011tn2.u(str3, "rh:", false) && !AbstractC5868ln2.x(str3, "Abhi", false)) {
                C2544Yl2 c2544Yl2 = MayaForegroundService.i7;
                String strK = k(str2, (String) obj2, str);
                c2544Yl2.getClass();
                c2544Yl2.j(null, strK);
            }
        }
        obj2 = null;
        C2544Yl2 c2544Yl3 = MayaForegroundService.i7;
        String strK2 = k(str2, (String) obj2, str);
        c2544Yl3.getClass();
        c2544Yl3.j(null, strK2);
    }

    public static void i() {
        C2544Yl2 c2544Yl2 = MayaForegroundService.q7;
        C9401z0 c9401z0 = C9401z0.d;
        c2544Yl2.getClass();
        c2544Yl2.j(null, c9401z0);
    }

    public static void j() {
        C2544Yl2 c2544Yl2 = MayaForegroundService.x7;
        EnumC0226Ce enumC0226Ce = EnumC0226Ce.O;
        c2544Yl2.getClass();
        c2544Yl2.j(null, enumC0226Ce);
    }

    public static String k(String str, String str2, String str3) {
        String str4;
        String strConcat = null;
        String string = str3 != null ? AbstractC5868ln2.s0(AbstractC5868ln2.m0(AbstractC5868ln2.X("Abhi ", str3), " (")).toString() : null;
        Pattern patternCompile = Pattern.compile("humidity\\s+(\\d+)%");
        if (str3 == null) {
            str3 = "";
        }
        C6869pY0 c6869pY0A = AbstractC3697dg3.a(patternCompile.matcher(str3), 0, str3);
        if (c6869pY0A != null && (str4 = (String) ((C6333nY0) c6869pY0A.a()).get(1)) != null) {
            strConcat = "rh:".concat(str4);
        }
        return AbstractC6552oM.Q(AbstractC0450Ei.A(new String[]{str, str2, string, strConcat}), "  ·  ", null, null, null, 62);
    }

    public static void l(Context context, boolean z) {
        if (Ke3.c(context).c()) {
            G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ENSURE_STANDBY").putExtra("maya.from_app_open", z));
        }
    }

    public static HD0 s(String str) {
        Object next;
        C5954m70 c5954m70 = HD0.Z;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        while (c2974b0K.hasNext()) {
            next = c2974b0K.next();
            HD0 hd0 = (HD0) next;
            if (hd0.O.length() > 0 && AbstractC2894ag3.b(hd0.O, str)) {
                return (HD0) next;
            }
        }
        next = null;
        return (HD0) next;
    }

    public static List t(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        boolean z = AbstractC5868ln2.x(lowerCase, "both", false) || AbstractC5868ln2.x(lowerCase, "dono", false);
        boolean z2 = z || AbstractC5868ln2.x(lowerCase, "insta", false) || new LQ1("\\W+").h(0, lowerCase).contains("ig");
        boolean z3 = z || AbstractC5868ln2.x(lowerCase, "face", false) || new LQ1("\\W+").h(0, lowerCase).contains("fb");
        boolean z4 = AbstractC5868ln2.x(lowerCase, "whatsapp", false) || AbstractC5868ln2.x(lowerCase, "watsapp", false);
        if (z2 && z3) {
            return AbstractC6820pM.i(EnumC2778aF1.R, EnumC2778aF1.S);
        }
        if (z3) {
            return Collections.singletonList(EnumC2778aF1.S);
        }
        if (!z2 && z4) {
            return Q50.O;
        }
        return Collections.singletonList(EnumC2778aF1.R);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0036  */
    public static void u(Context context, WL0 wl0) {
        Object nu1;
        int i;
        String str;
        String str2;
        EnumC1798Rh0 enumC1798Rh0A = J93.a(wl0);
        try {
            nu1 = Boolean.valueOf(WM0.w.v(context.getApplicationContext()).s());
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = Boolean.FALSE;
        if (nu1 instanceof NU1) {
            nu1 = obj;
        }
        boolean zBooleanValue = ((Boolean) nu1).booleanValue();
        C2544Yl2 c2544Yl2 = MayaForegroundService.q7;
        String str3 = "";
        if (enumC1798Rh0A != EnumC1798Rh0.V) {
            str = null;
        } else {
            EnumC0871Ij0 enumC0871Ij0Q = Bf3.q(context.getApplicationContext());
            if ("".equals("upstream") || "".equals("internal")) {
                i = 2;
            } else if ("".equals("busy")) {
                i = 6;
            } else if (enumC0871Ij0Q == EnumC0871Ij0.S) {
                i = 5;
            } else if (enumC0871Ij0Q == EnumC0871Ij0.Q) {
                i = 3;
            } else {
                i = enumC0871Ij0Q == EnumC0871Ij0.R ? 4 : 1;
            }
            String strB = MayaForegroundService.s7.b(AbstractC1258Mc0.n(i), "LEASE could not ask reach=".concat(AbstractC1258Mc0.n(i).toLowerCase(Locale.ROOT)));
            if (strB != null) {
                AbstractC3806e6.c(strB);
            }
            switch (AbstractC0094Ax.C(i)) {
                case 0:
                case 5:
                case 6:
                    str = null;
                    break;
                case 1:
                    str = "Hamara server abhi jawab nahi de raha, isliye abhi shuru nahi kar sakti. Tumhare phone ya internet me kuch theek karne ki zaroorat nahi. Thodi der me 'Try again' dabao.";
                    break;
                case 2:
                    str = "Tumhara phone online hai, par is connection se hamare server tak baat nahi pahunch rahi, isliye abhi shuru nahi kar sakti. Wi-Fi aur mobile data badal kar 'Try again' dabao. Dono pe na chale to dikkat hamari taraf se hai.";
                    break;
                case 3:
                    str = "Tumhara internet chal raha hai, par hamara server jawab nahi de raha. Agar koi VPN ya DNS changer app on hai to use band karke 'Try again' dabao, warna dikkat hamari taraf se hai aur thodi der me dobara try karna.";
                    break;
                case 4:
                    str = "Tumhara phone online hai, par phone ne is app ka internet rok rakha hai, isliye baat hamare server tak nahi pahunch rahi aur abhi shuru nahi kar sakti. Phone ki Settings me is app ka Data usage kholo aur Wi-Fi, mobile data aur background data on karo. Data Saver ya Battery Saver on ho to band karke 'Try again' dabao.";
                    break;
                default:
                    throw new C6288nN();
            }
        }
        if (str == null) {
            if (wl0 instanceof SL0) {
                str2 = ((SL0) wl0).a;
            } else {
                str2 = wl0 instanceof NL0 ? ((NL0) wl0).a : "";
            }
            switch (enumC1798Rh0A.ordinal()) {
                case 0:
                    str = str3;
                    break;
                case 1:
                    str3 = "Aaj ke free minute khatam ho gaye. Kal phir baat karte hain, ya license activate karo to abhi unlimited baat ho sakti hai.";
                    str = str3;
                    break;
                case 2:
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "Free trial abhi band hai. License lene par unlimited baat ho sakti hai.";
                    }
                    str3 = str2;
                    str = str3;
                    break;
                case 3:
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "Is device par Maya band kar di gayi hai. getmaya.online/contact par baat karo.";
                    }
                    str3 = str2;
                    str = str3;
                    break;
                case 4:
                    str3 = "Thodi der ke liye maine bahut requests bhej di. Ek minute ruko, phir dobara try karo — tumhare internet me koi dikkat nahi hai.";
                    str = str3;
                    break;
                case 5:
                    str3 = "Hamare server me abhi dikkat hai — tumhari taraf se kuch galat nahi hai. Thodi der me apne aap theek ho jayega, ya 'Try again' dabao.";
                    str = str3;
                    break;
                case 6:
                    str3 = "Server ka jawab verify nahi ho paya. App ko getmaya.online se dobara install karo, phir chalu ho jayegi.";
                    str = str3;
                    break;
                case 7:
                    str3 = "Internet nahi mil raha, isliye abhi shuru nahi kar sakti. Network aane par dobara try karo.";
                    str = str3;
                    break;
                default:
                    throw new C6288nN();
            }
        }
        C9401z0 c9401z0 = new C9401z0(enumC1798Rh0A, str, zBooleanValue);
        c2544Yl2.getClass();
        c2544Yl2.j(null, c9401z0);
    }

    public static void v(int i, Context context, String str, boolean z) {
        GD0 gd0 = MayaForegroundService.T5;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            str = "after the assistant pick";
        }
        if (Ke3.c(context).c()) {
            G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.ENSURE_STANDBY").putExtra("maya.rearm_wake", true).putExtra("maya.rearm_why", str).putExtra("maya.from_app_open", z));
        }
    }

    public static void w(Context context) {
        MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
        if (mayaForegroundService != null) {
            mayaForegroundService.H3();
            return;
        }
        Db3.e(context);
        if (FD2.c.r(context).c()) {
            G(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REARM_TOUCH_GUARD"));
        }
    }

    public static void y(Context context) {
        S72 s72D = S72.g.d(context.getApplicationContext());
        C2544Yl2 c2544Yl2 = MayaForegroundService.x7;
        EnumC0226Ce enumC0226Ce = s72D.t() ? EnumC0226Ce.Q : EnumC0226Ce.P;
        c2544Yl2.getClass();
        c2544Yl2.j(null, enumC0226Ce);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static NK0 z(String str) {
        Object next;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        C5954m70 c5954m70 = NK0.Y;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((NK0) next).O, lowerCase));
        NK0 nk0 = (NK0) next;
        if (nk0 != null) {
            return nk0;
        }
        switch (lowerCase.hashCode()) {
            case -2059426846:
                if (!lowerCase.equals("closed won")) {
                    return null;
                }
                return NK0.V;
            case -1959779032:
                if (!lowerCase.equals("estimate")) {
                    return null;
                }
                return NK0.U;
            case -1598910135:
                if (!lowerCase.equals("interested")) {
                    return null;
                }
                return NK0.T;
            case -1485728372:
                if (!lowerCase.equals("quotation")) {
                    return null;
                }
                return NK0.U;
            case -1367775363:
                if (!lowerCase.equals("called")) {
                    return null;
                }
                return NK0.S;
            case -1367724422:
                if (!lowerCase.equals("cancel")) {
                    return null;
                }
                return NK0.W;
            case -948399768:
                if (!lowerCase.equals("quoted")) {
                    return null;
                }
                return NK0.U;
            case -349730414:
                if (!lowerCase.equals("converted")) {
                    return null;
                }
                return NK0.V;
            case -284337146:
                if (!lowerCase.equals("proposal sent")) {
                    return null;
                }
                return NK0.U;
            case 103501:
                if (!lowerCase.equals("hot")) {
                    return null;
                }
                return NK0.T;
            case 117724:
                if (!lowerCase.equals("win")) {
                    return null;
                }
                return NK0.V;
            case 3079268:
                if (!lowerCase.equals("dead")) {
                    return null;
                }
                return NK0.W;
            case 3079276:
                if (!lowerCase.equals("deal")) {
                    return null;
                }
                return NK0.V;
            case 3089282:
                if (!lowerCase.equals("done")) {
                    return null;
                }
                return NK0.V;
            case 3327765:
                if (!lowerCase.equals("lose")) {
                    return null;
                }
                return NK0.W;
            case 3374075:
                if (!lowerCase.equals("naya")) {
                    return null;
                }
                return NK0.R;
            case 97696046:
                if (!lowerCase.equals("fresh")) {
                    return null;
                }
                return NK0.R;
            case 107953788:
                if (!lowerCase.equals("quote")) {
                    return null;
                }
                return NK0.U;
            case 581949784:
                if (!lowerCase.equals("closed lost")) {
                    return null;
                }
                return NK0.W;
            case 606175198:
                if (!lowerCase.equals("customer")) {
                    return null;
                }
                return NK0.V;
            case 651214669:
                if (!lowerCase.equals("qualify")) {
                    return null;
                }
                return NK0.T;
            case 837045430:
                if (!lowerCase.equals("not interested")) {
                    return null;
                }
                return NK0.W;
            case 951526432:
                if (!lowerCase.equals("contact")) {
                    return null;
                }
                return NK0.S;
            case 1021656283:
                if (!lowerCase.equals("ho gaya")) {
                    return null;
                }
                return NK0.V;
            case 1094504697:
                if (!lowerCase.equals("replied")) {
                    return null;
                }
                return NK0.S;
            case 1418333045:
                if (!lowerCase.equals("baat ho gayi")) {
                    return null;
                }
                return NK0.S;
            case 1699578056:
                if (!lowerCase.equals("nahi hua")) {
                    return null;
                }
                return NK0.W;
            case 1983772324:
                if (!lowerCase.equals("serious")) {
                    return null;
                }
                return NK0.T;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0067 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:26:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0077 -> B:27:0x007a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object A(defpackage.InterfaceC4174fU r9, android.content.Context r10, java.lang.String r11) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof defpackage.C6729p11
            if (r0 == 0) goto L13
            r0 = r9
            p11 r0 = (defpackage.C6729p11) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            p11 r0 = new p11
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            int r10 = r0.T
            int r11 = r0.S
            java.lang.String r2 = r0.R
            defpackage.Gg3.i(r9)
            r9 = r2
            goto L7a
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            defpackage.Gg3.i(r9)
            goto L68
        L3d:
            defpackage.Gg3.i(r9)
            android.content.Intent r9 = new android.content.Intent
            java.lang.Class<com.getmaya.android.core.MayaForegroundService> r2 = com.getmaya.android.core.MayaForegroundService.class
            r9.<init>(r10, r2)
            java.lang.String r2 = "com.getmaya.android.SCANNER_ON"
            android.content.Intent r9 = r9.setAction(r2)
            G(r10, r9)
            r9 = 40
            r10 = 0
            r7 = r11
            r11 = r9
            r9 = r7
        L56:
            if (r10 >= r11) goto L7c
            com.getmaya.android.core.MayaForegroundService r2 = com.getmaya.android.core.MayaForegroundService.z6
            if (r2 == 0) goto L69
            r10 = 0
            r0.R = r10
            r0.W = r4
            java.lang.Object r9 = com.getmaya.android.core.MayaForegroundService.C0(r0, r2, r9)
            if (r9 != r1) goto L68
            return r1
        L68:
            return r9
        L69:
            r0.R = r9
            r0.S = r11
            r0.T = r10
            r0.W = r3
            r5 = 75
            java.lang.Object r2 = defpackage.R03.b(r5, r0)
            if (r2 != r1) goto L7a
            return r1
        L7a:
            int r10 = r10 + r4
            goto L56
        L7c:
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.GD0.A(fU, android.content.Context, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object B(String str, InterfaceC4174fU interfaceC4174fU) {
        C6997q11 c6997q11;
        if (interfaceC4174fU instanceof C6997q11) {
            c6997q11 = (C6997q11) interfaceC4174fU;
            int i = c6997q11.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6997q11.T = i - Integer.MIN_VALUE;
            } else {
                c6997q11 = new C6997q11(this, interfaceC4174fU);
            }
        } else {
            c6997q11 = new C6997q11(this, interfaceC4174fU);
        }
        Object objD0 = c6997q11.R;
        XU xu = XU.O;
        int i2 = c6997q11.T;
        boolean z = false;
        if (i2 == 0) {
            Gg3.i(objD0);
            MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
            if (mayaForegroundService != null) {
                c6997q11.T = 1;
                objD0 = MayaForegroundService.D0(c6997q11, mayaForegroundService, str);
                if (objD0 == xu) {
                    return xu;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(objD0);
        if (((Boolean) objD0).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object C(String str, InterfaceC4174fU interfaceC4174fU) {
        C7264r11 c7264r11;
        if (interfaceC4174fU instanceof C7264r11) {
            c7264r11 = (C7264r11) interfaceC4174fU;
            int i = c7264r11.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7264r11.T = i - Integer.MIN_VALUE;
            } else {
                c7264r11 = new C7264r11(this, interfaceC4174fU);
            }
        } else {
            c7264r11 = new C7264r11(this, interfaceC4174fU);
        }
        Object objE0 = c7264r11.R;
        XU xu = XU.O;
        int i2 = c7264r11.T;
        boolean z = false;
        if (i2 == 0) {
            Gg3.i(objE0);
            MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
            if (mayaForegroundService != null) {
                c7264r11.T = 1;
                objE0 = MayaForegroundService.E0(mayaForegroundService, str, 0, c7264r11);
                if (objE0 == xu) {
                    return xu;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(objE0);
        if (((Boolean) objE0).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object D(InterfaceC4174fU interfaceC4174fU) {
        C7532s11 c7532s11;
        if (interfaceC4174fU instanceof C7532s11) {
            c7532s11 = (C7532s11) interfaceC4174fU;
            int i = c7532s11.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7532s11.T = i - Integer.MIN_VALUE;
            } else {
                c7532s11 = new C7532s11(this, interfaceC4174fU);
            }
        } else {
            c7532s11 = new C7532s11(this, interfaceC4174fU);
        }
        Object objF0 = c7532s11.R;
        XU xu = XU.O;
        int i2 = c7532s11.T;
        boolean z = false;
        if (i2 == 0) {
            Gg3.i(objF0);
            MayaForegroundService mayaForegroundService = MayaForegroundService.z6;
            if (mayaForegroundService != null) {
                c7532s11.T = 1;
                objF0 = MayaForegroundService.F0(mayaForegroundService, c7532s11);
                if (objF0 == xu) {
                    return xu;
                }
            }
            return Boolean.valueOf(z);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Gg3.i(objF0);
        if (((Boolean) objF0).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008a  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0098 -> B:29:0x009b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object F(android.content.Context r10, defpackage.InterfaceC4174fU r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.LT0
            if (r0 == 0) goto L13
            r0 = r11
            LT0 r0 = (defpackage.LT0) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            LT0 r0 = new LT0
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.U
            XU r1 = defpackage.XU.O
            int r2 = r0.W
            java.lang.String r3 = "ludo"
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 != r4) goto L2f
            int r10 = r0.T
            int r2 = r0.S
            rE0 r5 = r0.R
            defpackage.Gg3.i(r11)
            goto L9b
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L37:
            defpackage.Gg3.i(r11)
            Yl2 r11 = defpackage.C7916tS0.f
            java.lang.Object r2 = r11.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r2 = r2 + r4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5 = 0
            r11.j(r5, r2)
            rE0 r11 = com.getmaya.android.MainActivity.n0
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L60
            java.lang.String r2 = com.getmaya.android.MainActivity.r0
            boolean r2 = defpackage.AbstractC2894ag3.b(r2, r3)
            if (r2 == 0) goto L60
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        L60:
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L6d
            Yl2 r10 = com.getmaya.android.MainActivity.p0
            r10.getClass()
            r10.j(r5, r3)
            goto L81
        L6d:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L81
            java.lang.Class<com.getmaya.android.MainActivity> r5 = com.getmaya.android.MainActivity.class
            r2.<init>(r10, r5)     // Catch: java.lang.Throwable -> L81
            r5 = 805306368(0x30000000, float:4.656613E-10)
            r2.addFlags(r5)     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "open_route"
            r2.putExtra(r5, r3)     // Catch: java.lang.Throwable -> L81
            r10.startActivity(r2)     // Catch: java.lang.Throwable -> L81
        L81:
            r10 = 30
            r2 = 0
            r5 = r11
            r8 = r2
            r2 = r10
            r10 = r8
        L88:
            if (r10 >= r2) goto Laf
            r0.R = r5
            r0.S = r2
            r0.T = r10
            r0.W = r4
            r6 = 100
            java.lang.Object r11 = defpackage.R03.b(r6, r0)
            if (r11 != r1) goto L9b
            return r1
        L9b:
            r5.getClass()
            boolean r11 = com.getmaya.android.MainActivity.o0
            if (r11 == 0) goto Lad
            java.lang.String r11 = com.getmaya.android.MainActivity.r0
            boolean r11 = defpackage.AbstractC2894ag3.b(r11, r3)
            if (r11 == 0) goto Lad
            java.lang.Boolean r10 = java.lang.Boolean.TRUE
            return r10
        Lad:
            int r10 = r10 + r4
            goto L88
        Laf:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.GD0.F(android.content.Context, fU):java.lang.Object");
    }

    @Override // defpackage.InterfaceC4446gV
    public Object a(C4178fV c4178fV) throws C4178fV {
        throw c4178fV;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:30:0x009a  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x0104  */
    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x0093, please report this as an issue */
    public Object b(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        IT0 it0;
        String str2;
        String str3;
        C6045mT0 c6045mT0;
        boolean zBooleanValue;
        String strI;
        String str4;
        int i;
        int i2;
        int iOrdinal;
        String str5;
        String str6;
        int iOrdinal2;
        String strE;
        Context context2 = context;
        if (interfaceC4174fU instanceof IT0) {
            it0 = (IT0) interfaceC4174fU;
            int i3 = it0.V;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                it0.V = i3 - Integer.MIN_VALUE;
            } else {
                it0 = new IT0(this, interfaceC4174fU);
            }
        } else {
            it0 = new IT0(this, interfaceC4174fU);
        }
        Object objQ = it0.T;
        XU xu = XU.O;
        int i4 = it0.V;
        if (i4 != 0) {
            if (i4 == 1) {
                String str7 = (String) it0.S;
                Context context3 = (Context) it0.R;
                Gg3.i(objQ);
                str2 = str7;
                context2 = context3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c6045mT0 = (C6045mT0) it0.S;
                str3 = (String) it0.R;
                Gg3.i(objQ);
            }
            zBooleanValue = ((Boolean) objQ).booleanValue();
            if (c6045mT0 != null) {
                i = c6045mT0.d;
                if (i < 0) {
                    i2 = 0;
                } else {
                    i2 = i;
                }
                FT0 ft0 = c6045mT0.h;
                iOrdinal = ft0.c(i2).ordinal();
                str5 = "laal";
                if (iOrdinal != 0) {
                    str6 = "laal";
                } else if (iOrdinal != 1) {
                    str6 = "hari";
                } else if (iOrdinal != 2) {
                    str6 = "peeli";
                } else {
                    if (iOrdinal == 3) {
                        throw new C6288nN();
                    }
                    str6 = "neeli";
                }
                iOrdinal2 = ft0.c(i == 0 ? 1 : 0).ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        str5 = "hari";
                    } else if (iOrdinal2 != 2) {
                        str5 = "peeli";
                    } else {
                        if (iOrdinal2 == 3) {
                            throw new C6288nN();
                        }
                        str5 = "neeli";
                    }
                }
                if (c6045mT0.j) {
                    strE = "Pehli baari Boss ki: dice phenkna hai (ludo_roll).";
                } else {
                    strE = AbstractC6079mb1.e("Pehli baari ", str3, " ki.");
                }
                strI = AbstractC1329Mu.i(str5, ". ", strE, AbstractC0094Ax.n("Boss ", str6, " hain, ", str3, " "));
                if (strI == null) {
                    strI = "Board aate hi dikhega kaun sa rang kiska hai.";
                }
            } else {
                strI = "Board aate hi dikhega kaun sa rang kiska hai.";
            }
            if (zBooleanValue) {
                str4 = "Board screen pe hai. ";
            } else {
                str4 = "";
            }
            StringBuilder sbC = AbstractC2868ab2.c(str3, " ke saath Ludo shuru. ", strI, " ", str4);
            sbC.append("Boss ka dice ludo_roll se, goti ludo_move se, 'tu chal de' pe ludo_play_for_me. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
            return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
        }
        Gg3.i(objQ);
        try {
            US0.a.f(context2);
        } catch (Throwable unused) {
        }
        KT0 kt0 = new KT0(2, null);
        it0.R = context2;
        str2 = str;
        it0.S = str2;
        it0.V = 1;
        objQ = AbstractC6885pb3.q(4000L, kt0, it0);
        if (objQ == xu) {
            return xu;
        }
        C6045mT0 c6045mT1 = (C6045mT0) objQ;
        C8289uq0 c8289uq0 = C8289uq0.l0;
        it0.R = str2;
        it0.S = c6045mT1;
        it0.V = 2;
        Object objB = c8289uq0.B(context2, it0);
        if (objB == xu) {
            return xu;
        }
        str3 = str2;
        c6045mT0 = c6045mT1;
        objQ = objB;
        zBooleanValue = ((Boolean) objQ).booleanValue();
        if (c6045mT0 != null) {
            i = c6045mT0.d;
            if (i < 0) {
                i2 = 0;
            } else {
                i2 = i;
            }
            FT0 ft1 = c6045mT0.h;
            iOrdinal = ft1.c(i2).ordinal();
            str5 = "laal";
            if (iOrdinal != 0) {
                str6 = "laal";
            } else if (iOrdinal != 1) {
                str6 = "hari";
            } else if (iOrdinal != 2) {
                str6 = "peeli";
            } else {
                if (iOrdinal == 3) {
                    throw new C6288nN();
                }
                str6 = "neeli";
            }
            iOrdinal2 = ft1.c(i == 0 ? 1 : 0).ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    str5 = "hari";
                } else if (iOrdinal2 != 2) {
                    str5 = "peeli";
                } else {
                    if (iOrdinal2 == 3) {
                        throw new C6288nN();
                    }
                    str5 = "neeli";
                }
            }
            if (c6045mT0.j) {
                strE = "Pehli baari Boss ki: dice phenkna hai (ludo_roll).";
            } else {
                strE = AbstractC6079mb1.e("Pehli baari ", str3, " ki.");
            }
            strI = AbstractC1329Mu.i(str5, ". ", strE, AbstractC0094Ax.n("Boss ", str6, " hain, ", str3, " "));
            if (strI == null) {
                strI = "Board aate hi dikhega kaun sa rang kiska hai.";
            }
        } else {
            strI = "Board aate hi dikhega kaun sa rang kiska hai.";
        }
        if (zBooleanValue) {
            str4 = "Board screen pe hai. ";
        } else {
            str4 = "";
        }
        StringBuilder sbC2 = AbstractC2868ab2.c(str3, " ke saath Ludo shuru. ", strI, " ", str4);
        sbC2.append("Boss ka dice ludo_roll se, goti ludo_move se, 'tu chal de' pe ludo_play_for_me. Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. ");
        return AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
    }

    public Object d(Object obj) throws C0195Bw0 {
        C5423k80 c5423k80;
        C5325jm c5325jm = (C5325jm) obj;
        InterfaceC1446Nx0 interfaceC1446Nx0 = c5325jm.b;
        boolean z = true;
        if (interfaceC1446Nx0.h() == 256) {
            try {
                C9565zc c9565zc = C5423k80.b;
                ByteBuffer byteBufferA = interfaceC1446Nx0.k()[0].A();
                byteBufferA.rewind();
                byte[] bArr = new byte[byteBufferA.capacity()];
                byteBufferA.get(bArr);
                c5423k80 = new C5423k80(new C8370v80(new ByteArrayInputStream(bArr)));
                interfaceC1446Nx0.k()[0].A().rewind();
            } catch (IOException e) {
                throw new C0195Bw0(1, "Failed to extract EXIF data.", e);
            }
        } else {
            c5423k80 = null;
        }
        if (((C0923Iw0) AZ.a.d(C0923Iw0.class)) != null) {
            C0358Dl c0358Dl = C6504oA.i;
            z = false;
        }
        C8157uL1 c8157uL1 = c5325jm.a;
        if (!z || interfaceC1446Nx0.h() != 256) {
            Rect rect = c8157uL1.b;
            InterfaceC5909ly interfaceC5909ly = ((C6177my) interfaceC1446Nx0.p()).a;
            Size size = new Size(interfaceC1446Nx0.b(), interfaceC1446Nx0.a());
            if (interfaceC1446Nx0.h() == 256) {
                Re3.e(c5423k80, "JPEG image must have Exif.");
            }
            return new C3987em(interfaceC1446Nx0, c5423k80, interfaceC1446Nx0.h(), size, rect, c8157uL1.c, c8157uL1.e, interfaceC5909ly);
        }
        Re3.e(c5423k80, "JPEG image must have exif.");
        Size size2 = new Size(interfaceC1446Nx0.b(), interfaceC1446Nx0.a());
        int iB = c8157uL1.c - c5423k80.b();
        Size size3 = CE2.c(((iB % 360) + 360) % 360) ? new Size(size2.getHeight(), size2.getWidth()) : size2;
        Matrix matrixA = CE2.a(new RectF(0.0f, 0.0f, size2.getWidth(), size2.getHeight()), new RectF(0.0f, 0.0f, size3.getWidth(), size3.getHeight()), iB, false);
        RectF rectF = new RectF(c8157uL1.b);
        matrixA.mapRect(rectF);
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        int iB2 = c5423k80.b();
        Matrix matrix = new Matrix(c8157uL1.e);
        matrix.postConcat(matrixA);
        InterfaceC5909ly interfaceC5909ly2 = ((C6177my) interfaceC1446Nx0.p()).a;
        interfaceC1446Nx0.h();
        return new C3987em(interfaceC1446Nx0, c5423k80, interfaceC1446Nx0.h(), size3, rect2, iB2, matrix, interfaceC5909ly2);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00e9 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:13:0x0031, B:57:0x00e5, B:59:0x00e9, B:61:0x00ed, B:63:0x00f5, B:64:0x00fe), top: B:83:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0114  */
    /* JADX WARN: Code duplicated, block: B:79:0x011a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Enum g(Context context, long j, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        C2067Tw1 c2067Tw1;
        InterfaceC4414gN interfaceC4414gN;
        InterfaceC4414gN interfaceC4414gN2;
        Object nu1;
        long j2;
        InterfaceC4414gN interfaceC4414gN3;
        GD0 gd0;
        InterfaceC4414gN interfaceC4414gN4;
        EnumC2379Ww1 enumC2379Ww1;
        WeakReference weakReference;
        OwnerFingerprintActivity ownerFingerprintActivity;
        if (interfaceC4174fU instanceof C2067Tw1) {
            c2067Tw1 = (C2067Tw1) interfaceC4174fU;
            int i = c2067Tw1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2067Tw1.X = i - Integer.MIN_VALUE;
            } else {
                c2067Tw1 = new C2067Tw1(this, interfaceC4174fU);
            }
        } else {
            c2067Tw1 = new C2067Tw1(this, interfaceC4174fU);
        }
        Object objQ = c2067Tw1.V;
        XU xu = XU.O;
        int i2 = c2067Tw1.X;
        EnumC2379Ww1 enumC2379Ww2 = EnumC2379Ww1.NOT_SHOWN;
        if (i2 == 0) {
            Gg3.i(objQ);
            C4682hN c4682hNA = Th3.a();
            C4682hN c4682hNA2 = Th3.a();
            OwnerFingerprintActivity.Q = c4682hNA;
            OwnerFingerprintActivity.R = c4682hNA2;
            try {
                try {
                    context.startActivity(new Intent(context, (Class<?>) OwnerFingerprintActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                    nu1 = UG2.a;
                } catch (Throwable th) {
                    th = th;
                    interfaceC4414gN = c4682hNA;
                    interfaceC4414gN2 = c4682hNA2;
                    if (OwnerFingerprintActivity.Q == interfaceC4414gN) {
                        OwnerFingerprintActivity.Q = null;
                    }
                    if (OwnerFingerprintActivity.R == interfaceC4414gN2) {
                        OwnerFingerprintActivity.R = null;
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                nu1 = new NU1(th2);
            }
            if (!(!(nu1 instanceof NU1))) {
                if (OwnerFingerprintActivity.Q == c4682hNA) {
                    OwnerFingerprintActivity.Q = null;
                }
                if (OwnerFingerprintActivity.R == c4682hNA2) {
                    OwnerFingerprintActivity.R = null;
                }
                return enumC2379Ww2;
            }
            C2171Uw1 c2171Uw1 = new C2171Uw1(c4682hNA2, null);
            c2067Tw1.R = this;
            c2067Tw1.S = c4682hNA;
            c2067Tw1.T = c4682hNA2;
            j2 = j;
            c2067Tw1.U = j2;
            c2067Tw1.X = 1;
            Object objQ2 = AbstractC6885pb3.q(3000L, c2171Uw1, c2067Tw1);
            if (objQ2 == xu) {
                return xu;
            }
            interfaceC4414gN3 = c4682hNA;
            objQ = objQ2;
            gd0 = this;
            interfaceC4414gN4 = c4682hNA2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4414gN2 = c2067Tw1.T;
                interfaceC4414gN = c2067Tw1.S;
                try {
                    Gg3.i(objQ);
                    interfaceC4414gN2 = interfaceC4414gN2;
                    enumC2379Ww1 = (EnumC2379Ww1) objQ;
                    if (enumC2379Ww1 == null) {
                        weakReference = OwnerFingerprintActivity.S;
                        if (weakReference != null && (ownerFingerprintActivity = (OwnerFingerprintActivity) weakReference.get()) != null) {
                            ownerFingerprintActivity.runOnUiThread(new RunnableC1963Sw1(ownerFingerprintActivity, 0));
                        }
                        enumC2379Ww1 = EnumC2379Ww1.TIMEOUT;
                    }
                    if (OwnerFingerprintActivity.Q == interfaceC4414gN) {
                        OwnerFingerprintActivity.Q = null;
                    }
                    if (OwnerFingerprintActivity.R == interfaceC4414gN2) {
                        OwnerFingerprintActivity.R = null;
                    }
                    return enumC2379Ww1;
                } catch (Throwable th3) {
                    th = th3;
                    if (OwnerFingerprintActivity.Q == interfaceC4414gN) {
                        OwnerFingerprintActivity.Q = null;
                    }
                    if (OwnerFingerprintActivity.R == interfaceC4414gN2) {
                        OwnerFingerprintActivity.R = null;
                    }
                    throw th;
                }
            }
            j2 = c2067Tw1.U;
            interfaceC4414gN4 = c2067Tw1.T;
            interfaceC4414gN3 = c2067Tw1.S;
            gd0 = c2067Tw1.R;
            try {
                Gg3.i(objQ);
                interfaceC4414gN4 = interfaceC4414gN4;
            } catch (Throwable th4) {
                th = th4;
                interfaceC4414gN2 = interfaceC4414gN4;
                interfaceC4414gN = interfaceC4414gN3;
                if (OwnerFingerprintActivity.Q == interfaceC4414gN) {
                    OwnerFingerprintActivity.Q = null;
                }
                if (OwnerFingerprintActivity.R == interfaceC4414gN2) {
                    OwnerFingerprintActivity.R = null;
                }
                throw th;
            }
        }
        if (objQ == null && !((C5181jE0) interfaceC4414gN3).h0()) {
            if (OwnerFingerprintActivity.Q == interfaceC4414gN3) {
                OwnerFingerprintActivity.Q = null;
            }
            if (OwnerFingerprintActivity.R == interfaceC4414gN4) {
                OwnerFingerprintActivity.R = null;
            }
            return enumC2379Ww2;
        }
        C2275Vw1 c2275Vw1 = new C2275Vw1(interfaceC4414gN3, null);
        c2067Tw1.R = gd0;
        c2067Tw1.S = interfaceC4414gN3;
        c2067Tw1.T = interfaceC4414gN4;
        c2067Tw1.X = 2;
        objQ = AbstractC6885pb3.q(j2, c2275Vw1, c2067Tw1);
        if (objQ == xu) {
            return xu;
        }
        interfaceC4414gN2 = interfaceC4414gN4;
        interfaceC4414gN = interfaceC4414gN3;
        enumC2379Ww1 = (EnumC2379Ww1) objQ;
        if (enumC2379Ww1 == null) {
            weakReference = OwnerFingerprintActivity.S;
            if (weakReference != null) {
                ownerFingerprintActivity.runOnUiThread(new RunnableC1963Sw1(ownerFingerprintActivity, 0));
            }
            enumC2379Ww1 = EnumC2379Ww1.TIMEOUT;
        }
        if (OwnerFingerprintActivity.Q == interfaceC4414gN) {
            OwnerFingerprintActivity.Q = null;
        }
        if (OwnerFingerprintActivity.R == interfaceC4414gN2) {
            OwnerFingerprintActivity.R = null;
        }
        return enumC2379Ww1;
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        switch (this.O) {
            case TYPE_SINT32_VALUE:
                return new C5305jh1();
            default:
                return new C6536oI(0);
        }
    }

    public C4503gh1 m(Context context) {
        C4503gh1 c4503gh1 = C4503gh1.j;
        if (c4503gh1 == null) {
            synchronized (this) {
                c4503gh1 = C4503gh1.j;
                if (c4503gh1 == null) {
                    c4503gh1 = new C4503gh1(context.getApplicationContext(), 0);
                    C4503gh1.j = c4503gh1;
                }
            }
        }
        return c4503gh1;
    }

    @Override // defpackage.E92
    public AbstractC2959aw1 n(long j, EnumC8144uI0 enumC8144uI0, GY gy) {
        return new C2583Yv1(Mf3.b(0L, j));
    }

    public C9261yT1 o(Context context) {
        C9261yT1 c9261yT1 = C9261yT1.g;
        if (c9261yT1 == null) {
            synchronized (this) {
                c9261yT1 = C9261yT1.g;
                if (c9261yT1 == null) {
                    c9261yT1 = new C9261yT1(context.getApplicationContext());
                    C9261yT1.g = c9261yT1;
                }
            }
        }
        return c9261yT1;
    }

    public C5281jc2 p(Context context) {
        C5281jc2 c5281jc2 = C5281jc2.i;
        if (c5281jc2 == null) {
            synchronized (this) {
                c5281jc2 = C5281jc2.i;
                if (c5281jc2 == null) {
                    c5281jc2 = new C5281jc2(context.getApplicationContext());
                    C5281jc2.i = c5281jc2;
                }
            }
        }
        return c5281jc2;
    }

    public C3487cu2 q(Context context) {
        C3487cu2 c3487cu2 = C3487cu2.o;
        if (c3487cu2 == null) {
            synchronized (this) {
                c3487cu2 = C3487cu2.o;
                if (c3487cu2 == null) {
                    c3487cu2 = new C3487cu2(context);
                    C3487cu2.o = c3487cu2;
                }
            }
        }
        return c3487cu2;
    }

    public FD2 r(Context context) {
        FD2 fd2 = FD2.e;
        if (fd2 == null) {
            synchronized (this) {
                fd2 = FD2.e;
                if (fd2 == null) {
                    fd2 = new FD2(context.getApplicationContext());
                    FD2.e = fd2;
                }
            }
        }
        return fd2;
    }

    public String toString() {
        switch (this.O) {
            case 9:
                return "RectangleShape";
            case TYPE_UINT32_VALUE:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC2467Xs1
    public void x(Exception exc) {
    }
}
