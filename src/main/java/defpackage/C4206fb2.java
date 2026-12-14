package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: fb2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4206fb2 implements InterfaceC5276jb2 {
    public final C6352nc1 a;
    public final long b;
    public final List c;
    public final boolean d;
    public final String e;

    public C4206fb2(C6352nc1 c6352nc1, long j, ArrayList arrayList, boolean z, String str) {
        this.a = c6352nc1;
        this.b = j;
        this.c = arrayList;
        this.d = z;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4206fb2)) {
            return false;
        }
        C4206fb2 c4206fb2 = (C4206fb2) obj;
        return AbstractC2894ag3.b(this.a, c4206fb2.a) && this.b == c4206fb2.b && AbstractC2894ag3.b(this.c, c4206fb2.c) && this.d == c4206fb2.d && AbstractC2894ag3.b(this.e, c4206fb2.e);
    }

    public final int hashCode() {
        int iB = PU1.b(this.b, this.a.hashCode() * 31, 31);
        List list = this.c;
        return this.e.hashCode() + AbstractC7055qD2.i((iB + (list == null ? 0 : list.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Loaded(plan=");
        sb.append(this.a);
        sb.append(", expiresAtMs=");
        sb.append(this.b);
        sb.append(", sites=");
        sb.append(this.c);
        sb.append(", blocked=");
        sb.append(this.d);
        sb.append(", blockedReason=");
        return NK.h(sb, this.e, ")");
    }
}
