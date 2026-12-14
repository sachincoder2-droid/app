package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: rz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7523rz2 {
    public final Integer a;
    public final boolean b;
    public final boolean c;
    public final List d;
    public final EnumC7256qz2 e;
    public final boolean f;
    public final String g;

    public C7523rz2(Integer num, boolean z, boolean z2, ArrayList arrayList, EnumC7256qz2 enumC7256qz2, boolean z3, String str) {
        this.a = num;
        this.b = z;
        this.c = z2;
        this.d = arrayList;
        this.e = enumC7256qz2;
        this.f = z3;
        this.g = str;
    }

    public final List a() {
        return AbstractC6552oM.C(AbstractC6552oM.c0(this.d, AbstractC6820pM.j(this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7523rz2)) {
            return false;
        }
        C7523rz2 c7523rz2 = (C7523rz2) obj;
        return AbstractC2894ag3.b(this.a, c7523rz2.a) && this.b == c7523rz2.b && this.c == c7523rz2.c && AbstractC2894ag3.b(this.d, c7523rz2.d) && this.e == c7523rz2.e && this.f == c7523rz2.f && AbstractC2894ag3.b(this.g, c7523rz2.g);
    }

    public final int hashCode() {
        Integer num = this.a;
        return this.g.hashCode() + AbstractC7055qD2.i((this.e.hashCode() + AbstractC9355yo2.e(this.d, AbstractC7055qD2.i(AbstractC7055qD2.i((num == null ? 0 : num.hashCode()) * 31, 31, this.b), 31, this.c), 31)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Report(shell=");
        sb.append(this.a);
        sb.append(", started=");
        sb.append(this.b);
        sb.append(", seen=");
        sb.append(this.c);
        sb.append(", marked=");
        sb.append(this.d);
        sb.append(", port=");
        sb.append(this.e);
        sb.append(", scanOk=");
        sb.append(this.f);
        sb.append(", log=");
        return NK.h(sb, this.g, ")");
    }
}
