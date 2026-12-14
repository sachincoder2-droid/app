package defpackage;

/* JADX INFO: renamed from: xl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9072xl {
    public final int a;
    public final C9340yl b;

    public C9072xl(int i, C9340yl c9340yl) {
        if (i == 0) {
            throw new NullPointerException("Null type");
        }
        this.a = i;
        this.b = c9340yl;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C9072xl)) {
            return false;
        }
        C9072xl c9072xl = (C9072xl) obj;
        if (AbstractC0094Ax.a(this.a, c9072xl.a)) {
            C9340yl c9340yl = c9072xl.b;
            C9340yl c9340yl2 = this.b;
            if (c9340yl2 == null) {
                if (c9340yl == null) {
                    return true;
                }
            } else if (c9340yl2.equals(c9340yl)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iC = (AbstractC0094Ax.C(this.a) ^ 1000003) * 1000003;
        C9340yl c9340yl = this.b;
        return iC ^ (c9340yl == null ? 0 : c9340yl.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CameraState{type=");
        int i = this.a;
        if (i == 1) {
            str = "PENDING_OPEN";
        } else if (i == 2) {
            str = "OPENING";
        } else if (i == 3) {
            str = "OPEN";
        } else if (i != 4) {
            str = i != 5 ? "null" : "CLOSED";
        } else {
            str = "CLOSING";
        }
        sb.append(str);
        sb.append(", error=");
        sb.append(this.b);
        sb.append("}");
        return sb.toString();
    }
}
