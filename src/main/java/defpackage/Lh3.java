package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class Lh3 {
    public static String a(String str, HO0 ho0, String str2) {
        StringBuilder sb = new StringBuilder("__maya_lf=\"");
        String strConcat = str2.concat("/.maya/live");
        sb.append(str2 + "/.maya/live/" + str + ".log");
        AbstractC0707Gu0.p(sb, "\"; __maya_lo=; __maya_le=; __maya_t0=0; __maya_live_end() { __maya_rc=$?; unset MAYA_RUN; exec >/dev/null 2>&1; __maya_i=0; while [ \"$__maya_i\" -lt 35 ] && { { [ -n \"$__maya_lo\" ] && kill -0 \"$__maya_lo\"; } || { [ -n \"$__maya_le\" ] && kill -0 \"$__maya_le\"; }; }; do if [ \"$__maya_i\" -lt 10 ]; then sleep 0.01; else sleep 0.1; fi; __maya_i=$((__maya_i+1)); done; __maya_t1=${EPOCHREALTIME:-0}; __maya_t1=${__maya_t1//[!0-9]/}; printf '%s rc=%s us=%s\\n' '#MAYA_LIVE1 end ", str, "' \"$__maya_rc\" \"$((__maya_t1-__maya_t0))\" >> \"$__maya_lf\" 2>/dev/null; }; if { command -v tee && mkdir -p \"", strConcat);
        sb.append("\" && printf '%s\\n' '");
        String str3 = ho0.c;
        boolean z = str3.length() > 1200;
        String str4 = ho0.a.O;
        Base64.Encoder encoder = Base64.getEncoder();
        Charset charset = SD.a;
        sb.append(AbstractC1329Mu.j(AbstractC0094Ax.n("#MAYA_LIVE1 begin ", str, " ", str4, " wd="), encoder.encodeToString(ho0.b.getBytes(charset)), " cmd=", Base64.getEncoder().encodeToString(AbstractC5868ln2.p0(1200, str3).getBytes(charset)), z ? " cut=1" : ""));
        sb.append("' > \"$__maya_lf\" && : > >(:); } >/dev/null 2>&1; then __maya_t0=${EPOCHREALTIME:-0}; __maya_t0=${__maya_t0//[!0-9]/}; export PYTHONUNBUFFERED=1; ");
        sb.append("exec > >(unset MAYA_RUN; export MAYA_TEE=" + str + "; exec tee -a \"$__maya_lf\" 2>/dev/null); __maya_lo=$!; ");
        sb.append("exec 2> >(unset MAYA_RUN; export MAYA_TEE=" + str + "; exec tee -a \"$__maya_lf\" >&2 2>/dev/null); __maya_le=$!; ");
        sb.append("trap __maya_live_end EXIT; fi");
        return sb.toString();
    }

    public static final EnumC6050mU1 b(GA2 ga2, int i) {
        if (ga2.a.a.length() != 0) {
            int iF = ga2.f(i);
            if ((i != 0 && iF == ga2.f(i - 1)) || (i != ga2.a.a.O.length() && iF == ga2.f(i + 1))) {
                return ga2.a(i);
            }
        }
        return ga2.j(i);
    }

    public static String c(String str, String str2) {
        return AbstractC5868ln2.Z(AbstractC6079mb1.f("export MAYA_RUN=", str, "; { echo $$ > \"", AbstractC6079mb1.f("${TMPDIR:-", str2, "/tmp}/maya-run-", str, ".pid"), "\"; } 2>/dev/null\n"), "\n");
    }

    /* JADX WARN: Code duplicated, block: B:255:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0172 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:286:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:291:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:? A[LOOP:4: B:81:0x021a->B:292:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x013c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0143  */
    /* JADX WARN: Code duplicated, block: B:51:0x0160  */
    /* JADX WARN: Code duplicated, block: B:57:0x0186  */
    /* JADX WARN: Code duplicated, block: B:59:0x0198  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0202  */
    /* JADX WARN: Code duplicated, block: B:77:0x020b  */
    /* JADX WARN: Code duplicated, block: B:80:0x0216  */
    /* JADX WARN: Code duplicated, block: B:83:0x0220  */
    public static QL d(String str) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        C6869pY0 c6869pY0B;
        ArrayList arrayList4;
        int i;
        int i2;
        String strF;
        int i3;
        int i4;
        ArrayList arrayList5;
        boolean z2;
        int i5;
        boolean zEquals;
        List listE;
        Iterator it;
        String strQ;
        String str2;
        int i6;
        int i7;
        ArrayList arrayList6;
        String strF2;
        String str3;
        String strF3;
        ArrayList arrayListB = B5.b(str);
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = new ArrayList();
        ArrayList arrayList18 = new ArrayList();
        List listE0 = AbstractC5868ln2.e0(AbstractC8011tn2.r(str, "\r\n", "\n", false), new String[]{"\n"});
        boolean z3 = false;
        boolean z4 = false;
        String str4 = null;
        String str5 = null;
        ArrayList arrayList19 = null;
        NL nl = null;
        int i8 = 0;
        while (i8 < listE0.size()) {
            String str6 = (String) listE0.get(i8);
            int i9 = i8 + 1;
            if (QL.s.e(str6)) {
                z3 = true;
            } else if (QL.t.e(str6)) {
                z3 = false;
            } else if (!z3 && (c6869pY0B = LQ1.b(QL.v, str6)) != null) {
                z = z3;
                String upperCase = ((String) ((C6333nY0) c6869pY0B.a()).get(1)).toUpperCase(Locale.ROOT);
                String string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B.a()).get(2)).toString(), '`', '\"', '\'', '*')).toString();
                arrayList3 = arrayList12;
                arrayList2 = arrayList17;
                switch (upperCase.hashCode()) {
                    case -224082915:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList2 = arrayList2;
                        if (upperCase.equals("SEARCH_WEB")) {
                            arrayList3 = arrayList3;
                            if (!AbstractC8011tn2.o(string)) {
                                arrayList3.add(string);
                            }
                        } else {
                            arrayList3 = arrayList3;
                        }
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList20 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList20;
                        break;
                    case -134269675:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        if (upperCase.equals("STEP_DONE")) {
                            C1083Kk0 c1083Kk0 = new C1083Kk0(LQ1.c(QL.y, string));
                            while (c1083Kk0.hasNext()) {
                                Integer numJ = AbstractC7743sn2.j(10, ((C6869pY0) c1083Kk0.next()).a.group());
                                if (numJ != null) {
                                    arrayList6 = arrayList2;
                                    arrayList6.add(Integer.valueOf(numJ.intValue()));
                                } else {
                                    arrayList6 = arrayList2;
                                }
                                arrayList2 = arrayList6;
                            }
                            arrayList2 = arrayList2;
                            arrayList3 = arrayList3;
                        } else {
                            arrayList3 = arrayList3;
                            arrayList2 = arrayList2;
                        }
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList21 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList21;
                        break;
                    case -83620058:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (!upperCase.equals("READ_URL")) {
                            arrayList14 = arrayList4;
                        } else if (AbstractC8011tn2.u(string, "http://", false) || AbstractC8011tn2.u(string, "https://", false)) {
                            arrayList14 = arrayList4;
                            arrayList14.add(string);
                            arrayList3 = arrayList3;
                            arrayList2 = arrayList2;
                        } else {
                            arrayList3 = arrayList3;
                            arrayList2 = arrayList2;
                            arrayList14 = arrayList4;
                        }
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList22 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList22;
                        break;
                    case 65113:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("ASK") && str4 == null && AbstractC5868ln2.y(string, '?')) {
                            i8 = i9;
                            str4 = string;
                            z3 = z;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList2;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            arrayList14 = arrayList4;
                        } else {
                            arrayList14 = arrayList4;
                            i8 = i9;
                            z3 = z;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            ArrayList arrayList23 = arrayList2;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList23;
                        }
                        break;
                    case 81515:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("RUN") && (!AbstractC8011tn2.o(string))) {
                            arrayList15.add(string);
                        }
                        arrayList14 = arrayList4;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList24 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList24;
                        break;
                    case 2104194:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("DONE") && str5 == null) {
                            i8 = i9;
                            str5 = string;
                            z3 = z;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList2;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            arrayList14 = arrayList4;
                        } else {
                            arrayList14 = arrayList4;
                            i8 = i9;
                            z3 = z;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            ArrayList arrayList25 = arrayList2;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList25;
                        }
                        break;
                    case 2196182:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("GREP") && (!AbstractC8011tn2.o(string))) {
                            arrayList8.add(string);
                        }
                        arrayList14 = arrayList4;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList26 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList26;
                        break;
                    case 2336926:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("LIST")) {
                            i8 = i9;
                            z3 = z;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList2;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            arrayList14 = arrayList4;
                            z4 = true;
                        } else {
                            arrayList14 = arrayList4;
                            i8 = i9;
                            z3 = z;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            ArrayList arrayList27 = arrayList2;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList27;
                        }
                        break;
                    case 2342559:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("LOOK")) {
                            arrayList16.add(string);
                        }
                        arrayList14 = arrayList4;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList28 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList28;
                        break;
                    case 2402290:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("NOTE") && (!AbstractC8011tn2.o(string))) {
                            arrayList10.add(string);
                        }
                        arrayList14 = arrayList4;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList29 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList29;
                        break;
                    case 2458409:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("PLAN")) {
                            ArrayList arrayList30 = new ArrayList();
                            if (AbstractC5868ln2.y(string, '|')) {
                                List listD0 = AbstractC5868ln2.d0(string, new char[]{'|'}, 0, 6);
                                ArrayList arrayList31 = new ArrayList(AbstractC7088qM.r(listD0, 10));
                                Iterator it2 = listD0.iterator();
                                while (it2.hasNext()) {
                                    AbstractC0094Ax.w((String) it2.next(), arrayList31);
                                }
                                ArrayList arrayList32 = new ArrayList();
                                for (Object obj : arrayList31) {
                                    if (((String) obj).length() > 0) {
                                        arrayList32.add(obj);
                                    }
                                }
                                Iterator it3 = arrayList32.iterator();
                                while (it3.hasNext()) {
                                    arrayList30.add((String) it3.next());
                                }
                                i = 1;
                            } else {
                                i = 1;
                                if (!AbstractC8011tn2.o(string)) {
                                    arrayList30.add(string);
                                }
                            }
                            int i10 = !arrayList30.isEmpty() ? 1 : 0;
                            int i11 = i9;
                            while (true) {
                                if (i11 < listE0.size()) {
                                    String str7 = (String) listE0.get(i11);
                                    if (!AbstractC8011tn2.o(str7)) {
                                        C6869pY0 c6869pY0B2 = LQ1.b(QL.x, str7);
                                        if (c6869pY0B2 != null) {
                                            String string2 = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B2.a()).get(i)).toString();
                                            char[] cArr = new char[i];
                                            cArr[0] = '*';
                                            String string3 = AbstractC5868ln2.s0(AbstractC5868ln2.t0(string2, cArr)).toString();
                                            C6869pY0 c6869pY0B3 = LQ1.b(QL.v, str7);
                                            if (c6869pY0B3 != null) {
                                                i2 = 1;
                                                if (!((String) ((C6333nY0) c6869pY0B3.a()).get(1)).toUpperCase(Locale.ROOT).equals("PLAN")) {
                                                }
                                            } else {
                                                i2 = 1;
                                            }
                                            if (string3.length() > 0) {
                                                arrayList30.add(string3);
                                            }
                                            i11 += i2;
                                            i = i2;
                                            i10 = i;
                                        }
                                    } else if (i10 == 0) {
                                        i11 += i;
                                    }
                                }
                                i2 = i;
                            }
                            if (((arrayList30.isEmpty() ? 1 : 0) ^ i2) != 0) {
                                ArrayList arrayList33 = new ArrayList(AbstractC6552oM.l0(arrayList30, 20));
                                i8 = i11;
                                arrayList19 = arrayList33;
                            } else {
                                i8 = i11;
                            }
                            z3 = z;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList2;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            arrayList14 = arrayList4;
                        } else {
                            arrayList14 = arrayList4;
                            i8 = i9;
                            z3 = z;
                            arrayList11 = arrayList;
                            arrayList9 = arrayList9;
                            ArrayList arrayList210 = arrayList2;
                            arrayList12 = arrayList3;
                            arrayList17 = arrayList210;
                        }
                        break;
                    case 2511254:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("READ") && (strF2 = XJ.f(string)) != null) {
                            arrayList7.add(new OL(strF2, 0, 0));
                        }
                        arrayList14 = arrayList4;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList211 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList211;
                        break;
                    case 72439519:
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        if (upperCase.equals("LINES")) {
                            C6869pY0 c6869pY0B4 = LQ1.b(QL.w, string);
                            Set set = XJ.a;
                            if (c6869pY0B4 != null && (str3 = (String) ((C6333nY0) c6869pY0B4.a()).get(1)) != null) {
                                string = str3;
                            }
                            String strF4 = XJ.f(string);
                            if (strF4 != null) {
                                if (c6869pY0B4 == null) {
                                    arrayList7.add(new OL(strF4, 0, 0));
                                } else {
                                    Integer numJ2 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0B4.a()).get(2));
                                    int iIntValue = numJ2 != null ? numJ2.intValue() : 0;
                                    Integer numJ3 = AbstractC7743sn2.j(10, (String) ((C6333nY0) c6869pY0B4.a()).get(3));
                                    arrayList7.add(new OL(strF4, iIntValue, numJ3 != null ? numJ3.intValue() : 0));
                                }
                            }
                        }
                        arrayList14 = arrayList4;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList212 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList212;
                        break;
                    case 82862015:
                        if (upperCase.equals("WRITE")) {
                            strF = XJ.f(string);
                            if (strF == null) {
                                i3 = i9;
                                while (i3 < listE0.size() && AbstractC8011tn2.o((CharSequence) listE0.get(i3))) {
                                    i3++;
                                }
                                if (i3 < listE0.size()) {
                                    arrayList = arrayList11;
                                    if (!QL.u.a((CharSequence) listE0.get(i3))) {
                                        i4 = i3 + 1;
                                        arrayList5 = new ArrayList();
                                        z2 = false;
                                        i5 = 0;
                                        while (true) {
                                            if (i4 < listE0.size()) {
                                                str2 = (String) listE0.get(i4);
                                                arrayList9 = arrayList9;
                                                i6 = i4 + 1;
                                                if (QL.u.a(str2)) {
                                                    i7 = i6;
                                                    arrayList4 = arrayList14;
                                                    if (AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.s0(str2).toString(), '`')).toString().length() > 0) {
                                                        i5++;
                                                    } else if (i5 > 0) {
                                                        i5--;
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    if (!z2) {
                                                        i4 = i7;
                                                    }
                                                } else {
                                                    i7 = i6;
                                                    arrayList4 = arrayList14;
                                                }
                                                arrayList5.add(str2);
                                                i4 = i7;
                                                arrayList9 = arrayList9;
                                                arrayList14 = arrayList4;
                                            } else {
                                                arrayList9 = arrayList9;
                                                arrayList4 = arrayList14;
                                            }
                                        }
                                        zEquals = upperCase.equals("APPEND");
                                        if (z2) {
                                            strQ = AbstractC6552oM.Q(arrayList5, "", null, null, DG.k0, 30);
                                            if (zEquals) {
                                                arrayList18.add(new PL(strF, strQ));
                                            } else {
                                                arrayList13.add(new PL(strF, strQ));
                                            }
                                        } else {
                                            listE = AbstractC6552oM.E(arrayList5);
                                            if (!listE.isEmpty()) {
                                                it = listE.iterator();
                                                while (it.hasNext()) {
                                                    if (!AbstractC8011tn2.o((String) it.next())) {
                                                        nl = new NL(strF, AbstractC6552oM.Q(listE, "", null, null, DG.j0, 30), zEquals);
                                                    }
                                                }
                                            }
                                        }
                                        i8 = i4;
                                        z3 = z;
                                        arrayList12 = arrayList3;
                                        arrayList17 = arrayList2;
                                        arrayList11 = arrayList;
                                        arrayList9 = arrayList9;
                                        arrayList14 = arrayList4;
                                        break;
                                    }
                                }
                                i8 = i9;
                                z3 = z;
                                arrayList11 = arrayList;
                                arrayList9 = arrayList9;
                                ArrayList arrayList213 = arrayList2;
                                arrayList12 = arrayList3;
                                arrayList17 = arrayList213;
                                break;
                            }
                        }
                        arrayList = arrayList11;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList214 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList214;
                        break;
                    case 260298381:
                        if (upperCase.equals("REMEMBER") && (!AbstractC8011tn2.o(string))) {
                            arrayList11.add(string);
                        }
                        arrayList = arrayList11;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList215 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList215;
                        break;
                    case 1937228570:
                        if (upperCase.equals("APPEND")) {
                            strF = XJ.f(string);
                            if (strF == null) {
                                i3 = i9;
                                while (i3 < listE0.size()) {
                                    i3++;
                                }
                                if (i3 < listE0.size()) {
                                    arrayList = arrayList11;
                                    if (!QL.u.a((CharSequence) listE0.get(i3))) {
                                        i4 = i3 + 1;
                                        arrayList5 = new ArrayList();
                                        z2 = false;
                                        i5 = 0;
                                        while (true) {
                                            if (i4 < listE0.size()) {
                                                str2 = (String) listE0.get(i4);
                                                arrayList9 = arrayList9;
                                                i6 = i4 + 1;
                                                if (QL.u.a(str2)) {
                                                    i7 = i6;
                                                    arrayList4 = arrayList14;
                                                    if (AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.s0(str2).toString(), '`')).toString().length() > 0) {
                                                        i5++;
                                                    } else if (i5 > 0) {
                                                        i5--;
                                                    } else {
                                                        z2 = true;
                                                    }
                                                    if (!z2) {
                                                        i4 = i7;
                                                    }
                                                } else {
                                                    i7 = i6;
                                                    arrayList4 = arrayList14;
                                                }
                                                arrayList5.add(str2);
                                                i4 = i7;
                                                arrayList9 = arrayList9;
                                                arrayList14 = arrayList4;
                                            } else {
                                                arrayList9 = arrayList9;
                                                arrayList4 = arrayList14;
                                            }
                                        }
                                        zEquals = upperCase.equals("APPEND");
                                        if (z2) {
                                            strQ = AbstractC6552oM.Q(arrayList5, "", null, null, DG.k0, 30);
                                            if (zEquals) {
                                                arrayList18.add(new PL(strF, strQ));
                                            } else {
                                                arrayList13.add(new PL(strF, strQ));
                                            }
                                        } else {
                                            listE = AbstractC6552oM.E(arrayList5);
                                            if (!listE.isEmpty()) {
                                                it = listE.iterator();
                                                while (it.hasNext()) {
                                                    if (!AbstractC8011tn2.o((String) it.next())) {
                                                        nl = new NL(strF, AbstractC6552oM.Q(listE, "", null, null, DG.j0, 30), zEquals);
                                                    }
                                                }
                                            }
                                        }
                                        i8 = i4;
                                        z3 = z;
                                        arrayList12 = arrayList3;
                                        arrayList17 = arrayList2;
                                        arrayList11 = arrayList;
                                        arrayList9 = arrayList9;
                                        arrayList14 = arrayList4;
                                        break;
                                    }
                                }
                                i8 = i9;
                                z3 = z;
                                arrayList11 = arrayList;
                                arrayList9 = arrayList9;
                                ArrayList arrayList216 = arrayList2;
                                arrayList12 = arrayList3;
                                arrayList17 = arrayList216;
                                break;
                            }
                        }
                        arrayList = arrayList11;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList217 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList217;
                        break;
                    case 2012838315:
                        if (upperCase.equals("DELETE") && (strF3 = XJ.f(string)) != null) {
                            arrayList9.add(strF3);
                        }
                        arrayList = arrayList11;
                        i8 = i9;
                        z3 = z;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        ArrayList arrayList218 = arrayList2;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList218;
                        break;
                    default:
                        i8 = i9;
                        arrayList9 = arrayList9;
                        arrayList = arrayList11;
                        arrayList4 = arrayList14;
                        z3 = z;
                        arrayList12 = arrayList3;
                        arrayList17 = arrayList2;
                        arrayList11 = arrayList;
                        arrayList9 = arrayList9;
                        arrayList14 = arrayList4;
                        break;
                }
            } else {
                z = z3;
                arrayList9 = arrayList9;
                arrayList = arrayList11;
                ArrayList arrayList34 = arrayList12;
                arrayList2 = arrayList17;
                arrayList3 = arrayList34;
                i8 = i9;
                z3 = z;
                arrayList11 = arrayList;
                arrayList9 = arrayList9;
                ArrayList arrayList219 = arrayList2;
                arrayList12 = arrayList3;
                arrayList17 = arrayList219;
            }
            i8 = i9;
        }
        return new QL(arrayListB, arrayList7, arrayList8, arrayList9, arrayList10, arrayList11, str4, str5, z4, arrayList12, arrayList13, arrayList14, arrayList15, arrayList16, arrayList19, arrayList17, arrayList18, nl);
    }

    public static final int e(int i, int i2) {
        int iC = AbstractC0094Ax.C(i2);
        if (iC == 0) {
            return 1;
        }
        if (iC == 1) {
            int iC2 = AbstractC0094Ax.C(i);
            if (iC2 == 0) {
                return 1;
            }
            if (iC2 == 1) {
                return 2;
            }
            if (iC2 != 2) {
                throw new C6288nN();
            }
        } else if (iC != 2) {
            throw new C6288nN();
        }
        return 3;
    }

    public static String f(String str) {
        Object nu1;
        try {
            nu1 = new String(Base64.getDecoder().decode(str), SD.a);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return (String) nu1;
    }
}
