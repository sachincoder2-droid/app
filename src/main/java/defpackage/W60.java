package defpackage;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class W60 implements Runnable {
    public final VV2 O;
    public final RA0 P;

    static {
        Ki3.U("EnqueueRunnable");
    }

    public W60(VV2 vv2, RA0 ra0) {
        this.O = vv2;
        this.P = ra0;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0141 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x012b  */
    /* JADX WARN: Code duplicated, block: B:73:0x012e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0135  */
    /* JADX WARN: Code duplicated, block: B:77:0x0138  */
    /* JADX WARN: Code duplicated, block: B:79:0x013b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    public static boolean a(VV2 vv2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i;
        boolean z10;
        vv2.getClass();
        String[] strArr = (String[]) VV2.h(vv2).toArray(new String[0]);
        C5791lW2 c5791lW2 = vv2.c;
        c5791lW2.i.c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z11 = strArr != null && strArr.length > 0;
        WorkDatabase workDatabase = c5791lW2.j;
        if (z11) {
            int length = strArr.length;
            int i2 = 0;
            z2 = false;
            z3 = false;
            z = true;
            while (true) {
                if (i2 < length) {
                    C9006xW2 c9006xW2O = workDatabase.u().o(strArr[i2]);
                    if (c9006xW2O == null) {
                        Ki3.w().getClass();
                    } else {
                        int i3 = c9006xW2O.b;
                        z &= i3 == 3;
                        if (i3 == 4) {
                            z3 = true;
                        } else if (i3 == 6) {
                            z2 = true;
                        }
                        i2++;
                    }
                }
                z7 = true;
                z6 = false;
                vv2.i = z7;
                return z6;
            }
        }
        z = true;
        z2 = false;
        z3 = false;
        String str = vv2.d;
        boolean z12 = !TextUtils.isEmpty(str);
        if (!z12 || z11) {
            z4 = false;
            z5 = z4;
        } else {
            ArrayList arrayListP = workDatabase.u().p(str);
            if (arrayListP.isEmpty()) {
                z4 = false;
            } else {
                int i4 = vv2.e;
                if (i4 == 3 || i4 == 4) {
                    NY nyF = workDatabase.f();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = arrayListP.iterator();
                    while (it.hasNext()) {
                        C8738wW2 c8738wW2 = (C8738wW2) it.next();
                        String str2 = c8738wW2.a;
                        nyF.getClass();
                        Iterator it2 = it;
                        DW1 dw1G = DW1.g(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                        if (str2 == null) {
                            dw1G.A(1);
                        } else {
                            dw1G.q(1, str2);
                        }
                        WorkDatabase workDatabase2 = (WorkDatabase) nyF.P;
                        workDatabase2.b();
                        Cursor cursorN = workDatabase2.n(dw1G, null);
                        try {
                            if (cursorN.moveToFirst()) {
                                z8 = false;
                                if (cursorN.getInt(0) != 0) {
                                    z9 = true;
                                }
                                cursorN.close();
                                dw1G.m();
                                if (z9) {
                                    i = c8738wW2.b;
                                    if (i == 3) {
                                        z10 = true;
                                    } else {
                                        z10 = z8;
                                    }
                                    z &= z10;
                                    if (i == 4) {
                                        z3 = true;
                                    } else if (i == 6) {
                                        z2 = true;
                                    }
                                    arrayList.add(c8738wW2.a);
                                }
                                it = it2;
                            } else {
                                z8 = false;
                            }
                            z9 = z8;
                            cursorN.close();
                            dw1G.m();
                            if (z9) {
                                i = c8738wW2.b;
                                if (i == 3) {
                                    z10 = true;
                                } else {
                                    z10 = z8;
                                }
                                z &= z10;
                                if (i == 4) {
                                    z3 = true;
                                } else if (i == 6) {
                                    z2 = true;
                                }
                                arrayList.add(c8738wW2.a);
                            }
                            it = it2;
                        } catch (Throwable th) {
                            cursorN.close();
                            dw1G.m();
                            throw th;
                        }
                    }
                    z4 = false;
                    List listEmptyList = arrayList;
                    listEmptyList = arrayList;
                    if (i4 == 4 && (z2 || z3)) {
                        C9274yW2 c9274yW2U = workDatabase.u();
                        Iterator it3 = c9274yW2U.p(str).iterator();
                        while (it3.hasNext()) {
                            c9274yW2U.d(((C8738wW2) it3.next()).a);
                        }
                        z2 = false;
                        z3 = false;
                        listEmptyList = Collections.emptyList();
                    }
                    strArr = (String[]) listEmptyList.toArray(strArr);
                    z11 = strArr.length > 0;
                } else {
                    if (i4 == 2) {
                        Iterator it4 = arrayListP.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                int i5 = ((C8738wW2) it4.next()).b;
                                if (i5 == 1 || i5 == 2) {
                                    z7 = true;
                                    z6 = false;
                                    vv2.i = z7;
                                    return z6;
                                }
                            }
                        }
                    }
                    new C1765Qz(c5791lW2, str, false).run();
                    C9274yW2 c9274yW2U2 = workDatabase.u();
                    Iterator it5 = arrayListP.iterator();
                    while (it5.hasNext()) {
                        c9274yW2U2.d(((C8738wW2) it5.next()).a);
                    }
                    z5 = true;
                }
            }
            z5 = z4;
        }
        for (AbstractC8202uW2 abstractC8202uW2 : vv2.f) {
            C9006xW2 c9006xW2 = abstractC8202uW2.b;
            if (!z11 || z) {
                c9006xW2.n = jCurrentTimeMillis;
            } else if (z3) {
                c9006xW2.b = 4;
            } else if (z2) {
                c9006xW2.b = 6;
            } else {
                c9006xW2.b = 5;
            }
            if (c9006xW2.b == 1) {
                z5 = true;
            }
            C9274yW2 c9274yW2U3 = workDatabase.u();
            WorkDatabase workDatabase3 = (WorkDatabase) c9274yW2U3.a;
            workDatabase3.b();
            workDatabase3.c();
            try {
                ((MY) c9274yW2U3.b).g(c9006xW2);
                workDatabase3.p();
                workDatabase3.k();
                UUID uuid = abstractC8202uW2.a;
                if (z11) {
                    int length2 = strArr.length;
                    int i6 = 0;
                    while (i6 < length2) {
                        boolean z13 = z5;
                        String[] strArr2 = strArr;
                        long j = jCurrentTimeMillis;
                        KY ky = new KY(uuid.toString(), strArr[i6]);
                        NY nyF2 = workDatabase.f();
                        WorkDatabase workDatabase4 = (WorkDatabase) nyF2.P;
                        workDatabase4.b();
                        workDatabase4.c();
                        try {
                            ((MY) nyF2.Q).g(ky);
                            workDatabase4.p();
                            workDatabase4.k();
                            i6++;
                            z5 = z13;
                            strArr = strArr2;
                            jCurrentTimeMillis = j;
                        } catch (Throwable th2) {
                            workDatabase4.k();
                            throw th2;
                        }
                    }
                }
                String[] strArr3 = strArr;
                boolean z14 = z5;
                long j2 = jCurrentTimeMillis;
                workDatabase.v().m(uuid.toString(), abstractC8202uW2.c);
                if (z12) {
                    C7131qW2 c7131qW2S = workDatabase.s();
                    C6863pW2 c6863pW2 = new C6863pW2(str, uuid.toString());
                    WorkDatabase workDatabase5 = (WorkDatabase) c7131qW2S.P;
                    workDatabase5.b();
                    workDatabase5.c();
                    try {
                        ((MY) c7131qW2S.Q).g(c6863pW2);
                        workDatabase5.p();
                        workDatabase5.k();
                    } catch (Throwable th3) {
                        workDatabase5.k();
                        throw th3;
                    }
                }
                z5 = z14;
                strArr = strArr3;
                jCurrentTimeMillis = j2;
            } catch (Throwable th4) {
                workDatabase3.k();
                throw th4;
            }
        }
        z6 = z5;
        z7 = true;
        vv2.i = z7;
        return z6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        RA0 ra0 = this.P;
        VV2 vv2 = this.O;
        try {
            vv2.getClass();
            C5791lW2 c5791lW2 = vv2.c;
            HashSet hashSet = new HashSet();
            hashSet.addAll(vv2.g);
            HashSet hashSetH = VV2.h(vv2);
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    hashSet.removeAll(vv2.g);
                    z = false;
                    break;
                } else if (hashSetH.contains((String) it.next())) {
                    z = true;
                    break;
                }
            }
            if (z) {
                throw new IllegalStateException("WorkContinuation has cycles (" + vv2 + ")");
            }
            WorkDatabase workDatabase = c5791lW2.j;
            workDatabase.c();
            try {
                L63.a(workDatabase, c5791lW2.i, vv2);
                boolean zA = a(vv2);
                workDatabase.p();
                workDatabase.k();
                if (zA) {
                    AbstractC1655Px1.a(c5791lW2.h, RescheduleReceiver.class, true);
                    FZ1.b(c5791lW2.i, c5791lW2.j, c5791lW2.l);
                }
                ra0.q(RA0.R);
            } catch (Throwable th) {
                workDatabase.k();
                throw th;
            }
        } catch (Throwable th2) {
            ra0.q(new C1539Ou1(th2));
        }
    }
}
