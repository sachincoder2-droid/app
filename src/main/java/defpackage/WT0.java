package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: loaded from: classes.dex */
public final class WT0 implements InterfaceC3035bC2 {
    public static final GD0 c = new GD0(2);
    public static final List d = AbstractC6820pM.i("chhod", "chod", "band", "quit", "khatam", "resign", "stop", "exit", "bas kar", "haar");
    public static final List e = AbstractC6820pM.i("ludo_roll", "ludo_move", "ludo_status", "ludo_play_for_me");
    public final Context a;
    public final List b = AbstractC6820pM.i("ludo_start", "ludo_roll", "ludo_move", "ludo_play_for_me", "ludo_status", "ludo_quit");

    public WT0(Context context) {
        this.a = context;
    }

    public static void d() {
        C7051qC2 c7051qC2 = C7051qC2.a;
        C7051qC2.a(e);
    }

    public static String g(C3364cS0 c3364cS0) {
        int i;
        C3632dS0 c3632dS0 = (C3632dS0) C7916tS0.e.O.getValue();
        FT0 ft0 = c3364cS0.e;
        if (ft0 == null && (ft0 = c3632dS0.b) == null) {
            return "";
        }
        int i2 = ft0.a;
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        while (true) {
            i = c3364cS0.f;
            if (i3 >= i2) {
                break;
            }
            arrayList.add(i3 == i ? new XT0(1) : new XT0(2));
            i3++;
        }
        YT0 yt0 = new YT0(arrayList);
        StringBuilder sb = new StringBuilder();
        Iterator it = c3364cS0.d.iterator();
        while (it.hasNext()) {
            sb.append(AbstractC4986iW.k((C8720wS0) it.next(), ft0, yt0));
        }
        if (ft0.e()) {
            sb.append(ft0.e == i ? "Boss jeet gaye! " : "Tum jeet gayi. ");
        } else if (ft0.c == i) {
            sb.append("Boss ki phir se baari: dice phenkna hai. ");
        } else {
            sb.append("Ab tumhari gotiyon ki baari: app unhe khud chalayega aur kuch khaas hua to tumhe bataya jayega. Tum koi dice ya chaal mat bolna. ");
        }
        return sb.toString();
    }

