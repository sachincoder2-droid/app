package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: renamed from: pH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6800pH {
    public static final Set e;
    public static final Set f;
    public static final Set g;
    public static final LinkedHashSet h;
    public static final Set i;
    public static final Set j;
    public static final Set k;
    public static final Set l;
    public final long a = 180000;
    public final C8791wi b = new C8791wi();
    public long c = Long.MIN_VALUE;
    public final HashSet d = new HashSet();

    static {
        EnumC5996mH enumC5996mH = EnumC5996mH.T;
        EnumC5996mH enumC5996mH2 = EnumC5996mH.U;
        e = B52.i(enumC5996mH, enumC5996mH2, EnumC5996mH.V, EnumC5996mH.R, EnumC5996mH.S);
        f = B52.i(enumC5996mH, enumC5996mH2);
        Set setI = B52.i("tap_element", "tap_text", "tap_coordinates");
        g = setI;
        h = B52.g(setI, B52.i("type_text", "uninstall_app"));
        EnumC5192jH enumC5192jH = EnumC5192jH.Z;
        EnumC5192jH enumC5192jH2 = EnumC5192jH.U;
        EnumC5192jH enumC5192jH3 = EnumC5192jH.S;
        EnumC5192jH enumC5192jH4 = EnumC5192jH.b0;
        i = B52.i(enumC5192jH, enumC5192jH2, enumC5192jH3, enumC5192jH4, EnumC5192jH.P);
        j = B52.i("look_through_camera", "browser_search", "nearby_places", "search_nearby");
        k = B52.i("read_screen_elements", "read_screen_text", "look_through_camera");
        C5911ly1 c5911ly1 = new C5911ly1(enumC5192jH2, enumC5192jH);
        C5911ly1 c5911ly2 = new C5911ly1(enumC5192jH, enumC5192jH2);
        EnumC5192jH enumC5192jH5 = EnumC5192jH.Y;
        EnumC5192jH enumC5192jH6 = EnumC5192jH.V;
        C5911ly1 c5911ly3 = new C5911ly1(enumC5192jH5, enumC5192jH6);
        C5911ly1 c5911ly4 = new C5911ly1(enumC5192jH6, enumC5192jH5);
        EnumC5192jH enumC5192jH7 = EnumC5192jH.W;
        EnumC5192jH enumC5192jH8 = EnumC5192jH.Q;
        C5911ly1 c5911ly5 = new C5911ly1(enumC5192jH7, enumC5192jH8);
        EnumC5192jH enumC5192jH9 = EnumC5192jH.R;
        C5911ly1 c5911ly6 = new C5911ly1(enumC5192jH7, enumC5192jH9);
        C5911ly1 c5911ly7 = new C5911ly1(enumC5192jH8, enumC5192jH7);
        EnumC5192jH enumC5192jH10 = EnumC5192jH.X;
        l = B52.i(c5911ly1, c5911ly2, c5911ly3, c5911ly4, c5911ly5, c5911ly6, c5911ly7, new C5911ly1(enumC5192jH10, enumC5192jH8), new C5911ly1(enumC5192jH8, enumC5192jH10), new C5911ly1(enumC5192jH9, enumC5192jH8), new C5911ly1(enumC5192jH8, enumC5192jH9), new C5911ly1(enumC5192jH4, enumC5192jH8), new C5911ly1(enumC5192jH4, enumC5192jH9), new C5911ly1(enumC5192jH4, enumC5192jH3), new C5911ly1(enumC5192jH4, EnumC5192jH.a0), new C5911ly1(enumC5192jH4, enumC5192jH2), new C5911ly1(enumC5192jH3, enumC5192jH9), new C5911ly1(enumC5192jH2, EnumC5192jH.T));
    }

    public static C6532oH c(ArrayList arrayList, EnumC5192jH enumC5192jH) {
        Set set;
        Object objPrevious;
        EnumC8603w10 enumC8603w10;
        Object objPrevious2;
        EnumC5192jH enumC5192jH2;
        EnumC5192jH enumC5192jH3;
        C5728lH c5728lHD = d(arrayList, EnumC5996mH.V);
        if (c5728lHD != null) {
            return new C6532oH(EnumC8603w10.R, c5728lHD.b, c5728lHD.f);
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            boolean zHasPrevious = listIterator.hasPrevious();
            set = f;
            if (!zHasPrevious) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
            C5728lH c5728lH = (C5728lH) objPrevious;
            if (set.contains(c5728lH.d) && c5728lH.c == enumC5192jH) {
                break;
            }
        }
        C5728lH c5728lH2 = (C5728lH) objPrevious;
        if (c5728lH2 == null) {
            ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    objPrevious2 = null;
                    break;
                }
                objPrevious2 = listIterator2.previous();
                C5728lH c5728lH3 = (C5728lH) objPrevious2;
                if (set.contains(c5728lH3.d) && (enumC5192jH == (enumC5192jH2 = EnumC5192jH.e0) || (enumC5192jH3 = c5728lH3.c) == enumC5192jH2 || enumC5192jH == enumC5192jH3 || (enumC5192jH != EnumC5192jH.O && enumC5192jH != EnumC5192jH.d0 && AbstractC6111mh3.c(enumC5192jH, enumC5192jH3)))) {
                    break;
                }
            }
            c5728lH2 = (C5728lH) objPrevious2;
        }
        if (c5728lH2 != null) {
            return new C6532oH(EnumC8603w10.Q, c5728lH2.b, c5728lH2.f);
        }
        C5728lH c5728lHD2 = d(arrayList, EnumC5996mH.P);
        if (c5728lHD2 != null) {
            return new C6532oH(EnumC8603w10.V, c5728lHD2.b, null);
        }
        C5728lH c5728lHD3 = d(arrayList, EnumC5996mH.Q);
        if (c5728lHD3 != null) {
            return new C6532oH(EnumC8603w10.W, c5728lHD3.b, null);
        }
        C5728lH c5728lHD4 = d(arrayList, EnumC5996mH.S);
        if (c5728lHD4 != null) {
            return new C6532oH(EnumC8603w10.T, c5728lHD4.b, null);
        }
        C5728lH c5728lHD5 = d(arrayList, EnumC5996mH.R);
        if (c5728lHD5 != null) {
            return new C6532oH(EnumC8603w10.S, c5728lHD5.b, null);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((C5728lH) obj).d == EnumC5996mH.O) {
                arrayList2.add(obj);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            C5728lH c5728lHD6 = d(arrayList, EnumC5996mH.X);
            return c5728lHD6 != null ? new C6532oH(EnumC8603w10.P, c5728lHD6.b, null) : new C6532oH(EnumC8603w10.O, null, null);
        }
        if (arrayList2.isEmpty()) {
            enumC8603w10 = EnumC8603w10.U;
        } else {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                if (!((C5728lH) it.next()).c.a()) {
                    enumC8603w10 = EnumC8603w10.X;
                }
            }
            enumC8603w10 = EnumC8603w10.U;
        }
        return new C6532oH(enumC8603w10, ((C5728lH) AbstractC6552oM.R(arrayList2)).b, null);
    }

    public static final C5728lH d(ArrayList arrayList, EnumC5996mH enumC5996mH) {
        Object objPrevious;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            if (((C5728lH) objPrevious).d == enumC5996mH) {
                return (C5728lH) objPrevious;
            }
        }
        objPrevious = null;
        return (C5728lH) objPrevious;
    }

    public final synchronized AbstractC6379nh3 a(EnumC5192jH enumC5192jH, long j2) {
        Object obj;
        Object objPrevious;
        Object objPrevious2;
        Object objPrevious3;
        try {
            C8791wi c8791wi = this.b;
            ArrayList<C5728lH> arrayList = new ArrayList();
            for (Object obj2 : c8791wi) {
                C5728lH c5728lH = (C5728lH) obj2;
                if (c5728lH.e >= this.c || this.d.contains(c5728lH.a)) {
                    arrayList.add(obj2);
                }
            }
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            do {
                obj = null;
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!AbstractC6111mh3.b((C5728lH) objPrevious, enumC5192jH));
            C5728lH c5728lH2 = (C5728lH) objPrevious;
            if (c5728lH2 != null) {
                return new C6264nH("since_user", c5728lH2.b);
            }
            C8791wi c8791wi2 = this.b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj3 : c8791wi2) {
                C5728lH c5728lH3 = (C5728lH) obj3;
                if (c5728lH3.e < this.c && !this.d.contains(c5728lH3.a) && j2 - c5728lH3.e <= this.a) {
                    arrayList2.add(obj3);
                }
            }
            boolean z = false;
            if (!arrayList.isEmpty()) {
                for (C5728lH c5728lH4 : arrayList) {
                    if (c5728lH4.c == enumC5192jH && e.contains(c5728lH4.d)) {
                        z = true;
                        break;
                    }
                }
            }
            if (enumC5192jH != EnumC5192jH.e0 && !z) {
                ListIterator listIterator2 = arrayList2.listIterator(arrayList2.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        objPrevious3 = null;
                        break;
                    }
                    objPrevious3 = listIterator2.previous();
                    C5728lH c5728lH5 = (C5728lH) objPrevious3;
                    if (c5728lH5.c != EnumC5192jH.e0 && AbstractC6111mh3.b(c5728lH5, enumC5192jH)) {
                        EnumC5192jH enumC5192jH2 = c5728lH5.c;
                        if (enumC5192jH2 != enumC5192jH && c5728lH5.d == EnumC5996mH.O) {
                            if (enumC5192jH != EnumC5192jH.O || !enumC5192jH2.a()) {
                                if (j2 - c5728lH5.e <= 45000) {
                                    break;
                                }
                            } else {
                                if (j2 - c5728lH5.e <= 180000) {
                                    break;
                                }
                            }
                        } else {
                            if (j2 - c5728lH5.e <= 180000) {
                                break;
                            }
                        }
                    }
                }
                C5728lH c5728lH6 = (C5728lH) objPrevious3;
                if (c5728lH6 != null) {
                    return new C6264nH("same_family", c5728lH6.b);
                }
            }
            ListIterator listIterator3 = arrayList2.listIterator(arrayList2.size());
            while (true) {
                if (!listIterator3.hasPrevious()) {
                    objPrevious2 = null;
                    break;
                }
                objPrevious2 = listIterator3.previous();
                C5728lH c5728lH7 = (C5728lH) objPrevious2;
                if (c5728lH7.d == EnumC5996mH.O && c5728lH7.c == EnumC5192jH.e0 && j2 - c5728lH7.e <= 45000) {
                    break;
                }
            }
            C5728lH c5728lH8 = (C5728lH) objPrevious2;
            if (c5728lH8 != null) {
                return new C6264nH("any_tool", c5728lH8.b);
            }
            if (enumC5192jH == EnumC5192jH.e0 || enumC5192jH == EnumC5192jH.O || arrayList.isEmpty()) {
                ListIterator listIterator4 = arrayList2.listIterator(arrayList2.size());
                while (listIterator4.hasPrevious()) {
                    Object objPrevious4 = listIterator4.previous();
                    C5728lH c5728lH9 = (C5728lH) objPrevious4;
                    if (c5728lH9.d == EnumC5996mH.O && j2 - c5728lH9.e <= 45000) {
                        obj = objPrevious4;
                        break;
                    }
                }
                C5728lH c5728lH10 = (C5728lH) obj;
                if (c5728lH10 != null) {
                    return new C6264nH("any_recent", c5728lH10.b);
                }
            }
            return c(arrayList, enumC5192jH);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(C5728lH c5728lH) {
        try {
            this.b.h(c5728lH);
            while ((!this.b.isEmpty()) && c5728lH.e - ((C5728lH) this.b.first()).e > this.a) {
                this.b.o();
            }
            while (true) {
                C8791wi c8791wi = this.b;
                if (c8791wi.Q > 64) {
                    c8791wi.o();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
