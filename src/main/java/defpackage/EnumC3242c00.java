package defpackage;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: c00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3242c00 implements Executor {
    public static final EnumC3242c00 O;
    public static final /* synthetic */ EnumC3242c00[] P;

    static {
        EnumC3242c00 enumC3242c00 = new EnumC3242c00("INSTANCE", 0);
        O = enumC3242c00;
        P = new EnumC3242c00[]{enumC3242c00};
    }

    public static EnumC3242c00 valueOf(String str) {
        return (EnumC3242c00) Enum.valueOf(EnumC3242c00.class, str);
    }

    public static EnumC3242c00[] values() {
        return (EnumC3242c00[]) P.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
