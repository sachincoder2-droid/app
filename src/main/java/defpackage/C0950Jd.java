package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0950Jd implements CharSequence {
    public final String O;
    public final List P;
    public final List Q;
    public final List R;

    static {
        YJ1 yj1 = AbstractC4192fY1.a;
    }

    public C0950Jd(String str, List list, List list2, List list3) {
        this.O = str;
        this.P = list;
        this.Q = list2;
        this.R = list3;
        if (list2 != null) {
            List listK0 = AbstractC6552oM.k0(list2, new C8751wa(7));
            int size = listK0.size();
            int i = -1;
            int i2 = 0;
            while (i2 < size) {
                C0846Id c0846Id = (C0846Id) listK0.get(i2);
                if (c0846Id.b < i) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length = this.O.length();
                int i3 = c0846Id.c;
                if (i3 > length) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + c0846Id.b + ", " + i3 + ") is out of boundary").toString());
                }
                i2++;
                i = i3;
            }
        }
    }

    public final List a(int i) {
        List list = this.R;
        if (list == null) {
            return Q50.O;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            C0846Id c0846Id = (C0846Id) obj;
            if ((c0846Id.a instanceof NN0) && AbstractC1054Kd.c(0, i, c0846Id.b, c0846Id.c)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List b() {
        List list = this.P;
        return list == null ? Q50.O : list;
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C0950Jd subSequence(int i, int i2) {
        if (i <= i2) {
            String str = this.O;
            return (i == 0 && i2 == str.length()) ? this : new C0950Jd(str.substring(i, i2), AbstractC1054Kd.a(this.P, i, i2), AbstractC1054Kd.a(this.Q, i, i2), AbstractC1054Kd.a(this.R, i, i2));
        }
        throw new IllegalArgumentException(("start (" + i + ") should be less or equal to end (" + i2 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.O.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0950Jd)) {
            return false;
        }
        C0950Jd c0950Jd = (C0950Jd) obj;
        return AbstractC2894ag3.b(this.O, c0950Jd.O) && AbstractC2894ag3.b(this.P, c0950Jd.P) && AbstractC2894ag3.b(this.Q, c0950Jd.Q) && AbstractC2894ag3.b(this.R, c0950Jd.R);
    }

    public final int hashCode() {
        int iHashCode = this.O.hashCode() * 31;
        List list = this.P;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.Q;
        int iHashCode3 = (iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.R;
        return iHashCode3 + (list3 != null ? list3.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.O.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.O;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0950Jd(int i, String str, ArrayList arrayList) {
        List list = (i & 2) != 0 ? Q50.O : arrayList;
        this(str, list.isEmpty() ? null : list, null, null);
    }
}
