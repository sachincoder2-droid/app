package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IO2 {
    public final List a;
    public final List b;
    public final List c;

    public IO2(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IO2)) {
            return false;
        }
        IO2 io2 = (IO2) obj;
        return AbstractC2894ag3.b(this.a, io2.a) && AbstractC2894ag3.b(this.b, io2.b) && AbstractC2894ag3.b(this.c, io2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Row(ids=");
        sb.append(this.a);
        sb.append(", descriptions=");
        sb.append(this.b);
        sb.append(", texts=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
