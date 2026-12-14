package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.AW2;
import defpackage.AbstractC8436vO0;
import defpackage.AbstractC9137y03;
import defpackage.C4182fW;
import defpackage.C5504kS;
import defpackage.C5791lW2;
import defpackage.C6956pr2;
import defpackage.C7131qW2;
import defpackage.C8168uO0;
import defpackage.C9006xW2;
import defpackage.C9274yW2;
import defpackage.DW1;
import defpackage.HZ;
import defpackage.Ki3;
import defpackage.Ng3;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0})
public final class DiagnosticsWorker extends Worker {
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final C8168uO0 f() throws Throwable {
        DW1 dw1;
        C6956pr2 c6956pr2;
        C7131qW2 c7131qW2;
        AW2 aw2;
        C5791lW2 c5791lW2N = C5791lW2.n(this.O);
        WorkDatabase workDatabase = c5791lW2N.j;
        C9274yW2 c9274yW2U = workDatabase.u();
        C7131qW2 c7131qW2S = workDatabase.s();
        AW2 aw2V = workDatabase.v();
        C6956pr2 c6956pr2Q = workDatabase.q();
        c5791lW2N.i.c.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        c9274yW2U.getClass();
        DW1 dw1G = DW1.g(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        dw1G.b0(1, jCurrentTimeMillis);
        WorkDatabase workDatabase2 = (WorkDatabase) c9274yW2U.a;
        workDatabase2.b();
        Cursor cursorN = workDatabase2.n(dw1G, null);
        try {
            int iE = AbstractC9137y03.e(cursorN, "id");
            int iE2 = AbstractC9137y03.e(cursorN, "state");
            int iE3 = AbstractC9137y03.e(cursorN, "worker_class_name");
            int iE4 = AbstractC9137y03.e(cursorN, "input_merger_class_name");
            int iE5 = AbstractC9137y03.e(cursorN, "input");
            int iE6 = AbstractC9137y03.e(cursorN, "output");
            int iE7 = AbstractC9137y03.e(cursorN, "initial_delay");
            int iE8 = AbstractC9137y03.e(cursorN, "interval_duration");
            int iE9 = AbstractC9137y03.e(cursorN, "flex_duration");
            int iE10 = AbstractC9137y03.e(cursorN, "run_attempt_count");
            int iE11 = AbstractC9137y03.e(cursorN, "backoff_policy");
            int iE12 = AbstractC9137y03.e(cursorN, "backoff_delay_duration");
            int iE13 = AbstractC9137y03.e(cursorN, "last_enqueue_time");
            int iE14 = AbstractC9137y03.e(cursorN, "minimum_retention_duration");
            dw1 = dw1G;
            try {
                int iE15 = AbstractC9137y03.e(cursorN, "schedule_requested_at");
                int iE16 = AbstractC9137y03.e(cursorN, "run_in_foreground");
                int iE17 = AbstractC9137y03.e(cursorN, "out_of_quota_policy");
                int iE18 = AbstractC9137y03.e(cursorN, "period_count");
                int iE19 = AbstractC9137y03.e(cursorN, "generation");
                int iE20 = AbstractC9137y03.e(cursorN, "next_schedule_time_override");
                int iE21 = AbstractC9137y03.e(cursorN, "next_schedule_time_override_generation");
                int iE22 = AbstractC9137y03.e(cursorN, "stop_reason");
                int iE23 = AbstractC9137y03.e(cursorN, "required_network_type");
                int iE24 = AbstractC9137y03.e(cursorN, "requires_charging");
                int iE25 = AbstractC9137y03.e(cursorN, "requires_device_idle");
                int iE26 = AbstractC9137y03.e(cursorN, "requires_battery_not_low");
                int iE27 = AbstractC9137y03.e(cursorN, "requires_storage_not_low");
                int iE28 = AbstractC9137y03.e(cursorN, "trigger_content_update_delay");
                int iE29 = AbstractC9137y03.e(cursorN, "trigger_max_content_delay");
                int iE30 = AbstractC9137y03.e(cursorN, "content_uri_triggers");
                int i = iE14;
                ArrayList arrayList = new ArrayList(cursorN.getCount());
                while (cursorN.moveToNext()) {
                    String string = cursorN.isNull(iE) ? null : cursorN.getString(iE);
                    int iJ = Ng3.j(cursorN.getInt(iE2));
                    String string2 = cursorN.isNull(iE3) ? null : cursorN.getString(iE3);
                    String string3 = cursorN.isNull(iE4) ? null : cursorN.getString(iE4);
                    C4182fW c4182fWA = C4182fW.a(cursorN.isNull(iE5) ? null : cursorN.getBlob(iE5));
                    C4182fW c4182fWA2 = C4182fW.a(cursorN.isNull(iE6) ? null : cursorN.getBlob(iE6));
                    long j = cursorN.getLong(iE7);
                    long j2 = cursorN.getLong(iE8);
                    long j3 = cursorN.getLong(iE9);
                    int i2 = cursorN.getInt(iE10);
                    int iG = Ng3.g(cursorN.getInt(iE11));
                    long j4 = cursorN.getLong(iE12);
                    long j5 = cursorN.getLong(iE13);
                    int i3 = i;
                    long j6 = cursorN.getLong(i3);
                    int i4 = iE;
                    int i5 = iE15;
                    long j7 = cursorN.getLong(i5);
                    iE15 = i5;
                    iE16 = iE16;
                    boolean z = cursorN.getInt(iE16) != 0;
                    int i6 = Ng3.i(cursorN.getInt(iE17));
                    iE17 = iE17;
                    int i7 = iE18;
                    int i8 = cursorN.getInt(i7);
                    iE18 = i7;
                    int i9 = iE19;
                    int i10 = cursorN.getInt(i9);
                    iE19 = i9;
                    int i11 = iE20;
                    long j8 = cursorN.getLong(i11);
                    iE20 = i11;
                    int i12 = iE21;
                    int i13 = cursorN.getInt(i12);
                    iE21 = i12;
                    int i14 = iE22;
                    int i15 = cursorN.getInt(i14);
                    iE22 = i14;
                    int i16 = iE23;
                    int iH = Ng3.h(cursorN.getInt(i16));
                    iE23 = i16;
                    iE24 = iE24;
                    boolean z2 = cursorN.getInt(iE24) != 0;
                    boolean z3 = cursorN.getInt(iE25) != 0;
                    boolean z4 = cursorN.getInt(iE26) != 0;
                    boolean z5 = cursorN.getInt(iE27) != 0;
                    long j9 = cursorN.getLong(iE28);
                    iE28 = iE28;
                    int i17 = iE29;
                    long j10 = cursorN.getLong(i17);
                    iE29 = i17;
                    int i18 = iE30;
                    iE30 = i18;
                    arrayList.add(new C9006xW2(string, iJ, string2, string3, c4182fWA, c4182fWA2, j, j2, j3, new C5504kS(iH, z2, z3, z4, z5, j9, j10, Ng3.c(cursorN.isNull(i18) ? null : cursorN.getBlob(i18))), i2, iG, j4, j5, j6, j7, z, i6, i8, i10, j8, i13, i15));
                    iE = i4;
                    i = i3;
                }
                cursorN.close();
                dw1.m();
                ArrayList arrayListJ = c9274yW2U.j();
                ArrayList arrayListE = c9274yW2U.e();
                if (!arrayList.isEmpty()) {
                    Ki3 ki3W = Ki3.w();
                    int i19 = HZ.a;
                    ki3W.getClass();
                    Ki3 ki3W2 = Ki3.w();
                    c6956pr2 = c6956pr2Q;
                    c7131qW2 = c7131qW2S;
                    aw2 = aw2V;
                    HZ.a(c7131qW2, aw2, c6956pr2, arrayList);
                    ki3W2.getClass();
                } else {
                    c6956pr2 = c6956pr2Q;
                    c7131qW2 = c7131qW2S;
                    aw2 = aw2V;
                }
                if (!arrayListJ.isEmpty()) {
                    Ki3 ki3W3 = Ki3.w();
                    int i20 = HZ.a;
                    ki3W3.getClass();
                    Ki3 ki3W4 = Ki3.w();
                    HZ.a(c7131qW2, aw2, c6956pr2, arrayListJ);
                    ki3W4.getClass();
                }
                if (!arrayListE.isEmpty()) {
                    Ki3 ki3W5 = Ki3.w();
                    int i21 = HZ.a;
                    ki3W5.getClass();
                    Ki3 ki3W6 = Ki3.w();
                    HZ.a(c7131qW2, aw2, c6956pr2, arrayListE);
                    ki3W6.getClass();
                }
                return AbstractC8436vO0.a();
            } catch (Throwable th) {
                th = th;
                cursorN.close();
                dw1.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            dw1 = dw1G;
        }
    }
}
