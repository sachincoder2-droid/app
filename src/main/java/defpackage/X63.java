package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class X63 implements Executor {
    public static final X63 O;
    public static final /* synthetic */ X63[] P;

    static {
        X63 x63 = new X63("INSTANCE", 0);
        O = x63;
        P = new X63[]{x63};
    }

    public static X63[] values() {
        return (X63[]) P.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ((HandlerC5267jZ2) LW1.C().P).post(runnable);
    }
}
