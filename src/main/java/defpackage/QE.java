package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class QE {
    public static final QE O;
    public static final QE P;
    public static final /* synthetic */ QE[] Q;

    static {
        QE qe = new QE("BOARD", 0);
        O = qe;
        QE qe2 = new QE("VOICE", 1);
        P = qe2;
        Q = new QE[]{qe, qe2};
    }

    public static QE valueOf(String str) {
        return (QE) Enum.valueOf(QE.class, str);
    }

    public static QE[] values() {
        return (QE[]) Q.clone();
    }
}
