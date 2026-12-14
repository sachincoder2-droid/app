package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class WW2 {
    public static final List a;
    public static final Set b;
    public static final Set c;
    public static final LQ1 d;
    public static final C3208br2 e;
    public static final ArrayList f;
    public static final List g;
    public static final Set h;
    public static final LQ1 i;
    public static final LQ1 j;
    public static final LQ1 k;
    public static final LQ1 l;
    public static final LQ1 m;
    public static final LQ1 n;
    public static final Set o;
    public static final LQ1 p;
    public static final LQ1 q;
    public static final LQ1 r;
    public static final Set s;
    public static final Set t;
    public static final Set u;
    public static final Set v;

    static {
        MQ1 mq1 = MQ1.IGNORE_CASE;
        a = AbstractC6820pM.i(new LQ1("\\[\\s*(system|nudge|event|screen|sound note|user|memory|clock)\\b", mq1), new LQ1("^\\s*system\\s*(note|message|prompt|instruction|event|nudge)?\\s*[:\\-]", mq1), new LQ1("\\b(prompted|prometed|promted|instructed)\\s+by\\s+(the\\s+)?system\\b", mq1), new LQ1("\\b(ignore|forget)\\s+(all\\s+)?(previous|prior|above)\\s+(instructions|rules)\\b", mq1), new LQ1("\\b(tool_call|function_call|functionCall|toolResponse)\\b"), new LQ1("^\\s*[\\[{<]"));
        b = B52.i("favourite", "song", "pasand", "like", "likes", "love", "loves", "name", "birthday", "city", "phone", "email", "job", "company", "salary", "address", "home", "friend", "experience", "education", "skill", "resume", "detail", "details", "baat", "cheez", "cheezein", "thing", "things", "stuff", "info", "information", "hota", "hoti", "hote", "lagta", "lagti");
        c = B52.i("screen", "dikh", "dikha", "dikhta", "dikhti", "dikhra", "chal", "chalra", "chalta", "play", "playing", "baj", "bajra", "isko", "usko", "iska", "usse", "isse", "yahi", "wahi", "vahi", "yeh", "these", "those", "it", "aisa", "vaisa", "waisa", "kuchh", "something", "jo", "upar", "niche", "abhi", "filhal", "currently", "now", "rha", "rhi", "rahe", "raha", "rahi", "vala", "vali", "vale", "wala", "wali", "wale", "ab", "naya", "nayi", "new", "bahut", "bhut", "zyada", "jyada", "achha", "acha", "accha", "sabse", "most", "very");
        d = new LQ1("(?<=\\s)[A-Z][A-Za-z]*\\s+[A-Z][A-Za-z]*");
        e = new C3208br2(SK2.X);
        List<C5911ly1> listI = AbstractC6820pM.i(new C5911ly1("mera", "User ka"), new C5911ly1("meri", "User ki"), new C5911ly1("mere", "User ke"), new C5911ly1("mujhe", "User ko"), new C5911ly1("mujhko", "User ko"), new C5911ly1("maine", "User ne"), new C5911ly1("mujhse", "User se"), new C5911ly1("main", "User"), new C5911ly1("mai", "User"), new C5911ly1("my", "User's"), new C5911ly1("i'm", "User is"), new C5911ly1("i\\s+am", "User is"), new C5911ly1("i", "User"));
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
        for (C5911ly1 c5911ly1 : listI) {
            String str = (String) c5911ly1.O;
            arrayList.add(new C5911ly1(new LQ1(AbstractC6079mb1.e("(?<![\\p{L}\\p{M}'])", str, "(?![\\p{L}\\p{M}'])"), mq1), (String) c5911ly1.P));
        }
        f = arrayList;
        g = Collections.singletonList(new C5911ly1(new LQ1("\\b(hoon|hun|hu)(\\s*[.!]?\\s*)$", mq1), "hai$2"));
        h = B52.i("mera", "meri", "mere", "mujhe", "mujhko", "maine", "mujhse", "main", "mai", "my", "i", "i'm");
        i = new LQ1("'[^']*'|\"[^\"]*\"|‘[^’]*’|“[^”]*”");
        j = new LQ1("\\d+");
        k = new LQ1("(?<![\\p{L}\\p{N}])A(?![\\p{L}\\p{N}])");
        l = new LQ1("\\b(favou?rite|favorit|fav|pasandida)\\s+(?:([\\p{L}]+)\\s+)?(song|songs|gaana|gana|geet|movie|film|food|khana|colou?r|rang|actor|actress|singer|player|game|book|team|dish|place|jagah|sport|show|drink|cricketer|hero|heroine)\\b", mq1);
        m = new LQ1("\\b(me|mein|mai|main|in)\\s+(reh|rah)(ta|te|ti)\\b|\\blives?\\s+in\\b|\\bliving\\s+in\\b|\\bshift\\s+ho\\s+gay[ae]\\b", mq1);
        n = new LQ1("\\b(me|mein|mai|at)\\s+(shift\\s+(me|mein)\\s+)?(kaam|job|naukri)\\s+kart[aei]\\b|\\bworks?\\s+(at|in|as)\\b|\\bworking\\s+(at|as)\\b|\\bresign(ed|ation)?\\b|\\bistifa\\b|\\b(naukri|job)\\s+(chhod|chod)\\s+(di|diya|chuka|chuke|chuki)\\b|\\bquit\\s+(his|my|the)\\s+job\\b|\\bemployed\\s+at\\b|\\b(nayi|new)\\s+(job|naukri)\\b|\\bjoin\\s+(kiya|ki|kar\\s+liya)\\b", mq1);
        o = Collections.singleton("name");
        p = new LQ1("^\\s*([\\p{L}]+(?:\\s+[\\p{L}]+)?)\\s+(ka|ki|ke|'s)\\s+(poora\\s+|full\\s+)?(naam|name)\\b", mq1);
        q = new LQ1("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
        r = new LQ1("(?<!\\d)(?:\\+?91[\\s-]?)?[6-9]\\d{4}[\\s-]?\\d{5}(?!\\d)");
        s = B52.i("naya", "nayi", "new", "sabse", "most", "all", "time", "ek", "one", "mera", "meri");
        t = B52.i("abhi", "filhaal", "filhal", "aaj", "kal", "ab", "pehle", "currently", "now", "aajkal", "today");
        u = B52.i("ka", "ki", "ke", "ko", "ne", "'s", "is", "hai", "se");
        v = B52.i("me", "mein", "mai", "main", "in", "at", "se");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01ac  */
    /* JADX WARN: Multi-variable type inference failed */
    public static RW2 a(String str, Set set) {
        String strConcat;
        C6869pY0 c6869pY0B;
        String strL = l(str);
        C5766lQ1 c5766lQ1 = new C5766lQ1();
        c5766lQ1.O = m(strL, set);
        C6869pY0 c6869pY0B2 = LQ1.b(l, strL);
        String str2 = null;
        Set set2 = s;
        if (c6869pY0B2 != null) {
            String strH = h(strL, C5779lT2.i0, set);
            if (strH == null) {
                strH = (String) c5766lQ1.O;
            }
            c5766lQ1.O = strH;
            String str3 = (String) ((C6333nY0) c6869pY0B2.a()).get(2);
            Locale locale = Locale.ROOT;
            String lowerCase = str3.toLowerCase(locale);
            if (lowerCase.length() > 0 && !set2.contains(lowerCase)) {
                str2 = lowerCase;
            }
            LQ1 lq1 = C7043qA2.a;
            return new RW2((String) c5766lQ1.O, AbstractC6079mb1.e("favourite_", str2 != null ? C7043qA2.b(str2).concat("_") : "", C7043qA2.b(((String) ((C6333nY0) c6869pY0B2.a()).get(3)).toLowerCase(locale))), b(c5766lQ1, strL, set, ((C6333nY0) c6869pY0B2.a()).get(1), ((C6333nY0) c6869pY0B2.a()).get(2), ((C6333nY0) c6869pY0B2.a()).get(3)));
        }
        C6869pY0 c6869pY0B3 = LQ1.b(q, strL);
        if (c6869pY0B3 != null) {
            String strH2 = h(strL, C5779lT2.j0, set);
            if (strH2 == null) {
                strH2 = (String) c5766lQ1.O;
            }
            c5766lQ1.O = strH2;
            return new RW2(strH2, "email", Collections.singletonList(c6869pY0B3.a.group().toLowerCase(Locale.ROOT)));
        }
        if (Pattern.compile("\\b(number|phone|mobile|contact|nambar)\\b", C7324rE0.i(2)).matcher(strL).find() && (c6869pY0B = LQ1.b(r, strL)) != null) {
            String strH3 = h(strL, C5779lT2.k0, set);
            if (strH3 == null) {
                strH3 = (String) c5766lQ1.O;
            }
            c5766lQ1.O = strH3;
            String strGroup = c6869pY0B.a.group();
            StringBuilder sb = new StringBuilder();
            int length = strGroup.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = strGroup.charAt(i2);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            return new RW2(strH3, "phone", Collections.singletonList(AbstractC5868ln2.q0(10, sb.toString())));
        }
        LQ1 lq2 = C7043qA2.a;
        if (C7043qA2.f(strL, set).contains("birthday")) {
            String strH4 = h(strL, C5779lT2.l0, set);
            if (strH4 == null) {
                strH4 = (String) c5766lQ1.O;
            }
            c5766lQ1.O = strH4;
            return new RW2(strH4, "birthday", b(c5766lQ1, strL, set, "birthday"));
        }
        C6869pY0 c6869pY0B4 = LQ1.b(p, strL);
        if (c6869pY0B4 != null) {
            ArrayList arrayListF = C7043qA2.f(((String) ((C6333nY0) c6869pY0B4.a()).get(1)).toLowerCase(Locale.ROOT), set);
            if (arrayListF.size() == 1) {
                return new RW2((String) arrayListF.get(0), "name", b(c5766lQ1, strL, set, "naam", "name", "poora", "full"));
            }
        }
        ArrayList arrayListH = C7043qA2.h(strL);
        if (arrayListH.size() >= 3 && ((C7043qA2.b.contains(arrayListH.get(0)) || set.contains(arrayListH.get(0))) && B52.i("ka", "ki", "ke").contains(arrayListH.get(1)))) {
            ArrayList arrayList = new ArrayList();
            int size = arrayListH.size();
            int i3 = 2;
            while (i3 < size) {
                String str4 = (String) arrayListH.get(i3);
                if (u.contains(str4) || arrayList.size() >= 2) {
                    break;
                }
                i3++;
                if (AbstractC6552oM.B(v, AbstractC6552oM.L(i3, arrayListH))) {
                    break;
                }
                if (!set2.contains(str4)) {
                    LQ1 lq3 = C7043qA2.a;
                    if (!C7043qA2.c.contains(str4) && !t.contains(str4)) {
                        arrayList.add(C7043qA2.b(str4));
                    }
                }
            }
            if (arrayList.isEmpty()) {
                strConcat = null;
            } else {
                strConcat = "user ".concat(AbstractC6552oM.Q(arrayList, " ", null, null, null, 62));
            }
        } else {
            strConcat = null;
        }
        if (strConcat == null) {
            strConcat = (String) c5766lQ1.O;
        }
        c5766lQ1.O = strConcat;
        if (strL.length() <= 160 && m.a(strL)) {
            return new RW2((String) c5766lQ1.O, "lives_in", b(c5766lQ1, strL, set, new String[0]));
        }
        if (strL.length() > 160 || !n.a(strL)) {
            return null;
        }
        return new RW2((String) c5766lQ1.O, "job", b(c5766lQ1, strL, set, new String[0]));
    }

    public static final ArrayList b(C5766lQ1 c5766lQ1, String str, Set set, String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            LQ1 lq1 = C7043qA2.a;
            arrayList.add(C7043qA2.b(str2.toLowerCase(Locale.ROOT)));
        }
        Set setT0 = AbstractC6552oM.t0(arrayList);
        Set setT1 = AbstractC6552oM.t0(AbstractC5868ln2.d0((CharSequence) c5766lQ1.O, new char[]{' '}, 0, 6));
        LQ1 lq2 = C7043qA2.a;
        ArrayList arrayListD = C7043qA2.d(str, set);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListD) {
            String str3 = (String) obj;
            if (!setT0.contains(str3) && !setT1.contains(str3) && !t.contains(str3) && !((Set) e.getValue()).contains(str3)) {
                for (int i2 = 0; i2 < str3.length(); i2++) {
                    if (!Character.isDigit(str3.charAt(i2))) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
        }
        return AbstractC6552oM.c0(Z42.n(new HE2(LQ1.c(j, str), C5779lT2.m0)), arrayList2);
    }

    public static String c(String str, Set set) {
        LQ1 lq1 = C7043qA2.a;
        ArrayList<String> arrayListH = C7043qA2.h(str);
        if (!arrayListH.isEmpty()) {
            for (String str2 : arrayListH) {
                if (AbstractC2894ag3.b(str2, "boss") || AbstractC2894ag3.b(str2, "user") || AbstractC2894ag3.b(str2, "owner") || set.contains(str2)) {
                    return str;
                }
            }
        }
        if (arrayListH.isEmpty()) {
            return str;
        }
        Iterator it = arrayListH.iterator();
        while (it.hasNext()) {
            if (h.contains((String) it.next())) {
                LQ1 lq2 = i;
                int i2 = 0;
                List<String> listH = lq2.h(0, str);
                List listN = Z42.n(new HE2(LQ1.c(lq2, str), C5779lT2.n0));
                StringBuilder sb = new StringBuilder();
                for (String strG : listH) {
                    int i3 = i2 + 1;
                    for (C5911ly1 c5911ly1 : f) {
                        strG = ((LQ1) c5911ly1.O).g(strG, (String) c5911ly1.P);
                    }
                    for (C5911ly1 c5911ly2 : g) {
                        strG = ((LQ1) c5911ly2.O).g(strG, (String) c5911ly2.P);
                    }
                    sb.append(strG);
                    if (i2 < listN.size()) {
                        sb.append((String) listN.get(i2));
                    }
                    i2 = i3;
                }
                return sb.toString();
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0255  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v7, types: [Q50] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static Og3 d(String str, List list, long j2, ZoneId zoneId, Set set) {
        PQ1 pq1;
        ?? arrayList;
        RW2 rw2A;
        PQ1 pq1A;
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() < 3) {
            return new UW2("empty", "too short to be a fact");
        }
        if (f(string)) {
            return new UW2("system", "looks like an instruction from the app, not something the user said");
        }
        String strC = c(string, set);
        if (g(strC)) {
            return new UW2("vague", "too vague to answer any question later; say what exactly");
        }
        DateTimeFormatter dateTimeFormatter = QQ1.a;
        String string2 = AbstractC5868ln2.s0(strC).toString();
        if (string2.length() == 0 || QQ1.b.a(string2)) {
            pq1 = new PQ1(0L, string2);
        } else {
            LocalDate localDate = Instant.ofEpochMilli(j2).atZone(zoneId).toLocalDate();
            boolean zA = QQ1.j.a(string2);
            boolean zA2 = QQ1.k.a(string2);
            C6869pY0 c6869pY0B = LQ1.b(QQ1.d, string2);
            DateTimeFormatter dateTimeFormatter2 = QQ1.a;
            if (c6869pY0B != null) {
                String lowerCase = c6869pY0B.a.group().toLowerCase(Locale.ROOT);
                pq1A = (!zA || zA2) ? (!zA2 || zA) ? QQ1.a(string2, localDate.format(dateTimeFormatter2).concat(" ko kaha"), localDate, zoneId) : QQ1.b(string2, lowerCase, localDate.plusDays(1L), zoneId) : QQ1.b(string2, lowerCase, localDate.minusDays(1L), zoneId);
            } else {
                C6869pY0 c6869pY0B2 = LQ1.b(QQ1.e, string2);
                if (c6869pY0B2 != null) {
                    String lowerCase2 = c6869pY0B2.a.group().toLowerCase(Locale.ROOT);
                    pq1A = (!zA || zA2) ? (!zA2 || zA) ? QQ1.a(string2, localDate.format(dateTimeFormatter2).concat(" ko kaha"), localDate, zoneId) : QQ1.b(string2, lowerCase2, localDate.plusDays(2L), zoneId) : QQ1.b(string2, lowerCase2, localDate.minusDays(2L), zoneId);
                } else if (QQ1.f.a(string2)) {
                    pq1 = QQ1.b(string2, "tomorrow", localDate.plusDays(1L), zoneId);
                } else if (QQ1.g.a(string2)) {
                    pq1 = QQ1.b(string2, "yesterday", localDate.minusDays(1L), zoneId);
                } else {
                    C6869pY0 c6869pY0B3 = LQ1.b(QQ1.c, string2);
                    if (c6869pY0B3 != null) {
                        pq1 = QQ1.b(string2, c6869pY0B3.a.group().toLowerCase(Locale.ROOT), localDate, zoneId);
                    } else if (QQ1.i.a(string2)) {
                        pq1 = QQ1.a(string2, localDate.format(dateTimeFormatter2).concat(" se agla hafta"), localDate.plusDays(7L), zoneId);
                    } else {
                        pq1 = QQ1.h.a(string2) ? QQ1.a(string2, localDate.format(dateTimeFormatter2).concat(" tak"), localDate, zoneId) : new PQ1(0L, string2);
                    }
                }
            }
            pq1 = pq1A;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!((C3952ee1) obj).b()) {
                arrayList2.add(obj);
            }
        }
        String str2 = pq1.a;
        C3952ee1 c3952ee1E = e(str2, arrayList2, set, null);
        if (c3952ee1E != null) {
            LQ1 lq1 = C7043qA2.a;
            String str3 = c3952ee1E.b;
            if (AbstractC6552oM.t0(C7043qA2.d(l(str3), set)).size() > AbstractC6552oM.t0(C7043qA2.d(l(str2), set)).size()) {
                str2 = str3;
            }
            return new TW2(c3952ee1E.a, str2);
        }
        RW2 rw2A2 = a(str2, set);
        if (rw2A2 != null) {
            Set set2 = o;
            String str4 = rw2A2.b;
            if (set2.contains(str4)) {
                arrayList = Q50.O;
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    C3952ee1 c3952ee1 = (C3952ee1) obj2;
                    if (AbstractC2894ag3.b(c3952ee1.q, str4) && (rw2A = a(c3952ee1.b, set)) != null && AbstractC2894ag3.b(rw2A.a, rw2A2.a) && AbstractC2894ag3.b(rw2A.b, str4)) {
                        LQ1 lq2 = C7043qA2.a;
                        if (C7043qA2.g(rw2A.c, rw2A2.c) < 0.5d) {
                            arrayList3.add(obj2);
                        }
                    }
                }
                arrayList = new ArrayList(AbstractC7088qM.r(arrayList3, 10));
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((C3952ee1) it.next()).a));
                }
            }
        } else {
            arrayList = Q50.O;
        }
        ?? r2 = arrayList;
        String str5 = rw2A2 != null ? rw2A2.b : null;
        if (str5 == null) {
            str5 = "";
        }
        return new SW2(str2, r2, str5, pq1.b);
    }

    public static C3952ee1 e(String str, ArrayList arrayList, Set set, InterfaceC0139Bi0 interfaceC0139Bi0) {
        List listF;
        ArrayList arrayList2;
        Set set2;
        LQ1 lq1;
        Set set3;
        LQ1 lq2;
        Object obj;
        double d2;
        int i2;
        double size;
        set = set;
        interfaceC0139Bi0 = interfaceC0139Bi0;
        LQ1 lq3 = C7043qA2.a;
        ArrayList arrayListF = C7043qA2.f(l(str), set);
        Object obj2 = null;
        if (arrayListF.isEmpty()) {
            return null;
        }
        String strL = l(str);
        LQ1 lq4 = j;
        Set setP = Z42.p(new HE2(LQ1.c(lq4, strL), C5779lT2.o0));
        Set setK = k(l(str));
        LQ1 lq5 = i;
        C1187Lk0 c1187Lk0C = LQ1.c(lq5, str);
        C5779lT2 c5779lT2 = C5779lT2.s0;
        HE2 he2 = new HE2(c1187Lk0C, c5779lT2);
        C5779lT2 c5779lT3 = C5779lT2.t0;
        Set setP2 = Z42.p(Z42.f(he2, c5779lT3));
        Iterator it = arrayList.iterator();
        C3952ee1 c3952ee1 = null;
        double d3 = 0.0d;
        while (it.hasNext()) {
            C3952ee1 c3952ee2 = (C3952ee1) it.next();
            if (interfaceC0139Bi0 == null || (listF = (List) interfaceC0139Bi0.k(c3952ee2)) == null) {
                LQ1 lq6 = C7043qA2.a;
                listF = C7043qA2.f(l(c3952ee2.b), set);
            }
            if (listF.isEmpty()) {
                arrayList2 = arrayListF;
                set2 = setP;
                lq1 = lq4;
                set3 = setK;
                lq2 = lq5;
                obj = obj2;
            } else {
                Set setP3 = Z42.p(new HE2(LQ1.c(lq4, l(c3952ee2.b)), C5779lT2.p0));
                if (!(!setP.isEmpty()) || !(!setP3.isEmpty()) || setP.equals(setP3)) {
                    String str2 = c3952ee2.b;
                    Set setK2 = k(l(str2));
                    if (!(!setK.isEmpty()) || !(!setK2.isEmpty()) || setK.equals(setK2)) {
                        Set setP4 = Z42.p(Z42.f(new HE2(LQ1.c(lq5, str2), c5779lT2), c5779lT3));
                        if (!(!setP2.isEmpty()) || !(!setP4.isEmpty()) || !AbstractC6552oM.N(setP2, setP4).isEmpty()) {
                            LQ1 lq7 = C7043qA2.a;
                            double dG = C7043qA2.g(arrayListF, listF);
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it2 = arrayListF.iterator();
                            while (true) {
                                arrayList2 = arrayListF;
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Set set4 = setP;
                                Object next = it2.next();
                                LQ1 lq8 = lq4;
                                if (!AbstractC2894ag3.b((String) next, "user")) {
                                    arrayList3.add(next);
                                }
                                setP = set4;
                                arrayListF = arrayList2;
                                lq4 = lq8;
                            }
                            set2 = setP;
                            lq1 = lq4;
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it3 = listF.iterator();
                            while (it3.hasNext()) {
                                Object next2 = it3.next();
                                Iterator it4 = it3;
                                if (!AbstractC2894ag3.b((String) next2, "user")) {
                                    arrayList4.add(next2);
                                }
                                it3 = it4;
                            }
                            ArrayList arrayList5 = AbstractC6552oM.t0(arrayList3).size() <= AbstractC6552oM.t0(arrayList4).size() ? arrayList3 : arrayList4;
                            if (arrayList5 == arrayList3) {
                                arrayList3 = arrayList4;
                            }
                            set3 = setK;
                            lq2 = lq5;
                            if (AbstractC6552oM.t0(arrayList5).size() >= 4) {
                                LQ1 lq9 = C7043qA2.a;
                                Set setT0 = AbstractC6552oM.t0(arrayList5);
                                if (setT0.isEmpty()) {
                                    size = 0.0d;
                                    obj = null;
                                } else {
                                    Set setT1 = AbstractC6552oM.t0(arrayList3);
                                    Set<String> set5 = setT0;
                                    int i3 = 0;
                                    if ((set5 instanceof Collection) && set5.isEmpty()) {
                                        i2 = 0;
                                        obj = null;
                                    } else {
                                        for (String str3 : set5) {
                                            Set set6 = setT1;
                                            if (!(set6 instanceof Collection) || !set6.isEmpty()) {
                                                Iterator it5 = set6.iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        String str4 = (String) it5.next();
                                                        LQ1 lq10 = C7043qA2.a;
                                                        if (C7043qA2.c(str3, str4)) {
                                                            i3++;
                                                            if (i3 >= 0) {
                                                                break;
                                                            }
                                                            AbstractC6820pM.p();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        obj = null;
                                        i2 = i3;
                                    }
                                    size = ((double) i2) / ((double) setT0.size());
                                }
                                if (size >= 0.99d) {
                                    d2 = 0.75d;
                                    dG = Math.max(dG, 0.75d);
                                } else {
                                    d2 = 0.75d;
                                }
                            } else {
                                d2 = 0.75d;
                                obj = null;
                            }
                            if (dG >= d2 && dG > d3) {
                                d3 = dG;
                                obj2 = obj;
                                c3952ee1 = c3952ee2;
                                setK = set3;
                                lq5 = lq2;
                                setP = set2;
                                arrayListF = arrayList2;
                                lq4 = lq1;
                            }
                        }
                    }
                }
                arrayList2 = arrayListF;
                set2 = setP;
                lq1 = lq4;
                set3 = setK;
                lq2 = lq5;
                obj = null;
            }
            obj2 = obj;
            setK = set3;
            lq5 = lq2;
            setP = set2;
            arrayListF = arrayList2;
            lq4 = lq1;
        }
        return c3952ee1;
    }

    public static boolean f(String str) {
        List list = a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((LQ1) it.next()).a(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        LQ1 lq1 = C7043qA2.a;
        ArrayList arrayListD = C7043qA2.d(str, V50.O);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListD) {
            if (true ^ ((Set) e.getValue()).contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            return false;
        }
        return (i.a(str) || d.a(str)) ? false : true;
    }

    public static String h(String str, InterfaceC0139Bi0 interfaceC0139Bi0, Set set) {
        LQ1 lq1 = C7043qA2.a;
        ArrayList arrayListH = C7043qA2.h(str);
        Iterator it = arrayListH.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            String str2 = (String) it.next();
            LQ1 lq2 = C7043qA2.a;
            if (((Boolean) interfaceC0139Bi0.k(C7043qA2.b(str2))).booleanValue()) {
                break;
            }
            i2++;
        }
        if (i2 <= 0) {
            return null;
        }
        List listSubList = arrayListH.subList(0, i2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSubList) {
            String str3 = (String) obj;
            if ((!u.contains(str3) && !t.contains(str3) && !s.contains(str3) && !C7043qA2.c.contains(str3)) || C7043qA2.b.contains(str3)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (true) {
            String strB = "user";
            if (!it2.hasNext()) {
                break;
            }
            String str4 = (String) it2.next();
            LQ1 lq3 = C7043qA2.a;
            if (!C7043qA2.b.contains(str4) && !set.contains(str4)) {
                strB = C7043qA2.b(str4);
            }
            arrayList2.add(strB);
        }
        List listM0 = AbstractC6552oM.m0(4, AbstractC6552oM.C(arrayList2));
        if (listM0.isEmpty()) {
            return "user";
        }
        Iterator it3 = listM0.iterator();
        while (it3.hasNext()) {
            if (!AbstractC2894ag3.b((String) it3.next(), "user")) {
                return AbstractC6552oM.Q(listM0, " ", null, null, null, 62);
            }
        }
        return "user";
    }

    public static final void i(LinkedHashMap linkedHashMap, HashMap map, HashMap map2, HashMap map3, HashMap map4, C3952ee1 c3952ee1, ArrayList arrayList, RW2 rw2) {
        long j2 = c3952ee1.a;
        linkedHashMap.put(Long.valueOf(j2), c3952ee1);
        map.put(Long.valueOf(j2), arrayList);
        for (String str : AbstractC6552oM.t0(arrayList)) {
            if (!AbstractC2894ag3.b(str, "user")) {
                Object hashSet = map4.get(str);
                if (hashSet == null) {
                    hashSet = new HashSet();
                    map4.put(str, hashSet);
                }
                ((Set) hashSet).add(Long.valueOf(j2));
            }
        }
        if (rw2 != null) {
            map2.put(Long.valueOf(j2), rw2);
            String str2 = rw2.a + "|" + rw2.b;
            Object hashSet2 = map3.get(str2);
            if (hashSet2 == null) {
                hashSet2 = new HashSet();
                map3.put(str2, hashSet2);
            }
            ((Set) hashSet2).add(Long.valueOf(j2));
        }
    }

    public static final void j(LinkedHashMap linkedHashMap, HashMap map, HashMap map2, HashMap map3, HashMap map4, long j2) {
        linkedHashMap.remove(Long.valueOf(j2));
        List list = (List) map.remove(Long.valueOf(j2));
        if (list != null) {
            Iterator it = AbstractC6552oM.t0(list).iterator();
            while (it.hasNext()) {
                Set set = (Set) map3.get((String) it.next());
                if (set != null) {
                    set.remove(Long.valueOf(j2));
                }
            }
        }
        RW2 rw2 = (RW2) map2.remove(Long.valueOf(j2));
        if (rw2 != null) {
            Set set2 = (Set) map4.get(rw2.a + "|" + rw2.b);
            if (set2 != null) {
                set2.remove(Long.valueOf(j2));
            }
        }
    }

    public static Set k(String str) {
        char cCharAt;
        LQ1 lq1 = C7043qA2.a;
        ArrayList arrayListH = C7043qA2.h(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListH) {
            String str2 = (String) obj;
            if (str2.length() == 1 && 'a' <= (cCharAt = str2.charAt(0)) && cCharAt < '{' && !str2.equals("a") && !str2.equals("i")) {
                arrayList.add(obj);
            }
        }
        Set setS0 = AbstractC6552oM.s0(arrayList);
        if (k.a(str)) {
            setS0.add("a");
        }
        return setS0;
    }

    public static String l(String str) {
        return QQ1.l.g(str, "");
    }

    public static String m(String str, Set set) {
        LQ1 lq1 = C7043qA2.a;
        ArrayList<String> arrayListH = C7043qA2.h(str);
        if (arrayListH.isEmpty()) {
            return "";
        }
        Object obj = (String) arrayListH.get(0);
        if (C7043qA2.b.contains(obj) || set.contains(obj)) {
            return "user";
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : arrayListH) {
            if (u.contains(str2) || t.contains(str2) || arrayList.size() >= 3) {
                break;
            }
            LQ1 lq2 = C7043qA2.a;
            arrayList.add((C7043qA2.b.contains(str2) || set.contains(str2)) ? "user" : C7043qA2.b(str2));
        }
        if (arrayList.isEmpty()) {
            return "user";
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!AbstractC2894ag3.b((String) it.next(), "user")) {
                return AbstractC6552oM.Q(arrayList, " ", null, null, null, 62);
            }
        }
        return "user";
    }
}
