package defpackage;

import android.os.Build;
import androidx.work.impl.WorkDatabase;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class MY extends AbstractC4201fa2 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MY(WorkDatabase workDatabase, int i) {
        super(workDatabase);
        this.d = i;
    }

    @Override // defpackage.AbstractC4201fa2
    public final String d() {
        switch (this.d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void f(C9323yh0 c9323yh0, Object obj) throws Throwable {
        int i;
        int i2;
        byte[] byteArray;
        switch (this.d) {
            case 0:
                KY ky = (KY) obj;
                String str = ky.a;
                if (str == null) {
                    c9323yh0.A(1);
                } else {
                    c9323yh0.q(1, str);
                }
                String str2 = ky.b;
                if (str2 == null) {
                    c9323yh0.A(2);
                    return;
                } else {
                    c9323yh0.q(2, str2);
                    return;
                }
            case 1:
                XJ1 xj1 = (XJ1) obj;
                String str3 = xj1.a;
                if (str3 == null) {
                    c9323yh0.A(1);
                } else {
                    c9323yh0.q(1, str3);
                }
                Long l = xj1.b;
                if (l == null) {
                    c9323yh0.A(2);
                    return;
                } else {
                    c9323yh0.b0(2, l.longValue());
                    return;
                }
            case 2:
                C6420nr2 c6420nr2 = (C6420nr2) obj;
                String str4 = c6420nr2.a;
                if (str4 == null) {
                    c9323yh0.A(1);
                } else {
                    c9323yh0.q(1, str4);
                }
                c9323yh0.b0(2, c6420nr2.b);
                c9323yh0.b0(3, c6420nr2.c);
                return;
            case 3:
                C6863pW2 c6863pW2 = (C6863pW2) obj;
                String str5 = c6863pW2.a;
                if (str5 == null) {
                    c9323yh0.A(1);
                } else {
                    c9323yh0.q(1, str5);
                }
                String str6 = c6863pW2.b;
                if (str6 == null) {
                    c9323yh0.A(2);
                    return;
                } else {
                    c9323yh0.q(2, str6);
                    return;
                }
            case 4:
                AbstractC9355yo2.m(obj);
                throw null;
            case 5:
                C9006xW2 c9006xW2 = (C9006xW2) obj;
                String str7 = c9006xW2.a;
                int i3 = 1;
                if (str7 == null) {
                    c9323yh0.A(1);
                } else {
                    c9323yh0.q(1, str7);
                }
                c9323yh0.b0(2, Ng3.q(c9006xW2.b));
                String str8 = c9006xW2.c;
                if (str8 == null) {
                    c9323yh0.A(3);
                } else {
                    c9323yh0.q(3, str8);
                }
                String str9 = c9006xW2.d;
                if (str9 == null) {
                    c9323yh0.A(4);
                } else {
                    c9323yh0.q(4, str9);
                }
                byte[] bArrB = C4182fW.b(c9006xW2.e);
                if (bArrB == null) {
                    c9323yh0.A(5);
                } else {
                    c9323yh0.h0(5, bArrB);
                }
                byte[] bArrB2 = C4182fW.b(c9006xW2.f);
                if (bArrB2 == null) {
                    c9323yh0.A(6);
                } else {
                    c9323yh0.h0(6, bArrB2);
                }
                c9323yh0.b0(7, c9006xW2.g);
                c9323yh0.b0(8, c9006xW2.h);
                c9323yh0.b0(9, c9006xW2.i);
                c9323yh0.b0(10, c9006xW2.k);
                int iC = AbstractC0094Ax.C(c9006xW2.l);
                if (iC == 0) {
                    i = 0;
                } else {
                    if (iC != 1) {
                        throw new C6288nN();
                    }
                    i = 1;
                }
                c9323yh0.b0(11, i);
                c9323yh0.b0(12, c9006xW2.m);
                c9323yh0.b0(13, c9006xW2.n);
                c9323yh0.b0(14, c9006xW2.o);
                c9323yh0.b0(15, c9006xW2.p);
                c9323yh0.b0(16, c9006xW2.q ? 1L : 0L);
                int iC2 = AbstractC0094Ax.C(c9006xW2.r);
                if (iC2 == 0) {
                    i3 = 0;
                } else if (iC2 != 1) {
                    throw new C6288nN();
                }
                c9323yh0.b0(17, i3);
                c9323yh0.b0(18, c9006xW2.s);
                c9323yh0.b0(19, c9006xW2.t);
                c9323yh0.b0(20, c9006xW2.u);
                c9323yh0.b0(21, c9006xW2.v);
                c9323yh0.b0(22, c9006xW2.w);
                C5504kS c5504kS = c9006xW2.j;
                if (c5504kS == null) {
                    c9323yh0.A(23);
                    c9323yh0.A(24);
                    c9323yh0.A(25);
                    c9323yh0.A(26);
                    c9323yh0.A(27);
                    c9323yh0.A(28);
                    c9323yh0.A(29);
                    c9323yh0.A(30);
                    return;
                }
                int i4 = c5504kS.a;
                int iC3 = AbstractC0094Ax.C(i4);
                if (iC3 != 0) {
                    i2 = 1;
                    if (iC3 != 1) {
                        i2 = 2;
                        if (iC3 != 2) {
                            i2 = 3;
                            if (iC3 != 3) {
                                i2 = 4;
                                if (iC3 != 4) {
                                    if (Build.VERSION.SDK_INT < 30 || i4 != 6) {
                                        throw new IllegalArgumentException("Could not convert " + AbstractC6079mb1.r(i4) + " to int");
                                    }
                                    i2 = 5;
                                }
                            }
                        }
                    }
                } else {
                    i2 = 0;
                }
                c9323yh0.b0(23, i2);
                c9323yh0.b0(24, c5504kS.b ? 1L : 0L);
                c9323yh0.b0(25, c5504kS.c ? 1L : 0L);
                c9323yh0.b0(26, c5504kS.d ? 1L : 0L);
                c9323yh0.b0(27, c5504kS.e ? 1L : 0L);
                c9323yh0.b0(28, c5504kS.f);
                c9323yh0.b0(29, c5504kS.g);
                Set<C5236jS> set = c5504kS.h;
                if (set.isEmpty()) {
                    byteArray = new byte[0];
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        try {
                            objectOutputStream.writeInt(set.size());
                            for (C5236jS c5236jS : set) {
                                objectOutputStream.writeUTF(c5236jS.a.toString());
                                objectOutputStream.writeBoolean(c5236jS.b);
                            }
                            AbstractC8254uh3.a(objectOutputStream, null);
                            AbstractC8254uh3.a(byteArrayOutputStream, null);
                            byteArray = byteArrayOutputStream.toByteArray();
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                AbstractC8254uh3.a(objectOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC8254uh3.a(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                }
                c9323yh0.h0(30, byteArray);
                return;
            default:
                C9542zW2 c9542zW2 = (C9542zW2) obj;
                String str10 = c9542zW2.a;
                if (str10 == null) {
                    c9323yh0.A(1);
                } else {
                    c9323yh0.q(1, str10);
                }
                String str11 = c9542zW2.b;
                if (str11 == null) {
                    c9323yh0.A(2);
                    return;
                } else {
                    c9323yh0.q(2, str11);
                    return;
                }
        }
    }

    public final void g(Object obj) {
        C9323yh0 c9323yh0A = a();
        try {
            f(c9323yh0A, obj);
            c9323yh0A.c();
        } finally {
            e(c9323yh0A);
        }
    }
}
