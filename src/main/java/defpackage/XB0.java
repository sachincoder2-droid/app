package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class XB0 implements Iterable, TE0 {
    public final int O;
    public final int P;
    public final int Q;

    public XB0(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.O = i;
        this.P = AbstractC3157bf3.e(i, i2, i3);
        this.Q = i3;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final YB0 iterator() {
        return new YB0(this.O, this.P, this.Q);
    }

    public boolean equals(Object obj) {
        if (obj instanceof XB0) {
            if (!isEmpty() || !((XB0) obj).isEmpty()) {
                XB0 xb0 = (XB0) obj;
                if (this.O != xb0.O || this.P != xb0.P || this.Q != xb0.Q) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.O * 31) + this.P) * 31) + this.Q;
    }

    public boolean isEmpty() {
        int i = this.Q;
        int i2 = this.P;
        int i3 = this.O;
        if (i > 0) {
            if (i3 <= i2) {
                return false;
            }
        } else if (i3 >= i2) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        int i = this.P;
        int i2 = this.O;
        int i3 = this.Q;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
