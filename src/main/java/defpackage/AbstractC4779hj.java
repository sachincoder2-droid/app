package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: renamed from: hj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4779hj {
    public static final Set a = B52.i("ka", "kaa", "ki", "kee", "ke", "ko", "se", "ne", "me", "men", "mein", "pe", "par", "tak", "wala", "wali", "wale", "vala", "vali", "valee", "walee", "vale", "valaa", "jaisa", "jaisi", "jaisee", "jaise", "s", "ai", "app", "aip", "eaaee", "plan", "pro", "promax", "licence", "license", "laisens");
    public static final LQ1 b = new LQ1(" na+m (na |nahi |se |hi )?(le|lene|leke|lekar|lo|lu|loo|lun|loon|liya|liye|lie|lenge|lein|lunga|loonga|pukar\\w*|bula\\w*) ");
    public static final LQ1 c = new LQ1(" (bol\\w*|jawab\\w*|javab\\w*|reply\\w*|ripl\\w*|respond\\w*|answer\\w*|baat\\w*|bat|react\\w*|speak\\w*|talk\\w*) ");
    public static final LQ1 d = new LQ1(" (sirf\\w*|keval|kewal|only|jab|bina|tabhi|pe|par|when|until|unless) ");
    public static final LQ1 e = new LQ1(" chup (raho|rah|reh|raha|ho ja\\w*|baith\\w*|kar\\w*) ");
    public static final LQ1 f = new LQ1(" (normal (ho|mode|kar|ban|sun)\\w*|sab suno|sab ?a?(ki|kee|ka|kaa) (suno|javab|jawab)|bina na+m ke bhi|har ba+t ka (javab|jawab)|listen to everyone)");

    public static boolean a(String str, List list) {
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC5868ln2.s0((String) it.next()).toString().toLowerCase(Locale.ROOT));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (c(cCharAt)) {
                if (sb.length() > 0) {
                    arrayList3.add(sb.toString());
                }
                sb.setLength(0);
            } else {
                sb.append(cCharAt);
            }
        }
        if (sb.length() > 0) {
            arrayList3.add(sb.toString());
        }
        int size = arrayList3.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (arrayList2.contains(((String) arrayList3.get(i2)).toLowerCase(Locale.ROOT))) {
                String str2 = (String) AbstractC6552oM.L(i2 + 1, arrayList3);
                String strM = str2 != null ? AbstractC6392nk2.m(AbstractC6392nk2.i(str2)) : null;
                if (strM == null || !a.contains(strM)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String b(EnumC4243fj enumC4243fj, String str) {
        String str2;
        int iOrdinal = enumC4243fj.ordinal();
        if (iOrdinal == 0) {
            str2 = "[System: user ne tumhara naam lekar ye line kahi hai - ye tumse hi kaha gaya hai. Iska jawab do; ";
        } else if (iOrdinal == 1) {
            str2 = "[System: baatcheet abhi shuru hui hai ya dobara judi hai - iski pehli lines user tumse hi keh raha hai, kisi aur se nahi. Iska jawab do; ";
        } else if (iOrdinal == 2) {
            str2 = "[System: tumne user ki pichhli line ka jawab nahi diya tha, aur do lines lagaataar chhodi to use lagega tum sun nahi rahi. Ye line tumhare liye hai - iska jawab do; ";
        } else {
            if (iOrdinal != 3) {
                throw new C6288nN();
            }
            str2 = "[System: ye line user ne tumse hi kahi hai, kisi aur se nahi. Iska jawab do; ";
        }
        return AbstractC6079mb1.e(str2, str, " mat likhna.]");
    }

    public static boolean c(char c2) {
        byte type;
        return Qg3.j(c2) || (type = (byte) Character.getType(c2)) == 23 || type == 20 || type == 21 || type == 22 || type == 29 || type == 30 || type == 24 || type == 25 || type == 26 || type == 27 || type == 28 || type == 15;
    }

    public static String d(String str, boolean z, boolean z2) {
        if (z) {
            return AbstractC6079mb1.f("[System: user ne kaha hai ki ab sirf naam lene pe bolo. Agle 30 minute tum tak sirf wahi lines aayengi jinme user tumhe naam se bulaye; baaki kamre ki baatein nahi. Chhote me haan bolo, aur bata do ki 'normal ho jao' kehne pe ya 30 minute baad sab sunna phir shuru ho jayega.", z2 ? "" : " Ek line me ye bhi batao: Settings > Advanced > Voice Guardian me apni awaaz register kar lo, phir main tumhari awaaz pehchan ke dusron ki baatein khud chhod dungi.", " ", str, " mat likhna.]");
        }
        return AbstractC6079mb1.e("[System: user ne kaha hai ki ab sab suno - naam ke bina kahi gayi baatein bhi ab tum tak aayengi. Ek chhoti line me haan bolo; ", str, " mat likhna.]");
    }

    public static List e(String str) {
        String string = AbstractC5868ln2.s0(str).toString();
        if (string.length() == 0) {
            string = "Maya";
        }
        return !string.equalsIgnoreCase("Maya") ? Collections.singletonList(string) : AbstractC6820pM.i("Maya", "maaya", new String(new int[]{2350, 2366, 2351, 2366}, 0, 4));
    }
}
