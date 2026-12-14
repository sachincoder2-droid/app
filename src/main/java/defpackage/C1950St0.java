package defpackage;

/* JADX INFO: renamed from: St0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1950St0 implements InterfaceC2158Ut0 {
    public final int a;

    public C1950St0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1950St0) && this.a == ((C1950St0) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Failed(why=");
        int i = this.a;
        if (i == 1) {
            str = "PHONE_OFFLINE";
        } else if (i == 2) {
            str = "DEVICE_OFFLINE";
        } else if (i == 3) {
            str = "NO_REPLY";
        } else if (i != 4) {
            str = i != 5 ? "null" : "DENIED";
        } else {
            str = "REFUSED";
        }
        sb.append(str);
        sb.append(")");
        return sb.toString();
    }
}
