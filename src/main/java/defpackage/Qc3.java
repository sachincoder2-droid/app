package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class Qc3 {
    public final String a = "vision-common";
    public final boolean b = true;
    public final int c = 1;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Qc3) {
            Qc3 qc3 = (Qc3) obj;
            if (this.a.equals(qc3.a) && this.b == qc3.b && this.c == qc3.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb.append(this.a);
        sb.append(", enableFirelog=");
        sb.append(this.b);
        sb.append(", firelogEventType=");
        return AbstractC3708dj.l(sb, this.c, "}");
    }
}
