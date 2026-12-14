package defpackage;

/* JADX INFO: renamed from: Ak, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0042Ak extends AbstractC4480gc3 {
    public final int b;

    public C0042Ak(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0042Ak) && this.b == ((C0042Ak) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Fallback(why=");
        switch (this.b) {
            case 1:
                str = "OFFLINE";
                break;
            case 2:
                str = "NO_MODEL";
                break;
            case 3:
                str = "TIMEOUT";
                break;
            case 4:
                str = "FAILED";
                break;
            case 5:
                str = "EMPTY";
                break;
            case 6:
                str = "REFUSED";
                break;
            case 7:
                str = "UNSAFE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
