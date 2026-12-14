package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: lh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5843lh3 {
    public static final void a(ZE0 ze0, InterfaceC3170bi1 interfaceC3170bi1, C3332cK0 c3332cK0, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(2002163445);
        if ((i & 6) == 0) {
            i2 = (c7639sQ.i(ze0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c7639sQ.g(interfaceC3170bi1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c7639sQ.g(c3332cK0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= c7639sQ.i(interfaceC0555Fi0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC6647oh3.a(ZF2.m(-1488997347, c7639sQ, new b(c3332cK0, interfaceC3170bi1, interfaceC0555Fi0, T03.o(ze0, c7639sQ))), c7639sQ, 6);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new T8(ze0, interfaceC3170bi1, c3332cK0, interfaceC0555Fi0, i, 7);
        }
    }

    public static String b(int i, ArrayList arrayList, OE oe, LE le, String str) {
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT — chess, board ka haal] ");
        sb.append("Jab tak tum chup thi ya baat chal rahi thi, Boss ne board pe " + i + " chaalein chali aur app ne har ek pe tumhari jawabi chaal chal di. ");
        sb.append(i > arrayList.size() ? AbstractC1329Mu.g("Aakhri ", arrayList.size(), " (purani se nayi): ") : "Purani se nayi: ");
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            C5911ly1 c5911ly1 = (C5911ly1) obj;
            sb.append(i3 + ") Boss: " + ((String) c5911ly1.O) + "; tum: " + ((String) c5911ly1.P) + ". ");
            i2 = i3;
        }
        AbstractC2951au1.i("Boss ", oe.k == 0 ? "safed" : "kaala", " se khel rahe hain. ", sb);
        sb.append(k(oe.i, oe.g, oe.h, oe.k, oe.j));
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        if (le != null) {
            sb.append(d(le));
            sb.append(' ');
        }
        ME me = oe.m;
        if (me != null) {
            sb.append(i(me.d, me.e));
            sb.append(' ');
        }
        sb.append("Chaalein ek-ek karke mat ginao aur commentary mat karo. Jaise do log khelte hue baat karte hain: ek-do line me abhi ka haal bolo (kya khaas hua, kaun behtar khada hai), phir chup. Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return sb.toString();
    }

    public static String c(OE oe) {
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT — chess, Boss ne board pe chala] ");
        AI ai = oe.d;
        if (ai != null) {
            AbstractC2951au1.i("Boss: ", g(ai), ". ", sb);
        }
        LE le = oe.l;
        if (le != null) {
            sb.append(d(le));
            sb.append(' ');
        }
        AI ai2 = oe.f;
        if (ai2 != null) {
            AbstractC2951au1.i("Tumhari jawabi chaal (engine ne chuni, board pe chal di): ", g(ai2), ". ", sb);
        }
        sb.append(k(oe.i, oe.g, oe.h, oe.k, oe.j));
        sb.append(' ');
        ME me = oe.m;
        if (me != null) {
            sb.append(i(me.d, me.e));
            sb.append(' ');
        }
        sb.append((me == null && le == null) ? "JAWAB BAHUT CHHOTA rakho: bas apni chaal, ek chhoti line, 8-10 shabd (jaise 'maine ghoda f6 pe rakha'). Boss ki chaal mat dohrao, salah, taareef, taana ya sawaal mat jodo: wo agli chaal bolne ka intezaar kar rahe hain. Sirf check, checkmate ya mohra kaatne pe ek baat aur bol sakti ho. Ye niyam sirf chaal ke jawab ka hai: Boss kuch poochhen, samjhane ko kahen ya baat karna chahen to khul ke poora jawab do. " : "Ek-do chhoti lines me bolo. ");
        sb.append("Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return sb.toString();
    }

    public static String d(LE le) {
        String str;
        int iOrdinal = le.b.ordinal();
        if (iOrdinal == 2) {
            str = "thodi kamzor chaal";
        } else if (iOrdinal != 3) {
            str = iOrdinal != 4 ? "achhi chaal" : "badi galti (blunder)";
        } else {
            str = "galti (mistake)";
        }
        return NK.h(AbstractC0094Ax.n("COACH (engine ki raay, sach): Boss ki ye chaal ", str, " thi, lagbhag ", String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(((double) le.c) / 100.0d)}, 1)), " pyade ka nuksaan. Behtar tha: "), le.d, ". Ek hi line me pyaar se batao, lecture mat do.");
    }

    public static String e(DI di, String str, LI li) {
        String str2;
        String strConcat;
        KI ki = KI.a;
        if (li.equals(ki)) {
            strConcat = "SAHI";
        } else {
            switch (AbstractC0094Ax.C(((JI) li).a)) {
                case 0:
                    str2 = "ye chaal niyam se possible hi nahi.";
                    break;
                case 1:
                    str2 = "galat mohra chala.";
                    break;
                case 2:
                    str2 = "sahi mohra, par ye wo chaal nahi jo is step me chahiye.";
                    break;
                case 3:
                    str2 = "isse check nahi laga.";
                    break;
                case 4:
                    str2 = "check to hai ya chaal achhi hai, par raja abhi bhaag sakta hai: mate nahi hua.";
                    break;
                case 5:
                    str2 = "ye STALEMATE hai: raja ke paas chaal nahi par check bhi nahi, to game draw ho jaata. Mate chahiye.";
                    break;
                case 6:
                    str2 = "wahan bhi mohra kat sakta hai.";
                    break;
                case 7:
                    str2 = "ye ghar nahi.";
                    break;
                case 8:
                    str2 = "is step me ghar ka naam chahiye, chaal nahi (ya ulta).";
                    break;
                default:
                    throw new C6288nN();
            }
            strConcat = "GALAT: ".concat(str2);
        }
        String str3 = li.equals(ki) ? "Tareef karo, ek line me kyun sahi tha; aage ke liye chess_lesson action=next." : "Hint do, jawab mat batao; board wapas aa jayega, dobara try karne bolo.";
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT — chess lesson ");
        AbstractC0707Gu0.p(sb, di.a, "] Boss ne board pe kiya: ", str, ". App ne niyam se check kiya: ");
        return AbstractC1329Mu.i(strConcat, ". ", str3, sb);
    }

    public static String f(int[] iArr) {
        int i = 0;
        int i2 = 0;
        for (int i3 : iArr) {
            if (i3 != 0) {
                int i4 = i3 >> 3;
                int[] iArr2 = S53.a;
                if (i4 == 0) {
                    i += iArr2[i3 & 7];
                } else {
                    i2 += iArr2[i3 & 7];
                }
            }
        }
        int i5 = (i - i2) / 100;
        if (i5 > 0) {
            return AbstractC1329Mu.g("Material: safed ", i5, " pyade aage.");
        }
        return i5 < 0 ? AbstractC1329Mu.g("Material: kaala ", -i5, " pyade aage.") : "Material barabar.";
    }

    public static String g(AI ai) {
        String strK;
        int i = ai.f;
        if (i == 1) {
            strK = "castle, raja ki taraf (chhota)";
        } else if (i != 2) {
            String strH = h(ai.a);
            int i2 = ai.b;
            StringBuilder sb = new StringBuilder();
            sb.append((char) ((i2 & 7) + 97));
            sb.append((char) ((i2 >> 3) + 49));
            String string = sb.toString();
            int i3 = ai.c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((char) ((i3 & 7) + 97));
            sb2.append((char) ((i3 >> 3) + 49));
            strK = AbstractC1258Mc0.k(strH, " ", string, " se ", sb2.toString());
        } else {
            strK = "castle, wazir ki taraf (lamba)";
        }
        int i4 = ai.d;
        String strE = i4 != 0 ? AbstractC6079mb1.e(" — ", h(i4), " kaata") : "";
        int i5 = ai.e;
        String strE2 = i5 != 0 ? AbstractC6079mb1.e(" — ", h(i5), " bana") : "";
        StringBuilder sb3 = new StringBuilder();
        sb3.append(strK);
        sb3.append(strE);
        sb3.append(strE2);
        sb3.append(" (");
        return NK.h(sb3, ai.g, ")");
    }

    public static String h(int i) {
        switch (i) {
            case 1:
                return "pyada";
            case 2:
                return "ghoda";
            case 3:
                return "oont";
            case 4:
                return "haathi";
            case 5:
                return "wazir";
            case 6:
                return "raja";
            default:
                return "mohra";
        }
    }

    public static String i(int i, int i2) {
        int i3 = i2 - i;
        String str = i3 >= 0 ? "+" : "";
        StringBuilder sbK = AbstractC1329Mu.k(i, i2, "Boss ki rating ", " se ", " (");
        sbK.append(str);
        sbK.append(i3);
        sbK.append(").");
        return sbK.toString();
    }

    public static String j(AbstractC7731sk2 abstractC7731sk2) {
        String string;
        String str;
        if (abstractC7731sk2 instanceof C6660ok2) {
            return AbstractC6079mb1.e("Ye chaal saaf nahi — kai ho sakti hain: ", AbstractC6552oM.Q(((C6660ok2) abstractC7731sk2).b, ", ", null, null, null, 62), ". Koi chaal NAHI chali. Boss se poochho kaunsi (jaise mohre ka naam ya kahan se).");
        }
        if (!(abstractC7731sk2 instanceof C6928pk2)) {
            if (abstractC7731sk2.equals(C7196qk2.a)) {
                return "Isme koi chess chaal samajh nahi aayi. Chaal NAHI chali. Boss se chaal poochho (jaise 'e2 se e4' ya 'ghoda f3').";
            }
            if (abstractC7731sk2 instanceof C7463rk2) {
                return "";
            }
            throw new C6288nN();
        }
        C6928pk2 c6928pk2 = (C6928pk2) abstractC7731sk2;
        int iC = AbstractC0094Ax.C(c6928pk2.a);
        String string2 = "wahan";
        int i = c6928pk2.c;
        int i2 = c6928pk2.d;
        switch (iC) {
            case 0:
                StringBuilder sb = new StringBuilder();
                sb.append((char) ((i & 7) + 97));
                sb.append((char) ((i >> 3) + 49));
                string = sb.toString();
                str = " pe koi mohra hi nahi hai. Chaal NAHI chali; Boss se dobara poochho.";
                break;
            case 1:
                StringBuilder sb2 = new StringBuilder();
                sb2.append((char) ((i & 7) + 97));
                sb2.append((char) ((i >> 3) + 49));
                string = sb2.toString();
                str = " pe Boss ka nahi, tumhara mohra hai. Chaal NAHI chali; Boss se dobara poochho.";
                break;
            case 2:
                int i3 = c6928pk2.b;
                String strConcat = i3 != 0 ? h(i3).concat(" ") : "Wo mohra ";
                if (i2 >= 0) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append((char) ((i2 & 7) + 97));
                    sb3.append((char) ((i2 >> 3) + 49));
                    string2 = sb3.toString();
                }
                return NK.g(strConcat, string2, " tak niyam se nahi ja sakta. Chaal NAHI chali; Boss ko bata ke dobara poochho.");
            case 3:
                return "Is chaal se Boss ka raja check me rahega/aa jayega, isliye allowed nahi. Chaal NAHI chali.";
            case 4:
                if (i2 >= 0) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append((char) ((i2 & 7) + 97));
                    sb4.append((char) ((i2 >> 3) + 49));
                    string2 = sb4.toString();
                }
                return AbstractC6079mb1.e("Boss ka koi mohra ", string2, " pe nahi ja sakta. Chaal NAHI chali; dobara poochho.");
            case 5:
                return "Abhi castle allowed nahi (raja/haathi chal chuke, beech me mohra, ya check). Chaal NAHI chali.";
            case 6:
                return "Game khatam ho chuka hai; nayi game ke liye chess_start.";
            default:
                throw new C6288nN();
        }
        return AbstractC3708dj.j(string, str);
    }

    public static String k(boolean z, int i, int i2, int i3, int i4) {
        String strE;
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                if (z) {
                    strE = AbstractC6079mb1.e("CHECK hai — ", i4 == i3 ? "Boss ka raja" : "tumhara raja", " check me. ");
                } else {
                    strE = "";
                }
                return AbstractC3708dj.j(strE, i4 == i3 ? "Ab Boss ki baari." : "Ab tumhari baari.");
            case 1:
                return i2 == i3 ? "CHECKMATE — Boss jeet gaye." : "CHECKMATE — tum jeet gayi.";
            case 2:
                return "DRAW — stalemate (chal nahi sakte, par check bhi nahi).";
            case 3:
                return "DRAW — 50 chaal tak na koi kaat-peet hui na pyada chala.";
            case 4:
                return "DRAW — same position teen baar aa gayi.";
            case 5:
                return "DRAW — mate karne layak mohre hi nahi bache.";
            case 6:
                return i2 == i3 ? "Game khatam: tumne haar maan li." : "Game khatam: Boss ne resign kiya.";
            default:
                throw new C6288nN();
        }
    }

    public static String l(X23 x23) {
        StringBuilder sb = new StringBuilder(x23.g());
        for (int i = 0; i < x23.g(); i++) {
            byte bD = x23.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case TYPE_UINT32_VALUE:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append('\\');
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
