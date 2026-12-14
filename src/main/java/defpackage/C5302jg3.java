package defpackage;

/* JADX INFO: renamed from: jg3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5302jg3 {
    public final String a = "common";
    public final boolean b = true;
    public final int c = 1;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C5302jg3) {
            C5302jg3 c5302jg3 = (C5302jg3) obj;
            if (this.a.equals(c5302jg3.a) && this.b == c5302jg3.b && this.c == c5302jg3.c) {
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
