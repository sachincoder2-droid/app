package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: nk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6392nk2 {
    public static final Map a = PU0.g(AbstractC5016ic3.e(21, "k"), AbstractC5016ic3.e(22, "kh"), AbstractC5016ic3.e(23, "g"), AbstractC5016ic3.e(24, "gh"), AbstractC5016ic3.e(25, "ng"), AbstractC5016ic3.e(26, "ch"), AbstractC5016ic3.e(27, "chh"), AbstractC5016ic3.e(28, "j"), AbstractC5016ic3.e(29, "jh"), AbstractC5016ic3.e(30, "ny"), AbstractC5016ic3.e(31, "t"), AbstractC5016ic3.e(32, "th"), AbstractC5016ic3.e(33, "d"), AbstractC5016ic3.e(34, "dh"), AbstractC5016ic3.e(35, "n"), AbstractC5016ic3.e(36, "t"), AbstractC5016ic3.e(37, "th"), AbstractC5016ic3.e(38, "d"), AbstractC5016ic3.e(39, "dh"), AbstractC5016ic3.e(40, "n"), AbstractC5016ic3.e(41, "n"), AbstractC5016ic3.e(42, "p"), AbstractC5016ic3.e(43, "f"), AbstractC5016ic3.e(44, "b"), AbstractC5016ic3.e(45, "bh"), AbstractC5016ic3.e(46, "m"), AbstractC5016ic3.e(47, "y"), AbstractC5016ic3.e(48, "r"), AbstractC5016ic3.e(49, "r"), AbstractC5016ic3.e(50, "l"), AbstractC5016ic3.e(51, "l"), AbstractC5016ic3.e(52, "l"), AbstractC5016ic3.e(53, "v"), AbstractC5016ic3.e(54, "sh"), AbstractC5016ic3.e(55, "sh"), AbstractC5016ic3.e(56, "s"), AbstractC5016ic3.e(57, "h"), AbstractC5016ic3.e(88, "k"), AbstractC5016ic3.e(89, "kh"), AbstractC5016ic3.e(90, "g"), AbstractC5016ic3.e(91, "j"), AbstractC5016ic3.e(92, "d"), AbstractC5016ic3.e(93, "dh"), AbstractC5016ic3.e(94, "f"), AbstractC5016ic3.e(95, "y"));
    public static final int[] b = {2304, 2432, 2560, 2816};
    public static final Map c = PU0.g(AbstractC5016ic3.e(5, "a"), AbstractC5016ic3.e(6, "aa"), AbstractC5016ic3.e(7, "i"), AbstractC5016ic3.e(8, "ee"), AbstractC5016ic3.e(9, "u"), AbstractC5016ic3.e(10, "oo"), AbstractC5016ic3.e(11, "ri"), AbstractC5016ic3.e(14, "e"), AbstractC5016ic3.e(15, "e"), AbstractC5016ic3.e(16, "ai"), AbstractC5016ic3.e(17, "o"), AbstractC5016ic3.e(18, "o"), AbstractC5016ic3.e(19, "o"), AbstractC5016ic3.e(20, "au"));
    public static final Map d = PU0.g(AbstractC5016ic3.e(62, "a"), AbstractC5016ic3.e(63, "i"), AbstractC5016ic3.e(64, "ee"), AbstractC5016ic3.e(65, "u"), AbstractC5016ic3.e(66, "oo"), AbstractC5016ic3.e(67, "ri"), AbstractC5016ic3.e(69, "e"), AbstractC5016ic3.e(70, "e"), AbstractC5016ic3.e(71, "e"), AbstractC5016ic3.e(72, "ai"), AbstractC5016ic3.e(73, "o"), AbstractC5016ic3.e(74, "o"), AbstractC5016ic3.e(75, "o"), AbstractC5016ic3.e(76, "au"));
    public static final int[] e = {2304, 2432, 2560, 2688, 2816, 2944, 3072, 3200, 3328};
    public static final List f = AbstractC6820pM.i(" sos", " s o s", "help", "bachao", "bacha lo", "bachaa", "emergency", "imarj", "emarj", "madad", "madat", "khatr", "police", "pulis", "polis", "ambulan", "accident", "eksid", "danger", "siren", "sayran", "alert", "mar raha", "maar raha", "mar rahi", "maar rahi", "maar de", "mar de", "chor ", "hamla", "attack", " aag ", "fire", "jaan bacha", "jan bacha", "mujhe bacha", "hospital", "haspatal", "bleeding", "khoon", "khun ", "imarajen", "emarajen", "ekseeden", "enbulen", "embulen", " esoes", "sayaran", "alart", "hamala", "aspatal");
    public static final Set g = B52.i("backup", "bakup", "bakap", "baikap", "baikup", "bekap", "bekup", "byakap", "breakup", "brekap", "brekup", "makeup", "mekap", "mekup", "maikap", "wakeup", "vekap", "wekap", "vakeup");
    public static final Set h = B52.i("back", "bak", "baik", "bek", "byak", "break", "brek", "make", "mek", "maik", "wake", "vek", "wek", "vake");
    public static final Set i = B52.i("up", "ap");
    public static final Set j = B52.i("hello", "helo", "halo", "hey", "hi", "hay", "he", "ok", "okay", "o", "oi", "are", "arre");
    public static final Set k = B52.i("maya", "mya", "maia", "maiya", "mayra", "myra", "maira", "may", "mai", "my", "ma", "aya", "mein", "men", "main", "mara");
    public static final Set l = B52.i("app", "eye", "eyes", "arm", "ah", "a");
    public static final List m = AbstractC6820pM.i("awaaz", "aawaz", "awaz", "aawaaz", "aavaaj", "aavaj", "avaaj", "avaj", "awaj", "aawaj", "voice", "vois", "voys", "oyaj", "aawaaj", "aavaz");
    public static final List n = AbstractC6820pM.i(" sebh", "save", " sev ", "sev kar", "sev ho", " seve", "yaad rakh", "yad rakh", "yaad kar", "yad kar", "yaad rakho", "record", "rikord", "recod", "enrol", "enrol", "inrol", "inrole", "register", "rajist", "store", "stor ", "capture", "kaipchar", "kepchar", "kapchar", "sikh lo", "seekh lo", "sikho", "seekho", "sikhlo", "add kar", "ad kar", "jod do", "jodo", "set kar", "memory me", "memori", "feed kar", "train", "tren", "note kar", "save kr", "inarol", "memoree", " not kar");
    public static final List o = AbstractC6820pM.i(" remember", " learn", " add ");
    public static final List p = AbstractC6820pM.i("naye sire", "naye sir se", "nae sire", "naya sir", "shuru se", "shuruaat se", "reset", "riset", "purani hata", "purana hata", "purani awaaz hata", "purani aawaz hata", "dobara se save", "fir se save", "phir se save", "delete kar ke", "hata ke save", "mita ke", "start over", "from scratch");
    public static final List q = AbstractC6820pM.i("pehchan", "pahchan", "pehchaan", "pahachan", "pahachaan", "pehechan", "pehachan", "pechan", "recogni", "identif", "kaun bol", "kon bol", "kaun hoon", "kaun hu", "kon hu", "kon hoon", "whose voice", "who is speak", "meri awaaz hai", "meri aawaz hai", "match kar", "verify");
    public static final List r = AbstractC6820pM.i("so ja", "soja", "so jaa", " so jaa", "sleep", "sone", "chup", "shant", "shaant", "quiet", "silent", " bye", " bai ", "good night", "gud nait", "gudnait", "shubh ratri", "shubhratri", "goodbye", "gud bai", "bye bye", "baad me", "bad me", "bad men", "baad mein", " milte", " jao ", " jaao", " tata", " alvida", "aaram kar", "aram kar", " rest kar", "chale ja", "chali ja", "disconnect", " off ho", " of ho ", " off kar", " of kar", "sleep mode", "standby", "sleep ho", " suno mat", " sun mat", " see you tomorrow", " see you later", " see you soon", " see you kal", " see ya ", "kal baat karenge", "kal baat karte", "kal baat karunga", "kal baat karungi", "kal baat karta h");
    public static final List s = AbstractC6820pM.i(" ok by ", " okay by ", " oke by ", "theek hai by ", "thik hai by ", " chalo by ", " achha by ", " accha by ", " achchha by ", " hmm by ", " by by ");
    public static final List t = AbstractC6820pM.i(" band ho", " band kar", " bandh");
    public static final Set u = B52.i("music", "myoojik", "myujik", "gaana", "gaanaa", "gana", "gaane", "song", "songs", "video", "veediyo", "vidiyo", "torch", "taarch", "flash", "flashlight", "light", "lait", "laait", "wifi", "bluetooth", "blootooth", "data", "deta", "net", "internet", "intarnet", "hotspot", "alarm", "alaarm", "youtube", "yootyoob", "reel", "reels", "camera", "kaimara", "recording", "rikording", "fan", "pankha", "tv", "teevee", "location", "lokeshan", "gps", "notification", "notifications", "intaranet", "vaifai", "vaeefaee", "hotaspot", "flaish", "notifikeshan");
    public static final List v = AbstractC6820pM.i("theek hai", "thik hai", " ok ", " okay", " chalo", " ja ", " jaa ", " kal ", " nikal", " bas ", " enough", "ho gaya", " done", "kaam ho gaya", "kam ho gaya", "aage ka kaam", " thank", "shukriya", "dhanyavad", "ruk ja", "ruko", " stop", " chhod", " chod", " hato", " hat ja", " rehne do", " rahne do", "nahi chahiye", "nahin chahiye", " leave", " off ", " of ", "mute", " rest", "aaram", "aram", "mat bolo", "bolo mat", "bolna band", " ciao");
    public static final List w = AbstractC6820pM.i(" bay ", "gud naeet", "shut down", "shutdown", "shat daun", "shatadaun", "shatdaun", " yao ", " ghumao", " ghumiye", " ghuma ", " ghumabo", " ghumaite", " ghumate", " shuye", " af h", " af mode", " af kar", "afalain", "aflain", "offline", " slip", "pare dak", "pare katha", " bida", "bishram k", "vishram k", "suee ja", "sooee ja", "oonghee ja", " jhop ", " jhopa ", "shoipad", "soipad", " ofalain ho", " ofalain ja", " ofalain chalee", " ofalain kar", " ofalain mod", " ofalain men ja", " ofalaain ho", " ofalaain ja", "kal bat karenge", "kal bat karate", "kal bat karoonga", "kal bat karoongee", "kal bat karata h", " se nikalata hoon", " se nikalata hun", " alavida", " diskanekt", " staindab", " fir bat karate");
    public static final Set x = B52.i("raha", "rahi", "rahe", "rha", "rhi", "rhe", "rahee");
    public static final Set y = B52.i("hoon", "hun", "hu", "hoo", "hn", "hoom");
    public static final Set z = B52.i("main", "mai", "mien");
    public static final Set A = B52.i("ham", "hum", "hamlog", "humlog");
    public static final Set B = B52.i("nahi", "nahin", "naheen", "nahee", "nhi", "nai", "na", "mat");
    public static final Set C = B52.i("khane", "khaane", "nahane", "nahaane", "nhane", "peene", "pine", "sone", "ghumne", "ghoomne", "ghumane", "ghoomane", "padhne", "padhane", "parhne", "nikalne");
    public static final Set D = B52.i("kam", "kaam", "duty", "dyootee", "dyuti", "naukri", "naukaree", "office", "ofis");
    public static final Set E = B52.i("jata", "jaata");
    public static final Set F = B52.i("tak", "ab", "abhi", "abhee", "chalo", "theek", "thik", "hai", "to", "fir", "phir", "ok", "okay", "achha", "accha", "achchha", "han", "haan", "baad", "bad", "bye");
    public static final Set G = B52.i("chalta", "chalti", "nikalta", "nikalti");
    public static final Set H = B52.i("chalata", "chalatee");
    public static final Set I = B52.i("le", "leke", "lekar", "lete", "karke", "kar");
    public static final Set J = B52.i("tumko", "tumhe", "tumhen", "tumako", "tumhein", "aapko", "aapako", "apko", "tujhe", "tujhko");
    public static final Set K = B52.i("milta", "milata", "milti", "milatee", "miltee");
    public static final Set L = B52.i("milunga", "miloonga", "milungi", "miloongi", "miloongee");
    public static final Set M = B52.i("milenge", "milate", "milengay");
    public static final Set N = B52.i("kal", "fir", "phir", "baad", "bad", "subah", "subaha", "shaam", "sham", "raat", "rat", "tab", "dobara", "dubara", "jaldi", "agle", "agli", "later", "der", "sapno", "sapne");
    public static final Set O = B52.i("rahi", "rahee", "rhi", "raha", "rha", "rahe", "gaya", "gayi", "gai", "gayee");
    public static final List P = AbstractC6820pM.i("suna", "sula", "lori", "story", "kahan", "gaana", "gana", "song");
    public static final List Q = AbstractC6820pM.i(" call", " kol", " kaul", " fon", " phon", " phone", "ring", " utha", " pick", " pik ", " pik kar", " lift", " receive", " recive", " risiv", " riseev", " rasiv", " reject", " rijekt", " rijaikt", " decline", " cut", " kat ", " kat do", " kat de", " kato", " kaat", " hang up", " disconnect", " diskanekt", " kaun hai", " kon hai", " kisaka", " kiska", " kisne", " dharo", " kete ", "speaker");
    public static final List R = AbstractC6820pM.i(" dard", "chot ", "chot lag", "zakhm", "jakhm", "zakham", "jakham", "ghayal", "gir gaya", "gir gayi", "gir gaye", "gir gayee", "gir pad", "behosh", "beehosh", "sans nahi", "sans naheen", "saans nahi", "sans nahin", "dam ghut", "heart attack", "hart atak", "dil ka daura", " pain", " hurt", "injur", "bleed", " dar lag", " darr lag", " dar raha", " dar rahi", " darr raha", " dara raha", "khatar", "maar doon", "mar doon", "maar dunga", "mar dunga", "mar dalunga", "maar dalunga", "mar daloonga", "maar daloonga", "jaan se", "jan se mar", "kat doonga", "kaat dunga", "kaat doonga", "kat dunga", "kidnap", "agwa", "apahar", "peechha kar", "pichha kar", "peecha kar", "follow kar raha", "chhedkhan", "chhedchhad", "molest", " rape", "zabardasti", "jabardasti", "dhamki", "dhamakee", "threat", " gun ", "bandook", "bandooq", "pistol", " chaku", " chaaku", " chhura", " knife", " goli ", "goli mar", "kho gaya", "kho gayi", "kho gaye", "lapata", "laapata", " lost ", " dhuan", "dhuaan", "gas leak", "gais leek", " karant", "current lag", " doob", " drown", "suicide", "khudkushi", "khudakushee", "atmahatya", "aatmahatya", "marna chahta", "marana chahata", "mar jaunga", "mar jaoonga", "mar jaungi", "mar jaoongee", "jeena nahi", "jeena naheen", "jina nahi", "save me", " koi hai ", "rescue", "socorro", "secours", "auxilio", " bipad", " byatha", " sahay", " mujhe kat rahe", " mujhe kaat rahe", " mujhe kat liya", " mujhe kaat liya", " kutte kat", " kutte kaat", " kutta kat", " kutta kaat", " nas kat", " nas kaat", " chakoo", "kidanaip", "chhedachhad", "chhedakhan", "hart ataik", " golee ", "golee mar", " agava", "jabaradast");
    public static final List S = AbstractC6820pM.i("مدد", "بچاؤ", "بچاو", "پولیس", "ایمرجنسی", "خطرہ", "ہیلپ", "ایمبولینس", "حادثہ");
    public static final List T = AbstractC6820pM.i(" sos", " s o s", "emergen", "imarj", "emarj", "alert", "aalart", "alart", "siren", "sayran", "police", "pulis", "ambulan", "madad bhej", "madad bula", "help bhej", "help bula", "madad mang", "help mang", " 112", "imarajen", "emarajen", "sayaran", "enbulen", "embulen", " esoes");
    public static final List U = AbstractC6820pM.i(" rahane d", " thaink", "bishram", "vishram");
    public static final C3208br2 V = AbstractC3969eh3.b(K52.m0);
    public static final C3208br2 W = AbstractC3969eh3.b(K52.n0);
    public static final List X = AbstractC6820pM.i("so jaun", "so jaaun", "so jau", "so jaoon", "sone jaun", "sone jau", "sone chalu", "sone jaa", "so jaati", "so jati", "so jaungi", "so rahi", "sleep", "good night", "goodnight", "gud nait", " bye", " tata", "alvida", "chalti hoon", "chalti hu", "chalun", "chaloon", "jaun ", "jaaun", "jaoon", "milte hai", "baad me baat", "kal baat", "aaram kar", "rest kar", "neend", "sone ka", "chup ho jaun", "chup ho jau", "band kar du", "band kar doon", "standby", "wake up");
    public static final List Y = AbstractC6820pM.i("whats", "wats", "vhats", "vhaats", "vats", "vaats", "vots", "vhots");
    public static final Set Z = B52.i("pc", "pcs", "peesee", "pisi", "pesi", "pici", "computer", "computar", "kanpyootar", "kampyootar", "kanpyutar", "kampyutar", "kompyutar", "laptop", "laptap", "laipatop", "laiptop", "leptop", "lepatop", "duet", "duets", "dyooet", "dyuet", "duaet", "dueat", "dveet", "dvit", "dweet", "tveet", "tvit", "tweet", "dvaad", "dvad", "dwad", "conference", "conferens", "konfrens", "kanfrens", "konfarens", "kanfarens", "konferens", "aapas", "apas");
    public static final List a0 = AbstractC6820pM.i(" dono maya", " donon maya", " dono maayaa", " donon maayaa", " tum dono", " tum donon", " ek dusre", " ek doosre", " dusri maya", " doosri maya", " dusri maayaa", " doosri maayaa", " pee see ", " pi si ", " p c ");
    public static final Set b0 = B52.i("kol", "kaul", "fon", "phon", "dial", "dail", "dayal", "lagao", "lagaao", "lagado", "lagana", "lagaiye", "milao", "milaao", "milado", "milana", "milaiye", "video", "vidio", "vidiyo", "veediyo", "veedio", "vidyo", "haan", "han", "ha", "haa", "hn", "yes", "ok", "okay", "theek", "thik", "bilkul", "sure", "pakka", "zaroor", "jaroor", "jarur");
    public static final List c0 = AbstractC6820pM.i("call", "phone", "fone", "ring", "dial");
    public static final List d0 = AbstractC6820pM.i(" laga do", " mila do", " baat kara", " baat karva", " baat karwa", " bat kara", " baat karni");
    public static final List e0 = AbstractC6820pM.i("speaker", "speekar", "spikar", "spiker", "speakar", "speeker", "spekar", "speker", "spikr", "sipikar", "sapeekar", "handsfree");
    public static final Set f0 = B52.i("mat", "matt", "nahi", "nahin", "nahee", "naheen", "nhi", "no", "not", "dont", "never", "without", "bina", "binaa", "bagair", "baghair", "off", "band", "bandh");
    public static final Set g0 = B52.i("dont", "never");
    public static final List h0 = AbstractC6820pM.i("daal", "dal", "kar", "rakh", "laga", "lagaa", "chala", "chalu", "chaalu", "kholo", "khol", "put", "keep", "turn", "use", "switch", "make");
    public static final List i0 = AbstractC6820pM.i(AbstractC5016ic3.e(" don t ", " dont "), AbstractC5016ic3.e(" do not ", " dont "));
    public static final LinkedHashSet j0 = B52.g(B52.g(AbstractC8535vk2.a, AbstractC8535vk2.b), B52.i("mobile", "number", "no", "phone", "whatsapp", "maya", "wala", "wali", "vala", "vali"));
    public static final List k0 = AbstractC6820pM.i("voice", "vois", "voys", "awaaz", "aawaz", "awaz", "aawaaz", "aavaaj", "aavaj", "avaaj", "avaj", "awaj", "aawaj", "audio", "odio", "aadiyo", "audiyo", "record", "rikord", "recod", "bol ke", "bolke", "bol kar", "bolkar", "sunake", "suna ke", "sunaa ke", "whats", "wats", "vhats", "vats", "vaats", "note", " not ", "message", "mesej", "maisej", "mesaj", "msg", "bhej", "send", "sandesh", "odiyo");
    public static final List l0 = AbstractC6820pM.i("mute", "myoot", "myut", "miut", "miyut", "miyoot", " mut ho", " mut kar", "mic band", "mik band", "maik band", "mike band", "mic ko band", "mik ko band", "maik ko band", "mic bandh", "maik bandh", " mic off", " mic of ", " maik of", " mik of", " mike off", " mike of ", " mike ko off", " mike ko of", " mike ko band", " mic ko off", " mic ko of", " mik ko of", " maik ko of", " maik ko off", " maik ko band", "microphone off", "microphone ko off", "microphone band", "microphone ko band", "maikrofon of", "maikrofon ko of", "maikrofon band", "maikata band", "maikta band", "maikta bondho", "maik bondho", "mic bondho", "mike bondho");

    public static boolean a(String str) {
        boolean z2 = false;
        boolean z3 = true;
        List list = (List) V.getValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(str, (String) it.next(), false)) {
                    return true;
                }
            }
        }
        if (AbstractC8011tn2.l(str, " see you ", false)) {
            return true;
        }
        if (!AbstractC5868ln2.x(str, " by the ", false)) {
            List list2 = s;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC5868ln2.x(str, (String) it2.next(), false)) {
                        return true;
                    }
                }
            }
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{' '}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            String str2 = (String) arrayList.get(i2);
            int i3 = i2 + 1;
            String str3 = (String) AbstractC6552oM.L(i3, arrayList);
            String str4 = (String) AbstractC6552oM.L(i2 + 2, arrayList);
            String str5 = (String) AbstractC6552oM.L(i2 - 1, arrayList);
            boolean zB = AbstractC2894ag3.b(str2, "ja");
            Set set = x;
            Set set2 = B;
            Set set3 = y;
            if ((!zB && !AbstractC2894ag3.b(str2, "jaa")) || !AbstractC6552oM.B(set, str3)) {
                Set set4 = E;
                boolean zContains = set4.contains(str2);
                Set set5 = z;
                if (!zContains || !AbstractC6552oM.B(set5, str5) || !AbstractC6552oM.B(set3, str3)) {
                    boolean zContains2 = set4.contains(str2);
                    Set set6 = F;
                    if ((!zContains2 || !AbstractC6552oM.B(set3, str3) || !AbstractC6552oM.B(set5, str4) || (str5 != null && !set6.contains(str5))) && ((!G.contains(str2) || !AbstractC6552oM.B(set3, str3) || (str4 != null && !set5.contains(str4) && !AbstractC2894ag3.b(str5, "ab"))) && (!H.contains(str2) || !AbstractC6552oM.B(set3, str3) || ((str4 != null && !set5.contains(str4) && !AbstractC2894ag3.b(str5, "ab")) || (str5 != null && !set5.contains(str5) && !set6.contains(str5)))))) {
                        if (!K.contains(str2) || !AbstractC6552oM.B(set3, str3)) {
                            if ((L.contains(str2) || M.contains(str2)) && !AbstractC6552oM.B(set2, str5)) {
                                Iterable iterableO = AbstractC9316yf3.o(Math.max(0, i2 - 3), i2);
                                if (!(iterableO instanceof Collection) || !((Collection) iterableO).isEmpty()) {
                                    YB0 it3 = iterableO.iterator();
                                    while (it3.Q) {
                                        if (N.contains(arrayList.get(it3.a()))) {
                                        }
                                    }
                                }
                            }
                            if (AbstractC2894ag3.b(str2, "so") && AbstractC6552oM.B(set, str3) && (AbstractC6552oM.B(set3, str4) || q(arrayList, i2) || e(arrayList, i2))) {
                                if (!AbstractC6552oM.B(set2, str5)) {
                                }
                            } else if (!AbstractC2894ag3.b(str2, "chalee") || ((!AbstractC2894ag3.b(str3, "ja") && !AbstractC2894ag3.b(str3, "jao")) || AbstractC6552oM.B(set, str4))) {
                                if (AbstractC2894ag3.b(str2, "neend") && ((AbstractC2894ag3.b(str3, "aa") || AbstractC2894ag3.b(str3, "a")) && AbstractC6552oM.B(O, str4))) {
                                    if (!arrayList.isEmpty()) {
                                        for (String str6 : arrayList) {
                                            if (!J.contains(str6)) {
                                                List list3 = P;
                                                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                    Iterator it4 = list3.iterator();
                                                    while (true) {
                                                        if (!it4.hasNext()) {
                                                            continue;
                                                        } else if (AbstractC8011tn2.u(str6, (String) it4.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!AbstractC6552oM.B(set2, str5)) {
                        }
                    }
                    return true;
                }
                if (!AbstractC6552oM.B(set2, AbstractC6552oM.L(i2 - 2, arrayList))) {
                    return true;
                }
            } else if (AbstractC6552oM.B(set3, str4) || q(arrayList, i2) || e(arrayList, i2)) {
                String str7 = (String) AbstractC6552oM.L(i2 - 2, arrayList);
                if (str5 == null || (!set2.contains(str5) && !I.contains(str5) && ((str5.length() < 3 || str5.equals("abhee") || (!AbstractC8011tn2.l(str5, "ta", z2) && !AbstractC8011tn2.l(str5, "te", z2) && !AbstractC8011tn2.l(str5, "tee", z2))) && (str5.length() < 4 || ((!AbstractC8011tn2.l(str5, "ne", z2) && !AbstractC8011tn2.l(str5, "ane", z2)) || C.contains(str5) || ((str5.equals("karne") || str5.equals("karane")) && AbstractC6552oM.B(D, str7))))))) {
                    return z3;
                }
            }
            i2 = i3;
            z2 = false;
            z3 = true;
        }
        for (String str8 : t) {
            int iL = AbstractC5868ln2.L(str, str8, 0, false, 6);
            while (iL >= 0) {
                String string = AbstractC5868ln2.u0(str.substring(0, iL)).toString();
                if (!u.contains(AbstractC5868ln2.j0(string, ' ', string))) {
                    return true;
                }
                iL = AbstractC5868ln2.L(str, str8, iL + 1, false, 4);
            }
        }
        return false;
    }

    public static String b(char c2, int i2) {
        if (88 <= i2 && i2 < 96) {
            for (int i3 : b) {
                int i4 = i3 + 128;
                if (i3 > c2 || c2 >= i4) {
                }
            }
            return null;
        }
        return (String) a.get(Integer.valueOf(i2));
    }

    public static boolean c(String str) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return false;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < string.length(); i3++) {
            char cCharAt = string.charAt(i3);
            if (1536 <= cCharAt && cCharAt < 1792) {
                i2++;
            }
        }
        if (i2 >= 2) {
            return true;
        }
        String strE = AbstractC6079mb1.e(" ", m(i(string)), " ");
        List list = T;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static int d(char c2) {
        for (int i2 : e) {
            if (i2 <= c2 && c2 < i2 + 128) {
                return c2 - i2;
            }
        }
        return -1;
    }

    public static boolean e(ArrayList arrayList, int i2) {
        Iterable iterableO = AbstractC9316yf3.o(Math.max(0, i2 - 3), i2);
        if ((iterableO instanceof Collection) && ((Collection) iterableO).isEmpty()) {
            return false;
        }
        YB0 it = iterableO.iterator();
        while (it.Q) {
            if (z.contains(arrayList.get(it.a()))) {
                return true;
            }
        }
        return false;
    }

    public static String f(String str) {
        String strReplace = AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "sh", "s", false), "ph", "f", false), "ck", "k", false), "ee", "i", false), "oo", "u", false).replace('w', 'v').replace('z', 'j').replace('q', 'k');
        StringBuilder sb = new StringBuilder(strReplace.length());
        int length = strReplace.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = strReplace.charAt(i2);
            if (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt) {
                sb.append(cCharAt);
            }
        }
        if (sb.length() > 2 && sb.charAt(sb.length() - 1) == 'y') {
            sb.setCharAt(sb.length() - 1, 'i');
        }
        return sb.toString();
    }

    public static boolean g(String str) {
        List listD0 = AbstractC5868ln2.d0(m(i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!j0.contains((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:77:0x013d A[PHI: r10
  0x013d: PHI (r10v4 int) = (r10v1 int), (r10v2 int) binds: [B:76:0x013b, B:83:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    public static boolean h(String str, List list) {
        List listD0 = AbstractC5868ln2.d0(m(i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!j0.contains((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty() || list.isEmpty()) {
            return false;
        }
        ArrayList<String> arrayList3 = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList3.add(f((String) it.next()));
        }
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String strF = f((String) it2.next());
                if (!arrayList3.isEmpty()) {
                    for (String str2 : arrayList3) {
                        if (strF.length() != 0 && str2.length() != 0) {
                            if (strF.equals(str2)) {
                                return true;
                            }
                            if (strF.length() >= 4 && str2.length() >= 3) {
                                if (AbstractC8011tn2.u(str2, strF, false) || strF.equals(str2)) {
                                    return true;
                                }
                                if (Math.abs(strF.length() - str2.length()) <= 1) {
                                    String str3 = strF.length() <= str2.length() ? strF : str2;
                                    String str4 = strF.length() <= str2.length() ? str2 : strF;
                                    int i2 = 0;
                                    int i3 = 0;
                                    int i4 = 0;
                                    while (true) {
                                        if (i2 >= str3.length() || i3 >= str4.length()) {
                                            if ((str3.length() - i2) + (str4.length() - i3) + i4 > 1) {
                                                break;
                                            }
                                            return true;
                                        }
                                        if (str3.charAt(i2) != str4.charAt(i3)) {
                                            i4++;
                                            if (i4 > 1) {
                                                break;
                                            }
                                            if (str3.length() == str4.length()) {
                                                i2++;
                                            }
                                        } else {
                                            i2++;
                                        }
                                        i3++;
                                    }
                                }
                                String strJ = j(strF);
                                if (strJ.length() >= 4 && strJ.equals(j(str2))) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String i(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = str.charAt(i2);
            int iD = d(cCharAt);
            if (iD < 0) {
                sb.append(cCharAt);
            } else {
                String strB = b(cCharAt, iD);
                Map map = d;
                if (strB != null) {
                    sb.append(strB);
                    int i3 = i2 + 1;
                    if (i3 < length && d(str.charAt(i3)) == 60) {
                        i3 = i2 + 2;
                    }
                    int iD2 = i3 < length ? d(str.charAt(i3)) : -1;
                    String str2 = (String) map.get(Integer.valueOf(iD2));
                    if (str2 != null) {
                        sb.append(str2);
                    } else {
                        if (iD2 != 77) {
                            if (iD2 >= 0 && (b(str.charAt(i3), iD2) != null || iD2 == 2 || iD2 == 1)) {
                                sb.append('a');
                            }
                        }
                        i2 = i3;
                    }
                    i3++;
                    i2 = i3;
                } else {
                    String str3 = (String) c.get(Integer.valueOf(iD));
                    if (str3 == null) {
                        str3 = (String) map.get(Integer.valueOf(iD));
                    }
                    if (str3 != null) {
                        sb.append(str3);
                    } else if (iD == 2 || iD == 1) {
                        sb.append('n');
                    } else if (iD != 77 && iD != 60) {
                        sb.append(cCharAt);
                    }
                }
            }
            i2++;
        }
        return sb.toString();
    }

    public static String j(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            char cCharAt = str.charAt(i2);
            int i4 = i3 + 1;
            if ((i3 == 0 || !AbstractC5868ln2.y("aeiouy", cCharAt)) && (sb.length() == 0 || sb.charAt(sb.length() - 1) != cCharAt)) {
                sb.append(cCharAt);
            }
            i2++;
            i3 = i4;
        }
        return sb.toString();
    }

    public static int k(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return 3;
        }
        String strM = m(i(string));
        StringBuilder sb = new StringBuilder(" ");
        sb.append(strM);
        sb.append(" ");
        return a(sb.toString()) ? 1 : 2;
    }

    public static boolean l(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return false;
        }
        String strE = AbstractC6079mb1.e(" ", m(i(string)), " ");
        if (a(strE)) {
            return false;
        }
        List list = (List) W.getValue();
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static String m(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        String lowerCase = str.toLowerCase(Locale.ROOT);
        int length = lowerCase.length();
        boolean z2 = true;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt)) {
                sb.append(cCharAt);
                z2 = false;
            } else if (!z2) {
                sb.append(' ');
                z2 = true;
            }
        }
        return AbstractC6494o8.l(sb);
    }

    public static int n(String str, List list) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return 3;
        }
        String strE = AbstractC6079mb1.e(" ", m(i(string)), " ");
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                    return 1;
                }
            }
        }
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:? A[LOOP:0: B:60:0x00cf->B:69:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[LOOP:1: B:39:0x0088->B:72:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:2: B:49:0x00ab->B:75:?, LOOP_END, SYNTHETIC] */
    public static EnumC6124mk2 o(String str) {
        List list;
        Iterator it;
        List list2;
        Iterator it2;
        List list3;
        Iterator it3;
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return EnumC6124mk2.S;
        }
        String strE = AbstractC6079mb1.e(" ", m(i(string)), " ");
        List list4 = p;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it4.next(), false)) {
                    return EnumC6124mk2.P;
                }
            }
        }
        List list5 = n;
        boolean z2 = list5 instanceof Collection;
        EnumC6124mk2 enumC6124mk2 = EnumC6124mk2.O;
        if (!z2 || !list5.isEmpty()) {
            Iterator it5 = list5.iterator();
            while (it5.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it5.next(), false)) {
                }
            }
            list = o;
            if ((list instanceof Collection) || !list.isEmpty()) {
                it = list.iterator();
                while (it.hasNext()) {
                    if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                        list2 = m;
                        if (!(list2 instanceof Collection) && list2.isEmpty()) {
                            break;
                        }
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                            }
                        }
                        break;
                    }
                }
            }
            list3 = q;
            if ((list3 instanceof Collection) || !list3.isEmpty()) {
                it3 = list3.iterator();
                while (it3.hasNext()) {
                    if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                        return EnumC6124mk2.Q;
                    }
                }
            }
            return EnumC6124mk2.R;
        }
        list = o;
        if (list instanceof Collection) {
            it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                    list2 = m;
                    if (!(list2 instanceof Collection)) {
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                            }
                        }
                        break;
                        break;
                    }
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                        }
                    }
                    break;
                    break;
                }
            }
        } else {
            it = list.iterator();
            while (it.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                    list2 = m;
                    if (!(list2 instanceof Collection)) {
                        it2 = list2.iterator();
                        while (it2.hasNext()) {
                            if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                            }
                        }
                        break;
                        break;
                    }
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC5868ln2.x(strE, (String) it2.next(), false)) {
                        }
                    }
                    break;
                    break;
                }
            }
        }
        list3 = q;
        if (list3 instanceof Collection) {
            it3 = list3.iterator();
            while (it3.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                    return EnumC6124mk2.Q;
                }
            }
        } else {
            it3 = list3.iterator();
            while (it3.hasNext()) {
                if (AbstractC5868ln2.x(strE, (String) it3.next(), false)) {
                    return EnumC6124mk2.Q;
                }
            }
        }
        return EnumC6124mk2.R;
        return enumC6124mk2;
    }

    public static boolean p(String str) {
        String string = str != null ? AbstractC5868ln2.s0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            return false;
        }
        String strE = AbstractC6079mb1.e(" ", m(i(string)), " ");
        List list = m;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC5868ln2.x(strE, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(ArrayList arrayList, int i2) {
        Iterable iterableO = AbstractC9316yf3.o(Math.max(0, i2 - 3), i2);
        if ((iterableO instanceof Collection) && ((Collection) iterableO).isEmpty()) {
            return false;
        }
        YB0 it = iterableO.iterator();
        while (it.Q) {
            if (A.contains(arrayList.get(it.a()))) {
                return true;
            }
        }
        return false;
    }

    public static int r(String str, List list) {
        int iN = n(str, list);
        if (iN == 2 && BX2.a(str)) {
            return 1;
        }
        return iN;
    }
}
