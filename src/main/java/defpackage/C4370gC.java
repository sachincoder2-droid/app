package defpackage;

/* JADX INFO: renamed from: gC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4370gC extends AbstractC4638hC {
    public final int a;

    public C4370gC(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4370gC) && this.a == ((C4370gC) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Refused(why=");
        int i = this.a;
        if (i == 1) {
            str = "GAME_OVER";
        } else if (i == 2) {
            str = "NOT_YOUR_TURN";
        } else if (i != 3) {
            str = i != 4 ? "null" : "STRIKER_ON_COIN";
        } else {
            str = "BAD_SHOT";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
