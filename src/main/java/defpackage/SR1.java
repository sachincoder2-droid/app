package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SR1 extends AbstractC5570kg3 {
    public final String a;
    public final int b;

    public SR1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SR1)) {
            return false;
        }
        SR1 sr1 = (SR1) obj;
        return AbstractC2894ag3.b(this.a, sr1.a) && this.b == sr1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Unreachable(cause=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
