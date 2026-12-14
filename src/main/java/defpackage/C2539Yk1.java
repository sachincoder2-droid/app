package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: Yk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2539Yk1 extends AbstractC2643Zk1 {
    public final String a;
    public final String b;
    public final List c;
    public final List d;

    public C2539Yk1(String str, String str2, List list, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2539Yk1)) {
            return false;
        }
        C2539Yk1 c2539Yk1 = (C2539Yk1) obj;
        return AbstractC2894ag3.b(this.a, c2539Yk1.a) && AbstractC2894ag3.b(this.b, c2539Yk1.b) && AbstractC2894ag3.b(this.c, c2539Yk1.c) && AbstractC2894ag3.b(this.d, c2539Yk1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC9355yo2.e(this.c, AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Valid(json=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", steps=");
        sb.append(this.c);
        sb.append(", repairs=");
        return AbstractC3708dj.m(sb, this.d, ")");
    }
}
