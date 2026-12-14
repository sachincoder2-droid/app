package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageManager;
import androidx.compose.ui.graphics.a;
import java.io.File;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: qh3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7183qh3 {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, E92 e92) {
        return a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, e92, true, 124927);
    }

    public static final InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1) {
        return a.b(interfaceC3170bi1, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, true, 126975);
    }

    public static final boolean c(C6298nP1 c6298nP1, float f, float f2) {
        return f <= c6298nP1.c && c6298nP1.a <= f && f2 <= c6298nP1.d && c6298nP1.b <= f2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0192  */
    /* JADX WARN: Code duplicated, block: B:138:0x022d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0234  */
    /* JADX WARN: Code duplicated, block: B:145:0x0241  */
    /* JADX WARN: Code duplicated, block: B:147:0x0245  */
    /* JADX WARN: Code duplicated, block: B:149:0x024b  */
    /* JADX WARN: Code duplicated, block: B:150:0x024f  */
    /* JADX WARN: Code duplicated, block: B:152:0x0253  */
    /* JADX WARN: Code duplicated, block: B:154:0x025d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0260  */
    /* JADX WARN: Code duplicated, block: B:158:0x0263  */
    /* JADX WARN: Code duplicated, block: B:159:0x0268  */
    /* JADX WARN: Code duplicated, block: B:161:0x026a  */
    /* JADX WARN: Code duplicated, block: B:162:0x026e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0289  */
    /* JADX WARN: Code duplicated, block: B:166:0x028e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0291  */
    /* JADX WARN: Code duplicated, block: B:169:0x0295  */
    /* JADX WARN: Code duplicated, block: B:171:0x0299  */
    /* JADX WARN: Code duplicated, block: B:172:0x029b  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:176:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:179:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:188:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:194:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:200:0x0121 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x00bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:40:0x00a8, B:41:0x00bb, B:43:0x00c1, B:45:0x00cd), top: B:198:0x00a8 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fb A[Catch: Exception -> 0x0109, TryCatch #3 {Exception -> 0x0109, blocks: (B:58:0x00f1, B:60:0x00fb, B:63:0x0101, B:69:0x0112, B:71:0x0118, B:79:0x013a, B:82:0x0140, B:84:0x0144, B:86:0x015f, B:78:0x0134, B:75:0x0121), top: B:204:0x00f1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101 A[Catch: Exception -> 0x0109, TryCatch #3 {Exception -> 0x0109, blocks: (B:58:0x00f1, B:60:0x00fb, B:63:0x0101, B:69:0x0112, B:71:0x0118, B:79:0x013a, B:82:0x0140, B:84:0x0144, B:86:0x015f, B:78:0x0134, B:75:0x0121), top: B:204:0x00f1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0109  */
    /* JADX WARN: Code duplicated, block: B:67:0x010c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0112 A[Catch: Exception -> 0x0109, TryCatch #3 {Exception -> 0x0109, blocks: (B:58:0x00f1, B:60:0x00fb, B:63:0x0101, B:69:0x0112, B:71:0x0118, B:79:0x013a, B:82:0x0140, B:84:0x0144, B:86:0x015f, B:78:0x0134, B:75:0x0121), top: B:204:0x00f1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0118 A[Catch: Exception -> 0x0109, TRY_LEAVE, TryCatch #3 {Exception -> 0x0109, blocks: (B:58:0x00f1, B:60:0x00fb, B:63:0x0101, B:69:0x0112, B:71:0x0118, B:79:0x013a, B:82:0x0140, B:84:0x0144, B:86:0x015f, B:78:0x0134, B:75:0x0121), top: B:204:0x00f1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x011e  */
    /* JADX WARN: Code duplicated, block: B:81:0x013f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0144 A[Catch: Exception -> 0x0109, TryCatch #3 {Exception -> 0x0109, blocks: (B:58:0x00f1, B:60:0x00fb, B:63:0x0101, B:69:0x0112, B:71:0x0118, B:79:0x013a, B:82:0x0140, B:84:0x0144, B:86:0x015f, B:78:0x0134, B:75:0x0121), top: B:204:0x00f1, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x015e  */
    /* JADX WARN: Code duplicated, block: B:93:0x017a  */
    /* JADX WARN: Code duplicated, block: B:94:0x017d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0183  */
    /* JADX WARN: Code duplicated, block: B:97:0x0186  */
    /* JADX WARN: Code duplicated, block: B:99:0x018a  */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0144, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r2v0, types: [NU1] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v17 */
    public static C5802lZ1 d(Context context, String str) {
        long j;
        Object nu1;
        ?? nu2;
        Q50 q50;
        boolean z;
        Object obj;
        boolean z2;
        ?? r8;
        WY1 wy1;
        ?? r16;
        Object vy1;
        boolean zEquals;
        QY1 qy1;
        QY1 qy2;
        VY1 vy2;
        String str2;
        long j2;
        AbstractC5575kh3 ry1;
        String str3;
        AbstractC5575kh3 abstractC5575kh3;
        Object next;
        ?? r1;
        String string;
        int i;
        boolean z3;
        String str4;
        ?? r2;
        List list;
        Object objValueOf;
        Object obj2;
        ?? r3;
        ?? r17;
        Object systemService;
        AlarmManager alarmManager;
        AlarmManager.AlarmClockInfo nextAlarmClock;
        PendingIntent showIntent;
        String creatorPackage;
        Object nu3;
        String str5;
        String str6;
        Iterator it;
        UY1 uy1F;
        UY1 uy1;
        Long lValueOf;
        Long l;
        WY1 wy2 = WY1.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ZoneId zoneIdSystemDefault = ZoneId.systemDefault();
        try {
            List<C8453vS1> listH = MH1.h.i(context).h();
            ArrayList arrayList = new ArrayList();
            for (C8453vS1 c8453vS1 : listH) {
                long j3 = c8453vS1.a;
                String str7 = c8453vS1.b;
                long j4 = c8453vS1.c;
                long j5 = c8453vS1.e;
                j = 0;
                if (c8453vS1.d || j4 <= 0) {
                    uy1 = null;
                } else {
                    try {
                        if (j4 <= 0) {
                            l = null;
                        } else {
                            if (j5 > 0) {
                                long j6 = 60000 * j5;
                                lValueOf = j4 > jCurrentTimeMillis ? Long.valueOf(j4) : Long.valueOf(((((jCurrentTimeMillis - j4) / j6) + 1) * j6) + j4);
                            } else if (j4 > jCurrentTimeMillis) {
                                lValueOf = Long.valueOf(j4);
                            } else {
                                lValueOf = jCurrentTimeMillis - j4 <= 43200000 ? Long.valueOf(jCurrentTimeMillis) : null;
                            }
                            l = lValueOf;
                        }
                        uy1 = new UY1(j3, 1, str7, l, j5);
                    } catch (Throwable th) {
                        th = th;
                        nu1 = new NU1(th);
                        List listA = C7945tZ1.e.l(context).a();
                        nu2 = new ArrayList();
                        it = listA.iterator();
                        while (it.hasNext()) {
                            uy1F = AbstractC6111mh3.f((C7409rZ1) it.next(), jCurrentTimeMillis);
                            if (uy1F != null) {
                                nu2.add(uy1F);
                            }
                        }
                        q50 = Q50.O;
                        z = nu1 instanceof NU1;
                        if (z) {
                            obj = q50;
                        } else {
                            obj = nu1;
                        }
                        Collection collection = (Collection) obj;
                        z2 = nu2 instanceof NU1;
                        if (z2) {
                            r8 = q50;
                        } else {
                            r8 = nu2;
                        }
                        ArrayList arrayListC0 = AbstractC6552oM.c0((Iterable) r8, collection);
                        wy1 = WY1.b;
                        systemService = context.getSystemService("alarm");
                        if (systemService instanceof AlarmManager) {
                            alarmManager = (AlarmManager) systemService;
                        } else {
                            alarmManager = null;
                        }
                        if (alarmManager != null) {
                            nextAlarmClock = alarmManager.getNextAlarmClock();
                        } else {
                            nextAlarmClock = null;
                        }
                        if (alarmManager == null) {
                            if (nextAlarmClock == null) {
                                r16 = nu2;
                                vy1 = wy2;
                            } else {
                                showIntent = nextAlarmClock.getShowIntent();
                                if (showIntent != null) {
                                    creatorPackage = showIntent.getCreatorPackage();
                                } else {
                                    creatorPackage = null;
                                }
                                if (creatorPackage != null) {
                                    try {
                                        PackageManager packageManager = context.getPackageManager();
                                        nu3 = packageManager.getApplicationLabel(packageManager.getApplicationInfo(creatorPackage, 0)).toString();
                                    } catch (Throwable th2) {
                                        nu3 = new NU1(th2);
                                    }
                                    if (nu3 instanceof NU1) {
                                        nu3 = null;
                                    }
                                    str5 = (String) nu3;
                                    if (str5 != null) {
                                        str6 = str5 + " (" + creatorPackage + ")";
                                    } else {
                                        str6 = null;
                                    }
                                    r17 = nu2;
                                    try {
                                        vy1 = new VY1(nextAlarmClock.getTriggerTime(), creatorPackage, str6);
                                        r16 = r17;
                                    } catch (Exception unused) {
                                        vy1 = wy1;
                                        r16 = r17;
                                    }
                                } else {
                                    str6 = null;
                                    r17 = nu2;
                                    vy1 = new VY1(nextAlarmClock.getTriggerTime(), creatorPackage, str6);
                                    r16 = r17;
                                }
                            }
                            String packageName = context.getPackageName();
                            zEquals = vy1.equals(wy2);
                            qy1 = QY1.b;
                            qy2 = QY1.a;
                            if (zEquals) {
                                abstractC5575kh3 = qy2;
                            } else if (vy1.equals(wy1)) {
                                abstractC5575kh3 = qy1;
                            } else {
                                if (vy1 instanceof VY1) {
                                    throw new C6288nN();
                                }
                                vy2 = (VY1) vy1;
                                str2 = vy2.b;
                                j2 = vy2.a;
                                if (str2 == null) {
                                    str3 = vy2.c;
                                    if (str3 != null) {
                                        str2 = str3;
                                    }
                                    ry1 = new RY1(j2, str2);
                                } else {
                                    str3 = vy2.c;
                                    if (str3 != null) {
                                        str2 = str3;
                                    }
                                    ry1 = new RY1(j2, str2);
                                }
                                abstractC5575kh3 = ry1;
                            }
                            File file = AbstractC3806e6.a;
                            if (abstractC5575kh3.equals(qy2)) {
                                if (abstractC5575kh3.equals(qy1)) {
                                    string = "unknown";
                                } else if (abstractC5575kh3 instanceof SY1) {
                                    UY1 uy2 = ((SY1) abstractC5575kh3).a;
                                    i = uy2.b;
                                    if (i != 1) {
                                        z3 = false;
                                        str4 = "REMINDER";
                                    } else if (i != 2) {
                                        z3 = false;
                                        str4 = "TASK";
                                    } else {
                                        if (i == 3) {
                                            throw null;
                                        }
                                        str4 = "WAKEUP";
                                        z3 = false;
                                    }
                                    StringBuilder sbB = AbstractC2868ab2.b("ours kind=", str4.toLowerCase(Locale.ROOT), " id=");
                                    sbB.append(uy2.a);
                                    string = sbB.toString();
                                    r1 = z3;
                                } else {
                                    r1 = 0;
                                    r1 = 0;
                                    if (abstractC5575kh3 instanceof TY1) {
                                        string = "ours_unmatched";
                                    } else {
                                        if (abstractC5575kh3 instanceof RY1) {
                                            throw new C6288nN();
                                        }
                                        string = "other";
                                    }
                                }
                                if (z) {
                                    r2 = r1;
                                } else {
                                    r2 = nu1;
                                }
                                list = (List) r2;
                                if (list != null) {
                                    objValueOf = Integer.valueOf(list.size());
                                } else {
                                    objValueOf = "unreadable";
                                }
                                if (!z2) {
                                    r1 = r16;
                                }
                                List list2 = (List) r1;
                                Object objValueOf2 = list2 != null ? Integer.valueOf(list2.size()) : "unreadable";
                                StringBuilder sbN = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
                                sbN.append(objValueOf);
                                sbN.append(" tasks=");
                                sbN.append(objValueOf2);
                                AbstractC3806e6.c(sbN.toString());
                                obj2 = nu1;
                                if (z) {
                                    obj2 = q50;
                                }
                                List list3 = (List) obj2;
                                if (z2) {
                                    r3 = q50;
                                } else {
                                    r3 = r16;
                                }
                                return new C5802lZ1(list3, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
                            }
                            string = "none";
                            r1 = 0;
                            if (z) {
                                r2 = r1;
                            } else {
                                r2 = nu1;
                            }
                            list = (List) r2;
                            if (list != null) {
                                objValueOf = Integer.valueOf(list.size());
                            } else {
                                objValueOf = "unreadable";
                            }
                            if (!z2) {
                                r1 = r16;
                            }
                            List list4 = (List) r1;
                            if (list4 != null) {
                            }
                            StringBuilder sbN2 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
                            sbN2.append(objValueOf);
                            sbN2.append(" tasks=");
                            sbN2.append(objValueOf2);
                            AbstractC3806e6.c(sbN2.toString());
                            obj2 = nu1;
                            if (z) {
                                obj2 = q50;
                            }
                            List list5 = (List) obj2;
                            if (z2) {
                                r3 = q50;
                            } else {
                                r3 = r16;
                            }
                            return new C5802lZ1(list5, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
                        }
                        r17 = nu2;
                        vy1 = wy1;
                        r16 = r17;
                        String packageName2 = context.getPackageName();
                        zEquals = vy1.equals(wy2);
                        qy1 = QY1.b;
                        qy2 = QY1.a;
                        if (zEquals) {
                            abstractC5575kh3 = qy2;
                        } else if (vy1.equals(wy1)) {
                            abstractC5575kh3 = qy1;
                        } else {
                            if (vy1 instanceof VY1) {
                                throw new C6288nN();
                            }
                            vy2 = (VY1) vy1;
                            str2 = vy2.b;
                            j2 = vy2.a;
                            if (str2 == null) {
                                str3 = vy2.c;
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                ry1 = new RY1(j2, str2);
                            } else {
                                str3 = vy2.c;
                                if (str3 != null) {
                                    str2 = str3;
                                }
                                ry1 = new RY1(j2, str2);
                            }
                            abstractC5575kh3 = ry1;
                        }
                        File file2 = AbstractC3806e6.a;
                        if (abstractC5575kh3.equals(qy2)) {
                            if (abstractC5575kh3.equals(qy1)) {
                                string = "unknown";
                            } else if (abstractC5575kh3 instanceof SY1) {
                                UY1 uy3 = ((SY1) abstractC5575kh3).a;
                                i = uy3.b;
                                if (i != 1) {
                                    z3 = false;
                                    str4 = "REMINDER";
                                } else if (i != 2) {
                                    z3 = false;
                                    str4 = "TASK";
                                } else {
                                    if (i == 3) {
                                        throw null;
                                    }
                                    str4 = "WAKEUP";
                                    z3 = false;
                                }
                                StringBuilder sbB2 = AbstractC2868ab2.b("ours kind=", str4.toLowerCase(Locale.ROOT), " id=");
                                sbB2.append(uy3.a);
                                string = sbB2.toString();
                                r1 = z3;
                            } else {
                                r1 = 0;
                                r1 = 0;
                                if (abstractC5575kh3 instanceof TY1) {
                                    string = "ours_unmatched";
                                } else {
                                    if (abstractC5575kh3 instanceof RY1) {
                                        throw new C6288nN();
                                    }
                                    string = "other";
                                }
                            }
                            if (z) {
                                r2 = r1;
                            } else {
                                r2 = nu1;
                            }
                            list = (List) r2;
                            if (list != null) {
                                objValueOf = Integer.valueOf(list.size());
                            } else {
                                objValueOf = "unreadable";
                            }
                            if (!z2) {
                                r1 = r16;
                            }
                            List list6 = (List) r1;
                            if (list6 != null) {
                            }
                            StringBuilder sbN3 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
                            sbN3.append(objValueOf);
                            sbN3.append(" tasks=");
                            sbN3.append(objValueOf2);
                            AbstractC3806e6.c(sbN3.toString());
                            obj2 = nu1;
                            if (z) {
                                obj2 = q50;
                            }
                            List list7 = (List) obj2;
                            if (z2) {
                                r3 = q50;
                            } else {
                                r3 = r16;
                            }
                            return new C5802lZ1(list7, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
                        }
                        string = "none";
                        r1 = 0;
                        if (z) {
                            r2 = r1;
                        } else {
                            r2 = nu1;
                        }
                        list = (List) r2;
                        if (list != null) {
                            objValueOf = Integer.valueOf(list.size());
                        } else {
                            objValueOf = "unreadable";
                        }
                        if (!z2) {
                            r1 = r16;
                        }
                        List list8 = (List) r1;
                        if (list8 != null) {
                        }
                        StringBuilder sbN4 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
                        sbN4.append(objValueOf);
                        sbN4.append(" tasks=");
                        sbN4.append(objValueOf2);
                        AbstractC3806e6.c(sbN4.toString());
                        obj2 = nu1;
                        if (z) {
                            obj2 = q50;
                        }
                        List list9 = (List) obj2;
                        if (z2) {
                            r3 = q50;
                        } else {
                            r3 = r16;
                        }
                        return new C5802lZ1(list9, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
                    }
                }
                if (uy1 != null) {
                    arrayList.add(uy1);
                }
            }
            j = 0;
            nu1 = arrayList;
        } catch (Throwable th3) {
            th = th3;
            j = 0;
        }
        try {
            List listA2 = C7945tZ1.e.l(context).a();
            nu2 = new ArrayList();
            it = listA2.iterator();
            while (it.hasNext()) {
                uy1F = AbstractC6111mh3.f((C7409rZ1) it.next(), jCurrentTimeMillis);
                if (uy1F != null) {
                    nu2.add(uy1F);
                }
            }
        } catch (Throwable th4) {
            nu2 = new NU1(th4);
        }
        q50 = Q50.O;
        z = nu1 instanceof NU1;
        if (z) {
            obj = q50;
        } else {
            obj = nu1;
        }
        Collection collection2 = (Collection) obj;
        z2 = nu2 instanceof NU1;
        if (z2) {
            r8 = q50;
        } else {
            r8 = nu2;
        }
        ArrayList arrayListC1 = AbstractC6552oM.c0((Iterable) r8, collection2);
        wy1 = WY1.b;
        try {
            systemService = context.getSystemService("alarm");
            if (systemService instanceof AlarmManager) {
                alarmManager = (AlarmManager) systemService;
            } else {
                alarmManager = null;
            }
            if (alarmManager != null) {
                nextAlarmClock = alarmManager.getNextAlarmClock();
            } else {
                nextAlarmClock = null;
            }
            if (alarmManager == null) {
                if (nextAlarmClock == null) {
                    r16 = nu2;
                    vy1 = wy2;
                } else {
                    showIntent = nextAlarmClock.getShowIntent();
                    if (showIntent != null) {
                        creatorPackage = showIntent.getCreatorPackage();
                    } else {
                        creatorPackage = null;
                    }
                    if (creatorPackage != null) {
                        PackageManager packageManager2 = context.getPackageManager();
                        nu3 = packageManager2.getApplicationLabel(packageManager2.getApplicationInfo(creatorPackage, 0)).toString();
                        if (nu3 instanceof NU1) {
                            nu3 = null;
                        }
                        str5 = (String) nu3;
                        if (str5 != null) {
                            str6 = str5 + " (" + creatorPackage + ")";
                        } else {
                            str6 = null;
                        }
                        r17 = nu2;
                        vy1 = new VY1(nextAlarmClock.getTriggerTime(), creatorPackage, str6);
                        r16 = r17;
                    } else {
                        str6 = null;
                        r17 = nu2;
                        vy1 = new VY1(nextAlarmClock.getTriggerTime(), creatorPackage, str6);
                        r16 = r17;
                    }
                }
                String packageName3 = context.getPackageName();
                zEquals = vy1.equals(wy2);
                qy1 = QY1.b;
                qy2 = QY1.a;
                if (zEquals) {
                    abstractC5575kh3 = qy2;
                } else if (vy1.equals(wy1)) {
                    abstractC5575kh3 = qy1;
                } else {
                    if (vy1 instanceof VY1) {
                        throw new C6288nN();
                    }
                    vy2 = (VY1) vy1;
                    str2 = vy2.b;
                    j2 = vy2.a;
                    if (str2 == null && str2.equals(packageName3)) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : arrayListC1) {
                            Long l2 = ((UY1) obj3).d;
                            if (l2 != null && Math.abs(l2.longValue() - j2) <= 120000) {
                                arrayList2.add(obj3);
                            }
                        }
                        Iterator it2 = arrayList2.iterator();
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (it2.hasNext()) {
                                Long l3 = ((UY1) next).d;
                                long jAbs = Math.abs((l3 != null ? l3.longValue() : j) - j2);
                                do {
                                    Object next2 = it2.next();
                                    Object obj4 = next;
                                    Long l4 = ((UY1) next2).d;
                                    long jAbs2 = Math.abs((l4 != null ? l4.longValue() : j) - j2);
                                    if (jAbs > jAbs2) {
                                        next = next2;
                                        jAbs = jAbs2;
                                    } else {
                                        next = obj4;
                                    }
                                } while (it2.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        UY1 uy4 = (UY1) next;
                        ry1 = uy4 != null ? new SY1(uy4, j2) : new TY1(j2);
                    } else {
                        str3 = vy2.c;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        ry1 = new RY1(j2, str2);
                    }
                    abstractC5575kh3 = ry1;
                }
                File file3 = AbstractC3806e6.a;
                if (abstractC5575kh3.equals(qy2)) {
                    if (abstractC5575kh3.equals(qy1)) {
                        string = "unknown";
                    } else if (abstractC5575kh3 instanceof SY1) {
                        UY1 uy5 = ((SY1) abstractC5575kh3).a;
                        i = uy5.b;
                        if (i != 1) {
                            z3 = false;
                            str4 = "REMINDER";
                        } else if (i != 2) {
                            z3 = false;
                            str4 = "TASK";
                        } else {
                            if (i == 3) {
                                throw null;
                            }
                            str4 = "WAKEUP";
                            z3 = false;
                        }
                        StringBuilder sbB3 = AbstractC2868ab2.b("ours kind=", str4.toLowerCase(Locale.ROOT), " id=");
                        sbB3.append(uy5.a);
                        string = sbB3.toString();
                        r1 = z3;
                    } else {
                        r1 = 0;
                        r1 = 0;
                        if (abstractC5575kh3 instanceof TY1) {
                            string = "ours_unmatched";
                        } else {
                            if (abstractC5575kh3 instanceof RY1) {
                                throw new C6288nN();
                            }
                            string = "other";
                        }
                    }
                    if (z) {
                        r2 = r1;
                    } else {
                        r2 = nu1;
                    }
                    list = (List) r2;
                    if (list != null) {
                        objValueOf = Integer.valueOf(list.size());
                    } else {
                        objValueOf = "unreadable";
                    }
                    if (!z2) {
                        r1 = r16;
                    }
                    List list10 = (List) r1;
                    if (list10 != null) {
                    }
                    StringBuilder sbN5 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
                    sbN5.append(objValueOf);
                    sbN5.append(" tasks=");
                    sbN5.append(objValueOf2);
                    AbstractC3806e6.c(sbN5.toString());
                    obj2 = nu1;
                    if (z) {
                        obj2 = q50;
                    }
                    List list11 = (List) obj2;
                    if (z2) {
                        r3 = q50;
                    } else {
                        r3 = r16;
                    }
                    return new C5802lZ1(list11, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
                }
                string = "none";
                r1 = 0;
                if (z) {
                    r2 = r1;
                } else {
                    r2 = nu1;
                }
                list = (List) r2;
                if (list != null) {
                    objValueOf = Integer.valueOf(list.size());
                } else {
                    objValueOf = "unreadable";
                }
                if (!z2) {
                    r1 = r16;
                }
                List list12 = (List) r1;
                if (list12 != null) {
                }
                StringBuilder sbN6 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
                sbN6.append(objValueOf);
                sbN6.append(" tasks=");
                sbN6.append(objValueOf2);
                AbstractC3806e6.c(sbN6.toString());
                obj2 = nu1;
                if (z) {
                    obj2 = q50;
                }
                List list13 = (List) obj2;
                if (z2) {
                    r3 = q50;
                } else {
                    r3 = r16;
                }
                return new C5802lZ1(list13, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
            }
            r17 = nu2;
        } catch (Exception unused2) {
            r17 = nu2;
        }
        vy1 = wy1;
        r16 = r17;
        String packageName4 = context.getPackageName();
        zEquals = vy1.equals(wy2);
        qy1 = QY1.b;
        qy2 = QY1.a;
        if (zEquals) {
            abstractC5575kh3 = qy2;
        } else if (vy1.equals(wy1)) {
            abstractC5575kh3 = qy1;
        } else {
            if (vy1 instanceof VY1) {
                throw new C6288nN();
            }
            vy2 = (VY1) vy1;
            str2 = vy2.b;
            j2 = vy2.a;
            if (str2 == null) {
                str3 = vy2.c;
                if (str3 != null) {
                    str2 = str3;
                }
                ry1 = new RY1(j2, str2);
            } else {
                str3 = vy2.c;
                if (str3 != null) {
                    str2 = str3;
                }
                ry1 = new RY1(j2, str2);
            }
            abstractC5575kh3 = ry1;
        }
        File file4 = AbstractC3806e6.a;
        if (abstractC5575kh3.equals(qy2)) {
            if (abstractC5575kh3.equals(qy1)) {
                string = "unknown";
            } else if (abstractC5575kh3 instanceof SY1) {
                UY1 uy6 = ((SY1) abstractC5575kh3).a;
                i = uy6.b;
                if (i != 1) {
                    z3 = false;
                    str4 = "REMINDER";
                } else if (i != 2) {
                    z3 = false;
                    str4 = "TASK";
                } else {
                    if (i == 3) {
                        throw null;
                    }
                    str4 = "WAKEUP";
                    z3 = false;
                }
                StringBuilder sbB4 = AbstractC2868ab2.b("ours kind=", str4.toLowerCase(Locale.ROOT), " id=");
                sbB4.append(uy6.a);
                string = sbB4.toString();
                r1 = z3;
            } else {
                r1 = 0;
                r1 = 0;
                if (abstractC5575kh3 instanceof TY1) {
                    string = "ours_unmatched";
                } else {
                    if (abstractC5575kh3 instanceof RY1) {
                        throw new C6288nN();
                    }
                    string = "other";
                }
            }
            if (z) {
                r2 = r1;
            } else {
                r2 = nu1;
            }
            list = (List) r2;
            if (list != null) {
                objValueOf = Integer.valueOf(list.size());
            } else {
                objValueOf = "unreadable";
            }
            if (!z2) {
                r1 = r16;
            }
            List list14 = (List) r1;
            if (list14 != null) {
            }
            StringBuilder sbN7 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
            sbN7.append(objValueOf);
            sbN7.append(" tasks=");
            sbN7.append(objValueOf2);
            AbstractC3806e6.c(sbN7.toString());
            obj2 = nu1;
            if (z) {
                obj2 = q50;
            }
            List list15 = (List) obj2;
            if (z2) {
                r3 = q50;
            } else {
                r3 = r16;
            }
            return new C5802lZ1(list15, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
        }
        string = "none";
        r1 = 0;
        if (z) {
            r2 = r1;
        } else {
            r2 = nu1;
        }
        list = (List) r2;
        if (list != null) {
            objValueOf = Integer.valueOf(list.size());
        } else {
            objValueOf = "unreadable";
        }
        if (!z2) {
            r1 = r16;
        }
        List list16 = (List) r1;
        if (list16 != null) {
        }
        StringBuilder sbN8 = AbstractC0094Ax.n("SCHEDULE overview why=", str, " icon=", string, " reminders=");
        sbN8.append(objValueOf);
        sbN8.append(" tasks=");
        sbN8.append(objValueOf2);
        AbstractC3806e6.c(sbN8.toString());
        obj2 = nu1;
        if (z) {
            obj2 = q50;
        }
        List list17 = (List) obj2;
        if (z2) {
            r3 = q50;
        } else {
            r3 = r16;
        }
        return new C5802lZ1(list17, (List) r3, abstractC5575kh3, !z, !z2, jCurrentTimeMillis, zoneIdSystemDefault);
    }
}
