package defpackage;

import androidx.compose.ui.graphics.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: ih3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5040ih3 {
    public static String a(String str, String str2, ArrayList arrayList) {
        StringBuilder sb = new StringBuilder("[SYSTEM EVENT - dost ke saath chess, board ka haal] ");
        sb.append("Jab tum baat kar rahi thi, " + arrayList.size() + " chaalein chali gayi (purani se nayi): ");
        int i = 0;
        for (Object obj : arrayList) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC6820pM.q();
                throw null;
            }
            sb.append(i2 + ") " + ((String) obj) + ". ");
            i = i2;
        }
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(" Ye game Boss ke dost ke saath hai: tumhari baat sirf Boss ke phone pe hai, dost tak kuch nahi jaata. Ek-ek chaal mat ginao: chaho to ek line me abhi ka haal, phir chup. Koi tool mat chalao. Board pe yahi hua hai: koi aur chaal mat bolna, position khud se mat banana.");
        return sb.toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    public static String b(C3048bG c3048bG, String str) {
        String str2;
        String str3;
        String strC = c(str);
        String str4 = c3048bG.b;
        switch (str4.hashCode()) {
            case -1233453421:
                if (!str4.equals("draw_agreed")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "dono ne draw maana";
                }
                break;
            case -1094184492:
                if (!str4.equals("abandoned")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "ek khiladi lautke nahi aaya";
                }
                break;
            case -1012528669:
                if (!str4.equals("insufficient_material")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "mate karne layak mohre nahi bache";
                }
                break;
            case -934438288:
                if (!str4.equals("resign")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "resign kiya";
                }
                break;
            case 3178655:
                if (!str4.equals("gone")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "server pe game nahi mila";
                }
                break;
            case 3227604:
                if (!str4.equals("idle")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "15 minute koi chaal nahi";
                }
                break;
            case 399321101:
                str2 = "checkmate";
                if (!str4.equals("checkmate")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                }
                break;
            case 1403900299:
                if (!str4.equals("fifty_moves")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "50 chaal ka niyam";
                }
                break;
            case 1671773380:
                if (!str4.equals("dispute")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "dono phone ek chaal pe sehmat nahi the";
                }
                break;
            case 1694321777:
                if (!str4.equals("repetition")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                } else {
                    str2 = "same position teen baar";
                }
                break;
            case 1980782110:
                str2 = "stalemate";
                if (!str4.equals("stalemate")) {
                    if (str4.length() == 0) {
                        str4 = "-";
                    }
                    str2 = str4;
                }
                break;
            default:
                if (str4.length() == 0) {
                    str4 = "-";
                }
                str2 = str4;
                break;
        }
        int iC = AbstractC0094Ax.C(c3048bG.a);
        if (iC == 0) {
            str3 = "GAME KHATAM: Boss jeet gaye (";
        } else {
            if (iC == 1) {
                return AbstractC6079mb1.f("GAME KHATAM: ", strC, " jeet gaye (", str2, ").");
            }
            if (iC != 2) {
                if (iC == 3) {
                    return AbstractC6079mb1.e("Game beech me band ho gaya (", str2, "): koi jeeta ya haara nahi.");
                }
                if (iC == 4) {
                    return "Game khatam ho gaya.";
                }
                throw new C6288nN();
            }
            str3 = "GAME KHATAM: draw (";
        }
        return AbstractC6079mb1.e(str3, str2, ").");
    }

    public static String c(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            return "dost";
        }
        List listD0 = AbstractC5868ln2.d0(string.toLowerCase(Locale.ROOT), new char[]{' ', '-', '_', '.', ','}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return string;
        }
        for (String str2 : arrayList) {
            if (AbstractC2894ag3.b(str2, "maya") || AbstractC2894ag3.b(str2, "maaya")) {
                return "dost";
            }
        }
        return string;
    }

    public static final InterfaceC3170bi1 e(InterfaceC3170bi1 interfaceC3170bi1, float f) {
        return (f == 1.0f && f == 1.0f) ? interfaceC3170bi1 : a.b(interfaceC3170bi1, f, f, 0.0f, 0.0f, 0.0f, null, false, 131068);
    }

    public static String f(int i, boolean z, boolean z2, String str, C3048bG c3048bG) {
        String strE;
        String strC = c(str);
        if (c3048bG != null) {
            return b(c3048bG, strC);
        }
        if (AbstractC1258Mc0.b(i)) {
            return "Board ke niyam se game khatam (" + AbstractC1258Mc0.c(i) + ").";
        }
        if (z2) {
            strE = z ? "CHECK hai: Boss ka raja check me. " : AbstractC6079mb1.e("CHECK hai: ", strC, " ka raja check me. ");
        } else {
            strE = "";
        }
        return AbstractC3708dj.j(strE, z ? "Ab Boss ki baari." : AbstractC6079mb1.e("Ab ", strC, " ki baari (wo apne phone pe chalenge)."));
    }

    public static String g(int i, String str) {
        switch (AbstractC0094Ax.C(i)) {
            case 0:
                return "Abhi kisi dost ke saath chess game nahi chal rahi.";
            case 1:
                return "Is game me Boss khiladi nahi hain.";
            case 2:
                return "Ye game khatam ho chuki hai.";
            case 3:
                return AbstractC6079mb1.e("Abhi ", c(str), " ki baari hai, Boss ki nahi. Kuch nahi chala.");
            case 4:
                return "Ye chaal niyam se possible nahi. Kuch nahi chala.";
            case 5:
                return "Is game ki chaalein app padh nahi paya, isliye koi chaal nahi bheji.";
            case 6:
                return "Ye rated game hai: isme tum Boss ki jagah chaal nahi chal sakti. Boss khud chalein.";
            default:
                throw new C6288nN();
        }
    }

    public static void h(int i, int i2) {
        String strF;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strF = AbstractC5307jh3.F("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(AbstractC6494o8.j("negative size: ", i2));
                }
                strF = AbstractC5307jh3.F("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void i(int i, int i2, int i3) {
        String strJ;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strJ = j(i, "start index", i3);
            } else {
                strJ = (i2 < 0 || i2 > i3) ? j(i2, "end index", i3) : AbstractC5307jh3.F("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strJ);
        }
    }

    public static String j(int i, String str, int i2) {
        if (i < 0) {
            return AbstractC5307jh3.F("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return AbstractC5307jh3.F("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("negative size: ", i2));
    }

    public abstract void d();
}
