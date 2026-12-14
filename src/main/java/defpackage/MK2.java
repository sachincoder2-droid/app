package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MK2 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public MK2(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MK2)) {
            return false;
        }
        MK2 mk2 = (MK2) obj;
        return AbstractC2894ag3.b(this.a, mk2.a) && this.b == mk2.b && this.c == mk2.c && AbstractC2894ag3.b(this.d, mk2.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC0707Gu0.q(this.c, AbstractC0707Gu0.q(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Vibe(emoji=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", sub=");
        sb.append(this.c);
        sb.append(", command=");
        return NK.h(sb, this.d, ")");
    }
}
