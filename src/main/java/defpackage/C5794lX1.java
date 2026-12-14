package defpackage;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: renamed from: lX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5794lX1 implements InterfaceC6330nX1, InterfaceC2148Uq2 {
    public final /* synthetic */ long O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ C5794lX1(Object obj, long j, Object obj2) {
        this.P = obj;
        this.Q = obj2;
        this.O = j;
    }

    @Override // defpackage.InterfaceC6330nX1
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        EnumC4699hR0 enumC4699hR0 = (EnumC4699hR0) this.Q;
        String string = Integer.toString(enumC4699hR0.O);
        String str = (String) this.P;
        boolean zBooleanValue = ((Boolean) C6866pX1.F(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, string}), new C5407k5(24))).booleanValue();
        long j = this.O;
        int i = enumC4699hR0.O;
        if (zBooleanValue) {
            sQLiteDatabase.execSQL(AbstractC2951au1.f(j, "UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i)});
        } else {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(i));
            contentValues.put("events_dropped_count", Long.valueOf(j));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        }
        return null;
    }

    @Override // defpackage.InterfaceC2148Uq2
    public Object b() {
        GI2 gi2 = (GI2) this.P;
        long jA = gi2.g.a() + this.O;
        C6866pX1 c6866pX1 = (C6866pX1) gi2.c;
        c6866pX1.getClass();
        c6866pX1.g(new C6977px(jA, (C0674Gm) this.Q));
        return null;
    }
}
