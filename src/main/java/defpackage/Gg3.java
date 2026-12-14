package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class Gg3 {
    public static C6986pz0 a;

    public static String a(int i) {
        return i == 0 ? "safed" : "kaali";
    }

    public static final NU1 b(Throwable th) {
        return new NU1(th);
    }

    public static String c(C6879pa2 c6879pa2) {
        String str;
        String strG;
        String str2;
        int i = c6879pa2.a;
        if (i < 200) {
            str = "baseline ke baayein kone se";
        } else if (i < 420) {
            str = "baseline ke thoda baayein se";
        } else if (i <= 580) {
            str = "baseline ke beech se";
        } else {
            str = i <= 800 ? "baseline ke thoda daayein se" : "baseline ke daayein kone se";
        }
        int i2 = c6879pa2.b;
        if (i2 <= 300 || i2 >= 35700) {
            strG = "seedha upar";
        } else if (i2 < 9000) {
            strG = AbstractC1329Mu.g("daayein taraf ", i2 / 100, " degree");
        } else if (i2 < 18000) {
            strG = "peeche ki taraf daayein";
        } else {
            strG = i2 < 27000 ? "peeche ki taraf baayein" : AbstractC1329Mu.g("baayein taraf ", (36000 - i2) / 100, " degree");
        }
        int i3 = c6879pa2.c;
        if (i3 < 300) {
            str2 = "halke se";
        } else if (i3 < 600) {
            str2 = "medium taakat se";
        } else {
            str2 = i3 < 850 ? "achhi taakat se" : "poori taakat se";
        }
        return AbstractC1258Mc0.k(str, ", ", strG, ", ", str2);
    }

    public static String d(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        return (string.length() == 0 || Pattern.compile("(?i)(^|[^a-z])maya([^a-z]|$)").matcher(string).find()) ? "dost" : string;
    }

    public static boolean e(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static String f(String str, C7414ra2 c7414ra2) {
        ArrayList arrayList = new ArrayList();
        int i = c7414ra2.a;
        if (c7414ra2.f) {
            arrayList.add("FOUL: striker pocket me chala gaya");
            List list = c7414ra2.g;
            int i2 = 0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((Number) it.next()).intValue() != 18 && (i2 = i2 + 1) < 0) {
                        AbstractC6820pM.p();
                        throw null;
                    }
                }
            }
            if (i2 > 0) {
                arrayList.add(i2 + " " + a(i) + " goti wapas centre pe");
            }
        } else {
            List list2 = c7414ra2.c;
            if (!list2.isEmpty()) {
                arrayList.add(list2.size() + " " + a(i) + " goti pocket");
            }
        }
        List list3 = c7414ra2.d;
        if (!list3.isEmpty()) {
            arrayList.add(list3.size() + " " + a(1 - i) + " goti bhi pocket ki (wo saamne wale ke khate me)");
        }
        int iC = AbstractC0094Ax.C(c7414ra2.h);
        if (iC == 1) {
            arrayList.add("QUEEN pocket! Ab agle shot me apni goti daal ke cover karni hai");
        } else if (iC == 2) {
            arrayList.add("QUEEN COVER ho gayi");
        } else if (iC == 3) {
            arrayList.add("queen pocket hui par pehle apni ek goti chahiye thi, isliye queen wapas centre pe");
        } else if (iC == 4) {
            arrayList.add("queen cover nahi hui, wapas centre pe");
        } else if (iC == 5) {
            arrayList.add("foul ki wajah se queen wapas centre pe");
        }
        if (c7414ra2.i) {
            arrayList.add("aakhri goti queen se pehle chali gayi thi, isliye ek goti wapas centre pe");
        }
        if (arrayList.isEmpty()) {
            arrayList.add("kuch pocket nahi hua");
        }
        return AbstractC7055qD2.k(str, ": ", AbstractC6552oM.Q(arrayList, ", ", null, null, null, 62), ".");
    }

    public static String g(C8387vC c8387vC, int i, String str) {
        String strR;
        String str2;
        String str3;
        String strE;
        int i2 = 1 - i;
        String strD = str != null ? d(str) : null;
        StringBuilder sb = new StringBuilder();
        String strA = a(i);
        int iD = c8387vC.d(i);
        String str4 = "tum";
        String str5 = strD == null ? "tum" : strD;
        String strA2 = a(i2);
        int iD2 = c8387vC.d(i2);
        StringBuilder sbL = AbstractC1329Mu.l("Score: Boss (", iD, strA, ") ", "/9, ");
        AbstractC0707Gu0.p(sbL, str5, " (", strA2, ") ");
        sbL.append(iD2);
        sbL.append("/9. ");
        sb.append(sbL.toString());
        String strConcat = strD == null ? "tumhari" : strD.concat(" ki");
        if (c8387vC.c[18]) {
            strR = "Queen abhi board pe hai. ";
        } else {
            boolean z = c8387vC.e;
            int i3 = c8387vC.d;
            if (z) {
                if (i3 == i) {
                    strConcat = "Boss ki";
                }
                strR = AbstractC6079mb1.e("Queen ", strConcat, " ho chuki. ");
            } else {
                if (i3 == i) {
                    str4 = "Boss";
                } else if (strD != null) {
                    str4 = strD;
                }
                strR = AbstractC8011tn2.r(AbstractC6079mb1.e("Queen pocket hai, ", str4, " ko cover karni hai. "), "tum ko", "tumhe", false);
            }
        }
        sb.append(strR);
        int i4 = c8387vC.g;
        if (i4 == i) {
            strE = "GAME KHATAM: Boss jeet gaye!";
        } else if (i4 == i2) {
            if (strD == null) {
                strE = "GAME KHATAM: tum jeet gayi.";
            } else {
                str2 = "GAME KHATAM: ";
                str3 = " jeet gaye.";
                strE = AbstractC6079mb1.e(str2, strD, str3);
            }
        } else if (c8387vC.f == i) {
            strE = "Ab Boss ki baari.";
        } else if (strD == null) {
            strE = "Ab tumhari baari.";
        } else {
            str2 = "Ab ";
            str3 = " ki baari.";
            strE = AbstractC6079mb1.e(str2, strD, str3);
        }
        sb.append(strE);
        return sb.toString();
    }

    public static String h(HA ha, int i) {
        String strG;
        int i2;
        int i3;
        String strConcat;
        String str;
        StringBuilder sb = new StringBuilder("SUGGESTION (simulator se check kiya, CHALA NAHI): ");
        sb.append(c(ha.b));
        sb.append(". ");
        int i4 = ha.e;
        if (i4 >= 0 && (i2 = ha.f) >= 0) {
            if (i4 == 18) {
                strConcat = "queen";
            } else {
                if (i4 < 9) {
                    i3 = 0;
                } else {
                    i3 = i4 < 18 ? 1 : 2;
                }
                strConcat = a(i3).concat(" goti");
            }
            if (i == 1) {
                i2 = 3 - i2;
            }
            if (i2 == 0) {
                str = "neeche baayein pocket";
            } else if (i2 != 1) {
                str = i2 != 2 ? "upar daayein pocket" : "upar baayein pocket";
            } else {
                str = "neeche daayein pocket";
            }
            sb.append(AbstractC6079mb1.f("Nishana: ", strConcat, ", ", str, " ki taraf. "));
        }
        C7414ra2 c7414ra2 = ha.d;
        if (c7414ra2 != null) {
            if (c7414ra2.f) {
                strG = "Isme foul ka khatra hai. ";
            } else {
                List list = c7414ra2.c;
                strG = list.isEmpty() ^ true ? AbstractC1329Mu.g("Simulator ke hisaab se ", list.size(), " goti jaani chahiye. ") : "Pocket pakka nahi, par board achha banta hai. ";
            }
            sb.append(strG);
        }
        sb.append("Board pe aim line dikh rahi hai. Boss khud maarein, ya bolein to tum maar do.");
        return sb.toString();
    }

    public static final void i(Object obj) {
        if (obj instanceof NU1) {
            throw ((NU1) obj).O;
        }
    }

    public static String j(int i, String str) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return "Boss ka shot";
        }
        if (iC == 1) {
            return "Tumhara shot";
        }
        if (iC == 2) {
            return "Boss ki jagah tumhara shot";
        }
        if (iC == 3) {
            return d(str).concat(" ka shot");
        }
        throw new C6288nN();
    }
}
