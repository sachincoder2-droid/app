package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class IZ1 extends SQLiteOpenHelper {
    public static final String Q = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")";
    public static final int R = 5;
    public static final List S = Arrays.asList(new HZ1(0), new HZ1(1), new HZ1(2), new HZ1(3), new HZ1(4));
    public final int O;
    public boolean P;

    public IZ1(int i, Context context, String str) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.P = false;
        this.O = i;
    }

    public static void c(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List list = S;
        if (i2 <= list.size()) {
            while (i < i2) {
                ((HZ1) list.get(i)).a(sQLiteDatabase);
                i++;
            }
        } else {
            StringBuilder sbK = AbstractC1329Mu.k(i, i2, "Migration from ", " to ", " was requested, but cannot be performed. Only ");
            sbK.append(list.size());
            sbK.append(" migrations are provided");
            throw new IllegalArgumentException(sbK.toString());
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.P = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        if (!this.P) {
            onConfigure(sQLiteDatabase);
        }
        c(sQLiteDatabase, 0, this.O);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        if (!this.P) {
            onConfigure(sQLiteDatabase);
        }
        c(sQLiteDatabase, 0, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.P) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (!this.P) {
            onConfigure(sQLiteDatabase);
        }
        c(sQLiteDatabase, i, i2);
    }
}
