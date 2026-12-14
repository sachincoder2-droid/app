package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class IL1 {
    public final String a;
    public final String b;

    public IL1(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IL1)) {
            return false;
        }
        IL1 il1 = (IL1) obj;
        return AbstractC2894ag3.b(this.a, il1.a) && AbstractC2894ag3.b(this.b, il1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Found(key=");
        sb.append(this.a);
        sb.append(", value=");
        return NK.h(sb, this.b, ")");
    }
}
