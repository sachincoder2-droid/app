package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MK0 {
    public final int a;
    public final int b;
    public final List c;

    public MK0(int i, int i2, ArrayList arrayList) {
        this.a = i;
        this.b = i2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MK0)) {
            return false;
        }
        MK0 mk0 = (MK0) obj;
        return this.a == mk0.a && this.b == mk0.b && AbstractC2894ag3.b(this.c, mk0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.j(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Scored(points=");
        sb.append(this.a);
        sb.append(", band=");
        int i = this.b;
        if (i == 1) {
            str = "HIGH";
        } else if (i != 2) {
            str = i != 3 ? "null" : "LOW";
        } else {
            str = "MEDIUM";
        }
        sb.append(str);
        sb.append(", reasons=");
        return AbstractC3708dj.m(sb, this.c, ")");
    }
}
