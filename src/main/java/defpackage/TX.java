package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TX implements InterfaceC3496cx, InterfaceC7136qY, InterfaceC2148Uq2 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    public /* synthetic */ TX(ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY, Object obj, long j, TimeUnit timeUnit, int i) {
        this.O = i;
        this.Q = scheduledExecutorServiceC6868pY;
        this.R = obj;
        this.P = j;
        this.S = timeUnit;
    }

    @Override // defpackage.InterfaceC7136qY
    public ScheduledFuture a(LW1 lw1) {
        switch (this.O) {
            case 1:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY = (ScheduledExecutorServiceC6868pY) this.Q;
                scheduledExecutorServiceC6868pY.getClass();
                return scheduledExecutorServiceC6868pY.P.schedule(new RunnableC6332nY(scheduledExecutorServiceC6868pY, (Runnable) this.R, lw1, 1), this.P, (TimeUnit) this.S);
            default:
                ScheduledExecutorServiceC6868pY scheduledExecutorServiceC6868pY2 = (ScheduledExecutorServiceC6868pY) this.Q;
                scheduledExecutorServiceC6868pY2.getClass();
                return scheduledExecutorServiceC6868pY2.P.schedule(new CallableC6600oY(scheduledExecutorServiceC6868pY2, (Callable) this.R, lw1, 0), this.P, (TimeUnit) this.S);
        }
    }

    @Override // defpackage.InterfaceC2148Uq2
    public Object b() {
        GI2 gi2 = (GI2) this.Q;
        C6866pX1 c6866pX1 = (C6866pX1) gi2.c;
        c6866pX1.getClass();
        Iterable iterable = (Iterable) this.R;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + C6866pX1.C(iterable);
            SQLiteDatabase sQLiteDatabaseC = c6866pX1.c();
            sQLiteDatabaseC.beginTransaction();
            try {
                sQLiteDatabaseC.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseC.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        c6866pX1.w(cursorRawQuery.getInt(0), EnumC4699hR0.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseC.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseC.setTransactionSuccessful();
                sQLiteDatabaseC.endTransaction();
            } catch (Throwable th2) {
                sQLiteDatabaseC.endTransaction();
                throw th2;
            }
        }
        c6866pX1.g(new C6977px(gi2.g.a() + this.P, (C0674Gm) this.S));
        return null;
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        C4419gO0 c4419gO0L = Z03.l((List) this.Q);
        Executor executor = (Executor) this.S;
        ScheduledFuture<?> scheduledFutureSchedule = ((ScheduledExecutorService) this.R).schedule(new RunnableC3524d3(executor, c4419gO0L, c3229bx, 7), this.P, TimeUnit.MILLISECONDS);
        c3229bx.a(new Z9(c4419gO0L, 22), executor);
        Z03.a(c4419gO0L, new C7416rb(c3229bx, scheduledFutureSchedule), executor);
        return "surfaceList";
    }

    public /* synthetic */ TX(GI2 gi2, Iterable iterable, C0674Gm c0674Gm, long j) {
        this.O = 3;
        this.Q = gi2;
        this.R = iterable;
        this.S = c0674Gm;
        this.P = j;
    }

    public /* synthetic */ TX(ArrayList arrayList, ScheduledExecutorService scheduledExecutorService, Executor executor) {
        this.O = 0;
        this.Q = arrayList;
        this.R = scheduledExecutorService;
        this.S = executor;
        this.P = 5000L;
    }
}
