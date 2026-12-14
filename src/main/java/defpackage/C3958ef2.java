package defpackage;

/* JADX INFO: renamed from: ef2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3958ef2 extends AbstractC4226ff2 {
    public final int a;

    public C3958ef2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3958ef2) && this.a == ((C3958ef2) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        if (i == 1) {
            str = "NO_GAME";
        } else if (i != 2) {
            str = i != 3 ? "null" : "GAME_OVER";
        } else {
            str = "NOT_YOUR_TURN";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
