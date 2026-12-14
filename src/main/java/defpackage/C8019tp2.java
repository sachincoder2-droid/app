package defpackage;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import com.getmaya.android.tapsend.TapReceiveActivity;
import com.getmaya.android.tapsend.TapSendActivity;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: renamed from: tp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8019tp2 implements InterfaceC3496cx, InterfaceC1001Jp2, H2, InterfaceC2148Uq2, InterfaceC1108Kq1, InterfaceC1724Qo2, InterfaceC1550Ox0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C8019tp2() {
        this.O = 10;
        this.P = C8289uq0.f0;
    }

    @Override // defpackage.H2
    public void a(Object obj) {
        Object obj2 = this.P;
        int i = this.O;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        switch (i) {
            case 4:
                TapReceiveActivity tapReceiveActivity = (TapReceiveActivity) obj2;
                String str = tapReceiveActivity.j0;
                tapReceiveActivity.j0 = null;
                if (zBooleanValue && str != null) {
                    tapReceiveActivity.l().a(str);
                    break;
                }
                break;
            default:
                Set set = TapSendActivity.n0;
                if (zBooleanValue) {
                    ((TapSendActivity) obj2).l().h();
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC2148Uq2
    public Object b() {
        Object obj = this.P;
        switch (this.O) {
            case 7:
                C6866pX1 c6866pX1 = (C6866pX1) ((InterfaceC4662hI) obj);
                c6866pX1.getClass();
                int i = C5464kI.e;
                C5410k52 c5410k52 = new C5410k52(3);
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseC = c6866pX1.c();
                sQLiteDatabaseC.beginTransaction();
                try {
                    C5464kI c5464kI = (C5464kI) C6866pX1.F(sQLiteDatabaseC.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C8379vA(c6866pX1, map, c5410k52, 10));
                    sQLiteDatabaseC.setTransactionSuccessful();
                    return c5464kI;
                } finally {
                    sQLiteDatabaseC.endTransaction();
                }
            case 8:
                C6866pX1 c6866pX2 = (C6866pX1) ((Q70) obj);
                long jA = c6866pX2.P.a() - c6866pX2.R.d;
                SQLiteDatabase sQLiteDatabaseC2 = c6866pX2.c();
                sQLiteDatabaseC2.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(jA)};
                    C6866pX1.F(sQLiteDatabaseC2.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new O2(c6866pX2, 26));
                    int iDelete = sQLiteDatabaseC2.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseC2.setTransactionSuccessful();
                    return Integer.valueOf(iDelete);
                } finally {
                    sQLiteDatabaseC2.endTransaction();
                }
            case 9:
                C6866pX1 c6866pX3 = (C6866pX1) ((GI2) obj).i;
                SQLiteDatabase sQLiteDatabaseC3 = c6866pX3.c();
                sQLiteDatabaseC3.beginTransaction();
                try {
                    sQLiteDatabaseC3.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseC3.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c6866pX3.P.a()).execute();
                    sQLiteDatabaseC3.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseC3.endTransaction();
                }
            default:
                C3650dW2 c3650dW2 = (C3650dW2) obj;
                Iterator it = ((Iterable) ((C6866pX1) c3650dW2.b).g(new C5407k5(23))).iterator();
                while (it.hasNext()) {
                    c3650dW2.c.a((C0674Gm) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // defpackage.InterfaceC1001Jp2
    public void c(C0258Cm c0258Cm) {
        for (Map.Entry entry : ((Map) this.P).entrySet()) {
            int i = c0258Cm.b - ((C0050Am) entry.getKey()).f;
            if (((C0050Am) entry.getKey()).g) {
                i = -i;
            }
            RectF rectF = CE2.a;
            ((C8555vp2) entry.getValue()).g(((i % 360) + 360) % 360, -1);
        }
    }

    @Override // defpackage.InterfaceC1550Ox0
    public void d(InterfaceC1654Px0 interfaceC1654Px0) {
        C7942tY2 c7942tY2 = (C7942tY2) this.P;
        c7942tY2.getClass();
        try {
            InterfaceC1446Nx0 interfaceC1446Nx0H = interfaceC1654Px0.h();
            if (interfaceC1446Nx0H != null) {
                c7942tY2.b.f(interfaceC1446Nx0H);
            }
        } catch (IllegalStateException e) {
            e.getMessage();
        }
    }

    @Override // defpackage.InterfaceC1724Qo2
    public InterfaceC1828Ro2 k(C8819wo2 c8819wo2) {
        C0991Jn0 c0991Jn0 = (C0991Jn0) c8819wo2.e;
        if (c0991Jn0 == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.".toString());
        }
        String str = (String) c8819wo2.d;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
        }
        return new C8787wh0((Context) this.P, str, c0991Jn0, true, true);
    }

    @Override // defpackage.InterfaceC1108Kq1
    public void m(C8795wi3 c8795wi3) {
        switch (this.O) {
            case 12:
                AbstractC6571oQ2.b((Intent) this.P);
                break;
            case TYPE_UINT32_VALUE:
                ((NV2) this.P).b.d(null);
                break;
            default:
                ((ScheduledFuture) this.P).cancel(false);
                break;
        }
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(C3229bx c3229bx) {
        switch (this.O) {
            case 0:
                C8287up2 c8287up2 = (C8287up2) this.P;
                c8287up2.o = c3229bx;
                return "SettableFuture hashCode: " + c8287up2.hashCode();
            case 1:
                ((C0377Dp2) this.P).Y = c3229bx;
                return "SurfaceOutputImpl close future complete";
            case 6:
                ((C5171jB2) this.P).k.set(c3229bx);
                return "textureViewImpl_waitForNextFrame";
            default:
                VP2 vp2 = (VP2) this.P;
                vp2.d = c3229bx;
                return "WaitForRepeatingRequestStart[" + vp2 + "]";
        }
    }

    public /* synthetic */ C8019tp2(Object obj, int i) {
        this.O = i;
        this.P = obj;
    }
}
