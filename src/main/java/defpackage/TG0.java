package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class TG0 {
    public final int a;
    public final long b;
    public final boolean c;

    public TG0(int i, long j, boolean z) {
        this.a = i;
        this.b = j;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TG0)) {
            return false;
        }
        TG0 tg0 = (TG0) obj;
        return this.a == tg0.a && this.b == tg0.b && this.c == tg0.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + PU1.b(this.b, AbstractC0094Ax.C(this.a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Cut(via=");
        switch (this.a) {
            case 1:
                str = "AUTO";
                break;
            case 2:
                str = "TAP";
                break;
            case 3:
                str = "WAKE";
                break;
            case 4:
                str = "BUTTON";
                break;
            case 5:
                str = "ASSIST";
                break;
            case 6:
                str = "OTHER";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", sinceKillMs=");
        sb.append(this.b);
        sb.append(", minorLocked=");
        return PU1.e(sb, this.c, ")");
    }
}
