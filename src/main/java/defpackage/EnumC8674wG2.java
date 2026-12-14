package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: wG2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC8674wG2 implements Executor {
    public static final EnumC8674wG2 O;
    public static final Handler P;
    public static final /* synthetic */ EnumC8674wG2[] Q;

    static {
        EnumC8674wG2 enumC8674wG2 = new EnumC8674wG2("INSTANCE", 0);
        O = enumC8674wG2;
        Q = new EnumC8674wG2[]{enumC8674wG2};
        P = new Handler(Looper.getMainLooper());
    }

    public static EnumC8674wG2 valueOf(String str) {
        return (EnumC8674wG2) Enum.valueOf(EnumC8674wG2.class, str);
    }

    public static EnumC8674wG2[] values() {
        return (EnumC8674wG2[]) Q.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        P.post(runnable);
    }
}
