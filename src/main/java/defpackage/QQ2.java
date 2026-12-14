package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class QQ2 {
    public static final QQ2 O;
    public static final QQ2 P;
    public static final QQ2 Q;
    public static final /* synthetic */ QQ2[] R;

    static {
        QQ2 qq2 = new QQ2("REMOVED", 0);
        O = qq2;
        QQ2 qq3 = new QQ2("REFUSED", 1);
        P = qq3;
        QQ2 qq4 = new QQ2("NOTHING_TO_REMOVE", 2);
        Q = qq4;
        R = new QQ2[]{qq2, qq3, qq4};
    }

    public static QQ2 valueOf(String str) {
        return (QQ2) Enum.valueOf(QQ2.class, str);
    }

    public static QQ2[] values() {
        return (QQ2[]) R.clone();
    }
}
