package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class QD extends OD {
    static {
        new QD((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof QD) {
            char c = this.O;
            char c2 = this.P;
            if (AbstractC2894ag3.c(c, c2) > 0) {
                QD qd = (QD) obj;
                if (AbstractC2894ag3.c(qd.O, qd.P) <= 0) {
                }
                return true;
            }
            QD qd2 = (QD) obj;
            if (c == qd2.O && c2 == qd2.P) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        char c = this.O;
        char c2 = this.P;
        if (AbstractC2894ag3.c(c, c2) > 0) {
            return -1;
        }
        return (c * 31) + c2;
    }

    public final String toString() {
        return this.O + ".." + this.P;
    }
}
