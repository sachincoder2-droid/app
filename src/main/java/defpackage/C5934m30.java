package defpackage;

import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: renamed from: m30, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5934m30 {
    public static final List a = AbstractC6820pM.i(0, 2, 5);

    public static long a(long j, int i, List list, long j2) {
        TimeZone timeZone = TimeZone.getDefault();
        Integer num = (Integer) AbstractC6552oM.L(i, list);
        if (num == null) {
            return 0L;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return Math.max(j, j2);
        }
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j);
        calendar.add(6, iIntValue);
        calendar.set(11, 10);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return Math.max(calendar.getTimeInMillis(), j2);
    }
}
