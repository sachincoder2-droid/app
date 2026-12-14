package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: yl1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9342yl1 {
    public static final List a = AbstractC6820pM.i(new C5911ly1("chh", Collections.singletonList("छ")), new C5911ly1("ksh", Collections.singletonList("क्ष")), new C5911ly1("tt", AbstractC6820pM.i("ट्ट", "त्त")), new C5911ly1("dd", AbstractC6820pM.i("ड्ड", "द्द")), new C5911ly1("kh", Collections.singletonList("ख")), new C5911ly1("gh", Collections.singletonList("घ")), new C5911ly1("ch", Collections.singletonList("च")), new C5911ly1("jh", Collections.singletonList("झ")), new C5911ly1("th", AbstractC6820pM.i("थ", "ठ")), new C5911ly1("dh", AbstractC6820pM.i("ध", "ढ")), new C5911ly1("ph", Collections.singletonList("फ")), new C5911ly1("bh", Collections.singletonList("भ")), new C5911ly1("sh", AbstractC6820pM.i("श", "ष")), new C5911ly1("ck", Collections.singletonList("क")), new C5911ly1("k", Collections.singletonList("क")), new C5911ly1("g", Collections.singletonList("ग")), new C5911ly1("j", Collections.singletonList("ज")), new C5911ly1("t", AbstractC6820pM.i("त", "ट")), new C5911ly1("d", AbstractC6820pM.i("द", "ड")), new C5911ly1("n", AbstractC6820pM.i("न", "ण")), new C5911ly1("p", Collections.singletonList("प")), new C5911ly1("f", Collections.singletonList("फ")), new C5911ly1("b", Collections.singletonList("ब")), new C5911ly1("m", Collections.singletonList("म")), new C5911ly1("y", Collections.singletonList("य")), new C5911ly1("r", Collections.singletonList("र")), new C5911ly1("l", Collections.singletonList("ल")), new C5911ly1("v", Collections.singletonList("व")), new C5911ly1("w", Collections.singletonList("व")), new C5911ly1("s", Collections.singletonList("स")), new C5911ly1("h", Collections.singletonList("ह")), new C5911ly1("z", Collections.singletonList("ज")), new C5911ly1("q", Collections.singletonList("क")), new C5911ly1("x", Collections.singletonList("क्स")));
    public static final Set b = B52.i("k", "kh", "g", "gh", "ch", "chh", "j", "jh", "t", "th", "d", "dh", "s", "sh", "tt", "dd", "ksh", "ck", "q", "x", "z");
    public static final Set c = B52.i("p", "ph", "b", "bh", "f");
    public static final Set d = B52.i("pt", "kt", "kl", "dm", "tm", "bd", "gn", "nh", "lh", "hm", "shm", "shn", "shv", "shw", "sht", "tn", "sn", "sm", "st", "sk", "sp", "sth", "gd", "bj");
    public static final List e = AbstractC6820pM.i(new C7866tF2("aa", "ा", "आ"), new C7866tF2("ee", "ी", "ई"), new C7866tF2("ii", "ी", "ई"), new C7866tF2("oo", "ू", "ऊ"), new C7866tF2("uu", "ू", "ऊ"), new C7866tF2("au", "ौ", "औ"), new C7866tF2("ou", "ौ", "औ"), new C7866tF2("ei", "े", "ए"));
    public static final Map f = PU0.g(new C5911ly1("singh", "सिंह"), new C5911ly1("krishna", "कृष्ण"), new C5911ly1("mohammad", "मोहम्मद"), new C5911ly1("mohammed", "मोहम्मद"), new C5911ly1("muhammad", "मोहम्मद"), new C5911ly1("srivastava", "श्रीवास्तव"), new C5911ly1("shrivastava", "श्रीवास्तव"), new C5911ly1("agarwal", "अग्रवाल"), new C5911ly1("aggarwal", "अग्रवाल"), new C5911ly1("agrawal", "अग्रवाल"), new C5911ly1("iyer", "अय्यर"), new C5911ly1("rao", "राव"), new C5911ly1("nair", "नायर"), new C5911ly1("narayan", "नारायण"), new C5911ly1("lakshmi", "लक्ष्मी"), new C5911ly1("laxmi", "लक्ष्मी"), new C5911ly1("vishnu", "विष्णु"), new C5911ly1("verma", "वर्मा"));

    public static final String a(ArrayList arrayList, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) ((C9074xl1) arrayList.get(i)).a.get(iArr[i]));
        }
        return sb.toString();
    }

    public static void b(ArrayList arrayList, int i, String str, String str2, boolean z) {
        boolean z2 = true;
        if (i != 1) {
            return;
        }
        if (!z && !AbstractC2894ag3.b(str2, str) && !AbstractC2894ag3.b(str2, "r") && !AbstractC2894ag3.b(str2, "y") && !AbstractC2894ag3.b(str2, "v") && !AbstractC2894ag3.b(str2, "w") && !str.equals("r")) {
            if (!d.contains(AbstractC3708dj.j(str, str2))) {
                z2 = false;
            }
        }
        arrayList.add(new C9074xl1(3, z2 ? AbstractC6820pM.i("्", "") : AbstractC6820pM.i("", "्")));
    }

    public static final void c(String str, ArrayList arrayList) {
        arrayList.add(new C9074xl1(0, Collections.singletonList(str)));
    }
}
