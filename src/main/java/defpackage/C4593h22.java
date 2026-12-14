package defpackage;

/* JADX INFO: renamed from: h22, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4593h22 {
    public final int a;
    public final int b;
    public final String c;

    public C4593h22(int i, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4593h22)) {
            return false;
        }
        C4593h22 c4593h22 = (C4593h22) obj;
        return this.a == c4593h22.a && this.b == c4593h22.b && AbstractC2894ag3.b(this.c, c4593h22.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + AbstractC0707Gu0.q(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Edit(start=");
        sb.append(this.a);
        sb.append(", end=");
        sb.append(this.b);
        sb.append(", replacement=");
        return NK.h(sb, this.c, ")");
    }
}
