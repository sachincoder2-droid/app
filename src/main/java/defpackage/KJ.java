package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class KJ {
    public final List a;
    public final List b;

    public KJ(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public static KJ b(KJ kj, ArrayList arrayList, ArrayList arrayList2, int i) {
        List list = arrayList;
        if ((i & 1) != 0) {
            list = kj.a;
        }
        List list2 = arrayList2;
        if ((i & 2) != 0) {
            list2 = kj.b;
        }
        return new KJ(list, list2);
    }

    public final String a() {
        List list = this.a;
        if (list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("USER KI PASAND (har project pe laagu, pichhle kaam se seekha hua):\n");
        for (JJ jj : AbstractC6552oM.m0(12, list)) {
            sb.append("- ");
            sb.append(jj.b);
            sb.append('\n');
        }
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KJ)) {
            return false;
        }
        KJ kj = (KJ) obj;
        return AbstractC2894ag3.b(this.a, kj.a) && AbstractC2894ag3.b(this.b, kj.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Snapshot(notes=" + this.a + ", edits=" + this.b + ")";
    }
}
