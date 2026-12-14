package defpackage;

/* JADX INFO: renamed from: kh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5571kh {
    public final int a;
    public final EnumC0523Fa0 b;

    public C5571kh(int i, EnumC0523Fa0 enumC0523Fa0) {
        this.a = i;
        this.b = enumC0523Fa0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5571kh)) {
            return false;
        }
        C5571kh c5571kh = (C5571kh) obj;
        return this.a == c5571kh.a && this.b == c5571kh.b;
    }

    public final int hashCode() {
        int iC = AbstractC0094Ax.C(this.a) * 31;
        EnumC0523Fa0 enumC0523Fa0 = this.b;
        return iC + (enumC0523Fa0 == null ? 0 : enumC0523Fa0.hashCode());
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Rule(kind=");
        int i = this.a;
        if (i == 1) {
            str = "LOCKED";
        } else if (i != 2) {
            str = i != 3 ? "null" : "NEVER";
        } else {
            str = "AREA";
        }
        sb.append(str);
        sb.append(", area=");
        sb.append(this.b);
        sb.append(")");
        return sb.toString();
    }
}
