package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VR1 extends AbstractC5838lg3 {
    public final String a;
    public final int b;

    public VR1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VR1)) {
            return false;
        }
        VR1 vr1 = (VR1) obj;
        return AbstractC2894ag3.b(this.a, vr1.a) && this.b == vr1.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Rejected(word=");
        sb.append(this.a);
        sb.append(", http=");
        return AbstractC3708dj.l(sb, this.b, ")");
    }
}
