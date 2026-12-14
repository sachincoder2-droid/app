package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Sk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1916Sk2 {
    public static final Set A;
    public static final Set B;
    public static final Set C;
    public static final Set D;
    public static final Set E;
    public static final Set F;
    public static final Set G;
    public static final Set H;
    public static final Set I;
    public static final Set J;
    public static final Set K;
    public static final Set L;
    public static final Set M;
    public static final Set N;
    public static final Set O;
    public static final Set P;
    public static final Set Q;
    public static final Set R;
    public static final Set S;
    public static final ArrayList T;
    public static final Set U;
    public static final Set V;
    public static final Set W;
    public static final ArrayList X;
    public static final ArrayList Y;
    public static final Set Z;
    public static final List a0;
    public static final List b0;
    public static final Set c0;
    public static final ArrayList d0;
    public static final Set r;
    public static final Set s;
    public static final List t;
    public static final Set u;
    public static final Set v;
    public static final Set w;
    public static final Set x;
    public static final Set y;
    public static final List z;
    public static final Set a = B52.i("rahi", "raha", "rahe", "rhi", "rha");
    public static final List b = AbstractC6820pM.i("dekh", "chek", "check", "padh", "dhundh", "dhund", "khoj", "scan", "search");
    public static final Set c = B52.i("hun", "hu", "hain");
    public static final Set d = B52.i("rahi", "raha", "rahe");
    public static final Set e = B52.i("kar", "kara", "de", "le");
    public static final Map f = PU0.g(new C5911ly1("kar", "kar"), new C5911ly1("kara", "kar"), new C5911ly1("d", "de"), new C5911ly1("l", "le"));
    public static final Set g = B52.i("dekh", "bhej", "khol", "dhundh", "dhund", "dhudh", "khoj", "laga", "likh", "bana", "padh", "baja", "mila", "dal", "bhar", "hata", "badha", "ghata", "check", "chek", "try", "search", "sarch", "install", "download", "send", "open", "set", "play", "call", "save", "upload", "type", "tap");
    public static final Set h = B52.i("check", "chek", "chaik", "search", "sarch", "set", "try", "trai", "install", "instal", "download", "daunlod", "play", "ple", "open", "opan", "send", "sent", "call", "kal", "kol", "on", "off", "start", "type", "taip", "tap", "taip", "update", "apdet", "save", "sev", "upload", "book", "scan", "skain", "record", "rikord", "confirm", "verify", "pata", "connect", "dial", "share", "post", "fix", "build", "bild", "run", "setup", "copy", "delete", "submit", "login", "unlock", "lock", "band", "chalu");
    public static final Set i = B52.i("pyar", "pyaar", "miss", "baat", "bat", "intezar", "intezaar", "wait", "wet", "yad", "yaad", "mehsus", "feel", "pasand", "like", "love", "respect", "shukriya", "maaf", "maf", "sorry", "koshish", "kosis", "vada", "wada", "promise", "aram", "araam");
    public static final Set j = B52.i("abhi", "ab", "turant", "jaldi", "main", "mai", "me", "mein", "han", "haan", "ha", "ok", "okay", "theek", "thik");
    public static final Set k = B52.i("batati", "batata", "bataungi", "bataunga", "batauti");
    public static final Set l = B52.i("par", "pe", "jab", "baad", "jane", "jayega", "jaye", "jaaye", "hote", "hone", "complete", "khatam");
    public static final Set m = B52.i("sec", "second", "seconds", "sekand", "sekend", "minute", "min", "minat", "mint", "pal", "lamha", "moment");
    public static final Set n = B52.i("nahi", "nahin", "nhi", "nai", "mat", "not", "dont", "cant", "wont", "never", "kabhi");
    public static final Set o = B52.i("agar", "if", "chaho", "chahte", "chahti", "chahen", "chahein");
    public static final List p = AbstractC6820pM.i(AbstractC6820pM.i("kaho", "to"), AbstractC6820pM.i("bolo", "to"), AbstractC6820pM.i("kaho", "toh"), AbstractC6820pM.i("bolo", "toh"), AbstractC6820pM.i("chahiye", "to"), AbstractC6820pM.i("chahiye", "toh"), AbstractC6820pM.i("want", "me"));
    public static final Set q = B52.i("baad", "bad", "later", "kal");

    static {
        Set setI = B52.i("dekh", "dekhti", "dekhta", "dekhungi", "dekhunga", "dekhi", "check", "checking", "padh", "padhti", "padhungi", "scan", "dhundh", "dhundhti", "dhundhungi", "search", "searching", "looking", "observe", "notice");
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(setI, 10));
        Iterator it = setI.iterator();
        while (it.hasNext()) {
            arrayList.add(b((String) it.next()));
        }
        r = AbstractC6552oM.t0(arrayList);
        Set setI2 = B52.i("bhej", "bhejti", "bhejungi", "khol", "kholti", "kholungi", "laga", "lagati", "lagaungi", "chala", "chalati", "chalaungi", "type", "likh", "likhti", "install", "download");
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(setI2, 10));
        Iterator it2 = setI2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((String) it2.next()));
        }
        s = AbstractC6552oM.t0(arrayList2);
        t = AbstractC6820pM.i("oge", "ogi", "enge", "egi", "ein");
        u = B52.i("tum", "tu", "aap", "ap", "apni", "tumi", "you");
        v = B52.i("main", "mai", "maine", "ami", "i");
        w = B52.i("mat", "chinta", "tension", "fikar", "fikr", "pareshan", "ghabrao", "dont", "worry", "wait", "ruko", "rukiye", "intezar", "sabar", "second", "sec", "minute", "min");
        x = B52.i("do", "dijiye", "karo", "kariye", "bhejo", "chalao", "kholo", "dikhao", "batao", "daba", "dabao", "lijiye", "send", "show", "open");
        y = B52.i("bye", "alvida", "night", "goodnight", "milte", "milenge", "tata", "chalti", "chalta", "chalati");
        z = AbstractC6820pM.i(AbstractC6820pM.i("thodi", "der", "me"), AbstractC6820pM.i("thodi", "der", "baad"));
        A = B52.i("check", "see", "find", "send", "open", "look", "search", "try", "do", "get", "set", "play", "call", "fix", "make", "write");
        B = B52.i("checking", "searching", "sending", "opening", "looking");
        C = B52.i("kya", "kaun", "kaunsa", "konsa", "kis", "kab", "kahan", "kaha", "kitna", "kitne", "kaise", "kyun", "kyu");
        D = B52.i("batao", "bataiye", "bataen", "bataye", "boliye", "kaunsa", "konsa", "kaunsi", "konsi", "kya");
        E = B52.i("bhejun", "bhejum", "dun", "du", "karun", "karu", "lagaun", "kholun", "chalaun", "likhun", "lun");
        Set setI3 = B52.i("dikha", "suna", "dal", "mita", "bhar", "utha", "kat", "jod", "hata", "badal", "chun", "bula");
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(setI3, 10));
        Iterator it3 = setI3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(b((String) it3.next()));
        }
        F = AbstractC6552oM.t0(arrayList3);
        Set setI4 = B52.i("mute", "mut", "unmute", "anmut", "order", "ordar", "note", "forward", "forvard", "reply", "riplai", "edit", "scroll", "skrol", "uninstall", "aninstal", "click", "klik", "select", "silekt", "block", "blak", "screenshot", "volume", "bhalium", "brightness", "share", "sheyar", "remind", "reminder", "alarm", "timer");
        ArrayList arrayList4 = new ArrayList(AbstractC7088qM.r(setI4, 10));
        Iterator it4 = setI4.iterator();
        while (it4.hasNext()) {
            arrayList4.add(b((String) it4.next()));
        }
        G = AbstractC6552oM.t0(arrayList4);
        H = B52.i("karti", "karta", "karte", "deti", "deta", "dete", "karati");
        I = B52.i("karungi", "karunga", "dungi", "dunga", "karugi", "dugi");
        J = B52.i("abhi", "turant", "fauran", "foran", "ruko", "rukiye", "ekhani", "ekhuni", "ekshuni", "ekkhuni", "now");
        Set setI5 = B52.i("dekhachhi", "khulachhi", "pathachchhi", "chalachchhi", "bajachchhi", "khunjachhi", "lagachchhi", "likhachhi", "dekhchi", "dekhchhi", "kholchi", "kholchhi", "pathacchi", "pathachhi", "chalacchi", "chalachhi", "bajacchi", "khujchi", "khujchhi", "lagacchi", "likhchi", "khunjchi");
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(setI5, 10));
        Iterator it5 = setI5.iterator();
        while (it5.hasNext()) {
            arrayList5.add(b((String) it5.next()));
        }
        K = AbstractC6552oM.t0(arrayList5);
        Set setI6 = B52.i("dichchhi", "dicchi", "dichhi", "dichi", "debo", "deb", "dib", "dibo", "nichchhi", "nicchi", "nichhi");
        ArrayList arrayList6 = new ArrayList(AbstractC7088qM.r(setI6, 10));
        Iterator it6 = setI6.iterator();
        while (it6.hasNext()) {
            arrayList6.add(b((String) it6.next()));
        }
        L = AbstractC6552oM.t0(arrayList6);
        Set setI7 = B52.i("kare", "kore", "khule", "dekhe", "likhe", "rekhe", "tule", "kete", "bandh", "bondho");
        ArrayList arrayList7 = new ArrayList(AbstractC7088qM.r(setI7, 10));
        Iterator it7 = setI7.iterator();
        while (it7.hasNext()) {
            arrayList7.add(b((String) it7.next()));
        }
        M = AbstractC6552oM.t0(arrayList7);
        Set setI8 = B52.i("karachhi", "korchi", "korchhi", "karchhi", "karchi", "kortesi", "kortechi");
        ArrayList arrayList8 = new ArrayList(AbstractC7088qM.r(setI8, 10));
        Iterator it8 = setI8.iterator();
        while (it8.hasNext()) {
            arrayList8.add(b((String) it8.next()));
        }
        N = AbstractC6552oM.t0(arrayList8);
        Set setI9 = B52.i("karab", "karabo", "korbo", "karbo", "dekhab", "dekhbo", "pathab", "pathabo", "khulab", "khulbo");
        ArrayList arrayList9 = new ArrayList(AbstractC7088qM.r(setI9, 10));
        Iterator it9 = setI9.iterator();
        while (it9.hasNext()) {
            arrayList9.add(b((String) it9.next()));
        }
        O = AbstractC6552oM.t0(arrayList9);
        Set setI10 = B52.i("set", "an", "af", "ple", "sebh", "dilit", "lak", "anlak", "taip", "kal", "chalu", "sarch", "chek", "apadet");
        ArrayList arrayList10 = new ArrayList(AbstractC7088qM.r(setI10, 10));
        Iterator it10 = setI10.iterator();
        while (it10.hasNext()) {
            arrayList10.add(b((String) it10.next()));
        }
        P = AbstractC6552oM.t0(arrayList10);
        Set setI11 = B52.i("chesta", "cheshta", "opeksha", "apeksha", "kotha", "katha", "golpo", "galpa", "bhalobasa", "mon", "man");
        ArrayList arrayList11 = new ArrayList(AbstractC7088qM.r(setI11, 10));
        Iterator it11 = setI11.iterator();
        while (it11.hasNext()) {
            arrayList11.add(b((String) it11.next()));
        }
        Q = AbstractC6552oM.t0(arrayList11);
        R = B52.i("na", "ni", "nai");
        S = B52.i("tumi", "apani", "apni", "tui");
        int i2 = 10;
        List<List> listI = AbstractC6820pM.i(AbstractC6820pM.i("kuch", "aur"), AbstractC6820pM.i("aur", "kuch"), AbstractC6820pM.i("tab", "tak"), AbstractC6820pM.i("thik", "hai"), AbstractC6820pM.i("hai", "na"), AbstractC6820pM.i("kaisa", "laga"), AbstractC6820pM.i("kaisi", "lagi"), AbstractC6820pM.i("ar", "kichhu"), AbstractC6820pM.i("ar", "kichu"), AbstractC6820pM.i("thik", "achhe"), AbstractC6820pM.i("thik", "ache"), AbstractC6820pM.i("anything", "else"), AbstractC6820pM.i("sounds", "good"));
        ArrayList arrayList12 = new ArrayList(AbstractC7088qM.r(listI, 10));
        for (List list : listI) {
            ArrayList arrayList13 = new ArrayList(AbstractC7088qM.r(list, i2));
            Iterator it12 = list.iterator();
            while (it12.hasNext()) {
                arrayList13.add(b((String) it12.next()));
            }
            arrayList12.add(arrayList13);
            i2 = 10;
        }
        T = arrayList12;
        Set setI12 = B52.i("okay", "ok", "thik", "hai", "na", "theek", "haan", "han", "accha", "acha", "right", "sahi", "kya");
        ArrayList arrayList14 = new ArrayList(AbstractC7088qM.r(setI12, 10));
        Iterator it13 = setI12.iterator();
        while (it13.hasNext()) {
            arrayList14.add(b((String) it13.next()));
        }
        U = AbstractC6552oM.t0(arrayList14);
        V = B52.i("kaunsa", "konsa", "kaunsi", "konsi", "kab", "kahan", "kaha", "kis", "kise", "kisko", "kitna", "kitne", "kaun", "which", "who", "when", "where");
        W = B52.i("batao", "bataiye", "bataen", "boliye", "bolo", "batana", "chahiye", "balo", "bolun");
        List<List> listI2 = AbstractC6820pM.i(AbstractC6820pM.i("tum", "khud"), AbstractC6820pM.i("ap", "khud"), AbstractC6820pM.i("tu", "khud"), AbstractC6820pM.i("khud", "kar"), AbstractC6820pM.i("khud", "kariye"), AbstractC6820pM.i("bhej", "do", "mujhe"), AbstractC6820pM.i("mujhe", "bhej", "do"), AbstractC6820pM.i("mujhe", "bhejo"), AbstractC6820pM.i("tap", "kariye"), AbstractC6820pM.i("tap", "karo"), AbstractC6820pM.i("click", "karo"), AbstractC6820pM.i("click", "kariye"), AbstractC6820pM.i("tumi", "nije"), AbstractC6820pM.i("apni", "nije"), AbstractC6820pM.i("tumi", "shudhu"), AbstractC6820pM.i("apni", "shudhu"), AbstractC6820pM.i("you", "can"), Collections.singletonList("yourself"));
        int i3 = 10;
        ArrayList arrayList15 = new ArrayList(AbstractC7088qM.r(listI2, 10));
        for (List list2 : listI2) {
            ArrayList arrayList16 = new ArrayList(AbstractC7088qM.r(list2, i3));
            Iterator it14 = list2.iterator();
            while (it14.hasNext()) {
                arrayList16.add(b((String) it14.next()));
            }
            arrayList15.add(arrayList16);
            i3 = 10;
        }
        X = arrayList15;
        List<List> listI3 = AbstractC6820pM.i(AbstractC6820pM.i("possible", "nahi"), AbstractC6820pM.i("allowed", "nahi"), AbstractC6820pM.i("access", "nahi"), AbstractC6820pM.i("parbo", "na"), AbstractC6820pM.i("parb", "na"), AbstractC6820pM.i("parchhi", "na"), AbstractC6820pM.i("i", "can", "t"), AbstractC6820pM.i("not", "able"));
        int i4 = 10;
        ArrayList arrayList17 = new ArrayList(AbstractC7088qM.r(listI3, 10));
        for (List list3 : listI3) {
            ArrayList arrayList18 = new ArrayList(AbstractC7088qM.r(list3, i4));
            Iterator it15 = list3.iterator();
            while (it15.hasNext()) {
                arrayList18.add(b((String) it15.next()));
            }
            arrayList17.add(arrayList18);
            i4 = 10;
        }
        Y = arrayList17;
        Z = B52.i("sakti", "sakta", "sakte", "paungi", "paunga", "pa", "pati");
        a0 = AbstractC6820pM.i(AbstractC6820pM.i("ye", "lo"), AbstractC6820pM.i("ye", "rahi"), AbstractC6820pM.i("ye", "raha"), AbstractC6820pM.i("yeh", "lo"), AbstractC6820pM.i("yeh", "rahi"), AbstractC6820pM.i("here", "it", "is"), AbstractC6820pM.i("here", "you", "go"));
        b0 = AbstractC6820pM.i(AbstractC6820pM.i("ab", "se"), Collections.singletonList("hamesha"), AbstractC6820pM.i("jab", "bhi"), AbstractC6820pM.i("aj", "se"), AbstractC6820pM.i("from", "now"), Collections.singletonList("always"));
        c0 = B52.i("ruko", "ruk", "rukiye", "sabar", "wait", "thairo", "daraw", "darao");
        List<List> listI4 = AbstractC6820pM.i(AbstractC6820pM.i("main", "khud"), AbstractC6820pM.i("mai", "khud"), AbstractC6820pM.i("me", "khud"), AbstractC6820pM.i("main", "kar", "leta"), AbstractC6820pM.i("mai", "kar", "leta"), AbstractC6820pM.i("main", "dikhata"), AbstractC6820pM.i("main", "bhejta"), AbstractC6820pM.i("ami", "nije"));
        ArrayList arrayList19 = new ArrayList(AbstractC7088qM.r(listI4, 10));
        for (List list4 : listI4) {
            ArrayList arrayList20 = new ArrayList(AbstractC7088qM.r(list4, 10));
            Iterator it16 = list4.iterator();
            while (it16.hasNext()) {
                arrayList20.add(b((String) it16.next()));
            }
            arrayList19.add(arrayList20);
        }
        d0 = arrayList19;
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0256  */
    /* JADX WARN: Code duplicated, block: B:121:0x025d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0267  */
    /* JADX WARN: Code duplicated, block: B:127:0x027a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0282  */
    /* JADX WARN: Code duplicated, block: B:142:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:145:0x02da  */
    /* JADX WARN: Code duplicated, block: B:150:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:167:0x032d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0337  */
    /* JADX WARN: Code duplicated, block: B:173:0x0347  */
    /* JADX WARN: Code duplicated, block: B:176:0x0350  */
    /* JADX WARN: Code duplicated, block: B:182:0x0361  */
    /* JADX WARN: Code duplicated, block: B:211:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:212:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:214:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:215:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:221:0x040e  */
    /* JADX WARN: Code duplicated, block: B:222:0x0417  */
    /* JADX WARN: Code duplicated, block: B:224:0x041b  */
    /* JADX WARN: Code duplicated, block: B:227:0x044d  */
    /* JADX WARN: Code duplicated, block: B:228:0x0456  */
    /* JADX WARN: Code duplicated, block: B:236:0x046c  */
    /* JADX WARN: Code duplicated, block: B:239:0x0476  */
    /* JADX WARN: Code duplicated, block: B:242:0x0485  */
    /* JADX WARN: Code duplicated, block: B:246:0x0497  */
    /* JADX WARN: Code duplicated, block: B:248:0x049e  */
    /* JADX WARN: Code duplicated, block: B:250:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:253:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:254:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:256:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:257:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:263:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:279:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:284:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:288:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:289:0x03c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:? A[LOOP:8: B:168:0x0331->B:303:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:? A[LOOP:9: B:180:0x035b->B:305:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x048d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:? A[LOOP:12: B:237:0x0470->B:311:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01bd  */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x048b, code lost:
    
        if (d(r6, defpackage.AbstractC1916Sk2.d0) != false) goto L244;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:224:0x041b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.AbstractC5143j53 a(defpackage.C1812Rk2 r29) {
        /*
            Method dump skipped, instruction units count: 1248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AbstractC1916Sk2.a(Rk2):j53");
    }

    public static String b(String str) {
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "aa", "a", false), "ee", "i", false), "oo", "u", false);
    }

    public static boolean c(List list, Set set) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (set.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(List list, List list2) {
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            List list3 = (List) it.next();
            int size = list.size() - list3.size();
            if (size >= 0) {
                for (int i2 = 0; i2 >= 0; i2++) {
                    int size2 = list3.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (!AbstractC2894ag3.b(list.get(i2 + i3), list3.get(i3))) {
                            if (i2 == size) {
                                break;
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean e(List list) {
        int iMin;
        List<String> listSubList;
        if (c(list, o) || d(list, p)) {
            return true;
        }
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 < size) {
            String str = (String) list.get(i2);
            i2++;
            String str2 = (String) list.get(i2);
            if (AbstractC2894ag3.b(str2, "to") || AbstractC2894ag3.b(str2, "toh")) {
                List list2 = t;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (AbstractC8011tn2.l(str, (String) it.next(), false)) {
                            if (str.length() <= 4) {
                                break;
                            }
                            return true;
                        }
                    }
                }
            }
        }
        int iIndexOf = list.indexOf("jab");
        if (iIndexOf >= 0 && (list.subList(iIndexOf, list.size()).contains("to") || list.subList(iIndexOf, list.size()).contains("toh"))) {
            return true;
        }
        Iterator it2 = list.iterator();
        int i3 = 0;
        while (true) {
            iMin = -1;
            if (!it2.hasNext()) {
                i3 = -1;
                break;
            }
            if (u.contains((String) it2.next())) {
                break;
            }
            i3++;
        }
        Iterator it3 = list.iterator();
        int i4 = 0;
        while (it3.hasNext()) {
            if (v.contains((String) it3.next())) {
                iMin = i4;
                break;
            }
            i4++;
        }
        if (i3 >= 0) {
            int i5 = i3 + 1;
            if (iMin <= i3) {
                iMin = Math.min(list.size(), i3 + 6);
            }
            listSubList = list.subList(i5, iMin);
        } else {
            if (iMin <= 0) {
                return false;
            }
            listSubList = list.subList(0, iMin);
        }
        boolean z2 = listSubList instanceof Collection;
        if (!z2 || !listSubList.isEmpty()) {
            Iterator it4 = listSubList.iterator();
            while (it4.hasNext()) {
                if (w.contains((String) it4.next())) {
                    return false;
                }
            }
        }
        if (!z2 || !listSubList.isEmpty()) {
            for (String str3 : listSubList) {
                if (x.contains(str3)) {
                    return true;
                }
                if (str3.length() > 3 && (AbstractC8011tn2.l(str3, "ao", false) || AbstractC8011tn2.l(str3, "iye", false))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public static boolean f(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (AbstractC8011tn2.l(string, "?", false) || AbstractC8011tn2.l(string, "？", false)) {
            return true;
        }
        List listN = n(string);
        if (listN.isEmpty()) {
            return false;
        }
        if (C.contains(AbstractC6552oM.I(listN))) {
            return true;
        }
        if (!listN.isEmpty()) {
            Iterator it = listN.iterator();
            while (it.hasNext()) {
                if (D.contains((String) it.next())) {
                }
            }
            if (!E.contains(AbstractC6552oM.R(listN))) {
                return false;
            }
        } else if (!E.contains(AbstractC6552oM.R(listN))) {
            return false;
        }
        return true;
    }

    public static boolean g(String str, String str2) {
        if (str2 == null || i.contains(str2)) {
            return false;
        }
        if (h.contains(str2) || q(str2)) {
            return true;
        }
        return (AbstractC2894ag3.b(str, "kar") || AbstractC2894ag3.b(str, "kara")) && j.contains(str2);
    }

    public static boolean h(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!r.contains(str)) {
                List list2 = b;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            continue;
                        } else if (AbstractC8011tn2.u(str, (String) it2.next(), false)) {
                            if (AbstractC8011tn2.l(str, "o", false) || AbstractC8011tn2.l(str, "iye", false)) {
                            }
                        }
                    }
                }
            }
            if (!list.isEmpty()) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    if (s.contains((String) it3.next())) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean i(String str) {
        boolean zK;
        ArrayList arrayListM = m(str);
        if (arrayListM.isEmpty()) {
            zK = false;
        } else {
            List listM0 = AbstractC6552oM.m0(2, arrayListM);
            if (!listM0.isEmpty()) {
                Iterator it = listM0.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (f((String) it.next())) {
                            zK = false;
                        }
                    }
                }
            }
            zK = k((String) AbstractC6552oM.R(arrayListM));
        }
        if (!zK) {
            ArrayList arrayListM2 = m(str);
            if (arrayListM2.isEmpty()) {
                return false;
            }
            Iterator it2 = arrayListM2.iterator();
            while (it2.hasNext()) {
                if (l((String) it2.next()) != null) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean j(int i2, List list) {
        int iMax = Math.max(0, i2 - 4);
        int iMin = Math.min(list.size() - 1, i2 + 2);
        if (iMax <= iMin) {
            while (!J.contains(list.get(iMax))) {
                if (AbstractC2894ag3.b(list.get(iMax), "ek") && AbstractC6552oM.B(m, AbstractC6552oM.L(iMax + 1, list))) {
                    return true;
                }
                if (iMax != iMin) {
                    iMax++;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x019d  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x021a  */
    /* JADX WARN: Code duplicated, block: B:127:0x021f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0227  */
    /* JADX WARN: Code duplicated, block: B:132:0x022f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0242  */
    /* JADX WARN: Code duplicated, block: B:149:0x0268  */
    /* JADX WARN: Code duplicated, block: B:150:0x026a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0272  */
    /* JADX WARN: Code duplicated, block: B:153:0x027d  */
    /* JADX WARN: Code duplicated, block: B:155:0x0283  */
    /* JADX WARN: Code duplicated, block: B:156:0x0288  */
    /* JADX WARN: Code duplicated, block: B:164:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:188:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:? A[LOOP:2: B:34:0x0072->B:189:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:? A[LOOP:3: B:43:0x0094->B:192:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x00c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[LOOP:4: B:51:0x00b1->B:195:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x029f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x01be A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    public static boolean k(String str) {
        boolean zIsEmpty;
        Set set;
        int size;
        int i2;
        int size2;
        int i3;
        int size3;
        int i4;
        String str2;
        String str3;
        boolean zB;
        Set set2;
        String strB;
        boolean zQ;
        Map map;
        boolean zQ2;
        String strB2;
        boolean zG;
        Iterator it;
        Iterator it2;
        Iterator it3;
        List listN = n(str);
        if (listN.isEmpty()) {
            return false;
        }
        if (!listN.isEmpty()) {
            Iterator it4 = listN.iterator();
            while (it4.hasNext()) {
                if (n.contains((String) it4.next())) {
                    return false;
                }
            }
        }
        if (!c(listN, o) && !d(listN, p) && !d(listN, z)) {
            if (!listN.isEmpty()) {
                Iterator it5 = listN.iterator();
                while (it5.hasNext()) {
                    if (q.contains((String) it5.next())) {
                    }
                }
                if (!listN.isEmpty()) {
                    it3 = listN.iterator();
                    while (it3.hasNext()) {
                        if (y.contains((String) it3.next())) {
                            return false;
                        }
                    }
                }
                zIsEmpty = listN.isEmpty();
                set = k;
                if (!zIsEmpty) {
                    it = listN.iterator();
                    while (it.hasNext()) {
                        if (set.contains((String) it.next())) {
                            if (listN.isEmpty()) {
                                it2 = listN.iterator();
                                while (it2.hasNext()) {
                                    if (l.contains((String) it2.next())) {
                                        return false;
                                    }
                                }
                                break;
                                break;
                            }
                            break;
                        }
                    }
                }
                size = listN.size();
                i2 = 0;
                while (true) {
                    Set set3 = m;
                    if (i2 < size) {
                        String str4 = (String) listN.get(i2);
                        int i5 = i2 + 1;
                        String str5 = (String) AbstractC6552oM.L(i5, listN);
                        String str6 = (String) AbstractC6552oM.L(i2 + 2, listN);
                        boolean zB2 = AbstractC2894ag3.b(str4, "let");
                        Set set4 = A;
                        i2 = !zB2 ? i5 : i5;
                    } else {
                        size2 = listN.size() - 1;
                        while (i3 < size2) {
                            if (!AbstractC2894ag3.b(listN.get(i3), "ek")) {
                            }
                        }
                        size3 = listN.size();
                        i4 = 0;
                        while (i4 < size3) {
                            str2 = (String) listN.get(i4);
                            str3 = (String) AbstractC6552oM.L(i4 - 1, listN);
                            String str7 = (String) AbstractC6552oM.L(i4 - 2, listN);
                            i4++;
                            zB = AbstractC6552oM.B(c, (String) AbstractC6552oM.L(i4, listN));
                            set2 = e;
                            if (zB) {
                                if (AbstractC8011tn2.l(str2, "ti", false)) {
                                    zQ2 = false;
                                    if (!zQ2) {
                                        if (d.contains(str2)) {
                                            zG = false;
                                        } else {
                                            zG = false;
                                        }
                                        if (zG) {
                                        }
                                    }
                                    return true;
                                }
                                strB2 = AbstractC5868ln2.B(2, str2);
                                if (set2.contains(strB2)) {
                                    zQ2 = g(strB2, str3);
                                } else {
                                    zQ2 = q(strB2);
                                }
                                if (!zQ2) {
                                    if (d.contains(str2)) {
                                        zG = false;
                                    } else {
                                        zG = false;
                                    }
                                    if (zG) {
                                    }
                                }
                                return true;
                            }
                            if (AbstractC8011tn2.l(str2, "ungi", false)) {
                                strB = AbstractC5868ln2.B(4, str2);
                            } else {
                                zQ = false;
                                if (zQ) {
                                    return true;
                                }
                                if (!set.contains(str2)) {
                                }
                            }
                            if (strB.length() == 0) {
                                zQ = false;
                            } else {
                                map = f;
                                if (map.containsKey(strB)) {
                                    zQ = g((String) PU0.d(strB, map), str3);
                                } else if (set2.contains(strB)) {
                                    zQ = g(strB, str3);
                                } else if (strB.equals("bata")) {
                                    zQ = false;
                                } else {
                                    zQ = false;
                                }
                            }
                            if (zQ) {
                                return true;
                            }
                            if (!set.contains(str2)) {
                            }
                        }
                    }
                }
                return true;
            }
            if (!listN.isEmpty()) {
                it3 = listN.iterator();
                while (it3.hasNext()) {
                    if (y.contains((String) it3.next())) {
                        return false;
                    }
                }
            }
            zIsEmpty = listN.isEmpty();
            set = k;
            if (!zIsEmpty) {
                it = listN.iterator();
                while (it.hasNext()) {
                    if (set.contains((String) it.next())) {
                        if (listN.isEmpty()) {
                            break;
                        }
                        it2 = listN.iterator();
                        while (it2.hasNext()) {
                            if (l.contains((String) it2.next())) {
                                return false;
                            }
                        }
                        break;
                    }
                }
            }
            size = listN.size();
            i2 = 0;
            while (true) {
                Set set5 = m;
                if (i2 < size) {
                    String str8 = (String) listN.get(i2);
                    int i6 = i2 + 1;
                    String str9 = (String) AbstractC6552oM.L(i6, listN);
                    String str10 = (String) AbstractC6552oM.L(i2 + 2, listN);
                    boolean zB3 = AbstractC2894ag3.b(str8, "let");
                    Set set6 = A;
                    if ((!zB3 && AbstractC2894ag3.b(str9, "me") && AbstractC6552oM.B(set6, str10)) || ((AbstractC2894ag3.b(str8, "i") && AbstractC2894ag3.b(str9, "ll") && AbstractC6552oM.B(set6, str10)) || ((AbstractC2894ag3.b(str8, "i") && AbstractC2894ag3.b(str9, "will") && AbstractC6552oM.B(set6, str10)) || (((AbstractC2894ag3.b(str8, "one") || AbstractC2894ag3.b(str8, "a")) && AbstractC6552oM.B(set5, str9) && (B52.i("just", "give", null).contains(AbstractC6552oM.L(i2 - 1, listN)) || AbstractC2894ag3.b(str8, "one"))) || ((B.contains(str8) && (AbstractC2894ag3.b(str9, "now") || str9 == null)) || (AbstractC2894ag3.b(str8, "on") && AbstractC2894ag3.b(str9, "it") && str10 == null)))))) {
                        break;
                    }
                } else {
                    size2 = listN.size() - 1;
                    for (i3 = 0; i3 < size2; i3++) {
                        if (!AbstractC2894ag3.b(listN.get(i3), "ek") && set5.contains(listN.get(i3 + 1))) {
                            return true;
                        }
                    }
                    size3 = listN.size();
                    i4 = 0;
                    while (i4 < size3) {
                        str2 = (String) listN.get(i4);
                        str3 = (String) AbstractC6552oM.L(i4 - 1, listN);
                        String str11 = (String) AbstractC6552oM.L(i4 - 2, listN);
                        i4++;
                        zB = AbstractC6552oM.B(c, (String) AbstractC6552oM.L(i4, listN));
                        set2 = e;
                        if (zB) {
                            if (AbstractC8011tn2.l(str2, "ti", false) || AbstractC8011tn2.l(str2, "ta", false) || AbstractC8011tn2.l(str2, "te", false)) {
                                strB2 = AbstractC5868ln2.B(2, str2);
                                if (set2.contains(strB2)) {
                                    zQ2 = g(strB2, str3);
                                } else {
                                    zQ2 = q(strB2);
                                }
                            } else {
                                zQ2 = false;
                            }
                            if (!zQ2) {
                                if (d.contains(str2) || str3 == null) {
                                    zG = false;
                                } else {
                                    zG = set2.contains(str3) ? g(str3, str11) : q(str3);
                                }
                                if (zG) {
                                }
                            }
                            return true;
                        }
                        if (AbstractC8011tn2.l(str2, "ungi", false) && !AbstractC8011tn2.l(str2, "unga", false)) {
                            zQ = false;
                        } else {
                            strB = AbstractC5868ln2.B(4, str2);
                            if (strB.length() == 0) {
                                zQ = false;
                            } else {
                                map = f;
                                if (map.containsKey(strB)) {
                                    zQ = g((String) PU0.d(strB, map), str3);
                                } else if (set2.contains(strB)) {
                                    zQ = g(strB, str3);
                                } else if (strB.equals("bata") || strB.equals("bat")) {
                                    zQ = false;
                                } else {
                                    zQ = q(strB);
                                }
                            }
                        }
                        if (zQ) {
                            return true;
                        }
                        if (!set.contains(str2) && (AbstractC2894ag3.b(str3, "karke") || AbstractC2894ag3.b(str3, "ke") || AbstractC2894ag3.b(str3, "kar"))) {
                            if (str11 != null && (h.contains(str11) || q(str11) || AbstractC2894ag3.b(str3, "karke"))) {
                                return true;
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0190  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:156:0x024b  */
    /* JADX WARN: Code duplicated, block: B:168:0x0278  */
    /* JADX WARN: Code duplicated, block: B:181:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:183:0x02be  */
    /* JADX WARN: Code duplicated, block: B:185:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:199:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:? A[LOOP:1: B:27:0x0058->B:200:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:? A[LOOP:2: B:36:0x0079->B:203:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:? A[LOOP:3: B:45:0x009a->B:206:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:? A[LOOP:4: B:53:0x00b9->B:209:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x00f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:? A[LOOP:5: B:62:0x00df->B:212:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x029e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0184 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cf A[EDGE_INSN: B:50:0x00b2->B:58:0x00cf BREAK  A[LOOP:3: B:45:0x009a->B:206:?], EDGE_INSN: B:207:0x00cf->B:58:0x00cf BREAK  A[LOOP:3: B:45:0x009a->B:206:?]] */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:71:0x011a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0123  */
    /* JADX WARN: Code duplicated, block: B:76:0x012b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x014e A[ADDED_TO_REGION] */
    public static String l(String str) {
        boolean zIsEmpty;
        int i2;
        int size;
        int i3;
        String str2;
        int i4;
        int size2;
        int i5;
        Set set;
        int size3;
        int i6;
        String str3;
        String str4;
        Set set2;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        if (k(str)) {
            return "base";
        }
        List listN = n(str);
        if (!listN.isEmpty()) {
            if (!listN.isEmpty()) {
                Iterator it6 = listN.iterator();
                while (it6.hasNext()) {
                    if (n.contains((String) it6.next())) {
                    }
                }
                if (!c(listN, o)) {
                    if (listN.isEmpty()) {
                        it5 = listN.iterator();
                        while (it5.hasNext()) {
                            if (q.contains((String) it5.next())) {
                            }
                        }
                        if (listN.isEmpty()) {
                            it4 = listN.iterator();
                            while (it4.hasNext()) {
                                if (y.contains((String) it4.next())) {
                                }
                            }
                            if (listN.isEmpty()) {
                                zIsEmpty = listN.isEmpty();
                                i2 = 0;
                                Set set3 = G;
                                Set set4 = h;
                                if (zIsEmpty) {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str5 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                } else {
                                    it = listN.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (S.contains((String) it.next())) {
                                            }
                                        } else {
                                            size = listN.size();
                                            i3 = 0;
                                            while (i3 < size) {
                                                str2 = (String) listN.get(i3);
                                                String str6 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                                i4 = i3 + 1;
                                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                    if (K.contains(str2)) {
                                                        return "bn";
                                                    }
                                                    if (!L.contains(str2)) {
                                                    }
                                                    if (!N.contains(str2)) {
                                                    }
                                                    if (O.contains(str2)) {
                                                        continue;
                                                    }
                                                }
                                                i3 = i4;
                                            }
                                        }
                                    }
                                }
                                size2 = listN.size();
                                i5 = 0;
                                while (true) {
                                    set = c;
                                    if (i5 < size2) {
                                        str3 = (String) listN.get(i5);
                                        String str7 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                        String str8 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                        int i7 = i5 + 1;
                                        str4 = (String) AbstractC6552oM.L(i7, listN);
                                        set2 = set;
                                        if (!AbstractC6552oM.B(set2, str4)) {
                                        }
                                        if (!AbstractC6552oM.B(set2, str4)) {
                                        }
                                        if (!AbstractC2894ag3.b(str3, "koshish")) {
                                        }
                                        if (!AbstractC6552oM.B(set2, str4)) {
                                        }
                                        i5 = i7;
                                    } else {
                                        size3 = listN.size();
                                        while (i2 < size3) {
                                            String str9 = (String) listN.get(i2);
                                            i6 = i2 + 1;
                                            if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                            }
                                            i2 = i6;
                                        }
                                    }
                                }
                            } else {
                                it2 = listN.iterator();
                                while (it2.hasNext()) {
                                    if (k.contains((String) it2.next())) {
                                        if (listN.isEmpty()) {
                                            it3 = listN.iterator();
                                            while (it3.hasNext()) {
                                                if (l.contains((String) it3.next())) {
                                                }
                                            }
                                            break;
                                            break;
                                        }
                                        break;
                                    }
                                }
                                zIsEmpty = listN.isEmpty();
                                i2 = 0;
                                Set set5 = G;
                                Set set6 = h;
                                if (zIsEmpty) {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str10 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                } else {
                                    it = listN.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (S.contains((String) it.next())) {
                                            }
                                        } else {
                                            size = listN.size();
                                            i3 = 0;
                                            while (i3 < size) {
                                                str2 = (String) listN.get(i3);
                                                String str11 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                                i4 = i3 + 1;
                                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                    if (K.contains(str2)) {
                                                        return "bn";
                                                    }
                                                    if (!L.contains(str2)) {
                                                    }
                                                    if (!N.contains(str2)) {
                                                    }
                                                    if (O.contains(str2)) {
                                                        continue;
                                                    }
                                                }
                                                i3 = i4;
                                            }
                                        }
                                    }
                                }
                                size2 = listN.size();
                                i5 = 0;
                                while (true) {
                                    set = c;
                                    if (i5 < size2) {
                                        str3 = (String) listN.get(i5);
                                        String str12 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                        String str13 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                        int i8 = i5 + 1;
                                        str4 = (String) AbstractC6552oM.L(i8, listN);
                                        set2 = set;
                                        if (!AbstractC6552oM.B(set2, str4)) {
                                        }
                                        if (!AbstractC6552oM.B(set2, str4)) {
                                        }
                                        if (!AbstractC2894ag3.b(str3, "koshish")) {
                                        }
                                        if (!AbstractC6552oM.B(set2, str4)) {
                                        }
                                        i5 = i8;
                                    } else {
                                        size3 = listN.size();
                                        while (i2 < size3) {
                                            String str14 = (String) listN.get(i2);
                                            i6 = i2 + 1;
                                            if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                            }
                                            i2 = i6;
                                        }
                                    }
                                }
                            }
                        } else if (listN.isEmpty()) {
                            zIsEmpty = listN.isEmpty();
                            i2 = 0;
                            Set set7 = G;
                            Set set8 = h;
                            if (zIsEmpty) {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str15 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            } else {
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (S.contains((String) it.next())) {
                                        }
                                    } else {
                                        size = listN.size();
                                        i3 = 0;
                                        while (i3 < size) {
                                            str2 = (String) listN.get(i3);
                                            String str16 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                            i4 = i3 + 1;
                                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                if (K.contains(str2)) {
                                                    return "bn";
                                                }
                                                if (!L.contains(str2)) {
                                                }
                                                if (!N.contains(str2)) {
                                                }
                                                if (O.contains(str2)) {
                                                    continue;
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                            size2 = listN.size();
                            i5 = 0;
                            while (true) {
                                set = c;
                                if (i5 < size2) {
                                    str3 = (String) listN.get(i5);
                                    String str17 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                    String str18 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                    int i9 = i5 + 1;
                                    str4 = (String) AbstractC6552oM.L(i9, listN);
                                    set2 = set;
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC2894ag3.b(str3, "koshish")) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    i5 = i9;
                                } else {
                                    size3 = listN.size();
                                    while (i2 < size3) {
                                        String str19 = (String) listN.get(i2);
                                        i6 = i2 + 1;
                                        if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                        }
                                        i2 = i6;
                                    }
                                }
                            }
                        } else {
                            it2 = listN.iterator();
                            while (it2.hasNext()) {
                                if (k.contains((String) it2.next())) {
                                    if (listN.isEmpty()) {
                                        it3 = listN.iterator();
                                        while (it3.hasNext()) {
                                            if (l.contains((String) it3.next())) {
                                            }
                                        }
                                        break;
                                        break;
                                    }
                                    break;
                                }
                            }
                            zIsEmpty = listN.isEmpty();
                            i2 = 0;
                            Set set9 = G;
                            Set set10 = h;
                            if (zIsEmpty) {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            } else {
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (S.contains((String) it.next())) {
                                        }
                                    } else {
                                        size = listN.size();
                                        i3 = 0;
                                        while (i3 < size) {
                                            str2 = (String) listN.get(i3);
                                            String str111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                            i4 = i3 + 1;
                                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                if (K.contains(str2)) {
                                                    return "bn";
                                                }
                                                if (!L.contains(str2)) {
                                                }
                                                if (!N.contains(str2)) {
                                                }
                                                if (O.contains(str2)) {
                                                    continue;
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                            size2 = listN.size();
                            i5 = 0;
                            while (true) {
                                set = c;
                                if (i5 < size2) {
                                    str3 = (String) listN.get(i5);
                                    String str112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                    String str113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                    int i10 = i5 + 1;
                                    str4 = (String) AbstractC6552oM.L(i10, listN);
                                    set2 = set;
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC2894ag3.b(str3, "koshish")) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    i5 = i10;
                                } else {
                                    size3 = listN.size();
                                    while (i2 < size3) {
                                        String str114 = (String) listN.get(i2);
                                        i6 = i2 + 1;
                                        if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                        }
                                        i2 = i6;
                                    }
                                }
                            }
                        }
                    } else if (listN.isEmpty()) {
                        it4 = listN.iterator();
                        while (it4.hasNext()) {
                            if (y.contains((String) it4.next())) {
                            }
                        }
                        if (listN.isEmpty()) {
                            zIsEmpty = listN.isEmpty();
                            i2 = 0;
                            Set set11 = G;
                            Set set12 = h;
                            if (zIsEmpty) {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str115 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            } else {
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (S.contains((String) it.next())) {
                                        }
                                    } else {
                                        size = listN.size();
                                        i3 = 0;
                                        while (i3 < size) {
                                            str2 = (String) listN.get(i3);
                                            String str116 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                            i4 = i3 + 1;
                                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                if (K.contains(str2)) {
                                                    return "bn";
                                                }
                                                if (!L.contains(str2)) {
                                                }
                                                if (!N.contains(str2)) {
                                                }
                                                if (O.contains(str2)) {
                                                    continue;
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                            size2 = listN.size();
                            i5 = 0;
                            while (true) {
                                set = c;
                                if (i5 < size2) {
                                    str3 = (String) listN.get(i5);
                                    String str117 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                    String str118 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                    int i11 = i5 + 1;
                                    str4 = (String) AbstractC6552oM.L(i11, listN);
                                    set2 = set;
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC2894ag3.b(str3, "koshish")) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    i5 = i11;
                                } else {
                                    size3 = listN.size();
                                    while (i2 < size3) {
                                        String str119 = (String) listN.get(i2);
                                        i6 = i2 + 1;
                                        if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                        }
                                        i2 = i6;
                                    }
                                }
                            }
                        } else {
                            it2 = listN.iterator();
                            while (it2.hasNext()) {
                                if (k.contains((String) it2.next())) {
                                    if (listN.isEmpty()) {
                                        it3 = listN.iterator();
                                        while (it3.hasNext()) {
                                            if (l.contains((String) it3.next())) {
                                            }
                                        }
                                        break;
                                        break;
                                    }
                                    break;
                                }
                            }
                            zIsEmpty = listN.isEmpty();
                            i2 = 0;
                            Set set13 = G;
                            Set set14 = h;
                            if (zIsEmpty) {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str1110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            } else {
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (S.contains((String) it.next())) {
                                        }
                                    } else {
                                        size = listN.size();
                                        i3 = 0;
                                        while (i3 < size) {
                                            str2 = (String) listN.get(i3);
                                            String str1111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                            i4 = i3 + 1;
                                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                if (K.contains(str2)) {
                                                    return "bn";
                                                }
                                                if (!L.contains(str2)) {
                                                }
                                                if (!N.contains(str2)) {
                                                }
                                                if (O.contains(str2)) {
                                                    continue;
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                            size2 = listN.size();
                            i5 = 0;
                            while (true) {
                                set = c;
                                if (i5 < size2) {
                                    str3 = (String) listN.get(i5);
                                    String str1112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                    String str1113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                    int i12 = i5 + 1;
                                    str4 = (String) AbstractC6552oM.L(i12, listN);
                                    set2 = set;
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC2894ag3.b(str3, "koshish")) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    i5 = i12;
                                } else {
                                    size3 = listN.size();
                                    while (i2 < size3) {
                                        String str1114 = (String) listN.get(i2);
                                        i6 = i2 + 1;
                                        if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                        }
                                        i2 = i6;
                                    }
                                }
                            }
                        }
                    } else if (listN.isEmpty()) {
                        zIsEmpty = listN.isEmpty();
                        i2 = 0;
                        Set set15 = G;
                        Set set16 = h;
                        if (zIsEmpty) {
                            size = listN.size();
                            i3 = 0;
                            while (i3 < size) {
                                str2 = (String) listN.get(i3);
                                String str1115 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                i4 = i3 + 1;
                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                    if (K.contains(str2)) {
                                        return "bn";
                                    }
                                    if (!L.contains(str2)) {
                                    }
                                    if (!N.contains(str2)) {
                                    }
                                    if (O.contains(str2)) {
                                        continue;
                                    }
                                }
                                i3 = i4;
                            }
                        } else {
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (S.contains((String) it.next())) {
                                    }
                                } else {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str1116 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        size2 = listN.size();
                        i5 = 0;
                        while (true) {
                            set = c;
                            if (i5 < size2) {
                                str3 = (String) listN.get(i5);
                                String str1117 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                String str1118 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                int i13 = i5 + 1;
                                str4 = (String) AbstractC6552oM.L(i13, listN);
                                set2 = set;
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC2894ag3.b(str3, "koshish")) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                i5 = i13;
                            } else {
                                size3 = listN.size();
                                while (i2 < size3) {
                                    String str1119 = (String) listN.get(i2);
                                    i6 = i2 + 1;
                                    if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                    }
                                    i2 = i6;
                                }
                            }
                        }
                    } else {
                        it2 = listN.iterator();
                        while (it2.hasNext()) {
                            if (k.contains((String) it2.next())) {
                                if (listN.isEmpty()) {
                                    it3 = listN.iterator();
                                    while (it3.hasNext()) {
                                        if (l.contains((String) it3.next())) {
                                        }
                                    }
                                    break;
                                    break;
                                }
                                break;
                            }
                        }
                        zIsEmpty = listN.isEmpty();
                        i2 = 0;
                        Set set17 = G;
                        Set set18 = h;
                        if (zIsEmpty) {
                            size = listN.size();
                            i3 = 0;
                            while (i3 < size) {
                                str2 = (String) listN.get(i3);
                                String str11110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                i4 = i3 + 1;
                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                    if (K.contains(str2)) {
                                        return "bn";
                                    }
                                    if (!L.contains(str2)) {
                                    }
                                    if (!N.contains(str2)) {
                                    }
                                    if (O.contains(str2)) {
                                        continue;
                                    }
                                }
                                i3 = i4;
                            }
                        } else {
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (S.contains((String) it.next())) {
                                    }
                                } else {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str11111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        size2 = listN.size();
                        i5 = 0;
                        while (true) {
                            set = c;
                            if (i5 < size2) {
                                str3 = (String) listN.get(i5);
                                String str11112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                String str11113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                int i14 = i5 + 1;
                                str4 = (String) AbstractC6552oM.L(i14, listN);
                                set2 = set;
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC2894ag3.b(str3, "koshish")) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                i5 = i14;
                            } else {
                                size3 = listN.size();
                                while (i2 < size3) {
                                    String str11114 = (String) listN.get(i2);
                                    i6 = i2 + 1;
                                    if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                    }
                                    i2 = i6;
                                }
                            }
                        }
                    }
                }
            } else if (!c(listN, o) && !d(listN, p) && !d(listN, z)) {
                if (listN.isEmpty()) {
                    it5 = listN.iterator();
                    while (it5.hasNext()) {
                        if (q.contains((String) it5.next())) {
                        }
                    }
                    if (listN.isEmpty()) {
                        it4 = listN.iterator();
                        while (it4.hasNext()) {
                            if (y.contains((String) it4.next())) {
                            }
                        }
                        if (listN.isEmpty()) {
                            zIsEmpty = listN.isEmpty();
                            i2 = 0;
                            Set set19 = G;
                            Set set110 = h;
                            if (zIsEmpty) {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str11115 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            } else {
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (S.contains((String) it.next())) {
                                        }
                                    } else {
                                        size = listN.size();
                                        i3 = 0;
                                        while (i3 < size) {
                                            str2 = (String) listN.get(i3);
                                            String str11116 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                            i4 = i3 + 1;
                                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                if (K.contains(str2)) {
                                                    return "bn";
                                                }
                                                if (!L.contains(str2)) {
                                                }
                                                if (!N.contains(str2)) {
                                                }
                                                if (O.contains(str2)) {
                                                    continue;
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                            size2 = listN.size();
                            i5 = 0;
                            while (true) {
                                set = c;
                                if (i5 < size2) {
                                    str3 = (String) listN.get(i5);
                                    String str11117 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                    String str11118 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                    int i15 = i5 + 1;
                                    str4 = (String) AbstractC6552oM.L(i15, listN);
                                    set2 = set;
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC2894ag3.b(str3, "koshish")) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    i5 = i15;
                                } else {
                                    size3 = listN.size();
                                    while (i2 < size3) {
                                        String str11119 = (String) listN.get(i2);
                                        i6 = i2 + 1;
                                        if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                        }
                                        i2 = i6;
                                    }
                                }
                            }
                        } else {
                            it2 = listN.iterator();
                            while (it2.hasNext()) {
                                if (k.contains((String) it2.next())) {
                                    if (listN.isEmpty()) {
                                        it3 = listN.iterator();
                                        while (it3.hasNext()) {
                                            if (l.contains((String) it3.next())) {
                                            }
                                        }
                                        break;
                                        break;
                                    }
                                    break;
                                }
                            }
                            zIsEmpty = listN.isEmpty();
                            i2 = 0;
                            Set set111 = G;
                            Set set112 = h;
                            if (zIsEmpty) {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str111110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            } else {
                                it = listN.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (S.contains((String) it.next())) {
                                        }
                                    } else {
                                        size = listN.size();
                                        i3 = 0;
                                        while (i3 < size) {
                                            str2 = (String) listN.get(i3);
                                            String str111111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                            i4 = i3 + 1;
                                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                                if (K.contains(str2)) {
                                                    return "bn";
                                                }
                                                if (!L.contains(str2)) {
                                                }
                                                if (!N.contains(str2)) {
                                                }
                                                if (O.contains(str2)) {
                                                    continue;
                                                }
                                            }
                                            i3 = i4;
                                        }
                                    }
                                }
                            }
                            size2 = listN.size();
                            i5 = 0;
                            while (true) {
                                set = c;
                                if (i5 < size2) {
                                    str3 = (String) listN.get(i5);
                                    String str111112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                    String str111113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                    int i16 = i5 + 1;
                                    str4 = (String) AbstractC6552oM.L(i16, listN);
                                    set2 = set;
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    if (!AbstractC2894ag3.b(str3, "koshish")) {
                                    }
                                    if (!AbstractC6552oM.B(set2, str4)) {
                                    }
                                    i5 = i16;
                                } else {
                                    size3 = listN.size();
                                    while (i2 < size3) {
                                        String str111114 = (String) listN.get(i2);
                                        i6 = i2 + 1;
                                        if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                        }
                                        i2 = i6;
                                    }
                                }
                            }
                        }
                    } else if (listN.isEmpty()) {
                        zIsEmpty = listN.isEmpty();
                        i2 = 0;
                        Set set113 = G;
                        Set set114 = h;
                        if (zIsEmpty) {
                            size = listN.size();
                            i3 = 0;
                            while (i3 < size) {
                                str2 = (String) listN.get(i3);
                                String str111115 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                i4 = i3 + 1;
                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                    if (K.contains(str2)) {
                                        return "bn";
                                    }
                                    if (!L.contains(str2)) {
                                    }
                                    if (!N.contains(str2)) {
                                    }
                                    if (O.contains(str2)) {
                                        continue;
                                    }
                                }
                                i3 = i4;
                            }
                        } else {
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (S.contains((String) it.next())) {
                                    }
                                } else {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str111116 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        size2 = listN.size();
                        i5 = 0;
                        while (true) {
                            set = c;
                            if (i5 < size2) {
                                str3 = (String) listN.get(i5);
                                String str111117 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                String str111118 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                int i17 = i5 + 1;
                                str4 = (String) AbstractC6552oM.L(i17, listN);
                                set2 = set;
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC2894ag3.b(str3, "koshish")) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                i5 = i17;
                            } else {
                                size3 = listN.size();
                                while (i2 < size3) {
                                    String str111119 = (String) listN.get(i2);
                                    i6 = i2 + 1;
                                    if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                    }
                                    i2 = i6;
                                }
                            }
                        }
                    } else {
                        it2 = listN.iterator();
                        while (it2.hasNext()) {
                            if (k.contains((String) it2.next())) {
                                if (listN.isEmpty()) {
                                    it3 = listN.iterator();
                                    while (it3.hasNext()) {
                                        if (l.contains((String) it3.next())) {
                                        }
                                    }
                                    break;
                                    break;
                                }
                                break;
                            }
                        }
                        zIsEmpty = listN.isEmpty();
                        i2 = 0;
                        Set set115 = G;
                        Set set116 = h;
                        if (zIsEmpty) {
                            size = listN.size();
                            i3 = 0;
                            while (i3 < size) {
                                str2 = (String) listN.get(i3);
                                String str1111110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                i4 = i3 + 1;
                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                    if (K.contains(str2)) {
                                        return "bn";
                                    }
                                    if (!L.contains(str2)) {
                                    }
                                    if (!N.contains(str2)) {
                                    }
                                    if (O.contains(str2)) {
                                        continue;
                                    }
                                }
                                i3 = i4;
                            }
                        } else {
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (S.contains((String) it.next())) {
                                    }
                                } else {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str1111111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        size2 = listN.size();
                        i5 = 0;
                        while (true) {
                            set = c;
                            if (i5 < size2) {
                                str3 = (String) listN.get(i5);
                                String str1111112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                String str1111113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                int i18 = i5 + 1;
                                str4 = (String) AbstractC6552oM.L(i18, listN);
                                set2 = set;
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC2894ag3.b(str3, "koshish")) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                i5 = i18;
                            } else {
                                size3 = listN.size();
                                while (i2 < size3) {
                                    String str1111114 = (String) listN.get(i2);
                                    i6 = i2 + 1;
                                    if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                    }
                                    i2 = i6;
                                }
                            }
                        }
                    }
                } else if (listN.isEmpty()) {
                    it4 = listN.iterator();
                    while (it4.hasNext()) {
                        if (y.contains((String) it4.next())) {
                        }
                    }
                    if (listN.isEmpty()) {
                        zIsEmpty = listN.isEmpty();
                        i2 = 0;
                        Set set117 = G;
                        Set set118 = h;
                        if (zIsEmpty) {
                            size = listN.size();
                            i3 = 0;
                            while (i3 < size) {
                                str2 = (String) listN.get(i3);
                                String str1111115 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                i4 = i3 + 1;
                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                    if (K.contains(str2)) {
                                        return "bn";
                                    }
                                    if (!L.contains(str2)) {
                                    }
                                    if (!N.contains(str2)) {
                                    }
                                    if (O.contains(str2)) {
                                        continue;
                                    }
                                }
                                i3 = i4;
                            }
                        } else {
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (S.contains((String) it.next())) {
                                    }
                                } else {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str1111116 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        size2 = listN.size();
                        i5 = 0;
                        while (true) {
                            set = c;
                            if (i5 < size2) {
                                str3 = (String) listN.get(i5);
                                String str1111117 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                String str1111118 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                int i19 = i5 + 1;
                                str4 = (String) AbstractC6552oM.L(i19, listN);
                                set2 = set;
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC2894ag3.b(str3, "koshish")) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                i5 = i19;
                            } else {
                                size3 = listN.size();
                                while (i2 < size3) {
                                    String str1111119 = (String) listN.get(i2);
                                    i6 = i2 + 1;
                                    if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                    }
                                    i2 = i6;
                                }
                            }
                        }
                    } else {
                        it2 = listN.iterator();
                        while (it2.hasNext()) {
                            if (k.contains((String) it2.next())) {
                                if (listN.isEmpty()) {
                                    it3 = listN.iterator();
                                    while (it3.hasNext()) {
                                        if (l.contains((String) it3.next())) {
                                        }
                                    }
                                    break;
                                    break;
                                }
                                break;
                            }
                        }
                        zIsEmpty = listN.isEmpty();
                        i2 = 0;
                        Set set119 = G;
                        Set set1110 = h;
                        if (zIsEmpty) {
                            size = listN.size();
                            i3 = 0;
                            while (i3 < size) {
                                str2 = (String) listN.get(i3);
                                String str11111110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                i4 = i3 + 1;
                                if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                    if (K.contains(str2)) {
                                        return "bn";
                                    }
                                    if (!L.contains(str2)) {
                                    }
                                    if (!N.contains(str2)) {
                                    }
                                    if (O.contains(str2)) {
                                        continue;
                                    }
                                }
                                i3 = i4;
                            }
                        } else {
                            it = listN.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (S.contains((String) it.next())) {
                                    }
                                } else {
                                    size = listN.size();
                                    i3 = 0;
                                    while (i3 < size) {
                                        str2 = (String) listN.get(i3);
                                        String str11111111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                        i4 = i3 + 1;
                                        if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                            if (K.contains(str2)) {
                                                return "bn";
                                            }
                                            if (!L.contains(str2)) {
                                            }
                                            if (!N.contains(str2)) {
                                            }
                                            if (O.contains(str2)) {
                                                continue;
                                            }
                                        }
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        size2 = listN.size();
                        i5 = 0;
                        while (true) {
                            set = c;
                            if (i5 < size2) {
                                str3 = (String) listN.get(i5);
                                String str11111112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                                String str11111113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                                int i110 = i5 + 1;
                                str4 = (String) AbstractC6552oM.L(i110, listN);
                                set2 = set;
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                if (!AbstractC2894ag3.b(str3, "koshish")) {
                                }
                                if (!AbstractC6552oM.B(set2, str4)) {
                                }
                                i5 = i110;
                            } else {
                                size3 = listN.size();
                                while (i2 < size3) {
                                    String str11111114 = (String) listN.get(i2);
                                    i6 = i2 + 1;
                                    if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                    }
                                    i2 = i6;
                                }
                            }
                        }
                    }
                } else if (listN.isEmpty()) {
                    zIsEmpty = listN.isEmpty();
                    i2 = 0;
                    Set set1111 = G;
                    Set set1112 = h;
                    if (zIsEmpty) {
                        size = listN.size();
                        i3 = 0;
                        while (i3 < size) {
                            str2 = (String) listN.get(i3);
                            String str11111115 = (String) AbstractC6552oM.L(i3 - 1, listN);
                            i4 = i3 + 1;
                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                if (K.contains(str2)) {
                                    return "bn";
                                }
                                if (!L.contains(str2) && str11111115 != null && (M.contains(str11111115) || AbstractC8011tn2.l(str11111115, "iye", false) || AbstractC8011tn2.l(str11111115, "ie", false))) {
                                    return "bn";
                                }
                                if (!N.contains(str2) && str11111115 != null && !Q.contains(str11111115) && (set1112.contains(str11111115) || set1111.contains(str11111115) || P.contains(str11111115) || j(i3, listN))) {
                                    return "bn";
                                }
                                if (O.contains(str2) && j(i3, listN)) {
                                    return "bn";
                                }
                            }
                            i3 = i4;
                        }
                    } else {
                        it = listN.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (S.contains((String) it.next())) {
                                }
                            } else {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str11111116 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            }
                        }
                    }
                    size2 = listN.size();
                    i5 = 0;
                    while (true) {
                        set = c;
                        if (i5 < size2) {
                            str3 = (String) listN.get(i5);
                            String str11111117 = (String) AbstractC6552oM.L(i5 - 1, listN);
                            String str11111118 = (String) AbstractC6552oM.L(i5 - 2, listN);
                            int i111 = i5 + 1;
                            str4 = (String) AbstractC6552oM.L(i111, listN);
                            set2 = set;
                            if (!AbstractC6552oM.B(set2, str4) && d.contains(str3) && str11111117 != null && ((e.contains(str11111117) && str11111118 != null && (set1111.contains(str11111118) || p(str11111118))) || p(str11111117))) {
                                return "vocab";
                            }
                            if (!AbstractC6552oM.B(set2, str4) && ((AbstractC2894ag3.b(str3, "deti") || AbstractC2894ag3.b(str3, "leti") || AbstractC2894ag3.b(str3, "deta") || AbstractC2894ag3.b(str3, "leta") || AbstractC2894ag3.b(str3, "dete") || AbstractC2894ag3.b(str3, "lete")) && str11111117 != null && ((str11111117.equals("kar") && str11111118 != null && (set1112.contains(str11111118) || set1111.contains(str11111118) || q(str11111118) || p(str11111118))) || p(str11111117)))) {
                                return "vocab";
                            }
                            if (!AbstractC2894ag3.b(str3, "koshish") && AbstractC2894ag3.b(str11111117, "ki") && str11111118 != null && AbstractC8011tn2.l(str11111118, "ne", false) && (q(AbstractC5868ln2.B(2, str11111118)) || p(AbstractC5868ln2.B(2, str11111118)))) {
                                return "vocab";
                            }
                            if (!AbstractC6552oM.B(set2, str4) && ((AbstractC8011tn2.l(str3, "ti", false) || AbstractC8011tn2.l(str3, "ta", false)) && p(AbstractC5868ln2.B(2, str3)) && j(i5, listN))) {
                                return "vocab";
                            }
                            i5 = i111;
                        } else {
                            size3 = listN.size();
                            while (i2 < size3) {
                                String str11111119 = (String) listN.get(i2);
                                i6 = i2 + 1;
                                if ((!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN)) && H.contains(str11111119)) || I.contains(str11111119)) {
                                    if (!AbstractC6552oM.B(i, (String) AbstractC6552oM.L(i2 - 1, listN)) && j(i2, listN)) {
                                        return "now";
                                    }
                                }
                                i2 = i6;
                            }
                        }
                    }
                } else {
                    it2 = listN.iterator();
                    while (it2.hasNext()) {
                        if (k.contains((String) it2.next())) {
                            if (listN.isEmpty()) {
                                it3 = listN.iterator();
                                while (it3.hasNext()) {
                                    if (l.contains((String) it3.next())) {
                                    }
                                }
                                break;
                            }
                            break;
                        }
                    }
                    zIsEmpty = listN.isEmpty();
                    i2 = 0;
                    Set set1113 = G;
                    Set set1114 = h;
                    if (zIsEmpty) {
                        size = listN.size();
                        i3 = 0;
                        while (i3 < size) {
                            str2 = (String) listN.get(i3);
                            String str111111110 = (String) AbstractC6552oM.L(i3 - 1, listN);
                            i4 = i3 + 1;
                            if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                if (K.contains(str2)) {
                                    return "bn";
                                }
                                if (!L.contains(str2)) {
                                }
                                if (!N.contains(str2)) {
                                }
                                if (O.contains(str2)) {
                                    continue;
                                }
                            }
                            i3 = i4;
                        }
                    } else {
                        it = listN.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (S.contains((String) it.next())) {
                                }
                            } else {
                                size = listN.size();
                                i3 = 0;
                                while (i3 < size) {
                                    str2 = (String) listN.get(i3);
                                    String str111111111 = (String) AbstractC6552oM.L(i3 - 1, listN);
                                    i4 = i3 + 1;
                                    if (AbstractC6552oM.B(R, AbstractC6552oM.L(i4, listN))) {
                                        if (K.contains(str2)) {
                                            return "bn";
                                        }
                                        if (!L.contains(str2)) {
                                        }
                                        if (!N.contains(str2)) {
                                        }
                                        if (O.contains(str2)) {
                                            continue;
                                        }
                                    }
                                    i3 = i4;
                                }
                            }
                        }
                    }
                    size2 = listN.size();
                    i5 = 0;
                    while (true) {
                        set = c;
                        if (i5 < size2) {
                            str3 = (String) listN.get(i5);
                            String str111111112 = (String) AbstractC6552oM.L(i5 - 1, listN);
                            String str111111113 = (String) AbstractC6552oM.L(i5 - 2, listN);
                            int i112 = i5 + 1;
                            str4 = (String) AbstractC6552oM.L(i112, listN);
                            set2 = set;
                            if (!AbstractC6552oM.B(set2, str4)) {
                            }
                            if (!AbstractC6552oM.B(set2, str4)) {
                            }
                            if (!AbstractC2894ag3.b(str3, "koshish")) {
                            }
                            if (!AbstractC6552oM.B(set2, str4)) {
                            }
                            i5 = i112;
                        } else {
                            size3 = listN.size();
                            while (i2 < size3) {
                                String str111111114 = (String) listN.get(i2);
                                i6 = i2 + 1;
                                if (!AbstractC6552oM.B(set, (String) AbstractC6552oM.L(i6, listN))) {
                                }
                                i2 = i6;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static ArrayList m(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            sb.append(cCharAt);
            if (cCharAt == '.' || cCharAt == '!' || cCharAt == '?' || cCharAt == '\n' || cCharAt == 2404 || cCharAt == 65311) {
                if (!AbstractC8011tn2.o(sb)) {
                    arrayList.add(sb.toString());
                }
                sb.setLength(0);
            }
        }
        if (!AbstractC8011tn2.o(sb)) {
            arrayList.add(sb.toString());
        }
        ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC0094Ax.w((String) it.next(), arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!n((String) obj).isEmpty()) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }

    public static List n(String str) {
        String strB = b(AbstractC6392nk2.m(AbstractC6392nk2.i(str)));
        if (AbstractC8011tn2.o(strB)) {
            return Q50.O;
        }
        List listD0 = AbstractC5868ln2.d0(strB, new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static boolean o(List list) {
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (s.contains((String) it.next())) {
                    return false;
                }
            }
        }
        int size = list.size() - 1;
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) list.get(i2);
            if (AbstractC2894ag3.b(str, "dekh") || AbstractC2894ag3.b(str, "sun") || AbstractC2894ag3.b(str, "watch") || AbstractC2894ag3.b(str, "watching")) {
                if (a.contains(list.get(i2 + 1))) {
                    return true;
                }
            }
            if (AbstractC2894ag3.b(str, "dekhte")) {
                int i3 = i2 + 1;
                if (AbstractC2894ag3.b(list.get(i3), "hain") || AbstractC2894ag3.b(list.get(i3), "hai") || AbstractC2894ag3.b(list.get(i3), "he")) {
                    return true;
                }
            }
            if (AbstractC2894ag3.b(str, "watching") || AbstractC2894ag3.b(str, "listening")) {
                return true;
            }
        }
        return false;
    }

    public static boolean p(String str) {
        Set set = F;
        if (set.contains(str)) {
            return true;
        }
        return AbstractC8011tn2.l(str, "a", false) && set.contains(AbstractC5868ln2.B(1, str));
    }

    public static boolean q(String str) {
        Set set = g;
        if (set.contains(str)) {
            return true;
        }
        return AbstractC8011tn2.l(str, "a", false) && set.contains(AbstractC5868ln2.B(1, str));
    }
}
