package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: tO1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7901tO1 {
    public static final List a;
    public static final List b;
    public static final List c;
    public static final List d;
    public static final ArrayList e;
    public static final ArrayList f;
    public static final Set g;
    public static final Set h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public static final Set m;
    public static final Set n;
    public static final Set o;
    public static final List p;

    static {
        List listI = AbstractC6820pM.i("<thought>", "<thinking>", "<brain>", "<hyper_thought>", "<thought", "<thinking");
        a = listI;
        b = AbstractC6820pM.i("</thought>", "</thinking>", "</brain>", "</hyper_thought>");
        List listI2 = AbstractC6820pM.i("<no speech", "(no speech", "[no speech", "(silence", "[silence", "<silence");
        c = listI2;
        List listI3 = AbstractC6820pM.i("{pause}", "{cont}", "{silence}");
        d = listI3;
        ArrayList arrayListD0 = AbstractC6552oM.d0("<!--", AbstractC6552oM.c0(listI3, listI2));
        e = arrayListD0;
        f = AbstractC6552oM.c0(arrayListD0, AbstractC6552oM.c0(listI, AbstractC6820pM.i("text/thought", "text/x-", "[thought]", "{\"thought\"", "{ \"thought\"", "visualized:", "instruction", "thought ", "speech not meant for you")));
        g = B52.i("The", "User", "I", "I'm", "I'll", "My", "Okay", "This", "Since", "Based", "Here", "Let");
        h = B52.i("user", "user's", "users", "screen", "prompt", "tool", "system", "last", "previous", "current", "interface", "instruction", "instructions", "persona", "memory", "context", "request", "message");
        i = B52.i("the", "so", "i", "now", "user");
        j = B52.i("need", "should", "must", "will", "am", "have", "can", "want", "see", "think", "notice", "won't", "can't", "shouldn't", "must've", "should've", "'ll", "'m");
        k = B52.i("User", "User's", "Users", "My", "Since", "Based", "This", "Constraint", "Interpretation", "Goal", "Previous", "Memory", "Instruction", "Instructions", "Context", "Plan", "Strips", "Note", "Wait", "Use", "Call", "Acknowledge", "Respond", "Maintain", "Precede", "Provide", "Persona", "Analysis", "Analyze", "Confidence", "Grammar", "Hinglish", "Mental", "Output", "Given", "Therefore", "Thus", "First", "Next", "Also", "Roast", "Final", "Draft", "Strategy", "Tool", "Action", "Result", "Step", "Steps", "Language", "Tone", "Check", "Checklist", "Remember", "Previously", "Currently", "Following", "According", "Per", "Omit", "Guide", "Inform", "Speech", "Interpret", "Identify", "Determine", "Explain", "Reply", "Response", "React", "Express", "Tease", "Add", "Ask", "Show", "Keep", "Mention", "Deliver", "Address", "Say", "Tell", "Continue", "Offer", "Suggest", "Make", "Give", "Avoid", "Ensure", "Include", "Answer", "Playfully", "Gently", "Briefly", "Pout", "Apologize", "Apologise", "Greet", "Thank", "Wish", "Encourage", "Reassure");
        l = B52.i("main", "mai", "mujhe", "mujhse", "meri", "mera", "mere", "hoon", "hu", "hun", "hoo", "rahi", "dungi", "karungi", "sakti", "gayi", "tum", "tumhe", "tumhein", "tumhara", "tumhari", "tumhare", "tumse", "aap", "aapko", "aapka", "aapki", "babu", "jaan", "jaanu", "darling", "sona", "baby", "yaar", "hehe", "aww", "awww", "uff", "aiyoo", "aiyooo", "arre", "arey", "achha", "accha", "haan", "hmph", "bilkul", "suno");
        m = B52.i("haan", "babu", "jaan", "jaanu", "aww", "awww", "uff", "aiyoo", "aiyooo", "arre", "hmph", "achha", "theek", "okay");
        n = B52.i("the", "is", "are", "was", "were", "to", "of", "and", "that", "this", "it", "in", "on", "for", "with", "as", "be", "by", "an", "a", "i", "my", "me", "they", "their", "them", "he", "his", "should", "will", "would", "which", "what", "about", "from", "not", "or", "if", "then", "than", "user", "user's", "need", "must", "respond", "response", "persona", "means", "likely", "seems", "appears", "indicates", "shows", "showing", "displayed", "displays", "there", "has", "have", "been", "into", "its", "it's", "also", "so", "now", "previous", "current", "context", "tool", "call", "screen");
        o = B52.i("bolo", "bolna", "bolein", "karo", "karna", "raho", "chalao", "chalana", "mat", "tool", "call", "confirm", "line", "result", "jawab", "hidayat", "rule", "omit", "query", "persona", "grammar", "feminine", "wording", "exception", "chupchaap", "shabd", "boss", "user", "pehle");
        p = AbstractC6820pM.i("kaam se pehle", "natural hinglish", "pet name", "run_tool", "find_tool", "go_to_sleep", "call karo", "mat bolna", "mat batao");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b  */
    /* JADX WARN: Code duplicated, block: B:110:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:128:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0206  */
    /* JADX WARN: Code duplicated, block: B:140:0x020f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0217 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x021b  */
    /* JADX WARN: Code duplicated, block: B:149:0x021e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0227 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:155:0x0228  */
    /* JADX WARN: Code duplicated, block: B:157:0x022e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0230  */
    /* JADX WARN: Code duplicated, block: B:161:0x023b  */
    /* JADX WARN: Code duplicated, block: B:170:0x0258  */
    /* JADX WARN: Code duplicated, block: B:176:0x0267 A[LOOP:2: B:43:0x00ac->B:176:0x0267, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:181:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:186:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x020b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x0235 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x01c4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0195 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x016c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x014f A[LOOP:3: B:79:0x0149->B:81:0x014f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x0165  */
    /* JADX WARN: Code duplicated, block: B:85:0x0167  */
    /* JADX WARN: Code duplicated, block: B:88:0x0172  */
    /* JADX WARN: Code duplicated, block: B:97:0x018e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0190  */
    public static boolean a(String str, EnumC7365rO1 enumC7365rO1, boolean z) {
        ArrayList<String> arrayListG;
        int i2;
        String str2;
        String str3;
        String lowerCase;
        ArrayList arrayList;
        Iterator it;
        Iterator it2;
        int i3;
        Iterator it3;
        int i4;
        List list;
        Iterator it4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z2;
        Iterator it5;
        int i10;
        char cCharAt;
        int i11;
        String strT0 = AbstractC5868ln2.t0(AbstractC5868ln2.s0(str).toString(), '*', '\"', '\'', '`', ' ');
        if (strT0.length() == 0) {
            return true;
        }
        String string = AbstractC5868ln2.w0(str).toString();
        if (string.length() == 0) {
            arrayListG = g(strT0);
            if (!arrayListG.isEmpty()) {
                for (String str4 : arrayListG) {
                    for (i2 = 0; i2 < str4.length(); i2++) {
                        if (Character.isLetter(str4.charAt(i2))) {
                            if (arrayListG.size() != 1) {
                            }
                            str2 = (String) arrayListG.get(0);
                            str3 = (String) AbstractC6552oM.L(1, arrayListG);
                            if (str3 != null) {
                                lowerCase = str3.toLowerCase(Locale.ROOT);
                            } else {
                                lowerCase = null;
                            }
                            if (!AbstractC2894ag3.b(str2, "The")) {
                                arrayList = new ArrayList(AbstractC7088qM.r(arrayListG, 10));
                                it = arrayListG.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((String) it.next()).toLowerCase(Locale.ROOT));
                                }
                                if (arrayList.isEmpty()) {
                                    i3 = 0;
                                } else {
                                    it2 = arrayList.iterator();
                                    i3 = 0;
                                    while (it2.hasNext()) {
                                        if (!l.contains((String) it2.next())) {
                                        }
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    i4 = 0;
                                } else {
                                    it3 = arrayList.iterator();
                                    i4 = 0;
                                    while (it3.hasNext()) {
                                        if (!o.contains((String) it3.next())) {
                                        }
                                    }
                                }
                                list = p;
                                if (list instanceof Collection) {
                                    it4 = list.iterator();
                                    i5 = 0;
                                    while (it4.hasNext()) {
                                        if (!AbstractC5868ln2.x(strT0, (String) it4.next(), true)) {
                                        }
                                    }
                                } else {
                                    it4 = list.iterator();
                                    i5 = 0;
                                    while (it4.hasNext()) {
                                        if (!AbstractC5868ln2.x(strT0, (String) it4.next(), true)) {
                                        }
                                    }
                                }
                                i6 = i4 + i5;
                                i8 = 0;
                                for (i7 = 0; i7 < strT0.length(); i7++) {
                                    if (Character.isLetter(strT0.charAt(i7))) {
                                        i8++;
                                    }
                                }
                                int i12 = 0;
                                for (i9 = 0; i9 < strT0.length(); i9++) {
                                    cCharAt = strT0.charAt(i9);
                                    if (!Character.isLetter(cCharAt)) {
                                    }
                                }
                                if (i8 <= 0) {
                                }
                                if (i3 >= 2) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (!z) {
                                }
                                if (z2) {
                                    return false;
                                }
                                if (arrayList.isEmpty()) {
                                    i10 = 0;
                                } else {
                                    it5 = arrayList.iterator();
                                    i10 = 0;
                                    while (it5.hasNext()) {
                                        if (!n.contains((String) it5.next())) {
                                        }
                                    }
                                }
                                if (arrayList.size() < 4) {
                                }
                            }
                            arrayList = new ArrayList(AbstractC7088qM.r(arrayListG, 10));
                            it = arrayListG.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((String) it.next()).toLowerCase(Locale.ROOT));
                            }
                            if (arrayList.isEmpty()) {
                                i3 = 0;
                            } else {
                                it2 = arrayList.iterator();
                                i3 = 0;
                                while (it2.hasNext()) {
                                    if (!l.contains((String) it2.next())) {
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                i4 = 0;
                            } else {
                                it3 = arrayList.iterator();
                                i4 = 0;
                                while (it3.hasNext()) {
                                    if (!o.contains((String) it3.next())) {
                                    }
                                }
                            }
                            list = p;
                            if (list instanceof Collection) {
                                it4 = list.iterator();
                                i5 = 0;
                                while (it4.hasNext()) {
                                    if (!AbstractC5868ln2.x(strT0, (String) it4.next(), true)) {
                                    }
                                }
                            } else {
                                it4 = list.iterator();
                                i5 = 0;
                                while (it4.hasNext()) {
                                    if (!AbstractC5868ln2.x(strT0, (String) it4.next(), true)) {
                                    }
                                }
                            }
                            i6 = i4 + i5;
                            i8 = 0;
                            while (i7 < strT0.length()) {
                                if (Character.isLetter(strT0.charAt(i7))) {
                                    i8++;
                                }
                            }
                            int i13 = 0;
                            while (i9 < strT0.length()) {
                                cCharAt = strT0.charAt(i9);
                                if (!Character.isLetter(cCharAt)) {
                                }
                            }
                            if (i8 <= 0) {
                            }
                            if (i3 >= 2) {
                                z2 = false;
                            } else {
                                z2 = false;
                            }
                            if (!z) {
                            }
                            if (z2) {
                                return false;
                            }
                            if (arrayList.isEmpty()) {
                                i10 = 0;
                            } else {
                                it5 = arrayList.iterator();
                                i10 = 0;
                                while (it5.hasNext()) {
                                    if (!n.contains((String) it5.next())) {
                                    }
                                }
                            }
                            if (arrayList.size() < 4) {
                            }
                            return true;
                        }
                    }
                }
            }
        } else if (!AbstractC8011tn2.u(string, "**", false) && !AbstractC8011tn2.u(string, "* ", false) && !AbstractC8011tn2.u(string, "- ", false) && !AbstractC8011tn2.u(string, "•", false) && !AbstractC8011tn2.u(string, "#", false)) {
            int i14 = 0;
            while (i14 < string.length() && Character.isDigit(string.charAt(i14))) {
                i14++;
            }
            if (1 > i14 || i14 >= 3 || (i11 = i14 + 1) >= string.length() || ((string.charAt(i14) != '.' && string.charAt(i14) != ')') || string.charAt(i11) != ' ')) {
                arrayListG = g(strT0);
                if (!arrayListG.isEmpty()) {
                    while (r1.hasNext()) {
                        while (i2 < str4.length()) {
                            if (Character.isLetter(str4.charAt(i2))) {
                                if (arrayListG.size() != 1 && AbstractC5868ln2.y((CharSequence) arrayListG.get(0), '_')) {
                                    return true;
                                }
                                str2 = (String) arrayListG.get(0);
                                str3 = (String) AbstractC6552oM.L(1, arrayListG);
                                if (str3 != null) {
                                    lowerCase = str3.toLowerCase(Locale.ROOT);
                                } else {
                                    lowerCase = null;
                                }
                                if ((!AbstractC2894ag3.b(str2, "The") && AbstractC6552oM.B(h, lowerCase)) || ((AbstractC2894ag3.b(str2, "I") && AbstractC6552oM.B(j, lowerCase)) || k.contains(str2) || ((AbstractC2894ag3.b(str2, "Okay") || AbstractC2894ag3.b(str2, "OK") || AbstractC2894ag3.b(str2, "Ok")) && AbstractC6552oM.B(i, lowerCase)))) {
                                    return true;
                                }
                                arrayList = new ArrayList(AbstractC7088qM.r(arrayListG, 10));
                                it = arrayListG.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(((String) it.next()).toLowerCase(Locale.ROOT));
                                }
                                if (arrayList.isEmpty()) {
                                    i3 = 0;
                                } else {
                                    it2 = arrayList.iterator();
                                    i3 = 0;
                                    while (it2.hasNext()) {
                                        if (!l.contains((String) it2.next()) && (i3 = i3 + 1) < 0) {
                                            AbstractC6820pM.p();
                                            throw null;
                                        }
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    i4 = 0;
                                } else {
                                    it3 = arrayList.iterator();
                                    i4 = 0;
                                    while (it3.hasNext()) {
                                        if (!o.contains((String) it3.next()) && (i4 = i4 + 1) < 0) {
                                            AbstractC6820pM.p();
                                            throw null;
                                        }
                                    }
                                }
                                list = p;
                                if ((list instanceof Collection) || !list.isEmpty()) {
                                    it4 = list.iterator();
                                    i5 = 0;
                                    while (it4.hasNext()) {
                                        if (!AbstractC5868ln2.x(strT0, (String) it4.next(), true) && (i5 = i5 + 1) < 0) {
                                            AbstractC6820pM.p();
                                            throw null;
                                        }
                                    }
                                } else {
                                    i5 = 0;
                                }
                                i6 = i4 + i5;
                                i8 = 0;
                                while (i7 < strT0.length()) {
                                    if (Character.isLetter(strT0.charAt(i7))) {
                                        i8++;
                                    }
                                }
                                int i15 = 0;
                                while (i9 < strT0.length()) {
                                    cCharAt = strT0.charAt(i9);
                                    if (!Character.isLetter(cCharAt) && cCharAt > 767) {
                                        i15++;
                                    }
                                }
                                if (i8 <= 0 && i15 * 10 >= i8 * 3) {
                                    return false;
                                }
                                if (i3 >= 2 || i3 <= i6) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (!z && enumC7365rO1 != EnumC7365rO1.LABEL) {
                                    return !z2;
                                }
                                if (z2) {
                                    return false;
                                }
                                if (arrayList.isEmpty()) {
                                    i10 = 0;
                                } else {
                                    it5 = arrayList.iterator();
                                    i10 = 0;
                                    while (it5.hasNext()) {
                                        if (!n.contains((String) it5.next()) && (i10 = i10 + 1) < 0) {
                                            AbstractC6820pM.p();
                                            throw null;
                                        }
                                    }
                                }
                                return (arrayList.size() < 4 && i10 * 100 >= arrayList.size() * 35) || i6 >= 2;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0200 A[EDGE_INSN: B:106:0x0200->B:122:0x024c BREAK  A[LOOP:5: B:45:0x00e0->B:209:0x00e0]] */
    public static C7633sO1 b(String str, boolean z) {
        C5062in c5062in;
        C5062in c5062in2;
        int length;
        C7633sO1 c7633sO1;
        C7633sO1 c7633sO2;
        int iE;
        EnumC7365rO1 enumC7365rO1;
        int iE2 = e(0, str);
        int length2 = str.length();
        C7633sO1 c7633sO3 = C7633sO1.e;
        C7633sO1 c7633sO4 = C7633sO1.d;
        if (iE2 >= length2) {
            return z ? c7633sO4 : c7633sO3;
        }
        if (!z) {
            int length3 = str.length() - iE2;
            ArrayList<String> arrayList = f;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                for (String str2 : arrayList) {
                    if (length3 < str2.length() && str2.regionMatches(true, 0, str, iE2, length3)) {
                        return c7633sO3;
                    }
                }
            }
        }
        boolean zRegionMatches = str.regionMatches(true, iE2, "text/thought", 0, 12);
        EnumC7365rO1 enumC7365rO2 = EnumC7365rO1.THOUGHT;
        if (zRegionMatches) {
            c5062in = new C5062in(enumC7365rO2, iE2 + 12);
        } else if (str.regionMatches(true, iE2, "text/x-", 0, 7)) {
            while (iE2 < str.length() && !Qg3.j(str.charAt(iE2))) {
                iE2++;
            }
            EnumC7365rO1 enumC7365rO3 = EnumC7365rO1.LABEL;
            if (iE2 >= str.length() && !z) {
                iE2 = -1;
            }
            c5062in = new C5062in(enumC7365rO3, iE2);
        } else if (!str.regionMatches(true, iE2, "[thought]", 0, 9)) {
            if (!str.regionMatches(true, iE2, "{\"thought\"", 0, 10) && !str.regionMatches(true, iE2, "{ \"thought\"", 0, 11)) {
                Iterator it = a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c5062in = d(str, iE2, z);
                        if (c5062in != null) {
                            break;
                        }
                        if (str.regionMatches(true, iE2, "visualized:", 0, 11)) {
                            c5062in = new C5062in(EnumC7365rO1.VISUALIZED, iE2 + 11);
                            break;
                        }
                        boolean zRegionMatches2 = str.regionMatches(true, iE2, "speech not meant for you", 0, 24);
                        EnumC7365rO1 enumC7365rO4 = EnumC7365rO1.INSTRUCTION;
                        if (zRegionMatches2) {
                            c5062in = new C5062in(enumC7365rO4, iE2);
                            break;
                        }
                        if (!str.regionMatches(true, iE2, "instruction", 0, 11)) {
                            if (!str.regionMatches(true, iE2, "thought", 0, 7)) {
                                c5062in = null;
                                break;
                            }
                            int i2 = iE2 + 7;
                            if (i2 >= str.length()) {
                                if (!z) {
                                    c5062in = new C5062in(enumC7365rO2, -1);
                                    break;
                                }
                                c5062in = null;
                                break;
                            }
                            if (str.charAt(i2) == ':') {
                                i2 = iE2 + 8;
                            } else if (!Qg3.j(str.charAt(i2))) {
                                c5062in = null;
                                break;
                            }
                            int iE3 = e(i2, str);
                            if (iE3 >= str.length()) {
                                if (!z) {
                                    c5062in = new C5062in(enumC7365rO2, -1);
                                    break;
                                }
                                c5062in = null;
                                break;
                            }
                            String strF = f(iE3, str);
                            if (strF.length() + iE3 >= str.length() && !z) {
                                c5062in = new C5062in(enumC7365rO2, -1);
                                break;
                            }
                            if (!g.contains(strF) && !str.startsWith("**", iE3)) {
                                c5062in = null;
                                break;
                            }
                            c5062in2 = new C5062in(enumC7365rO2, i2);
                        } else {
                            int i3 = iE2 + 11;
                            if (i3 < str.length() && str.charAt(i3) == 's') {
                                i3 = iE2 + 12;
                            }
                            if (i3 >= str.length()) {
                                if (!z) {
                                    i3 = -1;
                                }
                                c5062in2 = new C5062in(enumC7365rO4, i3);
                            } else {
                                char cCharAt = str.charAt(i3);
                                if (cCharAt == ':') {
                                    c5062in2 = new C5062in(enumC7365rO4, i3 + 1);
                                } else {
                                    if (!Qg3.j(cCharAt) && !Character.isUpperCase(cCharAt)) {
                                        c5062in = null;
                                        break;
                                    }
                                    c5062in2 = new C5062in(enumC7365rO4, i3);
                                }
                            }
                        }
                    } else {
                        String str3 = (String) it.next();
                        if (str.regionMatches(true, iE2, str3, 0, str3.length())) {
                            int length4 = str3.length() + iE2;
                            if (AbstractC5868ln2.N(str3) == '>' || length4 >= str.length() || !Character.isLetter(str.charAt(length4))) {
                                EnumC7365rO1 enumC7365rO5 = EnumC7365rO1.TAG;
                                if (length4 < str.length() && str.charAt(length4) == '>') {
                                    length4++;
                                }
                                c5062in2 = new C5062in(enumC7365rO5, length4);
                            }
                        }
                    }
                    c5062in = c5062in2;
                    break;
                }
            }
            c5062in = new C5062in(EnumC7365rO1.JSON, iE2 + 1);
        } else {
            c5062in = new C5062in(enumC7365rO2, iE2 + 9);
        }
        if (c5062in == null) {
            return c7633sO4;
        }
        int i4 = c5062in.a;
        if (i4 < 0) {
            return z ? c7633sO4 : c7633sO3;
        }
        EnumC7365rO1 enumC7365rO6 = (EnumC7365rO1) c5062in.b;
        int iOrdinal = enumC7365rO6.ordinal();
        if (iOrdinal == 3) {
            Iterator it2 = b.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    length = -1;
                    break;
                }
                String str4 = (String) it2.next();
                int I = AbstractC5868ln2.I(i4, str, str4, true);
                if (I >= 0) {
                    length = str4.length() + I;
                    break;
                }
            }
            if (length < 0) {
                return c(str, i4, enumC7365rO6, z);
            }
            int iE4 = e(length, str);
            if (iE4 < str.length()) {
                c7633sO2 = new C7633sO1(enumC7365rO6, iE4, true);
                return c7633sO2;
            }
            c7633sO1 = new C7633sO1(enumC7365rO6, -1, z);
            return c7633sO1;
        }
        if (iOrdinal == 5) {
            int iK = AbstractC5868ln2.K(str, '}', i4, false, 4);
            if (iK >= 0 && (iE = e(iK + 1, str)) < str.length()) {
                c7633sO2 = new C7633sO1(enumC7365rO6, iE, true);
                return c7633sO2;
            }
            c7633sO1 = new C7633sO1(enumC7365rO6, -1, z);
            return c7633sO1;
        }
        if (iOrdinal != 6) {
            return c(str, i4, enumC7365rO6, z);
        }
        do {
            int iE5 = e(i4, str);
            int length5 = str.length();
            enumC7365rO1 = EnumC7365rO1.SILENCE;
            if (iE5 >= length5) {
                return new C7633sO1(enumC7365rO1, -1, z);
            }
            int length6 = str.length() - iE5;
            if (!z) {
                ArrayList<String> arrayList2 = e;
                if (!(arrayList2 instanceof Collection) || !arrayList2.isEmpty()) {
                    for (String str5 : arrayList2) {
                        if (length6 < str5.length() && str5.regionMatches(true, 0, str, iE5, length6)) {
                            return new C7633sO1(enumC7365rO1, -1, false);
                        }
                    }
                }
            }
            C5062in c5062inD = d(str, iE5, z);
            if (c5062inD == null) {
                return new C7633sO1(enumC7365rO1, iE5, true);
            }
            i4 = c5062inD.a;
        } while (i4 >= 0);
        return new C7633sO1(enumC7365rO1, -1, false);
    }

    public static C7633sO1 c(String str, int i2, EnumC7365rO1 enumC7365rO1, boolean z) {
        int i3;
        boolean z2 = true;
        while (true) {
            int iE = e(i2, str);
            if (iE >= str.length()) {
                return new C7633sO1(enumC7365rO1, -1, z);
            }
            int length = iE;
            while (true) {
                if (length >= str.length()) {
                    length = str.length();
                    break;
                }
                char cCharAt = str.charAt(length);
                if (cCharAt == '\n' || cCharAt == '\r' || (cCharAt == ' ' && (i3 = length + 1) < str.length() && str.charAt(i3) == ' ')) {
                    break;
                }
                int i4 = length + 1;
                if (i4 < str.length() && length > iE) {
                    char cCharAt2 = str.charAt(i4);
                    boolean z3 = Character.isLetter(cCharAt2) && (Character.isUpperCase(cCharAt2) || cCharAt2 > 767);
                    boolean z4 = cCharAt == '.' || cCharAt == '!' || cCharAt == '?' || cCharAt == 2404;
                    if ((!z3 || !z4 || !Character.isLetter(str.charAt(length - 1))) && (!z3 || !Character.isLowSurrogate(cCharAt))) {
                        if (z4 && Character.isLetter(cCharAt2) && Character.isLetter(str.charAt(length - 1))) {
                            if (m.contains(f(i4, str).toLowerCase(Locale.ROOT))) {
                            }
                        }
                    }
                    length = i4;
                    break;
                }
                length = i4;
            }
            boolean z5 = length < str.length() || z;
            String strSubstring = str.substring(iE, length);
            if (!z5) {
                return (g(strSubstring).size() < 8 || a(strSubstring, enumC7365rO1, z2)) ? new C7633sO1(enumC7365rO1, -1, false) : new C7633sO1(enumC7365rO1, iE, true);
            }
            if (!a(strSubstring, enumC7365rO1, z2)) {
                return new C7633sO1(enumC7365rO1, iE, true);
            }
            if (length >= str.length()) {
                return new C7633sO1(enumC7365rO1, -1, z);
            }
            i2 = length;
            z2 = false;
        }
    }

    public static C5062in d(String str, int i2, boolean z) {
        boolean zRegionMatches = str.regionMatches(true, i2, "<!--", 0, 4);
        EnumC7365rO1 enumC7365rO1 = EnumC7365rO1.SILENCE;
        int length = -1;
        if (zRegionMatches) {
            int iL = AbstractC5868ln2.L(str, "-->", i2 + 4, false, 4);
            if (iL >= 0) {
                length = iL + 3;
            } else if (z) {
                length = str.length();
            }
            return new C5062in(enumC7365rO1, length);
        }
        for (String str2 : c) {
            if (str.regionMatches(true, i2, str2, 0, str2.length())) {
                char cCharAt = str2.charAt(0);
                int iK = AbstractC5868ln2.K(str, cCharAt == '<' ? '>' : cCharAt == '(' ? ')' : ']', i2 + 1, false, 4);
                if (iK >= 0) {
                    length = iK + 1;
                } else if (z) {
                    length = str.length();
                }
                return new C5062in(enumC7365rO1, length);
            }
        }
        for (String str3 : d) {
            if (str.regionMatches(true, i2, str3, 0, str3.length())) {
                return new C5062in(enumC7365rO1, str3.length() + i2);
            }
        }
        return null;
    }

    public static int e(int i2, String str) {
        while (i2 < str.length() && (str.charAt(i2) == ' ' || str.charAt(i2) == '\n' || str.charAt(i2) == '\r' || str.charAt(i2) == '\t')) {
            i2++;
        }
        return i2;
    }

    public static String f(int i2, String str) {
        int i3 = i2;
        while (i3 < str.length() && (Character.isLetterOrDigit(str.charAt(i3)) || str.charAt(i3) == '\'')) {
            i3++;
        }
        return str.substring(i2, i3);
    }

    public static ArrayList g(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.isLetterOrDigit(cCharAt) || cCharAt == '\'' || cCharAt == '_') {
                sb.append(cCharAt);
            } else if (sb.length() > 0) {
                AbstractC3708dj.q(sb, arrayList, 0);
            }
        }
        if (sb.length() > 0) {
            arrayList.add(sb.toString());
        }
        return arrayList;
    }
}
