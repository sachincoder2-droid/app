package defpackage;

/* JADX INFO: renamed from: bC0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3033bC0 {
    public int a;

    public C3033bC0(int i) {
        this.a = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IntRef(element = ");
        sb.append(this.a);
        sb.append(")@");
        int iHashCode = hashCode();
        Qg3.g(16);
        sb.append(Integer.toString(iHashCode, 16));
        return sb.toString();
    }
}
