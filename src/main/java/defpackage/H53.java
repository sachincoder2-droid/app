package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.lang.reflect.Method;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes2.dex */
public final class H53 implements EN, OU, InterfaceC1484Og2, InterfaceC6916pi, InterfaceC1641Pu {
    public static volatile C7622sL2 a0;
    public static volatile boolean b0;
    public static int c0;
    public static int d0;
    public final /* synthetic */ int O;
    public static final H53 P = new H53(2);
    public static final H53 Q = new H53(4);
    public static final H53 R = new H53(5);
    public static final H53 S = new H53(6);
    public static final /* synthetic */ H53 T = new H53(7);
    public static final H53 U = new H53(9);
    public static final H53 V = new H53(10);
    public static final H53 W = new H53(11);
    public static final H53 X = new H53(12);
    public static final H53 Y = new H53(13);
    public static final H53 Z = new H53(15);
    public static final C8734wV2 e0 = new C8734wV2();
    public static final H53 f0 = new H53(17);

    public /* synthetic */ H53(int i) {
        this.O = i;
    }

    public static final String d(String str) {
        Object nu1;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("error");
            nu1 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("message") : null;
            if (nu1 == null) {
                nu1 = "";
            }
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        CharSequence charSequenceP0 = (CharSequence) (nu1 instanceof NU1 ? "" : nu1);
        if (AbstractC8011tn2.o(charSequenceP0)) {
            charSequenceP0 = AbstractC5868ln2.p0(200, str);
        }
        return (String) charSequenceP0;
    }

