package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GT0 {
    public final int a;
    public final int b;

    public GT0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GT0)) {
            return false;
        }
        GT0 gt0 = (GT0) obj;
        return this.a == gt0.a && this.b == gt0.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LudoStats(played=");
        sb.append(this.a);
        sb.append(", won=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
