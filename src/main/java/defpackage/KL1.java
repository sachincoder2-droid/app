package defpackage;

import java.time.Instant;
import java.time.YearMonth;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class KL1 {
    public static final LQ1 a = new LQ1("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    public static final LQ1 b = new LQ1("(?<![\\d])(?:\\+?91[\\s-]?)?[6-9]\\d{4}[\\s-]?\\d{5}(?![\\d])");
    public static final LQ1 c;
    public static final LQ1 d;
    public static final Map e;
    public static final LQ1 f;
    public static final ArrayList g;
    public static final LQ1 h;
    public static final LQ1 i;
    public static final LQ1 j;
    public static final LQ1 k;
    public static final LQ1 l;
    public static final LQ1 m;
    public static final LQ1 n;
    public static final LQ1 o;
    public static final LQ1 p;
    public static final LQ1 q;
    public static final LQ1 r;
    public static final LQ1 s;
    public static final LQ1 t;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        c = new LQ1("(?:https?://)?(?:www\\.)?linkedin\\.com/in/[A-Za-z0-9_-]+/?", mq1);
        d = new LQ1("(\\d{1,2}(?:\\.\\d)?)\\s*\\+?\\s*(?:years?|yrs?|saal)(?:\\s+(?:and\\s+)?(\\d{1,2})\\s*(?:months?|mahine))?\\s*(?:of\\s+)?(?:total\\s+)?(?:work\\s+|professional\\s+|industry\\s+)?(?:experience|exp|ka\\s+experience|anubhav)", mq1);
        e = PU0.g(new C5911ly1("jan", 1), new C5911ly1("feb", 2), new C5911ly1("mar", 3), new C5911ly1("apr", 4), new C5911ly1("may", 5), new C5911ly1("jun", 6), new C5911ly1("jul", 7), new C5911ly1("aug", 8), new C5911ly1("sep", 9), new C5911ly1("sept", 9), new C5911ly1("oct", 10), new C5911ly1("nov", 11), new C5911ly1("dec", 12));
        f = new LQ1("(?:(jan|feb|mar|apr|may|jun|jul|aug|sept?|oct|nov|dec)[a-z]*\\.?\\s*[',]?\\s*)?((?:19|20)\\d{2})\\s*(?:-|–|—|to|till)\\s*(?:(present|current|now|till\\s+date|date|ongoing)|(?:(jan|feb|mar|apr|may|jun|jul|aug|sept?|oct|nov|dec)[a-z]*\\.?\\s*[',]?\\s*)?((?:19|20)\\d{2}))", mq1);
        List<C5911ly1> listI = AbstractC6820pM.i(new C5911ly1("(professional\\s+|career\\s+)?(summary|profile|objective|about\\s+me|career\\s+objective)", JL1.P), new C5911ly1("(work\\s+|professional\\s+|employment\\s+|job\\s+)?(experience|history|employment)|work\\s+history|career\\s+history|internships?", JL1.Q), new C5911ly1("(educational\\s+|academic\\s+)?(education|qualifications?|academics|academic\\s+background)", JL1.R), new C5911ly1("(technical\\s+|key\\s+|core\\s+|it\\s+|professional\\s+)?(skills?|skill\\s+set|technologies|competencies|tools)", JL1.S), new C5911ly1("languages?(\\s+known)?", JL1.T), new C5911ly1("(academic\\s+|key\\s+|personal\\s+)?projects?", JL1.U), new C5911ly1("certifications?|certificates?|courses|trainings?", JL1.V), new C5911ly1("personal\\s+(details|information|info|profile)|contact(\\s+details|\\s+information)?", JL1.W), new C5911ly1("hobbies|interests|achievements|awards|declaration|references|strengths", JL1.X));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        for (C5911ly1 c5911ly1 : listI) {
            arrayList.add(new C5911ly1(new LQ1(AbstractC6079mb1.e("^\\s*(?:", (String) c5911ly1.O, ")\\s*:?\\s*$"), mq1), (JL1) c5911ly1.P));
        }
        g = arrayList;
        h = new LQ1("^\\s*([A-Za-z][A-Za-z ]{1,30})\\s*:\\s*(.+)$");
        i = new LQ1("\\b(ltd|limited|pvt|private|inc|llp|llc|corp|corporation|technologies|technology|solutions|services|systems|labs|software|consultancy|consulting|infotech|tech|bank|group|industries|enterprises|global|digital|analytics|networks)\\b\\.?", mq1);
        j = new LQ1("\\b(engineer|developer|manager|analyst|intern|associate|consultant|lead|designer|executive|officer|specialist|architect|administrator|tester|trainee|programmer|accountant|teacher|clerk|assistant|head|director)\\b", mq1);
        k = new LQ1("\\s+(?:—|–|-|\\||@|at)\\s+|\\s*\\|\\s*");
        l = new LQ1("(?<![A-Za-z])(resume|cv|biodata|bio[\\s_-]?data|profile|curriculum)(?![A-Za-z])", mq1);
        m = new LQ1("\\b(?:naam|name)\\s+(?:is\\s+)?([\\p{L}][\\p{L} .]{1,40}?)\\s+(?:hai|h|he)\\b", mq1);
        n = new LQ1("\\bname\\s+is\\s+([\\p{L}][\\p{L} .]{1,40})", mq1);
        o = new LQ1("(?:^|\\s)(?:abhi\\s+|filhaal\\s+|ab\\s+)?([\\p{L}][\\p{L}, ]{1,40}?)\\s+(?:me|mein|mai|main)\\s+(?:reh|rah)", mq1);
        p = new LQ1("\\blives?\\s+in\\s+([\\p{L}][\\p{L}, ]{1,40})", mq1);
        q = new LQ1("(?:^|\\s)([\\p{L}][\\p{L}&. ]{1,40}?)\\s+(?:me|mein|mai|main)\\s+(?:kaam|job|naukri)\\s+kart", mq1);
        r = new LQ1("\\bworks?\\s+at\\s+([\\p{L}][\\p{L}&. ]{1,40})", mq1);
        s = new LQ1("\\bexpected\\s+(?:salary|ctc|package)\\s*(?:is|hai|:)?\\s*([^.;]{1,30})", mq1);
        t = new LQ1("^\\s*[-*]?\\s*([a-z_]+)\\s*[:=]\\s*(.+?)\\s*$");
    }

    public static boolean a(String str) {
        return i.a(str) && !j.a(str);
    }

    public static final boolean b(String str) {
        return str.length() < 70 && !AbstractC8011tn2.l(str, ".", false) && LQ1.b(f, str) == null && a(str) && k.h(0, str).size() == 1;
    }

    public static String c(List list) {
        if (list == null) {
            list = Q50.O;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC8159uM.u(new LQ1("\\s*[,;|•]\\s*").h(0, (String) it.next()), arrayList);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(AbstractC5868ln2.v0(AbstractC5868ln2.s0((String) it2.next()).toString(), '.'));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            String str = (String) obj;
            if (str.length() > 0 && str.length() < 60) {
                arrayList3.add(obj);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (hashSet.add(((String) obj2).toLowerCase(Locale.ROOT))) {
                arrayList4.add(obj2);
            }
        }
        return AbstractC6552oM.Q(arrayList4, ", ", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:176:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:252:0x0613  */
    /* JADX WARN: Code duplicated, block: B:254:0x0627  */
    /* JADX WARN: Code duplicated, block: B:255:0x0630  */
    /* JADX WARN: Code duplicated, block: B:258:0x0635 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x0637  */
    /* JADX WARN: Code duplicated, block: B:365:0x0234 A[EDGE_INSN: B:365:0x0234->B:92:0x0234 BREAK  A[LOOP:2: B:39:0x012a->B:90:0x0229], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x0234 A[EDGE_INSN: B:366:0x0234->B:92:0x0234 BREAK  A[LOOP:2: B:39:0x012a->B:90:0x0229, LOOP_LABEL: LOOP:2: B:39:0x012a->B:90:0x0229], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x0229 A[EDGE_INSN: B:371:0x0229->B:90:0x0229 BREAK  A[LOOP:4: B:78:0x01f0->B:374:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x0210  */
    /* JADX WARN: Code duplicated, block: B:86:0x021b A[LOOP:5: B:81:0x020a->B:86:0x021b, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v47 */
    public static ArrayList d(String str, long j2, ZoneId zoneId) {
        JL1 jl1;
        JL1 jl2;
        JL1 jl3;
        String str2;
        String str3;
        String strE;
        String str4;
        YearMonth yearMonthOf;
        String strE2;
        String string;
        boolean z;
        LinkedHashMap linkedHashMap;
        String str5;
        int i2;
        String str6;
        String str7;
        ?? r7;
        String string2;
        String str8;
        int i3;
        Object next;
        Iterator it;
        Iterator it2;
        String str9;
        String strT0;
        int i4;
        String str10 = "";
        List listD0 = AbstractC5868ln2.d0(AbstractC8011tn2.r(str, "\r", "", false), new char[]{'\n'}, 0, 6);
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
        Iterator it3 = listD0.iterator();
        while (it3.hasNext()) {
            arrayList.add(AbstractC5868ln2.s0(AbstractC5868ln2.x0(AbstractC5868ln2.s0((String) it3.next()).toString(), 8226, '*', '-', 9679, 9642)).toString());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        JL1 jl4 = JL1.O;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it4 = arrayList.iterator();
        JL1 jl5 = jl4;
        while (true) {
            boolean zHasNext = it4.hasNext();
            jl1 = JL1.V;
            jl2 = JL1.T;
            jl3 = JL1.S;
            if (!zHasNext) {
                break;
            }
            String str11 = (String) it4.next();
            if (str11.length() != 0) {
                JL1 jl1F = f(str11);
                if (jl1F != null) {
                    jl5 = jl1F;
                } else {
                    C6869pY0 c6869pY0B = LQ1.b(h, str11);
                    if (c6869pY0B != null) {
                        String lowerCase = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B.a()).get(1)).toString().toLowerCase(Locale.ROOT);
                        String string3 = AbstractC5868ln2.s0((String) ((C6333nY0) c6869pY0B.a()).get(2)).toString();
                        linkedHashMap3.putIfAbsent(lowerCase, string3);
                        JL1 jl1F2 = f((String) ((C6333nY0) c6869pY0B.a()).get(1));
                        if (jl1F2 == jl3 || jl1F2 == jl2 || jl1F2 == jl1) {
                            Object arrayList2 = linkedHashMap2.get(jl1F2);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                linkedHashMap2.put(jl1F2, arrayList2);
                            }
                            ((List) arrayList2).add(string3);
                        }
                    }
                    Object arrayList3 = linkedHashMap2.get(jl5);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap2.put(jl5, arrayList3);
                    }
                    ((List) arrayList3).add(str11);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        String strQ = (String) linkedHashMap3.get("name");
        Q50 q50 = Q50.O;
        if (strQ == null && (strQ = (String) linkedHashMap3.get("full name")) == null) {
            List list = (List) linkedHashMap2.get(jl4);
            if (list == null) {
                list = q50;
            }
            Iterator it5 = list.iterator();
            loop2: while (true) {
                if (!it5.hasNext()) {
                    str2 = str10;
                    next = null;
                    break;
                }
                next = it5.next();
                String str12 = (String) next;
                if (str12.length() <= 40) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= str12.length()) {
                            if (!AbstractC5868ln2.y(str12, '@') && !AbstractC5868ln2.y(str12, ':') && !AbstractC5868ln2.y(str12, '/')) {
                                List listO = AbstractC0094Ax.o("\\s+", 0, str12);
                                int size = listO.size();
                                it = it5;
                                if (2 <= size && size < 5 && f(str12) == null) {
                                    Set setI = B52.i("resume", "curriculum", "vitae", "cv", "developer", "engineer", "manager", "profile", "summary", "biodata");
                                    if (listO.isEmpty()) {
                                        str2 = str10;
                                        if (listO.isEmpty()) {
                                            break;
                                        }
                                        it2 = listO.iterator();
                                        do {
                                            if (it2.hasNext()) {
                                                break loop2;
                                            }
                                            str9 = (String) it2.next();
                                            strT0 = AbstractC5868ln2.t0(str9, '.');
                                            while (i4 < strT0.length()) {
                                                if (!Character.isLetter(strT0.charAt(i4))) {
                                                    break;
                                                }
                                            }
                                        } while (Character.isUpperCase(AbstractC5868ln2.E(str9)));
                                    } else {
                                        Iterator it6 = listO.iterator();
                                        while (true) {
                                            if (!it6.hasNext()) {
                                                str2 = str10;
                                                if (listO.isEmpty()) {
                                                    break;
                                                    break;
                                                }
                                                it2 = listO.iterator();
                                                do {
                                                    if (it2.hasNext()) {
                                                        break loop2;
                                                        break loop2;
                                                    }
                                                    str9 = (String) it2.next();
                                                    strT0 = AbstractC5868ln2.t0(str9, '.');
                                                    for (i4 = 0; i4 < strT0.length(); i4++) {
                                                        if (!Character.isLetter(strT0.charAt(i4))) {
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                } while (Character.isUpperCase(AbstractC5868ln2.E(str9)));
                                            } else {
                                                Iterator it7 = it6;
                                                str2 = str10;
                                                if (!setI.contains(AbstractC5868ln2.t0(((String) it6.next()).toLowerCase(Locale.ROOT), '.'))) {
                                                    it6 = it7;
                                                    str10 = str2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = str10;
                        } else if (!Character.isDigit(str12.charAt(i5))) {
                            i5++;
                        }
                        it = it5;
                        str2 = str10;
                    }
                } else {
                    it = it5;
                    str2 = str10;
                }
                it5 = it;
                str10 = str2;
            }
            String str13 = (String) next;
            strQ = str13 != null ? AbstractC6552oM.Q(AbstractC0094Ax.o("\\s+", 0, str13), " ", null, null, FI1.V, 30) : null;
        } else {
            str2 = "";
        }
        e("name", strQ, arrayList4);
        C6869pY0 c6869pY0B2 = LQ1.b(b, str);
        if (c6869pY0B2 != null) {
            e("phone", Pattern.compile("\\s+").matcher(c6869pY0B2.a.group()).replaceAll(" "), arrayList4);
        }
        C6869pY0 c6869pY0B3 = LQ1.b(a, str);
        if (c6869pY0B3 != null) {
            e("email", c6869pY0B3.a.group(), arrayList4);
        }
        C6869pY0 c6869pY0B4 = LQ1.b(c, str);
        if (c6869pY0B4 != null) {
            e("linkedin", c6869pY0B4.a.group(), arrayList4);
        }
        String str14 = (String) linkedHashMap3.get("location");
        if (str14 == null && (str14 = (String) linkedHashMap3.get("current location")) == null) {
            str14 = (String) linkedHashMap3.get("city");
        }
        e("city", str14 != null ? (String) AbstractC6552oM.K(AbstractC5868ln2.d0(str14, new char[]{','}, 0, 6)) : null, arrayList4);
        String str15 = (String) linkedHashMap3.get("address");
        if (str15 == null && (str15 = (String) linkedHashMap3.get("permanent address")) == null) {
            str15 = (String) linkedHashMap3.get("current address");
        }
        e("address", str15, arrayList4);
        String str16 = (String) linkedHashMap3.get("date of birth");
        if (str16 == null && (str16 = (String) linkedHashMap3.get("dob")) == null && (str16 = (String) linkedHashMap3.get("d.o.b")) == null) {
            str16 = (String) linkedHashMap3.get("birth date");
        }
        e("dob", str16, arrayList4);
        String str17 = (String) linkedHashMap3.get("gender");
        if (str17 == null) {
            str17 = (String) linkedHashMap3.get("sex");
        }
        e("gender", str17, arrayList4);
        e("notice_period", (String) linkedHashMap3.get("notice period"), arrayList4);
        String str18 = (String) linkedHashMap3.get("current ctc");
        if (str18 == null && (str18 = (String) linkedHashMap3.get("current salary")) == null) {
            str18 = (String) linkedHashMap3.get("ctc");
        }
        e("current_salary", str18, arrayList4);
        String str19 = (String) linkedHashMap3.get("expected ctc");
        if (str19 == null) {
            str19 = (String) linkedHashMap3.get("expected salary");
        }
        e("expected_salary", str19, arrayList4);
        List list2 = (List) linkedHashMap2.get(JL1.Q);
        if (list2 == null) {
            list2 = q50;
        }
        ArrayList arrayList5 = new ArrayList();
        Pattern patternCompile = Pattern.compile("\\s(at|@)\\s", C7324rE0.i(2));
        int i6 = 0;
        while (true) {
            int size2 = list2.size();
            LQ1 lq1 = f;
            if (i6 >= size2) {
                JL1 jl6 = jl1;
                LinkedHashMap linkedHashMap4 = linkedHashMap2;
                JL1 jl7 = jl2;
                Q50 q51 = q50;
                JL1 jl8 = jl3;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj : arrayList5) {
                    HL1 hl1 = (HL1) obj;
                    if (hl1.a != null || hl1.c != null) {
                        arrayList6.add(obj);
                    }
                }
                HL1 hl2 = (HL1) AbstractC6552oM.K(arrayList6);
                if (hl2 != null) {
                    e("current_company", hl2.b, arrayList4);
                    e("current_role", hl2.a, arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    e("work_history", AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList6, 6), "; ", null, null, FI1.U, 30), arrayList4);
                }
                C6869pY0 c6869pY0B5 = LQ1.b(d, str);
                if (c6869pY0B5 != null) {
                    Object obj2 = ((C6333nY0) c6869pY0B5.a()).get(2);
                    if (((String) obj2).length() <= 0) {
                        obj2 = null;
                    }
                    String str20 = (String) obj2;
                    str3 = ((C6333nY0) c6869pY0B5.a()).get(1) + " years" + ((str20 == null || (strE2 = AbstractC6079mb1.e(" ", str20, " months")) == null) ? str2 : strE2);
                } else {
                    str3 = null;
                }
                if (str3 == null) {
                    YearMonth yearMonthFrom = YearMonth.from(Instant.ofEpochMilli(j2).atZone(zoneId));
                    ArrayList<C5911ly1> arrayList7 = new ArrayList();
                    Iterator it8 = list2.iterator();
                    while (true) {
                        if (!it8.hasNext()) {
                            break;
                        }
                        C6869pY0 c6869pY0B6 = LQ1.b(lq1, (String) it8.next());
                        if (c6869pY0B6 != null) {
                            Map map = e;
                            String str21 = (String) ((C6333nY0) c6869pY0B6.a()).get(1);
                            Locale locale = Locale.ROOT;
                            String strP0 = AbstractC5868ln2.p0(4, str21.toLowerCase(locale));
                            if (!strP0.equals("sept")) {
                                strP0 = AbstractC5868ln2.p0(3, strP0);
                            }
                            Integer num = (Integer) map.get(strP0);
                            YearMonth yearMonthOf2 = YearMonth.of(Integer.parseInt((String) ((C6333nY0) c6869pY0B6.a()).get(2)), num != null ? num.intValue() : 1);
                            if (((CharSequence) ((C6333nY0) c6869pY0B6.a()).get(3)).length() > 0) {
                                yearMonthOf = yearMonthFrom;
                            } else {
                                String strP1 = AbstractC5868ln2.p0(4, ((String) ((C6333nY0) c6869pY0B6.a()).get(4)).toLowerCase(locale));
                                if (!strP1.equals("sept")) {
                                    strP1 = AbstractC5868ln2.p0(3, strP1);
                                }
                                Integer num2 = (Integer) map.get(strP1);
                                yearMonthOf = YearMonth.of(Integer.parseInt((String) ((C6333nY0) c6869pY0B6.a()).get(5)), num2 != null ? num2.intValue() : 12);
                            }
                            if (!yearMonthOf.isBefore(yearMonthOf2)) {
                                arrayList7.add(new C5911ly1(yearMonthOf2, yearMonthOf));
                            }
                        }
                    }
                    if (arrayList7.isEmpty()) {
                        str4 = null;
                    } else {
                        HashSet hashSet = new HashSet();
                        for (C5911ly1 c5911ly1 : arrayList7) {
                            YearMonth yearMonth = (YearMonth) c5911ly1.P;
                            for (YearMonth yearMonthPlusMonths = (YearMonth) c5911ly1.O; !yearMonthPlusMonths.isAfter(yearMonth); yearMonthPlusMonths = yearMonthPlusMonths.plusMonths(1L)) {
                                hashSet.add(yearMonthPlusMonths);
                            }
                        }
                        int size3 = hashSet.size() / 12;
                        int size4 = hashSet.size() % 12;
                        if (size3 == 0) {
                            strE = AbstractC0094Ax.e(size4, " months");
                        } else if (size4 == 0) {
                            strE = AbstractC0094Ax.e(size3, " years");
                        } else {
                            strE = size3 + " years " + size4 + " months";
                        }
                        str4 = strE;
                    }
                    str3 = str4;
                }
                e("total_experience", str3, arrayList4);
                List list3 = (List) linkedHashMap4.get(JL1.R);
                if (list3 == null) {
                    list3 = q51;
                }
                e("education", AbstractC5868ln2.p0(600, AbstractC6552oM.Q(AbstractC6552oM.l0(list3, 3), "; ", null, null, null, 62)), arrayList4);
                e("skills", AbstractC5868ln2.p0(600, c((List) linkedHashMap4.get(jl8))), arrayList4);
                e("languages", c((List) linkedHashMap4.get(jl7)), arrayList4);
                List list4 = (List) linkedHashMap4.get(jl6);
                if (list4 == null) {
                    list4 = q51;
                }
                e("certifications", AbstractC6552oM.Q(AbstractC6552oM.l0(list4, 4), "; ", null, null, null, 62), arrayList4);
                List list5 = (List) linkedHashMap4.get(JL1.U);
                List list6 = list5 == null ? q51 : list5;
                ArrayList arrayList8 = new ArrayList();
                for (Object obj3 : list6) {
                    if (((String) obj3).length() < 120) {
                        arrayList8.add(obj3);
                    }
                }
                e("projects", AbstractC6552oM.Q(AbstractC6552oM.l0(arrayList8, 4), "; ", null, null, null, 62), arrayList4);
                ArrayList arrayList9 = new ArrayList();
                for (Object obj4 : arrayList4) {
                    if (!GL1.c.contains(((IL1) obj4).a)) {
                        arrayList9.add(obj4);
                    }
                }
                return arrayList9;
            }
            String str22 = (String) list2.get(i6);
            C6869pY0 c6869pY0B7 = LQ1.b(lq1, str22);
            if (c6869pY0B7 != null) {
                ZB0 zb0B = c6869pY0B7.b();
                string = AbstractC5868ln2.s0(AbstractC5868ln2.t0(AbstractC5868ln2.s0(AbstractC5868ln2.Y(zb0B.O, str22, zb0B.P + 1).toString()).toString(), ',', '|', '(', ')', '-', 8211, 8212)).toString();
            } else {
                string = str22;
            }
            jl1 = jl1;
            List listH = k.h(0, string);
            jl2 = jl2;
            jl3 = jl3;
            ArrayList arrayList10 = new ArrayList(AbstractC7088qM.r(listH, 10));
            for (Iterator it9 = listH.iterator(); it9.hasNext(); it9 = it9) {
                arrayList10.add(AbstractC5868ln2.t0(AbstractC5868ln2.s0((String) it9.next()).toString(), ',', '(', ')'));
            }
            ArrayList arrayList11 = new ArrayList();
            for (Object obj5 : arrayList10) {
                if (((String) obj5).length() > 0) {
                    arrayList11.add(obj5);
                }
            }
            String string4 = c6869pY0B7 != null ? AbstractC5868ln2.s0(c6869pY0B7.a.group()).toString() : null;
            if (c6869pY0B7 == null && b(str22)) {
                arrayList5.add(new HL1(null, AbstractC5868ln2.s0((String) AbstractC6552oM.I(AbstractC5868ln2.d0(str22, new char[]{','}, 0, 6))).toString(), null));
                i6++;
            } else {
                if (!arrayList11.isEmpty()) {
                    Iterator it10 = arrayList11.iterator();
                    while (true) {
                        if (it10.hasNext()) {
                            if (a((String) it10.next())) {
                            }
                        } else if (patternCompile.matcher(string).find()) {
                            z = false;
                        }
                        z = true;
                    }
                } else if (patternCompile.matcher(string).find()) {
                    z = false;
                } else {
                    z = true;
                }
                if (c6869pY0B7 == null) {
                    linkedHashMap = linkedHashMap2;
                    if (arrayList11.size() < 2 || str22.length() >= 100 || AbstractC8011tn2.l(str22, ".", false) || !z) {
                        i6++;
                    }
                    linkedHashMap2 = linkedHashMap;
                } else {
                    linkedHashMap = linkedHashMap2;
                }
                if (arrayList11.size() >= 2) {
                    Iterator it11 = arrayList11.iterator();
                    int i7 = 0;
                    while (true) {
                        if (!it11.hasNext()) {
                            i3 = 1;
                            i7 = -1;
                            break;
                        }
                        if (a((String) it11.next())) {
                            i3 = 1;
                            break;
                        }
                        i7++;
                    }
                    if (patternCompile.matcher(string).find()) {
                        String str23 = (String) arrayList11.get(0);
                        str6 = (String) arrayList11.get(i3);
                        str7 = str23;
                        i2 = 0;
                        str5 = null;
                    } else {
                        if (i7 >= 0) {
                            String str24 = (String) arrayList11.get(i7);
                            ArrayList arrayList12 = new ArrayList();
                            int i8 = 0;
                            for (Object obj6 : arrayList11) {
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    AbstractC6820pM.q();
                                    throw null;
                                }
                                if (i8 != i7) {
                                    arrayList12.add(obj6);
                                }
                                i8 = i9;
                            }
                            str5 = null;
                            str7 = (String) AbstractC6552oM.K(arrayList12);
                            str6 = str24;
                        } else {
                            str5 = null;
                            String str25 = (String) arrayList11.get(0);
                            str6 = (String) arrayList11.get(1);
                            str7 = str25;
                        }
                        i2 = 0;
                    }
                    if (str6 != null) {
                        char[] cArr = new char[1];
                        cArr[i2] = ',';
                        str8 = (String) AbstractC6552oM.K(AbstractC5868ln2.d0(str6, cArr, i2, 6));
                        if (str8 != null) {
                            string2 = AbstractC5868ln2.s0(str8).toString();
                        }
                        if (str7 == null || string2 != null) {
                            arrayList5.add(new HL1(str7, string2, string4));
                        }
                        i6++;
                    }
                    string2 = str5;
                    if (str7 == null) {
                        arrayList5.add(new HL1(str7, string2, string4));
                    } else {
                        arrayList5.add(new HL1(str7, string2, string4));
                    }
                    i6++;
                } else {
                    str5 = null;
                    if (arrayList11.size() == 1) {
                        HL1 hl3 = (HL1) AbstractC6552oM.S(arrayList5);
                        int i10 = i6 + 1;
                        str7 = (String) AbstractC6552oM.L(i10, list2);
                        if (hl3 == null || hl3.a != null || hl3.c != null) {
                            r7 = 0;
                        } else if (a((String) arrayList11.get(0))) {
                            r7 = 0;
                        } else {
                            arrayList5.set(arrayList5.size() - 1, new HL1((String) arrayList11.get(0), hl3.b, string4));
                            i6 = i10;
                        }
                        if (a((String) arrayList11.get(r7))) {
                            str6 = (String) arrayList11.get(r7);
                            if (str7 == null || AbstractC3697dg3.a(lq1.O.matcher(str7), r7, str7) != null || str7.length() >= 60 || AbstractC8011tn2.l(str7, ".", r7) || b(str7)) {
                                str7 = null;
                            } else {
                                i6 = i10;
                            }
                            i2 = 0;
                        } else if (str7 == null || !b(str7)) {
                            i2 = 0;
                            str7 = (String) arrayList11.get(0);
                            str6 = null;
                        } else {
                            i2 = 0;
                            String str26 = (String) arrayList11.get(0);
                            str6 = str7;
                            str7 = str26;
                            i6 = i10;
                        }
                    } else {
                        i2 = 0;
                        str6 = null;
                        str7 = null;
                    }
                    if (str6 != null) {
                        char[] cArr2 = new char[1];
                        cArr2[i2] = ',';
                        str8 = (String) AbstractC6552oM.K(AbstractC5868ln2.d0(str6, cArr2, i2, 6));
                        if (str8 != null) {
                            string2 = AbstractC5868ln2.s0(str8).toString();
                        }
                        if (str7 == null) {
                            arrayList5.add(new HL1(str7, string2, string4));
                        } else {
                            arrayList5.add(new HL1(str7, string2, string4));
                        }
                        i6++;
                    }
                    string2 = str5;
                    if (str7 == null) {
                        arrayList5.add(new HL1(str7, string2, string4));
                    } else {
                        arrayList5.add(new HL1(str7, string2, string4));
                    }
                    i6++;
                }
                linkedHashMap2 = linkedHashMap;
            }
        }
    }

    public static final void e(String str, String str2, ArrayList arrayList) {
        String string;
        String strT0;
        String string2 = (str2 == null || (string = AbstractC5868ln2.s0(str2).toString()) == null || (strT0 = AbstractC5868ln2.t0(string, ',', ';', '|')) == null) ? null : AbstractC5868ln2.s0(strT0).toString();
        if (string2 == null || string2.length() == 0) {
            return;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (AbstractC2894ag3.b(((IL1) it.next()).a, str)) {
                    return;
                }
            }
        }
        arrayList.add(new IL1(str, string2));
    }

    public static JL1 f(String str) {
        Object next;
        String string = AbstractC5868ln2.s0(AbstractC5868ln2.v0(AbstractC5868ln2.s0(str).toString(), ':')).toString();
        if (string.length() > 40) {
            return null;
        }
        Iterator it = g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((LQ1) ((C5911ly1) next).O).e(string));
        C5911ly1 c5911ly1 = (C5911ly1) next;
        if (c5911ly1 != null) {
            return (JL1) c5911ly1.P;
        }
        return null;
    }
}
