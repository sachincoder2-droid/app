package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: Qy2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1764Qy2 {
    public static final C1660Py2 a = new C1660Py2(1, "");
    public static final Set b = B52.i("/", "/data/data/com.termux/files/home", "/data/data/com.termux/files/usr", "/data/data/com.termux/files", "/data/data/com.termux", "/sdcard", "/storage/emulated/0", "/data/data/com.termux/files/home/storage");
    public static final LQ1 c = new LQ1("\\|\\s*(sudo\\s+)?(ba|z|)sh\\b");
    public static final LQ1 d = new LQ1("(^|[\\s|(])(sudo\\s+)?(ba|z|k|)sh\\b");
    public static final LQ1 e = new LQ1("https?://([^/?#\\s\"']+)");
    public static final Set f = B52.i("hermes-agent.nousresearch.com", "raw.githubusercontent.com", "github.com", "openclaw.ai", "get.openclaw.ai", "sh.rustup.rs", "deb.nodesource.com", "astral.sh", "getmaya.online");

    /* JADX WARN: Code duplicated, block: B:179:0x0385  */
    /* JADX WARN: Code duplicated, block: B:184:0x039f  */
    /* JADX WARN: Code duplicated, block: B:186:0x03af  */
    /* JADX WARN: Code duplicated, block: B:187:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:190:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:195:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:198:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:203:0x0414  */
    /* JADX WARN: Code duplicated, block: B:204:0x0419  */
    /* JADX WARN: Code duplicated, block: B:207:0x0423  */
    /* JADX WARN: Code duplicated, block: B:209:0x042f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0436  */
    /* JADX WARN: Code duplicated, block: B:216:0x0447  */
    /* JADX WARN: Code duplicated, block: B:221:0x045a  */
    /* JADX WARN: Code duplicated, block: B:227:0x047e  */
    /* JADX WARN: Code duplicated, block: B:234:0x049c  */
    /* JADX WARN: Code duplicated, block: B:247:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x040a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x03f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x044b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x046a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0454 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x048e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:? A[LOOP:9: B:225:0x0478->B:280:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static C1660Py2 a(String str) {
        String strL0;
        C1660Py2 c1660Py2;
        String str2;
        C1660Py2 c1660Py3;
        Iterator it;
        Iterator it2;
        boolean z;
        String strB;
        C1660Py2 c1660Py4;
        C1660Py2 c1660Py5;
        ArrayList arrayList;
        Iterator it3;
        String str3;
        ArrayList arrayList2;
        boolean z2;
        int i;
        Iterator it4;
        int i2;
        C1660Py2 c1660Py6;
        int i3 = 1;
        ?? r1 = 0;
        String string = AbstractC5868ln2.s0(str).toString();
        int length = string.length();
        C1660Py2 c1660Py7 = a;
        if (length == 0) {
            return c1660Py7;
        }
        List listE0 = AbstractC5868ln2.e0(string, new String[]{"&&", "||", ";", "\n"});
        int i4 = 10;
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listE0, 10));
        Iterator it5 = listE0.iterator();
        while (it5.hasNext()) {
            AbstractC0094Ax.w((String) it5.next(), arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (((String) obj).length() > 0) {
                arrayList4.add(obj);
            }
        }
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            String str4 = (String) it6.next();
            String strB2 = b(str4);
            if (strB2.length() != 0) {
                int i5 = 2;
                C1660Py2 c1660Py8 = AbstractC5868ln2.x(AbstractC8011tn2.r(AbstractC8011tn2.r(strB2, " ", "", r1), "\t", "", r1), ":(){:|:&}", r1) ? new C1660Py2(2, "Ye fork bomb hai — phone hang ho jayega.") : null;
                if (c1660Py8 != null) {
                    return c1660Py8;
                }
                String lowerCase = str4.toLowerCase(Locale.ROOT);
                if (AbstractC5868ln2.x(lowerCase, "curl ", r1) || AbstractC5868ln2.x(lowerCase, "wget ", r1)) {
                    boolean zA = c.a(lowerCase);
                    ?? r14 = ((AbstractC5868ln2.x(lowerCase, "$(", r1) || AbstractC5868ln2.x(lowerCase, "<(", r1)) && d.a(lowerCase)) ? i3 : r1;
                    if (zA || r14 != 0) {
                        C6869pY0 c6869pY0B = LQ1.b(e, lowerCase);
                        if (c6869pY0B == null || (str2 = (String) ((C6333nY0) c6869pY0B.a()).get(i3)) == null) {
                            strL0 = null;
                        } else {
                            String strJ0 = AbstractC5868ln2.j0(str2, '@', str2);
                            strL0 = AbstractC5868ln2.l0(strJ0, ':', strJ0);
                            if (((AbstractC8011tn2.o(strL0) ? 1 : 0) ^ i3) == 0) {
                                strL0 = null;
                            }
                        }
                        if (strL0 != null) {
                            Set set = f;
                            if (!(set instanceof Collection) || !set.isEmpty()) {
                                Iterator it7 = set.iterator();
                                while (true) {
                                    if (it7.hasNext()) {
                                        String str5 = (String) it7.next();
                                        if (!strL0.equals(str5)) {
                                            if (AbstractC8011tn2.l(strL0, "." + str5, r1)) {
                                            }
                                        }
                                        c1660Py2 = null;
                                    }
                                }
                            }
                        }
                        c1660Py2 = new C1660Py2(2, AbstractC6079mb1.e("Ye internet se script download karke seedha chala degi", strL0 != null ? AbstractC6079mb1.e(" (", strL0, " se)") : "", " — main URL bol ke sunati hoon, confirm kar lo."));
                    } else {
                        c1660Py2 = null;
                    }
                } else {
                    c1660Py2 = null;
                }
                if (c1660Py2 != null) {
                    return c1660Py2;
                }
                char[] cArr = new char[i3];
                cArr[r1] = '|';
                List listD0 = AbstractC5868ln2.d0(strB2, cArr, r1, 6);
                ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(listD0, i4));
                Iterator it8 = listD0.iterator();
                while (it8.hasNext()) {
                    AbstractC0094Ax.w((String) it8.next(), arrayList5);
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : arrayList5) {
                    if (((String) obj2).length() > 0) {
                        arrayList6.add(obj2);
                    }
                }
                Iterator it9 = arrayList6.iterator();
                while (it9.hasNext()) {
                    String strB3 = b((String) it9.next());
                    if (strB3.length() != 0) {
                        if (AbstractC8011tn2.u(strB3, "termux-reset", r1)) {
                            c1660Py3 = new C1660Py2(i5, "termux-reset poora Termux mita dega — saare packages, saari files, Ubuntu bhi. Dobara setup me ghanta lagega.");
                        } else if (AbstractC5868ln2.x(strB3, "proot-distro remove", r1) || AbstractC5868ln2.x(strB3, "proot-distro reset", r1)) {
                            String string2 = AbstractC5868ln2.s0(AbstractC5868ln2.i0(AbstractC5868ln2.i0(strB3, "remove", ""), "reset", "")).toString();
                            c1660Py3 = new C1660Py2(i5, AbstractC6079mb1.e("Ye Ubuntu", AbstractC8011tn2.o(string2) ^ true ? AbstractC6079mb1.e(" (", string2, ")") : "", " poora delete kar dega — uske andar ka saara setup aur data chala jayega, aur wapas download karne me 500 MB lagega."));
                        } else {
                            c1660Py3 = (AbstractC8011tn2.u(strB3, "mkfs", r1) || AbstractC5868ln2.x(strB3, " mkfs.", r1)) ? new C1660Py2(i5, "Ye filesystem format karne wali command hai.") : null;
                        }
                        if (c1660Py3 != null) {
                            return c1660Py3;
                        }
                        boolean zU = AbstractC8011tn2.u(strB3, "rm ", r1);
                        ?? r11 = b;
                        if (zU || strB3.equals("rm")) {
                            List listE1 = AbstractC5868ln2.e0(AbstractC5868ln2.s0(AbstractC5868ln2.X("rm", strB3)).toString(), new String[]{" "});
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj3 : listE1) {
                                if (!AbstractC8011tn2.o((String) obj3)) {
                                    arrayList7.add(obj3);
                                }
                            }
                            if (arrayList7.isEmpty()) {
                                it = it6;
                                it2 = it9;
                                z = false;
                            } else {
                                Iterator it10 = arrayList7.iterator();
                                while (true) {
                                    if (it10.hasNext()) {
                                        String str6 = (String) it10.next();
                                        if (AbstractC2894ag3.b(str6, "--recursive")) {
                                            it = it6;
                                            it2 = it9;
                                        } else {
                                            if (!AbstractC8011tn2.u(str6, "-", false) || AbstractC8011tn2.u(str6, "--", false)) {
                                                it = it6;
                                                it2 = it9;
                                            } else {
                                                it = it6;
                                                it2 = it9;
                                                if (AbstractC5868ln2.K(str6, 'r', 0, true, 2) >= 0) {
                                                }
                                            }
                                            it10 = it10;
                                            it6 = it;
                                            it9 = it2;
                                        }
                                        z = true;
                                    } else {
                                        it = it6;
                                        it2 = it9;
                                        z = false;
                                    }
                                }
                            }
                            ArrayList arrayList8 = new ArrayList();
                            for (Object obj4 : arrayList7) {
                                if (!AbstractC8011tn2.u((String) obj4, "-", false)) {
                                    arrayList8.add(obj4);
                                }
                            }
                            if (!arrayList8.isEmpty()) {
                                Iterator it11 = arrayList8.iterator();
                                while (true) {
                                    if (it11.hasNext()) {
                                        String str7 = (String) it11.next();
                                        String strC = c(str7);
                                        if (AbstractC8011tn2.l(strC, "/*", false)) {
                                            strB = AbstractC5868ln2.B(2, strC);
                                            if (strB.length() == 0) {
                                                strB = "/";
                                            }
                                        } else {
                                            strB = "";
                                        }
                                        if (r11.contains(strC) || (strB.length() > 0 && r11.contains(strB))) {
                                            c1660Py4 = new C1660Py2(2, AbstractC6079mb1.e("Ye '", str7, "' ko poora uda dega — wo tumhara pura Termux environment hai, koi backup nahi hai."));
                                        } else if (z && (strC.equals(".") || strC.equals("*") || strC.equals("./*"))) {
                                            c1660Py4 = new C1660Py2(2, "Ye is waqt jis folder me ho uska sab kuch mita dega — aur mujhe pata nahi ki tum kaunse folder me ho.");
                                        }
                                    }
                                }
                            }
                            if (c1660Py4 != null) {
                                return c1660Py4;
                            }
                            if (!AbstractC8011tn2.u(strB3, "dd ", false) && AbstractC5868ln2.x(strB3, "of=/dev/", false)) {
                                c1660Py5 = new C1660Py2(2, "Ye seedha block device pe likhegi — phone brick ho sakta hai.");
                            } else if (Pattern.compile("[>]\\s*/dev/(block|mmcblk|sd[a-z])").matcher(strB3).find()) {
                                c1660Py5 = new C1660Py2(2, "Ye phone ke raw storage pe likh rahi hai.");
                            } else {
                                c1660Py5 = null;
                            }
                            if (c1660Py5 != null) {
                                return c1660Py5;
                            }
                            if (!AbstractC8011tn2.u(strB3, "chmod ", false) || AbstractC8011tn2.u(strB3, "chown ", false)) {
                                List listD1 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(AbstractC5868ln2.h0(strB3, ' ', strB3)).toString(), new char[]{' '}, 0, 6);
                                arrayList = new ArrayList();
                                for (Object obj5 : listD1) {
                                    if (!AbstractC8011tn2.o((String) obj5)) {
                                        arrayList.add(obj5);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    i2 = 2;
                                    z2 = false;
                                    i = 1;
                                    c1660Py6 = null;
                                    break;
                                }
                                it3 = arrayList.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        i2 = 2;
                                        z2 = false;
                                        i = 1;
                                        c1660Py6 = null;
                                        break;
                                    }
                                    str3 = (String) it3.next();
                                    if (!AbstractC2894ag3.b(str3, "--recursive")) {
                                        if (!AbstractC8011tn2.u(str3, "-", false) && !AbstractC8011tn2.u(str3, "--", false)) {
                                            if (AbstractC5868ln2.K(str3, 'r', 0, true, 2) >= 0) {
                                            }
                                        }
                                    }
                                    arrayList2 = new ArrayList();
                                    for (Object obj6 : arrayList) {
                                        if (!AbstractC8011tn2.u((String) obj6, "-", false)) {
                                            arrayList2.add(obj6);
                                        }
                                    }
                                    z2 = false;
                                    i = 1;
                                    it4 = AbstractC6552oM.D(arrayList2, 1).iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            i2 = 2;
                                            c1660Py6 = null;
                                            break;
                                        }
                                        if (r11.contains(c((String) it4.next()))) {
                                            i2 = 2;
                                            c1660Py6 = new C1660Py2(2, "Poore Termux pe recursive permission change — iske baad aksar kuch chalta hi nahi, aur wapas theek karna mushkil hai.");
                                            break;
                                        }
                                    }
                                }
                            } else {
                                c1660Py6 = null;
                                i2 = 2;
                                z2 = false;
                                i = 1;
                            }
                            if (c1660Py6 != null) {
                                return c1660Py6;
                            }
                            i5 = i2;
                            r1 = z2;
                            i3 = i;
                            it6 = it;
                            it9 = it2;
                            i4 = 10;
                        } else {
                            it = it6;
                            it2 = it9;
                        }
                        c1660Py4 = null;
                        if (c1660Py4 != null) {
                            return c1660Py4;
                        }
                        if (!AbstractC8011tn2.u(strB3, "dd ", false)) {
                            if (Pattern.compile("[>]\\s*/dev/(block|mmcblk|sd[a-z])").matcher(strB3).find()) {
                                c1660Py5 = new C1660Py2(2, "Ye phone ke raw storage pe likh rahi hai.");
                            } else {
                                c1660Py5 = null;
                            }
                        } else if (Pattern.compile("[>]\\s*/dev/(block|mmcblk|sd[a-z])").matcher(strB3).find()) {
                            c1660Py5 = new C1660Py2(2, "Ye phone ke raw storage pe likh rahi hai.");
                        } else {
                            c1660Py5 = null;
                        }
                        if (c1660Py5 != null) {
                            return c1660Py5;
                        }
                        if (AbstractC8011tn2.u(strB3, "chmod ", false)) {
                            List listD2 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(AbstractC5868ln2.h0(strB3, ' ', strB3)).toString(), new char[]{' '}, 0, 6);
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (!AbstractC8011tn2.o((String) obj5)) {
                                    arrayList.add(obj5);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                i2 = 2;
                                z2 = false;
                                i = 1;
                                c1660Py6 = null;
                                break;
                            }
                            it3 = arrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    i2 = 2;
                                    z2 = false;
                                    i = 1;
                                    c1660Py6 = null;
                                    break;
                                }
                                str3 = (String) it3.next();
                                if (!AbstractC2894ag3.b(str3, "--recursive")) {
                                    if (!AbstractC8011tn2.u(str3, "-", false)) {
                                    }
                                }
                                arrayList2 = new ArrayList();
                                while (r1.hasNext()) {
                                    if (!AbstractC8011tn2.u((String) obj6, "-", false)) {
                                        arrayList2.add(obj6);
                                    }
                                }
                                z2 = false;
                                i = 1;
                                it4 = AbstractC6552oM.D(arrayList2, 1).iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i2 = 2;
                                        c1660Py6 = null;
                                        break;
                                    }
                                    if (r11.contains(c((String) it4.next()))) {
                                        i2 = 2;
                                        c1660Py6 = new C1660Py2(2, "Poore Termux pe recursive permission change — iske baad aksar kuch chalta hi nahi, aur wapas theek karna mushkil hai.");
                                        break;
                                    }
                                }
                            }
                        } else {
                            List listD3 = AbstractC5868ln2.d0(AbstractC5868ln2.s0(AbstractC5868ln2.h0(strB3, ' ', strB3)).toString(), new char[]{' '}, 0, 6);
                            arrayList = new ArrayList();
                            while (r1.hasNext()) {
                                if (!AbstractC8011tn2.o((String) obj5)) {
                                    arrayList.add(obj5);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                i2 = 2;
                                z2 = false;
                                i = 1;
                                c1660Py6 = null;
                                break;
                            }
                            it3 = arrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    i2 = 2;
                                    z2 = false;
                                    i = 1;
                                    c1660Py6 = null;
                                    break;
                                }
                                str3 = (String) it3.next();
                                if (!AbstractC2894ag3.b(str3, "--recursive")) {
                                    if (!AbstractC8011tn2.u(str3, "-", false)) {
                                    }
                                }
                                arrayList2 = new ArrayList();
                                while (r1.hasNext()) {
                                    if (!AbstractC8011tn2.u((String) obj6, "-", false)) {
                                        arrayList2.add(obj6);
                                    }
                                }
                                z2 = false;
                                i = 1;
                                it4 = AbstractC6552oM.D(arrayList2, 1).iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        i2 = 2;
                                        c1660Py6 = null;
                                        break;
                                    }
                                    if (r11.contains(c((String) it4.next()))) {
                                        i2 = 2;
                                        c1660Py6 = new C1660Py2(2, "Poore Termux pe recursive permission change — iske baad aksar kuch chalta hi nahi, aur wapas theek karna mushkil hai.");
                                        break;
                                    }
                                }
                            }
                        }
                        if (c1660Py6 != null) {
                            return c1660Py6;
                        }
                        i5 = i2;
                        r1 = z2;
                        i3 = i;
                        it6 = it;
                        it9 = it2;
                        i4 = 10;
                    }
                }
            }
        }
        return c1660Py7;
    }

    public static String b(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        while (true) {
            if (!AbstractC8011tn2.u(string, "sudo ", false) && !AbstractC8011tn2.u(string, "time ", false) && !AbstractC8011tn2.u(string, "nohup ", false)) {
                return AbstractC5868ln2.s0(Pattern.compile("\\s+").matcher(AbstractC2951au1.g("(^|\\s)~(/|\\s|$)", AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(string, "${HOME}", "/data/data/com.termux/files/home", false), "$HOME", "/data/data/com.termux/files/home", false), "${PREFIX}", "/data/data/com.termux/files/usr", false), "$PREFIX", "/data/data/com.termux/files/usr", false), "$1/data/data/com.termux/files/home$2")).replaceAll(" ")).toString();
            }
            string = AbstractC5868ln2.s0(AbstractC5868ln2.h0(string, ' ', string)).toString();
        }
    }

    public static String c(String str) {
        String strR = AbstractC8011tn2.r(AbstractC8011tn2.r(str, "\"", "", false), "'", "", false);
        if (strR.length() == 0) {
            return strR;
        }
        String strV0 = AbstractC5868ln2.v0(strR, '/');
        if (strV0.length() != 0) {
            return strV0;
        }
        if (AbstractC8011tn2.u(strR, "/", false)) {
            strR = "/";
        }
        return strR;
    }
}