    public static YT0 h(C3632dS0 c3632dS0) {
        FT0 ft0 = c3632dS0.b;
        int i = ft0 != null ? ft0.a : 2;
        ArrayList arrayList = new ArrayList(i);
        int i2 = 0;
        while (i2 < i) {
            arrayList.add(i2 == c3632dS0.d ? new XT0(1) : new XT0(2));
            i2++;
        }
        return new YT0(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    public static JSONObject j(C3364cS0 c3364cS0) throws JSONException {
        String strE;
        String str;
        ZR0 zr0C;
        int i = c3364cS0.a;
        int i2 = i == 0 ? -1 : MT0.a[AbstractC0094Ax.C(i)];
        int i3 = c3364cS0.b;
        int i4 = c3364cS0.f;
        FT0 ft0 = c3364cS0.e;
        switch (i2) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return null;
            case 0:
            default:
                throw new C6288nN();
            case 1:
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Koi Ludo game nahi chal rahi. ludo_start se shuru karo.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR;
                }
                jSONObjectR.put("_reason", "nothing_to_do");
                return jSONObjectR;
            case 2:
                JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Game khatam ho chuki. Nayi ke liye ludo_start.", false);
                if (AbstractC8011tn2.o("nothing_to_do")) {
                    return jSONObjectR2;
                }
                jSONObjectR2.put("_reason", "nothing_to_do");
                return jSONObjectR2;
            case 3:
                if (ft0 == null) {
                    strE = "tumhari gotiyon ki";
                } else {
                    int iOrdinal = ft0.c(ft0.c).ordinal();
                    if (iOrdinal == 0) {
                        str = "laal";
                    } else if (iOrdinal == 1) {
                        str = "hari";
                    } else if (iOrdinal == 2) {
                        str = "peeli";
                    } else {
                        if (iOrdinal != 3) {
                            throw new C6288nN();
                        }
                        str = "neeli";
                    }
                    strE = AbstractC6079mb1.e("tumhari ", str, " goti ki");
                    if (strE == null) {
                        strE = "tumhari gotiyon ki";
                    }
                }
                JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi Boss ki baari nahi - abhi ", strE, " baari hai. ludo_roll dobara MAT karo: Boss ki baari aate hi bataya jayega. Boss ko bas ek chhoti line me bata do kiski baari hai."), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR3.put("_reason", "needs_input");
                }
                return jSONObjectR3.put("_own_words", true);
            case 4:
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", "Pehle dice phenkna hai (ludo_roll).", false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "needs_input");
                return jSONObjectR4;
            case 5:
                zr0C = ft0 != null ? ft0.c(i4) : null;
                JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", AbstractC0094Ax.h("Dice pehle hi phenka ja chuka: ", i3, " aaya hai. Ab goti chunni hai: ", zr0C != null ? AbstractC6552oM.Q(c3364cS0.c, ", ", null, null, new RT0(zr0C, 0), 30) : "", ". Dobara dice nahi phenkte."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR5;
                }
                jSONObjectR5.put("_reason", "needs_input");
                return jSONObjectR5;
            case 6:
                zr0C = ft0 != null ? ft0.c(i4) : null;
                JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC0094Ax.h("Ye goti ", i3, " pe nahi chal sakti. Chal sakti hain: ", zr0C != null ? AbstractC6552oM.Q(c3364cS0.c, ", ", null, null, new RT0(zr0C, 1), 30) : "", "."), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR6;
                }
                jSONObjectR6.put("_reason", "needs_input");
                return jSONObjectR6;
        }
    }

    public static String m(AbstractC7188qi3 abstractC7188qi3, String str) {
        if (abstractC7188qi3 instanceof C9256yS0) {
            switch (AbstractC0094Ax.C(((C9256yS0) abstractC7188qi3).b)) {
                case 0:
                case 2:
                    return "Game khatam ho chuki hai.";
                case 1:
                    return "Boss is game me nahi hain.";
                case 3:
                    return AbstractC6079mb1.e("Abhi Boss ki baari nahi, ", str, " ki hai.");
                case 4:
                    return "Pehle dice phenkna hai (ludo_roll).";
                case 5:
                    return "Ye goti is dice pe nahi chal sakti.";
                case 6:
                    return "Is game ki chaalein padh nahi paaye, chaal nahi bheji.";
                case 7:
                    return "Rated game me tum Boss ki jagah nahi chal sakti.";
                default:
                    throw new C6288nN();
            }
        }
        if (abstractC7188qi3 instanceof C9524zS0) {
            return AbstractC6079mb1.e("Server ne mana kiya (", ((C9524zS0) abstractC7188qi3).b, "). Kuch nahi chala.");
        }
        if (AbstractC2894ag3.b(abstractC7188qi3, C8988xS0.c)) {
            return "Games server se connection nahi hai. Kuch nahi chala.";
        }
        if (AbstractC2894ag3.b(abstractC7188qi3, C8988xS0.d)) {
            return "Server ka jawab time pe nahi aaya: shayad gaya, board dekh ke batao.";
        }
        if (AbstractC2894ag3.b(abstractC7188qi3, C8988xS0.b)) {
            return "Server se dice ka number nahi aaya. Dobara phenko.";
        }
        throw new C6288nN();
    }

    public static String n(AS0 as0, String str) {
        US0 us0 = US0.a;
        C6045mT0 c6045mT0 = (C6045mT0) US0.g.getValue();
        if (c6045mT0 == null) {
            return "";
        }
        YT0 yt0D = c6045mT0.d();
        StringBuilder sb = new StringBuilder();
        List list = as0.d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append(AbstractC4986iW.k((C8720wS0) it.next(), c6045mT0.h, yt0D));
        }
        C8720wS0 c8720wS0 = (C8720wS0) AbstractC6552oM.S(list);
        sb.append((c8720wS0 != null && c8720wS0.f == c6045mT0.d && c6045mT0.c()) ? "Boss ki phir se baari. " : AbstractC6079mb1.e("Ab ", str, " ki baari: unki chaal aate hi bataya jayega, tum kuch mat chalo. "));
        return sb.toString();
    }

    public static String o(AbstractC8292ur abstractC8292ur, C3364cS0 c3364cS0) {
        String strQ;
        FT0 ft0 = c3364cS0.e;
        ZR0 zr0C = ft0 != null ? ft0.c(c3364cS0.f) : null;
        if (zr0C != null) {
            strQ = AbstractC6552oM.Q(c3364cS0.c, ", ", null, null, new RT0(zr0C, 4), 30);
        } else {
            strQ = "";
        }
        boolean z = abstractC8292ur instanceof BT0;
        int i = c3364cS0.b;
        if (z) {
            return NK.h(AbstractC1329Mu.k(((BT0) abstractC8292ur).e + 1, i, "Goti ", " ", " pe nahi chal sakti. Chal sakti hain: "), strQ, ". Kuch nahi chala; Boss se poochho.");
        }
        if (!(abstractC8292ur instanceof AT0)) {
            return AbstractC6079mb1.e("Samajh nahi aaya kaunsi goti. Chal sakti hain: ", strQ, ". Boss se number poochho.");
        }
        return i + " pe kai gotiyan chal sakti hain (" + strQ + "): Boss se poochho kaunsi (number bolein, jaise 'pehli goti'). Khud mat chuno.";
    }

    public static String r(C3632dS0 c3632dS0) {
        String str;
        FT0 ft0 = c3632dS0.b;
        if (ft0 == null || ft0.e()) {
            return "";
        }
        int i = ft0.c;
        int i2 = c3632dS0.d;
        if (i == i2 && c3632dS0.h) {
            return AbstractC3708dj.l(new StringBuilder("Boss ke paas "), c3632dS0.e, " hai: goti chunni hai. ");
        }
        if (i == i2) {
            return "Boss ki baari: dice phenkna hai. ";
        }
        int iOrdinal = ft0.c(i).ordinal();
        if (iOrdinal == 0) {
            str = "laal";
        } else if (iOrdinal == 1) {
            str = "hari";
        } else if (iOrdinal == 2) {
            str = "peeli";
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            str = "neeli";
        }
        return AbstractC6079mb1.e("Abhi tumhari ", str, " goti ki baari (app chala raha hai). ");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x008d A[PHI: r7
  0x008d: PHI (r7v21 java.lang.Object) = (r7v19 java.lang.Object), (r7v1 java.lang.Object) binds: [B:28:0x008a, B:18:0x0047] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1 A[PHI: r7
  0x00b1: PHI (r7v23 java.lang.Object) = (r7v17 java.lang.Object), (r7v1 java.lang.Object) binds: [B:38:0x00ae, B:16:0x003d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc A[PHI: r7
  0x00cc: PHI (r7v27 java.lang.Object) = (r7v16 java.lang.Object), (r7v1 java.lang.Object) binds: [B:45:0x00c9, B:12:0x0029] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e6 A[PHI: r7
  0x00e6: PHI (r7v24 java.lang.Object) = (r7v15 java.lang.Object), (r7v1 java.lang.Object) binds: [B:52:0x00e3, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0100 A[PHI: r7
  0x0100: PHI (r7v22 java.lang.Object) = (r7v12 java.lang.Object), (r7v1 java.lang.Object) binds: [B:59:0x00fd, B:17:0x0042] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x010a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0119 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x011a A[PHI: r7
  0x011a: PHI (r7v26 java.lang.Object) = (r7v9 java.lang.Object), (r7v1 java.lang.Object) binds: [B:66:0x0117, B:13:0x002e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x011b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0123  */
    /* JADX WARN: Code duplicated, block: B:73:0x0133  */
    /* JADX WARN: Code duplicated, block: B:75:0x0142 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0143 A[PHI: r7
  0x0143: PHI (r7v25 java.lang.Object) = (r7v8 java.lang.Object), (r7v1 java.lang.Object) binds: [B:74:0x0140, B:14:0x0033] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        NT0 nt0;
        WT0 wt0;
        if (interfaceC4174fU instanceof NT0) {
            nt0 = (NT0) interfaceC4174fU;
            int i = nt0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                nt0.W = i - Integer.MIN_VALUE;
            } else {
                nt0 = new NT0(this, interfaceC4174fU);
            }
        } else {
            nt0 = new NT0(this, interfaceC4174fU);
        }
        Object objE = nt0.U;
        XU xu = XU.O;
        switch (nt0.W) {
            case 0:
                Gg3.i(objE);
                C7916tS0 c7916tS0 = C7916tS0.a;
                nt0.R = this;
                nt0.S = str;
                nt0.T = jSONObject;
                nt0.W = 1;
                if (c7916tS0.c(this.a, nt0) == xu) {
                    return xu;
                }
                wt0 = this;
                try {
                    US0.a.f(wt0.a);
                    break;
                } catch (Throwable unused) {
                }
                US0 us0 = US0.a;
                if (US0.b()) {
                    nt0.R = null;
                    nt0.S = null;
                    nt0.T = null;
                    nt0.W = 2;
                    objE = wt0.l(str, jSONObject, nt0);
                    if (objE == xu) {
                        return xu;
                    }
                    return objE;
                }
                switch (str.hashCode()) {
                    case -1956245426:
                        if (str.equals("ludo_play_for_me")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 6;
                            objE = wt0.e(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -676873539:
                        if (str.equals("ludo_status")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 7;
                            objE = wt0.q(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -21834697:
                        if (str.equals("ludo_start")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 3;
                            objE = wt0.p(jSONObject, nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938775388:
                        if (str.equals("ludo_move")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 5;
                            objE = wt0.f(jSONObject, nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938899930:
                        if (str.equals("ludo_quit")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 8;
                            objE = wt0.i(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938924040:
                        if (str.equals("ludo_roll")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 4;
                            objE = wt0.k(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 1:
                jSONObject = nt0.T;
                str = nt0.S;
                wt0 = nt0.R;
                Gg3.i(objE);
                US0.a.f(wt0.a);
                US0 us1 = US0.a;
                if (US0.b()) {
                    nt0.R = null;
                    nt0.S = null;
                    nt0.T = null;
                    nt0.W = 2;
                    objE = wt0.l(str, jSONObject, nt0);
                    if (objE == xu) {
                        return xu;
                    }
                    return objE;
                }
                switch (str.hashCode()) {
                    case -1956245426:
                        if (str.equals("ludo_play_for_me")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 6;
                            objE = wt0.e(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -676873539:
                        if (str.equals("ludo_status")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 7;
                            objE = wt0.q(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case -21834697:
                        if (str.equals("ludo_start")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 3;
                            objE = wt0.p(jSONObject, nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938775388:
                        if (str.equals("ludo_move")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 5;
                            objE = wt0.f(jSONObject, nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938899930:
                        if (str.equals("ludo_quit")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 8;
                            objE = wt0.i(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    case 1938924040:
                        if (str.equals("ludo_roll")) {
                            nt0.R = null;
                            nt0.S = null;
                            nt0.T = null;
                            nt0.W = 4;
                            objE = wt0.k(nt0);
                            if (objE == xu) {
                                return xu;
                            }
                            return objE;
                        }
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                    default:
                        return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
                }
            case 2:
                Gg3.i(objE);
                return objE;
            case 3:
                Gg3.i(objE);
                return objE;
            case 4:
                Gg3.i(objE);
                return objE;
            case 5:
                Gg3.i(objE);
                return objE;
            case 6:
                Gg3.i(objE);
                return objE;
            case 7:
                Gg3.i(objE);
                return objE;
            case 8:
                Gg3.i(objE);
                return objE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        List list = this.b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C7854tC2.a((String) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        OT0 ot0;
        WT0 wt0;
        if (interfaceC4174fU instanceof OT0) {
            ot0 = (OT0) interfaceC4174fU;
            int i = ot0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                ot0.U = i - Integer.MIN_VALUE;
            } else {
                ot0 = new OT0(this, interfaceC4174fU);
            }
        } else {
            ot0 = new OT0(this, interfaceC4174fU);
        }
        Object objI = ot0.S;
        XU xu = XU.O;
        int i2 = ot0.U;
        if (i2 == 0) {
            Gg3.i(objI);
            d();
            C7916tS0 c7916tS0 = C7916tS0.a;
            ot0.R = this;
            ot0.U = 1;
            objI = c7916tS0.i(ot0);
            if (objI == xu) {
                return xu;
            }
            wt0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wt0 = ot0.R;
            Gg3.i(objI);
        }
        C3364cS0 c3364cS0 = (C3364cS0) objI;
        wt0.getClass();
        JSONObject jSONObjectJ = j(c3364cS0);
        if (jSONObjectJ != null) {
            return jSONObjectJ;
        }
        C7916tS0 c7916tS1 = C7916tS0.a;
        C7916tS0.u.b();
        return AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Boss ne kaha tum chalo, tumne unki jagah chala (app ki chuni chaal). ", g(c3364cS0), " Ek chhoti line me batao kya kiya. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        PT0 pt0;
        WT0 wt0;
        AbstractC8292ur abstractC8292ur;
        if (interfaceC4174fU instanceof PT0) {
            pt0 = (PT0) interfaceC4174fU;
            int i = pt0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                pt0.U = i - Integer.MIN_VALUE;
            } else {
                pt0 = new PT0(this, interfaceC4174fU);
            }
        } else {
            pt0 = new PT0(this, interfaceC4174fU);
        }
        Object objN = pt0.S;
        XU xu = XU.O;
        int i2 = pt0.U;
        if (i2 == 0) {
            Gg3.i(objN);
            String strOptString = jSONObject.optString("goti");
            if (AbstractC8011tn2.o(strOptString)) {
                strOptString = jSONObject.optString("token_words");
            }
            if (AbstractC8011tn2.o(strOptString)) {
                strOptString = jSONObject.optString("text");
            }
            String string = AbstractC5868ln2.s0(strOptString).toString();
            Integer num = null;
            if (jSONObject.has("token")) {
                Double d2 = new Double(jSONObject.optDouble("token"));
                if (!(!Double.isNaN(d2.doubleValue()))) {
                    d2 = null;
                }
                if (d2 != null) {
                    num = new Integer((int) d2.doubleValue());
                }
            }
            d();
            C7916tS0 c7916tS0 = C7916tS0.a;
            pt0.R = this;
            pt0.U = 1;
            objN = c7916tS0.n(pt0, num, string);
            if (objN == xu) {
                return xu;
            }
            wt0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wt0 = pt0.R;
            Gg3.i(objN);
        }
        C3364cS0 c3364cS0 = (C3364cS0) objN;
        if (c3364cS0.a == 6 && (abstractC8292ur = c3364cS0.g) != null) {
            wt0.getClass();
            JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", o(abstractC8292ur, c3364cS0), false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        wt0.getClass();
        JSONObject jSONObjectJ = j(c3364cS0);
        if (jSONObjectJ != null) {
            return jSONObjectJ;
        }
        C7916tS0 c7916tS1 = C7916tS0.a;
        C7916tS0.u.b();
        return AbstractC0094Ax.r("success", "message", g(c3364cS0).concat(" Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        QT0 qt0;
        if (interfaceC4174fU instanceof QT0) {
            qt0 = (QT0) interfaceC4174fU;
            int i = qt0.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                qt0.T = i - Integer.MIN_VALUE;
            } else {
                qt0 = new QT0(this, interfaceC4174fU);
            }
        } else {
            qt0 = new QT0(this, interfaceC4174fU);
        }
        Object objK = qt0.R;
        XU xu = XU.O;
        int i2 = qt0.T;
        if (i2 == 0) {
            Gg3.i(objK);
            UH0 uh0 = UH0.a;
            ArrayList arrayListC0 = AbstractC6552oM.c0(AbstractC0450Ei.A(new String[]{UH0.d(uh0, 30000L, 2), UH0.g(2, 30000L)}), UH0.b(3, 0L));
            if (!arrayListC0.isEmpty()) {
                if (!arrayListC0.isEmpty()) {
                    Iterator it = arrayListC0.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                            List list = d;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        continue;
                                    } else if (AbstractC5868ln2.x(lowerCase, (String) it2.next(), false)) {
                                    }
                                }
                            }
                        }
                    }
                }
                JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Boss ne game chhodne ki baat nahi kahi, isliye game chal rahi hai. Chhodni ho to unse poochho.", false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR.put("_reason", "needs_input");
                }
                return jSONObjectR;
            }
            C7916tS0 c7916tS0 = C7916tS0.a;
            qt0.T = 1;
            objK = c7916tS0.k(qt0);
            if (objK == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(objK);
        }
        if (((C3364cS0) objK).a != 1) {
            return AbstractC0094Ax.r("success", "message", "Ludo game chhod di (haar mani gayi). Pyaar se lo, aur poochho nayi game chahiye.", true);
        }
        JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Koi Ludo game chal hi nahi rahi.", false);
        if (!AbstractC8011tn2.o("nothing_to_do")) {
            jSONObjectR2.put("_reason", "nothing_to_do");
        }
        return jSONObjectR2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(InterfaceC4174fU interfaceC4174fU) throws Throwable {
        ST0 st0;
        WT0 wt0;
        String string;
        if (interfaceC4174fU instanceof ST0) {
            st0 = (ST0) interfaceC4174fU;
            int i = st0.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                st0.U = i - Integer.MIN_VALUE;
            } else {
                st0 = new ST0(this, interfaceC4174fU);
            }
        } else {
            st0 = new ST0(this, interfaceC4174fU);
        }
        Object objL = st0.S;
        XU xu = XU.O;
        int i2 = st0.U;
        if (i2 == 0) {
            Gg3.i(objL);
            d();
            C7916tS0 c7916tS0 = C7916tS0.a;
            st0.R = this;
            st0.U = 1;
            objL = c7916tS0.l(st0);
            if (objL == xu) {
                return xu;
            }
            wt0 = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wt0 = st0.R;
            Gg3.i(objL);
        }
        C3364cS0 c3364cS0 = (C3364cS0) objL;
        wt0.getClass();
        JSONObject jSONObjectJ = j(c3364cS0);
        if (jSONObjectJ != null) {
            return jSONObjectJ;
        }
        C7916tS0 c7916tS1 = C7916tS0.a;
        C7916tS0.u.b();
        FT0 ft0 = c3364cS0.e;
        int i3 = c3364cS0.b;
        if (ft0 == null) {
            string = AbstractC1329Mu.g("Dice: ", i3, ".");
        } else {
            ZR0 zr0C = ft0.c(c3364cS0.f);
            StringBuilder sb = new StringBuilder(AbstractC1329Mu.g("Boss ne dice phenka (app ka dice): ", i3, " aaya. "));
            if (!c3364cS0.d.isEmpty()) {
                sb.append(c3364cS0.c.isEmpty() ? "Koi goti chal nahi sakti thi. " : "Sirf ek goti chal sakti thi, app ne chal di. ");
                sb.append(g(c3364cS0));
            } else {
                sb.append("Chal sakti gotiyan: " + AbstractC6552oM.Q(c3364cS0.c, ", ", null, null, new RT0(zr0C, 2), 30) + ". ");
                sb.append("Boss se poochho kaunsi chalani hai (screen pe chamak rahi hain, wo tap bhi kar sakte hain), ya 'tu chal de' bolein to ludo_play_for_me. Khud mat chuno.");
            }
            string = sb.toString();
        }
        return AbstractC0094Ax.r("success", "message", AbstractC3708dj.j(string, " Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:109:0x0265  */
    /* JADX WARN: Code duplicated, block: B:116:0x0283  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:122:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:125:0x02df  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:130:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:133:0x0305  */
    /* JADX WARN: Code duplicated, block: B:135:0x0309  */
    /* JADX WARN: Code duplicated, block: B:136:0x031d  */
    /* JADX WARN: Code duplicated, block: B:154:0x0385  */
    /* JADX WARN: Code duplicated, block: B:156:0x038d  */
    /* JADX WARN: Code duplicated, block: B:157:0x0396  */
    /* JADX WARN: Code duplicated, block: B:158:0x0399  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:161:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:177:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Code duplicated, block: B:75:0x0188  */
    /* JADX WARN: Code duplicated, block: B:77:0x018c  */
    /* JADX WARN: Code duplicated, block: B:79:0x019d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:83:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final Object l(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        TT0 tt0;
        String str2;
        CharSequence charSequence;
        WT0 wt0;
        String str3;
        String str4;
        C6045mT0 c6045mT0;
        String str5;
        String str6;
        Integer num;
        WT0 wt1;
        C6045mT0 c6045mT1;
        String str7;
        String str8;
        WT0 wt2;
        C6045mT0 c6045mT2;
        String str9;
        String str10;
        boolean zBooleanValue;
        String strE;
        String str11;
        int i;
        AS0 as0;
        AbstractC7188qi3 abstractC7188qi3;
        boolean z;
        int i2;
        String strH;
        String str12;
        String str13;
        JSONObject jSONObjectR;
        ES0 es0;
        AS0 as1;
        AbstractC7188qi3 abstractC7188qi4;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        JSONObject jSONObjectR4;
        AS0 as2;
        AbstractC7188qi3 abstractC7188qi5;
        JSONObject jSONObjectR5;
        if (interfaceC4174fU instanceof TT0) {
            tt0 = (TT0) interfaceC4174fU;
            int i3 = tt0.X;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tt0.X = i3 - Integer.MIN_VALUE;
            } else {
                tt0 = new TT0(this, interfaceC4174fU);
            }
        } else {
            tt0 = new TT0(this, interfaceC4174fU);
        }
        Object objH = tt0.V;
        XU xu = XU.O;
        int i4 = tt0.X;
        if (i4 != 0) {
            if (i4 == 1) {
                str6 = tt0.T;
                str5 = (String) tt0.S;
                c6045mT0 = (C6045mT0) tt0.R;
                Gg3.i(objH);
                str2 = "";
                zBooleanValue = ((Boolean) objH).booleanValue();
                String strC = AbstractC4986iW.c(c6045mT0.h, c6045mT0.d());
                String strO = AbstractC4986iW.o(c6045mT0.h, c6045mT0.d);
                if (c6045mT0.j) {
                    US0 us0 = US0.a;
                    i = US0.i();
                    if (i != 0) {
                        strE = AbstractC1329Mu.g("Boss ke paas ", i, " hai: goti chunni hai. ");
                    } else {
                        strE = "Boss ki baari: dice phenkna hai. ";
                    }
                } else {
                    strE = AbstractC6079mb1.e("Abhi ", str5, " ki baari. ");
                }
                if (zBooleanValue) {
                    str11 = "Board screen pe hai. ";
                } else {
                    str11 = str2;
                }
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC2868ab2.c(str5, " ke saath Ludo. ", strC, "Boss ki gotiyan: ", strO), " ", strE, str11, str6), true);
            }
            if (i4 == 2) {
                str10 = tt0.U;
                str9 = tt0.T;
                c6045mT2 = (C6045mT0) tt0.S;
                wt2 = (WT0) tt0.R;
                Gg3.i(objH);
                str2 = "";
                as0 = (AS0) objH;
                abstractC7188qi3 = as0.a;
                if (abstractC7188qi3 != null) {
                    if (!(abstractC7188qi3 instanceof C9256yS0) && ((C9256yS0) abstractC7188qi3).b == 4) {
                        JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi Boss ki baari nahi - abhi ", AbstractC3708dj.j(str9, " ki"), " baari hai. ludo_roll dobara MAT karo: Boss ki baari aate hi bataya jayega. Boss ko bas ek chhoti line me bata do kiski baari hai."), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR6.put("_reason", "needs_input");
                        }
                        return jSONObjectR6.put("_own_words", true);
                    }
                    wt2.getClass();
                    jSONObjectR = AbstractC0094Ax.r("success", "message", m(abstractC7188qi3, str9), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                wt2.getClass();
                z = !as0.d.isEmpty();
                i2 = as0.b;
                if (z) {
                    C8201uW1 c8201uW1 = c6045mT2.f;
                    str12 = c8201uW1 != null ? c8201uW1.b : null;
                    if (str12 == null) {
                        str13 = str2;
                    } else {
                        str13 = str12;
                    }
                    strH = AbstractC6079mb1.c(i2, "Boss ka dice (server ne phenka): ", ". ", n(as0, AbstractC4986iW.g(str13)));
                } else {
                    strH = AbstractC0094Ax.h("Boss ka dice (server ne phenka): ", i2, ". Chal sakti gotiyan: ", AbstractC6552oM.Q(as0.c, ", ", null, null, new RT0(c6045mT2.h.c(c6045mT2.d), 3), 30), ". Boss se poochho kaunsi chalani hai (ludo_move), ya wo 'tu chal de' bolein. Khud mat chuno.");
                }
                return AbstractC0094Ax.r("success", "message", NK.g(strH, " ", str10), true);
            }
            if (i4 != 3) {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str4 = tt0.T;
                str3 = (String) tt0.S;
                wt0 = (WT0) tt0.R;
                Gg3.i(objH);
                as2 = (AS0) objH;
                abstractC7188qi5 = as2.a;
                if (abstractC7188qi5 != null) {
                    wt0.getClass();
                    StringBuilder sbN = AbstractC0094Ax.n("Boss ki jagah tumne chala (app ki chuni chaal, ", str3, " ko dikhega ki ye tumne chali). ", n(as2, str3), " ");
                    sbN.append(str4);
                    return AbstractC0094Ax.r("success", "message", sbN.toString(), true);
                }
                wt0.getClass();
                jSONObjectR5 = AbstractC0094Ax.r("success", "message", m(abstractC7188qi5, str3), false);
                if (!AbstractC8011tn2.o("needs_input")) {
                    jSONObjectR5.put("_reason", "needs_input");
                }
                return jSONObjectR5;
            }
            str8 = tt0.U;
            str7 = tt0.T;
            c6045mT1 = (C6045mT0) tt0.S;
            wt1 = (WT0) tt0.R;
            Gg3.i(objH);
            es0 = (ES0) objH;
            if (es0 instanceof DS0) {
                C9256yS0 c9256yS0 = new C9256yS0(((DS0) es0).a);
                wt1.getClass();
                jSONObjectR4 = AbstractC0094Ax.r("success", "message", m(c9256yS0, str7), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", "needs_input");
                return jSONObjectR4;
            }
            if (es0 instanceof CS0) {
                CS0 cs0 = (CS0) es0;
                AbstractC8292ur abstractC8292ur = cs0.a;
                C3364cS0 c3364cS0 = new C3364cS0(0, cs0.b, cs0.c, null, c6045mT1.h, c6045mT1.d, null, 73);
                wt1.getClass();
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", o(abstractC8292ur, c3364cS0), false);
                if (AbstractC8011tn2.o("needs_input")) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", "needs_input");
                return jSONObjectR3;
            }
            if (es0 instanceof BS0) {
                throw new C6288nN();
            }
            as1 = ((BS0) es0).a;
            abstractC7188qi4 = as1.a;
            if (abstractC7188qi4 != null) {
                wt1.getClass();
                return AbstractC0094Ax.r("success", "message", NK.g(n(as1, str7), " ", str8), true);
            }
            wt1.getClass();
            jSONObjectR2 = AbstractC0094Ax.r("success", "message", m(abstractC7188qi4, str7), false);
            if (!AbstractC8011tn2.o("error")) {
                jSONObjectR2.put("_reason", "error");
            }
            return jSONObjectR2;
        }
        Gg3.i(objH);
        US0 us1 = US0.a;
        C6045mT0 c6045mT3 = (C6045mT0) US0.g.getValue();
        if (c6045mT3 == null) {
            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Dost wali Ludo game nahi mili.", false);
            if (!AbstractC8011tn2.o("nothing_to_do")) {
                jSONObjectR7.put("_reason", "nothing_to_do");
            }
            return jSONObjectR7;
        }
        C8201uW1 c8201uW2 = c6045mT3.f;
        String str14 = c8201uW2 != null ? c8201uW2.b : null;
        if (str14 == null) {
            str14 = "";
        }
        String strG = AbstractC4986iW.g(str14);
        str2 = "";
        boolean zB = AbstractC2894ag3.b(str, "ludo_play_for_me");
        Context context = this.a;
        if (zB) {
            charSequence = "nothing_to_do";
            FW1 fw1 = (FW1) C5730lH1.Y.k(context).i.O.getValue();
            if (fw1 != null && fw1.c()) {
                if (fw1.h == GW1.PLAYING) {
                    JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR8.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR8;
                }
            }
        } else {
            charSequence = "nothing_to_do";
        }
        switch (str.hashCode()) {
            case -1956245426:
                if (str.equals("ludo_play_for_me")) {
                    tt0.R = this;
                    tt0.S = strG;
                    tt0.T = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    tt0.X = 4;
                    objH = us1.h(true, tt0);
                    if (objH == xu) {
                        return xu;
                    }
                    wt0 = this;
                    str3 = strG;
                    str4 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    as2 = (AS0) objH;
                    abstractC7188qi5 = as2.a;
                    if (abstractC7188qi5 != null) {
                        wt0.getClass();
                        StringBuilder sbN2 = AbstractC0094Ax.n("Boss ki jagah tumne chala (app ki chuni chaal, ", str3, " ko dikhega ki ye tumne chali). ", n(as2, str3), " ");
                        sbN2.append(str4);
                        return AbstractC0094Ax.r("success", "message", sbN2.toString(), true);
                    }
                    wt0.getClass();
                    jSONObjectR5 = AbstractC0094Ax.r("success", "message", m(abstractC7188qi5, str3), false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR5.put("_reason", "needs_input");
                    }
                    return jSONObjectR5;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case -676873539:
                if (str.equals("ludo_status")) {
                    C8289uq0 c8289uq0 = C8289uq0.l0;
                    tt0.R = c6045mT3;
                    tt0.S = strG;
                    tt0.T = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    tt0.X = 1;
                    objH = c8289uq0.B(context, tt0);
                    if (objH == xu) {
                        return xu;
                    }
                    c6045mT0 = c6045mT3;
                    str5 = strG;
                    str6 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    zBooleanValue = ((Boolean) objH).booleanValue();
                    String strC2 = AbstractC4986iW.c(c6045mT0.h, c6045mT0.d());
                    String strO2 = AbstractC4986iW.o(c6045mT0.h, c6045mT0.d);
                    if (c6045mT0.j) {
                        US0 us2 = US0.a;
                        i = US0.i();
                        if (i != 0) {
                            strE = AbstractC1329Mu.g("Boss ke paas ", i, " hai: goti chunni hai. ");
                        } else {
                            strE = "Boss ki baari: dice phenkna hai. ";
                        }
                    } else {
                        strE = AbstractC6079mb1.e("Abhi ", str5, " ki baari. ");
                    }
                    if (zBooleanValue) {
                        str11 = "Board screen pe hai. ";
                    } else {
                        str11 = str2;
                    }
                    return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.j(AbstractC2868ab2.c(str5, " ke saath Ludo. ", strC2, "Boss ki gotiyan: ", strO2), " ", strE, str11, str6), true);
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case -21834697:
                if (str.equals("ludo_start")) {
                    JSONObject jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Abhi ", strG, " ke saath Ludo chal rahi hai. Nayi game pehle ye khatam hone pe."), false);
                    if (AbstractC8011tn2.o(charSequence)) {
                        return jSONObjectR9;
                    }
                    jSONObjectR9.put("_reason", charSequence);
                    return jSONObjectR9;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1938775388:
                if (str.equals("ludo_move")) {
                    String strOptString = jSONObject.optString("goti");
                    if (AbstractC8011tn2.o(strOptString)) {
                        strOptString = jSONObject.optString("text");
                    }
                    String string = AbstractC5868ln2.s0(strOptString).toString();
                    if (jSONObject.has("token")) {
                        Double d2 = new Double(jSONObject.optDouble("token"));
                        if (!(!Double.isNaN(d2.doubleValue()))) {
                            d2 = null;
                        }
                        if (d2 != null) {
                            num = new Integer((int) d2.doubleValue());
                        } else {
                            num = null;
                        }
                    } else {
                        num = null;
                    }
                    tt0.R = this;
                    tt0.S = c6045mT3;
                    tt0.T = strG;
                    tt0.U = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    tt0.X = 3;
                    objH = us1.n(tt0, num, string);
                    if (objH == xu) {
                        return xu;
                    }
                    wt1 = this;
                    c6045mT1 = c6045mT3;
                    str7 = strG;
                    str8 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    es0 = (ES0) objH;
                    if (es0 instanceof DS0) {
                        C9256yS0 c9256yS1 = new C9256yS0(((DS0) es0).a);
                        wt1.getClass();
                        jSONObjectR4 = AbstractC0094Ax.r("success", "message", m(c9256yS1, str7), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR4;
                        }
                        jSONObjectR4.put("_reason", "needs_input");
                        return jSONObjectR4;
                    }
                    if (es0 instanceof CS0) {
                        CS0 cs1 = (CS0) es0;
                        AbstractC8292ur abstractC8292ur2 = cs1.a;
                        C3364cS0 c3364cS1 = new C3364cS0(0, cs1.b, cs1.c, null, c6045mT1.h, c6045mT1.d, null, 73);
                        wt1.getClass();
                        jSONObjectR3 = AbstractC0094Ax.r("success", "message", o(abstractC8292ur2, c3364cS1), false);
                        if (AbstractC8011tn2.o("needs_input")) {
                            return jSONObjectR3;
                        }
                        jSONObjectR3.put("_reason", "needs_input");
                        return jSONObjectR3;
                    }
                    if (es0 instanceof BS0) {
                        throw new C6288nN();
                    }
                    as1 = ((BS0) es0).a;
                    abstractC7188qi4 = as1.a;
                    if (abstractC7188qi4 != null) {
                        wt1.getClass();
                        return AbstractC0094Ax.r("success", "message", NK.g(n(as1, str7), " ", str8), true);
                    }
                    wt1.getClass();
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", m(abstractC7188qi4, str7), false);
                    if (!AbstractC8011tn2.o("error")) {
                        jSONObjectR2.put("_reason", "error");
                    }
                    return jSONObjectR2;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1938899930:
                if (str.equals("ludo_quit")) {
                    JSONObject jSONObjectR10 = AbstractC0094Ax.r("success", "message", strG.concat(" ke saath game hai: chhodna ho to Boss screen ke Resign button se karein (wahan poochha jayega). Awaaz se nahi."), false);
                    if (AbstractC8011tn2.o("needs_input")) {
                        return jSONObjectR10;
                    }
                    jSONObjectR10.put("_reason", "needs_input");
                    return jSONObjectR10;
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            case 1938924040:
                if (str.equals("ludo_roll")) {
                    tt0.R = this;
                    tt0.S = c6045mT3;
                    tt0.T = strG;
                    tt0.U = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    tt0.X = 2;
                    objH = us1.j(true, tt0);
                    if (objH == xu) {
                        return xu;
                    }
                    wt2 = this;
                    c6045mT2 = c6045mT3;
                    str9 = strG;
                    str10 = "Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.";
                    as0 = (AS0) objH;
                    abstractC7188qi3 = as0.a;
                    if (abstractC7188qi3 != null) {
                        if (!(abstractC7188qi3 instanceof C9256yS0)) {
                            break;
                        }
                        wt2.getClass();
                        jSONObjectR = AbstractC0094Ax.r("success", "message", m(abstractC7188qi3, str9), false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR.put("_reason", "needs_input");
                        }
                        return jSONObjectR;
                    }
                    wt2.getClass();
                    z = !as0.d.isEmpty();
                    i2 = as0.b;
                    if (z) {
                        C8201uW1 c8201uW3 = c6045mT2.f;
                        if (c8201uW3 != null) {
                        }
                        if (str12 == null) {
                            str13 = str2;
                        } else {
                            str13 = str12;
                        }
                        strH = AbstractC6079mb1.c(i2, "Boss ka dice (server ne phenka): ", ". ", n(as0, AbstractC4986iW.g(str13)));
                    } else {
                        strH = AbstractC0094Ax.h("Boss ka dice (server ne phenka): ", i2, ". Chal sakti gotiyan: ", AbstractC6552oM.Q(as0.c, ", ", null, null, new RT0(c6045mT2.h.c(c6045mT2.d), 3), 30), ". Boss se poochho kaunsi chalani hai (ludo_move), ya wo 'tu chal de' bolein. Khud mat chuno.");
                    }
                    return AbstractC0094Ax.r("success", "message", NK.g(strH, " ", str10), true);
                }
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
            default:
                return AbstractC0094Ax.r("success", "message", "Unknown tool: ".concat(str), false);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:101:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01fb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:146:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:86:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c2  */
    public final Object p(JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws Throwable {
        UT0 ut0;
        String str;
        String str2;
        int iDoubleValue;
        JSONObject jSONObjectR;
        ZR0 zr0;
        int i;
        WT0 wt0;
        WT0 wt1;
        C3632dS0 c3632dS0;
        boolean zBooleanValue;
        String str3;
        C3364cS0 c3364cS0;
        Object objF;
        C3364cS0 c3364cS1;
        WT0 wt2;
        String str4;
        if (interfaceC4174fU instanceof UT0) {
            ut0 = (UT0) interfaceC4174fU;
            int i2 = ut0.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ut0.W = i2 - Integer.MIN_VALUE;
            } else {
                ut0 = new UT0(this, interfaceC4174fU);
            }
        } else {
            ut0 = new UT0(this, interfaceC4174fU);
        }
        Object objG = ut0.U;
        XU xu = XU.O;
        int i3 = ut0.W;
        GD0 gd0 = c;
        if (i3 == 0) {
            Gg3.i(objG);
            C7916tS0 c7916tS0 = C7916tS0.a;
            C3632dS0 c3632dS1 = (C3632dS0) C7916tS0.e.O.getValue();
            str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
            boolean zOptBoolean = jSONObject.optBoolean("restart", false);
            if (c3632dS1.c && !zOptBoolean) {
                d();
                ut0.R = this;
                ut0.S = c3632dS1;
                ut0.W = 1;
                objG = gd0.F(this.a, ut0);
                if (objG == xu) {
                    return xu;
                }
                wt1 = this;
                c3632dS0 = c3632dS1;
                zBooleanValue = ((Boolean) objG).booleanValue();
                FT0 ft0 = c3632dS0.b;
                String strE = AbstractC4986iW.e(ft0.c(c3632dS0.d));
                wt1.getClass();
                String strC = AbstractC4986iW.c(ft0, h(c3632dS0));
                String strR = r(c3632dS0);
                if (zBooleanValue) {
                    str3 = str;
                } else {
                    str3 = "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ";
                }
                return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Ek Ludo game pehle se chal rahi hai, wahi jaari hai (nayi tabhi jab Boss saaf bolein). Boss ", strE, " hain. ", strC, strR), str3, "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
            }
            if (jSONObject.has("players")) {
                str2 = "hari";
                Double d2 = new Double(jSONObject.optDouble("players"));
                if (!(!Double.isNaN(d2.doubleValue()))) {
                    d2 = null;
                }
                iDoubleValue = d2 != null ? (int) d2.doubleValue() : 2;
                if (2 <= iDoubleValue || iDoubleValue >= 5) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", "Ludo 2 se 4 khiladi me hota hai. Boss se poochho kitne.", false);
                    if (!AbstractC8011tn2.o("needs_input")) {
                        jSONObjectR.put("_reason", "needs_input");
                    }
                    return jSONObjectR;
                }
                String lowerCase = AbstractC5868ln2.s0(jSONObject.optString("colour", jSONObject.optString("color"))).toString().toLowerCase(Locale.ROOT);
                switch (lowerCase.hashCode()) {
                    case -734239628:
                        if (!lowerCase.equals("yellow")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.YELLOW;
                        }
                        break;
                    case 106903:
                        if (!lowerCase.equals("lal")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.RED;
                        }
                        break;
                    case 112785:
                        if (!lowerCase.equals("red")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.RED;
                        }
                        break;
                    case 3027034:
                        if (!lowerCase.equals("blue")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.BLUE;
                        }
                        break;
                    case 3195112:
                        if (!lowerCase.equals("hara")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.GREEN;
                        }
                        break;
                    case 3195120:
                        if (!lowerCase.equals(str2)) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.GREEN;
                        }
                        break;
                    case 3313760:
                        if (!lowerCase.equals("laal")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.RED;
                        }
                        break;
                    case 3381360:
                        if (!lowerCase.equals("nila")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.BLUE;
                        }
                        break;
                    case 3381368:
                        if (!lowerCase.equals("nili")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.BLUE;
                        }
                        break;
                    case 3440942:
                        if (!lowerCase.equals("pila")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.YELLOW;
                        }
                        break;
                    case 3440950:
                        if (!lowerCase.equals("pili")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.YELLOW;
                        }
                        break;
                    case 98619139:
                        if (!lowerCase.equals("green")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.GREEN;
                        }
                        break;
                    case 104696707:
                        if (!lowerCase.equals("neela")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.BLUE;
                        }
                        break;
                    case 104696715:
                        if (!lowerCase.equals("neeli")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.BLUE;
                        }
                        break;
                    case 106543749:
                        if (!lowerCase.equals("peela")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.YELLOW;
                        }
                        break;
                    case 106543757:
                        if (!lowerCase.equals("peeli")) {
                            zr0 = null;
                        } else {
                            zr0 = ZR0.YELLOW;
                        }
                        break;
                    default:
                        zr0 = null;
                        break;
                }
                ut0.R = this;
                ut0.T = iDoubleValue;
                ut0.W = 2;
                objG = c7916tS0.g(iDoubleValue, zr0, ut0);
                if (objG == xu) {
                    return xu;
                }
                i = iDoubleValue;
                wt0 = this;
                c3364cS0 = (C3364cS0) objG;
                wt0.getClass();
                d();
                ut0.R = wt0;
                ut0.S = c3364cS0;
                ut0.T = i;
                ut0.W = 3;
                objF = gd0.F(wt0.a, ut0);
                if (objF == xu) {
                    return xu;
                }
                c3364cS1 = c3364cS0;
                objG = objF;
                wt2 = wt0;
            } else {
                str2 = "hari";
            }
            if (2 <= iDoubleValue) {
            }
            jSONObjectR = AbstractC0094Ax.r("success", "message", "Ludo 2 se 4 khiladi me hota hai. Boss se poochho kitne.", false);
            if (!AbstractC8011tn2.o("needs_input")) {
                jSONObjectR.put("_reason", "needs_input");
            }
            return jSONObjectR;
        }
        if (i3 == 1) {
            c3632dS0 = (C3632dS0) ut0.S;
            wt1 = ut0.R;
            Gg3.i(objG);
            str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
            zBooleanValue = ((Boolean) objG).booleanValue();
            FT0 ft1 = c3632dS0.b;
            String strE2 = AbstractC4986iW.e(ft1.c(c3632dS0.d));
            wt1.getClass();
            String strC2 = AbstractC4986iW.c(ft1, h(c3632dS0));
            String strR2 = r(c3632dS0);
            if (zBooleanValue) {
                str3 = str;
            } else {
                str3 = "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ";
            }
            return AbstractC0094Ax.r("success", "message", NK.h(AbstractC0094Ax.n("Ek Ludo game pehle se chal rahi hai, wahi jaari hai (nayi tabhi jab Boss saaf bolein). Boss ", strE2, " hain. ", strC2, strR2), str3, "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
        }
        if (i3 == 2) {
            i = ut0.T;
            wt0 = ut0.R;
            Gg3.i(objG);
            str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
            str2 = "hari";
            c3364cS0 = (C3364cS0) objG;
            wt0.getClass();
            d();
            ut0.R = wt0;
            ut0.S = c3364cS0;
            ut0.T = i;
            ut0.W = 3;
            objF = gd0.F(wt0.a, ut0);
            if (objF == xu) {
                return xu;
            }
            c3364cS1 = c3364cS0;
            objG = objF;
            wt2 = wt0;
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = ut0.T;
            c3364cS1 = (C3364cS0) ut0.S;
            wt2 = ut0.R;
            Gg3.i(objG);
            str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
            str2 = "hari";
        }
        boolean zBooleanValue2 = ((Boolean) objG).booleanValue();
        FT0 ft2 = c3364cS1.e;
        StringBuilder sb = new StringBuilder(AbstractC1329Mu.g("Nayi Ludo game shuru: ", i, " khiladi. "));
        int i4 = c3364cS1.f;
        int iOrdinal = ft2.c(i4).ordinal();
        if (iOrdinal == 0) {
            str4 = "laal";
        } else if (iOrdinal == 1) {
            str4 = str2;
        } else if (iOrdinal == 2) {
            str4 = "peeli";
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            str4 = "neeli";
        }
        AbstractC2951au1.i("Boss ", str4, " hain", sb);
        if (i > 1) {
            ZB0 zb0O = AbstractC9316yf3.o(0, i);
            ArrayList arrayList = new ArrayList();
            YB0 it = zb0O.iterator();
            while (it.Q) {
                Object next = it.next();
                if (((Number) next).intValue() != i4) {
                    arrayList.add(next);
                }
            }
            AbstractC2951au1.i(", baaki rang (", AbstractC6552oM.Q(arrayList, ", ", null, null, new C2650Zm0(ft2, 19), 30), ") tum khel rahi ho", sb);
        }
        sb.append(". Pehli baari " + (ft2.c == i4 ? "Boss ki: unse kaho dice phenko (ludo_roll)" : "laal ki: app tumhari chaalein khud chalegi") + ". ");
        sb.append("Niyam: goti bahar 6 pe, 6 pe ek aur dice, teen 6 lagataar pe baari khatam, kaatne pe aur ghar pahunchne pe ek aur dice, ghar exact ginti se. ");
        wt2.getClass();
        return AbstractC0094Ax.r("success", "message", NK.h(sb, zBooleanValue2 ? str : "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ", "Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana."), true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(InterfaceC4174fU interfaceC4174fU) {
        VT0 vt0;
        WT0 wt0;
        FT0 ft0;
        C3632dS0 c3632dS0;
        boolean zBooleanValue;
        WT0 wt1;
        FT0 ft1;
        StringBuilder sb;
        boolean z;
        String str;
        if (interfaceC4174fU instanceof VT0) {
            vt0 = (VT0) interfaceC4174fU;
            int i = vt0.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                vt0.W = i - Integer.MIN_VALUE;
            } else {
                vt0 = new VT0(this, interfaceC4174fU);
            }
        } else {
            vt0 = new VT0(this, interfaceC4174fU);
        }
        Object objO = vt0.U;
        XU xu = XU.O;
        int i2 = vt0.W;
        if (i2 != 0) {
            if (i2 == 1) {
                wt0 = vt0.R;
                Gg3.i(objO);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ft1 = vt0.T;
                c3632dS0 = vt0.S;
                wt1 = vt0.R;
                Gg3.i(objO);
            }
            zBooleanValue = ((Boolean) objO).booleanValue();
            ft0 = ft1;
            sb = new StringBuilder();
            if (!c3632dS0.c) {
                sb.append("Pichhli game khatam ho chuki. ");
            }
            wt1.getClass();
            sb.append(AbstractC4986iW.c(ft0, h(c3632dS0)));
            sb.append("Boss ki gotiyan: ");
            sb.append(AbstractC4986iW.o(ft0, c3632dS0.d));
            sb.append(' ');
            z = c3632dS0.c;
            if (z) {
                sb.append(r(c3632dS0));
            }
            GT0 gt0 = c3632dS0.m;
            StringBuilder sbH = AbstractC6079mb1.h("Boss ne ab tak ", gt0.a, " game khele, ");
            sbH.append(gt0.b);
            sbH.append(" jeete. ");
            sb.append(sbH.toString());
            if (z) {
                if (zBooleanValue) {
                    str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
                } else {
                    str = "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ";
                }
                sb.append(str);
            }
            sb.append("Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
            return AbstractC0094Ax.r("success", "message", sb.toString(), true);
        }
        Gg3.i(objO);
        C7916tS0 c7916tS0 = C7916tS0.a;
        vt0.R = this;
        vt0.W = 1;
        objO = c7916tS0.o(vt0);
        if (objO == xu) {
            return xu;
        }
        wt0 = this;
        C3632dS0 c3632dS1 = (C3632dS0) objO;
        ft0 = c3632dS1.b;
        if (ft0 == null) {
            return AbstractC0094Ax.r("success", "message", "Abhi koi Ludo game nahi chal rahi. ludo_start se shuru karo.", true);
        }
        if (c3632dS1.c) {
            GD0 gd0 = c;
            Context context = wt0.a;
            vt0.R = wt0;
            vt0.S = c3632dS1;
            vt0.T = ft0;
            vt0.W = 2;
            Object objF = gd0.F(context, vt0);
            if (objF == xu) {
                return xu;
            }
            ft1 = ft0;
            WT0 wt2 = wt0;
            c3632dS0 = c3632dS1;
            objO = objF;
            wt1 = wt2;
            zBooleanValue = ((Boolean) objO).booleanValue();
            ft0 = ft1;
        } else {
            WT0 wt3 = wt0;
            c3632dS0 = c3632dS1;
            zBooleanValue = false;
            wt1 = wt3;
        }
        sb = new StringBuilder();
        if (!c3632dS0.c) {
            sb.append("Pichhli game khatam ho chuki. ");
        }
        wt1.getClass();
        sb.append(AbstractC4986iW.c(ft0, h(c3632dS0)));
        sb.append("Boss ki gotiyan: ");
        sb.append(AbstractC4986iW.o(ft0, c3632dS0.d));
        sb.append(' ');
        z = c3632dS0.c;
        if (z) {
            sb.append(r(c3632dS0));
        }
        GT0 gt1 = c3632dS0.m;
        StringBuilder sbH2 = AbstractC6079mb1.h("Boss ne ab tak ", gt1.a, " game khele, ");
        sbH2.append(gt1.b);
        sbH2.append(" jeete. ");
        sb.append(sbH2.toString());
        if (z) {
            if (zBooleanValue) {
                str = "Ludo board Boss ke saamne screen pe khula hai (isi app me). ";
            } else {
                str = "Board abhi screen pe nahi aa paya (phone lock ho sakta hai): Boss se kaho app khol lein; bol ke bhi khel sakte hain. Koi doosri Ludo app KABHI mat kholna. ";
            }
            sb.append(str);
        }
        sb.append("Board aur dice app ke hain: jo yahan likha hai wahi hua hai; koi aur chaal, dice ya goti apne se mat banana.");
        return AbstractC0094Ax.r("success", "message", sb.toString(), true);
    }
}