    public static final boolean e() {
        Class cls = C6608oa.n1;
        try {
            if (C6608oa.n1 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C6608oa.n1 = cls2;
                C6608oa.o1 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C6608oa.o1;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String f(int i, int i2, String str, int i3, String str2, boolean z, int i4) {
        String str3;
        String str4;
        String str5;
        String str6;
        if ((i4 & 4) != 0) {
            str = "";
        }
        if ((i4 & 8) != 0) {
            i3 = 0;
        }
        if ((i4 & 16) != 0) {
            str2 = "";
        }
        if ((i4 & 32) != 0) {
            z = false;
        }
        String strG = AbstractC0094Ax.g(str2, 160);
        String strE = AbstractC8011tn2.o(strG) ? "" : AbstractC6079mb1.e(" Unhone bola: ", strG, ".");
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.o(string)) {
            string = "wo cheez";
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            switch (AbstractC0094Ax.C(i2)) {
                case 0:
                    return "Todoist tak pahunch hi nahi payi — internet check kar lo. Token bilkul theek hai.";
                case 1:
                    return "Todoist ka token kaam nahi kar raha — lagta hai revoke ho gaya. Settings > Connectors > Todoist me naya API token daal do.";
                case 2:
                    return "Todoist ne is token ko mana kar diya — Todoist Settings > Integrations se naya API token banao aur Settings > Connectors me daalo.";
                case 3:
                    if (!z) {
                        return "Todoist ki API badal gayi lagti hai (server ne 404 diya) — Maya ka update chahiye. Tumhara token theek hai.";
                    }
                    str3 = "' Todoist me nahi mila — id purani ho sakti hai, todoist_list_tasks se dobara le lo.";
                    return AbstractC6079mb1.e("'", string, str3);
                case 4:
                    return "Todoist ne thodi der ke liye rok diya (bahut requests) — 1-2 minute baad try karo.";
                case 5:
                    str4 = "Todoist ne ye request mana kar di.";
                    return AbstractC1329Mu.h(str4, strE);
                case 6:
                    str5 = "Todoist ke server pe dikkat hai (error ";
                    return AbstractC1329Mu.g(str5, i3, ") — thodi der me theek ho jayega.");
                case 7:
                    str6 = "Todoist se error ";
                    return AbstractC6079mb1.c(i3, str6, " aaya.", strE);
                default:
                    throw new C6288nN();
            }
        }
        if (iC == 1) {
            switch (AbstractC0094Ax.C(i2)) {
                case 0:
                    return "Notion tak pahunch hi nahi payi — internet check kar lo. Integration theek hai.";
                case 1:
                    return "Notion ka integration secret kaam nahi kar raha — Settings > Connectors me Notion dobara link kar do.";
                case 2:
                    return "Notion ne mana kar diya — us page me ... (top-right) > Connections > Maya wala integration add karo, tabhi main use chhu sakti hoon.";
                case 3:
                    str3 = "' Notion me nahi mila — ya id galat hai, ya page Maya ke integration ke saath share nahi hai (page > ... > Connections > Maya).";
                    return AbstractC6079mb1.e("'", string, str3);
                case 4:
                    return "Notion ne rate limit laga di — thodi der me phir try karti hoon.";
                case 5:
                    str4 = "Notion ne ye request hi mana kar di.";
                    return AbstractC1329Mu.h(str4, strE);
                case 6:
                    str5 = "Notion ke server pe dikkat hai (error ";
                    return AbstractC1329Mu.g(str5, i3, ") — thodi der me theek ho jayega.");
                case 7:
                    str6 = "Notion se error ";
                    return AbstractC6079mb1.c(i3, str6, " aaya.", strE);
                default:
                    throw new C6288nN();
            }
        }
        if (iC != 2) {
            if (iC != 3) {
                throw new C6288nN();
            }
            switch (AbstractC0094Ax.C(i2)) {
                case 0:
                    return "Maps tak pahunch hi nahi payi — internet check kar lo. Key theek hai.";
                case 1:
                case 2:
                    return "Maps ne key mana kar di — Cloud Console me Places API enable hai aur key ki restrictions sahi hain, ye check karo.";
                case 3:
                case 5:
                    str4 = "Maps ye search samajh nahi paaya.";
                    return AbstractC1329Mu.h(str4, strE);
                case 4:
                    return "Aaj ka Maps quota khatam ho gaya — list nahi bana paungi, map khol rahi hoon.";
                case 6:
                    return AbstractC1329Mu.g("Maps ke server pe dikkat hai (error ", i3, ") — map khol rahi hoon.");
                case 7:
                    str6 = "Maps se error ";
                    return AbstractC6079mb1.c(i3, str6, " aaya.", strE);
                default:
                    throw new C6288nN();
            }
        }
        switch (AbstractC0094Ax.C(i2)) {
            case 0:
                return "Telegram tak pahunch hi nahi payi — internet check kar lo. Bot token theek hai.";
            case 1:
                return "Bot token galat ya revoke ho gaya — @BotFather se naya lo aur Settings > Connectors > Telegram me daalo.";
            case 2:
                return "Bot is chat me bhej nahi sakta — Telegram me apne bot ko ek message bhejo (group me add karo), phir Settings > Connectors > Telegram me 'Detect chat' dabao.";
            case 3:
                return "Bot token galat lag raha hai (Telegram ne 404 diya) — @BotFather se dobara copy karke Settings > Connectors > Telegram me daalo.";
            case 4:
                return "Telegram ne bahut messages ki wajah se thodi der rok diya — ek minute baad bhejti hoon.";
            case 5:
                str4 = "Telegram ne ye message mana kar diya.";
                return AbstractC1329Mu.h(str4, strE);
            case 6:
                str5 = "Telegram ke server pe dikkat hai (error ";
                return AbstractC1329Mu.g(str5, i3, ") — thodi der me theek ho jayega.");
            case 7:
                str6 = "Telegram se error ";
                return AbstractC6079mb1.c(i3, str6, " aaya.", strE);
            default:
                throw new C6288nN();
        }
    }

    public static String p(long j, TimeZone timeZone) {
        int offset = timeZone.getOffset(j);
        char c = offset < 0 ? '-' : '+';
        int iAbs = Math.abs(offset) / 60000;
        return String.format(Locale.ENGLISH, "UTC" + c + "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iAbs / 60), Integer.valueOf(iAbs % 60)}, 2));
    }

    public static List q(List list, long j, Set set) {
        return Z42.n(new HE2(Z42.m(new C1187Lk0(1, Z42.f(new HE2(Z42.f(Z42.f(new C0554Fi(list, 1), new C4395gI0(set, 5)), new C1873Sa(20, j)), new C1873Sa(21, j)), C2288Vz2.e0), new C4861i22(new O92(15), 8)), 6), C2288Vz2.f0));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static EnumC4438gT t(String str) {
        Object next;
        String lowerCase = AbstractC5868ln2.s0(str).toString().toLowerCase(Locale.ROOT);
        C5954m70 c5954m70 = EnumC4438gT.a0;
        C2974b0 c2974b0K = AbstractC0707Gu0.k(c5954m70, c5954m70);
        do {
            if (!c2974b0K.hasNext()) {
                next = null;
                break;
            }
            next = c2974b0K.next();
        } while (!AbstractC2894ag3.b(((EnumC4438gT) next).O, lowerCase));
        EnumC4438gT enumC4438gT = (EnumC4438gT) next;
        if (enumC4438gT != null) {
            return enumC4438gT;
        }
        switch (lowerCase.hashCode()) {
            case -1915337152:
                if (!lowerCase.equals("whatsapp status")) {
                    return null;
                }
                return EnumC4438gT.V;
            case -1619297140:
                if (!lowerCase.equals("linked in")) {
                    return null;
                }
                return EnumC4438gT.T;
            case -916346253:
                if (!lowerCase.equals("twitter")) {
                    return null;
                }
                return EnumC4438gT.U;
            case -903148681:
                if (!lowerCase.equals("shorts")) {
                    return null;
                }
                return EnumC4438gT.W;
            case -217969900:
                if (!lowerCase.equals("youtube shorts")) {
                    return null;
                }
                return EnumC4438gT.W;
            case 3260:
                if (!lowerCase.equals("fb")) {
                    return null;
                }
                return EnumC4438gT.S;
            case 3358:
                if (!lowerCase.equals("ig")) {
                    return null;
                }
                return EnumC4438gT.R;
            case 3786:
                if (!lowerCase.equals("wa")) {
                    return null;
                }
                return EnumC4438gT.V;
            case 3867:
                if (!lowerCase.equals("yt")) {
                    return null;
                }
                return EnumC4438gT.W;
            case 117588:
                if (!lowerCase.equals("web")) {
                    return null;
                }
                return EnumC4438gT.X;
            case 3026850:
                if (!lowerCase.equals("blog")) {
                    return null;
                }
                return EnumC4438gT.X;
            case 3343799:
                if (!lowerCase.equals("mail")) {
                    return null;
                }
                return EnumC4438gT.Y;
            case 3347973:
                if (!lowerCase.equals("meta")) {
                    return null;
                }
                return EnumC4438gT.S;
            case 3530567:
                if (!lowerCase.equals("site")) {
                    return null;
                }
                return EnumC4438gT.X;
            case 98466462:
                if (!lowerCase.equals("gmail")) {
                    return null;
                }
                return EnumC4438gT.Y;
            case 100360923:
                if (!lowerCase.equals("insta")) {
                    return null;
                }
                return EnumC4438gT.R;
            case 108390809:
                if (!lowerCase.equals("reels")) {
                    return null;
                }
                return EnumC4438gT.R;
            case 110773873:
                if (!lowerCase.equals("tweet")) {
                    return null;
                }
                return EnumC4438gT.U;
            case 112291595:
                if (!lowerCase.equals("x.com")) {
                    return null;
                }
                return EnumC4438gT.U;
            case 177085007:
                if (!lowerCase.equals("linkdin")) {
                    return null;
                }
                return EnumC4438gT.T;
            case 1102578873:
                if (!lowerCase.equals("newsletter")) {
                    return null;
                }
                return EnumC4438gT.Y;
            case 1673394091:
                if (!lowerCase.equals("instagram reels")) {
                    return null;
                }
                return EnumC4438gT.R;
            default:
                return null;
        }
    }

    public static String v(long j) {
        TimeZone timeZone = TimeZone.getDefault();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEEE, dd MMM yyyy, hh:mm a", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(timeZone);
        String strY = y(j, timeZone);
        return AbstractC1258Mc0.k(NK.e(j, simpleDateFormat), strY.length() == 0 ? "" : " ".concat(strY), " (", p(j, timeZone), ")");
    }

    public static AbstractC4495gf3 w(Context context, AH2 ah2) {
        byte[] bArrCopyOf;
        AbstractC4495gf3 c7492rs;
        S72 s72D = S72.g.d(context);
        String strD = s72D.D("agentic_llm_key_wrapped");
        if (strD == null) {
            strD = "";
        }
        int length = strD.length();
        C7760ss c7760ss = C7760ss.a;
        C8296us c8296us = C8296us.a;
        if (length == 0) {
            String strD2 = s72D.D("agentic_llm_api_key");
            return (strD2 != null ? strD2 : "").length() > 0 ? c8296us : c7760ss;
        }
        C9431z6 c9431z6 = null;
        C9214yH2 c9214yH2 = ah2 instanceof C9214yH2 ? (C9214yH2) ah2 : null;
        C7606sH2 c7606sH2 = c9214yH2 != null ? c9214yH2.a : null;
        if (AbstractC8011tn2.o(strD)) {
            return c7760ss;
        }
        if (c7606sH2 != null) {
            if (c7606sH2.f) {
                bArrCopyOf = null;
            } else {
                byte[] bArr = c7606sH2.c;
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            }
            if (bArrCopyOf != null) {
                AbstractC8136uG0 abstractC8136uG0C = AbstractC8404vG0.c(strD, bArrCopyOf);
                if (abstractC8136uG0C instanceof C7868tG0) {
                    Iterator it = c7606sH2.e().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            c9431z6 = new C9431z6(abstractC8136uG0C, false);
                            break;
                        }
                        AbstractC8136uG0 abstractC8136uG0C2 = AbstractC8404vG0.c(strD, (byte[]) it.next());
                        if (abstractC8136uG0C2 instanceof C7600sG0) {
                            c9431z6 = new C9431z6(abstractC8136uG0C2, true);
                            break;
                        }
                    }
                } else {
                    c9431z6 = new C9431z6(abstractC8136uG0C, false);
                }
            }
            if (c9431z6 != null) {
                AbstractC8136uG0 abstractC8136uG0 = (AbstractC8136uG0) c9431z6.b;
                if (abstractC8136uG0 instanceof C7600sG0) {
                    C7600sG0 c7600sG0 = (C7600sG0) abstractC8136uG0;
                    if (AbstractC8011tn2.o(c7600sG0.a)) {
                        return new C7492rs(C7332rG0.b);
                    }
                    c7492rs = new C8028ts(c7600sG0.a);
                } else {
                    c7492rs = new C7492rs(abstractC8136uG0);
                }
                return c7492rs;
            }
        }
        return c8296us;
    }

    public static String y(long j, TimeZone timeZone) {
        String displayName = timeZone.getDisplayName(timeZone.inDaylightTime(new Date(j)), 0, Locale.ENGLISH);
        if (displayName == null) {
            displayName = "";
        }
        if (displayName.length() == 0 || AbstractC8011tn2.u(displayName, "GMT", false) || AbstractC8011tn2.u(displayName, "UTC", false)) {
            return "";
        }
        for (int i = 0; i < displayName.length(); i++) {
            if (!Character.isLetter(displayName.charAt(i))) {
                return "";
            }
        }
        int length = displayName.length();
        return (2 > length || length >= 6) ? "" : displayName;
    }

    public void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(1341526411);
        if ((i & 1) == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            A03.e(c7639sQ, new C9601zj0(context, null), UG2.a);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7550s5(this, i, 8);
        }
    }

    @Override // defpackage.InterfaceC1484Og2
    public boolean c(Object obj, Object obj2) {
        return AbstractC2894ag3.b(obj, obj2);
    }

    @Override // defpackage.InterfaceC1641Pu
    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public void g(InterfaceC4343g60 interfaceC4343g60) {
        interfaceC4343g60.b(C5431k93.class, C4872i43.a);
        interfaceC4343g60.b(Ob3.class, E63.a);
        interfaceC4343g60.b(AbstractC6235n93.class, C5406k43.a);
        interfaceC4343g60.b(B93.class, C6478o43.a);
        interfaceC4343g60.b(AbstractC8646w93.class, C5942m43.a);
        interfaceC4343g60.b(AbstractC9450z93.class, C7014q43.a);
        interfaceC4343g60.b(AbstractC4088f83.class, C7544s33.a);
        interfaceC4343g60.b(AbstractC3553d83.class, C7009q33.a);
        interfaceC4343g60.b(N83.class, V33.a);
        interfaceC4343g60.b(AbstractC9028xb3.class, C6220n63.a);
        interfaceC4343g60.b(AbstractC3018b83.class, C6473o33.a);
        interfaceC4343g60.b(Y73.class, C5937m33.a);
        interfaceC4343g60.b(X93.class, J43.a);
        interfaceC4343g60.b(Cc3.class, L33.a);
        interfaceC4343g60.b(G83.class, Q33.a);
        interfaceC4343g60.b(AbstractC9445z83.class, K33.a);
        interfaceC4343g60.b(Z93.class, L43.a);
        interfaceC4343g60.b(AbstractC7420rb3.class, C4614h63.a);
        interfaceC4343g60.b(AbstractC7956tb3.class, C5148j63.a);
        interfaceC4343g60.b(AbstractC6885pb3.class, C4078f63.a);
        interfaceC4343g60.b(L93.class, C8889x43.a);
        interfaceC4343g60.b(Ac3.class, I23.a);
        interfaceC4343g60.b(O93.class, C9157y43.a);
        interfaceC4343g60.b(AbstractC7951ta3.class, Z43.a);
        interfaceC4343g60.b(Aa3.class, C4877i53.a);
        interfaceC4343g60.b(AbstractC9291ya3.class, C4073f53.a);
        interfaceC4343g60.b(AbstractC8755wa3.class, C3270c53.a);
        interfaceC4343g60.b(Va3.class, C53.a);
        interfaceC4343g60.b(Xa3.class, E53.a);
        interfaceC4343g60.b(AbstractC3137bb3.class, M53.a);
        interfaceC4343g60.b(Za3.class, J53.a);
        interfaceC4343g60.b(J93.class, C8621w43.a);
        interfaceC4343g60.b(AbstractC3672db3.class, O53.a);
        interfaceC4343g60.b(AbstractC4207fb3.class, R53.a);
        interfaceC4343g60.b(AbstractC4743hb3.class, U53.a);
        interfaceC4343g60.b(AbstractC5277jb3.class, W53.a);
        interfaceC4343g60.b(AbstractC6349nb3.class, Z53.a);
        interfaceC4343g60.b(AbstractC5813lb3.class, C3275c63.a);
        interfaceC4343g60.b(Ta3.class, C7286r53.a);
        interfaceC4343g60.b(AbstractC2755a93.class, C3800e43.a);
        interfaceC4343g60.b(Pa3.class, C8894x53.a);
        interfaceC4343g60.b(C9550zY2.class, C8090u53.a);
        interfaceC4343g60.b(Ra3.class, A53.a);
        interfaceC4343g60.b(AbstractC8492vb3.class, C5684l63.a);
        interfaceC4343g60.b(AbstractC2874ac3.class, C2745a73.a);
        interfaceC4343g60.b(AbstractC9172y73.class, T23.a);
        interfaceC4343g60.b(AbstractC7832t73.class, R23.a);
        interfaceC4343g60.b(AbstractC7296r73.class, Q23.a);
        interfaceC4343g60.b(AbstractC8368v73.class, S23.a);
        interfaceC4343g60.b(D73.class, W23.a);
        interfaceC4343g60.b(A73.class, U23.a);
        interfaceC4343g60.b(F73.class, Y23.a);
        interfaceC4343g60.b(I73.class, Z23.a);
        interfaceC4343g60.b(K73.class, C2725a33.a);
        interfaceC4343g60.b(N73.class, C3260c33.a);
        interfaceC4343g60.b(P73.class, C3795e33.a);
        interfaceC4343g60.b(AbstractC7534s13.class, C23.a);
        interfaceC4343g60.b(AbstractC8606w13.class, G23.a);
        interfaceC4343g60.b(AbstractC8070u13.class, E23.a);
        interfaceC4343g60.b(W83.class, C2998b43.a);
        interfaceC4343g60.b(AbstractC4624h83.class, C8348v33.a);
        interfaceC4343g60.b(AbstractC6726p03.class, A13.a);
        interfaceC4343g60.b(AbstractC6190n03.class, C13.a);
        interfaceC4343g60.b(AbstractC8373v83.class, D33.a);
        interfaceC4343g60.b(AbstractC7797t03.class, E13.a);
        interfaceC4343g60.b(AbstractC7529s03.class, G13.a);
        interfaceC4343g60.b(G03.class, V13.a);
        interfaceC4343g60.b(E03.class, X13.a);
        interfaceC4343g60.b(AbstractC9137y03.class, H13.a);
        interfaceC4343g60.b(AbstractC8333v03.class, I13.a);
        interfaceC4343g60.b(Y03.class, C4058f23.a);
        interfaceC4343g60.b(X03.class, C4594h23.a);
        interfaceC4343g60.b(AbstractC4053f13.class, C5664l23.a);
        interfaceC4343g60.b(AbstractC3518d13.class, C5932m23.a);
        interfaceC4343g60.b(AbstractC6731p13.class, C9147y23.a);
        interfaceC4343g60.b(AbstractC5927m13.class, A23.a);
        interfaceC4343g60.b(G9.class, C6736p23.a);
        interfaceC4343g60.b(AbstractC4321g13.class, C7271r23.a);
        interfaceC4343g60.b(AbstractC5659l13.class, C7807t23.a);
        interfaceC4343g60.b(AbstractC4857i13.class, C8343v23.a);
        interfaceC4343g60.b(AbstractC7158qc3.class, C7559s63.a);
        interfaceC4343g60.b(AbstractC3409cc3.class, C8616w33.a);
        interfaceC4343g60.b(AbstractC5550kc3.class, C8353v43.a);
        interfaceC4343g60.b(AbstractC5016ic3.class, C8085u43.a);
        interfaceC4343g60.b(AbstractC3944ec3.class, N33.a);
        interfaceC4343g60.b(AbstractC6622oc3.class, C7024q63.a);
        interfaceC4343g60.b(AbstractC6086mc3.class, C6488o63.a);
        interfaceC4343g60.b(AbstractC7693sc3.class, C8095u63.a);
        interfaceC4343g60.b(AbstractC4480gc3.class, X33.a);
        interfaceC4343g60.b(AbstractC9301yc3.class, C3815e73.a);
        interfaceC4343g60.b(AbstractC8765wc3.class, C4619h73.a);
        interfaceC4343g60.b(AbstractC8229uc3.class, C3280c73.a);
        interfaceC4343g60.b(AbstractC9564zb3.class, C8899x63.a);
        interfaceC4343g60.b(U83.class, Z33.a);
        interfaceC4343g60.b(AbstractC3558d93.class, C4336g43.a);
        interfaceC4343g60.b(AbstractC6761p73.class, K23.a);
        interfaceC4343g60.b(I83.class, S33.a);
        interfaceC4343g60.b(Y83.class, C3265c43.a);
        interfaceC4343g60.b(AbstractC8909x83.class, F33.a);
        interfaceC4343g60.b(I2.class, C9152y33.a);
        interfaceC4343g60.b(AbstractC7301r83.class, A33.a);
        interfaceC4343g60.b(AbstractC6230n83.class, C8884x33.a);
        interfaceC4343g60.b(AbstractC7837t83.class, B33.a);
        interfaceC4343g60.b(G93.class, C7817t43.a);
        interfaceC4343g60.b(E93.class, C7549s43.a);
        interfaceC4343g60.b(AbstractC5386k03.class, C9142y13.a);
        interfaceC4343g60.b(Ub3.class, N63.a);
        interfaceC4343g60.b(Yb3.class, T63.a);
        interfaceC4343g60.b(Wb3.class, Q63.a);
        interfaceC4343g60.b(AbstractC5957m73.class, H23.a);
        interfaceC4343g60.b(W73.class, C5401k33.a);
        interfaceC4343g60.b(U73.class, C4867i33.a);
        interfaceC4343g60.b(R73.class, C4331g33.a);
        interfaceC4343g60.b(Q93.class, E43.a);
        interfaceC4343g60.b(V93.class, H43.a);
        interfaceC4343g60.b(T93.class, G43.a);
        interfaceC4343g60.b(D03.class, S13.a);
        interfaceC4343g60.b(A03.class, T13.a);
        interfaceC4343g60.b(AbstractC3399ca3.class, N43.a);
        interfaceC4343g60.b(AbstractC5272ja3.class, T43.a);
        interfaceC4343g60.b(AbstractC3934ea3.class, P43.a);
        interfaceC4343g60.b(AbstractC4738ha3.class, R43.a);
        interfaceC4343g60.b(S03.class, Y13.a);
        interfaceC4343g60.b(R03.class, Z13.a);
        interfaceC4343g60.b(Db3.class, C63.a);
        interfaceC4343g60.b(Bb3.class, C9435z63.a);
        interfaceC4343g60.b(Qb3.class, H63.a);
        interfaceC4343g60.b(Sb3.class, K63.a);
        interfaceC4343g60.b(Ca3.class, C5679l53.a);
        interfaceC4343g60.b(Ma3.class, C6751p53.a);
        interfaceC4343g60.b(Ea3.class, C5947m53.a);
        interfaceC4343g60.b(Ka3.class, C6215n53.a);
        interfaceC4343g60.b(AbstractC2983b13.class, C5128j23.a);
        interfaceC4343g60.b(Z03.class, C5396k23.a);
        interfaceC4343g60.b(L83.class, U33.a);
        interfaceC4343g60.b(B83.class, O33.a);
        interfaceC4343g60.b(AbstractC5808la3.class, U43.a);
        interfaceC4343g60.b(AbstractC7148qa3.class, X43.a);
        interfaceC4343g60.b(AbstractC6612oa3.class, W43.a);
        interfaceC4343g60.b(V03.class, C2720a23.a);
        interfaceC4343g60.b(T03.class, C3255c23.a);
    }

    @Override // defpackage.EN
    public Object h(C8890x5 c8890x5) {
        return AbstractC5421k73.b((Executor) c8890x5.h(new C3345cN1(InterfaceC6941po.class, Executor.class)));
    }

    public C2772aE i(Context context) {
        C2772aE c2772aE = C2772aE.l;
        if (c2772aE == null) {
            synchronized (this) {
                c2772aE = C2772aE.l;
                if (c2772aE == null) {
                    c2772aE = new C2772aE(context.getApplicationContext());
                    C2772aE.l = c2772aE;
                }
            }
        }
        return c2772aE;
    }

    @Override // defpackage.InterfaceC6916pi
    public void j(GY gy, int i, int[] iArr, EnumC8144uI0 enumC8144uI0, int[] iArr2) {
        AbstractC8255ui.c(i, iArr, iArr2, false);
    }

    public LJ k(Context context) {
        LJ lj = LJ.d;
        if (lj == null) {
            synchronized (this) {
                lj = LJ.d;
                if (lj == null) {
                    lj = new LJ(new File(context.getApplicationContext().getFilesDir(), "code_memory.json"));
                    LJ.d = lj;
                }
            }
        }
        return lj;
    }

    public C8097u70 l(Context context) {
        C8097u70 c8097u70 = C8097u70.c;
        if (c8097u70 == null) {
            synchronized (this) {
                c8097u70 = C8097u70.c;
                if (c8097u70 == null) {
                    c8097u70 = new C8097u70(context.getApplicationContext(), 0);
                    C8097u70.c = c8097u70;
                }
            }
        }
        return c8097u70;
    }

    public C0835Ia0 m(Context context) {
        C0835Ia0 c0835Ia0 = C0835Ia0.c;
        if (c0835Ia0 == null) {
            synchronized (this) {
                c0835Ia0 = C0835Ia0.c;
                if (c0835Ia0 == null) {
                    c0835Ia0 = new C0835Ia0(context.getApplicationContext().getSharedPreferences("maya_face_lock", 0));
                    C0835Ia0.c = c0835Ia0;
                }
            }
        }
        return c0835Ia0;
    }

    public C7398rW2 n(Context context) {
        C7398rW2 c7398rW2 = C7398rW2.W;
        if (c7398rW2 == null) {
            synchronized (this) {
                c7398rW2 = C7398rW2.W;
                if (c7398rW2 == null) {
                    c7398rW2 = new C7398rW2(context.getApplicationContext(), 3);
                    C7398rW2.W = c7398rW2;
                }
            }
        }
        return c7398rW2;
    }

    public synchronized void o(Context context, C7606sH2 c7606sH2) {
        String str;
        S72 s72D = S72.g.d(context);
        String strD = s72D.D("agentic_llm_api_key");
        if (strD == null) {
            strD = "";
        }
        if (strD.length() == 0) {
            return;
        }
        C7225qs c7225qsX = C8770wd3.X(strD, c7606sH2, new SecureRandom());
        if (c7225qsX == null) {
            AbstractC3806e6.c("AGENTIC key migration skipped: the sealed copy did not verify - plaintext kept for the next unlock");
            return;
        }
        boolean zF = s72D.F(c7225qsX.a, c7225qsX.b);
        File file = AbstractC3806e6.a;
        if (zF) {
            str = "AGENTIC key migrated: sealed under kid=" + c7606sH2.h + ", plaintext erased";
        } else {
            str = "AGENTIC key migration failed to write - plaintext kept for the next unlock";
        }
        AbstractC3806e6.c(str);
    }

    public C3179bk1 r(C3349cO1 c3349cO1) throws C4178fV {
        byte[] bArr;
        try {
            C4404gK1 c4404gK1R = C4404gK1.r(new C0598Ft(c3349cO1, 1));
            C3179bk1 c3179bk1B = Te3.b(new AbstractC3333cK1[0]);
            for (Map.Entry entry : c4404gK1R.p().entrySet()) {
                String str = (String) entry.getKey();
                C5474kK1 c5474kK1 = (C5474kK1) entry.getValue();
                int iF = c5474kK1.F();
                switch (iF == 0 ? -1 : AbstractC5742lK1.a[AbstractC0094Ax.C(iF)]) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                        throw new C4178fV("Value case is null.", null);
                    case 0:
                    default:
                        throw new C6288nN();
                    case 1:
                        c3179bk1B.e(new C3066bK1(str), Boolean.valueOf(c5474kK1.w()));
                        break;
                    case 2:
                        c3179bk1B.e(new C3066bK1(str), Float.valueOf(c5474kK1.A()));
                        break;
                    case 3:
                        c3179bk1B.e(new C3066bK1(str), Double.valueOf(c5474kK1.z()));
                        break;
                    case 4:
                        c3179bk1B.e(new C3066bK1(str), Integer.valueOf(c5474kK1.B()));
                        break;
                    case 5:
                        c3179bk1B.e(new C3066bK1(str), Long.valueOf(c5474kK1.C()));
                        break;
                    case 6:
                        c3179bk1B.e(new C3066bK1(str), c5474kK1.D());
                        break;
                    case 7:
                        c3179bk1B.e(new C3066bK1(str), AbstractC6552oM.t0(c5474kK1.E().q()));
                        break;
                    case 8:
                        C3066bK1 c3066bK1 = new C3066bK1(str);
                        C1745Qu c1745QuX = c5474kK1.x();
                        int size = c1745QuX.size();
                        if (size == 0) {
                            bArr = AbstractC7049qC0.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            c1745QuX.g(size, bArr2);
                            bArr = bArr2;
                        }
                        c3179bk1B.e(c3066bK1, bArr);
                        break;
                    case 9:
                        throw new C4178fV("Value not set.", null);
                }
            }
            return new C3179bk1(new LinkedHashMap(c3179bk1B.a()), true);
        } catch (C9196yD0 e) {
            throw new C4178fV("Unable to parse preferences proto.", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    public Object s(N60 n60, S60 s60, Object obj, String str, String str2, long j, long j2, InterfaceC4174fU interfaceC4174fU) {
        C7223qr1 c7223qr1;
        S60 s61;
        Object objJ;
        if (interfaceC4174fU instanceof C7223qr1) {
            c7223qr1 = (C7223qr1) interfaceC4174fU;
            int i = c7223qr1.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c7223qr1.U = i - Integer.MIN_VALUE;
            } else {
                c7223qr1 = new C7223qr1(this, interfaceC4174fU);
            }
        } else {
            c7223qr1 = new C7223qr1(this, interfaceC4174fU);
        }
        C7223qr1 c7223qr2 = c7223qr1;
        Object obj2 = c7223qr2.S;
        XU xu = XU.O;
        int i2 = c7223qr2.U;
        if (i2 == 0) {
            Gg3.i(obj2);
            Map map = C5619ks1.a;
            InterfaceC5084is1 interfaceC5084is1E = C5619ks1.e(str, str2, s60.c());
            if (!(interfaceC5084is1E instanceof C4281fs1)) {
                if (interfaceC5084is1E.equals(C4817hs1.a)) {
                    return new C6687or1(0);
                }
                if (interfaceC5084is1E instanceof C4549gs1) {
                    return new C6687or1(((C4549gs1) interfaceC5084is1E).a.size());
                }
                throw new C6288nN();
            }
            ZW0 zw0 = new ZW0(8, (ArrayList) ((C4281fs1) interfaceC5084is1E).a);
            s61 = s60;
            c7223qr2.R = s61;
            c7223qr2.U = 1;
            objJ = ((C7345rJ1) n60).j(s60, obj, j, j2, zw0, c7223qr2);
            if (objJ == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S60 s62 = c7223qr2.R;
            Gg3.i(obj2);
            objJ = obj2;
            s61 = s62;
        }
        M60 m60 = (M60) objJ;
        if (AbstractC2894ag3.b(m60, J60.a)) {
            return C5615kr1.a;
        }
        if (m60 instanceof L60) {
            return new C5883lr1(((L60) m60).a);
        }
        if (!(m60 instanceof K60)) {
            throw new C6288nN();
        }
        C5911ly1 c5911ly1 = (C5911ly1) ((K60) m60).a;
        InterfaceC0041Aj2 interfaceC0041Aj2 = (InterfaceC0041Aj2) c5911ly1.O;
        byte[] bArr = (byte[]) c5911ly1.P;
        if (interfaceC0041Aj2 instanceof C9067xj2) {
            return new C6151mr1(((C9067xj2) interfaceC0041Aj2).a);
        }
        if (interfaceC0041Aj2 instanceof C8799wj2) {
            return new C6151mr1("cut");
        }
        if (bArr.length == 0) {
            return new C6687or1(0);
        }
        int i3 = s61.getEngine().d;
        C5347jr1 c5347jr1 = new C5347jr1();
        c5347jr1.a = bArr;
        c5347jr1.b = i3;
        return new C6419nr1(c5347jr1);
    }

    public String toString() {
        switch (this.O) {
            case TYPE_UINT32_VALUE:
                return "StructuralEqualityPolicy";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "AbsoluteArrangement#Right";
            default:
                return super.toString();
        }
    }

    public synchronized void u(Context context, C7606sH2 c7606sH2) {
        String str;
        String str2;
        try {
            S72 s72D = S72.g.d(context);
            String strD = s72D.D("agentic_llm_key_wrapped");
            if (strD == null) {
                strD = "";
            }
            if (strD.length() == 0) {
                return;
            }
            AbstractC4227ff3 abstractC4227ff3U = C8770wd3.U(strD, c7606sH2);
            if (!abstractC4227ff3U.equals(C6421ns.a)) {
                if (abstractC4227ff3U instanceof C6689os) {
                    boolean zF = s72D.F(((C6689os) abstractC4227ff3U).a.a, ((C6689os) abstractC4227ff3U).a.b);
                    File file = AbstractC3806e6.a;
                    if (zF) {
                        str2 = "AGENTIC key re-sealed after a secret rotation: was kid=" + AbstractC8404vG0.b(strD) + ", now kid=" + c7606sH2.h;
                    } else {
                        str2 = "AGENTIC key re-seal failed to write - the old blob still opens while the server offers the old secret";
                    }
                    AbstractC3806e6.c(str2);
                } else if (abstractC4227ff3U instanceof C6957ps) {
                    File file2 = AbstractC3806e6.a;
                    AbstractC8136uG0 abstractC8136uG0 = ((C6957ps) abstractC4227ff3U).a;
                    if (abstractC8136uG0 instanceof C7600sG0) {
                        str = "ok";
                    } else if (abstractC8136uG0.equals(C7868tG0.a)) {
                        str = "other_secret";
                    } else if (abstractC8136uG0.equals(C7332rG0.b)) {
                        str = "damaged";
                    } else {
                        if (!abstractC8136uG0.equals(C7332rG0.c)) {
                            throw new C6288nN();
                        }
                        str = "newer_format";
                    }
                    AbstractC3806e6.c("AGENTIC key does not open with this unlock (" + str + "): blob kid=" + AbstractC8404vG0.b(strD) + " unlock kid=" + c7606sH2.h + " prev=" + c7606sH2.e().size() + " - blob left untouched");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void x(Object obj, C3082bO1 c3082bO1) {
        AbstractC0979Jk0 abstractC0979Jk0A;
        Map mapA = ((C3179bk1) obj).a();
        C3868eK1 c3868eK1Q = C4404gK1.q();
        for (Map.Entry entry : mapA.entrySet()) {
            C3066bK1 c3066bK1 = (C3066bK1) entry.getKey();
            Object value = entry.getValue();
            String str = c3066bK1.a;
            if (value instanceof Boolean) {
                C5206jK1 c5206jK1G = C5474kK1.G();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                c5206jK1G.c();
                C5474kK1.t((C5474kK1) c5206jK1G.P, zBooleanValue);
                abstractC0979Jk0A = c5206jK1G.a();
            } else if (value instanceof Float) {
                C5206jK1 c5206jK1G2 = C5474kK1.G();
                float fFloatValue = ((Number) value).floatValue();
                c5206jK1G2.c();
                C5474kK1.u((C5474kK1) c5206jK1G2.P, fFloatValue);
                abstractC0979Jk0A = c5206jK1G2.a();
            } else if (value instanceof Double) {
                C5206jK1 c5206jK1G3 = C5474kK1.G();
                double dDoubleValue = ((Number) value).doubleValue();
                c5206jK1G3.c();
                C5474kK1.r((C5474kK1) c5206jK1G3.P, dDoubleValue);
                abstractC0979Jk0A = c5206jK1G3.a();
            } else if (value instanceof Integer) {
                C5206jK1 c5206jK1G4 = C5474kK1.G();
                int iIntValue = ((Number) value).intValue();
                c5206jK1G4.c();
                C5474kK1.v((C5474kK1) c5206jK1G4.P, iIntValue);
                abstractC0979Jk0A = c5206jK1G4.a();
            } else if (value instanceof Long) {
                C5206jK1 c5206jK1G5 = C5474kK1.G();
                long jLongValue = ((Number) value).longValue();
                c5206jK1G5.c();
                C5474kK1.o((C5474kK1) c5206jK1G5.P, jLongValue);
                abstractC0979Jk0A = c5206jK1G5.a();
            } else if (value instanceof String) {
                C5206jK1 c5206jK1G6 = C5474kK1.G();
                c5206jK1G6.c();
                C5474kK1.p((C5474kK1) c5206jK1G6.P, (String) value);
                abstractC0979Jk0A = c5206jK1G6.a();
            } else if (value instanceof Set) {
                C5206jK1 c5206jK1G7 = C5474kK1.G();
                C4672hK1 c4672hK1R = C4940iK1.r();
                c4672hK1R.c();
                C4940iK1.o((C4940iK1) c4672hK1R.P, (Set) value);
                c5206jK1G7.c();
                C5474kK1.q((C5474kK1) c5206jK1G7.P, (C4940iK1) c4672hK1R.a());
                abstractC0979Jk0A = c5206jK1G7.a();
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                C5206jK1 c5206jK1G8 = C5474kK1.G();
                byte[] bArr = (byte[]) value;
                C1745Qu c1745Qu = C1745Qu.Q;
                C1745Qu c1745QuF = C1745Qu.f(bArr, 0, bArr.length);
                c5206jK1G8.c();
                C5474kK1.s((C5474kK1) c5206jK1G8.P, c1745QuF);
                abstractC0979Jk0A = c5206jK1G8.a();
            }
            c3868eK1Q.getClass();
            str.getClass();
            c3868eK1Q.c();
            C4404gK1.o((C4404gK1) c3868eK1Q.P).put(str, (C5474kK1) abstractC0979Jk0A);
        }
        C4404gK1 c4404gK1 = (C4404gK1) c3868eK1Q.a();
        C2814aO1 c2814aO1 = new C2814aO1(c3082bO1);
        int iB = c4404gK1.b(null);
        Logger logger = C5748lM.f;
        if (iB > 4096) {
            iB = 4096;
        }
        C5748lM c5748lM = new C5748lM(c2814aO1, iB);
        c4404gK1.c(c5748lM);
        if (c5748lM.d > 0) {
            c5748lM.H();
        }
    }

    public H53() {
        this.O = 28;
        new ArrayList();
        new HashMap();
    }
}
