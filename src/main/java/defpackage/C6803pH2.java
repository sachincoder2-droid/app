package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: pH2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6803pH2 {
    public static final C6803pH2 a = new C6803pH2();
    public static final Set b = B52.i("open_app_by_name", "youtube_search_and_play", "browser_search", "read_screen_elements", "read_screen_text", "take_screenshot", "go_home", "open_recents", "web_open", "web_read", "whatsapp_read_chat");

    public static String a(int i) {
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            return "Phone khulte hi app ye kaam khud chala degi aur tumhe nateeja bata degi. Abhi user ko sirf upar wali line bolo. Ye call ya unlock_phone dobara mat karo, aur 'ho gaya' mat bolna.";
        }
        if (iC == 1) {
            return "Phone khulte hi app tumhe bata degi; tab user se ek line me poochhna ki ab kar doon, aur uske haan ke baad hi ye call dobara karna. Abhi sirf upar wali line bolo; 'ho gaya' mat bolna.";
        }
        if (iC == 2) {
            return "Phone khulte hi app tumhe bata degi. Abhi sirf upar wali line bolo; unlock_phone dobara mat karo.";
        }
        throw new C6288nN();
    }

    public static String b(int i, int i2) {
        if (i2 == 1) {
            return a(i);
        }
        return i2 == 2 ? a(i).concat(" Wajah sirf yahi hai ki gesture screen tak nahi pahuncha: 'security ki wajah se' ya koi aur wajah mat batana, aur pattern galat hai ye bhi mat kehna.") : a(i).concat(" Saved pattern/PIN screen pe daala gaya tha aur phone nahi khula: 'security ki wajah se' ya koi aur wajah mat batana.");
    }

    public static String c(int i, int i2, boolean z) {
        String str;
        String str2 = "Lock mujhse nahi khula - phone khud unlock karo (fingerprint, face ya PIN), main ruki hoon. Khulte hi aage ka kaam kar dungi.";
        if (z || i2 == 1) {
            if (z) {
                return "Main ruki hoon - bas phone khud unlock kar do, khulte hi kar dungi.";
            }
            if (i == 1) {
                return "Phone khud unlock karo, fir main kar deti hoon - khulte hi ye kaam main khud kar dungi, dobara bolne ki zaroorat nahi.";
            }
            return i == 2 ? "Phone khud unlock karo, fir main kar deti hoon. Ye kaam main bina poochhe nahi karti, isliye phone khulte hi ek baar poochh lungi." : "Lock mujhse nahi khula - phone khud unlock karo (fingerprint, face ya PIN), main ruki hoon. Khulte hi aage ka kaam kar dungi.";
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC == 0) {
            str = "Khulte hi ye kaam main khud kar dungi, dobara bolne ki zaroorat nahi.";
        } else if (iC == 1) {
            str = "Ye kaam main bina poochhe nahi karti, isliye phone khulte hi ek baar poochh lungi.";
        } else {
            if (iC != 2) {
                throw new C6288nN();
            }
            str = "Khulte hi aage ka kaam kar dungi.";
        }
        int iC2 = AbstractC0094Ax.C(i2);
        if (iC2 != 0) {
            if (iC2 == 1) {
                return "Unlock nahi ho paya - saved pattern/PIN ka gesture screen tak nahi pahuncha. Ek baar phone khud khol do (fingerprint, face ya PIN), main ruki hoon. ".concat(str);
            }
            if (iC2 == 2) {
                return "Saved pattern/PIN daala par phone nahi khula - shayad wo badal gaya hai. Ek baar phone khud khol do, main ruki hoon; saved pattern/PIN Settings me check kar lena. ".concat(str);
            }
            throw new C6288nN();
        }
        if (z) {
            str2 = "Main ruki hoon - bas phone khud unlock kar do, khulte hi kar dungi.";
        } else if (i == 1) {
            str2 = "Phone khud unlock karo, fir main kar deti hoon - khulte hi ye kaam main khud kar dungi, dobara bolne ki zaroorat nahi.";
        } else if (i == 2) {
            str2 = "Phone khud unlock karo, fir main kar deti hoon. Ye kaam main bina poochhe nahi karti, isliye phone khulte hi ek baar poochh lungi.";
        }
        return str2;
    }
}
