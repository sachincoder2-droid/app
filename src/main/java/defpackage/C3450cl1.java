package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: cl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3450cl1 {
    public static final C3450cl1 a = new C3450cl1();
    public static final Set b = B52.i("naam", "nam", "name", "nem", "neim", "naama", "naame");
    public static final Set c = B52.i("tumhara", "tumhaara", "tumhari", "tumharee", "tumhare", "tera", "teri", "teree", "tere", "aapka", "aapaka", "aapki", "aapakee", "aapke", "aapake", "tumara", "tumaara", "your", "uska", "iska", "unka", "unki", "uski", "iski", "inka", "inki", "jiska", "kiska", "his", "her", "their", "its", "maya");
    public static final Set d = B52.i("ka", "ki", "ke", "kaa", "kee");
    public static final Set e = B52.i("mera", "meri", "mere", "my", "hamara", "hamari");
    public static final Set f = B52.i("kya", "bata", "batao", "bataiye", "batana", "bol", "bolo", "pata", "puch", "puchna", "jaan", "jaanna", "kaun", "kon", "what", "tell");
    public static final Set g = B52.i("kya", "kaise", "kis", "what", "how");
    public static final Set h = B52.i("hoon", "hu", "hun", "hon", "hoo");
    public static final Set i = B52.i("raha", "rahi", "rha", "rhi", "rahaa", "rahee");
    public static final Set j = B52.i("main", "mai", "tum", "aap", "tumse", "aapse", "ab", "abhi", "yahan", "yaha", "wahan", "ghar", "bahut", "bhi", "nahi", "nahin", "theek", "thik", "busy", "free", "fine", "good", "ok", "okay", "ready", "sorry", "sure", "here", "back", "tired", "happy", "bilkul", "sach", "kya", "kaun", "kon", "ye", "yeh", "wo", "woh", "jo", "so", "sleepy", "the", "a", "not", "just", "bol", "raha", "rahi", "rha", "rhi", "kar", "kuch", "hai");
    public static final Set k = B52.i("ko", "se", "ne", "ka", "ki", "ke", "pe", "par", "tak", "wala", "wali", "wale", "vala", "vali", "vale");
    public static final Set l;
    public static final Set m;
    public static final Set n;

    static {
        Set set = AbstractC8535vk2.a;
        Set set2 = AbstractC8535vk2.a;
        l = set2;
        m = B52.i("call", "message", "msg", "text", "tell", "ask", "phone", "whatsapp", "dial", "ping", "mail", "email", "with", "about", "for", "from", "of");
        n = set2;
    }

    public static boolean a(long j2, long j3, long j4, long j5, boolean z) {
        if (j2 - j3 >= j5) {
            return false;
        }
        return !z || j4 <= 0 || j4 < j3 || j2 - j4 < 700;
    }

    public static ArrayList b(String str) {
        List listD0 = AbstractC5868ln2.d0(AbstractC6392nk2.m(AbstractC6392nk2.i(str)), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
