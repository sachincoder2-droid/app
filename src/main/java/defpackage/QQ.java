package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class QQ {
    public final ExecutorService a = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new SQ(false));
    public final ExecutorService b = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new SQ(true));
    public final C7781sx0 c = new C7781sx0();
    public final EW2 d = new EW2();
    public final Ki3 e = Ki3.a0;
    public final LS1 f = new LS1(12);
    public final int g = Reader.READ_DONE;
    public final int i = 20;
    public final int h = 8;
}
