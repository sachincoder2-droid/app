package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class MZ1 {
    public final C2493Xz a;
    public final int b;

    public MZ1(C2493Xz c2493Xz, int i) {
        this.a = c2493Xz;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MZ1)) {
            return false;
        }
        MZ1 mz1 = (MZ1) obj;
        return AbstractC2894ag3.b(this.a, mz1.a) && this.b == mz1.b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("ScoredCandidate(candidate=");
        sb.append(this.a);
        sb.append(", tier=");
        switch (this.b) {
            case 1:
                str = "EXACT_TEXT";
                break;
            case 2:
                str = "EXACT_DESC";
                break;
            case 3:
                str = "PREFIX_TEXT";
                break;
            case 4:
                str = "PREFIX_DESC";
                break;
            case 5:
                str = "CONTAINS_TEXT";
                break;
            case 6:
                str = "CONTAINS_DESC";
                break;
            case 7:
                str = "NONE";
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
