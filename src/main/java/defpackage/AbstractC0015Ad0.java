package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: Ad0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0015Ad0 {
    public static final Set a = B52.i("q", "query", "search", "s", "keyword", "keywords", "k", "term", "searchterm", "search_query");
    public static final List b = AbstractC6820pM.i("coupon", "promo", "voucher", "discount", "pincode", "pin code", "zip", "zipcode", "postal", "postcode", "pin");
    public static final Set c = B52.i("text", "search", "email", "tel", "number", "url", "password", "textarea", "");

    /* JADX WARN: Code duplicated, block: B:104:0x016c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0176  */
    /* JADX WARN: Code duplicated, block: B:111:0x0180  */
    /* JADX WARN: Code duplicated, block: B:115:0x0191  */
    /* JADX WARN: Code duplicated, block: B:119:0x019b  */
    /* JADX WARN: Code duplicated, block: B:122:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:154:0x021e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0228  */
    /* JADX WARN: Code duplicated, block: B:160:0x0240  */
    /* JADX WARN: Code duplicated, block: B:168:0x0199 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:? A[LOOP:0: B:120:0x019f->B:170:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x018e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[LOOP:1: B:109:0x017a->B:173:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x014e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x023e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[LOOP:6: B:155:0x0222->B:193:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0154  */
    public static C9571zd0 a(C4973iS2 c4973iS2, GS2 gs2) {
        Object next;
        C5239jS2 c5239jS2;
        boolean z;
        Iterator it;
        Iterator it2;
        int i;
        Iterator it3;
        boolean z2;
        Iterator it4;
        boolean z3;
        boolean z4;
        if (b(c4973iS2)) {
            return new C9571zd0("google sign-in", 3, false);
        }
        if (c4973iS2.c() != 4 && c4973iS2.c() != 5) {
            return new C9571zd0("not a button", 2, false);
        }
        String strA = c4973iS2.a();
        boolean z5 = strA.length() <= 40;
        if (z5) {
            List list = C5037ih0.a;
            if (C5037ih0.a(strA)) {
                return new C9571zd0("label", 1, !AbstractC6642og3.h(AbstractC6642og3.g(strA), C5037ih0.l) ? true : !AbstractC6642og3.a(AbstractC6642og3.g(gs2.e), C5037ih0.m));
            }
        }
        if (c4973iS2.c() == 5) {
            return new C9571zd0("link", 2, false);
        }
        List list2 = C5037ih0.a;
        boolean z6 = !AbstractC8011tn2.o(strA) && AbstractC6642og3.h(AbstractC6642og3.g(strA), C5037ih0.k);
        if (z5) {
            if ((!AbstractC8011tn2.o(strA) && AbstractC5868ln2.s0(strA).toString().length() <= 40 && (AbstractC8011tn2.o(strA) || !AbstractC6642og3.h(AbstractC6642og3.g(strA), C5037ih0.k))) ? AbstractC6642og3.h(AbstractC6642og3.g(strA), C5037ih0.j) : false) {
                return new C9571zd0("label", 1, true);
            }
        }
        if (!c4973iS2.u) {
            return new C9571zd0("button", 2, false);
        }
        if (z6) {
            return new C9571zd0("step", 2, false);
        }
        int i2 = c4973iS2.t;
        if (i2 < 0) {
            c5239jS2 = null;
        } else {
            Iterator it5 = gs2.g.iterator();
            do {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
            } while (((C5239jS2) next).a != i2);
            c5239jS2 = (C5239jS2) next;
        }
        Set set = c;
        if (c5239jS2 != null) {
            if (!AbstractC2894ag3.b(c5239jS2.d, "search") && !AbstractC6642og3.e(AbstractC6642og3.g(c5239jS2.b), "search")) {
                List list3 = c5239jS2.e;
                boolean z7 = list3 instanceof Collection;
                if (z7 && list3.isEmpty()) {
                    if (z7) {
                        it2 = list3.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if (!set.contains(((C5911ly1) it2.next()).O)) {
                            }
                        }
                    } else {
                        it2 = list3.iterator();
                        i = 0;
                        while (it2.hasNext()) {
                            if (!set.contains(((C5911ly1) it2.next()).O)) {
                            }
                        }
                    }
                    if (i <= 2) {
                        if (!z7) {
                            it3 = list3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z2 = true;
                                    break;
                                }
                                if (AbstractC2894ag3.b(((C5911ly1) it3.next()).O, "password")) {
                                    z2 = false;
                                    break;
                                }
                            }
                        } else {
                            it3 = list3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z2 = true;
                                    break;
                                }
                                if (AbstractC2894ag3.b(((C5911ly1) it3.next()).O, "password")) {
                                    z2 = false;
                                    break;
                                }
                            }
                        }
                        if (z2) {
                            if (!z7) {
                                it4 = list3.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (a.contains(((C5911ly1) it4.next()).P)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            } else {
                                it4 = list3.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        z3 = false;
                                        break;
                                    }
                                    if (a.contains(((C5911ly1) it4.next()).P)) {
                                        z3 = true;
                                        break;
                                    }
                                }
                            }
                            z4 = z3;
                        }
                    }
                } else {
                    Iterator it6 = list3.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            if (z7 || !list3.isEmpty()) {
                                it2 = list3.iterator();
                                i = 0;
                                while (it2.hasNext()) {
                                    if (!set.contains(((C5911ly1) it2.next()).O) && (i = i + 1) < 0) {
                                        AbstractC6820pM.p();
                                        throw null;
                                    }
                                }
                            } else {
                                i = 0;
                            }
                            if (i <= 2) {
                                if (!z7 && list3.isEmpty()) {
                                    z2 = true;
                                    break;
                                }
                                it3 = list3.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        z2 = true;
                                        break;
                                    }
                                    if (AbstractC2894ag3.b(((C5911ly1) it3.next()).O, "password")) {
                                        z2 = false;
                                        break;
                                    }
                                }
                                if (z2) {
                                    if (!z7 && list3.isEmpty()) {
                                        z3 = false;
                                        break;
                                    }
                                    it4 = list3.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            z3 = false;
                                            break;
                                        }
                                        if (a.contains(((C5911ly1) it4.next()).P)) {
                                            z3 = true;
                                            break;
                                        }
                                    }
                                    if (z3) {
                                    }
                                }
                            }
                        } else if (AbstractC2894ag3.b(((C5911ly1) it6.next()).O, "search")) {
                        }
                    }
                }
            }
            if (z4) {
                return new C9571zd0("search form", 2, false);
            }
        }
        if (c5239jS2 != null) {
            ArrayList arrayList = new ArrayList();
            List list4 = c5239jS2.e;
            for (Object obj : list4) {
                if (set.contains(((C5911ly1) obj).O)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty() || arrayList.size() > 2) {
                z = false;
                break;
            }
            if (!list4.isEmpty()) {
                Iterator it7 = list4.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        if (arrayList.isEmpty()) {
                            break;
                        }
                        it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                if (AbstractC6642og3.a(AbstractC6642og3.g((String) ((C5911ly1) it.next()).P), b)) {
                                    z = true;
                                    break;
                                }
                            }
                        }
                    } else if (AbstractC2894ag3.b(((C5911ly1) it7.next()).O, "password")) {
                    }
                    z = false;
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                z = false;
                break;
            }
            it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (AbstractC6642og3.a(AbstractC6642og3.g((String) ((C5911ly1) it.next()).P), b)) {
                    z = true;
                    break;
                }
            }
            if (z) {
                return new C9571zd0("coupon/pincode check", 2, false);
            }
        }
        return new C9571zd0("form submit", 1, true);
    }

    public static boolean b(C4973iS2 c4973iS2) {
        if (AbstractC5868ln2.x(c4973iS2.v, "accounts.google.com/", false)) {
            return true;
        }
        StringBuilder sbI = AbstractC6079mb1.i(c4973iS2.a(), " ");
        sbI.append(c4973iS2.e);
        String strG = AbstractC6642og3.g(sbI.toString());
        if (AbstractC6642og3.e(strG, "google")) {
            return AbstractC6642og3.a(strG, AbstractC6820pM.i("sign", "signin", "sign in", "login", "log in", "continue", "with", "account"));
        }
        return false;
    }
}
