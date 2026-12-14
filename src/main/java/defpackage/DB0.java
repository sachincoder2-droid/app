package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class DB0 {
    public static final DB0 O;
    public static final DB0 P;
    public static final DB0 Q;
    public static final DB0 R;
    public static final /* synthetic */ DB0[] S;

    static {
        DB0 db0 = new DB0("NOT_FOLLOWING", 0);
        O = db0;
        DB0 db1 = new DB0("FOLLOWING", 1);
        P = db1;
        DB0 db2 = new DB0("REQUESTED", 2);
        Q = db2;
        DB0 db3 = new DB0("UNKNOWN", 3);
        R = db3;
        S = new DB0[]{db0, db1, db2, db3};
    }

    public static DB0 valueOf(String str) {
        return (DB0) Enum.valueOf(DB0.class, str);
    }

    public static DB0[] values() {
        return (DB0[]) S.clone();
    }
}
