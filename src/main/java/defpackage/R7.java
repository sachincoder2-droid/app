package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class R7 extends S7 {
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    public R7(String str, ArrayList arrayList, String str2, String str3) {
        this.a = str;
        this.b = arrayList;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7)) {
            return false;
        }
        R7 r7 = (R7) obj;
        return AbstractC2894ag3.b(this.a, r7.a) && AbstractC2894ag3.b(this.b, r7.b) && AbstractC2894ag3.b(this.c, r7.c) && AbstractC2894ag3.b(this.d, r7.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.d(AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Reply(text=");
        sb.append(this.a);
        sb.append(", calls=");
        sb.append(this.b);
        sb.append(", finish=");
        sb.append(this.c);
        sb.append(", served=");
        return NK.h(sb, this.d, ")");
    }
}
