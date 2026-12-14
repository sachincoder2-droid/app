package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: dc0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3674dc0 {
    public static final List a = AbstractC6820pM.i("CONFIRM_REQUIRED", "DRAFT_READY", "kuch mat bolo", "[Voice Guardian");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x017f  */
    /* JADX WARN: Code duplicated, block: B:101:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:0x018b  */
    /* JADX WARN: Code duplicated, block: B:105:0x018e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0198  */
    /* JADX WARN: Code duplicated, block: B:109:0x019b  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:60:0x0106  */
    /* JADX WARN: Code duplicated, block: B:61:0x0108  */
    /* JADX WARN: Code duplicated, block: B:64:0x0110  */
    /* JADX WARN: Code duplicated, block: B:66:0x0113  */
    /* JADX WARN: Code duplicated, block: B:69:0x011c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    /* JADX WARN: Code duplicated, block: B:73:0x012a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0134  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:80:0x0140  */
    /* JADX WARN: Code duplicated, block: B:81:0x0144  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0151  */
    /* JADX WARN: Code duplicated, block: B:88:0x015a  */
    /* JADX WARN: Code duplicated, block: B:89:0x015d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0166  */
    /* JADX WARN: Code duplicated, block: B:93:0x0169  */
    /* JADX WARN: Code duplicated, block: B:96:0x0173  */
    /* JADX WARN: Code duplicated, block: B:97:0x0176  */
    public static void a(JSONObject jSONObject, boolean z) throws JSONException {
        String str;
        C6510oB1 c6510oB1;
        String str2;
        boolean zOptBoolean = jSONObject.optBoolean("_own_words", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("_quiet", false);
        jSONObject.remove("_own_words");
        jSONObject.remove("_quiet");
        jSONObject.remove("_words_gate");
        boolean zOptBoolean3 = jSONObject.optBoolean("success", false);
        String strOptString = jSONObject.optString("_reason");
        String strConcat = null;
        if (AbstractC8011tn2.o(strOptString)) {
            strOptString = null;
        }
        String strOptString2 = jSONObject.optString("message");
        if (!zOptBoolean3 && !zOptBoolean && !zOptBoolean2) {
            List list = a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (AbstractC5868ln2.x(strOptString2, (String) it.next(), true)) {
                        }
                    } else if (z || !AbstractC2894ag3.b(strOptString, "needs_permission")) {
                        if (strOptString != null || !(!AbstractC8011tn2.o(strOptString))) {
                            strOptString = null;
                        }
                        if (strOptString != null) {
                            switch (strOptString) {
                                case "unlicensed":
                                    str = null;
                                    break;
                                case "unreachable":
                                    str = "Ye kaam NAHI hua: internet ya server tak baat nahi ho paayi. User ko ek chhoti line me yahi batao aur thodi der baad dobara bolne ko kaho; 'ho gaya' mat bolna.";
                                    break;
                                case "needs_input":
                                    str = "Ye kaam abhi NAHI hua: aage badhne ke liye user ka jawab chahiye. Upar message wala sawaal user se ek chhoti line me poochho aur jawab ka intezaar karo; 'ho gaya' mat bolna.";
                                    break;
                                case "blocked_by_os":
                                    str = "Ye kaam NAHI hua: phone ne khud mana kar diya. User ko ek chhoti line me batao, aur upar message me jo ek kaam unhe karna hai wahi bolo; 'ho gaya' mat bolna.";
                                    break;
                                case "unverified":
                                    str = "Ye kaam hua ya nahi, pakka nahi pata. 'Ho gaya' mat bolna aur wahi kaam dobara mat karna; upar message jo kehta hai (screen dekhna, ya user se poochhna) wahi karo.";
                                    break;
                                case "nothing_to_do":
                                    str = "Is call se kuch nahi badla (wajah upar message me). Ye user ke kaam ka aakhri kadam tha to unhe ek chhoti line me yahi batao; warna agla sahi kadam lo. 'Ho gaya' mat bolna.";
                                    break;
                                case "error":
                                    str = "Ye kaam NAHI hua (app ki taraf se gadbad). User ko ek chhoti line me sach batao; upar message koi theek karne ka tareeka bataye to wo karo, par bilkul wahi call dobara mat bhejo. 'Ho gaya' mat bolna.";
                                    break;
                                case "blocked_by_policy":
                                    str = "Ye kaam NAHI hua: ek setting ya safety rule ne roka. User ko ek chhoti line me batao kya roka aur wo kya kar sakte hain (upar message me hai); ise kisi doosre raste se mat karo, aur 'ho gaya' mat bolna.";
                                    break;
                                case "needs_permission":
                                    str = "Ye kaam NAHI hua: ek permission ya setting band hai. User ko ek chhoti line me bolo kaunsi permission chahiye aur kahan se on hogi (upar message me hai), aur on karke dobara bolne ko kaho. 'Ho gaya' mat bolna.";
                                    break;
                                case "not_found":
                                    str = "Ye kaam NAHI hua: jo dhoondha wo nahi mila. Upar message koi doosra tareeka bataye (sahi label, screen dobara padhna) to wo abhi karo; warna user ko ek chhoti line me batao kya nahi mila aur sahi naam dobara poochho. 'Ho gaya' mat bolna.";
                                    break;
                                case "ambiguous":
                                    str = "Ye kaam abhi NAHI hua: ek se zyada match mile. Khud mat chuno; user se ek chhoti line me poochho kaunsa chahiye (options upar message me hain); 'ho gaya' mat bolna.";
                                    break;
                                default:
                                    str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                    break;
                            }
                        } else {
                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                        }
                        if (str != null) {
                            strConcat = str.concat(" Upar message me koi alag hidayat ho to wahi maano.");
                        }
                    } else {
                        if (AbstractC5868ln2.x(strOptString2, "Accessibility ON hi hai, par", false)) {
                            c6510oB1 = new C6510oB1(1, "Maya wala switch ek baar OFF karke wapas ON kar dein");
                        } else if (AbstractC5868ln2.x(strOptString2, "Accessibility service OFF hai", false)) {
                            c6510oB1 = new C6510oB1(1, "Maya wala switch ON kar dein");
                        } else if (AbstractC5868ln2.x(strOptString2, "Notification access OFF hai", false)) {
                            c6510oB1 = new C6510oB1(2, "Maya ke aage wala switch ON kar dein");
                        } else if (AbstractC5868ln2.x(strOptString2, "Gallery/files ki permission OFF hai", false)) {
                            c6510oB1 = new C6510oB1(3, "'Gallery aur files' ke aage 'Allow karo' dabayein");
                        } else if (AbstractC5868ln2.x(strOptString2, "Contacts ki permission band hai", false)) {
                            c6510oB1 = new C6510oB1(3, "'Contacts' ke aage 'Allow karo' dabayein");
                        } else if (AbstractC5868ln2.x(strOptString2, "'Phone calls' ki permission band hai", false)) {
                            c6510oB1 = new C6510oB1(3, "'Phone calls' ke aage 'Allow karo' dabayein");
                        } else {
                            c6510oB1 = AbstractC5868ln2.x(strOptString2, "Camera ki permission band hai", false) ? new C6510oB1(3, "'Camera' ke aage 'Allow karo' dabayein") : null;
                        }
                        if (c6510oB1 != null) {
                            int i = c6510oB1.a;
                            if (i == 1) {
                                str2 = "open_setting, query='system.accessibility'";
                            } else if (i == 2) {
                                str2 = "open_setting, query='system.notification_access'";
                            } else {
                                if (i != 3) {
                                    throw null;
                                }
                                str2 = "maya_settings, action='open', key='permissions'";
                            }
                            strConcat = NK.h(AbstractC2868ab2.b("Ye kaam NAHI hua: ek permission band hai. Raasta user ko mat padhna: wo page abhi KHUD kholo - run_tool se ", str2, ". Khulne ke baad user ko ek chhoti line me bolo ki wahan "), c6510oB1.b, " (Android me wo tap unhi ka hai), aur on karke bolein to ye kaam dobara karna. Page na khule to wahi line bolo. 'Ho gaya' mat bolna.");
                        } else {
                            if (strOptString != null) {
                                strOptString = null;
                            } else {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                switch (strOptString) {
                                    case -1894225444:
                                        if (strOptString.equals("unlicensed")) {
                                            str = null;
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case -1065891116:
                                        if (strOptString.equals("unreachable")) {
                                            str = "Ye kaam NAHI hua: internet ya server tak baat nahi ho paayi. User ko ek chhoti line me yahi batao aur thodi der baad dobara bolne ko kaho; 'ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case -642245720:
                                        if (strOptString.equals("needs_input")) {
                                            str = "Ye kaam abhi NAHI hua: aage badhne ke liye user ka jawab chahiye. Upar message wala sawaal user se ek chhoti line me poochho aur jawab ka intezaar karo; 'ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case -624650567:
                                        if (strOptString.equals("blocked_by_os")) {
                                            str = "Ye kaam NAHI hua: phone ne khud mana kar diya. User ko ek chhoti line me batao, aur upar message me jo ek kaam unhe karna hai wahi bolo; 'ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case -468155295:
                                        if (strOptString.equals("unverified")) {
                                            str = "Ye kaam hua ya nahi, pakka nahi pata. 'Ho gaya' mat bolna aur wahi kaam dobara mat karna; upar message jo kehta hai (screen dekhna, ya user se poochhna) wahi karo.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case -336459299:
                                        if (strOptString.equals("nothing_to_do")) {
                                            str = "Is call se kuch nahi badla (wajah upar message me). Ye user ke kaam ka aakhri kadam tha to unhe ek chhoti line me yahi batao; warna agla sahi kadam lo. 'Ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case 96784904:
                                        if (strOptString.equals("error")) {
                                            str = "Ye kaam NAHI hua (app ki taraf se gadbad). User ko ek chhoti line me sach batao; upar message koi theek karne ka tareeka bataye to wo karo, par bilkul wahi call dobara mat bhejo. 'Ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case 644332423:
                                        if (strOptString.equals("blocked_by_policy")) {
                                            str = "Ye kaam NAHI hua: ek setting ya safety rule ne roka. User ko ek chhoti line me batao kya roka aur wo kya kar sakte hain (upar message me hai); ise kisi doosre raste se mat karo, aur 'ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case 1052687537:
                                        if (strOptString.equals("needs_permission")) {
                                            str = "Ye kaam NAHI hua: ek permission ya setting band hai. User ko ek chhoti line me bolo kaunsi permission chahiye aur kahan se on hogi (upar message me hai), aur on karke dobara bolne ko kaho. 'Ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case 1615526678:
                                        if (strOptString.equals("not_found")) {
                                            str = "Ye kaam NAHI hua: jo dhoondha wo nahi mila. Upar message koi doosra tareeka bataye (sahi label, screen dobara padhna) to wo abhi karo; warna user ko ek chhoti line me batao kya nahi mila aur sahi naam dobara poochho. 'Ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    case 1644168716:
                                        if (strOptString.equals("ambiguous")) {
                                            str = "Ye kaam abhi NAHI hua: ek se zyada match mile. Khud mat chuno; user se ek chhoti line me poochho kaunsa chahiye (options upar message me hain); 'ho gaya' mat bolna.";
                                        } else {
                                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        }
                                        break;
                                    default:
                                        str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                                        break;
                                }
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            if (str != null) {
                                strConcat = str.concat(" Upar message me koi alag hidayat ho to wahi maano.");
                            }
                        }
                    }
                }
            } else if (z) {
                if (strOptString != null) {
                    strOptString = null;
                } else {
                    strOptString = null;
                }
                if (strOptString != null) {
                    switch (strOptString) {
                        case -1894225444:
                            if (strOptString.equals("unlicensed")) {
                                str = null;
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -1065891116:
                            if (strOptString.equals("unreachable")) {
                                str = "Ye kaam NAHI hua: internet ya server tak baat nahi ho paayi. User ko ek chhoti line me yahi batao aur thodi der baad dobara bolne ko kaho; 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -642245720:
                            if (strOptString.equals("needs_input")) {
                                str = "Ye kaam abhi NAHI hua: aage badhne ke liye user ka jawab chahiye. Upar message wala sawaal user se ek chhoti line me poochho aur jawab ka intezaar karo; 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -624650567:
                            if (strOptString.equals("blocked_by_os")) {
                                str = "Ye kaam NAHI hua: phone ne khud mana kar diya. User ko ek chhoti line me batao, aur upar message me jo ek kaam unhe karna hai wahi bolo; 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -468155295:
                            if (strOptString.equals("unverified")) {
                                str = "Ye kaam hua ya nahi, pakka nahi pata. 'Ho gaya' mat bolna aur wahi kaam dobara mat karna; upar message jo kehta hai (screen dekhna, ya user se poochhna) wahi karo.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -336459299:
                            if (strOptString.equals("nothing_to_do")) {
                                str = "Is call se kuch nahi badla (wajah upar message me). Ye user ke kaam ka aakhri kadam tha to unhe ek chhoti line me yahi batao; warna agla sahi kadam lo. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 96784904:
                            if (strOptString.equals("error")) {
                                str = "Ye kaam NAHI hua (app ki taraf se gadbad). User ko ek chhoti line me sach batao; upar message koi theek karne ka tareeka bataye to wo karo, par bilkul wahi call dobara mat bhejo. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 644332423:
                            if (strOptString.equals("blocked_by_policy")) {
                                str = "Ye kaam NAHI hua: ek setting ya safety rule ne roka. User ko ek chhoti line me batao kya roka aur wo kya kar sakte hain (upar message me hai); ise kisi doosre raste se mat karo, aur 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 1052687537:
                            if (strOptString.equals("needs_permission")) {
                                str = "Ye kaam NAHI hua: ek permission ya setting band hai. User ko ek chhoti line me bolo kaunsi permission chahiye aur kahan se on hogi (upar message me hai), aur on karke dobara bolne ko kaho. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 1615526678:
                            if (strOptString.equals("not_found")) {
                                str = "Ye kaam NAHI hua: jo dhoondha wo nahi mila. Upar message koi doosra tareeka bataye (sahi label, screen dobara padhna) to wo abhi karo; warna user ko ek chhoti line me batao kya nahi mila aur sahi naam dobara poochho. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 1644168716:
                            if (strOptString.equals("ambiguous")) {
                                str = "Ye kaam abhi NAHI hua: ek se zyada match mile. Khud mat chuno; user se ek chhoti line me poochho kaunsa chahiye (options upar message me hain); 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        default:
                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            break;
                    }
                } else {
                    str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                }
                if (str != null) {
                    strConcat = str.concat(" Upar message me koi alag hidayat ho to wahi maano.");
                }
            } else {
                if (strOptString != null) {
                    strOptString = null;
                } else {
                    strOptString = null;
                }
                if (strOptString != null) {
                    switch (strOptString) {
                        case -1894225444:
                            if (strOptString.equals("unlicensed")) {
                                str = null;
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -1065891116:
                            if (strOptString.equals("unreachable")) {
                                str = "Ye kaam NAHI hua: internet ya server tak baat nahi ho paayi. User ko ek chhoti line me yahi batao aur thodi der baad dobara bolne ko kaho; 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -642245720:
                            if (strOptString.equals("needs_input")) {
                                str = "Ye kaam abhi NAHI hua: aage badhne ke liye user ka jawab chahiye. Upar message wala sawaal user se ek chhoti line me poochho aur jawab ka intezaar karo; 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -624650567:
                            if (strOptString.equals("blocked_by_os")) {
                                str = "Ye kaam NAHI hua: phone ne khud mana kar diya. User ko ek chhoti line me batao, aur upar message me jo ek kaam unhe karna hai wahi bolo; 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -468155295:
                            if (strOptString.equals("unverified")) {
                                str = "Ye kaam hua ya nahi, pakka nahi pata. 'Ho gaya' mat bolna aur wahi kaam dobara mat karna; upar message jo kehta hai (screen dekhna, ya user se poochhna) wahi karo.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case -336459299:
                            if (strOptString.equals("nothing_to_do")) {
                                str = "Is call se kuch nahi badla (wajah upar message me). Ye user ke kaam ka aakhri kadam tha to unhe ek chhoti line me yahi batao; warna agla sahi kadam lo. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 96784904:
                            if (strOptString.equals("error")) {
                                str = "Ye kaam NAHI hua (app ki taraf se gadbad). User ko ek chhoti line me sach batao; upar message koi theek karne ka tareeka bataye to wo karo, par bilkul wahi call dobara mat bhejo. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 644332423:
                            if (strOptString.equals("blocked_by_policy")) {
                                str = "Ye kaam NAHI hua: ek setting ya safety rule ne roka. User ko ek chhoti line me batao kya roka aur wo kya kar sakte hain (upar message me hai); ise kisi doosre raste se mat karo, aur 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 1052687537:
                            if (strOptString.equals("needs_permission")) {
                                str = "Ye kaam NAHI hua: ek permission ya setting band hai. User ko ek chhoti line me bolo kaunsi permission chahiye aur kahan se on hogi (upar message me hai), aur on karke dobara bolne ko kaho. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 1615526678:
                            if (strOptString.equals("not_found")) {
                                str = "Ye kaam NAHI hua: jo dhoondha wo nahi mila. Upar message koi doosra tareeka bataye (sahi label, screen dobara padhna) to wo abhi karo; warna user ko ek chhoti line me batao kya nahi mila aur sahi naam dobara poochho. 'Ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        case 1644168716:
                            if (strOptString.equals("ambiguous")) {
                                str = "Ye kaam abhi NAHI hua: ek se zyada match mile. Khud mat chuno; user se ek chhoti line me poochho kaunsa chahiye (options upar message me hain); 'ho gaya' mat bolna.";
                            } else {
                                str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            }
                            break;
                        default:
                            str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                            break;
                    }
                } else {
                    str = "Ye kaam NAHI hua. User ko ek chhoti line me wajah batao (upar message me hai) aur unhe aage kya karna hai; 'ho gaya' mat bolna.";
                }
                if (str != null) {
                    strConcat = str.concat(" Upar message me koi alag hidayat ho to wahi maano.");
                }
            }
        }
        if (strConcat != null) {
            jSONObject.put("on_failure", strConcat);
        }
    }
}
