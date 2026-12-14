package defpackage;

/* JADX INFO: renamed from: kF0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5453kF0 {
    public final EnumC5721lF0 a;
    public final int b;
    public final String c;

    public C5453kF0(EnumC5721lF0 enumC5721lF0, int i, String str) {
        this.a = enumC5721lF0;
        this.b = i;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5453kF0)) {
            return false;
        }
        C5453kF0 c5453kF0 = (C5453kF0) obj;
        return this.a == c5453kF0.a && this.b == c5453kF0.b && AbstractC2894ag3.b(this.c, c5453kF0.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Advice(outcome=");
        sb.append(this.a);
        sb.append(", tone=");
        int i = this.b;
        if (i == 1) {
            str = "GOOD";
        } else if (i != 2) {
            str = i != 3 ? "null" : "WAIT";
        } else {
            str = "BAD";
        }
        sb.append(str);
        sb.append(", message=");
        return NK.h(sb, this.c, ")");
    }
}
