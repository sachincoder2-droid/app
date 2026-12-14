package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* JADX INFO: renamed from: Uh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2112Uh2 {
    public static final HashSet a = d("msg", "msgs", "dm", "dms", "inbox", "chat", "chats", "reply", "mesej", "maisej", "masej", "mesaj", "maisaj", "massage", "sms", "messenger", "mesenjar", "maisenjar");
    public static final List b = AbstractC6820pM.i("message", "messag", "mesej", "maisej");
    public static final HashSet c = d("like", "laik", "lyk", "likes", "laiks");
    public static final HashSet d = d("follow", "folo", "folow", "follo");
    public static final HashSet e = d("profile", "profil", "profail", "prophail", "username", "search", "sarch", "sarc");
    public static final List f = AbstractC6820pM.i("dhund", "dhond", "dhud", "khoj", "search");
    public static final HashSet g = d("post", "posts", "upload", "aplod", "uplod", "apload");
    public static final HashSet h = d("kitne", "kitna", "kitni", "kitane", "kitani", "many");
    public static final HashSet i = d("log", "logo", "logon", "views", "view", "video", "photo", "followers", "follower");
    public static final HashSet j = d("tha", "thi", "thin");
    public static final HashSet k = d("rakha", "rakhi", "rakhe", "rakhaa");
    public static final HashSet l = d("mera", "meri", "mere", "my", "apna", "apni", "apne", "hamara", "hamare", "hamari", "humara", "humare", "mine", "amar");
    public static final HashSet m = d("uske", "uska", "uski", "unke", "unka", "unki", "iske", "iska", "iski", "inke", "inka", "inki", "his", "her", "their");
    public static final HashSet n = d("ke", "ka", "ki");
    public static final HashSet o = d("account", "profile", "post", "posts", "story", "stori", "reel", "reels", "video", "page", "id", "photo", "aaj", "kal", "din", "hafte", "mahine", "last", "total", "sab", "sabhi", "log", "kitne", "kitna", "kitni");
    public static final List p = AbstractC6820pM.i("laga", "dal", "post", "upload", "aplod", "share", "bana");
    public static final List q = AbstractC6820pM.i("dekh", "dikh", "padh", "sun", "check", "chek");
    public static final HashSet r = d("kholo", "khol", "open", "opan", "chalao", "chala", "chalado", "chalu", "launch", "start", "jao", "chalo", "on", "karo", "kar", "kardo", "do", "de", "dena", "nikalo", "nikal", "ghuso", "jaiye", "jaa", "ja");
    public static final HashSet s = d("the", "my", "mera", "meri", "mere", "apna", "apni", "apne", "pe", "par", "pr", "me", "mein", "mai", "ko", "ka", "ki", "ke", "se", "ek", "bhi", "aur", "or", "and", "zara", "jara", "jaldi", "please", "plz", "pls", "abhi", "bas", "to", "toh", "na", "haan", "han", "ha", "ji", "mujhe", "tum", "tu", "aap", "hai", "hain", "lie", "lia", "lye", "tumi", "ami", "amar", "eta", "ota", "baby", "babu", "jaan", "yaar", "yar", "bhai", "maya", "maaya", "jarvis", "phir", "fir", "liye", "ye", "yah", "wo", "vo", "is", "isko", "usko", "iss", "ok", "okay", "acha", "accha", "achha", "thik", "theek", "chalo", "hello", "hi", "hey", "sir", "madam", "dear", "hamare", "hamara", "humara", "mera", "now", "for", "me", "tumhe", "please", "jara", "zara", "screen", "home", "phone", "mobile", "main", "hum", "hame", "humko", "mujhko", "ek", "bar", "baar", "thoda", "re", "are", "arre", "oye", "ae", "o", "e", "good", "pehle", "pahle", "chalo", "achha", "sona", "sweetheart", "darling", "page", "id");

    public static void a(JSONObject jSONObject, String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0) throws JSONException {
        String str3;
        Object next;
        String strE;
        String lowerCase;
        String str4;
        String str5;
        String strI;
        String str6;
        String strE2;
        String str7;
        Iterator it = EnumC1904Sh2.T.iterator();
        do {
            str3 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((EnumC1904Sh2) next).O, str));
        EnumC1904Sh2 enumC1904Sh2 = (EnumC1904Sh2) next;
        if (enumC1904Sh2 == null) {
            return;
        }
        boolean z = jSONObject.optBoolean("success") && !AbstractC2894ag3.b(jSONObject.optString("_reason"), "unverified");
        if (str2 != null && (!AbstractC8011tn2.o(str2))) {
            str3 = str2;
        }
        int iB = str3 != null ? b(str3) : 0;
        String str8 = "";
        if (!z || iB == 0 || iB == 1) {
            strE = "";
        } else {
            String strH = NK.h(new StringBuilder(" "), enumC1904Sh2.P, " kholna sirf pehla step tha.");
            if (!enumC1904Sh2.Q) {
                boolean z2 = enumC1904Sh2 == EnumC1904Sh2.INSTAGRAM;
                switch (AbstractC2008Th2.a[AbstractC0094Ax.C(iB)]) {
                    case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                    case 9:
                        strE = AbstractC6079mb1.e(" Agar user ne sirf kholne ko bola tha to bas itna batao. Aur kuch maanga tha to: ", z2 ? "reels -> instagram_reels; profile/search/follow/DM/like/comment -> instagram tool (run_tool se); " : "reels/like -> facebook tool (run_tool se); messages -> Messenger app; ", "baaki -> read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho.");
                        break;
                    case 0:
                    default:
                        throw new C6288nN();
                    case 1:
                        str5 = "Reels ke liye ABHI ";
                        if (z2) {
                            strI = i("instagram_reels", "{\"action\": \"open\"}");
                            str6 = " - agli/pichhli, like, comment aur auto scroll bhi isi tool se, screen pe khud swipe/tap nahi.";
                        } else {
                            strI = i("facebook", "{\"action\": \"open_reels\"}");
                            str6 = " - agli reel aur like bhi isi tool se.";
                        }
                        strE2 = AbstractC6079mb1.e(str5, strI, str6);
                        strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        break;
                    case 2:
                        if (z2) {
                            strI = i("instagram", "{\"action\": \"message\", \"username\": \"<username>\", \"text\": \"<message>\"}");
                            str5 = "Message ke liye ";
                            str6 = " (username na pata ho to pehle action search_user, query me naam). Inbox padhna ho to read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho.";
                            strE2 = AbstractC6079mb1.e(str5, strI, str6);
                        } else {
                            strE2 = "Facebook ke message Messenger app me hote hain: open_app_by_name('Messenger'), phir read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho. WhatsApp ka koi tool yahan nahi.";
                        }
                        strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        break;
                    case 3:
                        if (!z2) {
                            str7 = ((Object) String.valueOf("read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho".charAt(0)).toUpperCase(Locale.ROOT)) + "ead_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho";
                            strE2 = AbstractC3708dj.j(str7, ".");
                            strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        } else {
                            strI = i("instagram", "{\"action\": \"search_user\", \"query\": \"<naam>\"}");
                            str5 = "Kisi ki profile/search ke liye ";
                            str6 = ", phir action open_profile (username); profile pe jo dekhna hai wo read_screen_elements se padh ke batao.";
                            strE2 = AbstractC6079mb1.e(str5, strI, str6);
                            strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        }
                        break;
                    case 4:
                        if (!z2) {
                            str7 = ((Object) String.valueOf("read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho".charAt(0)).toUpperCase(Locale.ROOT)) + "ead_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho";
                            strE2 = AbstractC3708dj.j(str7, ".");
                            strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        } else {
                            strI = i("instagram", "{\"action\": \"follow\", \"username\": \"<username>\"}");
                            str5 = "Follow ke liye ";
                            str6 = " (username na pata ho to pehle action search_user, query me naam).";
                            strE2 = AbstractC6079mb1.e(str5, strI, str6);
                            strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        }
                        break;
                    case 5:
                        if (z2) {
                            strI = i("instagram", "{\"action\": \"like\"}");
                            str5 = "Post screen pe ho to ";
                            str6 = "; reel ho to instagram_reels action like.";
                            strE2 = AbstractC6079mb1.e(str5, strI, str6);
                        } else {
                            strE2 = AbstractC6079mb1.e("Like ke liye ", i("facebook", "{\"action\": \"like\"}"), ".");
                        }
                        strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        break;
                    case 6:
                        if (!z2) {
                            str7 = ((Object) String.valueOf("read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho".charAt(0)).toUpperCase(Locale.ROOT)) + "ead_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho";
                            strE2 = AbstractC3708dj.j(str7, ".");
                            strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        } else {
                            strI = i("instagram", "{\"action\": \"comment\", \"text\": \"<comment>\"}");
                            str5 = "Comment ke liye ";
                            str6 = "; reel ho to instagram_reels action comment.";
                            strE2 = AbstractC6079mb1.e(str5, strI, str6);
                            strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        }
                        break;
                    case 7:
                        strE2 = "Apne followers/views/insights ke liye neeche Profile tab kholo (read_screen_elements -> tap_element), phir read_screen_elements se number padh ke batao. Ye user ka apna account hai, uske phone pe - 'access nahi hai' mat bolo.";
                        strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        break;
                    case 8:
                        strE2 = "Story ke liye post_story, bani hui photo ke liye post_photo_to_social, video/reel ke liye post_to_social - app me khud tap karke post nahi.";
                        strE = AbstractC7055qD2.k(strH, " ", strE2, " 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
                        break;
                    case 10:
                        strE = "";
                        break;
                }
            } else {
                strE = AbstractC3708dj.j(strH, " Ye Lite app hai, iske liye alag tool nahi: read_screen_elements se screen padho, tap_element se sahi cheez dabao, phir dobara padh ke dekho. 'Ho gaya' tabhi bolo jab wo kaam screen pe ho jaye - app kholna wo kaam nahi hai.");
            }
        }
        boolean z3 = iB != 10;
        String strName = enumC1904Sh2.name();
        Locale locale = Locale.ROOT;
        String lowerCase2 = strName.toLowerCase(locale);
        if (iB != 0) {
            switch (iB) {
                case 1:
                    str4 = "OPEN_ONLY";
                    break;
                case 2:
                    str4 = "REELS";
                    break;
                case 3:
                    str4 = "MESSAGE";
                    break;
                case 4:
                    str4 = "PROFILE";
                    break;
                case 5:
                    str4 = "FOLLOW";
                    break;
                case 6:
                    str4 = "LIKE";
                    break;
                case 7:
                    str4 = "COMMENT";
                    break;
                case 8:
                    str4 = "STATS";
                    break;
                case 9:
                    str4 = "POST";
                    break;
                case 10:
                    str4 = "OTHER";
                    break;
                default:
                    throw null;
            }
            lowerCase = str4.toLowerCase(locale);
        } else {
            lowerCase = "no_words";
        }
        boolean z4 = strE.length() > 0 && z3;
        if (!z3 && strE.length() > 0) {
            str8 = " (other shadow)";
        }
        interfaceC0139Bi0.k("APPS next app=" + lowerCase2 + " seen=" + z + " ask=" + lowerCase + " added=" + z4 + str8);
        if (!z3 || strE.length() <= 0) {
            return;
        }
        jSONObject.put("message", jSONObject.optString("message") + strE);
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0221  */
    /* JADX WARN: Code duplicated, block: B:154:0x022b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0242  */
    /* JADX WARN: Code duplicated, block: B:163:0x024c  */
    /* JADX WARN: Code duplicated, block: B:171:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0275  */
    /* JADX WARN: Code duplicated, block: B:192:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:193:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:196:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:199:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:207:0x0301 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0304 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:209:0x0306 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0309  */
    /* JADX WARN: Code duplicated, block: B:213:0x0310  */
    /* JADX WARN: Code duplicated, block: B:216:0x031a  */
    /* JADX WARN: Code duplicated, block: B:222:0x0330  */
    /* JADX WARN: Code duplicated, block: B:225:0x033a  */
    /* JADX WARN: Code duplicated, block: B:231:0x0350  */
    /* JADX WARN: Code duplicated, block: B:234:0x035a  */
    /* JADX WARN: Code duplicated, block: B:239:0x036f  */
    /* JADX WARN: Code duplicated, block: B:242:0x0379  */
    /* JADX WARN: Code duplicated, block: B:248:0x0392  */
    /* JADX WARN: Code duplicated, block: B:251:0x0399  */
    /* JADX WARN: Code duplicated, block: B:254:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:256:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:258:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:264:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:269:0x03da  */
    /* JADX WARN: Code duplicated, block: B:272:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:275:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:300:0x02ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:? A[LOOP:4: B:152:0x0225->B:301:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:? A[LOOP:5: B:161:0x0246->B:304:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x0281 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0271 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:? A[LOOP:7: B:197:0x02e1->B:323:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x0326 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:? A[LOOP:8: B:214:0x0314->B:326:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:? A[LOOP:9: B:223:0x0334->B:329:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:331:0x0368 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:? A[LOOP:10: B:232:0x0354->B:332:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x03be A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x02c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:? A[LOOP:13: B:262:0x03c2->B:345:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x03f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x03e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:? A[RETURN, SYNTHETIC] */
    public static int b(String str) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        HashSet hashSet;
        List list;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Iterator it4;
        Iterator it5;
        Iterable iterableE;
        YB0 it6;
        int i2;
        Iterator it7;
        Iterator it8;
        List listD0 = AbstractC5868ln2.d0(c(AbstractC6392nk2.m(AbstractC6392nk2.i(str))), new char[]{' '}, 0, 6);
        ArrayList<String> arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return 1;
        }
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it9 = arrayList.iterator();
        loop22: while (true) {
            if (!it9.hasNext()) {
                z = false;
                break;
            }
            String str2 = (String) it9.next();
            List list2 = q;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it10 = list2.iterator();
                while (it10.hasNext()) {
                    if (AbstractC8011tn2.u(str2, (String) it10.next(), false)) {
                        z = true;
                        break loop22;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            z2 = false;
            break;
        }
        Iterator it11 = arrayList.iterator();
        loop20: while (true) {
            if (!it11.hasNext()) {
                z2 = false;
                break;
            }
            String str3 = (String) it11.next();
            List list3 = p;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                Iterator it12 = list3.iterator();
                while (it12.hasNext()) {
                    if (AbstractC8011tn2.u(str3, (String) it12.next(), false)) {
                        z2 = true;
                        break loop20;
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            z3 = false;
        } else {
            Iterator it13 = arrayList.iterator();
            while (true) {
                if (it13.hasNext()) {
                    String str4 = (String) it13.next();
                    if (AbstractC8011tn2.u(str4, "reel", false) || str4.equals("ril") || str4.equals("rils") || str4.equals("rilz") || str4.equals("rilsa")) {
                        z3 = true;
                    }
                } else {
                    z3 = false;
                }
            }
        }
        if (arrayList.isEmpty()) {
            z4 = false;
            break;
        }
        Iterator it14 = arrayList.iterator();
        while (true) {
            if (!it14.hasNext()) {
                z4 = false;
                break;
            }
            if (g.contains((String) it14.next())) {
                z4 = true;
                break;
            }
        }
        if (arrayList.isEmpty()) {
            z5 = false;
        } else {
            Iterator it15 = arrayList.iterator();
            while (true) {
                if (it15.hasNext()) {
                    String str5 = (String) it15.next();
                    if (AbstractC8011tn2.u(str5, "stori", false) || AbstractC8011tn2.u(str5, "story", false) || str5.equals("status")) {
                        z5 = true;
                    }
                } else {
                    z5 = false;
                }
            }
        }
        if (arrayList.isEmpty()) {
            z6 = false;
        } else {
            Iterator it16 = arrayList.iterator();
            while (true) {
                if (it16.hasNext()) {
                    String str6 = (String) it16.next();
                    if (!a.contains(str6)) {
                        List list4 = b;
                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                            Iterator it17 = list4.iterator();
                            while (true) {
                                if (!it17.hasNext()) {
                                    continue;
                                } else if (AbstractC8011tn2.u(str6, (String) it17.next(), false)) {
                                }
                            }
                        }
                    }
                    z6 = true;
                } else {
                    z6 = false;
                }
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        HashSet hashSet2 = c;
        if (!zIsEmpty) {
            Iterator it18 = arrayList.iterator();
            while (true) {
                if (it18.hasNext()) {
                    if (h.contains((String) it18.next())) {
                        if (!z3 && !z4 && !z5) {
                            if (!arrayList.isEmpty()) {
                                Iterator it19 = arrayList.iterator();
                                while (true) {
                                    if (it19.hasNext()) {
                                        String str7 = (String) it19.next();
                                        if (i.contains(str7) || hashSet2.contains(str7) || f(str7)) {
                                        }
                                    }
                                }
                            }
                        }
                        z7 = true;
                        break;
                    }
                }
                z7 = false;
                break;
            }
        }
        z7 = false;
        break;
        boolean z8 = (z3 && z4) || (z4 && (!z || z2)) || (z5 && z2);
        boolean zIsEmpty2 = arrayList.isEmpty();
        HashSet hashSet3 = s;
        if (!zIsEmpty2) {
            Iterator it20 = arrayList.iterator();
            while (true) {
                if (!it20.hasNext()) {
                    if (!z7) {
                    }
                    hashSet = j;
                    if (z8) {
                        if (!z) {
                            if (!arrayList.isEmpty()) {
                                it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    if (hashSet.contains((String) it5.next())) {
                                    }
                                }
                            }
                        }
                        return 10;
                    }
                    if (z3) {
                    }
                    if (z3) {
                        return 2;
                    }
                    if (z6) {
                        return 3;
                    }
                    if (!arrayList.isEmpty()) {
                        it4 = arrayList.iterator();
                        while (it4.hasNext()) {
                            if (f((String) it4.next())) {
                                return 7;
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            if (hashSet2.contains((String) it3.next())) {
                                return 6;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        if (!arrayList.isEmpty()) {
                            for (String str8 : arrayList) {
                                if (!e.contains(str8)) {
                                    list = f;
                                    if (list instanceof Collection) {
                                    }
                                    it = list.iterator();
                                    while (it.hasNext()) {
                                        if (AbstractC8011tn2.u(str8, (String) it.next(), false)) {
                                        }
                                    }
                                }
                            }
                        }
                        if (!z8) {
                            if (arrayList.isEmpty()) {
                                return 1;
                            }
                            for (String str9 : arrayList) {
                                if (hashSet3.contains(str9)) {
                                }
                            }
                            return 1;
                        }
                        return 9;
                    }
                    it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (d.contains((String) it2.next())) {
                            if (!arrayList.isEmpty()) {
                                for (String str10 : arrayList) {
                                    if (!hashSet.contains(str10)) {
                                    }
                                }
                            }
                            return 5;
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        while (r3.hasNext()) {
                            if (!e.contains(str8)) {
                                list = f;
                                if (list instanceof Collection) {
                                }
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC8011tn2.u(str8, (String) it.next(), false)) {
                                    }
                                }
                            }
                        }
                    }
                    if (!z8) {
                        if (arrayList.isEmpty()) {
                            return 1;
                        }
                        while (r14.hasNext()) {
                            if (hashSet3.contains(str9)) {
                            }
                        }
                        return 1;
                    }
                    return 9;
                }
                if (h((String) it20.next())) {
                }
                if (!arrayList.isEmpty()) {
                    it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        if (l.contains((String) it8.next())) {
                            return 8;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        if (m.contains((String) it7.next())) {
                        }
                    }
                }
                iterableE = AbstractC6820pM.e(arrayList);
                if (iterableE instanceof Collection) {
                    it6 = iterableE.iterator();
                    while (it6.Q) {
                        int iA = it6.a();
                        i2 = iA + 1;
                        if (i2 < arrayList.size()) {
                        }
                    }
                } else {
                    it6 = iterableE.iterator();
                    while (it6.Q) {
                        int iA2 = it6.a();
                        i2 = iA2 + 1;
                        if (i2 < arrayList.size()) {
                        }
                    }
                }
                return 8;
            }
        }
        if (!z7 && !z6) {
            if (!arrayList.isEmpty()) {
                it8 = arrayList.iterator();
                while (it8.hasNext()) {
                    if (l.contains((String) it8.next())) {
                        return 8;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    if (m.contains((String) it7.next())) {
                    }
                }
            }
            iterableE = AbstractC6820pM.e(arrayList);
            if ((iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                it6 = iterableE.iterator();
                while (it6.Q) {
                    int iA3 = it6.a();
                    i2 = iA3 + 1;
                    if (i2 < arrayList.size() || !n.contains(arrayList.get(i2)) || hashSet3.contains(arrayList.get(iA3)) || e((String) arrayList.get(iA3)) || o.contains(arrayList.get(iA3)) || g((String) arrayList.get(iA3)) || h((String) arrayList.get(iA3))) {
                    }
                }
            }
            return 8;
        }
        hashSet = j;
        if (z8) {
            if (!z) {
                if (!arrayList.isEmpty()) {
                    it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        if (hashSet.contains((String) it5.next())) {
                        }
                    }
                }
            }
            return 10;
        }
        if (z3 || !z4) {
            if (z3) {
                return 2;
            }
            if (z6) {
                return 3;
            }
            if (!arrayList.isEmpty()) {
                it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    if (f((String) it4.next())) {
                        return 7;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    if (hashSet2.contains((String) it3.next())) {
                        return 6;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                if (!arrayList.isEmpty()) {
                    while (r3.hasNext()) {
                        if (!e.contains(str8)) {
                            list = f;
                            if ((list instanceof Collection) || !list.isEmpty()) {
                                it = list.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC8011tn2.u(str8, (String) it.next(), false)) {
                                    }
                                }
                            }
                        }
                    }
                }
                if (!z8) {
                    if (arrayList.isEmpty()) {
                        return 1;
                    }
                    while (r14.hasNext()) {
                        if (hashSet3.contains(str9) && !e(str9) && !g(str9)) {
                            return 10;
                        }
                    }
                    return 1;
                }
            } else {
                it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (d.contains((String) it2.next())) {
                        if (!arrayList.isEmpty()) {
                            while (r14.hasNext()) {
                                if (!hashSet.contains(str10) || k.contains(str10)) {
                                }
                            }
                        }
                        return 5;
                    }
                }
                if (!arrayList.isEmpty()) {
                    while (r3.hasNext()) {
                        if (!e.contains(str8)) {
                            list = f;
                            if (list instanceof Collection) {
                            }
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC8011tn2.u(str8, (String) it.next(), false)) {
                                }
                            }
                        }
                    }
                }
                if (!z8) {
                    if (arrayList.isEmpty()) {
                        return 1;
                    }
                    while (r14.hasNext()) {
                        if (hashSet3.contains(str9)) {
                        }
                    }
                    return 1;
                }
            }
        }
        return 9;
        return 4;
    }

    public static String c(String str) {
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "aa", "a", false), "ee", "i", false), "oo", "u", false);
    }

    public static HashSet d(String... strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            hashSet.add(c(str));
        }
        return hashSet;
    }

    public static boolean e(String str) {
        return (AbstractC4774hi.b(str).isEmpty() ^ true) || str.equals("app") || str.equals("apps") || str.equals("lite");
    }

    public static boolean f(String str) {
        return AbstractC8011tn2.u(str, "comment", false) || AbstractC8011tn2.u(str, "coment", false) || AbstractC8011tn2.u(str, "kament", false) || AbstractC8011tn2.u(str, "kment", false) || AbstractC8011tn2.u(str, "komment", false);
    }

    public static boolean g(String str) {
        return r.contains(str) || AbstractC8011tn2.u(str, "khol", false) || AbstractC8011tn2.u(str, "open", false);
    }

    public static boolean h(String str) {
        return AbstractC8011tn2.u(str, "follower", false) || AbstractC8011tn2.u(str, "foloar", false) || AbstractC8011tn2.u(str, "folovar", false) || AbstractC8011tn2.u(str, "followar", false) || AbstractC8011tn2.u(str, "insight", false) || str.equals("views") || str.equals("vyuj") || str.equals("vyus") || str.equals("dashboard") || str.equals("reach");
    }

    public static String i(String str, String str2) {
        return AbstractC6079mb1.f("run_tool(tool=\"", str, "\", args_json='", str2, "')");
    }
}
