package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: mH1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5998mH1 {
    public final XI1 a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C5998mH1() {
        Q50 q50 = Q50.O;
        this(null, q50, q50, q50, R50.O);
    }

    public static C5998mH1 a(C5998mH1 c5998mH1, XI1 xi1, List list, ArrayList arrayList, ArrayList arrayList2, Map map, int i) {
        if ((i & 1) != 0) {
            xi1 = c5998mH1.a;
        }
        XI1 xi2 = xi1;
        if ((i & 2) != 0) {
            list = c5998mH1.b;
        }
        List list2 = list;
        List list3 = arrayList;
        if ((i & 4) != 0) {
            list3 = c5998mH1.c;
        }
        List list4 = list3;
        List list5 = arrayList2;
        if ((i & 8) != 0) {
            list5 = c5998mH1.d;
        }
        List list6 = list5;
        if ((i & 16) != 0) {
            map = c5998mH1.e;
        }
        c5998mH1.getClass();
        return new C5998mH1(xi2, list2, list4, list6, map);
    }

    public final C3971ei0 b(String str) {
        Object next;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (AbstractC2894ag3.b(((C3971ei0) next).a, str)) {
                return (C3971ei0) next;
            }
        }
        next = null;
        return (C3971ei0) next;
    }

    public final boolean c(String str) {
        List list = this.d;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC2894ag3.b(((XI1) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean d(String str) {
        List list = this.b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC2894ag3.b(((C3971ei0) it.next()).a, str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5998mH1)) {
            return false;
        }
        C5998mH1 c5998mH1 = (C5998mH1) obj;
        return AbstractC2894ag3.b(this.a, c5998mH1.a) && AbstractC2894ag3.b(this.b, c5998mH1.b) && AbstractC2894ag3.b(this.c, c5998mH1.c) && AbstractC2894ag3.b(this.d, c5998mH1.d) && AbstractC2894ag3.b(this.e, c5998mH1.e);
    }

    public final int hashCode() {
        XI1 xi1 = this.a;
        return this.e.hashCode() + AbstractC9355yo2.e(this.d, AbstractC9355yo2.e(this.c, AbstractC9355yo2.e(this.b, (xi1 == null ? 0 : xi1.hashCode()) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlayData(me=" + this.a + ", friends=" + this.b + ", requests=" + this.c + ", blocked=" + this.d + ", threads=" + this.e + ")";
    }

    public C5998mH1(XI1 xi1, List list, List list2, List list3, Map map) {
        this.a = xi1;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = map;
    }
}
