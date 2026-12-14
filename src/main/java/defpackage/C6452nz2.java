package defpackage;

import java.util.List;

/* JADX INFO: renamed from: nz2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6452nz2 extends Q93 {
    public final List a;
    public final EnumC7256qz2 b;
    public final Integer c;

    public C6452nz2(List list, EnumC7256qz2 enumC7256qz2, Integer num) {
        this.a = list;
        this.b = enumC7256qz2;
        this.c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6452nz2)) {
            return false;
        }
        C6452nz2 c6452nz2 = (C6452nz2) obj;
        return AbstractC2894ag3.b(this.a, c6452nz2.a) && this.b == c6452nz2.b && AbstractC2894ag3.b(this.c, c6452nz2.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Integer num = this.c;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Alive(pids=" + this.a + ", port=" + this.b + ", shellExit=" + this.c + ")";
    }
}
