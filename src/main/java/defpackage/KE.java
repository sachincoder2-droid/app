package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class KE extends AbstractC3702dh3 {
    public final int a;
    public final int b;

    public KE(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KE)) {
            return false;
        }
        KE ke = (KE) obj;
        return this.a == ke.a && this.b == ke.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Running(done=");
        sb.append(this.a);
        sb.append(", total=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
