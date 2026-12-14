package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: Hj2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0769Hj2 {
    public final Set a;
    public final Set b;
    public final Set c;
    public final Set d;
    public final Set e;
    public final Set f;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0769Hj2(Set set, Set set2, int i) {
        int i2 = i & 1;
        V50 v50 = V50.O;
        this(i2 != 0 ? v50 : set, v50, (i & 4) != 0 ? v50 : set2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0769Hj2)) {
            return false;
        }
        C0769Hj2 c0769Hj2 = (C0769Hj2) obj;
        return AbstractC2894ag3.b(this.a, c0769Hj2.a) && AbstractC2894ag3.b(this.b, c0769Hj2.b) && AbstractC2894ag3.b(this.c, c0769Hj2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Names(on=" + this.a + ", off=" + this.b + ", plain=" + this.c + ")";
    }

    public C0769Hj2(Set set, Set set2, Set set3) {
        this.a = set;
        this.b = set2;
        this.c = set3;
        Set set4 = set;
        ArrayList arrayList = new ArrayList(AbstractC7088qM.r(set4, 10));
        Iterator it = set4.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC1081Kj2.b((String) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        this.d = AbstractC6552oM.t0(arrayList2);
        Set set5 = this.b;
        ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(set5, 10));
        Iterator it2 = set5.iterator();
        while (it2.hasNext()) {
            arrayList3.add(AbstractC1081Kj2.b((String) it2.next()));
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (((String) obj2).length() > 0) {
                arrayList4.add(obj2);
            }
        }
        this.e = AbstractC6552oM.t0(arrayList4);
        Set set6 = this.c;
        ArrayList arrayList5 = new ArrayList(AbstractC7088qM.r(set6, 10));
        Iterator it3 = set6.iterator();
        while (it3.hasNext()) {
            arrayList5.add(AbstractC1081Kj2.b((String) it3.next()));
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList5) {
            if (((String) obj3).length() > 0) {
                arrayList6.add(obj3);
            }
        }
        this.f = AbstractC6552oM.t0(arrayList6);
    }
}
