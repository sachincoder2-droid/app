package defpackage;

/* JADX INFO: renamed from: zi3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9599zi3 {
    public final String a;
    public final boolean b;
    public final int c;

    public C9599zi3(String str, int i, boolean z) {
        this.a = str;
        this.b = z;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C9599zi3) {
            C9599zi3 c9599zi3 = (C9599zi3) obj;
            if (this.a.equals(c9599zi3.a) && this.b == c9599zi3.b && this.c == c9599zi3.c) {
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
