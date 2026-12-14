package defpackage;

import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: gg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4499gg2 {
    public final int a;
    public final List b;
    public final int c;
    public final int d;
    public final Integer e;
    public final C1892Se2 f;
    public final Set g;

    public C4499gg2(int i, List list, int i2, int i3, Integer num, C1892Se2 c1892Se2, Set set) {
        int i4;
        this.a = i;
        this.b = list;
        this.c = i2;
        this.d = i3;
        this.e = num;
        this.f = c1892Se2;
        this.g = set;
        if (2 > i || i >= 5) {
            throw new IllegalArgumentException(AbstractC6494o8.j("players ", i).toString());
        }
        if (list.size() == i) {
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue < 0 || iIntValue >= 101) {
                    }
                }
            }
            int i5 = this.a;
            int i6 = this.c;
            if (i6 < 0 || i6 >= i5 || (i4 = this.d) < 0 || i4 >= 3) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            Set set2 = this.g;
            if ((set2 instanceof Collection) && set2.isEmpty()) {
                return;
            }
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                int iIntValue2 = ((Number) it2.next()).intValue();
                if (iIntValue2 < 0 || iIntValue2 >= this.a) {
                    throw new IllegalArgumentException(("left " + this.g).toString());
                }
            }
            return;
        }
        throw new IllegalArgumentException(("pos " + this.b).toString());
    }

    public static C4499gg2 a(C4499gg2 c4499gg2, ArrayList arrayList, int i, int i2, Integer num, LinkedHashSet linkedHashSet, int i3) {
        int i4 = c4499gg2.a;
        List list = arrayList;
        if ((i3 & 2) != 0) {
            list = c4499gg2.b;
        }
        List list2 = list;
        if ((i3 & 4) != 0) {
            i = c4499gg2.c;
        }
        int i5 = i;
        if ((i3 & 8) != 0) {
            i2 = c4499gg2.d;
        }
        int i6 = i2;
        if ((i3 & 16) != 0) {
            num = c4499gg2.e;
        }
        Integer num2 = num;
        C1892Se2 c1892Se2 = c4499gg2.f;
        Set set = linkedHashSet;
        if ((i3 & 64) != 0) {
            set = c4499gg2.g;
        }
        c4499gg2.getClass();
        return new C4499gg2(i4, list2, i5, i6, num2, c1892Se2, set);
    }

    public final boolean b() {
        return this.e != null;
    }

    public final String c() {
        this.f.getClass();
        String strQ = AbstractC6552oM.Q(this.b, ",", null, null, null, 62);
        Object obj = this.e;
        if (obj == null) {
            obj = "-";
        }
        StringBuilder sb = new StringBuilder("snakes|v1|board=classic|n=");
        AbstractC0094Ax.s(this.a, "|pos=", strQ, "|turn=", sb);
        sb.append(this.c);
        sb.append("|sixes=");
        sb.append(this.d);
        sb.append("|winner=");
        sb.append(obj);
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(sb.toString().getBytes(SD.a));
        StringBuilder sb2 = new StringBuilder(16);
        int iE = 0;
        while (iE < 8) {
            byte b = bArrDigest[iE];
            sb2.append("0123456789abcdef".charAt((b & 255) >> 4));
            iE = AbstractC3708dj.e("0123456789abcdef", b & 15, sb2, iE, 1);
        }
        return sb2.toString();
    }

    public final int d(int i) {
        int i2;
        int i3 = 1;
        int i4 = this.a;
        if (1 <= i4) {
            while (true) {
                i2 = (i + i3) % i4;
                if (!this.g.contains(Integer.valueOf(i2)) || i2 == i) {
                    break;
                }
                if (i3 != i4) {
                    i3++;
                }
            }
            return i2;
        }
        return i;
    }

    public final C4499gg2 e(int i) {
        if (i >= 0 && i < this.a) {
            Integer numValueOf = Integer.valueOf(i);
            Set set = this.g;
            if (!set.contains(numValueOf)) {
                C4499gg2 c4499gg2A = a(this, null, 0, 0, null, B52.h(set, Integer.valueOf(i)), 63);
                return this.c == i ? a(c4499gg2A, null, c4499gg2A.d(i), 0, null, null, 115) : c4499gg2A;
            }
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4499gg2)) {
            return false;
        }
        C4499gg2 c4499gg2 = (C4499gg2) obj;
        return this.a == c4499gg2.a && AbstractC2894ag3.b(this.b, c4499gg2.b) && this.c == c4499gg2.c && this.d == c4499gg2.d && AbstractC2894ag3.b(this.e, c4499gg2.e) && AbstractC2894ag3.b(this.f, c4499gg2.f) && AbstractC2894ag3.b(this.g, c4499gg2.g);
    }

    public final int hashCode() {
        int iQ = AbstractC0707Gu0.q(this.d, AbstractC0707Gu0.q(this.c, AbstractC9355yo2.e(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
        Integer num = this.e;
        return this.g.hashCode() + ((this.f.hashCode() + ((iQ + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "SnakesState(players=" + this.a + ", pos=" + this.b + ", turn=" + this.c + ", sixes=" + this.d + ", winner=" + this.e + ", board=" + this.f + ", left=" + this.g + ")";
    }
}
