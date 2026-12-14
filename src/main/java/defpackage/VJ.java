package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VJ implements WJ {
    public final String a;
    public final String b;
    public final int c;

    public VJ(String str, int i, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VJ)) {
            return false;
        }
        VJ vj = (VJ) obj;
        return AbstractC2894ag3.b(this.a, vj.a) && AbstractC2894ag3.b(this.b, vj.b) && this.c == vj.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + AbstractC9355yo2.d(this.a.hashCode() * 31, this.b, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Write(path=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", parts=");
        return AbstractC3708dj.l(sb, this.c, ")");
    }
}
