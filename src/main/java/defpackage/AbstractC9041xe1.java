package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: xe1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9041xe1 {
    public static final List a = AbstractC6820pM.i("identity", "relationship", "preference", "schedule", "device", "project", "other");
    public static final Set b = B52.i("identity", "relationship", "preference", "schedule", "device", "project");
    public static final List c = AbstractC6820pM.i("relationship", "device", "schedule", "project", "identity", "preference");
    public static final Map d = PU0.g(new C5911ly1("personal", "identity"), new C5911ly1("identity", "identity"), new C5911ly1("likes", "preference"), new C5911ly1("dislikes", "preference"), new C5911ly1("preference", "preference"), new C5911ly1("preferences", "preference"), new C5911ly1("promise", "project"), new C5911ly1("plan", "schedule"), new C5911ly1("plans", "schedule"), new C5911ly1("work", "project"), new C5911ly1("relationship", "relationship"), new C5911ly1("family", "relationship"), new C5911ly1("schedule", "schedule"), new C5911ly1("routine", "schedule"), new C5911ly1("device", "device"), new C5911ly1("devices", "device"), new C5911ly1("home", "device"), new C5911ly1("project", "project"), new C5911ly1("general", "other"));
    public static final Map e = PU0.g(new C5911ly1("identity", B52.i("name", "naam", "age", "umar", "birthday", "bday", "born", "job", "college", "school", "city", "shehar", "village", "gaon", "address", "language", "bhasha", "email", "number", "student", "engineer")), new C5911ly1("relationship", B52.i("wife", "husband", "biwi", "pati", "girlfriend", "boyfriend", "gf", "bf", "mom", "mummy", "maa", "dad", "papa", "pita", "brother", "bhai", "sister", "behen", "bahan", "friend", "dost", "yaar", "boss", "colleague", "uncle", "aunty", "chacha", "mama", "cousin", "family", "parivar", "neighbour", "neighbor", "padosi", "beta", "beti", "son", "daughter")), new C5911ly1("preference", B52.i("likes", "like", "pasand", "dislikes", "dislike", "napasand", "nafrat", "favourite", "favorite", "pasandida", "hates", "hate", "loves", "love", "prefers", "prefer", "allergic", "veg", "vegetarian", "spicy")), new C5911ly1("schedule", B52.i("shift", "gym", "office", "class", "daily", "roz", "rozana", "weekly", "hafte", "monday", "tuesday", "wednesday", "thursday", "friday", "saturday", "sunday", "morning", "subah", "evening", "shaam", "night", "raat", "routine", "timing", "schedule", "meeting", "wakes", "sleeps")), new C5911ly1("device", B52.i("light", "batti", "lights", "fan", "ac", "tv", "esp32", "sensor", "switch", "plug", "bulb", "room", "kamra", "kitchen", "bedroom", "laptop", "pc", "phone", "wifi", "router", "device", "smart")), new C5911ly1("project", B52.i("project", "app", "startup", "channel", "video", "youtube", "exam", "building", "banana", "bana", "kaam", "work", "client", "deadline", "launch", "website", "business", "shop", "dukaan", "study", "padhai")));
    public static final LQ1 f = new LQ1("[^\\p{L}\\p{M}\\p{N}]+");

    public static String a(String str, String str2) {
        if (str == null) {
            str = "";
        }
        String string = AbstractC5868ln2.s0(str.toLowerCase(Locale.ROOT)).toString();
        String str3 = (String) d.get(string);
        if (str3 != null) {
            return str3;
        }
        ArrayList arrayListB = b(string);
        Map map = e;
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Set set = (Set) entry.getValue();
            if (!arrayListB.isEmpty()) {
                Iterator it = arrayListB.iterator();
                while (it.hasNext()) {
                    if (set.contains((String) it.next())) {
                        return str4;
                    }
                }
            }
        }
        if (str2 == null) {
            str2 = "";
        }
        ArrayList arrayListB2 = b(AbstractC5868ln2.s0(str2.toLowerCase(Locale.ROOT)).toString());
        for (String str5 : c) {
            Set set2 = (Set) map.get(str5);
            if (set2 != null && !arrayListB2.isEmpty()) {
                Iterator it2 = arrayListB2.iterator();
                while (it2.hasNext()) {
                    if (set2.contains((String) it2.next())) {
                        return str5;
                    }
                }
            }
        }
        return "other";
    }

    public static ArrayList b(String str) {
        List listH = f.h(0, str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listH) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
