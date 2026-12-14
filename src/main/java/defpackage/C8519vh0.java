package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: vh0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8519vh0 extends SQLiteOpenHelper {
    public static final /* synthetic */ int V = 0;
    public final Context O;
    public final LS1 P;
    public final C0991Jn0 Q;
    public final boolean R;
    public boolean S;
    public final C7353rL1 T;
    public boolean U;

    public C8519vh0(Context context, String str, final LS1 ls1, final C0991Jn0 c0991Jn0, boolean z) {
        super(context, str, null, c0991Jn0.P, new DatabaseErrorHandler() { // from class: th0
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = C8519vh0.V;
                LS1 ls2 = ls1;
                C7715sh0 c7715sh0 = (C7715sh0) ls2.O;
                if (c7715sh0 == null || !AbstractC2894ag3.b(c7715sh0.O, sQLiteDatabase)) {
                    c7715sh0 = new C7715sh0(sQLiteDatabase);
                    ls2.O = c7715sh0;
                }
                SQLiteDatabase sQLiteDatabase2 = c7715sh0.O;
                boolean zIsOpen = sQLiteDatabase2.isOpen();
                C0991Jn0 c0991Jn1 = c0991Jn0;
                if (!zIsOpen) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        c0991Jn1.getClass();
                        C0991Jn0.g(path);
                        return;
                    }
                    return;
                }
                List list = null;
                try {
                    try {
                        list = c7715sh0.P;
                    } finally {
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                String str2 = (String) ((Pair) it.next()).second;
                                c0991Jn1.getClass();
                                C0991Jn0.g(str2);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                c0991Jn1.getClass();
                                C0991Jn0.g(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    c7715sh0.close();
                } catch (IOException unused2) {
                }
                if (list != null) {
                    return;
                }
            }
        });
        this.O = context;
        this.P = ls1;
        this.Q = c0991Jn0;
        this.R = z;
        this.T = new C7353rL1(str == null ? UUID.randomUUID().toString() : str, context.getCacheDir(), false);
    }

    public final C7715sh0 c(boolean z) {
        C7353rL1 c7353rL1 = this.T;
        try {
            c7353rL1.a((this.U || getDatabaseName() == null) ? false : true);
            this.S = false;
            SQLiteDatabase sQLiteDatabaseG = g(z);
            if (!this.S) {
                return d(sQLiteDatabaseG);
            }
            close();
            return c(z);
        } finally {
            c7353rL1.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C7353rL1 c7353rL1 = this.T;
        try {
            c7353rL1.a(c7353rL1.a);
            super.close();
            this.P.O = null;
            this.U = false;
        } finally {
            c7353rL1.b();
        }
    }

    public final C7715sh0 d(SQLiteDatabase sQLiteDatabase) {
        LS1 ls1 = this.P;
        C7715sh0 c7715sh0 = (C7715sh0) ls1.O;
        if (c7715sh0 != null && AbstractC2894ag3.b(c7715sh0.O, sQLiteDatabase)) {
            return c7715sh0;
        }
        C7715sh0 c7715sh1 = new C7715sh0(sQLiteDatabase);
        ls1.O = c7715sh1;
        return c7715sh1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9, types: [android.database.sqlite.SQLiteDatabase] */
    public final SQLiteDatabase g(boolean z) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        Context context = this.O;
        if (databaseName != null && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            z = z != 0 ? getWritableDatabase() : getReadableDatabase();
            return z;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                z = z != 0 ? getWritableDatabase() : getReadableDatabase();
                return z;
            } catch (Throwable th) {
                super.close();
                if (th instanceof C8251uh0) {
                    C8251uh0 c8251uh0 = th;
                    int iC = AbstractC0094Ax.C(c8251uh0.O);
                    Throwable th2 = c8251uh0.P;
                    if (iC == 0 || iC == 1 || iC == 2 || iC == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.R) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    return z != 0 ? getWritableDatabase() : getReadableDatabase();
                } catch (C8251uh0 e) {
                    throw e.P;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        try {
            C0991Jn0 c0991Jn0 = this.Q;
            d(sQLiteDatabase);
            c0991Jn0.getClass();
        } catch (Throwable th) {
            throw new C8251uh0(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.Q.m(d(sQLiteDatabase));
        } catch (Throwable th) {
            throw new C8251uh0(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.S = true;
        try {
            this.Q.n(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new C8251uh0(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.S) {
            try {
                this.Q.o(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new C8251uh0(5, th);
            }
        }
        this.U = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.S = true;
        try {
            this.Q.p(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new C8251uh0(3, th);
        }
    }
}
