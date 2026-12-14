package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class YJ {
    public static final List e = AbstractC6820pM.i("continue", "resume", "carry on", "keep going", "aage badha", "aage badho", "wahi se", "wahin se", "jaha chhoda", "jahan chhoda", "adhura", "poora karo", "phir se chalu", "dobara chalu", "chalu karo", "shuru karo", "restart");
    public final String a;
    public final List b;
    public final long c;
    public final int d;

    public YJ(int i, long j, String str, List list) {
        this.a = str;
        this.b = list;
        this.c = j;
        this.d = i;
    }

    public static YJ b(YJ yj, ArrayList arrayList) {
        String str = yj.a;
        long j = yj.c;
        int i = yj.d;
        yj.getClass();
        return new YJ(i, j, str, arrayList);
    }

    public final int a() {
        Iterator it = this.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = ((PE1) it.next()).f;
            if (i2 <= 0) {
                i2 = 6;
            }
            i += i2;
        }
        return i;
    }

    public final int c() {
        List list = this.b;
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((PE1) it.next()).d == NE1.Q && (i = i + 1) < 0) {
                    AbstractC6820pM.p();
                    throw null;
                }
            }
        }
        return i;
    }

    public final PE1 d() {
        Object obj;
        Object next;
        List list = this.b;
        Iterator it = list.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((PE1) next).d != NE1.P);
        PE1 pe1 = (PE1) next;
        if (pe1 != null) {
            return pe1;
        }
        for (Object obj2 : list) {
            if (((PE1) obj2).d == NE1.O) {
                obj = obj2;
                break;
            }
        }
        return (PE1) obj;
    }

    public final List e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YJ)) {
            return false;
        }
        YJ yj = (YJ) obj;
        return AbstractC2894ag3.b(this.a, yj.a) && AbstractC2894ag3.b(this.b, yj.b) && this.c == yj.c && this.d == yj.d;
    }

    public final boolean f() {
        List list = this.b;
        if (!list.isEmpty()) {
            if ((list instanceof Collection) && list.isEmpty()) {
                return true;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                NE1 ne1 = ((PE1) it.next()).d;
                if (ne1 == NE1.O || ne1 == NE1.P) {
                }
            }
            return true;
        }
        return false;
    }

    public final YJ g(int i, String str) {
        NE1 ne1 = NE1.Q;
        List<PE1> list = this.b;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
        for (PE1 pe1A : list) {
            if (pe1A.a == i) {
                pe1A = PE1.a(pe1A, 0, ne1, AbstractC8011tn2.o(str) ? pe1A.e : str, 39);
            }
            arrayList.add(pe1A);
        }
        return b(this, arrayList);
    }

    public final String h() {
        return AbstractC6552oM.Q(this.b, "\n", null, null, DG.d0, 30);
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + PU1.b(this.c, AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CodePlan(forRequest=");
        sb.append(this.a);
        sb.append(", steps=");
        sb.append(this.b);
        sb.append(", createdAt=");
        sb.append(this.c);
        sb.append(", revision=");
        return AbstractC3708dj.l(sb, this.d, ")");
    }
}
