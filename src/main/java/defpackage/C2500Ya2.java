package defpackage;

import java.util.List;

/* JADX INFO: renamed from: Ya2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2500Ya2 implements InterfaceC2604Za2 {
    public final String a;
    public final List b;
    public final String c;

    public C2500Ya2(String str, String str2, List list) {
        this.a = str;
        this.b = list;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2500Ya2)) {
            return false;
        }
        C2500Ya2 c2500Ya2 = (C2500Ya2) obj;
        return AbstractC2894ag3.b(this.a, c2500Ya2.a) && AbstractC2894ag3.b(this.b, c2500Ya2.b) && AbstractC2894ag3.b(this.c, c2500Ya2.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC9355yo2.e(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rows(collection=");
        sb.append(this.a);
        sb.append(", rows=");
        sb.append(this.b);
        sb.append(", next=");
        return NK.h(sb, this.c, ")");
    }
}
