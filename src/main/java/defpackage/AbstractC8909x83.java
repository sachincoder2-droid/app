package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.scheduled.TaskAlarmReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.time.ZoneId;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: x83, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8909x83 {
    public static final boolean a(Object obj, Object obj2) {
        return obj.getClass() == obj2.getClass();
    }

    public static void b(Context context, C7409rZ1 c7409rZ1, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        long j2 = Reader.READ_DONE;
        long j3 = c7409rZ1.a;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (j3 % j2), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j3), 201326592);
        try {
            alarmManager.setAlarmClock(new AlarmManager.AlarmClockInfo(j, PendingIntent.getActivity(context, 31, new Intent(context, (Class<?>) MainActivity.class), 201326592)), broadcast);
        } catch (SecurityException | RuntimeException unused) {
            try {
                if (Build.VERSION.SDK_INT < 31 || alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExactAndAllowWhileIdle(0, j, broadcast);
                } else {
                    alarmManager.setAndAllowWhileIdle(0, j, broadcast);
                }
            } catch (SecurityException unused2) {
                alarmManager.setAndAllowWhileIdle(0, j, broadcast);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    public static final C5294jf0 c(InterfaceC9308ye0 interfaceC9308ye0, int i) {
        AbstractC9463zD abstractC9463zD;
        InterfaceC9308ye0 interfaceC9308ye0E;
        InterfaceC8659wD.e.getClass();
        int i2 = C8391vD.b;
        if (i >= i2) {
            i2 = i;
        }
        int i3 = i2 - i;
        if (!(interfaceC9308ye0 instanceof AbstractC9463zD) || (interfaceC9308ye0E = (abstractC9463zD = (AbstractC9463zD) interfaceC9308ye0).e()) == null) {
            return new C5294jf0(i3, 1, O50.O, interfaceC9308ye0);
        }
        int i4 = abstractC9463zD.Q;
        int i5 = abstractC9463zD.P;
        if (i5 != -3 && i5 != -2 && i5 != 0) {
            i3 = i5;
        } else if (i4 == 1) {
            if (i5 == 0) {
                i3 = 0;
            }
        } else if (i == 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        return new C5294jf0(i3, i4, abstractC9463zD.O, interfaceC9308ye0E);
    }

    public static final boolean d(int i, int i2) {
        return i == i2;
    }

    public static C7409rZ1 e(long j, Context context) {
        XY1 xy1;
        C7945tZ1 c7945tZ1L = C7945tZ1.e.l(context);
        C7409rZ1 c7409rZ1C = c7945tZ1L.c(j);
        if (c7409rZ1C == null || !c7409rZ1C.m) {
            return null;
        }
        Map map = AbstractC5534kZ1.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        boolean zB = c7409rZ1C.b();
        long j2 = c7409rZ1C.d;
        if (zB) {
            Long lB = AbstractC5534kZ1.b(c7409rZ1C, Math.max(jCurrentTimeMillis, j2), zoneIdSystemDefault);
            xy1 = new XY1(C7409rZ1.a(c7409rZ1C, 0L, lB.longValue(), 0L, 0, null, j2, 0L, 0L, false, false, 0, 0, 127479), j2, lB);
        } else {
            xy1 = new XY1(C7409rZ1.a(c7409rZ1C, 0L, 0L, 0L, 0, null, j2, 0L, 0L, false, false, 0, 0, 127487), j2, null);
        }
        XY1 xy2 = xy1;
        C7409rZ1 c7409rZ1 = xy2.a;
        c7945tZ1L.e(c7409rZ1);
        Long l = xy2.c;
        if (l != null) {
            b(context, c7409rZ1, l.longValue());
        }
        return c7409rZ1;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:115:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02de  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:122:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:125:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:126:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:129:0x0332  */
    /* JADX WARN: Code duplicated, block: B:131:0x033f  */
    /* JADX WARN: Code duplicated, block: B:134:0x034c  */
    /* JADX WARN: Code duplicated, block: B:136:0x0350  */
    /* JADX WARN: Code duplicated, block: B:137:0x0387  */
    /* JADX WARN: Code duplicated, block: B:139:0x038b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0400  */
    /* JADX WARN: Code duplicated, block: B:158:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:160:? A[LOOP:1: B:55:0x00d1->B:160:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x022d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0235  */
    /* JADX WARN: Code duplicated, block: B:88:0x023a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0243  */
    /* JADX WARN: Code duplicated, block: B:96:0x027a  */
    /* JADX WARN: Code duplicated, block: B:98:0x027d  */
    public static void f(Context context) {
        List<C7409rZ1> listQ0;
        C7409rZ1 c7409rZ1A;
        long j;
        int i;
        C7409rZ1 c7409rZ1A2;
        Object c3393cZ1;
        boolean zB;
        long j2;
        C7945tZ1 c7945tZ1;
        ZY1 zy1;
        Object c3393cZ2;
        ZY1 zy2;
        long j3;
        C6070mZ1 c6070mZ1;
        int i2;
        Iterator it;
        int i3 = 12;
        C7945tZ1 c7945tZ1L = C7945tZ1.e.l(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        synchronized (c7945tZ1L.b) {
            listQ0 = AbstractC6552oM.q0(c7945tZ1L.d());
        }
        for (C7409rZ1 c7409rZ1 : listQ0) {
            C3208br2 c3208br2 = C6874pZ1.a;
            if (!c7409rZ1.m) {
                c7409rZ1A = null;
            } else if (c7409rZ1.b == EnumC7142qZ1.TASK && !c7409rZ1.d()) {
                long j4 = c7409rZ1.e;
                if (1 > j4 || j4 >= 60) {
                    c7409rZ1A = null;
                } else {
                    String str = c7409rZ1.c;
                    C6338nZ1 c6338nZ1G = C6874pZ1.g(Collections.singletonList(str));
                    if (c6338nZ1G == null || (c6070mZ1 = c6338nZ1G.a) == null) {
                        c7409rZ1A = null;
                    } else {
                        if (c6070mZ1.c) {
                            i2 = (c6070mZ1.a * 60) + c6070mZ1.b;
                        } else {
                            String strF = C6874pZ1.f(str);
                            int i4 = c6070mZ1.a % i3;
                            List list = C6874pZ1.f;
                            boolean z = list instanceof Collection;
                            List list2 = C6874pZ1.e;
                            if (!z || !list.isEmpty()) {
                                Iterator it2 = list.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (AbstractC5868ln2.x(strF, (String) it2.next(), false)) {
                                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                                Iterator it3 = list2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (AbstractC5868ln2.x(strF, (String) it3.next(), false)) {
                                                        }
                                                    }
                                                }
                                            }
                                            i4 += i3;
                                        }
                                    }
                                    if ((list2 instanceof Collection) || !list2.isEmpty()) {
                                        it = list2.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (AbstractC5868ln2.x(strF, (String) it.next(), false)) {
                                                }
                                            } else if (5 <= i4 || i4 >= i3) {
                                                i4 += i3;
                                            }
                                        }
                                    } else if (5 <= i4) {
                                        i4 += i3;
                                    } else {
                                        i4 += i3;
                                    }
                                }
                            } else if (list2 instanceof Collection) {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(strF, (String) it.next(), false)) {
                                        }
                                    } else if (5 <= i4) {
                                        i4 += i3;
                                    } else {
                                        i4 += i3;
                                    }
                                }
                            } else {
                                it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (AbstractC5868ln2.x(strF, (String) it.next(), false)) {
                                        }
                                    } else if (5 <= i4) {
                                        i4 += i3;
                                    } else {
                                        i4 += i3;
                                    }
                                }
                            }
                            i2 = c6070mZ1.b + (i4 * 60);
                        }
                        C6606oZ1 c6606oZ1H = C6874pZ1.h(i2, c6338nZ1G.b);
                        c7409rZ1A = C7409rZ1.a(C7409rZ1.a(c7409rZ1, 0L, 0L, 0L, 0, null, 0L, 0L, 0L, false, false, c6606oZ1H.a, c6606oZ1H.b, 32767), 0L, C6874pZ1.e(c6606oZ1H, c7409rZ1.e, jCurrentTimeMillis, zoneIdSystemDefault), 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063);
                    }
                }
            } else {
                c7409rZ1A = null;
            }
            if (c7409rZ1A != null) {
                c7945tZ1L.e(c7409rZ1A);
                File file = AbstractC3806e6.a;
                AbstractC3806e6.c("TASK window healed id=" + c7409rZ1A.a + " from_min=" + c7409rZ1A.p + " to_min=" + c7409rZ1A.q + " repeat_min=" + c7409rZ1A.e);
            } else {
                c7409rZ1A = c7409rZ1;
            }
            if (!c7409rZ1A.m) {
                Map map = AbstractC5534kZ1.a;
                if (c7409rZ1A.m) {
                    j = c7409rZ1A.j;
                    if (j > 0) {
                        i = 1;
                        if (j > 0) {
                            c7409rZ1A2 = c7409rZ1A;
                        } else {
                            c7409rZ1A2 = c7409rZ1A;
                        }
                        zB = c7409rZ1A2.b();
                        j2 = c7409rZ1A2.d;
                        if (zB) {
                            c7945tZ1 = c7945tZ1L;
                            if (j2 > jCurrentTimeMillis) {
                                zy1 = new ZY1(i, j2, c7409rZ1A2);
                                c3393cZ1 = zy1;
                            } else {
                                long jLongValue = AbstractC5534kZ1.b(c7409rZ1A2, jCurrentTimeMillis, zoneIdSystemDefault).longValue();
                                c3393cZ1 = new ZY1(i, jLongValue, C7409rZ1.a(c7409rZ1A2, 0L, jLongValue, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063));
                            }
                        } else {
                            c7945tZ1 = c7945tZ1L;
                            if (c7409rZ1A2.j > 0) {
                                zy1 = new ZY1(i, 0L, c7409rZ1A2);
                            } else if (j2 > jCurrentTimeMillis) {
                                zy1 = new ZY1(i, j2, c7409rZ1A2);
                            } else {
                                if (jCurrentTimeMillis - j2 <= 1800000) {
                                    c3393cZ2 = new C2858aZ1(c7409rZ1A2);
                                } else {
                                    c3393cZ2 = new C3393cZ1(c7409rZ1A2, "missed: phone band tha ya app ruki thi", 2);
                                }
                                c3393cZ1 = c3393cZ2;
                            }
                            c3393cZ1 = zy1;
                        }
                        if (c3393cZ1 instanceof ZY1) {
                            zy2 = (ZY1) c3393cZ1;
                            c7945tZ1.e(zy2.a);
                            j3 = zy2.b;
                            if (j3 > 0) {
                                b(context, zy2.a, j3);
                            }
                            g(context, c7409rZ1A, zy2.c);
                        } else if (c3393cZ1 instanceof C2858aZ1) {
                            File file2 = AbstractC3806e6.a;
                            long j5 = c7409rZ1A.a;
                            String str2 = c7409rZ1A.b.O;
                            long j6 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                            StringBuilder sbL = AbstractC0094Ax.l("TASK late id=", j5, " kind=", str2);
                            sbL.append(" late_s=");
                            sbL.append(j6);
                            sbL.append(" -> firing now");
                            AbstractC3806e6.c(sbL.toString());
                            b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                        } else if (c3393cZ1 instanceof C3393cZ1) {
                            C3393cZ1 c3393cZ3 = (C3393cZ1) c3393cZ1;
                            c7945tZ1.e(C7409rZ1.a(c3393cZ3.a, 0L, 0L, 0L, 0, c3393cZ3.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                            long j7 = c7409rZ1A.a;
                            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j7 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j7), 201326592));
                            File file3 = AbstractC3806e6.a;
                            long j8 = c7409rZ1A.a;
                            String str3 = c7409rZ1A.b.O;
                            String str4 = c3393cZ3.b;
                            AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j8, " kind=", str3), " outcome=", AbstractC5868ln2.l0(str4, ':', str4));
                            g(context, c7409rZ1A, c3393cZ3.c);
                        } else {
                            c3393cZ1.equals(C3126bZ1.a);
                        }
                        c7945tZ1L = c7945tZ1;
                    } else {
                        i = 1;
                        if (j > 0) {
                            c7409rZ1A2 = c7409rZ1A;
                        } else {
                            c7409rZ1A2 = c7409rZ1A;
                        }
                        zB = c7409rZ1A2.b();
                        j2 = c7409rZ1A2.d;
                        if (zB) {
                            c7945tZ1 = c7945tZ1L;
                            if (c7409rZ1A2.j > 0) {
                                zy1 = new ZY1(i, 0L, c7409rZ1A2);
                            } else if (j2 > jCurrentTimeMillis) {
                                zy1 = new ZY1(i, j2, c7409rZ1A2);
                            } else {
                                if (jCurrentTimeMillis - j2 <= 1800000) {
                                    c3393cZ2 = new C2858aZ1(c7409rZ1A2);
                                } else {
                                    c3393cZ2 = new C3393cZ1(c7409rZ1A2, "missed: phone band tha ya app ruki thi", 2);
                                }
                                c3393cZ1 = c3393cZ2;
                            }
                            c3393cZ1 = zy1;
                        } else {
                            c7945tZ1 = c7945tZ1L;
                            if (j2 > jCurrentTimeMillis) {
                                zy1 = new ZY1(i, j2, c7409rZ1A2);
                                c3393cZ1 = zy1;
                            } else {
                                long jLongValue2 = AbstractC5534kZ1.b(c7409rZ1A2, jCurrentTimeMillis, zoneIdSystemDefault).longValue();
                                c3393cZ1 = new ZY1(i, jLongValue2, C7409rZ1.a(c7409rZ1A2, 0L, jLongValue2, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063));
                            }
                        }
                        if (c3393cZ1 instanceof ZY1) {
                            zy2 = (ZY1) c3393cZ1;
                            c7945tZ1.e(zy2.a);
                            j3 = zy2.b;
                            if (j3 > 0) {
                                b(context, zy2.a, j3);
                            }
                            g(context, c7409rZ1A, zy2.c);
                        } else if (c3393cZ1 instanceof C2858aZ1) {
                            File file4 = AbstractC3806e6.a;
                            long j9 = c7409rZ1A.a;
                            String str5 = c7409rZ1A.b.O;
                            long j10 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                            StringBuilder sbL2 = AbstractC0094Ax.l("TASK late id=", j9, " kind=", str5);
                            sbL2.append(" late_s=");
                            sbL2.append(j10);
                            sbL2.append(" -> firing now");
                            AbstractC3806e6.c(sbL2.toString());
                            b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                        } else if (c3393cZ1 instanceof C3393cZ1) {
                            C3393cZ1 c3393cZ4 = (C3393cZ1) c3393cZ1;
                            c7945tZ1.e(C7409rZ1.a(c3393cZ4.a, 0L, 0L, 0L, 0, c3393cZ4.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                            long j11 = c7409rZ1A.a;
                            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j11 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j11), 201326592));
                            File file5 = AbstractC3806e6.a;
                            long j12 = c7409rZ1A.a;
                            String str6 = c7409rZ1A.b.O;
                            String str7 = c3393cZ4.b;
                            AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j12, " kind=", str6), " outcome=", AbstractC5868ln2.l0(str7, ':', str7));
                            g(context, c7409rZ1A, c3393cZ4.c);
                        } else {
                            c3393cZ1.equals(C3126bZ1.a);
                        }
                        c7945tZ1L = c7945tZ1;
                    }
                } else {
                    c3393cZ1 = C3126bZ1.a;
                }
                c7945tZ1 = c7945tZ1L;
                if (c3393cZ1 instanceof ZY1) {
                    zy2 = (ZY1) c3393cZ1;
                    c7945tZ1.e(zy2.a);
                    j3 = zy2.b;
                    if (j3 > 0) {
                        b(context, zy2.a, j3);
                    }
                    g(context, c7409rZ1A, zy2.c);
                } else if (c3393cZ1 instanceof C2858aZ1) {
                    File file6 = AbstractC3806e6.a;
                    long j13 = c7409rZ1A.a;
                    String str8 = c7409rZ1A.b.O;
                    long j14 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                    StringBuilder sbL3 = AbstractC0094Ax.l("TASK late id=", j13, " kind=", str8);
                    sbL3.append(" late_s=");
                    sbL3.append(j14);
                    sbL3.append(" -> firing now");
                    AbstractC3806e6.c(sbL3.toString());
                    b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                } else if (c3393cZ1 instanceof C3393cZ1) {
                    C3393cZ1 c3393cZ5 = (C3393cZ1) c3393cZ1;
                    c7945tZ1.e(C7409rZ1.a(c3393cZ5.a, 0L, 0L, 0L, 0, c3393cZ5.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                    long j15 = c7409rZ1A.a;
                    ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j15 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j15), 201326592));
                    File file7 = AbstractC3806e6.a;
                    long j16 = c7409rZ1A.a;
                    String str9 = c7409rZ1A.b.O;
                    String str10 = c3393cZ5.b;
                    AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j16, " kind=", str9), " outcome=", AbstractC5868ln2.l0(str10, ':', str10));
                    g(context, c7409rZ1A, c3393cZ5.c);
                } else {
                    c3393cZ1.equals(C3126bZ1.a);
                }
                c7945tZ1L = c7945tZ1;
            } else if (c7409rZ1A.b != EnumC7142qZ1.TASK || c7409rZ1A.d()) {
                Map map2 = AbstractC5534kZ1.a;
                if (c7409rZ1A.m) {
                    c3393cZ1 = C3126bZ1.a;
                } else {
                    j = c7409rZ1A.j;
                    if (j > 0 || c7409rZ1A.k <= 0) {
                        i = 1;
                        if (j > 0 || jCurrentTimeMillis - j <= 1800000) {
                            c7409rZ1A2 = c7409rZ1A;
                        } else {
                            int i5 = c7409rZ1A.l > 0 ? 1 : 2;
                            if (c7409rZ1A.b()) {
                                c7409rZ1A2 = C7409rZ1.a(c7409rZ1A, 0L, 0L, 0L, 0, "missed: time pe chal nahi paaya", 0L, 0L, 0L, false, false, 0, 0, 128255);
                            } else {
                                c3393cZ1 = new C3393cZ1(c7409rZ1A, "missed: time pe chal nahi paaya", i5);
                            }
                        }
                        zB = c7409rZ1A2.b();
                        j2 = c7409rZ1A2.d;
                        if (zB) {
                            c7945tZ1 = c7945tZ1L;
                            if (c7409rZ1A2.j > 0) {
                                zy1 = new ZY1(i, 0L, c7409rZ1A2);
                            } else if (j2 > jCurrentTimeMillis) {
                                zy1 = new ZY1(i, j2, c7409rZ1A2);
                            } else {
                                if (jCurrentTimeMillis - j2 <= 1800000) {
                                    c3393cZ2 = new C2858aZ1(c7409rZ1A2);
                                } else {
                                    c3393cZ2 = new C3393cZ1(c7409rZ1A2, "missed: phone band tha ya app ruki thi", 2);
                                }
                                c3393cZ1 = c3393cZ2;
                            }
                            c3393cZ1 = zy1;
                        } else {
                            c7945tZ1 = c7945tZ1L;
                            if (j2 > jCurrentTimeMillis) {
                                zy1 = new ZY1(i, j2, c7409rZ1A2);
                                c3393cZ1 = zy1;
                            } else {
                                long jLongValue3 = AbstractC5534kZ1.b(c7409rZ1A2, jCurrentTimeMillis, zoneIdSystemDefault).longValue();
                                c3393cZ1 = new ZY1(i, jLongValue3, C7409rZ1.a(c7409rZ1A2, 0L, jLongValue3, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063));
                            }
                        }
                    } else {
                        i = 3;
                        if (c7409rZ1A.b()) {
                            c7409rZ1A2 = C7409rZ1.a(c7409rZ1A, 0L, 0L, 0L, 0, "interrupted: shuru hua tha, poora hua ya nahi pata nahi", 0L, 0L, 0L, false, false, 0, 0, 127231);
                            zB = c7409rZ1A2.b();
                            j2 = c7409rZ1A2.d;
                            if (zB) {
                                c7945tZ1 = c7945tZ1L;
                                if (c7409rZ1A2.j > 0) {
                                    zy1 = new ZY1(i, 0L, c7409rZ1A2);
                                } else if (j2 > jCurrentTimeMillis) {
                                    zy1 = new ZY1(i, j2, c7409rZ1A2);
                                } else {
                                    if (jCurrentTimeMillis - j2 <= 1800000) {
                                        c3393cZ2 = new C2858aZ1(c7409rZ1A2);
                                    } else {
                                        c3393cZ2 = new C3393cZ1(c7409rZ1A2, "missed: phone band tha ya app ruki thi", 2);
                                    }
                                    c3393cZ1 = c3393cZ2;
                                }
                                c3393cZ1 = zy1;
                            } else {
                                c7945tZ1 = c7945tZ1L;
                                if (j2 > jCurrentTimeMillis) {
                                    zy1 = new ZY1(i, j2, c7409rZ1A2);
                                    c3393cZ1 = zy1;
                                } else {
                                    long jLongValue4 = AbstractC5534kZ1.b(c7409rZ1A2, jCurrentTimeMillis, zoneIdSystemDefault).longValue();
                                    c3393cZ1 = new ZY1(i, jLongValue4, C7409rZ1.a(c7409rZ1A2, 0L, jLongValue4, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063));
                                }
                            }
                        } else {
                            c3393cZ1 = new C3393cZ1(c7409rZ1A, "interrupted: shuru hua tha, poora hua ya nahi pata nahi", 3);
                        }
                    }
                    if (c3393cZ1 instanceof ZY1) {
                        zy2 = (ZY1) c3393cZ1;
                        c7945tZ1.e(zy2.a);
                        j3 = zy2.b;
                        if (j3 > 0) {
                            b(context, zy2.a, j3);
                        }
                        g(context, c7409rZ1A, zy2.c);
                    } else if (c3393cZ1 instanceof C2858aZ1) {
                        File file8 = AbstractC3806e6.a;
                        long j17 = c7409rZ1A.a;
                        String str11 = c7409rZ1A.b.O;
                        long j18 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                        StringBuilder sbL4 = AbstractC0094Ax.l("TASK late id=", j17, " kind=", str11);
                        sbL4.append(" late_s=");
                        sbL4.append(j18);
                        sbL4.append(" -> firing now");
                        AbstractC3806e6.c(sbL4.toString());
                        b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                    } else if (c3393cZ1 instanceof C3393cZ1) {
                        C3393cZ1 c3393cZ6 = (C3393cZ1) c3393cZ1;
                        c7945tZ1.e(C7409rZ1.a(c3393cZ6.a, 0L, 0L, 0L, 0, c3393cZ6.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                        long j19 = c7409rZ1A.a;
                        try {
                            ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j19 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j19), 201326592));
                        } catch (Throwable unused) {
                        }
                        File file9 = AbstractC3806e6.a;
                        long j110 = c7409rZ1A.a;
                        String str12 = c7409rZ1A.b.O;
                        String str13 = c3393cZ6.b;
                        AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j110, " kind=", str12), " outcome=", AbstractC5868ln2.l0(str13, ':', str13));
                        g(context, c7409rZ1A, c3393cZ6.c);
                    } else {
                        c3393cZ1.equals(C3126bZ1.a);
                    }
                    c7945tZ1L = c7945tZ1;
                }
                c7945tZ1 = c7945tZ1L;
                if (c3393cZ1 instanceof ZY1) {
                    zy2 = (ZY1) c3393cZ1;
                    c7945tZ1.e(zy2.a);
                    j3 = zy2.b;
                    if (j3 > 0) {
                        b(context, zy2.a, j3);
                    }
                    g(context, c7409rZ1A, zy2.c);
                } else if (c3393cZ1 instanceof C2858aZ1) {
                    File file10 = AbstractC3806e6.a;
                    long j111 = c7409rZ1A.a;
                    String str14 = c7409rZ1A.b.O;
                    long j112 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                    StringBuilder sbL5 = AbstractC0094Ax.l("TASK late id=", j111, " kind=", str14);
                    sbL5.append(" late_s=");
                    sbL5.append(j112);
                    sbL5.append(" -> firing now");
                    AbstractC3806e6.c(sbL5.toString());
                    b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                } else if (c3393cZ1 instanceof C3393cZ1) {
                    C3393cZ1 c3393cZ7 = (C3393cZ1) c3393cZ1;
                    c7945tZ1.e(C7409rZ1.a(c3393cZ7.a, 0L, 0L, 0L, 0, c3393cZ7.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                    long j113 = c7409rZ1A.a;
                    ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j113 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j113), 201326592));
                    File file11 = AbstractC3806e6.a;
                    long j114 = c7409rZ1A.a;
                    String str15 = c7409rZ1A.b.O;
                    String str16 = c3393cZ7.b;
                    AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j114, " kind=", str15), " outcome=", AbstractC5868ln2.l0(str16, ':', str16));
                    g(context, c7409rZ1A, c3393cZ7.c);
                } else {
                    c3393cZ1.equals(C3126bZ1.a);
                }
                c7945tZ1L = c7945tZ1;
            } else {
                long j20 = c7409rZ1A.e;
                if (1 > j20 || j20 >= 60) {
                    Map map3 = AbstractC5534kZ1.a;
                    if (c7409rZ1A.m) {
                        c3393cZ1 = C3126bZ1.a;
                    } else {
                        j = c7409rZ1A.j;
                        if (j > 0) {
                            i = 1;
                            if (j > 0) {
                                c7409rZ1A2 = c7409rZ1A;
                            } else {
                                c7409rZ1A2 = c7409rZ1A;
                            }
                            zB = c7409rZ1A2.b();
                            j2 = c7409rZ1A2.d;
                            if (zB) {
                                c7945tZ1 = c7945tZ1L;
                                if (c7409rZ1A2.j > 0) {
                                    zy1 = new ZY1(i, 0L, c7409rZ1A2);
                                } else if (j2 > jCurrentTimeMillis) {
                                    zy1 = new ZY1(i, j2, c7409rZ1A2);
                                } else {
                                    if (jCurrentTimeMillis - j2 <= 1800000) {
                                        c3393cZ2 = new C2858aZ1(c7409rZ1A2);
                                    } else {
                                        c3393cZ2 = new C3393cZ1(c7409rZ1A2, "missed: phone band tha ya app ruki thi", 2);
                                    }
                                    c3393cZ1 = c3393cZ2;
                                }
                                c3393cZ1 = zy1;
                            } else {
                                c7945tZ1 = c7945tZ1L;
                                if (j2 > jCurrentTimeMillis) {
                                    zy1 = new ZY1(i, j2, c7409rZ1A2);
                                    c3393cZ1 = zy1;
                                } else {
                                    long jLongValue5 = AbstractC5534kZ1.b(c7409rZ1A2, jCurrentTimeMillis, zoneIdSystemDefault).longValue();
                                    c3393cZ1 = new ZY1(i, jLongValue5, C7409rZ1.a(c7409rZ1A2, 0L, jLongValue5, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063));
                                }
                            }
                            if (c3393cZ1 instanceof ZY1) {
                                zy2 = (ZY1) c3393cZ1;
                                c7945tZ1.e(zy2.a);
                                j3 = zy2.b;
                                if (j3 > 0) {
                                    b(context, zy2.a, j3);
                                }
                                g(context, c7409rZ1A, zy2.c);
                            } else if (c3393cZ1 instanceof C2858aZ1) {
                                File file12 = AbstractC3806e6.a;
                                long j115 = c7409rZ1A.a;
                                String str17 = c7409rZ1A.b.O;
                                long j116 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                                StringBuilder sbL6 = AbstractC0094Ax.l("TASK late id=", j115, " kind=", str17);
                                sbL6.append(" late_s=");
                                sbL6.append(j116);
                                sbL6.append(" -> firing now");
                                AbstractC3806e6.c(sbL6.toString());
                                b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                            } else if (c3393cZ1 instanceof C3393cZ1) {
                                C3393cZ1 c3393cZ8 = (C3393cZ1) c3393cZ1;
                                c7945tZ1.e(C7409rZ1.a(c3393cZ8.a, 0L, 0L, 0L, 0, c3393cZ8.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                                long j117 = c7409rZ1A.a;
                                ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j117 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j117), 201326592));
                                File file13 = AbstractC3806e6.a;
                                long j118 = c7409rZ1A.a;
                                String str18 = c7409rZ1A.b.O;
                                String str19 = c3393cZ8.b;
                                AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j118, " kind=", str18), " outcome=", AbstractC5868ln2.l0(str19, ':', str19));
                                g(context, c7409rZ1A, c3393cZ8.c);
                            } else {
                                c3393cZ1.equals(C3126bZ1.a);
                            }
                            c7945tZ1L = c7945tZ1;
                        } else {
                            i = 1;
                            if (j > 0) {
                                c7409rZ1A2 = c7409rZ1A;
                            } else {
                                c7409rZ1A2 = c7409rZ1A;
                            }
                            zB = c7409rZ1A2.b();
                            j2 = c7409rZ1A2.d;
                            if (zB) {
                                c7945tZ1 = c7945tZ1L;
                                if (c7409rZ1A2.j > 0) {
                                    zy1 = new ZY1(i, 0L, c7409rZ1A2);
                                } else if (j2 > jCurrentTimeMillis) {
                                    zy1 = new ZY1(i, j2, c7409rZ1A2);
                                } else {
                                    if (jCurrentTimeMillis - j2 <= 1800000) {
                                        c3393cZ2 = new C2858aZ1(c7409rZ1A2);
                                    } else {
                                        c3393cZ2 = new C3393cZ1(c7409rZ1A2, "missed: phone band tha ya app ruki thi", 2);
                                    }
                                    c3393cZ1 = c3393cZ2;
                                }
                                c3393cZ1 = zy1;
                            } else {
                                c7945tZ1 = c7945tZ1L;
                                if (j2 > jCurrentTimeMillis) {
                                    zy1 = new ZY1(i, j2, c7409rZ1A2);
                                    c3393cZ1 = zy1;
                                } else {
                                    long jLongValue6 = AbstractC5534kZ1.b(c7409rZ1A2, jCurrentTimeMillis, zoneIdSystemDefault).longValue();
                                    c3393cZ1 = new ZY1(i, jLongValue6, C7409rZ1.a(c7409rZ1A2, 0L, jLongValue6, 0L, 0, null, 0L, 0L, 0L, false, false, 0, 0, 131063));
                                }
                            }
                            if (c3393cZ1 instanceof ZY1) {
                                zy2 = (ZY1) c3393cZ1;
                                c7945tZ1.e(zy2.a);
                                j3 = zy2.b;
                                if (j3 > 0) {
                                    b(context, zy2.a, j3);
                                }
                                g(context, c7409rZ1A, zy2.c);
                            } else if (c3393cZ1 instanceof C2858aZ1) {
                                File file14 = AbstractC3806e6.a;
                                long j119 = c7409rZ1A.a;
                                String str110 = c7409rZ1A.b.O;
                                long j1110 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                                StringBuilder sbL7 = AbstractC0094Ax.l("TASK late id=", j119, " kind=", str110);
                                sbL7.append(" late_s=");
                                sbL7.append(j1110);
                                sbL7.append(" -> firing now");
                                AbstractC3806e6.c(sbL7.toString());
                                b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                            } else if (c3393cZ1 instanceof C3393cZ1) {
                                C3393cZ1 c3393cZ9 = (C3393cZ1) c3393cZ1;
                                c7945tZ1.e(C7409rZ1.a(c3393cZ9.a, 0L, 0L, 0L, 0, c3393cZ9.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                                long j1111 = c7409rZ1A.a;
                                ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j1111 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j1111), 201326592));
                                File file15 = AbstractC3806e6.a;
                                long j1112 = c7409rZ1A.a;
                                String str111 = c7409rZ1A.b.O;
                                String str112 = c3393cZ9.b;
                                AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j1112, " kind=", str111), " outcome=", AbstractC5868ln2.l0(str112, ':', str112));
                                g(context, c7409rZ1A, c3393cZ9.c);
                            } else {
                                c3393cZ1.equals(C3126bZ1.a);
                            }
                            c7945tZ1L = c7945tZ1;
                        }
                    }
                    c7945tZ1 = c7945tZ1L;
                    if (c3393cZ1 instanceof ZY1) {
                        zy2 = (ZY1) c3393cZ1;
                        c7945tZ1.e(zy2.a);
                        j3 = zy2.b;
                        if (j3 > 0) {
                            b(context, zy2.a, j3);
                        }
                        g(context, c7409rZ1A, zy2.c);
                    } else if (c3393cZ1 instanceof C2858aZ1) {
                        File file16 = AbstractC3806e6.a;
                        long j1113 = c7409rZ1A.a;
                        String str113 = c7409rZ1A.b.O;
                        long j1114 = (jCurrentTimeMillis - c7409rZ1A.d) / ((long) 1000);
                        StringBuilder sbL8 = AbstractC0094Ax.l("TASK late id=", j1113, " kind=", str113);
                        sbL8.append(" late_s=");
                        sbL8.append(j1114);
                        sbL8.append(" -> firing now");
                        AbstractC3806e6.c(sbL8.toString());
                        b(context, ((C2858aZ1) c3393cZ1).a, 5000 + jCurrentTimeMillis);
                    } else if (c3393cZ1 instanceof C3393cZ1) {
                        C3393cZ1 c3393cZ10 = (C3393cZ1) c3393cZ1;
                        c7945tZ1.e(C7409rZ1.a(c3393cZ10.a, 0L, 0L, 0L, 0, c3393cZ10.b, 0L, 0L, 0L, false, false, 0, 0, 125183));
                        long j1115 = c7409rZ1A.a;
                        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j1115 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j1115), 201326592));
                        File file17 = AbstractC3806e6.a;
                        long j1116 = c7409rZ1A.a;
                        String str114 = c7409rZ1A.b.O;
                        String str115 = c3393cZ10.b;
                        AbstractC0094Ax.z(AbstractC0094Ax.l("TASK retired id=", j1116, " kind=", str114), " outcome=", AbstractC5868ln2.l0(str115, ':', str115));
                        g(context, c7409rZ1A, c3393cZ10.c);
                    } else {
                        c3393cZ1.equals(C3126bZ1.a);
                    }
                    c7945tZ1L = c7945tZ1;
                } else {
                    c7945tZ1L.e(C7409rZ1.a(c7409rZ1A, 0L, 0L, 0L, 0, "cancelled: every few minutes with no end", 0L, 0L, 0L, false, false, 0, 0, 125183));
                    long j21 = c7409rZ1A.a;
                    try {
                        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, (int) (j21 % ((long) Reader.READ_DONE)), new Intent(context, (Class<?>) TaskAlarmReceiver.class).putExtra("scheduled_task_id", j21), 201326592));
                    } catch (Throwable unused2) {
                    }
                    File file18 = AbstractC3806e6.a;
                    long j22 = c7409rZ1A.a;
                    long j23 = c7409rZ1A.e;
                    int i6 = c7409rZ1A.h;
                    StringBuilder sbA = AbstractC2868ab2.a(j22, "TASK endless retired id=", " repeat_min=");
                    sbA.append(j23);
                    sbA.append(" runs=");
                    sbA.append(i6);
                    AbstractC3806e6.c(sbA.toString());
                    L83.u(context, c7409rZ1A.a, AbstractC8765wc3.h(context, R.string.system_task_endless_title, new Object[0]), AbstractC8765wc3.h(context, R.string.system_task_endless_text, L83.w(c7409rZ1A), String.valueOf(c7409rZ1A.e)), false);
                }
            }
            i3 = 12;
        }
    }

    public static void g(Context context, C7409rZ1 c7409rZ1, int i) {
        if (c7409rZ1.b != EnumC7142qZ1.TASK) {
            return;
        }
        int iC = AbstractC0094Ax.C(i);
        if (iC != 1) {
            if (iC != 2) {
                return;
            }
            L83.u(context, c7409rZ1.a, AbstractC8765wc3.h(context, R.string.system_task_interrupted_title, new Object[0]), AbstractC8765wc3.h(context, R.string.system_task_interrupted_text, L83.w(c7409rZ1)), false);
            return;
        }
        String strW = L83.w(c7409rZ1);
        long j = c7409rZ1.j;
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        L83.u(context, c7409rZ1.a, AbstractC8765wc3.h(context, R.string.system_task_missed_title, new Object[0]), AbstractC8765wc3.h(context, R.string.system_task_missed_text, strW, L83.r(lValueOf != null ? lValueOf.longValue() : c7409rZ1.d)), false);
    }
}
