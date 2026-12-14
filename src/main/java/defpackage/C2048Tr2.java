package defpackage;

/* JADX INFO: renamed from: Tr2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2048Tr2 implements Comparable {
    public final int O;
    public final int P;
    public final String Q;
    public final String R;

    public C2048Tr2(int i, int i2, String str, String str2) {
        this.O = i;
        this.P = i2;
        this.Q = str;
        this.R = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C2048Tr2 c2048Tr2 = (C2048Tr2) obj;
        int i = this.O - c2048Tr2.O;
        return i == 0 ? this.P - c2048Tr2.P : i;
    }
}
