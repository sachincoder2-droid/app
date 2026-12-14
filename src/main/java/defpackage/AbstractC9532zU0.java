package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: zU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9532zU0 {
    public static volatile ScheduledExecutorServiceC8017tp0 a;
    public static final C8770wd3 b = new C8770wd3(20);

    public static int a(int i, int i2, String str, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static List b(C2878ad2 c2878ad2, int i, C2878ad2 c2878ad3, boolean z, boolean z2, boolean z3) {
        List list;
        boolean zD;
        int i2;
        int iQ = c2878ad2.q(i);
        int i3 = i + iQ;
        int iF = c2878ad2.f(c2878ad2.p(i), c2878ad2.b);
        int iF2 = c2878ad2.f(c2878ad2.p(i3), c2878ad2.b);
        int i4 = iF2 - iF;
        boolean z4 = i >= 0 && (c2878ad2.b[(c2878ad2.p(i) * 5) + 1] & 201326592) != 0;
        c2878ad3.s(iQ);
        c2878ad3.t(i4, c2878ad3.t);
        if (c2878ad2.g < i3) {
            c2878ad2.w(i3);
        }
        if (c2878ad2.k < iF2) {
            c2878ad2.x(iF2, i3);
        }
        int[] iArr = c2878ad3.b;
        int i5 = c2878ad3.t;
        int i6 = i5 * 5;
        AbstractC0450Ei.l(i6, i * 5, i3 * 5, c2878ad2.b, iArr);
        Object[] objArr = c2878ad3.c;
        int i7 = c2878ad3.i;
        AbstractC0450Ei.n(c2878ad2.c, objArr, i7, iF, iF2);
        int i8 = c2878ad3.v;
        iArr[i6 + 2] = i8;
        int i9 = i5 - i;
        int i10 = i5 + iQ;
        int iF3 = i7 - c2878ad3.f(i5, iArr);
        int i11 = c2878ad3.m;
        int i12 = c2878ad3.l;
        int length = objArr.length;
        boolean z5 = z4;
        int i13 = i11;
        int i14 = i5;
        while (i14 < i10) {
            if (i14 != i5) {
                int i15 = (i14 * 5) + 2;
                iArr[i15] = iArr[i15] + i9;
            }
            int i16 = i10;
            iArr[(i14 * 5) + 4] = C2878ad2.h(c2878ad3.f(i14, iArr) + iF3, i13 < i14 ? 0 : c2878ad3.k, i12, length);
            if (i14 == i13) {
                i13++;
            }
            i14++;
            i5 = i5;
            i10 = i16;
        }
        int i17 = i5;
        int i18 = i10;
        c2878ad3.m = i13;
        int iW = AbstractC9264yU0.w(i, c2878ad2.n(), c2878ad2.d);
        int iW2 = AbstractC9264yU0.w(i3, c2878ad2.n(), c2878ad2.d);
        if (iW < iW2) {
            ArrayList arrayList = c2878ad2.d;
            ArrayList arrayList2 = new ArrayList(iW2 - iW);
            for (int i19 = iW; i19 < iW2; i19++) {
                C5695l9 c5695l9 = (C5695l9) arrayList.get(i19);
                c5695l9.a += i9;
                arrayList2.add(c5695l9);
            }
            c2878ad3.d.addAll(AbstractC9264yU0.w(c2878ad3.t, c2878ad3.n(), c2878ad3.d), arrayList2);
            arrayList.subList(iW, iW2).clear();
            list = arrayList2;
        } else {
            list = Q50.O;
        }
        if (!list.isEmpty()) {
            HashMap map = c2878ad2.e;
            HashMap map2 = c2878ad3.e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i20 = 0; i20 < size; i20++) {
                }
            }
        }
        int i21 = c2878ad3.v;
        c2878ad3.J(i8);
        int iZ = c2878ad2.z(i, c2878ad2.b);
        if (!z3) {
            i2 = 1;
            zD = false;
        } else if (z) {
            boolean z6 = iZ >= 0;
            if (z6) {
                c2878ad2.K();
                c2878ad2.a(iZ - c2878ad2.t);
                c2878ad2.K();
            }
            c2878ad2.a(i - c2878ad2.t);
            boolean zC = c2878ad2.C();
            if (z6) {
                c2878ad2.G();
                c2878ad2.i();
                c2878ad2.G();
                c2878ad2.i();
            }
            zD = zC;
            i2 = 1;
        } else {
            zD = c2878ad2.D(i, iQ);
            i2 = 1;
            c2878ad2.E(iF, i4, i - 1);
        }
        if (!(!zD)) {
            AbstractC5255jW2.c("Unexpectedly removed anchors");
            throw null;
        }
        c2878ad3.o += AbstractC9264yU0.v(i17, iArr) ? i2 : AbstractC9264yU0.x(i17, iArr);
        if (z2) {
            c2878ad3.t = i18;
            c2878ad3.i = i7 + i4;
        }
        if (z5) {
            c2878ad3.P(i8);
        }
        return list;
    }

    public static void c(int i, Context context, String str, String str2) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        notificationManager.createNotificationChannel(new NotificationChannel("maya_marketing", AbstractC8765wc3.h(context, R.string.system_channel_marketing, new Object[0]), 3));
        PendingIntent activity = PendingIntent.getActivity(context, i, new Intent(context, (Class<?>) MainActivity.class).addFlags(335544320), 201326592);
        try {
            C0892Io1 c0892Io1 = new C0892Io1(context, "maya_marketing");
            c0892Io1.B.icon = android.R.drawable.ic_menu_agenda;
            c0892Io1.e = C0892Io1.c(str);
            c0892Io1.f = C0892Io1.c(str2);
            C0684Go1 c0684Go1 = new C0684Go1();
            c0684Go1.P = C0892Io1.c(str2);
            c0892Io1.e(c0684Go1);
            c0892Io1.d(16, true);
            c0892Io1.g = activity;
            AbstractC3672db3.e(context, c0892Io1, "maya_marketing");
            notificationManager.notify(i, c0892Io1.b());
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0082  */
    public static long d(int i, String str) {
        int iA = a(0, i, str, false);
        Matcher matcher = C6852pU.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iL = -1;
        int i5 = -1;
        int i6 = -1;
        while (iA < i) {
            int iA2 = a(iA + 1, i, str, true);
            matcher.region(iA, iA2);
            if (i3 == -1 && matcher.usePattern(C6852pU.m).matches()) {
                i3 = Integer.parseInt(matcher.group(1));
                i5 = Integer.parseInt(matcher.group(2));
                i6 = Integer.parseInt(matcher.group(3));
            } else if (i4 == -1 && matcher.usePattern(C6852pU.l).matches()) {
                i4 = Integer.parseInt(matcher.group(1));
            } else if (iL == -1) {
                Pattern pattern = C6852pU.k;
                if (matcher.usePattern(pattern).matches()) {
                    iL = AbstractC5868ln2.L(pattern.pattern(), matcher.group(1).toLowerCase(Locale.US), 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(C6852pU.j).matches()) {
                    i2 = Integer.parseInt(matcher.group(1));
                }
            } else if (i2 != -1) {
            }
            iA = a(iA2 + 1, i, str, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (iL == -1) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (1 > i4 || i4 >= 32) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i5 < 0 || i5 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (i6 < 0 || i6 >= 60) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(AbstractC5471kJ2.e);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iL - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }
}
