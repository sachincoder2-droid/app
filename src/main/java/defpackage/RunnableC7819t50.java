package defpackage;

import android.os.Trace;

/* JADX INFO: renamed from: t50, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7819t50 implements Runnable {
    public final /* synthetic */ int O;

    private final void a() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.O) {
            case 0:
                try {
                    int i = SD2.a;
                    Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
                    if (C6748p50.c()) {
                        C6748p50.a().d();
                        break;
                    }
                    return;
                } finally {
                    int i2 = SD2.a;
                    Trace.endSection();
                }
            default:
                return;
        }
    }
}
