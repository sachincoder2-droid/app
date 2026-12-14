package defpackage;

/* JADX INFO: renamed from: cg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3428cg2 extends A03 {
    public final int b;

    public C3428cg2(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3428cg2) && this.b == ((C3428cg2) obj).b;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.b);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.b;
        if (i == 1) {
            str = "GAME_OVER";
        } else if (i != 2) {
            str = i != 3 ? "null" : "WRONG_SEAT";
        } else {
            str = "NOT_A_DIE";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
