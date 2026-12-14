package defpackage;

/* JADX INFO: renamed from: jI2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5199jI2 extends Exception {
    public final int O;
    public final String P;

    /* JADX WARN: Illegal instructions before constructor call */
    public C5199jI2(String str, int i, String str2) {
        if (str2 == null) {
            switch (i) {
                case 1:
                    str2 = "OFFLINE";
                    break;
                case 2:
                    str2 = "EXPIRED";
                    break;
                case 3:
                    str2 = "CORRUPT";
                    break;
                case 4:
                    str2 = "NOT_OURS";
                    break;
                case 5:
                    str2 = "UNVERIFIED";
                    break;
                case 6:
                    str2 = "NO_SPACE";
                    break;
                case 7:
                    str2 = "CANCELLED";
                    break;
                case 8:
                    str2 = "INSTALLER";
                    break;
                case 9:
                    str2 = "UNKNOWN";
                    break;
                default:
                    throw null;
            }
        }
        super(str2);
        this.O = i;
        this.P = str;
    }
}
