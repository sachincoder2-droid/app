package defpackage;

/* JADX INFO: renamed from: wW2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8738wW2 {
    public String a;
    public int b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8738wW2)) {
            return false;
        }
        C8738wW2 c8738wW2 = (C8738wW2) obj;
        return AbstractC2894ag3.b(this.a, c8738wW2.a) && this.b == c8738wW2.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("IdAndState(id=");
        sb.append(this.a);
        sb.append(", state=");
        switch (this.b) {
            case 1:
                str = "ENQUEUED";
                break;
            case 2:
                str = "RUNNING";
                break;
            case 3:
                str = "SUCCEEDED";
                break;
            case 4:
                str = "FAILED";
                break;
            case 5:
                str = "BLOCKED";
                break;
            case 6:
                str = "CANCELLED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }
}
