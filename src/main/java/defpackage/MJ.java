package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MJ {
    public final int a;
    public final String b;

    public MJ(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MJ)) {
            return false;
        }
        MJ mj = (MJ) obj;
        return this.a == mj.a && AbstractC2894ag3.b(this.b, mj.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Anchor(line=");
        sb.append(this.a);
        sb.append(", label=");
        return NK.h(sb, this.b, ")");
    }
}
