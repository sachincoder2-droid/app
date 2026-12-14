package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: hi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4774hi {
    public static final Set a = B52.i("instagram", "facebook", "whatsapp", "telegram", "youtube");
    public static final Map b = PU0.g(new C5911ly1("instagram", "instagram"), new C5911ly1("insta", "instagram"), new C5911ly1("ig", "instagram"), new C5911ly1("instagaram", "instagram"), new C5911ly1("inastagram", "instagram"), new C5911ly1("inasta", "instagram"), new C5911ly1("instgram", "instagram"), new C5911ly1("facebook", "facebook"), new C5911ly1("fb", "facebook"), new C5911ly1("facebuk", "facebook"), new C5911ly1("fesabuk", "facebook"), new C5911ly1("fesbuk", "facebook"), new C5911ly1("phesabuk", "facebook"), new C5911ly1("messenger", "facebook"), new C5911ly1("maisenjar", "facebook"), new C5911ly1("mesenjar", "facebook"), new C5911ly1("messanger", "facebook"), new C5911ly1("mesenyjar", "facebook"), new C5911ly1("myasenyjar", "facebook"), new C5911ly1("whatsapp", "whatsapp"), new C5911ly1("watsapp", "whatsapp"), new C5911ly1("whatsap", "whatsapp"), new C5911ly1("watsap", "whatsapp"), new C5911ly1("vhatsep", "whatsapp"), new C5911ly1("vhatsaip", "whatsapp"), new C5911ly1("vhatsap", "whatsapp"), new C5911ly1("votsaip", "whatsapp"), new C5911ly1("votsep", "whatsapp"), new C5911ly1("votsap", "whatsapp"), new C5911ly1("vatsap", "whatsapp"), new C5911ly1("hoatsap", "whatsapp"), new C5911ly1("hoyatasayap", "whatsapp"), new C5911ly1("telegram", "telegram"), new C5911ly1("teligram", "telegram"), new C5911ly1("telegaram", "telegram"), new C5911ly1("youtube", "youtube"), new C5911ly1("yt", "youtube"), new C5911ly1("utube", "youtube"), new C5911ly1("yutyub", "youtube"), new C5911ly1("yutub", "youtube"), new C5911ly1("yutube", "youtube"));
    public static final Map c = PU0.g(new C5911ly1("insta gram", "instagram"), new C5911ly1("face book", "facebook"), new C5911ly1("whats app", "whatsapp"), new C5911ly1("what s app", "whatsapp"), new C5911ly1("you tube", "youtube"), new C5911ly1("tele gram", "telegram"));
    public static final C3208br2 d = new C3208br2(C7792t.t0);
    public static final Set e = Collections.singleton("messenger");
    public static final C3208br2 f = new C3208br2(C7792t.r0);
    public static final C3208br2 g = new C3208br2(C7792t.s0);
    public static final Set h = B52.i("instagram", "facebook");
    public static final Set i = B52.i("post", "posts", "upload", "uplod", "aplod", "apload", "story", "stories", "stori", "istori", "status", "stetas");
    public static final Set j = B52.i("photo", "foto", "photos", "pic", "pics", "picture", "image", "video", "vidio", "vidyo");
    public static final List k = AbstractC6820pM.i("dal", "share", "laga");
    public static final List l = AbstractC6820pM.i("battery", "batri", "background", "notification", "notifikeshan", "notifiction", "lock", "password", "pasword", "call", "tap", "setting", "permission", "install", "uninstall", "update", "cache", "storage", "login", "logout", "signup", "delete", "download", "restrict", "privacy", "timer");
    public static final YJ1 m;

    static {
        V50 v50 = V50.O;
        m = new YJ1(2, v50, v50);
    }

    public static String a(String str) {
        return AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "aa", "a", false), "ee", "i", false), "oo", "u", false);
    }

    public static Set b(String str) {
        if (AbstractC8011tn2.o(str)) {
            return V50.O;
        }
        String strA = a(AbstractC6392nk2.m(AbstractC6392nk2.i(str)));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = AbstractC5868ln2.d0(strA, new char[]{' '}, 0, 6).iterator();
        while (it.hasNext()) {
            String str2 = (String) ((Map) f.getValue()).get((String) it.next());
            if (str2 != null) {
                linkedHashSet.add(str2);
            }
        }
        String strE = AbstractC6079mb1.e(" ", strA, " ");
        for (Map.Entry entry : ((Map) g.getValue()).entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (AbstractC6494o8.q(" ", str3, " ", strE, false)) {
                linkedHashSet.add(str4);
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:131:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:? A[LOOP:4: B:62:0x0123->B:133:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x01dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0140 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[LOOP:6: B:78:0x015d->B:141:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0196 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x01ac A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x011f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0129  */
    /* JADX WARN: Code duplicated, block: B:69:0x013c  */
    /* JADX WARN: Code duplicated, block: B:72:0x0146  */
    /* JADX WARN: Code duplicated, block: B:80:0x0163  */
    /* JADX WARN: Code duplicated, block: B:83:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x0178  */
    /* JADX WARN: Code duplicated, block: B:89:0x0182  */
    /* JADX WARN: Code duplicated, block: B:91:0x018e  */
    /* JADX WARN: Code duplicated, block: B:95:0x019e  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.AbstractCollection, java.util.Collection, java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public static YJ1 c(String str) {
        C3208br2 c3208br2;
        boolean z;
        boolean zIsEmpty;
        Set set;
        Iterator it;
        String str2;
        Iterable iterableE;
        YB0 it2;
        int iA;
        int i2;
        Iterator it3;
        Iterator it4;
        String str3;
        List list;
        Iterator it5;
        Set setB = b(str);
        if (setB.isEmpty()) {
            return m;
        }
        ?? linkedHashSet = new LinkedHashSet();
        for (Object obj : setB) {
            if (h.contains((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        boolean zIsEmpty2 = linkedHashSet.isEmpty();
        V50 v50 = V50.O;
        if (zIsEmpty2) {
            return new YJ1(2, setB, v50);
        }
        List listD0 = AbstractC5868ln2.d0(a(AbstractC6392nk2.m(AbstractC6392nk2.i(str))), new char[]{' '}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listD0) {
            if (((String) obj2).length() > 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = arrayList.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            c3208br2 = f;
            if (!zHasNext) {
                break;
            }
            Object next = it6.next();
            if (!((Map) c3208br2.getValue()).containsKey((String) next)) {
                arrayList2.add(next);
            }
        }
        boolean z2 = AbstractC2112Uh2.b(AbstractC6552oM.Q(arrayList2, " ", null, null, null, 62)) == 1;
        if (arrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator it7 = arrayList.iterator();
        loop9: while (true) {
            if (!it7.hasNext()) {
                z = false;
                break;
            }
            String str4 = (String) it7.next();
            List list2 = l;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it8 = list2.iterator();
                while (it8.hasNext()) {
                    if (AbstractC8011tn2.u(str4, (String) it8.next(), false)) {
                        z = true;
                        break loop9;
                    }
                }
            }
        }
        boolean z3 = !z;
        if (arrayList.isEmpty()) {
            zIsEmpty = arrayList.isEmpty();
            set = j;
            if (zIsEmpty) {
                it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        if (set.contains((String) it3.next())) {
                            if (arrayList.isEmpty()) {
                                it4 = arrayList.iterator();
                                while (true) {
                                    if (it4.hasNext()) {
                                        str3 = (String) it4.next();
                                        list = k;
                                        if ((list instanceof Collection) || !list.isEmpty()) {
                                            it5 = list.iterator();
                                            while (true) {
                                                if (it5.hasNext()) {
                                                    continue;
                                                } else if (AbstractC8011tn2.u(str3, (String) it5.next(), false)) {
                                                }
                                            }
                                        }
                                    }
                                    linkedHashSet = v50;
                                }
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str2 = (String) it.next();
                                if (!set.contains(str2)) {
                                }
                                iterableE = AbstractC6820pM.e(arrayList);
                                if (iterableE instanceof Collection) {
                                    it2 = iterableE.iterator();
                                    while (true) {
                                        if (it2.Q) {
                                            iA = it2.a();
                                            if (AbstractC2894ag3.b(arrayList.get(iA), "to")) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = iterableE.iterator();
                                    while (true) {
                                        if (it2.Q) {
                                            iA = it2.a();
                                            if (AbstractC2894ag3.b(arrayList.get(iA), "to")) {
                                            }
                                        }
                                    }
                                }
                                linkedHashSet = v50;
                            }
                            if (z2) {
                                linkedHashSet = v50;
                            } else {
                                linkedHashSet = v50;
                            }
                        }
                    } else if (z2) {
                        linkedHashSet = v50;
                    } else {
                        linkedHashSet = v50;
                    }
                }
            } else if (arrayList.isEmpty()) {
                it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        str2 = (String) it.next();
                        if (!set.contains(str2) || AbstractC8011tn2.u(str2, "reel", false)) {
                            iterableE = AbstractC6820pM.e(arrayList);
                            if ((iterableE instanceof Collection) || !((Collection) iterableE).isEmpty()) {
                                it2 = iterableE.iterator();
                                while (true) {
                                    if (it2.Q) {
                                        iA = it2.a();
                                        if (AbstractC2894ag3.b(arrayList.get(iA), "to") || (i2 = iA + 1) >= arrayList.size() || !((Map) c3208br2.getValue()).containsKey(arrayList.get(i2))) {
                                        }
                                    }
                                    linkedHashSet = v50;
                                }
                            }
                        }
                    }
                    if (z2) {
                        linkedHashSet = v50;
                    } else {
                        linkedHashSet = v50;
                    }
                }
            } else if (z2 || !z3) {
                linkedHashSet = v50;
            }
        } else {
            Iterator it9 = arrayList.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    zIsEmpty = arrayList.isEmpty();
                    set = j;
                    if (zIsEmpty) {
                        it3 = arrayList.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                if (set.contains((String) it3.next())) {
                                    if (arrayList.isEmpty()) {
                                        it4 = arrayList.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                str3 = (String) it4.next();
                                                list = k;
                                                if (list instanceof Collection) {
                                                }
                                                it5 = list.iterator();
                                                while (true) {
                                                    if (it5.hasNext()) {
                                                        continue;
                                                    } else if (AbstractC8011tn2.u(str3, (String) it5.next(), false)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            if (arrayList.isEmpty()) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        str2 = (String) it.next();
                                        if (!set.contains(str2)) {
                                        }
                                        iterableE = AbstractC6820pM.e(arrayList);
                                        if (iterableE instanceof Collection) {
                                            it2 = iterableE.iterator();
                                            while (true) {
                                                if (it2.Q) {
                                                    iA = it2.a();
                                                    if (AbstractC2894ag3.b(arrayList.get(iA), "to")) {
                                                    }
                                                }
                                            }
                                        } else {
                                            it2 = iterableE.iterator();
                                            while (true) {
                                                if (it2.Q) {
                                                    iA = it2.a();
                                                    if (AbstractC2894ag3.b(arrayList.get(iA), "to")) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (z2) {
                                    }
                                }
                            } else if (z2) {
                            }
                        }
                    } else if (arrayList.isEmpty()) {
                        it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                str2 = (String) it.next();
                                if (!set.contains(str2)) {
                                }
                                iterableE = AbstractC6820pM.e(arrayList);
                                if (iterableE instanceof Collection) {
                                    it2 = iterableE.iterator();
                                    while (true) {
                                        if (it2.Q) {
                                            iA = it2.a();
                                            if (AbstractC2894ag3.b(arrayList.get(iA), "to")) {
                                            }
                                        }
                                    }
                                } else {
                                    it2 = iterableE.iterator();
                                    while (true) {
                                        if (it2.Q) {
                                            iA = it2.a();
                                            if (AbstractC2894ag3.b(arrayList.get(iA), "to")) {
                                            }
                                        }
                                    }
                                }
                            }
                            if (z2) {
                            }
                        }
                    } else if (z2) {
                    }
                } else if (i.contains((String) it9.next())) {
                }
                linkedHashSet = v50;
            }
        }
        return new YJ1(2, setB, (Object) linkedHashSet);
    }

    public static int d(String str, YJ1 yj1) {
        if (!(!((Set) yj1.P).isEmpty())) {
            return 1;
        }
        List listD0 = AbstractC5868ln2.d0(str, new char[]{'_'}, 0, 6);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : listD0) {
            if (a.contains((String) obj)) {
                linkedHashSet.add(obj);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return 1;
        }
        if (!linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                if (((Set) yj1.Q).contains((String) it.next())) {
                    return 3;
                }
            }
        }
        if (!linkedHashSet.isEmpty()) {
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                if (((Set) yj1.P).contains((String) it2.next())) {
                    return 2;
                }
            }
        }
        return 4;
    }
}
