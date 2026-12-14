package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* JADX INFO: renamed from: uQ2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8178uQ2 {
    public static volatile List a = Q50.O;

    public static String a(String str, C7910tQ2 c7910tQ2, long j) {
        long j2 = j - c7910tQ2.a;
        String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7910tQ2.e)}, 1));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(j2);
        sb.append("ms after a ");
        sb.append(c7910tQ2.b);
        sb.append(" near-miss (streak=");
        sb.append(c7910tQ2.c);
        sb.append("/");
        AbstractC0094Ax.s(c7910tQ2.d, " peak=", str2, " why=", sb);
        return NK.h(sb, c7910tQ2.f, ")");
    }

    public static void b(float f, int i, int i2, long j, String str, String str2) {
        if (i < Math.max(1, i2 - 1) || f < 0.7f) {
            return;
        }
        a = AbstractC6552oM.m0(4, AbstractC6552oM.d0(new C7910tQ2(f, i, i2, j, str, str2), a));
    }

    public static C7910tQ2 c(List list, long j, long j2, long j3) {
        Object objPrevious;
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            objPrevious = listIterator.previous();
            long j4 = j - ((C7910tQ2) objPrevious).a;
            if (j3 <= j4 && j4 <= j2) {
                return (C7910tQ2) objPrevious;
            }
        }
        objPrevious = null;
        return (C7910tQ2) objPrevious;
    }
}
