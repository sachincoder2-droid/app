package defpackage;

import java.io.File;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: wV0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8732wV0 {
    public static final List d = AbstractC6820pM.i("justdial.", "sulekha.", "indiamart.", "facebook.com", "instagram.com", "practo.", "google.com/maps", "yelp.");
    public final C2240Vn2 a;
    public final S12 b;
    public final InterfaceC0139Bi0 c;

    public C8732wV0(C2240Vn2 c2240Vn2, S12 s12, InterfaceC0139Bi0 interfaceC0139Bi0) {
        this.a = c2240Vn2;
        this.b = s12;
        this.c = interfaceC0139Bi0;
    }

    public static C4447gV0 b(String str) {
        return new C4447gV0(str, "", false, false);
    }

    public static String d(String str) {
        List listS = AbstractC5868ln2.S(str);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listS, 10));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.u0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str2 = (String) obj;
            if ((!AbstractC8011tn2.o(str2)) && !AbstractC8011tn2.u(AbstractC5868ln2.w0(str2).toString(), "```", false)) {
                arrayList2.add(obj);
            }
        }
        return AbstractC6552oM.Q(arrayList2, "\n", null, null, C3640dU0.W, 30).concat("\n");
    }

    public static String f() {
        return new SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).format(new Date());
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x01ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:59:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x01ef A[LOOP:1: B:57:0x01d6->B:62:0x01ef, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x0251 -> B:83:0x0256). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0286 -> B:88:0x028c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(java.util.List r26, defpackage.C5625ku r27, defpackage.InterfaceC4174fU r28) {
        /*
            Method dump skipped, instruction units count: 1091
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8732wV0.a(java.util.List, ku, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0187  */
    /* JADX WARN: Code duplicated, block: B:32:0x01ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x01ad -> B:34:0x01af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.lang.String r24, java.lang.String r25, defpackage.C5625ku r26, defpackage.InterfaceC4174fU r27) {
        /*
            Method dump skipped, instruction units count: 1482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8732wV0.c(java.lang.String, java.lang.String, ku, fU):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:103:0x042f  */
    /* JADX WARN: Code duplicated, block: B:108:0x0448  */
    /* JADX WARN: Code duplicated, block: B:110:0x045c  */
    /* JADX WARN: Code duplicated, block: B:113:0x0471  */
    /* JADX WARN: Code duplicated, block: B:116:0x047f  */
    /* JADX WARN: Code duplicated, block: B:119:0x048d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0493  */
    /* JADX WARN: Code duplicated, block: B:123:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:126:0x04be A[LOOP:3: B:124:0x04b8->B:126:0x04be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:138:0x0513 A[LOOP:5: B:136:0x050d->B:138:0x0513, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:142:0x054c  */
    /* JADX WARN: Code duplicated, block: B:147:0x056f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0572  */
    /* JADX WARN: Code duplicated, block: B:150:0x0576  */
    /* JADX WARN: Code duplicated, block: B:154:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:155:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:189:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x043b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x0429 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0558 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0546 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0156  */
    /* JADX WARN: Code duplicated, block: B:51:0x0175  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x017d  */
    /* JADX WARN: Code duplicated, block: B:58:0x01a6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x01df A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:72:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:77:0x0304 A[LOOP:8: B:75:0x02fe->B:77:0x0304, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x034f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:0x0350  */
    /* JADX WARN: Code duplicated, block: B:84:0x0358  */
    /* JADX WARN: Code duplicated, block: B:85:0x035b  */
    /* JADX WARN: Code duplicated, block: B:89:0x03df  */
    /* JADX WARN: Code duplicated, block: B:91:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:96:0x0407  */
    /* JADX WARN: Code duplicated, block: B:98:0x0415  */
    public final Object e(String str, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        C6321nV0 c6321nV0;
        C5625ku c5625ku2;
        C8732wV0 c8732wV0;
        C8454vS2 c8454vS2;
        C2487Xx1 c2487Xx1;
        Object nu1;
        Object objV0;
        Object nu2;
        String str2;
        String str3;
        C2487Xx1 c2487Xx2;
        C5625ku c5625ku3;
        C8732wV0 c8732wV1;
        C5320jk2 c5320jk2;
        Object objH;
        C5320jk2 c5320jk3;
        C8454vS2 c8454vS3;
        C5625ku c5625ku4;
        List list;
        W42 w42;
        StringBuilder sb;
        String strQ;
        ArrayList<C0119Bd0> arrayList;
        Iterator it;
        W42 w43;
        C8454vS2 c8454vS4;
        Object next;
        String str4;
        String str5;
        StringBuilder sb2;
        String str6;
        ArrayList arrayList2;
        Iterator it2;
        ArrayList arrayList3;
        Iterator it3;
        ArrayList arrayList4;
        C5320jk2 c5320jk4;
        ArrayList arrayList5;
        Object obj;
        String str7;
        ArrayList arrayList6;
        Iterator it4;
        String str8;
        Integer num;
        String str9;
        String str10;
        String str11;
        Object next2;
        Object next3;
        if (interfaceC4174fU instanceof C6321nV0) {
            c6321nV0 = (C6321nV0) interfaceC4174fU;
            int i = c6321nV0.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6321nV0.Y = i - Integer.MIN_VALUE;
            } else {
                c6321nV0 = new C6321nV0(this, interfaceC4174fU);
            }
        } else {
            c6321nV0 = new C6321nV0(this, interfaceC4174fU);
        }
        Object objH2 = c6321nV0.W;
        XU xu = XU.O;
        int i2 = c6321nV0.Y;
        if (i2 != 0) {
            if (i2 == 1) {
                c5625ku2 = (C5625ku) c6321nV0.S;
                C8732wV0 c8732wV2 = (C8732wV0) c6321nV0.R;
                Gg3.i(objH2);
                c8732wV0 = c8732wV2;
            } else if (i2 == 2) {
                C8454vS2 c8454vS5 = (C8454vS2) c6321nV0.T;
                C5625ku c5625ku5 = (C5625ku) c6321nV0.S;
                c8732wV0 = (C8732wV0) c6321nV0.R;
                Gg3.i(objH2);
                c8454vS2 = c8454vS5;
                c5625ku2 = c5625ku5;
                c2487Xx1 = (C2487Xx1) objH2;
                String str12 = c8454vS2.b.b;
                c8732wV0.getClass();
                try {
                    URI uri = new URI(str12);
                    nu1 = uri.getScheme() + "://" + uri.getAuthority();
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                objV0 = AbstractC5868ln2.v0(str12, '/');
                if (nu1 instanceof NU1) {
                    nu1 = objV0;
                }
                String str13 = (String) nu1;
                try {
                    nu2 = new URI(c8454vS2.b.b).getPath();
                } catch (Throwable th2) {
                    nu2 = new NU1(th2);
                }
                if (nu2 instanceof NU1) {
                    nu2 = null;
                }
                str2 = (String) nu2;
                if (str2 == null) {
                    str3 = "";
                } else {
                    str3 = str2;
                }
                c8732wV0.c.k("robots.txt, sitemap aur links check kar rahi hoon…");
                C7660sV0 c7660sV0 = new C7660sV0(str13, str3, c8732wV0, c2487Xx1, c8454vS2, null);
                c6321nV0.R = c8732wV0;
                c6321nV0.S = c5625ku2;
                c6321nV0.T = c8454vS2;
                c6321nV0.U = c2487Xx1;
                c6321nV0.Y = 3;
                objH2 = AbstractC8746wY2.h(c7660sV0, c6321nV0);
                if (objH2 == xu) {
                    return xu;
                }
                c2487Xx2 = c2487Xx1;
                C8732wV0 c8732wV3 = c8732wV0;
                c5625ku3 = c5625ku2;
                c8732wV1 = c8732wV3;
                C4179fV0 c4179fV0 = (C4179fV0) objH2;
                C5790lW1 c5790lW1 = c4179fV0.a;
                AX ax = AbstractC5651l00.a;
                C8196uV0 c8196uV0 = new C8196uV0(c8454vS2, c2487Xx2, c5790lW1, c4179fV0.b, c4179fV0.c, null);
                c6321nV0.R = c8732wV1;
                c6321nV0.S = c5625ku3;
                c6321nV0.T = c8454vS2;
                c6321nV0.U = c2487Xx2;
                c5320jk2 = c4179fV0.d;
                c6321nV0.V = c5320jk2;
                c6321nV0.Y = 4;
                objH = AbstractC5030if3.h(ax, c8196uV0, c6321nV0);
                if (objH == xu) {
                    return xu;
                }
                c5320jk3 = c5320jk2;
                objH2 = objH;
                c8454vS3 = c8454vS2;
                c5625ku4 = c5625ku3;
                list = (List) objH2;
                C8226uc0 c8226uc0 = c8454vS3.b;
                c8732wV1.getClass();
                w42 = new W42(c8226uc0, c2487Xx2, list, c5320jk3, f());
                File file = AbstractC3806e6.a;
                C8226uc0 c8226uc1 = c8454vS3.b;
                String str14 = c8226uc1.b;
                int iB = w42.b();
                int iC = w42.c();
                StringBuilder sbL = AbstractC1329Mu.l("SEO audit ", iB, str14, ": ", " problems, ");
                sbL.append(iC);
                sbL.append(" warnings");
                AbstractC3806e6.c(sbL.toString());
                c8732wV1.c.k("Fixes soch rahi hoon…");
                String strConcat = "You are an SEO consultant for small Indian businesses. You are given MEASURED facts about one web page. Suggest fixes. Rules: at most 8 short lines, each starting with '- ', in simple Hinglish (Roman script), technical terms in English. Where the title or meta description is weak, WRITE the replacement (title <= 60 chars, description <= 155). Most important first. Do not restate the findings, do not invent facts about the business, no headings, no emoji.\n\n".concat(AbstractC5833lf3.b(c5625ku4));
                sb = new StringBuilder();
                sb.append("URL: " + c8226uc1.b + "\nTITLE: " + c2487Xx2.a + "\nMETA DESCRIPTION: " + c2487Xx2.b + "\n");
                sb.append(AbstractC6079mb1.f("H1: ", AbstractC6552oM.Q(c2487Xx2.j, " | ", null, null, null, 62), "\nH2: ", AbstractC6552oM.Q(AbstractC6552oM.l0(c2487Xx2.k, 12), " | ", null, null, null, 62), "\n"));
                strQ = AbstractC6552oM.Q(c2487Xx2.q, ", ", null, null, null, 62);
                if (AbstractC8011tn2.o(strQ)) {
                    strQ = "none";
                }
                sb.append("WORDS: " + c2487Xx2.s + "\nSCHEMA: " + ((Object) strQ) + "\n\nFINDINGS:\n");
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    Iterator it5 = it;
                    if (((C0119Bd0) next).a != 1) {
                        arrayList.add(next);
                    }
                    it = it5;
                }
                for (C0119Bd0 c0119Bd0 : arrayList) {
                    StringBuilder sbB = AbstractC2868ab2.b("- ", c0119Bd0.b, ": ");
                    sbB.append(c0119Bd0.c);
                    sbB.append("\n");
                    sb.append(sbB.toString());
                }
                sb.append("\nPAGE TEXT (start):\n".concat(AbstractC5868ln2.p0(1500, c2487Xx2.t)));
                String string = sb.toString();
                c6321nV0.R = c8454vS3;
                c6321nV0.S = c5320jk3;
                c6321nV0.T = list;
                c6321nV0.U = w42;
                c6321nV0.V = null;
                c6321nV0.Y = 5;
                objH2 = C2240Vn2.r(c8732wV1.a, strConcat, string, c6321nV0);
                if (objH2 == xu) {
                    return xu;
                }
                w43 = w42;
                c8454vS4 = c8454vS3;
            } else if (i2 == 3) {
                C2487Xx1 c2487Xx3 = (C2487Xx1) c6321nV0.U;
                c8454vS2 = (C8454vS2) c6321nV0.T;
                c5625ku3 = (C5625ku) c6321nV0.S;
                C8732wV0 c8732wV4 = (C8732wV0) c6321nV0.R;
                Gg3.i(objH2);
                c2487Xx2 = c2487Xx3;
                c8732wV1 = c8732wV4;
                C4179fV0 c4179fV1 = (C4179fV0) objH2;
                C5790lW1 c5790lW2 = c4179fV1.a;
                AX ax2 = AbstractC5651l00.a;
                C8196uV0 c8196uV1 = new C8196uV0(c8454vS2, c2487Xx2, c5790lW2, c4179fV1.b, c4179fV1.c, null);
                c6321nV0.R = c8732wV1;
                c6321nV0.S = c5625ku3;
                c6321nV0.T = c8454vS2;
                c6321nV0.U = c2487Xx2;
                c5320jk2 = c4179fV1.d;
                c6321nV0.V = c5320jk2;
                c6321nV0.Y = 4;
                objH = AbstractC5030if3.h(ax2, c8196uV1, c6321nV0);
                if (objH == xu) {
                    return xu;
                }
                c5320jk3 = c5320jk2;
                objH2 = objH;
                c8454vS3 = c8454vS2;
                c5625ku4 = c5625ku3;
                list = (List) objH2;
                C8226uc0 c8226uc2 = c8454vS3.b;
                c8732wV1.getClass();
                w42 = new W42(c8226uc2, c2487Xx2, list, c5320jk3, f());
                File file2 = AbstractC3806e6.a;
                C8226uc0 c8226uc3 = c8454vS3.b;
                String str15 = c8226uc3.b;
                int iB2 = w42.b();
                int iC2 = w42.c();
                StringBuilder sbL2 = AbstractC1329Mu.l("SEO audit ", iB2, str15, ": ", " problems, ");
                sbL2.append(iC2);
                sbL2.append(" warnings");
                AbstractC3806e6.c(sbL2.toString());
                c8732wV1.c.k("Fixes soch rahi hoon…");
                String strConcat2 = "You are an SEO consultant for small Indian businesses. You are given MEASURED facts about one web page. Suggest fixes. Rules: at most 8 short lines, each starting with '- ', in simple Hinglish (Roman script), technical terms in English. Where the title or meta description is weak, WRITE the replacement (title <= 60 chars, description <= 155). Most important first. Do not restate the findings, do not invent facts about the business, no headings, no emoji.\n\n".concat(AbstractC5833lf3.b(c5625ku4));
                sb = new StringBuilder();
                sb.append("URL: " + c8226uc3.b + "\nTITLE: " + c2487Xx2.a + "\nMETA DESCRIPTION: " + c2487Xx2.b + "\n");
                sb.append(AbstractC6079mb1.f("H1: ", AbstractC6552oM.Q(c2487Xx2.j, " | ", null, null, null, 62), "\nH2: ", AbstractC6552oM.Q(AbstractC6552oM.l0(c2487Xx2.k, 12), " | ", null, null, null, 62), "\n"));
                strQ = AbstractC6552oM.Q(c2487Xx2.q, ", ", null, null, null, 62);
                if (AbstractC8011tn2.o(strQ)) {
                    strQ = "none";
                }
                sb.append("WORDS: " + c2487Xx2.s + "\nSCHEMA: " + ((Object) strQ) + "\n\nFINDINGS:\n");
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    Iterator it6 = it;
                    if (((C0119Bd0) next).a != 1) {
                        arrayList.add(next);
                    }
                    it = it6;
                }
                while (r1.hasNext()) {
                    StringBuilder sbB2 = AbstractC2868ab2.b("- ", c0119Bd0.b, ": ");
                    sbB2.append(c0119Bd0.c);
                    sbB2.append("\n");
                    sb.append(sbB2.toString());
                }
                sb.append("\nPAGE TEXT (start):\n".concat(AbstractC5868ln2.p0(1500, c2487Xx2.t)));
                String string2 = sb.toString();
                c6321nV0.R = c8454vS3;
                c6321nV0.S = c5320jk3;
                c6321nV0.T = list;
                c6321nV0.U = w42;
                c6321nV0.V = null;
                c6321nV0.Y = 5;
                objH2 = C2240Vn2.r(c8732wV1.a, strConcat2, string2, c6321nV0);
                if (objH2 == xu) {
                    return xu;
                }
                w43 = w42;
                c8454vS4 = c8454vS3;
            } else if (i2 == 4) {
                C5320jk2 c5320jk5 = c6321nV0.V;
                c2487Xx2 = (C2487Xx1) c6321nV0.U;
                c8454vS3 = (C8454vS2) c6321nV0.T;
                c5625ku4 = (C5625ku) c6321nV0.S;
                c8732wV1 = (C8732wV0) c6321nV0.R;
                Gg3.i(objH2);
                c5320jk3 = c5320jk5;
                list = (List) objH2;
                C8226uc0 c8226uc4 = c8454vS3.b;
                c8732wV1.getClass();
                w42 = new W42(c8226uc4, c2487Xx2, list, c5320jk3, f());
                File file3 = AbstractC3806e6.a;
                C8226uc0 c8226uc5 = c8454vS3.b;
                String str16 = c8226uc5.b;
                int iB3 = w42.b();
                int iC3 = w42.c();
                StringBuilder sbL3 = AbstractC1329Mu.l("SEO audit ", iB3, str16, ": ", " problems, ");
                sbL3.append(iC3);
                sbL3.append(" warnings");
                AbstractC3806e6.c(sbL3.toString());
                c8732wV1.c.k("Fixes soch rahi hoon…");
                String strConcat3 = "You are an SEO consultant for small Indian businesses. You are given MEASURED facts about one web page. Suggest fixes. Rules: at most 8 short lines, each starting with '- ', in simple Hinglish (Roman script), technical terms in English. Where the title or meta description is weak, WRITE the replacement (title <= 60 chars, description <= 155). Most important first. Do not restate the findings, do not invent facts about the business, no headings, no emoji.\n\n".concat(AbstractC5833lf3.b(c5625ku4));
                sb = new StringBuilder();
                sb.append("URL: " + c8226uc5.b + "\nTITLE: " + c2487Xx2.a + "\nMETA DESCRIPTION: " + c2487Xx2.b + "\n");
                sb.append(AbstractC6079mb1.f("H1: ", AbstractC6552oM.Q(c2487Xx2.j, " | ", null, null, null, 62), "\nH2: ", AbstractC6552oM.Q(AbstractC6552oM.l0(c2487Xx2.k, 12), " | ", null, null, null, 62), "\n"));
                strQ = AbstractC6552oM.Q(c2487Xx2.q, ", ", null, null, null, 62);
                if (AbstractC8011tn2.o(strQ)) {
                    strQ = "none";
                }
                sb.append("WORDS: " + c2487Xx2.s + "\nSCHEMA: " + ((Object) strQ) + "\n\nFINDINGS:\n");
                arrayList = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    next = it.next();
                    Iterator it7 = it;
                    if (((C0119Bd0) next).a != 1) {
                        arrayList.add(next);
                    }
                    it = it7;
                }
                while (r1.hasNext()) {
                    StringBuilder sbB3 = AbstractC2868ab2.b("- ", c0119Bd0.b, ": ");
                    sbB3.append(c0119Bd0.c);
                    sbB3.append("\n");
                    sb.append(sbB3.toString());
                }
                sb.append("\nPAGE TEXT (start):\n".concat(AbstractC5868ln2.p0(1500, c2487Xx2.t)));
                String string3 = sb.toString();
                c6321nV0.R = c8454vS3;
                c6321nV0.S = c5320jk3;
                c6321nV0.T = list;
                c6321nV0.U = w42;
                c6321nV0.V = null;
                c6321nV0.Y = 5;
                objH2 = C2240Vn2.r(c8732wV1.a, strConcat3, string3, c6321nV0);
                if (objH2 == xu) {
                    return xu;
                }
                w43 = w42;
                c8454vS4 = c8454vS3;
            } else {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                w43 = (W42) c6321nV0.U;
                list = (List) c6321nV0.T;
                c5320jk3 = (C5320jk2) c6321nV0.S;
                c8454vS4 = (C8454vS2) c6321nV0.R;
                Gg3.i(objH2);
            }
            C0785Hn2 c0785Hn2 = (C0785Hn2) objH2;
            str4 = c0785Hn2.a;
            if (str4 == null) {
                str5 = "";
            } else {
                str5 = str4;
            }
            sb2 = new StringBuilder();
            sb2.append("# SEO audit: ");
            C8226uc0 c8226uc6 = w43.a;
            sb2.append(AbstractC5868ln2.p0(80, c8226uc6.b));
            sb2.append("\n## Summary (measured ");
            str6 = w43.e;
            sb2.append(str6);
            sb2.append(")\n");
            int iB4 = w43.b();
            int iC4 = w43.c();
            int iA = w43.a();
            StringBuilder sbK = AbstractC1329Mu.k(iB4, iC4, "- ", " problems, ", " warnings, ");
            sbK.append(iA);
            sbK.append(" theek\n");
            sb2.append(sbK.toString());
            int i3 = c8226uc6.d / 1024;
            StringBuilder sb3 = new StringBuilder("- HTTP ");
            AbstractC0094Ax.x(sb3, c8226uc6.c, ", ", i3, " KB, ");
            sb3.append(c8226uc6.e);
            sb3.append(" ms (is phone ke network se)\n");
            sb2.append(sb3.toString());
            arrayList2 = new ArrayList();
            List list2 = w43.c;
            it2 = list2.iterator();
            while (it2.hasNext()) {
                next3 = it2.next();
                Iterator it8 = it2;
                if (((C0119Bd0) next3).a == 3) {
                    arrayList2.add(next3);
                }
                it2 = it8;
            }
            Sh3.b("Problems - pehle ye theek karo", sb2, arrayList2);
            arrayList3 = new ArrayList();
            it3 = list2.iterator();
            while (it3.hasNext()) {
                next2 = it3.next();
                Iterator it9 = it3;
                if (((C0119Bd0) next2).a == 2) {
                    arrayList3.add(next2);
                }
                it3 = it9;
            }
            Sh3.b("Warnings", sb2, arrayList3);
            arrayList4 = new ArrayList();
            for (Object obj2 : list2) {
                if (((C0119Bd0) obj2).a == 1) {
                    arrayList4.add(obj2);
                }
            }
            Sh3.b("Theek hai", sb2, arrayList4);
            c5320jk4 = w43.d;
            if (c5320jk4 != null) {
                sb2.append(AbstractC1329Mu.j(new StringBuilder("## Speed (measured: "), c5320jk4.e, ", ", str6, ")\n"));
                num = c5320jk4.a;
                if (num != null) {
                    AbstractC9355yo2.n("- Performance score: ", num.intValue(), "/100\n", sb2);
                }
                str9 = c5320jk4.b;
                if (!AbstractC8011tn2.o(str9)) {
                    AbstractC2951au1.i("- Largest Contentful Paint: ", str9, "\n", sb2);
                }
                str10 = c5320jk4.c;
                if (!AbstractC8011tn2.o(str10)) {
                    AbstractC2951au1.i("- Cumulative Layout Shift: ", str10, "\n", sb2);
                }
                str11 = c5320jk4.d;
                if (!AbstractC8011tn2.o(str11)) {
                    AbstractC2951au1.i("- Total Blocking Time: ", str11, "\n", sb2);
                }
            } else {
                sb2.append("## Speed\n- Core Web Vitals measure nahi ho paaye (PageSpeed ne jawab nahi diya) - koi number andaaze se nahi likha.\n");
            }
            if (!AbstractC8011tn2.o(str5)) {
                sb2.append("---\n## AI suggestions (measured nahi - approve tum karoge)\n");
                List listS = AbstractC5868ln2.S(str5);
                arrayList6 = new ArrayList(AbstractC7088qM.r(listS, 10));
                it4 = listS.iterator();
                while (it4.hasNext()) {
                    arrayList6.add(AbstractC5868ln2.x0(AbstractC5868ln2.s0((String) it4.next()).toString(), '-', '*', ' '));
                }
                ArrayList arrayList7 = new ArrayList();
                for (Object obj3 : arrayList6) {
                    str8 = (String) obj3;
                    if (str8.length() <= 0 && !AbstractC8011tn2.u(str8, "#", false)) {
                        arrayList7.add(obj3);
                    }
                }
                for (String str17 : AbstractC6552oM.l0(arrayList7, 14)) {
                    sb2.append("- ");
                    sb2.append(str17);
                    sb2.append('\n');
                }
            }
            String string4 = sb2.toString();
            String strP0 = AbstractC5868ln2.p0(60, c8454vS4.b.b);
            int iB5 = w43.b();
            int iC5 = w43.c();
            int iA2 = w43.a();
            arrayList5 = new ArrayList();
            for (Object obj4 : list) {
                if (((C0119Bd0) obj4).a == 3) {
                    arrayList5.add(obj4);
                }
            }
            String strQ2 = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList5, 3), " ", null, null, C3640dU0.X, 30);
            if (c5320jk3 == null) {
                str7 = " Speed (Core Web Vitals) measure nahi ho paayi.";
            } else {
                obj = c5320jk3.a;
                if (obj == null) {
                    obj = "?";
                }
                str7 = " Mobile performance score " + obj + "/100 (PageSpeed).";
            }
            StringBuilder sbL4 = AbstractC1329Mu.l("SEO audit ho gaya (", iB5, strP0, "): ", " problems, ");
            AbstractC0094Ax.x(sbL4, iC5, " warnings, ", iA2, " cheezein theek. ");
            AbstractC0707Gu0.p(sbL4, strQ2, str7, " Findings measured hain (", str6);
            sbL4.append("); fixes AI suggestions hain.");
            String string5 = sbL4.toString();
            return c0785Hn2.a() ? new C4447gV0(string5, string4, true, false) : new C4447gV0(AbstractC3708dj.j(string5, " Fix suggestions nahi ban paaye (AI brain ne jawab nahi diya) - measured report poori hai."), string4, true, true);
        }
        Gg3.i(objH2);
        FS2 fs2 = FS2.a;
        String strC = FS2.c(str);
        if (strC == null) {
            return b("\"" + str + "\" URL jaisa nahi lag raha - poora address do, jaise sharmadental.in");
        }
        this.c.k("Page khol rahi hoon…");
        c6321nV0.R = this;
        c5625ku2 = c5625ku;
        c6321nV0.S = c5625ku2;
        c6321nV0.Y = 1;
        objH2 = AbstractC5030if3.h(AbstractC5651l00.b, new AS2(strC, null), c6321nV0);
        if (objH2 == xu) {
            return xu;
        }
        c8732wV0 = this;
        AbstractC9258yS2 abstractC9258yS2 = (AbstractC9258yS2) objH2;
        if (!(abstractC9258yS2 instanceof C8454vS2)) {
            if (abstractC9258yS2 instanceof C7918tS2) {
                int i4 = ((C7918tS2) abstractC9258yS2).a;
                String str18 = "Site ne HTTP " + i4 + " diya - page khula nahi." + (i4 == 403 ? " (403 = site bots ko rok rahi hai; browser me khul raha ho to bhi audit nahi ho sakta.)" : "");
                c8732wV0.getClass();
                return b(str18);
            }
            if (abstractC9258yS2 instanceof C8186uS2) {
                String str19 = "Ye web page nahi hai (" + ((C8186uS2) abstractC9258yS2).a + ") - kisi page ka URL do, file ka nahi.";
                c8732wV0.getClass();
                return b(str19);
            }
            if (AbstractC2894ag3.b(abstractC9258yS2, C8722wS2.a)) {
                c8732wV0.getClass();
                return b("Page 3 MB se bada hai - audit nahi kiya.");
            }
            if (abstractC9258yS2 instanceof C8990xS2) {
                String str20 = "Site tak pahunch nahi paayi (" + AbstractC5868ln2.p0(80, ((C8990xS2) abstractC9258yS2).a) + ") - URL aur internet check karo.";
                c8732wV0.getClass();
                return b(str20);
            }
            if (!(abstractC9258yS2 instanceof C7650sS2)) {
                throw new C6288nN();
            }
            String str21 = "Ye address main nahi khol sakti: " + AbstractC5868ln2.p0(100, ((C7650sS2) abstractC9258yS2).a) + ". Public website ka URL do.";
            c8732wV0.getClass();
            return b(str21);
        }
        C8454vS2 c8454vS6 = (C8454vS2) abstractC9258yS2;
        AX ax3 = AbstractC5651l00.a;
        C7928tV0 c7928tV0 = new C7928tV0(c8454vS6, null);
        c6321nV0.R = c8732wV0;
        c6321nV0.S = c5625ku2;
        c6321nV0.T = c8454vS6;
        c6321nV0.Y = 2;
        Object objH3 = AbstractC5030if3.h(ax3, c7928tV0, c6321nV0);
        if (objH3 == xu) {
            return xu;
        }
        c8454vS2 = c8454vS6;
        objH2 = objH3;
        c2487Xx1 = (C2487Xx1) objH2;
        String str110 = c8454vS2.b.b;
        c8732wV0.getClass();
        URI uri2 = new URI(str110);
        nu1 = uri2.getScheme() + "://" + uri2.getAuthority();
        objV0 = AbstractC5868ln2.v0(str110, '/');
        if (nu1 instanceof NU1) {
            nu1 = objV0;
        }
        String str111 = (String) nu1;
        nu2 = new URI(c8454vS2.b.b).getPath();
        if (nu2 instanceof NU1) {
            nu2 = null;
        }
        str2 = (String) nu2;
        if (str2 == null) {
            str3 = "";
        } else {
            str3 = str2;
        }
        c8732wV0.c.k("robots.txt, sitemap aur links check kar rahi hoon…");
        C7660sV0 c7660sV1 = new C7660sV0(str111, str3, c8732wV0, c2487Xx1, c8454vS2, null);
        c6321nV0.R = c8732wV0;
        c6321nV0.S = c5625ku2;
        c6321nV0.T = c8454vS2;
        c6321nV0.U = c2487Xx1;
        c6321nV0.Y = 3;
        objH2 = AbstractC8746wY2.h(c7660sV1, c6321nV0);
        if (objH2 == xu) {
            return xu;
        }
        c2487Xx2 = c2487Xx1;
        C8732wV0 c8732wV5 = c8732wV0;
        c5625ku3 = c5625ku2;
        c8732wV1 = c8732wV5;
        C4179fV0 c4179fV2 = (C4179fV0) objH2;
        C5790lW1 c5790lW3 = c4179fV2.a;
        AX ax4 = AbstractC5651l00.a;
        C8196uV0 c8196uV2 = new C8196uV0(c8454vS2, c2487Xx2, c5790lW3, c4179fV2.b, c4179fV2.c, null);
        c6321nV0.R = c8732wV1;
        c6321nV0.S = c5625ku3;
        c6321nV0.T = c8454vS2;
        c6321nV0.U = c2487Xx2;
        c5320jk2 = c4179fV2.d;
        c6321nV0.V = c5320jk2;
        c6321nV0.Y = 4;
        objH = AbstractC5030if3.h(ax4, c8196uV2, c6321nV0);
        if (objH == xu) {
            return xu;
        }
        c5320jk3 = c5320jk2;
        objH2 = objH;
        c8454vS3 = c8454vS2;
        c5625ku4 = c5625ku3;
        list = (List) objH2;
        C8226uc0 c8226uc7 = c8454vS3.b;
        c8732wV1.getClass();
        w42 = new W42(c8226uc7, c2487Xx2, list, c5320jk3, f());
        File file4 = AbstractC3806e6.a;
        C8226uc0 c8226uc8 = c8454vS3.b;
        String str112 = c8226uc8.b;
        int iB6 = w42.b();
        int iC6 = w42.c();
        StringBuilder sbL5 = AbstractC1329Mu.l("SEO audit ", iB6, str112, ": ", " problems, ");
        sbL5.append(iC6);
        sbL5.append(" warnings");
        AbstractC3806e6.c(sbL5.toString());
        c8732wV1.c.k("Fixes soch rahi hoon…");
        String strConcat4 = "You are an SEO consultant for small Indian businesses. You are given MEASURED facts about one web page. Suggest fixes. Rules: at most 8 short lines, each starting with '- ', in simple Hinglish (Roman script), technical terms in English. Where the title or meta description is weak, WRITE the replacement (title <= 60 chars, description <= 155). Most important first. Do not restate the findings, do not invent facts about the business, no headings, no emoji.\n\n".concat(AbstractC5833lf3.b(c5625ku4));
        sb = new StringBuilder();
        sb.append("URL: " + c8226uc8.b + "\nTITLE: " + c2487Xx2.a + "\nMETA DESCRIPTION: " + c2487Xx2.b + "\n");
        sb.append(AbstractC6079mb1.f("H1: ", AbstractC6552oM.Q(c2487Xx2.j, " | ", null, null, null, 62), "\nH2: ", AbstractC6552oM.Q(AbstractC6552oM.l0(c2487Xx2.k, 12), " | ", null, null, null, 62), "\n"));
        strQ = AbstractC6552oM.Q(c2487Xx2.q, ", ", null, null, null, 62);
        if (AbstractC8011tn2.o(strQ)) {
            strQ = "none";
        }
        sb.append("WORDS: " + c2487Xx2.s + "\nSCHEMA: " + ((Object) strQ) + "\n\nFINDINGS:\n");
        arrayList = new ArrayList();
        it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            Iterator it10 = it;
            if (((C0119Bd0) next).a != 1) {
                arrayList.add(next);
            }
            it = it10;
        }
        while (r1.hasNext()) {
            StringBuilder sbB4 = AbstractC2868ab2.b("- ", c0119Bd0.b, ": ");
            sbB4.append(c0119Bd0.c);
            sbB4.append("\n");
            sb.append(sbB4.toString());
        }
        sb.append("\nPAGE TEXT (start):\n".concat(AbstractC5868ln2.p0(1500, c2487Xx2.t)));
        String string6 = sb.toString();
        c6321nV0.R = c8454vS3;
        c6321nV0.S = c5320jk3;
        c6321nV0.T = list;
        c6321nV0.U = w42;
        c6321nV0.V = null;
        c6321nV0.Y = 5;
        objH2 = C2240Vn2.r(c8732wV1.a, strConcat4, string6, c6321nV0);
        if (objH2 == xu) {
            return xu;
        }
        w43 = w42;
        c8454vS4 = c8454vS3;
        C0785Hn2 c0785Hn3 = (C0785Hn2) objH2;
        str4 = c0785Hn3.a;
        if (str4 == null) {
            str5 = "";
        } else {
            str5 = str4;
        }
        sb2 = new StringBuilder();
        sb2.append("# SEO audit: ");
        C8226uc0 c8226uc9 = w43.a;
        sb2.append(AbstractC5868ln2.p0(80, c8226uc9.b));
        sb2.append("\n## Summary (measured ");
        str6 = w43.e;
        sb2.append(str6);
        sb2.append(")\n");
        int iB7 = w43.b();
        int iC7 = w43.c();
        int iA3 = w43.a();
        StringBuilder sbK2 = AbstractC1329Mu.k(iB7, iC7, "- ", " problems, ", " warnings, ");
        sbK2.append(iA3);
        sbK2.append(" theek\n");
        sb2.append(sbK2.toString());
        int i5 = c8226uc9.d / 1024;
        StringBuilder sb4 = new StringBuilder("- HTTP ");
        AbstractC0094Ax.x(sb4, c8226uc9.c, ", ", i5, " KB, ");
        sb4.append(c8226uc9.e);
        sb4.append(" ms (is phone ke network se)\n");
        sb2.append(sb4.toString());
        arrayList2 = new ArrayList();
        List list3 = w43.c;
        it2 = list3.iterator();
        while (it2.hasNext()) {
            next3 = it2.next();
            Iterator it11 = it2;
            if (((C0119Bd0) next3).a == 3) {
                arrayList2.add(next3);
            }
            it2 = it11;
        }
        Sh3.b("Problems - pehle ye theek karo", sb2, arrayList2);
        arrayList3 = new ArrayList();
        it3 = list3.iterator();
        while (it3.hasNext()) {
            next2 = it3.next();
            Iterator it12 = it3;
            if (((C0119Bd0) next2).a == 2) {
                arrayList3.add(next2);
            }
            it3 = it12;
        }
        Sh3.b("Warnings", sb2, arrayList3);
        arrayList4 = new ArrayList();
        while (r9.hasNext()) {
            if (((C0119Bd0) obj2).a == 1) {
                arrayList4.add(obj2);
            }
        }
        Sh3.b("Theek hai", sb2, arrayList4);
        c5320jk4 = w43.d;
        if (c5320jk4 != null) {
            sb2.append(AbstractC1329Mu.j(new StringBuilder("## Speed (measured: "), c5320jk4.e, ", ", str6, ")\n"));
            num = c5320jk4.a;
            if (num != null) {
                AbstractC9355yo2.n("- Performance score: ", num.intValue(), "/100\n", sb2);
            }
            str9 = c5320jk4.b;
            if (!AbstractC8011tn2.o(str9)) {
                AbstractC2951au1.i("- Largest Contentful Paint: ", str9, "\n", sb2);
            }
            str10 = c5320jk4.c;
            if (!AbstractC8011tn2.o(str10)) {
                AbstractC2951au1.i("- Cumulative Layout Shift: ", str10, "\n", sb2);
            }
            str11 = c5320jk4.d;
            if (!AbstractC8011tn2.o(str11)) {
                AbstractC2951au1.i("- Total Blocking Time: ", str11, "\n", sb2);
            }
        } else {
            sb2.append("## Speed\n- Core Web Vitals measure nahi ho paaye (PageSpeed ne jawab nahi diya) - koi number andaaze se nahi likha.\n");
        }
        if (!AbstractC8011tn2.o(str5)) {
            sb2.append("---\n## AI suggestions (measured nahi - approve tum karoge)\n");
            List listS2 = AbstractC5868ln2.S(str5);
            arrayList6 = new ArrayList(AbstractC7088qM.r(listS2, 10));
            it4 = listS2.iterator();
            while (it4.hasNext()) {
                arrayList6.add(AbstractC5868ln2.x0(AbstractC5868ln2.s0((String) it4.next()).toString(), '-', '*', ' '));
            }
            ArrayList arrayList8 = new ArrayList();
            while (r2.hasNext()) {
                str8 = (String) obj3;
                if (str8.length() <= 0) {
                }
            }
            while (r0.hasNext()) {
                sb2.append("- ");
                sb2.append(str17);
                sb2.append('\n');
            }
        }
        String string7 = sb2.toString();
        String strP1 = AbstractC5868ln2.p0(60, c8454vS4.b.b);
        int iB8 = w43.b();
        int iC8 = w43.c();
        int iA4 = w43.a();
        arrayList5 = new ArrayList();
        while (r7.hasNext()) {
            if (((C0119Bd0) obj4).a == 3) {
                arrayList5.add(obj4);
            }
        }
        String strQ3 = AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList5, 3), " ", null, null, C3640dU0.X, 30);
        if (c5320jk3 == null) {
            str7 = " Speed (Core Web Vitals) measure nahi ho paayi.";
        } else {
            obj = c5320jk3.a;
            if (obj == null) {
                obj = "?";
            }
            str7 = " Mobile performance score " + obj + "/100 (PageSpeed).";
        }
        StringBuilder sbL6 = AbstractC1329Mu.l("SEO audit ho gaya (", iB8, strP1, "): ", " problems, ");
        AbstractC0094Ax.x(sbL6, iC8, " warnings, ", iA4, " cheezein theek. ");
        AbstractC0707Gu0.p(sbL6, strQ3, str7, " Findings measured hain (", str6);
        sbL6.append("); fixes AI suggestions hain.");
        String string8 = sbL6.toString();
        if (c0785Hn3.a()) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:30:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d4 -> B:31:0x00db). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable g(defpackage.C5625ku r30, defpackage.InterfaceC4174fU r31) {
        /*
            Method dump skipped, instruction units count: 1150
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8732wV0.g(ku, fU):java.io.Serializable");
    }
}
