package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class V53 {
    public static final long[] a = {2000, 5000, 15000, 60000};

    public static String c(long j) {
        double d = j / 1.0E9d;
        if (d >= 100.0d) {
            return String.format(Locale.US, "%.0f GB", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        }
        return d >= 1.0d ? String.format(Locale.US, "%.1f GB", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)) : String.format(Locale.US, "%d MB", Arrays.copyOf(new Object[]{Long.valueOf(j / 1000000)}, 1));
    }

    public static final long d(long j, long j2) {
        int iC;
        int iE = SA2.e(j);
        int iD = SA2.d(j);
        if (SA2.e(j2) >= SA2.d(j) || SA2.e(j) >= SA2.d(j2)) {
            if (iD > SA2.e(j2)) {
                iE -= SA2.c(j2);
                iC = SA2.c(j2);
                iD -= iC;
            }
        } else if (SA2.e(j2) > SA2.e(j) || SA2.d(j) > SA2.d(j2)) {
            if (SA2.e(j) > SA2.e(j2) || SA2.d(j2) > SA2.d(j)) {
                int iE2 = SA2.e(j2);
                if (iE >= SA2.d(j2) || iE2 > iE) {
                    iD = SA2.e(j2);
                } else {
                    iE = SA2.e(j2);
                    iC = SA2.c(j2);
                }
            } else {
                iC = SA2.c(j2);
            }
            iD -= iC;
        } else {
            iE = SA2.e(j2);
            iD = iE;
        }
        return Pa3.b(iE, iD);
    }

    public abstract boolean a(HM1 hm1);

    public abstract Object b(HM1 hm1);
}
