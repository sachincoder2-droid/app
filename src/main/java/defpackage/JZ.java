package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JZ extends MZ {
    public final int a;

    public JZ(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof JZ) && this.a == ((JZ) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LeftAlone(why=");
        int i = this.a;
        if (i == 1) {
            str = "HE_SAID_NO";
        } else if (i == 2) {
            str = "SETTING_OFF";
        } else if (i == 3) {
            str = "HEADSET";
        } else if (i != 4) {
            str = i != 5 ? "null" : "CALL_ENDED";
        } else {
            str = "NOT_CONNECTED";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
