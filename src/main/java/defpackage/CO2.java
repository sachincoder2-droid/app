package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CO2 extends GO2 {
    public final int a;

    public CO2(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CO2) && this.a == ((CO2) obj).a;
    }

    public final int hashCode() {
        return AbstractC0094Ax.C(this.a);
    }

    public final String toString() {
        return "FollowUp(via=" + AbstractC7055qD2.w(this.a) + ")";
    }
}
