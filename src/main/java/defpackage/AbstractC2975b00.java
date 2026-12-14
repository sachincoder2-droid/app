package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: b00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2975b00 {
    public static final HashSet a = a(B52.i("mat", "nahi", "nahin", "nhi", "na", "dont", "don", "never"));
    public static final HashSet b = a(B52.i("karo", "kardo", "karde", "kariye", "kijiye", "kijie", "karein", "karen", "kro", "krdo", "kardena", "kholo", "kholiye", "bhejo", "bhejiye", "chalao", "chalaiye", "lagao", "lagaiye", "bajao", "bajaiye", "dikhao", "dikhaiye", "dhundo", "dhundho", "khojo", "likho", "likhiye", "padho", "sunao", "hatao", "badhao", "ghatao", "milao", "dalo", "rakho", "uthao", "kato", "bandh", "lagado", "bhejdo", "kholdo", "chalado", "bajado", "pathao", "pathan", "dekhao", "karun", "korun", "koro", "khulo", "chalan", "bajan", "lagan", "rakhun"));
    public static final HashSet c = a(B52.i("do", "de", "dena", "dijiye", "dijie", "dijye", "dao", "din", "dio", "diyo"));
    public static final HashSet d = a(B52.i("kar", "karo", "kariye", "kijiye", "karna", "karein", "kare", "kr", "kro", "karun", "koro", "korun"));
    public static final HashSet e = a(B52.i("khol", "bhej", "laga", "chala", "baja", "dikha", "dhund", "dhundh", "likh", "padh", "suna", "hata", "badha", "ghata", "mila", "dal", "rakh", "bata", "uthao", "kat", "band", "bandh", "khule", "pathiye", "chaliye", "bajiye", "lagiye", "dekhiye", "likhe", "kare", "kore", "rekhe", "tule"));
    public static final HashSet f = a(B52.i("on", "off", "band", "bandh", "chalu", "open", "opan", "call", "kol", "search", "check", "set", "play", "send", "install", "download", "delete", "start", "stop", "save", "share", "post", "type", "scroll", "tap", "click", "lock", "unlock", "record", "book", "order", "update", "upload", "copy", "close", "reply", "message", "msg", "alarm", "reminder", "mute", "unmute", "an", "af", "ple", "sebh", "dilit", "lak", "anlak", "taip"));
    public static final HashSet g = a(B52.i("open", "call", "send", "play", "search", "set", "show", "find", "start", "stop", "close", "remind", "take", "message", "text", "increase", "decrease", "book", "order", "install", "download", "delete", "share", "post", "type", "scroll", "launch", "record", "unlock", "lock", "mute", "unmute", "put", "dial", "reply", "add", "remove", "change", "make", "write", "upload", "click", "tap", "enable", "disable"));
    public static final HashSet h = a(B52.i("turn", "switch"));
    public static final HashSet i = a(B52.i("please", "pls", "plz", "you", "maya", "hey", "ok", "okay", "now", "just", "and", "then", "also"));

    public static HashSet a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r((String) it.next(), "aa", "a", false), "ee", "i", false), "oo", "u", false));
        }
        return hashSet;
    }

    public static boolean b(String str) {
        if (str != null && !AbstractC8011tn2.o(str)) {
            ArrayList arrayListB = AbstractC8871x10.b(str);
            if (arrayListB.isEmpty()) {
                return false;
            }
            int size = arrayListB.size();
            int i2 = 0;
            while (i2 < size) {
                String str2 = (String) arrayListB.get(i2);
                String str3 = (String) AbstractC6552oM.L(i2 - 1, arrayListB);
                int i3 = i2 + 1;
                String str4 = (String) AbstractC6552oM.L(i3, arrayListB);
                HashSet hashSet = a;
                if (!AbstractC6552oM.B(hashSet, str3) && (!AbstractC6552oM.B(hashSet, str4) || AbstractC2894ag3.b(str4, "na"))) {
                    if (b.contains(str2)) {
                        return true;
                    }
                    boolean zContains = c.contains(str2);
                    HashSet hashSet2 = f;
                    if (zContains && str3 != null && (e.contains(str3) || hashSet2.contains(str3) || str3.equals("kar") || str3.equals("kare") || str3.equals("kore") || AbstractC8011tn2.l(str3, "iye", false))) {
                        return true;
                    }
                    if (d.contains(str2) && str3 != null && hashSet2.contains(str3)) {
                        return true;
                    }
                    if (g.contains(str2) && (i2 == 0 || AbstractC6552oM.B(i, str3))) {
                        return true;
                    }
                    if (h.contains(str2) && AbstractC6552oM.B(B52.i("on", "off", "up", "down"), str4)) {
                        return true;
                    }
                }
                i2 = i3;
            }
        }
        return false;
    }
}
