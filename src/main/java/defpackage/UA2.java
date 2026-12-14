package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UA2 {
    public final long a;
    public final long b;

    public UA2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UA2)) {
            return false;
        }
        UA2 ua2 = (UA2) obj;
        return C8427vM.c(this.a, ua2.a) && C8427vM.c(this.b, ua2.b);
    }

    public final int hashCode() {
        int i = C8427vM.i;
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC2951au1.h(this.a, ", selectionBackgroundColor=", sb);
        sb.append((Object) C8427vM.i(this.b));
        sb.append(')');
        return sb.toString();
    }
}
