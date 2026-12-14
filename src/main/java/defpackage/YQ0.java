package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YQ0 {
    public final EnumC1651Pw1 a;
    public final int b;
    public final float c;

    public YQ0(EnumC1651Pw1 enumC1651Pw1, int i, float f) {
        this.a = enumC1651Pw1;
        this.b = i;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YQ0)) {
            return false;
        }
        YQ0 yq0 = (YQ0) obj;
        return this.a == yq0.a && this.b == yq0.b && Float.compare(this.c, yq0.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC0707Gu0.j(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LockUi(stage=");
        sb.append(this.a);
        sb.append(", hint=");
        switch (this.b) {
            case 1:
                str = "NO_FACE";
                break;
            case 2:
                str = "COME_CLOSER";
                break;
            case 3:
                str = "HOLD_STILL";
                break;
            case 4:
                str = "TURN_HEAD";
                break;
            case 5:
                str = "NOT_YOU";
                break;
            case 6:
                str = "DONE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", progress=");
        sb.append(this.c);
        sb.append(")");
        return sb.toString();
    }
}
