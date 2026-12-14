package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: renamed from: px, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6977px implements InterfaceC3496cx, InterfaceC6330nX1 {
    public final /* synthetic */ long O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C6977px(long j, C0674Gm c0674Gm) {
        this.O = j;
        this.P = c0674Gm;
    }

    @Override // defpackage.InterfaceC6330nX1
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.O));
        C0674Gm c0674Gm = (C0674Gm) this.P;
        String str = c0674Gm.a;
        EnumC3337cL1 enumC3337cL1 = c0674Gm.c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC3605dL1.a(enumC3337cL1))}) < 1) {
            contentValues.put("backend_name", c0674Gm.a);
            contentValues.put("priority", Integer.valueOf(AbstractC3605dL1.a(enumC3337cL1)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.InterfaceC3496cx
    public Object s(final C3229bx c3229bx) {
        C8316ux c8316ux = (C8316ux) this.P;
        c8316ux.getClass();
        final long j = this.O;
        c8316ux.a(new InterfaceC8048tx() { // from class: qx
            @Override // defpackage.InterfaceC8048tx
            public final boolean i(TotalCaptureResult totalCaptureResult) {
                if (!C8316ux.l(totalCaptureResult, j)) {
                    return false;
                }
                c3229bx.b(null);
                return true;
            }
        });
        return "waitForSessionUpdateId:" + j;
    }

    public /* synthetic */ C6977px(C8316ux c8316ux, long j) {
        this.P = c8316ux;
        this.O = j;
    }
}
